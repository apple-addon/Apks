package vj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f77915b;

    public /* synthetic */ k(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f77914a = r2
            r0.f77915b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f77914a
            switch(r0) {
                case 0: goto L12;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f77915b
            yi.E r1 = (p503yi.E) r1
            java.lang.Class r1 = r1.g()
            Ji.j r1 = p503yi.i0.a(r1)
            return r1
        L12:
            java.lang.Object r1 = r1.f77915b
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            return r1
    }
}
