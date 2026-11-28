package E0;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.J;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class g<K, V, T> extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f<K, V> f3025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public K f3026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3028h;

    public g(f<K, V> fVar, u[] uVarArr) {
        super(fVar.f3021c, uVarArr);
        this.f3025e = fVar;
        this.f3028h = fVar.f3023e;
    }

    public final void f(int i10, t<?, ?> tVar, K k10, int i11) {
        int i12 = i11 * 5;
        u[] uVarArr = (u[]) this.f3018d;
        if (i12 <= 30) {
            int iO = 1 << x.o(i10, i12);
            if (tVar.h(iO)) {
                uVarArr[i11].a(tVar.f3040d, Integer.bitCount(tVar.f3037a) * 2, tVar.f(iO));
                this.f3016b = i11;
                return;
            } else {
                int iT = tVar.t(iO);
                t<?, ?> tVarS = tVar.s(iT);
                uVarArr[i11].a(tVar.f3040d, Integer.bitCount(tVar.f3037a) * 2, iT);
                f(i10, tVarS, k10, i11 + 1);
                return;
            }
        }
        u uVar = uVarArr[i11];
        Object[] objArr = tVar.f3040d;
        uVar.a(objArr, objArr.length, 0);
        while (true) {
            u uVar2 = uVarArr[i11];
            if (kotlin.jvm.internal.l.c(uVar2.f3044b[uVar2.f3046d], k10)) {
                this.f3016b = i11;
                return;
            } else {
                uVarArr[i11].f3046d += 2;
            }
        }
    }

    @Override // E0.e, java.util.Iterator
    public final T next() {
        if (this.f3025e.f3023e != this.f3028h) {
            throw new ConcurrentModificationException();
        }
        if (!this.f3017c) {
            throw new NoSuchElementException();
        }
        u uVar = ((u[]) this.f3018d)[this.f3016b];
        this.f3026f = (K) uVar.f3044b[uVar.f3046d];
        this.f3027g = true;
        return (T) super.next();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // E0.e, java.util.Iterator
    public final void remove() {
        if (!this.f3027g) {
            throw new IllegalStateException();
        }
        boolean z10 = this.f3017c;
        f<K, V> fVar = this.f3025e;
        if (!z10) {
            J.b(fVar).remove(this.f3026f);
        } else {
            if (!z10) {
                throw new NoSuchElementException();
            }
            u uVar = ((u[]) this.f3018d)[this.f3016b];
            Object obj = uVar.f3044b[uVar.f3046d];
            J.b(fVar).remove(this.f3026f);
            f(obj != null ? obj.hashCode() : 0, fVar.f3021c, obj, 0);
        }
        this.f3026f = null;
        this.f3027g = false;
        this.f3028h = fVar.f3023e;
    }
}
