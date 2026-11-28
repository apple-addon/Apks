package J4;

/* JADX INFO: renamed from: J4.x2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1486x2 implements J4.G2.e, J4.i4.f, com.airbnb.epoxy.e0, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9103b;

    public /* synthetic */ C1486x2(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.f9102a = r1
            r0.f9103b = r2
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r5) {
            r4 = this;
            java.util.Map r5 = (java.util.Map) r5
            r0 = 0
        L3:
            java.lang.Object r1 = r4.f9102a
            Z6.c r1 = (Z6.c) r1
            int r2 = r1.getItemCount()
            if (r0 >= r2) goto L3d
            com.apple.android.music.model.CollectionItemView r1 = r1.getItemAtIndex(r0)
            java.lang.String r2 = r1.getId()
            boolean r2 = r5.containsKey(r2)
            if (r2 == 0) goto L3a
            java.lang.String r2 = r1.getId()
            java.lang.Object r2 = r5.get(r2)
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            java.lang.String r3 = r2.getImageUrl()
            r1.setImageUrl(r3)
            java.lang.String r2 = r2.getTitle()
            r1.setTitle(r2)
            java.lang.Object r1 = r4.f9103b
            Z6.d r1 = (Z6.d) r1
            r1.h(r0)
        L3a:
            int r0 = r0 + 1
            goto L3
        L3d:
            return
    }

    @Override // J4.G2.e
    public void c(J4.C1452q2.d r2, int r3) {
            r1 = this;
            java.lang.Object r0 = r1.f9103b
            z3.F$a r0 = (z3.F.a) r0
            java.lang.Object r1 = r1.f9102a
            J4.s4 r1 = (J4.s4) r1
            r2.d(r3, r1, r0)
            return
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
            java.lang.Object r0 = r1.f9102a
            J4.i4$f r0 = (J4.i4.f) r0
            java.lang.Object r4 = r0.g(r2, r3, r4)
            Zf.q r4 = (Zf.q) r4
            J4.a4 r0 = new J4.a4
            java.lang.Object r1 = r1.f9103b
            J4.i4$d r1 = (J4.i4.d) r1
            r0.<init>(r2, r3, r1)
            Zf.v r1 = C3.d0.d0(r4, r0)
            return r1
    }

    @Override // com.airbnb.epoxy.e0
    public void i(com.airbnb.epoxy.AbstractC3245w r7, java.lang.Object r8, android.view.View r9, int r10) {
            r6 = this;
            r2 = r7
            com.apple.android.music.n r2 = (com.apple.android.music.C3830n) r2
            r3 = r8
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            java.lang.Object r7 = r6.f9102a
            r0 = r7
            Q7.e r0 = (Q7.e) r0
            java.lang.Object r6 = r6.f9103b
            r1 = r6
            com.apple.android.music.library2.LibraryMainContentEpoxyController r1 = (com.apple.android.music.library2.LibraryMainContentEpoxyController) r1
            r4 = r9
            r5 = r10
            com.apple.android.music.library2.LibraryMainContentEpoxyController.t(r0, r1, r2, r3, r4, r5)
            return
    }
}
