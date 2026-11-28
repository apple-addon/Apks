package p042bi;

import java.util.AbstractSet;
import java.util.Set;
import p328pi.e;

/* JADX INFO: renamed from: bi.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3145i<E> extends AbstractSet<E> implements Set<E>, e {
    public abstract int d();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return d();
    }
}
