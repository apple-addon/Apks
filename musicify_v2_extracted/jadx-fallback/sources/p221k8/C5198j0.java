package p221k8;

/* JADX INFO: renamed from: k8.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5198j0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f62390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f62391c;

    public /* synthetic */ C5198j0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f62389a = r2
            r0.f62390b = r1
            r0.f62391c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            int r0 = r2.f62389a
            switch(r0) {
                case 0: goto L13;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r2.f62390b
            oi.l r0 = (p308oi.l) r0
            java.lang.Object r2 = r2.f62391c
            j8.C r2 = (p200j8.C) r2
            r0.invoke(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L13:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r1 = r2.f62390b
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            r1.setValue(r0)
            java.lang.Object r2 = r2.f62391c
            oi.a r2 = (p308oi.a) r2
            r2.invoke()
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
