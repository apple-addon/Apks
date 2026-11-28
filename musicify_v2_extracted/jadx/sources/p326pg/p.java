package p326pg;

import Pg.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p<T> implements b<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f68594c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f68595a = f68594c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile b<T> f68596b;

    public p(b<T> bVar) {
        this.f68596b = bVar;
    }

    @Override // Pg.b
    public final T get() {
        T t9;
        T t10 = (T) this.f68595a;
        Object obj = f68594c;
        if (t10 != obj) {
            return t10;
        }
        synchronized (this) {
            try {
                t9 = (T) this.f68595a;
                if (t9 == obj) {
                    t9 = this.f68596b.get();
                    this.f68595a = t9;
                    this.f68596b = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t9;
    }
}
