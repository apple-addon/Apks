package p088E0;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: E0.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C0921g<K, V, T> extends AbstractC0919e {

    /* JADX INFO: renamed from: e */
    public final C0920f<K, V> f3028e;

    /* JADX INFO: renamed from: f */
    public K f3029f;

    /* JADX INFO: renamed from: g */
    public boolean f3030g;

    /* JADX INFO: renamed from: h */
    public int f3031h;

    public C0921g(C0920f<K, V> c0920f, AbstractC0935u[] abstractC0935uArr) {
        super(c0920f.f3024c, abstractC0935uArr);
        this.f3028e = c0920f;
        this.f3031h = c0920f.f3026e;
    }

    /* JADX INFO: renamed from: f */
    public final void m1606f(int i10, C0934t<?, ?> c0934t, K k10, int i11) {
        int i12 = i11 * 5;
        AbstractC0935u[] abstractC0935uArr = (AbstractC0935u[]) this.f3021d;
        if (i12 <= 30) {
            int iM1641o = 1 << C0938x.m1641o(i10, i12);
            if (c0934t.m1616h(iM1641o)) {
                abstractC0935uArr[i11].m1632a(c0934t.f3043d, Integer.bitCount(c0934t.f3040a) * 2, c0934t.m1614f(iM1641o));
                this.f3019b = i11;
                return;
            } else {
                int iM1627t = c0934t.m1627t(iM1641o);
                C0934t<?, ?> c0934tM1626s = c0934t.m1626s(iM1627t);
                abstractC0935uArr[i11].m1632a(c0934t.f3043d, Integer.bitCount(c0934t.f3040a) * 2, iM1627t);
                m1606f(i10, c0934tM1626s, k10, i11 + 1);
                return;
            }
        }
        AbstractC0935u abstractC0935u = abstractC0935uArr[i11];
        Object[] objArr = c0934t.f3043d;
        abstractC0935u.m1632a(objArr, objArr.length, 0);
        while (true) {
            AbstractC0935u abstractC0935u2 = abstractC0935uArr[i11];
            if (C19981l.m26521c(abstractC0935u2.f3047b[abstractC0935u2.f3049d], k10)) {
                this.f3019b = i11;
                return;
            } else {
                abstractC0935uArr[i11].f3049d += 2;
            }
        }
    }

    @Override // p088E0.AbstractC0919e, java.util.Iterator
    public final T next() {
        if (this.f3028e.f3026e != this.f3031h) {
            throw new ConcurrentModificationException();
        }
        if (!this.f3020c) {
            throw new NoSuchElementException();
        }
        AbstractC0935u abstractC0935u = ((AbstractC0935u[]) this.f3021d)[this.f3019b];
        this.f3029f = (K) abstractC0935u.f3047b[abstractC0935u.f3049d];
        this.f3030g = true;
        return (T) super.next();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p088E0.AbstractC0919e, java.util.Iterator
    public final void remove() {
        if (!this.f3030g) {
            throw new IllegalStateException();
        }
        boolean z10 = this.f3020c;
        C0920f<K, V> c0920f = this.f3028e;
        if (!z10) {
            C19968J.m26504b(c0920f).remove(this.f3029f);
        } else {
            if (!z10) {
                throw new NoSuchElementException();
            }
            AbstractC0935u abstractC0935u = ((AbstractC0935u[]) this.f3021d)[this.f3019b];
            Object obj = abstractC0935u.f3047b[abstractC0935u.f3049d];
            C19968J.m26504b(c0920f).remove(this.f3029f);
            m1606f(obj != null ? obj.hashCode() : 0, c0920f.f3024c, obj, 0);
        }
        this.f3029f = null;
        this.f3030g = false;
        this.f3031h = c0920f.f3026e;
    }
}
