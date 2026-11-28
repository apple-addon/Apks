package p622ed;

import p315P0.C4569o;

/* JADX INFO: renamed from: ed.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18273f implements InterfaceC18274g<Object> {

    /* JADX INFO: renamed from: a */
    public volatile Object f58747a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC18274g f58748b;

    public C18273f(InterfaceC18274g interfaceC18274g) {
        this.f58748b = interfaceC18274g;
    }

    @Override // p622ed.InterfaceC18274g
    public final Object get() {
        if (this.f58747a == null) {
            synchronized (this) {
                try {
                    if (this.f58747a == null) {
                        Object obj = this.f58748b.get();
                        C4569o.m6867h(obj, "Argument must not be null");
                        this.f58747a = obj;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f58747a;
    }
}
