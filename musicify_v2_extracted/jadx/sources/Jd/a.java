package Jd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a<T> implements Zh.a<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f9318c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile b f9319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f9320b;

    public static Zh.a a(b bVar) {
        if (bVar instanceof a) {
            return bVar;
        }
        a aVar = new a();
        aVar.f9320b = f9318c;
        aVar.f9319a = bVar;
        return aVar;
    }

    @Override // Zh.a
    public final T get() {
        T t9;
        T t10 = (T) this.f9320b;
        Object obj = f9318c;
        if (t10 != obj) {
            return t10;
        }
        synchronized (this) {
            try {
                t9 = (T) this.f9320b;
                if (t9 == obj) {
                    t9 = this.f9319a.get();
                    Object obj2 = this.f9320b;
                    if (obj2 != obj && obj2 != t9) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj2 + " & " + t9 + ". This is likely due to a circular dependency.");
                    }
                    this.f9320b = t9;
                    this.f9319a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t9;
    }
}
