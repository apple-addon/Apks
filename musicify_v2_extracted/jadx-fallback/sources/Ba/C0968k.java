package Ba;

/* JADX INFO: renamed from: Ba.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0968k implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f1154b;

    public /* synthetic */ C0968k(p506z0.InterfaceC7000t0 r1, int r2) {
            r0 = this;
            r0.f1153a = r2
            r0.f1154b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f1153a
            switch(r0) {
                case 0: goto L1f;
                default: goto L5;
            }
        L5:
            z0.t0 r1 = r1.f1154b
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            int r1 = r1.length()
            if (r1 <= 0) goto L15
            r1 = 1
            goto L16
        L15:
            r1 = 0
        L16:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            z0.C0 r1 = C4.f.h(r1)
            return r1
        L1f:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.t0 r1 = r1.f1154b
            r1.setValue(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
