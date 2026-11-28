package p057cb;

/* JADX INFO: renamed from: cb.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C3159e0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f36973b;

    public /* synthetic */ C3159e0(p506z0.InterfaceC7000t0 r1, int r2) {
            r0 = this;
            r0.f36972a = r2
            r0.f36973b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f36972a
            switch(r0) {
                case 0: goto L20;
                default: goto L5;
            }
        L5:
            z0.t0 r1 = r1.f36973b
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r0 = 1
            if (r1 == 0) goto L19
            int r1 = r1.length()
            if (r1 != 0) goto L17
            goto L19
        L17:
            r1 = 0
            goto L1a
        L19:
            r1 = r0
        L1a:
            r1 = r1 ^ r0
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
        L20:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            z0.t0 r1 = r1.f36973b
            r1.setValue(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
