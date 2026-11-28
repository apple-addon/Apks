package p070d2;

import p048c2.e;
import p048c2.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j extends p {
    @Override // p070d2.p, p070d2.d
    public final void a(d dVar) {
        f fVar = this.f56566h;
        if (fVar.f56536c && !fVar.f56543j) {
            fVar.d((int) ((((f) fVar.l.get(0)).f56540g * ((h) this.f56560b).f36537v0) + 0.5f));
        }
    }

    @Override // p070d2.p
    public final void d() {
        e eVar = this.f56560b;
        h hVar = (h) eVar;
        int i10 = hVar.f36538w0;
        int i11 = hVar.f36539x0;
        int i12 = hVar.f36541z0;
        f fVar = this.f56566h;
        if (i12 == 1) {
            if (i10 != -1) {
                fVar.l.add(eVar.f36423W.f36433d.f56566h);
                this.f56560b.f36423W.f36433d.f56566h.f56544k.add(fVar);
                fVar.f56539f = i10;
            } else if (i11 != -1) {
                fVar.l.add(eVar.f36423W.f36433d.f56567i);
                this.f56560b.f36423W.f36433d.f56567i.f56544k.add(fVar);
                fVar.f56539f = -i11;
            } else {
                fVar.f56535b = true;
                fVar.l.add(eVar.f36423W.f36433d.f56567i);
                this.f56560b.f36423W.f36433d.f56567i.f56544k.add(fVar);
            }
            m(this.f56560b.f36433d.f56566h);
            m(this.f56560b.f36433d.f56567i);
            return;
        }
        if (i10 != -1) {
            fVar.l.add(eVar.f36423W.f36435e.f56566h);
            this.f56560b.f36423W.f36435e.f56566h.f56544k.add(fVar);
            fVar.f56539f = i10;
        } else if (i11 != -1) {
            fVar.l.add(eVar.f36423W.f36435e.f56567i);
            this.f56560b.f36423W.f36435e.f56567i.f56544k.add(fVar);
            fVar.f56539f = -i11;
        } else {
            fVar.f56535b = true;
            fVar.l.add(eVar.f36423W.f36435e.f56567i);
            this.f56560b.f36423W.f36435e.f56567i.f56544k.add(fVar);
        }
        m(this.f56560b.f36435e.f56566h);
        m(this.f56560b.f36435e.f56567i);
    }

    @Override // p070d2.p
    public final void e() {
        e eVar = this.f56560b;
        int i10 = ((h) eVar).f36541z0;
        f fVar = this.f56566h;
        if (i10 == 1) {
            eVar.f36430b0 = fVar.f56540g;
        } else {
            eVar.f36432c0 = fVar.f56540g;
        }
    }

    @Override // p070d2.p
    public final void f() {
        this.f56566h.c();
    }

    @Override // p070d2.p
    public final boolean k() {
        return false;
    }

    public final void m(f fVar) {
        f fVar2 = this.f56566h;
        fVar2.f56544k.add(fVar);
        fVar.l.add(fVar2);
    }
}
