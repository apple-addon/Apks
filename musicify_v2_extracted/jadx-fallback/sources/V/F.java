package V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f22984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f22985c;

    public /* synthetic */ F(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f22983a = r2
            r0.f22984b = r1
            r0.f22985c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r13) {
            r12 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            java.lang.Object r3 = r12.f22985c
            java.lang.Object r4 = r12.f22984b
            int r12 = r12.f22983a
            switch(r12) {
                case 0: goto L124;
                case 1: goto Lce;
                case 2: goto L49;
                case 3: goto L18;
                default: goto Lc;
            }
        Lc:
            j8.C r13 = (p200j8.C) r13
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$b r4 = (com.apple.android.music.concerts.ConcertHubLocationPickerFragment.b) r4
            oi.a r3 = (p308oi.a) r3
            r4.invoke(r13, r3)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L18:
            z0.S r13 = (p506z0.S) r13
            java.lang.String r12 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r13, r12)
            z0.t0 r4 = (p506z0.InterfaceC7000t0) r4
            java.lang.Object r12 = r4.getValue()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            N8.q r3 = (N8.q) r3
            if (r12 == 0) goto L40
            kotlin.Pair r12 = new kotlin.Pair
            java.lang.String r13 = "pageDisplayType"
            java.lang.String r0 = "cardView"
            r12.<init>(r13, r0)
            java.util.Map r12 = p042bi.G.o(r12)
            com.apple.android.music.metrics.c.i(r3, r12)
            goto L43
        L40:
            com.apple.android.music.metrics.c.i(r3, r2)
        L43:
            k8.W r12 = new k8.W
            r12.<init>()
            return r12
        L49:
            U.E r13 = (U.E) r13
            int r12 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            java.lang.String r12 = "$this$AlbumPageContent"
            kotlin.jvm.internal.l.g(r13, r12)
            Ba.f0 r9 = new Ba.f0
            com.apple.android.music.collection2.fragment.AlbumPageFragment r3 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r3
            r12 = 3
            r9.<init>(r3, r12)
            com.apple.android.music.collection2.fragment.k r10 = new com.apple.android.music.collection2.fragment.k
            r10.<init>(r3)
            com.apple.android.music.collection2.fragment.l r11 = new com.apple.android.music.collection2.fragment.l
            r11.<init>(r3)
            java.util.List r4 = (java.util.List) r4
            java.lang.String r12 = "sortedViews"
            kotlin.jvm.internal.l.g(r4, r12)
            boolean r12 = r4.isEmpty()
            if (r12 == 0) goto L72
            goto Lcb
        L72:
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r12 = r4.iterator()
        L7d:
            boolean r3 = r12.hasNext()
            if (r3 == 0) goto L96
            java.lang.Object r3 = r12.next()
            r4 = r3
            C7.a r4 = (C7.a) r4
            java.util.ArrayList r4 = r4.f1917c
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L7d
            r8.add(r3)
            goto L7d
        L96:
            java.util.Iterator r12 = r8.iterator()
            r7 = r1
        L9b:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto Lcb
            java.lang.Object r1 = r12.next()
            int r3 = r7 + 1
            if (r7 < 0) goto Lc7
            r6 = r1
            C7.a r6 = (C7.a) r6
            java.lang.String r1 = r6.f1915a
            java.lang.String r4 = "related:"
            java.lang.String r1 = A.b.e(r4, r1)
            x7.b r5 = new x7.b
            r5.<init>(r6, r7, r8, r9, r10, r11)
            H0.h r4 = new H0.h
            r6 = 505757050(0x1e253d7a, float:8.74774E-21)
            r4.<init>(r6, r5, r0)
            r5 = 2
            U.E.f(r13, r1, r4, r5)
            r7 = r3
            goto L9b
        Lc7:
            p042bi.o.z()
            throw r2
        Lcb:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        Lce:
            X0.g r13 = (X0.g) r13
            java.lang.String r12 = "$this$colorBlob"
            kotlin.jvm.internal.l.g(r13, r12)
            kotlin.Pair r4 = (kotlin.Pair) r4
            java.lang.Object r12 = r4.getFirst()
            java.lang.Number r12 = (java.lang.Number) r12
            float r12 = r12.floatValue()
            r0 = -1100585370(0xffffffffbe666666, float:-0.225)
            float r12 = r12 * r0
            java.lang.Object r0 = r4.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            r1 = -1095552205(0xffffffffbeb33333, float:-0.35)
            float r0 = r0 * r1
            java.lang.Object r1 = r4.getSecond()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            Ta.f r3 = (Ta.C2381f) r3
            Ta.b r2 = r3.f21290c
            kotlin.Pair r2 = r2.b()
            java.lang.Object r2 = r2.getSecond()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            float r2 = -r2
            float r1 = r1 * r2
            float r1 = r1 + r0
            r13.a(r12, r1)
            long r0 = r13.t()
            r12 = 1067450368(0x3fa00000, float:1.25)
            r2 = 1060320051(0x3f333333, float:0.7)
            r13.b(r12, r2, r0)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L124:
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r6 = r13.intValue()
            V.B r4 = (V.B) r4
            V.S r12 = r4.f23041e
            int r8 = r12.e(r6)
            long r10 = r4.a(r1, r8)
            r5 = r3
            V.A r5 = (V.A) r5
            int r9 = r5.f22968d
            r7 = 0
            V.I r12 = r5.C(r6, r7, r8, r9, r10)
            return r12
    }
}
