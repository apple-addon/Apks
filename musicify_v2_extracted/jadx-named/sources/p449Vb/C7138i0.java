package p449Vb;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p089E1.C0953M;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5540J0;
import p438V0.C7017y;
import p539a0.C8364g;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9927l;
import p709j7.EnumC19326a;
import p803oi.InterfaceC21237p;
import p920w0.C23962O;
import p920w0.C23996T;
import p984z0.C25519E1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Vb.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7138i0 {
    /* JADX INFO: renamed from: a */
    public static final void m9633a(final InterfaceC4280i interfaceC4280i, final C8364g artworkShape, final String str, final String str2, final String str3, final C7017y c7017y, EnumC19326a enumC19326a, InterfaceC25604n interfaceC25604n, final int i10) {
        EnumC19326a enumC19326a2;
        C19981l.m26525g(artworkShape, "artworkShape");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(580723870);
        if (((i10 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | (c25613qMo31819i.mo31809O(artworkShape) ? 32 : 16) | (c25613qMo31819i.mo31809O(str) ? 256 : 128) | (c25613qMo31819i.mo31809O(str2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31809O(str3) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31809O(c7017y) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | 1572864) & 599187) == 599186 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            enumC19326a2 = enumC19326a;
        } else {
            EnumC19326a enumC19326a3 = EnumC19326a.SPECIFIC_RECTANGLE;
            InterfaceC4280i interfaceC4280iM8136a = C5540J0.m8136a(interfaceC4280i, ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36379k, false);
            C8364g c8364g = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36232h;
            float fM1665f = C0953M.m1665f(c25613qMo31819i, R.dimen.image_border_stroke_width);
            C25519E1 c25519e1 = C5068n.f17225d;
            enumC19326a2 = enumC19326a3;
            C23996T.m30327a(interfaceC4280iM8136a, c8364g, C23962O.m30311a(((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36214x, 0L, c25613qMo31819i, 0, 14), null, C0354c.m558b(((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36176P, fM1665f), C1853i.m3073c(2086320912, true, new C7136h0(enumC19326a3, str3, artworkShape, c7017y, str, str2), c25613qMo31819i), c25613qMo31819i, 196608, 8);
            c25613qMo31819i = c25613qMo31819i;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final EnumC19326a enumC19326a4 = enumC19326a2;
            c25550s0M31919a0.f87827d = new InterfaceC21237p(artworkShape, str, str2, str3, c7017y, enumC19326a4, i10) { // from class: Vb.g0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C8364g f24242b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ String f24243c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ String f24244d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ String f24245e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ C7017y f24246f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ EnumC19326a f24247g;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C7017y c7017y2 = this.f24246f;
                    EnumC19326a enumC19326a5 = this.f24247g;
                    C7138i0.m9633a(this.f24241a, this.f24242b, this.f24243c, this.f24244d, this.f24245e, c7017y2, enumC19326a5, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
