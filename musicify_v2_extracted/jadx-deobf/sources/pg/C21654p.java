package pg;

import p331Pg.InterfaceC4662b;

/* JADX INFO: renamed from: pg.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C21654p<T> implements InterfaceC4662b<T> {

    /* JADX INFO: renamed from: c */
    public static final Object f70285c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile Object f70286a = f70285c;

    /* JADX INFO: renamed from: b */
    public volatile InterfaceC4662b<T> f70287b;

    public C21654p(InterfaceC4662b<T> interfaceC4662b) {
        this.f70287b = interfaceC4662b;
    }

    @Override // p331Pg.InterfaceC4662b
    public final T get() {
        T t9;
        T t10 = (T) this.f70286a;
        Object obj = f70285c;
        if (t10 != obj) {
            return t10;
        }
        synchronized (this) {
            try {
                t9 = (T) this.f70286a;
                if (t9 == obj) {
                    t9 = this.f70287b.get();
                    this.f70286a = t9;
                    this.f70287b = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t9;
    }
}
