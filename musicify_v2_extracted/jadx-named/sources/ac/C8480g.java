package ac;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p368Rb.C5055a;
import p368Rb.C5068n;
import p568bc.C9922g;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: ac.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C8480g {
    /* JADX INFO: renamed from: a */
    public static final void m10975a(InterfaceC4280i.a aVar, final String text, C25665X c25665x, long j10, InterfaceC25604n interfaceC25604n, final int i10) {
        InterfaceC4280i.a aVar2;
        long jM7355f;
        int i11;
        C25665X c25665x2;
        C25613q c25613q;
        final InterfaceC4280i.a aVar3;
        final long j11;
        final C25665X c25665x3;
        C19981l.m26525g(text, "text");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2068604171);
        int i12 = i10 | 6 | (c25613qMo31819i.mo31809O(text) ? 32 : 16) | 1152;
        if ((i12 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25665x3 = c25665x;
            j11 = j10;
            c25613q = c25613qMo31819i;
            aVar3 = aVar;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                aVar2 = InterfaceC4280i.a.f14547a;
                C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36258l.m24823d(c25613qMo31819i);
                jM7355f = C5055a.m7355f(c25613qMo31819i);
                i11 = i12 & (-8065);
                c25665x2 = c25665xM24823d;
            } else {
                c25613qMo31819i.mo31803I();
                i11 = i12 & (-8065);
                aVar2 = aVar;
                c25665x2 = c25665x;
                jM7355f = j10;
            }
            c25613qMo31819i.m31918Z();
            int i13 = ((i11 >> 3) & 14) | 48;
            c25613q = c25613qMo31819i;
            aVar3 = aVar2;
            long j12 = jM7355f;
            C23995S5.m30325b(text, aVar3, j12, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665x2, c25613q, i13, 0, 131064);
            j11 = j12;
            c25665x3 = c25665x2;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(text, c25665x3, j11, i10) { // from class: ac.f

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f29396b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C25665X f29397c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ long f29398d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C25665X c25665x4 = this.f29397c;
                    long j13 = this.f29398d;
                    C8480g.m10975a(this.f29395a, this.f29396b, c25665x4, j13, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
