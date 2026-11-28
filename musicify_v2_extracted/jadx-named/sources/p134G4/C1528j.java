package p134G4;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.math.RoundingMode;
import java.util.concurrent.atomic.AtomicInteger;
import p047C3.C0495I;
import p047C3.C0497K;
import p047C3.C0519d0;
import p112F3.C1255m;
import p512Yf.C7992b;
import p521Z3.C8199m;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8202p;
import p987z3.C25700A;
import p987z3.C25701B;
import p987z3.C25739r;

/* JADX INFO: renamed from: G4.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1528j implements InterfaceC1530l {

    /* JADX INFO: renamed from: a */
    public final C0497K f4809a;

    /* JADX INFO: renamed from: c */
    public final String f4811c;

    /* JADX INFO: renamed from: d */
    public final int f4812d;

    /* JADX INFO: renamed from: f */
    public String f4814f;

    /* JADX INFO: renamed from: g */
    public InterfaceC8183M f4815g;

    /* JADX INFO: renamed from: i */
    public int f4817i;

    /* JADX INFO: renamed from: j */
    public int f4818j;

    /* JADX INFO: renamed from: k */
    public long f4819k;

    /* JADX INFO: renamed from: l */
    public C25739r f4820l;

    /* JADX INFO: renamed from: m */
    public int f4821m;

    /* JADX INFO: renamed from: n */
    public int f4822n;

    /* JADX INFO: renamed from: h */
    public int f4816h = 0;

    /* JADX INFO: renamed from: q */
    public long f4825q = C16311C.TIME_UNSET;

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f4810b = new AtomicInteger();

    /* JADX INFO: renamed from: o */
    public int f4823o = -1;

    /* JADX INFO: renamed from: p */
    public int f4824p = -1;

    /* JADX INFO: renamed from: e */
    public final String f4813e = "video/mp2t";

    public C1528j(String str, int i10, int i11) {
        this.f4809a = new C0497K(new byte[i11]);
        this.f4811c = str;
        this.f4812d = i10;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m2632a(C0497K c0497k, byte[] bArr, int i10) {
        int iMin = Math.min(c0497k.m885a(), i10 - this.f4817i);
        c0497k.m892k(bArr, this.f4817i, iMin);
        int i11 = this.f4817i + iMin;
        this.f4817i = i11;
        return i11 == i10;
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: b */
    public final void mo2621b(C0497K c0497k) throws C25701B {
        int i10;
        byte b10;
        int i11;
        byte b11;
        int i12;
        int i13;
        int iM855g;
        int iM855g2;
        int iM855g3;
        int i14;
        long jM977V;
        int i15;
        int i16;
        long jM977V2;
        int iM855g4;
        int i17;
        int i18;
        int i19;
        int i20 = 4;
        this.f4815g.getClass();
        while (c0497k.m885a() > 0) {
            int i21 = this.f4816h;
            C0497K c0497k2 = this.f4809a;
            switch (i21) {
                case 0:
                    while (true) {
                        if (c0497k.m885a() <= 0) {
                            i20 = 4;
                        }
                        int i22 = this.f4818j << 8;
                        this.f4818j = i22;
                        int iM870A = i22 | c0497k.m870A();
                        this.f4818j = iM870A;
                        int iM10736b = C8199m.m10736b(iM870A);
                        this.f4822n = iM10736b;
                        if (iM10736b != 0) {
                            byte[] bArr = c0497k2.f1631a;
                            int i23 = this.f4818j;
                            bArr[0] = (byte) ((i23 >> 24) & 255);
                            bArr[1] = (byte) ((i23 >> 16) & 255);
                            bArr[2] = (byte) ((i23 >> 8) & 255);
                            bArr[3] = (byte) (i23 & 255);
                            i20 = 4;
                            this.f4817i = 4;
                            this.f4818j = 0;
                            if (iM10736b != 3 && iM10736b != 4) {
                                if (iM10736b == 1) {
                                    this.f4816h = 1;
                                } else {
                                    this.f4816h = 2;
                                }
                            }
                            this.f4816h = 4;
                        }
                        break;
                        break;
                    }
                    break;
                case 1:
                    if (m2632a(c0497k, c0497k2.f1631a, 18)) {
                        byte[] bArr2 = c0497k2.f1631a;
                        if (this.f4820l == null) {
                            String str = this.f4814f;
                            C0495I c0495iM10737c = C8199m.m10737c(bArr2);
                            c0495iM10737c.m863o(60);
                            int i24 = C8199m.f28505a[c0495iM10737c.m855g(6)];
                            int i25 = C8199m.f28506b[c0495iM10737c.m855g(4)];
                            int iM855g5 = c0495iM10737c.m855g(5);
                            int i26 = iM855g5 >= 29 ? -1 : (C8199m.f28507c[iM855g5] * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE) / 2;
                            c0495iM10737c.m863o(10);
                            int i27 = i24 + (c0495iM10737c.m855g(2) > 0 ? 1 : 0);
                            C25739r.a aVar = new C25739r.a();
                            aVar.f88880a = str;
                            aVar.f88892m = C25700A.m32069n(this.f4813e);
                            aVar.f88893n = C25700A.m32069n(MimeTypes.AUDIO_DTS);
                            aVar.f88887h = i26;
                            aVar.f88864F = i27;
                            aVar.f88865G = i25;
                            aVar.f88897r = null;
                            aVar.f88883d = this.f4811c;
                            aVar.f88885f = this.f4812d;
                            C25739r c25739r = new C25739r(aVar);
                            this.f4820l = c25739r;
                            this.f4815g.mo5385f(c25739r);
                        }
                        this.f4821m = C8199m.m10735a(bArr2);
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
                            this.f4819k = C7992b.m10449i1(C0519d0.m975T(this.f4820l.f88817H, (((i11 >> 2) | i10) + 1) * 32));
                            c0497k2.m883N(0);
                            this.f4815g.mo7219b(18, c0497k2);
                            this.f4816h = 6;
                        } else {
                            i10 = (bArr2[5] & 1) << 6;
                            b10 = bArr2[4];
                        }
                        i11 = b10 & 252;
                        this.f4819k = C7992b.m10449i1(C0519d0.m975T(this.f4820l.f88817H, (((i11 >> 2) | i10) + 1) * 32));
                        c0497k2.m883N(0);
                        this.f4815g.mo7219b(18, c0497k2);
                        this.f4816h = 6;
                    }
                    i20 = 4;
                    break;
                case 2:
                    if (m2632a(c0497k, c0497k2.f1631a, 7)) {
                        C0495I c0495iM10737c2 = C8199m.m10737c(c0497k2.f1631a);
                        c0495iM10737c2.m863o(42);
                        this.f4823o = c0495iM10737c2.m855g(c0495iM10737c2.m854f() ? 12 : 8) + 1;
                        this.f4816h = 3;
                    }
                    i20 = 4;
                    break;
                case 3:
                    int i28 = i20;
                    int i29 = 8;
                    if (m2632a(c0497k, c0497k2.f1631a, this.f4823o)) {
                        C0495I c0495iM10737c3 = C8199m.m10737c(c0497k2.f1631a);
                        c0495iM10737c3.m863o(40);
                        int iM855g6 = c0495iM10737c3.m855g(2);
                        if (c0495iM10737c3.m854f()) {
                            i12 = 20;
                            i13 = 12;
                        } else {
                            i12 = 16;
                            i13 = 8;
                        }
                        c0495iM10737c3.m863o(i13);
                        int iM855g7 = c0495iM10737c3.m855g(i12) + 1;
                        boolean zM854f = c0495iM10737c3.m854f();
                        if (zM854f) {
                            iM855g = c0495iM10737c3.m855g(2);
                            iM855g2 = (c0495iM10737c3.m855g(3) + 1) * 512;
                            if (c0495iM10737c3.m854f()) {
                                c0495iM10737c3.m863o(36);
                            }
                            int iM855g8 = c0495iM10737c3.m855g(3) + 1;
                            int iM855g9 = c0495iM10737c3.m855g(3) + 1;
                            if (iM855g8 != 1 || iM855g9 != 1) {
                                throw C25701B.m32073c("Multiple audio presentations or assets not supported");
                            }
                            int i30 = iM855g6 + 1;
                            int iM855g10 = c0495iM10737c3.m855g(i30);
                            int i31 = 0;
                            while (i31 < i30) {
                                if (((iM855g10 >> i31) & 1) == 1) {
                                    c0495iM10737c3.m863o(i29);
                                }
                                i31++;
                                i29 = 8;
                            }
                            if (c0495iM10737c3.m854f()) {
                                c0495iM10737c3.m863o(2);
                                int iM855g11 = (c0495iM10737c3.m855g(2) + 1) << 2;
                                int iM855g12 = c0495iM10737c3.m855g(2) + 1;
                                for (int i32 = 0; i32 < iM855g12; i32++) {
                                    c0495iM10737c3.m863o(iM855g11);
                                }
                            }
                        } else {
                            iM855g = -1;
                            iM855g2 = 0;
                        }
                        c0495iM10737c3.m863o(i12);
                        c0495iM10737c3.m863o(12);
                        if (zM854f) {
                            if (c0495iM10737c3.m854f()) {
                                c0495iM10737c3.m863o(i28);
                            }
                            if (c0495iM10737c3.m854f()) {
                                c0495iM10737c3.m863o(24);
                            }
                            if (c0495iM10737c3.m854f()) {
                                c0495iM10737c3.m864p(c0495iM10737c3.m855g(10) + 1);
                            }
                            c0495iM10737c3.m863o(5);
                            int i33 = C8199m.f28508d[c0495iM10737c3.m855g(4)];
                            iM855g3 = c0495iM10737c3.m855g(8) + 1;
                            i14 = i33;
                        } else {
                            iM855g3 = -1;
                            i14 = -2147483647;
                        }
                        if (zM854f) {
                            if (iM855g == 0) {
                                i15 = 32000;
                            } else if (iM855g == 1) {
                                i15 = 44100;
                            } else {
                                if (iM855g != 2) {
                                    throw C25701B.m32071a(null, "Unsupported reference clock code in DTS HD header: " + iM855g);
                                }
                                i15 = 48000;
                            }
                            long j10 = i15;
                            int i34 = C0519d0.f1713a;
                            jM977V = C0519d0.m977V(iM855g2, 1000000L, j10, RoundingMode.DOWN);
                        } else {
                            jM977V = -9223372036854775807L;
                        }
                        m2633e(new C8199m.a(iM855g3, jM977V, MimeTypes.AUDIO_DTS_EXPRESS, i14, iM855g7));
                        this.f4821m = iM855g7;
                        this.f4819k = jM977V == C16311C.TIME_UNSET ? 0L : jM977V;
                        c0497k2.m883N(0);
                        this.f4815g.mo7219b(this.f4823o, c0497k2);
                        this.f4816h = 6;
                    }
                    i20 = 4;
                    break;
                case 4:
                    i16 = i20;
                    if (m2632a(c0497k, c0497k2.f1631a, 6)) {
                        C0495I c0495iM10737c4 = C8199m.m10737c(c0497k2.f1631a);
                        c0495iM10737c4.m863o(32);
                        int iM10738d = C8199m.m10738d(c0495iM10737c4, C8199m.f28513i) + 1;
                        this.f4824p = iM10738d;
                        int i35 = this.f4817i;
                        if (i35 > iM10738d) {
                            int i36 = i35 - iM10738d;
                            this.f4817i = i35 - i36;
                            c0497k.m883N(c0497k.f1632b - i36);
                        }
                        this.f4816h = 5;
                    }
                    i20 = i16;
                    break;
                case 5:
                    if (m2632a(c0497k, c0497k2.f1631a, this.f4824p)) {
                        byte[] bArr3 = c0497k2.f1631a;
                        AtomicInteger atomicInteger = this.f4810b;
                        i16 = i20;
                        C0495I c0495iM10737c5 = C8199m.m10737c(bArr3);
                        int i37 = c0495iM10737c5.m855g(32) == 1078008818 ? 1 : 0;
                        int iM10738d2 = C8199m.m10738d(c0495iM10737c5, C8199m.f28509e);
                        int i38 = iM10738d2 + 1;
                        if (i37 == 0) {
                            jM977V2 = -9223372036854775807L;
                            iM855g4 = -2147483647;
                        } else {
                            if (!c0495iM10737c5.m854f()) {
                                throw C25701B.m32073c("Only supports full channel mask-based audio presentation");
                            }
                            int i39 = iM10738d2 - 1;
                            int i40 = ((bArr3[i39] << 8) & 65535) | (bArr3[iM10738d2] & 255);
                            int i41 = C0519d0.f1713a;
                            int i42 = 65535;
                            for (int i43 = 0; i43 < i39; i43++) {
                                byte b13 = bArr3[i43];
                                int[] iArr = C0519d0.f1727o;
                                int i44 = (((i42 << 4) & 65535) ^ iArr[(((b13 & 255) >> 4) ^ ((i42 >> 12) & 255)) & 255]) & 65535;
                                i42 = (((i44 << 4) & 65535) ^ iArr[((b13 & 15) ^ ((i44 >> 12) & 255)) & 255]) & 65535;
                            }
                            if (i40 != i42) {
                                throw C25701B.m32071a(null, "CRC check failed");
                            }
                            int iM855g13 = c0495iM10737c5.m855g(2);
                            if (iM855g13 != 0) {
                                if (iM855g13 == 1) {
                                    i18 = 480;
                                } else {
                                    if (iM855g13 != 2) {
                                        throw C25701B.m32071a(null, "Unsupported base duration index in DTS UHD header: " + iM855g13);
                                    }
                                    i18 = C13449BR.showDescription;
                                }
                                i17 = 3;
                            } else {
                                i17 = 3;
                                i18 = 512;
                            }
                            int iM855g14 = (c0495iM10737c5.m855g(i17) + 1) * i18;
                            int iM855g15 = c0495iM10737c5.m855g(2);
                            if (iM855g15 == 0) {
                                i19 = 32000;
                            } else if (iM855g15 == 1) {
                                i19 = 44100;
                            } else {
                                if (iM855g15 != 2) {
                                    throw C25701B.m32071a(null, "Unsupported clock rate index in DTS UHD header: " + iM855g15);
                                }
                                i19 = 48000;
                            }
                            if (c0495iM10737c5.m854f()) {
                                c0495iM10737c5.m863o(36);
                            }
                            iM855g4 = i19 * (1 << c0495iM10737c5.m855g(2));
                            jM977V2 = C0519d0.m977V(iM855g14, 1000000L, i19, RoundingMode.DOWN);
                        }
                        int iM10738d3 = 0;
                        for (int i45 = 0; i45 < i37; i45++) {
                            iM10738d3 += C8199m.m10738d(c0495iM10737c5, C8199m.f28510f);
                        }
                        if (i37 != 0) {
                            atomicInteger.set(C8199m.m10738d(c0495iM10737c5, C8199m.f28511g));
                        }
                        int iM10738d4 = iM10738d3 + (atomicInteger.get() != 0 ? C8199m.m10738d(c0495iM10737c5, C8199m.f28512h) : 0) + i38;
                        long j11 = jM977V2;
                        C8199m.a aVar2 = new C8199m.a(2, j11, "audio/vnd.dts.uhd;profile=p2", iM855g4, iM10738d4);
                        if (this.f4822n == 3) {
                            m2633e(aVar2);
                        }
                        this.f4821m = iM10738d4;
                        this.f4819k = j11 == C16311C.TIME_UNSET ? 0L : j11;
                        c0497k2.m883N(0);
                        this.f4815g.mo7219b(this.f4824p, c0497k2);
                        this.f4816h = 6;
                        i20 = i16;
                    } else {
                        continue;
                    }
                    break;
                case 6:
                    int iMin = Math.min(c0497k.m885a(), this.f4821m - this.f4817i);
                    this.f4815g.mo7219b(iMin, c0497k);
                    int i46 = this.f4817i + iMin;
                    this.f4817i = i46;
                    if (i46 == this.f4821m) {
                        C1255m.m2211y(this.f4825q != C16311C.TIME_UNSET);
                        this.f4815g.mo5384e(this.f4825q, this.f4822n == i20 ? 0 : 1, this.f4821m, 0, null);
                        this.f4825q += this.f4819k;
                        this.f4816h = 0;
                    }
                    break;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: d */
    public final void mo2623d(InterfaceC8202p interfaceC8202p, InterfaceC1515K.c cVar) {
        cVar.m2611a();
        cVar.m2612b();
        this.f4814f = cVar.f4733e;
        cVar.m2612b();
        this.f4815g = interfaceC8202p.track(cVar.f4732d, 1);
    }

    /* JADX INFO: renamed from: e */
    public final void m2633e(C8199m.a aVar) {
        int i10;
        int i11 = aVar.f28515b;
        if (i11 == -2147483647 || (i10 = aVar.f28516c) == -1) {
            return;
        }
        C25739r c25739r = this.f4820l;
        String str = aVar.f28514a;
        if (c25739r != null && i10 == c25739r.f88816G && i11 == c25739r.f88817H && str.equals(c25739r.f88847o)) {
            return;
        }
        C25739r c25739r2 = this.f4820l;
        C25739r.a aVar2 = c25739r2 == null ? new C25739r.a() : c25739r2.m32155a();
        aVar2.f88880a = this.f4814f;
        aVar2.f88892m = C25700A.m32069n(this.f4813e);
        aVar2.f88893n = C25700A.m32069n(str);
        aVar2.f88864F = i10;
        aVar2.f88865G = i11;
        aVar2.f88883d = this.f4811c;
        aVar2.f88885f = this.f4812d;
        C25739r c25739r3 = new C25739r(aVar2);
        this.f4820l = c25739r3;
        this.f4815g.mo5385f(c25739r3);
    }

    @Override // p134G4.InterfaceC1530l
    public final void packetStarted(long j10, int i10) {
        this.f4825q = j10;
    }

    @Override // p134G4.InterfaceC1530l
    public final void seek() {
        this.f4816h = 0;
        this.f4817i = 0;
        this.f4818j = 0;
        this.f4825q = C16311C.TIME_UNSET;
        this.f4810b.set(0);
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: c */
    public final void mo2622c(boolean z10) {
    }
}
