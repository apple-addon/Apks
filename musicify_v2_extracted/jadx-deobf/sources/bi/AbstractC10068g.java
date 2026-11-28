package bi;

import java.util.AbstractList;
import java.util.List;
import p819pi.InterfaceC21667c;

/* JADX INFO: renamed from: bi.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC10068g<E> extends AbstractList<E> implements List<E>, InterfaceC21667c {
    /* JADX INFO: renamed from: d */
    public abstract int mo1339d();

    /* JADX INFO: renamed from: e */
    public abstract E mo1340e(int i10);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ E remove(int i10) {
        return mo1340e(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return mo1339d();
    }
}
