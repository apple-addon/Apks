package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18640b;

    public /* synthetic */ O(p200j8.C r1, int r2) {
            r0 = this;
            r2 = 2
            r0.f18639a = r2
            r0.<init>()
            r0.f18640b = r1
            return
    }

    public /* synthetic */ O(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f18639a = r2
            r0.f18640b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            int r0 = r3.f18639a
            switch(r0) {
                case 0: goto L45;
                case 1: goto L2e;
                case 2: goto L18;
                default: goto L5;
            }
        L5:
            com.apple.android.music.storeapi.model.Bag r4 = (com.apple.android.music.storeapi.model.Bag) r4
            android.content.Context r5 = (android.content.Context) r5
            java.lang.String r5 = "<unused var>"
            kotlin.jvm.internal.l.g(r4, r5)
            java.lang.Object r3 = r3.f18640b
            w9.Q r3 = (p455w9.Q) r3
            r3.G0()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L18:
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.getClass()
            r5 = 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r5)
            java.lang.Object r3 = r3.f18640b
            j8.C r3 = (p200j8.C) r3
            p221k8.A1.a(r3, r4, r5)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L2e:
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.getClass()
            r5 = 666084174(0x27b3a34e, float:4.9859536E-15)
            r4.P(r5)
            java.lang.Object r3 = r3.f18640b
            e0.d r3 = (p090e0.d) r3
            java.lang.String r3 = r3.f57067b
            r4.J()
            return r3
        L45:
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r0 = r5 & 3
            r1 = 2
            r2 = 1
            if (r0 == r1) goto L55
            r0 = r2
            goto L56
        L55:
            r0 = 0
        L56:
            r5 = r5 & r2
            boolean r5 = r4.s(r5, r0)
            if (r5 == 0) goto L6c
            S.d0 r5 = S.C2055d0.f18729a
            r0 = 6
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r3 = r3.f18640b
            H0.h r3 = (H0.h) r3
            r3.invoke(r5, r4, r0)
            goto L6f
        L6c:
            r4.I()
        L6f:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
