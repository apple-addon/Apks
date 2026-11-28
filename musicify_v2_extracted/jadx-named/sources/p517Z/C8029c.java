package p517Z;

import p212K.C2950E0;
import p294O0.C4279h;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p803oi.InterfaceC21222a;
import p808p1.C21390G0;
import p920w0.C23889D3;
import p921w1.C24271l;

/* JADX INFO: renamed from: Z.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8029c {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC4280i m10558a(InterfaceC4280i interfaceC4280i, boolean z10, InterfaceC4709k interfaceC4709k, C23889D3 c23889d3, boolean z11, C24271l c24271l, InterfaceC21222a interfaceC21222a) {
        InterfaceC4280i interfaceC4280iM6433a;
        if (c23889d3 != null) {
            interfaceC4280iM6433a = new C8027a(z10, interfaceC4709k, c23889d3, false, z11, c24271l, interfaceC21222a);
        } else if (c23889d3 == null) {
            interfaceC4280iM6433a = new C8027a(z10, interfaceC4709k, null, false, z11, c24271l, interfaceC21222a);
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            if (interfaceC4709k != null) {
                interfaceC4280iM6433a = C2950E0.m4784a(aVar, interfaceC4709k, c23889d3).mo6436d1(new C8027a(z10, interfaceC4709k, null, false, z11, c24271l, interfaceC21222a));
            } else {
                interfaceC4280iM6433a = C4279h.m6433a(aVar, C21390G0.f69483a, new C8028b(c23889d3, z10, z11, c24271l, interfaceC21222a));
            }
        }
        return interfaceC4280i.mo6436d1(interfaceC4280iM6433a);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC4280i m10559b(InterfaceC4280i interfaceC4280i, boolean z10, boolean z11, C24271l c24271l, InterfaceC21222a interfaceC21222a, int i10) {
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        return interfaceC4280i.mo6436d1(new C8027a(z10, null, null, true, z11, c24271l, interfaceC21222a));
    }
}
