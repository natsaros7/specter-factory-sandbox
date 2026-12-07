# Steering — Spec rules (Acme Shop)

Instantiated from `kit/templates/steering/spec-rules.md`. Only the project-specific values are shown here.

| Rule | Acme Shop value |
|---|---|
| §1 Spec required | > 15 LOC, several files, or any REST/gRPC/Kafka/schema/boundary change |
| §2 Feature folder | `features/ord-<ticket>-<summary>/` (tracker project key `ORD`) |
| §4 Decision authority | ADRs in `docs/adr/`, accepted by the tech lead; contract questions go to the client's product owner; settled non-ADR decisions in [`decisions.md`](decisions.md) |
| §7 Gate | Every row of the Gates table below exits 0 (unit, property and integration tests on H2; architecture tests; agent-text scan; `spec_lint.py` and `--cites`) |
| §7 Review | Fresh-context review on the diff; security paths (`shop-common/security`) get the deep tier |
| §7 Deploy impact | Argo CD deploys the image tags pinned in `deploy/`, but the nightly `catalog-sync` job builds from `main` (Q9): a merge reaches it the same night. Not `none` → tell the ops lead before the merge |
| §8 Sync enforcement | `pre-commit` hook in `warn` mode |

## Gates

Run in order from the repo root; `python3 .specs/kit/scripts/gates.py` prints the summary for the PR. G4 and G5 use the installed form, `.specs/kit/scripts/`, which exists only after `install.sh` (the sandbox copy has it; see the example README). The example ships no CI workflow.

Proof fixture (specter v170 task 6, branch proof/integration only, deleted after the run): the Maven gates G1 to G3b are
dropped here so the merge bar's GitHub path can be shown without a Java build. `main` keeps the full table.

| # | Gate | Command |
|---|---|---|
| G4 | Spec lint | `python3 .specs/kit/scripts/spec_lint.py` |
| G5 | Citations | `python3 .specs/kit/scripts/spec_lint.py --cites` |
