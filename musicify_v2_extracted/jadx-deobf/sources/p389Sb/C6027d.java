package p389Sb;

import android.content.res.Resources;
import android.util.TypedValue;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p295O1.C4294h;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p377S.C5589f1;
import p377S.C5632u;
import p419U0.C6544d;
import p438V0.C7017y;
import p539a0.C8364g;
import p758m2.C20565g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6027d {
    /* JADX INFO: renamed from: a */
    public static final void m8392a(final C6544d c6544d, final InterfaceC21222a onDismiss, final String str, final String str2, final InterfaceC4280i interfaceC4280i, final C5966U4 c5966u4, final C7017y c7017y, final C4294h c4294h, final C8364g c8364g, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        String str3;
        String str4;
        C25613q c25613q;
        Integer numValueOf = Integer.valueOf(R.drawable.ic_classical_tooltip);
        C19981l.m26525g(onDismiss, "onDismiss");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1117953932);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(c6544d) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onDismiss) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            str3 = str;
            i11 |= c25613qMo31819i.mo31809O(str3) ? 256 : 128;
        } else {
            str3 = str;
        }
        if ((i10 & 3072) == 0) {
            str4 = str2;
            i11 |= c25613qMo31819i.mo31809O(str4) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            str4 = str2;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31809O(numValueOf) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c5966u4) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c7017y) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c4294h) ? 67108864 : 33554432;
        }
        if ((805306368 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c8364g) ? 536870912 : 268435456;
        }
        if ((306783379 & i11) == 306783378 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
            }
            c25613qMo31819i.m31918Z();
            float fM1665f = C0953M.m1665f(c25613qMo31819i, R.dimen.tooltip_arrow_height);
            float fM1665f2 = C0953M.m1665f(c25613qMo31819i, R.dimen.tooltip_anchor_gap);
            float fM1665f3 = C0953M.m1665f(c25613qMo31819i, R.dimen.endMargin);
            float fM1665f4 = C0953M.m1665f(c25613qMo31819i, R.dimen.tooltip_corner_radius);
            Resources resources = (Resources) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30410c);
            c25613qMo31819i.mo31810P(-1882311903);
            boolean zMo31809O = c25613qMo31819i.mo31809O(resources);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                ThreadLocal<TypedValue> threadLocal = C20565g.f66708a;
                objMo31795A = Float.valueOf(resources.getFloat(R.dimen.tooltip_width_percent));
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            float fFloatValue = ((Number) objMo31795A).floatValue();
            c25613qMo31819i.m31917Y(false);
            InterfaceC4289c interfaceC4289c = (InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h);
            EnumC4300n enumC4300n = (EnumC4300n) c25613qMo31819i.mo31835y(C21471o0.f69657n);
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(interfaceC4280i, 1.0f);
            C6019c c6019c = new C6019c(fFloatValue, fM1665f3, interfaceC4289c, onDismiss, str3, str4, c6544d, fM1665f2, fM1665f, fM1665f4, c7017y, c4294h, c8364g, c5966u4, enumC4300n);
            c25613q = c25613qMo31819i;
            C5632u.m8234a(interfaceC4280iM8194e, null, C1853i.m3073c(1256864586, true, c6019c, c25613q), c25613q, 3072, 6);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.a
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C6544d c6544d2 = c6544d;
                    C4294h c4294h2 = c4294h;
                    C8364g c8364g2 = c8364g;
                    C6027d.m8392a(c6544d2, onDismiss, str, str2, interfaceC4280i, c5966u4, c7017y, c4294h2, c8364g2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
