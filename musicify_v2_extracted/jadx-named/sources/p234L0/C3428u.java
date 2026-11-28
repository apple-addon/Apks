package p234L0;

import p268Mf.C3727g;
import p268Mf.C3736p;
import p268Mf.C3740t;
import p372Rf.C5417p;
import p372Rf.InterfaceC5418q;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: L0.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3428u implements InterfaceC3426s, InterfaceC5418q {

    /* JADX INFO: renamed from: a */
    public final Object f11482a;

    /* JADX INFO: renamed from: b */
    public final Object f11483b;

    public /* synthetic */ C3428u(Object obj, Object obj2) {
        this.f11482a = obj;
        this.f11483b = obj2;
    }

    @Override // p234L0.InterfaceC3426s
    /* JADX INFO: renamed from: a */
    public Object mo5332a(InterfaceC3430w interfaceC3430w, Object obj) {
        return ((InterfaceC21237p) this.f11482a).invoke(interfaceC3430w, obj);
    }

    @Override // p372Rf.InterfaceC5420s
    /* JADX INFO: renamed from: o */
    public /* bridge */ /* synthetic */ Object mo1280o() {
        return new C3727g((C3736p) ((C5417p) this.f11482a).mo1280o(), (C3740t) ((C5417p) this.f11483b).mo1280o());
    }
}
