package p221k8;

import E1.M;
import I.W;
import J3.C1366x;
import K.C1565w;
import K.U;
import O0.c;
import O0.h;
import O0.i;
import Rb.n;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2103z;
import S.O0;
import S.Y0;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.ui.components.C4346c;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p025b1.d;
import p036bc.g;
import p200j8.C;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.p;
import p446w0.C1;
import p446w0.R1;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p507z1.X;

/* JADX INFO: renamed from: k8.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5220q1 {
    /* JADX WARN: Code duplicated, block: B:100:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:101:0x0200  */
    /* JADX WARN: Code duplicated, block: B:104:0x0211  */
    /* JADX WARN: Code duplicated, block: B:105:0x0227  */
    /* JADX WARN: Code duplicated, block: B:109:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:110:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:113:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:114:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:116:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:117:0x02df  */
    /* JADX WARN: Code duplicated, block: B:120:0x02e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:123:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:126:0x0345  */
    /* JADX WARN: Code duplicated, block: B:127:0x0348  */
    /* JADX WARN: Code duplicated, block: B:130:0x0351 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x0353  */
    /* JADX WARN: Code duplicated, block: B:133:0x035f  */
    /* JADX WARN: Code duplicated, block: B:136:0x03b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:138:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:143:0x03df  */
    /* JADX WARN: Code duplicated, block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0088  */
    /* JADX WARN: Code duplicated, block: B:47:0x008d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0093  */
    /* JADX WARN: Code duplicated, block: B:51:0x0099  */
    /* JADX WARN: Code duplicated, block: B:52:0x009c  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:62:0x00be  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00de  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:83:0x0106  */
    /* JADX WARN: Code duplicated, block: B:85:0x010a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0152  */
    /* JADX WARN: Code duplicated, block: B:89:0x0156  */
    /* JADX WARN: Code duplicated, block: B:92:0x0180  */
    /* JADX WARN: Code duplicated, block: B:93:0x0194  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c5  */
    /* JADX WARN: Failed to extract var names
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r45v1 ??
    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.checkAndRename(ProcessKotlinInternals.java:142)
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.processInvoke(ProcessKotlinInternals.java:125)
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.processMth(ProcessKotlinInternals.java:98)
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.visit(ProcessKotlinInternals.java:85)
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [g8.a] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2, types: [z0.n, z0.q] */
    /* JADX WARN: Type inference failed for: r12v6, types: [z0.n, z0.q] */
    /* JADX WARN: Type inference failed for: r12v7, types: [z0.q] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r29v0, types: [z0.n, z0.q] */
    /* JADX WARN: Type inference failed for: r3v17, types: [g8.a] */
    /* JADX WARN: Type inference failed for: r5v25, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v33 */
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
    public static final void a(final C c10, d dVar, final a<Unit> onClick, boolean z10, boolean z11, boolean z12, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        d dVar2;
        int i13;
        boolean z13;
        int i14;
        boolean z14;
        int i15;
        boolean z15;
        int i16;
        d dVar3;
        boolean z16;
        boolean z17;
        boolean z18;
        Context context;
        i.a aVar;
        i iVarH;
        boolean z19;
        Object objA;
        E.a aVar2;
        InterfaceC5563g.a.c cVar;
        InterfaceC5563g.a.e eVar;
        InterfaceC5563g.a.b bVar;
        InterfaceC5563g.a.C0784a c0784a;
        InterfaceC5563g.a.d dVar4;
        long j10;
        long j11;
        boolean z20;
        InterfaceC5563g.a.c cVar2;
        InterfaceC5563g.a.b bVar2;
        InterfaceC5563g.a.d dVar5;
        i.a aVar3;
        ?? r12;
        ?? r10;
        float f10;
        i.a aVar4;
        ?? r11;
        String strC;
        ?? r29;
        String strC2;
        ?? r13;
        final boolean z21;
        final boolean z22;
        final boolean z23;
        final d dVar6;
        i iVarJ;
        ?? r14;
        S0 s0A0;
        l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(1236251696);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(c10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i17 = i11 & 2;
        if (i17 != 0) {
            i13 = i12 | 48;
            dVar2 = dVar;
        } else {
            dVar2 = dVar;
            i13 = i12 | (c6994qI.O(dVar2) ? 32 : 16);
        }
        if ((i10 & BR.showDescription) == 0) {
            i13 |= c6994qI.C(onClick) ? 256 : 128;
        }
        int i18 = i11 & 8;
        if (i18 != 0) {
            i14 = i13 | 3072;
            z13 = z10;
        } else {
            z13 = z10;
            i14 = i13 | (c6994qI.c(z13) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        }
        int i19 = i11 & 16;
        if (i19 == 0) {
            if ((i10 & 24576) == 0) {
                z14 = z11;
                i14 |= c6994qI.c(z14) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
            }
            i15 = i11 & 32;
            if (i15 != 0) {
                i14 |= 196608;
                z15 = z12;
            } else {
                z15 = z12;
                if ((i10 & 196608) == 0) {
                    if (c6994qI.c(z15)) {
                        i16 = 131072;
                    } else {
                        i16 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i14 |= i16;
                }
            }
            if ((i14 & 74899) == 74898 || !c6994qI.j()) {
                if (i17 != 0) {
                    dVar3 = null;
                } else {
                    dVar3 = dVar2;
                }
                if (i18 != 0) {
                    z16 = false;
                } else {
                    z16 = z13;
                }
                if (i19 != 0) {
                    z17 = false;
                } else {
                    z17 = z14;
                }
                if (i15 != 0) {
                    z18 = false;
                } else {
                    z18 = z15;
                }
                context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
                aVar = i.a.f14365a;
                if (z17) {
                    iVarH = C2062f1.h(aVar, C5222r1.f62505b, 0.0f, 2);
                } else {
                    iVarH = C2062f1.h(aVar, C5222r1.f62504a, 0.0f, 2);
                }
                i iVarE = C2062f1.e(iVarH, 1.0f);
                c6994qI.P(1363709987);
                if ((i14 & 896) == 256) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                objA = c6994qI.A();
                if (z19 || objA == InterfaceC6988n.a.f86081a) {
                    objA = new C4346c(1, onClick);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                i iVarB = ExtensionsKt.b(U.c(iVarE, false, null, null, (a) objA, 15), "concert_hub_location_row", c6994qI);
                C2047a1 c2047a1A = Y0.a(C2057e.f18731a, c.a.f14349k, c6994qI, 48);
                int iHashCode = Long.hashCode(c6994qI.f86140T);
                J0 j0T = c6994qI.T();
                i iVarC = h.c(iVarB, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                cVar = InterfaceC5563g.a.f66771f;
                H1.c(c2047a1A, cVar, c6994qI);
                eVar = InterfaceC5563g.a.f66770e;
                H1.c(j0T, eVar, c6994qI);
                Integer numValueOf = Integer.valueOf(iHashCode);
                bVar = InterfaceC5563g.a.f66772g;
                H1.a(c6994qI, numValueOf, bVar);
                c0784a = InterfaceC5563g.a.f66773h;
                H1.b(c6994qI, c0784a);
                dVar4 = InterfaceC5563g.a.f66769d;
                H1.c(iVarC, dVar4, c6994qI);
                c6994qI.P(1140419113);
                if (dVar3 == null) {
                    z18 = z18;
                    dVar5 = dVar4;
                    cVar2 = cVar;
                    aVar3 = aVar;
                    bVar2 = bVar;
                    r10 = 0;
                    r12 = c6994qI;
                } else {
                    i iVarN = C2062f1.n(O0.j(aVar, C5222r1.f62508e, 0.0f, 0.0f, 0.0f, 14), C5222r1.f62506c);
                    if (z18) {
                        c6994qI.P(-2012362404);
                        j10 = ((p036bc.a) c6994qI.y(n.f17009d)).f35623J;
                    } else {
                        c6994qI.P(-2012361044);
                        j10 = ((p036bc.a) c6994qI.y(n.f17009d)).f35660r;
                    }
                    c6994qI.Y(false);
                    i iVarB2 = C1565w.b(iVarN, j10, p003a0.h.f28635a);
                    InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14343e, false);
                    int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T2 = c6994qI.T();
                    i iVarC2 = h.c(iVarB2, c6994qI);
                    c6994qI.G();
                    int i20 = i14;
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar2);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a0D, cVar, c6994qI);
                    H1.c(j0T2, eVar, c6994qI);
                    C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
                    H1.c(iVarC2, dVar4, c6994qI);
                    if (z18 != 0) {
                        c6994qI.P(1352363838);
                        j11 = ((p036bc.a) c6994qI.y(n.f17009d)).l;
                        c6994qI.Y(false);
                        z20 = false;
                    } else {
                        c6994qI.P(1352365272);
                        j11 = ((p036bc.a) c6994qI.y(n.f17009d)).f35667z;
                        z20 = false;
                        c6994qI.Y(false);
                    }
                    cVar2 = cVar;
                    bVar2 = bVar;
                    dVar5 = dVar4;
                    aVar3 = aVar;
                    R1.c(dVar3, null, C2062f1.n(aVar, 24), j11, c6994qI, ((i20 >> 3) & 14) | BR.textColorOverride, 0);
                    C6994q c6994q = c6994qI;
                    c6994q.Y(true);
                    M.c(C2062f1.s(aVar3, C5222r1.f62507d), c6994q);
                    Unit unit = Unit.f62964a;
                    r10 = z20;
                    r12 = c6994q;
                }
                r12.Y(r10);
                f10 = C5222r1.f62508e;
                aVar4 = aVar3;
                i iVarJ2 = O0.j(aVar4, 0.0f, 0.0f, f10, 0.0f, 11);
                C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, r12, r10);
                int iHashCode3 = Long.hashCode(r12.f86140T);
                J0 j0T3 = r12.T();
                i iVarC3 = h.c(iVarJ2, r12);
                r12.G();
                if (r12.f86139S) {
                    r12.H(aVar2);
                } else {
                    r12.r();
                }
                H1.c(c2103zA, cVar2, r12);
                H1.c(j0T3, eVar, r12);
                C1366x.f(iHashCode3, r12, bVar2, r12, c0784a);
                H1.c(iVarC3, dVar5, r12);
                C4153i.f51285a.getClass();
                l.g(r45, "context");
                if (p235l2.a.a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                    r11 = 1;
                } else {
                    r11 = r10;
                }
                if (c10 != null) {
                    strC = c10.f60247d;
                } else {
                    strC = null;
                }
                r12.P(-2012334045);
                if (strC == null) {
                    if (r11 != 0) {
                        strC = W.c(r12, 2042206933, R.string.no_nearby_location_title, r12, r10);
                    } else {
                        strC = W.c(r12, 2042301080, R.string.nearby_location_title, r12, r10);
                    }
                }
                String str = strC;
                r12.Y(r10);
                E1 e10 = n.f17010e;
                X xD = ((g) r12.y(e10)).f35713q.d(r12);
                E1 e11 = n.f17009d;
                r29 = r12;
                S5.b(str, null, ((p036bc.a) r12.y(e11)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, r29, 0, 0, 131066);
                if (c10 != null) {
                    strC2 = c10.f60248e;
                } else {
                    strC2 = null;
                }
                r29.P(-2012320142);
                if (strC2 == null) {
                    if (r11 != 0) {
                        strC2 = W.c(r29, 2042640623, R.string.no_nearby_location_description, r29, r10);
                    } else {
                        strC2 = W.c(r29, 2042740722, R.string.nearby_location_description, r29, r10);
                    }
                }
                String str2 = strC2;
                r29.Y(r10);
                S5.b(str2, null, ((p036bc.a) r29.y(e11)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, ((g) r29.y(e10)).f35713q.d(r29), r29, 0, 24576, 114682);
                r13 = r29;
                r13.Y(true);
                r13.Y(true);
                if (z16) {
                    if (dVar3 != null) {
                        iVarJ = O0.j(aVar4, C5222r1.f62509f, 0.0f, f10, 0.0f, 10);
                    } else {
                        iVarJ = aVar4;
                    }
                    C1.a(iVarJ, 0.0f, 0L, r13, 0, 6);
                }
                z21 = z17;
                z22 = z18;
                z23 = z16;
                dVar6 = dVar3;
                r14 = r13;
            } else {
                c6994qI.I();
                z22 = z15;
                dVar6 = dVar2;
                z23 = z13;
                z21 = z14;
                r14 = c6994qI;
            }
            s0A0 = r14.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: k8.p1
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        boolean z24 = z22;
                        C5220q1.a(c10, dVar6, onClick, z23, z21, z24, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i14 |= 24576;
        z14 = z11;
        i15 = i11 & 32;
        if (i15 != 0) {
            i14 |= 196608;
            z15 = z12;
        } else {
            z15 = z12;
            if ((i10 & 196608) == 0) {
                if (c6994qI.c(z15)) {
                    i16 = 131072;
                } else {
                    i16 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i14 |= i16;
            }
        }
        if ((i14 & 74899) == 74898) {
            if (i17 != 0) {
                dVar3 = null;
            } else {
                dVar3 = dVar2;
            }
            if (i18 != 0) {
                z16 = false;
            } else {
                z16 = z13;
            }
            if (i19 != 0) {
                z17 = false;
            } else {
                z17 = z14;
            }
            if (i15 != 0) {
                z18 = false;
            } else {
                z18 = z15;
            }
            context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            aVar = i.a.f14365a;
            if (z17) {
                iVarH = C2062f1.h(aVar, C5222r1.f62505b, 0.0f, 2);
            } else {
                iVarH = C2062f1.h(aVar, C5222r1.f62504a, 0.0f, 2);
            }
            i iVarE2 = C2062f1.e(iVarH, 1.0f);
            c6994qI.P(1363709987);
            if ((i14 & 896) == 256) {
                z19 = true;
            } else {
                z19 = false;
            }
            objA = c6994qI.A();
            if (z19) {
                objA = new C4346c(1, onClick);
                c6994qI.t(objA);
            } else {
                objA = new C4346c(1, onClick);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            i iVarB3 = ExtensionsKt.b(U.c(iVarE2, false, null, null, (a) objA, 15), "concert_hub_location_row", c6994qI);
            C2047a1 c2047a1A2 = Y0.a(C2057e.f18731a, c.a.f14349k, c6994qI, 48);
            int iHashCode4 = Long.hashCode(c6994qI.f86140T);
            J0 j0T4 = c6994qI.T();
            i iVarC4 = h.c(iVarB3, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2047a1A2, cVar, c6994qI);
            eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T4, eVar, c6994qI);
            Integer numValueOf2 = Integer.valueOf(iHashCode4);
            bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf2, bVar);
            c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            dVar4 = InterfaceC5563g.a.f66769d;
            H1.c(iVarC4, dVar4, c6994qI);
            c6994qI.P(1140419113);
            if (dVar3 == null) {
                z18 = z18;
                dVar5 = dVar4;
                cVar2 = cVar;
                aVar3 = aVar;
                bVar2 = bVar;
                r10 = 0;
                r12 = c6994qI;
            } else {
                i iVarN2 = C2062f1.n(O0.j(aVar, C5222r1.f62508e, 0.0f, 0.0f, 0.0f, 14), C5222r1.f62506c);
                if (z18) {
                    c6994qI.P(-2012362404);
                    j10 = ((p036bc.a) c6994qI.y(n.f17009d)).f35623J;
                } else {
                    c6994qI.P(-2012361044);
                    j10 = ((p036bc.a) c6994qI.y(n.f17009d)).f35660r;
                }
                c6994qI.Y(false);
                i iVarB4 = C1565w.b(iVarN2, j10, p003a0.h.f28635a);
                InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(c.a.f14343e, false);
                int iHashCode5 = Long.hashCode(c6994qI.f86140T);
                J0 j0T5 = c6994qI.T();
                i iVarC5 = h.c(iVarB4, c6994qI);
                c6994qI.G();
                int i21 = i14;
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D2, cVar, c6994qI);
                H1.c(j0T5, eVar, c6994qI);
                C1366x.f(iHashCode5, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC5, dVar4, c6994qI);
                if (z18 != 0) {
                    c6994qI.P(1352363838);
                    j11 = ((p036bc.a) c6994qI.y(n.f17009d)).l;
                    c6994qI.Y(false);
                    z20 = false;
                } else {
                    c6994qI.P(1352365272);
                    j11 = ((p036bc.a) c6994qI.y(n.f17009d)).f35667z;
                    z20 = false;
                    c6994qI.Y(false);
                }
                cVar2 = cVar;
                bVar2 = bVar;
                dVar5 = dVar4;
                aVar3 = aVar;
                R1.c(dVar3, null, C2062f1.n(aVar, 24), j11, c6994qI, ((i21 >> 3) & 14) | BR.textColorOverride, 0);
                C6994q c6994q2 = c6994qI;
                c6994q2.Y(true);
                M.c(C2062f1.s(aVar3, C5222r1.f62507d), c6994q2);
                Unit unit2 = Unit.f62964a;
                r10 = z20;
                r12 = c6994q2;
            }
            r12.Y(r10);
            f10 = C5222r1.f62508e;
            aVar4 = aVar3;
            i iVarJ3 = O0.j(aVar4, 0.0f, 0.0f, f10, 0.0f, 11);
            C2103z c2103zA2 = C2099x.a(C2057e.f18733c, c.a.f14350m, r12, r10);
            int iHashCode6 = Long.hashCode(r12.f86140T);
            J0 j0T6 = r12.T();
            i iVarC6 = h.c(iVarJ3, r12);
            r12.G();
            if (r12.f86139S) {
                r12.H(aVar2);
            } else {
                r12.r();
            }
            H1.c(c2103zA2, cVar2, r12);
            H1.c(j0T6, eVar, r12);
            C1366x.f(iHashCode6, r12, bVar2, r12, c0784a);
            H1.c(iVarC6, dVar5, r12);
            C4153i.f51285a.getClass();
            l.g(r45, "context");
            if (p235l2.a.a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                r11 = 1;
            } else {
                r11 = r10;
            }
            if (c10 != null) {
                strC = c10.f60247d;
            } else {
                strC = null;
            }
            r12.P(-2012334045);
            if (strC == null) {
                if (r11 != 0) {
                    strC = W.c(r12, 2042206933, R.string.no_nearby_location_title, r12, r10);
                } else {
                    strC = W.c(r12, 2042301080, R.string.nearby_location_title, r12, r10);
                }
            }
            String str3 = strC;
            r12.Y(r10);
            E1 e12 = n.f17010e;
            X xD2 = ((g) r12.y(e12)).f35713q.d(r12);
            E1 e13 = n.f17009d;
            r29 = r12;
            S5.b(str3, null, ((p036bc.a) r12.y(e13)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD2, r29, 0, 0, 131066);
            if (c10 != null) {
                strC2 = c10.f60248e;
            } else {
                strC2 = null;
            }
            r29.P(-2012320142);
            if (strC2 == null) {
                if (r11 != 0) {
                    strC2 = W.c(r29, 2042640623, R.string.no_nearby_location_description, r29, r10);
                } else {
                    strC2 = W.c(r29, 2042740722, R.string.nearby_location_description, r29, r10);
                }
            }
            String str4 = strC2;
            r29.Y(r10);
            S5.b(str4, null, ((p036bc.a) r29.y(e13)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, ((g) r29.y(e12)).f35713q.d(r29), r29, 0, 24576, 114682);
            r13 = r29;
            r13.Y(true);
            r13.Y(true);
            if (z16) {
                if (dVar3 != null) {
                    iVarJ = O0.j(aVar4, C5222r1.f62509f, 0.0f, f10, 0.0f, 10);
                } else {
                    iVarJ = aVar4;
                }
                C1.a(iVarJ, 0.0f, 0L, r13, 0, 6);
            }
            z21 = z17;
            z22 = z18;
            z23 = z16;
            dVar6 = dVar3;
            r14 = r13;
        } else {
            if (i17 != 0) {
                dVar3 = null;
            } else {
                dVar3 = dVar2;
            }
            if (i18 != 0) {
                z16 = false;
            } else {
                z16 = z13;
            }
            if (i19 != 0) {
                z17 = false;
            } else {
                z17 = z14;
            }
            if (i15 != 0) {
                z18 = false;
            } else {
                z18 = z15;
            }
            context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            aVar = i.a.f14365a;
            if (z17) {
                iVarH = C2062f1.h(aVar, C5222r1.f62505b, 0.0f, 2);
            } else {
                iVarH = C2062f1.h(aVar, C5222r1.f62504a, 0.0f, 2);
            }
            i iVarE3 = C2062f1.e(iVarH, 1.0f);
            c6994qI.P(1363709987);
            if ((i14 & 896) == 256) {
                z19 = true;
            } else {
                z19 = false;
            }
            objA = c6994qI.A();
            if (z19) {
                objA = new C4346c(1, onClick);
                c6994qI.t(objA);
            } else {
                objA = new C4346c(1, onClick);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            i iVarB5 = ExtensionsKt.b(U.c(iVarE3, false, null, null, (a) objA, 15), "concert_hub_location_row", c6994qI);
            C2047a1 c2047a1A3 = Y0.a(C2057e.f18731a, c.a.f14349k, c6994qI, 48);
            int iHashCode7 = Long.hashCode(c6994qI.f86140T);
            J0 j0T7 = c6994qI.T();
            i iVarC7 = h.c(iVarB5, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2047a1A3, cVar, c6994qI);
            eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T7, eVar, c6994qI);
            Integer numValueOf3 = Integer.valueOf(iHashCode7);
            bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf3, bVar);
            c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            dVar4 = InterfaceC5563g.a.f66769d;
            H1.c(iVarC7, dVar4, c6994qI);
            c6994qI.P(1140419113);
            if (dVar3 == null) {
                z18 = z18;
                dVar5 = dVar4;
                cVar2 = cVar;
                aVar3 = aVar;
                bVar2 = bVar;
                r10 = 0;
                r12 = c6994qI;
            } else {
                i iVarN3 = C2062f1.n(O0.j(aVar, C5222r1.f62508e, 0.0f, 0.0f, 0.0f, 14), C5222r1.f62506c);
                if (z18) {
                    c6994qI.P(-2012362404);
                    j10 = ((p036bc.a) c6994qI.y(n.f17009d)).f35623J;
                } else {
                    c6994qI.P(-2012361044);
                    j10 = ((p036bc.a) c6994qI.y(n.f17009d)).f35660r;
                }
                c6994qI.Y(false);
                i iVarB6 = C1565w.b(iVarN3, j10, p003a0.h.f28635a);
                InterfaceC5434a0 interfaceC5434a0D3 = C2076l.d(c.a.f14343e, false);
                int iHashCode8 = Long.hashCode(c6994qI.f86140T);
                J0 j0T8 = c6994qI.T();
                i iVarC8 = h.c(iVarB6, c6994qI);
                c6994qI.G();
                int i22 = i14;
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D3, cVar, c6994qI);
                H1.c(j0T8, eVar, c6994qI);
                C1366x.f(iHashCode8, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC8, dVar4, c6994qI);
                if (z18 != 0) {
                    c6994qI.P(1352363838);
                    j11 = ((p036bc.a) c6994qI.y(n.f17009d)).l;
                    c6994qI.Y(false);
                    z20 = false;
                } else {
                    c6994qI.P(1352365272);
                    j11 = ((p036bc.a) c6994qI.y(n.f17009d)).f35667z;
                    z20 = false;
                    c6994qI.Y(false);
                }
                cVar2 = cVar;
                bVar2 = bVar;
                dVar5 = dVar4;
                aVar3 = aVar;
                R1.c(dVar3, null, C2062f1.n(aVar, 24), j11, c6994qI, ((i22 >> 3) & 14) | BR.textColorOverride, 0);
                C6994q c6994q3 = c6994qI;
                c6994q3.Y(true);
                M.c(C2062f1.s(aVar3, C5222r1.f62507d), c6994q3);
                Unit unit3 = Unit.f62964a;
                r10 = z20;
                r12 = c6994q3;
            }
            r12.Y(r10);
            f10 = C5222r1.f62508e;
            aVar4 = aVar3;
            i iVarJ4 = O0.j(aVar4, 0.0f, 0.0f, f10, 0.0f, 11);
            C2103z c2103zA3 = C2099x.a(C2057e.f18733c, c.a.f14350m, r12, r10);
            int iHashCode9 = Long.hashCode(r12.f86140T);
            J0 j0T9 = r12.T();
            i iVarC9 = h.c(iVarJ4, r12);
            r12.G();
            if (r12.f86139S) {
                r12.H(aVar2);
            } else {
                r12.r();
            }
            H1.c(c2103zA3, cVar2, r12);
            H1.c(j0T9, eVar, r12);
            C1366x.f(iHashCode9, r12, bVar2, r12, c0784a);
            H1.c(iVarC9, dVar5, r12);
            C4153i.f51285a.getClass();
            l.g(r45, "context");
            if (p235l2.a.a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                r11 = 1;
            } else {
                r11 = r10;
            }
            if (c10 != null) {
                strC = c10.f60247d;
            } else {
                strC = null;
            }
            r12.P(-2012334045);
            if (strC == null) {
                if (r11 != 0) {
                    strC = W.c(r12, 2042206933, R.string.no_nearby_location_title, r12, r10);
                } else {
                    strC = W.c(r12, 2042301080, R.string.nearby_location_title, r12, r10);
                }
            }
            String str5 = strC;
            r12.Y(r10);
            E1 e14 = n.f17010e;
            X xD3 = ((g) r12.y(e14)).f35713q.d(r12);
            E1 e15 = n.f17009d;
            r29 = r12;
            S5.b(str5, null, ((p036bc.a) r12.y(e15)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD3, r29, 0, 0, 131066);
            if (c10 != null) {
                strC2 = c10.f60248e;
            } else {
                strC2 = null;
            }
            r29.P(-2012320142);
            if (strC2 == null) {
                if (r11 != 0) {
                    strC2 = W.c(r29, 2042640623, R.string.no_nearby_location_description, r29, r10);
                } else {
                    strC2 = W.c(r29, 2042740722, R.string.nearby_location_description, r29, r10);
                }
            }
            String str6 = strC2;
            r29.Y(r10);
            S5.b(str6, null, ((p036bc.a) r29.y(e15)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, ((g) r29.y(e14)).f35713q.d(r29), r29, 0, 24576, 114682);
            r13 = r29;
            r13.Y(true);
            r13.Y(true);
            if (z16) {
                if (dVar3 != null) {
                    iVarJ = O0.j(aVar4, C5222r1.f62509f, 0.0f, f10, 0.0f, 10);
                } else {
                    iVarJ = aVar4;
                }
                C1.a(iVarJ, 0.0f, 0L, r13, 0, 6);
            }
            z21 = z17;
            z22 = z18;
            z23 = z16;
            dVar6 = dVar3;
            r14 = r13;
        }
        s0A0 = r14.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: k8.p1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    boolean z24 = z22;
                    C5220q1.a(c10, dVar6, onClick, z23, z21, z24, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
