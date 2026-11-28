package Vb;

/* JADX INFO: renamed from: Vb.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2565b0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f23862b;

    public /* synthetic */ C2565b0(p506z0.InterfaceC7000t0 r1, int r2) {
            r0 = this;
            r0.f23861a = r2
            r0.f23862b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f23861a
            switch(r0) {
                case 0: goto L23;
                case 1: goto L14;
                default: goto L5;
            }
        L5:
            U0.d r2 = (U0.d) r2
            java.lang.String r0 = "bounds"
            kotlin.jvm.internal.l.g(r2, r0)
            z0.t0 r1 = r1.f23862b
            r1.setValue(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L14:
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            z0.t0 r1 = r1.f23862b
            r1.setValue(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L23:
            Y5.b$b$b r2 = (Y5.b.AbstractC0289b.C0290b) r2
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            z0.t0 r1 = r1.f23862b
            r1.setValue(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
