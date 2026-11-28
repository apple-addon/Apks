package O;

/* JADX INFO: renamed from: O.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1785y implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14318d;

    public /* synthetic */ C1785y(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f14315a = r4
            r0.f14316b = r1
            r0.f14317c = r2
            r0.f14318d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r9 = this;
            int r0 = r9.f14315a
            switch(r0) {
                case 0: goto L16;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r9.f14317c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r9.f14318d
            com.apple.android.music.mli.MLIViewModel r1 = (com.apple.android.music.mli.MLIViewModel) r1
            java.lang.Object r9 = r9.f14316b
            java.lang.ref.WeakReference r9 = (java.lang.ref.WeakReference) r9
            kotlin.Unit r9 = com.apple.android.music.mli.MLIViewModel.a(r9, r0, r1)
            return r9
        L16:
            java.lang.Object r0 = r9.f14316b
            r1 = r0
            O.w r1 = (O.C1781w) r1
            O.s r0 = r1.f14281V
        L1d:
            B0.c<O.w$a> r2 = r0.f14231a
            int r3 = r2.f757c
            r8 = 1
            if (r3 == 0) goto L60
            if (r3 == 0) goto L58
            int r3 = r3 + (-1)
            T[] r2 = r2.f755a
            r2 = r2[r3]
            O.w$a r2 = (O.C1781w.a) r2
            Y.h$a$a r2 = r2.f14285a
            java.lang.Object r2 = r2.invoke()
            U0.d r2 = (U0.d) r2
            if (r2 != 0) goto L3a
            r2 = r8
            goto L43
        L3a:
            r3 = 0
            r5 = 0
            r7 = 3
            boolean r2 = O.C1781w.s2(r1, r2, r3, r5, r7)
        L43:
            if (r2 == 0) goto L60
            B0.c<O.w$a> r2 = r0.f14231a
            int r3 = r2.f757c
            int r3 = r3 - r8
            java.lang.Object r2 = r2.t(r3)
            O.w$a r2 = (O.C1781w.a) r2
            Nj.l r2 = r2.f14286b
            kotlin.Unit r3 = kotlin.Unit.f62964a
            r2.resumeWith(r3)
            goto L1d
        L58:
            java.util.NoSuchElementException r9 = new java.util.NoSuchElementException
            java.lang.String r0 = "MutableVector is empty."
            r9.<init>(r0)
            throw r9
        L60:
            boolean r0 = r1.f14282W
            if (r0 == 0) goto L81
            F7.m r0 = r1.f14280U
            java.lang.Object r0 = r0.invoke()
            r2 = r0
            U0.d r2 = (U0.d) r2
            r0 = 0
            if (r2 == 0) goto L7c
            r3 = 0
            r5 = 0
            r7 = 3
            boolean r2 = O.C1781w.s2(r1, r2, r3, r5, r7)
            if (r2 != r8) goto L7c
            goto L7d
        L7c:
            r8 = r0
        L7d:
            if (r8 == 0) goto L81
            r1.f14282W = r0
        L81:
            r2 = 0
            java.lang.Object r0 = r9.f14318d
            O.t r0 = (O.InterfaceC1775t) r0
            float r0 = O.C1781w.r2(r1, r0, r2)
            java.lang.Object r9 = r9.f14317c
            O.B1 r9 = (O.B1) r9
            r9.f13711e = r0
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
