package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final O2.j f31536a = new O2.j();

    public static final p413u3.a a(b0 b0Var) {
        p413u3.a aVar;
        kotlin.jvm.internal.l.g(b0Var, "<this>");
        synchronized (f31536a) {
            aVar = (p413u3.a) b0Var.getCloseable("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (aVar == null) {
                p108ei.e eVarZ0 = p108ei.f.f57341a;
                try {
                    Xj.c cVar = Nj.Y.f13596a;
                    eVarZ0 = Uj.q.f22955a.z0();
                } catch (p020ai.o | IllegalStateException unused) {
                }
                p413u3.a aVar2 = new p413u3.a(eVarZ0.plus(Gj.p.c()));
                b0Var.addCloseable("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", aVar2);
                aVar = aVar2;
            }
        }
        return aVar;
    }
}
