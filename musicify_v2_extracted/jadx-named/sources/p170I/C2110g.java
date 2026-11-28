package p170I;

import com.apple.android.music.playback.C13449BR;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p149Gj.C1722m;
import p295O1.C4292f;
import p334Pj.C4685k;
import p334Pj.InterfaceC4682h;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25549S;
import p984z0.C25555V;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: I.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2110g {

    /* JADX INFO: renamed from: a */
    public static final C2126l0<Float> f6830a = C2128m.m3508e(0.0f, 0.0f, null, 7);

    static {
        Object obj = C2163x1.f7006a;
        new C4292f(0.4f);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC25516D1 m3486a(float f10, InterfaceC2049E interfaceC2049E, String str, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        if ((i11 & 4) != 0) {
            str = "DpAnimation";
        }
        return m3488c(new C4292f(f10), C2118i1.f6835c, interfaceC2049E, null, str, interfaceC25604n, ((i10 << 3) & 896) | ((i10 << 6) & 57344), 8);
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC25516D1 m3487b(float f10, InterfaceC2049E interfaceC2049E, String str, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        int i12 = i11 & 2;
        C2126l0<Float> c2126l0 = f6830a;
        if (i12 != 0) {
            interfaceC2049E = c2126l0;
        }
        if ((i11 & 8) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        if (interfaceC2049E == c2126l0) {
            interfaceC25604n.mo31810P(1144089983);
            boolean z10 = (((i10 & 896) ^ C13449BR.showDescription) > 256 && interfaceC25604n.mo31814d(0.01f)) || (i10 & C13449BR.showDescription) == 256;
            Object objMo31795A = interfaceC25604n.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = C2128m.m3508e(0.0f, 0.0f, Float.valueOf(0.01f), 3);
                interfaceC25604n.mo31830t(objMo31795A);
            }
            interfaceC2049E = (C2126l0) objMo31795A;
            interfaceC25604n.mo31804J();
        } else {
            interfaceC25604n.mo31810P(1144199909);
            interfaceC25604n.mo31804J();
        }
        InterfaceC2049E interfaceC2049E2 = interfaceC2049E;
        int i13 = i10 << 3;
        return m3488c(Float.valueOf(f10), C2118i1.f6833a, interfaceC2049E2, Float.valueOf(0.01f), str2, interfaceC25604n, (i10 & 14) | (i13 & 7168) | (57344 & i13) | (i13 & 458752), 0);
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC25516D1 m3488c(Object obj, InterfaceC2077S0 interfaceC2077S0, InterfaceC2049E interfaceC2049E, Float f10, String str, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        InterfaceC2049E c2126l0 = interfaceC2049E;
        int i12 = 1;
        Object obj2 = InterfaceC25604n.a.f87992a;
        Float f11 = (i11 & 8) != 0 ? null : f10;
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (objMo31795A == obj2) {
            objMo31795A = C0558f.m1093h(null);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (objMo31795A2 == obj2) {
            objMo31795A2 = new C2098c(obj, interfaceC2077S0, f11);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        C2098c c2098c = (C2098c) objMo31795A2;
        InterfaceC25623t0 interfaceC25623t0M1095j = C0558f.m1095j(null, interfaceC25604n);
        if (f11 != null && (c2126l0 instanceof C2126l0)) {
            C2126l0 c2126l1 = (C2126l0) c2126l0;
            if (!C19981l.m26521c(c2126l1.f6860c, f11)) {
                c2126l0 = new C2126l0(c2126l1.f6858a, c2126l1.f6859b, f11);
            }
        }
        InterfaceC25623t0 interfaceC25623t0M1095j2 = C0558f.m1095j(c2126l0, interfaceC25604n);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (objMo31795A3 == obj2) {
            objMo31795A3 = C4685k.m6971a(-1, 6, null);
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        InterfaceC4682h interfaceC4682h = (InterfaceC4682h) objMo31795A3;
        boolean zMo31797C = interfaceC25604n.mo31797C(interfaceC4682h) | ((((i10 & 14) ^ 6) > 4 && interfaceC25604n.mo31797C(obj)) || (i10 & 6) == 4);
        Object objMo31795A4 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A4 == obj2) {
            objMo31795A4 = new C1722m(interfaceC4682h, i12, obj);
            interfaceC25604n.mo31830t(objMo31795A4);
        }
        C25549S c25549s = C25555V.f87862a;
        interfaceC25604n.mo31798D((InterfaceC21222a) objMo31795A4);
        boolean zMo31797C2 = interfaceC25604n.mo31797C(interfaceC4682h) | interfaceC25604n.mo31797C(c2098c) | interfaceC25604n.mo31809O(interfaceC25623t0M1095j2) | interfaceC25604n.mo31809O(interfaceC25623t0M1095j);
        Object objMo31795A5 = interfaceC25604n.mo31795A();
        if (zMo31797C2 || objMo31795A5 == obj2) {
            Object c2107f = new C2107f(interfaceC4682h, c2098c, interfaceC25623t0M1095j2, interfaceC25623t0M1095j, null);
            interfaceC25604n.mo31830t(c2107f);
            objMo31795A5 = c2107f;
        }
        C25555V.m31754g(interfaceC4682h, (InterfaceC21237p) objMo31795A5, interfaceC25604n);
        InterfaceC25516D1 interfaceC25516D1 = (InterfaceC25516D1) interfaceC25623t0.getValue();
        return interfaceC25516D1 == null ? c2098c.f6782c : interfaceC25516D1;
    }
}
