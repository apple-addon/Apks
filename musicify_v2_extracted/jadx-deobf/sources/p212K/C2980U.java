package p212K;

import android.view.KeyEvent;
import p294O0.C4279h;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p649g1.C18621a;
import p649g1.C18623c;
import p803oi.InterfaceC21222a;
import p808p1.C21390G0;
import p920w0.C23889D3;
import p921w1.C24271l;

/* JADX INFO: renamed from: K.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2980U {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC4280i m4799a(InterfaceC4280i interfaceC4280i, InterfaceC4709k interfaceC4709k, InterfaceC2944B0 interfaceC2944B0, boolean z10, C24271l c24271l, InterfaceC21222a interfaceC21222a) {
        InterfaceC4280i interfaceC4280iM6433a;
        if (interfaceC2944B0 instanceof InterfaceC2958I0) {
            interfaceC4280iM6433a = new C2969O(interfaceC4709k, (InterfaceC2958I0) interfaceC2944B0, false, z10, null, c24271l, interfaceC21222a);
        } else if (interfaceC2944B0 == null) {
            interfaceC4280iM6433a = new C2969O(interfaceC4709k, null, false, z10, null, c24271l, interfaceC21222a);
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            if (interfaceC4709k != null) {
                interfaceC4280iM6433a = C2950E0.m4784a(aVar, interfaceC4709k, interfaceC2944B0).mo6436d1(new C2969O(interfaceC4709k, null, false, z10, null, c24271l, interfaceC21222a));
            } else {
                interfaceC4280iM6433a = C4279h.m6433a(aVar, C21390G0.f69483a, new C2976S(interfaceC2944B0, z10, c24271l, interfaceC21222a));
            }
        }
        return interfaceC4280i.mo6436d1(interfaceC4280iM6433a);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC4280i m4800b(InterfaceC4280i interfaceC4280i, InterfaceC4709k interfaceC4709k, InterfaceC2958I0 interfaceC2958I0, boolean z10, C24271l c24271l, InterfaceC21222a interfaceC21222a, int i10) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        boolean z11 = z10;
        if ((i10 & 16) != 0) {
            c24271l = null;
        }
        return m4799a(interfaceC4280i, interfaceC4709k, interfaceC2958I0, z11, c24271l, interfaceC21222a);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC4280i m4801c(InterfaceC4280i interfaceC4280i, boolean z10, String str, C24271l c24271l, InterfaceC21222a interfaceC21222a, int i10) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return interfaceC4280i.mo6436d1(new C2969O(null, null, true, z10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : c24271l, interfaceC21222a));
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC4280i m4802d(InterfaceC4280i interfaceC4280i, InterfaceC4709k interfaceC4709k, C23889D3 c23889d3, boolean z10, InterfaceC21222a interfaceC21222a, InterfaceC21222a interfaceC21222a2, int i10) {
        InterfaceC4280i interfaceC4280iM6433a;
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        boolean z11 = z10;
        if ((i10 & 64) != 0) {
            interfaceC21222a = null;
        }
        InterfaceC21222a interfaceC21222a3 = interfaceC21222a;
        if (c23889d3 != null) {
            interfaceC4280iM6433a = new C2988Y(interfaceC4709k, c23889d3, false, z11, interfaceC21222a2, interfaceC21222a3);
        } else if (c23889d3 == null) {
            interfaceC4280iM6433a = new C2988Y(interfaceC4709k, null, false, z11, interfaceC21222a2, interfaceC21222a3);
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            if (interfaceC4709k != null) {
                interfaceC4280iM6433a = C2950E0.m4784a(aVar, interfaceC4709k, c23889d3).mo6436d1(new C2988Y(interfaceC4709k, null, false, z11, interfaceC21222a2, interfaceC21222a3));
            } else {
                interfaceC4280iM6433a = C4279h.m6433a(aVar, C21390G0.f69483a, new C2978T(c23889d3, z11, interfaceC21222a2, interfaceC21222a3));
            }
        }
        return interfaceC4280i.mo6436d1(interfaceC4280iM6433a);
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC4280i m4803e(InterfaceC4280i interfaceC4280i, InterfaceC21222a interfaceC21222a, InterfaceC21222a interfaceC21222a2) {
        return interfaceC4280i.mo6436d1(new C2988Y(null, null, true, true, interfaceC21222a2, interfaceC21222a));
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m4804f(KeyEvent keyEvent) {
        long jM24754i = C18623c.m24754i(keyEvent);
        int i10 = C18621a.f60011F;
        return C18621a.m24746a(jM24754i, C18621a.f60019h) || C18621a.m24746a(jM24754i, C18621a.f60029r) || C18621a.m24746a(jM24754i, C18621a.f60010E) || C18621a.m24746a(jM24754i, C18621a.f60028q);
    }
}
