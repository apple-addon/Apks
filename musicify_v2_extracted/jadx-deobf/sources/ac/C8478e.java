package ac;

import com.apple.android.music.library3.librarypin.C13017o;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p568bc.C9916a;
import p568bc.C9922g;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: ac.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C8478e {
    /* JADX WARN: Code duplicated, block: B:19:0x0051  */
    /* JADX WARN: Code duplicated, block: B:21:0x0058  */
    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    /* JADX WARN: Code duplicated, block: B:30:0x0089  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m10974a(InterfaceC4280i.a aVar, final String text, C25665X c25665x, long j10, int i10, InterfaceC25604n interfaceC25604n, final int i11, final int i12) {
        long j11;
        int i13;
        InterfaceC4280i.a aVar2;
        int i14;
        int i15;
        long j12;
        C25665X c25665x2;
        C25613q c25613q;
        final InterfaceC4280i.a aVar3;
        final long j13;
        final int i16;
        final C25665X c25665x3;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(text, "text");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-349114722);
        int i17 = i11 | 6 | (c25613qMo31819i.mo31809O(text) ? 32 : 16) | 128;
        if ((i12 & 8) == 0) {
            j11 = j10;
            int i18 = c25613qMo31819i.mo31816f(j11) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            i13 = i17 | i18 | 24576;
            if ((i13 & 9363) == 9362 || !c25613qMo31819i.mo31820j()) {
                c25613qMo31819i.m31941z0();
                if ((i11 & 1) != 0 || c25613qMo31819i.m31925g0()) {
                    aVar2 = InterfaceC4280i.a.f14547a;
                    C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613qMo31819i);
                    i14 = i13 & (-897);
                    if ((i12 & 8) != 0) {
                        j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z;
                        i14 = i13 & (-8065);
                    }
                    i15 = 1;
                    j12 = j11;
                    c25665x2 = c25665xM24823d;
                } else {
                    c25613qMo31819i.mo31803I();
                    int i19 = i13 & (-897);
                    if ((i12 & 8) != 0) {
                        i19 = i13 & (-8065);
                    }
                    c25665x2 = c25665x;
                    i15 = i10;
                    j12 = j11;
                    i14 = i19;
                    aVar2 = aVar;
                }
                c25613qMo31819i.m31918Z();
                int i20 = i14 >> 3;
                c25613q = c25613qMo31819i;
                aVar3 = aVar2;
                C23995S5.m30325b(text, aVar3, j12, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, i15, null, c25665x2, c25613q, (i20 & 14) | 48 | (i20 & 896), 196608, 98296);
                j13 = j12;
                i16 = i15;
                c25665x3 = c25665x2;
            } else {
                c25613qMo31819i.mo31803I();
                i16 = i10;
                c25613q = c25613qMo31819i;
                j13 = j11;
                aVar3 = aVar;
                c25665x3 = c25665x;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p(text, c25665x3, j13, i16, i11, i12) { // from class: ac.d

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ String f29390b;

                    /* JADX INFO: renamed from: c */
                    public final /* synthetic */ C25665X f29391c;

                    /* JADX INFO: renamed from: d */
                    public final /* synthetic */ long f29392d;

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ int f29393e;

                    /* JADX INFO: renamed from: f */
                    public final /* synthetic */ int f29394f;

                    {
                        this.f29394f = i12;
                    }

                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(1);
                        int i21 = this.f29393e;
                        int i22 = this.f29394f;
                        C8478e.m10974a(this.f29389a, this.f29390b, this.f29391c, this.f29392d, i21, (InterfaceC25604n) obj, iM16738m, i22);
                        return Unit.f64582a;
                    }
                };
            }
        }
        j11 = j10;
        i13 = i17 | i18 | 24576;
        if ((i13 & 9363) == 9362) {
            c25613qMo31819i.m31941z0();
            if ((i11 & 1) != 0) {
                aVar2 = InterfaceC4280i.a.f14547a;
                C25665X c25665xM24823d2 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613qMo31819i);
                i14 = i13 & (-897);
                if ((i12 & 8) != 0) {
                    j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z;
                    i14 = i13 & (-8065);
                }
                i15 = 1;
                j12 = j11;
                c25665x2 = c25665xM24823d2;
            } else {
                aVar2 = InterfaceC4280i.a.f14547a;
                C25665X c25665xM24823d3 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613qMo31819i);
                i14 = i13 & (-897);
                if ((i12 & 8) != 0) {
                    j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z;
                    i14 = i13 & (-8065);
                }
                i15 = 1;
                j12 = j11;
                c25665x2 = c25665xM24823d3;
            }
            c25613qMo31819i.m31918Z();
            int i21 = i14 >> 3;
            c25613q = c25613qMo31819i;
            aVar3 = aVar2;
            C23995S5.m30325b(text, aVar3, j12, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, i15, null, c25665x2, c25613q, (i21 & 14) | 48 | (i21 & 896), 196608, 98296);
            j13 = j12;
            i16 = i15;
            c25665x3 = c25665x2;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i11 & 1) != 0) {
                aVar2 = InterfaceC4280i.a.f14547a;
                C25665X c25665xM24823d4 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613qMo31819i);
                i14 = i13 & (-897);
                if ((i12 & 8) != 0) {
                    j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z;
                    i14 = i13 & (-8065);
                }
                i15 = 1;
                j12 = j11;
                c25665x2 = c25665xM24823d4;
            } else {
                aVar2 = InterfaceC4280i.a.f14547a;
                C25665X c25665xM24823d5 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613qMo31819i);
                i14 = i13 & (-897);
                if ((i12 & 8) != 0) {
                    j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z;
                    i14 = i13 & (-8065);
                }
                i15 = 1;
                j12 = j11;
                c25665x2 = c25665xM24823d5;
            }
            c25613qMo31819i.m31918Z();
            int i22 = i14 >> 3;
            c25613q = c25613qMo31819i;
            aVar3 = aVar2;
            C23995S5.m30325b(text, aVar3, j12, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, i15, null, c25665x2, c25613q, (i22 & 14) | 48 | (i22 & 896), 196608, 98296);
            j13 = j12;
            i16 = i15;
            c25665x3 = c25665x2;
        }
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(text, c25665x3, j13, i16, i11, i12) { // from class: ac.d

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f29390b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C25665X f29391c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ long f29392d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ int f29393e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ int f29394f;

                {
                    this.f29394f = i12;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    int i23 = this.f29393e;
                    int i24 = this.f29394f;
                    C8478e.m10974a(this.f29389a, this.f29390b, this.f29391c, this.f29392d, i23, (InterfaceC25604n) obj, iM16738m, i24);
                    return Unit.f64582a;
                }
            };
        }
    }
}
