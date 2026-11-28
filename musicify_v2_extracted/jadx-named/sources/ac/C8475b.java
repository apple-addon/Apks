package ac;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.InterfaceC5577b1;
import p568bc.C9916a;
import p568bc.C9922g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p920w0.C23941L;
import p920w0.C23995S5;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: ac.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C8475b {

    /* JADX INFO: renamed from: ac.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f29382a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ long f29383b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C25665X f29384c;

        public a(String str, long j10, C25665X c25665x) {
            this.f29382a = str;
            this.f29383b = j10;
            this.f29384c = c25665x;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC5577b1 TextButton = interfaceC5577b1;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(TextButton, "$this$TextButton");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C23995S5.m30325b(this.f29382a, null, this.f29383b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, this.f29384c, interfaceC25604n2, 0, 0, 131066);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0071  */
    /* JADX WARN: Code duplicated, block: B:36:0x007b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0094  */
    /* JADX WARN: Code duplicated, block: B:45:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x009c  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m10973a(final String text, final InterfaceC21222a<Unit> onClick, InterfaceC4280i interfaceC4280i, long j10, C25665X c25665x, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        InterfaceC4280i interfaceC4280i2;
        int i12;
        long j11;
        int i13;
        final InterfaceC4280i interfaceC4280i3;
        long j12;
        long j13;
        int i14;
        C25665X c25665xM24823d;
        final C25665X c25665x2;
        final long j14;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(text, "text");
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1897159209);
        int i15 = i10 | (c25613qMo31819i.mo31809O(text) ? 4 : 2);
        if ((i10 & 48) == 0) {
            i15 |= c25613qMo31819i.mo31797C(onClick) ? 32 : 16;
        }
        int i16 = i11 & 4;
        if (i16 != 0) {
            i12 = i15 | C13449BR.showDescription;
            interfaceC4280i2 = interfaceC4280i;
        } else {
            interfaceC4280i2 = interfaceC4280i;
            i12 = i15 | (c25613qMo31819i.mo31809O(interfaceC4280i2) ? 256 : 128);
        }
        if ((i11 & 8) == 0) {
            j11 = j10;
            int i17 = c25613qMo31819i.mo31816f(j11) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            i13 = i12 | i17 | C16311C.ROLE_FLAG_EASY_TO_READ;
            if ((i13 & 9363) == 9362 || !c25613qMo31819i.mo31820j()) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0 || c25613qMo31819i.m31925g0()) {
                    if (i16 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if ((i11 & 8) != 0) {
                        j12 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J;
                        i13 &= -7169;
                    } else {
                        j12 = j11;
                    }
                    j13 = j12;
                    i14 = i13 & (-57345);
                    c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613qMo31819i);
                } else {
                    c25613qMo31819i.mo31803I();
                    if ((i11 & 8) != 0) {
                        i13 &= -7169;
                    }
                    interfaceC4280i3 = interfaceC4280i2;
                    j13 = j11;
                    i14 = i13 & (-57345);
                    c25665xM24823d = c25665x;
                }
                c25613qMo31819i.m31918Z();
                int i18 = i14 >> 3;
                C23941L.m30294c(onClick, interfaceC4280i3, false, null, null, null, C1853i.m3073c(-372311238, true, new a(text, j13, c25665xM24823d), c25613qMo31819i), c25613qMo31819i, (i18 & 14) | C16311C.ENCODING_PCM_32BIT | (i18 & 112), 508);
                c25665x2 = c25665xM24823d;
                j14 = j13;
            } else {
                c25613qMo31819i.mo31803I();
                interfaceC4280i3 = interfaceC4280i2;
                j14 = j11;
                c25665x2 = c25665x;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: ac.a
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C25665X c25665x3 = c25665x2;
                        C8475b.m10973a(text, onClick, interfaceC4280i3, j14, c25665x3, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        j11 = j10;
        i13 = i12 | i17 | C16311C.ROLE_FLAG_EASY_TO_READ;
        if ((i13 & 9363) == 9362) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0) {
                if (i16 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if ((i11 & 8) != 0) {
                    j12 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J;
                    i13 &= -7169;
                } else {
                    j12 = j11;
                }
                j13 = j12;
                i14 = i13 & (-57345);
                c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613qMo31819i);
            } else {
                if (i16 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if ((i11 & 8) != 0) {
                    j12 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J;
                    i13 &= -7169;
                } else {
                    j12 = j11;
                }
                j13 = j12;
                i14 = i13 & (-57345);
                c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613qMo31819i);
            }
            c25613qMo31819i.m31918Z();
            int i19 = i14 >> 3;
            C23941L.m30294c(onClick, interfaceC4280i3, false, null, null, null, C1853i.m3073c(-372311238, true, new a(text, j13, c25665xM24823d), c25613qMo31819i), c25613qMo31819i, (i19 & 14) | C16311C.ENCODING_PCM_32BIT | (i19 & 112), 508);
            c25665x2 = c25665xM24823d;
            j14 = j13;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0) {
                if (i16 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if ((i11 & 8) != 0) {
                    j12 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J;
                    i13 &= -7169;
                } else {
                    j12 = j11;
                }
                j13 = j12;
                i14 = i13 & (-57345);
                c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613qMo31819i);
            } else {
                if (i16 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if ((i11 & 8) != 0) {
                    j12 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J;
                    i13 &= -7169;
                } else {
                    j12 = j11;
                }
                j13 = j12;
                i14 = i13 & (-57345);
                c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613qMo31819i);
            }
            c25613qMo31819i.m31918Z();
            int i110 = i14 >> 3;
            C23941L.m30294c(onClick, interfaceC4280i3, false, null, null, null, C1853i.m3073c(-372311238, true, new a(text, j13, c25665xM24823d), c25613qMo31819i), c25613qMo31819i, (i110 & 14) | C16311C.ENCODING_PCM_32BIT | (i110 & 112), 508);
            c25665x2 = c25665xM24823d;
            j14 = j13;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: ac.a
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C25665X c25665x3 = c25665x2;
                    C8475b.m10973a(text, onClick, interfaceC4280i3, j14, c25665x3, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }
}
