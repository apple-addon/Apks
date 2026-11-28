package V;

import O.D0;
import O.O0;
import W.InterfaceC2648j0;
import com.apple.android.music.library3.X0;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O implements InterfaceC2648j0, O0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O0 f23048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Z f23049b;

    public O(O0 o10, Z z10) {
        this.f23049b = z10;
        this.f23048a = o10;
    }

    @Override // W.InterfaceC2648j0
    public final int a() {
        InterfaceC2523n interfaceC2523n = (InterfaceC2523n) p042bi.v.m0(this.f23049b.i().h());
        if (interfaceC2523n != null) {
            return interfaceC2523n.getIndex();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // W.InterfaceC2648j0
    public final int b(int i10) {
        Integer numValueOf;
        InterfaceC2523n interfaceC2523n;
        Z z10 = this.f23049b;
        E eI = z10.i();
        if (!eI.h().isEmpty()) {
            int iG = z10.g();
            if (i10 > a() || iG > i10) {
                int i11 = ((H) z10.f23084e.getValue()).f22999j;
                return (((((i11 - 1) * (i10 < z10.g() ? -1 : 1)) + (i10 - z10.g())) / i11) * X0.i(eI)) - z10.h();
            }
            List<InterfaceC2523n> listH = eI.h();
            int size = listH.size();
            int i12 = 0;
            while (true) {
                numValueOf = null;
                if (i12 >= size) {
                    interfaceC2523n = null;
                    break;
                }
                interfaceC2523n = listH.get(i12);
                if (interfaceC2523n.getIndex() == i10) {
                    break;
                }
                i12++;
            }
            InterfaceC2523n interfaceC2523n2 = interfaceC2523n;
            if (eI.a() == D0.Vertical) {
                if (interfaceC2523n2 != null) {
                    numValueOf = Integer.valueOf((int) (interfaceC2523n2.d() & 4294967295L));
                }
            } else if (interfaceC2523n2 != null) {
                numValueOf = Integer.valueOf((int) (interfaceC2523n2.d() >> 32));
            }
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
        }
        return 0;
    }

    @Override // O.O0
    public final float c(float f10) {
        return this.f23048a.c(f10);
    }

    @Override // W.InterfaceC2648j0
    public final void d(int i10) {
        this.f23049b.j(i10, 0, true);
    }

    @Override // W.InterfaceC2648j0
    public final int getItemCount() {
        return this.f23049b.i().k();
    }

    @Override // W.InterfaceC2648j0
    public final int t() {
        return this.f23049b.h();
    }

    @Override // W.InterfaceC2648j0
    public final int u() {
        return this.f23049b.g();
    }
}
