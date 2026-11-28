package p389Sb;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p212K.C3058w;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p539a0.C8364g;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9922g;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.C25519E1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.p3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6119p3 {
    /* JADX INFO: renamed from: a */
    public static final void m8436a(InterfaceC4280i interfaceC4280i, final String text, C8364g c8364g, long j10, long j11, InterfaceC25604n interfaceC25604n, final int i10) {
        long j12;
        int i11;
        InterfaceC4280i interfaceC4280i2;
        C8364g c8364g2;
        long j13;
        C25613q c25613q;
        final long j14;
        final InterfaceC4280i interfaceC4280i3;
        final C8364g c8364g3;
        final long j15;
        C19981l.m26525g(text, "text");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(476775627);
        int i12 = i10 | 6 | (c25613qMo31819i.mo31809O(text) ? 32 : 16) | 9344;
        if ((i12 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c8364g3 = c8364g;
            j15 = j10;
            j14 = j11;
            c25613q = c25613qMo31819i;
            interfaceC4280i3 = interfaceC4280i;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                C8364g c8364g4 = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36235k;
                C25519E1 c25519e1 = C5068n.f17225d;
                long j16 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36170J;
                j12 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36202l;
                i11 = i12 & (-65409);
                interfaceC4280i2 = aVar;
                c8364g2 = c8364g4;
                j13 = j16;
            } else {
                c25613qMo31819i.mo31803I();
                c8364g2 = c8364g;
                j13 = j10;
                j12 = j11;
                i11 = i12 & (-65409);
                interfaceC4280i2 = interfaceC4280i;
            }
            c25613qMo31819i.m31918Z();
            c25613q = c25613qMo31819i;
            InterfaceC4280i interfaceC4280i4 = interfaceC4280i2;
            long j17 = j12;
            C23995S5.m30325b(text, C5550O0.m8150h(C3058w.m4886b(interfaceC4280i2, j13, c8364g2), C6126q3.f20670a, 0.0f, 2), j17, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36239C.m24823d(c25613qMo31819i), c25613q, (i11 >> 3) & 14, 24576, 114680);
            j14 = j17;
            interfaceC4280i3 = interfaceC4280i4;
            c8364g3 = c8364g2;
            j15 = j13;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(text, c8364g3, j15, j14, i10) { // from class: Sb.o3

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f20618b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C8364g f20619c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ long f20620d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ long f20621e;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    long j18 = this.f20620d;
                    long j19 = this.f20621e;
                    C6119p3.m8436a(this.f20617a, this.f20618b, this.f20619c, j18, j19, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
