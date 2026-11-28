package com.apple.android.music.search.fragments.viewpager;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class RunnableC4068g implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f49008b;

    public /* synthetic */ RunnableC4068g(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f49007a = r2
            r0.f49008b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r9 = this;
            int r0 = r9.f49007a
            switch(r0) {
                case 0: goto L45;
                case 1: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Object r9 = r9.f49008b
            com.google.android.material.search.SearchView r9 = (com.google.android.material.search.SearchView) r9
            r9.k()
            return
        Ld:
            java.lang.Object r9 = r9.f49008b
            J4.D r9 = (J4.D) r9
            r1 = 0
            java.lang.Object r9 = r9.get()     // Catch: java.lang.InterruptedException -> L23 java.util.concurrent.ExecutionException -> L26
            J4.x r9 = (J4.C1483x) r9     // Catch: java.lang.InterruptedException -> L23 java.util.concurrent.ExecutionException -> L26
            p182ia.a.f59746f = r9     // Catch: java.lang.InterruptedException -> L23 java.util.concurrent.ExecutionException -> L26
            ia.a r9 = p182ia.a.f59741a     // Catch: java.lang.InterruptedException -> L23 java.util.concurrent.ExecutionException -> L26
            r9.getClass()     // Catch: java.lang.InterruptedException -> L23 java.util.concurrent.ExecutionException -> L26
            p182ia.a.d()     // Catch: java.lang.InterruptedException -> L23 java.util.concurrent.ExecutionException -> L26
            goto L44
        L23:
            r0 = move-exception
            r9 = r0
            goto L29
        L26:
            r0 = move-exception
            r9 = r0
            goto L37
        L29:
            p182ia.a.f59742b = r1
            r9.getMessage()
            ia.a r9 = p182ia.a.f59741a
            r9.getClass()
            p182ia.a.e()
            goto L44
        L37:
            p182ia.a.f59742b = r1
            r9.getMessage()
            ia.a r9 = p182ia.a.f59741a
            r9.getClass()
            p182ia.a.e()
        L44:
            return
        L45:
            int r0 = com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.f48920u0
            java.lang.Object r9 = r9.f49008b
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment r9 = (com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment) r9
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment r0 = r9.J1()
            if (r0 == 0) goto La9
            int r9 = r9.f48924i0
            z9.f r1 = r0.f48908g0
            java.util.Objects.toString(r1)
            r0.refreshViews()
            boolean r1 = r0.f48913l0
            r2 = 1
            if (r1 != 0) goto L66
            r0.f48913l0 = r2
            r1 = 0
            r0.onPageContentReady(r1)
        L66:
            r0.f48913l0 = r2
            z9.f r1 = r0.f48908g0
            java.lang.String r5 = r1.e()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.filter
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.lang.String r2 = "id"
            r1.put(r2, r5)
            java.lang.String r2 = "locationType"
            java.lang.String r6 = "searchController"
            r1.put(r2, r6)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.lang.String r2 = "locationPosition"
            r1.put(r2, r9)
            java.lang.String r9 = "name"
            r1.put(r9, r5)
            java.lang.String r9 = "kind"
            java.lang.String r2 = "filter"
            r1.put(r9, r2)
            r7.add(r1)
            android.content.Context r2 = r0.requireContext()
            r6 = 0
            r8 = 0
            com.apple.android.music.metrics.b.t(r2, r3, r4, r5, r6, r7, r8)
        La9:
            return
    }
}
