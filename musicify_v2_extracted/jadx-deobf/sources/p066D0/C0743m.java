package p066D0;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: D0.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0743m<E> extends AbstractC0731a<E> {

    /* JADX INFO: renamed from: c */
    public int f2487c;

    /* JADX INFO: renamed from: d */
    public Object[] f2488d;

    /* JADX INFO: renamed from: e */
    public boolean f2489e;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public C0743m(Object[] objArr, int i10, int i11, int i12) {
        super(i10, i11);
        this.f2487c = i12;
        Object[] objArr2 = new Object[i12];
        this.f2488d = objArr2;
        ?? r10 = i10 == i11 ? 1 : 0;
        this.f2489e = r10;
        objArr2[0] = objArr;
        m1349b(i10 - r10, 1);
    }

    /* JADX INFO: renamed from: a */
    public final E m1348a() {
        int i10 = this.f2458a & 31;
        Object obj = this.f2488d[this.f2487c - 1];
        C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
        return (E) ((Object[]) obj)[i10];
    }

    /* JADX INFO: renamed from: b */
    public final void m1349b(int i10, int i11) {
        int i12 = (this.f2487c - i11) * 5;
        while (i11 < this.f2487c) {
            Object[] objArr = this.f2488d;
            Object obj = objArr[i11 - 1];
            C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr[i11] = ((Object[]) obj)[C0744n.m1357h(i10, i12)];
            i12 -= 5;
            i11++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m1350c(int i10) {
        int i11 = 0;
        while (C0744n.m1357h(this.f2458a, i11) == i10) {
            i11 += 5;
        }
        if (i11 > 0) {
            m1349b(this.f2458a, ((this.f2487c - 1) - (i11 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        E eM1348a = m1348a();
        int i10 = this.f2458a + 1;
        this.f2458a = i10;
        if (i10 == this.f2459b) {
            this.f2489e = true;
            return eM1348a;
        }
        m1350c(0);
        return eM1348a;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f2458a--;
        if (this.f2489e) {
            this.f2489e = false;
            return m1348a();
        }
        m1350c(31);
        return m1348a();
    }
}
