# Clause map

XQuery Update Facility 1.0, W3C Recommendation 17 March 2011.
https://www.w3.org/TR/2011/REC-xquery-update-10-20110317/
Pinned copy: `references/REC-xquery-update-10-20110317.html`.
No corrigendum and no erratum is in force for this recommendation.
XQuery Update Facility 3.0 is a working draft. It is not the edition in force and it is not encoded.

Namespace `https://hiltonroscoe.com/ns/gufo/xqup#`, prefix `xqup`.

This map is the reference decision. It is written before any domain axiom.

## Edition test

The bibliographic XQuery entry of this recommendation is XQuery 1.0: An XML Query Language (Second Edition), 14 December 2010, http://www.w3.org/TR/2010/REC-xquery-20101214/.

The catalog `dependsOn` is gufo-xquery31 at `c99fe3e18f7c6c388a0f9e24cd2f240938327009`. That ontology's modeled edition is XQuery 3.1: An XML Query Language, W3C Recommendation 21 March 2017. The strings are not the same document, edition, and date. The 3.1 ontology is not an implementation-defined alternative of the cited entry. It is not imported. No class of this ontology is a subclass of a class in `https://hiltonroscoe.com/ns/gufo/xquery#`. Host expression classes (FLWOR, typeswitch, conditional, comma, parenthesized, function call, query, query body) are not redeclared.

These owner axioms are false of an updating expression, an updating function, or this recommendation's static context. Each one is named again on the citation individual and on `markup:alignsWith`.

- `xquery31:XQuery31Language` skos:definition: "The formal language defined by the XQuery 3.1 recommendation. It embeds XPath 3.1 and supplies the static context and the dynamic context."
- `xquery31:QueryRun` skos:definition: "An event in which a processor executes one query against one dynamic context and obtains one sequence." And `xquery31:hasQueryResult` rdfs:range `xdm:Sequence`.
- `xquery31:XQueryStaticContext` skos:definition: "The static context of an XQuery module. It has every component of an XPath 3.1 static context, and it also carries boundary space, construction, ordering, empty order, and copy-namespaces."
- `xquery31:XQueryProcessor` skos:definition: "A processor that analyzes a query and runs it. It also analyzes and evaluates the XPath 3.1 expressions the query embeds."
- `xquery31:FlworExpression` skos:definition: "An expression that builds a stream of tuples from for, let, and window clauses, then filters, counts, groups, and orders that stream, and returns one sequence."
- `xquery31:FunctionDeclaration` skos:definition: "A prolog declaration that names a function, its parameters, and either a body expression or an external implementation. The function item is the XDM class." And `xquery31:declaresFunction` rdfs:range `xdm:FunctionItem`.
- `xml1:Element` rdfs:subClassOf `gufo:FunctionalComplex`, skos:definition: "A node of the logical tree, delimited by a start-tag and an end-tag or by an empty-element tag, and classified by exactly one element type. Tags are not omitted." Modeled edition: XML 1.0 (Fifth Edition), 26 November 2008. This recommendation does not name that dated edition. The element that spells an update is aligned, not subclassed. `https://hiltonroscoe.com/ns/gufo/xml#` is not imported.
- xquery31:Query is a main module: a prolog together with one query body. False axiom: xquery31:hasQueryBody has domain xquery31:Query and range xquery31:QueryBody, and it relates a query to the one expression that is its query body. xquery31:QueryBody is the expression that follows the prolog of a main module. Its value is one sequence. An update module's body may be an updating expression, whose result is a pending update list, not one sequence.

`xqup:Expression` is not aligned with `xquery31:QueryBody`. A query body is the one expression after the prolog. `xqup:PendingUpdateList` is not aligned with `xdm:Sequence`.

`https://hiltonroscoe.com/ns/gufo/xqsem#` models XQuery 1.0 and XPath 2.0 Formal Semantics (Second Edition), 14 December 2010, the edition this recommendation cites. That ontology is not imported because the owner axioms below are false. No class here is a subclass of a class there.

- `xqup:UpdateModule` `markup:alignsWith` `xqsem:QueryModule`. xqsem:QueryModule is a prolog plus one query body and is disjoint from a core expression, a library module, and a prolog. Those owner axioms hold of xqup:UpdateModule. False axiom: xqsem:hasQueryBody has domain xqsem:QueryModule and range xqsem:CoreExpression, and it relates a query module to the core expression that is its body after normalization. xqsem:CoreExpression denotes a value of the 14 December 2010 data model. An update module's query body may be an updating expression, whose result is a pending update list.
- `xqup:UpdatingFunctionDeclaration` `markup:alignsWith` `xqsem:FunctionDeclaration`. xqsem:FunctionDeclaration is disjoint from a core expression, an auxiliary function, and a variable declaration. The disjointness holds of xqup:UpdatingFunctionDeclaration. False axiom: the body expression required by its definition, a prolog declaration of a user function, with a signature and a body expression. XQuery Update Facility 1.0 section 2.2.3 allows external on an updating function declaration, and that form has no body expression.
- `xqup:UpdateFacilityLanguage` `markup:alignsWith` `xqsem:XQuery10Language`. False axiom: xqsem:XQuery10Language skos:definition states that it is the query language whose modules this recommendation gives a meaning and that it embeds the XPath 2.0 language. xqsem:XQuery10Language is disjoint from xqsem:FormalSemanticsLanguage and xqsem:CoreLanguage. xqup:UpdateFacilityLanguage is the 17 March 2011 extension of XQuery 1.0, not that language.

