package p448w2;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d<T> extends c<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f80198c;

    public d(int i10) {
        super(i10);
        this.f80198c = new Object();
    }

    @Override // p448w2.c
    public final T a() {
        T t9;
        synchronized (this.f80198c) {
            t9 = (T) super.a();
        }
        return t9;
    }

    @Override // p448w2.c
    public final boolean b(T instance) {
        boolean zB;
        l.g(instance, "instance");
        synchronized (this.f80198c) {
            zB = super.b(instance);
        }
        return zB;
    }
}
