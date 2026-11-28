package Sb;

import K.C1565w;
import S.C2076l;
import S.C2086q;
import V0.AbstractC2555v;
import V0.C2558y;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6996r0;
import p506z0.InterfaceC7000t0;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class W0 {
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
    public static final void a(O0.i iVar, final C7015c text, final long j10, long j11, long j12, int i10, final p507z1.X x10, final p308oi.a<Unit> onClick, InterfaceC6988n interfaceC6988n, final int i11, final int i12) {
        O0.i iVar2;
        int i13;
        long j13;
        long jC;
        int i14;
        int i15;
        O0.i.a aVar;
        final int i16;
        long j14;
        int i17;
        Object objA;
        InterfaceC6988n.a.C0912a c0912a;
        final InterfaceC6996r0 interfaceC6996r0;
        o1.E.a aVar2;
        C2086q c2086q;
        Object objA2;
        final InterfaceC7000t0 interfaceC7000t0;
        boolean z10;
        Object objA3;
        int i18;
        long j15;
        long j16;
        boolean z11;
        final long j17;
        final int i19;
        final long j18;
        p506z0.S0 s0A0;
        int i20;
        int i21;
        kotlin.jvm.internal.l.g(text, "text");
        kotlin.jvm.internal.l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(1487911116);
        int i22 = i12 & 1;
        if (i22 != 0) {
            i13 = i11 | 6;
            iVar2 = iVar;
        } else if ((i11 & 6) == 0) {
            iVar2 = iVar;
            i13 = (c6994qI.O(iVar2) ? 4 : 2) | i11;
        } else {
            iVar2 = iVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c6994qI.O(text) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i13 |= c6994qI.f(j10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            j13 = j11;
            i13 |= ((i12 & 8) == 0 && c6994qI.f(j13)) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            j13 = j11;
        }
        if ((i11 & 24576) == 0) {
            jC = j12;
            i13 |= ((i12 & 16) == 0 && c6994qI.f(jC)) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        } else {
            jC = j12;
        }
        int i23 = i12 & 32;
        if (i23 == 0) {
            if ((196608 & i11) == 0) {
                i14 = i10;
                i13 |= c6994qI.e(i14) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            if ((i11 & 1572864) == 0) {
                if (c6994qI.O(x10)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i13 |= i21;
            }
            if ((i11 & 12582912) == 0) {
                if (c6994qI.C(onClick)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i13 |= i20;
            }
            if ((i13 & 4793491) == 4793490 || !c6994qI.j()) {
                c6994qI.z0();
                i15 = i11 & 1;
                aVar = O0.i.a.f14365a;
                if (i15 != 0 || c6994qI.g0()) {
                    if (i22 != 0) {
                        iVar2 = aVar;
                    }
                    if ((i12 & 8) != 0) {
                        i13 &= -7169;
                        j13 = j10;
                    }
                    if ((i12 & 16) != 0) {
                        jC = F3.m.c(((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b)).getColor(R.color.background_color));
                        i13 &= -57345;
                    }
                    if (i23 != 0) {
                        i14 = 3;
                    }
                } else {
                    c6994qI.I();
                    if ((i12 & 8) != 0) {
                        i13 &= -7169;
                    }
                    if ((i12 & 16) != 0) {
                        i13 &= -57345;
                    }
                }
                O0.i iVar3 = iVar2;
                i16 = i14;
                j14 = j13;
                i17 = i13;
                c6994qI.Z();
                c6994qI.P(1115079470);
                objA = c6994qI.A();
                c0912a = InterfaceC6988n.a.f86081a;
                if (objA == c0912a) {
                    objA = new p506z0.A0(i16);
                    c6994qI.t(objA);
                }
                interfaceC6996r0 = (InterfaceC6996r0) objA;
                c6994qI.Y(false);
                O0.i iVarC = K.U.c(iVar3, false, null, null, onClick, 15);
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
                int iHashCode = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T = c6994qI.T();
                O0.i iVarC2 = O0.h.c(iVarC, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                p506z0.H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
                p506z0.H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
                p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                p506z0.H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
                c2086q = C2086q.f18836a;
                c6994qI.P(1058381314);
                objA2 = c6994qI.A();
                if (objA2 == c0912a) {
                    objA2 = C4.f.h(Boolean.FALSE);
                    c6994qI.t(objA2);
                }
                interfaceC7000t0 = (InterfaceC7000t0) objA2;
                c6994qI.Y(false);
                long j19 = jC;
                int iP = interfaceC6996r0.p();
                c6994qI.P(1058389005);
                if ((458752 & i17) == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objA3 = c6994qI.A();
                if (z10 || objA3 == c0912a) {
                    objA3 = new p308oi.l() { // from class: Sb.U0
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            p507z1.Q textLayout = (p507z1.Q) obj;
                            kotlin.jvm.internal.l.g(textLayout, "textLayout");
                            Boolean boolValueOf = Boolean.valueOf(textLayout.d());
                            InterfaceC7000t0 interfaceC7000t1 = interfaceC7000t0;
                            interfaceC7000t1.setValue(boolValueOf);
                            int i24 = textLayout.f86314b.f86402f;
                            int i25 = i16;
                            if (i24 == i25 && ((Boolean) interfaceC7000t1.getValue()).booleanValue()) {
                                interfaceC6996r0.f(i25);
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA3);
                }
                c6994qI.Y(false);
                i18 = i17 >> 3;
                j15 = j19;
                p446w0.S5.c(text, null, j10, 0L, 0L, null, 0L, 2, false, iP, 0, null, (p308oi.l) objA3, x10, c6994qI, (i18 & 14) | (i17 & 896), (234881024 & (i17 << 6)) | BR.showDescription, 110586);
                c6994qI.P(1058398050);
                if (((Boolean) interfaceC7000t0.getValue()).booleanValue()) {
                    String upperCase = O1.q.s(c6994qI, R.string.more_capitalizated).toUpperCase(Locale.ROOT);
                    kotlin.jvm.internal.l.f(upperCase, "toUpperCase(...)");
                    j15 = j15;
                    j16 = j14;
                    z11 = true;
                    p446w0.S5.b(upperCase, c2086q.a(S.O0.h(S.O0.j(C1565w.a(aVar, AbstractC2555v.a.b(new Pair[]{new Pair(Float.valueOf(0.0f), new C2558y(C2558y.f23310h)), new Pair(Float.valueOf(0.5f), new C2558y(j15)), new Pair(Float.valueOf(0.5f), new C2558y(j15)), new Pair(Float.valueOf(1.0f), new C2558y(j15))}), null, 6), ExtensionsKt.h(T0.f19811b, c6994qI), 0.0f, 0.0f, 0.0f, 14), 0.0f, ExtensionsKt.h(T0.f19810a, c6994qI), 1), O0.c.a.f14347i), j16, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35719x.d(c6994qI), c6994qI, i18 & 896, 0, 131064);
                    c6994qI = c6994qI;
                } else {
                    c6994qI = c6994qI;
                    j16 = j14;
                    z11 = true;
                }
                c6994qI.Y(false);
                c6994qI.Y(z11);
                j17 = j16;
                iVar2 = iVar3;
                i19 = i16;
                j18 = j15;
            } else {
                c6994qI.I();
                i19 = i14;
                j17 = j13;
                j18 = jC;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                final O0.i iVar4 = iVar2;
                s0A0.f85921d = new p308oi.p() { // from class: Sb.V0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                        p507z1.X x11 = x10;
                        p308oi.a aVar3 = onClick;
                        int i24 = i12;
                        W0.a(iVar4, text, j10, j17, j18, i19, x11, aVar3, (InterfaceC6988n) obj, iM, i24);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i13 |= 196608;
        i14 = i10;
        if ((i11 & 1572864) == 0) {
            if (c6994qI.O(x10)) {
                i21 = 1048576;
            } else {
                i21 = 524288;
            }
            i13 |= i21;
        }
        if ((i11 & 12582912) == 0) {
            if (c6994qI.C(onClick)) {
                i20 = 8388608;
            } else {
                i20 = 4194304;
            }
            i13 |= i20;
        }
        if ((i13 & 4793491) == 4793490) {
            c6994qI.z0();
            i15 = i11 & 1;
            aVar = O0.i.a.f14365a;
            if (i15 != 0) {
                if (i22 != 0) {
                    iVar2 = aVar;
                }
                if ((i12 & 8) != 0) {
                    i13 &= -7169;
                    j13 = j10;
                }
                if ((i12 & 16) != 0) {
                    jC = F3.m.c(((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b)).getColor(R.color.background_color));
                    i13 &= -57345;
                }
                if (i23 != 0) {
                    i14 = 3;
                }
            } else {
                if (i22 != 0) {
                    iVar2 = aVar;
                }
                if ((i12 & 8) != 0) {
                    i13 &= -7169;
                    j13 = j10;
                }
                if ((i12 & 16) != 0) {
                    jC = F3.m.c(((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b)).getColor(R.color.background_color));
                    i13 &= -57345;
                }
                if (i23 != 0) {
                    i14 = 3;
                }
            }
            O0.i iVar5 = iVar2;
            i16 = i14;
            j14 = j13;
            i17 = i13;
            c6994qI.Z();
            c6994qI.P(1115079470);
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new p506z0.A0(i16);
                c6994qI.t(objA);
            }
            interfaceC6996r0 = (InterfaceC6996r0) objA;
            c6994qI.Y(false);
            O0.i iVarC3 = K.U.c(iVar5, false, null, null, onClick, 15);
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T2 = c6994qI.T();
            O0.i iVarC4 = O0.h.c(iVarC3, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(interfaceC5434a0D2, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T2, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode2), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC4, InterfaceC5563g.a.f66769d, c6994qI);
            c2086q = C2086q.f18836a;
            c6994qI.P(1058381314);
            objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = C4.f.h(Boolean.FALSE);
                c6994qI.t(objA2);
            }
            interfaceC7000t0 = (InterfaceC7000t0) objA2;
            c6994qI.Y(false);
            long j110 = jC;
            int iP2 = interfaceC6996r0.p();
            c6994qI.P(1058389005);
            if ((458752 & i17) == 131072) {
                z10 = true;
            } else {
                z10 = false;
            }
            objA3 = c6994qI.A();
            if (z10) {
                objA3 = new p308oi.l() { // from class: Sb.U0
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        p507z1.Q textLayout = (p507z1.Q) obj;
                        kotlin.jvm.internal.l.g(textLayout, "textLayout");
                        Boolean boolValueOf = Boolean.valueOf(textLayout.d());
                        InterfaceC7000t0 interfaceC7000t1 = interfaceC7000t0;
                        interfaceC7000t1.setValue(boolValueOf);
                        int i24 = textLayout.f86314b.f86402f;
                        int i25 = i16;
                        if (i24 == i25 && ((Boolean) interfaceC7000t1.getValue()).booleanValue()) {
                            interfaceC6996r0.f(i25);
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA3);
            } else {
                objA3 = new p308oi.l() { // from class: Sb.U0
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        p507z1.Q textLayout = (p507z1.Q) obj;
                        kotlin.jvm.internal.l.g(textLayout, "textLayout");
                        Boolean boolValueOf = Boolean.valueOf(textLayout.d());
                        InterfaceC7000t0 interfaceC7000t1 = interfaceC7000t0;
                        interfaceC7000t1.setValue(boolValueOf);
                        int i24 = textLayout.f86314b.f86402f;
                        int i25 = i16;
                        if (i24 == i25 && ((Boolean) interfaceC7000t1.getValue()).booleanValue()) {
                            interfaceC6996r0.f(i25);
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            i18 = i17 >> 3;
            j15 = j110;
            p446w0.S5.c(text, null, j10, 0L, 0L, null, 0L, 2, false, iP2, 0, null, (p308oi.l) objA3, x10, c6994qI, (i18 & 14) | (i17 & 896), (234881024 & (i17 << 6)) | BR.showDescription, 110586);
            c6994qI.P(1058398050);
            if (((Boolean) interfaceC7000t0.getValue()).booleanValue()) {
                String upperCase2 = O1.q.s(c6994qI, R.string.more_capitalizated).toUpperCase(Locale.ROOT);
                kotlin.jvm.internal.l.f(upperCase2, "toUpperCase(...)");
                j15 = j15;
                j16 = j14;
                z11 = true;
                p446w0.S5.b(upperCase2, c2086q.a(S.O0.h(S.O0.j(C1565w.a(aVar, AbstractC2555v.a.b(new Pair[]{new Pair(Float.valueOf(0.0f), new C2558y(C2558y.f23310h)), new Pair(Float.valueOf(0.5f), new C2558y(j15)), new Pair(Float.valueOf(0.5f), new C2558y(j15)), new Pair(Float.valueOf(1.0f), new C2558y(j15))}), null, 6), ExtensionsKt.h(T0.f19811b, c6994qI), 0.0f, 0.0f, 0.0f, 14), 0.0f, ExtensionsKt.h(T0.f19810a, c6994qI), 1), O0.c.a.f14347i), j16, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35719x.d(c6994qI), c6994qI, i18 & 896, 0, 131064);
                c6994qI = c6994qI;
            } else {
                c6994qI = c6994qI;
                j16 = j14;
                z11 = true;
            }
            c6994qI.Y(false);
            c6994qI.Y(z11);
            j17 = j16;
            iVar2 = iVar5;
            i19 = i16;
            j18 = j15;
        } else {
            c6994qI.z0();
            i15 = i11 & 1;
            aVar = O0.i.a.f14365a;
            if (i15 != 0) {
                if (i22 != 0) {
                    iVar2 = aVar;
                }
                if ((i12 & 8) != 0) {
                    i13 &= -7169;
                    j13 = j10;
                }
                if ((i12 & 16) != 0) {
                    jC = F3.m.c(((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b)).getColor(R.color.background_color));
                    i13 &= -57345;
                }
                if (i23 != 0) {
                    i14 = 3;
                }
            } else {
                if (i22 != 0) {
                    iVar2 = aVar;
                }
                if ((i12 & 8) != 0) {
                    i13 &= -7169;
                    j13 = j10;
                }
                if ((i12 & 16) != 0) {
                    jC = F3.m.c(((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b)).getColor(R.color.background_color));
                    i13 &= -57345;
                }
                if (i23 != 0) {
                    i14 = 3;
                }
            }
            O0.i iVar6 = iVar2;
            i16 = i14;
            j14 = j13;
            i17 = i13;
            c6994qI.Z();
            c6994qI.P(1115079470);
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new p506z0.A0(i16);
                c6994qI.t(objA);
            }
            interfaceC6996r0 = (InterfaceC6996r0) objA;
            c6994qI.Y(false);
            O0.i iVarC5 = K.U.c(iVar6, false, null, null, onClick, 15);
            InterfaceC5434a0 interfaceC5434a0D3 = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T3 = c6994qI.T();
            O0.i iVarC6 = O0.h.c(iVarC5, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(interfaceC5434a0D3, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T3, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode3), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC6, InterfaceC5563g.a.f66769d, c6994qI);
            c2086q = C2086q.f18836a;
            c6994qI.P(1058381314);
            objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = C4.f.h(Boolean.FALSE);
                c6994qI.t(objA2);
            }
            interfaceC7000t0 = (InterfaceC7000t0) objA2;
            c6994qI.Y(false);
            long j111 = jC;
            int iP3 = interfaceC6996r0.p();
            c6994qI.P(1058389005);
            if ((458752 & i17) == 131072) {
                z10 = true;
            } else {
                z10 = false;
            }
            objA3 = c6994qI.A();
            if (z10) {
                objA3 = new p308oi.l() { // from class: Sb.U0
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        p507z1.Q textLayout = (p507z1.Q) obj;
                        kotlin.jvm.internal.l.g(textLayout, "textLayout");
                        Boolean boolValueOf = Boolean.valueOf(textLayout.d());
                        InterfaceC7000t0 interfaceC7000t1 = interfaceC7000t0;
                        interfaceC7000t1.setValue(boolValueOf);
                        int i24 = textLayout.f86314b.f86402f;
                        int i25 = i16;
                        if (i24 == i25 && ((Boolean) interfaceC7000t1.getValue()).booleanValue()) {
                            interfaceC6996r0.f(i25);
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA3);
            } else {
                objA3 = new p308oi.l() { // from class: Sb.U0
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        p507z1.Q textLayout = (p507z1.Q) obj;
                        kotlin.jvm.internal.l.g(textLayout, "textLayout");
                        Boolean boolValueOf = Boolean.valueOf(textLayout.d());
                        InterfaceC7000t0 interfaceC7000t1 = interfaceC7000t0;
                        interfaceC7000t1.setValue(boolValueOf);
                        int i24 = textLayout.f86314b.f86402f;
                        int i25 = i16;
                        if (i24 == i25 && ((Boolean) interfaceC7000t1.getValue()).booleanValue()) {
                            interfaceC6996r0.f(i25);
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            i18 = i17 >> 3;
            j15 = j111;
            p446w0.S5.c(text, null, j10, 0L, 0L, null, 0L, 2, false, iP3, 0, null, (p308oi.l) objA3, x10, c6994qI, (i18 & 14) | (i17 & 896), (234881024 & (i17 << 6)) | BR.showDescription, 110586);
            c6994qI.P(1058398050);
            if (((Boolean) interfaceC7000t0.getValue()).booleanValue()) {
                String upperCase3 = O1.q.s(c6994qI, R.string.more_capitalizated).toUpperCase(Locale.ROOT);
                kotlin.jvm.internal.l.f(upperCase3, "toUpperCase(...)");
                j15 = j15;
                j16 = j14;
                z11 = true;
                p446w0.S5.b(upperCase3, c2086q.a(S.O0.h(S.O0.j(C1565w.a(aVar, AbstractC2555v.a.b(new Pair[]{new Pair(Float.valueOf(0.0f), new C2558y(C2558y.f23310h)), new Pair(Float.valueOf(0.5f), new C2558y(j15)), new Pair(Float.valueOf(0.5f), new C2558y(j15)), new Pair(Float.valueOf(1.0f), new C2558y(j15))}), null, 6), ExtensionsKt.h(T0.f19811b, c6994qI), 0.0f, 0.0f, 0.0f, 14), 0.0f, ExtensionsKt.h(T0.f19810a, c6994qI), 1), O0.c.a.f14347i), j16, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35719x.d(c6994qI), c6994qI, i18 & 896, 0, 131064);
                c6994qI = c6994qI;
            } else {
                c6994qI = c6994qI;
                j16 = j14;
                z11 = true;
            }
            c6994qI.Y(false);
            c6994qI.Y(z11);
            j17 = j16;
            iVar2 = iVar6;
            i19 = i16;
            j18 = j15;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final O0.i iVar7 = iVar2;
            s0A0.f85921d = new p308oi.p() { // from class: Sb.V0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    p507z1.X x11 = x10;
                    p308oi.a aVar3 = onClick;
                    int i24 = i12;
                    W0.a(iVar7, text, j10, j17, j18, i19, x11, aVar3, (InterfaceC6988n) obj, iM, i24);
                    return Unit.f62964a;
                }
            };
        }
    }
}
