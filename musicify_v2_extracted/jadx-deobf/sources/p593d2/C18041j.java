package p593d2;

import p573c2.C10111e;
import p573c2.C10114h;

/* JADX INFO: renamed from: d2.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18041j extends AbstractC18047p {
    @Override // p593d2.AbstractC18047p, p593d2.InterfaceC18035d
    /* JADX INFO: renamed from: a */
    public final void mo24022a(InterfaceC18035d interfaceC18035d) {
        C18037f c18037f = this.f58066h;
        if (c18037f.f58034c && !c18037f.f58041j) {
            c18037f.mo24039d((int) ((((C18037f) c18037f.f58043l.get(0)).f58038g * ((C10114h) this.f58060b).f37105v0) + 0.5f));
        }
    }

    @Override // p593d2.AbstractC18047p
    /* JADX INFO: renamed from: d */
    public final void mo24023d() {
        C10111e c10111e = this.f58060b;
        C10114h c10114h = (C10114h) c10111e;
        int i10 = c10114h.f37106w0;
        int i11 = c10114h.f37107x0;
        int i12 = c10114h.f37109z0;
        C18037f c18037f = this.f58066h;
        if (i12 == 1) {
            if (i10 != -1) {
                c18037f.f58043l.add(c10111e.f36988W.f36998d.f58066h);
                this.f58060b.f36988W.f36998d.f58066h.f58042k.add(c18037f);
                c18037f.f58037f = i10;
            } else if (i11 != -1) {
                c18037f.f58043l.add(c10111e.f36988W.f36998d.f58067i);
                this.f58060b.f36988W.f36998d.f58067i.f58042k.add(c18037f);
                c18037f.f58037f = -i11;
            } else {
                c18037f.f58033b = true;
                c18037f.f58043l.add(c10111e.f36988W.f36998d.f58067i);
                this.f58060b.f36988W.f36998d.f58067i.f58042k.add(c18037f);
            }
            m24049m(this.f58060b.f36998d.f58066h);
            m24049m(this.f58060b.f36998d.f58067i);
            return;
        }
        if (i10 != -1) {
            c18037f.f58043l.add(c10111e.f36988W.f37000e.f58066h);
            this.f58060b.f36988W.f37000e.f58066h.f58042k.add(c18037f);
            c18037f.f58037f = i10;
        } else if (i11 != -1) {
            c18037f.f58043l.add(c10111e.f36988W.f37000e.f58067i);
            this.f58060b.f36988W.f37000e.f58067i.f58042k.add(c18037f);
            c18037f.f58037f = -i11;
        } else {
            c18037f.f58033b = true;
            c18037f.f58043l.add(c10111e.f36988W.f37000e.f58067i);
            this.f58060b.f36988W.f37000e.f58067i.f58042k.add(c18037f);
        }
        m24049m(this.f58060b.f37000e.f58066h);
        m24049m(this.f58060b.f37000e.f58067i);
    }

    @Override // p593d2.AbstractC18047p
    /* JADX INFO: renamed from: e */
    public final void mo24024e() {
        C10111e c10111e = this.f58060b;
        int i10 = ((C10114h) c10111e).f37109z0;
        C18037f c18037f = this.f58066h;
        if (i10 == 1) {
            c10111e.f36995b0 = c18037f.f58038g;
        } else {
            c10111e.f36997c0 = c18037f.f58038g;
        }
    }

    @Override // p593d2.AbstractC18047p
    /* JADX INFO: renamed from: f */
    public final void mo24025f() {
        this.f58066h.m24038c();
    }

    @Override // p593d2.AbstractC18047p
    /* JADX INFO: renamed from: k */
    public final boolean mo24027k() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final void m24049m(C18037f c18037f) {
        C18037f c18037f2 = this.f58066h;
        c18037f2.f58042k.add(c18037f);
        c18037f.f58043l.add(c18037f2);
    }
}
