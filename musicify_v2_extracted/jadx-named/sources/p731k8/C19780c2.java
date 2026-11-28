package p731k8;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.pageview.controls.C16016f;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p089E1.C0953M;
import p151H0.C1853i;
import p212K.C2980U;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p438V0.C7017y;
import p539a0.C8364g;
import p568bc.C9916a;
import p568bc.C9921f;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C23962O;
import p920w0.C23996T;
import p984z0.C25519E1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.c2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19780c2 {
    /* JADX INFO: renamed from: a */
    public static final void m26301a(InterfaceC4280i interfaceC4280i, final String str, final C7017y c7017y, final int i10, final String str2, final String str3, final InterfaceC21222a onCardClicked, final InterfaceC21222a onSetListPlayed, InterfaceC25604n interfaceC25604n, final int i11) {
        final InterfaceC4280i interfaceC4280i2;
        C19981l.m26525g(onCardClicked, "onCardClicked");
        C19981l.m26525g(onSetListPlayed, "onSetListPlayed");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(582463666);
        int i12 = i11 | 6 | (c25613qMo31819i.mo31809O(str) ? 32 : 16) | (c25613qMo31819i.mo31809O(c7017y) ? 256 : 128) | (c25613qMo31819i.mo31815e(i10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31809O(str2) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31809O(str3) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31797C(onCardClicked) ? 1048576 : 524288) | (c25613qMo31819i.mo31797C(onSetListPlayed) ? 8388608 : 4194304);
        if ((4793491 & i12) == 4793490 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC4280i2 = interfaceC4280i;
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            c25613qMo31819i.mo31810P(-749135943);
            boolean z10 = (i12 & 3670016) == 1048576;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C16016f(1, onCardClicked);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(C2980U.m4801c(aVar, false, null, null, (InterfaceC21222a) objMo31795A, 15), "concert_set_list_card", c25613qMo31819i);
            C8364g c8364g = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36234j;
            C25519E1 c25519e1 = C5068n.f17225d;
            C23996T.m30327a(interfaceC4280iM19296b, c8364g, C23962O.m30311a(((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36188a0, 0L, c25613qMo31819i, 0, 14), null, C0354c.m558b(((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36176P, C0953M.m1665f(c25613qMo31819i, R.dimen.widget_border_stroke_width)), C1853i.m3073c(-904442460, true, new C19776b2(str, c7017y, i10, onSetListPlayed, str2, str3), c25613qMo31819i), c25613qMo31819i, 196608, 8);
            c25613qMo31819i = c25613qMo31819i;
            interfaceC4280i2 = aVar;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, c7017y, i10, str2, str3, onCardClicked, onSetListPlayed, i11) { // from class: k8.a2

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f63916b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C7017y f63917c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ int f63918d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ String f63919e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ String f63920f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ InterfaceC21222a f63921g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ InterfaceC21222a f63922h;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21222a interfaceC21222a = this.f63921g;
                    InterfaceC21222a interfaceC21222a2 = this.f63922h;
                    C19780c2.m26301a(this.f63915a, this.f63916b, this.f63917c, this.f63918d, this.f63919e, this.f63920f, interfaceC21222a, interfaceC21222a2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
