package p378S0;

import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p438V0.C7018z;
import p518Z0.AbstractC8041c;
import p757m1.InterfaceC20527k;

/* JADX INFO: renamed from: S0.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5668r {
    /* JADX INFO: renamed from: a */
    public static InterfaceC4280i m8259a(InterfaceC4280i interfaceC4280i, AbstractC8041c abstractC8041c, InterfaceC4274c interfaceC4274c, InterfaceC20527k interfaceC20527k, float f10, C7018z c7018z, int i10) {
        if ((i10 & 4) != 0) {
            interfaceC4274c = InterfaceC4274c.a.f14524e;
        }
        InterfaceC4274c interfaceC4274c2 = interfaceC4274c;
        if ((i10 & 8) != 0) {
            interfaceC20527k = InterfaceC20527k.a.f66634e;
        }
        InterfaceC20527k interfaceC20527k2 = interfaceC20527k;
        if ((i10 & 16) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        if ((i10 & 32) != 0) {
            c7018z = null;
        }
        return interfaceC4280i.mo6436d1(new C5667q(abstractC8041c, interfaceC4274c2, interfaceC20527k2, f11, c7018z));
    }
}
