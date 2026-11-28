package p437V;

import bi.C10083v;
import com.apple.android.music.library3.C12960X0;
import java.util.List;
import p293O.EnumC4150D0;
import p293O.InterfaceC4172O0;
import p457W.InterfaceC7333j0;

/* JADX INFO: renamed from: V.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6914O implements InterfaceC7333j0, InterfaceC4172O0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4172O0 f23343a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6924Z f23344b;

    public C6914O(InterfaceC4172O0 interfaceC4172O0, C6924Z c6924z) {
        this.f23344b = c6924z;
        this.f23343a = interfaceC4172O0;
    }

    @Override // p457W.InterfaceC7333j0
    /* JADX INFO: renamed from: a */
    public final int mo8749a() {
        InterfaceC6942n interfaceC6942n = (InterfaceC6942n) C10083v.m14457m0(this.f23344b.m9318i().mo9285h());
        if (interfaceC6942n != null) {
            return interfaceC6942n.getIndex();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p457W.InterfaceC7333j0
    /* JADX INFO: renamed from: b */
    public final int mo8750b(int i10) {
        Integer numValueOf;
        InterfaceC6942n interfaceC6942n;
        C6924Z c6924z = this.f23344b;
        InterfaceC6904E interfaceC6904EM9318i = c6924z.m9318i();
        if (!interfaceC6904EM9318i.mo9285h().isEmpty()) {
            int iM9316g = c6924z.m9316g();
            if (i10 > mo8749a() || iM9316g > i10) {
                int i11 = ((C6907H) c6924z.f23380e.getValue()).f23291j;
                return (((((i11 - 1) * (i10 < c6924z.m9316g() ? -1 : 1)) + (i10 - c6924z.m9316g())) / i11) * C12960X0.m16707i(interfaceC6904EM9318i)) - c6924z.m9317h();
            }
            List<InterfaceC6942n> listMo9285h = interfaceC6904EM9318i.mo9285h();
            int size = listMo9285h.size();
            int i12 = 0;
            while (true) {
                numValueOf = null;
                if (i12 >= size) {
                    interfaceC6942n = null;
                    break;
                }
                interfaceC6942n = listMo9285h.get(i12);
                if (interfaceC6942n.getIndex() == i10) {
                    break;
                }
                i12++;
            }
            InterfaceC6942n interfaceC6942n2 = interfaceC6942n;
            if (interfaceC6904EM9318i.mo9280a() == EnumC4150D0.Vertical) {
                if (interfaceC6942n2 != null) {
                    numValueOf = Integer.valueOf((int) (interfaceC6942n2.mo9292d() & 4294967295L));
                }
            } else if (interfaceC6942n2 != null) {
                numValueOf = Integer.valueOf((int) (interfaceC6942n2.mo9292d() >> 32));
            }
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
        }
        return 0;
    }

    @Override // p293O.InterfaceC4172O0
    /* JADX INFO: renamed from: c */
    public final float mo6310c(float f10) {
        return this.f23343a.mo6310c(f10);
    }

    @Override // p457W.InterfaceC7333j0
    /* JADX INFO: renamed from: d */
    public final void mo8751d(int i10) {
        this.f23344b.m9319j(i10, 0, true);
    }

    @Override // p457W.InterfaceC7333j0
    public final int getItemCount() {
        return this.f23344b.m9318i().mo9287k();
    }

    @Override // p457W.InterfaceC7333j0
    /* JADX INFO: renamed from: t */
    public final int mo8752t() {
        return this.f23344b.m9317h();
    }

    @Override // p457W.InterfaceC7333j0
    /* JADX INFO: renamed from: u */
    public final int mo8753u() {
        return this.f23344b.m9316g();
    }
}
