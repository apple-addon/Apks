package Rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f18289c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile q f18290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f18291b;

    /* JADX WARN: Multi-variable type inference failed */
    public static p a(q qVar) {
        if (qVar instanceof p) {
            return (p) qVar;
        }
        p pVar = new p();
        pVar.f18291b = f18289c;
        pVar.f18290a = qVar;
        return pVar;
    }

    @Override // Rf.s
    public final Object o() {
        Object obj = this.f18291b;
        Object obj2 = f18289c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                Object obj3 = this.f18291b;
                if (obj3 != obj2) {
                    return obj3;
                }
                Object objO = this.f18290a.o();
                Object obj4 = this.f18291b;
                if (obj4 != obj2 && obj4 != objO) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + objO + ". This is likely due to a circular dependency.");
                }
                this.f18291b = objO;
                this.f18290a = null;
                return objO;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
