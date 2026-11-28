package p869s7;

import bi.C10086y;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p195J3.C2444A;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5540J0;
import p377S.C5589f1;
import p430Ub.C6745p;
import p430Ub.EnumC6730a;
import p438V0.C7017y;
import p558b0.C9615L0;
import p558b0.C9618M0;
import p568bc.C9922g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p985z1.C25643A;
import p985z1.C25665X;
import p985z1.C25672c;

/* JADX INFO: renamed from: s7.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23089G {

    /* JADX INFO: renamed from: s7.G$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f77070a;

        static {
            int[] iArr = new int[EnumC6730a.values().length];
            try {
                iArr[EnumC6730a.SHIMMER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6730a.REVEAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6730a.STATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f77070a = iArr;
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
    /* JADX INFO: renamed from: a */
    public static final void m29394a(InterfaceC4280i interfaceC4280i, final String rationale, final int i10, final int i11, final EnumC6730a animationType, boolean z10, Map map, InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i12, final int i13) {
        InterfaceC4280i interfaceC4280i2;
        int i14;
        int i15;
        Map map2;
        InterfaceC21222a interfaceC21222a2;
        int i16;
        boolean z11;
        Map map3;
        InterfaceC21222a interfaceC21222a3;
        int i17;
        boolean z12;
        Object objMo31795A;
        C25672c.b bVar;
        boolean z13;
        Iterator it;
        C25672c c25672c;
        boolean z14;
        Object objMo31795A2;
        StringBuilder sb2;
        Iterator it2;
        String str;
        int i18;
        boolean z15;
        C25613q c25613q;
        final InterfaceC21222a interfaceC21222a4;
        final boolean z16;
        final Map map4;
        final InterfaceC4280i interfaceC4280i3;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(rationale, "rationale");
        C19981l.m26525g(animationType, "animationType");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-130326330);
        int i19 = i13 & 1;
        if (i19 != 0) {
            i14 = i12 | 6;
            interfaceC4280i2 = interfaceC4280i;
        } else if ((i12 & 6) == 0) {
            interfaceC4280i2 = interfaceC4280i;
            i14 = (c25613qMo31819i.mo31809O(interfaceC4280i2) ? 4 : 2) | i12;
        } else {
            interfaceC4280i2 = interfaceC4280i;
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= c25613qMo31819i.mo31809O(rationale) ? 32 : 16;
        }
        if ((i12 & C13449BR.showDescription) == 0) {
            i15 = i10;
            i14 |= c25613qMo31819i.mo31815e(i15) ? 256 : 128;
        } else {
            i15 = i10;
        }
        if ((i12 & 3072) == 0) {
            i14 |= c25613qMo31819i.mo31815e(i11) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i12 & 24576) == 0) {
            i14 |= c25613qMo31819i.mo31809O(animationType) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        int i20 = i13 & 32;
        if (i20 != 0) {
            i14 |= 196608;
        } else if ((i12 & 196608) == 0) {
            i14 |= c25613qMo31819i.mo31813c(z10) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i21 = i13 & 64;
        if (i21 != 0) {
            i14 |= 1572864;
            map2 = map;
        } else {
            map2 = map;
            if ((i12 & 1572864) == 0) {
                i14 |= c25613qMo31819i.mo31797C(map2) ? 1048576 : 524288;
            }
        }
        int i22 = i14 | 12582912;
        int i23 = 256 & i13;
        if (i23 == 0) {
            if ((100663296 & i12) == 0) {
                interfaceC21222a2 = interfaceC21222a;
                i22 |= c25613qMo31819i.mo31797C(interfaceC21222a2) ? 67108864 : 33554432;
            }
            i16 = i22;
            if ((i16 & 38347923) == 38347922 || !c25613qMo31819i.mo31820j()) {
                if (i19 != 0) {
                    interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                }
                if (i20 != 0) {
                    z11 = true;
                } else {
                    z11 = z10;
                }
                if (i21 != 0) {
                    map3 = C10086y.f36820a;
                } else {
                    map3 = map2;
                }
                if (i23 != 0) {
                    interfaceC21222a3 = null;
                } else {
                    interfaceC21222a3 = interfaceC21222a2;
                }
                c25613qMo31819i.mo31810P(1898888964);
                i17 = i16 & 112;
                if (i17 == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (!z12 || objMo31795A == c26305a) {
                    bVar = new C25672c.b();
                    if (rationale.length() > 0) {
                        it = map3.entrySet().iterator();
                        while (it.hasNext()) {
                            C9618M0.m13979a(bVar, (String) ((Map.Entry) it.next()).getKey());
                            bVar.m32018c(" ");
                            z11 = z11;
                        }
                        z13 = z11;
                        bVar.m32018c(rationale);
                    } else {
                        z13 = z11;
                    }
                    objMo31795A = bVar.m32024i();
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    z13 = z11;
                }
                c25672c = (C25672c) objMo31795A;
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(1898901899);
                if (i17 == 32) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (z14 || objMo31795A2 == c26305a) {
                    sb2 = new StringBuilder();
                    if (rationale.length() > 0) {
                        it2 = map3.entrySet().iterator();
                        while (it2.hasNext()) {
                            sb2.append((String) ((Map.Entry) it2.next()).getKey());
                            sb2.append(" ");
                        }
                    }
                    sb2.append(rationale);
                    objMo31795A2 = sb2.toString();
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                str = (String) objMo31795A2;
                c25613qMo31819i.m31917Y(false);
                C19981l.m26522d(str);
                i18 = a.f77070a[animationType.ordinal()];
                if (i18 == 1) {
                    z15 = z13;
                    c25613q = c25613qMo31819i;
                    c25613q.mo31810P(-1263108136);
                    C6745p.m9052c(interfaceC4280i2, c25672c, i10, i11, z15, null, map3, c25613q, (i16 & 8078) | ((i16 >> 3) & 57344) | (3670016 & i16));
                    c25613q.m31917Y(false);
                } else if (i18 == 2) {
                    c25613q = c25613qMo31819i;
                    c25613q.mo31810P(-1262751140);
                    boolean z17 = z13;
                    C6745p.m9051b(interfaceC4280i2, str, i10, i11, 0.0f, z17, map3, interfaceC21222a3, c25613q, i16 & 268377998);
                    z15 = z17;
                    c25613q.m31917Y(false);
                } else {
                    if (i18 != 3) {
                        throw C2444A.m3845a(1898916175, c25613qMo31819i, false);
                    }
                    c25613qMo31819i.mo31810P(-1262278886);
                    Map map5 = map3;
                    C6745p.m9054e(interfaceC4280i2, c25672c, i15, null, 0L, i11, 0, map5, c25613qMo31819i, (i16 & 910) | (458752 & (i16 << 6)) | (29360128 & (i16 << 3)), 88);
                    map3 = map5;
                    c25613q = c25613qMo31819i;
                    if (interfaceC21222a3 != null) {
                        interfaceC21222a3.invoke();
                        Unit unit = Unit.f64582a;
                    }
                    c25613q.m31917Y(false);
                    z15 = z13;
                }
                interfaceC21222a4 = interfaceC21222a3;
                z16 = z15;
                map4 = map3;
            } else {
                c25613qMo31819i.mo31803I();
                z16 = z10;
                c25613q = c25613qMo31819i;
                map4 = map2;
                interfaceC21222a4 = interfaceC21222a2;
            }
            interfaceC4280i3 = interfaceC4280i2;
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: s7.F
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i12 | 1);
                        InterfaceC21222a interfaceC21222a5 = interfaceC21222a4;
                        C23089G.m29394a(interfaceC4280i3, rationale, i10, i11, animationType, z16, map4, interfaceC21222a5, (InterfaceC25604n) obj, iM16738m, i13);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i22 = i14 | 113246208;
        interfaceC21222a2 = interfaceC21222a;
        i16 = i22;
        if ((i16 & 38347923) == 38347922) {
            if (i19 != 0) {
                interfaceC4280i2 = InterfaceC4280i.a.f14547a;
            }
            if (i20 != 0) {
                z11 = true;
            } else {
                z11 = z10;
            }
            if (i21 != 0) {
                map3 = C10086y.f36820a;
            } else {
                map3 = map2;
            }
            if (i23 != 0) {
                interfaceC21222a3 = null;
            } else {
                interfaceC21222a3 = interfaceC21222a2;
            }
            c25613qMo31819i.mo31810P(1898888964);
            i17 = i16 & 112;
            if (i17 == 32) {
                z12 = true;
            } else {
                z12 = false;
            }
            objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a2 = InterfaceC25604n.a.f87992a;
            if (z12) {
                bVar = new C25672c.b();
                if (rationale.length() > 0) {
                    it = map3.entrySet().iterator();
                    while (it.hasNext()) {
                        C9618M0.m13979a(bVar, (String) ((Map.Entry) it.next()).getKey());
                        bVar.m32018c(" ");
                        z11 = z11;
                    }
                    z13 = z11;
                    bVar.m32018c(rationale);
                } else {
                    z13 = z11;
                }
                objMo31795A = bVar.m32024i();
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                bVar = new C25672c.b();
                if (rationale.length() > 0) {
                    it = map3.entrySet().iterator();
                    while (it.hasNext()) {
                        C9618M0.m13979a(bVar, (String) ((Map.Entry) it.next()).getKey());
                        bVar.m32018c(" ");
                        z11 = z11;
                    }
                    z13 = z11;
                    bVar.m32018c(rationale);
                } else {
                    z13 = z11;
                }
                objMo31795A = bVar.m32024i();
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25672c = (C25672c) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(1898901899);
            if (i17 == 32) {
                z14 = true;
            } else {
                z14 = false;
            }
            objMo31795A2 = c25613qMo31819i.mo31795A();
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
                objMo31795A2 = sb2.toString();
                c25613qMo31819i.mo31830t(objMo31795A2);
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
                objMo31795A2 = sb2.toString();
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            str = (String) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            C19981l.m26522d(str);
            i18 = a.f77070a[animationType.ordinal()];
            if (i18 == 1) {
                z15 = z13;
                c25613q = c25613qMo31819i;
                c25613q.mo31810P(-1263108136);
                C6745p.m9052c(interfaceC4280i2, c25672c, i10, i11, z15, null, map3, c25613q, (i16 & 8078) | ((i16 >> 3) & 57344) | (3670016 & i16));
                c25613q.m31917Y(false);
            } else if (i18 == 2) {
                c25613q = c25613qMo31819i;
                c25613q.mo31810P(-1262751140);
                boolean z18 = z13;
                C6745p.m9051b(interfaceC4280i2, str, i10, i11, 0.0f, z18, map3, interfaceC21222a3, c25613q, i16 & 268377998);
                z15 = z18;
                c25613q.m31917Y(false);
            } else {
                if (i18 != 3) {
                    throw C2444A.m3845a(1898916175, c25613qMo31819i, false);
                }
                c25613qMo31819i.mo31810P(-1262278886);
                Map map6 = map3;
                C6745p.m9054e(interfaceC4280i2, c25672c, i15, null, 0L, i11, 0, map6, c25613qMo31819i, (i16 & 910) | (458752 & (i16 << 6)) | (29360128 & (i16 << 3)), 88);
                map3 = map6;
                c25613q = c25613qMo31819i;
                if (interfaceC21222a3 != null) {
                    interfaceC21222a3.invoke();
                    Unit unit2 = Unit.f64582a;
                }
                c25613q.m31917Y(false);
                z15 = z13;
            }
            interfaceC21222a4 = interfaceC21222a3;
            z16 = z15;
            map4 = map3;
        } else {
            if (i19 != 0) {
                interfaceC4280i2 = InterfaceC4280i.a.f14547a;
            }
            if (i20 != 0) {
                z11 = true;
            } else {
                z11 = z10;
            }
            if (i21 != 0) {
                map3 = C10086y.f36820a;
            } else {
                map3 = map2;
            }
            if (i23 != 0) {
                interfaceC21222a3 = null;
            } else {
                interfaceC21222a3 = interfaceC21222a2;
            }
            c25613qMo31819i.mo31810P(1898888964);
            i17 = i16 & 112;
            if (i17 == 32) {
                z12 = true;
            } else {
                z12 = false;
            }
            objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a3 = InterfaceC25604n.a.f87992a;
            if (z12) {
                bVar = new C25672c.b();
                if (rationale.length() > 0) {
                    it = map3.entrySet().iterator();
                    while (it.hasNext()) {
                        C9618M0.m13979a(bVar, (String) ((Map.Entry) it.next()).getKey());
                        bVar.m32018c(" ");
                        z11 = z11;
                    }
                    z13 = z11;
                    bVar.m32018c(rationale);
                } else {
                    z13 = z11;
                }
                objMo31795A = bVar.m32024i();
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                bVar = new C25672c.b();
                if (rationale.length() > 0) {
                    it = map3.entrySet().iterator();
                    while (it.hasNext()) {
                        C9618M0.m13979a(bVar, (String) ((Map.Entry) it.next()).getKey());
                        bVar.m32018c(" ");
                        z11 = z11;
                    }
                    z13 = z11;
                    bVar.m32018c(rationale);
                } else {
                    z13 = z11;
                }
                objMo31795A = bVar.m32024i();
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25672c = (C25672c) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(1898901899);
            if (i17 == 32) {
                z14 = true;
            } else {
                z14 = false;
            }
            objMo31795A2 = c25613qMo31819i.mo31795A();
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
                objMo31795A2 = sb2.toString();
                c25613qMo31819i.mo31830t(objMo31795A2);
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
                objMo31795A2 = sb2.toString();
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            str = (String) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            C19981l.m26522d(str);
            i18 = a.f77070a[animationType.ordinal()];
            if (i18 == 1) {
                z15 = z13;
                c25613q = c25613qMo31819i;
                c25613q.mo31810P(-1263108136);
                C6745p.m9052c(interfaceC4280i2, c25672c, i10, i11, z15, null, map3, c25613q, (i16 & 8078) | ((i16 >> 3) & 57344) | (3670016 & i16));
                c25613q.m31917Y(false);
            } else if (i18 == 2) {
                c25613q = c25613qMo31819i;
                c25613q.mo31810P(-1262751140);
                boolean z19 = z13;
                C6745p.m9051b(interfaceC4280i2, str, i10, i11, 0.0f, z19, map3, interfaceC21222a3, c25613q, i16 & 268377998);
                z15 = z19;
                c25613q.m31917Y(false);
            } else {
                if (i18 != 3) {
                    throw C2444A.m3845a(1898916175, c25613qMo31819i, false);
                }
                c25613qMo31819i.mo31810P(-1262278886);
                Map map7 = map3;
                C6745p.m9054e(interfaceC4280i2, c25672c, i15, null, 0L, i11, 0, map7, c25613qMo31819i, (i16 & 910) | (458752 & (i16 << 6)) | (29360128 & (i16 << 3)), 88);
                map3 = map7;
                c25613q = c25613qMo31819i;
                if (interfaceC21222a3 != null) {
                    interfaceC21222a3.invoke();
                    Unit unit3 = Unit.f64582a;
                }
                c25613q.m31917Y(false);
                z15 = z13;
            }
            interfaceC21222a4 = interfaceC21222a3;
            z16 = z15;
            map4 = map3;
        }
        interfaceC4280i3 = interfaceC4280i2;
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: s7.F
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i12 | 1);
                    InterfaceC21222a interfaceC21222a5 = interfaceC21222a4;
                    C23089G.m29394a(interfaceC4280i3, rationale, i10, i11, animationType, z16, map4, interfaceC21222a5, (InterfaceC25604n) obj, iM16738m, i13);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final C9615L0 m29395b(InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31810P(-1950161901);
        C25665X c25665xM24823d = ((C9922g) interfaceC25604n.mo31835y(C5068n.f17226e)).f36258l.m24823d(interfaceC25604n);
        InterfaceC4280i modifier = C5540J0.m8136a(C5589f1.m8195f(InterfaceC4280i.a.f14547a, C23091I.f77073a), 1.0f, false);
        C19981l.m26525g(modifier, "modifier");
        interfaceC25604n.mo31810P(-1637745653);
        long j10 = C7017y.f23608e;
        long j11 = c25665xM24823d.f88249a.f88199b;
        C9615L0 c9615l0 = new C9615L0(new C25643A(4, j11, j11), C1853i.m3073c(-1324223330, true, new C23090H(j10, modifier), interfaceC25604n));
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31804J();
        return c9615l0;
    }
}
