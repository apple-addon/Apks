package p389Sb;

import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p112F3.C1255m;
import p212K.C2980U;
import p212K.C3058w;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5605l;
import p377S.C5620q;
import p438V0.AbstractC7014v;
import p438V0.C7017y;
import p568bc.C9922g;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.C25506A0;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25617r0;
import p984z0.InterfaceC25623t0;
import p985z1.C25659Q;
import p985z1.C25665X;
import p985z1.C25672c;

/* JADX INFO: renamed from: Sb.W0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5976W0 {
    /* JADX WARN: Code duplicated, block: B:102:0x014a  */
    /* JADX WARN: Code duplicated, block: B:105:0x018f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0193  */
    /* JADX WARN: Code duplicated, block: B:109:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:112:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:113:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:116:0x01eb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:120:0x0257  */
    /* JADX WARN: Code duplicated, block: B:122:0x031d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0335  */
    /* JADX WARN: Code duplicated, block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00af  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:90:0x0110 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0112  */
    /* JADX WARN: Code duplicated, block: B:94:0x0117  */
    /* JADX WARN: Code duplicated, block: B:97:0x011e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0136  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m8375a(InterfaceC4280i interfaceC4280i, final C25672c text, final long j10, long j11, long j12, int i10, final C25665X c25665x, final InterfaceC21222a<Unit> onClick, InterfaceC25604n interfaceC25604n, final int i11, final int i12) {
        InterfaceC4280i interfaceC4280i2;
        int i13;
        long j13;
        long jM2189c;
        int i14;
        int i15;
        InterfaceC4280i.a aVar;
        final int i16;
        long j14;
        int i17;
        Object objMo31795A;
        InterfaceC25604n.a.C26305a c26305a;
        final InterfaceC25617r0 interfaceC25617r0;
        C20956E.a aVar2;
        C5620q c5620q;
        Object objMo31795A2;
        final InterfaceC25623t0 interfaceC25623t0;
        boolean z10;
        Object objMo31795A3;
        int i18;
        long j15;
        long j16;
        boolean z11;
        final long j17;
        final int i19;
        final long j18;
        C25550S0 c25550s0M31919a0;
        int i20;
        int i21;
        C19981l.m26525g(text, "text");
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1487911116);
        int i22 = i12 & 1;
        if (i22 != 0) {
            i13 = i11 | 6;
            interfaceC4280i2 = interfaceC4280i;
        } else if ((i11 & 6) == 0) {
            interfaceC4280i2 = interfaceC4280i;
            i13 = (c25613qMo31819i.mo31809O(interfaceC4280i2) ? 4 : 2) | i11;
        } else {
            interfaceC4280i2 = interfaceC4280i;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c25613qMo31819i.mo31809O(text) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i13 |= c25613qMo31819i.mo31816f(j10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            j13 = j11;
            i13 |= ((i12 & 8) == 0 && c25613qMo31819i.mo31816f(j13)) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            j13 = j11;
        }
        if ((i11 & 24576) == 0) {
            jM2189c = j12;
            i13 |= ((i12 & 16) == 0 && c25613qMo31819i.mo31816f(jM2189c)) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        } else {
            jM2189c = j12;
        }
        int i23 = i12 & 32;
        if (i23 == 0) {
            if ((196608 & i11) == 0) {
                i14 = i10;
                i13 |= c25613qMo31819i.mo31815e(i14) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            if ((i11 & 1572864) == 0) {
                if (c25613qMo31819i.mo31809O(c25665x)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i13 |= i21;
            }
            if ((i11 & 12582912) == 0) {
                if (c25613qMo31819i.mo31797C(onClick)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i13 |= i20;
            }
            if ((i13 & 4793491) == 4793490 || !c25613qMo31819i.mo31820j()) {
                c25613qMo31819i.m31941z0();
                i15 = i11 & 1;
                aVar = InterfaceC4280i.a.f14547a;
                if (i15 != 0 || c25613qMo31819i.m31925g0()) {
                    if (i22 != 0) {
                        interfaceC4280i2 = aVar;
                    }
                    if ((i12 & 8) != 0) {
                        i13 &= -7169;
                        j13 = j10;
                    }
                    if ((i12 & 16) != 0) {
                        jM2189c = C1255m.m2189c(((Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b)).getColor(R.color.background_color));
                        i13 &= -57345;
                    }
                    if (i23 != 0) {
                        i14 = 3;
                    }
                } else {
                    c25613qMo31819i.mo31803I();
                    if ((i12 & 8) != 0) {
                        i13 &= -7169;
                    }
                    if ((i12 & 16) != 0) {
                        i13 &= -57345;
                    }
                }
                InterfaceC4280i interfaceC4280i3 = interfaceC4280i2;
                i16 = i14;
                j14 = j13;
                i17 = i13;
                c25613qMo31819i.m31918Z();
                c25613qMo31819i.mo31810P(1115079470);
                objMo31795A = c25613qMo31819i.mo31795A();
                c26305a = InterfaceC25604n.a.f87992a;
                if (objMo31795A == c26305a) {
                    objMo31795A = new C25506A0(i16);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                interfaceC25617r0 = (InterfaceC25617r0) objMo31795A;
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280i3, false, null, null, onClick, 15);
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4801c, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                c5620q = C5620q.f19077a;
                c25613qMo31819i.mo31810P(1058381314);
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (objMo31795A2 == c26305a) {
                    objMo31795A2 = C0558f.m1093h(Boolean.FALSE);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                interfaceC25623t0 = (InterfaceC25623t0) objMo31795A2;
                c25613qMo31819i.m31917Y(false);
                long j19 = jM2189c;
                int iMo31950p = interfaceC25617r0.mo31950p();
                c25613qMo31819i.mo31810P(1058389005);
                if ((458752 & i17) == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objMo31795A3 = c25613qMo31819i.mo31795A();
                if (z10 || objMo31795A3 == c26305a) {
                    objMo31795A3 = new InterfaceC21233l() { // from class: Sb.U0
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            C25659Q textLayout = (C25659Q) obj;
                            C19981l.m26525g(textLayout, "textLayout");
                            Boolean boolValueOf = Boolean.valueOf(textLayout.m31973d());
                            InterfaceC25623t0 interfaceC25623t1 = interfaceC25623t0;
                            interfaceC25623t1.setValue(boolValueOf);
                            int i24 = textLayout.f88232b.f88320f;
                            int i25 = i16;
                            if (i24 == i25 && ((Boolean) interfaceC25623t1.getValue()).booleanValue()) {
                                interfaceC25617r0.mo31949f(i25);
                            }
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                c25613qMo31819i.m31917Y(false);
                i18 = i17 >> 3;
                j15 = j19;
                C23995S5.m30326c(text, null, j10, 0L, 0L, null, 0L, 2, false, iMo31950p, 0, null, (InterfaceC21233l) objMo31795A3, c25665x, c25613qMo31819i, (i18 & 14) | (i17 & 896), (234881024 & (i17 << 6)) | C13449BR.showDescription, 110586);
                c25613qMo31819i.mo31810P(1058398050);
                if (((Boolean) interfaceC25623t0.getValue()).booleanValue()) {
                    String upperCase = C4303q.m6520s(c25613qMo31819i, R.string.more_capitalizated).toUpperCase(Locale.ROOT);
                    C19981l.m26524f(upperCase, "toUpperCase(...)");
                    j15 = j15;
                    j16 = j14;
                    z11 = true;
                    C23995S5.m30325b(upperCase, c5620q.mo8226a(C5550O0.m8150h(C5550O0.m8152j(C3058w.m4885a(aVar, AbstractC7014v.a.m9459b(new Pair[]{new Pair(Float.valueOf(0.0f), new C7017y(C7017y.f23611h)), new Pair(Float.valueOf(0.5f), new C7017y(j15)), new Pair(Float.valueOf(0.5f), new C7017y(j15)), new Pair(Float.valueOf(1.0f), new C7017y(j15))}), null, 6), ExtensionsKt.m19302h(C5955T0.f20066b, c25613qMo31819i), 0.0f, 0.0f, 0.0f, 14), 0.0f, ExtensionsKt.m19302h(C5955T0.f20065a, c25613qMo31819i), 1), InterfaceC4274c.a.f14528i), j16, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36270x.m24823d(c25613qMo31819i), c25613qMo31819i, i18 & 896, 0, 131064);
                    c25613qMo31819i = c25613qMo31819i;
                } else {
                    c25613qMo31819i = c25613qMo31819i;
                    j16 = j14;
                    z11 = true;
                }
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.m31917Y(z11);
                j17 = j16;
                interfaceC4280i2 = interfaceC4280i3;
                i19 = i16;
                j18 = j15;
            } else {
                c25613qMo31819i.mo31803I();
                i19 = i14;
                j17 = j13;
                j18 = jM2189c;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                final InterfaceC4280i interfaceC4280i4 = interfaceC4280i2;
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.V0
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i11 | 1);
                        C25665X c25665x2 = c25665x;
                        InterfaceC21222a interfaceC21222a = onClick;
                        int i24 = i12;
                        C5976W0.m8375a(interfaceC4280i4, text, j10, j17, j18, i19, c25665x2, interfaceC21222a, (InterfaceC25604n) obj, iM16738m, i24);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i13 |= 196608;
        i14 = i10;
        if ((i11 & 1572864) == 0) {
            if (c25613qMo31819i.mo31809O(c25665x)) {
                i21 = 1048576;
            } else {
                i21 = 524288;
            }
            i13 |= i21;
        }
        if ((i11 & 12582912) == 0) {
            if (c25613qMo31819i.mo31797C(onClick)) {
                i20 = 8388608;
            } else {
                i20 = 4194304;
            }
            i13 |= i20;
        }
        if ((i13 & 4793491) == 4793490) {
            c25613qMo31819i.m31941z0();
            i15 = i11 & 1;
            aVar = InterfaceC4280i.a.f14547a;
            if (i15 != 0) {
                if (i22 != 0) {
                    interfaceC4280i2 = aVar;
                }
                if ((i12 & 8) != 0) {
                    i13 &= -7169;
                    j13 = j10;
                }
                if ((i12 & 16) != 0) {
                    jM2189c = C1255m.m2189c(((Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b)).getColor(R.color.background_color));
                    i13 &= -57345;
                }
                if (i23 != 0) {
                    i14 = 3;
                }
            } else {
                if (i22 != 0) {
                    interfaceC4280i2 = aVar;
                }
                if ((i12 & 8) != 0) {
                    i13 &= -7169;
                    j13 = j10;
                }
                if ((i12 & 16) != 0) {
                    jM2189c = C1255m.m2189c(((Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b)).getColor(R.color.background_color));
                    i13 &= -57345;
                }
                if (i23 != 0) {
                    i14 = 3;
                }
            }
            InterfaceC4280i interfaceC4280i5 = interfaceC4280i2;
            i16 = i14;
            j14 = j13;
            i17 = i13;
            c25613qMo31819i.m31918Z();
            c25613qMo31819i.mo31810P(1115079470);
            objMo31795A = c25613qMo31819i.mo31795A();
            c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C25506A0(i16);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            interfaceC25617r0 = (InterfaceC25617r0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM4801c2 = C2980U.m4801c(interfaceC4280i5, false, null, null, onClick, 15);
            InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM4801c2, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d2, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode2), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c2, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c5620q = C5620q.f19077a;
            c25613qMo31819i.mo31810P(1058381314);
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = C0558f.m1093h(Boolean.FALSE);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            interfaceC25623t0 = (InterfaceC25623t0) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            long j110 = jM2189c;
            int iMo31950p2 = interfaceC25617r0.mo31950p();
            c25613qMo31819i.mo31810P(1058389005);
            if ((458752 & i17) == 131072) {
                z10 = true;
            } else {
                z10 = false;
            }
            objMo31795A3 = c25613qMo31819i.mo31795A();
            if (z10) {
                objMo31795A3 = new InterfaceC21233l() { // from class: Sb.U0
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        C25659Q textLayout = (C25659Q) obj;
                        C19981l.m26525g(textLayout, "textLayout");
                        Boolean boolValueOf = Boolean.valueOf(textLayout.m31973d());
                        InterfaceC25623t0 interfaceC25623t1 = interfaceC25623t0;
                        interfaceC25623t1.setValue(boolValueOf);
                        int i24 = textLayout.f88232b.f88320f;
                        int i25 = i16;
                        if (i24 == i25 && ((Boolean) interfaceC25623t1.getValue()).booleanValue()) {
                            interfaceC25617r0.mo31949f(i25);
                        }
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A3);
            } else {
                objMo31795A3 = new InterfaceC21233l() { // from class: Sb.U0
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        C25659Q textLayout = (C25659Q) obj;
                        C19981l.m26525g(textLayout, "textLayout");
                        Boolean boolValueOf = Boolean.valueOf(textLayout.m31973d());
                        InterfaceC25623t0 interfaceC25623t1 = interfaceC25623t0;
                        interfaceC25623t1.setValue(boolValueOf);
                        int i24 = textLayout.f88232b.f88320f;
                        int i25 = i16;
                        if (i24 == i25 && ((Boolean) interfaceC25623t1.getValue()).booleanValue()) {
                            interfaceC25617r0.mo31949f(i25);
                        }
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            i18 = i17 >> 3;
            j15 = j110;
            C23995S5.m30326c(text, null, j10, 0L, 0L, null, 0L, 2, false, iMo31950p2, 0, null, (InterfaceC21233l) objMo31795A3, c25665x, c25613qMo31819i, (i18 & 14) | (i17 & 896), (234881024 & (i17 << 6)) | C13449BR.showDescription, 110586);
            c25613qMo31819i.mo31810P(1058398050);
            if (((Boolean) interfaceC25623t0.getValue()).booleanValue()) {
                String upperCase2 = C4303q.m6520s(c25613qMo31819i, R.string.more_capitalizated).toUpperCase(Locale.ROOT);
                C19981l.m26524f(upperCase2, "toUpperCase(...)");
                j15 = j15;
                j16 = j14;
                z11 = true;
                C23995S5.m30325b(upperCase2, c5620q.mo8226a(C5550O0.m8150h(C5550O0.m8152j(C3058w.m4885a(aVar, AbstractC7014v.a.m9459b(new Pair[]{new Pair(Float.valueOf(0.0f), new C7017y(C7017y.f23611h)), new Pair(Float.valueOf(0.5f), new C7017y(j15)), new Pair(Float.valueOf(0.5f), new C7017y(j15)), new Pair(Float.valueOf(1.0f), new C7017y(j15))}), null, 6), ExtensionsKt.m19302h(C5955T0.f20066b, c25613qMo31819i), 0.0f, 0.0f, 0.0f, 14), 0.0f, ExtensionsKt.m19302h(C5955T0.f20065a, c25613qMo31819i), 1), InterfaceC4274c.a.f14528i), j16, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36270x.m24823d(c25613qMo31819i), c25613qMo31819i, i18 & 896, 0, 131064);
                c25613qMo31819i = c25613qMo31819i;
            } else {
                c25613qMo31819i = c25613qMo31819i;
                j16 = j14;
                z11 = true;
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(z11);
            j17 = j16;
            interfaceC4280i2 = interfaceC4280i5;
            i19 = i16;
            j18 = j15;
        } else {
            c25613qMo31819i.m31941z0();
            i15 = i11 & 1;
            aVar = InterfaceC4280i.a.f14547a;
            if (i15 != 0) {
                if (i22 != 0) {
                    interfaceC4280i2 = aVar;
                }
                if ((i12 & 8) != 0) {
                    i13 &= -7169;
                    j13 = j10;
                }
                if ((i12 & 16) != 0) {
                    jM2189c = C1255m.m2189c(((Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b)).getColor(R.color.background_color));
                    i13 &= -57345;
                }
                if (i23 != 0) {
                    i14 = 3;
                }
            } else {
                if (i22 != 0) {
                    interfaceC4280i2 = aVar;
                }
                if ((i12 & 8) != 0) {
                    i13 &= -7169;
                    j13 = j10;
                }
                if ((i12 & 16) != 0) {
                    jM2189c = C1255m.m2189c(((Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b)).getColor(R.color.background_color));
                    i13 &= -57345;
                }
                if (i23 != 0) {
                    i14 = 3;
                }
            }
            InterfaceC4280i interfaceC4280i6 = interfaceC4280i2;
            i16 = i14;
            j14 = j13;
            i17 = i13;
            c25613qMo31819i.m31918Z();
            c25613qMo31819i.mo31810P(1115079470);
            objMo31795A = c25613qMo31819i.mo31795A();
            c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C25506A0(i16);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            interfaceC25617r0 = (InterfaceC25617r0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM4801c3 = C2980U.m4801c(interfaceC4280i6, false, null, null, onClick, 15);
            InterfaceC20508a0 interfaceC20508a0M8225d3 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM4801c3, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d3, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T3, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode3), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c3, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c5620q = C5620q.f19077a;
            c25613qMo31819i.mo31810P(1058381314);
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = C0558f.m1093h(Boolean.FALSE);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            interfaceC25623t0 = (InterfaceC25623t0) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            long j111 = jM2189c;
            int iMo31950p3 = interfaceC25617r0.mo31950p();
            c25613qMo31819i.mo31810P(1058389005);
            if ((458752 & i17) == 131072) {
                z10 = true;
            } else {
                z10 = false;
            }
            objMo31795A3 = c25613qMo31819i.mo31795A();
            if (z10) {
                objMo31795A3 = new InterfaceC21233l() { // from class: Sb.U0
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        C25659Q textLayout = (C25659Q) obj;
                        C19981l.m26525g(textLayout, "textLayout");
                        Boolean boolValueOf = Boolean.valueOf(textLayout.m31973d());
                        InterfaceC25623t0 interfaceC25623t1 = interfaceC25623t0;
                        interfaceC25623t1.setValue(boolValueOf);
                        int i24 = textLayout.f88232b.f88320f;
                        int i25 = i16;
                        if (i24 == i25 && ((Boolean) interfaceC25623t1.getValue()).booleanValue()) {
                            interfaceC25617r0.mo31949f(i25);
                        }
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A3);
            } else {
                objMo31795A3 = new InterfaceC21233l() { // from class: Sb.U0
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        C25659Q textLayout = (C25659Q) obj;
                        C19981l.m26525g(textLayout, "textLayout");
                        Boolean boolValueOf = Boolean.valueOf(textLayout.m31973d());
                        InterfaceC25623t0 interfaceC25623t1 = interfaceC25623t0;
                        interfaceC25623t1.setValue(boolValueOf);
                        int i24 = textLayout.f88232b.f88320f;
                        int i25 = i16;
                        if (i24 == i25 && ((Boolean) interfaceC25623t1.getValue()).booleanValue()) {
                            interfaceC25617r0.mo31949f(i25);
                        }
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            i18 = i17 >> 3;
            j15 = j111;
            C23995S5.m30326c(text, null, j10, 0L, 0L, null, 0L, 2, false, iMo31950p3, 0, null, (InterfaceC21233l) objMo31795A3, c25665x, c25613qMo31819i, (i18 & 14) | (i17 & 896), (234881024 & (i17 << 6)) | C13449BR.showDescription, 110586);
            c25613qMo31819i.mo31810P(1058398050);
            if (((Boolean) interfaceC25623t0.getValue()).booleanValue()) {
                String upperCase3 = C4303q.m6520s(c25613qMo31819i, R.string.more_capitalizated).toUpperCase(Locale.ROOT);
                C19981l.m26524f(upperCase3, "toUpperCase(...)");
                j15 = j15;
                j16 = j14;
                z11 = true;
                C23995S5.m30325b(upperCase3, c5620q.mo8226a(C5550O0.m8150h(C5550O0.m8152j(C3058w.m4885a(aVar, AbstractC7014v.a.m9459b(new Pair[]{new Pair(Float.valueOf(0.0f), new C7017y(C7017y.f23611h)), new Pair(Float.valueOf(0.5f), new C7017y(j15)), new Pair(Float.valueOf(0.5f), new C7017y(j15)), new Pair(Float.valueOf(1.0f), new C7017y(j15))}), null, 6), ExtensionsKt.m19302h(C5955T0.f20066b, c25613qMo31819i), 0.0f, 0.0f, 0.0f, 14), 0.0f, ExtensionsKt.m19302h(C5955T0.f20065a, c25613qMo31819i), 1), InterfaceC4274c.a.f14528i), j16, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36270x.m24823d(c25613qMo31819i), c25613qMo31819i, i18 & 896, 0, 131064);
                c25613qMo31819i = c25613qMo31819i;
            } else {
                c25613qMo31819i = c25613qMo31819i;
                j16 = j14;
                z11 = true;
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(z11);
            j17 = j16;
            interfaceC4280i2 = interfaceC4280i6;
            i19 = i16;
            j18 = j15;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final InterfaceC4280i interfaceC4280i7 = interfaceC4280i2;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.V0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    C25665X c25665x2 = c25665x;
                    InterfaceC21222a interfaceC21222a = onClick;
                    int i24 = i12;
                    C5976W0.m8375a(interfaceC4280i7, text, j10, j17, j18, i19, c25665x2, interfaceC21222a, (InterfaceC25604n) obj, iM16738m, i24);
                    return Unit.f64582a;
                }
            };
        }
    }
}
