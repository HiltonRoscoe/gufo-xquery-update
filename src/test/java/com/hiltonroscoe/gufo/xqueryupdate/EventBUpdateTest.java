package com.hiltonroscoe.gufo.xqueryupdate;

import com.hiltonroscoe.gufo.harness.eventb.CamilleProject;
import com.hiltonroscoe.gufo.harness.eventb.EventBText;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilderFactory;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Apply ends an open snapshot, a run includes apply when a pending list is
 * yielded, and a second revalidation declaration is rejected. Every other
 * behavioral sentence is recorded or left in OWL.
 */
class EventBUpdateTest {

    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final Pattern CLAUSE = Pattern.compile("(?:cov|ebcov):clauseNumber \"([^\"]+)\"");
    private static final Pattern STATUS = Pattern.compile("ebcov:status \"([^\"]+)\"");
    private static final Pattern RATIONALE = Pattern.compile("ebcov:rationale \"([^\"]*)\"");
    private static final Pattern PREFIX = Pattern.compile(
            "event: .+; carrier: .+; class: .+; claim: .+\\..*");
    private static final List<String> REASONED = List.of(
            "ontology/foundational.ttl",
            "ontology/foundational-abox.ttl",
            "ontology/language.ttl",
            "ontology/language-abox.ttl",
            "ontology/alignment.ttl");

    private static Path apply;
    private static Path run;
    private static Path declaration;

    @BeforeAll
    static void translate() throws Exception {
        apply = CamilleProject.generate(ROOT.resolve("eventb/apply-updates"));
        run = CamilleProject.generate(ROOT.resolve("eventb/update-run"));
        declaration = CamilleProject.generate(ROOT.resolve("eventb/revalidation-decl"));
    }

    @Test
    void everyManifestLeafIsInAnEventBRegistry() throws Exception {
        Set<String> leaves = clauses(Files.readString(ROOT.resolve("ontology/coverage.ttl"), StandardCharsets.UTF_8));
        List<Path> registries = List.of(
                ROOT.resolve("eventb/obligations-coverage.ttl"),
                ROOT.resolve("eventb/apply-updates-coverage.ttl"),
                ROOT.resolve("eventb/update-run-coverage.ttl"),
                ROOT.resolve("eventb/revalidation-decl-coverage.ttl"));
        Set<String> covered = new LinkedHashSet<>();
        for (Path registry : registries) {
            String text = Files.readString(registry, StandardCharsets.UTF_8);
            assertTrue(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/eventb-coverage#>"),
                    registry.toString());
            assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xqup#"), registry.toString());
            covered.addAll(clauses(text));
            Matcher rationales = RATIONALE.matcher(text);
            while (rationales.find()) {
                assertTrue(PREFIX.matcher(rationales.group(1)).matches(), rationales.group(1));
            }
        }
        String obligations = Files.readString(registries.get(0), StandardCharsets.UTF_8);
        Matcher statuses = STATUS.matcher(obligations);
        while (statuses.find()) {
            String status = statuses.group(1);
            assertTrue(status.equals("recorded") || status.equals("left-in-owl"), status);
        }
        Set<String> missing = new LinkedHashSet<>(leaves);
        missing.removeAll(covered);
        assertEquals(Set.of(), missing);
        for (String relative : REASONED) {
            String text = Files.readString(ROOT.resolve(relative), StandardCharsets.UTF_8);
            assertFalse(text.contains("https://hiltonroscoe.com/ns/gufo/eventb-coverage#"), relative);
        }
    }

    @Test
    void applyEndsAnOpenSnapshot() throws Exception {
        String registry = Files.readString(ROOT.resolve("eventb/apply-updates-coverage.ttl"), StandardCharsets.UTF_8);
        Set<String> ids = EventBText.check(apply, registry, "xqup:EventB-");
        assertTrue(ids.contains("xqup:EventB-apply"));
        assertTrue(ids.contains("xqup:EventB-apply-done"));
        Map<String, EventSpec> concrete = events(apply.resolve("ApplySnapshot_done.bum"));
        assertEquals("phase=ended\u21d4applied=TRUE", concrete.get("glue").predicate);
        assertEquals("apply", concrete.get("apply").refines);
        State start = apply(new State(null, null), concrete.get("INITIALISATION").actions);
        assertEquals(new State("open", false), start);
        assertTrue(enabled(concrete.get("apply"), start));
        State ended = apply(start, concrete.get("apply").actions);
        assertEquals(new State("ended", true), ended);
        assertFalse(enabled(concrete.get("apply"), ended));
        assertTrue(ended.phase.equals("ended") == ended.flag);
    }

    @Test
    void runIncludesApplyWhenAListIsYielded() throws Exception {
        String registry = Files.readString(ROOT.resolve("eventb/update-run-coverage.ttl"), StandardCharsets.UTF_8);
        Set<String> ids = EventBText.check(run, registry, "xqup:EventB-");
        assertTrue(ids.contains("xqup:EventB-run"));
        assertTrue(ids.contains("xqup:EventB-run-included"));
        Map<String, EventSpec> concrete = events(run.resolve("UpdateExecution_included.bum"));
        assertEquals("phase=included\u21d4includedApply=TRUE", concrete.get("glue").predicate);
        assertEquals("run", concrete.get("run").refines);
        State start = apply(new State(null, null), concrete.get("INITIALISATION").actions);
        assertEquals(new State("idle", false), start);
        assertTrue(enabled(concrete.get("run"), start));
        State included = apply(start, concrete.get("run").actions);
        assertEquals(new State("included", true), included);
        assertFalse(enabled(concrete.get("run"), included));
        assertTrue(included.phase.equals("included") == included.flag);
    }

