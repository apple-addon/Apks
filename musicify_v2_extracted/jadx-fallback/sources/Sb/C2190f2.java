package Sb;

/* JADX INFO: renamed from: Sb.f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2190f2 implements p308oi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20154b;

    public /* synthetic */ C2190f2(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f20153a = r2
            r0.f20154b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4, java.lang.Object r5) {
            r2 = this;
            int r0 = r2.f20153a
            switch(r0) {
                case 0: goto L38;
                default: goto L5;
            }
        L5:
            V0.y r3 = (V0.C2558y) r3
            long r0 = r3.f23313a
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r5 = (java.lang.Number) r5
            int r3 = r5.intValue()
            r5 = r3 & 17
            r0 = 16
            r1 = 1
            if (r5 == r0) goto L1a
            r5 = r1
            goto L1b
        L1a:
            r5 = 0
        L1b:
            r3 = r3 & r1
            boolean r3 = r4.s(r3, r5)
            if (r3 == 0) goto L32
            g0.B r3 = p132g0.B.f58386a
            java.lang.Object r2 = r2.f20154b
            android.app.RemoteAction r2 = (android.app.RemoteAction) r2
            android.graphics.drawable.Icon r2 = r2.getIcon()
            r5 = 48
            r3.b(r2, r4, r5)
            goto L35
        L32:
            r4.I()
        L35:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L38:
            U.d r3 = (U.InterfaceC2404d) r3
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            java.lang.String r0 = "$this$item"
            kotlin.jvm.internal.l.g(r3, r0)
            r3 = r5 & 17
            r5 = 16
            if (r3 != r5) goto L58
            boolean r3 = r4.j()
            if (r3 != 0) goto L54
            goto L58
        L54:
            r4.I()
            goto L64
        L58:
            r3 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r2 = r2.f20154b
            H0.h r2 = (H0.h) r2
            r2.invoke(r4, r3)
        L64:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
