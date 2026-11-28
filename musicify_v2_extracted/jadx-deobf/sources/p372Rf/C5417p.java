package p372Rf;

/* JADX INFO: renamed from: Rf.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5417p implements InterfaceC5420s {

    /* JADX INFO: renamed from: c */
    public static final Object f18526c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC5418q f18527a;

    /* JADX INFO: renamed from: b */
    public volatile Object f18528b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static C5417p m8045a(InterfaceC5418q interfaceC5418q) {
        if (interfaceC5418q instanceof C5417p) {
            return (C5417p) interfaceC5418q;
        }
        C5417p c5417p = new C5417p();
        c5417p.f18528b = f18526c;
        c5417p.f18527a = interfaceC5418q;
        return c5417p;
    }

    @Override // p372Rf.InterfaceC5420s
    /* JADX INFO: renamed from: o */
    public final Object mo1280o() {
        Object obj = this.f18528b;
        Object obj2 = f18526c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                Object obj3 = this.f18528b;
                if (obj3 != obj2) {
                    return obj3;
                }
                Object objMo1280o = this.f18527a.mo1280o();
                Object obj4 = this.f18528b;
                if (obj4 != obj2 && obj4 != objMo1280o) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + objMo1280o + ". This is likely due to a circular dependency.");
                }
                this.f18528b = objMo1280o;
                this.f18527a = null;
                return objMo1280o;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
