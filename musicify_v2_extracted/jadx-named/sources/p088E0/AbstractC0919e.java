package p088E0;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C19981l;
import p232Kj.C3400s;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: E0.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0919e implements Iterator, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3018a;

    /* JADX INFO: renamed from: b */
    public int f3019b;

    /* JADX INFO: renamed from: c */
    public boolean f3020c;

    /* JADX INFO: renamed from: d */
    public final Object[] f3021d;

    public AbstractC0919e(C0934t c0934t, AbstractC0935u[] abstractC0935uArr) {
        this.f3018a = 0;
        this.f3021d = abstractC0935uArr;
        this.f3020c = true;
        abstractC0935uArr[0].m1632a(c0934t.f3043d, Integer.bitCount(c0934t.f3040a) * 2, 0);
        this.f3019b = 0;
        m1596a();
    }

    /* JADX INFO: renamed from: a */
    public void m1596a() {
        int i10 = this.f3019b;
        AbstractC0935u[] abstractC0935uArr = (AbstractC0935u[]) this.f3021d;
        AbstractC0935u abstractC0935u = abstractC0935uArr[i10];
        if (abstractC0935u.f3049d < abstractC0935u.f3048c) {
            return;
        }
        while (-1 < i10) {
            int iM1598c = m1598c(i10);
            if (iM1598c == -1) {
                AbstractC0935u abstractC0935u2 = abstractC0935uArr[i10];
                int i11 = abstractC0935u2.f3049d;
                Object[] objArr = abstractC0935u2.f3047b;
                if (i11 < objArr.length) {
                    int length = objArr.length;
                    abstractC0935u2.f3049d = i11 + 1;
                    iM1598c = m1598c(i10);
                }
            }
            if (iM1598c != -1) {
                this.f3019b = iM1598c;
                return;
            }
            if (i10 > 0) {
                AbstractC0935u abstractC0935u3 = abstractC0935uArr[i10 - 1];
                int i12 = abstractC0935u3.f3049d;
                int length2 = abstractC0935u3.f3047b.length;
                abstractC0935u3.f3049d = i12 + 1;
            }
            abstractC0935uArr[i10].m1632a(C0934t.f3039e.f3043d, 0, 0);
            i10--;
        }
        this.f3020c = false;
    }

    /* JADX INFO: renamed from: b */
    public void m1597b() {
        int i10 = this.f3019b;
        AbstractC0935u[] abstractC0935uArr = (AbstractC0935u[]) this.f3021d;
        AbstractC0935u abstractC0935u = abstractC0935uArr[i10];
        if (abstractC0935u.f3049d < abstractC0935u.f3048c) {
            return;
        }
        while (-1 < i10) {
            int iM1599d = m1599d(i10);
            if (iM1599d == -1) {
                AbstractC0935u abstractC0935u2 = abstractC0935uArr[i10];
                int i11 = abstractC0935u2.f3049d;
                Object[] objArr = abstractC0935u2.f3047b;
                if (i11 < objArr.length) {
                    int length = objArr.length;
                    abstractC0935u2.f3049d = i11 + 1;
                    iM1599d = m1599d(i10);
                }
            }
            if (iM1599d != -1) {
                this.f3019b = iM1599d;
                return;
            }
            if (i10 > 0) {
                AbstractC0935u abstractC0935u3 = abstractC0935uArr[i10 - 1];
                int i12 = abstractC0935u3.f3049d;
                int length2 = abstractC0935u3.f3047b.length;
                abstractC0935u3.f3049d = i12 + 1;
            }
            AbstractC0935u abstractC0935u4 = abstractC0935uArr[i10];
            Object[] buffer = C3400s.f11425e.f11429d;
            abstractC0935u4.getClass();
            C19981l.m26525g(buffer, "buffer");
            abstractC0935u4.f3047b = buffer;
            abstractC0935u4.f3048c = 0;
            abstractC0935u4.f3049d = 0;
            i10--;
        }
        this.f3020c = false;
    }

    /* JADX INFO: renamed from: c */
    public int m1598c(int i10) {
        AbstractC0935u[] abstractC0935uArr = (AbstractC0935u[]) this.f3021d;
        AbstractC0935u abstractC0935u = abstractC0935uArr[i10];
        int i11 = abstractC0935u.f3049d;
        if (i11 < abstractC0935u.f3048c) {
            return i10;
        }
        Object[] objArr = abstractC0935u.f3047b;
        if (i11 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i11];
        C19981l.m26523e(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        C0934t c0934t = (C0934t) obj;
        if (i10 == 6) {
            AbstractC0935u abstractC0935u2 = abstractC0935uArr[i10 + 1];
            Object[] objArr2 = c0934t.f3043d;
            abstractC0935u2.m1632a(objArr2, objArr2.length, 0);
        } else {
            abstractC0935uArr[i10 + 1].m1632a(c0934t.f3043d, Integer.bitCount(c0934t.f3040a) * 2, 0);
        }
        return m1598c(i10 + 1);
    }

    /* JADX INFO: renamed from: d */
    public int m1599d(int i10) {
        AbstractC0935u[] abstractC0935uArr = (AbstractC0935u[]) this.f3021d;
        AbstractC0935u abstractC0935u = abstractC0935uArr[i10];
        int i11 = abstractC0935u.f3049d;
        if (i11 < abstractC0935u.f3048c) {
            return i10;
        }
        Object[] objArr = abstractC0935u.f3047b;
        if (i11 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i11];
        C19981l.m26523e(obj, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        C3400s c3400s = (C3400s) obj;
        if (i10 == 6) {
            AbstractC0935u abstractC0935u2 = abstractC0935uArr[i10 + 1];
            Object[] objArr2 = c3400s.f11429d;
            int length2 = objArr2.length;
            abstractC0935u2.getClass();
            abstractC0935u2.f3047b = objArr2;
            abstractC0935u2.f3048c = length2;
            abstractC0935u2.f3049d = 0;
        } else {
            AbstractC0935u abstractC0935u3 = abstractC0935uArr[i10 + 1];
            Object[] buffer = c3400s.f11429d;
            int iBitCount = Integer.bitCount(c3400s.f11426a) * 2;
            abstractC0935u3.getClass();
            C19981l.m26525g(buffer, "buffer");
            abstractC0935u3.f3047b = buffer;
            abstractC0935u3.f3048c = iBitCount;
            abstractC0935u3.f3049d = 0;
        }
        return m1599d(i10 + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f3018a) {
            case 0:
                break;
        }
        return this.f3020c;
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.f3018a) {
            case 0:
                if (!this.f3020c) {
                    throw new NoSuchElementException();
                }
                Object next = ((AbstractC0935u[]) this.f3021d)[this.f3019b].next();
                m1596a();
                return next;
            default:
                if (!this.f3020c) {
                    throw new NoSuchElementException();
                }
                Object next2 = ((AbstractC0935u[]) this.f3021d)[this.f3019b].next();
                m1597b();
                return next2;
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        switch (this.f3018a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public AbstractC0919e(C3400s node, AbstractC0935u[] abstractC0935uArr) {
        this.f3018a = 1;
        C19981l.m26525g(node, "node");
        this.f3021d = abstractC0935uArr;
        this.f3020c = true;
        AbstractC0935u abstractC0935u = abstractC0935uArr[0];
        Object[] buffer = node.f11429d;
        int iBitCount = Integer.bitCount(node.f11426a) * 2;
        abstractC0935u.getClass();
        C19981l.m26525g(buffer, "buffer");
        abstractC0935u.f3047b = buffer;
        abstractC0935u.f3048c = iBitCount;
        abstractC0935u.f3049d = 0;
        this.f3019b = 0;
        m1597b();
    }
}
