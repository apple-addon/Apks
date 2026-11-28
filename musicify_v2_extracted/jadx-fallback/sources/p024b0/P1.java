package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P1 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34342d;

    public /* synthetic */ P1(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f34339a = r4
            r0.f34340b = r1
            r0.f34341c = r2
            r0.f34342d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            java.lang.Object r0 = r3.f34342d
            java.lang.Object r1 = r3.f34341c
            java.lang.Object r2 = r3.f34340b
            int r3 = r3.f34339a
            switch(r3) {
                case 0: goto L45;
                case 1: goto L2d;
                case 2: goto L21;
                default: goto Lb;
            }
        Lb:
            d1.a r2 = (p069d1.a) r2
            r3 = 0
            r2.a(r3)
            la.M1 r1 = (p242la.M1) r1
            Ta.V r1 = r1.f63648e
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.util.List r0 = (java.util.List) r0
            r1.invoke(r3, r0)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L21:
            oi.p r2 = (p308oi.p) r2
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r0 = (java.lang.String) r0
            r2.invoke(r1, r0)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L2d:
            int r3 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            com.apple.android.music.collection2.fragment.AlbumPageFragment r2 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r2
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r3 = r2.y1()
            k7.d r3 = r3.getClassicalHelper()
            k7.c r2 = p220k7.c.BUTTON
            android.content.Context r1 = (android.content.Context) r1
            java.lang.String r0 = (java.lang.String) r0
            r3.e(r1, r0, r2)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L45:
            p1.g1 r0 = (p312p1.g1) r0
            z1.c$d r1 = (p507z1.C7015c.d) r1
            T r3 = r1.f86357a
            z1.o r3 = (p507z1.AbstractC7027o) r3
            b0.T1 r2 = (p024b0.T1) r2
            r2.getClass()
            boolean r1 = r3 instanceof p507z1.AbstractC7027o.b
            if (r1 == 0) goto L69
            r1 = r3
            z1.o$b r1 = (p507z1.AbstractC7027o.b) r1
            z1.p r1 = r1.f86389c
            if (r1 == 0) goto L61
            r1.a(r3)
            goto L77
        L61:
            z1.o$b r3 = (p507z1.AbstractC7027o.b) r3     // Catch: java.lang.IllegalArgumentException -> L77
            java.lang.String r3 = r3.f86387a     // Catch: java.lang.IllegalArgumentException -> L77
            r0.a(r3)     // Catch: java.lang.IllegalArgumentException -> L77
            goto L77
        L69:
            boolean r0 = r3 instanceof p507z1.AbstractC7027o.a
            if (r0 == 0) goto L77
            r0 = r3
            z1.o$a r0 = (p507z1.AbstractC7027o.a) r0
            z1.p r0 = r0.f86386c
            if (r0 == 0) goto L77
            r0.a(r3)
        L77:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
