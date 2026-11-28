package p042bi;

/* JADX INFO: renamed from: bi.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3143g<E> extends java.util.AbstractList<E> implements java.util.List<E>, p328pi.c {
    public AbstractC3143g() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract int d();

    public abstract E e(int r1);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ E remove(int r1) {
            r0 = this;
            java.lang.Object r0 = r0.e(r1)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
            r0 = this;
            int r0 = r0.d()
            return r0
    }
}
