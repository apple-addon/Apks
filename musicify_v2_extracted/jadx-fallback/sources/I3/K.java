package I3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class K implements C3.C1004w.a, com.google.android.material.tabs.c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6989a;

    public /* synthetic */ K(java.lang.Object r1) {
            r0 = this;
            r0.f6989a = r1
            r0.<init>()
            return
    }

    @Override // com.google.android.material.tabs.c.b
    public void b(com.google.android.material.tabs.TabLayout.g r2, int r3) {
            r1 = this;
            int r0 = com.apple.android.music.library2.LibraryTabbedContentFragment.f44138W
            java.lang.Object r1 = r1.f6989a
            com.apple.android.music.library2.LibraryTabbedContentFragment r1 = (com.apple.android.music.library2.LibraryTabbedContentFragment) r1
            com.apple.android.music.library2.H r0 = r1.f44152g
            if (r0 == 0) goto L1b
            java.util.List<? extends com.apple.android.music.library.model.LibrarySections> r0 = r0.l
            if (r0 == 0) goto L1b
            java.lang.Object r3 = p042bi.v.e0(r3, r0)
            com.apple.android.music.library.model.LibrarySections r3 = (com.apple.android.music.library.model.LibrarySections) r3
            if (r3 == 0) goto L1b
            int r3 = r3.getTitleResourceId()
            goto L1e
        L1b:
            r3 = 2132018324(0x7f140494, float:1.9674951E38)
        L1e:
            java.lang.String r1 = r1.getString(r3)
            java.lang.String r3 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            java.util.Locale r3 = java.util.Locale.ROOT
            java.lang.String r1 = r1.toUpperCase(r3)
            java.lang.String r3 = "toUpperCase(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            r2.b(r1)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            z3.F$c r1 = (z3.F.c) r1
            java.lang.Object r0 = r0.f6989a
            I3.s0 r0 = (I3.s0) r0
            U3.w r0 = r0.f7148i
            z3.Q r0 = r0.f22054d
            r1.onTracksChanged(r0)
            return
    }
}
