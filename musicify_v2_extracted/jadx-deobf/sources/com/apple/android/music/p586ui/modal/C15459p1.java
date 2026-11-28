package com.apple.android.music.p586ui.modal;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.social.fragments.C15156f;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p151H0.C1853i;
import p212K.C3058w;
import p228Kf.C3300f;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5589f1;
import p438V0.C7017y;
import p568bc.C9921f;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25519E1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.p1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15459p1 {
    /* JADX INFO: renamed from: a */
    public static final void m19263a(final String str, final String str2, final String str3, final String str4, int i10, final InterfaceC21222a onDismissRequest, final InterfaceC21233l onConfirm, InterfaceC25604n interfaceC25604n, final int i11) {
        final int i12;
        C19981l.m26525g(onDismissRequest, "onDismissRequest");
        C19981l.m26525g(onConfirm, "onConfirm");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1651244322);
        int i13 = i11 | (c25613qMo31819i.mo31809O(str) ? 4 : 2) | (c25613qMo31819i.mo31809O(str2) ? 32 : 16) | (c25613qMo31819i.mo31809O(str3) ? 256 : 128) | (c25613qMo31819i.mo31809O(str4) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | 1794048 | (c25613qMo31819i.mo31797C(onDismissRequest) ? 8388608 : 4194304) | (c25613qMo31819i.mo31797C(onConfirm) ? 67108864 : 33554432);
        if ((38347923 & i13) == 38347922 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            i12 = i10;
        } else {
            c25613qMo31819i.mo31810P(-1134941846);
            boolean z10 = (i13 & 896) == 256;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = C0558f.m1093h(str3);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(InterfaceC4280i.a.f14547a, 0.9f);
            C25519E1 c25519e1 = C5068n.f17227f;
            C15457p.m19259a(onDismissRequest, C1853i.m3073c(1803230982, true, new C15447l1(onConfirm, 0, interfaceC25623t0), c25613qMo31819i), C3058w.m4886b(C3300f.m5179f(interfaceC4280iM8194e, ((C9921f) c25613qMo31819i.mo31835y(c25519e1)).f36234j), C7017y.f23611h, ((C9921f) c25613qMo31819i.mo31835y(c25519e1)).f36234j), C1853i.m3073c(-967973692, true, new C15156f(1, onDismissRequest), c25613qMo31819i), C1853i.m3073c(-206092381, true, new C15474x(str, 1), c25613qMo31819i), C1853i.m3073c(555788930, true, new C15456o1(str2, str4, interfaceC25623t0), c25613qMo31819i), c25613qMo31819i, 224304 | ((i13 >> 21) & 14), 0);
            i12 = 1;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, str2, str3, str4, i12, onDismissRequest, onConfirm, i11) { // from class: com.apple.android.music.ui.modal.j1

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f52302a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f52303b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ String f52304c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ String f52305d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ int f52306e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ InterfaceC21222a f52307f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ InterfaceC21233l f52308g;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    String str5 = this.f52304c;
                    InterfaceC21222a interfaceC21222a = this.f52307f;
                    InterfaceC21233l interfaceC21233l = this.f52308g;
                    C15459p1.m19263a(this.f52302a, this.f52303b, str5, this.f52305d, this.f52306e, interfaceC21222a, interfaceC21233l, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
