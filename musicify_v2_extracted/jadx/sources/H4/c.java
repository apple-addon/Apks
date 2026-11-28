package H4;

import C3.C1005x;
import C3.K;
import C3.d0;
import F3.m;
import Z3.C2802j;
import Z3.E;
import Z3.InterfaceC2806n;
import Z3.InterfaceC2807o;
import Z3.InterfaceC2808p;
import Z3.M;
import android.util.Pair;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.audio.WavUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.math.RoundingMode;
import java.nio.ByteOrder;
import java.util.Arrays;
import p509z3.A;
import p509z3.B;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC2808p f6088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public M f6089b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f6092e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6090c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f6091d = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6093f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f6094g = -1;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements b {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final int[] f6095m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final int[] f6096n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, BR.drawableResId, 130, 143, BR.hasOwnerRequestedToFollow, BR.hideSchedule, BR.imageUrl, BR.isCloudIdUniversal, BR.isHidden, BR.isSelected, BR.lyricsButtonOnClickListener, BR.nrPlayShareParticipantsText, 337, BR.secondarySubtitle, BR.sortOrdering, BR.totalTimeFormatted, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC2808p f6097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final M f6098b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d f6099c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f6100d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f6101e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final K f6102f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f6103g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final r f6104h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f6105i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f6106j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f6107k;
        public long l;

        public a(InterfaceC2808p interfaceC2808p, M m10, d dVar) throws B {
            this.f6097a = interfaceC2808p;
            this.f6098b = m10;
            this.f6099c = dVar;
            int i10 = dVar.f6117b;
            int iMax = Math.max(1, i10 / 10);
            this.f6103g = iMax;
            K k10 = new K(dVar.f6120e);
            k10.t();
            int iT = k10.t();
            this.f6100d = iT;
            int i11 = dVar.f6116a;
            int i12 = dVar.f6118c;
            int i13 = (((i12 - (i11 * 4)) * 8) / (dVar.f6119d * i11)) + 1;
            if (iT != i13) {
                throw B.a(null, "Expected frames per block: " + i13 + "; got: " + iT);
            }
            int iG = d0.g(iMax, iT);
            this.f6101e = new byte[iG * i12];
            this.f6102f = new K(iT * 2 * i11 * iG);
            int i14 = ((i12 * i10) * 8) / iT;
            r.a aVar = new r.a();
            aVar.f86959n = A.n(MimeTypes.AUDIO_RAW);
            aVar.f86954h = i14;
            aVar.f86955i = i14;
            aVar.f86960o = iMax * 2 * i11;
            aVar.f86931F = i11;
            aVar.f86932G = i10;
            aVar.f86933H = 2;
            this.f6104h = new r(aVar);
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
        @Override // H4.c.b
        public final boolean a(C2802j c2802j, long j10) throws IOException {
            byte[] bArr;
            int i10;
            int i11;
            int i12;
            K k10;
            int i13;
            int i14;
            int i15;
            byte[] bArr2;
            int i16;
            int i17;
            int i18;
            int iJ;
            int iMin;
            int[] iArr;
            int i19;
            int i20;
            int i21;
            byte b10;
            int i22;
            int i23;
            int i24;
            int iA;
            int i25;
            int i26;
            int i27 = this.f6107k;
            d dVar = this.f6099c;
            int i28 = 2;
            int i29 = i27 / (dVar.f6116a * 2);
            int i30 = this.f6103g;
            int i31 = this.f6100d;
            int iG = d0.g(i30 - i29, i31);
            int i32 = dVar.f6118c;
            int i33 = iG * i32;
            boolean z10 = j10 == 0;
            while (true) {
                bArr = this.f6101e;
                if (z10 && (i25 = this.f6105i) < i33) {
                    i26 = c2802j.read(bArr, this.f6105i, (int) Math.min(i33 - i25, j10));
                    if (i26 == -1) {
                        break;
                    }
                    this.f6105i += i26;
                    bArr = this.f6101e;
                    if (z10) {
                    }
                }
                i10 = this.f6105i / i32;
                if (i10 > 0) {
                    i12 = 0;
                    while (true) {
                        k10 = this.f6102f;
                        if (i12 < i10) {
                            break;
                        }
                        i14 = 0;
                        while (true) {
                            i15 = dVar.f6116a;
                            if (i14 < i15) {
                                bArr2 = k10.f1638a;
                                int i34 = (i14 * 4) + (i12 * i32);
                                i16 = (i15 * 4) + i34;
                                i17 = (i32 / i15) - 4;
                                i18 = i28;
                                iJ = (short) ((bArr[i34] & 255) | ((bArr[i34 + 1] & 255) << 8));
                                iMin = Math.min(bArr[i34 + 2] & 255, 88);
                                iArr = f6096n;
                                int i35 = iArr[iMin];
                                i19 = ((i12 * i31 * i15) + i14) * 2;
                                bArr2[i19] = (byte) (iJ & 255);
                                int i36 = i10;
                                bArr2[i19 + 1] = (byte) (iJ >> 8);
                                i20 = i35;
                                i21 = 0;
                                int i37 = i12;
                                while (i21 < i17 * 2) {
                                    b10 = bArr[((i21 / 8) * i15 * 4) + i16 + ((i21 / 2) % 4)];
                                    int i38 = iJ;
                                    i22 = b10 & 255;
                                    if (i21 % 2 == 0) {
                                        i23 = b10 & 15;
                                    } else {
                                        i23 = i22 >> 4;
                                    }
                                    i24 = i23;
                                    int i39 = i31;
                                    iA = H4.b.a(i23 & 7, i18, 1, i20) >> 3;
                                    if ((i24 & 8) != 0) {
                                        iA = -iA;
                                    }
                                    iJ = d0.j(i38 + iA, -32768, 32767);
                                    i19 = (i15 * 2) + i19;
                                    bArr2[i19] = (byte) (iJ & 255);
                                    bArr2[i19 + 1] = (byte) (iJ >> 8);
                                    iMin = d0.j(iMin + f6095m[i24], 0, 88);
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
                    int i41 = i31 * i40 * 2 * dVar.f6116a;
                    k10.N(0);
                    k10.M(i41);
                    this.f6105i -= i40 * i32;
                    int i42 = k10.f1640c;
                    this.f6098b.b(i42, k10);
                    i13 = this.f6107k + i42;
                    this.f6107k = i13;
                    if (i13 / (dVar.f6116a * 2) >= i30) {
                        b(i30);
                    }
                }
                if (z10 && (i11 = this.f6107k / (dVar.f6116a * 2)) > 0) {
                    b(i11);
                }
                return z10;
            }
            while (true) {
                bArr = this.f6101e;
                if (z10) {
                }
                i10 = this.f6105i / i32;
                if (i10 > 0) {
                    i12 = 0;
                    while (true) {
                        k10 = this.f6102f;
                        if (i12 < i10) {
                            break;
                            break;
                        }
                        i14 = 0;
                        while (true) {
                            i15 = dVar.f6116a;
                            if (i14 < i15) {
                                bArr2 = k10.f1638a;
                                int i310 = (i14 * 4) + (i12 * i32);
                                i16 = (i15 * 4) + i310;
                                i17 = (i32 / i15) - 4;
                                i18 = i28;
                                iJ = (short) ((bArr[i310] & 255) | ((bArr[i310 + 1] & 255) << 8));
                                iMin = Math.min(bArr[i310 + 2] & 255, 88);
                                iArr = f6096n;
                                int i311 = iArr[iMin];
                                i19 = ((i12 * i31 * i15) + i14) * 2;
                                bArr2[i19] = (byte) (iJ & 255);
                                int i312 = i10;
                                bArr2[i19 + 1] = (byte) (iJ >> 8);
                                i20 = i311;
                                i21 = 0;
                                int i313 = i12;
                                while (i21 < i17 * 2) {
                                    b10 = bArr[((i21 / 8) * i15 * 4) + i16 + ((i21 / 2) % 4)];
                                    int i314 = iJ;
                                    i22 = b10 & 255;
                                    if (i21 % 2 == 0) {
                                        i23 = b10 & 15;
                                    } else {
                                        i23 = i22 >> 4;
                                    }
                                    i24 = i23;
                                    int i315 = i31;
                                    iA = H4.b.a(i23 & 7, i18, 1, i20) >> 3;
                                    if ((i24 & 8) != 0) {
                                        iA = -iA;
                                    }
                                    iJ = d0.j(i314 + iA, -32768, 32767);
                                    i19 = (i15 * 2) + i19;
                                    bArr2[i19] = (byte) (iJ & 255);
                                    bArr2[i19 + 1] = (byte) (iJ >> 8);
                                    iMin = d0.j(iMin + f6095m[i24], 0, 88);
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
                    int i44 = i31 * i43 * 2 * dVar.f6116a;
                    k10.N(0);
                    k10.M(i44);
                    this.f6105i -= i43 * i32;
                    int i45 = k10.f1640c;
                    this.f6098b.b(i45, k10);
                    i13 = this.f6107k + i45;
                    this.f6107k = i13;
                    if (i13 / (dVar.f6116a * 2) >= i30) {
                        b(i30);
                    }
                }
                if (z10) {
                    b(i11);
                }
                return z10;
                this.f6105i += i26;
            }
        }

        public final void b(int i10) {
            long j10 = this.f6106j;
            long j11 = this.l;
            d dVar = this.f6099c;
            long j12 = dVar.f6117b;
            int i11 = d0.f1720a;
            long jV = j10 + d0.V(j11, 1000000L, j12, RoundingMode.DOWN);
            int i12 = i10 * 2 * dVar.f6116a;
            this.f6098b.e(jV, 1, i12, this.f6107k - i12, null);
            this.l += (long) i10;
            this.f6107k -= i12;
        }

        @Override // H4.c.b
        public final void init(int i10, long j10) {
            f fVar = new f(this.f6099c, this.f6100d, i10, j10);
            this.f6097a.b(fVar);
            M m10 = this.f6098b;
            m10.f(this.f6104h);
            m10.g(fVar.f6129e);
        }

        @Override // H4.c.b
        public final void reset(long j10) {
            this.f6105i = 0;
            this.f6106j = j10;
            this.f6107k = 0;
            this.l = 0L;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        boolean a(C2802j c2802j, long j10) throws IOException;

        void init(int i10, long j10) throws B;

        void reset(long j10);
    }

    /* JADX INFO: renamed from: H4.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0063c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC2808p f6108a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final M f6109b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d f6110c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final r f6111d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f6112e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f6113f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f6114g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f6115h;

        public C0063c(InterfaceC2808p interfaceC2808p, M m10, d dVar, String str, int i10) throws B {
            this.f6108a = interfaceC2808p;
            this.f6109b = m10;
            this.f6110c = dVar;
            int i11 = dVar.f6119d;
            int i12 = dVar.f6116a;
            int i13 = (i11 * i12) / 8;
            int i14 = dVar.f6118c;
            if (i14 != i13) {
                throw B.a(null, "Expected block size: " + i13 + "; got: " + i14);
            }
            int i15 = dVar.f6117b;
            int i16 = i15 * i13;
            int i17 = i16 * 8;
            int iMax = Math.max(i13, i16 / 10);
            this.f6112e = iMax;
            r.a aVar = new r.a();
            aVar.f86958m = A.n("audio/wav");
            aVar.f86959n = A.n(str);
            aVar.f86954h = i17;
            aVar.f86955i = i17;
            aVar.f86960o = iMax;
            aVar.f86931F = i12;
            aVar.f86932G = i15;
            aVar.f86933H = i10;
            this.f6111d = new r(aVar);
        }

        @Override // H4.c.b
        public final boolean a(C2802j c2802j, long j10) throws IOException {
            int i10;
            int i11;
            long j11 = j10;
            while (j11 > 0 && (i10 = this.f6114g) < (i11 = this.f6112e)) {
                int iA = this.f6109b.a(c2802j, (int) Math.min(i11 - i10, j11), true);
                if (iA == -1) {
                    j11 = 0;
                } else {
                    this.f6114g += iA;
                    j11 -= (long) iA;
                }
            }
            d dVar = this.f6110c;
            int i12 = this.f6114g;
            int i13 = dVar.f6118c;
            int i14 = i12 / i13;
            if (i14 > 0) {
                long j12 = this.f6113f;
                long j13 = this.f6115h;
                long j14 = dVar.f6117b;
                int i15 = d0.f1720a;
                long jV = j12 + d0.V(j13, 1000000L, j14, RoundingMode.DOWN);
                int i16 = i14 * i13;
                int i17 = this.f6114g - i16;
                this.f6109b.e(jV, 1, i16, i17, null);
                this.f6115h += (long) i14;
                this.f6114g = i17;
            }
            return j11 <= 0;
        }

        @Override // H4.c.b
        public final void init(int i10, long j10) {
            f fVar = new f(this.f6110c, 1, i10, j10);
            this.f6108a.b(fVar);
            M m10 = this.f6109b;
            m10.f(this.f6111d);
            m10.g(fVar.f6129e);
        }

        @Override // H4.c.b
        public final void reset(long j10) {
            this.f6113f = j10;
            this.f6114g = 0;
            this.f6115h = 0L;
        }
    }

    @Override // Z3.InterfaceC2806n
    public final void a(InterfaceC2808p interfaceC2808p) {
        this.f6088a = interfaceC2808p;
        this.f6089b = interfaceC2808p.track(0, 1);
        interfaceC2808p.endTracks();
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(InterfaceC2807o interfaceC2807o) throws IOException {
        return e.a((C2802j) interfaceC2807o);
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
    @Override // Z3.InterfaceC2806n
    public final int c(InterfaceC2807o interfaceC2807o, E e10) throws IOException {
        byte[] bArr;
        int i10;
        d dVar;
        int iA;
        this.f6089b.getClass();
        int i11 = d0.f1720a;
        int i12 = this.f6090c;
        if (i12 == 0) {
            m.y(((C2802j) interfaceC2807o).f28092d == 0);
            int i13 = this.f6093f;
            if (i13 != -1) {
                ((C2802j) interfaceC2807o).h(i13, false);
                this.f6090c = 4;
                return 0;
            }
            C2802j c2802j = (C2802j) interfaceC2807o;
            if (!e.a(c2802j)) {
                throw B.a(null, "Unsupported or unrecognized wav file type.");
            }
            c2802j.h((int) (c2802j.getPeekPosition() - c2802j.f28092d), false);
            this.f6090c = 1;
            return 0;
        }
        long jP = -1;
        if (i12 == 1) {
            K k10 = new K(8);
            C2802j c2802j2 = (C2802j) interfaceC2807o;
            e.a aVarA = e.a.a(c2802j2, k10);
            if (aVarA.f6123a != 1685272116) {
                c2802j2.f28094f = 0;
            } else {
                c2802j2.c(8, false);
                k10.N(0);
                C2802j c2802j3 = (C2802j) interfaceC2807o;
                c2802j3.peekFully(k10.f1638a, 0, 8, false);
                jP = k10.p();
                c2802j3.h(((int) aVarA.f6124b) + 8, false);
            }
            this.f6091d = jP;
            this.f6090c = 2;
            return 0;
        }
        if (i12 != 2) {
            if (i12 != 3) {
                if (i12 != 4) {
                    throw new IllegalStateException();
                }
                m.y(this.f6094g != -1);
                long j10 = this.f6094g - ((C2802j) interfaceC2807o).f28092d;
                b bVar = this.f6092e;
                bVar.getClass();
                return bVar.a((C2802j) interfaceC2807o, j10) ? -1 : 0;
            }
            ((C2802j) interfaceC2807o).f28094f = 0;
            C2802j c2802j4 = (C2802j) interfaceC2807o;
            e.a aVarB = e.b(1684108385, c2802j4, new K(8));
            c2802j4.h(8, false);
            Pair pairCreate = Pair.create(Long.valueOf(c2802j4.f28092d), Long.valueOf(aVarB.f6124b));
            this.f6093f = ((Long) pairCreate.first).intValue();
            long jLongValue = ((Long) pairCreate.second).longValue();
            long j11 = this.f6091d;
            if (j11 != -1 && jLongValue == 4294967295L) {
                jLongValue = j11;
            }
            long j12 = ((long) this.f6093f) + jLongValue;
            this.f6094g = j12;
            long j13 = c2802j4.f28091c;
            if (j13 != -1 && j12 > j13) {
                C1005x.g("Data exceeds input length: " + this.f6094g + ", " + j13);
                this.f6094g = j13;
            }
            b bVar2 = this.f6092e;
            bVar2.getClass();
            bVar2.init(this.f6093f, this.f6094g);
            this.f6090c = 4;
            return 0;
        }
        K k11 = new K(16);
        C2802j c2802j5 = (C2802j) interfaceC2807o;
        long j14 = e.b(WavUtil.FMT_FOURCC, c2802j5, k11).f6124b;
        m.y(j14 >= 16);
        c2802j5.peekFully(k11.f1638a, 0, 16, false);
        k11.N(0);
        int iT = k11.t();
        int iT2 = k11.t();
        int iS = k11.s();
        k11.s();
        int iT3 = k11.t();
        int iT4 = k11.t();
        int i14 = ((int) j14) - 16;
        if (i14 > 0) {
            bArr = new byte[i14];
            ((C2802j) interfaceC2807o).peekFully(bArr, 0, i14, false);
            if (iT == 65534 && i14 == 24) {
                K k12 = new K(bArr);
                k12.t();
                int iT5 = k12.t();
                if (iT5 != 0 && iT5 != iT4) {
                    throw B.c("validBits ( " + iT5 + ")  != bitsPerSample( " + iT4 + ") are not supported");
                }
                int iS2 = k12.s();
                if ((iS2 >> 18) != 0) {
                    throw B.c("invalid channel mask " + iS2);
                }
                if (iS2 != 0 && Integer.bitCount(iS2) != iT2) {
                    throw B.c("invalid number of channels (" + Integer.bitCount(iS2) + ") in channel mask " + iS2);
                }
                int iT6 = k12.t();
                byte[] bArr2 = new byte[14];
                k12.k(bArr2, 0, 14);
                if (!Arrays.equals(bArr2, e.f6121a) && !Arrays.equals(bArr2, e.f6122b)) {
                    throw B.c("invalid wav format extension guid");
                }
                i10 = iT6;
            }
            byte[] bArr3 = bArr;
            C2802j c2802j6 = (C2802j) interfaceC2807o;
            c2802j6.h((int) (c2802j6.getPeekPosition() - c2802j6.f28092d), false);
            dVar = new d(i10, iT2, iS, iT3, iT4, bArr3);
            if (i10 == 17) {
                this.f6092e = new a(this.f6088a, this.f6089b, dVar);
            } else if (i10 == 6) {
                this.f6092e = new C0063c(this.f6088a, this.f6089b, dVar, MimeTypes.AUDIO_ALAW, -1);
            } else if (i10 == 7) {
                this.f6092e = new C0063c(this.f6088a, this.f6089b, dVar, MimeTypes.AUDIO_MLAW, -1);
            } else {
                if (i10 == 1) {
                    iA = d0.A(iT4, ByteOrder.LITTLE_ENDIAN);
                } else {
                    if (i10 != 3) {
                        if (i10 != 65534) {
                            iA = d0.A(iT4, ByteOrder.LITTLE_ENDIAN);
                        }
                    } else if (iT4 == 32) {
                        iA = 4;
                    }
                    iA = 0;
                }
                if (iA != 0) {
                    throw B.c("Unsupported WAV format type: " + i10);
                }
                this.f6092e = new C0063c(this.f6088a, this.f6089b, dVar, MimeTypes.AUDIO_RAW, iA);
            }
            this.f6090c = 3;
            return 0;
        }
        bArr = d0.f1725f;
        i10 = iT;
        byte[] bArr4 = bArr;
        C2802j c2802j7 = (C2802j) interfaceC2807o;
        c2802j7.h((int) (c2802j7.getPeekPosition() - c2802j7.f28092d), false);
        dVar = new d(i10, iT2, iS, iT3, iT4, bArr4);
        if (i10 == 17) {
            this.f6092e = new a(this.f6088a, this.f6089b, dVar);
        } else if (i10 == 6) {
            this.f6092e = new C0063c(this.f6088a, this.f6089b, dVar, MimeTypes.AUDIO_ALAW, -1);
        } else if (i10 == 7) {
            this.f6092e = new C0063c(this.f6088a, this.f6089b, dVar, MimeTypes.AUDIO_MLAW, -1);
        } else {
            if (i10 == 1) {
                iA = d0.A(iT4, ByteOrder.LITTLE_ENDIAN);
            } else {
                if (i10 != 3) {
                    if (i10 != 65534) {
                        iA = d0.A(iT4, ByteOrder.LITTLE_ENDIAN);
                    }
                } else if (iT4 == 32) {
                    iA = 4;
                }
                iA = 0;
            }
            if (iA != 0) {
                throw B.c("Unsupported WAV format type: " + i10);
            }
            this.f6092e = new C0063c(this.f6088a, this.f6089b, dVar, MimeTypes.AUDIO_RAW, iA);
        }
        this.f6090c = 3;
        return 0;
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long j10, long j11) {
        this.f6090c = j10 == 0 ? 0 : 4;
        b bVar = this.f6092e;
        if (bVar != null) {
            bVar.reset(j11);
        }
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
    }
}
