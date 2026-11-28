package bi;

import java.util.AbstractSet;
import java.util.Set;
import p819pi.InterfaceC21669e;

/* JADX INFO: renamed from: bi.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC10070i<E> extends AbstractSet<E> implements Set<E>, InterfaceC21669e {
    /* JADX INFO: renamed from: d */
    public abstract int mo1568d();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return mo1568d();
    }
}
