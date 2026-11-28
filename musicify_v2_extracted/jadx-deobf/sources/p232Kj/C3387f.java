package p232Kj;

import com.apple.android.music.library3.C12947Q0;
import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p088E0.AbstractC0919e;
import p088E0.AbstractC0935u;

/* JADX INFO: renamed from: Kj.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C3387f<K, V, T> extends AbstractC0919e {

    /* JADX INFO: renamed from: e */
    public final C3386e<K, V> f11414e;

    /* JADX INFO: renamed from: f */
    public K f11415f;

    /* JADX INFO: renamed from: g */
    public boolean f11416g;

    /* JADX INFO: renamed from: h */
    public int f11417h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3387f(C3386e<K, V> builder, AbstractC0935u[] abstractC0935uArr) {
        super(builder.f11406c, abstractC0935uArr);
        C19981l.m26525g(builder, "builder");
        this.f11414e = builder;
        this.f11417h = builder.f11408e;
    }

    /* JADX INFO: renamed from: f */
    public final void m5273f(int i10, C3400s<?, ?> c3400s, K k10, int i11) {
        int i12 = i11 * 5;
        AbstractC0935u[] abstractC0935uArr = (AbstractC0935u[]) this.f3021d;
        if (i12 <= 30) {
            int iM16663A = 1 << C12947Q0.m16663A(i10, i12);
            if (c3400s.m5283i(iM16663A)) {
                int iM5280f = c3400s.m5280f(iM16663A);
                AbstractC0935u abstractC0935u = abstractC0935uArr[i11];
                Object[] buffer = c3400s.f11429d;
                int iBitCount = Integer.bitCount(c3400s.f11426a) * 2;
                abstractC0935u.getClass();
                C19981l.m26525g(buffer, "buffer");
                abstractC0935u.f3047b = buffer;
                abstractC0935u.f3048c = iBitCount;
                abstractC0935u.f3049d = iM5280f;
                this.f3019b = i11;
                return;
            }
            int iM5294u = c3400s.m5294u(iM16663A);
            C3400s<?, ?> c3400sM5293t = c3400s.m5293t(iM5294u);
            AbstractC0935u abstractC0935u2 = abstractC0935uArr[i11];
            Object[] buffer2 = c3400s.f11429d;
            int iBitCount2 = Integer.bitCount(c3400s.f11426a) * 2;
            abstractC0935u2.getClass();
            C19981l.m26525g(buffer2, "buffer");
            abstractC0935u2.f3047b = buffer2;
            abstractC0935u2.f3048c = iBitCount2;
            abstractC0935u2.f3049d = iM5294u;
            m5273f(i10, c3400sM5293t, k10, i11 + 1);
            return;
        }
        AbstractC0935u abstractC0935u3 = abstractC0935uArr[i11];
        Object[] objArr = c3400s.f11429d;
        int length = objArr.length;
        abstractC0935u3.getClass();
        abstractC0935u3.f3047b = objArr;
        abstractC0935u3.f3048c = length;
        abstractC0935u3.f3049d = 0;
        while (true) {
            AbstractC0935u abstractC0935u4 = abstractC0935uArr[i11];
            if (C19981l.m26521c(abstractC0935u4.f3047b[abstractC0935u4.f3049d], k10)) {
                this.f3019b = i11;
                return;
            } else {
                abstractC0935uArr[i11].f3049d += 2;
            }
        }
    }

    @Override // p088E0.AbstractC0919e, java.util.Iterator
    public final T next() {
        if (this.f11414e.f11408e != this.f11417h) {
            throw new ConcurrentModificationException();
        }
        if (!this.f3020c) {
            throw new NoSuchElementException();
        }
        AbstractC0935u abstractC0935u = ((AbstractC0935u[]) this.f3021d)[this.f3019b];
        this.f11415f = (K) abstractC0935u.f3047b[abstractC0935u.f3049d];
        this.f11416g = true;
        return (T) super.next();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p088E0.AbstractC0919e, java.util.Iterator
    public final void remove() {
        if (!this.f11416g) {
            throw new IllegalStateException();
        }
        boolean z10 = this.f3020c;
        C3386e<K, V> c3386e = this.f11414e;
        if (!z10) {
            C19968J.m26504b(c3386e).remove(this.f11415f);
        } else {
            if (!z10) {
                throw new NoSuchElementException();
            }
            AbstractC0935u abstractC0935u = ((AbstractC0935u[]) this.f3021d)[this.f3019b];
            Object obj = abstractC0935u.f3047b[abstractC0935u.f3049d];
            C19968J.m26504b(c3386e).remove(this.f11415f);
            m5273f(obj != null ? obj.hashCode() : 0, c3386e.f11406c, obj, 0);
        }
        this.f11415f = null;
        this.f11416g = false;
        this.f11417h = c3386e.f11408e;
    }
}
