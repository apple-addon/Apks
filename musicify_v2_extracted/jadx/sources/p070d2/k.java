package p070d2;

import java.util.Iterator;
import p048c2.a;
import p048c2.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends p {
    @Override // p070d2.p, p070d2.d
    public final void a(d dVar) {
        a aVar = (a) this.f56560b;
        int i10 = aVar.f36373x0;
        f fVar = this.f56566h;
        Iterator it = fVar.l.iterator();
        int i11 = 0;
        int i12 = -1;
        while (it.hasNext()) {
            int i13 = ((f) it.next()).f56540g;
            if (i12 == -1 || i13 < i12) {
                i12 = i13;
            }
            if (i11 < i13) {
                i11 = i13;
            }
        }
        if (i10 == 0 || i10 == 2) {
            fVar.d(i12 + aVar.f36375z0);
        } else {
            fVar.d(i11 + aVar.f36375z0);
        }
    }

    @Override // p070d2.p
    public final void d() {
        e eVar = this.f56560b;
        if (eVar instanceof a) {
            f fVar = this.f56566h;
            fVar.f56535b = true;
            a aVar = (a) eVar;
            int i10 = aVar.f36373x0;
            boolean z10 = aVar.f36374y0;
            int i11 = 0;
            if (i10 == 0) {
                fVar.f56538e = f.a.LEFT;
                while (i11 < aVar.f36544w0) {
                    e eVar2 = aVar.f36543v0[i11];
                    if (z10 || eVar2.f36446j0 != 8) {
                        f fVar2 = eVar2.f36433d.f56566h;
                        fVar2.f56544k.add(fVar);
                        fVar.l.add(fVar2);
                    }
                    i11++;
                }
                m(this.f56560b.f36433d.f56566h);
                m(this.f56560b.f36433d.f56567i);
                return;
            }
            if (i10 == 1) {
                fVar.f56538e = f.a.RIGHT;
                while (i11 < aVar.f36544w0) {
                    e eVar3 = aVar.f36543v0[i11];
                    if (z10 || eVar3.f36446j0 != 8) {
                        f fVar3 = eVar3.f36433d.f56567i;
                        fVar3.f56544k.add(fVar);
                        fVar.l.add(fVar3);
                    }
                    i11++;
                }
                m(this.f56560b.f36433d.f56566h);
                m(this.f56560b.f36433d.f56567i);
                return;
            }
            if (i10 == 2) {
                fVar.f56538e = f.a.TOP;
                while (i11 < aVar.f36544w0) {
                    e eVar4 = aVar.f36543v0[i11];
                    if (z10 || eVar4.f36446j0 != 8) {
                        f fVar4 = eVar4.f36435e.f56566h;
                        fVar4.f56544k.add(fVar);
                        fVar.l.add(fVar4);
                    }
                    i11++;
                }
                m(this.f56560b.f36435e.f56566h);
                m(this.f56560b.f36435e.f56567i);
                return;
            }
            if (i10 != 3) {
                return;
            }
            fVar.f56538e = f.a.BOTTOM;
            while (i11 < aVar.f36544w0) {
                e eVar5 = aVar.f36543v0[i11];
                if (z10 || eVar5.f36446j0 != 8) {
                    f fVar5 = eVar5.f36435e.f56567i;
                    fVar5.f56544k.add(fVar);
                    fVar.l.add(fVar5);
                }
                i11++;
            }
            m(this.f56560b.f36435e.f56566h);
            m(this.f56560b.f36435e.f56567i);
        }
    }

    @Override // p070d2.p
    public final void e() {
        e eVar = this.f56560b;
        if (eVar instanceof a) {
            int i10 = ((a) eVar).f36373x0;
            f fVar = this.f56566h;
            if (i10 == 0 || i10 == 1) {
                eVar.f36430b0 = fVar.f56540g;
            } else {
                eVar.f36432c0 = fVar.f56540g;
            }
        }
    }

    @Override // p070d2.p
    public final void f() {
        this.f56561c = null;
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
