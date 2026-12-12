<!-- GENERATED FILE — do not edit directly.
     Edit claude-md.yaml in this repo + platform.yaml in parent,
     then run: python3 ../parent/docs/claude-md/generate.py
     Source: docs/claude-md/template.md + platform.yaml + claude-md.yaml -->

# CLAUDE.md

**Name:** casehub-drafthouse

## CaseHub Platform Context

**This repo:** Collaborative document editing, replay

**CaseHub** is a 31-repo Quarkus/Java platform for accountable multi-agent AI systems.
Four tiers:
- **Foundation:** platform, ledger, work, qhorus, eidos, neocortex, connectors, worker, ras, desiredstate, iot, pages, mosaic
- **Orchestration:** engine
- **Integration:** agency, claudony, workers, openclaw, ops, chat-app, casehub-langchain4j
- **Applications:** aml, clinical, devtown, life, drafthouse, quarkmind, soc, fsitrading, scaffold

This repo sits in the **applications** tier.

**Pre-release discipline:**
- Best design is paramount — APIs can change across repos. No backward compatibility constraints.
- Right work in the right repo. Check platform docs first: does this already exist? Is this the right owner?
- Check decisions against the platform for coherence. Don't reinvent what another repo provides.

**Documentation — read via parent, write locally:**

Read all docs — including this repo's — through parent:
- `../parent/docs/INDEX.md` — start here, links to every repo and topic
- `../parent/docs/brief/PLATFORM-BRIEF.md` — full capability catalog
- `../parent/docs/repos/<name>/` — any repo's guides via submodule
- GitHub fallback: `https://raw.githubusercontent.com/casehubio/parent/main/docs/`

Parent aggregates all 31 repos as submodules under `docs/repos/<name>/`.
That includes this repo — don't follow links back into your own repo
through parent; you're already here.

Parent is READ-ONLY. Never commit or write to parent.

Write guide updates to this repo's local copies:
- `docs/guides/consumer-guide.md`
- `docs/guides/contributor-guide.md`

CI syncs local guides into parent's copies automatically.

---

## Project Type

**Type:** java
**Stack:** Java 21 (on Java 26 JVM), Quarkus 3.39.3

---

## Work Tracking

**Issue tracking:** enabled
**Repository:** casehubio/drafthouse

All commits reference an issue — `Refs #N` or `Closes #N`. Before implementation,
check for an active issue. If none, run issue-workflow Phase 1 first.

---

## Routing

| Artifact | Destination | Notes |
|----------|-------------|-------|
| adr | project | `docs/adr/` — promoted at epic close |
| specs | project | `docs/specs/` — promoted at epic close |
| blog | project | `docs/blog/` — promoted at work end |
| plans | workspace | stay permanently |
| design | workspace | epic journal stays permanently |
| snapshots | workspace | stay permanently |
| handover | workspace |  |

---

## Documentation Index

| Topic | Document | Section |
|-------|----------|---------|
| Internal architecture | `docs/guides/contributor-guide.md` | §Internal Architecture |
| Module details (api, runtime, claude-agent) | `docs/guides/contributor-guide.md` | §Module Details |
| Key SPIs and extension points | `docs/guides/contributor-guide.md` | §Key SPIs and Extension Points |
| Frontend architecture | `docs/guides/contributor-guide.md` | §Frontend |
| Building and testing | `docs/guides/contributor-guide.md` | §Building and Testing |
| MCP tool surface | `docs/guides/consumer-guide.md` | §MCP Tool Surface |
| REST API surface | `docs/guides/consumer-guide.md` | §REST API Surface |
| WebSocket protocol | `docs/guides/consumer-guide.md` | §WebSocket Protocol |
| Reviewer agents | `docs/guides/consumer-guide.md` | §Reviewer Agents |
| Browser UI workbench | `docs/guides/consumer-guide.md` | §Browser UI |
| Architecture record | `ARC42STORIES.MD` | §4 Solution Strategy, §9.4 Layer Entries |

---

## Build & Test

```bash
mvn -f server/pom.xml package -DskipTests                    # build
java -jar server/runtime/target/drafthouse-server-runner.jar  # run (port 9001)
mvn -f server/pom.xml install -DskipTests && mvn -f server/pom.xml test -pl runtime  # test
```

**Versions:** Quarkus `3.39.3`, casehub `0.4-SNAPSHOT`.

**Note:** `install` step needed so runtime resolves api from local Maven repository.

**Versions:** Quarkus `3.39.3`, casehub `0.4-SNAPSHOT`. Bump together across all repos.

---

## Critical Gotchas

These cause silent failures — read before making changes in the relevant area.

- **Quinoa builds on every `mvn package`.** Frontend changes are picked up automatically — no separate build step needed. But Quinoa also runs during test phase via `@QuarkusTest`.
- **WebSocket wire format is casehub-pages.** Events use `onPagesEvent()` pattern, not raw WebSocket messages.
- **Shadow DOM encapsulation.** Panels can't leak styles — use CSS custom properties on `:root` for theming.
- **Do not commit `server/target/`.** Uber-jar is build output.
- **Do not remove the Electron shell.** It is the distribution mechanism.

---

## IntelliJ MCP Tools

Two servers available: `mcp__intellij__*` and `mcp__intellij-index__*`. Prefer IntelliJ over Bash for all code navigation. Check availability at session start.


---

## Writing Style Guide

Blog and diary entries: load `~/claude-workspace/writing-styles/blog-technical.md` before drafting.
