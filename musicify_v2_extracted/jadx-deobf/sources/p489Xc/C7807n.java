package p489Xc;

import bd.InterfaceC9950i;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import p622ed.C18279l;

/* JADX INFO: renamed from: Xc.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7807n implements InterfaceC7799f {

    /* JADX INFO: renamed from: a */
    public final Set<InterfaceC9950i<?>> f26672a = Collections.newSetFromMap(new WeakHashMap());

    @Override // p489Xc.InterfaceC7799f
    /* JADX INFO: renamed from: a */
    public final void mo10253a() {
        Iterator it = C18279l.m24292e(this.f26672a).iterator();
        while (it.hasNext()) {
            ((InterfaceC9950i) it.next()).mo10253a();
        }
    }

    @Override // p489Xc.InterfaceC7799f
    /* JADX INFO: renamed from: k */
    public final void mo10254k() {
        Iterator it = C18279l.m24292e(this.f26672a).iterator();
        while (it.hasNext()) {
            ((InterfaceC9950i) it.next()).mo10254k();
        }
    }

    @Override // p489Xc.InterfaceC7799f
    public final void onDestroy() {
        Iterator it = C18279l.m24292e(this.f26672a).iterator();
        while (it.hasNext()) {
            ((InterfaceC9950i) it.next()).onDestroy();
        }
    }
}
