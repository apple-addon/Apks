package U;

import O.D0;
import W.InterfaceC2657p;

/* JADX INFO: renamed from: U.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2407g implements InterfaceC2657p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L f21662a;

    public C2407g(L l) {
        this.f21662a = l;
    }

    @Override // W.InterfaceC2657p
    public final int a() {
        int i10;
        L l = this.f21662a;
        if (l.j().h().isEmpty()) {
            return 0;
        }
        w wVarJ = l.j();
        int iC = (int) (wVarJ.a() == D0.Vertical ? wVarJ.c() & 4294967295L : wVarJ.c() >> 32);
        int iL = Bh.b.l(l.j());
        if (iL != 0 && (i10 = iC / iL) >= 1) {
            return i10;
        }
        return 1;
    }

    @Override // W.InterfaceC2657p
    public final boolean b() {
        return !this.f21662a.j().h().isEmpty();
    }

    @Override // W.InterfaceC2657p
    public final int c() {
        return Math.max(0, this.f21662a.h());
    }

    @Override // W.InterfaceC2657p
    public final int d() {
        return Math.min(getItemCount() - 1, ((InterfaceC2412l) p042bi.v.l0(this.f21662a.j().h())).getIndex());
    }

    @Override // W.InterfaceC2657p
    public final int getItemCount() {
        return this.f21662a.j().k();
    }
}
