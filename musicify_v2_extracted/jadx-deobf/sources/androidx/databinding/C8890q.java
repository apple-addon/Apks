package androidx.databinding;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: androidx.databinding.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8890q<T> extends WeakReference<ViewDataBinding> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8883l<T> f31054a;

    /* JADX INFO: renamed from: b */
    public final int f31055b;

    /* JADX INFO: renamed from: c */
    public T f31056c;

    public C8890q(ViewDataBinding viewDataBinding, int i10, InterfaceC8883l<T> interfaceC8883l, ReferenceQueue<ViewDataBinding> referenceQueue) {
        super(viewDataBinding, referenceQueue);
        this.f31055b = i10;
        this.f31054a = interfaceC8883l;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11720a() {
        boolean z10;
        T t9 = this.f31056c;
        if (t9 != null) {
            this.f31054a.removeListener(t9);
            z10 = true;
        } else {
            z10 = false;
        }
        this.f31056c = null;
        return z10;
    }
}
