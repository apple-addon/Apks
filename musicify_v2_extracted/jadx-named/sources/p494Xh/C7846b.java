package p494Xh;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p1000zh.InterfaceC25925k;
import p374Rh.C5434f;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Xh.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7846b<T> extends AbstractC7848d<T> {

    /* JADX INFO: renamed from: c */
    public static final a[] f26761c = new a[0];

    /* JADX INFO: renamed from: d */
    public static final a[] f26762d = new a[0];

    /* JADX INFO: renamed from: a */
    public final AtomicReference<a<T>[]> f26763a = new AtomicReference<>(f26762d);

    /* JADX INFO: renamed from: b */
    public Throwable f26764b;

    /* JADX INFO: renamed from: Xh.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicBoolean implements InterfaceC0136b {
        private static final long serialVersionUID = 3562861878281475070L;

        /* JADX INFO: renamed from: a */
        public final InterfaceC25925k<? super T> f26765a;

        /* JADX INFO: renamed from: b */
        public final C7846b<T> f26766b;

        public a(InterfaceC25925k<? super T> interfaceC25925k, C7846b<T> c7846b) {
            this.f26765a = interfaceC25925k;
            this.f26766b = c7846b;
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            if (compareAndSet(false, true)) {
                this.f26766b.m10289q(this);
            }
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return get();
        }
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: a */
    public final void mo1742a(InterfaceC0136b interfaceC0136b) {
        if (this.f26763a.get() == f26761c) {
            interfaceC0136b.dispose();
        }
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: b */
    public final void mo1743b() {
        AtomicReference<a<T>[]> atomicReference = this.f26763a;
        a<T>[] aVarArr = atomicReference.get();
        a<T>[] aVarArr2 = f26761c;
        if (aVarArr == aVarArr2) {
            return;
        }
        a<T>[] andSet = atomicReference.getAndSet(aVarArr2);
        for (a<T> aVar : andSet) {
            if (!aVar.get()) {
                aVar.f26765a.mo1743b();
            }
        }
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: c */
    public final void mo1744c(T t9) {
        C5434f.m8061b(t9, "onNext called with a null value.");
        for (a<T> aVar : this.f26763a.get()) {
            if (!aVar.get()) {
                aVar.f26765a.mo1744c(t9);
            }
        }
    }

    @Override // p1000zh.AbstractC25923i
    /* JADX INFO: renamed from: k */
    public final void mo5204k(InterfaceC25925k<? super T> interfaceC25925k) {
        a<T> aVar = new a<>(interfaceC25925k, this);
        interfaceC25925k.mo1742a(aVar);
        while (true) {
            AtomicReference<a<T>[]> atomicReference = this.f26763a;
            a<T>[] aVarArr = atomicReference.get();
            if (aVarArr == f26761c) {
                Throwable th2 = this.f26764b;
                if (th2 != null) {
                    interfaceC25925k.onError(th2);
                    return;
                } else {
                    interfaceC25925k.mo1743b();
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
                        m10289q(aVar);
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == aVarArr);
        }
    }

    @Override // p1000zh.InterfaceC25925k
    public final void onError(Throwable th2) {
        C5434f.m8061b(th2, "onError called with a null Throwable.");
        AtomicReference<a<T>[]> atomicReference = this.f26763a;
        a<T>[] aVarArr = atomicReference.get();
        a<T>[] aVarArr2 = f26761c;
        if (aVarArr == aVarArr2) {
            C7220a.m9702a(th2);
            return;
        }
        this.f26764b = th2;
        for (a<T> aVar : atomicReference.getAndSet(aVarArr2)) {
            if (aVar.get()) {
                C7220a.m9702a(th2);
            } else {
                aVar.f26765a.onError(th2);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m10288p() {
        return this.f26763a.get().length != 0;
    }

    /* JADX INFO: renamed from: q */
    public final void m10289q(a<T> aVar) {
        a<T>[] aVarArr;
        while (true) {
            AtomicReference<a<T>[]> atomicReference = this.f26763a;
            a<T>[] aVarArr2 = atomicReference.get();
            if (aVarArr2 == f26761c || aVarArr2 == (aVarArr = f26762d)) {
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
