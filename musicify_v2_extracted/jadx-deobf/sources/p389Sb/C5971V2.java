package p389Sb;

import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.common.coil.EnumC11823a;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p089E1.C0953M;
import p149Gj.C1708A;
import p170I.C2110g;
import p170I.C2128m;
import p195J3.C2444A;
import p212K.C2942A0;
import p294O0.InterfaceC4280i;
import p295O1.InterfaceC4289c;
import p438V0.C6966L;
import p438V0.C6992g;
import p518Z0.C8039a;
import p757m1.InterfaceC20527k;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p888u1.C23398c;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Sb.V2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5971V2 {
    /* JADX INFO: renamed from: a */
    public static final void m8371a(InterfaceC5943R2 interfaceC5943R2, int i10, InterfaceC20527k interfaceC20527k, InterfaceC4280i interfaceC4280i, InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, int i11) {
        int i12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-729838865);
        if ((i11 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(interfaceC5943R2) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31815e(i10) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC20527k) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 16384 : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i12 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            c25613qMo31819i.mo31810P(107544267);
            boolean z10 = (i12 & 57344) == 16384;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == c26305a) {
                objMo31795A = new C5950S2(0, interfaceC21222a);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280i, (InterfaceC21233l) objMo31795A);
            if (interfaceC5943R2 instanceof InterfaceC5943R2.b) {
                c25613qMo31819i.mo31810P(-960925540);
                c25613qMo31819i.mo31810P(107550504);
                C6992g c6992g = ((InterfaceC5943R2.b) interfaceC5943R2).f19999a;
                boolean zMo31809O = c25613qMo31819i.mo31809O(c6992g);
                Object objMo31795A2 = c25613qMo31819i.mo31795A();
                if (zMo31809O || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C8039a(c6992g);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c25613qMo31819i.m31917Y(false);
                C2942A0.m4779a((C8039a) objMo31795A2, null, interfaceC4280iM9336a, null, interfaceC20527k, 0.0f, null, c25613qMo31819i, 56 | ((i12 << 6) & 57344), 104);
                c25613qMo31819i.m31917Y(false);
            } else if (interfaceC5943R2.equals(InterfaceC5943R2.c.f20001a)) {
                c25613qMo31819i.mo31810P(-960673200);
                C2942A0.m4779a(C23398c.m29691a(i10, c25613qMo31819i, (i12 >> 3) & 14), null, interfaceC4280iM9336a, null, interfaceC20527k, 0.0f, null, c25613qMo31819i, 56 | ((i12 << 6) & 57344), 104);
                c25613qMo31819i.m31917Y(false);
            } else {
                if (!interfaceC5943R2.equals(InterfaceC5943R2.a.f19998a)) {
                    throw C2444A.m3845a(107546173, c25613qMo31819i, false);
                }
                c25613qMo31819i.mo31810P(107571401);
                C0953M.m1662c(interfaceC4280i, c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C5957T2(interfaceC5943R2, i10, interfaceC20527k, interfaceC4280i, interfaceC21222a, i11);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC5943R2 m8372b(String str, float f10, float f11, float f12, String str2, InterfaceC25604n interfaceC25604n) {
        InterfaceC25623t0 interfaceC25623t0;
        interfaceC25604n.mo31810P(2139888171);
        String strM16011a = EnumC11823a.PNG.m16011a();
        Context context = (Context) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
        InterfaceC4289c interfaceC4289c = (InterfaceC4289c) interfaceC25604n.mo31835y(C21471o0.f69651h);
        int iMo6324x0 = interfaceC4289c.mo6324x0(f10);
        int iMo6324x1 = interfaceC4289c.mo6324x0(f11);
        if (str == null || C1708A.m2860Q(str)) {
            InterfaceC5943R2.c cVar = InterfaceC5943R2.c.f20001a;
            interfaceC25604n.mo31804J();
            return cVar;
        }
        if (iMo6324x0 <= 0 || iMo6324x1 <= 0) {
            InterfaceC5943R2.a aVar = InterfaceC5943R2.a.f19998a;
            interfaceC25604n.mo31804J();
            return aVar;
        }
        interfaceC25604n.mo31810P(1654393131);
        boolean zMo31809O = interfaceC25604n.mo31809O(str) | interfaceC25604n.mo31815e(iMo6324x0) | interfaceC25604n.mo31815e(iMo6324x1) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM16011a);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (zMo31809O || objMo31795A == obj) {
            objMo31795A = C0558f.m1093h(InterfaceC5943R2.a.f19998a);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) objMo31795A;
        interfaceC25604n.mo31804J();
        Object[] objArr = {str, Integer.valueOf(iMo6324x0), Integer.valueOf(iMo6324x1), Float.valueOf(f12), str2, strM16011a};
        interfaceC25604n.mo31810P(1654406317);
        boolean zMo31797C = interfaceC25604n.mo31797C(context) | interfaceC25604n.mo31809O(str) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM16011a) | interfaceC25604n.mo31815e(iMo6324x0) | interfaceC25604n.mo31815e(iMo6324x1) | interfaceC25604n.mo31809O(interfaceC25623t1);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A2 == obj) {
            interfaceC25623t0 = interfaceC25623t1;
            Object c5964u2 = new C5964U2(context, str, f12, str2, strM16011a, iMo6324x0, iMo6324x1, interfaceC25623t0, null);
            interfaceC25604n.mo31830t(c5964u2);
            objMo31795A2 = c5964u2;
        } else {
            interfaceC25623t0 = interfaceC25623t1;
        }
        interfaceC25604n.mo31804J();
        C25555V.m31755h(objArr, (InterfaceC21237p) objMo31795A2, interfaceC25604n);
        InterfaceC5943R2 interfaceC5943R2 = (InterfaceC5943R2) interfaceC25623t0.getValue();
        interfaceC25604n.mo31804J();
        return interfaceC5943R2;
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC25516D1 m8373c(InterfaceC5943R2 artwork, String str, InterfaceC25604n interfaceC25604n) {
        C19981l.m26525g(artwork, "artwork");
        interfaceC25604n.mo31810P(899376556);
        float f10 = artwork instanceof InterfaceC5943R2.a ? 0.0f : 1.0f;
        InterfaceC5943R2.b bVar = artwork instanceof InterfaceC5943R2.b ? (InterfaceC5943R2.b) artwork : null;
        InterfaceC25516D1 interfaceC25516D1M3487b = C2110g.m3487b(f10, (bVar == null || !bVar.f20000b) ? C2128m.m3509f(100, 0, null, 6) : C2128m.m3507d(), str, interfaceC25604n, 3072, 20);
        interfaceC25604n.mo31804J();
        return interfaceC25516D1M3487b;
    }
}
