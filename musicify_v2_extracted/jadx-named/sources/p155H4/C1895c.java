package p155H4;

import android.util.Pair;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.audio.WavUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.math.RoundingMode;
import java.nio.ByteOrder;
import java.util.Arrays;
import p047C3.C0497K;
import p047C3.C0519d0;
import p047C3.C0550x;
import p112F3.C1255m;
import p521Z3.C8175E;
import p521Z3.C8196j;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8201o;
import p521Z3.InterfaceC8202p;
import p987z3.C25700A;
import p987z3.C25701B;
import p987z3.C25739r;

/* JADX INFO: renamed from: H4.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1895c implements InterfaceC8200n {

    /* JADX INFO: renamed from: a */
    public InterfaceC8202p f6139a;

    /* JADX INFO: renamed from: b */
    public InterfaceC8183M f6140b;

    /* JADX INFO: renamed from: e */
    public b f6143e;

    /* JADX INFO: renamed from: c */
    public int f6141c = 0;

    /* JADX INFO: renamed from: d */
    public long f6142d = -1;

    /* JADX INFO: renamed from: f */
    public int f6144f = -1;

    /* JADX INFO: renamed from: g */
    public long f6145g = -1;

    /* JADX INFO: renamed from: H4.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements b {

        /* JADX INFO: renamed from: m */
        public static final int[] f6146m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* JADX INFO: renamed from: n */
        public static final int[] f6147n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, C13449BR.drawableResId, 130, 143, C13449BR.hasOwnerRequestedToFollow, C13449BR.hideSchedule, C13449BR.imageUrl, C13449BR.isCloudIdUniversal, C13449BR.isHidden, C13449BR.isSelected, C13449BR.lyricsButtonOnClickListener, C13449BR.nrPlayShareParticipantsText, 337, C13449BR.secondarySubtitle, C13449BR.sortOrdering, C13449BR.totalTimeFormatted, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* JADX INFO: renamed from: a */
        public final InterfaceC8202p f6148a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC8183M f6149b;

        /* JADX INFO: renamed from: c */
        public final C1896d f6150c;

        /* JADX INFO: renamed from: d */
        public final int f6151d;

        /* JADX INFO: renamed from: e */
        public final byte[] f6152e;

        /* JADX INFO: renamed from: f */
        public final C0497K f6153f;

        /* JADX INFO: renamed from: g */
        public final int f6154g;

        /* JADX INFO: renamed from: h */
        public final C25739r f6155h;

        /* JADX INFO: renamed from: i */
        public int f6156i;

        /* JADX INFO: renamed from: j */
        public long f6157j;

        /* JADX INFO: renamed from: k */
        public int f6158k;

        /* JADX INFO: renamed from: l */
        public long f6159l;

        public a(InterfaceC8202p interfaceC8202p, InterfaceC8183M interfaceC8183M, C1896d c1896d) throws C25701B {
            this.f6148a = interfaceC8202p;
            this.f6149b = interfaceC8183M;
            this.f6150c = c1896d;
            int i10 = c1896d.f6169b;
            int iMax = Math.max(1, i10 / 10);
            this.f6154g = iMax;
            C0497K c0497k = new C0497K(c1896d.f6172e);
            c0497k.m901t();
            int iM901t = c0497k.m901t();
            this.f6151d = iM901t;
            int i11 = c1896d.f6168a;
            int i12 = c1896d.f6170c;
            int i13 = (((i12 - (i11 * 4)) * 8) / (c1896d.f6171d * i11)) + 1;
            if (iM901t != i13) {
                throw C25701B.m32071a(null, "Expected frames per block: " + i13 + "; got: " + iM901t);
            }
            int iM993g = C0519d0.m993g(iMax, iM901t);
            this.f6152e = new byte[iM993g * i12];
            this.f6153f = new C0497K(iM901t * 2 * i11 * iM993g);
            int i14 = ((i12 * i10) * 8) / iM901t;
            C25739r.a aVar = new C25739r.a();
            aVar.f88893n = C25700A.m32069n(MimeTypes.AUDIO_RAW);
            aVar.f88887h = i14;
            aVar.f88888i = i14;
            aVar.f88894o = iMax * 2 * i11;
            aVar.f88864F = i11;
            aVar.f88865G = i10;
            aVar.f88866H = 2;
            this.f6155h = new C25739r(aVar);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x004a  */
        /* JADX WARN: Code duplicated, block: B:19:0x004f  */
        /* JADX WARN: Code duplicated, block: B:22:0x0054  */
        /* JADX WARN: Code duplicated, block: B:25:0x00a3  */
        /* JADX WARN: Code duplicated, block: B:27:0x00ba  */
        /* JADX WARN: Code duplicated, block: B:28:0x00bd  */
        /* JADX WARN: Code duplicated, block: B:31:0x00d2  */
        /* JADX WARN: Code duplicated, block: B:37:0x014e  */
        /* JADX WARN: Code duplicated, block: B:43:0x0045 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:47:0x011e A[EDGE_INSN: B:47:0x011e->B:35:0x011e BREAK  A[LOOP:1: B:17:0x004b->B:34:0x0110], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:51:0x00d3 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:8:0x0027  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003c -> B:4:0x0020). Please report as a decompilation issue!!! */
        @Override // p155H4.C1895c.b
        /* JADX INFO: renamed from: a */
        public final boolean mo3198a(C8196j c8196j, long j10) throws IOException {
            byte[] bArr;
            int i10;
            int i11;
            int i12;
            C0497K c0497k;
            int i13;
            int i14;
            int i15;
            byte[] bArr2;
            int i16;
            int i17;
            int i18;
            int iM996j;
            int iMin;
            int[] iArr;
            int i19;
            int i20;
            int i21;
            byte b10;
            int i22;
            int i23;
            int i24;
            int iM3196a;
            int i25;
            int i26;
            int i27 = this.f6158k;
            C1896d c1896d = this.f6150c;
            int i28 = 2;
            int i29 = i27 / (c1896d.f6168a * 2);
            int i30 = this.f6154g;
            int i31 = this.f6151d;
            int iM993g = C0519d0.m993g(i30 - i29, i31);
            int i32 = c1896d.f6170c;
            int i33 = iM993g * i32;
            boolean z10 = j10 == 0;
            while (true) {
                bArr = this.f6152e;
                if (z10 && (i25 = this.f6156i) < i33) {
                    i26 = c8196j.read(bArr, this.f6156i, (int) Math.min(i33 - i25, j10));
                    if (i26 == -1) {
                        break;
                    }
                    this.f6156i += i26;
                    bArr = this.f6152e;
                    if (z10) {
                    }
                }
                i10 = this.f6156i / i32;
                if (i10 > 0) {
                    i12 = 0;
                    while (true) {
                        c0497k = this.f6153f;
                        if (i12 < i10) {
                            break;
                        }
                        i14 = 0;
                        while (true) {
                            i15 = c1896d.f6168a;
                            if (i14 < i15) {
                                bArr2 = c0497k.f1631a;
                                int i34 = (i14 * 4) + (i12 * i32);
                                i16 = (i15 * 4) + i34;
                                i17 = (i32 / i15) - 4;
                                i18 = i28;
                                iM996j = (short) ((bArr[i34] & 255) | ((bArr[i34 + 1] & 255) << 8));
                                iMin = Math.min(bArr[i34 + 2] & 255, 88);
                                iArr = f6147n;
                                int i35 = iArr[iMin];
                                i19 = ((i12 * i31 * i15) + i14) * 2;
                                bArr2[i19] = (byte) (iM996j & 255);
                                int i36 = i10;
                                bArr2[i19 + 1] = (byte) (iM996j >> 8);
                                i20 = i35;
                                i21 = 0;
                                int i37 = i12;
                                while (i21 < i17 * 2) {
                                    b10 = bArr[((i21 / 8) * i15 * 4) + i16 + ((i21 / 2) % 4)];
                                    int i38 = iM996j;
                                    i22 = b10 & 255;
                                    if (i21 % 2 == 0) {
                                        i23 = b10 & 15;
                                    } else {
                                        i23 = i22 >> 4;
                                    }
                                    i24 = i23;
                                    int i39 = i31;
                                    iM3196a = C1894b.m3196a(i23 & 7, i18, 1, i20) >> 3;
                                    if ((i24 & 8) != 0) {
                                        iM3196a = -iM3196a;
                                    }
                                    iM996j = C0519d0.m996j(i38 + iM3196a, -32768, 32767);
                                    i19 = (i15 * 2) + i19;
                                    bArr2[i19] = (byte) (iM996j & 255);
                                    bArr2[i19 + 1] = (byte) (iM996j >> 8);
                                    iMin = C0519d0.m996j(iMin + f6146m[i24], 0, 88);
                                    i20 = iArr[iMin];
                                    i21++;
                                    i31 = i39;
                                    i18 = 2;
                                }
                                i14++;
                                i10 = i36;
                                i31 = i31;
                                i12 = i37;
                                i28 = 2;
                            }
                        }
                        i12++;
                        i31 = i31;
                        i28 = 2;
                    }
                    int i40 = i10;
                    int i41 = i31 * i40 * 2 * c1896d.f6168a;
                    c0497k.m883N(0);
                    c0497k.m882M(i41);
                    this.f6156i -= i40 * i32;
                    int i42 = c0497k.f1633c;
                    this.f6149b.mo7219b(i42, c0497k);
                    i13 = this.f6158k + i42;
                    this.f6158k = i13;
                    if (i13 / (c1896d.f6168a * 2) >= i30) {
                        m3199b(i30);
                    }
                }
                if (z10 && (i11 = this.f6158k / (c1896d.f6168a * 2)) > 0) {
                    m3199b(i11);
                }
                return z10;
            }
            while (true) {
                bArr = this.f6152e;
                if (z10) {
                }
                i10 = this.f6156i / i32;
                if (i10 > 0) {
                    i12 = 0;
                    while (true) {
                        c0497k = this.f6153f;
                        if (i12 < i10) {
                            break;
                            break;
                        }
                        i14 = 0;
                        while (true) {
                            i15 = c1896d.f6168a;
                            if (i14 < i15) {
                                bArr2 = c0497k.f1631a;
                                int i310 = (i14 * 4) + (i12 * i32);
                                i16 = (i15 * 4) + i310;
                                i17 = (i32 / i15) - 4;
                                i18 = i28;
                                iM996j = (short) ((bArr[i310] & 255) | ((bArr[i310 + 1] & 255) << 8));
                                iMin = Math.min(bArr[i310 + 2] & 255, 88);
                                iArr = f6147n;
                                int i311 = iArr[iMin];
                                i19 = ((i12 * i31 * i15) + i14) * 2;
                                bArr2[i19] = (byte) (iM996j & 255);
                                int i312 = i10;
                                bArr2[i19 + 1] = (byte) (iM996j >> 8);
                                i20 = i311;
                                i21 = 0;
                                int i313 = i12;
                                while (i21 < i17 * 2) {
                                    b10 = bArr[((i21 / 8) * i15 * 4) + i16 + ((i21 / 2) % 4)];
                                    int i314 = iM996j;
                                    i22 = b10 & 255;
                                    if (i21 % 2 == 0) {
                                        i23 = b10 & 15;
                                    } else {
                                        i23 = i22 >> 4;
                                    }
                                    i24 = i23;
                                    int i315 = i31;
                                    iM3196a = C1894b.m3196a(i23 & 7, i18, 1, i20) >> 3;
                                    if ((i24 & 8) != 0) {
                                        iM3196a = -iM3196a;
                                    }
                                    iM996j = C0519d0.m996j(i314 + iM3196a, -32768, 32767);
                                    i19 = (i15 * 2) + i19;
                                    bArr2[i19] = (byte) (iM996j & 255);
                                    bArr2[i19 + 1] = (byte) (iM996j >> 8);
                                    iMin = C0519d0.m996j(iMin + f6146m[i24], 0, 88);
                                    i20 = iArr[iMin];
                                    i21++;
                                    i31 = i315;
                                    i18 = 2;
                                }
                                i14++;
                                i10 = i312;
                                i31 = i31;
                                i12 = i313;
                                i28 = 2;
                            }
                        }
                        i12++;
                        i31 = i31;
                        i28 = 2;
                    }
                    int i43 = i10;
                    int i44 = i31 * i43 * 2 * c1896d.f6168a;
                    c0497k.m883N(0);
                    c0497k.m882M(i44);
                    this.f6156i -= i43 * i32;
                    int i45 = c0497k.f1633c;
                    this.f6149b.mo7219b(i45, c0497k);
                    i13 = this.f6158k + i45;
                    this.f6158k = i13;
                    if (i13 / (c1896d.f6168a * 2) >= i30) {
                        m3199b(i30);
                    }
                }
                if (z10) {
                    m3199b(i11);
                }
                return z10;
                this.f6156i += i26;
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m3199b(int i10) {
            long j10 = this.f6157j;
            long j11 = this.f6159l;
            C1896d c1896d = this.f6150c;
            long j12 = c1896d.f6169b;
            int i11 = C0519d0.f1713a;
            long jM977V = j10 + C0519d0.m977V(j11, 1000000L, j12, RoundingMode.DOWN);
            int i12 = i10 * 2 * c1896d.f6168a;
            this.f6149b.mo5384e(jM977V, 1, i12, this.f6158k - i12, null);
            this.f6159l += (long) i10;
            this.f6158k -= i12;
        }

        @Override // p155H4.C1895c.b
        public final void init(int i10, long j10) {
            C1898f c1898f = new C1898f(this.f6150c, this.f6151d, i10, j10);
            this.f6148a.mo5365b(c1898f);
            InterfaceC8183M interfaceC8183M = this.f6149b;
            interfaceC8183M.mo5385f(this.f6155h);
            interfaceC8183M.mo10697g(c1898f.f6181e);
        }

        @Override // p155H4.C1895c.b
        public final void reset(long j10) {
            this.f6156i = 0;
            this.f6157j = j10;
            this.f6158k = 0;
            this.f6159l = 0L;
        }
    }

    /* JADX INFO: renamed from: H4.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        boolean mo3198a(C8196j c8196j, long j10) throws IOException;

        void init(int i10, long j10) throws C25701B;

        void reset(long j10);
    }

    /* JADX INFO: renamed from: H4.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC8202p f6160a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC8183M f6161b;

        /* JADX INFO: renamed from: c */
        public final C1896d f6162c;

        /* JADX INFO: renamed from: d */
        public final C25739r f6163d;

        /* JADX INFO: renamed from: e */
        public final int f6164e;

        /* JADX INFO: renamed from: f */
        public long f6165f;

        /* JADX INFO: renamed from: g */
        public int f6166g;

        /* JADX INFO: renamed from: h */
        public long f6167h;

        public c(InterfaceC8202p interfaceC8202p, InterfaceC8183M interfaceC8183M, C1896d c1896d, String str, int i10) throws C25701B {
            this.f6160a = interfaceC8202p;
            this.f6161b = interfaceC8183M;
            this.f6162c = c1896d;
            int i11 = c1896d.f6171d;
            int i12 = c1896d.f6168a;
            int i13 = (i11 * i12) / 8;
            int i14 = c1896d.f6170c;
            if (i14 != i13) {
                throw C25701B.m32071a(null, "Expected block size: " + i13 + "; got: " + i14);
            }
            int i15 = c1896d.f6169b;
            int i16 = i15 * i13;
            int i17 = i16 * 8;
            int iMax = Math.max(i13, i16 / 10);
            this.f6164e = iMax;
            C25739r.a aVar = new C25739r.a();
            aVar.f88892m = C25700A.m32069n("audio/wav");
            aVar.f88893n = C25700A.m32069n(str);
            aVar.f88887h = i17;
            aVar.f88888i = i17;
            aVar.f88894o = iMax;
            aVar.f88864F = i12;
            aVar.f88865G = i15;
            aVar.f88866H = i10;
            this.f6163d = new C25739r(aVar);
        }

        @Override // p155H4.C1895c.b
        /* JADX INFO: renamed from: a */
        public final boolean mo3198a(C8196j c8196j, long j10) throws IOException {
            int i10;
            int i11;
            long j11 = j10;
            while (j11 > 0 && (i10 = this.f6166g) < (i11 = this.f6164e)) {
                int iMo7218a = this.f6161b.mo7218a(c8196j, (int) Math.min(i11 - i10, j11), true);
                if (iMo7218a == -1) {
                    j11 = 0;
                } else {
                    this.f6166g += iMo7218a;
                    j11 -= (long) iMo7218a;
                }
            }
            C1896d c1896d = this.f6162c;
            int i12 = this.f6166g;
            int i13 = c1896d.f6170c;
            int i14 = i12 / i13;
            if (i14 > 0) {
                long j12 = this.f6165f;
                long j13 = this.f6167h;
                long j14 = c1896d.f6169b;
                int i15 = C0519d0.f1713a;
                long jM977V = j12 + C0519d0.m977V(j13, 1000000L, j14, RoundingMode.DOWN);
                int i16 = i14 * i13;
                int i17 = this.f6166g - i16;
                this.f6161b.mo5384e(jM977V, 1, i16, i17, null);
                this.f6167h += (long) i14;
                this.f6166g = i17;
            }
            return j11 <= 0;
        }

        @Override // p155H4.C1895c.b
        public final void init(int i10, long j10) {
            C1898f c1898f = new C1898f(this.f6162c, 1, i10, j10);
            this.f6160a.mo5365b(c1898f);
            InterfaceC8183M interfaceC8183M = this.f6161b;
            interfaceC8183M.mo5385f(this.f6163d);
            interfaceC8183M.mo10697g(c1898f.f6181e);
        }

        @Override // p155H4.C1895c.b
        public final void reset(long j10) {
            this.f6165f = j10;
            this.f6166g = 0;
            this.f6167h = 0L;
        }
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: a */
    public final void mo2597a(InterfaceC8202p interfaceC8202p) {
        this.f6139a = interfaceC8202p;
        this.f6140b = interfaceC8202p.track(0, 1);
        interfaceC8202p.endTracks();
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: b */
    public final boolean mo2598b(InterfaceC8201o interfaceC8201o) throws IOException {
        return C1897e.m3200a((C8196j) interfaceC8201o);
    }

    /* JADX WARN: Code duplicated, block: B:71:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:75:0x020a  */
    /* JADX WARN: Code duplicated, block: B:77:0x020f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0225  */
    /* JADX WARN: Code duplicated, block: B:79:0x0227 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0229  */
    /* JADX WARN: Code duplicated, block: B:83:0x0231  */
    /* JADX WARN: Code duplicated, block: B:85:0x0235  */
    /* JADX WARN: Code duplicated, block: B:86:0x0238  */
    /* JADX WARN: Code duplicated, block: B:88:0x0242  */
    /* JADX WARN: Code duplicated, block: B:91:0x0258  */
    /* JADX WARN: Instruction removed from duplicated block: B:91:0x0258, please report this as an issue */
    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: c */
    public final int mo2599c(InterfaceC8201o interfaceC8201o, C8175E c8175e) throws IOException {
        byte[] bArr;
        int i10;
        C1896d c1896d;
        int iM956A;
        this.f6140b.getClass();
        int i11 = C0519d0.f1713a;
        int i12 = this.f6141c;
        if (i12 == 0) {
            C1255m.m2211y(((C8196j) interfaceC8201o).f28489d == 0);
            int i13 = this.f6144f;
            if (i13 != -1) {
                ((C8196j) interfaceC8201o).m10730h(i13, false);
                this.f6141c = 4;
                return 0;
            }
            C8196j c8196j = (C8196j) interfaceC8201o;
            if (!C1897e.m3200a(c8196j)) {
                throw C25701B.m32071a(null, "Unsupported or unrecognized wav file type.");
            }
            c8196j.m10730h((int) (c8196j.getPeekPosition() - c8196j.f28489d), false);
            this.f6141c = 1;
            return 0;
        }
        long jM897p = -1;
        if (i12 == 1) {
            C0497K c0497k = new C0497K(8);
            C8196j c8196j2 = (C8196j) interfaceC8201o;
            C1897e.a aVarM3202a = C1897e.a.m3202a(c8196j2, c0497k);
            if (aVarM3202a.f6175a != 1685272116) {
                c8196j2.f28491f = 0;
            } else {
                c8196j2.m10725c(8, false);
                c0497k.m883N(0);
                C8196j c8196j3 = (C8196j) interfaceC8201o;
                c8196j3.peekFully(c0497k.f1631a, 0, 8, false);
                jM897p = c0497k.m897p();
                c8196j3.m10730h(((int) aVarM3202a.f6176b) + 8, false);
            }
            this.f6142d = jM897p;
            this.f6141c = 2;
            return 0;
        }
        if (i12 != 2) {
            if (i12 != 3) {
                if (i12 != 4) {
                    throw new IllegalStateException();
                }
                C1255m.m2211y(this.f6145g != -1);
                long j10 = this.f6145g - ((C8196j) interfaceC8201o).f28489d;
                b bVar = this.f6143e;
                bVar.getClass();
                return bVar.mo3198a((C8196j) interfaceC8201o, j10) ? -1 : 0;
            }
            ((C8196j) interfaceC8201o).f28491f = 0;
            C8196j c8196j4 = (C8196j) interfaceC8201o;
            C1897e.a aVarM3201b = C1897e.m3201b(1684108385, c8196j4, new C0497K(8));
            c8196j4.m10730h(8, false);
            Pair pairCreate = Pair.create(Long.valueOf(c8196j4.f28489d), Long.valueOf(aVarM3201b.f6176b));
            this.f6144f = ((Long) pairCreate.first).intValue();
            long jLongValue = ((Long) pairCreate.second).longValue();
            long j11 = this.f6142d;
            if (j11 != -1 && jLongValue == 4294967295L) {
                jLongValue = j11;
            }
            long j12 = ((long) this.f6144f) + jLongValue;
            this.f6145g = j12;
            long j13 = c8196j4.f28488c;
            if (j13 != -1 && j12 > j13) {
                C0550x.m1062g("Data exceeds input length: " + this.f6145g + ", " + j13);
                this.f6145g = j13;
            }
            b bVar2 = this.f6143e;
            bVar2.getClass();
            bVar2.init(this.f6144f, this.f6145g);
            this.f6141c = 4;
            return 0;
        }
        C0497K c0497k2 = new C0497K(16);
        C8196j c8196j5 = (C8196j) interfaceC8201o;
        long j14 = C1897e.m3201b(WavUtil.FMT_FOURCC, c8196j5, c0497k2).f6176b;
        C1255m.m2211y(j14 >= 16);
        c8196j5.peekFully(c0497k2.f1631a, 0, 16, false);
        c0497k2.m883N(0);
        int iM901t = c0497k2.m901t();
        int iM901t2 = c0497k2.m901t();
        int iM900s = c0497k2.m900s();
        c0497k2.m900s();
        int iM901t3 = c0497k2.m901t();
        int iM901t4 = c0497k2.m901t();
        int i14 = ((int) j14) - 16;
        if (i14 > 0) {
            bArr = new byte[i14];
            ((C8196j) interfaceC8201o).peekFully(bArr, 0, i14, false);
            if (iM901t == 65534 && i14 == 24) {
                C0497K c0497k3 = new C0497K(bArr);
                c0497k3.m901t();
                int iM901t5 = c0497k3.m901t();
                if (iM901t5 != 0 && iM901t5 != iM901t4) {
                    throw C25701B.m32073c("validBits ( " + iM901t5 + ")  != bitsPerSample( " + iM901t4 + ") are not supported");
                }
                int iM900s2 = c0497k3.m900s();
                if ((iM900s2 >> 18) != 0) {
                    throw C25701B.m32073c("invalid channel mask " + iM900s2);
                }
                if (iM900s2 != 0 && Integer.bitCount(iM900s2) != iM901t2) {
                    throw C25701B.m32073c("invalid number of channels (" + Integer.bitCount(iM900s2) + ") in channel mask " + iM900s2);
                }
                int iM901t6 = c0497k3.m901t();
                byte[] bArr2 = new byte[14];
                c0497k3.m892k(bArr2, 0, 14);
                if (!Arrays.equals(bArr2, C1897e.f6173a) && !Arrays.equals(bArr2, C1897e.f6174b)) {
                    throw C25701B.m32073c("invalid wav format extension guid");
                }
                i10 = iM901t6;
            }
            byte[] bArr3 = bArr;
            C8196j c8196j6 = (C8196j) interfaceC8201o;
            c8196j6.m10730h((int) (c8196j6.getPeekPosition() - c8196j6.f28489d), false);
            c1896d = new C1896d(i10, iM901t2, iM900s, iM901t3, iM901t4, bArr3);
            if (i10 == 17) {
                this.f6143e = new a(this.f6139a, this.f6140b, c1896d);
            } else if (i10 == 6) {
                this.f6143e = new c(this.f6139a, this.f6140b, c1896d, MimeTypes.AUDIO_ALAW, -1);
            } else if (i10 == 7) {
                this.f6143e = new c(this.f6139a, this.f6140b, c1896d, MimeTypes.AUDIO_MLAW, -1);
            } else {
                if (i10 == 1) {
                    iM956A = C0519d0.m956A(iM901t4, ByteOrder.LITTLE_ENDIAN);
                } else {
                    if (i10 != 3) {
                        if (i10 != 65534) {
                            iM956A = C0519d0.m956A(iM901t4, ByteOrder.LITTLE_ENDIAN);
                        }
                    } else if (iM901t4 == 32) {
                        iM956A = 4;
                    }
                    iM956A = 0;
                }
                if (iM956A != 0) {
                    throw C25701B.m32073c("Unsupported WAV format type: " + i10);
                }
                this.f6143e = new c(this.f6139a, this.f6140b, c1896d, MimeTypes.AUDIO_RAW, iM956A);
            }
            this.f6141c = 3;
            return 0;
        }
        bArr = C0519d0.f1718f;
        i10 = iM901t;
        byte[] bArr4 = bArr;
        C8196j c8196j7 = (C8196j) interfaceC8201o;
        c8196j7.m10730h((int) (c8196j7.getPeekPosition() - c8196j7.f28489d), false);
        c1896d = new C1896d(i10, iM901t2, iM900s, iM901t3, iM901t4, bArr4);
        if (i10 == 17) {
            this.f6143e = new a(this.f6139a, this.f6140b, c1896d);
        } else if (i10 == 6) {
            this.f6143e = new c(this.f6139a, this.f6140b, c1896d, MimeTypes.AUDIO_ALAW, -1);
        } else if (i10 == 7) {
            this.f6143e = new c(this.f6139a, this.f6140b, c1896d, MimeTypes.AUDIO_MLAW, -1);
        } else {
            if (i10 == 1) {
                iM956A = C0519d0.m956A(iM901t4, ByteOrder.LITTLE_ENDIAN);
            } else {
                if (i10 != 3) {
                    if (i10 != 65534) {
                        iM956A = C0519d0.m956A(iM901t4, ByteOrder.LITTLE_ENDIAN);
                    }
                } else if (iM901t4 == 32) {
                    iM956A = 4;
                }
                iM956A = 0;
            }
            if (iM956A != 0) {
                throw C25701B.m32073c("Unsupported WAV format type: " + i10);
            }
            this.f6143e = new c(this.f6139a, this.f6140b, c1896d, MimeTypes.AUDIO_RAW, iM956A);
        }
        this.f6141c = 3;
        return 0;
    }

    @Override // p521Z3.InterfaceC8200n
    public final void seek(long j10, long j11) {
        this.f6141c = j10 == 0 ? 0 : 4;
        b bVar = this.f6143e;
        if (bVar != null) {
            bVar.reset(j11);
        }
    }

    @Override // p521Z3.InterfaceC8200n
    public final void release() {
    }
}
