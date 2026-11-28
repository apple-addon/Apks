package p750le;

import je.C19515e;
import p108F.C1201b;

/* JADX INFO: renamed from: le.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20379s extends AbstractDialogInterfaceOnCancelListenerC20357c0 {

    /* JADX INFO: renamed from: f */
    public final C1201b f66097f;

    /* JADX INFO: renamed from: g */
    public final C20360e f66098g;

    public C20379s(InterfaceC20364g interfaceC20364g, C20360e c20360e, C19515e c19515e) {
        super(interfaceC20364g, c19515e);
        this.f66097f = new C1201b(null);
        this.f66098g = c20360e;
        interfaceC20364g.mo26836L(this);
    }

    @Override // p750le.C20362f
    /* JADX INFO: renamed from: d */
    public final void mo26831d() {
        if (this.f66097f.isEmpty()) {
            return;
        }
        this.f66098g.m26826e(this);
    }

    @Override // p750le.C20362f
    /* JADX INFO: renamed from: f */
    public final void mo26832f() {
        this.f66038b = true;
        if (this.f66097f.isEmpty()) {
            return;
        }
        this.f66098g.m26826e(this);
    }

    @Override // p750le.C20362f
    /* JADX INFO: renamed from: g */
    public final void mo26833g() {
        this.f66038b = false;
        C20360e c20360e = this.f66098g;
        c20360e.getClass();
        synchronized (C20360e.f66044T) {
            try {
                if (c20360e.f66058l == this) {
                    c20360e.f66058l = null;
                    c20360e.f66059x.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
