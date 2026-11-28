package com.apple.android.music.player2;

import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import p149Gj.C1710a;
import p169Hj.C2035a;
import p169Hj.EnumC2037c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p568bc.C9916a;
import p568bc.C9922g;
import p656g8.C18688a;
import p803oi.InterfaceC21237p;
import p865s3.AbstractC23015a;
import p876t3.C23264a;
import p876t3.C23265b;
import p920w0.C23995S5;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.player2.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13988r0 {
    /* JADX INFO: renamed from: a */
    public static final void m17556a(final InterfaceC4280i interfaceC4280i, final long j10, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-710382361);
        int i11 = i10 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | (c25613qMo31819i.mo31816f(j10) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            FullScreenVideoViewModel fullScreenVideoViewModel = (FullScreenVideoViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(FullScreenVideoViewModel.class), interfaceC9169g0M29555a, interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i);
            int i12 = C2035a.f6615d;
            long totalDurationMillis = fullScreenVideoViewModel.getTotalDurationMillis() - j10;
            if (totalDurationMillis < 0) {
                totalDurationMillis = 0;
            }
            String strConcat = "-".concat(ExtensionsKt.m19320z(C1710a.m2908v(totalDurationMillis, EnumC2037c.MILLISECONDS), fullScreenVideoViewModel.getFormattedTimePattern(), c25613qMo31819i));
            C18688a c18688aM24820a = C18688a.m24820a(((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36272z, 0L, 0L, 31);
            c18688aM24820a.f60222e = "tnum";
            c25613q = c25613qMo31819i;
            C23995S5.m30325b(strConcat, interfaceC4280i, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c18688aM24820a.m24823d(c25613qMo31819i), c25613q, (i11 << 3) & 112, 0, 131064);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(j10, i10) { // from class: com.apple.android.music.player2.q0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ long f48743b;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C13988r0.m17556a(this.f48742a, this.f48743b, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
