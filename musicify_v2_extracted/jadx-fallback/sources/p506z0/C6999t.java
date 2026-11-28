package p506z0;

/* JADX INFO: renamed from: z0.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6999t implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0.o f86182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.o1 f86183b;

    public /* synthetic */ C6999t(H0.o r1, p506z0.o1 r2) {
            r0 = this;
            r0.<init>()
            r0.f86182a = r1
            r0.f86183b = r2
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            boolean r0 = r4 instanceof p506z0.InterfaceC6980j
            H0.o r1 = r2.f86182a
            if (r0 == 0) goto L14
            z0.j r4 = (p506z0.InterfaceC6980j) r4
            B0.c<java.lang.Object> r2 = r1.f5958f
            r2.e(r4)
            goto L33
        L14:
            boolean r0 = r4 instanceof p506z0.C6973g1
            if (r0 != 0) goto L33
            boolean r0 = r4 instanceof p506z0.C6964d1
            z0.o1 r2 = r2.f86183b
            if (r0 == 0) goto L27
            p506z0.C7001u.e(r2, r3, r4)
            z0.d1 r4 = (p506z0.C6964d1) r4
            r1.e(r4)
            goto L33
        L27:
            boolean r0 = r4 instanceof p506z0.S0
            if (r0 == 0) goto L33
            p506z0.C7001u.e(r2, r3, r4)
            z0.S0 r4 = (p506z0.S0) r4
            r4.d()
        L33:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
