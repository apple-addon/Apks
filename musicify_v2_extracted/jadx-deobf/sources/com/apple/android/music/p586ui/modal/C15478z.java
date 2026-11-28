package com.apple.android.music.p586ui.modal;

import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p212K.C3058w;
import p228Kf.C3300f;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5589f1;
import p379S1.C5684H;
import p438V0.C7017y;
import p507Y9.C7954e;
import p539a0.C8364g;
import p539a0.C8365h;
import p568bc.C9927l;
import p581cb.C10274v0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C24149n;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15478z {
    /* JADX WARN: Code duplicated, block: B:47:0x0090  */
    /* JADX WARN: Code duplicated, block: B:49:0x0096  */
    /* JADX WARN: Code duplicated, block: B:50:0x0099  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:76:0x0137  */
    /* JADX WARN: Code duplicated, block: B:77:0x0139  */
    /* JADX WARN: Code duplicated, block: B:80:0x0140 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:81:0x0142  */
    /* JADX WARN: Code duplicated, block: B:85:0x01af  */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m19266a(String str, final String str2, final String str3, final boolean z10, boolean z11, final InterfaceC21222a onDismissRequest, final InterfaceC21222a onPositiveClick, InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        String str4;
        int i12;
        boolean z12;
        int i13;
        boolean z13;
        InterfaceC25604n.a.C26305a c26305a;
        Object objMo31795A;
        boolean z14;
        Object objMo31795A2;
        C25613q c25613q;
        final boolean z15;
        final String str5;
        final InterfaceC21222a interfaceC21222a2;
        C25550S0 c25550s0M31919a0;
        int i14;
        int i15;
        C19981l.m26525g(onDismissRequest, "onDismissRequest");
        C19981l.m26525g(onPositiveClick, "onPositiveClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-629729622);
        int i16 = i11 & 1;
        if (i16 != 0) {
            i12 = i10 | 6;
            str4 = str;
        } else if ((i10 & 6) == 0) {
            str4 = str;
            i12 = (c25613qMo31819i.mo31809O(str4) ? 4 : 2) | i10;
        } else {
            str4 = str;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(str2) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31809O(str3) ? 256 : 128;
        }
        int i17 = i12 | 3072;
        if ((i10 & 24576) == 0) {
            i17 |= c25613qMo31819i.mo31813c(z10) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        int i18 = i11 & 32;
        if (i18 == 0) {
            if ((196608 & i10) == 0) {
                z12 = z11;
                i17 |= c25613qMo31819i.mo31813c(z12) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            if ((1572864 & i10) == 0) {
                if (c25613qMo31819i.mo31797C(onDismissRequest)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i17 |= i15;
            }
            if ((12582912 & i10) == 0) {
                if (c25613qMo31819i.mo31797C(onPositiveClick)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i17 |= i14;
            }
            i13 = i17 | 100663296;
            if ((38347923 & i13) == 38347922 || !c25613qMo31819i.mo31820j()) {
                if (i16 != 0) {
                    str4 = null;
                }
                if (i18 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                c26305a = InterfaceC25604n.a.f87992a;
                c25613qMo31819i.mo31810P(2095705254);
                objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == c26305a) {
                    objMo31795A = new C7954e(3);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) objMo31795A;
                c25613qMo31819i.m31917Y(false);
                Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
                float f10 = 16;
                C8364g c8364gM10884a = C8365h.m10884a(f10);
                InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C3300f.m5179f(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 0.8f), C8365h.m10884a(f10)), C7017y.f23611h, C8365h.m10884a(f10));
                C5684H c5684h = new C5684H(true, true, ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36372d);
                c25613qMo31819i.mo31810P(2095722542);
                if ((3670016 & i13) == 1048576) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (z14 || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C10274v0(1, onDismissRequest);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c25613qMo31819i.m31917Y(false);
                c25613q = c25613qMo31819i;
                C24149n.m30406a((InterfaceC21222a) objMo31795A2, C1853i.m3073c(-567731870, true, new C15466t(onPositiveClick, str3, context, z13), c25613qMo31819i), interfaceC4280iM4886b, C1853i.m3073c(-2070830176, true, new C15472w(z10, interfaceC21222a3, onDismissRequest, context), c25613qMo31819i), C1853i.m3073c(721038814, true, new C15474x(str4, 0), c25613qMo31819i), C1853i.m3073c(-30510339, true, new C15476y(str2), c25613qMo31819i), c8364gM10884a, 0L, 0L, 0L, 0L, 0.0f, c5684h, c25613q, 1772592, 0, 7952);
                String str6 = str4;
                z15 = z13;
                str5 = str6;
                interfaceC21222a2 = interfaceC21222a3;
            } else {
                c25613qMo31819i.mo31803I();
                interfaceC21222a2 = interfaceC21222a;
                c25613q = c25613qMo31819i;
                str5 = str4;
                z15 = z12;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.ui.modal.q
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        InterfaceC21222a interfaceC21222a4 = interfaceC21222a2;
                        C15478z.m19266a(str5, str2, str3, z10, z15, onDismissRequest, onPositiveClick, interfaceC21222a4, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i17 |= 196608;
        z12 = z11;
        if ((1572864 & i10) == 0) {
            if (c25613qMo31819i.mo31797C(onDismissRequest)) {
                i15 = 1048576;
            } else {
                i15 = 524288;
            }
            i17 |= i15;
        }
        if ((12582912 & i10) == 0) {
            if (c25613qMo31819i.mo31797C(onPositiveClick)) {
                i14 = 8388608;
            } else {
                i14 = 4194304;
            }
            i17 |= i14;
        }
        i13 = i17 | 100663296;
        if ((38347923 & i13) == 38347922) {
            if (i16 != 0) {
                str4 = null;
            }
            if (i18 != 0) {
                z13 = false;
            } else {
                z13 = z12;
            }
            c26305a = InterfaceC25604n.a.f87992a;
            c25613qMo31819i.mo31810P(2095705254);
            objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == c26305a) {
                objMo31795A = new C7954e(3);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a4 = (InterfaceC21222a) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            Context context2 = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            float f11 = 16;
            C8364g c8364gM10884a2 = C8365h.m10884a(f11);
            InterfaceC4280i interfaceC4280iM4886b2 = C3058w.m4886b(C3300f.m5179f(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 0.8f), C8365h.m10884a(f11)), C7017y.f23611h, C8365h.m10884a(f11));
            C5684H c5684h2 = new C5684H(true, true, ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36372d);
            c25613qMo31819i.mo31810P(2095722542);
            if ((3670016 & i13) == 1048576) {
                z14 = true;
            } else {
                z14 = false;
            }
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z14) {
                objMo31795A2 = new C10274v0(1, onDismissRequest);
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                objMo31795A2 = new C10274v0(1, onDismissRequest);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            c25613q = c25613qMo31819i;
            C24149n.m30406a((InterfaceC21222a) objMo31795A2, C1853i.m3073c(-567731870, true, new C15466t(onPositiveClick, str3, context2, z13), c25613qMo31819i), interfaceC4280iM4886b2, C1853i.m3073c(-2070830176, true, new C15472w(z10, interfaceC21222a4, onDismissRequest, context2), c25613qMo31819i), C1853i.m3073c(721038814, true, new C15474x(str4, 0), c25613qMo31819i), C1853i.m3073c(-30510339, true, new C15476y(str2), c25613qMo31819i), c8364gM10884a2, 0L, 0L, 0L, 0L, 0.0f, c5684h2, c25613q, 1772592, 0, 7952);
            String str7 = str4;
            z15 = z13;
            str5 = str7;
            interfaceC21222a2 = interfaceC21222a4;
        } else {
            if (i16 != 0) {
                str4 = null;
            }
            if (i18 != 0) {
                z13 = false;
            } else {
                z13 = z12;
            }
            c26305a = InterfaceC25604n.a.f87992a;
            c25613qMo31819i.mo31810P(2095705254);
            objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == c26305a) {
                objMo31795A = new C7954e(3);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a5 = (InterfaceC21222a) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            Context context3 = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            float f12 = 16;
            C8364g c8364gM10884a3 = C8365h.m10884a(f12);
            InterfaceC4280i interfaceC4280iM4886b3 = C3058w.m4886b(C3300f.m5179f(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 0.8f), C8365h.m10884a(f12)), C7017y.f23611h, C8365h.m10884a(f12));
            C5684H c5684h3 = new C5684H(true, true, ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36372d);
            c25613qMo31819i.mo31810P(2095722542);
            if ((3670016 & i13) == 1048576) {
                z14 = true;
            } else {
                z14 = false;
            }
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z14) {
                objMo31795A2 = new C10274v0(1, onDismissRequest);
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                objMo31795A2 = new C10274v0(1, onDismissRequest);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            c25613q = c25613qMo31819i;
            C24149n.m30406a((InterfaceC21222a) objMo31795A2, C1853i.m3073c(-567731870, true, new C15466t(onPositiveClick, str3, context3, z13), c25613qMo31819i), interfaceC4280iM4886b3, C1853i.m3073c(-2070830176, true, new C15472w(z10, interfaceC21222a5, onDismissRequest, context3), c25613qMo31819i), C1853i.m3073c(721038814, true, new C15474x(str4, 0), c25613qMo31819i), C1853i.m3073c(-30510339, true, new C15476y(str2), c25613qMo31819i), c8364gM10884a3, 0L, 0L, 0L, 0L, 0.0f, c5684h3, c25613q, 1772592, 0, 7952);
            String str8 = str4;
            z15 = z13;
            str5 = str8;
            interfaceC21222a2 = interfaceC21222a5;
        }
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.ui.modal.q
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC21222a interfaceC21222a6 = interfaceC21222a2;
                    C15478z.m19266a(str5, str2, str3, z10, z15, onDismissRequest, onPositiveClick, interfaceC21222a6, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }
}
