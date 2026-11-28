package C3;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: C3.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0998p<E> implements Iterable<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1798a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f1799b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Set<E> f1800c = Collections.EMPTY_SET;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<E> f1801d = Collections.EMPTY_LIST;

    public final int d(androidx.media3.exoplayer.drm.j.a aVar) {
        int iIntValue;
        synchronized (this.f1798a) {
            try {
                iIntValue = this.f1799b.containsKey(aVar) ? ((Integer) this.f1799b.get(aVar)).intValue() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iIntValue;
    }

    @Override // java.lang.Iterable
    public final Iterator<E> iterator() {
        Iterator<E> it;
        synchronized (this.f1798a) {
            it = this.f1801d.iterator();
        }
        return it;
    }
}
