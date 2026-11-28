package Vb;

import I.d1;
import J3.C1344j;
import J3.C1366x;
import Rb.C1872a;
import S.C2047a1;
import S.C2053c1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.C2099x;
import S.C2103z;
import S.O0;
import S.Y0;
import S.o1;
import Sb.C2193f5;
import Sb.C2200g5;
import Sb.C2214i5;
import Sb.C2330z3;
import Sb.G1;
import Sb.W4;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.C3882a;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p446w0.C1;
import p446w0.R1;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class J0 {
    /* JADX WARN: Code duplicated, block: B:100:0x013f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0147  */
    /* JADX WARN: Code duplicated, block: B:106:0x014f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0154  */
    /* JADX WARN: Code duplicated, block: B:111:0x015a  */
    /* JADX WARN: Code duplicated, block: B:113:0x0160  */
    /* JADX WARN: Code duplicated, block: B:117:0x0168  */
    /* JADX WARN: Code duplicated, block: B:118:0x016d  */
    /* JADX WARN: Code duplicated, block: B:120:0x0173  */
    /* JADX WARN: Code duplicated, block: B:122:0x0179  */
    /* JADX WARN: Code duplicated, block: B:123:0x017c  */
    /* JADX WARN: Code duplicated, block: B:134:0x01af  */
    /* JADX WARN: Code duplicated, block: B:136:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:137:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:139:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:140:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:142:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:146:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:149:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:150:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:153:0x0228  */
    /* JADX WARN: Code duplicated, block: B:156:0x0291  */
    /* JADX WARN: Code duplicated, block: B:157:0x0295  */
    /* JADX WARN: Code duplicated, block: B:160:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:161:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:164:0x035b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:165:0x035d  */
    /* JADX WARN: Code duplicated, block: B:167:0x0365  */
    /* JADX WARN: Code duplicated, block: B:170:0x036b  */
    /* JADX WARN: Code duplicated, block: B:174:0x0385  */
    /* JADX WARN: Code duplicated, block: B:176:0x0395  */
    /* JADX WARN: Code duplicated, block: B:179:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:181:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:184:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:186:0x03da  */
    /* JADX WARN: Code duplicated, block: B:189:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:190:0x0402  */
    /* JADX WARN: Code duplicated, block: B:193:0x041c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:194:0x041e  */
    /* JADX WARN: Code duplicated, block: B:196:0x0423  */
    /* JADX WARN: Code duplicated, block: B:199:0x047c  */
    /* JADX WARN: Code duplicated, block: B:202:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:203:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:206:0x04be  */
    /* JADX WARN: Code duplicated, block: B:207:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:210:0x0505  */
    /* JADX WARN: Code duplicated, block: B:211:0x056f  */
    /* JADX WARN: Code duplicated, block: B:214:0x0597 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:215:0x0599  */
    /* JADX WARN: Code duplicated, block: B:219:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:221:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:224:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:225:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:228:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:229:0x0640  */
    /* JADX WARN: Code duplicated, block: B:232:0x064d  */
    /* JADX WARN: Code duplicated, block: B:233:0x06db  */
    /* JADX WARN: Code duplicated, block: B:237:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:239:0x0713  */
    /* JADX WARN: Code duplicated, block: B:243:0x0724  */
    /* JADX WARN: Code duplicated, block: B:245:0x0741  */
    /* JADX WARN: Code duplicated, block: B:248:0x0757  */
    /* JADX WARN: Code duplicated, block: B:250:0x0765  */
    /* JADX WARN: Code duplicated, block: B:253:0x077e  */
    /* JADX WARN: Code duplicated, block: B:254:0x0780  */
    /* JADX WARN: Code duplicated, block: B:257:0x0787 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:258:0x0789  */
    /* JADX WARN: Code duplicated, block: B:261:0x07b6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:262:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:264:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:268:0x0804  */
    /* JADX WARN: Code duplicated, block: B:270:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:60:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:64:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:78:0x0109  */
    /* JADX WARN: Code duplicated, block: B:81:0x0110  */
    /* JADX WARN: Code duplicated, block: B:85:0x0118  */
    /* JADX WARN: Code duplicated, block: B:87:0x011e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0126  */
    /* JADX WARN: Code duplicated, block: B:93:0x012e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0133  */
    /* JADX WARN: Code duplicated, block: B:98:0x0139  */
    /* JADX WARN: Instruction removed from duplicated block: B:134:0x01af, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v9, types: [z0.n, z0.q] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r23v17, types: [z0.q] */
    /* JADX WARN: Type inference failed for: r23v18 */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Type inference failed for: r5v22, types: [z0.n] */
    /* JADX WARN: Type inference failed for: r5v25, types: [z0.n] */
    /* JADX WARN: Type inference failed for: r8v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v9 */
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
    public static final void a(final O0.i iVar, String str, final String str2, final String str3, final String str4, String str5, Integer num, final String str6, final C2558y c2558y, float f10, p199j7.a aVar, final boolean z10, final boolean z11, final boolean z12, final boolean z13, final int i10, p308oi.a aVar2, W4 w10, InterfaceC6988n interfaceC6988n, final int i11, final int i12, final int i13) {
        int i14;
        String str7;
        int i15;
        Integer num2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        String str8;
        String str9;
        W4 w11;
        o1.E.a aVar3;
        InterfaceC5563g.a.c cVar;
        InterfaceC5563g.a.e eVar;
        Integer num3;
        InterfaceC5563g.a.b bVar;
        InterfaceC5563g.a.C0784a c0784a;
        String str10;
        InterfaceC5563g.a.d dVar;
        O0.i.a aVar4;
        C2057e.k kVar;
        C2053c1 c2053c1;
        C2086q c2086q;
        int i22;
        C3882a c3882a;
        boolean zO;
        Object objA;
        Object obj;
        boolean z14;
        boolean zBooleanValue;
        boolean z15;
        O0.i iVarD;
        String str11;
        O0.i.a aVar5;
        O0.e.b bVar2;
        Integer num4;
        boolean z16;
        InterfaceC5563g.a.e eVar2;
        Object obj2;
        C2057e.k kVar2;
        O0.i.a aVar6;
        O0.e.b bVar3;
        o1.E.a aVar7;
        InterfaceC5563g.a.b bVar4;
        InterfaceC5563g.a.d dVar2;
        C6994q c6994q;
        O0.i.a aVar8;
        float f11;
        O0.i.a aVar9;
        C6994q c6994q2;
        boolean z17;
        C6994q c6994q3;
        ?? r10;
        ?? r11;
        O0.i.a aVar10;
        String strS;
        p308oi.a aVar11;
        O0.i iVarB;
        final W4 w12;
        ?? r23;
        final String str12;
        final p199j7.a aVar12;
        final float f12;
        final Integer num5;
        Object objA2;
        Object obj3;
        ?? r12;
        Object objA3;
        boolean zO2;
        Object objA4;
        C2200g5 c2200g5;
        ?? r13;
        float f13;
        Object objA5;
        Object objD;
        final String str13;
        S0 s0A0;
        int i23;
        int i24;
        C6994q c6994qI = interfaceC6988n.i(-2112132382);
        if ((i11 & 6) == 0) {
            i14 = (c6994qI.O(iVar) ? 4 : 2) | i11;
        } else {
            i14 = i11;
        }
        int i25 = i13 & 2;
        if (i25 != 0) {
            i14 |= 48;
        } else if ((i11 & 48) == 0) {
            i14 |= c6994qI.O(str) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i14 |= c6994qI.O(str2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i14 |= c6994qI.O(str3) ? 2048 : 1024;
        }
        int i26 = i11 & 24576;
        int i27 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        if (i26 == 0) {
            i14 |= c6994qI.O(str4) ? 16384 : 8192;
        }
        int i28 = i13 & 32;
        int i29 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        if (i28 == 0) {
            if ((i11 & 196608) == 0) {
                str7 = str5;
                i14 |= c6994qI.O(str7) ? 131072 : 65536;
            }
            i15 = i13 & 64;
            if (i15 != 0) {
                i14 |= 1572864;
                num2 = num;
            } else {
                num2 = num;
                if ((i11 & 1572864) == 0) {
                    if (c6994qI.O(num2)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i14 |= i16;
                }
            }
            if ((i11 & 12582912) == 0) {
                if (c6994qI.O(str6)) {
                    i24 = 8388608;
                } else {
                    i24 = 4194304;
                }
                i14 |= i24;
            }
            if ((i11 & 100663296) == 0) {
                if (c6994qI.O(c2558y)) {
                    i23 = 67108864;
                } else {
                    i23 = 33554432;
                }
                i14 |= i23;
            }
            i17 = i14 | com.google.android.exoplayer2.C.ENCODING_PCM_32BIT;
            i18 = i12 | 6;
            if ((i12 & 48) == 0) {
                i18 |= c6994qI.c(z10) ? 32 : 16;
            }
            if ((i12 & BR.showDescription) == 0) {
                i18 |= c6994qI.c(z11) ? 256 : 128;
            }
            if ((i12 & 3072) != 0) {
                i18 |= c6994qI.c(z12) ? 2048 : 1024;
            }
            if ((i12 & 24576) == 0) {
                if (c6994qI.c(z13)) {
                    i27 = 16384;
                }
                i18 |= i27;
            }
            if ((i12 & 196608) != 0) {
                if (c6994qI.e(i10)) {
                    i29 = 131072;
                }
                i18 |= i29;
            }
            if ((i12 & 1572864) == 0) {
                i18 |= c6994qI.C(aVar2) ? 1048576 : 524288;
            }
            i19 = i13 & 131072;
            if (i19 != 0) {
                i18 |= 12582912;
            } else if ((i12 & 12582912) == 0) {
                if (c6994qI.O(w10)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i18 |= i20;
            }
            i21 = i18 | 100663296;
            if ((i17 & 306783379) != 306783378 && (i21 & 38347923) == 38347922 && c6994qI.j()) {
                c6994qI.I();
                str12 = str;
                w12 = w10;
                aVar11 = aVar2;
                num5 = num2;
                r23 = c6994qI;
                f12 = f10;
                aVar12 = aVar;
            } else {
                if (i25 != 0) {
                    str8 = null;
                } else {
                    str8 = str;
                }
                if (i28 != 0) {
                    str9 = null;
                } else {
                    str9 = str7;
                }
                if (i15 != 0) {
                    num2 = null;
                }
                float f14 = K0.f23809a;
                p199j7.a aVar13 = p199j7.a.SPECIFIC_RECTANGLE;
                W4 w13 = i19 == 0 ? w10 : null;
                O0.i iVarE = C2062f1.e(iVar, 1.0f);
                C2057e.l lVar = C2057e.f18733c;
                O0.e.a aVar14 = O0.c.a.f14350m;
                w11 = w13;
                C2103z c2103zA = C2099x.a(lVar, aVar14, c6994qI, 0);
                int iHashCode = Long.hashCode(c6994qI.m());
                p506z0.J0 j0T = c6994qI.T();
                O0.i iVarC = O0.h.c(iVarE, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar3 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar3);
                } else {
                    c6994qI.r();
                }
                cVar = InterfaceC5563g.a.f66771f;
                H1.c(c2103zA, cVar, c6994qI);
                eVar = InterfaceC5563g.a.f66770e;
                H1.c(j0T, eVar, c6994qI);
                Integer numValueOf = Integer.valueOf(iHashCode);
                num3 = num2;
                bVar = InterfaceC5563g.a.f66772g;
                H1.a(c6994qI, numValueOf, bVar);
                c0784a = InterfaceC5563g.a.f66773h;
                H1.b(c6994qI, c0784a);
                str10 = str8;
                dVar = InterfaceC5563g.a.f66769d;
                H1.c(iVarC, dVar, c6994qI);
                c6994qI.P(-1866159052);
                if (z10) {
                    C1.a(O0.j(O0.i.a.f14365a, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b + K0.f23810b + K0.f23812d, 0.0f, 0.0f, 0.0f, 14), E1.M.f(c6994qI, R.dimen.line_divider_stroke), C1872a.c(c6994qI), c6994qI, 0, 0);
                }
                c6994qI.Y(false);
                aVar4 = O0.i.a.f14365a;
                O0.i iVarH = C2062f1.h(aVar4, K0.f23809a, 0.0f, 2);
                O0.e.b bVar5 = O0.c.a.f14349k;
                kVar = C2057e.f18731a;
                C2047a1 c2047a1A = Y0.a(kVar, bVar5, c6994qI, 48);
                int iHashCode2 = Long.hashCode(c6994qI.m());
                p506z0.J0 j0T2 = c6994qI.T();
                O0.i iVarC2 = O0.h.c(iVarH, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar3);
                } else {
                    c6994qI.r();
                }
                H1.c(c2047a1A, cVar, c6994qI);
                H1.c(j0T2, eVar, c6994qI);
                C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC2, dVar, c6994qI);
                c2053c1 = C2053c1.f18727a;
                C2330z3.c(C2062f1.s(aVar4, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b), null, C2330z3.d(false, z11), 0L, 0L, c6994qI, 0, 26);
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
                int iHashCode3 = Long.hashCode(c6994qI.m());
                p506z0.J0 j0T3 = c6994qI.T();
                O0.i iVarC3 = O0.h.c(aVar4, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar3);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D, cVar, c6994qI);
                H1.c(j0T3, eVar, c6994qI);
                C1366x.f(iHashCode3, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC3, dVar, c6994qI);
                c2086q = C2086q.f18836a;
                int i30 = i17 >> 18;
                i22 = i17 >> 3;
                G1.a(C2062f1.n(aVar4, K0.f23810b), str6, null, 1.0f, ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35681f, false, aVar13.a(), c2558y, null, null, i10, null, c6994qI, (i30 & 7168) | (i30 & 112) | 6 | (29360128 & i22), (i21 >> 15) & 14, 2852);
                c3882a = (C3882a) c6994qI.y(Rb.n.f17016k);
                c6994qI.P(-1018243421);
                zO = c6994qI.O(c3882a);
                objA = c6994qI.A();
                obj = InterfaceC6988n.a.f86081a;
                if (zO || objA == obj) {
                    if (kotlin.jvm.internal.l.c(str2, c3882a.f46319a) || !c3882a.f46320b) {
                        z14 = false;
                    } else {
                        z14 = true;
                    }
                    objA = Boolean.valueOf(z14);
                    c6994qI.t(objA);
                }
                zBooleanValue = ((Boolean) objA).booleanValue();
                c6994qI.Y(false);
                c6994qI.P(-1018238657);
                if (zBooleanValue) {
                    O0.i iVarB2 = c2086q.b();
                    c6994qI.P(-1018234260);
                    objA5 = c6994qI.A();
                    if (objA5 == obj) {
                        objA5 = new E1.K(5);
                        c6994qI.t(objA5);
                    }
                    p308oi.l lVar2 = (p308oi.l) objA5;
                    z15 = false;
                    objD = J3.C.d(-1018229955, c6994qI, false);
                    if (objD == obj) {
                        objD = new d1(4);
                        c6994qI.t(objD);
                    }
                    c6994qI.Y(false);
                    R1.e.b(lVar2, iVarB2, (p308oi.l) objD, c6994qI, BR.showMoreOptionsButton, 0);
                } else {
                    z15 = false;
                }
                c6994qI.Y(z15);
                c6994qI.Y(true);
                if (z13) {
                    iVarD = R6.b.d(aVar4, 0.3f);
                } else {
                    iVarD = aVar4;
                }
                O0.i iVarA = c2053c1.a(iVarD, 1.0f, true);
                C2103z c2103zA2 = C2099x.a(lVar, aVar14, c6994qI, 0);
                int iHashCode4 = Long.hashCode(c6994qI.m());
                p506z0.J0 j0T4 = c6994qI.T();
                O0.i iVarC4 = O0.h.c(iVarA, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar3);
                } else {
                    c6994qI.r();
                }
                H1.c(c2103zA2, cVar, c6994qI);
                H1.c(j0T4, eVar, c6994qI);
                C1366x.f(iHashCode4, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC4, dVar, c6994qI);
                c6994qI.P(-1018214377);
                if (str10 != null) {
                    if (num3 != null) {
                        f13 = K0.f23811c;
                    } else {
                        f13 = K0.f23812d;
                    }
                    O0.i iVarJ = O0.j(aVar4, f13, 0.0f, 0.0f, 0.0f, 14);
                    aVar5 = aVar4;
                    S5.b(str10, iVarJ, C1872a.g(0L, c6994qI, 1), 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 1, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35690C.d(c6994qI), c6994qI, i22 & 14, 24576, 113656);
                    str11 = str10;
                } else {
                    str11 = str10;
                    aVar5 = aVar4;
                }
                c6994qI.Y(false);
                bVar2 = O0.c.a.f14348j;
                C2047a1 c2047a1A2 = Y0.a(kVar, bVar2, c6994qI, 0);
                int iHashCode5 = Long.hashCode(c6994qI.m());
                p506z0.J0 j0T5 = c6994qI.T();
                O0.i iVarC5 = O0.h.c(aVar5, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar3);
                } else {
                    c6994qI.r();
                }
                H1.c(c2047a1A2, cVar, c6994qI);
                H1.c(j0T5, eVar, c6994qI);
                C1366x.f(iHashCode5, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC5, dVar, c6994qI);
                if (num3 != null) {
                    c6994qI.P(2054843156);
                    b(c2053c1.b(C2062f1.s(aVar5, K0.f23811c)), num3, C1872a.f(c6994qI), null, c6994qI, (i17 >> 15) & 112, 8);
                    num4 = num3;
                    z16 = false;
                    c6994qI.Y(false);
                } else {
                    num4 = num3;
                    z16 = false;
                    c6994qI.P(2055166982);
                    E1.M.c(C2062f1.s(aVar5, K0.f23812d), c6994qI);
                    c6994qI.Y(false);
                }
                c6994qI.P(-1042078098);
                if (str3 != null) {
                    bVar3 = bVar2;
                    aVar6 = aVar5;
                    dVar2 = dVar;
                    obj2 = obj;
                    kVar2 = kVar;
                    eVar2 = eVar;
                    aVar7 = aVar3;
                    bVar4 = bVar;
                    Xb.f.a(c2053c1.b(aVar5), str3, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35713q.d(c6994qI), 0, 0, C1872a.f(c6994qI), 0L, C1872a.d(c6994qI), false, z12, null, c6994qI, ((i17 >> 6) & 112) | ((i21 << 18) & 1879048192), 1368);
                    c6994q = c6994qI;
                } else {
                    eVar2 = eVar;
                    obj2 = obj;
                    kVar2 = kVar;
                    aVar6 = aVar5;
                    bVar3 = bVar2;
                    aVar7 = aVar3;
                    bVar4 = bVar;
                    dVar2 = dVar;
                    c6994q = c6994qI;
                }
                c6994q.Y(z16);
                c6994q.Y(true);
                c6994q.P(-1018152432);
                if (str4 == null || str9 != null) {
                    C2047a1 c2047a1A3 = Y0.a(kVar2, bVar3, c6994q, z16);
                    int iHashCode6 = Long.hashCode(c6994q.m());
                    p506z0.J0 j0T6 = c6994q.T();
                    aVar8 = aVar6;
                    O0.i iVarC6 = O0.h.c(aVar8, c6994q);
                    c6994q.G();
                    if (c6994q.f86139S) {
                        c6994q.H(aVar7);
                    } else {
                        c6994q.r();
                    }
                    H1.c(c2047a1A3, cVar, c6994q);
                    H1.c(j0T6, eVar2, c6994q);
                    C1366x.f(iHashCode6, c6994q, bVar4, c6994q, c0784a);
                    H1.c(iVarC6, dVar2, c6994q);
                    if (num4 != null) {
                        f11 = K0.f23811c;
                    } else {
                        f11 = K0.f23812d;
                    }
                    E1.M.c(C2062f1.s(aVar8, f11), c6994q);
                    c6994q.P(-1042052185);
                    if (str4 != null) {
                        C6994q c6994q4 = c6994q;
                        aVar9 = aVar8;
                        S5.b(str4, c2053c1.a(aVar8, 1.0f, z16), C1872a.g(0L, c6994q, 1), 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((p036bc.g) c6994q.y(Rb.n.f17010e)).w.d(c6994q), c6994q4, (i17 >> 12) & 14, 24960, 110584);
                        c6994q2 = c6994q4;
                    } else {
                        aVar9 = aVar8;
                        c6994q2 = c6994q;
                    }
                    c6994q2.Y(z16);
                    c6994q2.P(-1042034706);
                    if (str9 != null) {
                        long jG = C1872a.g(0L, c6994q2, 1);
                        E1 e10 = Rb.n.f17010e;
                        S5.b(" • ", null, jG, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994q2.y(e10)).w.d(c6994q2), c6994q2, 0, 0, 131066);
                        C6994q c6994q5 = c6994q2;
                        String str14 = str9;
                        S5.b(str14, iVar, C1872a.g(0L, c6994q2, 1), 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((p036bc.g) c6994q2.y(e10)).w.d(c6994q2), c6994q5, ((i17 >> 15) & 14) | ((i17 << 3) & 112), 24960, 110584);
                        str7 = str14;
                        c6994q3 = c6994q5;
                        z17 = false;
                    } else {
                        str7 = str9;
                        z17 = z16;
                        c6994q3 = c6994q2;
                    }
                    c6994q3.Y(z17);
                    r10 = 1;
                    c6994q3.Y(true);
                    r11 = c6994q3;
                } else {
                    z17 = z16;
                    str7 = str9;
                    aVar9 = aVar6;
                    r10 = 1;
                    r11 = c6994q;
                }
                r11.Y(z17);
                r11.Y(r10);
                r11.P(-1339816370);
                if (w11 != null) {
                    aVar10 = aVar9;
                    O0.i iVarN = C2062f1.n(aVar10, K0.f23813e);
                    C2214i5 c2214i5 = w11.f19923a;
                    int iP = c2214i5.f20216a.p();
                    float fA = c2214i5.f20217b.a();
                    c2200g5 = w11.f19924b;
                    if (!c2200g5.f20179a || ((Boolean) c2214i5.f20218c.getValue()).booleanValue()) {
                        r13 = r10;
                    } else {
                        r13 = z17;
                    }
                    c2200g5.getClass();
                    C2193f5.d(iVarN, iP, fA, w11.f19925c, new C2200g5(r13, c2200g5.f20180b), r11, ((i21 >> 9) & 458752) | 6, 0);
                } else {
                    aVar10 = aVar9;
                }
                r11.Y(z17);
                strS = O1.q.s(r11, R.string.ax_song_menu_options);
                r11.P(-1339791461);
                aVar11 = aVar2;
                if (aVar11 != null) {
                    r11.P(-1339788208);
                    objA2 = r11.A();
                    obj3 = obj2;
                    if (objA2 == obj3) {
                        objA2 = C1344j.c(r11);
                    }
                    Q.k kVar3 = (Q.k) objA2;
                    r11.Y(z17);
                    r11.P(-1339784813);
                    if ((i21 & 3670016) == 1048576) {
                        r12 = r10;
                    } else {
                        r12 = z17;
                    }
                    objA3 = r11.A();
                    if (r12 == 0 || objA3 == obj3) {
                        objA3 = new Ba.M(aVar11, r10);
                        r11.t(objA3);
                    }
                    r11.Y(z17);
                    O0.i iVarB3 = K.U.b(aVar10, kVar3, null, false, null, (p308oi.a) objA3, 28);
                    r11.P(-1339781365);
                    zO2 = r11.O(strS);
                    objA4 = r11.A();
                    if (zO2 || objA4 == obj3) {
                        objA4 = new o1(strS, 2);
                        r11.t(objA4);
                    }
                    r11.Y(z17);
                    iVarB = p447w1.v.b(iVarB3, z17, (p308oi.l) objA4);
                } else {
                    iVarB = aVar10;
                }
                r11.Y(z17);
                R1.c(p411u1.f.b(R.drawable.ic_actionitem_more, r11, 54), null, iVarB, C1872a.g(0L, r11, r10), r11, 48, 0);
                r11.Y(r10);
                r11.Y(r10);
                w12 = w11;
                r23 = r11;
                str12 = str11;
                aVar12 = aVar13;
                f12 = 1.0f;
                num5 = num4;
            }
            str13 = str7;
            s0A0 = r23.a0();
            if (s0A0 != null) {
                final p308oi.a aVar15 = aVar11;
                s0A0.f85921d = new p308oi.p() { // from class: Vb.H0
                    @Override // p308oi.p
                    public final Object invoke(Object obj4, Object obj5) {
                        ((Integer) obj5).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                        int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                        W4 w14 = w12;
                        int i31 = i13;
                        J0.a(iVar, str12, str2, str3, str4, str13, num5, str6, c2558y, f12, aVar12, z10, z11, z12, z13, i10, aVar15, w14, (InterfaceC6988n) obj4, iM, iM2, i31);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i14 |= 196608;
        str7 = str5;
        i15 = i13 & 64;
        if (i15 != 0) {
            i14 |= 1572864;
            num2 = num;
        } else {
            num2 = num;
            if ((i11 & 1572864) == 0) {
                if (c6994qI.O(num2)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i14 |= i16;
            }
        }
        if ((i11 & 12582912) == 0) {
            if (c6994qI.O(str6)) {
                i24 = 8388608;
            } else {
                i24 = 4194304;
            }
            i14 |= i24;
        }
        if ((i11 & 100663296) == 0) {
            if (c6994qI.O(c2558y)) {
                i23 = 67108864;
            } else {
                i23 = 33554432;
            }
            i14 |= i23;
        }
        i17 = i14 | com.google.android.exoplayer2.C.ENCODING_PCM_32BIT;
        i18 = i12 | 6;
        if ((i12 & 48) == 0) {
            i18 |= c6994qI.c(z10) ? 32 : 16;
        }
        if ((i12 & BR.showDescription) == 0) {
            i18 |= c6994qI.c(z11) ? 256 : 128;
        }
        if ((i12 & 3072) != 0) {
            i18 |= c6994qI.c(z12) ? 2048 : 1024;
        }
        if ((i12 & 24576) == 0) {
            if (c6994qI.c(z13)) {
                i27 = 16384;
            }
            i18 |= i27;
        }
        if ((i12 & 196608) != 0) {
            if (c6994qI.e(i10)) {
                i29 = 131072;
            }
            i18 |= i29;
        }
        if ((i12 & 1572864) == 0) {
            i18 |= c6994qI.C(aVar2) ? 1048576 : 524288;
        }
        i19 = i13 & 131072;
        if (i19 != 0) {
            i18 |= 12582912;
        } else if ((i12 & 12582912) == 0) {
            if (c6994qI.O(w10)) {
                i20 = 8388608;
            } else {
                i20 = 4194304;
            }
            i18 |= i20;
        }
        i21 = i18 | 100663296;
        if ((i17 & 306783379) != 306783378) {
            if (i25 != 0) {
                str8 = null;
            } else {
                str8 = str;
            }
            if (i28 != 0) {
                str9 = null;
            } else {
                str9 = str7;
            }
            if (i15 != 0) {
                num2 = null;
            }
            float f15 = K0.f23809a;
            p199j7.a aVar16 = p199j7.a.SPECIFIC_RECTANGLE;
            if (i19 == 0) {
            }
            O0.i iVarE2 = C2062f1.e(iVar, 1.0f);
            C2057e.l lVar3 = C2057e.f18733c;
            O0.e.a aVar17 = O0.c.a.f14350m;
            w11 = w13;
            C2103z c2103zA3 = C2099x.a(lVar3, aVar17, c6994qI, 0);
            int iHashCode7 = Long.hashCode(c6994qI.m());
            p506z0.J0 j0T7 = c6994qI.T();
            O0.i iVarC7 = O0.h.c(iVarE2, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA3, cVar, c6994qI);
            eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T7, eVar, c6994qI);
            Integer numValueOf2 = Integer.valueOf(iHashCode7);
            num3 = num2;
            bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf2, bVar);
            c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            str10 = str8;
            dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC7, dVar, c6994qI);
            c6994qI.P(-1866159052);
            if (z10) {
                C1.a(O0.j(O0.i.a.f14365a, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b + K0.f23810b + K0.f23812d, 0.0f, 0.0f, 0.0f, 14), E1.M.f(c6994qI, R.dimen.line_divider_stroke), C1872a.c(c6994qI), c6994qI, 0, 0);
            }
            c6994qI.Y(false);
            aVar4 = O0.i.a.f14365a;
            O0.i iVarH2 = C2062f1.h(aVar4, K0.f23809a, 0.0f, 2);
            O0.e.b bVar6 = O0.c.a.f14349k;
            kVar = C2057e.f18731a;
            C2047a1 c2047a1A4 = Y0.a(kVar, bVar6, c6994qI, 48);
            int iHashCode8 = Long.hashCode(c6994qI.m());
            p506z0.J0 j0T8 = c6994qI.T();
            O0.i iVarC8 = O0.h.c(iVarH2, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A4, cVar, c6994qI);
            H1.c(j0T8, eVar, c6994qI);
            C1366x.f(iHashCode8, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC8, dVar, c6994qI);
            c2053c1 = C2053c1.f18727a;
            C2330z3.c(C2062f1.s(aVar4, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b), null, C2330z3.d(false, z11), 0L, 0L, c6994qI, 0, 26);
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode9 = Long.hashCode(c6994qI.m());
            p506z0.J0 j0T9 = c6994qI.T();
            O0.i iVarC9 = O0.h.c(aVar4, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D2, cVar, c6994qI);
            H1.c(j0T9, eVar, c6994qI);
            C1366x.f(iHashCode9, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC9, dVar, c6994qI);
            c2086q = C2086q.f18836a;
            int i31 = i17 >> 18;
            i22 = i17 >> 3;
            G1.a(C2062f1.n(aVar4, K0.f23810b), str6, null, 1.0f, ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35681f, false, aVar16.a(), c2558y, null, null, i10, null, c6994qI, (i31 & 7168) | (i31 & 112) | 6 | (29360128 & i22), (i21 >> 15) & 14, 2852);
            c3882a = (C3882a) c6994qI.y(Rb.n.f17016k);
            c6994qI.P(-1018243421);
            zO = c6994qI.O(c3882a);
            objA = c6994qI.A();
            obj = InterfaceC6988n.a.f86081a;
            if (zO) {
                if (kotlin.jvm.internal.l.c(str2, c3882a.f46319a)) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                objA = Boolean.valueOf(z14);
                c6994qI.t(objA);
            } else {
                if (kotlin.jvm.internal.l.c(str2, c3882a.f46319a)) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                objA = Boolean.valueOf(z14);
                c6994qI.t(objA);
            }
            zBooleanValue = ((Boolean) objA).booleanValue();
            c6994qI.Y(false);
            c6994qI.P(-1018238657);
            if (zBooleanValue) {
                O0.i iVarB4 = c2086q.b();
                c6994qI.P(-1018234260);
                objA5 = c6994qI.A();
                if (objA5 == obj) {
                    objA5 = new E1.K(5);
                    c6994qI.t(objA5);
                }
                p308oi.l lVar4 = (p308oi.l) objA5;
                z15 = false;
                objD = J3.C.d(-1018229955, c6994qI, false);
                if (objD == obj) {
                    objD = new d1(4);
                    c6994qI.t(objD);
                }
                c6994qI.Y(false);
                R1.e.b(lVar4, iVarB4, (p308oi.l) objD, c6994qI, BR.showMoreOptionsButton, 0);
            } else {
                z15 = false;
            }
            c6994qI.Y(z15);
            c6994qI.Y(true);
            if (z13) {
                iVarD = R6.b.d(aVar4, 0.3f);
            } else {
                iVarD = aVar4;
            }
            O0.i iVarA2 = c2053c1.a(iVarD, 1.0f, true);
            C2103z c2103zA4 = C2099x.a(lVar3, aVar17, c6994qI, 0);
            int iHashCode10 = Long.hashCode(c6994qI.m());
            p506z0.J0 j0T10 = c6994qI.T();
            O0.i iVarC10 = O0.h.c(iVarA2, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA4, cVar, c6994qI);
            H1.c(j0T10, eVar, c6994qI);
            C1366x.f(iHashCode10, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC10, dVar, c6994qI);
            c6994qI.P(-1018214377);
            if (str10 != null) {
                if (num3 != null) {
                    f13 = K0.f23811c;
                } else {
                    f13 = K0.f23812d;
                }
                O0.i iVarJ2 = O0.j(aVar4, f13, 0.0f, 0.0f, 0.0f, 14);
                aVar5 = aVar4;
                S5.b(str10, iVarJ2, C1872a.g(0L, c6994qI, 1), 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 1, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35690C.d(c6994qI), c6994qI, i22 & 14, 24576, 113656);
                str11 = str10;
            } else {
                str11 = str10;
                aVar5 = aVar4;
            }
            c6994qI.Y(false);
            bVar2 = O0.c.a.f14348j;
            C2047a1 c2047a1A5 = Y0.a(kVar, bVar2, c6994qI, 0);
            int iHashCode11 = Long.hashCode(c6994qI.m());
            p506z0.J0 j0T11 = c6994qI.T();
            O0.i iVarC11 = O0.h.c(aVar5, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A5, cVar, c6994qI);
            H1.c(j0T11, eVar, c6994qI);
            C1366x.f(iHashCode11, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC11, dVar, c6994qI);
            if (num3 != null) {
                c6994qI.P(2054843156);
                b(c2053c1.b(C2062f1.s(aVar5, K0.f23811c)), num3, C1872a.f(c6994qI), null, c6994qI, (i17 >> 15) & 112, 8);
                num4 = num3;
                z16 = false;
                c6994qI.Y(false);
            } else {
                num4 = num3;
                z16 = false;
                c6994qI.P(2055166982);
                E1.M.c(C2062f1.s(aVar5, K0.f23812d), c6994qI);
                c6994qI.Y(false);
            }
            c6994qI.P(-1042078098);
            if (str3 != null) {
                bVar3 = bVar2;
                aVar6 = aVar5;
                dVar2 = dVar;
                obj2 = obj;
                kVar2 = kVar;
                eVar2 = eVar;
                aVar7 = aVar3;
                bVar4 = bVar;
                Xb.f.a(c2053c1.b(aVar5), str3, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35713q.d(c6994qI), 0, 0, C1872a.f(c6994qI), 0L, C1872a.d(c6994qI), false, z12, null, c6994qI, ((i17 >> 6) & 112) | ((i21 << 18) & 1879048192), 1368);
                c6994q = c6994qI;
            } else {
                eVar2 = eVar;
                obj2 = obj;
                kVar2 = kVar;
                aVar6 = aVar5;
                bVar3 = bVar2;
                aVar7 = aVar3;
                bVar4 = bVar;
                dVar2 = dVar;
                c6994q = c6994qI;
            }
            c6994q.Y(z16);
            c6994q.Y(true);
            c6994q.P(-1018152432);
            if (str4 == null) {
                C2047a1 c2047a1A6 = Y0.a(kVar2, bVar3, c6994q, z16);
                int iHashCode12 = Long.hashCode(c6994q.m());
                p506z0.J0 j0T12 = c6994q.T();
                aVar8 = aVar6;
                O0.i iVarC12 = O0.h.c(aVar8, c6994q);
                c6994q.G();
                if (c6994q.f86139S) {
                    c6994q.H(aVar7);
                } else {
                    c6994q.r();
                }
                H1.c(c2047a1A6, cVar, c6994q);
                H1.c(j0T12, eVar2, c6994q);
                C1366x.f(iHashCode12, c6994q, bVar4, c6994q, c0784a);
                H1.c(iVarC12, dVar2, c6994q);
                if (num4 != null) {
                    f11 = K0.f23811c;
                } else {
                    f11 = K0.f23812d;
                }
                E1.M.c(C2062f1.s(aVar8, f11), c6994q);
                c6994q.P(-1042052185);
                if (str4 != null) {
                    C6994q c6994q6 = c6994q;
                    aVar9 = aVar8;
                    S5.b(str4, c2053c1.a(aVar8, 1.0f, z16), C1872a.g(0L, c6994q, 1), 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((p036bc.g) c6994q.y(Rb.n.f17010e)).w.d(c6994q), c6994q6, (i17 >> 12) & 14, 24960, 110584);
                    c6994q2 = c6994q6;
                } else {
                    aVar9 = aVar8;
                    c6994q2 = c6994q;
                }
                c6994q2.Y(z16);
                c6994q2.P(-1042034706);
                if (str9 != null) {
                    long jG2 = C1872a.g(0L, c6994q2, 1);
                    E1 e11 = Rb.n.f17010e;
                    S5.b(" • ", null, jG2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994q2.y(e11)).w.d(c6994q2), c6994q2, 0, 0, 131066);
                    C6994q c6994q7 = c6994q2;
                    String str15 = str9;
                    S5.b(str15, iVar, C1872a.g(0L, c6994q2, 1), 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((p036bc.g) c6994q2.y(e11)).w.d(c6994q2), c6994q7, ((i17 >> 15) & 14) | ((i17 << 3) & 112), 24960, 110584);
                    str7 = str15;
                    c6994q3 = c6994q7;
                    z17 = false;
                } else {
                    str7 = str9;
                    z17 = z16;
                    c6994q3 = c6994q2;
                }
                c6994q3.Y(z17);
                r10 = 1;
                c6994q3.Y(true);
                r11 = c6994q3;
            } else {
                C2047a1 c2047a1A7 = Y0.a(kVar2, bVar3, c6994q, z16);
                int iHashCode13 = Long.hashCode(c6994q.m());
                p506z0.J0 j0T13 = c6994q.T();
                aVar8 = aVar6;
                O0.i iVarC13 = O0.h.c(aVar8, c6994q);
                c6994q.G();
                if (c6994q.f86139S) {
                    c6994q.H(aVar7);
                } else {
                    c6994q.r();
                }
                H1.c(c2047a1A7, cVar, c6994q);
                H1.c(j0T13, eVar2, c6994q);
                C1366x.f(iHashCode13, c6994q, bVar4, c6994q, c0784a);
                H1.c(iVarC13, dVar2, c6994q);
                if (num4 != null) {
                    f11 = K0.f23811c;
                } else {
                    f11 = K0.f23812d;
                }
                E1.M.c(C2062f1.s(aVar8, f11), c6994q);
                c6994q.P(-1042052185);
                if (str4 != null) {
                    C6994q c6994q8 = c6994q;
                    aVar9 = aVar8;
                    S5.b(str4, c2053c1.a(aVar8, 1.0f, z16), C1872a.g(0L, c6994q, 1), 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((p036bc.g) c6994q.y(Rb.n.f17010e)).w.d(c6994q), c6994q8, (i17 >> 12) & 14, 24960, 110584);
                    c6994q2 = c6994q8;
                } else {
                    aVar9 = aVar8;
                    c6994q2 = c6994q;
                }
                c6994q2.Y(z16);
                c6994q2.P(-1042034706);
                if (str9 != null) {
                    long jG3 = C1872a.g(0L, c6994q2, 1);
                    E1 e12 = Rb.n.f17010e;
                    S5.b(" • ", null, jG3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994q2.y(e12)).w.d(c6994q2), c6994q2, 0, 0, 131066);
                    C6994q c6994q9 = c6994q2;
                    String str16 = str9;
                    S5.b(str16, iVar, C1872a.g(0L, c6994q2, 1), 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((p036bc.g) c6994q2.y(e12)).w.d(c6994q2), c6994q9, ((i17 >> 15) & 14) | ((i17 << 3) & 112), 24960, 110584);
                    str7 = str16;
                    c6994q3 = c6994q9;
                    z17 = false;
                } else {
                    str7 = str9;
                    z17 = z16;
                    c6994q3 = c6994q2;
                }
                c6994q3.Y(z17);
                r10 = 1;
                c6994q3.Y(true);
                r11 = c6994q3;
            }
            r11.Y(z17);
            r11.Y(r10);
            r11.P(-1339816370);
            if (w11 != null) {
                aVar10 = aVar9;
                O0.i iVarN2 = C2062f1.n(aVar10, K0.f23813e);
                C2214i5 c2214i6 = w11.f19923a;
                int iP2 = c2214i6.f20216a.p();
                float fA2 = c2214i6.f20217b.a();
                c2200g5 = w11.f19924b;
                if (c2200g5.f20179a) {
                    r13 = r10;
                } else {
                    r13 = r10;
                }
                c2200g5.getClass();
                C2193f5.d(iVarN2, iP2, fA2, w11.f19925c, new C2200g5(r13, c2200g5.f20180b), r11, ((i21 >> 9) & 458752) | 6, 0);
            } else {
                aVar10 = aVar9;
            }
            r11.Y(z17);
            strS = O1.q.s(r11, R.string.ax_song_menu_options);
            r11.P(-1339791461);
            aVar11 = aVar2;
            if (aVar11 != null) {
                r11.P(-1339788208);
                objA2 = r11.A();
                obj3 = obj2;
                if (objA2 == obj3) {
                    objA2 = C1344j.c(r11);
                }
                Q.k kVar4 = (Q.k) objA2;
                r11.Y(z17);
                r11.P(-1339784813);
                if ((i21 & 3670016) == 1048576) {
                    r12 = r10;
                } else {
                    r12 = z17;
                }
                objA3 = r11.A();
                if (r12 == 0) {
                    objA3 = new Ba.M(aVar11, r10);
                    r11.t(objA3);
                } else {
                    objA3 = new Ba.M(aVar11, r10);
                    r11.t(objA3);
                }
                r11.Y(z17);
                O0.i iVarB5 = K.U.b(aVar10, kVar4, null, false, null, (p308oi.a) objA3, 28);
                r11.P(-1339781365);
                zO2 = r11.O(strS);
                objA4 = r11.A();
                if (zO2) {
                    objA4 = new o1(strS, 2);
                    r11.t(objA4);
                } else {
                    objA4 = new o1(strS, 2);
                    r11.t(objA4);
                }
                r11.Y(z17);
                iVarB = p447w1.v.b(iVarB5, z17, (p308oi.l) objA4);
            } else {
                iVarB = aVar10;
            }
            r11.Y(z17);
            R1.c(p411u1.f.b(R.drawable.ic_actionitem_more, r11, 54), null, iVarB, C1872a.g(0L, r11, r10), r11, 48, 0);
            r11.Y(r10);
            r11.Y(r10);
            w12 = w11;
            r23 = r11;
            str12 = str11;
            aVar12 = aVar16;
            f12 = 1.0f;
            num5 = num4;
        } else {
            if (i25 != 0) {
                str8 = null;
            } else {
                str8 = str;
            }
            if (i28 != 0) {
                str9 = null;
            } else {
                str9 = str7;
            }
            if (i15 != 0) {
                num2 = null;
            }
            float f16 = K0.f23809a;
            p199j7.a aVar18 = p199j7.a.SPECIFIC_RECTANGLE;
            if (i19 == 0) {
            }
            O0.i iVarE3 = C2062f1.e(iVar, 1.0f);
            C2057e.l lVar5 = C2057e.f18733c;
            O0.e.a aVar19 = O0.c.a.f14350m;
            w11 = w13;
            C2103z c2103zA5 = C2099x.a(lVar5, aVar19, c6994qI, 0);
            int iHashCode14 = Long.hashCode(c6994qI.m());
            p506z0.J0 j0T14 = c6994qI.T();
            O0.i iVarC14 = O0.h.c(iVarE3, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA5, cVar, c6994qI);
            eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T14, eVar, c6994qI);
            Integer numValueOf3 = Integer.valueOf(iHashCode14);
            num3 = num2;
            bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf3, bVar);
            c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            str10 = str8;
            dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC14, dVar, c6994qI);
            c6994qI.P(-1866159052);
            if (z10) {
                C1.a(O0.j(O0.i.a.f14365a, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b + K0.f23810b + K0.f23812d, 0.0f, 0.0f, 0.0f, 14), E1.M.f(c6994qI, R.dimen.line_divider_stroke), C1872a.c(c6994qI), c6994qI, 0, 0);
            }
            c6994qI.Y(false);
            aVar4 = O0.i.a.f14365a;
            O0.i iVarH3 = C2062f1.h(aVar4, K0.f23809a, 0.0f, 2);
            O0.e.b bVar7 = O0.c.a.f14349k;
            kVar = C2057e.f18731a;
            C2047a1 c2047a1A8 = Y0.a(kVar, bVar7, c6994qI, 48);
            int iHashCode15 = Long.hashCode(c6994qI.m());
            p506z0.J0 j0T15 = c6994qI.T();
            O0.i iVarC15 = O0.h.c(iVarH3, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A8, cVar, c6994qI);
            H1.c(j0T15, eVar, c6994qI);
            C1366x.f(iHashCode15, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC15, dVar, c6994qI);
            c2053c1 = C2053c1.f18727a;
            C2330z3.c(C2062f1.s(aVar4, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b), null, C2330z3.d(false, z11), 0L, 0L, c6994qI, 0, 26);
            InterfaceC5434a0 interfaceC5434a0D3 = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode16 = Long.hashCode(c6994qI.m());
            p506z0.J0 j0T16 = c6994qI.T();
            O0.i iVarC16 = O0.h.c(aVar4, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D3, cVar, c6994qI);
            H1.c(j0T16, eVar, c6994qI);
            C1366x.f(iHashCode16, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC16, dVar, c6994qI);
            c2086q = C2086q.f18836a;
            int i32 = i17 >> 18;
            i22 = i17 >> 3;
            G1.a(C2062f1.n(aVar4, K0.f23810b), str6, null, 1.0f, ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35681f, false, aVar18.a(), c2558y, null, null, i10, null, c6994qI, (i32 & 7168) | (i32 & 112) | 6 | (29360128 & i22), (i21 >> 15) & 14, 2852);
            c3882a = (C3882a) c6994qI.y(Rb.n.f17016k);
            c6994qI.P(-1018243421);
            zO = c6994qI.O(c3882a);
            objA = c6994qI.A();
            obj = InterfaceC6988n.a.f86081a;
            if (zO) {
                if (kotlin.jvm.internal.l.c(str2, c3882a.f46319a)) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                objA = Boolean.valueOf(z14);
                c6994qI.t(objA);
            } else {
                if (kotlin.jvm.internal.l.c(str2, c3882a.f46319a)) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                objA = Boolean.valueOf(z14);
                c6994qI.t(objA);
            }
            zBooleanValue = ((Boolean) objA).booleanValue();
            c6994qI.Y(false);
            c6994qI.P(-1018238657);
            if (zBooleanValue) {
                O0.i iVarB6 = c2086q.b();
                c6994qI.P(-1018234260);
                objA5 = c6994qI.A();
                if (objA5 == obj) {
                    objA5 = new E1.K(5);
                    c6994qI.t(objA5);
                }
                p308oi.l lVar6 = (p308oi.l) objA5;
                z15 = false;
                objD = J3.C.d(-1018229955, c6994qI, false);
                if (objD == obj) {
                    objD = new d1(4);
                    c6994qI.t(objD);
                }
                c6994qI.Y(false);
                R1.e.b(lVar6, iVarB6, (p308oi.l) objD, c6994qI, BR.showMoreOptionsButton, 0);
            } else {
                z15 = false;
            }
            c6994qI.Y(z15);
            c6994qI.Y(true);
            if (z13) {
                iVarD = R6.b.d(aVar4, 0.3f);
            } else {
                iVarD = aVar4;
            }
            O0.i iVarA3 = c2053c1.a(iVarD, 1.0f, true);
            C2103z c2103zA6 = C2099x.a(lVar5, aVar19, c6994qI, 0);
            int iHashCode17 = Long.hashCode(c6994qI.m());
            p506z0.J0 j0T17 = c6994qI.T();
            O0.i iVarC17 = O0.h.c(iVarA3, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA6, cVar, c6994qI);
            H1.c(j0T17, eVar, c6994qI);
            C1366x.f(iHashCode17, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC17, dVar, c6994qI);
            c6994qI.P(-1018214377);
            if (str10 != null) {
                if (num3 != null) {
                    f13 = K0.f23811c;
                } else {
                    f13 = K0.f23812d;
                }
                O0.i iVarJ3 = O0.j(aVar4, f13, 0.0f, 0.0f, 0.0f, 14);
                aVar5 = aVar4;
                S5.b(str10, iVarJ3, C1872a.g(0L, c6994qI, 1), 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 1, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35690C.d(c6994qI), c6994qI, i22 & 14, 24576, 113656);
                str11 = str10;
            } else {
                str11 = str10;
                aVar5 = aVar4;
            }
            c6994qI.Y(false);
            bVar2 = O0.c.a.f14348j;
            C2047a1 c2047a1A9 = Y0.a(kVar, bVar2, c6994qI, 0);
            int iHashCode18 = Long.hashCode(c6994qI.m());
            p506z0.J0 j0T18 = c6994qI.T();
            O0.i iVarC18 = O0.h.c(aVar5, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A9, cVar, c6994qI);
            H1.c(j0T18, eVar, c6994qI);
            C1366x.f(iHashCode18, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC18, dVar, c6994qI);
            if (num3 != null) {
                c6994qI.P(2054843156);
                b(c2053c1.b(C2062f1.s(aVar5, K0.f23811c)), num3, C1872a.f(c6994qI), null, c6994qI, (i17 >> 15) & 112, 8);
                num4 = num3;
                z16 = false;
                c6994qI.Y(false);
            } else {
                num4 = num3;
                z16 = false;
                c6994qI.P(2055166982);
                E1.M.c(C2062f1.s(aVar5, K0.f23812d), c6994qI);
                c6994qI.Y(false);
            }
            c6994qI.P(-1042078098);
            if (str3 != null) {
                bVar3 = bVar2;
                aVar6 = aVar5;
                dVar2 = dVar;
                obj2 = obj;
                kVar2 = kVar;
                eVar2 = eVar;
                aVar7 = aVar3;
                bVar4 = bVar;
                Xb.f.a(c2053c1.b(aVar5), str3, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35713q.d(c6994qI), 0, 0, C1872a.f(c6994qI), 0L, C1872a.d(c6994qI), false, z12, null, c6994qI, ((i17 >> 6) & 112) | ((i21 << 18) & 1879048192), 1368);
                c6994q = c6994qI;
            } else {
                eVar2 = eVar;
                obj2 = obj;
                kVar2 = kVar;
                aVar6 = aVar5;
                bVar3 = bVar2;
                aVar7 = aVar3;
                bVar4 = bVar;
                dVar2 = dVar;
                c6994q = c6994qI;
            }
            c6994q.Y(z16);
            c6994q.Y(true);
            c6994q.P(-1018152432);
            if (str4 == null) {
                C2047a1 c2047a1A10 = Y0.a(kVar2, bVar3, c6994q, z16);
                int iHashCode19 = Long.hashCode(c6994q.m());
                p506z0.J0 j0T19 = c6994q.T();
                aVar8 = aVar6;
                O0.i iVarC19 = O0.h.c(aVar8, c6994q);
                c6994q.G();
                if (c6994q.f86139S) {
                    c6994q.H(aVar7);
                } else {
                    c6994q.r();
                }
                H1.c(c2047a1A10, cVar, c6994q);
                H1.c(j0T19, eVar2, c6994q);
                C1366x.f(iHashCode19, c6994q, bVar4, c6994q, c0784a);
                H1.c(iVarC19, dVar2, c6994q);
                if (num4 != null) {
                    f11 = K0.f23811c;
                } else {
                    f11 = K0.f23812d;
                }
                E1.M.c(C2062f1.s(aVar8, f11), c6994q);
                c6994q.P(-1042052185);
                if (str4 != null) {
                    C6994q c6994q10 = c6994q;
                    aVar9 = aVar8;
                    S5.b(str4, c2053c1.a(aVar8, 1.0f, z16), C1872a.g(0L, c6994q, 1), 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((p036bc.g) c6994q.y(Rb.n.f17010e)).w.d(c6994q), c6994q10, (i17 >> 12) & 14, 24960, 110584);
                    c6994q2 = c6994q10;
                } else {
                    aVar9 = aVar8;
                    c6994q2 = c6994q;
                }
                c6994q2.Y(z16);
                c6994q2.P(-1042034706);
                if (str9 != null) {
                    long jG4 = C1872a.g(0L, c6994q2, 1);
                    E1 e13 = Rb.n.f17010e;
                    S5.b(" • ", null, jG4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994q2.y(e13)).w.d(c6994q2), c6994q2, 0, 0, 131066);
                    C6994q c6994q11 = c6994q2;
                    String str17 = str9;
                    S5.b(str17, iVar, C1872a.g(0L, c6994q2, 1), 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((p036bc.g) c6994q2.y(e13)).w.d(c6994q2), c6994q11, ((i17 >> 15) & 14) | ((i17 << 3) & 112), 24960, 110584);
                    str7 = str17;
                    c6994q3 = c6994q11;
                    z17 = false;
                } else {
                    str7 = str9;
                    z17 = z16;
                    c6994q3 = c6994q2;
                }
                c6994q3.Y(z17);
                r10 = 1;
                c6994q3.Y(true);
                r11 = c6994q3;
            } else {
                C2047a1 c2047a1A11 = Y0.a(kVar2, bVar3, c6994q, z16);
                int iHashCode110 = Long.hashCode(c6994q.m());
                p506z0.J0 j0T110 = c6994q.T();
                aVar8 = aVar6;
                O0.i iVarC110 = O0.h.c(aVar8, c6994q);
                c6994q.G();
                if (c6994q.f86139S) {
                    c6994q.H(aVar7);
                } else {
                    c6994q.r();
                }
                H1.c(c2047a1A11, cVar, c6994q);
                H1.c(j0T110, eVar2, c6994q);
                C1366x.f(iHashCode110, c6994q, bVar4, c6994q, c0784a);
                H1.c(iVarC110, dVar2, c6994q);
                if (num4 != null) {
                    f11 = K0.f23811c;
                } else {
                    f11 = K0.f23812d;
                }
                E1.M.c(C2062f1.s(aVar8, f11), c6994q);
                c6994q.P(-1042052185);
                if (str4 != null) {
                    C6994q c6994q12 = c6994q;
                    aVar9 = aVar8;
                    S5.b(str4, c2053c1.a(aVar8, 1.0f, z16), C1872a.g(0L, c6994q, 1), 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((p036bc.g) c6994q.y(Rb.n.f17010e)).w.d(c6994q), c6994q12, (i17 >> 12) & 14, 24960, 110584);
                    c6994q2 = c6994q12;
                } else {
                    aVar9 = aVar8;
                    c6994q2 = c6994q;
                }
                c6994q2.Y(z16);
                c6994q2.P(-1042034706);
                if (str9 != null) {
                    long jG5 = C1872a.g(0L, c6994q2, 1);
                    E1 e14 = Rb.n.f17010e;
                    S5.b(" • ", null, jG5, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994q2.y(e14)).w.d(c6994q2), c6994q2, 0, 0, 131066);
                    C6994q c6994q13 = c6994q2;
                    String str18 = str9;
                    S5.b(str18, iVar, C1872a.g(0L, c6994q2, 1), 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((p036bc.g) c6994q2.y(e14)).w.d(c6994q2), c6994q13, ((i17 >> 15) & 14) | ((i17 << 3) & 112), 24960, 110584);
                    str7 = str18;
                    c6994q3 = c6994q13;
                    z17 = false;
                } else {
                    str7 = str9;
                    z17 = z16;
                    c6994q3 = c6994q2;
                }
                c6994q3.Y(z17);
                r10 = 1;
                c6994q3.Y(true);
                r11 = c6994q3;
            }
            r11.Y(z17);
            r11.Y(r10);
            r11.P(-1339816370);
            if (w11 != null) {
                aVar10 = aVar9;
                O0.i iVarN3 = C2062f1.n(aVar10, K0.f23813e);
                C2214i5 c2214i7 = w11.f19923a;
                int iP3 = c2214i7.f20216a.p();
                float fA3 = c2214i7.f20217b.a();
                c2200g5 = w11.f19924b;
                if (c2200g5.f20179a) {
                    r13 = r10;
                } else {
                    r13 = r10;
                }
                c2200g5.getClass();
                C2193f5.d(iVarN3, iP3, fA3, w11.f19925c, new C2200g5(r13, c2200g5.f20180b), r11, ((i21 >> 9) & 458752) | 6, 0);
            } else {
                aVar10 = aVar9;
            }
            r11.Y(z17);
            strS = O1.q.s(r11, R.string.ax_song_menu_options);
            r11.P(-1339791461);
            aVar11 = aVar2;
            if (aVar11 != null) {
                r11.P(-1339788208);
                objA2 = r11.A();
                obj3 = obj2;
                if (objA2 == obj3) {
                    objA2 = C1344j.c(r11);
                }
                Q.k kVar5 = (Q.k) objA2;
                r11.Y(z17);
                r11.P(-1339784813);
                if ((i21 & 3670016) == 1048576) {
                    r12 = r10;
                } else {
                    r12 = z17;
                }
                objA3 = r11.A();
                if (r12 == 0) {
                    objA3 = new Ba.M(aVar11, r10);
                    r11.t(objA3);
                } else {
                    objA3 = new Ba.M(aVar11, r10);
                    r11.t(objA3);
                }
                r11.Y(z17);
                O0.i iVarB7 = K.U.b(aVar10, kVar5, null, false, null, (p308oi.a) objA3, 28);
                r11.P(-1339781365);
                zO2 = r11.O(strS);
                objA4 = r11.A();
                if (zO2) {
                    objA4 = new o1(strS, 2);
                    r11.t(objA4);
                } else {
                    objA4 = new o1(strS, 2);
                    r11.t(objA4);
                }
                r11.Y(z17);
                iVarB = p447w1.v.b(iVarB7, z17, (p308oi.l) objA4);
            } else {
                iVarB = aVar10;
            }
            r11.Y(z17);
            R1.c(p411u1.f.b(R.drawable.ic_actionitem_more, r11, 54), null, iVarB, C1872a.g(0L, r11, r10), r11, 48, 0);
            r11.Y(r10);
            r11.Y(r10);
            w12 = w11;
            r23 = r11;
            str12 = str11;
            aVar12 = aVar18;
            f12 = 1.0f;
            num5 = num4;
        }
        str13 = str7;
        s0A0 = r23.a0();
        if (s0A0 != null) {
            final p308oi.a aVar110 = aVar11;
            s0A0.f85921d = new p308oi.p() { // from class: Vb.H0
                @Override // p308oi.p
                public final Object invoke(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                    W4 w14 = w12;
                    int i33 = i13;
                    J0.a(iVar, str12, str2, str3, str4, str13, num5, str6, c2558y, f12, aVar12, z10, z11, z12, z13, i10, aVar110, w14, (InterfaceC6988n) obj4, iM, iM2, i33);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00d6  */
    public static final void b(O0.i iVar, final Integer num, final long j10, p507z1.X x10, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        O0.i iVar2;
        int i12;
        final p507z1.X x11;
        O0.i iVar3;
        p507z1.X xD;
        String str;
        C6994q c6994q;
        final O0.i iVar4;
        C6994q c6994qI = interfaceC6988n.i(1326263554);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            iVar2 = iVar;
        } else if ((i10 & 6) == 0) {
            iVar2 = iVar;
            i12 = (c6994qI.O(iVar2) ? 4 : 2) | i10;
        } else {
            iVar2 = iVar;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(num) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.f(j10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            if ((i11 & 8) == 0) {
                x11 = x10;
                int i14 = c6994qI.O(x11) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
                i12 |= i14;
            } else {
                x11 = x10;
            }
            i12 |= i14;
        } else {
            x11 = x10;
        }
        if ((i12 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
            iVar4 = iVar2;
        } else {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                O0.i iVar5 = i13 != 0 ? O0.i.a.f14365a : iVar2;
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    iVar3 = iVar5;
                    xD = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35710n.d(c6994qI);
                } else {
                    iVar3 = iVar5;
                }
                c6994qI.Z();
                NumberFormat numberFormat = NumberFormat.getInstance(Locale.getDefault());
                if (num != null || (str = numberFormat.format(Integer.valueOf(num.intValue()))) == null) {
                    str = "";
                }
                c6994q = c6994qI;
                S5.b(str, iVar3, j10, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 2, false, 1, 0, null, xD, c6994q, ((i12 << 3) & 112) | (i12 & 896), ((i12 << 12) & 29360128) | 24960, 109560);
                iVar4 = iVar3;
                x11 = xD;
            } else {
                c6994qI.I();
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                }
                iVar3 = iVar2;
            }
            xD = x11;
            c6994qI.Z();
            NumberFormat numberFormat2 = NumberFormat.getInstance(Locale.getDefault());
            if (num != null) {
                str = "";
            } else {
                str = "";
            }
            c6994q = c6994qI;
            S5.b(str, iVar3, j10, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 2, false, 1, 0, null, xD, c6994q, ((i12 << 3) & 112) | (i12 & 896), ((i12 << 12) & 29360128) | 24960, 109560);
            iVar4 = iVar3;
            x11 = xD;
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Vb.I0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    p507z1.X x12 = x11;
                    J0.b(iVar4, num, j10, x12, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
