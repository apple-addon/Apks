package V;

/* JADX INFO: renamed from: V.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2527s implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f23159b;

    public /* synthetic */ C2527s(p506z0.InterfaceC7000t0 r1, int r2) {
            r0 = this;
            r0.f23158a = r2
            r0.f23159b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f23158a
            switch(r0) {
                case 0: goto Lf;
                default: goto L5;
            }
        L5:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.t0 r1 = r1.f23159b
            r1.setValue(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        Lf:
            V.m r0 = new V.m
            z0.t0 r1 = r1.f23159b
            java.lang.Object r1 = r1.getValue()
            oi.l r1 = (p308oi.l) r1
            r0.<init>(r1)
            return r0
    }
}
