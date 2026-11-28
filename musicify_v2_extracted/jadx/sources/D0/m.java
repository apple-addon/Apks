package D0;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m<E> extends a<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f2489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2490e;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public m(Object[] objArr, int i10, int i11, int i12) {
        super(i10, i11);
        this.f2488c = i12;
        Object[] objArr2 = new Object[i12];
        this.f2489d = objArr2;
        ?? r10 = i10 == i11 ? 1 : 0;
        this.f2490e = r10;
        objArr2[0] = objArr;
        b(i10 - r10, 1);
    }

    public final E a() {
        int i10 = this.f2459a & 31;
        Object obj = this.f2489d[this.f2488c - 1];
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
        return (E) ((Object[]) obj)[i10];
    }

    public final void b(int i10, int i11) {
        int i12 = (this.f2488c - i11) * 5;
        while (i11 < this.f2488c) {
            Object[] objArr = this.f2489d;
            Object obj = objArr[i11 - 1];
            kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr[i11] = ((Object[]) obj)[n.h(i10, i12)];
            i12 -= 5;
            i11++;
        }
    }

    public final void c(int i10) {
        int i11 = 0;
        while (n.h(this.f2459a, i11) == i10) {
            i11 += 5;
        }
        if (i11 > 0) {
            b(this.f2459a, ((this.f2488c - 1) - (i11 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        E eA = a();
        int i10 = this.f2459a + 1;
        this.f2459a = i10;
        if (i10 == this.f2460b) {
            this.f2490e = true;
            return eA;
        }
        c(0);
        return eA;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f2459a--;
        if (this.f2490e) {
            this.f2490e = false;
            return a();
        }
        c(31);
        return a();
    }
}
