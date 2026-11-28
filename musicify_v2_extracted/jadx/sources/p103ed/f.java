package p103ed;

import P0.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements g<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f57230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f57231b;

    public f(g gVar) {
        this.f57231b = gVar;
    }

    @Override // p103ed.g
    public final Object get() {
        if (this.f57230a == null) {
            synchronized (this) {
                try {
                    if (this.f57230a == null) {
                        Object obj = this.f57231b.get();
                        o.h(obj, "Argument must not be null");
                        this.f57230a = obj;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f57230a;
    }
}
