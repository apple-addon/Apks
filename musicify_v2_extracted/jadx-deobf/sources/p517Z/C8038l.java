package p517Z;

import android.view.autofill.AutofillValue;
import p212K.C2982V;
import p315P0.C4561g;
import p315P0.InterfaceC4567m;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;
import p964y1.EnumC25271a;

/* JADX INFO: renamed from: Z.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8038l extends C2982V {

    /* JADX INFO: renamed from: p0 */
    public EnumC25271a f27884p0;

    public C8038l() {
        throw null;
    }

    @Override // p212K.AbstractC2998c
    /* JADX INFO: renamed from: u2 */
    public final void mo4817u2(InterfaceC24253L interfaceC24253L) {
        C24249H.m30477q(interfaceC24253L, this.f27884p0);
        C24249H.m30467g(interfaceC24253L, InterfaceC4567m.a.f15458b);
        C24249H.m30470j(interfaceC24253L, new C4561g(AutofillValue.forToggle(this.f27884p0 != EnumC25271a.Indeterminate)));
        C24249H.m30464d(interfaceC24253L, new C8037k(interfaceC24253L, 0));
    }
}
