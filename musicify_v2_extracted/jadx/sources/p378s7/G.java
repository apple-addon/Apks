package p378s7;

import J3.A;
import O0.i;
import Rb.n;
import S.C2062f1;
import S.J0;
import Ub.p;
import V0.C2558y;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p024b0.L0;
import p024b0.M0;
import p036bc.g;
import p042bi.y;
import p308oi.a;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;
import p507z1.C7015c;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f75342a;

        static {
            int[] iArr = new int[Ub.a.values().length];
            try {
                iArr[Ub.a.SHIMMER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Ub.a.REVEAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Ub.a.STATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f75342a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x013b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0146  */
    /* JADX WARN: Code duplicated, block: B:107:0x0154 A[LOOP:1: B:105:0x014e->B:107:0x0154, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:109:0x0173  */
    /* JADX WARN: Code duplicated, block: B:113:0x018c  */
    /* JADX WARN: Code duplicated, block: B:114:0x018e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0195 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:118:0x0197  */
    /* JADX WARN: Code duplicated, block: B:120:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:123:0x01b0 A[LOOP:0: B:121:0x01aa->B:123:0x01b0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:127:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:129:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:131:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:133:0x0211  */
    /* JADX WARN: Code duplicated, block: B:135:0x021d  */
    /* JADX WARN: Code duplicated, block: B:137:0x0227  */
    /* JADX WARN: Code duplicated, block: B:138:0x0249  */
    /* JADX WARN: Code duplicated, block: B:142:0x027d  */
    /* JADX WARN: Code duplicated, block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0103 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0105  */
    /* JADX WARN: Code duplicated, block: B:85:0x010a  */
    /* JADX WARN: Code duplicated, block: B:86:0x010c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0110  */
    /* JADX WARN: Code duplicated, block: B:89:0x0115  */
    /* JADX WARN: Code duplicated, block: B:91:0x0119  */
    /* JADX WARN: Code duplicated, block: B:92:0x011b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0128  */
    /* JADX WARN: Code duplicated, block: B:96:0x012a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0135 A[ADDED_TO_REGION] */
    public static final void a(i iVar, final String rationale, final int i10, final int i11, final Ub.a animationType, boolean z10, Map map, p308oi.a aVar, InterfaceC6988n interfaceC6988n, final int i12, final int i13) {
        i iVar2;
        int i14;
        int i15;
        Map map2;
        p308oi.a aVar2;
        int i16;
        boolean z11;
        Map map3;
        p308oi.a aVar3;
        int i17;
        boolean z12;
        Object objA;
        C7015c.b bVar;
        boolean z13;
        Iterator it;
        C7015c c7015c;
        boolean z14;
        Object objA2;
        StringBuilder sb2;
        Iterator it2;
        String str;
        int i18;
        boolean z15;
        C6994q c6994q;
        final p308oi.a aVar4;
        final boolean z16;
        final Map map4;
        final i iVar3;
        S0 s0A0;
        l.g(rationale, "rationale");
        l.g(animationType, "animationType");
        C6994q c6994qI = interfaceC6988n.i(-130326330);
        int i19 = i13 & 1;
        if (i19 != 0) {
            i14 = i12 | 6;
            iVar2 = iVar;
        } else if ((i12 & 6) == 0) {
            iVar2 = iVar;
            i14 = (c6994qI.O(iVar2) ? 4 : 2) | i12;
        } else {
            iVar2 = iVar;
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= c6994qI.O(rationale) ? 32 : 16;
        }
        if ((i12 & BR.showDescription) == 0) {
            i15 = i10;
            i14 |= c6994qI.e(i15) ? 256 : 128;
        } else {
            i15 = i10;
        }
        if ((i12 & 3072) == 0) {
            i14 |= c6994qI.e(i11) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i12 & 24576) == 0) {
            i14 |= c6994qI.O(animationType) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        int i20 = i13 & 32;
        if (i20 != 0) {
            i14 |= 196608;
        } else if ((i12 & 196608) == 0) {
            i14 |= c6994qI.c(z10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i21 = i13 & 64;
        if (i21 != 0) {
            i14 |= 1572864;
            map2 = map;
        } else {
            map2 = map;
            if ((i12 & 1572864) == 0) {
                i14 |= c6994qI.C(map2) ? 1048576 : 524288;
            }
        }
        int i22 = i14 | 12582912;
        int i23 = 256 & i13;
        if (i23 == 0) {
            if ((100663296 & i12) == 0) {
                aVar2 = aVar;
                i22 |= c6994qI.C(aVar2) ? 67108864 : 33554432;
            }
            i16 = i22;
            if ((i16 & 38347923) == 38347922 || !c6994qI.j()) {
                if (i19 != 0) {
                    iVar2 = i.a.f14365a;
                }
                if (i20 != 0) {
                    z11 = true;
                } else {
                    z11 = z10;
                }
                if (i21 != 0) {
                    map3 = y.f36259a;
                } else {
                    map3 = map2;
                }
                if (i23 != 0) {
                    aVar3 = null;
                } else {
                    aVar3 = aVar2;
                }
                c6994qI.P(1898888964);
                i17 = i16 & 112;
                if (i17 == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objA = c6994qI.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (!z12 || objA == c0912a) {
                    bVar = new C7015c.b();
                    if (rationale.length() > 0) {
                        it = map3.entrySet().iterator();
                        while (it.hasNext()) {
                            M0.a(bVar, (String) ((Map.Entry) it.next()).getKey());
                            bVar.c(" ");
                            z11 = z11;
                        }
                        z13 = z11;
                        bVar.c(rationale);
                    } else {
                        z13 = z11;
                    }
                    objA = bVar.i();
                    c6994qI.t(objA);
                } else {
                    z13 = z11;
                }
                c7015c = (C7015c) objA;
                c6994qI.Y(false);
                c6994qI.P(1898901899);
                if (i17 == 32) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objA2 = c6994qI.A();
                if (z14 || objA2 == c0912a) {
                    sb2 = new StringBuilder();
                    if (rationale.length() > 0) {
                        it2 = map3.entrySet().iterator();
                        while (it2.hasNext()) {
                            sb2.append((String) ((Map.Entry) it2.next()).getKey());
                            sb2.append(" ");
                        }
                    }
                    sb2.append(rationale);
                    objA2 = sb2.toString();
                    c6994qI.t(objA2);
                }
                str = (String) objA2;
                c6994qI.Y(false);
                l.d(str);
                i18 = a.f75342a[animationType.ordinal()];
                if (i18 == 1) {
                    z15 = z13;
                    c6994q = c6994qI;
                    c6994q.P(-1263108136);
                    p.c(iVar2, c7015c, i10, i11, z15, null, map3, c6994q, (i16 & 8078) | ((i16 >> 3) & 57344) | (3670016 & i16));
                    c6994q.Y(false);
                } else if (i18 == 2) {
                    c6994q = c6994qI;
                    c6994q.P(-1262751140);
                    boolean z17 = z13;
                    p.b(iVar2, str, i10, i11, 0.0f, z17, map3, aVar3, c6994q, i16 & 268377998);
                    z15 = z17;
                    c6994q.Y(false);
                } else {
                    if (i18 != 3) {
                        throw A.a(1898916175, c6994qI, false);
                    }
                    c6994qI.P(-1262278886);
                    Map map5 = map3;
                    p.e(iVar2, c7015c, i15, null, 0L, i11, 0, map5, c6994qI, (i16 & 910) | (458752 & (i16 << 6)) | (29360128 & (i16 << 3)), 88);
                    map3 = map5;
                    c6994q = c6994qI;
                    if (aVar3 != null) {
                        aVar3.invoke();
                        Unit unit = Unit.f62964a;
                    }
                    c6994q.Y(false);
                    z15 = z13;
                }
                aVar4 = aVar3;
                z16 = z15;
                map4 = map3;
            } else {
                c6994qI.I();
                z16 = z10;
                c6994q = c6994qI;
                map4 = map2;
                aVar4 = aVar2;
            }
            iVar3 = iVar2;
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: s7.F
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i12 | 1);
                        a aVar5 = aVar4;
                        G.a(iVar3, rationale, i10, i11, animationType, z16, map4, aVar5, (InterfaceC6988n) obj, iM, i13);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i22 = i14 | 113246208;
        aVar2 = aVar;
        i16 = i22;
        if ((i16 & 38347923) == 38347922) {
            if (i19 != 0) {
                iVar2 = i.a.f14365a;
            }
            if (i20 != 0) {
                z11 = true;
            } else {
                z11 = z10;
            }
            if (i21 != 0) {
                map3 = y.f36259a;
            } else {
                map3 = map2;
            }
            if (i23 != 0) {
                aVar3 = null;
            } else {
                aVar3 = aVar2;
            }
            c6994qI.P(1898888964);
            i17 = i16 & 112;
            if (i17 == 32) {
                z12 = true;
            } else {
                z12 = false;
            }
            objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a2 = InterfaceC6988n.a.f86081a;
            if (z12) {
                bVar = new C7015c.b();
                if (rationale.length() > 0) {
                    it = map3.entrySet().iterator();
                    while (it.hasNext()) {
                        M0.a(bVar, (String) ((Map.Entry) it.next()).getKey());
                        bVar.c(" ");
                        z11 = z11;
                    }
                    z13 = z11;
                    bVar.c(rationale);
                } else {
                    z13 = z11;
                }
                objA = bVar.i();
                c6994qI.t(objA);
            } else {
                bVar = new C7015c.b();
                if (rationale.length() > 0) {
                    it = map3.entrySet().iterator();
                    while (it.hasNext()) {
                        M0.a(bVar, (String) ((Map.Entry) it.next()).getKey());
                        bVar.c(" ");
                        z11 = z11;
                    }
                    z13 = z11;
                    bVar.c(rationale);
                } else {
                    z13 = z11;
                }
                objA = bVar.i();
                c6994qI.t(objA);
            }
            c7015c = (C7015c) objA;
            c6994qI.Y(false);
            c6994qI.P(1898901899);
            if (i17 == 32) {
                z14 = true;
            } else {
                z14 = false;
            }
            objA2 = c6994qI.A();
            if (z14) {
                sb2 = new StringBuilder();
                if (rationale.length() > 0) {
                    it2 = map3.entrySet().iterator();
                    while (it2.hasNext()) {
                        sb2.append((String) ((Map.Entry) it2.next()).getKey());
                        sb2.append(" ");
                    }
                }
                sb2.append(rationale);
                objA2 = sb2.toString();
                c6994qI.t(objA2);
            } else {
                sb2 = new StringBuilder();
                if (rationale.length() > 0) {
                    it2 = map3.entrySet().iterator();
                    while (it2.hasNext()) {
                        sb2.append((String) ((Map.Entry) it2.next()).getKey());
                        sb2.append(" ");
                    }
                }
                sb2.append(rationale);
                objA2 = sb2.toString();
                c6994qI.t(objA2);
            }
            str = (String) objA2;
            c6994qI.Y(false);
            l.d(str);
            i18 = a.f75342a[animationType.ordinal()];
            if (i18 == 1) {
                z15 = z13;
                c6994q = c6994qI;
                c6994q.P(-1263108136);
                p.c(iVar2, c7015c, i10, i11, z15, null, map3, c6994q, (i16 & 8078) | ((i16 >> 3) & 57344) | (3670016 & i16));
                c6994q.Y(false);
            } else if (i18 == 2) {
                c6994q = c6994qI;
                c6994q.P(-1262751140);
                boolean z18 = z13;
                p.b(iVar2, str, i10, i11, 0.0f, z18, map3, aVar3, c6994q, i16 & 268377998);
                z15 = z18;
                c6994q.Y(false);
            } else {
                if (i18 != 3) {
                    throw A.a(1898916175, c6994qI, false);
                }
                c6994qI.P(-1262278886);
                Map map6 = map3;
                p.e(iVar2, c7015c, i15, null, 0L, i11, 0, map6, c6994qI, (i16 & 910) | (458752 & (i16 << 6)) | (29360128 & (i16 << 3)), 88);
                map3 = map6;
                c6994q = c6994qI;
                if (aVar3 != null) {
                    aVar3.invoke();
                    Unit unit2 = Unit.f62964a;
                }
                c6994q.Y(false);
                z15 = z13;
            }
            aVar4 = aVar3;
            z16 = z15;
            map4 = map3;
        } else {
            if (i19 != 0) {
                iVar2 = i.a.f14365a;
            }
            if (i20 != 0) {
                z11 = true;
            } else {
                z11 = z10;
            }
            if (i21 != 0) {
                map3 = y.f36259a;
            } else {
                map3 = map2;
            }
            if (i23 != 0) {
                aVar3 = null;
            } else {
                aVar3 = aVar2;
            }
            c6994qI.P(1898888964);
            i17 = i16 & 112;
            if (i17 == 32) {
                z12 = true;
            } else {
                z12 = false;
            }
            objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a3 = InterfaceC6988n.a.f86081a;
            if (z12) {
                bVar = new C7015c.b();
                if (rationale.length() > 0) {
                    it = map3.entrySet().iterator();
                    while (it.hasNext()) {
                        M0.a(bVar, (String) ((Map.Entry) it.next()).getKey());
                        bVar.c(" ");
                        z11 = z11;
                    }
                    z13 = z11;
                    bVar.c(rationale);
                } else {
                    z13 = z11;
                }
                objA = bVar.i();
                c6994qI.t(objA);
            } else {
                bVar = new C7015c.b();
                if (rationale.length() > 0) {
                    it = map3.entrySet().iterator();
                    while (it.hasNext()) {
                        M0.a(bVar, (String) ((Map.Entry) it.next()).getKey());
                        bVar.c(" ");
                        z11 = z11;
                    }
                    z13 = z11;
                    bVar.c(rationale);
                } else {
                    z13 = z11;
                }
                objA = bVar.i();
                c6994qI.t(objA);
            }
            c7015c = (C7015c) objA;
            c6994qI.Y(false);
            c6994qI.P(1898901899);
            if (i17 == 32) {
                z14 = true;
            } else {
                z14 = false;
            }
            objA2 = c6994qI.A();
            if (z14) {
                sb2 = new StringBuilder();
                if (rationale.length() > 0) {
                    it2 = map3.entrySet().iterator();
                    while (it2.hasNext()) {
                        sb2.append((String) ((Map.Entry) it2.next()).getKey());
                        sb2.append(" ");
                    }
                }
                sb2.append(rationale);
                objA2 = sb2.toString();
                c6994qI.t(objA2);
            } else {
                sb2 = new StringBuilder();
                if (rationale.length() > 0) {
                    it2 = map3.entrySet().iterator();
                    while (it2.hasNext()) {
                        sb2.append((String) ((Map.Entry) it2.next()).getKey());
                        sb2.append(" ");
                    }
                }
                sb2.append(rationale);
                objA2 = sb2.toString();
                c6994qI.t(objA2);
            }
            str = (String) objA2;
            c6994qI.Y(false);
            l.d(str);
            i18 = a.f75342a[animationType.ordinal()];
            if (i18 == 1) {
                z15 = z13;
                c6994q = c6994qI;
                c6994q.P(-1263108136);
                p.c(iVar2, c7015c, i10, i11, z15, null, map3, c6994q, (i16 & 8078) | ((i16 >> 3) & 57344) | (3670016 & i16));
                c6994q.Y(false);
            } else if (i18 == 2) {
                c6994q = c6994qI;
                c6994q.P(-1262751140);
                boolean z19 = z13;
                p.b(iVar2, str, i10, i11, 0.0f, z19, map3, aVar3, c6994q, i16 & 268377998);
                z15 = z19;
                c6994q.Y(false);
            } else {
                if (i18 != 3) {
                    throw A.a(1898916175, c6994qI, false);
                }
                c6994qI.P(-1262278886);
                Map map7 = map3;
                p.e(iVar2, c7015c, i15, null, 0L, i11, 0, map7, c6994qI, (i16 & 910) | (458752 & (i16 << 6)) | (29360128 & (i16 << 3)), 88);
                map3 = map7;
                c6994q = c6994qI;
                if (aVar3 != null) {
                    aVar3.invoke();
                    Unit unit3 = Unit.f62964a;
                }
                c6994q.Y(false);
                z15 = z13;
            }
            aVar4 = aVar3;
            z16 = z15;
            map4 = map3;
        }
        iVar3 = iVar2;
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: s7.F
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i12 | 1);
                    a aVar5 = aVar4;
                    G.a(iVar3, rationale, i10, i11, animationType, z16, map4, aVar5, (InterfaceC6988n) obj, iM, i13);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final L0 b(InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.P(-1950161901);
        X xD = ((g) interfaceC6988n.y(n.f17010e)).l.d(interfaceC6988n);
        i modifier = J0.a(C2062f1.f(i.a.f14365a, I.f75345a), 1.0f, false);
        l.g(modifier, "modifier");
        interfaceC6988n.P(-1637745653);
        long j10 = C2558y.f23307e;
        long j11 = xD.f86331a.f86282b;
        L0 l10 = new L0(new p507z1.A(4, j11, j11), H0.i.c(-1324223330, true, new H(j10, modifier), interfaceC6988n));
        interfaceC6988n.J();
        interfaceC6988n.J();
        return l10;
    }
}
