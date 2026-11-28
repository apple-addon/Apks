package G4;

import C3.d0;
import Z3.C2805m;
import Z3.InterfaceC2808p;
import com.apple.android.music.playback.BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.util.MimeTypes;
import java.math.RoundingMode;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: G4.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1142j implements InterfaceC1144l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.K f4783a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4786d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f4788f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Z3.M f4789g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4791i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4792j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f4793k;
    public p509z3.r l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4794m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4795n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4790h = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f4798q = com.google.android.exoplayer2.C.TIME_UNSET;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f4784b = new AtomicInteger();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4796o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4797p = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4787e = "video/mp2t";

    public C1142j(String str, int i10, int i11) {
        this.f4783a = new C3.K(new byte[i11]);
        this.f4785c = str;
        this.f4786d = i10;
    }

    public final boolean a(C3.K k10, byte[] bArr, int i10) {
        int iMin = Math.min(k10.a(), i10 - this.f4791i);
        k10.k(bArr, this.f4791i, iMin);
        int i11 = this.f4791i + iMin;
        this.f4791i = i11;
        return i11 == i10;
    }

    @Override // G4.InterfaceC1144l
    public final void b(C3.K k10) throws p509z3.B {
        int i10;
        byte b10;
        int i11;
        byte b11;
        int i12;
        int i13;
        int iG;
        int iG2;
        int iG3;
        int i14;
        long jV;
        int i15;
        int i16;
        long jV2;
        int iG4;
        int i17;
        int i18;
        int i19;
        int i20 = 4;
        this.f4789g.getClass();
        while (k10.a() > 0) {
            int i21 = this.f4790h;
            C3.K k11 = this.f4783a;
            switch (i21) {
                case 0:
                    while (true) {
                        if (k10.a() <= 0) {
                            i20 = 4;
                        }
                        int i22 = this.f4792j << 8;
                        this.f4792j = i22;
                        int iA = i22 | k10.A();
                        this.f4792j = iA;
                        int iB = C2805m.b(iA);
                        this.f4795n = iB;
                        if (iB != 0) {
                            byte[] bArr = k11.f1638a;
                            int i23 = this.f4792j;
                            bArr[0] = (byte) ((i23 >> 24) & 255);
                            bArr[1] = (byte) ((i23 >> 16) & 255);
                            bArr[2] = (byte) ((i23 >> 8) & 255);
                            bArr[3] = (byte) (i23 & 255);
                            i20 = 4;
                            this.f4791i = 4;
                            this.f4792j = 0;
                            if (iB != 3 && iB != 4) {
                                if (iB == 1) {
                                    this.f4790h = 1;
                                } else {
                                    this.f4790h = 2;
                                }
                            }
                            this.f4790h = 4;
                        }
                        break;
                        break;
                    }
                    break;
                case 1:
                    if (a(k10, k11.f1638a, 18)) {
                        byte[] bArr2 = k11.f1638a;
                        if (this.l == null) {
                            String str = this.f4788f;
                            C3.I iC = C2805m.c(bArr2);
                            iC.o(60);
                            int i24 = C2805m.f28108a[iC.g(6)];
                            int i25 = C2805m.f28109b[iC.g(4)];
                            int iG5 = iC.g(5);
                            int i26 = iG5 >= 29 ? -1 : (C2805m.f28110c[iG5] * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE) / 2;
                            iC.o(10);
                            int i27 = i24 + (iC.g(2) > 0 ? 1 : 0);
                            z3.r.a aVar = new z3.r.a();
                            aVar.f86947a = str;
                            aVar.f86958m = p509z3.A.n(this.f4787e);
                            aVar.f86959n = p509z3.A.n(MimeTypes.AUDIO_DTS);
                            aVar.f86954h = i26;
                            aVar.f86931F = i27;
                            aVar.f86932G = i25;
                            aVar.f86963r = null;
                            aVar.f86950d = this.f4785c;
                            aVar.f86952f = this.f4786d;
                            p509z3.r rVar = new p509z3.r(aVar);
                            this.l = rVar;
                            this.f4789g.f(rVar);
                        }
                        this.f4794m = C2805m.a(bArr2);
                        byte b12 = bArr2[0];
                        if (b12 != -2) {
                            if (b12 == -1) {
                                i10 = (bArr2[4] & 7) << 4;
                                b11 = bArr2[7];
                            } else if (b12 != 31) {
                                i10 = (bArr2[4] & 1) << 6;
                                b10 = bArr2[5];
                            } else {
                                i10 = (bArr2[5] & 7) << 4;
                                b11 = bArr2[6];
                            }
                            i11 = b11 & 60;
                            this.f4793k = Yf.b.i1(d0.T(this.l.f86886H, (((i11 >> 2) | i10) + 1) * 32));
                            k11.N(0);
                            this.f4789g.b(18, k11);
                            this.f4790h = 6;
                        } else {
                            i10 = (bArr2[5] & 1) << 6;
                            b10 = bArr2[4];
                        }
                        i11 = b10 & 252;
                        this.f4793k = Yf.b.i1(d0.T(this.l.f86886H, (((i11 >> 2) | i10) + 1) * 32));
                        k11.N(0);
                        this.f4789g.b(18, k11);
                        this.f4790h = 6;
                    }
                    i20 = 4;
                    break;
                case 2:
                    if (a(k10, k11.f1638a, 7)) {
                        C3.I iC2 = C2805m.c(k11.f1638a);
                        iC2.o(42);
                        this.f4796o = iC2.g(iC2.f() ? 12 : 8) + 1;
                        this.f4790h = 3;
                    }
                    i20 = 4;
                    break;
                case 3:
                    int i28 = i20;
                    int i29 = 8;
                    if (a(k10, k11.f1638a, this.f4796o)) {
                        C3.I iC3 = C2805m.c(k11.f1638a);
                        iC3.o(40);
                        int iG6 = iC3.g(2);
                        if (iC3.f()) {
                            i12 = 20;
                            i13 = 12;
                        } else {
                            i12 = 16;
                            i13 = 8;
                        }
                        iC3.o(i13);
                        int iG7 = iC3.g(i12) + 1;
                        boolean zF = iC3.f();
                        if (zF) {
                            iG = iC3.g(2);
                            iG2 = (iC3.g(3) + 1) * 512;
                            if (iC3.f()) {
                                iC3.o(36);
                            }
                            int iG8 = iC3.g(3) + 1;
                            int iG9 = iC3.g(3) + 1;
                            if (iG8 != 1 || iG9 != 1) {
                                throw p509z3.B.c("Multiple audio presentations or assets not supported");
                            }
                            int i30 = iG6 + 1;
                            int iG10 = iC3.g(i30);
                            int i31 = 0;
                            while (i31 < i30) {
                                if (((iG10 >> i31) & 1) == 1) {
                                    iC3.o(i29);
                                }
                                i31++;
                                i29 = 8;
                            }
                            if (iC3.f()) {
                                iC3.o(2);
                                int iG11 = (iC3.g(2) + 1) << 2;
                                int iG12 = iC3.g(2) + 1;
                                for (int i32 = 0; i32 < iG12; i32++) {
                                    iC3.o(iG11);
                                }
                            }
                        } else {
                            iG = -1;
                            iG2 = 0;
                        }
                        iC3.o(i12);
                        iC3.o(12);
                        if (zF) {
                            if (iC3.f()) {
                                iC3.o(i28);
                            }
                            if (iC3.f()) {
                                iC3.o(24);
                            }
                            if (iC3.f()) {
                                iC3.p(iC3.g(10) + 1);
                            }
                            iC3.o(5);
                            int i33 = C2805m.f28111d[iC3.g(4)];
                            iG3 = iC3.g(8) + 1;
                            i14 = i33;
                        } else {
                            iG3 = -1;
                            i14 = -2147483647;
                        }
                        if (zF) {
                            if (iG == 0) {
                                i15 = 32000;
                            } else if (iG == 1) {
                                i15 = 44100;
                            } else {
                                if (iG != 2) {
                                    throw p509z3.B.a(null, "Unsupported reference clock code in DTS HD header: " + iG);
                                }
                                i15 = 48000;
                            }
                            long j10 = i15;
                            int i34 = d0.f1720a;
                            jV = d0.V(iG2, 1000000L, j10, RoundingMode.DOWN);
                        } else {
                            jV = -9223372036854775807L;
                        }
                        e(new C2805m.a(iG3, jV, MimeTypes.AUDIO_DTS_EXPRESS, i14, iG7));
                        this.f4794m = iG7;
                        this.f4793k = jV == com.google.android.exoplayer2.C.TIME_UNSET ? 0L : jV;
                        k11.N(0);
                        this.f4789g.b(this.f4796o, k11);
                        this.f4790h = 6;
                    }
                    i20 = 4;
                    break;
                case 4:
                    i16 = i20;
                    if (a(k10, k11.f1638a, 6)) {
                        C3.I iC4 = C2805m.c(k11.f1638a);
                        iC4.o(32);
                        int iD = C2805m.d(iC4, C2805m.f28116i) + 1;
                        this.f4797p = iD;
                        int i35 = this.f4791i;
                        if (i35 > iD) {
                            int i36 = i35 - iD;
                            this.f4791i = i35 - i36;
                            k10.N(k10.f1639b - i36);
                        }
                        this.f4790h = 5;
                    }
                    i20 = i16;
                    break;
                case 5:
                    if (a(k10, k11.f1638a, this.f4797p)) {
                        byte[] bArr3 = k11.f1638a;
                        AtomicInteger atomicInteger = this.f4784b;
                        i16 = i20;
                        C3.I iC5 = C2805m.c(bArr3);
                        int i37 = iC5.g(32) == 1078008818 ? 1 : 0;
                        int iD2 = C2805m.d(iC5, C2805m.f28112e);
                        int i38 = iD2 + 1;
                        if (i37 == 0) {
                            jV2 = -9223372036854775807L;
                            iG4 = -2147483647;
                        } else {
                            if (!iC5.f()) {
                                throw p509z3.B.c("Only supports full channel mask-based audio presentation");
                            }
                            int i39 = iD2 - 1;
                            int i40 = ((bArr3[i39] << 8) & 65535) | (bArr3[iD2] & 255);
                            int i41 = d0.f1720a;
                            int i42 = 65535;
                            for (int i43 = 0; i43 < i39; i43++) {
                                byte b13 = bArr3[i43];
                                int[] iArr = d0.f1733o;
                                int i44 = (((i42 << 4) & 65535) ^ iArr[(((b13 & 255) >> 4) ^ ((i42 >> 12) & 255)) & 255]) & 65535;
                                i42 = (((i44 << 4) & 65535) ^ iArr[((b13 & 15) ^ ((i44 >> 12) & 255)) & 255]) & 65535;
                            }
                            if (i40 != i42) {
                                throw p509z3.B.a(null, "CRC check failed");
                            }
                            int iG13 = iC5.g(2);
                            if (iG13 != 0) {
                                if (iG13 == 1) {
                                    i18 = 480;
                                } else {
                                    if (iG13 != 2) {
                                        throw p509z3.B.a(null, "Unsupported base duration index in DTS UHD header: " + iG13);
                                    }
                                    i18 = BR.showDescription;
                                }
                                i17 = 3;
                            } else {
                                i17 = 3;
                                i18 = 512;
                            }
                            int iG14 = (iC5.g(i17) + 1) * i18;
                            int iG15 = iC5.g(2);
                            if (iG15 == 0) {
                                i19 = 32000;
                            } else if (iG15 == 1) {
                                i19 = 44100;
                            } else {
                                if (iG15 != 2) {
                                    throw p509z3.B.a(null, "Unsupported clock rate index in DTS UHD header: " + iG15);
                                }
                                i19 = 48000;
                            }
                            if (iC5.f()) {
                                iC5.o(36);
                            }
                            iG4 = i19 * (1 << iC5.g(2));
                            jV2 = d0.V(iG14, 1000000L, i19, RoundingMode.DOWN);
                        }
                        int iD3 = 0;
                        for (int i45 = 0; i45 < i37; i45++) {
                            iD3 += C2805m.d(iC5, C2805m.f28113f);
                        }
                        if (i37 != 0) {
                            atomicInteger.set(C2805m.d(iC5, C2805m.f28114g));
                        }
                        int iD4 = iD3 + (atomicInteger.get() != 0 ? C2805m.d(iC5, C2805m.f28115h) : 0) + i38;
                        long j11 = jV2;
                        C2805m.a aVar2 = new C2805m.a(2, j11, "audio/vnd.dts.uhd;profile=p2", iG4, iD4);
                        if (this.f4795n == 3) {
                            e(aVar2);
                        }
                        this.f4794m = iD4;
                        this.f4793k = j11 == com.google.android.exoplayer2.C.TIME_UNSET ? 0L : j11;
                        k11.N(0);
                        this.f4789g.b(this.f4797p, k11);
                        this.f4790h = 6;
                        i20 = i16;
                    } else {
                        continue;
                    }
                    break;
                case 6:
                    int iMin = Math.min(k10.a(), this.f4794m - this.f4791i);
                    this.f4789g.b(iMin, k10);
                    int i46 = this.f4791i + iMin;
                    this.f4791i = i46;
                    if (i46 == this.f4794m) {
                        F3.m.y(this.f4798q != com.google.android.exoplayer2.C.TIME_UNSET);
                        this.f4789g.e(this.f4798q, this.f4795n == i20 ? 0 : 1, this.f4794m, 0, null);
                        this.f4798q += this.f4793k;
                        this.f4790h = 0;
                    }
                    break;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // G4.InterfaceC1144l
    public final void d(InterfaceC2808p interfaceC2808p, K.c cVar) {
        cVar.a();
        cVar.b();
        this.f4788f = cVar.f4711e;
        cVar.b();
        this.f4789g = interfaceC2808p.track(cVar.f4710d, 1);
    }

    public final void e(C2805m.a aVar) {
        int i10;
        int i11 = aVar.f28118b;
        if (i11 == -2147483647 || (i10 = aVar.f28119c) == -1) {
            return;
        }
        p509z3.r rVar = this.l;
        String str = aVar.f28117a;
        if (rVar != null && i10 == rVar.f86885G && i11 == rVar.f86886H && str.equals(rVar.f86915o)) {
            return;
        }
        p509z3.r rVar2 = this.l;
        z3.r.a aVar2 = rVar2 == null ? new z3.r.a() : rVar2.a();
        aVar2.f86947a = this.f4788f;
        aVar2.f86958m = p509z3.A.n(this.f4787e);
        aVar2.f86959n = p509z3.A.n(str);
        aVar2.f86931F = i10;
        aVar2.f86932G = i11;
        aVar2.f86950d = this.f4785c;
        aVar2.f86952f = this.f4786d;
        p509z3.r rVar3 = new p509z3.r(aVar2);
        this.l = rVar3;
        this.f4789g.f(rVar3);
    }

    @Override // G4.InterfaceC1144l
    public final void packetStarted(long j10, int i10) {
        this.f4798q = j10;
    }

    @Override // G4.InterfaceC1144l
    public final void seek() {
        this.f4790h = 0;
        this.f4791i = 0;
        this.f4792j = 0;
        this.f4798q = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f4784b.set(0);
    }

    @Override // G4.InterfaceC1144l
    public final void c(boolean z10) {
    }
}
