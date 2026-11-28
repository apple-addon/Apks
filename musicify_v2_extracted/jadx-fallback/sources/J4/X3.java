package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class X3 implements J4.i4.f, Dh.g, com.airbnb.epoxy.e0, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8345b;

    public /* synthetic */ X3(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.f8344a = r1
            r0.f8345b = r2
            r0.<init>()
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r7) {
            r6 = this;
            O7.c r7 = (O7.c) r7
            java.lang.Object r0 = r6.f8344a
            O7.g r0 = (O7.g) r0
            r0.getClass()
            java.util.LinkedList r1 = r7.f14779a
            r1.size()
            java.util.LinkedList r1 = r7.f14780b
            r1.size()
            java.util.LinkedList r2 = r7.f14781c
            r2.size()
            java.util.LinkedList r3 = r7.f14782d
            r3.size()
            java.util.LinkedList r7 = r7.f14779a
            java.lang.Object r6 = r6.f8345b
            com.apple.android.medialibrary.library.MediaLibrary r6 = (com.apple.android.medialibrary.library.MediaLibrary) r6
            zh.m r7 = r6.q(r7)
            zh.m r1 = r6.q(r1)
            zh.m r2 = r6.q(r2)
            com.apple.android.medialibrary.library.MediaLibrary$c r4 = com.apple.android.medialibrary.library.MediaLibrary.c.Screenshot
            r5 = 1
            zh.m r6 = r6.w(r3, r4, r5)
            J4.L r3 = new J4.L
            r3.<init>(r0)
            zh.m r6 = p522zh.m.n(r7, r1, r2, r6, r3)
            return r6
    }

    @Override // J4.i4.f
    public java.lang.Object g(J4.G2 r2, J4.C1452q2.e r3, int r4) {
            r1 = this;
            boolean r0 = r2.p()
            if (r0 == 0) goto Ld
            r1 = -100
            Zf.o r1 = F9.i.e(r1)
            return r1
        Ld:
            java.lang.Object r0 = r1.f8344a
            J4.i4$f r0 = (J4.i4.f) r0
            java.lang.Object r4 = r0.g(r2, r3, r4)
            Zf.q r4 = (Zf.q) r4
            J4.d4 r0 = new J4.d4
            java.lang.Object r1 = r1.f8345b
            J4.i4$c r1 = (J4.i4.c) r1
            r0.<init>(r2, r3, r1)
            Zf.v r1 = C3.d0.d0(r4, r0)
            return r1
    }

    @Override // com.airbnb.epoxy.e0
    public void i(com.airbnb.epoxy.AbstractC3245w r7, java.lang.Object r8, android.view.View r9, int r10) {
            r6 = this;
            r2 = r7
            com.apple.android.music.M r2 = (com.apple.android.music.M) r2
            r3 = r8
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            java.lang.Object r7 = r6.f8344a
            r0 = r7
            Q7.e r0 = (Q7.e) r0
            java.lang.Object r6 = r6.f8345b
            r1 = r6
            com.apple.android.music.library2.LibraryMainContentEpoxyController r1 = (com.apple.android.music.library2.LibraryMainContentEpoxyController) r1
            r4 = r9
            r5 = r10
            com.apple.android.music.library2.LibraryMainContentEpoxyController.y(r0, r1, r2, r3, r4, r5)
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r2, java.lang.Object r3, int r4) {
            r1 = this;
            Fa.g r2 = (Fa.g) r2
            Fa.c r3 = (Fa.c) r3
            java.lang.Object r0 = r1.f8344a
            com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r0 = (com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController) r0
            java.lang.Object r1 = r1.f8345b
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController.a(r0, r1, r2, r3, r4)
            return
    }
}
