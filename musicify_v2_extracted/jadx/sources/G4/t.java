package G4;

import C3.d0;
import Uf.l0;
import Z3.InterfaceC2808p;
import com.apple.android.music.playback.player.AudioVariantThreshold;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t implements InterfaceC1144l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f4968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Z3.M f4969f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4972i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4974k;
    public int l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4976n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4977o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4981s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4983u;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4967d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.K f4964a = new C3.K(new byte[15], 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.I f4965b = new C3.I();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3.K f4966c = new C3.K();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final u.a f4978p = new u.a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4979q = -2147483647;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4980r = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f4982t = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4973j = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4975m = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f4970g = -9.223372036854776E18d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f4971h = -9.223372036854776E18d;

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
    @Override // G4.InterfaceC1144l
    public final void b(C3.K k10) throws p509z3.B {
        int i10;
        int iG;
        int iG2;
        int i11;
        char c10;
        byte[] bArr;
        long j10;
        long j11;
        l0 l0VarF;
        char c11;
        int iG3;
        long jI;
        long j12;
        int iA;
        boolean z10;
        int i12;
        int i13;
        this.f4969f.getClass();
        while (k10.a() > 0) {
            int i14 = this.f4967d;
            int i15 = 8;
            int i16 = 1;
            if (i14 == 0) {
                int i17 = this.f4974k;
                if ((i17 & 2) != 0) {
                    if ((i17 & 4) == 0) {
                        while (k10.a() > 0) {
                            int i18 = this.l << 8;
                            this.l = i18;
                            int iA2 = i18 | k10.A();
                            this.l = iA2;
                            if ((iA2 & 16777215) == 12583333) {
                                k10.N(k10.f1639b - 3);
                                this.l = 0;
                            }
                        }
                    }
                    this.f4967d = 1;
                    break;
                }
                k10.N(k10.f1640c);
            } else {
                u.a aVar = this.f4978p;
                C3.K k11 = this.f4966c;
                if (i14 == 1) {
                    int iA3 = k10.a();
                    C3.K k12 = this.f4964a;
                    int iMin = Math.min(iA3, k12.a());
                    k10.k(k12.f1638a, k12.f1639b, iMin);
                    k12.O(iMin);
                    if (k12.a() == 0) {
                        int i19 = k12.f1640c;
                        byte[] bArr2 = k12.f1638a;
                        C3.I i20 = this.f4965b;
                        i20.l(bArr2, i19);
                        i20.d();
                        int iA4 = u.a(i20, 3, 8, 8);
                        aVar.f4984a = iA4;
                        if (iA4 != -1) {
                            F3.m.n(Math.max(Math.max(2, 8), 32) <= 63);
                            Wf.c.a(Wf.c.a(3L, 255L), 4294967296L);
                            if (i20.b() < 2) {
                                jI = -1;
                            } else {
                                jI = i20.i(2);
                                if (jI == 3) {
                                    j12 = -1;
                                    if (i20.b() < 8) {
                                        jI = -1;
                                    } else {
                                        long jI2 = i20.i(8);
                                        jI += jI2;
                                        if (jI2 == 255) {
                                            if (i20.b() < 32) {
                                                jI = -1;
                                            } else {
                                                jI += i20.i(32);
                                            }
                                        }
                                    }
                                }
                                aVar.f4985b = jI;
                                if (jI != j12) {
                                    z10 = false;
                                } else {
                                    if (jI <= 16) {
                                        throw p509z3.B.c("Contains sub-stream with an invalid packet label " + aVar.f4985b);
                                    }
                                    if (jI == 0) {
                                        i12 = aVar.f4984a;
                                        if (i12 != 1) {
                                            throw p509z3.B.a(null, "Mpegh3daConfig packet with invalid packet label 0");
                                        }
                                        if (i12 != 2) {
                                            throw p509z3.B.a(null, "Mpegh3daFrame packet with invalid packet label 0");
                                        }
                                        if (i12 == 17) {
                                            throw p509z3.B.a(null, "AudioTruncation packet with invalid packet label 0");
                                        }
                                    }
                                    iA = u.a(i20, 11, 24, 24);
                                    aVar.f4986c = iA;
                                    if (iA != -1) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                }
                            }
                            j12 = -1;
                            aVar.f4985b = jI;
                            if (jI != j12) {
                                z10 = false;
                            } else {
                                if (jI <= 16) {
                                    throw p509z3.B.c("Contains sub-stream with an invalid packet label " + aVar.f4985b);
                                }
                                if (jI == 0) {
                                    i12 = aVar.f4984a;
                                    if (i12 != 1) {
                                        throw p509z3.B.a(null, "Mpegh3daConfig packet with invalid packet label 0");
                                    }
                                    if (i12 != 2) {
                                        throw p509z3.B.a(null, "Mpegh3daFrame packet with invalid packet label 0");
                                    }
                                    if (i12 == 17) {
                                        throw p509z3.B.a(null, "AudioTruncation packet with invalid packet label 0");
                                    }
                                }
                                iA = u.a(i20, 11, 24, 24);
                                aVar.f4986c = iA;
                                if (iA != -1) {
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
                            this.f4976n = 0;
                            this.f4977o = aVar.f4986c + i19 + this.f4977o;
                        } else {
                            i13 = 0;
                        }
                        if (z10) {
                            k12.N(i13);
                            this.f4969f.b(k12.f1640c, k12);
                            k12.K(2);
                            k11.K(aVar.f4986c);
                            this.f4975m = true;
                            this.f4967d = 2;
                        } else {
                            int i21 = k12.f1640c;
                            if (i21 < 15) {
                                k12.M(i21 + 1);
                                this.f4975m = false;
                            }
                        }
                    } else {
                        this.f4975m = false;
                    }
                } else {
                    if (i14 != 2) {
                        throw new IllegalStateException();
                    }
                    int i22 = aVar.f4984a;
                    if (i22 == 1 || i22 == 17) {
                        int i23 = k10.f1639b;
                        int iMin2 = Math.min(k10.a(), k11.a());
                        k10.k(k11.f1638a, k11.f1639b, iMin2);
                        k11.O(iMin2);
                        k10.N(i23);
                    }
                    int iMin3 = Math.min(k10.a(), aVar.f4986c - this.f4976n);
                    this.f4969f.b(iMin3, k10);
                    int i24 = this.f4976n + iMin3;
                    this.f4976n = i24;
                    if (i24 != aVar.f4986c) {
                        continue;
                    } else {
                        int i25 = aVar.f4984a;
                        if (i25 == 1) {
                            byte[] bArr3 = k11.f1638a;
                            C3.I i26 = new C3.I(bArr3, bArr3.length);
                            int iG4 = i26.g(8);
                            char c12 = 5;
                            int iG5 = i26.g(5);
                            if (iG5 != 31) {
                                switch (iG5) {
                                    case 0:
                                        iG2 = 96000;
                                        break;
                                    case 1:
                                        iG2 = 88200;
                                        break;
                                    case 2:
                                        iG2 = 64000;
                                        break;
                                    case 3:
                                        iG2 = AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS;
                                        break;
                                    case 4:
                                        iG2 = AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_LOSSLESS;
                                        break;
                                    case 5:
                                        iG2 = 32000;
                                        break;
                                    case 6:
                                        iG2 = 24000;
                                        break;
                                    case 7:
                                        iG2 = 22050;
                                        break;
                                    case 8:
                                        iG2 = 16000;
                                        break;
                                    case 9:
                                        iG2 = 12000;
                                        break;
                                    case 10:
                                        iG2 = 11025;
                                        break;
                                    case 11:
                                        iG2 = 8000;
                                        break;
                                    case 12:
                                        iG2 = 7350;
                                        break;
                                    case 13:
                                    case 14:
                                    default:
                                        throw p509z3.B.c("Unsupported sampling rate index " + iG5);
                                    case 15:
                                        iG2 = 57600;
                                        break;
                                    case 16:
                                        iG2 = 51200;
                                        break;
                                    case 17:
                                        iG2 = 40000;
                                        break;
                                    case 18:
                                        iG2 = 38400;
                                        break;
                                    case 19:
                                        iG2 = 34150;
                                        break;
                                    case 20:
                                        iG2 = 28800;
                                        break;
                                    case 21:
                                        iG2 = 25600;
                                        break;
                                    case 22:
                                        iG2 = 20000;
                                        break;
                                    case 23:
                                        iG2 = 19200;
                                        break;
                                    case 24:
                                        iG2 = 17075;
                                        break;
                                    case 25:
                                        iG2 = 14400;
                                        break;
                                    case 26:
                                        iG2 = 12800;
                                        break;
                                    case 27:
                                        iG2 = 9600;
                                        break;
                                }
                            } else {
                                iG2 = i26.g(24);
                            }
                            int iG6 = i26.g(3);
                            if (iG6 == 0) {
                                i11 = 768;
                            } else if (iG6 == 1) {
                                i11 = 1024;
                            } else if (iG6 == 2 || iG6 == 3) {
                                i11 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                            } else {
                                if (iG6 != 4) {
                                    throw p509z3.B.c("Unsupported coreSbrFrameLengthIndex " + iG6);
                                }
                                i11 = 4096;
                            }
                            int i27 = i11;
                            if (iG6 == 0 || iG6 == 1) {
                                c10 = 0;
                            } else if (iG6 == 2) {
                                c10 = 2;
                            } else if (iG6 == 3) {
                                c10 = 3;
                            } else {
                                if (iG6 != 4) {
                                    throw p509z3.B.c("Unsupported coreSbrFrameLengthIndex " + iG6);
                                }
                                c10 = 1;
                            }
                            i26.o(2);
                            u.c(i26);
                            int iG7 = i26.g(5);
                            int i28 = 0;
                            int iA5 = 0;
                            while (true) {
                                int i29 = i16;
                                int i30 = 16;
                                if (i28 < iG7 + 1) {
                                    int iG8 = i26.g(3);
                                    iA5 = u.a(i26, 5, 8, 16) + 1 + iA5;
                                    if ((iG8 == 0 || iG8 == 2) && i26.f()) {
                                        u.c(i26);
                                    }
                                    i28++;
                                    i16 = i29;
                                } else {
                                    int iA6 = u.a(i26, 4, 8, 16) + 1;
                                    i26.n();
                                    int i31 = 0;
                                    while (true) {
                                        double d10 = 2.0d;
                                        if (i31 < iA6) {
                                            int iG9 = i26.g(2);
                                            if (iG9 == 0) {
                                                c11 = c12;
                                                i26.o(3);
                                                if (i26.f()) {
                                                    i26.o(13);
                                                }
                                                if (c10 > 0) {
                                                    u.b(i26);
                                                }
                                            } else if (iG9 != i29) {
                                                if (iG9 == 3) {
                                                    u.a(i26, 4, i15, i30);
                                                    int iA7 = u.a(i26, 4, i15, i30);
                                                    if (i26.f()) {
                                                        u.a(i26, i15, i30, 0);
                                                    }
                                                    i26.n();
                                                    if (iA7 > 0) {
                                                        i26.o(iA7 * 8);
                                                    }
                                                }
                                                c11 = 5;
                                            } else {
                                                i26.o(3);
                                                boolean zF = i26.f();
                                                if (zF) {
                                                    i26.o(13);
                                                }
                                                if (zF) {
                                                    i26.n();
                                                }
                                                if (c10 > 0) {
                                                    u.b(i26);
                                                    iG3 = i26.g(2);
                                                } else {
                                                    iG3 = 0;
                                                }
                                                if (iG3 > 0) {
                                                    i26.o(6);
                                                    int iG10 = i26.g(2);
                                                    i26.o(4);
                                                    c11 = 5;
                                                    if (i26.f()) {
                                                        i26.o(5);
                                                    }
                                                    if (iG3 == 2 || iG3 == 3) {
                                                        i26.o(6);
                                                    }
                                                    if (iG10 == 2) {
                                                        i26.n();
                                                    }
                                                } else {
                                                    c11 = 5;
                                                }
                                                int iFloor = ((int) Math.floor(Math.log(iA5 - 1) / Math.log(2.0d))) + 1;
                                                int iG11 = i26.g(2);
                                                if (iG11 > 0 && i26.f()) {
                                                    i26.o(iFloor);
                                                }
                                                if (i26.f()) {
                                                    i26.o(iFloor);
                                                }
                                                if (c10 == 0 && iG11 == 0) {
                                                    i26.n();
                                                }
                                            }
                                            i31++;
                                            c12 = c11;
                                            i15 = 8;
                                            i30 = 16;
                                            i29 = 1;
                                        } else {
                                            if (i26.f()) {
                                                int i32 = 8;
                                                int iA8 = u.a(i26, 2, 4, 8) + 1;
                                                int i33 = 0;
                                                bArr = null;
                                                while (i33 < iA8) {
                                                    int iA9 = u.a(i26, 4, i32, 16);
                                                    int iA10 = u.a(i26, 4, i32, 16);
                                                    if (iA9 == 7) {
                                                        int iG12 = i26.g(4) + 1;
                                                        i26.o(4);
                                                        byte[] bArr4 = new byte[iG12];
                                                        for (int i34 = 0; i34 < iG12; i34++) {
                                                            bArr4[i34] = (byte) i26.g(i32);
                                                        }
                                                        bArr = bArr4;
                                                    } else {
                                                        i26.o(iA10 * i32);
                                                    }
                                                    i33++;
                                                    i32 = 8;
                                                }
                                            } else {
                                                bArr = null;
                                            }
                                            switch (iG2) {
                                                case 14700:
                                                case 16000:
                                                    d10 = 3.0d;
                                                    this.f4979q = (int) (((double) iG2) * d10);
                                                    this.f4980r = (int) (((double) i27) * d10);
                                                    j10 = this.f4982t;
                                                    j11 = aVar.f4985b;
                                                    if (j10 != j11) {
                                                        this.f4982t = j11;
                                                        String strConcat = iG4 != -1 ? "mhm1".concat(String.format(".%02X", Integer.valueOf(iG4))) : "mhm1";
                                                        if (bArr != null || bArr.length <= 0) {
                                                            l0VarF = null;
                                                        } else {
                                                            l0VarF = Uf.E.F(d0.f1725f, bArr);
                                                        }
                                                        z3.r.a aVar2 = new z3.r.a();
                                                        aVar2.f86947a = this.f4968e;
                                                        aVar2.f86958m = p509z3.A.n("video/mp2t");
                                                        aVar2.f86959n = p509z3.A.n("audio/mhm1");
                                                        aVar2.f86932G = this.f4979q;
                                                        aVar2.f86956j = strConcat;
                                                        aVar2.f86962q = l0VarF;
                                                        this.f4969f.f(new p509z3.r(aVar2));
                                                    }
                                                    this.f4983u = true;
                                                    break;
                                                case 22050:
                                                case 24000:
                                                    this.f4979q = (int) (((double) iG2) * d10);
                                                    this.f4980r = (int) (((double) i27) * d10);
                                                    j10 = this.f4982t;
                                                    j11 = aVar.f4985b;
                                                    if (j10 != j11) {
                                                        this.f4982t = j11;
                                                        if (iG4 != -1) {
                                                        }
                                                        if (bArr != null) {
                                                            l0VarF = null;
                                                        } else {
                                                            l0VarF = null;
                                                        }
                                                        z3.r.a aVar3 = new z3.r.a();
                                                        aVar3.f86947a = this.f4968e;
                                                        aVar3.f86958m = p509z3.A.n("video/mp2t");
                                                        aVar3.f86959n = p509z3.A.n("audio/mhm1");
                                                        aVar3.f86932G = this.f4979q;
                                                        aVar3.f86956j = strConcat;
                                                        aVar3.f86962q = l0VarF;
                                                        this.f4969f.f(new p509z3.r(aVar3));
                                                    }
                                                    this.f4983u = true;
                                                    break;
                                                case 29400:
                                                case 32000:
                                                case 58800:
                                                case 64000:
                                                    d10 = 1.5d;
                                                    this.f4979q = (int) (((double) iG2) * d10);
                                                    this.f4980r = (int) (((double) i27) * d10);
                                                    j10 = this.f4982t;
                                                    j11 = aVar.f4985b;
                                                    if (j10 != j11) {
                                                        this.f4982t = j11;
                                                        if (iG4 != -1) {
                                                        }
                                                        if (bArr != null) {
                                                            l0VarF = null;
                                                        } else {
                                                            l0VarF = null;
                                                        }
                                                        z3.r.a aVar4 = new z3.r.a();
                                                        aVar4.f86947a = this.f4968e;
                                                        aVar4.f86958m = p509z3.A.n("video/mp2t");
                                                        aVar4.f86959n = p509z3.A.n("audio/mhm1");
                                                        aVar4.f86932G = this.f4979q;
                                                        aVar4.f86956j = strConcat;
                                                        aVar4.f86962q = l0VarF;
                                                        this.f4969f.f(new p509z3.r(aVar4));
                                                    }
                                                    this.f4983u = true;
                                                    break;
                                                case AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_LOSSLESS /* 44100 */:
                                                case AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS /* 48000 */:
                                                case 88200:
                                                case 96000:
                                                    d10 = 1.0d;
                                                    this.f4979q = (int) (((double) iG2) * d10);
                                                    this.f4980r = (int) (((double) i27) * d10);
                                                    j10 = this.f4982t;
                                                    j11 = aVar.f4985b;
                                                    if (j10 != j11) {
                                                        this.f4982t = j11;
                                                        if (iG4 != -1) {
                                                        }
                                                        if (bArr != null) {
                                                            l0VarF = null;
                                                        } else {
                                                            l0VarF = null;
                                                        }
                                                        z3.r.a aVar5 = new z3.r.a();
                                                        aVar5.f86947a = this.f4968e;
                                                        aVar5.f86958m = p509z3.A.n("video/mp2t");
                                                        aVar5.f86959n = p509z3.A.n("audio/mhm1");
                                                        aVar5.f86932G = this.f4979q;
                                                        aVar5.f86956j = strConcat;
                                                        aVar5.f86962q = l0VarF;
                                                        this.f4969f.f(new p509z3.r(aVar5));
                                                    }
                                                    this.f4983u = true;
                                                    break;
                                                default:
                                                    throw p509z3.B.c("Unsupported sampling rate " + iG2);
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (i25 == 17) {
                            byte[] bArr5 = k11.f1638a;
                            C3.I i35 = new C3.I(bArr5, bArr5.length);
                            if (i35.f()) {
                                i35.o(2);
                                iG = i35.g(13);
                            } else {
                                iG = 0;
                            }
                            this.f4981s = iG;
                        } else if (i25 == 2) {
                            if (this.f4983u) {
                                this.f4973j = false;
                                i10 = 1;
                            } else {
                                i10 = 0;
                            }
                            double d11 = (((double) (this.f4980r - this.f4981s)) * 1000000.0d) / ((double) this.f4979q);
                            long jRound = Math.round(this.f4970g);
                            if (this.f4972i) {
                                this.f4972i = false;
                                this.f4970g = this.f4971h;
                            } else {
                                this.f4970g += d11;
                            }
                            this.f4969f.e(jRound, i10, this.f4977o, 0, null);
                            this.f4983u = false;
                            this.f4981s = 0;
                            this.f4977o = 0;
                        }
                        this.f4967d = 1;
                    }
                }
            }
        }
    }

    @Override // G4.InterfaceC1144l
    public final void d(InterfaceC2808p interfaceC2808p, K.c cVar) {
        cVar.a();
        cVar.b();
        this.f4968e = cVar.f4711e;
        cVar.b();
        this.f4969f = interfaceC2808p.track(cVar.f4710d, 1);
    }

    @Override // G4.InterfaceC1144l
    public final void packetStarted(long j10, int i10) {
        this.f4974k = i10;
        if (!this.f4973j && (this.f4977o != 0 || !this.f4975m)) {
            this.f4972i = true;
        }
        if (j10 != com.google.android.exoplayer2.C.TIME_UNSET) {
            if (this.f4972i) {
                this.f4971h = j10;
            } else {
                this.f4970g = j10;
            }
        }
    }

    @Override // G4.InterfaceC1144l
    public final void seek() {
        this.f4967d = 0;
        this.l = 0;
        this.f4964a.K(2);
        this.f4976n = 0;
        this.f4977o = 0;
        this.f4979q = -2147483647;
        this.f4980r = -1;
        this.f4981s = 0;
        this.f4982t = -1L;
        this.f4983u = false;
        this.f4972i = false;
        this.f4975m = true;
        this.f4973j = true;
        this.f4970g = -9.223372036854776E18d;
        this.f4971h = -9.223372036854776E18d;
    }

    @Override // G4.InterfaceC1144l
    public final void c(boolean z10) {
    }
}
