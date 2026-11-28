package p152H1;

import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.android.gms.internal.measurement.C16964E5;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.InterfaceC16957D5;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p089E1.C0953M;
import p149Gj.C1708A;
import p151H0.C1852h;
import p212K.C2967N;
import p292Nj.C4130u0;
import p294O0.InterfaceC4280i;
import p326Pb.C4604f;
import p371Re.InterfaceC5193Q;
import p378S0.C5662l;
import p480X2.C7607j;
import p480X2.C7618u;
import p632f3.AbstractC18383a;
import p667h6.InterfaceC18880f;
import p723k0.C19632b;
import p723k0.C19638h;
import p740l0.C20086n;
import p769n0.C20717d;
import p803oi.InterfaceC21233l;
import p883tb.C23313f;
import p883tb.C23314g;
import p984z0.C25520F;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p985z1.C25664W;

/* JADX INFO: renamed from: H1.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1878n implements InterfaceC5193Q, InterfaceC18880f {

    /* JADX INFO: renamed from: b */
    public static C4604f f6052b;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6053a;

    public /* synthetic */ C1878n(int i10) {
        this.f6053a = i10;
    }

    /* JADX INFO: renamed from: c */
    public static final void m3120c(InterfaceC4280i interfaceC4280i, InterfaceC21233l interfaceC21233l, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-932836462);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? 32 : 16;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 19) != 18)) {
            C0953M.m1662c(C5662l.m8256a(interfaceC4280i, interfaceC21233l), c25613qMo31819i);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C2967N(interfaceC4280i, interfaceC21233l, i10, 0);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m3121d(AbstractC18383a abstractC18383a, C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1991437157);
        if ((((c25613qMo31819i.mo31809O(abstractC18383a) ? 4 : 2) | i10) & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
            }
            c25613qMo31819i.m31918Z();
            C25520F.m31681a(C7607j.f25865e.mo31680b(abstractC18383a), c1852h, c25613qMo31819i, 48);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C7618u(i10, 0, abstractC18383a, c1852h);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final C4604f m3122e() {
        synchronized (C19965G.f64588a.mo26494b(C4604f.class)) {
            try {
                if (f6052b == null) {
                    f6052b = new C4604f();
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C4604f c4604f = f6052b;
        if (c4604f != null) {
            return c4604f;
        }
        C19981l.m26531m("storeApiUtilInstance");
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m3123f(float[] fArr, float[] fArr2) {
        if (fArr.length < 16 || fArr2.length < 16) {
            return false;
        }
        float f10 = fArr[0];
        float f11 = fArr[1];
        float f12 = fArr[2];
        float f13 = fArr[3];
        float f14 = fArr[4];
        float f15 = fArr[5];
        float f16 = fArr[6];
        float f17 = fArr[7];
        float f18 = fArr[8];
        float f19 = fArr[9];
        float f20 = fArr[10];
        float f21 = fArr[11];
        float f22 = fArr[12];
        float f23 = fArr[13];
        float f24 = fArr[14];
        float f25 = fArr[15];
        float f26 = (f10 * f15) - (f11 * f14);
        float f27 = (f10 * f16) - (f12 * f14);
        float f28 = (f10 * f17) - (f13 * f14);
        float f29 = (f11 * f16) - (f12 * f15);
        float f30 = (f11 * f17) - (f13 * f15);
        float f31 = (f12 * f17) - (f13 * f16);
        float f32 = (f18 * f23) - (f19 * f22);
        float f33 = (f18 * f24) - (f20 * f22);
        float f34 = (f18 * f25) - (f21 * f22);
        float f35 = (f19 * f24) - (f20 * f23);
        float f36 = (f19 * f25) - (f21 * f23);
        float f37 = (f20 * f25) - (f21 * f24);
        float f38 = (f31 * f32) + (((f29 * f34) + ((f28 * f35) + ((f26 * f37) - (f27 * f36)))) - (f30 * f33));
        if (f38 != 0.0f) {
            float f39 = 1.0f / f38;
            fArr2[0] = ((f17 * f35) + ((f15 * f37) - (f16 * f36))) * f39;
            fArr2[1] = (((f12 * f36) + ((-f11) * f37)) - (f13 * f35)) * f39;
            fArr2[2] = ((f25 * f29) + ((f23 * f31) - (f24 * f30))) * f39;
            fArr2[3] = (((f20 * f30) + ((-f19) * f31)) - (f21 * f29)) * f39;
            float f40 = -f14;
            fArr2[4] = (((f16 * f34) + (f40 * f37)) - (f17 * f33)) * f39;
            fArr2[5] = ((f13 * f33) + ((f37 * f10) - (f12 * f34))) * f39;
            float f41 = -f22;
            fArr2[6] = (((f24 * f28) + (f41 * f31)) - (f25 * f27)) * f39;
            fArr2[7] = ((f21 * f27) + ((f31 * f18) - (f20 * f28))) * f39;
            fArr2[8] = ((f17 * f32) + ((f14 * f36) - (f15 * f34))) * f39;
            fArr2[9] = (((f34 * f11) + ((-f10) * f36)) - (f13 * f32)) * f39;
            fArr2[10] = ((f25 * f26) + ((f22 * f30) - (f23 * f28))) * f39;
            fArr2[11] = (((f28 * f19) + ((-f18) * f30)) - (f21 * f26)) * f39;
            fArr2[12] = (((f15 * f33) + (f40 * f35)) - (f16 * f32)) * f39;
            fArr2[13] = ((f12 * f32) + ((f10 * f35) - (f11 * f33))) * f39;
            fArr2[14] = (((f23 * f27) + (f41 * f29)) - (f24 * f26)) * f39;
            fArr2[15] = ((f20 * f26) + ((f18 * f29) - (f19 * f27))) * f39;
        }
        return !(f38 == 0.0f);
    }

    /* JADX INFO: renamed from: g */
    public static final void m3124g(C19638h c19638h, C19632b c19632b, C19632b c19632b2, C20086n c20086n, boolean z10) {
        C0212c<C20086n.a> c0212c = c20086n.f64956a;
        int i10 = c0212c.f734c;
        if (i10 > 1) {
            c19638h.m26208b(new C20717d(0, c19632b.f63340c.toString(), c19632b2.f63340c.toString(), c19632b.f63341d, c19632b2.f63341d, 0L, false, 32));
            return;
        }
        if (i10 == 1) {
            C20086n.a aVar = c0212c.f732a[0];
            long jM6260d = C4130u0.m6260d(aVar.f64960c, aVar.f64961d);
            long jM26637c = c20086n.m26637c();
            if (C25664W.m31988d(jM6260d) && C25664W.m31988d(jM26637c)) {
                return;
            }
            c19638h.m26208b(new C20717d(C25664W.m31991g(jM6260d), C4130u0.m6271o(jM6260d, c19632b), C4130u0.m6271o(jM26637c, c19632b2), c19632b.f63341d, c19632b2.f63341d, 0L, z10, 32));
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m3125h(Response response) {
        C19981l.m26525g(response, "<this>");
        int statusCode = response.getStatusCode();
        if (200 > statusCode || statusCode >= 300) {
            throw new C23314g(response.getStatusCode(), null, null, null, 14);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m3126i(C23313f c23313f) {
        C19981l.m26525g(c23313f, "<this>");
        B b10 = c23313f.f77956b;
        int statusCode = b10.getStatusCode();
        if (200 > statusCode || statusCode >= 300) {
            String strContentType = b10.contentType();
            throw new C23314g(b10.getStatusCode(), null, (strContentType == null || !(C1708A.m2849F(strContentType, "json", false) || C1708A.m2849F(strContentType, "xml", false))) ? null : b10.bodyAsString(), strContentType, 2);
        }
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f6053a) {
            case 4:
                return Boolean.valueOf(((InterfaceC16957D5) C16964E5.f54871b.get()).mo20762b());
            default:
                return ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20950s0();
        }
    }

    @Override // p667h6.InterfaceC18880f
    /* JADX INFO: renamed from: b */
    public boolean mo3127b() {
        return true;
    }

    @Override // p667h6.InterfaceC18880f
    public void shutdown() {
    }
}
