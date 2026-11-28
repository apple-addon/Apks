package p042bi;

import java.util.AbstractList;
import java.util.List;
import p328pi.c;

/* JADX INFO: renamed from: bi.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3143g<E> extends AbstractList<E> implements List<E>, c {
    public abstract int d();

    public abstract E e(int i10);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ E remove(int i10) {
        return e(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return d();
    }
}
