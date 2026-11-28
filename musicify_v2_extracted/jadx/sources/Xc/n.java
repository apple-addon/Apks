package Xc;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<p037bd.i<?>> f26319a = Collections.newSetFromMap(new WeakHashMap());

    @Override // Xc.f
    public final void a() {
        Iterator it = p103ed.l.e(this.f26319a).iterator();
        while (it.hasNext()) {
            ((p037bd.i) it.next()).a();
        }
    }

    @Override // Xc.f
    public final void k() {
        Iterator it = p103ed.l.e(this.f26319a).iterator();
        while (it.hasNext()) {
            ((p037bd.i) it.next()).k();
        }
    }

    @Override // Xc.f
    public final void onDestroy() {
        Iterator it = p103ed.l.e(this.f26319a).iterator();
        while (it.hasNext()) {
            ((p037bd.i) it.next()).onDestroy();
        }
    }
}
