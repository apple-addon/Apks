package p922w2;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: w2.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24289d<T> extends C24288c<T> {

    /* JADX INFO: renamed from: c */
    public final Object f82025c;

    public C24289d(int i10) {
        super(i10);
        this.f82025c = new Object();
    }

    @Override // p922w2.C24288c
    /* JADX INFO: renamed from: a */
    public final T mo30512a() {
        T t9;
        synchronized (this.f82025c) {
            t9 = (T) super.mo30512a();
        }
        return t9;
    }

    @Override // p922w2.C24288c
    /* JADX INFO: renamed from: b */
    public final boolean mo30513b(T instance) {
        boolean zMo30513b;
        C19981l.m26525g(instance, "instance");
        synchronized (this.f82025c) {
            zMo30513b = super.mo30513b(instance);
        }
        return zMo30513b;
    }
}
