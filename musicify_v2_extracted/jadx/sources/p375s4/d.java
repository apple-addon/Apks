package p375s4;

import C3.C1005x;
import C3.K;
import C3.d0;
import H.C1151a;
import J3.C1365w;
import Tf.l;
import Wf.c;
import Yf.b;
import Z3.B;
import Z3.C2801i;
import Z3.C2802j;
import Z3.C2804l;
import Z3.D;
import Z3.E;
import Z3.F;
import Z3.InterfaceC2806n;
import Z3.InterfaceC2807o;
import Z3.InterfaceC2808p;
import Z3.M;
import Z3.z;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.io.IOException;
import java.math.RoundingMode;
import p274n4.k;
import p274n4.m;
import p509z3.A;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f75189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f75190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D.a f75191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z f75192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final B f75193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C2804l f75194f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InterfaceC2808p f75195g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public M f75196h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public M f75197i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f75198j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p509z3.z f75199k;
    public p509z3.z l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f75200m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f75201n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f75202o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f75203p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f75204q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public f f75205r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f75206s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f75207t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f75208u;

    public d() {
        this(0);
    }

    @Override // Z3.InterfaceC2806n
    public final void a(InterfaceC2808p interfaceC2808p) {
        this.f75195g = interfaceC2808p;
        M mTrack = interfaceC2808p.track(0, 1);
        this.f75196h = mTrack;
        this.f75197i = mTrack;
        this.f75195g.endTracks();
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(InterfaceC2807o interfaceC2807o) throws IOException {
        return h((C2802j) interfaceC2807o, true);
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
    @Override // Z3.InterfaceC2806n
    public final int c(InterfaceC2807o interfaceC2807o, E e10) throws Throwable {
        D.a aVar;
        Throwable th2;
        byte b10;
        ?? r13;
        long j10;
        K k10;
        boolean z10;
        long j11;
        long j12;
        long j13;
        long j14;
        ?? r10;
        ?? r11;
        int iA;
        int i10;
        ?? r12;
        int iM;
        K k11;
        int i11;
        int iM2;
        z zVar;
        K k12;
        int iM3;
        int iE;
        long jMin;
        long[] jArr;
        e eVar;
        int i12;
        int i13;
        long j15;
        int i14;
        int i15;
        int i16;
        int i17;
        p509z3.z zVar2;
        long j16;
        long j17;
        long jT;
        long j18;
        long j19;
        f aVar2;
        long jT2;
        float fIntBitsToFloat;
        e.a aVarA;
        e.a aVarA2;
        long[] jArr2;
        int i18;
        p509z3.z zVar3;
        C2802j c2802j;
        long j20;
        l lVar;
        z3.z.a[] aVarArr;
        int length;
        int i19;
        z3.z.a aVar3;
        k kVar;
        z3.z.a[] aVarArr2;
        int length2;
        int i20;
        z3.z.a aVar4;
        m mVar;
        char c10;
        long jN;
        int[] iArr;
        int length3;
        long[] jArr3;
        long[] jArr4;
        long j21;
        int i21;
        c cVar;
        z3.z.a aVar5;
        z3.z.a aVar6;
        K k13;
        boolean z11;
        f aVar7;
        boolean z12;
        K k14;
        p509z3.z zVarB;
        r.a aVar8;
        p509z3.z zVar4;
        C2802j c2802j2;
        long j22;
        long j23;
        long jMax;
        int iM4;
        long jT3;
        int iH;
        int iH2;
        int iH3;
        long j24;
        long[] jArr5;
        long[] jArr6;
        int i22;
        long j25;
        int iA2;
        K k15 = this.f75190b;
        D.a aVar9 = this.f75191c;
        this.f75196h.getClass();
        int i23 = d0.f1720a;
        if (this.f75198j == 0) {
            try {
                h((C2802j) interfaceC2807o, false);
                j10 = 1000000;
                if (this.f75205r == null) {
                    th2 = null;
                    k11 = new K(aVar9.f27969c);
                    j12 = 0;
                    ((C2802j) interfaceC2807o).peekFully(k11.f1638a, 0, aVar9.f27969c, false);
                    i11 = 21;
                    if ((aVar9.f27967a & 1) != 0) {
                        if (aVar9.f27971e != 1) {
                            i11 = 36;
                        }
                    } else if (aVar9.f27971e == 1) {
                        i11 = 13;
                    }
                    if (k11.f1640c >= i11 + 4) {
                        k11.N(i11);
                        iM2 = k11.m();
                        if (iM2 != 1483304551 && iM2 != 1231971951) {
                            if (k11.f1640c >= 40) {
                                k11.N(36);
                                if (k11.m() == 1447187017) {
                                    iM2 = 1447187017;
                                } else {
                                    iM2 = 0;
                                }
                            } else {
                                iM2 = 0;
                            }
                        }
                    } else if (k11.f1640c >= 40) {
                        k11.N(36);
                        if (k11.m() == 1447187017) {
                            iM2 = 1447187017;
                        } else {
                            iM2 = 0;
                        }
                    } else {
                        iM2 = 0;
                    }
                    zVar = this.f75192d;
                    if (iM2 == 1231971951) {
                        k12 = k15;
                        aVar = aVar9;
                        iM3 = k11.m();
                        if ((iM3 & 1) != 0) {
                            iE = k11.E();
                        } else {
                            iE = -1;
                        }
                        if ((iM3 & 2) != 0) {
                            jMin = k11.C();
                        } else {
                            jMin = -1;
                        }
                        if ((iM3 & 4) == 4) {
                            jArr2 = new long[100];
                            for (i18 = 0; i18 < 100; i18++) {
                                jArr2[i18] = k11.A();
                            }
                            jArr = jArr2;
                        } else {
                            jArr = null;
                        }
                        if ((iM3 & 8) != 0) {
                            k11.O(4);
                        }
                        if (k11.a() >= 24) {
                            k11.O(11);
                            fIntBitsToFloat = Float.intBitsToFloat(k11.m());
                            int iH4 = k11.H();
                            int iH5 = k11.H();
                            aVarA = e.a.a(iH4);
                            aVarA2 = e.a.a(iH5);
                            if (fIntBitsToFloat > 0.0f && aVarA == null && aVarA2 == null) {
                                eVar = null;
                            } else {
                                eVar = new e(fIntBitsToFloat, aVarA, aVarA2);
                            }
                            k11.O(2);
                            int iD = k11.D();
                            i13 = (16773120 & iD) >> 12;
                            i12 = iD & 4095;
                        } else {
                            eVar = null;
                            i12 = -1;
                            i13 = -1;
                        }
                        j15 = iE;
                        i14 = aVar.f27969c;
                        i15 = aVar.f27970d;
                        i16 = aVar.f27972f;
                        i17 = aVar.f27973g;
                        if ((zVar.f28140a != -1 || zVar.f28141b == -1) && i13 != -1 && i12 != -1) {
                            zVar.f28140a = i13;
                            zVar.f28141b = i12;
                        }
                        if (eVar != null) {
                            zVar2 = new p509z3.z(eVar);
                        } else {
                            zVar2 = null;
                        }
                        this.l = zVar2;
                        C2802j c2802j3 = (C2802j) interfaceC2807o;
                        j16 = c2802j3.f28092d;
                        c2802j3.h(i14, false);
                        j17 = c2802j3.f28091c;
                        if (iM2 == 1483304551) {
                            jT2 = (j15 != -1 || j15 == 0) ? -9223372036854775807L : d0.T(i15, (j15 * ((long) i17)) - 1);
                            if (jT2 == C.TIME_UNSET) {
                                aVar2 = null;
                            } else {
                                if (jMin != -1 && j17 != -1 && j16 + jMin != j17) {
                                    long j26 = j17 - j16;
                                    StringBuilder sbG = C1151a.g(j26, "Data size mismatch between stream (", ") and Xing frame (");
                                    sbG.append(jMin);
                                    sbG.append("), using smaller value.");
                                    C1005x.f(sbG.toString());
                                    jMin = Math.min(jMin, j26);
                                }
                                aVar2 = new h(j16, i14, jT2, i16, jMin, jArr);
                            }
                        } else {
                            if (j15 != -1 || j15 == 0) {
                                jT = -9223372036854775807L;
                            } else {
                                jT = d0.T(i15, (((long) i17) * j15) - 1);
                            }
                            if (jT != C.TIME_UNSET) {
                                if (jMin != -1) {
                                    long j27 = j16 + jMin;
                                    j18 = jMin - ((long) i14);
                                    j19 = j27;
                                } else if (j17 != -1) {
                                    j18 = (j17 - j16) - ((long) i14);
                                    j19 = j17;
                                } else {
                                    aVar2 = null;
                                }
                                long j28 = j18;
                                RoundingMode roundingMode = RoundingMode.HALF_UP;
                                aVar2 = new a(j19, j16 + ((long) i14), b.i1(d0.V(j28, 8000000L, jT, roundingMode)), b.i1(c.b(j28, j15, roundingMode)), false, true);
                            } else {
                                aVar2 = null;
                            }
                        }
                    } else if (iM2 != 1447187017) {
                        c2802j2 = (C2802j) interfaceC2807o;
                        j22 = c2802j2.f28092d;
                        k11.O(6);
                        int iM5 = k11.m();
                        j23 = j22 + ((long) aVar9.f27969c);
                        jMax = j23 + ((long) iM5);
                        iM4 = k11.m();
                        if (iM4 <= 0) {
                            jT3 = d0.T(aVar9.f27970d, (((long) iM4) * ((long) aVar9.f27973g)) - 1);
                            iH = k11.H();
                            iH2 = k11.H();
                            iH3 = k11.H();
                            k11.O(2);
                            aVar = aVar9;
                            j24 = j22 + ((long) aVar.f27969c);
                            jArr5 = new long[iH];
                            jArr6 = new long[iH];
                            i22 = 0;
                            while (true) {
                                if (i22 < iH) {
                                    k12 = k15;
                                    j25 = c2802j2.f28091c;
                                    if (j25 != -1 && j25 != jMax) {
                                        StringBuilder sbG2 = C1151a.g(j25, "VBRI data size mismatch: ", ", ");
                                        sbG2.append(jMax);
                                        C1005x.g(sbG2.toString());
                                    }
                                    if (jMax != j24) {
                                        StringBuilder sbG3 = C1151a.g(jMax, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                        sbG3.append(j24);
                                        sbG3.append("\nSeeking will be inaccurate.");
                                        C1005x.g(sbG3.toString());
                                        jMax = Math.max(jMax, j24);
                                    }
                                    aVar2 = new g(jArr5, jArr6, jT3, j23, jMax, aVar.f27972f);
                                    break;
                                }
                                k12 = k15;
                                jArr5[i22] = (((long) i22) * jT3) / ((long) iH);
                                jArr6[i22] = j24;
                                if (iH3 != 1) {
                                    iA2 = k11.A();
                                } else if (iH3 != 2) {
                                    iA2 = k11.H();
                                } else if (iH3 != 3) {
                                    iA2 = k11.D();
                                } else {
                                    if (iH3 != 4) {
                                        aVar2 = null;
                                        break;
                                    }
                                    iA2 = k11.E();
                                }
                                j24 += ((long) iH2) * ((long) iA2);
                                i22++;
                                k15 = k12;
                            }
                        } else {
                            aVar2 = null;
                            k12 = k15;
                            aVar = aVar9;
                        }
                        c2802j2.h(aVar.f27969c, false);
                    } else if (iM2 != 1483304551) {
                        ((C2802j) interfaceC2807o).f28094f = 0;
                        aVar2 = null;
                        k12 = k15;
                        aVar = aVar9;
                    } else {
                        k12 = k15;
                        aVar = aVar9;
                        iM3 = k11.m();
                        if ((iM3 & 1) != 0) {
                            iE = k11.E();
                        } else {
                            iE = -1;
                        }
                        if ((iM3 & 2) != 0) {
                            jMin = k11.C();
                        } else {
                            jMin = -1;
                        }
                        if ((iM3 & 4) == 4) {
                            jArr2 = new long[100];
                            while (i18 < 100) {
                                jArr2[i18] = k11.A();
                            }
                            jArr = jArr2;
                        } else {
                            jArr = null;
                        }
                        if ((iM3 & 8) != 0) {
                            k11.O(4);
                        }
                        if (k11.a() >= 24) {
                            k11.O(11);
                            fIntBitsToFloat = Float.intBitsToFloat(k11.m());
                            int iH6 = k11.H();
                            int iH7 = k11.H();
                            aVarA = e.a.a(iH6);
                            aVarA2 = e.a.a(iH7);
                            if (fIntBitsToFloat > 0.0f) {
                                eVar = new e(fIntBitsToFloat, aVarA, aVarA2);
                            } else {
                                eVar = new e(fIntBitsToFloat, aVarA, aVarA2);
                            }
                            k11.O(2);
                            int iD2 = k11.D();
                            i13 = (16773120 & iD2) >> 12;
                            i12 = iD2 & 4095;
                        } else {
                            eVar = null;
                            i12 = -1;
                            i13 = -1;
                        }
                        j15 = iE;
                        i14 = aVar.f27969c;
                        i15 = aVar.f27970d;
                        i16 = aVar.f27972f;
                        i17 = aVar.f27973g;
                        if (zVar.f28140a != -1) {
                            zVar.f28140a = i13;
                            zVar.f28141b = i12;
                        } else {
                            zVar.f28140a = i13;
                            zVar.f28141b = i12;
                        }
                        if (eVar != null) {
                            zVar2 = new p509z3.z(eVar);
                        } else {
                            zVar2 = null;
                        }
                        this.l = zVar2;
                        C2802j c2802j4 = (C2802j) interfaceC2807o;
                        j16 = c2802j4.f28092d;
                        c2802j4.h(i14, false);
                        j17 = c2802j4.f28091c;
                        if (iM2 == 1483304551) {
                            if (j15 != -1) {
                            }
                            if (jT2 == C.TIME_UNSET) {
                                aVar2 = null;
                            } else {
                                if (jMin != -1) {
                                    long j29 = j17 - j16;
                                    StringBuilder sbG4 = C1151a.g(j29, "Data size mismatch between stream (", ") and Xing frame (");
                                    sbG4.append(jMin);
                                    sbG4.append("), using smaller value.");
                                    C1005x.f(sbG4.toString());
                                    jMin = Math.min(jMin, j29);
                                }
                                aVar2 = new h(j16, i14, jT2, i16, jMin, jArr);
                            }
                        } else {
                            if (j15 != -1) {
                                jT = -9223372036854775807L;
                            } else {
                                jT = -9223372036854775807L;
                            }
                            if (jT != C.TIME_UNSET) {
                                if (jMin != -1) {
                                    long j210 = j16 + jMin;
                                    j18 = jMin - ((long) i14);
                                    j19 = j210;
                                } else if (j17 != -1) {
                                    j18 = (j17 - j16) - ((long) i14);
                                    j19 = j17;
                                } else {
                                    aVar2 = null;
                                }
                                long j211 = j18;
                                RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                                aVar2 = new a(j19, j16 + ((long) i14), b.i1(d0.V(j211, 8000000L, jT, roundingMode2)), b.i1(c.b(j211, j15, roundingMode2)), false, true);
                            } else {
                                aVar2 = null;
                            }
                        }
                    }
                    zVar3 = this.f75199k;
                    c2802j = (C2802j) interfaceC2807o;
                    j20 = c2802j.f28092d;
                    if (zVar3 == null) {
                        cVar = null;
                    } else {
                        lVar = l.ALWAYS_TRUE;
                        lVar.getClass();
                        aVarArr = zVar3.f87227a;
                        length = aVarArr.length;
                        i19 = 0;
                        while (true) {
                            if (i19 < length) {
                                aVar3 = null;
                                break;
                            }
                            aVar6 = aVarArr[i19];
                            if (k.class.isAssignableFrom(aVar6.getClass())) {
                                aVar3 = (z3.z.a) k.class.cast(aVar6);
                                if (!lVar.apply(aVar3)) {
                                    aVar3 = null;
                                }
                            } else {
                                aVar3 = null;
                            }
                            if (aVar3 != null) {
                                break;
                            }
                            i19++;
                        }
                        kVar = (k) aVar3;
                        if (kVar == null) {
                            cVar = null;
                        } else {
                            aVarArr2 = zVar3.f87227a;
                            length2 = aVarArr2.length;
                            i20 = 0;
                            while (true) {
                                if (i20 < length2) {
                                    aVar4 = null;
                                    break;
                                }
                                aVar5 = aVarArr2[i20];
                                if (m.class.isAssignableFrom(aVar5.getClass())) {
                                    aVar4 = (z3.z.a) m.class.cast(aVar5);
                                    if (!((m) aVar4).f65708a.equals("TLEN")) {
                                        aVar4 = null;
                                    }
                                } else {
                                    aVar4 = null;
                                }
                                if (aVar4 != null) {
                                    break;
                                }
                                i20++;
                            }
                            mVar = (m) aVar4;
                            if (mVar == null) {
                                jN = -9223372036854775807L;
                                c10 = 0;
                            } else {
                                c10 = 0;
                                jN = d0.N(Long.parseLong(mVar.f65721c.get(0)));
                            }
                            iArr = kVar.f65716e;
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
                                long j30 = j20 + ((long) (kVar.f65714c + iArr[i25]));
                                j21 += (long) (kVar.f65715d + kVar.f65717f[i25]);
                                jArr3[i21] = j30;
                                jArr4[i21] = j21;
                                i21++;
                                j20 = j30;
                            }
                            cVar = new c(jN, jArr3, jArr4);
                        }
                    }
                    if (this.f75206s) {
                        j11 = -9223372036854775807L;
                        aVar7 = new f.a(C.TIME_UNSET);
                        k14 = k12;
                        z12 = false;
                    } else {
                        j11 = -9223372036854775807L;
                        if (cVar != null) {
                            aVar2 = cVar;
                        } else if (aVar2 == null) {
                            aVar2 = null;
                        }
                        k13 = k12;
                        if (aVar2 == null) {
                            c2802j.peekFully(k13.f1638a, 0, 4, false);
                            k13.N(0);
                            aVar.a(k13.m());
                            aVar7 = new a(c2802j.f28091c, c2802j.f28092d, aVar.f27972f, aVar.f27969c, false, true);
                            z11 = false;
                        } else {
                            z11 = false;
                            aVar7 = aVar2;
                        }
                        if (!aVar7.isSeekable()) {
                            boolean z13 = aVar7 instanceof a;
                        }
                        if (!aVar7.isSeekable()) {
                            boolean z14 = aVar7 instanceof a;
                        }
                        this.f75196h.g(aVar7.getDurationUs());
                        k14 = k13;
                        z12 = z11;
                    }
                    this.f75205r = aVar7;
                    this.f75195g.b(aVar7);
                    zVarB = this.f75199k;
                    if (zVarB != null) {
                        zVar4 = this.l;
                        if (zVar4 != null) {
                            zVarB = zVarB.b(zVar4);
                        }
                    } else {
                        zVarB = this.l;
                    }
                    aVar8 = new r.a();
                    aVar8.f86958m = A.n(MimeTypes.AUDIO_MPEG);
                    aVar8.f86959n = A.n(aVar.f27968b);
                    aVar8.f86960o = 4096;
                    aVar8.f86931F = aVar.f27971e;
                    aVar8.f86932G = aVar.f27970d;
                    aVar8.f86934I = zVar.f28140a;
                    aVar8.f86935J = zVar.f28141b;
                    aVar8.f86957k = zVarB;
                    if (this.f75205r.b() != -2147483647) {
                        aVar8.f86954h = this.f75205r.b();
                    }
                    C1365w.a(aVar8, this.f75197i);
                    this.f75202o = c2802j.f28092d;
                    r11 = k14;
                    r10 = z12;
                } else {
                    k10 = k15;
                    aVar = aVar9;
                    z10 = false;
                    th2 = null;
                    j11 = C.TIME_UNSET;
                    j12 = 0;
                    j13 = this.f75202o;
                    r11 = k10;
                    r10 = z10;
                    if (j13 != 0) {
                        j14 = ((C2802j) interfaceC2807o).f28092d;
                        r11 = k10;
                        r10 = z10;
                        if (j14 < j13) {
                            ((C2802j) interfaceC2807o).h((int) (j13 - j14), false);
                            r11 = k10;
                            r10 = z10;
                        }
                    }
                }
                if (this.f75204q == 0) {
                    ((C2802j) interfaceC2807o).f28094f = r10;
                    r12 = (C2802j) interfaceC2807o;
                    if (g(r12)) {
                        b10 = -1;
                        r13 = -1;
                    } else {
                        r11.N(r10);
                        iM = r11.m();
                        if (((-128000) & iM) == (((long) this.f75198j) & (-128000)) || D.a(iM) == -1) {
                            r12.h(1, r10);
                            this.f75198j = r10;
                        } else {
                            aVar.a(iM);
                            if (this.f75200m == j11) {
                                this.f75200m = this.f75205r.getTimeUs(r12.f28092d);
                                long j31 = this.f75189a;
                                if (j31 != j11) {
                                    this.f75200m = (j31 - this.f75205r.getTimeUs(j12)) + this.f75200m;
                                }
                            }
                            int i26 = aVar.f27969c;
                            this.f75204q = i26;
                            this.f75203p = r12.f28092d + ((long) i26);
                            f fVar = this.f75205r;
                            if (fVar instanceof b) {
                                long j32 = ((this.f75201n + ((long) aVar.f27973g)) * 1000000) / ((long) aVar.f27970d);
                                ((b) fVar).getClass();
                                throw th2;
                            }
                            iA = this.f75197i.a(interfaceC2807o, this.f75204q, true);
                            if (iA == -1) {
                                b10 = -1;
                                r13 = -1;
                            } else {
                                i10 = this.f75204q - iA;
                                this.f75204q = i10;
                                if (i10 <= 0) {
                                    this.f75197i.e(((this.f75201n * 1000000) / ((long) aVar.f27970d)) + this.f75200m, 1, aVar.f27969c, 0, null);
                                    this.f75201n += (long) aVar.f27973g;
                                    this.f75204q = r10;
                                }
                            }
                        }
                        r13 = r10;
                        b10 = -1;
                    }
                } else {
                    iA = this.f75197i.a(interfaceC2807o, this.f75204q, true);
                    if (iA == -1) {
                        b10 = -1;
                        r13 = -1;
                    } else {
                        i10 = this.f75204q - iA;
                        this.f75204q = i10;
                        if (i10 <= 0) {
                            this.f75197i.e(((this.f75201n * 1000000) / ((long) aVar.f27970d)) + this.f75200m, 1, aVar.f27969c, 0, null);
                            this.f75201n += (long) aVar.f27973g;
                            this.f75204q = r10;
                        }
                        r13 = r10;
                        b10 = -1;
                    }
                }
            } catch (EOFException unused) {
                aVar = aVar9;
                th2 = null;
                b10 = -1;
                r13 = -1;
                j10 = 1000000;
            }
        } else {
            j10 = 1000000;
            if (this.f75205r == null) {
                th2 = null;
                k11 = new K(aVar9.f27969c);
                j12 = 0;
                ((C2802j) interfaceC2807o).peekFully(k11.f1638a, 0, aVar9.f27969c, false);
                i11 = 21;
                if ((aVar9.f27967a & 1) != 0) {
                    if (aVar9.f27971e != 1) {
                        i11 = 36;
                    }
                } else if (aVar9.f27971e == 1) {
                    i11 = 13;
                }
                if (k11.f1640c >= i11 + 4) {
                    k11.N(i11);
                    iM2 = k11.m();
                    if (iM2 != 1483304551) {
                        if (k11.f1640c >= 40) {
                            k11.N(36);
                            if (k11.m() == 1447187017) {
                                iM2 = 1447187017;
                            } else {
                                iM2 = 0;
                            }
                        } else {
                            iM2 = 0;
                        }
                    }
                } else if (k11.f1640c >= 40) {
                    k11.N(36);
                    if (k11.m() == 1447187017) {
                        iM2 = 1447187017;
                    } else {
                        iM2 = 0;
                    }
                } else {
                    iM2 = 0;
                }
                zVar = this.f75192d;
                if (iM2 == 1231971951) {
                    k12 = k15;
                    aVar = aVar9;
                    iM3 = k11.m();
                    if ((iM3 & 1) != 0) {
                        iE = k11.E();
                    } else {
                        iE = -1;
                    }
                    if ((iM3 & 2) != 0) {
                        jMin = k11.C();
                    } else {
                        jMin = -1;
                    }
                    if ((iM3 & 4) == 4) {
                        jArr2 = new long[100];
                        while (i18 < 100) {
                            jArr2[i18] = k11.A();
                        }
                        jArr = jArr2;
                    } else {
                        jArr = null;
                    }
                    if ((iM3 & 8) != 0) {
                        k11.O(4);
                    }
                    if (k11.a() >= 24) {
                        k11.O(11);
                        fIntBitsToFloat = Float.intBitsToFloat(k11.m());
                        int iH8 = k11.H();
                        int iH9 = k11.H();
                        aVarA = e.a.a(iH8);
                        aVarA2 = e.a.a(iH9);
                        if (fIntBitsToFloat > 0.0f) {
                            eVar = new e(fIntBitsToFloat, aVarA, aVarA2);
                        } else {
                            eVar = new e(fIntBitsToFloat, aVarA, aVarA2);
                        }
                        k11.O(2);
                        int iD3 = k11.D();
                        i13 = (16773120 & iD3) >> 12;
                        i12 = iD3 & 4095;
                    } else {
                        eVar = null;
                        i12 = -1;
                        i13 = -1;
                    }
                    j15 = iE;
                    i14 = aVar.f27969c;
                    i15 = aVar.f27970d;
                    i16 = aVar.f27972f;
                    i17 = aVar.f27973g;
                    if (zVar.f28140a != -1) {
                        zVar.f28140a = i13;
                        zVar.f28141b = i12;
                    } else {
                        zVar.f28140a = i13;
                        zVar.f28141b = i12;
                    }
                    if (eVar != null) {
                        zVar2 = new p509z3.z(eVar);
                    } else {
                        zVar2 = null;
                    }
                    this.l = zVar2;
                    C2802j c2802j5 = (C2802j) interfaceC2807o;
                    j16 = c2802j5.f28092d;
                    c2802j5.h(i14, false);
                    j17 = c2802j5.f28091c;
                    if (iM2 == 1483304551) {
                        if (j15 != -1) {
                        }
                        if (jT2 == C.TIME_UNSET) {
                            aVar2 = null;
                        } else {
                            if (jMin != -1) {
                                long j212 = j17 - j16;
                                StringBuilder sbG5 = C1151a.g(j212, "Data size mismatch between stream (", ") and Xing frame (");
                                sbG5.append(jMin);
                                sbG5.append("), using smaller value.");
                                C1005x.f(sbG5.toString());
                                jMin = Math.min(jMin, j212);
                            }
                            aVar2 = new h(j16, i14, jT2, i16, jMin, jArr);
                        }
                    } else {
                        if (j15 != -1) {
                            jT = -9223372036854775807L;
                        } else {
                            jT = -9223372036854775807L;
                        }
                        if (jT != C.TIME_UNSET) {
                            if (jMin != -1) {
                                long j213 = j16 + jMin;
                                j18 = jMin - ((long) i14);
                                j19 = j213;
                            } else if (j17 != -1) {
                                j18 = (j17 - j16) - ((long) i14);
                                j19 = j17;
                            } else {
                                aVar2 = null;
                            }
                            long j214 = j18;
                            RoundingMode roundingMode3 = RoundingMode.HALF_UP;
                            aVar2 = new a(j19, j16 + ((long) i14), b.i1(d0.V(j214, 8000000L, jT, roundingMode3)), b.i1(c.b(j214, j15, roundingMode3)), false, true);
                        } else {
                            aVar2 = null;
                        }
                    }
                } else if (iM2 != 1447187017) {
                    c2802j2 = (C2802j) interfaceC2807o;
                    j22 = c2802j2.f28092d;
                    k11.O(6);
                    int iM6 = k11.m();
                    j23 = j22 + ((long) aVar9.f27969c);
                    jMax = j23 + ((long) iM6);
                    iM4 = k11.m();
                    if (iM4 <= 0) {
                        jT3 = d0.T(aVar9.f27970d, (((long) iM4) * ((long) aVar9.f27973g)) - 1);
                        iH = k11.H();
                        iH2 = k11.H();
                        iH3 = k11.H();
                        k11.O(2);
                        aVar = aVar9;
                        j24 = j22 + ((long) aVar.f27969c);
                        jArr5 = new long[iH];
                        jArr6 = new long[iH];
                        i22 = 0;
                        while (true) {
                            if (i22 < iH) {
                                k12 = k15;
                                j25 = c2802j2.f28091c;
                                if (j25 != -1) {
                                    StringBuilder sbG6 = C1151a.g(j25, "VBRI data size mismatch: ", ", ");
                                    sbG6.append(jMax);
                                    C1005x.g(sbG6.toString());
                                }
                                if (jMax != j24) {
                                    StringBuilder sbG7 = C1151a.g(jMax, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                    sbG7.append(j24);
                                    sbG7.append("\nSeeking will be inaccurate.");
                                    C1005x.g(sbG7.toString());
                                    jMax = Math.max(jMax, j24);
                                }
                                aVar2 = new g(jArr5, jArr6, jT3, j23, jMax, aVar.f27972f);
                                break;
                            }
                            k12 = k15;
                            jArr5[i22] = (((long) i22) * jT3) / ((long) iH);
                            jArr6[i22] = j24;
                            if (iH3 != 1) {
                                iA2 = k11.A();
                            } else if (iH3 != 2) {
                                iA2 = k11.H();
                            } else if (iH3 != 3) {
                                iA2 = k11.D();
                            } else {
                                if (iH3 != 4) {
                                    aVar2 = null;
                                    break;
                                }
                                iA2 = k11.E();
                            }
                            j24 += ((long) iH2) * ((long) iA2);
                            i22++;
                            k15 = k12;
                        }
                    } else {
                        aVar2 = null;
                        k12 = k15;
                        aVar = aVar9;
                    }
                    c2802j2.h(aVar.f27969c, false);
                } else if (iM2 != 1483304551) {
                    ((C2802j) interfaceC2807o).f28094f = 0;
                    aVar2 = null;
                    k12 = k15;
                    aVar = aVar9;
                } else {
                    k12 = k15;
                    aVar = aVar9;
                    iM3 = k11.m();
                    if ((iM3 & 1) != 0) {
                        iE = k11.E();
                    } else {
                        iE = -1;
                    }
                    if ((iM3 & 2) != 0) {
                        jMin = k11.C();
                    } else {
                        jMin = -1;
                    }
                    if ((iM3 & 4) == 4) {
                        jArr2 = new long[100];
                        while (i18 < 100) {
                            jArr2[i18] = k11.A();
                        }
                        jArr = jArr2;
                    } else {
                        jArr = null;
                    }
                    if ((iM3 & 8) != 0) {
                        k11.O(4);
                    }
                    if (k11.a() >= 24) {
                        k11.O(11);
                        fIntBitsToFloat = Float.intBitsToFloat(k11.m());
                        int iH10 = k11.H();
                        int iH11 = k11.H();
                        aVarA = e.a.a(iH10);
                        aVarA2 = e.a.a(iH11);
                        if (fIntBitsToFloat > 0.0f) {
                            eVar = new e(fIntBitsToFloat, aVarA, aVarA2);
                        } else {
                            eVar = new e(fIntBitsToFloat, aVarA, aVarA2);
                        }
                        k11.O(2);
                        int iD4 = k11.D();
                        i13 = (16773120 & iD4) >> 12;
                        i12 = iD4 & 4095;
                    } else {
                        eVar = null;
                        i12 = -1;
                        i13 = -1;
                    }
                    j15 = iE;
                    i14 = aVar.f27969c;
                    i15 = aVar.f27970d;
                    i16 = aVar.f27972f;
                    i17 = aVar.f27973g;
                    if (zVar.f28140a != -1) {
                        zVar.f28140a = i13;
                        zVar.f28141b = i12;
                    } else {
                        zVar.f28140a = i13;
                        zVar.f28141b = i12;
                    }
                    if (eVar != null) {
                        zVar2 = new p509z3.z(eVar);
                    } else {
                        zVar2 = null;
                    }
                    this.l = zVar2;
                    C2802j c2802j6 = (C2802j) interfaceC2807o;
                    j16 = c2802j6.f28092d;
                    c2802j6.h(i14, false);
                    j17 = c2802j6.f28091c;
                    if (iM2 == 1483304551) {
                        if (j15 != -1) {
                        }
                        if (jT2 == C.TIME_UNSET) {
                            aVar2 = null;
                        } else {
                            if (jMin != -1) {
                                long j215 = j17 - j16;
                                StringBuilder sbG8 = C1151a.g(j215, "Data size mismatch between stream (", ") and Xing frame (");
                                sbG8.append(jMin);
                                sbG8.append("), using smaller value.");
                                C1005x.f(sbG8.toString());
                                jMin = Math.min(jMin, j215);
                            }
                            aVar2 = new h(j16, i14, jT2, i16, jMin, jArr);
                        }
                    } else {
                        if (j15 != -1) {
                            jT = -9223372036854775807L;
                        } else {
                            jT = -9223372036854775807L;
                        }
                        if (jT != C.TIME_UNSET) {
                            if (jMin != -1) {
                                long j216 = j16 + jMin;
                                j18 = jMin - ((long) i14);
                                j19 = j216;
                            } else if (j17 != -1) {
                                j18 = (j17 - j16) - ((long) i14);
                                j19 = j17;
                            } else {
                                aVar2 = null;
                            }
                            long j217 = j18;
                            RoundingMode roundingMode4 = RoundingMode.HALF_UP;
                            aVar2 = new a(j19, j16 + ((long) i14), b.i1(d0.V(j217, 8000000L, jT, roundingMode4)), b.i1(c.b(j217, j15, roundingMode4)), false, true);
                        } else {
                            aVar2 = null;
                        }
                    }
                }
                zVar3 = this.f75199k;
                c2802j = (C2802j) interfaceC2807o;
                j20 = c2802j.f28092d;
                if (zVar3 == null) {
                    cVar = null;
                } else {
                    lVar = l.ALWAYS_TRUE;
                    lVar.getClass();
                    aVarArr = zVar3.f87227a;
                    length = aVarArr.length;
                    i19 = 0;
                    while (true) {
                        if (i19 < length) {
                            aVar3 = null;
                            break;
                        }
                        aVar6 = aVarArr[i19];
                        if (k.class.isAssignableFrom(aVar6.getClass())) {
                            aVar3 = (z3.z.a) k.class.cast(aVar6);
                            if (!lVar.apply(aVar3)) {
                                aVar3 = null;
                            }
                        } else {
                            aVar3 = null;
                        }
                        if (aVar3 != null) {
                            break;
                            break;
                        }
                        i19++;
                    }
                    kVar = (k) aVar3;
                    if (kVar == null) {
                        cVar = null;
                    } else {
                        aVarArr2 = zVar3.f87227a;
                        length2 = aVarArr2.length;
                        i20 = 0;
                        while (true) {
                            if (i20 < length2) {
                                aVar4 = null;
                                break;
                            }
                            aVar5 = aVarArr2[i20];
                            if (m.class.isAssignableFrom(aVar5.getClass())) {
                                aVar4 = (z3.z.a) m.class.cast(aVar5);
                                if (!((m) aVar4).f65708a.equals("TLEN")) {
                                    aVar4 = null;
                                }
                            } else {
                                aVar4 = null;
                            }
                            if (aVar4 != null) {
                                break;
                                break;
                            }
                            i20++;
                        }
                        mVar = (m) aVar4;
                        if (mVar == null) {
                            jN = -9223372036854775807L;
                            c10 = 0;
                        } else {
                            c10 = 0;
                            jN = d0.N(Long.parseLong(mVar.f65721c.get(0)));
                        }
                        iArr = kVar.f65716e;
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
                            long j33 = j20 + ((long) (kVar.f65714c + iArr[i28]));
                            j21 += (long) (kVar.f65715d + kVar.f65717f[i28]);
                            jArr3[i21] = j33;
                            jArr4[i21] = j21;
                            i21++;
                            j20 = j33;
                        }
                        cVar = new c(jN, jArr3, jArr4);
                    }
                }
                if (this.f75206s) {
                    j11 = -9223372036854775807L;
                    aVar7 = new f.a(C.TIME_UNSET);
                    k14 = k12;
                    z12 = false;
                } else {
                    j11 = -9223372036854775807L;
                    if (cVar != null) {
                        aVar2 = cVar;
                    } else if (aVar2 == null) {
                        aVar2 = null;
                    }
                    k13 = k12;
                    if (aVar2 == null) {
                        c2802j.peekFully(k13.f1638a, 0, 4, false);
                        k13.N(0);
                        aVar.a(k13.m());
                        aVar7 = new a(c2802j.f28091c, c2802j.f28092d, aVar.f27972f, aVar.f27969c, false, true);
                        z11 = false;
                    } else {
                        z11 = false;
                        aVar7 = aVar2;
                    }
                    if (!aVar7.isSeekable()) {
                        boolean z15 = aVar7 instanceof a;
                    }
                    if (!aVar7.isSeekable()) {
                        boolean z16 = aVar7 instanceof a;
                    }
                    this.f75196h.g(aVar7.getDurationUs());
                    k14 = k13;
                    z12 = z11;
                }
                this.f75205r = aVar7;
                this.f75195g.b(aVar7);
                zVarB = this.f75199k;
                if (zVarB != null) {
                    zVar4 = this.l;
                    if (zVar4 != null) {
                        zVarB = zVarB.b(zVar4);
                    }
                } else {
                    zVarB = this.l;
                }
                aVar8 = new r.a();
                aVar8.f86958m = A.n(MimeTypes.AUDIO_MPEG);
                aVar8.f86959n = A.n(aVar.f27968b);
                aVar8.f86960o = 4096;
                aVar8.f86931F = aVar.f27971e;
                aVar8.f86932G = aVar.f27970d;
                aVar8.f86934I = zVar.f28140a;
                aVar8.f86935J = zVar.f28141b;
                aVar8.f86957k = zVarB;
                if (this.f75205r.b() != -2147483647) {
                    aVar8.f86954h = this.f75205r.b();
                }
                C1365w.a(aVar8, this.f75197i);
                this.f75202o = c2802j.f28092d;
                r11 = k14;
                r10 = z12;
            } else {
                k10 = k15;
                aVar = aVar9;
                z10 = false;
                th2 = null;
                j11 = C.TIME_UNSET;
                j12 = 0;
                j13 = this.f75202o;
                r11 = k10;
                r10 = z10;
                if (j13 != 0) {
                    j14 = ((C2802j) interfaceC2807o).f28092d;
                    r11 = k10;
                    r10 = z10;
                    if (j14 < j13) {
                        ((C2802j) interfaceC2807o).h((int) (j13 - j14), false);
                        r11 = k10;
                        r10 = z10;
                    }
                }
            }
            if (this.f75204q == 0) {
                ((C2802j) interfaceC2807o).f28094f = r10;
                r12 = (C2802j) interfaceC2807o;
                if (g(r12)) {
                    b10 = -1;
                    r13 = -1;
                } else {
                    r11.N(r10);
                    iM = r11.m();
                    if (((-128000) & iM) == (((long) this.f75198j) & (-128000))) {
                    }
                    r12.h(1, r10);
                    this.f75198j = r10;
                    r13 = r10;
                    b10 = -1;
                }
            } else {
                iA = this.f75197i.a(interfaceC2807o, this.f75204q, true);
                if (iA == -1) {
                    b10 = -1;
                    r13 = -1;
                } else {
                    i10 = this.f75204q - iA;
                    this.f75204q = i10;
                    if (i10 <= 0) {
                        this.f75197i.e(((this.f75201n * 1000000) / ((long) aVar.f27970d)) + this.f75200m, 1, aVar.f27969c, 0, null);
                        this.f75201n += (long) aVar.f27973g;
                        this.f75204q = r10;
                    }
                    r13 = r10;
                    b10 = -1;
                }
            }
        }
        if (r13 == b10) {
            f fVar2 = this.f75205r;
            if (fVar2 instanceof b) {
                if (fVar2.getDurationUs() != ((this.f75201n * j10) / ((long) aVar.f27970d)) + this.f75200m) {
                    ((b) this.f75205r).getClass();
                    throw th2;
                }
            }
        }
        return r13;
    }

    public final void f() {
        F f10 = this.f75205r;
        if ((f10 instanceof a) && ((C2801i) f10).isSeekable()) {
            long j10 = this.f75203p;
            if (j10 == -1 || j10 == this.f75205r.getDataEndPosition()) {
                return;
            }
            a aVar = (a) this.f75205r;
            this.f75205r = new a(this.f75203p, aVar.f75182i, aVar.f75183j, aVar.f75184k, aVar.l, false);
            InterfaceC2808p interfaceC2808p = this.f75195g;
            interfaceC2808p.getClass();
            interfaceC2808p.b(this.f75205r);
            M m10 = this.f75196h;
            m10.getClass();
            m10.g(this.f75205r.getDurationUs());
        }
    }

    public final boolean g(C2802j c2802j) throws IOException {
        f fVar = this.f75205r;
        if (fVar != null) {
            long dataEndPosition = fVar.getDataEndPosition();
            if (dataEndPosition == -1 || c2802j.getPeekPosition() <= dataEndPosition - 4) {
            }
            return true;
        }
        try {
            return !c2802j.peekFully(this.f75190b.f1638a, 0, 4, true);
        } catch (EOFException unused) {
        }
    }

    public final boolean h(C2802j c2802j, boolean z10) throws Throwable {
        int peekPosition;
        int i10;
        int iA;
        c2802j.f28094f = 0;
        if (c2802j.f28092d == 0) {
            p509z3.z zVarA = this.f75193e.a(c2802j, null, 131072);
            this.f75199k = zVarA;
            if (zVarA != null) {
                this.f75192d.b(zVarA);
            }
            peekPosition = (int) c2802j.getPeekPosition();
            if (!z10) {
                c2802j.h(peekPosition, false);
            }
            i10 = 0;
        } else {
            peekPosition = 0;
            i10 = 0;
        }
        int i11 = i10;
        int i12 = i11;
        while (true) {
            if (g(c2802j)) {
                if (i11 > 0) {
                    break;
                }
                f();
                throw new EOFException();
            }
            K k10 = this.f75190b;
            k10.N(0);
            int iM = k10.m();
            if ((i10 == 0 || ((-128000) & iM) == (((long) i10) & (-128000))) && (iA = D.a(iM)) != -1) {
                i11++;
                if (i11 != 1) {
                    if (i11 == 4) {
                        break;
                    }
                } else {
                    this.f75191c.a(iM);
                    i10 = iM;
                }
                c2802j.c(iA - 4, false);
            } else {
                int i13 = i12 + 1;
                if (i12 == 131072) {
                    if (z10) {
                        return false;
                    }
                    f();
                    throw new EOFException();
                }
                if (z10) {
                    c2802j.f28094f = 0;
                    c2802j.c(peekPosition + i13, false);
                } else {
                    c2802j.h(1, false);
                }
                i11 = 0;
                i12 = i13;
                i10 = 0;
            }
        }
        if (z10) {
            c2802j.h(peekPosition + i12, false);
        } else {
            c2802j.f28094f = 0;
        }
        this.f75198j = i10;
        return true;
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long j10, long j11) {
        this.f75198j = 0;
        this.f75200m = C.TIME_UNSET;
        this.f75201n = 0L;
        this.f75204q = 0;
        this.f75203p = -1L;
        this.f75208u = j11;
        f fVar = this.f75205r;
        if (fVar instanceof b) {
            ((b) fVar).getClass();
            throw null;
        }
    }

    public d(int i10) {
        this(C.TIME_UNSET);
    }

    public d(long j10) {
        this.f75189a = j10;
        this.f75190b = new K(10);
        this.f75191c = new D.a();
        this.f75192d = new z();
        this.f75200m = C.TIME_UNSET;
        this.f75193e = new B();
        C2804l c2804l = new C2804l();
        this.f75194f = c2804l;
        this.f75197i = c2804l;
        this.f75203p = -1L;
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
    }
}
