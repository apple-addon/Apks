package bi;

import java.util.Iterator;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: bi.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC10052D implements Iterator<Integer>, InterfaceC21665a {
    /* JADX INFO: renamed from: a */
    public abstract int mo2110a();

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Integer next() {
        return Integer.valueOf(mo2110a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
