# Product

<!-- impeccable:product-schema 1 -->

## Platform

web

## Users

- **The owner's real-life fantasy Survivor league.** Friends who open a shared link to preview a season's castaways before drafting. Later they will draft and track scores here.
- **Interviewers.** The project doubles as the owner's portfolio piece. Every design and engineering decision needs a reason the owner can explain.
- **Any Survivor fan.** Public visitors browsing seasons and castaways without being in the league.

## Product Purpose

Unreality League is a fantasy league site for the TV show Survivor. Today it lets people browse seasons, see each season's cast, and open a castaway's page: their tribes day by day, how their game ended, other seasons they played, and their cast bio. Success right now is a league member deciding who to draft after a few minutes on the site.

## Positioning

Built on real, hand-checked season data rather than a generic fan wiki layout: day-by-day tribe history (starting tribe, swaps, merge), placement and elimination day, returning players linked across seasons, and the official cast bios. It is one league's own site, not a general platform.

## Operating Context

- Live at unrealityleague.com. Frontend on Cloudflare Pages, backend and Postgres on Railway.
- Seasons in the database: Survivor 45 (complete), Survivor 50 (complete), Survivor 51 (airing as of October 2026).
- The league uses the site around draft time for the current season, then checks back as the season airs.

## Capabilities and Constraints

- Read-only public pages: season list, season roster, castaway detail. No accounts or login yet.
- Drafting and scoring are planned but not built. Do not design or imply them as existing features.
- Castaway photos are hot-linked from the Survivor Fandom wiki. Some can fail to load, so photo fallbacks are required.
- Some data is legitimately missing: unaired seasons have no tribes or placements yet, and a few castaways lack occupations.
- Survivor vocabulary is the product's language: tribe, swap, merge, jury, voted out, Sole Survivor.

## Brand Commitments

- Name: Unreality League (a pun on reality TV and fantasy leagues). Domain: unrealityleague.com.
- Tone: fun, not serious. In the owner's words, "a fun website, not necessarily a serious website."
- Must not look AI-generated or templated.

## Evidence on Hand

- Real data for 63 castaways across 3 seasons, all with official cast bios, photos, tribe histories and placements (Postgres, served by the public API).
- No testimonials, user counts, league results or scoring data exist. Never fabricate them.

## Product Principles

1. Real data over decoration. Every number, label and color should come from the season itself.
2. Every decision should be explainable in an interview.
3. Speak Survivor. Use the show's own terms and conventions before generic UI patterns.
4. Works as well on a phone as on a desktop. The owner has asked for mobile to be checked on every screen. (How much the league uses phones vs. desktops is not yet confirmed.)

## Accessibility & Inclusion

- Text contrast of at least 4.5:1 (WCAG AA). Large display text at least 3:1.
- Body text 16px or larger.
- Honor reduced-motion preferences.
