package p389Sb;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5589f1;
import p568bc.C9922g;
import p568bc.C9927l;
import p568bc.C9934s;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p970y7.C25294E;
import p970y7.C25296G;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: Sb.R0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5941R0 {
    /* JADX INFO: renamed from: a */
    public static final void m8357a(final InterfaceC4280i interfaceC4280i, final String text, final C6191z5 c6191z5, final InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613q;
        C19981l.m26525g(text, "text");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1654962183);
        int i11 = i10 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | (c25613qMo31819i.mo31809O(text) ? 32 : 16) | (c25613qMo31819i.mo31809O(c6191z5) ? 256 : 128) | (c25613qMo31819i.mo31797C(interfaceC21222a) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
            }
            c25613qMo31819i.m31918Z();
            C9934s c9934s = c6191z5.f20873a;
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36265s.m24823d(c25613qMo31819i);
            c25613qMo31819i.mo31810P(343757927);
            int i12 = ExtensionsKt.m19308n(c25613qMo31819i) ? 2 : 1;
            c25613qMo31819i.m31917Y(false);
            C5988X5 c5988x5 = new C5988X5(text, c9934s.f36413a, c25665xM24823d, i12);
            C9934s c9934s2 = c6191z5.f20876d;
            InterfaceC4280i interfaceC4280iM31368e = C25294E.m31368e(C5589f1.m8194e(C5589f1.m8197h(interfaceC4280i, C25296G.f86793a, 0.0f, 2), 1.0f), c6191z5, interfaceC21222a, c25613qMo31819i, (i11 >> 3) & 1008);
            boolean zM19308n = ExtensionsKt.m19308n(c25613qMo31819i);
            float f10 = C25296G.f86797e;
            if (zM19308n) {
                f10 += C25296G.f86798f;
            }
            c25613q = c25613qMo31819i;
            C5981W5.m8377b(C5550O0.m8149g(interfaceC4280iM31368e, ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36370b, f10), null, false, c9934s2.f36413a, c5988x5, null, false, c25613q, C13449BR.showDescription, 98);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(text, c6191z5, interfaceC21222a, i10) { // from class: Sb.Q0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f19964b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C6191z5 f19965c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21222a f19966d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C6191z5 c6191z6 = this.f19965c;
                    InterfaceC21222a interfaceC21222a2 = this.f19966d;
                    C5941R0.m8357a(this.f19963a, this.f19964b, c6191z6, interfaceC21222a2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
