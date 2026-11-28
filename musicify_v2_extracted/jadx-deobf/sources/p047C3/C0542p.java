package p047C3;

import androidx.media3.exoplayer.drm.InterfaceC9211j;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: C3.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0542p<E> implements Iterable<E> {

    /* JADX INFO: renamed from: a */
    public final Object f1792a = new Object();

    /* JADX INFO: renamed from: b */
    public final HashMap f1793b = new HashMap();

    /* JADX INFO: renamed from: c */
    public Set<E> f1794c = Collections.EMPTY_SET;

    /* JADX INFO: renamed from: d */
    public List<E> f1795d = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: d */
    public final int m1045d(InterfaceC9211j.a aVar) {
        int iIntValue;
        synchronized (this.f1792a) {
            try {
                iIntValue = this.f1793b.containsKey(aVar) ? ((Integer) this.f1793b.get(aVar)).intValue() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iIntValue;
    }

    @Override // java.lang.Iterable
    public final Iterator<E> iterator() {
        Iterator<E> it;
        synchronized (this.f1792a) {
            it = this.f1795d.iterator();
        }
        return it;
    }
}
