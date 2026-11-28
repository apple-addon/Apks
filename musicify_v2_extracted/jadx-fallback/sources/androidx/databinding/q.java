package androidx.databinding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q<T> extends java.lang.ref.WeakReference<androidx.databinding.ViewDataBinding> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.databinding.l<T> f30600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T f30602c;

    public q(androidx.databinding.ViewDataBinding r1, int r2, androidx.databinding.l<T> r3, java.lang.ref.ReferenceQueue<androidx.databinding.ViewDataBinding> r4) {
            r0 = this;
            r0.<init>(r1, r4)
            r0.f30601b = r2
            r0.f30600a = r3
            return
    }

    public final boolean a() {
            r2 = this;
            T r0 = r2.f30602c
            if (r0 == 0) goto Lb
            androidx.databinding.l<T> r1 = r2.f30600a
            r1.removeListener(r0)
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            r1 = 0
            r2.f30602c = r1
            return r0
    }
}
