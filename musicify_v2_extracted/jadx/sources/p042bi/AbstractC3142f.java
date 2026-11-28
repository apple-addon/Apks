package p042bi;

import java.util.AbstractCollection;
import java.util.Collection;
import p328pi.b;

/* JADX INFO: renamed from: bi.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3142f<E> extends AbstractCollection<E> implements Collection<E>, b {
    public abstract int d();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return d();
    }
}
