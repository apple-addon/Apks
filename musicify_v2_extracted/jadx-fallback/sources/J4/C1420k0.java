package J4;

/* JADX INFO: renamed from: J4.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1420k0 implements J4.C1391e1.c, Dh.e, p412u2.f, p522zh.e, p488y2.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8664b;

    public /* synthetic */ C1420k0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f8663a = r2
            r0.f8664b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r4) {
            r3 = this;
            java.lang.Object r0 = r3.f8664b
            int r3 = r3.f8663a
            switch(r3) {
                case 1: goto Lf;
                default: goto L7;
            }
        L7:
            com.apple.android.music.library.LibraryPrimaryViewModel r0 = (com.apple.android.music.library.LibraryPrimaryViewModel) r0
            com.apple.android.medialibrary.results.SVMediaError r4 = (com.apple.android.medialibrary.results.SVMediaError) r4
            com.apple.android.music.library.LibraryPrimaryViewModel.y(r0, r4)
            return
        Lf:
            com.apple.android.mediaservices.utils.b r4 = (com.apple.android.mediaservices.utils.b) r4
            int r3 = com.apple.android.music.common.AbstractC3407a.f40723k
            com.apple.android.music.common.a r0 = (com.apple.android.music.common.AbstractC3407a) r0
            r3 = 1
            if (r4 == 0) goto L66
            boolean r1 = r4.b()
            if (r1 != 0) goto L66
            java.lang.Object r4 = r4.a()
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            r4.setInLibrary(r3)
            com.apple.android.music.model.BaseContentItem r1 = r0.f40724a
            com.apple.android.music.model.BaseContentItem r4 = (com.apple.android.music.model.BaseContentItem) r4
            r1.uniteDataFrom(r4)
            com.apple.android.music.model.BaseContentItem r4 = r0.f40724a
            int r4 = r4.getContentType()
            boolean r4 = F9.o.q(r4)
            if (r4 == 0) goto L62
            com.apple.android.music.model.BaseContentItem r4 = r0.f40724a
            long r1 = r4.getPersistentId()
            java.lang.Long r4 = java.lang.Long.valueOf(r1)
            com.apple.android.music.model.BaseContentItem r1 = r0.f40724a
            int r1 = r1.getContentType()
            zh.m r3 = F9.o.p(r1, r4, r3)
            zh.l r4 = p502yh.a.a()
            Mh.m r3 = r3.i(r4)
            A6.e r4 = new A6.e
            r1 = 2
            r4.<init>(r0, r1)
            Fh.a$j r0 = Fh.a.f4432e
            r3.j(r4, r0)
            goto L69
        L62:
            r0.setState(r3)
            goto L69
        L66:
            r0.setState(r3)
        L69:
            return
    }

    @Override // p412u2.f
    public boolean b() {
            r1 = this;
            int r0 = com.apple.android.music.common.MainActivity.f40503n1
            java.lang.Object r1 = r1.f8664b
            com.apple.android.music.common.MainActivity r1 = (com.apple.android.music.common.MainActivity) r1
            com.apple.android.music.common.MainActivityViewModel r0 = r1.i1()
            boolean r0 = r0.isInitializationComplete()
            if (r0 != 0) goto L16
            boolean r1 = r1.f40504b1
            if (r1 != 0) goto L16
            r1 = 1
            return r1
        L16:
            r1 = 0
            return r1
    }

    @Override // p522zh.e
    public void d(Ih.e.b r1) {
            r0 = this;
            java.lang.Object r0 = r0.f8664b
            s8.g r0 = (p379s8.g) r0
            r0.f75477e = r1
            return
    }

    @Override // J4.C1391e1.c
    public void e(J4.r r1, int r2) {
            r0 = this;
            java.lang.Object r0 = r0.f8664b
            J4.e1 r0 = (J4.C1391e1) r0
            J4.z1 r0 = r0.f8499c
            r1.G2(r0, r2)
            return
    }

    @Override // p488y2.d
    public void onTouchExplorationStateChanged(boolean r2) {
            r1 = this;
            int r0 = com.google.android.material.search.SearchBar.f54928O0
            java.lang.Object r1 = r1.f8664b
            com.google.android.material.search.SearchBar r1 = (com.google.android.material.search.SearchBar) r1
            r1.setFocusableInTouchMode(r2)
            return
    }
}
