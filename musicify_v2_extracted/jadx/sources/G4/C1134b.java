package G4;

import Z3.C2794b;
import Z3.InterfaceC2808p;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Objects;

/* JADX INFO: renamed from: G4.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1134b implements InterfaceC1144l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.I f4720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.K f4721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f4725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Z3.M f4726g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4727h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4728i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4729j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f4730k;
    public p509z3.r l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4731m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f4732n;

    public C1134b(String str) {
        this(null, 0, str);
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0212  */
    /* JADX WARN: Code duplicated, block: B:149:0x0254  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // G4.InterfaceC1144l
    public final void b(C3.K k10) {
        int i10;
        int iA;
        int i11;
        int i12;
        int i13;
        String str;
        int i14;
        byte b10;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        this.f4726g.getClass();
        while (k10.a() > 0) {
            int i26 = this.f4727h;
            C3.K k11 = this.f4721b;
            if (i26 == 0) {
                while (k10.a() > 0) {
                    if (this.f4729j) {
                        int iA2 = k10.A();
                        if (iA2 == 119) {
                            this.f4729j = false;
                            this.f4727h = 1;
                            byte[] bArr = k11.f1638a;
                            bArr[0] = 11;
                            bArr[1] = 119;
                            this.f4728i = 2;
                            break;
                        }
                        this.f4729j = iA2 == 11;
                    } else {
                        this.f4729j = k10.A() == 11;
                    }
                }
            } else if (i26 == 1) {
                byte[] bArr2 = k11.f1638a;
                int iMin = Math.min(k10.a(), 128 - this.f4728i);
                k10.k(bArr2, this.f4728i, iMin);
                int i27 = this.f4728i + iMin;
                this.f4728i = i27;
                if (i27 == 128) {
                    C3.I i28 = this.f4720a;
                    i28.m(0);
                    int iE = i28.e();
                    i28.o(40);
                    Object[] objArr = i28.g(5) > 10;
                    i28.m(iE);
                    int[] iArr = C2794b.f28027d;
                    int[] iArr2 = C2794b.f28025b;
                    if (objArr == true) {
                        i28.o(16);
                        int iG = i28.g(2);
                        if (iG == 0) {
                            b10 = 0;
                        } else if (iG != 1) {
                            b10 = iG != 2 ? (byte) -1 : (byte) 2;
                        } else {
                            b10 = 1;
                        }
                        i28.o(3);
                        iA = (i28.g(11) + 1) * 2;
                        int iG2 = i28.g(2);
                        if (iG2 == 3) {
                            i14 = C2794b.f28026c[i28.g(2)];
                            i15 = 3;
                            i16 = 6;
                        } else {
                            int iG3 = i28.g(2);
                            int i29 = C2794b.f28024a[iG3];
                            i14 = iArr2[iG2];
                            i15 = iG3;
                            i16 = i29;
                        }
                        i13 = i16 * 256;
                        int i30 = (iA * i14) / (i16 * 32);
                        int iG4 = i28.g(3);
                        boolean zF = i28.f();
                        i12 = iArr[iG4] + (zF ? 1 : 0);
                        i28.o(10);
                        if (i28.f()) {
                            i28.o(8);
                        }
                        if (iG4 == 0) {
                            i28.o(5);
                            if (i28.f()) {
                                i28.o(8);
                            }
                        }
                        if (b10 == 1 && i28.f()) {
                            i28.o(16);
                        }
                        if (i28.f()) {
                            if (iG4 > 2) {
                                i28.o(2);
                            }
                            if ((iG4 & 1) == 0 || iG4 <= 2) {
                                i21 = 6;
                            } else {
                                i21 = 6;
                                i28.o(6);
                            }
                            if ((iG4 & 4) != 0) {
                                i28.o(i21);
                            }
                            if (zF && i28.f()) {
                                i28.o(5);
                            }
                            if (b10 != 0) {
                                i17 = i15;
                            } else {
                                if (i28.f()) {
                                    i22 = 6;
                                    i28.o(6);
                                } else {
                                    i22 = 6;
                                }
                                if (iG4 == 0 && i28.f()) {
                                    i28.o(i22);
                                }
                                if (i28.f()) {
                                    i28.o(i22);
                                }
                                int iG5 = i28.g(2);
                                if (iG5 == 1) {
                                    i28.o(5);
                                    i24 = 2;
                                } else {
                                    if (iG5 == 2) {
                                        i28.o(12);
                                    } else if (iG5 == 3) {
                                        int iG6 = i28.g(5);
                                        if (i28.f()) {
                                            i28.o(5);
                                            if (i28.f()) {
                                                i25 = 4;
                                                i28.o(4);
                                            } else {
                                                i25 = 4;
                                            }
                                            if (i28.f()) {
                                                i28.o(i25);
                                            }
                                            if (i28.f()) {
                                                i28.o(i25);
                                            }
                                            if (i28.f()) {
                                                i28.o(i25);
                                            }
                                            if (i28.f()) {
                                                i28.o(i25);
                                            }
                                            if (i28.f()) {
                                                i28.o(i25);
                                            }
                                            if (i28.f()) {
                                                i28.o(i25);
                                            }
                                            if (i28.f()) {
                                                if (i28.f()) {
                                                    i28.o(i25);
                                                }
                                                if (i28.f()) {
                                                    i28.o(i25);
                                                }
                                            }
                                        }
                                        if (i28.f()) {
                                            i28.o(5);
                                            if (i28.f()) {
                                                i28.o(7);
                                                if (i28.f()) {
                                                    i23 = 8;
                                                    i28.o(8);
                                                } else {
                                                    i23 = 8;
                                                }
                                            } else {
                                                i23 = 8;
                                            }
                                        } else {
                                            i23 = 8;
                                        }
                                        i24 = 2;
                                        i28.o((iG6 + 2) * i23);
                                        i28.c();
                                    }
                                    i24 = 2;
                                }
                                if (iG4 < i24) {
                                    if (i28.f()) {
                                        i28.o(14);
                                    }
                                    if (iG4 == 0 && i28.f()) {
                                        i28.o(14);
                                    }
                                }
                                if (i28.f()) {
                                    i17 = i15;
                                    if (i17 == 0) {
                                        i28.o(5);
                                    } else {
                                        for (int i31 = 0; i31 < i16; i31++) {
                                            if (i28.f()) {
                                                i28.o(5);
                                            }
                                        }
                                    }
                                } else {
                                    i17 = i15;
                                }
                            }
                        } else {
                            i17 = i15;
                        }
                        if (i28.f()) {
                            i28.o(5);
                            if (iG4 == 2) {
                                i28.o(4);
                            }
                            if (iG4 >= 6) {
                                i28.o(2);
                            }
                            if (i28.f()) {
                                i20 = 8;
                                i28.o(8);
                            } else {
                                i20 = 8;
                            }
                            if (iG4 == 0 && i28.f()) {
                                i28.o(i20);
                            }
                            i18 = 3;
                            if (iG2 < 3) {
                                i28.n();
                            }
                        } else {
                            i18 = 3;
                        }
                        if (b10 == 0 && i17 != i18) {
                            i28.n();
                        }
                        if (b10 == 2 && (i17 == i18 || i28.f())) {
                            i19 = 6;
                            i28.o(6);
                        } else {
                            i19 = 6;
                        }
                        str = (i28.f() && i28.g(i19) == 1 && i28.g(8) == 1) ? MimeTypes.AUDIO_E_AC3_JOC : MimeTypes.AUDIO_E_AC3;
                        i10 = i30;
                    } else {
                        i28.o(32);
                        int iG7 = i28.g(2);
                        String str2 = iG7 == 3 ? null : MimeTypes.AUDIO_AC3;
                        int iG8 = i28.g(6);
                        i10 = C2794b.f28028e[iG8 / 2] * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
                        iA = C2794b.a(iG7, iG8);
                        i28.o(8);
                        int iG9 = i28.g(3);
                        if ((iG9 & 1) == 0 || iG9 == 1) {
                            i11 = 2;
                        } else {
                            i11 = 2;
                            i28.o(2);
                        }
                        if ((iG9 & 4) != 0) {
                            i28.o(i11);
                        }
                        if (iG9 == i11) {
                            i28.o(i11);
                        }
                        int i32 = iG7 < 3 ? iArr2[iG7] : -1;
                        i12 = iArr[iG9] + (i28.f() ? 1 : 0);
                        String str3 = str2;
                        i13 = 1536;
                        str = str3;
                        i14 = i32;
                    }
                    p509z3.r rVar = this.l;
                    if (rVar == null || i12 != rVar.f86885G || i14 != rVar.f86886H || !Objects.equals(str, rVar.f86915o)) {
                        z3.r.a aVar = new z3.r.a();
                        aVar.f86947a = this.f4725f;
                        aVar.f86958m = p509z3.A.n(this.f4724e);
                        aVar.f86959n = p509z3.A.n(str);
                        aVar.f86931F = i12;
                        aVar.f86932G = i14;
                        aVar.f86950d = this.f4722c;
                        aVar.f86952f = this.f4723d;
                        aVar.f86955i = i10;
                        if (MimeTypes.AUDIO_AC3.equals(str)) {
                            aVar.f86954h = i10;
                        }
                        p509z3.r rVar2 = new p509z3.r(aVar);
                        this.l = rVar2;
                        this.f4726g.f(rVar2);
                    }
                    this.f4731m = iA;
                    this.f4730k = (((long) i13) * 1000000) / ((long) this.l.f86886H);
                    k11.N(0);
                    this.f4726g.b(128, k11);
                    this.f4727h = 2;
                }
            } else if (i26 == 2) {
                int iMin2 = Math.min(k10.a(), this.f4731m - this.f4728i);
                this.f4726g.b(iMin2, k10);
                int i33 = this.f4728i + iMin2;
                this.f4728i = i33;
                if (i33 == this.f4731m) {
                    F3.m.y(this.f4732n != com.google.android.exoplayer2.C.TIME_UNSET);
                    this.f4726g.e(this.f4732n, 1, this.f4731m, 0, null);
                    this.f4732n += this.f4730k;
                    this.f4727h = 0;
                }
            }
        }
    }

    @Override // G4.InterfaceC1144l
    public final void d(InterfaceC2808p interfaceC2808p, K.c cVar) {
        cVar.a();
        cVar.b();
        this.f4725f = cVar.f4711e;
        cVar.b();
        this.f4726g = interfaceC2808p.track(cVar.f4710d, 1);
    }

    @Override // G4.InterfaceC1144l
    public final void packetStarted(long j10, int i10) {
        this.f4732n = j10;
    }

    @Override // G4.InterfaceC1144l
    public final void seek() {
        this.f4727h = 0;
        this.f4728i = 0;
        this.f4729j = false;
        this.f4732n = com.google.android.exoplayer2.C.TIME_UNSET;
    }

    public C1134b(String str, int i10, String str2) {
        C3.I i11 = new C3.I(new byte[128], 128);
        this.f4720a = i11;
        this.f4721b = new C3.K(i11.f1630a);
        this.f4727h = 0;
        this.f4732n = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f4722c = str;
        this.f4723d = i10;
        this.f4724e = str2;
    }

    @Override // G4.InterfaceC1144l
    public final void c(boolean z10) {
    }
}
