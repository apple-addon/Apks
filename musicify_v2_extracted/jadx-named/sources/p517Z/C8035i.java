package p517Z;

import android.view.autofill.AutofillValue;
import kotlin.Unit;
import p053C9.C0595k;
import p212K.C2964L0;
import p212K.C2982V;
import p315P0.C4561g;
import p315P0.InterfaceC4567m;
import p335Q.InterfaceC4709k;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.C24271l;
import p921w1.InterfaceC24253L;
import p964y1.EnumC25271a;

/* JADX INFO: renamed from: Z.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8035i extends C2982V {

    /* JADX INFO: renamed from: p0 */
    public boolean f27873p0;

    /* JADX INFO: renamed from: q0 */
    public InterfaceC21233l<? super Boolean, Unit> f27874q0;

    /* JADX INFO: renamed from: r0 */
    public final C2964L0 f27875r0;

    public C8035i() {
        throw null;
    }

    public C8035i(final boolean z10, InterfaceC4709k interfaceC4709k, boolean z11, boolean z12, C24271l c24271l, final InterfaceC21233l interfaceC21233l) {
        super(interfaceC4709k, null, z11, z12, null, c24271l, new InterfaceC21222a() { // from class: Z.h
            @Override // p803oi.InterfaceC21222a
            public final Object invoke() {
                interfaceC21233l.invoke(Boolean.valueOf(!z10));
                return Unit.f64582a;
            }
        });
        this.f27873p0 = z10;
        this.f27874q0 = interfaceC21233l;
        this.f27875r0 = new C2964L0(this, 2);
    }

    @Override // p212K.AbstractC2998c
    /* JADX INFO: renamed from: u2 */
    public final void mo4817u2(InterfaceC24253L interfaceC24253L) {
        C24249H.m30477q(interfaceC24253L, this.f27873p0 ? EnumC25271a.f86678On : EnumC25271a.Off);
        C24249H.m30467g(interfaceC24253L, InterfaceC4567m.a.f15458b);
        C24249H.m30470j(interfaceC24253L, new C4561g(AutofillValue.forToggle(this.f27873p0)));
        C24249H.m30464d(interfaceC24253L, new C0595k(interfaceC24253L, 4));
    }
}