## Incorporated documents

| Cited entry | Relation | Where it is written |
|---|---|---|
| gUFO | Import | Spine, language module |
| markup | Import | Spine, language module, alignment. `markup:alignsWith` is not redeclared |
| XQuery 1.0 Second Edition, 14 December 2010 | Citation, no import, no subclass | `ontology/references.ttl`, `ontology/alignment.ttl` |
| XDM Second Edition, 14 December 2010 | Citation. `https://hiltonroscoe.com/ns/gufo/xdm#` models XDM 3.1, 21 March 2017 | `ontology/references.ttl`. Node, item, sequence, and atomic value are not redeclared |
| Functions and Operators Second Edition, 14 December 2010 | Citation. No ontology of that edition. `fn:put` is defined in this recommendation | `ontology/language.ttl` (`xqup:PutCall`) |
| XQueryX Second Edition, 14 December 2010 | Citation and alignment, not a second language | `ontology/alignment.ttl` |
| Formal Semantics Second Edition, 14 December 2010 | Citation, not an import, because the owner axioms on the three `markup:alignsWith` links are false. No subclass. Section 4 inference rules are recorded | `ontology/alignment.ttl`, `ontology/coverage.ttl` |
| Requirements Note, 25 January 2011 | Citation. Not the language | `ontology/references.ttl` |
| Requirements CR, 14 March 2008, https://www.w3.org/TR/2008/CR-xquery-update-10-requirements-20080314/ | Citation. Not the language. The recommendation's "latest version" link does not make this CR the incorporated edition | `ontology/references.ttl` |
| Use Cases Note, 25 January 2011 | Non-normative citation | `ontology/references.ttl` |
| RFC 2119 | Citation. The three keywords this recommendation defines are individuals | `xqup:RequirementKeyword` |
| gufo-coverage, gufo-harness, gufo-markup pins | `ci/upstream.lock` from the archetype | Not domain imports. The reasoned modules do not import `coverage#` or `citation#` |

The citation module imports `https://hiltonroscoe.com/ns/gufo/citation#`. The spine does not.

## Modules

| Phase | Module | What it holds |
|---|---|---|
| P1 | `ontology/foundational.ttl` | Spine. gUFO and markup only. No domain class |
| P1 | `ontology/foundational-abox.ttl` | No domain individuals |
| P2 | `ontology/language.ttl` | Update expressions, primitives, context, conformance |
| P2 | `ontology/language-abox.ttl` | Example individuals for the competency questions |
| P2 | `ontology/alignment.ttl` | `markup:alignsWith` only |
| — | `ontology/references.ttl` | Citation records. Not loaded by the reasoner |
| — | `ontology/clauses.ttl`, `ontology/coverage.ttl` | Extractor leaves. Not loaded by the reasoner |

Clause numbers are the provision extractor's section ids. A duplicated id keeps the first occurrence and suffixes the rest. A parent that states its own rule is a leaf as well as its children.

## Encoded leaves

Expression categories and the five new expression kinds, the transform and its modify clause, updating function declarations and calls, `fn:put`, the pending update list, the twelve primitives, merge and apply, the snapshot and the run, revalidation, the static-context component, minimal conformance, the static-typing feature, XQueryX conformance, the four implementation-defined items, the new error codes, and the requirement keywords.

A classifying class is a `gufo:Type`, uses `gufo:categorizes`, and each instance is asserted `rdfs:subClassOf` the base type. There is no local classifies property.

## Recorded leaves

Host-expression extensions in 2.5 except the updating function call: the host classes belong to XQuery 1.0 Second Edition, and the 3.1 axioms above are false. Section 4 and the core-grammar scraps: the static rules are inference judgments, which OWL 2 DL does not state. `upd:revalidate`, `upd:removeType`, `upd:setToUntyped`, and `upd:propagateNamespace`: ordered rewrites of node types, and the node classes belong to the unimported XDM edition. Section 5.2's XQuery 1.0 optional features: not redeclared. Appendix A grammar, appendix E schema and stylesheet, appendix D.2 amendments of XQuery 1.0 codes, the reference list, and the non-normative precedence procedure and revision log.

No leaf is stopped. Each false axiom above is named.
