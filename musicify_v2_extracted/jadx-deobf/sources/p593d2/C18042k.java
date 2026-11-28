package p593d2;

import java.util.Iterator;
import p573c2.C10107a;
import p573c2.C10111e;

/* JADX INFO: renamed from: d2.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18042k extends AbstractC18047p {
    @Override // p593d2.AbstractC18047p, p593d2.InterfaceC18035d
    /* JADX INFO: renamed from: a */
    public final void mo24022a(InterfaceC18035d interfaceC18035d) {
        C10107a c10107a = (C10107a) this.f58060b;
        int i10 = c10107a.f36937x0;
        C18037f c18037f = this.f58066h;
        Iterator it = c18037f.f58043l.iterator();
        int i11 = 0;
        int i12 = -1;
        while (it.hasNext()) {
            int i13 = ((C18037f) it.next()).f58038g;
            if (i12 == -1 || i13 < i12) {
                i12 = i13;
            }
            if (i11 < i13) {
                i11 = i13;
            }
        }
        if (i10 == 0 || i10 == 2) {
            c18037f.mo24039d(i12 + c10107a.f36939z0);
        } else {
            c18037f.mo24039d(i11 + c10107a.f36939z0);
        }
    }

    @Override // p593d2.AbstractC18047p
    /* JADX INFO: renamed from: d */
    public final void mo24023d() {
        C10111e c10111e = this.f58060b;
        if (c10111e instanceof C10107a) {
            C18037f c18037f = this.f58066h;
            c18037f.f58033b = true;
            C10107a c10107a = (C10107a) c10111e;
            int i10 = c10107a.f36937x0;
            boolean z10 = c10107a.f36938y0;
            int i11 = 0;
            if (i10 == 0) {
                c18037f.f58036e = C18037f.a.LEFT;
                while (i11 < c10107a.f37112w0) {
                    C10111e c10111e2 = c10107a.f37111v0[i11];
                    if (z10 || c10111e2.f37011j0 != 8) {
                        C18037f c18037f2 = c10111e2.f36998d.f58066h;
                        c18037f2.f58042k.add(c18037f);
                        c18037f.f58043l.add(c18037f2);
                    }
                    i11++;
                }
                m24050m(this.f58060b.f36998d.f58066h);
                m24050m(this.f58060b.f36998d.f58067i);
                return;
            }
            if (i10 == 1) {
                c18037f.f58036e = C18037f.a.RIGHT;
                while (i11 < c10107a.f37112w0) {
                    C10111e c10111e3 = c10107a.f37111v0[i11];
                    if (z10 || c10111e3.f37011j0 != 8) {
                        C18037f c18037f3 = c10111e3.f36998d.f58067i;
                        c18037f3.f58042k.add(c18037f);
                        c18037f.f58043l.add(c18037f3);
                    }
                    i11++;
                }
                m24050m(this.f58060b.f36998d.f58066h);
                m24050m(this.f58060b.f36998d.f58067i);
                return;
            }
            if (i10 == 2) {
                c18037f.f58036e = C18037f.a.TOP;
                while (i11 < c10107a.f37112w0) {
                    C10111e c10111e4 = c10107a.f37111v0[i11];
                    if (z10 || c10111e4.f37011j0 != 8) {
                        C18037f c18037f4 = c10111e4.f37000e.f58066h;
                        c18037f4.f58042k.add(c18037f);
                        c18037f.f58043l.add(c18037f4);
                    }
                    i11++;
                }
                m24050m(this.f58060b.f37000e.f58066h);
                m24050m(this.f58060b.f37000e.f58067i);
                return;
            }
            if (i10 != 3) {
                return;
            }
            c18037f.f58036e = C18037f.a.BOTTOM;
            while (i11 < c10107a.f37112w0) {
                C10111e c10111e5 = c10107a.f37111v0[i11];
                if (z10 || c10111e5.f37011j0 != 8) {
                    C18037f c18037f5 = c10111e5.f37000e.f58067i;
                    c18037f5.f58042k.add(c18037f);
                    c18037f.f58043l.add(c18037f5);
                }
                i11++;
            }
            m24050m(this.f58060b.f37000e.f58066h);
            m24050m(this.f58060b.f37000e.f58067i);
        }
    }

    @Override // p593d2.AbstractC18047p
    /* JADX INFO: renamed from: e */
    public final void mo24024e() {
        C10111e c10111e = this.f58060b;
        if (c10111e instanceof C10107a) {
            int i10 = ((C10107a) c10111e).f36937x0;
            C18037f c18037f = this.f58066h;
            if (i10 == 0 || i10 == 1) {
                c10111e.f36995b0 = c18037f.f58038g;
            } else {
                c10111e.f36997c0 = c18037f.f58038g;
            }
        }
    }

    @Override // p593d2.AbstractC18047p
    /* JADX INFO: renamed from: f */
    public final void mo24025f() {
        this.f58061c = null;
        this.f58066h.m24038c();
    }

    @Override // p593d2.AbstractC18047p
    /* JADX INFO: renamed from: k */
    public final boolean mo24027k() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final void m24050m(C18037f c18037f) {
        C18037f c18037f2 = this.f58066h;
        c18037f2.f58042k.add(c18037f);
        c18037f.f58043l.add(c18037f2);
    }
}
