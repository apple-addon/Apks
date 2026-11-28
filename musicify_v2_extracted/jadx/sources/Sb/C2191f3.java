package Sb;

import J3.C1344j;
import J3.C1366x;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p446w0.C6488r4;
import p446w0.C6537y4;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.f3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2191f3 {
    /* JADX WARN: Code duplicated, block: B:138:0x034e  */
    /* JADX WARN: Code duplicated, block: B:141:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:142:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:148:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:151:0x040c  */
    /* JADX WARN: Code duplicated, block: B:152:0x0410  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v15, types: [int] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v2, types: [z0.n, z0.q] */
    /* JADX WARN: Type inference failed for: r15v4, types: [z0.n, z0.q] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7, types: [z0.q] */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r35v0, types: [z0.n] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v27 */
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
    public static final void a(O0.i iVar, int i10, p425ui.f valueRange, String str, String str2, String str3, String str4, String str5, boolean z10, p308oi.l onValueChanged, InterfaceC6988n interfaceC6988n, int i11) {
        int i12;
        O0.i.a aVar;
        InterfaceC5563g.a.d dVar;
        o1.E.a aVar2;
        InterfaceC5563g.a.C0784a c0784a;
        InterfaceC5563g.a.b bVar;
        int i13;
        int i14;
        Q.k kVar;
        int i15;
        InterfaceC6988n.a.C0912a c0912a;
        ?? r10;
        ?? r15;
        O0.i.a aVar3;
        InterfaceC6988n.a.C0912a c0912a2;
        final int i16;
        int i17;
        ?? r11;
        ?? r16;
        boolean z11;
        boolean z12;
        Object objA;
        final p308oi.l lVar;
        boolean z13;
        ?? r17;
        String str6 = str3;
        kotlin.jvm.internal.l.g(valueRange, "valueRange");
        kotlin.jvm.internal.l.g(onValueChanged, "onValueChanged");
        C6994q c6994qI = interfaceC6988n.i(-101881323);
        if ((i11 & 6) == 0) {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c6994qI.e(i10) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(valueRange) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c6994qI.O(str) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c6994qI.O(null) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i11) == 0) {
            i12 |= c6994qI.O(str2) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i11) == 0) {
            i12 |= c6994qI.O(str6) ? 1048576 : 524288;
        }
        if ((12582912 & i11) == 0) {
            i12 |= c6994qI.O(str4) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i12 |= c6994qI.O(str5) ? 67108864 : 33554432;
        }
        if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 0) {
            i12 |= c6994qI.c(z10) ? 536870912 : 268435456;
        }
        int i18 = i12;
        char c10 = c6994qI.C(onValueChanged) ? (char) 4 : (char) 2;
        if ((i18 & 306783379) == 306783378 && (c10 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            lVar = onValueChanged;
            r17 = c6994qI;
        } else {
            int i19 = valueRange.f76976a;
            int i20 = valueRange.f76977b;
            int iH = p425ui.j.h(i10, i19, i20);
            c6994qI.P(-808478230);
            Object objA2 = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a3 = InterfaceC6988n.a.f86081a;
            if (objA2 == c0912a3) {
                objA2 = C1344j.c(c6994qI);
            }
            Q.k kVar2 = (Q.k) objA2;
            c6994qI.Y(false);
            O0.i iVarG = S.O0.g(R6.b.d(C2062f1.h(C2062f1.e(iVar, 1.0f), E1.M.f(c6994qI, R.dimen.preference_view_height), 0.0f, 2), z10 ? 1.0f : 0.38f), E1.M.f(c6994qI, R.dimen.settings_list_item_horizontal_padding), E1.M.f(c6994qI, R.dimen.settings_list_item_vertical_padding));
            C2103z c2103zA = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994qI, 6);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarG, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            p506z0.H1.c(c2103zA, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            p506z0.H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar2 = InterfaceC5563g.a.f66772g;
            p506z0.H1.a(c6994qI, numValueOf, bVar2);
            InterfaceC5563g.a.C0784a c0784a2 = InterfaceC5563g.a.f66773h;
            p506z0.H1.b(c6994qI, c0784a2);
            InterfaceC5563g.a.d dVar2 = InterfaceC5563g.a.f66769d;
            p506z0.H1.c(iVarC, dVar2, c6994qI);
            c6994qI.P(-355097269);
            O0.i.a aVar5 = O0.i.a.f14365a;
            if (str == null || str.length() == 0) {
                aVar = aVar5;
                dVar = dVar2;
                aVar2 = aVar4;
                c0784a = c0784a2;
                bVar = bVar2;
                i13 = i19;
                i14 = i20;
                kVar = kVar2;
                i15 = iH;
                c0912a = c0912a3;
                r10 = 0;
                r15 = c6994qI;
            } else {
                r10 = 0;
                dVar = dVar2;
                aVar = aVar5;
                aVar2 = aVar4;
                c0784a = c0784a2;
                bVar = bVar2;
                i13 = i19;
                i14 = i20;
                kVar = kVar2;
                i15 = iH;
                c0912a = c0912a3;
                p446w0.S5.b(str, ExtensionsKt.b(aVar5, "basic_preference", c6994qI), ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).l.d(c6994qI), c6994qI, (i18 >> 9) & 14, 0, 131064);
                r15 = c6994qI;
            }
            r15.Y(r10);
            r15.P(-355086434);
            r15.Y(r10);
            r15.P(-355075194);
            if (str == null || str.length() == 0) {
                aVar3 = aVar;
            } else {
                aVar3 = aVar;
                E1.M.c(C2062f1.f(aVar3, E1.M.f(r15, R.dimen.smaller_margin_4)), r15);
            }
            r15.Y(r10);
            C2047a1 c2047a1A = S.Y0.a(C2057e.f18731a, O0.c.a.f14349k, r15, 48);
            int iHashCode2 = Long.hashCode(r15.f86140T);
            p506z0.J0 j0T2 = r15.T();
            O0.i iVarC2 = O0.h.c(aVar3, r15);
            r15.G();
            if (r15.f86139S) {
                r15.H(aVar2);
            } else {
                r15.r();
            }
            p506z0.H1.c(c2047a1A, cVar, r15);
            p506z0.H1.c(j0T2, eVar, r15);
            C1366x.f(iHashCode2, r15, bVar, r15, c0784a);
            p506z0.H1.c(iVarC2, dVar, r15);
            r15.P(-849569271);
            if (str2 != null) {
                b(str2, r15, r10);
                Unit unit = Unit.f62964a;
            }
            r15.Y(r10);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            O0.i iVarB = ExtensionsKt.b(S.O0.h(new C2100x0(1.0f, true), E1.M.f(r15, R.dimen.padding_8), 0.0f, 2), "preference_slider", r15);
            r15.P(-849557622);
            int i21 = ((i18 & 234881024) == 67108864 ? 1 : r10) | ((i18 & 29360128) == 8388608 ? 1 : r10);
            Object objA3 = r15.A();
            if (i21 == 0) {
                c0912a2 = c0912a;
                if (objA3 == c0912a2) {
                }
                r15.Y(r10);
                O0.i iVarB2 = p447w1.v.b(iVarB, r10, (p308oi.l) objA3);
                i16 = i15;
                float f10 = i16;
                int i22 = i13;
                int i23 = i14;
                p425ui.a aVar6 = new p425ui.a(i22, i23);
                i17 = (i23 - i22) - 1;
                r11 = i17;
                if (i17 < 0) {
                    r11 = r10;
                }
                C6537y4 c6537y4 = C6537y4.f79999a;
                p506z0.E1 e10 = Rb.n.f17009d;
                long j10 = ((p036bc.a) r15.y(e10)).f35623J;
                long j11 = ((p036bc.a) r15.y(e10)).f35623J;
                long j12 = ((p036bc.a) r15.y(e10)).w;
                long j13 = ((p036bc.a) r15.y(e10)).w;
                long j14 = ((p036bc.a) r15.y(e10)).w;
                long j15 = ((p036bc.a) r15.y(e10)).w;
                long j16 = C2558y.f23310h;
                ?? r35 = r15;
                C6488r4 c6488r4E = C6537y4.e(j10, j11, j16, j12, j16, j13, j14, j16, j15, j16, r35, 0);
                r16 = r35;
                r16.P(-849530909);
                boolean zE = r16.e(i16);
                if ((c10 & 14) == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = zE | z11;
                objA = r16.A();
                if (!z12 || objA == c0912a2) {
                    lVar = onValueChanged;
                    objA = new p308oi.l() { // from class: Sb.Z2
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            int iB = p347qi.a.b(((Float) obj).floatValue());
                            if (iB != i16) {
                                lVar.invoke(Integer.valueOf(iB));
                            }
                            return Unit.f62964a;
                        }
                    };
                    r16.t(objA);
                } else {
                    lVar = onValueChanged;
                }
                r16.Y(false);
                Q.k kVar3 = kVar;
                p446w0.D4.a(f10, (p308oi.l) objA, iVarB2, z10, null, c6488r4E, kVar3, r11, H0.i.c(1557971243, true, new C2170c3(kVar3), r16), H0.i.c(2006086828, true, new C2184e3(z10), r16), aVar6, r16, ((i18 >> 18) & 7168) | 907542528, 0, 16);
                r16.P(-849440567);
                if (str3 == null) {
                    str6 = str3;
                    z13 = false;
                } else {
                    str6 = str3;
                    z13 = false;
                    b(str6, r16, 0);
                    Unit unit2 = Unit.f62964a;
                }
                F9.k.g(r16, z13, true, true);
                r17 = r16;
            } else {
                c0912a2 = c0912a;
            }
            objA3 = new Y2(str4, r10, str5);
            r15.t(objA3);
            r15.Y(r10);
            O0.i iVarB3 = p447w1.v.b(iVarB, r10, (p308oi.l) objA3);
            i16 = i15;
            float f11 = i16;
            int i24 = i13;
            int i25 = i14;
            p425ui.a aVar7 = new p425ui.a(i24, i25);
            i17 = (i25 - i24) - 1;
            r11 = i17;
            if (i17 < 0) {
                r11 = r10;
            }
            C6537y4 c6537y5 = C6537y4.f79999a;
            p506z0.E1 e11 = Rb.n.f17009d;
            long j17 = ((p036bc.a) r15.y(e11)).f35623J;
            long j18 = ((p036bc.a) r15.y(e11)).f35623J;
            long j19 = ((p036bc.a) r15.y(e11)).w;
            long j110 = ((p036bc.a) r15.y(e11)).w;
            long j111 = ((p036bc.a) r15.y(e11)).w;
            long j112 = ((p036bc.a) r15.y(e11)).w;
            long j113 = C2558y.f23310h;
            ?? r36 = r15;
            C6488r4 c6488r4E2 = C6537y4.e(j17, j18, j113, j19, j113, j110, j111, j113, j112, j113, r36, 0);
            r16 = r36;
            r16.P(-849530909);
            boolean zE2 = r16.e(i16);
            if ((c10 & 14) == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = zE2 | z11;
            objA = r16.A();
            if (z12) {
                lVar = onValueChanged;
                objA = new p308oi.l() { // from class: Sb.Z2
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        int iB = p347qi.a.b(((Float) obj).floatValue());
                        if (iB != i16) {
                            lVar.invoke(Integer.valueOf(iB));
                        }
                        return Unit.f62964a;
                    }
                };
                r16.t(objA);
            } else {
                lVar = onValueChanged;
                objA = new p308oi.l() { // from class: Sb.Z2
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        int iB = p347qi.a.b(((Float) obj).floatValue());
                        if (iB != i16) {
                            lVar.invoke(Integer.valueOf(iB));
                        }
                        return Unit.f62964a;
                    }
                };
                r16.t(objA);
            }
            r16.Y(false);
            Q.k kVar4 = kVar;
            p446w0.D4.a(f11, (p308oi.l) objA, iVarB3, z10, null, c6488r4E2, kVar4, r11, H0.i.c(1557971243, true, new C2170c3(kVar4), r16), H0.i.c(2006086828, true, new C2184e3(z10), r16), aVar7, r16, ((i18 >> 18) & 7168) | 907542528, 0, 16);
            r16.P(-849440567);
            if (str3 == null) {
                str6 = str3;
                z13 = false;
            } else {
                str6 = str3;
                z13 = false;
                b(str6, r16, 0);
                Unit unit3 = Unit.f62964a;
            }
            F9.k.g(r16, z13, true, true);
            r17 = r16;
        }
        p506z0.S0 s0A0 = r17.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2156a3(iVar, i10, valueRange, str, str2, str6, str4, str5, z10, lVar, i11);
        }
    }

    public static final void b(String str, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-1138471774);
        int i11 = i10 | (c6994qI.O(str) ? 4 : 2);
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            c6994q = c6994qI;
            p446w0.S5.b(str, null, ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).w.d(c6994qI), c6994q, i11 & 14, 24576, 114682);
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2163b3(str, i10, 0);
        }
    }
}