    @Test
    void secondRevalidationDeclarationIsRejected() throws Exception {
        String registry = Files.readString(
                ROOT.resolve("eventb/revalidation-decl-coverage.ttl"), StandardCharsets.UTF_8);
        Set<String> ids = EventBText.check(declaration, registry, "xqup:EventB-");
        assertTrue(ids.contains("xqup:EventB-decl-reject"));
        assertTrue(ids.contains("xqup:EventB-decl-reject-flag"));
        Map<String, EventSpec> concrete = events(declaration.resolve("SecondDeclaration_error.bum"));
        assertEquals("phase=rejected\u21d4secondError=TRUE", concrete.get("glue").predicate);
        assertEquals("reject_second", concrete.get("reject_second").refines);
        State start = apply(new State(null, null), concrete.get("INITIALISATION").actions);
        assertEquals(new State("single", false), start);
        assertTrue(enabled(concrete.get("reject_second"), start));
        State rejected = apply(start, concrete.get("reject_second").actions);
        assertEquals(new State("rejected", true), rejected);
        assertFalse(enabled(concrete.get("reject_second"), rejected));
        assertTrue(rejected.phase.equals("rejected") == rejected.flag);
        String obligations = Files.readString(ROOT.resolve("eventb/obligations-coverage.ttl"), StandardCharsets.UTF_8);
        EventBText.check(declaration, obligations, "xqup:EventB-");
    }

    private static Set<String> clauses(String turtle) {
        Set<String> found = new LinkedHashSet<>();
        Matcher matcher = CLAUSE.matcher(turtle);
        while (matcher.find()) {
            found.add(matcher.group(1));
        }
        return found;
    }

    private static boolean enabled(EventSpec event, State state) {
        for (String guard : event.guards) {
            if (guard.startsWith("phase=")) {
                if (!state.phase.equals(guard.substring("phase=".length()))) {
                    return false;
                }
            } else if (guard.contains("\u2208")) {
                continue;
            } else {
                throw new AssertionError("unparsed guard " + guard);
            }
        }
        return true;
    }

    private static State apply(State state, List<String> actions) {
        State current = state;
        for (String action : actions) {
            current = assign(current, action);
        }
        return current;
    }

    private static State assign(State state, String action) {
        if (action.startsWith("phase \u2254 ")) {
            return new State(action.substring("phase \u2254 ".length()), state.flag);
        }
        if (action.endsWith(" \u2254 FALSE")) {
            return new State(state.phase, false);
        }
        if (action.endsWith(" \u2254 TRUE")) {
            return new State(state.phase, true);
        }
        throw new AssertionError("unparsed action " + action);
    }

    private static Map<String, EventSpec> events(Path file) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(false);
        Document document = factory.newDocumentBuilder().parse(file.toFile());
        Map<String, EventSpec> specs = new java.util.LinkedHashMap<>();
        collect(document.getDocumentElement(), specs);
        return specs;
    }

    private static void collect(Element element, Map<String, EventSpec> specs) {
        String label = element.getAttribute("org.eventb.core.label");
        String identifier = element.getAttribute("org.eventb.core.identifier");
        String name = !label.isBlank() ? label : identifier;
        if (!name.isBlank() && element.hasAttribute("org.eventb.core.predicate")) {
            specs.put(name, new EventSpec(
                    element.getAttribute("org.eventb.core.predicate"), List.of(), List.of(), ""));
        } else if (!name.isBlank() && element.getTagName().endsWith(".event")) {
            specs.put(name, eventSpec(element));
        }
        NodeList children = element.getChildNodes();
        for (int i = 0; i < children.getLength(); i++) {
            Node child = children.item(i);
            if (child instanceof Element nested) {
                collect(nested, specs);
            }
        }
    }

    private static EventSpec eventSpec(Element event) {
        List<String> guards = new ArrayList<>();
        List<String> actions = new ArrayList<>();
        String refines = "";
        NodeList children = event.getChildNodes();
        for (int i = 0; i < children.getLength(); i++) {
            Node child = children.item(i);
            if (!(child instanceof Element nested)) {
                continue;
            }
            if (nested.getTagName().endsWith(".guard")) {
                guards.add(nested.getAttribute("org.eventb.core.predicate"));
            } else if (nested.getTagName().endsWith(".action")) {
                actions.add(nested.getAttribute("org.eventb.core.assignment"));
            } else if (nested.getTagName().endsWith(".refinesEvent")) {
                refines = nested.getAttribute("org.eventb.core.target");
            }
        }
        return new EventSpec("", guards, actions, refines);
    }

    private record State(String phase, Boolean flag) {
    }

    private record EventSpec(String predicate, List<String> guards, List<String> actions, String refines) {
    }
}
