package bi;

import java.util.Iterator;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: bi.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC10053E implements Iterator<Long>, InterfaceC21665a {
    /* JADX INFO: renamed from: a */
    public abstract long mo14315a();

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Long next() {
        return Long.valueOf(mo14315a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
