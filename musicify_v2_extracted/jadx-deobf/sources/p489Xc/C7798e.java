package p489Xc;

import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9130B;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9142L;
import java.util.HashSet;
import java.util.Iterator;
import p622ed.C18279l;

/* JADX INFO: renamed from: Xc.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7798e implements InterfaceC7797d, InterfaceC9130B {

    /* JADX INFO: renamed from: a */
    public final HashSet f26644a = new HashSet();

    /* JADX INFO: renamed from: b */
    public final AbstractC9187u f26645b;

    public C7798e(AbstractC9187u abstractC9187u) {
        this.f26645b = abstractC9187u;
        abstractC9187u.mo12769a(this);
    }

    @Override // p489Xc.InterfaceC7797d
    /* JADX INFO: renamed from: c */
    public final void mo5636c(InterfaceC7799f interfaceC7799f) {
        this.f26644a.add(interfaceC7799f);
        AbstractC9187u abstractC9187u = this.f26645b;
        if (abstractC9187u.mo12770b() == AbstractC9187u.b.DESTROYED) {
            interfaceC7799f.onDestroy();
        } else if (abstractC9187u.mo12770b().m12827a(AbstractC9187u.b.STARTED)) {
            interfaceC7799f.mo10254k();
        } else {
            interfaceC7799f.mo10253a();
        }
    }

    @Override // p489Xc.InterfaceC7797d
    /* JADX INFO: renamed from: d */
    public final void mo5637d(InterfaceC7799f interfaceC7799f) {
        this.f26644a.remove(interfaceC7799f);
    }

    @InterfaceC9142L(AbstractC9187u.a.ON_DESTROY)
    public void onDestroy(InterfaceC9131C interfaceC9131C) {
        Iterator it = C18279l.m24292e(this.f26644a).iterator();
        while (it.hasNext()) {
            ((InterfaceC7799f) it.next()).onDestroy();
        }
        interfaceC9131C.getLifecycle().mo12772d(this);
    }

    @InterfaceC9142L(AbstractC9187u.a.ON_START)
    public void onStart(InterfaceC9131C interfaceC9131C) {
        Iterator it = C18279l.m24292e(this.f26644a).iterator();
        while (it.hasNext()) {
            ((InterfaceC7799f) it.next()).mo10254k();
        }
    }

    @InterfaceC9142L(AbstractC9187u.a.ON_STOP)
    public void onStop(InterfaceC9131C interfaceC9131C) {
        Iterator it = C18279l.m24292e(this.f26644a).iterator();
        while (it.hasNext()) {
            ((InterfaceC7799f) it.next()).mo10253a();
        }
    }
}
