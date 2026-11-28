package J4;

/* JADX INFO: renamed from: J4.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1431m1 implements C3.C1004w.a, Pd.b.a, com.airbnb.epoxy.e0, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8746b;

    public /* synthetic */ C1431m1(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f8745a = r2
            r0.f8746b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r3) {
            r2 = this;
            java.lang.Object r0 = r2.f8746b
            int r2 = r2.f8745a
            switch(r2) {
                case 3: goto Lf;
                default: goto L7;
            }
        L7:
            Dh.e r0 = (Dh.e) r0
            com.apple.android.medialibrary.results.l r3 = (com.apple.android.medialibrary.results.l) r3
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.h(r0, r3)
            return
        Lf:
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            com.apple.android.music.library2.J$a r2 = com.apple.android.music.library2.J.f44065t
            java.lang.String r2 = "updateLibraryResult"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = r3.getMessage()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r1 = "updateLibrary: "
            r3.<init>(r1)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r3 = 1
            java.lang.String r1 = "BaseVM"
            p080dc.c.d(r1, r2, r3)
            com.apple.android.music.library2.J r0 = (com.apple.android.music.library2.J) r0
            r0.getClass()
            r2 = 0
            r0.showLoader(r2)
            com.apple.android.music.library2.LibraryViewModel r3 = r0.getLibraryViewModel()
            r3.updatePullToRefreshState(r2)
            androidx.lifecycle.H r2 = r0.getViewLifecycleOwnerLiveData()
            java.lang.Object r2 = r2.getValue()
            if (r2 == 0) goto L4f
            com.apple.android.medialibrary.results.SVMediaError$a r2 = com.apple.android.medialibrary.results.SVMediaError.a.Unknown
            r0.a1(r2)
        L4f:
            return
    }

    @Override // Pd.b.a
    public java.lang.Object d() {
            r0 = this;
            java.lang.Object r0 = r0.f8746b
            Od.c r0 = (Od.c) r0
            Kd.a r0 = r0.c()
            return r0
    }

    @Override // com.airbnb.epoxy.e0
    public void i(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, android.view.View r3, int r4) {
            r0 = this;
            com.apple.android.music.q0 r1 = (com.apple.android.music.C4035q0) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f8746b
            com.apple.android.music.library2.LibraryMainContentEpoxyController r0 = (com.apple.android.music.library2.LibraryMainContentEpoxyController) r0
            com.apple.android.music.library2.LibraryMainContentEpoxyController.s(r0, r1, r2, r3, r4)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            z3.F$c r1 = (z3.F.c) r1
            java.lang.Object r0 = r0.f8746b
            J4.o1$c r0 = (J4.C1441o1.c) r0
            J4.m4 r0 = r0.f8863a
            int r0 = r0.f8804h
            r1.onRepeatModeChanged(r0)
            return
    }
}
