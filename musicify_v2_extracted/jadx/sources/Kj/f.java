package Kj;

import com.apple.android.music.library3.Q0;
import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.J;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class f<K, V, T> extends E0.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e<K, V> f11288e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public K f11289f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11290g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11291h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(e<K, V> builder, E0.u[] uVarArr) {
        super(builder.f11280c, uVarArr);
        kotlin.jvm.internal.l.g(builder, "builder");
        this.f11288e = builder;
        this.f11291h = builder.f11282e;
    }

    public final void f(int i10, s<?, ?> sVar, K k10, int i11) {
        int i12 = i11 * 5;
        E0.u[] uVarArr = (E0.u[]) this.f3018d;
        if (i12 <= 30) {
            int iA = 1 << Q0.A(i10, i12);
            if (sVar.i(iA)) {
                int iF = sVar.f(iA);
                E0.u uVar = uVarArr[i11];
                Object[] buffer = sVar.f11303d;
                int iBitCount = Integer.bitCount(sVar.f11300a) * 2;
                uVar.getClass();
                kotlin.jvm.internal.l.g(buffer, "buffer");
                uVar.f3044b = buffer;
                uVar.f3045c = iBitCount;
                uVar.f3046d = iF;
                this.f3016b = i11;
                return;
            }
            int iU = sVar.u(iA);
            s<?, ?> sVarT = sVar.t(iU);
            E0.u uVar2 = uVarArr[i11];
            Object[] buffer2 = sVar.f11303d;
            int iBitCount2 = Integer.bitCount(sVar.f11300a) * 2;
            uVar2.getClass();
            kotlin.jvm.internal.l.g(buffer2, "buffer");
            uVar2.f3044b = buffer2;
            uVar2.f3045c = iBitCount2;
            uVar2.f3046d = iU;
            f(i10, sVarT, k10, i11 + 1);
            return;
        }
        E0.u uVar3 = uVarArr[i11];
        Object[] objArr = sVar.f11303d;
        int length = objArr.length;
        uVar3.getClass();
        uVar3.f3044b = objArr;
        uVar3.f3045c = length;
        uVar3.f3046d = 0;
        while (true) {
            E0.u uVar4 = uVarArr[i11];
            if (kotlin.jvm.internal.l.c(uVar4.f3044b[uVar4.f3046d], k10)) {
                this.f3016b = i11;
                return;
            } else {
                uVarArr[i11].f3046d += 2;
            }
        }
    }

    @Override // E0.e, java.util.Iterator
    public final T next() {
        if (this.f11288e.f11282e != this.f11291h) {
            throw new ConcurrentModificationException();
        }
        if (!this.f3017c) {
            throw new NoSuchElementException();
        }
        E0.u uVar = ((E0.u[]) this.f3018d)[this.f3016b];
        this.f11289f = (K) uVar.f3044b[uVar.f3046d];
        this.f11290g = true;
        return (T) super.next();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // E0.e, java.util.Iterator
    public final void remove() {
        if (!this.f11290g) {
            throw new IllegalStateException();
        }
        boolean z10 = this.f3017c;
        e<K, V> eVar = this.f11288e;
        if (!z10) {
            J.b(eVar).remove(this.f11289f);
        } else {
            if (!z10) {
                throw new NoSuchElementException();
            }
            E0.u uVar = ((E0.u[]) this.f3018d)[this.f3016b];
            Object obj = uVar.f3044b[uVar.f3046d];
            J.b(eVar).remove(this.f11289f);
            f(obj != null ? obj.hashCode() : 0, eVar.f11280c, obj, 0);
        }
        this.f11289f = null;
        this.f11290g = false;
        this.f11291h = eVar.f11282e;
    }
}
