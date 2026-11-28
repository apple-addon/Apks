package p221k8;

/* JADX INFO: renamed from: k8.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5187f1 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f62362b;

    public /* synthetic */ C5187f1(p506z0.InterfaceC7000t0 r1, int r2) {
            r0 = this;
            r0.f62361a = r2
            r0.f62362b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f62361a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            z0.t0 r1 = r1.f62362b
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r1.booleanValue()
            return r1
        L11:
            z0.t0 r1 = r1.f62362b
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
