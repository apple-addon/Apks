package R1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.n implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f16423b;

    public /* synthetic */ r(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f16422a = r2
            r0.f16423b = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f16422a
            switch(r0) {
                case 0: goto Le;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f16423b
            h1.g r1 = (p154h1.g) r1
            Nj.G r1 = r1.r2()
            return r1
        Le:
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            java.lang.Object r1 = r1.f16423b
            R1.s r1 = (R1.s) r1
            T extends android.view.View r1 = r1.f16424g0
            r1.saveHierarchyState(r0)
            return r0
    }
}
