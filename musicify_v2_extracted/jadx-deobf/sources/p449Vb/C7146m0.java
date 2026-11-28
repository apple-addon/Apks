package p449Vb;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.google.android.exoplayer2.C16311C;
import java.util.Date;
import kotlin.Unit;
import p035Bd.C0354c;
import p089E1.C0953M;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p438V0.C7017y;
import p568bc.C9916a;
import p568bc.C9921f;
import p709j7.EnumC19326a;
import p803oi.InterfaceC21237p;
import p920w0.C23996T;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Vb.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7146m0 {
    /* JADX INFO: renamed from: a */
    public static final void m9634a(final InterfaceC4280i interfaceC4280i, final String str, final Date date, final Date date2, final String str2, final String str3, final String str4, final C7017y c7017y, EnumC19326a enumC19326a, InterfaceC25604n interfaceC25604n, final int i10) {
        final EnumC19326a enumC19326a2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1910468566);
        int i11 = i10 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | (c25613qMo31819i.mo31809O(str) ? 32 : 16) | (c25613qMo31819i.mo31797C(date) ? 256 : 128) | (c25613qMo31819i.mo31797C(date2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31809O(str2) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31809O(str3) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31809O(str4) ? 1048576 : 524288) | (c25613qMo31819i.mo31809O(c7017y) ? 8388608 : 4194304) | 100663296;
        if ((38347923 & i11) == 38347922 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            enumC19326a2 = enumC19326a;
        } else {
            EnumC19326a enumC19326a3 = EnumC19326a.SPECIFIC_RECTANGLE;
            C23996T.m30327a(interfaceC4280i, ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36233i, null, null, C0354c.m558b(((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36176P, C0953M.m1665f(c25613qMo31819i, R.dimen.image_border_stroke_width)), C1853i.m3073c(-1331035228, true, new C7144l0(enumC19326a3, str4, c7017y, str, date, date2, str2, str3), c25613qMo31819i), c25613qMo31819i, (i11 & 14) | 196608, 12);
            enumC19326a2 = enumC19326a3;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, date, date2, str2, str3, str4, c7017y, enumC19326a2, i10) { // from class: Vb.k0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f24293b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ Date f24294c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ Date f24295d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ String f24296e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ String f24297f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ String f24298g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ C7017y f24299h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ EnumC19326a f24300j;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C7017y c7017y2 = this.f24299h;
                    EnumC19326a enumC19326a4 = this.f24300j;
                    C7146m0.m9634a(this.f24292a, this.f24293b, this.f24294c, this.f24295d, this.f24296e, this.f24297f, this.f24298g, c7017y2, enumC19326a4, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
