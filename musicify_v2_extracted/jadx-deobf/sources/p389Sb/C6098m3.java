package p389Sb;

import com.apple.android.music.library3.librarypin.C13017o;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p195J3.C2505j;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5589f1;
import p438V0.C7017y;
import p539a0.C8364g;
import p539a0.C8365h;
import p568bc.C9916a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C23871B;
import p920w0.C23878C;
import p920w0.C23941L;
import p920w0.C24158o0;
import p920w0.C24173q0;
import p963y0.C25224C;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.m3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6098m3 {
    /* JADX INFO: renamed from: a */
    public static final void m8433a(final InterfaceC4280i interfaceC4280i, final String text, int i10, final long j10, InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i11) {
        final int i12;
        C25613q c25613q;
        final InterfaceC21222a interfaceC21222a2 = interfaceC21222a;
        C19981l.m26525g(text, "text");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2100709766);
        int i13 = i11 | (c25613qMo31819i.mo31809O(text) ? 32 : 16) | 3072 | (c25613qMo31819i.mo31816f(j10) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31797C(interfaceC21222a2) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if ((74899 & i13) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            i12 = i10;
            c25613q = c25613qMo31819i;
        } else {
            float f10 = C6105n3.f20595a;
            InterfaceC4280i interfaceC4280iM8191b = C5589f1.m8191b(interfaceC4280i, 0.0f, f10, 1);
            C8364g c8364gM10884a = C8365h.m10884a(f10 / 2);
            C5559T0 c5559t0 = C23878C.f79777a;
            long j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z;
            long j12 = C7017y.f23612i;
            C24158o0 c24158o0 = (C24158o0) c25613qMo31819i.mo31835y(C24173q0.f81449a);
            C23871B c23871b = c24158o0.f81316Y;
            if (c23871b == null) {
                long j13 = C7017y.f23611h;
                c23871b = new C23871B(j13, C24173q0.m30425d(c24158o0, C25224C.f86047c), j13, C7017y.m9469b(C24173q0.m30425d(c24158o0, C25224C.f86045a), C25224C.f86046b));
                c24158o0.f81316Y = c23871b;
            }
            C23871B c23871bM30262a = c23871b.m30262a(j10, j11, j12, j12);
            C5559T0 c5559t0M8143a = C5550O0.m8143a(C6105n3.f20596b, 2);
            c25613qMo31819i.mo31810P(-1438208226);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C2505j.m3997c(c25613qMo31819i);
            }
            InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1438206328);
            boolean z10 = (i13 & 458752) == 131072;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A2 == c26305a) {
                interfaceC21222a2 = interfaceC21222a;
                objMo31795A2 = new C6077j3(0, interfaceC21222a2);
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                interfaceC21222a2 = interfaceC21222a;
            }
            InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            i12 = i10;
            c25613q = c25613qMo31819i;
            C23941L.m30293b(interfaceC21222a3, interfaceC4280iM8191b, false, c8364gM10884a, c23871bM30262a, null, c5559t0M8143a, interfaceC4709k, C1853i.m3073c(124648684, true, new C6091l3(i12, text), c25613qMo31819i), c25613q, 918552576);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(text, i12, j10, interfaceC21222a2, i11) { // from class: Sb.k3

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f20543b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ int f20544c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ long f20545d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC21222a f20546e;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(391);
                    long j14 = this.f20545d;
                    InterfaceC21222a interfaceC21222a4 = this.f20546e;
                    C6098m3.m8433a(this.f20542a, this.f20543b, this.f20544c, j14, interfaceC21222a4, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
