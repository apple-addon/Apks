package Xh;

import Rh.f;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p522zh.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b<T> extends d<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a[] f26408c = new a[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a[] f26409d = new a[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<a<T>[]> f26410a = new AtomicReference<>(f26409d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Throwable f26411b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicBoolean implements Ah.b {
        private static final long serialVersionUID = 3562861878281475070L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k<? super T> f26412a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b<T> f26413b;

        public a(k<? super T> kVar, b<T> bVar) {
            this.f26412a = kVar;
            this.f26413b = bVar;
        }

        @Override // Ah.b
        public final void dispose() {
            if (compareAndSet(false, true)) {
                this.f26413b.q(this);
            }
        }

        @Override // Ah.b
        public final boolean e() {
            return get();
        }
    }

    @Override // p522zh.k
    public final void a(Ah.b bVar) {
        if (this.f26410a.get() == f26408c) {
            bVar.dispose();
        }
    }

    @Override // p522zh.k
    public final void b() {
        AtomicReference<a<T>[]> atomicReference = this.f26410a;
        a<T>[] aVarArr = atomicReference.get();
        a<T>[] aVarArr2 = f26408c;
        if (aVarArr == aVarArr2) {
            return;
        }
        a<T>[] andSet = atomicReference.getAndSet(aVarArr2);
        for (a<T> aVar : andSet) {
            if (!aVar.get()) {
                aVar.f26412a.b();
            }
        }
    }

    @Override // p522zh.k
    public final void c(T t9) {
        f.b(t9, "onNext called with a null value.");
        for (a<T> aVar : this.f26410a.get()) {
            if (!aVar.get()) {
                aVar.f26412a.c(t9);
            }
        }
    }

    @Override // p522zh.i
    public final void k(k<? super T> kVar) {
        a<T> aVar = new a<>(kVar, this);
        kVar.a(aVar);
        while (true) {
            AtomicReference<a<T>[]> atomicReference = this.f26410a;
            a<T>[] aVarArr = atomicReference.get();
            if (aVarArr == f26408c) {
                Throwable th2 = this.f26411b;
                if (th2 != null) {
                    kVar.onError(th2);
                    return;
                } else {
                    kVar.b();
                    return;
                }
            }
            int length = aVarArr.length;
            a<T>[] aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
            do {
                if (atomicReference.compareAndSet(aVarArr, aVarArr2)) {
                    if (aVar.get()) {
                        q(aVar);
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == aVarArr);
        }
    }

    @Override // p522zh.k
    public final void onError(Throwable th2) {
        f.b(th2, "onError called with a null Throwable.");
        AtomicReference<a<T>[]> atomicReference = this.f26410a;
        a<T>[] aVarArr = atomicReference.get();
        a<T>[] aVarArr2 = f26408c;
        if (aVarArr == aVarArr2) {
            Vh.a.a(th2);
            return;
        }
        this.f26411b = th2;
        for (a<T> aVar : atomicReference.getAndSet(aVarArr2)) {
            if (aVar.get()) {
                Vh.a.a(th2);
            } else {
                aVar.f26412a.onError(th2);
            }
        }
    }

    public final boolean p() {
        return this.f26410a.get().length != 0;
    }

    public final void q(a<T> aVar) {
        a<T>[] aVarArr;
        while (true) {
            AtomicReference<a<T>[]> atomicReference = this.f26410a;
            a<T>[] aVarArr2 = atomicReference.get();
            if (aVarArr2 == f26408c || aVarArr2 == (aVarArr = f26409d)) {
                return;
            }
            int length = aVarArr2.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                } else if (aVarArr2[i10] == aVar) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 < 0) {
                return;
            }
            if (length != 1) {
                aVarArr = new a[length - 1];
                System.arraycopy(aVarArr2, 0, aVarArr, 0, i10);
                System.arraycopy(aVarArr2, i10 + 1, aVarArr, i10, (length - i10) - 1);
            }
            while (!atomicReference.compareAndSet(aVarArr2, aVarArr)) {
                if (atomicReference.get() != aVarArr2) {
                }
            }
            return;
        }
    }
}
