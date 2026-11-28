package p205Jd;

import p535Zh.InterfaceC8343a;

/* JADX INFO: renamed from: Jd.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2863a<T> implements InterfaceC8343a<T> {

    /* JADX INFO: renamed from: c */
    public static final Object f9430c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC2864b f9431a;

    /* JADX INFO: renamed from: b */
    public volatile Object f9432b;

    /* JADX INFO: renamed from: a */
    public static InterfaceC8343a m4711a(InterfaceC2864b interfaceC2864b) {
        if (interfaceC2864b instanceof C2863a) {
            return interfaceC2864b;
        }
        C2863a c2863a = new C2863a();
        c2863a.f9432b = f9430c;
        c2863a.f9431a = interfaceC2864b;
        return c2863a;
    }

    @Override // p535Zh.InterfaceC8343a
    public final T get() {
        T t9;
        T t10 = (T) this.f9432b;
        Object obj = f9430c;
        if (t10 != obj) {
            return t10;
        }
        synchronized (this) {
            try {
                t9 = (T) this.f9432b;
                if (t9 == obj) {
                    t9 = this.f9431a.get();
                    Object obj2 = this.f9432b;
                    if (obj2 != obj && obj2 != t9) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj2 + " & " + t9 + ". This is likely due to a circular dependency.");
                    }
                    this.f9432b = t9;
                    this.f9431a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t9;
    }
}
