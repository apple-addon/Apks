package p517Z;

import p212K.C2955H;
import p294O0.C4279h;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p808p1.C21390G0;
import p920w0.C23889D3;
import p920w0.C24128k2;
import p921w1.C24271l;
import p964y1.EnumC25271a;

/* JADX INFO: renamed from: Z.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8033g {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC4280i m10560a(C24128k2 c24128k2, boolean z10, InterfaceC4709k interfaceC4709k, boolean z11, C24271l c24271l, InterfaceC21233l interfaceC21233l) {
        return c24128k2.mo6436d1(new C8031e(z10, interfaceC4709k, false, z11, c24271l, interfaceC21233l));
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC4280i m10561b(InterfaceC4280i interfaceC4280i, boolean z10, C24271l c24271l, C2955H c2955h) {
        return interfaceC4280i.mo6436d1(new C8031e(z10, null, true, true, c24271l, c2955h));
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC4280i m10562c(InterfaceC21222a interfaceC21222a, C23889D3 c23889d3, C24271l c24271l, EnumC25271a enumC25271a, boolean z10) {
        if (c23889d3 != null) {
            return new C8036j(enumC25271a, null, c23889d3, z10, c24271l, interfaceC21222a);
        }
        if (c23889d3 == null) {
            return new C8036j(enumC25271a, null, null, z10, c24271l, interfaceC21222a);
        }
        return C4279h.m6433a(InterfaceC4280i.a.f14547a, C21390G0.f69483a, new C8032f(interfaceC21222a, c23889d3, c24271l, enumC25271a, z10));
    }
}
