package Xc;

import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.B;
import androidx.lifecycle.C;
import androidx.lifecycle.L;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements d, B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f26291a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC2922u f26292b;

    public e(AbstractC2922u abstractC2922u) {
        this.f26292b = abstractC2922u;
        abstractC2922u.a(this);
    }

    @Override // Xc.d
    public final void c(f fVar) {
        this.f26291a.add(fVar);
        AbstractC2922u abstractC2922u = this.f26292b;
        if (abstractC2922u.b() == AbstractC2922u.b.DESTROYED) {
            fVar.onDestroy();
        } else if (abstractC2922u.b().a(AbstractC2922u.b.STARTED)) {
            fVar.k();
        } else {
            fVar.a();
        }
    }

    @Override // Xc.d
    public final void d(f fVar) {
        this.f26291a.remove(fVar);
    }

    @L(AbstractC2922u.a.ON_DESTROY)
    public void onDestroy(C c10) {
        Iterator it = p103ed.l.e(this.f26291a).iterator();
        while (it.hasNext()) {
            ((f) it.next()).onDestroy();
        }
        c10.getLifecycle().d(this);
    }

    @L(AbstractC2922u.a.ON_START)
    public void onStart(C c10) {
        Iterator it = p103ed.l.e(this.f26291a).iterator();
        while (it.hasNext()) {
            ((f) it.next()).k();
        }
    }

    @L(AbstractC2922u.a.ON_STOP)
    public void onStop(C c10) {
        Iterator it = p103ed.l.e(this.f26291a).iterator();
        while (it.hasNext()) {
            ((f) it.next()).a();
        }
    }
}
