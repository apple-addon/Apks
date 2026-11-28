package p134G4;

import com.apple.android.music.playback.player.AudioVariantThreshold;
import com.google.android.exoplayer2.C16311C;
import p047C3.C0495I;
import p047C3.C0497K;
import p047C3.C0519d0;
import p112F3.C1255m;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p473Wf.C7480c;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8202p;
import p987z3.C25700A;
import p987z3.C25701B;
import p987z3.C25739r;

/* JADX INFO: renamed from: G4.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1538t implements InterfaceC1530l {

    /* JADX INFO: renamed from: e */
    public String f5004e;

    /* JADX INFO: renamed from: f */
    public InterfaceC8183M f5005f;

    /* JADX INFO: renamed from: i */
    public boolean f5008i;

    /* JADX INFO: renamed from: k */
    public int f5010k;

    /* JADX INFO: renamed from: l */
    public int f5011l;

    /* JADX INFO: renamed from: n */
    public int f5013n;

    /* JADX INFO: renamed from: o */
    public int f5014o;

    /* JADX INFO: renamed from: s */
    public int f5018s;

    /* JADX INFO: renamed from: u */
    public boolean f5020u;

    /* JADX INFO: renamed from: d */
    public int f5003d = 0;

    /* JADX INFO: renamed from: a */
    public final C0497K f5000a = new C0497K(new byte[15], 2);

    /* JADX INFO: renamed from: b */
    public final C0495I f5001b = new C0495I();

    /* JADX INFO: renamed from: c */
    public final C0497K f5002c = new C0497K();

    /* JADX INFO: renamed from: p */
    public final C1539u.a f5015p = new C1539u.a();

    /* JADX INFO: renamed from: q */
    public int f5016q = -2147483647;

    /* JADX INFO: renamed from: r */
    public int f5017r = -1;

    /* JADX INFO: renamed from: t */
    public long f5019t = -1;

    /* JADX INFO: renamed from: j */
    public boolean f5009j = true;

    /* JADX INFO: renamed from: m */
    public boolean f5012m = true;

    /* JADX INFO: renamed from: g */
    public double f5006g = -9.223372036854776E18d;

    /* JADX INFO: renamed from: h */
    public double f5007h = -9.223372036854776E18d;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:155:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:157:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:159:0x02da  */
    /* JADX WARN: Code duplicated, block: B:162:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:189:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:202:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:212:0x041c  */
    /* JADX WARN: Code duplicated, block: B:214:0x0422  */
    /* JADX WARN: Code duplicated, block: B:216:0x0428  */
    /* JADX WARN: Code duplicated, block: B:218:0x042d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:219:0x042f  */
    /* JADX WARN: Code duplicated, block: B:230:0x0459  */
    /* JADX WARN: Code duplicated, block: B:265:0x0494 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x0444 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x043c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x0434 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:155:0x02bf, please report this as an issue */
    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: b */
    public final void mo2621b(C0497K c0497k) throws C25701B {
        int i10;
        int iM855g;
        int iM855g2;
        int i11;
        char c10;
        byte[] bArr;
        long j10;
        long j11;
        C6809l0 c6809l0M9120F;
        char c11;
        int iM855g3;
        long jM857i;
        long j12;
        int iM2645a;
        boolean z10;
        int i12;
        int i13;
        this.f5005f.getClass();
        while (c0497k.m885a() > 0) {
            int i14 = this.f5003d;
            int i15 = 8;
            int i16 = 1;
            if (i14 == 0) {
                int i17 = this.f5010k;
                if ((i17 & 2) != 0) {
                    if ((i17 & 4) == 0) {
                        while (c0497k.m885a() > 0) {
                            int i18 = this.f5011l << 8;
                            this.f5011l = i18;
                            int iM870A = i18 | c0497k.m870A();
                            this.f5011l = iM870A;
                            if ((iM870A & 16777215) == 12583333) {
                                c0497k.m883N(c0497k.f1632b - 3);
                                this.f5011l = 0;
                            }
                        }
                    }
                    this.f5003d = 1;
                    break;
                }
                c0497k.m883N(c0497k.f1633c);
            } else {
                C1539u.a aVar = this.f5015p;
                C0497K c0497k2 = this.f5002c;
                if (i14 == 1) {
                    int iM885a = c0497k.m885a();
                    C0497K c0497k3 = this.f5000a;
                    int iMin = Math.min(iM885a, c0497k3.m885a());
                    c0497k.m892k(c0497k3.f1631a, c0497k3.f1632b, iMin);
                    c0497k3.m884O(iMin);
                    if (c0497k3.m885a() == 0) {
                        int i19 = c0497k3.f1633c;
                        byte[] bArr2 = c0497k3.f1631a;
                        C0495I c0495i = this.f5001b;
                        c0495i.m860l(bArr2, i19);
                        c0495i.m852d();
                        int iM2645a2 = C1539u.m2645a(c0495i, 3, 8, 8);
                        aVar.f5021a = iM2645a2;
                        if (iM2645a2 != -1) {
                            C1255m.m2200n(Math.max(Math.max(2, 8), 32) <= 63);
                            C7480c.m9901a(C7480c.m9901a(3L, 255L), 4294967296L);
                            if (c0495i.m850b() < 2) {
                                jM857i = -1;
                            } else {
                                jM857i = c0495i.m857i(2);
                                if (jM857i == 3) {
                                    j12 = -1;
                                    if (c0495i.m850b() < 8) {
                                        jM857i = -1;
                                    } else {
                                        long jM857i2 = c0495i.m857i(8);
                                        jM857i += jM857i2;
                                        if (jM857i2 == 255) {
                                            if (c0495i.m850b() < 32) {
                                                jM857i = -1;
                                            } else {
                                                jM857i += c0495i.m857i(32);
                                            }
                                        }
                                    }
                                }
                                aVar.f5022b = jM857i;
                                if (jM857i != j12) {
                                    z10 = false;
                                } else {
                                    if (jM857i <= 16) {
                                        throw C25701B.m32073c("Contains sub-stream with an invalid packet label " + aVar.f5022b);
                                    }
                                    if (jM857i == 0) {
                                        i12 = aVar.f5021a;
                                        if (i12 != 1) {
                                            throw C25701B.m32071a(null, "Mpegh3daConfig packet with invalid packet label 0");
                                        }
                                        if (i12 != 2) {
                                            throw C25701B.m32071a(null, "Mpegh3daFrame packet with invalid packet label 0");
                                        }
                                        if (i12 == 17) {
                                            throw C25701B.m32071a(null, "AudioTruncation packet with invalid packet label 0");
                                        }
                                    }
                                    iM2645a = C1539u.m2645a(c0495i, 11, 24, 24);
                                    aVar.f5023c = iM2645a;
                                    if (iM2645a != -1) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                }
                            }
                            j12 = -1;
                            aVar.f5022b = jM857i;
                            if (jM857i != j12) {
                                z10 = false;
                            } else {
                                if (jM857i <= 16) {
                                    throw C25701B.m32073c("Contains sub-stream with an invalid packet label " + aVar.f5022b);
                                }
                                if (jM857i == 0) {
                                    i12 = aVar.f5021a;
                                    if (i12 != 1) {
                                        throw C25701B.m32071a(null, "Mpegh3daConfig packet with invalid packet label 0");
                                    }
                                    if (i12 != 2) {
                                        throw C25701B.m32071a(null, "Mpegh3daFrame packet with invalid packet label 0");
                                    }
                                    if (i12 == 17) {
                                        throw C25701B.m32071a(null, "AudioTruncation packet with invalid packet label 0");
                                    }
                                }
                                iM2645a = C1539u.m2645a(c0495i, 11, 24, 24);
                                aVar.f5023c = iM2645a;
                                if (iM2645a != -1) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                            }
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            i13 = 0;
                            this.f5013n = 0;
                            this.f5014o = aVar.f5023c + i19 + this.f5014o;
                        } else {
                            i13 = 0;
                        }
                        if (z10) {
                            c0497k3.m883N(i13);
                            this.f5005f.mo7219b(c0497k3.f1633c, c0497k3);
                            c0497k3.m880K(2);
                            c0497k2.m880K(aVar.f5023c);
                            this.f5012m = true;
                            this.f5003d = 2;
                        } else {
                            int i20 = c0497k3.f1633c;
                            if (i20 < 15) {
                                c0497k3.m882M(i20 + 1);
                                this.f5012m = false;
                            }
                        }
                    } else {
                        this.f5012m = false;
                    }
                } else {
                    if (i14 != 2) {
                        throw new IllegalStateException();
                    }
                    int i21 = aVar.f5021a;
                    if (i21 == 1 || i21 == 17) {
                        int i22 = c0497k.f1632b;
                        int iMin2 = Math.min(c0497k.m885a(), c0497k2.m885a());
                        c0497k.m892k(c0497k2.f1631a, c0497k2.f1632b, iMin2);
                        c0497k2.m884O(iMin2);
                        c0497k.m883N(i22);
                    }
                    int iMin3 = Math.min(c0497k.m885a(), aVar.f5023c - this.f5013n);
                    this.f5005f.mo7219b(iMin3, c0497k);
                    int i23 = this.f5013n + iMin3;
                    this.f5013n = i23;
                    if (i23 != aVar.f5023c) {
                        continue;
                    } else {
                        int i24 = aVar.f5021a;
                        if (i24 == 1) {
                            byte[] bArr3 = c0497k2.f1631a;
                            C0495I c0495i2 = new C0495I(bArr3, bArr3.length);
                            int iM855g4 = c0495i2.m855g(8);
                            char c12 = 5;
                            int iM855g5 = c0495i2.m855g(5);
                            if (iM855g5 != 31) {
                                switch (iM855g5) {
                                    case 0:
                                        iM855g2 = 96000;
                                        break;
                                    case 1:
                                        iM855g2 = 88200;
                                        break;
                                    case 2:
                                        iM855g2 = 64000;
                                        break;
                                    case 3:
                                        iM855g2 = AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS;
                                        break;
                                    case 4:
                                        iM855g2 = AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_LOSSLESS;
                                        break;
                                    case 5:
                                        iM855g2 = 32000;
                                        break;
                                    case 6:
                                        iM855g2 = 24000;
                                        break;
                                    case 7:
                                        iM855g2 = 22050;
                                        break;
                                    case 8:
                                        iM855g2 = 16000;
                                        break;
                                    case 9:
                                        iM855g2 = 12000;
                                        break;
                                    case 10:
                                        iM855g2 = 11025;
                                        break;
                                    case 11:
                                        iM855g2 = 8000;
                                        break;
                                    case 12:
                                        iM855g2 = 7350;
                                        break;
                                    case 13:
                                    case 14:
                                    default:
                                        throw C25701B.m32073c("Unsupported sampling rate index " + iM855g5);
                                    case 15:
                                        iM855g2 = 57600;
                                        break;
                                    case 16:
                                        iM855g2 = 51200;
                                        break;
                                    case 17:
                                        iM855g2 = 40000;
                                        break;
                                    case 18:
                                        iM855g2 = 38400;
                                        break;
                                    case 19:
                                        iM855g2 = 34150;
                                        break;
                                    case 20:
                                        iM855g2 = 28800;
                                        break;
                                    case 21:
                                        iM855g2 = 25600;
                                        break;
                                    case 22:
                                        iM855g2 = 20000;
                                        break;
                                    case 23:
                                        iM855g2 = 19200;
                                        break;
                                    case 24:
                                        iM855g2 = 17075;
                                        break;
                                    case 25:
                                        iM855g2 = 14400;
                                        break;
                                    case 26:
                                        iM855g2 = 12800;
                                        break;
                                    case 27:
                                        iM855g2 = 9600;
                                        break;
                                }
                            } else {
                                iM855g2 = c0495i2.m855g(24);
                            }
                            int iM855g6 = c0495i2.m855g(3);
                            if (iM855g6 == 0) {
                                i11 = 768;
                            } else if (iM855g6 == 1) {
                                i11 = 1024;
                            } else if (iM855g6 == 2 || iM855g6 == 3) {
                                i11 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                            } else {
                                if (iM855g6 != 4) {
                                    throw C25701B.m32073c("Unsupported coreSbrFrameLengthIndex " + iM855g6);
                                }
                                i11 = 4096;
                            }
                            int i25 = i11;
                            if (iM855g6 == 0 || iM855g6 == 1) {
                                c10 = 0;
                            } else if (iM855g6 == 2) {
                                c10 = 2;
                            } else if (iM855g6 == 3) {
                                c10 = 3;
                            } else {
                                if (iM855g6 != 4) {
                                    throw C25701B.m32073c("Unsupported coreSbrFrameLengthIndex " + iM855g6);
                                }
                                c10 = 1;
                            }
                            c0495i2.m863o(2);
                            C1539u.m2647c(c0495i2);
                            int iM855g7 = c0495i2.m855g(5);
                            int i26 = 0;
                            int iM2645a3 = 0;
                            while (true) {
                                int i27 = i16;
                                int i28 = 16;
                                if (i26 < iM855g7 + 1) {
                                    int iM855g8 = c0495i2.m855g(3);
                                    iM2645a3 = C1539u.m2645a(c0495i2, 5, 8, 16) + 1 + iM2645a3;
                                    if ((iM855g8 == 0 || iM855g8 == 2) && c0495i2.m854f()) {
                                        C1539u.m2647c(c0495i2);
                                    }
                                    i26++;
                                    i16 = i27;
                                } else {
                                    int iM2645a4 = C1539u.m2645a(c0495i2, 4, 8, 16) + 1;
                                    c0495i2.m862n();
                                    int i29 = 0;
                                    while (true) {
                                        double d10 = 2.0d;
                                        if (i29 < iM2645a4) {
                                            int iM855g9 = c0495i2.m855g(2);
                                            if (iM855g9 == 0) {
                                                c11 = c12;
                                                c0495i2.m863o(3);
                                                if (c0495i2.m854f()) {
                                                    c0495i2.m863o(13);
                                                }
                                                if (c10 > 0) {
                                                    C1539u.m2646b(c0495i2);
                                                }
                                            } else if (iM855g9 != i27) {
                                                if (iM855g9 == 3) {
                                                    C1539u.m2645a(c0495i2, 4, i15, i28);
                                                    int iM2645a5 = C1539u.m2645a(c0495i2, 4, i15, i28);
                                                    if (c0495i2.m854f()) {
                                                        C1539u.m2645a(c0495i2, i15, i28, 0);
                                                    }
                                                    c0495i2.m862n();
                                                    if (iM2645a5 > 0) {
                                                        c0495i2.m863o(iM2645a5 * 8);
                                                    }
                                                }
                                                c11 = 5;
                                            } else {
                                                c0495i2.m863o(3);
                                                boolean zM854f = c0495i2.m854f();
                                                if (zM854f) {
                                                    c0495i2.m863o(13);
                                                }
                                                if (zM854f) {
                                                    c0495i2.m862n();
                                                }
                                                if (c10 > 0) {
                                                    C1539u.m2646b(c0495i2);
                                                    iM855g3 = c0495i2.m855g(2);
                                                } else {
                                                    iM855g3 = 0;
                                                }
                                                if (iM855g3 > 0) {
                                                    c0495i2.m863o(6);
                                                    int iM855g10 = c0495i2.m855g(2);
                                                    c0495i2.m863o(4);
                                                    c11 = 5;
                                                    if (c0495i2.m854f()) {
                                                        c0495i2.m863o(5);
                                                    }
                                                    if (iM855g3 == 2 || iM855g3 == 3) {
                                                        c0495i2.m863o(6);
                                                    }
                                                    if (iM855g10 == 2) {
                                                        c0495i2.m862n();
                                                    }
                                                } else {
                                                    c11 = 5;
                                                }
                                                int iFloor = ((int) Math.floor(Math.log(iM2645a3 - 1) / Math.log(2.0d))) + 1;
                                                int iM855g11 = c0495i2.m855g(2);
                                                if (iM855g11 > 0 && c0495i2.m854f()) {
                                                    c0495i2.m863o(iFloor);
                                                }
                                                if (c0495i2.m854f()) {
                                                    c0495i2.m863o(iFloor);
                                                }
                                                if (c10 == 0 && iM855g11 == 0) {
                                                    c0495i2.m862n();
                                                }
                                            }
                                            i29++;
                                            c12 = c11;
                                            i15 = 8;
                                            i28 = 16;
                                            i27 = 1;
                                        } else {
                                            if (c0495i2.m854f()) {
                                                int i30 = 8;
                                                int iM2645a6 = C1539u.m2645a(c0495i2, 2, 4, 8) + 1;
                                                int i31 = 0;
                                                bArr = null;
                                                while (i31 < iM2645a6) {
                                                    int iM2645a7 = C1539u.m2645a(c0495i2, 4, i30, 16);
                                                    int iM2645a8 = C1539u.m2645a(c0495i2, 4, i30, 16);
                                                    if (iM2645a7 == 7) {
                                                        int iM855g12 = c0495i2.m855g(4) + 1;
                                                        c0495i2.m863o(4);
                                                        byte[] bArr4 = new byte[iM855g12];
                                                        for (int i32 = 0; i32 < iM855g12; i32++) {
                                                            bArr4[i32] = (byte) c0495i2.m855g(i30);
                                                        }
                                                        bArr = bArr4;
                                                    } else {
                                                        c0495i2.m863o(iM2645a8 * i30);
                                                    }
                                                    i31++;
                                                    i30 = 8;
                                                }
                                            } else {
                                                bArr = null;
                                            }
                                            switch (iM855g2) {
                                                case 14700:
                                                case 16000:
                                                    d10 = 3.0d;
                                                    this.f5016q = (int) (((double) iM855g2) * d10);
                                                    this.f5017r = (int) (((double) i25) * d10);
                                                    j10 = this.f5019t;
                                                    j11 = aVar.f5022b;
                                                    if (j10 != j11) {
                                                        this.f5019t = j11;
                                                        String strConcat = iM855g4 != -1 ? "mhm1".concat(String.format(".%02X", Integer.valueOf(iM855g4))) : "mhm1";
                                                        if (bArr != null || bArr.length <= 0) {
                                                            c6809l0M9120F = null;
                                                        } else {
                                                            c6809l0M9120F = AbstractC6765E.m9120F(C0519d0.f1718f, bArr);
                                                        }
                                                        C25739r.a aVar2 = new C25739r.a();
                                                        aVar2.f88880a = this.f5004e;
                                                        aVar2.f88892m = C25700A.m32069n("video/mp2t");
                                                        aVar2.f88893n = C25700A.m32069n("audio/mhm1");
                                                        aVar2.f88865G = this.f5016q;
                                                        aVar2.f88889j = strConcat;
                                                        aVar2.f88896q = c6809l0M9120F;
                                                        this.f5005f.mo5385f(new C25739r(aVar2));
                                                    }
                                                    this.f5020u = true;
                                                    break;
                                                case 22050:
                                                case 24000:
                                                    this.f5016q = (int) (((double) iM855g2) * d10);
                                                    this.f5017r = (int) (((double) i25) * d10);
                                                    j10 = this.f5019t;
                                                    j11 = aVar.f5022b;
                                                    if (j10 != j11) {
                                                        this.f5019t = j11;
                                                        if (iM855g4 != -1) {
                                                        }
                                                        if (bArr != null) {
                                                            c6809l0M9120F = null;
                                                        } else {
                                                            c6809l0M9120F = null;
                                                        }
                                                        C25739r.a aVar3 = new C25739r.a();
                                                        aVar3.f88880a = this.f5004e;
                                                        aVar3.f88892m = C25700A.m32069n("video/mp2t");
                                                        aVar3.f88893n = C25700A.m32069n("audio/mhm1");
                                                        aVar3.f88865G = this.f5016q;
                                                        aVar3.f88889j = strConcat;
                                                        aVar3.f88896q = c6809l0M9120F;
                                                        this.f5005f.mo5385f(new C25739r(aVar3));
                                                    }
                                                    this.f5020u = true;
                                                    break;
                                                case 29400:
                                                case 32000:
                                                case 58800:
                                                case 64000:
                                                    d10 = 1.5d;
                                                    this.f5016q = (int) (((double) iM855g2) * d10);
                                                    this.f5017r = (int) (((double) i25) * d10);
                                                    j10 = this.f5019t;
                                                    j11 = aVar.f5022b;
                                                    if (j10 != j11) {
                                                        this.f5019t = j11;
                                                        if (iM855g4 != -1) {
                                                        }
                                                        if (bArr != null) {
                                                            c6809l0M9120F = null;
                                                        } else {
                                                            c6809l0M9120F = null;
                                                        }
                                                        C25739r.a aVar4 = new C25739r.a();
                                                        aVar4.f88880a = this.f5004e;
                                                        aVar4.f88892m = C25700A.m32069n("video/mp2t");
                                                        aVar4.f88893n = C25700A.m32069n("audio/mhm1");
                                                        aVar4.f88865G = this.f5016q;
                                                        aVar4.f88889j = strConcat;
                                                        aVar4.f88896q = c6809l0M9120F;
                                                        this.f5005f.mo5385f(new C25739r(aVar4));
                                                    }
                                                    this.f5020u = true;
                                                    break;
                                                case AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_LOSSLESS /* 44100 */:
                                                case AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS /* 48000 */:
                                                case 88200:
                                                case 96000:
                                                    d10 = 1.0d;
                                                    this.f5016q = (int) (((double) iM855g2) * d10);
                                                    this.f5017r = (int) (((double) i25) * d10);
                                                    j10 = this.f5019t;
                                                    j11 = aVar.f5022b;
                                                    if (j10 != j11) {
                                                        this.f5019t = j11;
                                                        if (iM855g4 != -1) {
                                                        }
                                                        if (bArr != null) {
                                                            c6809l0M9120F = null;
                                                        } else {
                                                            c6809l0M9120F = null;
                                                        }
                                                        C25739r.a aVar5 = new C25739r.a();
                                                        aVar5.f88880a = this.f5004e;
                                                        aVar5.f88892m = C25700A.m32069n("video/mp2t");
                                                        aVar5.f88893n = C25700A.m32069n("audio/mhm1");
                                                        aVar5.f88865G = this.f5016q;
                                                        aVar5.f88889j = strConcat;
                                                        aVar5.f88896q = c6809l0M9120F;
                                                        this.f5005f.mo5385f(new C25739r(aVar5));
                                                    }
                                                    this.f5020u = true;
                                                    break;
                                                default:
                                                    throw C25701B.m32073c("Unsupported sampling rate " + iM855g2);
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (i24 == 17) {
                            byte[] bArr5 = c0497k2.f1631a;
                            C0495I c0495i3 = new C0495I(bArr5, bArr5.length);
                            if (c0495i3.m854f()) {
                                c0495i3.m863o(2);
                                iM855g = c0495i3.m855g(13);
                            } else {
                                iM855g = 0;
                            }
                            this.f5018s = iM855g;
                        } else if (i24 == 2) {
                            if (this.f5020u) {
                                this.f5009j = false;
                                i10 = 1;
                            } else {
                                i10 = 0;
                            }
                            double d11 = (((double) (this.f5017r - this.f5018s)) * 1000000.0d) / ((double) this.f5016q);
                            long jRound = Math.round(this.f5006g);
                            if (this.f5008i) {
                                this.f5008i = false;
                                this.f5006g = this.f5007h;
                            } else {
                                this.f5006g += d11;
                            }
                            this.f5005f.mo5384e(jRound, i10, this.f5014o, 0, null);
                            this.f5020u = false;
                            this.f5018s = 0;
                            this.f5014o = 0;
                        }
                        this.f5003d = 1;
                    }
                }
            }
        }
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: d */
    public final void mo2623d(InterfaceC8202p interfaceC8202p, InterfaceC1515K.c cVar) {
        cVar.m2611a();
        cVar.m2612b();
        this.f5004e = cVar.f4733e;
        cVar.m2612b();
        this.f5005f = interfaceC8202p.track(cVar.f4732d, 1);
    }

    @Override // p134G4.InterfaceC1530l
    public final void packetStarted(long j10, int i10) {
        this.f5010k = i10;
        if (!this.f5009j && (this.f5014o != 0 || !this.f5012m)) {
            this.f5008i = true;
        }
        if (j10 != C16311C.TIME_UNSET) {
            if (this.f5008i) {
                this.f5007h = j10;
            } else {
                this.f5006g = j10;
            }
        }
    }

    @Override // p134G4.InterfaceC1530l
    public final void seek() {
        this.f5003d = 0;
        this.f5011l = 0;
        this.f5000a.m880K(2);
        this.f5013n = 0;
        this.f5014o = 0;
        this.f5016q = -2147483647;
        this.f5017r = -1;
        this.f5018s = 0;
        this.f5019t = -1L;
        this.f5020u = false;
        this.f5008i = false;
        this.f5012m = true;
        this.f5009j = true;
        this.f5006g = -9.223372036854776E18d;
        this.f5007h = -9.223372036854776E18d;
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: c */
    public final void mo2622c(boolean z10) {
    }
}
