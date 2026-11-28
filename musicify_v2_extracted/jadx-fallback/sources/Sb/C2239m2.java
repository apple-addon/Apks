package Sb;

/* JADX INFO: renamed from: Sb.m2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2239m2 implements p308oi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20315b;

    public /* synthetic */ C2239m2(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f20314a = r2
            r0.f20315b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3, java.lang.Object r4) {
            r1 = this;
            int r0 = r1.f20314a
            switch(r0) {
                case 0: goto L30;
                default: goto L5;
            }
        L5:
            U.d r2 = (U.InterfaceC2404d) r2
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.String r0 = "$this$item"
            kotlin.jvm.internal.l.g(r2, r0)
            r2 = r4 & 17
            r4 = 16
            if (r2 != r4) goto L25
            boolean r2 = r3.j()
            if (r2 != 0) goto L21
            goto L25
        L21:
            r3.I()
            goto L2d
        L25:
            java.lang.Object r1 = r1.f20315b
            j8.C r1 = (p200j8.C) r1
            r2 = 0
            p221k8.A1.a(r1, r3, r2)
        L2d:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L30:
            U.d r2 = (U.InterfaceC2404d) r2
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.String r0 = "$this$item"
            kotlin.jvm.internal.l.g(r2, r0)
            r2 = r4 & 17
            r4 = 16
            if (r2 != r4) goto L50
            boolean r2 = r3.j()
            if (r2 != 0) goto L4c
            goto L50
        L4c:
            r3.I()
            goto L5c
        L50:
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r1 = r1.f20315b
            H0.h r1 = (H0.h) r1
            r1.invoke(r3, r2)
        L5c:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
