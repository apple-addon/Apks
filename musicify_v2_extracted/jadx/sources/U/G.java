package U;

import O.O0;
import W.InterfaceC2648j0;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G implements InterfaceC2648j0, O0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O0 f21592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ L f21593b;

    public G(O0 o10, L l) {
        this.f21593b = l;
        this.f21592a = o10;
    }

    @Override // W.InterfaceC2648j0
    public final int a() {
        InterfaceC2412l interfaceC2412l = (InterfaceC2412l) p042bi.v.m0(this.f21593b.j().h());
        if (interfaceC2412l != null) {
            return interfaceC2412l.getIndex();
        }
        return 0;
    }

    @Override // W.InterfaceC2648j0
    public final int b(int i10) {
        InterfaceC2412l interfaceC2412l;
        L l = this.f21593b;
        w wVarJ = l.j();
        if (!wVarJ.h().isEmpty()) {
            int iH = l.h();
            if (i10 > a() || iH > i10) {
                return ((i10 - l.h()) * Bh.b.l(wVarJ)) - l.i();
            }
            List<InterfaceC2412l> listH = wVarJ.h();
            int size = listH.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    interfaceC2412l = null;
                    break;
                }
                interfaceC2412l = listH.get(i11);
                if (interfaceC2412l.getIndex() == i10) {
                    break;
                }
                i11++;
            }
            InterfaceC2412l interfaceC2412l2 = interfaceC2412l;
            if (interfaceC2412l2 != null) {
                return interfaceC2412l2.a();
            }
        }
        return 0;
    }

    @Override // O.O0
    public final float c(float f10) {
        return this.f21592a.c(f10);
    }

    @Override // W.InterfaceC2648j0
    public final void d(int i10) {
        this.f21593b.l(i10, 0, true);
    }

    @Override // W.InterfaceC2648j0
    public final int getItemCount() {
        return this.f21593b.j().k();
    }

    @Override // W.InterfaceC2648j0
    public final int t() {
        return this.f21593b.i();
    }

    @Override // W.InterfaceC2648j0
    public final int u() {
        return this.f21593b.h();
    }
}
