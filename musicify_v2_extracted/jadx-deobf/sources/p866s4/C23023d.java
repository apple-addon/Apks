package p866s4;

import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.io.IOException;
import java.math.RoundingMode;
import p047C3.C0497K;
import p047C3.C0519d0;
import p047C3.C0550x;
import p150H.C1787a;
import p195J3.C2531w;
import p413Tf.EnumC6470l;
import p473Wf.C7480c;
import p512Yf.C7992b;
import p521Z3.C8172B;
import p521Z3.C8174D;
import p521Z3.C8175E;
import p521Z3.C8195i;
import p521Z3.C8196j;
import p521Z3.C8198l;
import p521Z3.C8212z;
import p521Z3.InterfaceC8176F;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8201o;
import p521Z3.InterfaceC8202p;
import p773n4.C20746k;
import p773n4.C20748m;
import p987z3.C25700A;
import p987z3.C25739r;
import p987z3.C25747z;

/* JADX INFO: renamed from: s4.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23023d implements InterfaceC8200n {

    /* JADX INFO: renamed from: a */
    public final long f76916a;

    /* JADX INFO: renamed from: b */
    public final C0497K f76917b;

    /* JADX INFO: renamed from: c */
    public final C8174D.a f76918c;

    /* JADX INFO: renamed from: d */
    public final C8212z f76919d;

    /* JADX INFO: renamed from: e */
    public final C8172B f76920e;

    /* JADX INFO: renamed from: f */
    public final C8198l f76921f;

    /* JADX INFO: renamed from: g */
    public InterfaceC8202p f76922g;

    /* JADX INFO: renamed from: h */
    public InterfaceC8183M f76923h;

    /* JADX INFO: renamed from: i */
    public InterfaceC8183M f76924i;

    /* JADX INFO: renamed from: j */
    public int f76925j;

    /* JADX INFO: renamed from: k */
    public C25747z f76926k;

    /* JADX INFO: renamed from: l */
    public C25747z f76927l;

    /* JADX INFO: renamed from: m */
    public long f76928m;

    /* JADX INFO: renamed from: n */
    public long f76929n;

    /* JADX INFO: renamed from: o */
    public long f76930o;

    /* JADX INFO: renamed from: p */
    public long f76931p;

    /* JADX INFO: renamed from: q */
    public int f76932q;

    /* JADX INFO: renamed from: r */
    public InterfaceC23025f f76933r;

    /* JADX INFO: renamed from: s */
    public boolean f76934s;

    /* JADX INFO: renamed from: t */
    public boolean f76935t;

    /* JADX INFO: renamed from: u */
    public long f76936u;

    public C23023d() {
        this(0);
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: a */
    public final void mo2597a(InterfaceC8202p interfaceC8202p) {
        this.f76922g = interfaceC8202p;
        InterfaceC8183M interfaceC8183MTrack = interfaceC8202p.track(0, 1);
        this.f76923h = interfaceC8183MTrack;
        this.f76924i = interfaceC8183MTrack;
        this.f76922g.endTracks();
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: b */
    public final boolean mo2598b(InterfaceC8201o interfaceC8201o) throws IOException {
        return m29355h((C8196j) interfaceC8201o, true);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0231 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:105:0x023b  */
    /* JADX WARN: Code duplicated, block: B:106:0x0246  */
    /* JADX WARN: Code duplicated, block: B:109:0x025d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0261  */
    /* JADX WARN: Code duplicated, block: B:113:0x0265  */
    /* JADX WARN: Code duplicated, block: B:118:0x027b  */
    /* JADX WARN: Code duplicated, block: B:119:0x027f  */
    /* JADX WARN: Code duplicated, block: B:11:0x004c  */
    /* JADX WARN: Code duplicated, block: B:121:0x0283  */
    /* JADX WARN: Code duplicated, block: B:127:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:129:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:133:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:137:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:139:0x02db  */
    /* JADX WARN: Code duplicated, block: B:13:0x0050  */
    /* JADX WARN: Code duplicated, block: B:141:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:143:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:147:0x0321  */
    /* JADX WARN: Code duplicated, block: B:148:0x0325  */
    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    /* JADX WARN: Code duplicated, block: B:150:0x0333  */
    /* JADX WARN: Code duplicated, block: B:152:0x033f  */
    /* JADX WARN: Code duplicated, block: B:155:0x034c  */
    /* JADX WARN: Code duplicated, block: B:158:0x0351 A[LOOP:0: B:149:0x0331->B:158:0x0351, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:163:0x035d  */
    /* JADX WARN: Code duplicated, block: B:165:0x0363  */
    /* JADX WARN: Code duplicated, block: B:167:0x0371  */
    /* JADX WARN: Code duplicated, block: B:170:0x0385  */
    /* JADX WARN: Code duplicated, block: B:173:0x038a A[LOOP:1: B:164:0x0361->B:173:0x038a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:177:0x0395  */
    /* JADX WARN: Code duplicated, block: B:178:0x0399  */
    /* JADX WARN: Code duplicated, block: B:17:0x0057  */
    /* JADX WARN: Code duplicated, block: B:181:0x03bf A[LOOP:2: B:180:0x03bd->B:181:0x03bf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:185:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:186:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:188:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:189:0x0402 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:191:0x0405  */
    /* JADX WARN: Code duplicated, block: B:194:0x040b  */
    /* JADX WARN: Code duplicated, block: B:195:0x0437  */
    /* JADX WARN: Code duplicated, block: B:198:0x0440  */
    /* JADX WARN: Code duplicated, block: B:201:0x0448  */
    /* JADX WARN: Code duplicated, block: B:205:0x045e  */
    /* JADX WARN: Code duplicated, block: B:207:0x0462  */
    /* JADX WARN: Code duplicated, block: B:208:0x0467  */
    /* JADX WARN: Code duplicated, block: B:20:0x006f  */
    /* JADX WARN: Code duplicated, block: B:211:0x049f  */
    /* JADX WARN: Code duplicated, block: B:213:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:215:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:217:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:220:0x04da  */
    /* JADX WARN: Code duplicated, block: B:223:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:235:0x0543  */
    /* JADX WARN: Code duplicated, block: B:242:0x056c  */
    /* JADX WARN: Code duplicated, block: B:243:0x056f  */
    /* JADX WARN: Code duplicated, block: B:246:0x0577  */
    /* JADX WARN: Code duplicated, block: B:24:0x007b  */
    /* JADX WARN: Code duplicated, block: B:258:0x0356 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x0358 A[EDGE_INSN: B:259:0x0358->B:160:0x0358 BREAK  A[LOOP:0: B:149:0x0331->B:158:0x0351], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:0x038f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x0391 A[EDGE_INSN: B:261:0x0391->B:175:0x0391 BREAK  A[LOOP:1: B:164:0x0361->B:173:0x038a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x013c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x0118 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0081  */
    /* JADX WARN: Code duplicated, block: B:28:0x008a  */
    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0097  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:43:0x010f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0112  */
    /* JADX WARN: Code duplicated, block: B:47:0x0115  */
    /* JADX WARN: Code duplicated, block: B:50:0x011b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0120  */
    /* JADX WARN: Code duplicated, block: B:52:0x0125  */
    /* JADX WARN: Code duplicated, block: B:53:0x012a  */
    /* JADX WARN: Code duplicated, block: B:62:0x015e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0196  */
    /* JADX WARN: Code duplicated, block: B:69:0x019d  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b7 A[LOOP:4: B:78:0x01b5->B:79:0x01b7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:84:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:87:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:89:0x01fa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:93:0x0202  */
    /* JADX WARN: Code duplicated, block: B:95:0x0218  */
    /* JADX WARN: Code duplicated, block: B:98:0x022c  */
    /* JADX WARN: Code duplicated, block: B:9:0x002d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [int] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r1v3, types: [C3.K] */
    /* JADX WARN: Type inference failed for: r1v87 */
    /* JADX WARN: Type inference failed for: r1v88 */
    /* JADX WARN: Type inference failed for: r1v89 */
    /* JADX WARN: Type inference failed for: r1v90 */
    /* JADX WARN: Type inference failed for: r2v18, types: [Z3.j] */
    /* JADX WARN: Type inference failed for: r52v0, types: [s4.d] */
    /* JADX WARN: Type inference failed for: r7v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: c */
    public final int mo2599c(InterfaceC8201o interfaceC8201o, C8175E c8175e) throws Throwable {
        C8174D.a aVar;
        Throwable th2;
        byte b10;
        ?? r13;
        long j10;
        C0497K c0497k;
        boolean z10;
        long j11;
        long j12;
        long j13;
        long j14;
        ?? r10;
        ?? r11;
        int iMo7218a;
        int i10;
        ?? r12;
        int iM894m;
        C0497K c0497k2;
        int i11;
        int iM894m2;
        C8212z c8212z;
        C0497K c0497k3;
        int iM894m3;
        int iM874E;
        long jMin;
        long[] jArr;
        C23024e c23024e;
        int i12;
        int i13;
        long j15;
        int i14;
        int i15;
        int i16;
        int i17;
        C25747z c25747z;
        long j16;
        long j17;
        long jM975T;
        long j18;
        long j19;
        InterfaceC23025f c23020a;
        long jM975T2;
        float fIntBitsToFloat;
        C23024e.a aVarM29356a;
        C23024e.a aVarM29356a2;
        long[] jArr2;
        int i18;
        C25747z c25747z2;
        C8196j c8196j;
        long j20;
        EnumC6470l enumC6470l;
        C25747z.a[] aVarArr;
        int length;
        int i19;
        C25747z.a aVar2;
        C20746k c20746k;
        C25747z.a[] aVarArr2;
        int length2;
        int i20;
        C25747z.a aVar3;
        C20748m c20748m;
        char c10;
        long jM969N;
        int[] iArr;
        int length3;
        long[] jArr3;
        long[] jArr4;
        long j21;
        int i21;
        C23022c c23022c;
        C25747z.a aVar4;
        C25747z.a aVar5;
        C0497K c0497k4;
        boolean z11;
        InterfaceC23025f c23020a2;
        boolean z12;
        C0497K c0497k5;
        C25747z c25747zM32177b;
        C25739r.a aVar6;
        C25747z c25747z3;
        C8196j c8196j2;
        long j22;
        long j23;
        long jMax;
        int iM894m4;
        long jM975T3;
        int iM877H;
        int iM877H2;
        int iM877H3;
        long j24;
        long[] jArr5;
        long[] jArr6;
        int i22;
        long j25;
        int iM870A;
        C0497K c0497k6 = this.f76917b;
        C8174D.a aVar7 = this.f76918c;
        this.f76923h.getClass();
        int i23 = C0519d0.f1713a;
        if (this.f76925j == 0) {
            try {
                m29355h((C8196j) interfaceC8201o, false);
                j10 = 1000000;
                if (this.f76933r == null) {
                    th2 = null;
                    c0497k2 = new C0497K(aVar7.f28365c);
                    j12 = 0;
                    ((C8196j) interfaceC8201o).peekFully(c0497k2.f1631a, 0, aVar7.f28365c, false);
                    i11 = 21;
                    if ((aVar7.f28363a & 1) != 0) {
                        if (aVar7.f28367e != 1) {
                            i11 = 36;
                        }
                    } else if (aVar7.f28367e == 1) {
                        i11 = 13;
                    }
                    if (c0497k2.f1633c >= i11 + 4) {
                        c0497k2.m883N(i11);
                        iM894m2 = c0497k2.m894m();
                        if (iM894m2 != 1483304551 && iM894m2 != 1231971951) {
                            if (c0497k2.f1633c >= 40) {
                                c0497k2.m883N(36);
                                if (c0497k2.m894m() == 1447187017) {
                                    iM894m2 = 1447187017;
                                } else {
                                    iM894m2 = 0;
                                }
                            } else {
                                iM894m2 = 0;
                            }
                        }
                    } else if (c0497k2.f1633c >= 40) {
                        c0497k2.m883N(36);
                        if (c0497k2.m894m() == 1447187017) {
                            iM894m2 = 1447187017;
                        } else {
                            iM894m2 = 0;
                        }
                    } else {
                        iM894m2 = 0;
                    }
                    c8212z = this.f76919d;
                    if (iM894m2 == 1231971951) {
                        c0497k3 = c0497k6;
                        aVar = aVar7;
                        iM894m3 = c0497k2.m894m();
                        if ((iM894m3 & 1) != 0) {
                            iM874E = c0497k2.m874E();
                        } else {
                            iM874E = -1;
                        }
                        if ((iM894m3 & 2) != 0) {
                            jMin = c0497k2.m872C();
                        } else {
                            jMin = -1;
                        }
                        if ((iM894m3 & 4) == 4) {
                            jArr2 = new long[100];
                            for (i18 = 0; i18 < 100; i18++) {
                                jArr2[i18] = c0497k2.m870A();
                            }
                            jArr = jArr2;
                        } else {
                            jArr = null;
                        }
                        if ((iM894m3 & 8) != 0) {
                            c0497k2.m884O(4);
                        }
                        if (c0497k2.m885a() >= 24) {
                            c0497k2.m884O(11);
                            fIntBitsToFloat = Float.intBitsToFloat(c0497k2.m894m());
                            int iM877H4 = c0497k2.m877H();
                            int iM877H5 = c0497k2.m877H();
                            aVarM29356a = C23024e.a.m29356a(iM877H4);
                            aVarM29356a2 = C23024e.a.m29356a(iM877H5);
                            if (fIntBitsToFloat > 0.0f && aVarM29356a == null && aVarM29356a2 == null) {
                                c23024e = null;
                            } else {
                                c23024e = new C23024e(fIntBitsToFloat, aVarM29356a, aVarM29356a2);
                            }
                            c0497k2.m884O(2);
                            int iM873D = c0497k2.m873D();
                            i13 = (16773120 & iM873D) >> 12;
                            i12 = iM873D & 4095;
                        } else {
                            c23024e = null;
                            i12 = -1;
                            i13 = -1;
                        }
                        j15 = iM874E;
                        i14 = aVar.f28365c;
                        i15 = aVar.f28366d;
                        i16 = aVar.f28368f;
                        i17 = aVar.f28369g;
                        if ((c8212z.f28538a != -1 || c8212z.f28539b == -1) && i13 != -1 && i12 != -1) {
                            c8212z.f28538a = i13;
                            c8212z.f28539b = i12;
                        }
                        if (c23024e != null) {
                            c25747z = new C25747z(c23024e);
                        } else {
                            c25747z = null;
                        }
                        this.f76927l = c25747z;
                        C8196j c8196j3 = (C8196j) interfaceC8201o;
                        j16 = c8196j3.f28489d;
                        c8196j3.m10730h(i14, false);
                        j17 = c8196j3.f28488c;
                        if (iM894m2 == 1483304551) {
                            jM975T2 = (j15 != -1 || j15 == 0) ? -9223372036854775807L : C0519d0.m975T(i15, (j15 * ((long) i17)) - 1);
                            if (jM975T2 == C16311C.TIME_UNSET) {
                                c23020a = null;
                            } else {
                                if (jMin != -1 && j17 != -1 && j16 + jMin != j17) {
                                    long j26 = j17 - j16;
                                    StringBuilder sbM3021g = C1787a.m3021g(j26, "Data size mismatch between stream (", ") and Xing frame (");
                                    sbM3021g.append(jMin);
                                    sbM3021g.append("), using smaller value.");
                                    C0550x.m1061f(sbM3021g.toString());
                                    jMin = Math.min(jMin, j26);
                                }
                                c23020a = new C23027h(j16, i14, jM975T2, i16, jMin, jArr);
                            }
                        } else {
                            if (j15 != -1 || j15 == 0) {
                                jM975T = -9223372036854775807L;
                            } else {
                                jM975T = C0519d0.m975T(i15, (((long) i17) * j15) - 1);
                            }
                            if (jM975T != C16311C.TIME_UNSET) {
                                if (jMin != -1) {
                                    long j27 = j16 + jMin;
                                    j18 = jMin - ((long) i14);
                                    j19 = j27;
                                } else if (j17 != -1) {
                                    j18 = (j17 - j16) - ((long) i14);
                                    j19 = j17;
                                } else {
                                    c23020a = null;
                                }
                                long j28 = j18;
                                RoundingMode roundingMode = RoundingMode.HALF_UP;
                                c23020a = new C23020a(j19, j16 + ((long) i14), C7992b.m10449i1(C0519d0.m977V(j28, 8000000L, jM975T, roundingMode)), C7992b.m10449i1(C7480c.m9902b(j28, j15, roundingMode)), false, true);
                            } else {
                                c23020a = null;
                            }
                        }
                    } else if (iM894m2 != 1447187017) {
                        c8196j2 = (C8196j) interfaceC8201o;
                        j22 = c8196j2.f28489d;
                        c0497k2.m884O(6);
                        int iM894m5 = c0497k2.m894m();
                        j23 = j22 + ((long) aVar7.f28365c);
                        jMax = j23 + ((long) iM894m5);
                        iM894m4 = c0497k2.m894m();
                        if (iM894m4 <= 0) {
                            jM975T3 = C0519d0.m975T(aVar7.f28366d, (((long) iM894m4) * ((long) aVar7.f28369g)) - 1);
                            iM877H = c0497k2.m877H();
                            iM877H2 = c0497k2.m877H();
                            iM877H3 = c0497k2.m877H();
                            c0497k2.m884O(2);
                            aVar = aVar7;
                            j24 = j22 + ((long) aVar.f28365c);
                            jArr5 = new long[iM877H];
                            jArr6 = new long[iM877H];
                            i22 = 0;
                            while (true) {
                                if (i22 < iM877H) {
                                    c0497k3 = c0497k6;
                                    j25 = c8196j2.f28488c;
                                    if (j25 != -1 && j25 != jMax) {
                                        StringBuilder sbM3021g2 = C1787a.m3021g(j25, "VBRI data size mismatch: ", ", ");
                                        sbM3021g2.append(jMax);
                                        C0550x.m1062g(sbM3021g2.toString());
                                    }
                                    if (jMax != j24) {
                                        StringBuilder sbM3021g3 = C1787a.m3021g(jMax, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                        sbM3021g3.append(j24);
                                        sbM3021g3.append("\nSeeking will be inaccurate.");
                                        C0550x.m1062g(sbM3021g3.toString());
                                        jMax = Math.max(jMax, j24);
                                    }
                                    c23020a = new C23026g(jArr5, jArr6, jM975T3, j23, jMax, aVar.f28368f);
                                    break;
                                }
                                c0497k3 = c0497k6;
                                jArr5[i22] = (((long) i22) * jM975T3) / ((long) iM877H);
                                jArr6[i22] = j24;
                                if (iM877H3 != 1) {
                                    iM870A = c0497k2.m870A();
                                } else if (iM877H3 != 2) {
                                    iM870A = c0497k2.m877H();
                                } else if (iM877H3 != 3) {
                                    iM870A = c0497k2.m873D();
                                } else {
                                    if (iM877H3 != 4) {
                                        c23020a = null;
                                        break;
                                    }
                                    iM870A = c0497k2.m874E();
                                }
                                j24 += ((long) iM877H2) * ((long) iM870A);
                                i22++;
                                c0497k6 = c0497k3;
                            }
                        } else {
                            c23020a = null;
                            c0497k3 = c0497k6;
                            aVar = aVar7;
                        }
                        c8196j2.m10730h(aVar.f28365c, false);
                    } else if (iM894m2 != 1483304551) {
                        ((C8196j) interfaceC8201o).f28491f = 0;
                        c23020a = null;
                        c0497k3 = c0497k6;
                        aVar = aVar7;
                    } else {
                        c0497k3 = c0497k6;
                        aVar = aVar7;
                        iM894m3 = c0497k2.m894m();
                        if ((iM894m3 & 1) != 0) {
                            iM874E = c0497k2.m874E();
                        } else {
                            iM874E = -1;
                        }
                        if ((iM894m3 & 2) != 0) {
                            jMin = c0497k2.m872C();
                        } else {
                            jMin = -1;
                        }
                        if ((iM894m3 & 4) == 4) {
                            jArr2 = new long[100];
                            while (i18 < 100) {
                                jArr2[i18] = c0497k2.m870A();
                            }
                            jArr = jArr2;
                        } else {
                            jArr = null;
                        }
                        if ((iM894m3 & 8) != 0) {
                            c0497k2.m884O(4);
                        }
                        if (c0497k2.m885a() >= 24) {
                            c0497k2.m884O(11);
                            fIntBitsToFloat = Float.intBitsToFloat(c0497k2.m894m());
                            int iM877H6 = c0497k2.m877H();
                            int iM877H7 = c0497k2.m877H();
                            aVarM29356a = C23024e.a.m29356a(iM877H6);
                            aVarM29356a2 = C23024e.a.m29356a(iM877H7);
                            if (fIntBitsToFloat > 0.0f) {
                                c23024e = new C23024e(fIntBitsToFloat, aVarM29356a, aVarM29356a2);
                            } else {
                                c23024e = new C23024e(fIntBitsToFloat, aVarM29356a, aVarM29356a2);
                            }
                            c0497k2.m884O(2);
                            int iM873D2 = c0497k2.m873D();
                            i13 = (16773120 & iM873D2) >> 12;
                            i12 = iM873D2 & 4095;
                        } else {
                            c23024e = null;
                            i12 = -1;
                            i13 = -1;
                        }
                        j15 = iM874E;
                        i14 = aVar.f28365c;
                        i15 = aVar.f28366d;
                        i16 = aVar.f28368f;
                        i17 = aVar.f28369g;
                        if (c8212z.f28538a != -1) {
                            c8212z.f28538a = i13;
                            c8212z.f28539b = i12;
                        } else {
                            c8212z.f28538a = i13;
                            c8212z.f28539b = i12;
                        }
                        if (c23024e != null) {
                            c25747z = new C25747z(c23024e);
                        } else {
                            c25747z = null;
                        }
                        this.f76927l = c25747z;
                        C8196j c8196j4 = (C8196j) interfaceC8201o;
                        j16 = c8196j4.f28489d;
                        c8196j4.m10730h(i14, false);
                        j17 = c8196j4.f28488c;
                        if (iM894m2 == 1483304551) {
                            if (j15 != -1) {
                            }
                            if (jM975T2 == C16311C.TIME_UNSET) {
                                c23020a = null;
                            } else {
                                if (jMin != -1) {
                                    long j29 = j17 - j16;
                                    StringBuilder sbM3021g4 = C1787a.m3021g(j29, "Data size mismatch between stream (", ") and Xing frame (");
                                    sbM3021g4.append(jMin);
                                    sbM3021g4.append("), using smaller value.");
                                    C0550x.m1061f(sbM3021g4.toString());
                                    jMin = Math.min(jMin, j29);
                                }
                                c23020a = new C23027h(j16, i14, jM975T2, i16, jMin, jArr);
                            }
                        } else {
                            if (j15 != -1) {
                                jM975T = -9223372036854775807L;
                            } else {
                                jM975T = -9223372036854775807L;
                            }
                            if (jM975T != C16311C.TIME_UNSET) {
                                if (jMin != -1) {
                                    long j210 = j16 + jMin;
                                    j18 = jMin - ((long) i14);
                                    j19 = j210;
                                } else if (j17 != -1) {
                                    j18 = (j17 - j16) - ((long) i14);
                                    j19 = j17;
                                } else {
                                    c23020a = null;
                                }
                                long j211 = j18;
                                RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                                c23020a = new C23020a(j19, j16 + ((long) i14), C7992b.m10449i1(C0519d0.m977V(j211, 8000000L, jM975T, roundingMode2)), C7992b.m10449i1(C7480c.m9902b(j211, j15, roundingMode2)), false, true);
                            } else {
                                c23020a = null;
                            }
                        }
                    }
                    c25747z2 = this.f76926k;
                    c8196j = (C8196j) interfaceC8201o;
                    j20 = c8196j.f28489d;
                    if (c25747z2 == null) {
                        c23022c = null;
                    } else {
                        enumC6470l = EnumC6470l.ALWAYS_TRUE;
                        enumC6470l.getClass();
                        aVarArr = c25747z2.f89172a;
                        length = aVarArr.length;
                        i19 = 0;
                        while (true) {
                            if (i19 < length) {
                                aVar2 = null;
                                break;
                            }
                            aVar5 = aVarArr[i19];
                            if (C20746k.class.isAssignableFrom(aVar5.getClass())) {
                                aVar2 = (C25747z.a) C20746k.class.cast(aVar5);
                                if (!enumC6470l.apply(aVar2)) {
                                    aVar2 = null;
                                }
                            } else {
                                aVar2 = null;
                            }
                            if (aVar2 != null) {
                                break;
                            }
                            i19++;
                        }
                        c20746k = (C20746k) aVar2;
                        if (c20746k == null) {
                            c23022c = null;
                        } else {
                            aVarArr2 = c25747z2.f89172a;
                            length2 = aVarArr2.length;
                            i20 = 0;
                            while (true) {
                                if (i20 < length2) {
                                    aVar3 = null;
                                    break;
                                }
                                aVar4 = aVarArr2[i20];
                                if (C20748m.class.isAssignableFrom(aVar4.getClass())) {
                                    aVar3 = (C25747z.a) C20748m.class.cast(aVar4);
                                    if (!((C20748m) aVar3).f67364a.equals("TLEN")) {
                                        aVar3 = null;
                                    }
                                } else {
                                    aVar3 = null;
                                }
                                if (aVar3 != null) {
                                    break;
                                }
                                i20++;
                            }
                            c20748m = (C20748m) aVar3;
                            if (c20748m == null) {
                                jM969N = -9223372036854775807L;
                                c10 = 0;
                            } else {
                                c10 = 0;
                                jM969N = C0519d0.m969N(Long.parseLong(c20748m.f67377c.get(0)));
                            }
                            iArr = c20746k.f67372e;
                            length3 = iArr.length;
                            int i24 = length3 + 1;
                            jArr3 = new long[i24];
                            jArr4 = new long[i24];
                            jArr3[c10] = j20;
                            jArr4[c10] = 0;
                            j21 = 0;
                            i21 = 1;
                            while (i21 <= length3) {
                                int i25 = i21 - 1;
                                long j30 = j20 + ((long) (c20746k.f67370c + iArr[i25]));
                                j21 += (long) (c20746k.f67371d + c20746k.f67373f[i25]);
                                jArr3[i21] = j30;
                                jArr4[i21] = j21;
                                i21++;
                                j20 = j30;
                            }
                            c23022c = new C23022c(jM969N, jArr3, jArr4);
                        }
                    }
                    if (this.f76934s) {
                        j11 = -9223372036854775807L;
                        c23020a2 = new InterfaceC23025f.a(C16311C.TIME_UNSET);
                        c0497k5 = c0497k3;
                        z12 = false;
                    } else {
                        j11 = -9223372036854775807L;
                        if (c23022c != null) {
                            c23020a = c23022c;
                        } else if (c23020a == null) {
                            c23020a = null;
                        }
                        c0497k4 = c0497k3;
                        if (c23020a == null) {
                            c8196j.peekFully(c0497k4.f1631a, 0, 4, false);
                            c0497k4.m883N(0);
                            aVar.m10695a(c0497k4.m894m());
                            c23020a2 = new C23020a(c8196j.f28488c, c8196j.f28489d, aVar.f28368f, aVar.f28365c, false, true);
                            z11 = false;
                        } else {
                            z11 = false;
                            c23020a2 = c23020a;
                        }
                        if (!c23020a2.isSeekable()) {
                            boolean z13 = c23020a2 instanceof C23020a;
                        }
                        if (!c23020a2.isSeekable()) {
                            boolean z14 = c23020a2 instanceof C23020a;
                        }
                        this.f76923h.mo10697g(c23020a2.getDurationUs());
                        c0497k5 = c0497k4;
                        z12 = z11;
                    }
                    this.f76933r = c23020a2;
                    this.f76922g.mo5365b(c23020a2);
                    c25747zM32177b = this.f76926k;
                    if (c25747zM32177b != null) {
                        c25747z3 = this.f76927l;
                        if (c25747z3 != null) {
                            c25747zM32177b = c25747zM32177b.m32177b(c25747z3);
                        }
                    } else {
                        c25747zM32177b = this.f76927l;
                    }
                    aVar6 = new C25739r.a();
                    aVar6.f88892m = C25700A.m32069n(MimeTypes.AUDIO_MPEG);
                    aVar6.f88893n = C25700A.m32069n(aVar.f28364b);
                    aVar6.f88894o = 4096;
                    aVar6.f88864F = aVar.f28367e;
                    aVar6.f88865G = aVar.f28366d;
                    aVar6.f88867I = c8212z.f28538a;
                    aVar6.f88868J = c8212z.f28539b;
                    aVar6.f88890k = c25747zM32177b;
                    if (this.f76933r.mo29351b() != -2147483647) {
                        aVar6.f88887h = this.f76933r.mo29351b();
                    }
                    C2531w.m4039a(aVar6, this.f76924i);
                    this.f76930o = c8196j.f28489d;
                    r11 = c0497k5;
                    r10 = z12;
                } else {
                    c0497k = c0497k6;
                    aVar = aVar7;
                    z10 = false;
                    th2 = null;
                    j11 = C16311C.TIME_UNSET;
                    j12 = 0;
                    j13 = this.f76930o;
                    r11 = c0497k;
                    r10 = z10;
                    if (j13 != 0) {
                        j14 = ((C8196j) interfaceC8201o).f28489d;
                        r11 = c0497k;
                        r10 = z10;
                        if (j14 < j13) {
                            ((C8196j) interfaceC8201o).m10730h((int) (j13 - j14), false);
                            r11 = c0497k;
                            r10 = z10;
                        }
                    }
                }
                if (this.f76932q == 0) {
                    ((C8196j) interfaceC8201o).f28491f = r10;
                    r12 = (C8196j) interfaceC8201o;
                    if (m29354g(r12)) {
                        b10 = -1;
                        r13 = -1;
                    } else {
                        r11.m883N(r10);
                        iM894m = r11.m894m();
                        if (((-128000) & iM894m) == (((long) this.f76925j) & (-128000)) || C8174D.m10694a(iM894m) == -1) {
                            r12.m10730h(1, r10);
                            this.f76925j = r10;
                        } else {
                            aVar.m10695a(iM894m);
                            if (this.f76928m == j11) {
                                this.f76928m = this.f76933r.getTimeUs(r12.f28489d);
                                long j31 = this.f76916a;
                                if (j31 != j11) {
                                    this.f76928m = (j31 - this.f76933r.getTimeUs(j12)) + this.f76928m;
                                }
                            }
                            int i26 = aVar.f28365c;
                            this.f76932q = i26;
                            this.f76931p = r12.f28489d + ((long) i26);
                            InterfaceC23025f interfaceC23025f = this.f76933r;
                            if (interfaceC23025f instanceof C23021b) {
                                long j32 = ((this.f76929n + ((long) aVar.f28369g)) * 1000000) / ((long) aVar.f28366d);
                                ((C23021b) interfaceC23025f).getClass();
                                throw th2;
                            }
                            iMo7218a = this.f76924i.mo7218a(interfaceC8201o, this.f76932q, true);
                            if (iMo7218a == -1) {
                                b10 = -1;
                                r13 = -1;
                            } else {
                                i10 = this.f76932q - iMo7218a;
                                this.f76932q = i10;
                                if (i10 <= 0) {
                                    this.f76924i.mo5384e(((this.f76929n * 1000000) / ((long) aVar.f28366d)) + this.f76928m, 1, aVar.f28365c, 0, null);
                                    this.f76929n += (long) aVar.f28369g;
                                    this.f76932q = r10;
                                }
                            }
                        }
                        r13 = r10;
                        b10 = -1;
                    }
                } else {
                    iMo7218a = this.f76924i.mo7218a(interfaceC8201o, this.f76932q, true);
                    if (iMo7218a == -1) {
                        b10 = -1;
                        r13 = -1;
                    } else {
                        i10 = this.f76932q - iMo7218a;
                        this.f76932q = i10;
                        if (i10 <= 0) {
                            this.f76924i.mo5384e(((this.f76929n * 1000000) / ((long) aVar.f28366d)) + this.f76928m, 1, aVar.f28365c, 0, null);
                            this.f76929n += (long) aVar.f28369g;
                            this.f76932q = r10;
                        }
                        r13 = r10;
                        b10 = -1;
                    }
                }
            } catch (EOFException unused) {
                aVar = aVar7;
                th2 = null;
                b10 = -1;
                r13 = -1;
                j10 = 1000000;
            }
        } else {
            j10 = 1000000;
            if (this.f76933r == null) {
                th2 = null;
                c0497k2 = new C0497K(aVar7.f28365c);
                j12 = 0;
                ((C8196j) interfaceC8201o).peekFully(c0497k2.f1631a, 0, aVar7.f28365c, false);
                i11 = 21;
                if ((aVar7.f28363a & 1) != 0) {
                    if (aVar7.f28367e != 1) {
                        i11 = 36;
                    }
                } else if (aVar7.f28367e == 1) {
                    i11 = 13;
                }
                if (c0497k2.f1633c >= i11 + 4) {
                    c0497k2.m883N(i11);
                    iM894m2 = c0497k2.m894m();
                    if (iM894m2 != 1483304551) {
                        if (c0497k2.f1633c >= 40) {
                            c0497k2.m883N(36);
                            if (c0497k2.m894m() == 1447187017) {
                                iM894m2 = 1447187017;
                            } else {
                                iM894m2 = 0;
                            }
                        } else {
                            iM894m2 = 0;
                        }
                    }
                } else if (c0497k2.f1633c >= 40) {
                    c0497k2.m883N(36);
                    if (c0497k2.m894m() == 1447187017) {
                        iM894m2 = 1447187017;
                    } else {
                        iM894m2 = 0;
                    }
                } else {
                    iM894m2 = 0;
                }
                c8212z = this.f76919d;
                if (iM894m2 == 1231971951) {
                    c0497k3 = c0497k6;
                    aVar = aVar7;
                    iM894m3 = c0497k2.m894m();
                    if ((iM894m3 & 1) != 0) {
                        iM874E = c0497k2.m874E();
                    } else {
                        iM874E = -1;
                    }
                    if ((iM894m3 & 2) != 0) {
                        jMin = c0497k2.m872C();
                    } else {
                        jMin = -1;
                    }
                    if ((iM894m3 & 4) == 4) {
                        jArr2 = new long[100];
                        while (i18 < 100) {
                            jArr2[i18] = c0497k2.m870A();
                        }
                        jArr = jArr2;
                    } else {
                        jArr = null;
                    }
                    if ((iM894m3 & 8) != 0) {
                        c0497k2.m884O(4);
                    }
                    if (c0497k2.m885a() >= 24) {
                        c0497k2.m884O(11);
                        fIntBitsToFloat = Float.intBitsToFloat(c0497k2.m894m());
                        int iM877H8 = c0497k2.m877H();
                        int iM877H9 = c0497k2.m877H();
                        aVarM29356a = C23024e.a.m29356a(iM877H8);
                        aVarM29356a2 = C23024e.a.m29356a(iM877H9);
                        if (fIntBitsToFloat > 0.0f) {
                            c23024e = new C23024e(fIntBitsToFloat, aVarM29356a, aVarM29356a2);
                        } else {
                            c23024e = new C23024e(fIntBitsToFloat, aVarM29356a, aVarM29356a2);
                        }
                        c0497k2.m884O(2);
                        int iM873D3 = c0497k2.m873D();
                        i13 = (16773120 & iM873D3) >> 12;
                        i12 = iM873D3 & 4095;
                    } else {
                        c23024e = null;
                        i12 = -1;
                        i13 = -1;
                    }
                    j15 = iM874E;
                    i14 = aVar.f28365c;
                    i15 = aVar.f28366d;
                    i16 = aVar.f28368f;
                    i17 = aVar.f28369g;
                    if (c8212z.f28538a != -1) {
                        c8212z.f28538a = i13;
                        c8212z.f28539b = i12;
                    } else {
                        c8212z.f28538a = i13;
                        c8212z.f28539b = i12;
                    }
                    if (c23024e != null) {
                        c25747z = new C25747z(c23024e);
                    } else {
                        c25747z = null;
                    }
                    this.f76927l = c25747z;
                    C8196j c8196j5 = (C8196j) interfaceC8201o;
                    j16 = c8196j5.f28489d;
                    c8196j5.m10730h(i14, false);
                    j17 = c8196j5.f28488c;
                    if (iM894m2 == 1483304551) {
                        if (j15 != -1) {
                        }
                        if (jM975T2 == C16311C.TIME_UNSET) {
                            c23020a = null;
                        } else {
                            if (jMin != -1) {
                                long j212 = j17 - j16;
                                StringBuilder sbM3021g5 = C1787a.m3021g(j212, "Data size mismatch between stream (", ") and Xing frame (");
                                sbM3021g5.append(jMin);
                                sbM3021g5.append("), using smaller value.");
                                C0550x.m1061f(sbM3021g5.toString());
                                jMin = Math.min(jMin, j212);
                            }
                            c23020a = new C23027h(j16, i14, jM975T2, i16, jMin, jArr);
                        }
                    } else {
                        if (j15 != -1) {
                            jM975T = -9223372036854775807L;
                        } else {
                            jM975T = -9223372036854775807L;
                        }
                        if (jM975T != C16311C.TIME_UNSET) {
                            if (jMin != -1) {
                                long j213 = j16 + jMin;
                                j18 = jMin - ((long) i14);
                                j19 = j213;
                            } else if (j17 != -1) {
                                j18 = (j17 - j16) - ((long) i14);
                                j19 = j17;
                            } else {
                                c23020a = null;
                            }
                            long j214 = j18;
                            RoundingMode roundingMode3 = RoundingMode.HALF_UP;
                            c23020a = new C23020a(j19, j16 + ((long) i14), C7992b.m10449i1(C0519d0.m977V(j214, 8000000L, jM975T, roundingMode3)), C7992b.m10449i1(C7480c.m9902b(j214, j15, roundingMode3)), false, true);
                        } else {
                            c23020a = null;
                        }
                    }
                } else if (iM894m2 != 1447187017) {
                    c8196j2 = (C8196j) interfaceC8201o;
                    j22 = c8196j2.f28489d;
                    c0497k2.m884O(6);
                    int iM894m6 = c0497k2.m894m();
                    j23 = j22 + ((long) aVar7.f28365c);
                    jMax = j23 + ((long) iM894m6);
                    iM894m4 = c0497k2.m894m();
                    if (iM894m4 <= 0) {
                        jM975T3 = C0519d0.m975T(aVar7.f28366d, (((long) iM894m4) * ((long) aVar7.f28369g)) - 1);
                        iM877H = c0497k2.m877H();
                        iM877H2 = c0497k2.m877H();
                        iM877H3 = c0497k2.m877H();
                        c0497k2.m884O(2);
                        aVar = aVar7;
                        j24 = j22 + ((long) aVar.f28365c);
                        jArr5 = new long[iM877H];
                        jArr6 = new long[iM877H];
                        i22 = 0;
                        while (true) {
                            if (i22 < iM877H) {
                                c0497k3 = c0497k6;
                                j25 = c8196j2.f28488c;
                                if (j25 != -1) {
                                    StringBuilder sbM3021g6 = C1787a.m3021g(j25, "VBRI data size mismatch: ", ", ");
                                    sbM3021g6.append(jMax);
                                    C0550x.m1062g(sbM3021g6.toString());
                                }
                                if (jMax != j24) {
                                    StringBuilder sbM3021g7 = C1787a.m3021g(jMax, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                    sbM3021g7.append(j24);
                                    sbM3021g7.append("\nSeeking will be inaccurate.");
                                    C0550x.m1062g(sbM3021g7.toString());
                                    jMax = Math.max(jMax, j24);
                                }
                                c23020a = new C23026g(jArr5, jArr6, jM975T3, j23, jMax, aVar.f28368f);
                                break;
                            }
                            c0497k3 = c0497k6;
                            jArr5[i22] = (((long) i22) * jM975T3) / ((long) iM877H);
                            jArr6[i22] = j24;
                            if (iM877H3 != 1) {
                                iM870A = c0497k2.m870A();
                            } else if (iM877H3 != 2) {
                                iM870A = c0497k2.m877H();
                            } else if (iM877H3 != 3) {
                                iM870A = c0497k2.m873D();
                            } else {
                                if (iM877H3 != 4) {
                                    c23020a = null;
                                    break;
                                }
                                iM870A = c0497k2.m874E();
                            }
                            j24 += ((long) iM877H2) * ((long) iM870A);
                            i22++;
                            c0497k6 = c0497k3;
                        }
                    } else {
                        c23020a = null;
                        c0497k3 = c0497k6;
                        aVar = aVar7;
                    }
                    c8196j2.m10730h(aVar.f28365c, false);
                } else if (iM894m2 != 1483304551) {
                    ((C8196j) interfaceC8201o).f28491f = 0;
                    c23020a = null;
                    c0497k3 = c0497k6;
                    aVar = aVar7;
                } else {
                    c0497k3 = c0497k6;
                    aVar = aVar7;
                    iM894m3 = c0497k2.m894m();
                    if ((iM894m3 & 1) != 0) {
                        iM874E = c0497k2.m874E();
                    } else {
                        iM874E = -1;
                    }
                    if ((iM894m3 & 2) != 0) {
                        jMin = c0497k2.m872C();
                    } else {
                        jMin = -1;
                    }
                    if ((iM894m3 & 4) == 4) {
                        jArr2 = new long[100];
                        while (i18 < 100) {
                            jArr2[i18] = c0497k2.m870A();
                        }
                        jArr = jArr2;
                    } else {
                        jArr = null;
                    }
                    if ((iM894m3 & 8) != 0) {
                        c0497k2.m884O(4);
                    }
                    if (c0497k2.m885a() >= 24) {
                        c0497k2.m884O(11);
                        fIntBitsToFloat = Float.intBitsToFloat(c0497k2.m894m());
                        int iM877H10 = c0497k2.m877H();
                        int iM877H11 = c0497k2.m877H();
                        aVarM29356a = C23024e.a.m29356a(iM877H10);
                        aVarM29356a2 = C23024e.a.m29356a(iM877H11);
                        if (fIntBitsToFloat > 0.0f) {
                            c23024e = new C23024e(fIntBitsToFloat, aVarM29356a, aVarM29356a2);
                        } else {
                            c23024e = new C23024e(fIntBitsToFloat, aVarM29356a, aVarM29356a2);
                        }
                        c0497k2.m884O(2);
                        int iM873D4 = c0497k2.m873D();
                        i13 = (16773120 & iM873D4) >> 12;
                        i12 = iM873D4 & 4095;
                    } else {
                        c23024e = null;
                        i12 = -1;
                        i13 = -1;
                    }
                    j15 = iM874E;
                    i14 = aVar.f28365c;
                    i15 = aVar.f28366d;
                    i16 = aVar.f28368f;
                    i17 = aVar.f28369g;
                    if (c8212z.f28538a != -1) {
                        c8212z.f28538a = i13;
                        c8212z.f28539b = i12;
                    } else {
                        c8212z.f28538a = i13;
                        c8212z.f28539b = i12;
                    }
                    if (c23024e != null) {
                        c25747z = new C25747z(c23024e);
                    } else {
                        c25747z = null;
                    }
                    this.f76927l = c25747z;
                    C8196j c8196j6 = (C8196j) interfaceC8201o;
                    j16 = c8196j6.f28489d;
                    c8196j6.m10730h(i14, false);
                    j17 = c8196j6.f28488c;
                    if (iM894m2 == 1483304551) {
                        if (j15 != -1) {
                        }
                        if (jM975T2 == C16311C.TIME_UNSET) {
                            c23020a = null;
                        } else {
                            if (jMin != -1) {
                                long j215 = j17 - j16;
                                StringBuilder sbM3021g8 = C1787a.m3021g(j215, "Data size mismatch between stream (", ") and Xing frame (");
                                sbM3021g8.append(jMin);
                                sbM3021g8.append("), using smaller value.");
                                C0550x.m1061f(sbM3021g8.toString());
                                jMin = Math.min(jMin, j215);
                            }
                            c23020a = new C23027h(j16, i14, jM975T2, i16, jMin, jArr);
                        }
                    } else {
                        if (j15 != -1) {
                            jM975T = -9223372036854775807L;
                        } else {
                            jM975T = -9223372036854775807L;
                        }
                        if (jM975T != C16311C.TIME_UNSET) {
                            if (jMin != -1) {
                                long j216 = j16 + jMin;
                                j18 = jMin - ((long) i14);
                                j19 = j216;
                            } else if (j17 != -1) {
                                j18 = (j17 - j16) - ((long) i14);
                                j19 = j17;
                            } else {
                                c23020a = null;
                            }
                            long j217 = j18;
                            RoundingMode roundingMode4 = RoundingMode.HALF_UP;
                            c23020a = new C23020a(j19, j16 + ((long) i14), C7992b.m10449i1(C0519d0.m977V(j217, 8000000L, jM975T, roundingMode4)), C7992b.m10449i1(C7480c.m9902b(j217, j15, roundingMode4)), false, true);
                        } else {
                            c23020a = null;
                        }
                    }
                }
                c25747z2 = this.f76926k;
                c8196j = (C8196j) interfaceC8201o;
                j20 = c8196j.f28489d;
                if (c25747z2 == null) {
                    c23022c = null;
                } else {
                    enumC6470l = EnumC6470l.ALWAYS_TRUE;
                    enumC6470l.getClass();
                    aVarArr = c25747z2.f89172a;
                    length = aVarArr.length;
                    i19 = 0;
                    while (true) {
                        if (i19 < length) {
                            aVar2 = null;
                            break;
                        }
                        aVar5 = aVarArr[i19];
                        if (C20746k.class.isAssignableFrom(aVar5.getClass())) {
                            aVar2 = (C25747z.a) C20746k.class.cast(aVar5);
                            if (!enumC6470l.apply(aVar2)) {
                                aVar2 = null;
                            }
                        } else {
                            aVar2 = null;
                        }
                        if (aVar2 != null) {
                            break;
                            break;
                        }
                        i19++;
                    }
                    c20746k = (C20746k) aVar2;
                    if (c20746k == null) {
                        c23022c = null;
                    } else {
                        aVarArr2 = c25747z2.f89172a;
                        length2 = aVarArr2.length;
                        i20 = 0;
                        while (true) {
                            if (i20 < length2) {
                                aVar3 = null;
                                break;
                            }
                            aVar4 = aVarArr2[i20];
                            if (C20748m.class.isAssignableFrom(aVar4.getClass())) {
                                aVar3 = (C25747z.a) C20748m.class.cast(aVar4);
                                if (!((C20748m) aVar3).f67364a.equals("TLEN")) {
                                    aVar3 = null;
                                }
                            } else {
                                aVar3 = null;
                            }
                            if (aVar3 != null) {
                                break;
                                break;
                            }
                            i20++;
                        }
                        c20748m = (C20748m) aVar3;
                        if (c20748m == null) {
                            jM969N = -9223372036854775807L;
                            c10 = 0;
                        } else {
                            c10 = 0;
                            jM969N = C0519d0.m969N(Long.parseLong(c20748m.f67377c.get(0)));
                        }
                        iArr = c20746k.f67372e;
                        length3 = iArr.length;
                        int i27 = length3 + 1;
                        jArr3 = new long[i27];
                        jArr4 = new long[i27];
                        jArr3[c10] = j20;
                        jArr4[c10] = 0;
                        j21 = 0;
                        i21 = 1;
                        while (i21 <= length3) {
                            int i28 = i21 - 1;
                            long j33 = j20 + ((long) (c20746k.f67370c + iArr[i28]));
                            j21 += (long) (c20746k.f67371d + c20746k.f67373f[i28]);
                            jArr3[i21] = j33;
                            jArr4[i21] = j21;
                            i21++;
                            j20 = j33;
                        }
                        c23022c = new C23022c(jM969N, jArr3, jArr4);
                    }
                }
                if (this.f76934s) {
                    j11 = -9223372036854775807L;
                    c23020a2 = new InterfaceC23025f.a(C16311C.TIME_UNSET);
                    c0497k5 = c0497k3;
                    z12 = false;
                } else {
                    j11 = -9223372036854775807L;
                    if (c23022c != null) {
                        c23020a = c23022c;
                    } else if (c23020a == null) {
                        c23020a = null;
                    }
                    c0497k4 = c0497k3;
                    if (c23020a == null) {
                        c8196j.peekFully(c0497k4.f1631a, 0, 4, false);
                        c0497k4.m883N(0);
                        aVar.m10695a(c0497k4.m894m());
                        c23020a2 = new C23020a(c8196j.f28488c, c8196j.f28489d, aVar.f28368f, aVar.f28365c, false, true);
                        z11 = false;
                    } else {
                        z11 = false;
                        c23020a2 = c23020a;
                    }
                    if (!c23020a2.isSeekable()) {
                        boolean z15 = c23020a2 instanceof C23020a;
                    }
                    if (!c23020a2.isSeekable()) {
                        boolean z16 = c23020a2 instanceof C23020a;
                    }
                    this.f76923h.mo10697g(c23020a2.getDurationUs());
                    c0497k5 = c0497k4;
                    z12 = z11;
                }
                this.f76933r = c23020a2;
                this.f76922g.mo5365b(c23020a2);
                c25747zM32177b = this.f76926k;
                if (c25747zM32177b != null) {
                    c25747z3 = this.f76927l;
                    if (c25747z3 != null) {
                        c25747zM32177b = c25747zM32177b.m32177b(c25747z3);
                    }
                } else {
                    c25747zM32177b = this.f76927l;
                }
                aVar6 = new C25739r.a();
                aVar6.f88892m = C25700A.m32069n(MimeTypes.AUDIO_MPEG);
                aVar6.f88893n = C25700A.m32069n(aVar.f28364b);
                aVar6.f88894o = 4096;
                aVar6.f88864F = aVar.f28367e;
                aVar6.f88865G = aVar.f28366d;
                aVar6.f88867I = c8212z.f28538a;
                aVar6.f88868J = c8212z.f28539b;
                aVar6.f88890k = c25747zM32177b;
                if (this.f76933r.mo29351b() != -2147483647) {
                    aVar6.f88887h = this.f76933r.mo29351b();
                }
                C2531w.m4039a(aVar6, this.f76924i);
                this.f76930o = c8196j.f28489d;
                r11 = c0497k5;
                r10 = z12;
            } else {
                c0497k = c0497k6;
                aVar = aVar7;
                z10 = false;
                th2 = null;
                j11 = C16311C.TIME_UNSET;
                j12 = 0;
                j13 = this.f76930o;
                r11 = c0497k;
                r10 = z10;
                if (j13 != 0) {
                    j14 = ((C8196j) interfaceC8201o).f28489d;
                    r11 = c0497k;
                    r10 = z10;
                    if (j14 < j13) {
                        ((C8196j) interfaceC8201o).m10730h((int) (j13 - j14), false);
                        r11 = c0497k;
                        r10 = z10;
                    }
                }
            }
            if (this.f76932q == 0) {
                ((C8196j) interfaceC8201o).f28491f = r10;
                r12 = (C8196j) interfaceC8201o;
                if (m29354g(r12)) {
                    b10 = -1;
                    r13 = -1;
                } else {
                    r11.m883N(r10);
                    iM894m = r11.m894m();
                    if (((-128000) & iM894m) == (((long) this.f76925j) & (-128000))) {
                    }
                    r12.m10730h(1, r10);
                    this.f76925j = r10;
                    r13 = r10;
                    b10 = -1;
                }
            } else {
                iMo7218a = this.f76924i.mo7218a(interfaceC8201o, this.f76932q, true);
                if (iMo7218a == -1) {
                    b10 = -1;
                    r13 = -1;
                } else {
                    i10 = this.f76932q - iMo7218a;
                    this.f76932q = i10;
                    if (i10 <= 0) {
                        this.f76924i.mo5384e(((this.f76929n * 1000000) / ((long) aVar.f28366d)) + this.f76928m, 1, aVar.f28365c, 0, null);
                        this.f76929n += (long) aVar.f28369g;
                        this.f76932q = r10;
                    }
                    r13 = r10;
                    b10 = -1;
                }
            }
        }
        if (r13 == b10) {
            InterfaceC23025f interfaceC23025f2 = this.f76933r;
            if (interfaceC23025f2 instanceof C23021b) {
                if (interfaceC23025f2.getDurationUs() != ((this.f76929n * j10) / ((long) aVar.f28366d)) + this.f76928m) {
                    ((C23021b) this.f76933r).getClass();
                    throw th2;
                }
            }
        }
        return r13;
    }

    /* JADX INFO: renamed from: f */
    public final void m29353f() {
        InterfaceC8176F interfaceC8176F = this.f76933r;
        if ((interfaceC8176F instanceof C23020a) && ((C8195i) interfaceC8176F).isSeekable()) {
            long j10 = this.f76931p;
            if (j10 == -1 || j10 == this.f76933r.getDataEndPosition()) {
                return;
            }
            C23020a c23020a = (C23020a) this.f76933r;
            this.f76933r = new C23020a(this.f76931p, c23020a.f76908i, c23020a.f76909j, c23020a.f76910k, c23020a.f76911l, false);
            InterfaceC8202p interfaceC8202p = this.f76922g;
            interfaceC8202p.getClass();
            interfaceC8202p.mo5365b(this.f76933r);
            InterfaceC8183M interfaceC8183M = this.f76923h;
            interfaceC8183M.getClass();
            interfaceC8183M.mo10697g(this.f76933r.getDurationUs());
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m29354g(C8196j c8196j) throws IOException {
        InterfaceC23025f interfaceC23025f = this.f76933r;
        if (interfaceC23025f != null) {
            long dataEndPosition = interfaceC23025f.getDataEndPosition();
            if (dataEndPosition == -1 || c8196j.getPeekPosition() <= dataEndPosition - 4) {
            }
            return true;
        }
        try {
            return !c8196j.peekFully(this.f76917b.f1631a, 0, 4, true);
        } catch (EOFException unused) {
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m29355h(C8196j c8196j, boolean z10) throws Throwable {
        int peekPosition;
        int i10;
        int iM10694a;
        c8196j.f28491f = 0;
        if (c8196j.f28489d == 0) {
            C25747z c25747zM10693a = this.f76920e.m10693a(c8196j, null, 131072);
            this.f76926k = c25747zM10693a;
            if (c25747zM10693a != null) {
                this.f76919d.m10751b(c25747zM10693a);
            }
            peekPosition = (int) c8196j.getPeekPosition();
            if (!z10) {
                c8196j.m10730h(peekPosition, false);
            }
            i10 = 0;
        } else {
            peekPosition = 0;
            i10 = 0;
        }
        int i11 = i10;
        int i12 = i11;
        while (true) {
            if (m29354g(c8196j)) {
                if (i11 > 0) {
                    break;
                }
                m29353f();
                throw new EOFException();
            }
            C0497K c0497k = this.f76917b;
            c0497k.m883N(0);
            int iM894m = c0497k.m894m();
            if ((i10 == 0 || ((-128000) & iM894m) == (((long) i10) & (-128000))) && (iM10694a = C8174D.m10694a(iM894m)) != -1) {
                i11++;
                if (i11 != 1) {
                    if (i11 == 4) {
                        break;
                    }
                } else {
                    this.f76918c.m10695a(iM894m);
                    i10 = iM894m;
                }
                c8196j.m10725c(iM10694a - 4, false);
            } else {
                int i13 = i12 + 1;
                if (i12 == 131072) {
                    if (z10) {
                        return false;
                    }
                    m29353f();
                    throw new EOFException();
                }
                if (z10) {
                    c8196j.f28491f = 0;
                    c8196j.m10725c(peekPosition + i13, false);
                } else {
                    c8196j.m10730h(1, false);
                }
                i11 = 0;
                i12 = i13;
                i10 = 0;
            }
        }
        if (z10) {
            c8196j.m10730h(peekPosition + i12, false);
        } else {
            c8196j.f28491f = 0;
        }
        this.f76925j = i10;
        return true;
    }

    @Override // p521Z3.InterfaceC8200n
    public final void seek(long j10, long j11) {
        this.f76925j = 0;
        this.f76928m = C16311C.TIME_UNSET;
        this.f76929n = 0L;
        this.f76932q = 0;
        this.f76931p = -1L;
        this.f76936u = j11;
        InterfaceC23025f interfaceC23025f = this.f76933r;
        if (interfaceC23025f instanceof C23021b) {
            ((C23021b) interfaceC23025f).getClass();
            throw null;
        }
    }

    public C23023d(int i10) {
        this(C16311C.TIME_UNSET);
    }

    public C23023d(long j10) {
        this.f76916a = j10;
        this.f76917b = new C0497K(10);
        this.f76918c = new C8174D.a();
        this.f76919d = new C8212z();
        this.f76928m = C16311C.TIME_UNSET;
        this.f76920e = new C8172B();
        C8198l c8198l = new C8198l();
        this.f76921f = c8198l;
        this.f76924i = c8198l;
        this.f76931p = -1L;
    }

    @Override // p521Z3.InterfaceC8200n
    public final void release() {
    }
}
