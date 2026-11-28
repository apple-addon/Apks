package com.apple.android.music.p586ui.modal;

import com.apple.android.music.library3.librarypin.C13017o;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p064Ck.C0720v;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2098c;
import p170I.C2104e;
import p195J3.C2448C;
import p294O0.InterfaceC4280i;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p379S1.C5684H;
import p389Sb.C6148t4;
import p398T0.C6219A;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p808p1.InterfaceC21430a1;
import p984z0.C25520F;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.X0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15407X0 {

    /* JADX INFO: renamed from: a */
    public static final float f52198a;

    /* JADX INFO: renamed from: b */
    public static final float f52199b;

    /* JADX INFO: renamed from: c */
    public static final float f52200c;

    /* JADX INFO: renamed from: d */
    public static final float f52201d = 1;

    /* JADX INFO: renamed from: e */
    public static final float f52202e;

    /* JADX INFO: renamed from: f */
    public static final float f52203f;

    static {
        float f10 = 10;
        f52198a = f10;
        float f11 = 16;
        f52199b = f11;
        f52200c = f11;
        f52202e = f11;
        f52203f = f10;
    }

    /* JADX INFO: renamed from: a */
    public static final void m19253a(final String title, final InterfaceC21233l onPinEntered, final InterfaceC21222a onDismissRequest, InterfaceC4280i.a aVar, final String str, final boolean z10, final int i10, InterfaceC25604n interfaceC25604n, final int i11) {
        C1852h c1852hM3073c;
        boolean z11;
        C25613q c25613q;
        final InterfaceC4280i.a aVar2;
        C19981l.m26525g(title, "title");
        C19981l.m26525g(onPinEntered, "onPinEntered");
        C19981l.m26525g(onDismissRequest, "onDismissRequest");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1466511095);
        int i12 = i11 | (c25613qMo31819i.mo31809O(title) ? 4 : 2) | (c25613qMo31819i.mo31797C(onPinEntered) ? 32 : 16) | (c25613qMo31819i.mo31797C(onDismissRequest) ? 256 : 128) | 3072 | (c25613qMo31819i.mo31809O(str) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31813c(z10) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31815e(i10) ? 1048576 : 524288);
        if ((599187 & i12) == 599186 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            aVar2 = aVar;
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            c25613qMo31819i.mo31810P(-1682494952);
            boolean z12 = (3670016 & i12) == 1048576;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z12 || objMo31795A == c26305a) {
                objMo31795A = C0558f.m1093h("");
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            Object objM3855d = C2448C.m3855d(-1682492696, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                objM3855d = new C6219A();
                c25613qMo31819i.mo31830t(objM3855d);
            }
            C6219A c6219a = (C6219A) objM3855d;
            c25613qMo31819i.m31917Y(false);
            InterfaceC21430a1 interfaceC21430a1 = (InterfaceC21430a1) c25613qMo31819i.mo31835y(C21471o0.f69659p);
            c25613qMo31819i.mo31810P(-1682488826);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = C2104e.m3484a(0.0f);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            C2098c c2098c = (C2098c) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            float fMo6312A1 = ((InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h)).mo6312A1(f52198a);
            Unit unit = Unit.f64582a;
            c25613qMo31819i.mo31810P(-1682473765);
            boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC21430a1);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A3 == c26305a) {
                objMo31795A3 = new C15395R0(c6219a, interfaceC21430a1, null);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A3, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1682464701);
            boolean zMo31809O2 = c25613qMo31819i.mo31809O(interfaceC21430a1);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31809O2 || objMo31795A4 == c26305a) {
                objMo31795A4 = new C0720v(interfaceC21430a1, 6);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31750c(unit, (InterfaceC21233l) objMo31795A4, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(i10);
            c25613qMo31819i.mo31810P(-1682461460);
            boolean zMo31797C = ((458752 & i12) == 131072) | c25613qMo31819i.mo31797C(c2098c) | c25613qMo31819i.mo31814d(fMo6312A1);
            Object objMo31795A5 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A5 == c26305a) {
                c1852hM3073c = null;
                objMo31795A5 = new C15397S0(z10, c2098c, fMo6312A1, null);
                c25613qMo31819i.mo31830t(objMo31795A5);
            } else {
                c1852hM3073c = null;
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(numValueOf, (InterfaceC21237p) objMo31795A5, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1682447139);
            if (str == null) {
                z11 = true;
            } else {
                z11 = true;
                c1852hM3073c = C1853i.m3073c(-36639175, true, new C15403V0(str, z10), c25613qMo31819i);
            }
            C1852h c1852h = c1852hM3073c;
            c25613qMo31819i.m31917Y(false);
            c25613q = c25613qMo31819i;
            C15457p.m19260b(onDismissRequest, aVar3, new C5684H(5, false, false), C1853i.m3073c(1114908893, z11, new C6148t4(title, 1), c25613qMo31819i), c1852h, C1853i.m3073c(-1064860405, z11, new C15399T0(onDismissRequest, interfaceC25623t0, onPinEntered, c6219a, title, c2098c, interfaceC21430a1), c25613qMo31819i), c25613q, ((i12 >> 6) & 14) | 200112, 0);
            aVar2 = aVar3;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(title, onPinEntered, onDismissRequest, aVar2, str, z10, i10, i11) { // from class: com.apple.android.music.ui.modal.P0

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f52129a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21233l f52130b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21222a f52131c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC4280i.a f52132d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ String f52133e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ boolean f52134f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ int f52135g;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    boolean z13 = this.f52134f;
                    int i13 = this.f52135g;
                    C15407X0.m19253a(this.f52129a, this.f52130b, this.f52131c, this.f52132d, this.f52133e, z13, i13, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m19254b(final InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(366214278);
        if ((((c25613qMo31819i.mo31815e(i10) ? 4 : 2) | i11 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16)) & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C25520F.m31681a(C21471o0.f69657n.mo31680b(EnumC4300n.Ltr), C1853i.m3073c(480907206, true, new C15405W0(interfaceC4280i, i10), c25613qMo31819i), c25613qMo31819i, 56);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(i10, i11, interfaceC4280i) { // from class: com.apple.android.music.ui.modal.Q0

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ int f52138a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC4280i f52139b;

                {
                    this.f52139b = interfaceC4280i;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    int i12 = this.f52138a;
                    C15407X0.m19254b(this.f52139b, (InterfaceC25604n) obj, i12, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
