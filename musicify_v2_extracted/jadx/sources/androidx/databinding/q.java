package androidx.databinding;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q<T> extends WeakReference<ViewDataBinding> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l<T> f30600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T f30602c;

    public q(ViewDataBinding viewDataBinding, int i10, l<T> lVar, ReferenceQueue<ViewDataBinding> referenceQueue) {
        super(viewDataBinding, referenceQueue);
        this.f30601b = i10;
        this.f30600a = lVar;
    }

    public final boolean a() {
        boolean z10;
        T t9 = this.f30602c;
        if (t9 != null) {
            this.f30600a.removeListener(t9);
            z10 = true;
        } else {
            z10 = false;
        }
        this.f30602c = null;
        return z10;
    }
}
