package p682i0;

import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import kotlin.Unit;
import p048C4.C0558f;
import p151H0.C1852h;
import p212K.C2974Q0;
import p212K.C2975R0;
import p212K.EnumC2970O0;
import p292Nj.C4054H;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p610e0.InterfaceC18222g;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21222a;
import p984z0.C25512C0;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: i0.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19031c implements InterfaceC19037i {

    /* JADX INFO: renamed from: a */
    public final C1852h f60955a;

    /* JADX INFO: renamed from: b */
    public final C2974Q0 f60956b = new C2974Q0();

    /* JADX INFO: renamed from: c */
    public final C25512C0 f60957c = C0558f.m1093h(null);

    /* JADX INFO: renamed from: i0.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC18222g {

        /* JADX INFO: renamed from: a */
        public final InterfaceC19036h f60958a;

        /* JADX INFO: renamed from: b */
        public final C4677c f60959b = C4685k.m6971a(0, 7, null);

        public a(InterfaceC19036h interfaceC19036h) {
            this.f60958a = interfaceC19036h;
        }

        @Override // p610e0.InterfaceC18222g
        public final void close() {
            this.f60959b.mo6950e(Unit.f64582a);
        }
    }

    public C19031c(C1852h c1852h) {
        this.f60955a = c1852h;
    }

    @Override // p682i0.InterfaceC19037i
    /* JADX INFO: renamed from: a */
    public final Object mo24728a(InterfaceC19036h interfaceC19036h, AbstractC18781i abstractC18781i) {
        C19032d c19032d = new C19032d(this, new a(interfaceC19036h), null);
        EnumC2970O0 enumC2970O0 = EnumC2970O0.Default;
        C2974Q0 c2974q0 = this.f60956b;
        c2974q0.getClass();
        Object objM6146e = C4054H.m6146e(new C2975R0(enumC2970O0, c2974q0, c19032d, null), abstractC18781i);
        return objM6146e == EnumC18475a.COROUTINE_SUSPENDED ? objM6146e : Unit.f64582a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final void m25253b(InterfaceC21222a<? extends InterfaceC20458A> interfaceC21222a, InterfaceC25604n interfaceC25604n, int i10) {
        InterfaceC21222a<? extends InterfaceC20458A> interfaceC21222a2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(723898654);
        int i11 = (c25613qMo31819i.mo31809O(this) ? 32 : 16) | i10;
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 19) != 18)) {
            a aVar = (a) this.f60957c.getValue();
            if (aVar == null) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new C19029a(this, interfaceC21222a, i10, 0);
                    return;
                }
                return;
            }
            interfaceC21222a2 = interfaceC21222a;
            this.f60955a.mo3070k(aVar, aVar.f60958a, interfaceC21222a2, c25613qMo31819i, Integer.valueOf(C13449BR.showDescription));
        } else {
            interfaceC21222a2 = interfaceC21222a;
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new C19030b(i10, 0, this, interfaceC21222a2);
        }
    }
}
