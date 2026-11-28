package Vb;

import J3.C1366x;
import Rb.C1872a;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.D1;
import S.O0;
import S.Y0;
import Sb.C2157a4;
import Sb.C2330z3;
import Sb.G1;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.Unit;
import p252m1.C5435b;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p312p1.C5675o0;
import p446w0.C1;
import p446w0.R1;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class L {
    /* JADX WARN: Code duplicated, block: B:102:0x0152  */
    /* JADX WARN: Code duplicated, block: B:103:0x0155  */
    /* JADX WARN: Code duplicated, block: B:106:0x0195  */
    /* JADX WARN: Code duplicated, block: B:107:0x0199  */
    /* JADX WARN: Code duplicated, block: B:110:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:112:0x0208  */
    /* JADX WARN: Code duplicated, block: B:115:0x023a  */
    /* JADX WARN: Code duplicated, block: B:116:0x023e  */
    /* JADX WARN: Code duplicated, block: B:119:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:121:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:124:0x0330  */
    /* JADX WARN: Code duplicated, block: B:125:0x0334  */
    /* JADX WARN: Code duplicated, block: B:128:0x0345  */
    /* JADX WARN: Code duplicated, block: B:129:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:132:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:135:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:138:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:140:0x0464  */
    /* JADX WARN: Code duplicated, block: B:143:0x0480  */
    /* JADX WARN: Code duplicated, block: B:145:0x049b  */
    /* JADX WARN: Code duplicated, block: B:147:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:149:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:152:0x0500 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:153:0x0502  */
    /* JADX WARN: Code duplicated, block: B:155:0x0507  */
    /* JADX WARN: Code duplicated, block: B:157:0x0558  */
    /* JADX WARN: Code duplicated, block: B:161:0x0575  */
    /* JADX WARN: Code duplicated, block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x008e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0096  */
    /* JADX WARN: Code duplicated, block: B:44:0x0099  */
    /* JADX WARN: Code duplicated, block: B:46:0x009e  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:66:0x00df  */
    /* JADX WARN: Code duplicated, block: B:70:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:77:0x0102  */
    /* JADX WARN: Code duplicated, block: B:79:0x0109  */
    /* JADX WARN: Code duplicated, block: B:81:0x010f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0117  */
    /* JADX WARN: Code duplicated, block: B:87:0x0125  */
    /* JADX WARN: Code duplicated, block: B:93:0x013f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0142  */
    /* JADX WARN: Code duplicated, block: B:96:0x0145  */
    /* JADX WARN: Code duplicated, block: B:99:0x014a  */
    /* JADX WARN: Instruction removed from duplicated block: B:132:0x03d2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:93:0x013f, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(final O0.i iVar, final String str, String str2, Integer num, final String str3, final C2558y c2558y, float f10, final p003a0.g artworkShape, p199j7.a aVar, final boolean z10, final boolean z11, final int i10, boolean z12, InterfaceC6988n interfaceC6988n, final int i11, final int i12, final int i13) {
        int i14;
        String str4;
        Integer num2;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        String str5;
        boolean z13;
        float fY1;
        o1.E.a aVar2;
        InterfaceC5563g.a.c cVar;
        InterfaceC5563g.a.e eVar;
        InterfaceC5563g.a.b bVar;
        InterfaceC5563g.a.C0784a c0784a;
        InterfaceC5563g.a.d dVar;
        O0.i.a aVar3;
        C6994q c6994q;
        Integer num3;
        C6994q c6994q2;
        o1.E.a aVar4;
        Integer num4;
        boolean z14;
        C6994q c6994q3;
        InterfaceC5563g.a.b bVar2;
        boolean z15;
        o1.E.a aVar5;
        InterfaceC5563g.a.c cVar2;
        InterfaceC5563g.a.C0784a c0784a2;
        Integer num5;
        C6994q c6994q4;
        ?? r10;
        C6994q c6994q5;
        String str6;
        C6994q c6994q6;
        final String str7;
        final p199j7.a aVar6;
        final boolean z16;
        final Integer num6;
        final float f11;
        float f12;
        C6994q c6994q7;
        S0 s0A0;
        int i22;
        int i23;
        int i24;
        int i25;
        kotlin.jvm.internal.l.g(artworkShape, "artworkShape");
        C6994q c6994qI = interfaceC6988n.i(-860921886);
        if ((i11 & 6) == 0) {
            i14 = (c6994qI.O(iVar) ? 4 : 2) | i11;
        } else {
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            i14 |= c6994qI.O(str) ? 32 : 16;
        }
        int i26 = i13 & 4;
        if (i26 != 0) {
            i14 |= BR.showDescription;
            str4 = str2;
        } else if ((i11 & BR.showDescription) == 0) {
            str4 = str2;
            i14 |= c6994qI.O(str4) ? 256 : 128;
        } else {
            str4 = str2;
        }
        int i27 = i13 & 8;
        if (i27 == 0) {
            if ((i11 & 3072) == 0) {
                num2 = num;
                i14 |= c6994qI.O(num2) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            if ((i11 & 24576) != 0) {
                if (c6994qI.O(str3)) {
                    i25 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i25 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                }
                i14 |= i25;
            }
            if ((i11 & 196608) == 0) {
                if (c6994qI.O(c2558y)) {
                    i24 = 131072;
                } else {
                    i24 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i14 |= i24;
            }
            i15 = i14 | 1572864;
            if ((i11 & 12582912) == 0) {
                if (c6994qI.O(artworkShape)) {
                    i23 = 8388608;
                } else {
                    i23 = 4194304;
                }
                i15 |= i23;
            }
            i16 = i15 | 100663296;
            if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 0) {
                if (c6994qI.c(z10)) {
                    i22 = 536870912;
                } else {
                    i22 = 268435456;
                }
                i16 |= i22;
            }
            i17 = i16;
            if (c6994qI.c(z11)) {
                i18 = 4;
            } else {
                i18 = 2;
            }
            i19 = i12 | i18 | (c6994qI.e(i10) ? 32 : 16);
            i20 = i13 & 4096;
            if (i20 != 0) {
                i21 = i20;
                if ((i12 & BR.showDescription) == 0) {
                    i19 |= c6994qI.c(z12) ? 256 : 128;
                }
                if ((i17 & 306783379) != 306783378 && (i19 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
                    c6994qI.I();
                    f11 = f10;
                    aVar6 = aVar;
                    z16 = z12;
                    str7 = str4;
                    num6 = num2;
                    c6994q7 = c6994qI;
                } else {
                    if (i26 != 0) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    Integer num7 = i27 == 0 ? num2 : null;
                    float f13 = M.f23814a;
                    p199j7.a aVar7 = p199j7.a.SPECIFIC_RECTANGLE;
                    if (i21 != 0) {
                        z13 = false;
                    } else {
                        z13 = z12;
                    }
                    fY1 = ((O1.c) c6994qI.y(C5675o0.f67966h)).y1();
                    O0.i iVarF = C2062f1.f(C2062f1.e(iVar, 1.0f), M.f23814a);
                    C2057e.l lVar = C2057e.f18733c;
                    O0.e.a aVar8 = O0.c.a.f14350m;
                    C2103z c2103zA = C2099x.a(lVar, aVar8, c6994qI, 0);
                    int iHashCode = Long.hashCode(c6994qI.f86140T);
                    p506z0.J0 j0T = c6994qI.T();
                    O0.i iVarC = O0.h.c(iVarF, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    aVar2 = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar2);
                    } else {
                        c6994qI.r();
                    }
                    cVar = InterfaceC5563g.a.f66771f;
                    H1.c(c2103zA, cVar, c6994qI);
                    eVar = InterfaceC5563g.a.f66770e;
                    H1.c(j0T, eVar, c6994qI);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    bVar = InterfaceC5563g.a.f66772g;
                    H1.a(c6994qI, numValueOf, bVar);
                    c0784a = InterfaceC5563g.a.f66773h;
                    H1.b(c6994qI, c0784a);
                    dVar = InterfaceC5563g.a.f66769d;
                    H1.c(iVarC, dVar, c6994qI);
                    c6994qI.P(1045624851);
                    aVar3 = O0.i.a.f14365a;
                    if (z10) {
                        C1.a(C2062f1.f(O0.j(aVar3, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b + M.f23815b + M.f23817d, 0.0f, 0.0f, 0.0f, 14), E1.M.f(c6994qI, R.dimen.line_divider_stroke)), 0.0f, C1872a.c(c6994qI), c6994qI, 0, 2);
                        c6994q = c6994qI;
                    } else {
                        c6994q = c6994qI;
                    }
                    c6994q.Y(false);
                    E1.M.c(C2062f1.f(aVar3, 8), c6994q);
                    O0.e.b bVar3 = O0.c.a.f14349k;
                    C2057e.k kVar = C2057e.f18731a;
                    C2047a1 c2047a1A = Y0.a(kVar, bVar3, c6994q, 48);
                    int iHashCode2 = Long.hashCode(c6994q.f86140T);
                    p506z0.J0 j0T2 = c6994q.T();
                    O0.i iVarC2 = O0.h.c(aVar3, c6994q);
                    c6994q.G();
                    if (c6994q.f86139S) {
                        c6994q.H(aVar2);
                    } else {
                        c6994q.r();
                    }
                    H1.c(c2047a1A, cVar, c6994q);
                    H1.c(j0T2, eVar, c6994q);
                    C1366x.f(iHashCode2, c6994q, bVar, c6994q, c0784a);
                    H1.c(iVarC2, dVar, c6994q);
                    C6994q c6994q8 = c6994q;
                    C2330z3.c(C2062f1.s(aVar3, ((p036bc.l) c6994q.y(Rb.n.f17008c)).f35817b), null, C2330z3.d(false, z11), 0L, 0L, c6994q8, 0, 26);
                    int i28 = i17 >> 9;
                    num3 = num7;
                    c6994q2 = c6994q8;
                    G1.a(C2062f1.n(aVar3, M.f23815b), str3, null, 1.0f, artworkShape, false, aVar7.a(), c2558y, null, null, i10, null, c6994q2, (i28 & 57344) | (i28 & 112) | 6 | (i28 & 7168) | ((i17 << 6) & 29360128), (i19 >> 3) & 14, 2852);
                    C2103z c2103zA2 = C2099x.a(lVar, aVar8, c6994q2, 0);
                    int iHashCode3 = Long.hashCode(c6994q2.f86140T);
                    p506z0.J0 j0T3 = c6994q2.T();
                    O0.i iVarC3 = O0.h.c(aVar3, c6994q2);
                    c6994q2.G();
                    if (c6994q2.f86139S) {
                        aVar4 = aVar2;
                        c6994q2.H(aVar4);
                    } else {
                        aVar4 = aVar2;
                        c6994q2.r();
                    }
                    H1.c(c2103zA2, cVar, c6994q2);
                    H1.c(j0T3, eVar, c6994q2);
                    C1366x.f(iHashCode3, c6994q2, bVar, c6994q2, c0784a);
                    H1.c(iVarC3, dVar, c6994q2);
                    C2047a1 c2047a1A2 = Y0.a(kVar, O0.c.a.f14348j, c6994q2, 0);
                    int iHashCode4 = Long.hashCode(c6994q2.f86140T);
                    p506z0.J0 j0T4 = c6994q2.T();
                    O0.i iVarC4 = O0.h.c(aVar3, c6994q2);
                    c6994q2.G();
                    if (c6994q2.f86139S) {
                        c6994q2.H(aVar4);
                    } else {
                        c6994q2.r();
                    }
                    H1.c(c2047a1A2, cVar, c6994q2);
                    H1.c(j0T4, eVar, c6994q2);
                    C1366x.f(iHashCode4, c6994q2, bVar, c6994q2, c0784a);
                    H1.c(iVarC4, dVar, c6994q2);
                    if (num3 != null) {
                        c6994q2.P(-1556170803);
                        num4 = num3;
                        String str8 = NumberFormat.getInstance(Locale.getDefault()).format(num4);
                        O0.i iVarD1 = C2062f1.s(aVar3, M.f23816c).d1(new D1(C5435b.f64951a));
                        kotlin.jvm.internal.l.d(str8);
                        S5.b(str8, iVarD1, C1872a.f(c6994q2), 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 1, 0, null, ((p036bc.g) c6994q2.y(Rb.n.f17010e)).f35710n.d(c6994q2), c6994q2, 0, 24576, 113656);
                        C6994q c6994q9 = c6994q2;
                        z14 = false;
                        c6994q9.Y(false);
                        c6994q3 = c6994q9;
                    } else {
                        num4 = num3;
                        z14 = false;
                        c6994q2.P(-1555459539);
                        E1.M.c(C2062f1.s(aVar3, M.f23817d), c6994q2);
                        c6994q2.Y(false);
                        c6994q3 = c6994q2;
                    }
                    c6994q3.P(-881455154);
                    if (str != null) {
                        D1 d10 = new D1(C5435b.f64951a);
                        if (1.0f <= 0.0d) {
                            T.a.a("invalid weight; must be greater than zero");
                        }
                        C6994q c6994q10 = c6994q3;
                        aVar5 = aVar4;
                        z15 = z14;
                        cVar2 = cVar;
                        c0784a2 = c0784a;
                        num5 = num4;
                        bVar2 = bVar;
                        S5.b(str, d10.d1(new C2100x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true)), C1872a.f(c6994q3), 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, ((p036bc.g) c6994q3.y(Rb.n.f17010e)).f35713q.d(c6994q3), c6994q10, (i17 >> 3) & 14, 24576, 114680);
                        c6994q4 = c6994q10;
                    } else {
                        bVar2 = bVar;
                        z15 = z14;
                        aVar5 = aVar4;
                        cVar2 = cVar;
                        c0784a2 = c0784a;
                        num5 = num4;
                        c6994q4 = c6994q3;
                    }
                    c6994q4.Y(z15);
                    c6994q4.P(-881439236);
                    if (z13) {
                        InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, z15);
                        int iHashCode5 = Long.hashCode(c6994q4.f86140T);
                        p506z0.J0 j0T5 = c6994q4.T();
                        O0.i iVarC5 = O0.h.c(aVar3, c6994q4);
                        c6994q4.G();
                        if (c6994q4.f86139S) {
                            c6994q4.H(aVar5);
                        } else {
                            c6994q4.r();
                        }
                        H1.c(interfaceC5434a0D, cVar2, c6994q4);
                        H1.c(j0T5, eVar, c6994q4);
                        C1366x.f(iHashCode5, c6994q4, bVar2, c6994q4, c0784a2);
                        H1.c(iVarC5, dVar, c6994q4);
                        C2086q c2086q = C2086q.f18836a;
                        p025b1.d dVarB = p411u1.f.b(R.drawable.ic_chevron_bold_asset, c6994q4, 54);
                        r10 = 1;
                        C6994q c6994q11 = c6994q4;
                        R1.c(dVarB, null, S.D0.c(c2086q.a(C2062f1.n(aVar3, dVarB.f34823c * fY1), O0.c.a.f14344f), 0.0f, C2157a4.f20041c, 1), C1872a.g(0L, c6994q4, 1), c6994q11, 48, 0);
                        C6994q c6994q12 = c6994q11;
                        c6994q12.Y(true);
                        c6994q5 = c6994q12;
                    } else {
                        r10 = 1;
                        c6994q5 = c6994q4;
                    }
                    c6994q5.Y(z15);
                    c6994q5.Y(r10);
                    c6994q5.P(1020396986);
                    if (str5 != null) {
                        if (num5 != null) {
                            f12 = M.f23816c;
                        } else {
                            f12 = M.f23817d;
                        }
                        C6994q c6994q13 = c6994q5;
                        str6 = str5;
                        S5.b(str6, O0.j(aVar3, f12, 0.0f, 0.0f, 0.0f, 14), C1872a.g(0L, c6994q5, r10), 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((p036bc.g) c6994q5.y(Rb.n.f17010e)).f35716t.d(c6994q5), c6994q13, (i17 >> 6) & 14, 24576, 114680);
                        c6994q6 = c6994q13;
                    } else {
                        str6 = str5;
                        c6994q6 = c6994q5;
                    }
                    c6994q6.Y(z15);
                    c6994q6.Y(r10);
                    c6994q6.Y(r10);
                    c6994q6.Y(r10);
                    str7 = str6;
                    aVar6 = aVar7;
                    z16 = z13;
                    num6 = num5;
                    f11 = 1.0f;
                    c6994q7 = c6994q6;
                }
                s0A0 = c6994q7.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: Vb.K
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                            int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                            boolean z17 = z16;
                            int i29 = i13;
                            L.a(iVar, str, str7, num6, str3, c2558y, f11, artworkShape, aVar6, z10, z11, i10, z17, (InterfaceC6988n) obj, iM, iM2, i29);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i19 |= BR.showDescription;
            i21 = i20;
            if ((i17 & 306783379) != 306783378) {
                if (i26 != 0) {
                    str5 = null;
                } else {
                    str5 = str4;
                }
                if (i27 == 0) {
                }
                float f14 = M.f23814a;
                p199j7.a aVar9 = p199j7.a.SPECIFIC_RECTANGLE;
                if (i21 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                fY1 = ((O1.c) c6994qI.y(C5675o0.f67966h)).y1();
                O0.i iVarF2 = C2062f1.f(C2062f1.e(iVar, 1.0f), M.f23814a);
                C2057e.l lVar2 = C2057e.f18733c;
                O0.e.a aVar10 = O0.c.a.f14350m;
                C2103z c2103zA3 = C2099x.a(lVar2, aVar10, c6994qI, 0);
                int iHashCode6 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T6 = c6994qI.T();
                O0.i iVarC6 = O0.h.c(iVarF2, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                cVar = InterfaceC5563g.a.f66771f;
                H1.c(c2103zA3, cVar, c6994qI);
                eVar = InterfaceC5563g.a.f66770e;
                H1.c(j0T6, eVar, c6994qI);
                Integer numValueOf2 = Integer.valueOf(iHashCode6);
                bVar = InterfaceC5563g.a.f66772g;
                H1.a(c6994qI, numValueOf2, bVar);
                c0784a = InterfaceC5563g.a.f66773h;
                H1.b(c6994qI, c0784a);
                dVar = InterfaceC5563g.a.f66769d;
                H1.c(iVarC6, dVar, c6994qI);
                c6994qI.P(1045624851);
                aVar3 = O0.i.a.f14365a;
                if (z10) {
                    C1.a(C2062f1.f(O0.j(aVar3, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b + M.f23815b + M.f23817d, 0.0f, 0.0f, 0.0f, 14), E1.M.f(c6994qI, R.dimen.line_divider_stroke)), 0.0f, C1872a.c(c6994qI), c6994qI, 0, 2);
                    c6994q = c6994qI;
                } else {
                    c6994q = c6994qI;
                }
                c6994q.Y(false);
                E1.M.c(C2062f1.f(aVar3, 8), c6994q);
                O0.e.b bVar4 = O0.c.a.f14349k;
                C2057e.k kVar2 = C2057e.f18731a;
                C2047a1 c2047a1A3 = Y0.a(kVar2, bVar4, c6994q, 48);
                int iHashCode7 = Long.hashCode(c6994q.f86140T);
                p506z0.J0 j0T7 = c6994q.T();
                O0.i iVarC7 = O0.h.c(aVar3, c6994q);
                c6994q.G();
                if (c6994q.f86139S) {
                    c6994q.H(aVar2);
                } else {
                    c6994q.r();
                }
                H1.c(c2047a1A3, cVar, c6994q);
                H1.c(j0T7, eVar, c6994q);
                C1366x.f(iHashCode7, c6994q, bVar, c6994q, c0784a);
                H1.c(iVarC7, dVar, c6994q);
                C6994q c6994q14 = c6994q;
                C2330z3.c(C2062f1.s(aVar3, ((p036bc.l) c6994q.y(Rb.n.f17008c)).f35817b), null, C2330z3.d(false, z11), 0L, 0L, c6994q14, 0, 26);
                int i29 = i17 >> 9;
                num3 = num7;
                c6994q2 = c6994q14;
                G1.a(C2062f1.n(aVar3, M.f23815b), str3, null, 1.0f, artworkShape, false, aVar9.a(), c2558y, null, null, i10, null, c6994q2, (i29 & 57344) | (i29 & 112) | 6 | (i29 & 7168) | ((i17 << 6) & 29360128), (i19 >> 3) & 14, 2852);
                C2103z c2103zA4 = C2099x.a(lVar2, aVar10, c6994q2, 0);
                int iHashCode8 = Long.hashCode(c6994q2.f86140T);
                p506z0.J0 j0T8 = c6994q2.T();
                O0.i iVarC8 = O0.h.c(aVar3, c6994q2);
                c6994q2.G();
                if (c6994q2.f86139S) {
                    aVar4 = aVar2;
                    c6994q2.H(aVar4);
                } else {
                    aVar4 = aVar2;
                    c6994q2.r();
                }
                H1.c(c2103zA4, cVar, c6994q2);
                H1.c(j0T8, eVar, c6994q2);
                C1366x.f(iHashCode8, c6994q2, bVar, c6994q2, c0784a);
                H1.c(iVarC8, dVar, c6994q2);
                C2047a1 c2047a1A4 = Y0.a(kVar2, O0.c.a.f14348j, c6994q2, 0);
                int iHashCode9 = Long.hashCode(c6994q2.f86140T);
                p506z0.J0 j0T9 = c6994q2.T();
                O0.i iVarC9 = O0.h.c(aVar3, c6994q2);
                c6994q2.G();
                if (c6994q2.f86139S) {
                    c6994q2.H(aVar4);
                } else {
                    c6994q2.r();
                }
                H1.c(c2047a1A4, cVar, c6994q2);
                H1.c(j0T9, eVar, c6994q2);
                C1366x.f(iHashCode9, c6994q2, bVar, c6994q2, c0784a);
                H1.c(iVarC9, dVar, c6994q2);
                if (num3 != null) {
                    c6994q2.P(-1556170803);
                    num4 = num3;
                    String str9 = NumberFormat.getInstance(Locale.getDefault()).format(num4);
                    O0.i iVarD2 = C2062f1.s(aVar3, M.f23816c).d1(new D1(C5435b.f64951a));
                    kotlin.jvm.internal.l.d(str9);
                    S5.b(str9, iVarD2, C1872a.f(c6994q2), 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 1, 0, null, ((p036bc.g) c6994q2.y(Rb.n.f17010e)).f35710n.d(c6994q2), c6994q2, 0, 24576, 113656);
                    C6994q c6994q15 = c6994q2;
                    z14 = false;
                    c6994q15.Y(false);
                    c6994q3 = c6994q15;
                } else {
                    num4 = num3;
                    z14 = false;
                    c6994q2.P(-1555459539);
                    E1.M.c(C2062f1.s(aVar3, M.f23817d), c6994q2);
                    c6994q2.Y(false);
                    c6994q3 = c6994q2;
                }
                c6994q3.P(-881455154);
                if (str != null) {
                    D1 d11 = new D1(C5435b.f64951a);
                    if (1.0f <= 0.0d) {
                        T.a.a("invalid weight; must be greater than zero");
                    }
                    C6994q c6994q16 = c6994q3;
                    aVar5 = aVar4;
                    z15 = z14;
                    cVar2 = cVar;
                    c0784a2 = c0784a;
                    num5 = num4;
                    bVar2 = bVar;
                    S5.b(str, d11.d1(new C2100x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true)), C1872a.f(c6994q3), 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, ((p036bc.g) c6994q3.y(Rb.n.f17010e)).f35713q.d(c6994q3), c6994q16, (i17 >> 3) & 14, 24576, 114680);
                    c6994q4 = c6994q16;
                } else {
                    bVar2 = bVar;
                    z15 = z14;
                    aVar5 = aVar4;
                    cVar2 = cVar;
                    c0784a2 = c0784a;
                    num5 = num4;
                    c6994q4 = c6994q3;
                }
                c6994q4.Y(z15);
                c6994q4.P(-881439236);
                if (z13) {
                    InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(O0.c.a.f14339a, z15);
                    int iHashCode10 = Long.hashCode(c6994q4.f86140T);
                    p506z0.J0 j0T10 = c6994q4.T();
                    O0.i iVarC10 = O0.h.c(aVar3, c6994q4);
                    c6994q4.G();
                    if (c6994q4.f86139S) {
                        c6994q4.H(aVar5);
                    } else {
                        c6994q4.r();
                    }
                    H1.c(interfaceC5434a0D2, cVar2, c6994q4);
                    H1.c(j0T10, eVar, c6994q4);
                    C1366x.f(iHashCode10, c6994q4, bVar2, c6994q4, c0784a2);
                    H1.c(iVarC10, dVar, c6994q4);
                    C2086q c2086q2 = C2086q.f18836a;
                    p025b1.d dVarB2 = p411u1.f.b(R.drawable.ic_chevron_bold_asset, c6994q4, 54);
                    r10 = 1;
                    C6994q c6994q17 = c6994q4;
                    R1.c(dVarB2, null, S.D0.c(c2086q2.a(C2062f1.n(aVar3, dVarB2.f34823c * fY1), O0.c.a.f14344f), 0.0f, C2157a4.f20041c, 1), C1872a.g(0L, c6994q4, 1), c6994q17, 48, 0);
                    C6994q c6994q18 = c6994q17;
                    c6994q18.Y(true);
                    c6994q5 = c6994q18;
                } else {
                    r10 = 1;
                    c6994q5 = c6994q4;
                }
                c6994q5.Y(z15);
                c6994q5.Y(r10);
                c6994q5.P(1020396986);
                if (str5 != null) {
                    if (num5 != null) {
                        f12 = M.f23816c;
                    } else {
                        f12 = M.f23817d;
                    }
                    C6994q c6994q19 = c6994q5;
                    str6 = str5;
                    S5.b(str6, O0.j(aVar3, f12, 0.0f, 0.0f, 0.0f, 14), C1872a.g(0L, c6994q5, r10), 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((p036bc.g) c6994q5.y(Rb.n.f17010e)).f35716t.d(c6994q5), c6994q19, (i17 >> 6) & 14, 24576, 114680);
                    c6994q6 = c6994q19;
                } else {
                    str6 = str5;
                    c6994q6 = c6994q5;
                }
                c6994q6.Y(z15);
                c6994q6.Y(r10);
                c6994q6.Y(r10);
                c6994q6.Y(r10);
                str7 = str6;
                aVar6 = aVar9;
                z16 = z13;
                num6 = num5;
                f11 = 1.0f;
                c6994q7 = c6994q6;
            } else {
                if (i26 != 0) {
                    str5 = null;
                } else {
                    str5 = str4;
                }
                if (i27 == 0) {
                }
                float f15 = M.f23814a;
                p199j7.a aVar11 = p199j7.a.SPECIFIC_RECTANGLE;
                if (i21 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                fY1 = ((O1.c) c6994qI.y(C5675o0.f67966h)).y1();
                O0.i iVarF3 = C2062f1.f(C2062f1.e(iVar, 1.0f), M.f23814a);
                C2057e.l lVar3 = C2057e.f18733c;
                O0.e.a aVar12 = O0.c.a.f14350m;
                C2103z c2103zA5 = C2099x.a(lVar3, aVar12, c6994qI, 0);
                int iHashCode11 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T11 = c6994qI.T();
                O0.i iVarC11 = O0.h.c(iVarF3, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                cVar = InterfaceC5563g.a.f66771f;
                H1.c(c2103zA5, cVar, c6994qI);
                eVar = InterfaceC5563g.a.f66770e;
                H1.c(j0T11, eVar, c6994qI);
                Integer numValueOf3 = Integer.valueOf(iHashCode11);
                bVar = InterfaceC5563g.a.f66772g;
                H1.a(c6994qI, numValueOf3, bVar);
                c0784a = InterfaceC5563g.a.f66773h;
                H1.b(c6994qI, c0784a);
                dVar = InterfaceC5563g.a.f66769d;
                H1.c(iVarC11, dVar, c6994qI);
                c6994qI.P(1045624851);
                aVar3 = O0.i.a.f14365a;
                if (z10) {
                    C1.a(C2062f1.f(O0.j(aVar3, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b + M.f23815b + M.f23817d, 0.0f, 0.0f, 0.0f, 14), E1.M.f(c6994qI, R.dimen.line_divider_stroke)), 0.0f, C1872a.c(c6994qI), c6994qI, 0, 2);
                    c6994q = c6994qI;
                } else {
                    c6994q = c6994qI;
                }
                c6994q.Y(false);
                E1.M.c(C2062f1.f(aVar3, 8), c6994q);
                O0.e.b bVar5 = O0.c.a.f14349k;
                C2057e.k kVar3 = C2057e.f18731a;
                C2047a1 c2047a1A5 = Y0.a(kVar3, bVar5, c6994q, 48);
                int iHashCode12 = Long.hashCode(c6994q.f86140T);
                p506z0.J0 j0T12 = c6994q.T();
                O0.i iVarC12 = O0.h.c(aVar3, c6994q);
                c6994q.G();
                if (c6994q.f86139S) {
                    c6994q.H(aVar2);
                } else {
                    c6994q.r();
                }
                H1.c(c2047a1A5, cVar, c6994q);
                H1.c(j0T12, eVar, c6994q);
                C1366x.f(iHashCode12, c6994q, bVar, c6994q, c0784a);
                H1.c(iVarC12, dVar, c6994q);
                C6994q c6994q110 = c6994q;
                C2330z3.c(C2062f1.s(aVar3, ((p036bc.l) c6994q.y(Rb.n.f17008c)).f35817b), null, C2330z3.d(false, z11), 0L, 0L, c6994q110, 0, 26);
                int i210 = i17 >> 9;
                num3 = num7;
                c6994q2 = c6994q110;
                G1.a(C2062f1.n(aVar3, M.f23815b), str3, null, 1.0f, artworkShape, false, aVar11.a(), c2558y, null, null, i10, null, c6994q2, (i210 & 57344) | (i210 & 112) | 6 | (i210 & 7168) | ((i17 << 6) & 29360128), (i19 >> 3) & 14, 2852);
                C2103z c2103zA6 = C2099x.a(lVar3, aVar12, c6994q2, 0);
                int iHashCode13 = Long.hashCode(c6994q2.f86140T);
                p506z0.J0 j0T13 = c6994q2.T();
                O0.i iVarC13 = O0.h.c(aVar3, c6994q2);
                c6994q2.G();
                if (c6994q2.f86139S) {
                    aVar4 = aVar2;
                    c6994q2.H(aVar4);
                } else {
                    aVar4 = aVar2;
                    c6994q2.r();
                }
                H1.c(c2103zA6, cVar, c6994q2);
                H1.c(j0T13, eVar, c6994q2);
                C1366x.f(iHashCode13, c6994q2, bVar, c6994q2, c0784a);
                H1.c(iVarC13, dVar, c6994q2);
                C2047a1 c2047a1A6 = Y0.a(kVar3, O0.c.a.f14348j, c6994q2, 0);
                int iHashCode14 = Long.hashCode(c6994q2.f86140T);
                p506z0.J0 j0T14 = c6994q2.T();
                O0.i iVarC14 = O0.h.c(aVar3, c6994q2);
                c6994q2.G();
                if (c6994q2.f86139S) {
                    c6994q2.H(aVar4);
                } else {
                    c6994q2.r();
                }
                H1.c(c2047a1A6, cVar, c6994q2);
                H1.c(j0T14, eVar, c6994q2);
                C1366x.f(iHashCode14, c6994q2, bVar, c6994q2, c0784a);
                H1.c(iVarC14, dVar, c6994q2);
                if (num3 != null) {
                    c6994q2.P(-1556170803);
                    num4 = num3;
                    String str10 = NumberFormat.getInstance(Locale.getDefault()).format(num4);
                    O0.i iVarD3 = C2062f1.s(aVar3, M.f23816c).d1(new D1(C5435b.f64951a));
                    kotlin.jvm.internal.l.d(str10);
                    S5.b(str10, iVarD3, C1872a.f(c6994q2), 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 1, 0, null, ((p036bc.g) c6994q2.y(Rb.n.f17010e)).f35710n.d(c6994q2), c6994q2, 0, 24576, 113656);
                    C6994q c6994q111 = c6994q2;
                    z14 = false;
                    c6994q111.Y(false);
                    c6994q3 = c6994q111;
                } else {
                    num4 = num3;
                    z14 = false;
                    c6994q2.P(-1555459539);
                    E1.M.c(C2062f1.s(aVar3, M.f23817d), c6994q2);
                    c6994q2.Y(false);
                    c6994q3 = c6994q2;
                }
                c6994q3.P(-881455154);
                if (str != null) {
                    D1 d12 = new D1(C5435b.f64951a);
                    if (1.0f <= 0.0d) {
                        T.a.a("invalid weight; must be greater than zero");
                    }
                    C6994q c6994q112 = c6994q3;
                    aVar5 = aVar4;
                    z15 = z14;
                    cVar2 = cVar;
                    c0784a2 = c0784a;
                    num5 = num4;
                    bVar2 = bVar;
                    S5.b(str, d12.d1(new C2100x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true)), C1872a.f(c6994q3), 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, ((p036bc.g) c6994q3.y(Rb.n.f17010e)).f35713q.d(c6994q3), c6994q112, (i17 >> 3) & 14, 24576, 114680);
                    c6994q4 = c6994q112;
                } else {
                    bVar2 = bVar;
                    z15 = z14;
                    aVar5 = aVar4;
                    cVar2 = cVar;
                    c0784a2 = c0784a;
                    num5 = num4;
                    c6994q4 = c6994q3;
                }
                c6994q4.Y(z15);
                c6994q4.P(-881439236);
                if (z13) {
                    InterfaceC5434a0 interfaceC5434a0D3 = C2076l.d(O0.c.a.f14339a, z15);
                    int iHashCode15 = Long.hashCode(c6994q4.f86140T);
                    p506z0.J0 j0T15 = c6994q4.T();
                    O0.i iVarC15 = O0.h.c(aVar3, c6994q4);
                    c6994q4.G();
                    if (c6994q4.f86139S) {
                        c6994q4.H(aVar5);
                    } else {
                        c6994q4.r();
                    }
                    H1.c(interfaceC5434a0D3, cVar2, c6994q4);
                    H1.c(j0T15, eVar, c6994q4);
                    C1366x.f(iHashCode15, c6994q4, bVar2, c6994q4, c0784a2);
                    H1.c(iVarC15, dVar, c6994q4);
                    C2086q c2086q3 = C2086q.f18836a;
                    p025b1.d dVarB3 = p411u1.f.b(R.drawable.ic_chevron_bold_asset, c6994q4, 54);
                    r10 = 1;
                    C6994q c6994q113 = c6994q4;
                    R1.c(dVarB3, null, S.D0.c(c2086q3.a(C2062f1.n(aVar3, dVarB3.f34823c * fY1), O0.c.a.f14344f), 0.0f, C2157a4.f20041c, 1), C1872a.g(0L, c6994q4, 1), c6994q113, 48, 0);
                    C6994q c6994q114 = c6994q113;
                    c6994q114.Y(true);
                    c6994q5 = c6994q114;
                } else {
                    r10 = 1;
                    c6994q5 = c6994q4;
                }
                c6994q5.Y(z15);
                c6994q5.Y(r10);
                c6994q5.P(1020396986);
                if (str5 != null) {
                    if (num5 != null) {
                        f12 = M.f23816c;
                    } else {
                        f12 = M.f23817d;
                    }
                    C6994q c6994q115 = c6994q5;
                    str6 = str5;
                    S5.b(str6, O0.j(aVar3, f12, 0.0f, 0.0f, 0.0f, 14), C1872a.g(0L, c6994q5, r10), 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((p036bc.g) c6994q5.y(Rb.n.f17010e)).f35716t.d(c6994q5), c6994q115, (i17 >> 6) & 14, 24576, 114680);
                    c6994q6 = c6994q115;
                } else {
                    str6 = str5;
                    c6994q6 = c6994q5;
                }
                c6994q6.Y(z15);
                c6994q6.Y(r10);
                c6994q6.Y(r10);
                c6994q6.Y(r10);
                str7 = str6;
                aVar6 = aVar11;
                z16 = z13;
                num6 = num5;
                f11 = 1.0f;
                c6994q7 = c6994q6;
            }
            s0A0 = c6994q7.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Vb.K
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                        int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                        boolean z17 = z16;
                        int i211 = i13;
                        L.a(iVar, str, str7, num6, str3, c2558y, f11, artworkShape, aVar6, z10, z11, i10, z17, (InterfaceC6988n) obj, iM, iM2, i211);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i14 |= 3072;
        num2 = num;
        if ((i11 & 24576) != 0) {
            if (c6994qI.O(str3)) {
                i25 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i25 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
            }
            i14 |= i25;
        }
        if ((i11 & 196608) == 0) {
            if (c6994qI.O(c2558y)) {
                i24 = 131072;
            } else {
                i24 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i14 |= i24;
        }
        i15 = i14 | 1572864;
        if ((i11 & 12582912) == 0) {
            if (c6994qI.O(artworkShape)) {
                i23 = 8388608;
            } else {
                i23 = 4194304;
            }
            i15 |= i23;
        }
        i16 = i15 | 100663296;
        if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 0) {
            if (c6994qI.c(z10)) {
                i22 = 536870912;
            } else {
                i22 = 268435456;
            }
            i16 |= i22;
        }
        i17 = i16;
        if (c6994qI.c(z11)) {
            i18 = 4;
        } else {
            i18 = 2;
        }
        i19 = i12 | i18 | (c6994qI.e(i10) ? 32 : 16);
        i20 = i13 & 4096;
        if (i20 != 0) {
            i21 = i20;
            if ((i12 & BR.showDescription) == 0) {
                i19 |= c6994qI.c(z12) ? 256 : 128;
            }
            if ((i17 & 306783379) != 306783378) {
                if (i26 != 0) {
                    str5 = null;
                } else {
                    str5 = str4;
                }
                if (i27 == 0) {
                }
                float f16 = M.f23814a;
                p199j7.a aVar13 = p199j7.a.SPECIFIC_RECTANGLE;
                if (i21 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                fY1 = ((O1.c) c6994qI.y(C5675o0.f67966h)).y1();
                O0.i iVarF4 = C2062f1.f(C2062f1.e(iVar, 1.0f), M.f23814a);
                C2057e.l lVar4 = C2057e.f18733c;
                O0.e.a aVar14 = O0.c.a.f14350m;
                C2103z c2103zA7 = C2099x.a(lVar4, aVar14, c6994qI, 0);
                int iHashCode16 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T16 = c6994qI.T();
                O0.i iVarC16 = O0.h.c(iVarF4, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                cVar = InterfaceC5563g.a.f66771f;
                H1.c(c2103zA7, cVar, c6994qI);
                eVar = InterfaceC5563g.a.f66770e;
                H1.c(j0T16, eVar, c6994qI);
                Integer numValueOf4 = Integer.valueOf(iHashCode16);
                bVar = InterfaceC5563g.a.f66772g;
                H1.a(c6994qI, numValueOf4, bVar);
                c0784a = InterfaceC5563g.a.f66773h;
                H1.b(c6994qI, c0784a);
                dVar = InterfaceC5563g.a.f66769d;
                H1.c(iVarC16, dVar, c6994qI);
                c6994qI.P(1045624851);
                aVar3 = O0.i.a.f14365a;
                if (z10) {
                    C1.a(C2062f1.f(O0.j(aVar3, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b + M.f23815b + M.f23817d, 0.0f, 0.0f, 0.0f, 14), E1.M.f(c6994qI, R.dimen.line_divider_stroke)), 0.0f, C1872a.c(c6994qI), c6994qI, 0, 2);
                    c6994q = c6994qI;
                } else {
                    c6994q = c6994qI;
                }
                c6994q.Y(false);
                E1.M.c(C2062f1.f(aVar3, 8), c6994q);
                O0.e.b bVar6 = O0.c.a.f14349k;
                C2057e.k kVar4 = C2057e.f18731a;
                C2047a1 c2047a1A7 = Y0.a(kVar4, bVar6, c6994q, 48);
                int iHashCode17 = Long.hashCode(c6994q.f86140T);
                p506z0.J0 j0T17 = c6994q.T();
                O0.i iVarC17 = O0.h.c(aVar3, c6994q);
                c6994q.G();
                if (c6994q.f86139S) {
                    c6994q.H(aVar2);
                } else {
                    c6994q.r();
                }
                H1.c(c2047a1A7, cVar, c6994q);
                H1.c(j0T17, eVar, c6994q);
                C1366x.f(iHashCode17, c6994q, bVar, c6994q, c0784a);
                H1.c(iVarC17, dVar, c6994q);
                C6994q c6994q116 = c6994q;
                C2330z3.c(C2062f1.s(aVar3, ((p036bc.l) c6994q.y(Rb.n.f17008c)).f35817b), null, C2330z3.d(false, z11), 0L, 0L, c6994q116, 0, 26);
                int i211 = i17 >> 9;
                num3 = num7;
                c6994q2 = c6994q116;
                G1.a(C2062f1.n(aVar3, M.f23815b), str3, null, 1.0f, artworkShape, false, aVar13.a(), c2558y, null, null, i10, null, c6994q2, (i211 & 57344) | (i211 & 112) | 6 | (i211 & 7168) | ((i17 << 6) & 29360128), (i19 >> 3) & 14, 2852);
                C2103z c2103zA8 = C2099x.a(lVar4, aVar14, c6994q2, 0);
                int iHashCode18 = Long.hashCode(c6994q2.f86140T);
                p506z0.J0 j0T18 = c6994q2.T();
                O0.i iVarC18 = O0.h.c(aVar3, c6994q2);
                c6994q2.G();
                if (c6994q2.f86139S) {
                    aVar4 = aVar2;
                    c6994q2.H(aVar4);
                } else {
                    aVar4 = aVar2;
                    c6994q2.r();
                }
                H1.c(c2103zA8, cVar, c6994q2);
                H1.c(j0T18, eVar, c6994q2);
                C1366x.f(iHashCode18, c6994q2, bVar, c6994q2, c0784a);
                H1.c(iVarC18, dVar, c6994q2);
                C2047a1 c2047a1A8 = Y0.a(kVar4, O0.c.a.f14348j, c6994q2, 0);
                int iHashCode19 = Long.hashCode(c6994q2.f86140T);
                p506z0.J0 j0T19 = c6994q2.T();
                O0.i iVarC19 = O0.h.c(aVar3, c6994q2);
                c6994q2.G();
                if (c6994q2.f86139S) {
                    c6994q2.H(aVar4);
                } else {
                    c6994q2.r();
                }
                H1.c(c2047a1A8, cVar, c6994q2);
                H1.c(j0T19, eVar, c6994q2);
                C1366x.f(iHashCode19, c6994q2, bVar, c6994q2, c0784a);
                H1.c(iVarC19, dVar, c6994q2);
                if (num3 != null) {
                    c6994q2.P(-1556170803);
                    num4 = num3;
                    String str11 = NumberFormat.getInstance(Locale.getDefault()).format(num4);
                    O0.i iVarD4 = C2062f1.s(aVar3, M.f23816c).d1(new D1(C5435b.f64951a));
                    kotlin.jvm.internal.l.d(str11);
                    S5.b(str11, iVarD4, C1872a.f(c6994q2), 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 1, 0, null, ((p036bc.g) c6994q2.y(Rb.n.f17010e)).f35710n.d(c6994q2), c6994q2, 0, 24576, 113656);
                    C6994q c6994q117 = c6994q2;
                    z14 = false;
                    c6994q117.Y(false);
                    c6994q3 = c6994q117;
                } else {
                    num4 = num3;
                    z14 = false;
                    c6994q2.P(-1555459539);
                    E1.M.c(C2062f1.s(aVar3, M.f23817d), c6994q2);
                    c6994q2.Y(false);
                    c6994q3 = c6994q2;
                }
                c6994q3.P(-881455154);
                if (str != null) {
                    D1 d13 = new D1(C5435b.f64951a);
                    if (1.0f <= 0.0d) {
                        T.a.a("invalid weight; must be greater than zero");
                    }
                    C6994q c6994q118 = c6994q3;
                    aVar5 = aVar4;
                    z15 = z14;
                    cVar2 = cVar;
                    c0784a2 = c0784a;
                    num5 = num4;
                    bVar2 = bVar;
                    S5.b(str, d13.d1(new C2100x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true)), C1872a.f(c6994q3), 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, ((p036bc.g) c6994q3.y(Rb.n.f17010e)).f35713q.d(c6994q3), c6994q118, (i17 >> 3) & 14, 24576, 114680);
                    c6994q4 = c6994q118;
                } else {
                    bVar2 = bVar;
                    z15 = z14;
                    aVar5 = aVar4;
                    cVar2 = cVar;
                    c0784a2 = c0784a;
                    num5 = num4;
                    c6994q4 = c6994q3;
                }
                c6994q4.Y(z15);
                c6994q4.P(-881439236);
                if (z13) {
                    InterfaceC5434a0 interfaceC5434a0D4 = C2076l.d(O0.c.a.f14339a, z15);
                    int iHashCode110 = Long.hashCode(c6994q4.f86140T);
                    p506z0.J0 j0T110 = c6994q4.T();
                    O0.i iVarC110 = O0.h.c(aVar3, c6994q4);
                    c6994q4.G();
                    if (c6994q4.f86139S) {
                        c6994q4.H(aVar5);
                    } else {
                        c6994q4.r();
                    }
                    H1.c(interfaceC5434a0D4, cVar2, c6994q4);
                    H1.c(j0T110, eVar, c6994q4);
                    C1366x.f(iHashCode110, c6994q4, bVar2, c6994q4, c0784a2);
                    H1.c(iVarC110, dVar, c6994q4);
                    C2086q c2086q4 = C2086q.f18836a;
                    p025b1.d dVarB4 = p411u1.f.b(R.drawable.ic_chevron_bold_asset, c6994q4, 54);
                    r10 = 1;
                    C6994q c6994q119 = c6994q4;
                    R1.c(dVarB4, null, S.D0.c(c2086q4.a(C2062f1.n(aVar3, dVarB4.f34823c * fY1), O0.c.a.f14344f), 0.0f, C2157a4.f20041c, 1), C1872a.g(0L, c6994q4, 1), c6994q119, 48, 0);
                    C6994q c6994q1110 = c6994q119;
                    c6994q1110.Y(true);
                    c6994q5 = c6994q1110;
                } else {
                    r10 = 1;
                    c6994q5 = c6994q4;
                }
                c6994q5.Y(z15);
                c6994q5.Y(r10);
                c6994q5.P(1020396986);
                if (str5 != null) {
                    if (num5 != null) {
                        f12 = M.f23816c;
                    } else {
                        f12 = M.f23817d;
                    }
                    C6994q c6994q1111 = c6994q5;
                    str6 = str5;
                    S5.b(str6, O0.j(aVar3, f12, 0.0f, 0.0f, 0.0f, 14), C1872a.g(0L, c6994q5, r10), 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((p036bc.g) c6994q5.y(Rb.n.f17010e)).f35716t.d(c6994q5), c6994q1111, (i17 >> 6) & 14, 24576, 114680);
                    c6994q6 = c6994q1111;
                } else {
                    str6 = str5;
                    c6994q6 = c6994q5;
                }
                c6994q6.Y(z15);
                c6994q6.Y(r10);
                c6994q6.Y(r10);
                c6994q6.Y(r10);
                str7 = str6;
                aVar6 = aVar13;
                z16 = z13;
                num6 = num5;
                f11 = 1.0f;
                c6994q7 = c6994q6;
            } else {
                if (i26 != 0) {
                    str5 = null;
                } else {
                    str5 = str4;
                }
                if (i27 == 0) {
                }
                float f17 = M.f23814a;
                p199j7.a aVar15 = p199j7.a.SPECIFIC_RECTANGLE;
                if (i21 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                fY1 = ((O1.c) c6994qI.y(C5675o0.f67966h)).y1();
                O0.i iVarF5 = C2062f1.f(C2062f1.e(iVar, 1.0f), M.f23814a);
                C2057e.l lVar5 = C2057e.f18733c;
                O0.e.a aVar16 = O0.c.a.f14350m;
                C2103z c2103zA9 = C2099x.a(lVar5, aVar16, c6994qI, 0);
                int iHashCode111 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T111 = c6994qI.T();
                O0.i iVarC111 = O0.h.c(iVarF5, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                cVar = InterfaceC5563g.a.f66771f;
                H1.c(c2103zA9, cVar, c6994qI);
                eVar = InterfaceC5563g.a.f66770e;
                H1.c(j0T111, eVar, c6994qI);
                Integer numValueOf5 = Integer.valueOf(iHashCode111);
                bVar = InterfaceC5563g.a.f66772g;
                H1.a(c6994qI, numValueOf5, bVar);
                c0784a = InterfaceC5563g.a.f66773h;
                H1.b(c6994qI, c0784a);
                dVar = InterfaceC5563g.a.f66769d;
                H1.c(iVarC111, dVar, c6994qI);
                c6994qI.P(1045624851);
                aVar3 = O0.i.a.f14365a;
                if (z10) {
                    C1.a(C2062f1.f(O0.j(aVar3, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b + M.f23815b + M.f23817d, 0.0f, 0.0f, 0.0f, 14), E1.M.f(c6994qI, R.dimen.line_divider_stroke)), 0.0f, C1872a.c(c6994qI), c6994qI, 0, 2);
                    c6994q = c6994qI;
                } else {
                    c6994q = c6994qI;
                }
                c6994q.Y(false);
                E1.M.c(C2062f1.f(aVar3, 8), c6994q);
                O0.e.b bVar7 = O0.c.a.f14349k;
                C2057e.k kVar5 = C2057e.f18731a;
                C2047a1 c2047a1A9 = Y0.a(kVar5, bVar7, c6994q, 48);
                int iHashCode112 = Long.hashCode(c6994q.f86140T);
                p506z0.J0 j0T112 = c6994q.T();
                O0.i iVarC112 = O0.h.c(aVar3, c6994q);
                c6994q.G();
                if (c6994q.f86139S) {
                    c6994q.H(aVar2);
                } else {
                    c6994q.r();
                }
                H1.c(c2047a1A9, cVar, c6994q);
                H1.c(j0T112, eVar, c6994q);
                C1366x.f(iHashCode112, c6994q, bVar, c6994q, c0784a);
                H1.c(iVarC112, dVar, c6994q);
                C6994q c6994q1112 = c6994q;
                C2330z3.c(C2062f1.s(aVar3, ((p036bc.l) c6994q.y(Rb.n.f17008c)).f35817b), null, C2330z3.d(false, z11), 0L, 0L, c6994q1112, 0, 26);
                int i212 = i17 >> 9;
                num3 = num7;
                c6994q2 = c6994q1112;
                G1.a(C2062f1.n(aVar3, M.f23815b), str3, null, 1.0f, artworkShape, false, aVar15.a(), c2558y, null, null, i10, null, c6994q2, (i212 & 57344) | (i212 & 112) | 6 | (i212 & 7168) | ((i17 << 6) & 29360128), (i19 >> 3) & 14, 2852);
                C2103z c2103zA10 = C2099x.a(lVar5, aVar16, c6994q2, 0);
                int iHashCode113 = Long.hashCode(c6994q2.f86140T);
                p506z0.J0 j0T113 = c6994q2.T();
                O0.i iVarC113 = O0.h.c(aVar3, c6994q2);
                c6994q2.G();
                if (c6994q2.f86139S) {
                    aVar4 = aVar2;
                    c6994q2.H(aVar4);
                } else {
                    aVar4 = aVar2;
                    c6994q2.r();
                }
                H1.c(c2103zA10, cVar, c6994q2);
                H1.c(j0T113, eVar, c6994q2);
                C1366x.f(iHashCode113, c6994q2, bVar, c6994q2, c0784a);
                H1.c(iVarC113, dVar, c6994q2);
                C2047a1 c2047a1A10 = Y0.a(kVar5, O0.c.a.f14348j, c6994q2, 0);
                int iHashCode114 = Long.hashCode(c6994q2.f86140T);
                p506z0.J0 j0T114 = c6994q2.T();
                O0.i iVarC114 = O0.h.c(aVar3, c6994q2);
                c6994q2.G();
                if (c6994q2.f86139S) {
                    c6994q2.H(aVar4);
                } else {
                    c6994q2.r();
                }
                H1.c(c2047a1A10, cVar, c6994q2);
                H1.c(j0T114, eVar, c6994q2);
                C1366x.f(iHashCode114, c6994q2, bVar, c6994q2, c0784a);
                H1.c(iVarC114, dVar, c6994q2);
                if (num3 != null) {
                    c6994q2.P(-1556170803);
                    num4 = num3;
                    String str12 = NumberFormat.getInstance(Locale.getDefault()).format(num4);
                    O0.i iVarD5 = C2062f1.s(aVar3, M.f23816c).d1(new D1(C5435b.f64951a));
                    kotlin.jvm.internal.l.d(str12);
                    S5.b(str12, iVarD5, C1872a.f(c6994q2), 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 1, 0, null, ((p036bc.g) c6994q2.y(Rb.n.f17010e)).f35710n.d(c6994q2), c6994q2, 0, 24576, 113656);
                    C6994q c6994q1113 = c6994q2;
                    z14 = false;
                    c6994q1113.Y(false);
                    c6994q3 = c6994q1113;
                } else {
                    num4 = num3;
                    z14 = false;
                    c6994q2.P(-1555459539);
                    E1.M.c(C2062f1.s(aVar3, M.f23817d), c6994q2);
                    c6994q2.Y(false);
                    c6994q3 = c6994q2;
                }
                c6994q3.P(-881455154);
                if (str != null) {
                    D1 d14 = new D1(C5435b.f64951a);
                    if (1.0f <= 0.0d) {
                        T.a.a("invalid weight; must be greater than zero");
                    }
                    C6994q c6994q1114 = c6994q3;
                    aVar5 = aVar4;
                    z15 = z14;
                    cVar2 = cVar;
                    c0784a2 = c0784a;
                    num5 = num4;
                    bVar2 = bVar;
                    S5.b(str, d14.d1(new C2100x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true)), C1872a.f(c6994q3), 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, ((p036bc.g) c6994q3.y(Rb.n.f17010e)).f35713q.d(c6994q3), c6994q1114, (i17 >> 3) & 14, 24576, 114680);
                    c6994q4 = c6994q1114;
                } else {
                    bVar2 = bVar;
                    z15 = z14;
                    aVar5 = aVar4;
                    cVar2 = cVar;
                    c0784a2 = c0784a;
                    num5 = num4;
                    c6994q4 = c6994q3;
                }
                c6994q4.Y(z15);
                c6994q4.P(-881439236);
                if (z13) {
                    InterfaceC5434a0 interfaceC5434a0D5 = C2076l.d(O0.c.a.f14339a, z15);
                    int iHashCode115 = Long.hashCode(c6994q4.f86140T);
                    p506z0.J0 j0T115 = c6994q4.T();
                    O0.i iVarC115 = O0.h.c(aVar3, c6994q4);
                    c6994q4.G();
                    if (c6994q4.f86139S) {
                        c6994q4.H(aVar5);
                    } else {
                        c6994q4.r();
                    }
                    H1.c(interfaceC5434a0D5, cVar2, c6994q4);
                    H1.c(j0T115, eVar, c6994q4);
                    C1366x.f(iHashCode115, c6994q4, bVar2, c6994q4, c0784a2);
                    H1.c(iVarC115, dVar, c6994q4);
                    C2086q c2086q5 = C2086q.f18836a;
                    p025b1.d dVarB5 = p411u1.f.b(R.drawable.ic_chevron_bold_asset, c6994q4, 54);
                    r10 = 1;
                    C6994q c6994q1115 = c6994q4;
                    R1.c(dVarB5, null, S.D0.c(c2086q5.a(C2062f1.n(aVar3, dVarB5.f34823c * fY1), O0.c.a.f14344f), 0.0f, C2157a4.f20041c, 1), C1872a.g(0L, c6994q4, 1), c6994q1115, 48, 0);
                    C6994q c6994q1116 = c6994q1115;
                    c6994q1116.Y(true);
                    c6994q5 = c6994q1116;
                } else {
                    r10 = 1;
                    c6994q5 = c6994q4;
                }
                c6994q5.Y(z15);
                c6994q5.Y(r10);
                c6994q5.P(1020396986);
                if (str5 != null) {
                    if (num5 != null) {
                        f12 = M.f23816c;
                    } else {
                        f12 = M.f23817d;
                    }
                    C6994q c6994q1117 = c6994q5;
                    str6 = str5;
                    S5.b(str6, O0.j(aVar3, f12, 0.0f, 0.0f, 0.0f, 14), C1872a.g(0L, c6994q5, r10), 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((p036bc.g) c6994q5.y(Rb.n.f17010e)).f35716t.d(c6994q5), c6994q1117, (i17 >> 6) & 14, 24576, 114680);
                    c6994q6 = c6994q1117;
                } else {
                    str6 = str5;
                    c6994q6 = c6994q5;
                }
                c6994q6.Y(z15);
                c6994q6.Y(r10);
                c6994q6.Y(r10);
                c6994q6.Y(r10);
                str7 = str6;
                aVar6 = aVar15;
                z16 = z13;
                num6 = num5;
                f11 = 1.0f;
                c6994q7 = c6994q6;
            }
            s0A0 = c6994q7.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Vb.K
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                        int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                        boolean z17 = z16;
                        int i213 = i13;
                        L.a(iVar, str, str7, num6, str3, c2558y, f11, artworkShape, aVar6, z10, z11, i10, z17, (InterfaceC6988n) obj, iM, iM2, i213);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i19 |= BR.showDescription;
        i21 = i20;
        if ((i17 & 306783379) != 306783378) {
            if (i26 != 0) {
                str5 = null;
            } else {
                str5 = str4;
            }
            if (i27 == 0) {
            }
            float f18 = M.f23814a;
            p199j7.a aVar17 = p199j7.a.SPECIFIC_RECTANGLE;
            if (i21 != 0) {
                z13 = false;
            } else {
                z13 = z12;
            }
            fY1 = ((O1.c) c6994qI.y(C5675o0.f67966h)).y1();
            O0.i iVarF6 = C2062f1.f(C2062f1.e(iVar, 1.0f), M.f23814a);
            C2057e.l lVar6 = C2057e.f18733c;
            O0.e.a aVar18 = O0.c.a.f14350m;
            C2103z c2103zA11 = C2099x.a(lVar6, aVar18, c6994qI, 0);
            int iHashCode116 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T116 = c6994qI.T();
            O0.i iVarC116 = O0.h.c(iVarF6, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA11, cVar, c6994qI);
            eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T116, eVar, c6994qI);
            Integer numValueOf6 = Integer.valueOf(iHashCode116);
            bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf6, bVar);
            c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC116, dVar, c6994qI);
            c6994qI.P(1045624851);
            aVar3 = O0.i.a.f14365a;
            if (z10) {
                C1.a(C2062f1.f(O0.j(aVar3, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b + M.f23815b + M.f23817d, 0.0f, 0.0f, 0.0f, 14), E1.M.f(c6994qI, R.dimen.line_divider_stroke)), 0.0f, C1872a.c(c6994qI), c6994qI, 0, 2);
                c6994q = c6994qI;
            } else {
                c6994q = c6994qI;
            }
            c6994q.Y(false);
            E1.M.c(C2062f1.f(aVar3, 8), c6994q);
            O0.e.b bVar8 = O0.c.a.f14349k;
            C2057e.k kVar6 = C2057e.f18731a;
            C2047a1 c2047a1A11 = Y0.a(kVar6, bVar8, c6994q, 48);
            int iHashCode117 = Long.hashCode(c6994q.f86140T);
            p506z0.J0 j0T117 = c6994q.T();
            O0.i iVarC117 = O0.h.c(aVar3, c6994q);
            c6994q.G();
            if (c6994q.f86139S) {
                c6994q.H(aVar2);
            } else {
                c6994q.r();
            }
            H1.c(c2047a1A11, cVar, c6994q);
            H1.c(j0T117, eVar, c6994q);
            C1366x.f(iHashCode117, c6994q, bVar, c6994q, c0784a);
            H1.c(iVarC117, dVar, c6994q);
            C6994q c6994q1118 = c6994q;
            C2330z3.c(C2062f1.s(aVar3, ((p036bc.l) c6994q.y(Rb.n.f17008c)).f35817b), null, C2330z3.d(false, z11), 0L, 0L, c6994q1118, 0, 26);
            int i213 = i17 >> 9;
            num3 = num7;
            c6994q2 = c6994q1118;
            G1.a(C2062f1.n(aVar3, M.f23815b), str3, null, 1.0f, artworkShape, false, aVar17.a(), c2558y, null, null, i10, null, c6994q2, (i213 & 57344) | (i213 & 112) | 6 | (i213 & 7168) | ((i17 << 6) & 29360128), (i19 >> 3) & 14, 2852);
            C2103z c2103zA12 = C2099x.a(lVar6, aVar18, c6994q2, 0);
            int iHashCode118 = Long.hashCode(c6994q2.f86140T);
            p506z0.J0 j0T118 = c6994q2.T();
            O0.i iVarC118 = O0.h.c(aVar3, c6994q2);
            c6994q2.G();
            if (c6994q2.f86139S) {
                aVar4 = aVar2;
                c6994q2.H(aVar4);
            } else {
                aVar4 = aVar2;
                c6994q2.r();
            }
            H1.c(c2103zA12, cVar, c6994q2);
            H1.c(j0T118, eVar, c6994q2);
            C1366x.f(iHashCode118, c6994q2, bVar, c6994q2, c0784a);
            H1.c(iVarC118, dVar, c6994q2);
            C2047a1 c2047a1A12 = Y0.a(kVar6, O0.c.a.f14348j, c6994q2, 0);
            int iHashCode119 = Long.hashCode(c6994q2.f86140T);
            p506z0.J0 j0T119 = c6994q2.T();
            O0.i iVarC119 = O0.h.c(aVar3, c6994q2);
            c6994q2.G();
            if (c6994q2.f86139S) {
                c6994q2.H(aVar4);
            } else {
                c6994q2.r();
            }
            H1.c(c2047a1A12, cVar, c6994q2);
            H1.c(j0T119, eVar, c6994q2);
            C1366x.f(iHashCode119, c6994q2, bVar, c6994q2, c0784a);
            H1.c(iVarC119, dVar, c6994q2);
            if (num3 != null) {
                c6994q2.P(-1556170803);
                num4 = num3;
                String str13 = NumberFormat.getInstance(Locale.getDefault()).format(num4);
                O0.i iVarD6 = C2062f1.s(aVar3, M.f23816c).d1(new D1(C5435b.f64951a));
                kotlin.jvm.internal.l.d(str13);
                S5.b(str13, iVarD6, C1872a.f(c6994q2), 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 1, 0, null, ((p036bc.g) c6994q2.y(Rb.n.f17010e)).f35710n.d(c6994q2), c6994q2, 0, 24576, 113656);
                C6994q c6994q1119 = c6994q2;
                z14 = false;
                c6994q1119.Y(false);
                c6994q3 = c6994q1119;
            } else {
                num4 = num3;
                z14 = false;
                c6994q2.P(-1555459539);
                E1.M.c(C2062f1.s(aVar3, M.f23817d), c6994q2);
                c6994q2.Y(false);
                c6994q3 = c6994q2;
            }
            c6994q3.P(-881455154);
            if (str != null) {
                D1 d15 = new D1(C5435b.f64951a);
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                C6994q c6994q11110 = c6994q3;
                aVar5 = aVar4;
                z15 = z14;
                cVar2 = cVar;
                c0784a2 = c0784a;
                num5 = num4;
                bVar2 = bVar;
                S5.b(str, d15.d1(new C2100x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true)), C1872a.f(c6994q3), 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, ((p036bc.g) c6994q3.y(Rb.n.f17010e)).f35713q.d(c6994q3), c6994q11110, (i17 >> 3) & 14, 24576, 114680);
                c6994q4 = c6994q11110;
            } else {
                bVar2 = bVar;
                z15 = z14;
                aVar5 = aVar4;
                cVar2 = cVar;
                c0784a2 = c0784a;
                num5 = num4;
                c6994q4 = c6994q3;
            }
            c6994q4.Y(z15);
            c6994q4.P(-881439236);
            if (z13) {
                InterfaceC5434a0 interfaceC5434a0D6 = C2076l.d(O0.c.a.f14339a, z15);
                int iHashCode1110 = Long.hashCode(c6994q4.f86140T);
                p506z0.J0 j0T1110 = c6994q4.T();
                O0.i iVarC1110 = O0.h.c(aVar3, c6994q4);
                c6994q4.G();
                if (c6994q4.f86139S) {
                    c6994q4.H(aVar5);
                } else {
                    c6994q4.r();
                }
                H1.c(interfaceC5434a0D6, cVar2, c6994q4);
                H1.c(j0T1110, eVar, c6994q4);
                C1366x.f(iHashCode1110, c6994q4, bVar2, c6994q4, c0784a2);
                H1.c(iVarC1110, dVar, c6994q4);
                C2086q c2086q6 = C2086q.f18836a;
                p025b1.d dVarB6 = p411u1.f.b(R.drawable.ic_chevron_bold_asset, c6994q4, 54);
                r10 = 1;
                C6994q c6994q11111 = c6994q4;
                R1.c(dVarB6, null, S.D0.c(c2086q6.a(C2062f1.n(aVar3, dVarB6.f34823c * fY1), O0.c.a.f14344f), 0.0f, C2157a4.f20041c, 1), C1872a.g(0L, c6994q4, 1), c6994q11111, 48, 0);
                C6994q c6994q11112 = c6994q11111;
                c6994q11112.Y(true);
                c6994q5 = c6994q11112;
            } else {
                r10 = 1;
                c6994q5 = c6994q4;
            }
            c6994q5.Y(z15);
            c6994q5.Y(r10);
            c6994q5.P(1020396986);
            if (str5 != null) {
                if (num5 != null) {
                    f12 = M.f23816c;
                } else {
                    f12 = M.f23817d;
                }
                C6994q c6994q11113 = c6994q5;
                str6 = str5;
                S5.b(str6, O0.j(aVar3, f12, 0.0f, 0.0f, 0.0f, 14), C1872a.g(0L, c6994q5, r10), 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((p036bc.g) c6994q5.y(Rb.n.f17010e)).f35716t.d(c6994q5), c6994q11113, (i17 >> 6) & 14, 24576, 114680);
                c6994q6 = c6994q11113;
            } else {
                str6 = str5;
                c6994q6 = c6994q5;
            }
            c6994q6.Y(z15);
            c6994q6.Y(r10);
            c6994q6.Y(r10);
            c6994q6.Y(r10);
            str7 = str6;
            aVar6 = aVar17;
            z16 = z13;
            num6 = num5;
            f11 = 1.0f;
            c6994q7 = c6994q6;
        } else {
            if (i26 != 0) {
                str5 = null;
            } else {
                str5 = str4;
            }
            if (i27 == 0) {
            }
            float f19 = M.f23814a;
            p199j7.a aVar19 = p199j7.a.SPECIFIC_RECTANGLE;
            if (i21 != 0) {
                z13 = false;
            } else {
                z13 = z12;
            }
            fY1 = ((O1.c) c6994qI.y(C5675o0.f67966h)).y1();
            O0.i iVarF7 = C2062f1.f(C2062f1.e(iVar, 1.0f), M.f23814a);
            C2057e.l lVar7 = C2057e.f18733c;
            O0.e.a aVar110 = O0.c.a.f14350m;
            C2103z c2103zA13 = C2099x.a(lVar7, aVar110, c6994qI, 0);
            int iHashCode1111 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T1111 = c6994qI.T();
            O0.i iVarC1111 = O0.h.c(iVarF7, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA13, cVar, c6994qI);
            eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T1111, eVar, c6994qI);
            Integer numValueOf7 = Integer.valueOf(iHashCode1111);
            bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf7, bVar);
            c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC1111, dVar, c6994qI);
            c6994qI.P(1045624851);
            aVar3 = O0.i.a.f14365a;
            if (z10) {
                C1.a(C2062f1.f(O0.j(aVar3, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b + M.f23815b + M.f23817d, 0.0f, 0.0f, 0.0f, 14), E1.M.f(c6994qI, R.dimen.line_divider_stroke)), 0.0f, C1872a.c(c6994qI), c6994qI, 0, 2);
                c6994q = c6994qI;
            } else {
                c6994q = c6994qI;
            }
            c6994q.Y(false);
            E1.M.c(C2062f1.f(aVar3, 8), c6994q);
            O0.e.b bVar9 = O0.c.a.f14349k;
            C2057e.k kVar7 = C2057e.f18731a;
            C2047a1 c2047a1A13 = Y0.a(kVar7, bVar9, c6994q, 48);
            int iHashCode1112 = Long.hashCode(c6994q.f86140T);
            p506z0.J0 j0T1112 = c6994q.T();
            O0.i iVarC1112 = O0.h.c(aVar3, c6994q);
            c6994q.G();
            if (c6994q.f86139S) {
                c6994q.H(aVar2);
            } else {
                c6994q.r();
            }
            H1.c(c2047a1A13, cVar, c6994q);
            H1.c(j0T1112, eVar, c6994q);
            C1366x.f(iHashCode1112, c6994q, bVar, c6994q, c0784a);
            H1.c(iVarC1112, dVar, c6994q);
            C6994q c6994q11114 = c6994q;
            C2330z3.c(C2062f1.s(aVar3, ((p036bc.l) c6994q.y(Rb.n.f17008c)).f35817b), null, C2330z3.d(false, z11), 0L, 0L, c6994q11114, 0, 26);
            int i214 = i17 >> 9;
            num3 = num7;
            c6994q2 = c6994q11114;
            G1.a(C2062f1.n(aVar3, M.f23815b), str3, null, 1.0f, artworkShape, false, aVar19.a(), c2558y, null, null, i10, null, c6994q2, (i214 & 57344) | (i214 & 112) | 6 | (i214 & 7168) | ((i17 << 6) & 29360128), (i19 >> 3) & 14, 2852);
            C2103z c2103zA14 = C2099x.a(lVar7, aVar110, c6994q2, 0);
            int iHashCode1113 = Long.hashCode(c6994q2.f86140T);
            p506z0.J0 j0T1113 = c6994q2.T();
            O0.i iVarC1113 = O0.h.c(aVar3, c6994q2);
            c6994q2.G();
            if (c6994q2.f86139S) {
                aVar4 = aVar2;
                c6994q2.H(aVar4);
            } else {
                aVar4 = aVar2;
                c6994q2.r();
            }
            H1.c(c2103zA14, cVar, c6994q2);
            H1.c(j0T1113, eVar, c6994q2);
            C1366x.f(iHashCode1113, c6994q2, bVar, c6994q2, c0784a);
            H1.c(iVarC1113, dVar, c6994q2);
            C2047a1 c2047a1A14 = Y0.a(kVar7, O0.c.a.f14348j, c6994q2, 0);
            int iHashCode1114 = Long.hashCode(c6994q2.f86140T);
            p506z0.J0 j0T1114 = c6994q2.T();
            O0.i iVarC1114 = O0.h.c(aVar3, c6994q2);
            c6994q2.G();
            if (c6994q2.f86139S) {
                c6994q2.H(aVar4);
            } else {
                c6994q2.r();
            }
            H1.c(c2047a1A14, cVar, c6994q2);
            H1.c(j0T1114, eVar, c6994q2);
            C1366x.f(iHashCode1114, c6994q2, bVar, c6994q2, c0784a);
            H1.c(iVarC1114, dVar, c6994q2);
            if (num3 != null) {
                c6994q2.P(-1556170803);
                num4 = num3;
                String str14 = NumberFormat.getInstance(Locale.getDefault()).format(num4);
                O0.i iVarD7 = C2062f1.s(aVar3, M.f23816c).d1(new D1(C5435b.f64951a));
                kotlin.jvm.internal.l.d(str14);
                S5.b(str14, iVarD7, C1872a.f(c6994q2), 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 1, 0, null, ((p036bc.g) c6994q2.y(Rb.n.f17010e)).f35710n.d(c6994q2), c6994q2, 0, 24576, 113656);
                C6994q c6994q11115 = c6994q2;
                z14 = false;
                c6994q11115.Y(false);
                c6994q3 = c6994q11115;
            } else {
                num4 = num3;
                z14 = false;
                c6994q2.P(-1555459539);
                E1.M.c(C2062f1.s(aVar3, M.f23817d), c6994q2);
                c6994q2.Y(false);
                c6994q3 = c6994q2;
            }
            c6994q3.P(-881455154);
            if (str != null) {
                D1 d16 = new D1(C5435b.f64951a);
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                C6994q c6994q11116 = c6994q3;
                aVar5 = aVar4;
                z15 = z14;
                cVar2 = cVar;
                c0784a2 = c0784a;
                num5 = num4;
                bVar2 = bVar;
                S5.b(str, d16.d1(new C2100x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true)), C1872a.f(c6994q3), 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, ((p036bc.g) c6994q3.y(Rb.n.f17010e)).f35713q.d(c6994q3), c6994q11116, (i17 >> 3) & 14, 24576, 114680);
                c6994q4 = c6994q11116;
            } else {
                bVar2 = bVar;
                z15 = z14;
                aVar5 = aVar4;
                cVar2 = cVar;
                c0784a2 = c0784a;
                num5 = num4;
                c6994q4 = c6994q3;
            }
            c6994q4.Y(z15);
            c6994q4.P(-881439236);
            if (z13) {
                InterfaceC5434a0 interfaceC5434a0D7 = C2076l.d(O0.c.a.f14339a, z15);
                int iHashCode1115 = Long.hashCode(c6994q4.f86140T);
                p506z0.J0 j0T1115 = c6994q4.T();
                O0.i iVarC1115 = O0.h.c(aVar3, c6994q4);
                c6994q4.G();
                if (c6994q4.f86139S) {
                    c6994q4.H(aVar5);
                } else {
                    c6994q4.r();
                }
                H1.c(interfaceC5434a0D7, cVar2, c6994q4);
                H1.c(j0T1115, eVar, c6994q4);
                C1366x.f(iHashCode1115, c6994q4, bVar2, c6994q4, c0784a2);
                H1.c(iVarC1115, dVar, c6994q4);
                C2086q c2086q7 = C2086q.f18836a;
                p025b1.d dVarB7 = p411u1.f.b(R.drawable.ic_chevron_bold_asset, c6994q4, 54);
                r10 = 1;
                C6994q c6994q11117 = c6994q4;
                R1.c(dVarB7, null, S.D0.c(c2086q7.a(C2062f1.n(aVar3, dVarB7.f34823c * fY1), O0.c.a.f14344f), 0.0f, C2157a4.f20041c, 1), C1872a.g(0L, c6994q4, 1), c6994q11117, 48, 0);
                C6994q c6994q11118 = c6994q11117;
                c6994q11118.Y(true);
                c6994q5 = c6994q11118;
            } else {
                r10 = 1;
                c6994q5 = c6994q4;
            }
            c6994q5.Y(z15);
            c6994q5.Y(r10);
            c6994q5.P(1020396986);
            if (str5 != null) {
                if (num5 != null) {
                    f12 = M.f23816c;
                } else {
                    f12 = M.f23817d;
                }
                C6994q c6994q11119 = c6994q5;
                str6 = str5;
                S5.b(str6, O0.j(aVar3, f12, 0.0f, 0.0f, 0.0f, 14), C1872a.g(0L, c6994q5, r10), 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((p036bc.g) c6994q5.y(Rb.n.f17010e)).f35716t.d(c6994q5), c6994q11119, (i17 >> 6) & 14, 24576, 114680);
                c6994q6 = c6994q11119;
            } else {
                str6 = str5;
                c6994q6 = c6994q5;
            }
            c6994q6.Y(z15);
            c6994q6.Y(r10);
            c6994q6.Y(r10);
            c6994q6.Y(r10);
            str7 = str6;
            aVar6 = aVar19;
            z16 = z13;
            num6 = num5;
            f11 = 1.0f;
            c6994q7 = c6994q6;
        }
        s0A0 = c6994q7.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Vb.K
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                    boolean z17 = z16;
                    int i215 = i13;
                    L.a(iVar, str, str7, num6, str3, c2558y, f11, artworkShape, aVar6, z10, z11, i10, z17, (InterfaceC6988n) obj, iM, iM2, i215);
                    return Unit.f62964a;
                }
            };
        }
    }
}
