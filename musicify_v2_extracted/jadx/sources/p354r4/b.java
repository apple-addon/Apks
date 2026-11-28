package p354r4;

import C3.C1005x;
import C3.I;
import C3.K;
import C3.d0;
import D3.g;
import F3.m;
import Z3.C2793a;
import Z3.C2796d;
import Z3.C2799g;
import Z3.C2802j;
import Z3.C2805m;
import Z3.E;
import Z3.F;
import Z3.G;
import Z3.InterfaceC2806n;
import Z3.InterfaceC2807o;
import Z3.InterfaceC2808p;
import Z3.M;
import Z3.N;
import android.util.Pair;
import android.util.SparseArray;
import com.apple.android.music.playback.BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import p450w4.n;
import p450w4.o;
import p509z3.A;
import p509z3.B;
import p509z3.C7048k;
import p509z3.C7049l;
import p509z3.C7053p;
import p509z3.r;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements InterfaceC2806n {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final byte[] f74688k0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final byte[] f74689l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final byte[] f74690m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final byte[] f74691n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final UUID f74692o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final Map<String, Integer> f74693p0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f74694A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f74695B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final SparseArray<List<C0818b.a>> f74696C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f74697D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public long f74698E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f74699F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public long f74700G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public long f74701H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f74702I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f74703J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public long f74704K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public long f74705L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public long f74706M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f74707N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f74708O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public long f74709P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public long f74710Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int f74711R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public int f74712S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int[] f74713T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f74714U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f74715V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f74716W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public int f74717X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f74718Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f74719Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p354r4.a f74720a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f74721a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f74722b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f74723b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseArray<c> f74724c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f74725c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f74726d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f74727d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f74728e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f74729e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n.a f74730f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f74731f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final K f74732g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f74733g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final K f74734h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public byte f74735h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final K f74736i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f74737i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final K f74738j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public InterfaceC2808p f74739j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final K f74740k;
    public final K l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final K f74741m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final K f74742n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final K f74743o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final K f74744p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ByteBuffer f74745q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f74746r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f74747s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f74748t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f74749u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f74750v;
    public boolean w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f74751x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public c f74752y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f74753z;

    /* JADX INFO: compiled from: MusicApp */
    public final class a {
        public a() {
        }

        /* JADX WARN: Code duplicated, block: B:131:0x02a5  */
        public final void a(int i10, int i11, C2802j c2802j) throws IOException {
            int i12;
            int i13;
            int i14;
            int i15;
            int i16;
            int i17;
            int i18;
            int i19;
            long j10;
            int i20;
            int i21;
            int i22;
            int i23;
            int i24;
            b bVar = b.this;
            SparseArray<c> sparseArray = bVar.f74724c;
            int i25 = 2;
            int i26 = 1;
            int i27 = 0;
            if (i10 != 161 && i10 != 163) {
                if (i10 == 165) {
                    if (bVar.f74708O != 2) {
                        return;
                    }
                    c cVar = sparseArray.get(bVar.f74714U);
                    if (bVar.f74717X != 4 || !"V_VP9".equals(cVar.f74792c)) {
                        c2802j.h(i11, false);
                        return;
                    }
                    K k10 = bVar.f74744p;
                    k10.K(i11);
                    c2802j.readFully(k10.f1638a, 0, i11, false);
                    return;
                }
                if (i10 == 16877) {
                    bVar.g(i10);
                    c cVar2 = bVar.f74752y;
                    int i28 = cVar2.f74798h;
                    if (i28 != 1685485123 && i28 != 1685480259) {
                        c2802j.h(i11, false);
                        return;
                    }
                    byte[] bArr = new byte[i11];
                    cVar2.f74777P = bArr;
                    c2802j.readFully(bArr, 0, i11, false);
                    return;
                }
                if (i10 == 16981) {
                    bVar.g(i10);
                    c cVar3 = bVar.f74752y;
                    byte[] bArr2 = new byte[i11];
                    cVar3.f74800j = bArr2;
                    c2802j.readFully(bArr2, 0, i11, false);
                    return;
                }
                if (i10 == 18402) {
                    byte[] bArr3 = new byte[i11];
                    c2802j.readFully(bArr3, 0, i11, false);
                    bVar.g(i10);
                    bVar.f74752y.f74801k = new M.a(1, bArr3, 0, 0);
                    return;
                }
                if (i10 == 21419) {
                    K k11 = bVar.f74740k;
                    Arrays.fill(k11.f1638a, (byte) 0);
                    c2802j.readFully(k11.f1638a, 4 - i11, i11, false);
                    k11.N(0);
                    bVar.f74694A = (int) k11.C();
                    return;
                }
                if (i10 == 25506) {
                    bVar.g(i10);
                    c cVar4 = bVar.f74752y;
                    byte[] bArr4 = new byte[i11];
                    cVar4.l = bArr4;
                    c2802j.readFully(bArr4, 0, i11, false);
                    return;
                }
                if (i10 != 30322) {
                    throw B.a(null, "Unexpected id: " + i10);
                }
                bVar.g(i10);
                c cVar5 = bVar.f74752y;
                byte[] bArr5 = new byte[i11];
                cVar5.f74812x = bArr5;
                c2802j.readFully(bArr5, 0, i11, false);
                return;
            }
            int i29 = bVar.f74708O;
            int i30 = 8;
            K k12 = bVar.f74736i;
            if (i29 == 0) {
                d dVar = bVar.f74722b;
                bVar.f74714U = (int) dVar.c(c2802j, false, true, 8);
                bVar.f74715V = dVar.f74820c;
                bVar.f74710Q = C.TIME_UNSET;
                bVar.f74708O = 1;
                k12.K(0);
            }
            c cVar6 = sparseArray.get(bVar.f74714U);
            if (cVar6 == null) {
                c2802j.h(i11 - bVar.f74715V, false);
                bVar.f74708O = 0;
                return;
            }
            cVar6.f74789a0.getClass();
            if (bVar.f74708O == 1) {
                bVar.k(c2802j, 3);
                int i31 = (k12.f1638a[2] & 6) >> 1;
                if (i31 == 0) {
                    bVar.f74712S = 1;
                    int[] iArr = bVar.f74713T;
                    if (iArr == null) {
                        iArr = new int[1];
                    } else if (iArr.length < 1) {
                        iArr = new int[Math.max(iArr.length * 2, 1)];
                    }
                    bVar.f74713T = iArr;
                    iArr[0] = (i11 - bVar.f74715V) - 3;
                } else {
                    bVar.k(c2802j, 4);
                    int i32 = (k12.f1638a[3] & 255) + 1;
                    bVar.f74712S = i32;
                    int[] iArr2 = bVar.f74713T;
                    if (iArr2 == null) {
                        iArr2 = new int[i32];
                    } else if (iArr2.length < i32) {
                        iArr2 = new int[Math.max(iArr2.length * 2, i32)];
                    }
                    bVar.f74713T = iArr2;
                    if (i31 == 2) {
                        int i33 = (i11 - bVar.f74715V) - 4;
                        int i34 = bVar.f74712S;
                        Arrays.fill(iArr2, 0, i34, i33 / i34);
                    } else {
                        if (i31 == 1) {
                            int i35 = 4;
                            int i36 = 0;
                            int i37 = 0;
                            while (true) {
                                i21 = bVar.f74712S - 1;
                                if (i36 >= i21) {
                                    break;
                                }
                                bVar.f74713T[i36] = 0;
                                while (true) {
                                    i22 = i35 + 1;
                                    bVar.k(c2802j, i22);
                                    int i38 = k12.f1638a[i35] & 255;
                                    int[] iArr3 = bVar.f74713T;
                                    i23 = iArr3[i36] + i38;
                                    iArr3[i36] = i23;
                                    if (i38 != 255) {
                                        break;
                                    } else {
                                        i35 = i22;
                                    }
                                }
                                i37 += i23;
                                i36++;
                                i35 = i22;
                            }
                            bVar.f74713T[i21] = ((i11 - bVar.f74715V) - i35) - i37;
                        } else {
                            if (i31 != 3) {
                                throw B.a(null, "Unexpected lacing value: " + i31);
                            }
                            int i39 = 4;
                            int i40 = 0;
                            int i41 = 0;
                            while (true) {
                                int i42 = bVar.f74712S - i26;
                                if (i40 >= i42) {
                                    i13 = i25;
                                    i14 = i27;
                                    i15 = i26;
                                    bVar.f74713T[i42] = ((i11 - bVar.f74715V) - i39) - i41;
                                    break;
                                }
                                bVar.f74713T[i40] = i27;
                                int i43 = i39 + 1;
                                bVar.k(c2802j, i43);
                                if (k12.f1638a[i39] == 0) {
                                    throw B.a(null, "No valid varint length mask found");
                                }
                                int i44 = i27;
                                while (true) {
                                    if (i44 >= i30) {
                                        i16 = i25;
                                        i17 = i27;
                                        i18 = i30;
                                        i19 = i26;
                                        j10 = 0;
                                        i20 = i43;
                                        break;
                                    }
                                    i18 = i30;
                                    int i45 = i26 << (7 - i44);
                                    i17 = i27;
                                    if ((k12.f1638a[i39] & i45) != 0) {
                                        int i46 = i43 + i44;
                                        bVar.k(c2802j, i46);
                                        i16 = i25;
                                        j10 = k12.f1638a[i39] & 255 & (~i45);
                                        while (i43 < i46) {
                                            j10 = (j10 << i18) | ((long) (k12.f1638a[i43] & 255));
                                            i26 = i26;
                                            i43++;
                                            i46 = i46;
                                        }
                                        i19 = i26;
                                        i20 = i46;
                                        if (i40 <= 0) {
                                            break;
                                        }
                                        j10 -= (1 << ((i44 * 7) + 6)) - 1;
                                        break;
                                    }
                                    i44++;
                                    i27 = i17;
                                    i30 = i18;
                                }
                                if (j10 < -2147483648L || j10 > 2147483647L) {
                                    throw B.a(null, "EBML lacing sample size out of range.");
                                }
                                int i47 = (int) j10;
                                int[] iArr4 = bVar.f74713T;
                                if (i40 != 0) {
                                    i47 += iArr4[i40 - 1];
                                }
                                iArr4[i40] = i47;
                                i41 += i47;
                                i40++;
                                i26 = i19;
                                i27 = i17;
                                i25 = i16;
                                i39 = i20;
                                i30 = i18;
                            }
                        }
                        byte[] bArr6 = k12.f1638a;
                        bVar.f74709P = bVar.m((bArr6[i15] & 255) | (bArr6[i14] << 8)) + bVar.f74706M;
                        if (cVar6.f74795e != i15 || (i10 == 163 && (k12.f1638a[i13] & 128) == 128)) {
                            i24 = 1;
                        } else {
                            i24 = i14;
                        }
                        bVar.f74716W = i24;
                        bVar.f74708O = i13;
                        bVar.f74711R = i14;
                        i12 = BR.heroBGColor;
                    }
                }
                i13 = 2;
                i14 = 0;
                i15 = 1;
                byte[] bArr7 = k12.f1638a;
                bVar.f74709P = bVar.m((bArr7[i15] & 255) | (bArr7[i14] << 8)) + bVar.f74706M;
                if (cVar6.f74795e != i15) {
                    i24 = 1;
                } else {
                    i24 = 1;
                }
                bVar.f74716W = i24;
                bVar.f74708O = i13;
                bVar.f74711R = i14;
                i12 = BR.heroBGColor;
            } else {
                i12 = 163;
            }
            if (i10 == i12) {
                while (true) {
                    int i48 = bVar.f74711R;
                    if (i48 >= bVar.f74712S) {
                        bVar.f74708O = 0;
                        return;
                    }
                    bVar.h(cVar6, ((long) ((bVar.f74711R * cVar6.f74796f) / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE)) + bVar.f74709P, bVar.f74716W, bVar.n(c2802j, cVar6, bVar.f74713T[i48], false), 0);
                    bVar.f74711R++;
                }
            } else {
                while (true) {
                    int i49 = bVar.f74711R;
                    if (i49 >= bVar.f74712S) {
                        return;
                    }
                    int[] iArr5 = bVar.f74713T;
                    iArr5[i49] = bVar.n(c2802j, cVar6, iArr5[i49], true);
                    bVar.f74711R++;
                }
            }
        }

        public final void b(int i10, double d10) throws B {
            b bVar = b.this;
            if (i10 == 181) {
                bVar.g(i10);
                bVar.f74752y.f74780S = (int) d10;
                return;
            }
            if (i10 == 17545) {
                bVar.f74749u = (long) d10;
                return;
            }
            switch (i10) {
                case 21969:
                    bVar.g(i10);
                    bVar.f74752y.f74767F = (float) d10;
                    break;
                case 21970:
                    bVar.g(i10);
                    bVar.f74752y.f74768G = (float) d10;
                    break;
                case 21971:
                    bVar.g(i10);
                    bVar.f74752y.f74769H = (float) d10;
                    break;
                case 21972:
                    bVar.g(i10);
                    bVar.f74752y.f74770I = (float) d10;
                    break;
                case 21973:
                    bVar.g(i10);
                    bVar.f74752y.f74771J = (float) d10;
                    break;
                case 21974:
                    bVar.g(i10);
                    bVar.f74752y.f74772K = (float) d10;
                    break;
                case 21975:
                    bVar.g(i10);
                    bVar.f74752y.f74773L = (float) d10;
                    break;
                case 21976:
                    bVar.g(i10);
                    bVar.f74752y.f74774M = (float) d10;
                    break;
                case 21977:
                    bVar.g(i10);
                    bVar.f74752y.f74775N = (float) d10;
                    break;
                case 21978:
                    bVar.g(i10);
                    bVar.f74752y.f74776O = (float) d10;
                    break;
                default:
                    switch (i10) {
                        case 30323:
                            bVar.g(i10);
                            bVar.f74752y.f74810u = (float) d10;
                            break;
                        case 30324:
                            bVar.g(i10);
                            bVar.f74752y.f74811v = (float) d10;
                            break;
                        case 30325:
                            bVar.g(i10);
                            bVar.f74752y.w = (float) d10;
                            break;
                        default:
                            bVar.getClass();
                            break;
                    }
                    break;
            }
        }

        public final void c(int i10, long j10) throws B {
            b bVar = b.this;
            bVar.getClass();
            if (i10 == 240) {
                if (bVar.f74753z) {
                    return;
                }
                bVar.f(i10);
                if (bVar.f74701H == -1) {
                    bVar.f74701H = j10;
                    return;
                }
                return;
            }
            if (i10 == 241) {
                if (bVar.f74753z) {
                    return;
                }
                bVar.f(i10);
                if (bVar.f74700G == -1) {
                    bVar.f74700G = j10;
                    return;
                }
                return;
            }
            if (i10 == 20529) {
                if (j10 == 0) {
                    return;
                }
                throw B.a(null, "ContentEncodingOrder " + j10 + " not supported");
            }
            if (i10 == 20530) {
                if (j10 == 1) {
                    return;
                }
                throw B.a(null, "ContentEncodingScope " + j10 + " not supported");
            }
            switch (i10) {
                case 131:
                    int i11 = (int) j10;
                    if (i11 == 1) {
                        bVar.g(i10);
                        bVar.f74752y.f74795e = 2;
                        return;
                    }
                    if (i11 == 2) {
                        bVar.g(i10);
                        bVar.f74752y.f74795e = 1;
                        return;
                    } else if (i11 == 17) {
                        bVar.g(i10);
                        bVar.f74752y.f74795e = 3;
                        return;
                    } else if (i11 != 33) {
                        bVar.g(i10);
                        bVar.f74752y.f74795e = -1;
                        return;
                    } else {
                        bVar.g(i10);
                        bVar.f74752y.f74795e = 5;
                        return;
                    }
                case BR.explanation /* 136 */:
                    bVar.g(i10);
                    bVar.f74752y.f74786Y = j10 == 1;
                    return;
                case BR.hasCollab /* 155 */:
                    bVar.f74710Q = bVar.m(j10);
                    return;
                case BR.hasProfile /* 159 */:
                    bVar.g(i10);
                    bVar.f74752y.f74778Q = (int) j10;
                    return;
                case BR.hideTitle /* 176 */:
                    bVar.g(i10);
                    bVar.f74752y.f74803n = (int) j10;
                    return;
                case BR.hometown /* 179 */:
                    if (bVar.f74753z) {
                        return;
                    }
                    bVar.f(i10);
                    bVar.f74698E = bVar.m(j10);
                    return;
                case BR.imageAspectRatio /* 186 */:
                    bVar.g(i10);
                    bVar.f74752y.f74804o = (int) j10;
                    return;
                case BR.isDescriptionVisible /* 215 */:
                    bVar.g(i10);
                    bVar.f74752y.f74794d = (int) j10;
                    return;
                case BR.isInUberHeader /* 231 */:
                    bVar.f74706M = bVar.m(j10);
                    return;
                case BR.isLyricRtl /* 238 */:
                    bVar.f74717X = (int) j10;
                    return;
                case BR.isPreviewPlaying /* 247 */:
                    if (bVar.f74753z) {
                        return;
                    }
                    bVar.f(i10);
                    bVar.f74699F = (int) j10;
                    return;
                case BR.isSeeAllVisible /* 251 */:
                    bVar.f74718Y = true;
                    return;
                case 16871:
                    bVar.g(i10);
                    bVar.f74752y.f74798h = (int) j10;
                    return;
                case 16980:
                    if (j10 == 3) {
                        return;
                    }
                    throw B.a(null, "ContentCompAlgo " + j10 + " not supported");
                case 17029:
                    if (j10 < 1 || j10 > 2) {
                        throw B.a(null, "DocTypeReadVersion " + j10 + " not supported");
                    }
                    return;
                case 17143:
                    if (j10 == 1) {
                        return;
                    }
                    throw B.a(null, "EBMLReadVersion " + j10 + " not supported");
                case 18401:
                    if (j10 == 5) {
                        return;
                    }
                    throw B.a(null, "ContentEncAlgo " + j10 + " not supported");
                case 18408:
                    if (j10 == 1) {
                        return;
                    }
                    throw B.a(null, "AESSettingsCipherMode " + j10 + " not supported");
                case 21420:
                    bVar.f74695B = j10 + bVar.f74747s;
                    return;
                case 21432:
                    int i12 = (int) j10;
                    bVar.g(i10);
                    if (i12 == 0) {
                        bVar.f74752y.f74813y = 0;
                        return;
                    }
                    if (i12 == 1) {
                        bVar.f74752y.f74813y = 2;
                        return;
                    } else if (i12 == 3) {
                        bVar.f74752y.f74813y = 1;
                        return;
                    } else {
                        if (i12 != 15) {
                            return;
                        }
                        bVar.f74752y.f74813y = 3;
                        return;
                    }
                case 21680:
                    bVar.g(i10);
                    bVar.f74752y.f74806q = (int) j10;
                    return;
                case 21682:
                    bVar.g(i10);
                    bVar.f74752y.f74808s = (int) j10;
                    return;
                case 21690:
                    bVar.g(i10);
                    bVar.f74752y.f74807r = (int) j10;
                    return;
                case 21930:
                    bVar.g(i10);
                    bVar.f74752y.f74785X = j10 == 1;
                    return;
                case 21938:
                    bVar.g(i10);
                    c cVar = bVar.f74752y;
                    cVar.f74814z = true;
                    cVar.f74805p = (int) j10;
                    return;
                case 21998:
                    bVar.g(i10);
                    bVar.f74752y.f74797g = (int) j10;
                    return;
                case 22186:
                    bVar.g(i10);
                    bVar.f74752y.f74781T = j10;
                    return;
                case 22203:
                    bVar.g(i10);
                    bVar.f74752y.f74782U = j10;
                    return;
                case 25188:
                    bVar.g(i10);
                    bVar.f74752y.f74779R = (int) j10;
                    return;
                case 30114:
                    bVar.f74719Z = j10;
                    return;
                case 30321:
                    bVar.g(i10);
                    int i13 = (int) j10;
                    if (i13 == 0) {
                        bVar.f74752y.f74809t = 0;
                        return;
                    }
                    if (i13 == 1) {
                        bVar.f74752y.f74809t = 1;
                        return;
                    } else if (i13 == 2) {
                        bVar.f74752y.f74809t = 2;
                        return;
                    } else {
                        if (i13 != 3) {
                            return;
                        }
                        bVar.f74752y.f74809t = 3;
                        return;
                    }
                case 2352003:
                    bVar.g(i10);
                    bVar.f74752y.f74796f = (int) j10;
                    return;
                case 2807729:
                    bVar.f74748t = j10;
                    return;
                default:
                    switch (i10) {
                        case 21945:
                            bVar.g(i10);
                            int i14 = (int) j10;
                            if (i14 == 1) {
                                bVar.f74752y.f74764C = 2;
                                return;
                            } else {
                                if (i14 != 2) {
                                    return;
                                }
                                bVar.f74752y.f74764C = 1;
                                return;
                            }
                        case 21946:
                            bVar.g(i10);
                            int iG = C7049l.g((int) j10);
                            if (iG != -1) {
                                bVar.f74752y.f74763B = iG;
                                return;
                            }
                            return;
                        case 21947:
                            bVar.g(i10);
                            bVar.f74752y.f74814z = true;
                            int iF = C7049l.f((int) j10);
                            if (iF != -1) {
                                bVar.f74752y.f74762A = iF;
                                return;
                            }
                            return;
                        case 21948:
                            bVar.g(i10);
                            bVar.f74752y.f74765D = (int) j10;
                            return;
                        case 21949:
                            bVar.g(i10);
                            bVar.f74752y.f74766E = (int) j10;
                            return;
                        default:
                            return;
                    }
            }
        }

        public final void d(int i10, long j10, long j11) throws B {
            b bVar = b.this;
            bVar.f74739j0.getClass();
            if (i10 == 160) {
                bVar.f74718Y = false;
                bVar.f74719Z = 0L;
                return;
            }
            if (i10 == 174) {
                c cVar = new c();
                bVar.f74752y = cVar;
                cVar.f74788a = bVar.w;
                return;
            }
            if (i10 == 183) {
                if (bVar.f74753z) {
                    return;
                }
                bVar.f(i10);
                bVar.f74699F = -1;
                bVar.f74700G = -1L;
                bVar.f74701H = -1L;
                return;
            }
            if (i10 == 187) {
                if (bVar.f74753z) {
                    return;
                }
                bVar.f(i10);
                bVar.f74698E = C.TIME_UNSET;
                return;
            }
            if (i10 == 19899) {
                bVar.f74694A = -1;
                bVar.f74695B = -1L;
                return;
            }
            if (i10 == 20533) {
                bVar.g(i10);
                bVar.f74752y.f74799i = true;
                return;
            }
            if (i10 == 21968) {
                bVar.g(i10);
                bVar.f74752y.f74814z = true;
                return;
            }
            if (i10 == 408125543) {
                long j12 = bVar.f74747s;
                if (j12 != -1 && j12 != j10) {
                    throw B.a(null, "Multiple Segment elements not supported");
                }
                bVar.f74747s = j10;
                bVar.f74746r = j11;
                return;
            }
            if (i10 == 475249515) {
                if (bVar.f74753z) {
                    return;
                }
                bVar.f74697D = true;
            } else if (i10 == 524531317 && !bVar.f74753z) {
                if (bVar.f74726d && bVar.f74704K != -1) {
                    bVar.f74703J = true;
                } else {
                    bVar.f74739j0.b(new F.b(bVar.f74750v));
                    bVar.f74753z = true;
                }
            }
        }

        public final void e(int i10, String str) throws B {
            b bVar = b.this;
            bVar.getClass();
            if (i10 == 134) {
                bVar.g(i10);
                bVar.f74752y.f74792c = str;
                return;
            }
            if (i10 == 17026) {
                if ("webm".equals(str) || "matroska".equals(str)) {
                    bVar.w = str.equals("webm");
                    return;
                }
                throw B.a(null, "DocType " + str + " not supported");
            }
            if (i10 == 21358) {
                bVar.g(i10);
                bVar.f74752y.f74790b = str;
            } else {
                if (i10 != 2274716) {
                    return;
                }
                bVar.g(i10);
                bVar.f74752y.f74787Z = str;
            }
        }
    }

    /* JADX INFO: renamed from: r4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0818b implements F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C2799g f74755a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final SparseArray<List<a>> f74756b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f74757c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f74758d;

        /* JADX INFO: renamed from: r4.b$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements Comparable<a> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final long f74759a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final long f74760b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final long f74761c;

            public a(long j10, long j11, long j12) {
                this.f74759a = j10;
                this.f74760b = j11;
                this.f74761c = j12;
            }

            @Override // java.lang.Comparable
            public final int compareTo(a aVar) {
                return Long.compare(this.f74759a, aVar.f74759a);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return this.f74759a == aVar.f74759a && this.f74760b == aVar.f74760b && this.f74761c == aVar.f74761c;
            }

            public final int hashCode() {
                return Objects.hash(Long.valueOf(this.f74759a), Long.valueOf(this.f74760b), Long.valueOf(this.f74761c));
            }
        }

        public C0818b(SparseArray<List<a>> sparseArray, long j10, int i10, long j11, long j12) {
            C2799g c2799g;
            int i11;
            this.f74756b = sparseArray;
            this.f74757c = j10;
            this.f74758d = i10;
            List<a> list = sparseArray.get(i10);
            if (list == null || list.isEmpty()) {
                c2799g = null;
            } else {
                int size = list.size();
                int[] iArrCopyOf = new int[size];
                long[] jArrCopyOf = new long[size];
                long[] jArrCopyOf2 = new long[size];
                long[] jArrCopyOf3 = new long[size];
                int i12 = 0;
                for (int i13 = 0; i13 < size; i13++) {
                    a aVar = list.get(i13);
                    jArrCopyOf3[i13] = aVar.f74759a;
                    jArrCopyOf[i13] = aVar.f74760b;
                }
                while (true) {
                    i11 = size - 1;
                    if (i12 >= i11) {
                        break;
                    }
                    int i14 = i12 + 1;
                    iArrCopyOf[i12] = (int) (jArrCopyOf[i14] - jArrCopyOf[i12]);
                    jArrCopyOf2[i12] = jArrCopyOf3[i14] - jArrCopyOf3[i12];
                    i12 = i14;
                }
                int i15 = i11;
                while (i15 > 0 && jArrCopyOf3[i15] >= j10) {
                    i15--;
                }
                iArrCopyOf[i15] = (int) ((j11 + j12) - jArrCopyOf[i15]);
                jArrCopyOf2[i15] = j10 - jArrCopyOf3[i15];
                if (i15 < i11) {
                    C1005x.g("Discarding trailing cue points with timestamps greater than total duration.");
                    int i16 = i15 + 1;
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i16);
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i16);
                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i16);
                    jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i16);
                }
                c2799g = new C2799g(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
            }
            this.f74755a = c2799g;
        }

        @Override // Z3.F
        public final long getDurationUs() {
            return this.f74757c;
        }

        @Override // Z3.F
        public final F.a getSeekPoints(long j10) {
            C2799g c2799g = this.f74755a;
            if (c2799g != null) {
                return c2799g.getSeekPoints(j10);
            }
            G g10 = G.f27979c;
            return new F.a(g10, g10);
        }

        @Override // Z3.F
        public final boolean isSeekable() {
            List<a> list = this.f74756b.get(this.f74758d);
            return (list == null || list.isEmpty()) ? false : true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public byte[] f74777P;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public N f74783V;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public boolean f74785X;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f74788a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public M f74789a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f74790b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public r f74791b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f74792c;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public int f74793c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f74794d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f74795e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f74796f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f74797g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f74798h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f74799i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public byte[] f74800j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public M.a f74801k;
        public byte[] l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public C7053p f74802m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f74803n = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f74804o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f74805p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f74806q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f74807r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f74808s = 0;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f74809t = -1;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public float f74810u = 0.0f;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public float f74811v = 0.0f;
        public float w = 0.0f;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public byte[] f74812x = null;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f74813y = -1;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public boolean f74814z = false;

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public int f74762A = -1;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public int f74763B = -1;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public int f74764C = -1;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public int f74765D = ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public int f74766E = 200;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public float f74767F = -1.0f;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public float f74768G = -1.0f;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public float f74769H = -1.0f;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public float f74770I = -1.0f;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public float f74771J = -1.0f;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public float f74772K = -1.0f;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public float f74773L = -1.0f;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public float f74774M = -1.0f;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public float f74775N = -1.0f;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public float f74776O = -1.0f;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public int f74778Q = 1;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        public int f74779R = -1;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        public int f74780S = 8000;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public long f74781T = 0;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public long f74782U = 0;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public boolean f74784W = false;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public boolean f74786Y = true;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public String f74787Z = "eng";

        public final byte[] a(String str) throws B {
            byte[] bArr = this.l;
            if (bArr != null) {
                return bArr;
            }
            throw B.a(null, "Missing CodecPrivate for codec " + str);
        }
    }

    static {
        int i10 = d0.f1720a;
        f74689l0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        f74690m0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        f74691n0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        f74692o0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap map = new HashMap();
        A.b.f(0, map, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        A.b.f(BR.horizontalMargin, map, "htc_video_rotA-180", BR.likeEnabled, "htc_video_rotA-270");
        f74693p0 = Collections.unmodifiableMap(map);
    }

    public b(n.a aVar, int i10) {
        p354r4.a aVar2 = new p354r4.a();
        this.f74747s = -1L;
        this.f74748t = C.TIME_UNSET;
        this.f74749u = C.TIME_UNSET;
        this.f74750v = C.TIME_UNSET;
        this.f74698E = C.TIME_UNSET;
        this.f74699F = -1;
        this.f74700G = -1L;
        this.f74701H = -1L;
        this.f74702I = -1;
        this.f74704K = -1L;
        this.f74705L = -1L;
        this.f74706M = C.TIME_UNSET;
        this.f74720a = aVar2;
        aVar2.f74682d = new a();
        this.f74730f = aVar;
        this.f74696C = new SparseArray<>();
        this.f74726d = (i10 & 1) == 0;
        this.f74728e = (i10 & 2) == 0;
        this.f74722b = new d();
        this.f74724c = new SparseArray<>();
        this.f74736i = new K(4);
        this.f74738j = new K(ByteBuffer.allocate(4).putInt(-1).array());
        this.f74740k = new K(4);
        this.f74732g = new K(g.f2557a);
        this.f74734h = new K(4);
        this.l = new K();
        this.f74741m = new K();
        this.f74742n = new K(8);
        this.f74743o = new K();
        this.f74744p = new K();
        this.f74713T = new int[1];
        this.f74751x = true;
    }

    public static byte[] i(long j10, String str, long j11) {
        m.n(j10 != C.TIME_UNSET);
        int i10 = (int) (j10 / 3600000000L);
        long j12 = j10 - (((long) i10) * 3600000000L);
        int i11 = (int) (j12 / 60000000);
        long j13 = j12 - (((long) i11) * 60000000);
        int i12 = (int) (j13 / 1000000);
        String str2 = String.format(Locale.US, str, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf((int) ((j13 - (((long) i12) * 1000000)) / j11)));
        int i13 = d0.f1720a;
        return str2.getBytes(StandardCharsets.UTF_8);
    }

    @Override // Z3.InterfaceC2806n
    public final void a(InterfaceC2808p interfaceC2808p) {
        if (this.f74728e) {
            interfaceC2808p = new o(interfaceC2808p, this.f74730f);
        }
        this.f74739j0 = interfaceC2808p;
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(InterfaceC2807o interfaceC2807o) throws IOException {
        p354r4.c cVar = new p354r4.c();
        C2802j c2802j = (C2802j) interfaceC2807o;
        long j10 = c2802j.f28091c;
        long j11 = 1024;
        if (j10 != -1 && j10 <= 1024) {
            j11 = j10;
        }
        int i10 = (int) j11;
        K k10 = cVar.f74815a;
        c2802j.peekFully(k10.f1638a, 0, 4, false);
        cVar.f74816b = 4;
        for (long jC = k10.C(); jC != 440786851; jC = ((jC << 8) & (-256)) | ((long) (k10.f1638a[0] & 255))) {
            int i11 = cVar.f74816b + 1;
            cVar.f74816b = i11;
            if (i11 == i10) {
                return false;
            }
            c2802j.peekFully(k10.f1638a, 0, 1, false);
        }
        long jA = cVar.a(c2802j);
        long j12 = cVar.f74816b;
        if (jA != Long.MIN_VALUE && (j10 == -1 || j12 + jA < j10)) {
            while (true) {
                long j13 = cVar.f74816b;
                long j14 = j12 + jA;
                if (j13 < j14) {
                    if (cVar.a(c2802j) == Long.MIN_VALUE) {
                        break;
                    }
                    long jA2 = cVar.a(c2802j);
                    if (jA2 < 0 || jA2 > 2147483647L) {
                        break;
                    }
                    if (jA2 != 0) {
                        int i12 = (int) jA2;
                        c2802j.c(i12, false);
                        cVar.f74816b += i12;
                    }
                } else if (j13 == j14) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:192:0x040c  */
    /* JADX WARN: Code duplicated, block: B:338:0x0656 A[PHI: r40
      0x0656: PHI (r40v38 java.lang.String) = 
      (r40v3 java.lang.String)
      (r40v4 java.lang.String)
      (r40v5 java.lang.String)
      (r40v6 java.lang.String)
      (r40v7 java.lang.String)
      (r40v8 java.lang.String)
      (r40v9 java.lang.String)
      (r40v10 java.lang.String)
      (r40v11 java.lang.String)
      (r40v12 java.lang.String)
      (r40v13 java.lang.String)
      (r40v14 java.lang.String)
      (r40v15 java.lang.String)
      (r40v16 java.lang.String)
      (r40v17 java.lang.String)
      (r40v18 java.lang.String)
      (r40v19 java.lang.String)
      (r40v20 java.lang.String)
      (r40v21 java.lang.String)
      (r40v22 java.lang.String)
      (r40v23 java.lang.String)
      (r40v24 java.lang.String)
      (r40v25 java.lang.String)
      (r40v26 java.lang.String)
      (r40v27 java.lang.String)
      (r40v28 java.lang.String)
      (r40v29 java.lang.String)
      (r40v30 java.lang.String)
      (r40v31 java.lang.String)
      (r40v32 java.lang.String)
      (r40v33 java.lang.String)
      (r40v34 java.lang.String)
      (r40v35 java.lang.String)
      (r40v39 java.lang.String)
     binds: [B:472:0x084f, B:468:0x0844, B:464:0x0839, B:460:0x082e, B:456:0x0823, B:452:0x0818, B:448:0x080d, B:444:0x0800, B:440:0x07f0, B:436:0x07e0, B:432:0x07d0, B:428:0x07c0, B:424:0x07b0, B:420:0x07a0, B:416:0x0790, B:412:0x0780, B:408:0x0770, B:404:0x0760, B:400:0x0750, B:396:0x0740, B:392:0x0730, B:388:0x0720, B:384:0x0710, B:380:0x0700, B:376:0x06f0, B:372:0x06e0, B:368:0x06d0, B:364:0x06c0, B:360:0x06b0, B:356:0x06a0, B:352:0x0690, B:348:0x0680, B:344:0x0670, B:337:0x0654] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:642:0x0d0e  */
    /* JADX WARN: Code duplicated, block: B:647:0x0d25  */
    /* JADX WARN: Code duplicated, block: B:648:0x0d27  */
    /* JADX WARN: Code duplicated, block: B:651:0x0d38  */
    /* JADX WARN: Code duplicated, block: B:652:0x0d46  */
    /* JADX WARN: Code duplicated, block: B:654:0x0d4c  */
    /* JADX WARN: Code duplicated, block: B:656:0x0d50  */
    /* JADX WARN: Code duplicated, block: B:658:0x0d55  */
    /* JADX WARN: Code duplicated, block: B:661:0x0d5d  */
    /* JADX WARN: Code duplicated, block: B:663:0x0d62  */
    /* JADX WARN: Code duplicated, block: B:666:0x0d69  */
    /* JADX WARN: Code duplicated, block: B:669:0x0d77  */
    /* JADX WARN: Code duplicated, block: B:672:0x0d7c  */
    /* JADX WARN: Code duplicated, block: B:674:0x0d82  */
    /* JADX WARN: Code duplicated, block: B:692:0x0db8  */
    /* JADX WARN: Code duplicated, block: B:696:0x0e60  */
    /* JADX WARN: Code duplicated, block: B:699:0x0e67  */
    /* JADX WARN: Code duplicated, block: B:702:0x0e7a  */
    /* JADX WARN: Code duplicated, block: B:705:0x0e7f  */
    /* JADX WARN: Code duplicated, block: B:711:0x0e98  */
    /* JADX WARN: Code duplicated, block: B:712:0x0e9a  */
    /* JADX WARN: Code duplicated, block: B:714:0x0ea4  */
    /* JADX WARN: Code duplicated, block: B:715:0x0ea7  */
    /* JADX WARN: Code duplicated, block: B:717:0x0eb1  */
    /* JADX WARN: Code duplicated, block: B:723:0x0ec9  */
    /* JADX WARN: Code duplicated, block: B:725:0x0ee2  */
    /* JADX WARN: Code duplicated, block: B:727:0x0eea  */
    /* JADX WARN: Code duplicated, block: B:742:0x0f17  */
    /* JADX WARN: Code duplicated, block: B:747:0x0f2b  */
    /* JADX WARN: Code duplicated, block: B:748:0x0f2e  */
    /* JADX WARN: Code duplicated, block: B:808:0x10a5  */
    /* JADX WARN: Code duplicated, block: B:809:0x10b6  */
    /* JADX WARN: Code duplicated, block: B:812:0x10c4  */
    /* JADX WARN: Code duplicated, block: B:813:0x10c6  */
    /* JADX WARN: Code duplicated, block: B:814:0x10c8  */
    /* JADX WARN: Code duplicated, block: B:815:0x10ca  */
    /* JADX WARN: Code duplicated, block: B:816:0x10cc  */
    /* JADX WARN: Code duplicated, block: B:817:0x10ce  */
    /* JADX WARN: Code duplicated, block: B:821:0x10d4  */
    /* JADX WARN: Code duplicated, block: B:823:0x10d9  */
    /* JADX WARN: Code duplicated, block: B:825:0x10dc  */
    /* JADX WARN: Code duplicated, block: B:827:0x10df  */
    /* JADX WARN: Code duplicated, block: B:829:0x10e2  */
    /* JADX WARN: Code duplicated, block: B:838:0x1115  */
    /* JADX WARN: Code duplicated, block: B:839:0x111c  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:844:0x113e  */
    /* JADX WARN: Code duplicated, block: B:845:0x1151  */
    /* JADX WARN: Code duplicated, block: B:847:0x115c  */
    /* JADX WARN: Code duplicated, block: B:849:0x1163  */
    /* JADX WARN: Code duplicated, block: B:850:0x1167  */
    /* JADX WARN: Code duplicated, block: B:859:0x11a3  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:861:0x11ac  */
    /* JADX WARN: Code duplicated, block: B:864:0x11d7  */
    /* JADX WARN: Code duplicated, block: B:86:0x020c  */
    /* JADX WARN: Code duplicated, block: B:878:0x1248 A[LOOP:1: B:7:0x0024->B:878:0x1248, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:880:0x126e  */
    /* JADX WARN: Code duplicated, block: B:883:0x1277  */
    /* JADX WARN: Code duplicated, block: B:885:0x1286  */
    /* JADX WARN: Code duplicated, block: B:889:0x1295 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:919:0x112a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:921:0x118d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:922:0x11c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:930:0x10d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:957:0x1292 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:959:0x128d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v42, types: [Z3.j, Z3.o] */
    /* JADX WARN: Type inference failed for: r10v117 */
    /* JADX WARN: Type inference failed for: r10v34 */
    /* JADX WARN: Type inference failed for: r10v37, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v49 */
    /* JADX WARN: Type inference failed for: r1v33, types: [java.lang.Object, r4.b$c] */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v4, types: [r4.d] */
    /* JADX WARN: Type inference failed for: r9v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // Z3.InterfaceC2806n
    public final int c(InterfaceC2807o interfaceC2807o, E e10) throws IOException {
        int i10;
        SparseArray<c> sparseArray;
        c cVarValueAt;
        N n10;
        String str;
        String str2;
        String str3;
        int i11;
        int i12;
        int i13;
        int i14;
        long j10;
        long j11;
        int i15;
        int i16;
        String str4;
        long j12;
        int i17;
        long jA;
        double dLongBitsToDouble;
        ?? r10;
        int iB;
        int iA;
        String str5;
        boolean z10;
        boolean z11;
        int i18;
        String str6;
        int i19;
        int i20;
        int i21;
        List<byte[]> listE;
        int iA2;
        int i22;
        String str7;
        char c10;
        RuntimeException runtimeException;
        char c11;
        Pair pair;
        List<byte[]> list;
        String str8;
        List<byte[]> listE2;
        int i23;
        r.a aVar;
        boolean zI;
        int i24;
        int i25;
        float f10;
        C7049l c7049l;
        String str9;
        int iIntValue;
        byte[] bArr;
        int i26;
        int i27;
        int i28;
        String str10;
        String str11;
        b bVar;
        D3.a aVarA;
        String str12;
        String str13;
        int i29;
        List<C0818b.a> list2;
        String str14;
        String str15;
        String str16;
        String str17;
        long j13;
        long j14;
        long j15;
        p176i4.c cVar;
        z zVar;
        z zVarA;
        b bVar2 = this;
        String str18 = "A_MPEG/L2";
        String str19 = "A_VORBIS";
        String str20 = "A_TRUEHD";
        String str21 = "A_MS/ACM";
        String str22 = "V_MPEG4/ISO/SP";
        String str23 = "V_MPEG4/ISO/AP";
        String str24 = "A_OPUS";
        bVar2.f74707N = false;
        boolean z12 = true;
        while (z12) {
            int i30 = 8;
            if (!bVar2.f74707N) {
                p354r4.a aVar2 = bVar2.f74720a;
                aVar2.f74682d.getClass();
                while (true) {
                    ArrayDeque<p354r4.a.C0817a> arrayDeque = aVar2.f74680b;
                    p354r4.a.C0817a c0817aPeek = arrayDeque.peek();
                    if (c0817aPeek == null || ((C2802j) interfaceC2807o).getPosition() < c0817aPeek.f74687b) {
                        str18 = str18;
                        str19 = str19;
                        str = str20;
                        str2 = str21;
                        str3 = str22;
                        str24 = str24;
                        boolean z13 = true;
                        ?? r11 = 0;
                        int i31 = aVar2.f74683e;
                        ?? r12 = aVar2.f74681c;
                        if (i31 == 0) {
                            ?? r13 = (C2802j) interfaceC2807o;
                            int i32 = 4;
                            long jC = r12.c(r13, true, false, 4);
                            if (jC == -2) {
                                r13.resetPeekPosition();
                                while (true) {
                                    byte[] bArr2 = aVar2.f74679a;
                                    r13.peekFully(bArr2, r11, i32);
                                    iB = d.b(bArr2[r11]);
                                    if (iB != -1 && iB <= i32) {
                                        iA = (int) d.a(bArr2, iB, r11);
                                        b.this.getClass();
                                        if (iA == 357149030 || iA == 524531317 || iA == 475249515 || iA == 374648427) {
                                        }
                                    }
                                    r13.skipFully(1);
                                    i32 = 4;
                                    r11 = 0;
                                }
                                r13.skipFully(iB);
                                jC = iA;
                            }
                            z13 = true;
                            if (jC == -1) {
                                r10 = 0;
                                z12 = false;
                            } else {
                                aVar2.f74684f = (int) jC;
                                aVar2.f74683e = 1;
                                if (aVar2.f74683e == z13) {
                                    i11 = 8;
                                    aVar2.f74685g = r12.c((C2802j) interfaceC2807o, false, z13, 8);
                                    aVar2.f74683e = 2;
                                } else {
                                    i11 = 8;
                                }
                                a aVar3 = aVar2.f74682d;
                                i12 = aVar2.f74684f;
                                b.this.getClass();
                                switch (i12) {
                                    case 131:
                                    case BR.explanation /* 136 */:
                                    case BR.hasCollab /* 155 */:
                                    case BR.hasProfile /* 159 */:
                                    case BR.hideTitle /* 176 */:
                                    case BR.hometown /* 179 */:
                                    case BR.imageAspectRatio /* 186 */:
                                    case BR.isDescriptionVisible /* 215 */:
                                    case BR.isInUberHeader /* 231 */:
                                    case BR.isLyricRtl /* 238 */:
                                    case 240:
                                    case BR.isPageHeader /* 241 */:
                                    case BR.isPreviewPlaying /* 247 */:
                                    case BR.isSeeAllVisible /* 251 */:
                                    case 16871:
                                    case 16980:
                                    case 17029:
                                    case 17143:
                                    case 18401:
                                    case 18408:
                                    case 20529:
                                    case 20530:
                                    case 21420:
                                    case 21432:
                                    case 21680:
                                    case 21682:
                                    case 21690:
                                    case 21930:
                                    case 21938:
                                    case 21945:
                                    case 21946:
                                    case 21947:
                                    case 21948:
                                    case 21949:
                                    case 21998:
                                    case 22186:
                                    case 22203:
                                    case 25188:
                                    case 30114:
                                    case 30321:
                                    case 2352003:
                                    case 2807729:
                                        i13 = 2;
                                        break;
                                    case 134:
                                    case 17026:
                                    case 21358:
                                    case 2274716:
                                        i13 = 3;
                                        break;
                                    case BR.hasVariation /* 160 */:
                                    case BR.heroOverlayTitle /* 166 */:
                                    case BR.hideSeparator /* 174 */:
                                    case BR.horizontalPaddingOverride /* 183 */:
                                    case BR.imageHeight /* 187 */:
                                    case 224:
                                    case BR.isFirst /* 225 */:
                                    case 16868:
                                    case 18407:
                                    case 19899:
                                    case 20532:
                                    case 20533:
                                    case 21936:
                                    case 21968:
                                    case 25152:
                                    case 28032:
                                    case 30113:
                                    case 30320:
                                    case 290298740:
                                    case 357149030:
                                    case 374648427:
                                    case 408125543:
                                    case 440786851:
                                    case 475249515:
                                    case 524531317:
                                        i13 = 1;
                                        break;
                                    case BR.height /* 161 */:
                                    case BR.heroBGColor /* 163 */:
                                    case BR.heroOverlayDesc /* 165 */:
                                    case 16877:
                                    case 16981:
                                    case 18402:
                                    case 21419:
                                    case 25506:
                                    case 30322:
                                        i13 = 4;
                                        break;
                                    case BR.horizontalMarginOverride /* 181 */:
                                    case 17545:
                                    case 21969:
                                    case 21970:
                                    case 21971:
                                    case 21972:
                                    case 21973:
                                    case 21974:
                                    case 21975:
                                    case 21976:
                                    case 21977:
                                    case 21978:
                                    case 30323:
                                    case 30324:
                                    case 30325:
                                        i13 = 5;
                                        break;
                                    default:
                                        i13 = 0;
                                        break;
                                }
                                if (i13 != 0) {
                                    if (i13 != 1) {
                                        long position = ((C2802j) interfaceC2807o).getPosition();
                                        arrayDeque.push(new p354r4.a.C0817a(aVar2.f74684f, position + aVar2.f74685g));
                                        aVar2.f74682d.d(aVar2.f74684f, position, aVar2.f74685g);
                                        i14 = 0;
                                        aVar2.f74683e = 0;
                                    } else if (i13 != 2) {
                                        j10 = aVar2.f74685g;
                                        if (j10 <= 8) {
                                            throw B.a(null, "Invalid integer size: " + aVar2.f74685g);
                                        }
                                        aVar2.f74682d.c(aVar2.f74684f, aVar2.a((C2802j) interfaceC2807o, (int) j10));
                                        i14 = 0;
                                        aVar2.f74683e = 0;
                                    } else if (i13 != 3) {
                                        j11 = aVar2.f74685g;
                                        if (j11 <= 2147483647L) {
                                            throw B.a(null, "String element size: " + aVar2.f74685g);
                                        }
                                        a aVar4 = aVar2.f74682d;
                                        int i33 = aVar2.f74684f;
                                        i15 = (int) j11;
                                        if (i15 == 0) {
                                            str4 = "";
                                            i16 = 0;
                                        } else {
                                            byte[] bArr3 = new byte[i15];
                                            i16 = 0;
                                            ((C2802j) interfaceC2807o).readFully(bArr3, 0, i15);
                                            while (i15 > 0 && bArr3[i15 - 1] == 0) {
                                                i15--;
                                            }
                                            str4 = new String(bArr3, 0, i15);
                                        }
                                        aVar4.e(i33, str4);
                                        aVar2.f74683e = i16;
                                        i14 = i16;
                                    } else if (i13 != 4) {
                                        aVar2.f74682d.a(aVar2.f74684f, (int) aVar2.f74685g, (C2802j) interfaceC2807o);
                                        i14 = 0;
                                        aVar2.f74683e = 0;
                                    } else {
                                        if (i13 == 5) {
                                            throw B.a(null, "Invalid element type " + i13);
                                        }
                                        j12 = aVar2.f74685g;
                                        if (j12 == 4 && j12 != 8) {
                                            throw B.a(null, "Invalid float size: " + aVar2.f74685g);
                                        }
                                        a aVar5 = aVar2.f74682d;
                                        int i34 = aVar2.f74684f;
                                        i17 = (int) j12;
                                        jA = aVar2.a((C2802j) interfaceC2807o, i17);
                                        if (i17 == 4) {
                                            dLongBitsToDouble = Float.intBitsToFloat((int) jA);
                                        } else {
                                            dLongBitsToDouble = Double.longBitsToDouble(jA);
                                        }
                                        aVar5.b(i34, dLongBitsToDouble);
                                        i14 = 0;
                                        aVar2.f74683e = 0;
                                    }
                                    z12 = true;
                                    r10 = i14;
                                } else {
                                    ((C2802j) interfaceC2807o).skipFully((int) aVar2.f74685g);
                                    aVar2.f74683e = 0;
                                    i30 = i11;
                                    str24 = str24;
                                    str20 = str;
                                    str18 = str18;
                                    str19 = str19;
                                    str22 = str3;
                                    str21 = str2;
                                }
                            }
                        } else {
                            if (aVar2.f74683e == z13) {
                                i11 = 8;
                                aVar2.f74685g = r12.c((C2802j) interfaceC2807o, false, z13, 8);
                                aVar2.f74683e = 2;
                            } else {
                                i11 = 8;
                            }
                            a aVar6 = aVar2.f74682d;
                            i12 = aVar2.f74684f;
                            b.this.getClass();
                            switch (i12) {
                                case 131:
                                case BR.explanation /* 136 */:
                                case BR.hasCollab /* 155 */:
                                case BR.hasProfile /* 159 */:
                                case BR.hideTitle /* 176 */:
                                case BR.hometown /* 179 */:
                                case BR.imageAspectRatio /* 186 */:
                                case BR.isDescriptionVisible /* 215 */:
                                case BR.isInUberHeader /* 231 */:
                                case BR.isLyricRtl /* 238 */:
                                case 240:
                                case BR.isPageHeader /* 241 */:
                                case BR.isPreviewPlaying /* 247 */:
                                case BR.isSeeAllVisible /* 251 */:
                                case 16871:
                                case 16980:
                                case 17029:
                                case 17143:
                                case 18401:
                                case 18408:
                                case 20529:
                                case 20530:
                                case 21420:
                                case 21432:
                                case 21680:
                                case 21682:
                                case 21690:
                                case 21930:
                                case 21938:
                                case 21945:
                                case 21946:
                                case 21947:
                                case 21948:
                                case 21949:
                                case 21998:
                                case 22186:
                                case 22203:
                                case 25188:
                                case 30114:
                                case 30321:
                                case 2352003:
                                case 2807729:
                                    i13 = 2;
                                    break;
                                case 134:
                                case 17026:
                                case 21358:
                                case 2274716:
                                    i13 = 3;
                                    break;
                                case BR.hasVariation /* 160 */:
                                case BR.heroOverlayTitle /* 166 */:
                                case BR.hideSeparator /* 174 */:
                                case BR.horizontalPaddingOverride /* 183 */:
                                case BR.imageHeight /* 187 */:
                                case 224:
                                case BR.isFirst /* 225 */:
                                case 16868:
                                case 18407:
                                case 19899:
                                case 20532:
                                case 20533:
                                case 21936:
                                case 21968:
                                case 25152:
                                case 28032:
                                case 30113:
                                case 30320:
                                case 290298740:
                                case 357149030:
                                case 374648427:
                                case 408125543:
                                case 440786851:
                                case 475249515:
                                case 524531317:
                                    i13 = 1;
                                    break;
                                case BR.height /* 161 */:
                                case BR.heroBGColor /* 163 */:
                                case BR.heroOverlayDesc /* 165 */:
                                case 16877:
                                case 16981:
                                case 18402:
                                case 21419:
                                case 25506:
                                case 30322:
                                    i13 = 4;
                                    break;
                                case BR.horizontalMarginOverride /* 181 */:
                                case 17545:
                                case 21969:
                                case 21970:
                                case 21971:
                                case 21972:
                                case 21973:
                                case 21974:
                                case 21975:
                                case 21976:
                                case 21977:
                                case 21978:
                                case 30323:
                                case 30324:
                                case 30325:
                                    i13 = 5;
                                    break;
                                default:
                                    i13 = 0;
                                    break;
                            }
                            if (i13 != 0) {
                                if (i13 != 1) {
                                    long position2 = ((C2802j) interfaceC2807o).getPosition();
                                    arrayDeque.push(new p354r4.a.C0817a(aVar2.f74684f, position2 + aVar2.f74685g));
                                    aVar2.f74682d.d(aVar2.f74684f, position2, aVar2.f74685g);
                                    i14 = 0;
                                    aVar2.f74683e = 0;
                                } else if (i13 != 2) {
                                    j10 = aVar2.f74685g;
                                    if (j10 <= 8) {
                                        throw B.a(null, "Invalid integer size: " + aVar2.f74685g);
                                    }
                                    aVar2.f74682d.c(aVar2.f74684f, aVar2.a((C2802j) interfaceC2807o, (int) j10));
                                    i14 = 0;
                                    aVar2.f74683e = 0;
                                } else if (i13 != 3) {
                                    j11 = aVar2.f74685g;
                                    if (j11 <= 2147483647L) {
                                        throw B.a(null, "String element size: " + aVar2.f74685g);
                                    }
                                    a aVar7 = aVar2.f74682d;
                                    int i35 = aVar2.f74684f;
                                    i15 = (int) j11;
                                    if (i15 == 0) {
                                        str4 = "";
                                        i16 = 0;
                                    } else {
                                        byte[] bArr4 = new byte[i15];
                                        i16 = 0;
                                        ((C2802j) interfaceC2807o).readFully(bArr4, 0, i15);
                                        while (i15 > 0) {
                                            i15--;
                                        }
                                        str4 = new String(bArr4, 0, i15);
                                    }
                                    aVar7.e(i35, str4);
                                    aVar2.f74683e = i16;
                                    i14 = i16;
                                } else if (i13 != 4) {
                                    aVar2.f74682d.a(aVar2.f74684f, (int) aVar2.f74685g, (C2802j) interfaceC2807o);
                                    i14 = 0;
                                    aVar2.f74683e = 0;
                                } else {
                                    if (i13 == 5) {
                                        throw B.a(null, "Invalid element type " + i13);
                                    }
                                    j12 = aVar2.f74685g;
                                    if (j12 == 4) {
                                    }
                                    a aVar8 = aVar2.f74682d;
                                    int i36 = aVar2.f74684f;
                                    i17 = (int) j12;
                                    jA = aVar2.a((C2802j) interfaceC2807o, i17);
                                    if (i17 == 4) {
                                        dLongBitsToDouble = Float.intBitsToFloat((int) jA);
                                    } else {
                                        dLongBitsToDouble = Double.longBitsToDouble(jA);
                                    }
                                    aVar8.b(i36, dLongBitsToDouble);
                                    i14 = 0;
                                    aVar2.f74683e = 0;
                                }
                                z12 = true;
                                r10 = i14;
                            } else {
                                ((C2802j) interfaceC2807o).skipFully((int) aVar2.f74685g);
                                aVar2.f74683e = 0;
                                i30 = i11;
                                str24 = str24;
                                str20 = str;
                                str18 = str18;
                                str19 = str19;
                                str22 = str3;
                                str21 = str2;
                            }
                        }
                    } else {
                        a aVar9 = aVar2.f74682d;
                        int i37 = arrayDeque.pop().f74686a;
                        b bVar3 = b.this;
                        bVar3.f74739j0.getClass();
                        SparseArray sparseArray2 = bVar3.f74724c;
                        if (i37 != 160) {
                            if (i37 != 174) {
                                SparseArray<List<C0818b.a>> sparseArray3 = bVar3.f74696C;
                                if (i37 == 183) {
                                    str = str20;
                                    str2 = str21;
                                    str12 = str22;
                                    str13 = str23;
                                    if (!bVar3.f74753z) {
                                        bVar3.f(i37);
                                        if (bVar3.f74698E != C.TIME_UNSET && (i29 = bVar3.f74699F) != -1 && bVar3.f74700G != -1) {
                                            List<C0818b.a> arrayList = sparseArray3.get(i29);
                                            if (arrayList == null) {
                                                arrayList = new ArrayList<>();
                                                sparseArray3.put(bVar3.f74699F, arrayList);
                                            }
                                            arrayList.add(new C0818b.a(bVar3.f74698E, bVar3.f74747s + bVar3.f74700G, bVar3.f74701H));
                                            str3 = str12;
                                            str23 = str13;
                                            z10 = false;
                                            z11 = true;
                                        }
                                    }
                                    str18 = str18;
                                    str19 = str19;
                                    str3 = str12;
                                    str23 = str13;
                                    str5 = str24;
                                } else {
                                    if (i37 == 19899) {
                                        str = str20;
                                        str2 = str21;
                                        str12 = str22;
                                        str13 = str23;
                                        int i38 = bVar3.f74694A;
                                        if (i38 != -1) {
                                            long j16 = bVar3.f74695B;
                                            if (j16 != -1) {
                                                if (i38 == 475249515) {
                                                    bVar3.f74704K = j16;
                                                    str3 = str12;
                                                    str23 = str13;
                                                    z10 = false;
                                                    z11 = true;
                                                }
                                                str18 = str18;
                                                str19 = str19;
                                                str3 = str12;
                                                str23 = str13;
                                                str5 = str24;
                                            }
                                        }
                                        throw B.a(null, "Mandatory element SeekID or SeekPosition not found");
                                    }
                                    if (i37 != 25152) {
                                        if (i37 == 28032) {
                                            str = str20;
                                            str2 = str21;
                                            str12 = str22;
                                            str13 = str23;
                                            bVar3.g(i37);
                                            c cVar2 = bVar3.f74752y;
                                            if (cVar2.f74799i && cVar2.f74800j != null) {
                                                throw B.a(null, "Combining encryption and compression is not supported");
                                            }
                                        } else if (i37 == 357149030) {
                                            str = str20;
                                            str2 = str21;
                                            str12 = str22;
                                            str13 = str23;
                                            if (bVar3.f74748t == C.TIME_UNSET) {
                                                bVar3.f74748t = 1000000L;
                                            }
                                            long j17 = bVar3.f74749u;
                                            if (j17 != C.TIME_UNSET) {
                                                bVar3.f74750v = bVar3.m(j17);
                                                str3 = str12;
                                                str23 = str13;
                                                z10 = false;
                                                z11 = true;
                                            }
                                        } else if (i37 == 374648427) {
                                            str = str20;
                                            str2 = str21;
                                            str12 = str22;
                                            str13 = str23;
                                            if (sparseArray2.size() == 0) {
                                                throw B.a(null, "No valid tracks were found");
                                            }
                                            boolean z14 = !bVar3.f74726d || bVar3.f74704K == -1;
                                            int i39 = -1;
                                            int i40 = -1;
                                            int i41 = -1;
                                            int i42 = -1;
                                            for (int i43 = 0; i43 < sparseArray2.size(); i43++) {
                                                c cVar3 = (c) sparseArray2.valueAt(i43);
                                                int i44 = cVar3.f74795e;
                                                if (i44 == 2) {
                                                    if (cVar3.f74786Y) {
                                                        i39 = cVar3.f74794d;
                                                    }
                                                    if (i40 == -1) {
                                                        i40 = cVar3.f74794d;
                                                    }
                                                } else if (i44 == 1) {
                                                    if (cVar3.f74786Y) {
                                                        i41 = cVar3.f74794d;
                                                    }
                                                    if (i42 == -1) {
                                                        i42 = cVar3.f74794d;
                                                    }
                                                }
                                                if (z14) {
                                                    cVar3.f74789a0.getClass();
                                                    if (!cVar3.f74784W) {
                                                        M m10 = cVar3.f74789a0;
                                                        r rVar = cVar3.f74791b0;
                                                        rVar.getClass();
                                                        m10.f(rVar);
                                                    }
                                                }
                                            }
                                            if (i39 != -1) {
                                                bVar3.f74702I = i39;
                                            } else if (i40 != -1) {
                                                bVar3.f74702I = i40;
                                            } else if (i41 != -1) {
                                                bVar3.f74702I = i41;
                                            } else if (i42 != -1) {
                                                bVar3.f74702I = i42;
                                            } else {
                                                bVar3.f74702I = sparseArray2.size() > 0 ? ((c) sparseArray2.valueAt(0)).f74794d : -1;
                                            }
                                            if (z14) {
                                                bVar3.j();
                                                str3 = str12;
                                                str23 = str13;
                                                z10 = false;
                                                z11 = true;
                                            }
                                        } else if (i37 == 475249515 && !bVar3.f74753z) {
                                            int i45 = 0;
                                            while (true) {
                                                if (i45 < sparseArray3.size()) {
                                                    if (sparseArray3.valueAt(i45).isEmpty()) {
                                                        i45++;
                                                    } else if (bVar3.f74750v != C.TIME_UNSET) {
                                                        for (int i46 = 0; i46 < sparseArray3.size(); i46++) {
                                                            Collections.sort(sparseArray3.valueAt(i46));
                                                        }
                                                        C0818b c0818b = new C0818b(sparseArray3, bVar3.f74750v, bVar3.f74702I, bVar3.f74747s, bVar3.f74746r);
                                                        sparseArray3 = sparseArray3;
                                                        bVar3.f74739j0.b(c0818b);
                                                    }
                                                }
                                                bVar3.f74739j0.b(new F.b(bVar3.f74750v));
                                            }
                                            bVar3.f74753z = true;
                                            bVar3.f74697D = false;
                                            int i47 = 0;
                                            while (i47 < sparseArray2.size()) {
                                                c cVar4 = (c) sparseArray2.valueAt(i47);
                                                long j18 = bVar3.f74750v;
                                                long j19 = bVar3.f74747s;
                                                long j20 = bVar3.f74746r;
                                                int i48 = i47;
                                                if (cVar4.f74795e != 2 || (list2 = sparseArray3.get(cVar4.f74794d)) == null || list2.isEmpty()) {
                                                    str16 = str20;
                                                    str17 = str21;
                                                    str14 = str22;
                                                    str15 = str23;
                                                } else {
                                                    if (list2.isEmpty()) {
                                                        str16 = str20;
                                                        str17 = str21;
                                                        str14 = str22;
                                                        str15 = str23;
                                                    } else {
                                                        int iMin = Math.min(list2.size(), 20);
                                                        double d10 = 0.0d;
                                                        int i49 = 0;
                                                        int i50 = -1;
                                                        while (true) {
                                                            if (i49 < iMin) {
                                                                int i51 = iMin;
                                                                C0818b.a aVar10 = list2.get(i49);
                                                                str14 = str22;
                                                                str15 = str23;
                                                                if (aVar10.f74759a <= 10000000) {
                                                                    int size = list2.size() - 1;
                                                                    String str25 = str20;
                                                                    String str26 = str21;
                                                                    long j21 = aVar10.f74759a;
                                                                    long j22 = aVar10.f74761c;
                                                                    long j23 = aVar10.f74760b;
                                                                    if (i49 < size) {
                                                                        C0818b.a aVar11 = list2.get(i49 + 1);
                                                                        long j24 = (aVar11.f74760b + aVar11.f74761c) - (j23 + j22);
                                                                        j15 = aVar11.f74759a - j21;
                                                                        j14 = j24;
                                                                    } else {
                                                                        j14 = (j19 + j20) - (j23 + j22);
                                                                        j15 = j18 - j21;
                                                                    }
                                                                    if (j15 > 0) {
                                                                        double d11 = j14 / j15;
                                                                        if (d11 > d10) {
                                                                            i50 = i49;
                                                                            d10 = d11;
                                                                        }
                                                                    }
                                                                    i49++;
                                                                    str20 = str25;
                                                                    str22 = str14;
                                                                    iMin = i51;
                                                                    str23 = str15;
                                                                    str21 = str26;
                                                                }
                                                            } else {
                                                                str14 = str22;
                                                                str15 = str23;
                                                            }
                                                        }
                                                        str16 = str20;
                                                        str17 = str21;
                                                        if (i50 != -1) {
                                                            j13 = list2.get(i50).f74759a;
                                                        }
                                                        if (j13 != C.TIME_UNSET) {
                                                            r rVar2 = cVar4.f74791b0;
                                                            rVar2.getClass();
                                                            cVar = new p176i4.c(j13);
                                                            zVar = rVar2.l;
                                                            if (zVar == null) {
                                                                zVarA = new z(cVar);
                                                            } else {
                                                                zVarA = zVar.a(cVar);
                                                            }
                                                            r.a aVarA2 = cVar4.f74791b0.a();
                                                            aVarA2.f86957k = zVarA;
                                                            cVar4.f74791b0 = aVarA2.a();
                                                        }
                                                    }
                                                    j13 = -9223372036854775807L;
                                                    if (j13 != C.TIME_UNSET) {
                                                        r rVar3 = cVar4.f74791b0;
                                                        rVar3.getClass();
                                                        cVar = new p176i4.c(j13);
                                                        zVar = rVar3.l;
                                                        if (zVar == null) {
                                                            zVarA = new z(cVar);
                                                        } else {
                                                            zVarA = zVar.a(cVar);
                                                        }
                                                        r.a aVarA3 = cVar4.f74791b0.a();
                                                        aVarA3.f86957k = zVarA;
                                                        cVar4.f74791b0 = aVarA3.a();
                                                    }
                                                }
                                                if (!cVar4.f74784W) {
                                                    cVar4.f74789a0.getClass();
                                                    M m11 = cVar4.f74789a0;
                                                    r rVar4 = cVar4.f74791b0;
                                                    rVar4.getClass();
                                                    m11.f(rVar4);
                                                }
                                                i47 = i48 + 1;
                                                str20 = str16;
                                                str22 = str14;
                                                str23 = str15;
                                                str21 = str17;
                                            }
                                            str = str20;
                                            str2 = str21;
                                            bVar3.j();
                                            str3 = str22;
                                            z10 = false;
                                            z11 = true;
                                        } else {
                                            str18 = str18;
                                            str19 = str19;
                                            str = str20;
                                            str2 = str21;
                                            str3 = str22;
                                            str5 = str24;
                                        }
                                        str18 = str18;
                                        str19 = str19;
                                        str3 = str12;
                                        str23 = str13;
                                        str5 = str24;
                                    } else {
                                        str = str20;
                                        str2 = str21;
                                        str12 = str22;
                                        str13 = str23;
                                        bVar3.g(i37);
                                        c cVar5 = bVar3.f74752y;
                                        if (cVar5.f74799i) {
                                            M.a aVar12 = cVar5.f74801k;
                                            if (aVar12 == null) {
                                                throw B.a(null, "Encrypted Track found but ContentEncKeyID was not found");
                                            }
                                            cVar5.f74802m = new C7053p(null, true, new C7053p.b(C7048k.f86765b, MimeTypes.VIDEO_WEBM, aVar12.f27996b));
                                            str3 = str12;
                                            str23 = str13;
                                            z10 = false;
                                            z11 = true;
                                        }
                                        str18 = str18;
                                        str19 = str19;
                                        str3 = str12;
                                        str23 = str13;
                                        str5 = str24;
                                    }
                                }
                            } else {
                                str = str20;
                                String str27 = str21;
                                String str28 = str22;
                                String str29 = str23;
                                ?? r14 = bVar3.f74752y;
                                r14.getClass();
                                String str30 = r14.f74792c;
                                if (str30 == null) {
                                    throw B.a(null, "CodecId is missing in TrackEntry element");
                                }
                                switch (str30.hashCode()) {
                                    case -2095576542:
                                        str6 = str28;
                                        str23 = str29;
                                        str2 = str27;
                                        i19 = str30.equals(str23) ? 0 : -1;
                                        break;
                                    case -2095575984:
                                        str6 = str28;
                                        str2 = str27;
                                        if (str30.equals(str6)) {
                                            str23 = str29;
                                            i19 = 1;
                                        } else {
                                            str23 = str29;
                                        }
                                        break;
                                    case -1985379776:
                                        str2 = str27;
                                        if (str30.equals(str2)) {
                                            str6 = str28;
                                            str23 = str29;
                                            i19 = 2;
                                        } else {
                                            str6 = str28;
                                            str23 = str29;
                                        }
                                        break;
                                    case -1784763192:
                                        if (str30.equals(str)) {
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                            i19 = 3;
                                        } else {
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        break;
                                    case -1730367663:
                                        if (str30.equals(str19)) {
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                            i19 = 4;
                                        } else {
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        break;
                                    case -1482641358:
                                        if (str30.equals(str18)) {
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                            i19 = 5;
                                        } else {
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        break;
                                    case -1482641357:
                                        if (str30.equals("A_MPEG/L3")) {
                                            i20 = 6;
                                            i19 = i20;
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        str6 = str28;
                                        str23 = str29;
                                        str2 = str27;
                                        break;
                                    case -1373388978:
                                        if (str30.equals("V_MS/VFW/FOURCC")) {
                                            i20 = 7;
                                            i19 = i20;
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        str6 = str28;
                                        str23 = str29;
                                        str2 = str27;
                                        break;
                                    case -933872740:
                                        if (str30.equals("S_DVBSUB")) {
                                            i19 = i30;
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        str6 = str28;
                                        str23 = str29;
                                        str2 = str27;
                                        break;
                                    case -538363189:
                                        if (str30.equals("V_MPEG4/ISO/ASP")) {
                                            i20 = 9;
                                            i19 = i20;
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        str6 = str28;
                                        str23 = str29;
                                        str2 = str27;
                                        break;
                                    case -538363109:
                                        if (str30.equals("V_MPEG4/ISO/AVC")) {
                                            i20 = 10;
                                            i19 = i20;
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        str6 = str28;
                                        str23 = str29;
                                        str2 = str27;
                                        break;
                                    case -425012669:
                                        if (str30.equals("S_VOBSUB")) {
                                            i20 = 11;
                                            i19 = i20;
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        str6 = str28;
                                        str23 = str29;
                                        str2 = str27;
                                        break;
                                    case -356037306:
                                        if (str30.equals("A_DTS/LOSSLESS")) {
                                            i20 = 12;
                                            i19 = i20;
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        str6 = str28;
                                        str23 = str29;
                                        str2 = str27;
                                        break;
                                    case 62923557:
                                        if (str30.equals("A_AAC")) {
                                            i20 = 13;
                                            i19 = i20;
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        str6 = str28;
                                        str23 = str29;
                                        str2 = str27;
                                        break;
                                    case 62923603:
                                        if (str30.equals("A_AC3")) {
                                            i20 = 14;
                                            i19 = i20;
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        str6 = str28;
                                        str23 = str29;
                                        str2 = str27;
                                        break;
                                    case 62927045:
                                        if (str30.equals("A_DTS")) {
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                            i19 = 15;
                                        } else {
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        break;
                                    case 82318131:
                                        if (str30.equals("V_AV1")) {
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                            i19 = 16;
                                        } else {
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        break;
                                    case 82338133:
                                        if (str30.equals("V_VP8")) {
                                            i20 = 17;
                                            i19 = i20;
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        str6 = str28;
                                        str23 = str29;
                                        str2 = str27;
                                        break;
                                    case 82338134:
                                        if (str30.equals("V_VP9")) {
                                            i20 = 18;
                                            i19 = i20;
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        str6 = str28;
                                        str23 = str29;
                                        str2 = str27;
                                        break;
                                    case 99146302:
                                        if (str30.equals("S_HDMV/PGS")) {
                                            i20 = 19;
                                            i19 = i20;
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        str6 = str28;
                                        str23 = str29;
                                        str2 = str27;
                                        break;
                                    case 444813526:
                                        if (str30.equals("V_THEORA")) {
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                            i19 = 20;
                                        } else {
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        break;
                                    case 542569478:
                                        if (str30.equals("A_DTS/EXPRESS")) {
                                            i20 = 21;
                                            i19 = i20;
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        str6 = str28;
                                        str23 = str29;
                                        str2 = str27;
                                        break;
                                    case 635596514:
                                        if (str30.equals("A_PCM/FLOAT/IEEE")) {
                                            i20 = 22;
                                            i19 = i20;
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        str6 = str28;
                                        str23 = str29;
                                        str2 = str27;
                                        break;
                                    case 725948237:
                                        if (str30.equals("A_PCM/INT/BIG")) {
                                            i20 = 23;
                                            i19 = i20;
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        str6 = str28;
                                        str23 = str29;
                                        str2 = str27;
                                        break;
                                    case 725957860:
                                        if (str30.equals("A_PCM/INT/LIT")) {
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                            i19 = 24;
                                        } else {
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        break;
                                    case 738597099:
                                        if (str30.equals("S_TEXT/ASS")) {
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                            i19 = 25;
                                        } else {
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        break;
                                    case 738614379:
                                        if (str30.equals("S_TEXT/SSA")) {
                                            i20 = 26;
                                            i19 = i20;
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        str6 = str28;
                                        str23 = str29;
                                        str2 = str27;
                                        break;
                                    case 855502857:
                                        if (str30.equals("V_MPEGH/ISO/HEVC")) {
                                            i20 = 27;
                                            i19 = i20;
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        str6 = str28;
                                        str23 = str29;
                                        str2 = str27;
                                        break;
                                    case 1045209816:
                                        if (str30.equals("S_TEXT/WEBVTT")) {
                                            i20 = 28;
                                            i19 = i20;
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        str6 = str28;
                                        str23 = str29;
                                        str2 = str27;
                                        break;
                                    case 1422270023:
                                        if (str30.equals("S_TEXT/UTF8")) {
                                            i20 = 29;
                                            i19 = i20;
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        str6 = str28;
                                        str23 = str29;
                                        str2 = str27;
                                        break;
                                    case 1809237540:
                                        if (str30.equals("V_MPEG2")) {
                                            i20 = 30;
                                            i19 = i20;
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        str6 = str28;
                                        str23 = str29;
                                        str2 = str27;
                                        break;
                                    case 1950749482:
                                        if (str30.equals("A_EAC3")) {
                                            i20 = 31;
                                            i19 = i20;
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        str6 = str28;
                                        str23 = str29;
                                        str2 = str27;
                                        break;
                                    case 1950789798:
                                        if (str30.equals("A_FLAC")) {
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                            i19 = 32;
                                        } else {
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        break;
                                    case 1951062397:
                                        if (str30.equals(str24)) {
                                            i20 = 33;
                                            i19 = i20;
                                            str6 = str28;
                                            str23 = str29;
                                            str2 = str27;
                                        }
                                        str6 = str28;
                                        str23 = str29;
                                        str2 = str27;
                                        break;
                                    default:
                                        str6 = str28;
                                        str23 = str29;
                                        str2 = str27;
                                        break;
                                }
                                switch (i19) {
                                    case 0:
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 13:
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                    case 18:
                                    case 19:
                                    case 20:
                                    case 21:
                                    case 22:
                                    case 23:
                                    case 24:
                                    case 25:
                                    case 26:
                                    case 27:
                                    case 28:
                                    case 29:
                                    case 30:
                                    case 31:
                                    case 32:
                                    case 33:
                                        int i52 = r14.f74794d;
                                        String str31 = MimeTypes.VIDEO_UNKNOWN;
                                        switch (str30.hashCode()) {
                                            case -2095576542:
                                                str5 = str24;
                                                if (str30.equals(str23)) {
                                                    i21 = 0;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case -2095575984:
                                                str5 = str24;
                                                if (str30.equals(str6)) {
                                                    i21 = 1;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case -1985379776:
                                                str5 = str24;
                                                if (str30.equals(str2)) {
                                                    i21 = 2;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case -1784763192:
                                                str5 = str24;
                                                if (str30.equals(str)) {
                                                    i21 = 3;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case -1730367663:
                                                str5 = str24;
                                                if (str30.equals(str19)) {
                                                    i21 = 4;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case -1482641358:
                                                str5 = str24;
                                                if (str30.equals(str18)) {
                                                    i21 = 5;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case -1482641357:
                                                str5 = str24;
                                                if (str30.equals("A_MPEG/L3")) {
                                                    i21 = 6;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case -1373388978:
                                                str5 = str24;
                                                if (str30.equals("V_MS/VFW/FOURCC")) {
                                                    i21 = 7;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case -933872740:
                                                str5 = str24;
                                                if (str30.equals("S_DVBSUB")) {
                                                    i21 = i30;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case -538363189:
                                                str5 = str24;
                                                if (str30.equals("V_MPEG4/ISO/ASP")) {
                                                    i21 = 9;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case -538363109:
                                                str5 = str24;
                                                if (str30.equals("V_MPEG4/ISO/AVC")) {
                                                    i21 = 10;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case -425012669:
                                                str5 = str24;
                                                if (str30.equals("S_VOBSUB")) {
                                                    i21 = 11;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case -356037306:
                                                str5 = str24;
                                                if (str30.equals("A_DTS/LOSSLESS")) {
                                                    i21 = 12;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case 62923557:
                                                str5 = str24;
                                                if (str30.equals("A_AAC")) {
                                                    i21 = 13;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case 62923603:
                                                str5 = str24;
                                                if (str30.equals("A_AC3")) {
                                                    i21 = 14;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case 62927045:
                                                str5 = str24;
                                                if (str30.equals("A_DTS")) {
                                                    i21 = 15;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case 82318131:
                                                str5 = str24;
                                                if (str30.equals("V_AV1")) {
                                                    i21 = 16;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case 82338133:
                                                str5 = str24;
                                                if (str30.equals("V_VP8")) {
                                                    i21 = 17;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case 82338134:
                                                str5 = str24;
                                                if (str30.equals("V_VP9")) {
                                                    i21 = 18;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case 99146302:
                                                str5 = str24;
                                                if (str30.equals("S_HDMV/PGS")) {
                                                    i21 = 19;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case 444813526:
                                                str5 = str24;
                                                if (str30.equals("V_THEORA")) {
                                                    i21 = 20;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case 542569478:
                                                str5 = str24;
                                                if (str30.equals("A_DTS/EXPRESS")) {
                                                    i21 = 21;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case 635596514:
                                                str5 = str24;
                                                if (str30.equals("A_PCM/FLOAT/IEEE")) {
                                                    i21 = 22;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case 725948237:
                                                str5 = str24;
                                                if (str30.equals("A_PCM/INT/BIG")) {
                                                    i21 = 23;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case 725957860:
                                                str5 = str24;
                                                if (str30.equals("A_PCM/INT/LIT")) {
                                                    i21 = 24;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case 738597099:
                                                str5 = str24;
                                                if (str30.equals("S_TEXT/ASS")) {
                                                    i21 = 25;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case 738614379:
                                                str5 = str24;
                                                if (str30.equals("S_TEXT/SSA")) {
                                                    i21 = 26;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case 855502857:
                                                str5 = str24;
                                                if (str30.equals("V_MPEGH/ISO/HEVC")) {
                                                    i21 = 27;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case 1045209816:
                                                str5 = str24;
                                                if (str30.equals("S_TEXT/WEBVTT")) {
                                                    i21 = 28;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case 1422270023:
                                                str5 = str24;
                                                if (str30.equals("S_TEXT/UTF8")) {
                                                    i21 = 29;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case 1809237540:
                                                str5 = str24;
                                                if (str30.equals("V_MPEG2")) {
                                                    i21 = 30;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case 1950749482:
                                                str5 = str24;
                                                if (str30.equals("A_EAC3")) {
                                                    i21 = 31;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case 1950789798:
                                                str5 = str24;
                                                if (str30.equals("A_FLAC")) {
                                                    i21 = 32;
                                                } else {
                                                    i21 = -1;
                                                }
                                                break;
                                            case 1951062397:
                                                if (str30.equals(str24)) {
                                                    str5 = str24;
                                                    i21 = 33;
                                                    break;
                                                }
                                            default:
                                                str5 = str24;
                                                i21 = -1;
                                                break;
                                        }
                                        switch (i21) {
                                            case 0:
                                            case 1:
                                            case 9:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                byte[] bArr5 = r14.l;
                                                List<byte[]> listSingletonList = bArr5 == null ? null : Collections.singletonList(bArr5);
                                                str31 = MimeTypes.VIDEO_MP4V;
                                                listE = listSingletonList;
                                                iA2 = -1;
                                                i22 = -1;
                                                str7 = null;
                                                if (r14.f74777P != null && (aVarA = D3.a.a(new K(r14.f74777P))) != null) {
                                                    str7 = aVarA.f2541a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z15 = r14.f74786Y;
                                                if (r14.f74785X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i53 = (z15 ? 1 : 0) | i23;
                                                aVar = new r.a();
                                                zI = A.i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map = f74693p0;
                                                if (zI) {
                                                    aVar.f86931F = r14.f74778Q;
                                                    aVar.f86932G = r14.f74780S;
                                                    aVar.f86933H = iA2;
                                                } else if (A.m(str31)) {
                                                    if (r14.f74808s == 0) {
                                                        i27 = r14.f74806q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f74803n;
                                                        }
                                                        r14.f74806q = i27;
                                                        i28 = r14.f74807r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f74804o;
                                                        }
                                                        r14.f74807r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f74806q;
                                                    if (i25 != i24 || (i26 = r14.f74807r) == i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = (r14.f74804o * i25) / (r14.f74803n * i26);
                                                    }
                                                    if (r14.f74814z) {
                                                        if (r14.f74767F == -1.0f && r14.f74768G != -1.0f && r14.f74769H != -1.0f && r14.f74770I != -1.0f && r14.f74771J != -1.0f && r14.f74772K != -1.0f && r14.f74773L != -1.0f && r14.f74774M != -1.0f && r14.f74775N != -1.0f && r14.f74776O != -1.0f) {
                                                            byte[] bArr6 = new byte[25];
                                                            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr6).order(ByteOrder.LITTLE_ENDIAN);
                                                            byteBufferOrder.put((byte) 0);
                                                            byteBufferOrder.putShort((short) ((r14.f74767F * 50000.0f) + 0.5f));
                                                            byteBufferOrder.putShort((short) ((r14.f74768G * 50000.0f) + 0.5f));
                                                            byteBufferOrder.putShort((short) ((r14.f74769H * 50000.0f) + 0.5f));
                                                            byteBufferOrder.putShort((short) ((r14.f74770I * 50000.0f) + 0.5f));
                                                            byteBufferOrder.putShort((short) ((r14.f74771J * 50000.0f) + 0.5f));
                                                            byteBufferOrder.putShort((short) ((r14.f74772K * 50000.0f) + 0.5f));
                                                            byteBufferOrder.putShort((short) ((r14.f74773L * 50000.0f) + 0.5f));
                                                            byteBufferOrder.putShort((short) ((r14.f74774M * 50000.0f) + 0.5f));
                                                            byteBufferOrder.putShort((short) (r14.f74775N + 0.5f));
                                                            byteBufferOrder.putShort((short) (r14.f74776O + 0.5f));
                                                            byteBufferOrder.putShort((short) r14.f74765D);
                                                            byteBufferOrder.putShort((short) r14.f74766E);
                                                            bArr = bArr6;
                                                        }
                                                        int i54 = r14.f74762A;
                                                        int i55 = r14.f74764C;
                                                        int i56 = r14.f74763B;
                                                        int i57 = r14.f74805p;
                                                        c7049l = new C7049l(i54, i55, i56, i57, i57, bArr);
                                                    } else {
                                                        c7049l = null;
                                                    }
                                                    str9 = r14.f74790b;
                                                    if (str9 == null && map.containsKey(str9)) {
                                                        iIntValue = map.get(r14.f74790b).intValue();
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f74809t == 0 && Float.compare(r14.f74810u, 0.0f) == 0 && Float.compare(r14.f74811v, 0.0f) == 0) {
                                                        if (Float.compare(r14.w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.w, -180.0f) != 0 || Float.compare(r14.w, 180.0f) == 0) {
                                                            iIntValue = BR.horizontalMargin;
                                                        } else if (Float.compare(r14.w, -90.0f) == 0) {
                                                            iIntValue = BR.likeEnabled;
                                                        }
                                                    }
                                                    aVar.f86966u = r14.f74803n;
                                                    aVar.f86967v = r14.f74804o;
                                                    aVar.f86926A = f10;
                                                    aVar.f86970z = iIntValue;
                                                    aVar.f86927B = r14.f74812x;
                                                    aVar.f86928C = r14.f74813y;
                                                    aVar.f86929D = c7049l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31) && !MimeTypes.TEXT_SSA.equals(str31) && !MimeTypes.TEXT_VTT.equals(str31) && !MimeTypes.APPLICATION_VOBSUB.equals(str31) && !MimeTypes.APPLICATION_PGS.equals(str31) && !MimeTypes.APPLICATION_DVBSUBS.equals(str31)) {
                                                    throw B.a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f74790b;
                                                if (str10 != null && !map.containsKey(str10)) {
                                                    aVar.f86948b = r14.f74790b;
                                                }
                                                aVar.f86947a = Integer.toString(i52);
                                                if (r14.f74788a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f86958m = A.n(str11);
                                                aVar.f86959n = A.n(str31);
                                                aVar.f86960o = i22;
                                                aVar.f86950d = r14.f74787Z;
                                                aVar.f86951e = i53;
                                                aVar.f86962q = listE;
                                                aVar.f86956j = str7;
                                                aVar.f86963r = r14.f74802m;
                                                r14.f74791b0 = aVar.a();
                                                bVar = bVar3;
                                                r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                sparseArray2.put(r14.f74794d, r14);
                                                break;
                                            case 2:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                K k10 = new K(r14.a(r14.f74792c));
                                                try {
                                                    int iT = k10.t();
                                                    if (iT != 1) {
                                                        if (iT == 65534) {
                                                            k10.N(24);
                                                            long jU = k10.u();
                                                            UUID uuid = f74692o0;
                                                            if (jU != uuid.getMostSignificantBits() || k10.u() != uuid.getLeastSignificantBits()) {
                                                            }
                                                            str31 = MimeTypes.AUDIO_UNKNOWN;
                                                            iA2 = -1;
                                                            i22 = -1;
                                                            listE = null;
                                                            str7 = null;
                                                            if (r14.f74777P != null) {
                                                                str7 = aVarA.f2541a;
                                                                str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                            }
                                                            boolean z16 = r14.f74786Y;
                                                            if (r14.f74785X) {
                                                                i23 = 2;
                                                            } else {
                                                                i23 = 0;
                                                            }
                                                            int i58 = (z16 ? 1 : 0) | i23;
                                                            aVar = new r.a();
                                                            zI = A.i(str31);
                                                            str3 = str6;
                                                            Map<String, Integer> map2 = f74693p0;
                                                            if (zI) {
                                                                aVar.f86931F = r14.f74778Q;
                                                                aVar.f86932G = r14.f74780S;
                                                                aVar.f86933H = iA2;
                                                            } else if (A.m(str31)) {
                                                                if (r14.f74808s == 0) {
                                                                    i27 = r14.f74806q;
                                                                    i24 = -1;
                                                                    if (i27 == -1) {
                                                                        i27 = r14.f74803n;
                                                                    }
                                                                    r14.f74806q = i27;
                                                                    i28 = r14.f74807r;
                                                                    if (i28 == -1) {
                                                                        i28 = r14.f74804o;
                                                                    }
                                                                    r14.f74807r = i28;
                                                                } else {
                                                                    i24 = -1;
                                                                }
                                                                i25 = r14.f74806q;
                                                                if (i25 != i24) {
                                                                    f10 = -1.0f;
                                                                } else {
                                                                    f10 = -1.0f;
                                                                }
                                                                if (r14.f74814z) {
                                                                    bArr = r14.f74767F == -1.0f ? null : null;
                                                                    int i59 = r14.f74762A;
                                                                    int i510 = r14.f74764C;
                                                                    int i511 = r14.f74763B;
                                                                    int i512 = r14.f74805p;
                                                                    c7049l = new C7049l(i59, i510, i511, i512, i512, bArr);
                                                                } else {
                                                                    c7049l = null;
                                                                }
                                                                str9 = r14.f74790b;
                                                                if (str9 == null) {
                                                                    iIntValue = -1;
                                                                } else {
                                                                    iIntValue = -1;
                                                                }
                                                                if (r14.f74809t == 0) {
                                                                    if (Float.compare(r14.w, 0.0f) == 0) {
                                                                        iIntValue = 0;
                                                                    } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                                        iIntValue = 90;
                                                                    } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                                        iIntValue = BR.horizontalMargin;
                                                                    } else {
                                                                        iIntValue = BR.horizontalMargin;
                                                                    }
                                                                }
                                                                aVar.f86966u = r14.f74803n;
                                                                aVar.f86967v = r14.f74804o;
                                                                aVar.f86926A = f10;
                                                                aVar.f86970z = iIntValue;
                                                                aVar.f86927B = r14.f74812x;
                                                                aVar.f86928C = r14.f74813y;
                                                                aVar.f86929D = c7049l;
                                                            } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                                throw B.a(null, "Unexpected MIME type.");
                                                            }
                                                            str10 = r14.f74790b;
                                                            if (str10 != null) {
                                                                aVar.f86948b = r14.f74790b;
                                                            }
                                                            aVar.f86947a = Integer.toString(i52);
                                                            if (r14.f74788a) {
                                                                str11 = MimeTypes.VIDEO_WEBM;
                                                            } else {
                                                                str11 = "video/x-matroska";
                                                            }
                                                            aVar.f86958m = A.n(str11);
                                                            aVar.f86959n = A.n(str31);
                                                            aVar.f86960o = i22;
                                                            aVar.f86950d = r14.f74787Z;
                                                            aVar.f86951e = i58;
                                                            aVar.f86962q = listE;
                                                            aVar.f86956j = str7;
                                                            aVar.f86963r = r14.f74802m;
                                                            r14.f74791b0 = aVar.a();
                                                            bVar = bVar3;
                                                            r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                            sparseArray2.put(r14.f74794d, r14);
                                                            break;
                                                        }
                                                        C1005x.g("Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                                                        str31 = MimeTypes.AUDIO_UNKNOWN;
                                                        iA2 = -1;
                                                        i22 = -1;
                                                        listE = null;
                                                        str7 = null;
                                                        if (r14.f74777P != null) {
                                                            str7 = aVarA.f2541a;
                                                            str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                        }
                                                        boolean z17 = r14.f74786Y;
                                                        if (r14.f74785X) {
                                                            i23 = 2;
                                                        } else {
                                                            i23 = 0;
                                                        }
                                                        int i513 = (z17 ? 1 : 0) | i23;
                                                        aVar = new r.a();
                                                        zI = A.i(str31);
                                                        str3 = str6;
                                                        Map<String, Integer> map3 = f74693p0;
                                                        if (zI) {
                                                            aVar.f86931F = r14.f74778Q;
                                                            aVar.f86932G = r14.f74780S;
                                                            aVar.f86933H = iA2;
                                                        } else if (A.m(str31)) {
                                                            if (r14.f74808s == 0) {
                                                                i27 = r14.f74806q;
                                                                i24 = -1;
                                                                if (i27 == -1) {
                                                                    i27 = r14.f74803n;
                                                                }
                                                                r14.f74806q = i27;
                                                                i28 = r14.f74807r;
                                                                if (i28 == -1) {
                                                                    i28 = r14.f74804o;
                                                                }
                                                                r14.f74807r = i28;
                                                            } else {
                                                                i24 = -1;
                                                            }
                                                            i25 = r14.f74806q;
                                                            if (i25 != i24) {
                                                                f10 = -1.0f;
                                                            } else {
                                                                f10 = -1.0f;
                                                            }
                                                            if (r14.f74814z) {
                                                                if (r14.f74767F == -1.0f) {
                                                                }
                                                                int i514 = r14.f74762A;
                                                                int i515 = r14.f74764C;
                                                                int i516 = r14.f74763B;
                                                                int i517 = r14.f74805p;
                                                                c7049l = new C7049l(i514, i515, i516, i517, i517, bArr);
                                                            } else {
                                                                c7049l = null;
                                                            }
                                                            str9 = r14.f74790b;
                                                            if (str9 == null) {
                                                                iIntValue = -1;
                                                            } else {
                                                                iIntValue = -1;
                                                            }
                                                            if (r14.f74809t == 0) {
                                                                if (Float.compare(r14.w, 0.0f) == 0) {
                                                                    iIntValue = 0;
                                                                } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                                    iIntValue = 90;
                                                                } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                                    iIntValue = BR.horizontalMargin;
                                                                } else {
                                                                    iIntValue = BR.horizontalMargin;
                                                                }
                                                            }
                                                            aVar.f86966u = r14.f74803n;
                                                            aVar.f86967v = r14.f74804o;
                                                            aVar.f86926A = f10;
                                                            aVar.f86970z = iIntValue;
                                                            aVar.f86927B = r14.f74812x;
                                                            aVar.f86928C = r14.f74813y;
                                                            aVar.f86929D = c7049l;
                                                        } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                            throw B.a(null, "Unexpected MIME type.");
                                                        }
                                                        str10 = r14.f74790b;
                                                        if (str10 != null) {
                                                            aVar.f86948b = r14.f74790b;
                                                        }
                                                        aVar.f86947a = Integer.toString(i52);
                                                        if (r14.f74788a) {
                                                            str11 = MimeTypes.VIDEO_WEBM;
                                                        } else {
                                                            str11 = "video/x-matroska";
                                                        }
                                                        aVar.f86958m = A.n(str11);
                                                        aVar.f86959n = A.n(str31);
                                                        aVar.f86960o = i22;
                                                        aVar.f86950d = r14.f74787Z;
                                                        aVar.f86951e = i513;
                                                        aVar.f86962q = listE;
                                                        aVar.f86956j = str7;
                                                        aVar.f86963r = r14.f74802m;
                                                        r14.f74791b0 = aVar.a();
                                                        bVar = bVar3;
                                                        r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                        sparseArray2.put(r14.f74794d, r14);
                                                        break;
                                                    }
                                                    int i60 = r14.f74779R;
                                                    int i61 = d0.f1720a;
                                                    iA2 = d0.A(i60, ByteOrder.LITTLE_ENDIAN);
                                                    if (iA2 == 0) {
                                                        C1005x.g("Unsupported PCM bit depth: " + r14.f74779R + ". Setting mimeType to audio/x-unknown");
                                                        str31 = MimeTypes.AUDIO_UNKNOWN;
                                                        iA2 = -1;
                                                    } else {
                                                        str31 = MimeTypes.AUDIO_RAW;
                                                    }
                                                    i22 = -1;
                                                    listE = null;
                                                    str7 = null;
                                                    if (r14.f74777P != null) {
                                                        str7 = aVarA.f2541a;
                                                        str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                    }
                                                    boolean z18 = r14.f74786Y;
                                                    if (r14.f74785X) {
                                                        i23 = 2;
                                                    } else {
                                                        i23 = 0;
                                                    }
                                                    int i518 = (z18 ? 1 : 0) | i23;
                                                    aVar = new r.a();
                                                    zI = A.i(str31);
                                                    str3 = str6;
                                                    Map<String, Integer> map4 = f74693p0;
                                                    if (zI) {
                                                        aVar.f86931F = r14.f74778Q;
                                                        aVar.f86932G = r14.f74780S;
                                                        aVar.f86933H = iA2;
                                                    } else if (A.m(str31)) {
                                                        if (r14.f74808s == 0) {
                                                            i27 = r14.f74806q;
                                                            i24 = -1;
                                                            if (i27 == -1) {
                                                                i27 = r14.f74803n;
                                                            }
                                                            r14.f74806q = i27;
                                                            i28 = r14.f74807r;
                                                            if (i28 == -1) {
                                                                i28 = r14.f74804o;
                                                            }
                                                            r14.f74807r = i28;
                                                        } else {
                                                            i24 = -1;
                                                        }
                                                        i25 = r14.f74806q;
                                                        if (i25 != i24) {
                                                            f10 = -1.0f;
                                                        } else {
                                                            f10 = -1.0f;
                                                        }
                                                        if (r14.f74814z) {
                                                            if (r14.f74767F == -1.0f) {
                                                            }
                                                            int i519 = r14.f74762A;
                                                            int i5110 = r14.f74764C;
                                                            int i5111 = r14.f74763B;
                                                            int i5112 = r14.f74805p;
                                                            c7049l = new C7049l(i519, i5110, i5111, i5112, i5112, bArr);
                                                        } else {
                                                            c7049l = null;
                                                        }
                                                        str9 = r14.f74790b;
                                                        if (str9 == null) {
                                                            iIntValue = -1;
                                                        } else {
                                                            iIntValue = -1;
                                                        }
                                                        if (r14.f74809t == 0) {
                                                            if (Float.compare(r14.w, 0.0f) == 0) {
                                                                iIntValue = 0;
                                                            } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                                iIntValue = 90;
                                                            } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                                iIntValue = BR.horizontalMargin;
                                                            } else {
                                                                iIntValue = BR.horizontalMargin;
                                                            }
                                                        }
                                                        aVar.f86966u = r14.f74803n;
                                                        aVar.f86967v = r14.f74804o;
                                                        aVar.f86926A = f10;
                                                        aVar.f86970z = iIntValue;
                                                        aVar.f86927B = r14.f74812x;
                                                        aVar.f86928C = r14.f74813y;
                                                        aVar.f86929D = c7049l;
                                                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                        throw B.a(null, "Unexpected MIME type.");
                                                    }
                                                    str10 = r14.f74790b;
                                                    if (str10 != null) {
                                                        aVar.f86948b = r14.f74790b;
                                                    }
                                                    aVar.f86947a = Integer.toString(i52);
                                                    if (r14.f74788a) {
                                                        str11 = MimeTypes.VIDEO_WEBM;
                                                    } else {
                                                        str11 = "video/x-matroska";
                                                    }
                                                    aVar.f86958m = A.n(str11);
                                                    aVar.f86959n = A.n(str31);
                                                    aVar.f86960o = i22;
                                                    aVar.f86950d = r14.f74787Z;
                                                    aVar.f86951e = i518;
                                                    aVar.f86962q = listE;
                                                    aVar.f86956j = str7;
                                                    aVar.f86963r = r14.f74802m;
                                                    r14.f74791b0 = aVar.a();
                                                    bVar = bVar3;
                                                    r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                    sparseArray2.put(r14.f74794d, r14);
                                                } catch (ArrayIndexOutOfBoundsException unused) {
                                                    throw B.a(null, "Error parsing MS/ACM codec private");
                                                }
                                                break;
                                            case 3:
                                                r14.f74783V = new N();
                                                str31 = MimeTypes.AUDIO_TRUEHD;
                                                iA2 = -1;
                                                i22 = -1;
                                                listE = null;
                                                str7 = null;
                                                if (r14.f74777P != null) {
                                                    str7 = aVarA.f2541a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z19 = r14.f74786Y;
                                                if (r14.f74785X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i5113 = (z19 ? 1 : 0) | i23;
                                                aVar = new r.a();
                                                zI = A.i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map5 = f74693p0;
                                                if (zI) {
                                                    aVar.f86931F = r14.f74778Q;
                                                    aVar.f86932G = r14.f74780S;
                                                    aVar.f86933H = iA2;
                                                } else if (A.m(str31)) {
                                                    if (r14.f74808s == 0) {
                                                        i27 = r14.f74806q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f74803n;
                                                        }
                                                        r14.f74806q = i27;
                                                        i28 = r14.f74807r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f74804o;
                                                        }
                                                        r14.f74807r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f74806q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f74814z) {
                                                        if (r14.f74767F == -1.0f) {
                                                        }
                                                        int i5114 = r14.f74762A;
                                                        int i5115 = r14.f74764C;
                                                        int i5116 = r14.f74763B;
                                                        int i5117 = r14.f74805p;
                                                        c7049l = new C7049l(i5114, i5115, i5116, i5117, i5117, bArr);
                                                    } else {
                                                        c7049l = null;
                                                    }
                                                    str9 = r14.f74790b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f74809t == 0) {
                                                        if (Float.compare(r14.w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                            iIntValue = BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f86966u = r14.f74803n;
                                                    aVar.f86967v = r14.f74804o;
                                                    aVar.f86926A = f10;
                                                    aVar.f86970z = iIntValue;
                                                    aVar.f86927B = r14.f74812x;
                                                    aVar.f86928C = r14.f74813y;
                                                    aVar.f86929D = c7049l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw B.a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f74790b;
                                                if (str10 != null) {
                                                    aVar.f86948b = r14.f74790b;
                                                }
                                                aVar.f86947a = Integer.toString(i52);
                                                if (r14.f74788a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f86958m = A.n(str11);
                                                aVar.f86959n = A.n(str31);
                                                aVar.f86960o = i22;
                                                aVar.f86950d = r14.f74787Z;
                                                aVar.f86951e = i5113;
                                                aVar.f86962q = listE;
                                                aVar.f86956j = str7;
                                                aVar.f86963r = r14.f74802m;
                                                r14.f74791b0 = aVar.a();
                                                bVar = bVar3;
                                                r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                sparseArray2.put(r14.f74794d, r14);
                                                break;
                                            case 4:
                                                byte[] bArrA = r14.a(str30);
                                                try {
                                                    try {
                                                        if (bArrA[0] != 2) {
                                                            throw B.a(null, "Error parsing vorbis codec private");
                                                        }
                                                        int i62 = 0;
                                                        int i63 = 1;
                                                        while (true) {
                                                            int i64 = bArrA[i63] & 255;
                                                            if (i64 != 255) {
                                                                int i65 = i63 + 1;
                                                                int i66 = i62 + i64;
                                                                int i67 = 0;
                                                                while (true) {
                                                                    int i68 = bArrA[i65] & 255;
                                                                    if (i68 != 255) {
                                                                        int i69 = i65 + 1;
                                                                        int i70 = i67 + i68;
                                                                        if (bArrA[i69] != 1) {
                                                                            throw B.a(null, "Error parsing vorbis codec private");
                                                                        }
                                                                        byte[] bArr7 = new byte[i66];
                                                                        System.arraycopy(bArrA, i69, bArr7, 0, i66);
                                                                        int i71 = i69 + i66;
                                                                        if (bArrA[i71] != 3) {
                                                                            throw B.a(null, "Error parsing vorbis codec private");
                                                                        }
                                                                        int i72 = i71 + i70;
                                                                        if (bArrA[i72] != 5) {
                                                                            throw B.a(null, "Error parsing vorbis codec private");
                                                                        }
                                                                        byte[] bArr8 = new byte[bArrA.length - i72];
                                                                        System.arraycopy(bArrA, i72, bArr8, 0, bArrA.length - i72);
                                                                        ArrayList arrayList2 = new ArrayList(2);
                                                                        arrayList2.add(bArr7);
                                                                        arrayList2.add(bArr8);
                                                                        str31 = MimeTypes.AUDIO_VORBIS;
                                                                        listE = arrayList2;
                                                                        i22 = 8192;
                                                                        iA2 = -1;
                                                                        str7 = null;
                                                                        if (r14.f74777P != null) {
                                                                            str7 = aVarA.f2541a;
                                                                            str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                                        }
                                                                        boolean z110 = r14.f74786Y;
                                                                        if (r14.f74785X) {
                                                                            i23 = 2;
                                                                        } else {
                                                                            i23 = 0;
                                                                        }
                                                                        int i5118 = (z110 ? 1 : 0) | i23;
                                                                        aVar = new r.a();
                                                                        zI = A.i(str31);
                                                                        str3 = str6;
                                                                        Map<String, Integer> map6 = f74693p0;
                                                                        if (zI) {
                                                                            aVar.f86931F = r14.f74778Q;
                                                                            aVar.f86932G = r14.f74780S;
                                                                            aVar.f86933H = iA2;
                                                                        } else if (A.m(str31)) {
                                                                            if (r14.f74808s == 0) {
                                                                                i27 = r14.f74806q;
                                                                                i24 = -1;
                                                                                if (i27 == -1) {
                                                                                    i27 = r14.f74803n;
                                                                                }
                                                                                r14.f74806q = i27;
                                                                                i28 = r14.f74807r;
                                                                                if (i28 == -1) {
                                                                                    i28 = r14.f74804o;
                                                                                }
                                                                                r14.f74807r = i28;
                                                                            } else {
                                                                                i24 = -1;
                                                                            }
                                                                            i25 = r14.f74806q;
                                                                            if (i25 != i24) {
                                                                                f10 = -1.0f;
                                                                            } else {
                                                                                f10 = -1.0f;
                                                                            }
                                                                            if (r14.f74814z) {
                                                                                if (r14.f74767F == -1.0f) {
                                                                                }
                                                                                int i5119 = r14.f74762A;
                                                                                int i51110 = r14.f74764C;
                                                                                int i51111 = r14.f74763B;
                                                                                int i51112 = r14.f74805p;
                                                                                c7049l = new C7049l(i5119, i51110, i51111, i51112, i51112, bArr);
                                                                            } else {
                                                                                c7049l = null;
                                                                            }
                                                                            str9 = r14.f74790b;
                                                                            if (str9 == null) {
                                                                                iIntValue = -1;
                                                                            } else {
                                                                                iIntValue = -1;
                                                                            }
                                                                            if (r14.f74809t == 0) {
                                                                                if (Float.compare(r14.w, 0.0f) == 0) {
                                                                                    iIntValue = 0;
                                                                                } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                                                    iIntValue = 90;
                                                                                } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                                                    iIntValue = BR.horizontalMargin;
                                                                                } else {
                                                                                    iIntValue = BR.horizontalMargin;
                                                                                }
                                                                            }
                                                                            aVar.f86966u = r14.f74803n;
                                                                            aVar.f86967v = r14.f74804o;
                                                                            aVar.f86926A = f10;
                                                                            aVar.f86970z = iIntValue;
                                                                            aVar.f86927B = r14.f74812x;
                                                                            aVar.f86928C = r14.f74813y;
                                                                            aVar.f86929D = c7049l;
                                                                        } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                                            throw B.a(null, "Unexpected MIME type.");
                                                                        }
                                                                        str10 = r14.f74790b;
                                                                        if (str10 != null) {
                                                                            aVar.f86948b = r14.f74790b;
                                                                        }
                                                                        aVar.f86947a = Integer.toString(i52);
                                                                        if (r14.f74788a) {
                                                                            str11 = MimeTypes.VIDEO_WEBM;
                                                                        } else {
                                                                            str11 = "video/x-matroska";
                                                                        }
                                                                        aVar.f86958m = A.n(str11);
                                                                        aVar.f86959n = A.n(str31);
                                                                        aVar.f86960o = i22;
                                                                        aVar.f86950d = r14.f74787Z;
                                                                        aVar.f86951e = i5118;
                                                                        aVar.f86962q = listE;
                                                                        aVar.f86956j = str7;
                                                                        aVar.f86963r = r14.f74802m;
                                                                        r14.f74791b0 = aVar.a();
                                                                        bVar = bVar3;
                                                                        r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                                        sparseArray2.put(r14.f74794d, r14);
                                                                    } else {
                                                                        i67 += 255;
                                                                        i65++;
                                                                    }
                                                                }
                                                            } else {
                                                                i62 += 255;
                                                                i63++;
                                                            }
                                                        }
                                                    } catch (ArrayIndexOutOfBoundsException unused2) {
                                                        throw B.a(r14, "Error parsing vorbis codec private");
                                                    }
                                                } catch (ArrayIndexOutOfBoundsException unused3) {
                                                    r14 = 0;
                                                }
                                                break;
                                            case 5:
                                                c10 = 15;
                                                str31 = MimeTypes.AUDIO_MPEG_L2;
                                                iA2 = -1;
                                                i22 = 4096;
                                                listE = null;
                                                str7 = null;
                                                if (r14.f74777P != null) {
                                                    str7 = aVarA.f2541a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z111 = r14.f74786Y;
                                                if (r14.f74785X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i51113 = (z111 ? 1 : 0) | i23;
                                                aVar = new r.a();
                                                zI = A.i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map7 = f74693p0;
                                                if (zI) {
                                                    aVar.f86931F = r14.f74778Q;
                                                    aVar.f86932G = r14.f74780S;
                                                    aVar.f86933H = iA2;
                                                } else if (A.m(str31)) {
                                                    if (r14.f74808s == 0) {
                                                        i27 = r14.f74806q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f74803n;
                                                        }
                                                        r14.f74806q = i27;
                                                        i28 = r14.f74807r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f74804o;
                                                        }
                                                        r14.f74807r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f74806q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f74814z) {
                                                        if (r14.f74767F == -1.0f) {
                                                        }
                                                        int i51114 = r14.f74762A;
                                                        int i51115 = r14.f74764C;
                                                        int i51116 = r14.f74763B;
                                                        int i51117 = r14.f74805p;
                                                        c7049l = new C7049l(i51114, i51115, i51116, i51117, i51117, bArr);
                                                    } else {
                                                        c7049l = null;
                                                    }
                                                    str9 = r14.f74790b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f74809t == 0) {
                                                        if (Float.compare(r14.w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                            iIntValue = BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f86966u = r14.f74803n;
                                                    aVar.f86967v = r14.f74804o;
                                                    aVar.f86926A = f10;
                                                    aVar.f86970z = iIntValue;
                                                    aVar.f86927B = r14.f74812x;
                                                    aVar.f86928C = r14.f74813y;
                                                    aVar.f86929D = c7049l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw B.a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f74790b;
                                                if (str10 != null) {
                                                    aVar.f86948b = r14.f74790b;
                                                }
                                                aVar.f86947a = Integer.toString(i52);
                                                if (r14.f74788a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f86958m = A.n(str11);
                                                aVar.f86959n = A.n(str31);
                                                aVar.f86960o = i22;
                                                aVar.f86950d = r14.f74787Z;
                                                aVar.f86951e = i51113;
                                                aVar.f86962q = listE;
                                                aVar.f86956j = str7;
                                                aVar.f86963r = r14.f74802m;
                                                r14.f74791b0 = aVar.a();
                                                bVar = bVar3;
                                                r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                sparseArray2.put(r14.f74794d, r14);
                                                break;
                                            case 6:
                                                c10 = 15;
                                                str31 = MimeTypes.AUDIO_MPEG;
                                                iA2 = -1;
                                                i22 = 4096;
                                                listE = null;
                                                str7 = null;
                                                if (r14.f74777P != null) {
                                                    str7 = aVarA.f2541a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z112 = r14.f74786Y;
                                                if (r14.f74785X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i51118 = (z112 ? 1 : 0) | i23;
                                                aVar = new r.a();
                                                zI = A.i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map8 = f74693p0;
                                                if (zI) {
                                                    aVar.f86931F = r14.f74778Q;
                                                    aVar.f86932G = r14.f74780S;
                                                    aVar.f86933H = iA2;
                                                } else if (A.m(str31)) {
                                                    if (r14.f74808s == 0) {
                                                        i27 = r14.f74806q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f74803n;
                                                        }
                                                        r14.f74806q = i27;
                                                        i28 = r14.f74807r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f74804o;
                                                        }
                                                        r14.f74807r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f74806q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f74814z) {
                                                        if (r14.f74767F == -1.0f) {
                                                        }
                                                        int i51119 = r14.f74762A;
                                                        int i511110 = r14.f74764C;
                                                        int i511111 = r14.f74763B;
                                                        int i511112 = r14.f74805p;
                                                        c7049l = new C7049l(i51119, i511110, i511111, i511112, i511112, bArr);
                                                    } else {
                                                        c7049l = null;
                                                    }
                                                    str9 = r14.f74790b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f74809t == 0) {
                                                        if (Float.compare(r14.w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                            iIntValue = BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f86966u = r14.f74803n;
                                                    aVar.f86967v = r14.f74804o;
                                                    aVar.f86926A = f10;
                                                    aVar.f86970z = iIntValue;
                                                    aVar.f86927B = r14.f74812x;
                                                    aVar.f86928C = r14.f74813y;
                                                    aVar.f86929D = c7049l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw B.a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f74790b;
                                                if (str10 != null) {
                                                    aVar.f86948b = r14.f74790b;
                                                }
                                                aVar.f86947a = Integer.toString(i52);
                                                if (r14.f74788a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f86958m = A.n(str11);
                                                aVar.f86959n = A.n(str31);
                                                aVar.f86960o = i22;
                                                aVar.f86950d = r14.f74787Z;
                                                aVar.f86951e = i51118;
                                                aVar.f86962q = listE;
                                                aVar.f86956j = str7;
                                                aVar.f86963r = r14.f74802m;
                                                r14.f74791b0 = aVar.a();
                                                bVar = bVar3;
                                                r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                sparseArray2.put(r14.f74794d, r14);
                                                break;
                                            case 7:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                K k11 = new K(r14.a(r14.f74792c));
                                                try {
                                                    k11.O(16);
                                                    long jR = k11.r();
                                                    if (jR == 1482049860) {
                                                        runtimeException = null;
                                                        try {
                                                            pair = new Pair(MimeTypes.VIDEO_DIVX, null);
                                                            str7 = null;
                                                            c11 = 15;
                                                        } catch (ArrayIndexOutOfBoundsException unused4) {
                                                        }
                                                    } else if (jR == 859189832) {
                                                        pair = new Pair(MimeTypes.VIDEO_H263, null);
                                                        str7 = null;
                                                        c11 = 15;
                                                    } else {
                                                        if (jR == 826496599) {
                                                            int i73 = k11.f1639b + 20;
                                                            byte[] bArr9 = k11.f1638a;
                                                            while (true) {
                                                                if (i73 < bArr9.length - 4) {
                                                                    if (bArr9[i73] == 0 && bArr9[i73 + 1] == 0 && bArr9[i73 + 2] == 1) {
                                                                        c11 = 15;
                                                                        if (bArr9[i73 + 3] == 15) {
                                                                            pair = new Pair(MimeTypes.VIDEO_VC1, Collections.singletonList(Arrays.copyOfRange(bArr9, i73, bArr9.length)));
                                                                            str7 = null;
                                                                        }
                                                                    }
                                                                    i73++;
                                                                } else {
                                                                    try {
                                                                        throw B.a(null, "Failed to find FourCC VC1 initialization data");
                                                                    } catch (ArrayIndexOutOfBoundsException unused5) {
                                                                        runtimeException = null;
                                                                    }
                                                                }
                                                                throw B.a(runtimeException, "Error parsing FourCC private data");
                                                            }
                                                        }
                                                        c11 = 15;
                                                        C1005x.g("Unknown FourCC. Setting mimeType to video/x-unknown");
                                                        str7 = null;
                                                        pair = new Pair(MimeTypes.VIDEO_UNKNOWN, null);
                                                    }
                                                    str31 = (String) pair.first;
                                                    listE = (List) pair.second;
                                                    iA2 = -1;
                                                    i22 = -1;
                                                    if (r14.f74777P != null) {
                                                        str7 = aVarA.f2541a;
                                                        str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                    }
                                                    boolean z113 = r14.f74786Y;
                                                    if (r14.f74785X) {
                                                        i23 = 2;
                                                    } else {
                                                        i23 = 0;
                                                    }
                                                    int i511113 = (z113 ? 1 : 0) | i23;
                                                    aVar = new r.a();
                                                    zI = A.i(str31);
                                                    str3 = str6;
                                                    Map<String, Integer> map9 = f74693p0;
                                                    if (zI) {
                                                        aVar.f86931F = r14.f74778Q;
                                                        aVar.f86932G = r14.f74780S;
                                                        aVar.f86933H = iA2;
                                                    } else if (A.m(str31)) {
                                                        if (r14.f74808s == 0) {
                                                            i27 = r14.f74806q;
                                                            i24 = -1;
                                                            if (i27 == -1) {
                                                                i27 = r14.f74803n;
                                                            }
                                                            r14.f74806q = i27;
                                                            i28 = r14.f74807r;
                                                            if (i28 == -1) {
                                                                i28 = r14.f74804o;
                                                            }
                                                            r14.f74807r = i28;
                                                        } else {
                                                            i24 = -1;
                                                        }
                                                        i25 = r14.f74806q;
                                                        if (i25 != i24) {
                                                            f10 = -1.0f;
                                                        } else {
                                                            f10 = -1.0f;
                                                        }
                                                        if (r14.f74814z) {
                                                            if (r14.f74767F == -1.0f) {
                                                            }
                                                            int i511114 = r14.f74762A;
                                                            int i511115 = r14.f74764C;
                                                            int i511116 = r14.f74763B;
                                                            int i511117 = r14.f74805p;
                                                            c7049l = new C7049l(i511114, i511115, i511116, i511117, i511117, bArr);
                                                        } else {
                                                            c7049l = null;
                                                        }
                                                        str9 = r14.f74790b;
                                                        if (str9 == null) {
                                                            iIntValue = -1;
                                                        } else {
                                                            iIntValue = -1;
                                                        }
                                                        if (r14.f74809t == 0) {
                                                            if (Float.compare(r14.w, 0.0f) == 0) {
                                                                iIntValue = 0;
                                                            } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                                iIntValue = 90;
                                                            } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                                iIntValue = BR.horizontalMargin;
                                                            } else {
                                                                iIntValue = BR.horizontalMargin;
                                                            }
                                                        }
                                                        aVar.f86966u = r14.f74803n;
                                                        aVar.f86967v = r14.f74804o;
                                                        aVar.f86926A = f10;
                                                        aVar.f86970z = iIntValue;
                                                        aVar.f86927B = r14.f74812x;
                                                        aVar.f86928C = r14.f74813y;
                                                        aVar.f86929D = c7049l;
                                                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                        throw B.a(null, "Unexpected MIME type.");
                                                    }
                                                    str10 = r14.f74790b;
                                                    if (str10 != null) {
                                                        aVar.f86948b = r14.f74790b;
                                                    }
                                                    aVar.f86947a = Integer.toString(i52);
                                                    if (r14.f74788a) {
                                                        str11 = MimeTypes.VIDEO_WEBM;
                                                    } else {
                                                        str11 = "video/x-matroska";
                                                    }
                                                    aVar.f86958m = A.n(str11);
                                                    aVar.f86959n = A.n(str31);
                                                    aVar.f86960o = i22;
                                                    aVar.f86950d = r14.f74787Z;
                                                    aVar.f86951e = i511113;
                                                    aVar.f86962q = listE;
                                                    aVar.f86956j = str7;
                                                    aVar.f86963r = r14.f74802m;
                                                    r14.f74791b0 = aVar.a();
                                                    bVar = bVar3;
                                                    r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                    sparseArray2.put(r14.f74794d, r14);
                                                } catch (ArrayIndexOutOfBoundsException unused6) {
                                                    runtimeException = null;
                                                }
                                                break;
                                            case 8:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                byte[] bArr10 = new byte[4];
                                                System.arraycopy(r14.a(str30), 0, bArr10, 0, 4);
                                                listE = Uf.E.E(bArr10);
                                                str31 = MimeTypes.APPLICATION_DVBSUBS;
                                                iA2 = -1;
                                                i22 = -1;
                                                str7 = null;
                                                if (r14.f74777P != null) {
                                                    str7 = aVarA.f2541a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z114 = r14.f74786Y;
                                                if (r14.f74785X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i511118 = (z114 ? 1 : 0) | i23;
                                                aVar = new r.a();
                                                zI = A.i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map10 = f74693p0;
                                                if (zI) {
                                                    aVar.f86931F = r14.f74778Q;
                                                    aVar.f86932G = r14.f74780S;
                                                    aVar.f86933H = iA2;
                                                } else if (A.m(str31)) {
                                                    if (r14.f74808s == 0) {
                                                        i27 = r14.f74806q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f74803n;
                                                        }
                                                        r14.f74806q = i27;
                                                        i28 = r14.f74807r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f74804o;
                                                        }
                                                        r14.f74807r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f74806q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f74814z) {
                                                        if (r14.f74767F == -1.0f) {
                                                        }
                                                        int i511119 = r14.f74762A;
                                                        int i5111110 = r14.f74764C;
                                                        int i5111111 = r14.f74763B;
                                                        int i5111112 = r14.f74805p;
                                                        c7049l = new C7049l(i511119, i5111110, i5111111, i5111112, i5111112, bArr);
                                                    } else {
                                                        c7049l = null;
                                                    }
                                                    str9 = r14.f74790b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f74809t == 0) {
                                                        if (Float.compare(r14.w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                            iIntValue = BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f86966u = r14.f74803n;
                                                    aVar.f86967v = r14.f74804o;
                                                    aVar.f86926A = f10;
                                                    aVar.f86970z = iIntValue;
                                                    aVar.f86927B = r14.f74812x;
                                                    aVar.f86928C = r14.f74813y;
                                                    aVar.f86929D = c7049l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw B.a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f74790b;
                                                if (str10 != null) {
                                                    aVar.f86948b = r14.f74790b;
                                                }
                                                aVar.f86947a = Integer.toString(i52);
                                                if (r14.f74788a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f86958m = A.n(str11);
                                                aVar.f86959n = A.n(str31);
                                                aVar.f86960o = i22;
                                                aVar.f86950d = r14.f74787Z;
                                                aVar.f86951e = i511118;
                                                aVar.f86962q = listE;
                                                aVar.f86956j = str7;
                                                aVar.f86963r = r14.f74802m;
                                                r14.f74791b0 = aVar.a();
                                                bVar = bVar3;
                                                r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                sparseArray2.put(r14.f74794d, r14);
                                                break;
                                            case 10:
                                                C2796d c2796dA = C2796d.a(new K(r14.a(r14.f74792c)));
                                                r14.f74793c0 = c2796dA.f28042b;
                                                list = c2796dA.f28041a;
                                                str31 = MimeTypes.VIDEO_H264;
                                                str8 = c2796dA.l;
                                                str7 = str8;
                                                listE = list;
                                                iA2 = -1;
                                                i22 = -1;
                                                if (r14.f74777P != null) {
                                                    str7 = aVarA.f2541a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z115 = r14.f74786Y;
                                                if (r14.f74785X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i5111113 = (z115 ? 1 : 0) | i23;
                                                aVar = new r.a();
                                                zI = A.i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map11 = f74693p0;
                                                if (zI) {
                                                    aVar.f86931F = r14.f74778Q;
                                                    aVar.f86932G = r14.f74780S;
                                                    aVar.f86933H = iA2;
                                                } else if (A.m(str31)) {
                                                    if (r14.f74808s == 0) {
                                                        i27 = r14.f74806q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f74803n;
                                                        }
                                                        r14.f74806q = i27;
                                                        i28 = r14.f74807r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f74804o;
                                                        }
                                                        r14.f74807r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f74806q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f74814z) {
                                                        if (r14.f74767F == -1.0f) {
                                                        }
                                                        int i5111114 = r14.f74762A;
                                                        int i5111115 = r14.f74764C;
                                                        int i5111116 = r14.f74763B;
                                                        int i5111117 = r14.f74805p;
                                                        c7049l = new C7049l(i5111114, i5111115, i5111116, i5111117, i5111117, bArr);
                                                    } else {
                                                        c7049l = null;
                                                    }
                                                    str9 = r14.f74790b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f74809t == 0) {
                                                        if (Float.compare(r14.w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                            iIntValue = BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f86966u = r14.f74803n;
                                                    aVar.f86967v = r14.f74804o;
                                                    aVar.f86926A = f10;
                                                    aVar.f86970z = iIntValue;
                                                    aVar.f86927B = r14.f74812x;
                                                    aVar.f86928C = r14.f74813y;
                                                    aVar.f86929D = c7049l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw B.a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f74790b;
                                                if (str10 != null) {
                                                    aVar.f86948b = r14.f74790b;
                                                }
                                                aVar.f86947a = Integer.toString(i52);
                                                if (r14.f74788a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f86958m = A.n(str11);
                                                aVar.f86959n = A.n(str31);
                                                aVar.f86960o = i22;
                                                aVar.f86950d = r14.f74787Z;
                                                aVar.f86951e = i5111113;
                                                aVar.f86962q = listE;
                                                aVar.f86956j = str7;
                                                aVar.f86963r = r14.f74802m;
                                                r14.f74791b0 = aVar.a();
                                                bVar = bVar3;
                                                r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                sparseArray2.put(r14.f74794d, r14);
                                                break;
                                            case 11:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                listE = Uf.E.E(r14.a(str30));
                                                str31 = MimeTypes.APPLICATION_VOBSUB;
                                                iA2 = -1;
                                                i22 = -1;
                                                str7 = null;
                                                if (r14.f74777P != null) {
                                                    str7 = aVarA.f2541a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z116 = r14.f74786Y;
                                                if (r14.f74785X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i5111118 = (z116 ? 1 : 0) | i23;
                                                aVar = new r.a();
                                                zI = A.i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map12 = f74693p0;
                                                if (zI) {
                                                    aVar.f86931F = r14.f74778Q;
                                                    aVar.f86932G = r14.f74780S;
                                                    aVar.f86933H = iA2;
                                                } else if (A.m(str31)) {
                                                    if (r14.f74808s == 0) {
                                                        i27 = r14.f74806q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f74803n;
                                                        }
                                                        r14.f74806q = i27;
                                                        i28 = r14.f74807r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f74804o;
                                                        }
                                                        r14.f74807r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f74806q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f74814z) {
                                                        if (r14.f74767F == -1.0f) {
                                                        }
                                                        int i5111119 = r14.f74762A;
                                                        int i51111110 = r14.f74764C;
                                                        int i51111111 = r14.f74763B;
                                                        int i51111112 = r14.f74805p;
                                                        c7049l = new C7049l(i5111119, i51111110, i51111111, i51111112, i51111112, bArr);
                                                    } else {
                                                        c7049l = null;
                                                    }
                                                    str9 = r14.f74790b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f74809t == 0) {
                                                        if (Float.compare(r14.w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                            iIntValue = BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f86966u = r14.f74803n;
                                                    aVar.f86967v = r14.f74804o;
                                                    aVar.f86926A = f10;
                                                    aVar.f86970z = iIntValue;
                                                    aVar.f86927B = r14.f74812x;
                                                    aVar.f86928C = r14.f74813y;
                                                    aVar.f86929D = c7049l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw B.a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f74790b;
                                                if (str10 != null) {
                                                    aVar.f86948b = r14.f74790b;
                                                }
                                                aVar.f86947a = Integer.toString(i52);
                                                if (r14.f74788a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f86958m = A.n(str11);
                                                aVar.f86959n = A.n(str31);
                                                aVar.f86960o = i22;
                                                aVar.f86950d = r14.f74787Z;
                                                aVar.f86951e = i5111118;
                                                aVar.f86962q = listE;
                                                aVar.f86956j = str7;
                                                aVar.f86963r = r14.f74802m;
                                                r14.f74791b0 = aVar.a();
                                                bVar = bVar3;
                                                r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                sparseArray2.put(r14.f74794d, r14);
                                                break;
                                            case 12:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                str31 = MimeTypes.AUDIO_DTS_HD;
                                                iA2 = -1;
                                                i22 = -1;
                                                listE = null;
                                                str7 = null;
                                                if (r14.f74777P != null) {
                                                    str7 = aVarA.f2541a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z117 = r14.f74786Y;
                                                if (r14.f74785X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i51111113 = (z117 ? 1 : 0) | i23;
                                                aVar = new r.a();
                                                zI = A.i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map13 = f74693p0;
                                                if (zI) {
                                                    aVar.f86931F = r14.f74778Q;
                                                    aVar.f86932G = r14.f74780S;
                                                    aVar.f86933H = iA2;
                                                } else if (A.m(str31)) {
                                                    if (r14.f74808s == 0) {
                                                        i27 = r14.f74806q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f74803n;
                                                        }
                                                        r14.f74806q = i27;
                                                        i28 = r14.f74807r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f74804o;
                                                        }
                                                        r14.f74807r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f74806q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f74814z) {
                                                        if (r14.f74767F == -1.0f) {
                                                        }
                                                        int i51111114 = r14.f74762A;
                                                        int i51111115 = r14.f74764C;
                                                        int i51111116 = r14.f74763B;
                                                        int i51111117 = r14.f74805p;
                                                        c7049l = new C7049l(i51111114, i51111115, i51111116, i51111117, i51111117, bArr);
                                                    } else {
                                                        c7049l = null;
                                                    }
                                                    str9 = r14.f74790b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f74809t == 0) {
                                                        if (Float.compare(r14.w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                            iIntValue = BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f86966u = r14.f74803n;
                                                    aVar.f86967v = r14.f74804o;
                                                    aVar.f86926A = f10;
                                                    aVar.f86970z = iIntValue;
                                                    aVar.f86927B = r14.f74812x;
                                                    aVar.f86928C = r14.f74813y;
                                                    aVar.f86929D = c7049l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw B.a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f74790b;
                                                if (str10 != null) {
                                                    aVar.f86948b = r14.f74790b;
                                                }
                                                aVar.f86947a = Integer.toString(i52);
                                                if (r14.f74788a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f86958m = A.n(str11);
                                                aVar.f86959n = A.n(str31);
                                                aVar.f86960o = i22;
                                                aVar.f86950d = r14.f74787Z;
                                                aVar.f86951e = i51111113;
                                                aVar.f86962q = listE;
                                                aVar.f86956j = str7;
                                                aVar.f86963r = r14.f74802m;
                                                r14.f74791b0 = aVar.a();
                                                bVar = bVar3;
                                                r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                sparseArray2.put(r14.f74794d, r14);
                                                break;
                                            case 13:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                List<byte[]> listSingletonList2 = Collections.singletonList(r14.a(str30));
                                                byte[] bArr11 = r14.l;
                                                C2793a.C0310a c0310aB = C2793a.b(new I(bArr11, bArr11.length), false);
                                                r14.f74780S = c0310aB.f28021a;
                                                r14.f74778Q = c0310aB.f28022b;
                                                str31 = MimeTypes.AUDIO_AAC;
                                                String str32 = c0310aB.f28023c;
                                                listE = listSingletonList2;
                                                str7 = str32;
                                                iA2 = -1;
                                                i22 = -1;
                                                if (r14.f74777P != null) {
                                                    str7 = aVarA.f2541a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z118 = r14.f74786Y;
                                                if (r14.f74785X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i51111118 = (z118 ? 1 : 0) | i23;
                                                aVar = new r.a();
                                                zI = A.i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map14 = f74693p0;
                                                if (zI) {
                                                    aVar.f86931F = r14.f74778Q;
                                                    aVar.f86932G = r14.f74780S;
                                                    aVar.f86933H = iA2;
                                                } else if (A.m(str31)) {
                                                    if (r14.f74808s == 0) {
                                                        i27 = r14.f74806q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f74803n;
                                                        }
                                                        r14.f74806q = i27;
                                                        i28 = r14.f74807r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f74804o;
                                                        }
                                                        r14.f74807r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f74806q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f74814z) {
                                                        if (r14.f74767F == -1.0f) {
                                                        }
                                                        int i51111119 = r14.f74762A;
                                                        int i511111110 = r14.f74764C;
                                                        int i511111111 = r14.f74763B;
                                                        int i511111112 = r14.f74805p;
                                                        c7049l = new C7049l(i51111119, i511111110, i511111111, i511111112, i511111112, bArr);
                                                    } else {
                                                        c7049l = null;
                                                    }
                                                    str9 = r14.f74790b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f74809t == 0) {
                                                        if (Float.compare(r14.w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                            iIntValue = BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f86966u = r14.f74803n;
                                                    aVar.f86967v = r14.f74804o;
                                                    aVar.f86926A = f10;
                                                    aVar.f86970z = iIntValue;
                                                    aVar.f86927B = r14.f74812x;
                                                    aVar.f86928C = r14.f74813y;
                                                    aVar.f86929D = c7049l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw B.a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f74790b;
                                                if (str10 != null) {
                                                    aVar.f86948b = r14.f74790b;
                                                }
                                                aVar.f86947a = Integer.toString(i52);
                                                if (r14.f74788a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f86958m = A.n(str11);
                                                aVar.f86959n = A.n(str31);
                                                aVar.f86960o = i22;
                                                aVar.f86950d = r14.f74787Z;
                                                aVar.f86951e = i51111118;
                                                aVar.f86962q = listE;
                                                aVar.f86956j = str7;
                                                aVar.f86963r = r14.f74802m;
                                                r14.f74791b0 = aVar.a();
                                                bVar = bVar3;
                                                r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                sparseArray2.put(r14.f74794d, r14);
                                                break;
                                            case 14:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                str31 = MimeTypes.AUDIO_AC3;
                                                iA2 = -1;
                                                i22 = -1;
                                                listE = null;
                                                str7 = null;
                                                if (r14.f74777P != null) {
                                                    str7 = aVarA.f2541a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z119 = r14.f74786Y;
                                                if (r14.f74785X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i511111113 = (z119 ? 1 : 0) | i23;
                                                aVar = new r.a();
                                                zI = A.i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map15 = f74693p0;
                                                if (zI) {
                                                    aVar.f86931F = r14.f74778Q;
                                                    aVar.f86932G = r14.f74780S;
                                                    aVar.f86933H = iA2;
                                                } else if (A.m(str31)) {
                                                    if (r14.f74808s == 0) {
                                                        i27 = r14.f74806q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f74803n;
                                                        }
                                                        r14.f74806q = i27;
                                                        i28 = r14.f74807r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f74804o;
                                                        }
                                                        r14.f74807r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f74806q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f74814z) {
                                                        if (r14.f74767F == -1.0f) {
                                                        }
                                                        int i511111114 = r14.f74762A;
                                                        int i511111115 = r14.f74764C;
                                                        int i511111116 = r14.f74763B;
                                                        int i511111117 = r14.f74805p;
                                                        c7049l = new C7049l(i511111114, i511111115, i511111116, i511111117, i511111117, bArr);
                                                    } else {
                                                        c7049l = null;
                                                    }
                                                    str9 = r14.f74790b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f74809t == 0) {
                                                        if (Float.compare(r14.w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                            iIntValue = BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f86966u = r14.f74803n;
                                                    aVar.f86967v = r14.f74804o;
                                                    aVar.f86926A = f10;
                                                    aVar.f86970z = iIntValue;
                                                    aVar.f86927B = r14.f74812x;
                                                    aVar.f86928C = r14.f74813y;
                                                    aVar.f86929D = c7049l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw B.a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f74790b;
                                                if (str10 != null) {
                                                    aVar.f86948b = r14.f74790b;
                                                }
                                                aVar.f86947a = Integer.toString(i52);
                                                if (r14.f74788a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f86958m = A.n(str11);
                                                aVar.f86959n = A.n(str31);
                                                aVar.f86960o = i22;
                                                aVar.f86950d = r14.f74787Z;
                                                aVar.f86951e = i511111113;
                                                aVar.f86962q = listE;
                                                aVar.f86956j = str7;
                                                aVar.f86963r = r14.f74802m;
                                                r14.f74791b0 = aVar.a();
                                                bVar = bVar3;
                                                r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                sparseArray2.put(r14.f74794d, r14);
                                                break;
                                            case 15:
                                            case 21:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                r14.f74784W = true;
                                                str31 = MimeTypes.AUDIO_DTS;
                                                iA2 = -1;
                                                i22 = -1;
                                                listE = null;
                                                str7 = null;
                                                if (r14.f74777P != null) {
                                                    str7 = aVarA.f2541a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z1110 = r14.f74786Y;
                                                if (r14.f74785X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i511111118 = (z1110 ? 1 : 0) | i23;
                                                aVar = new r.a();
                                                zI = A.i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map16 = f74693p0;
                                                if (zI) {
                                                    aVar.f86931F = r14.f74778Q;
                                                    aVar.f86932G = r14.f74780S;
                                                    aVar.f86933H = iA2;
                                                } else if (A.m(str31)) {
                                                    if (r14.f74808s == 0) {
                                                        i27 = r14.f74806q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f74803n;
                                                        }
                                                        r14.f74806q = i27;
                                                        i28 = r14.f74807r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f74804o;
                                                        }
                                                        r14.f74807r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f74806q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f74814z) {
                                                        if (r14.f74767F == -1.0f) {
                                                        }
                                                        int i511111119 = r14.f74762A;
                                                        int i5111111110 = r14.f74764C;
                                                        int i5111111111 = r14.f74763B;
                                                        int i5111111112 = r14.f74805p;
                                                        c7049l = new C7049l(i511111119, i5111111110, i5111111111, i5111111112, i5111111112, bArr);
                                                    } else {
                                                        c7049l = null;
                                                    }
                                                    str9 = r14.f74790b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f74809t == 0) {
                                                        if (Float.compare(r14.w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                            iIntValue = BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f86966u = r14.f74803n;
                                                    aVar.f86967v = r14.f74804o;
                                                    aVar.f86926A = f10;
                                                    aVar.f86970z = iIntValue;
                                                    aVar.f86927B = r14.f74812x;
                                                    aVar.f86928C = r14.f74813y;
                                                    aVar.f86929D = c7049l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw B.a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f74790b;
                                                if (str10 != null) {
                                                    aVar.f86948b = r14.f74790b;
                                                }
                                                aVar.f86947a = Integer.toString(i52);
                                                if (r14.f74788a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f86958m = A.n(str11);
                                                aVar.f86959n = A.n(str31);
                                                aVar.f86960o = i22;
                                                aVar.f86950d = r14.f74787Z;
                                                aVar.f86951e = i511111118;
                                                aVar.f86962q = listE;
                                                aVar.f86956j = str7;
                                                aVar.f86963r = r14.f74802m;
                                                r14.f74791b0 = aVar.a();
                                                bVar = bVar3;
                                                r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                sparseArray2.put(r14.f74794d, r14);
                                                break;
                                            case 16:
                                                byte[] bArr12 = r14.l;
                                                listE2 = bArr12 == null ? null : Uf.E.E(bArr12);
                                                str31 = MimeTypes.VIDEO_AV1;
                                                listE = listE2;
                                                iA2 = -1;
                                                i22 = -1;
                                                str7 = null;
                                                if (r14.f74777P != null) {
                                                    str7 = aVarA.f2541a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z1111 = r14.f74786Y;
                                                if (r14.f74785X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i5111111113 = (z1111 ? 1 : 0) | i23;
                                                aVar = new r.a();
                                                zI = A.i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map17 = f74693p0;
                                                if (zI) {
                                                    aVar.f86931F = r14.f74778Q;
                                                    aVar.f86932G = r14.f74780S;
                                                    aVar.f86933H = iA2;
                                                } else if (A.m(str31)) {
                                                    if (r14.f74808s == 0) {
                                                        i27 = r14.f74806q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f74803n;
                                                        }
                                                        r14.f74806q = i27;
                                                        i28 = r14.f74807r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f74804o;
                                                        }
                                                        r14.f74807r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f74806q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f74814z) {
                                                        if (r14.f74767F == -1.0f) {
                                                        }
                                                        int i5111111114 = r14.f74762A;
                                                        int i5111111115 = r14.f74764C;
                                                        int i5111111116 = r14.f74763B;
                                                        int i5111111117 = r14.f74805p;
                                                        c7049l = new C7049l(i5111111114, i5111111115, i5111111116, i5111111117, i5111111117, bArr);
                                                    } else {
                                                        c7049l = null;
                                                    }
                                                    str9 = r14.f74790b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f74809t == 0) {
                                                        if (Float.compare(r14.w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                            iIntValue = BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f86966u = r14.f74803n;
                                                    aVar.f86967v = r14.f74804o;
                                                    aVar.f86926A = f10;
                                                    aVar.f86970z = iIntValue;
                                                    aVar.f86927B = r14.f74812x;
                                                    aVar.f86928C = r14.f74813y;
                                                    aVar.f86929D = c7049l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw B.a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f74790b;
                                                if (str10 != null) {
                                                    aVar.f86948b = r14.f74790b;
                                                }
                                                aVar.f86947a = Integer.toString(i52);
                                                if (r14.f74788a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f86958m = A.n(str11);
                                                aVar.f86959n = A.n(str31);
                                                aVar.f86960o = i22;
                                                aVar.f86950d = r14.f74787Z;
                                                aVar.f86951e = i5111111113;
                                                aVar.f86962q = listE;
                                                aVar.f86956j = str7;
                                                aVar.f86963r = r14.f74802m;
                                                r14.f74791b0 = aVar.a();
                                                bVar = bVar3;
                                                r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                sparseArray2.put(r14.f74794d, r14);
                                                break;
                                            case 17:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                str31 = MimeTypes.VIDEO_VP8;
                                                iA2 = -1;
                                                i22 = -1;
                                                listE = null;
                                                str7 = null;
                                                if (r14.f74777P != null) {
                                                    str7 = aVarA.f2541a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z1112 = r14.f74786Y;
                                                if (r14.f74785X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i5111111118 = (z1112 ? 1 : 0) | i23;
                                                aVar = new r.a();
                                                zI = A.i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map18 = f74693p0;
                                                if (zI) {
                                                    aVar.f86931F = r14.f74778Q;
                                                    aVar.f86932G = r14.f74780S;
                                                    aVar.f86933H = iA2;
                                                } else if (A.m(str31)) {
                                                    if (r14.f74808s == 0) {
                                                        i27 = r14.f74806q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f74803n;
                                                        }
                                                        r14.f74806q = i27;
                                                        i28 = r14.f74807r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f74804o;
                                                        }
                                                        r14.f74807r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f74806q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f74814z) {
                                                        if (r14.f74767F == -1.0f) {
                                                        }
                                                        int i5111111119 = r14.f74762A;
                                                        int i51111111110 = r14.f74764C;
                                                        int i51111111111 = r14.f74763B;
                                                        int i51111111112 = r14.f74805p;
                                                        c7049l = new C7049l(i5111111119, i51111111110, i51111111111, i51111111112, i51111111112, bArr);
                                                    } else {
                                                        c7049l = null;
                                                    }
                                                    str9 = r14.f74790b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f74809t == 0) {
                                                        if (Float.compare(r14.w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                            iIntValue = BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f86966u = r14.f74803n;
                                                    aVar.f86967v = r14.f74804o;
                                                    aVar.f86926A = f10;
                                                    aVar.f86970z = iIntValue;
                                                    aVar.f86927B = r14.f74812x;
                                                    aVar.f86928C = r14.f74813y;
                                                    aVar.f86929D = c7049l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw B.a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f74790b;
                                                if (str10 != null) {
                                                    aVar.f86948b = r14.f74790b;
                                                }
                                                aVar.f86947a = Integer.toString(i52);
                                                if (r14.f74788a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f86958m = A.n(str11);
                                                aVar.f86959n = A.n(str31);
                                                aVar.f86960o = i22;
                                                aVar.f86950d = r14.f74787Z;
                                                aVar.f86951e = i5111111118;
                                                aVar.f86962q = listE;
                                                aVar.f86956j = str7;
                                                aVar.f86963r = r14.f74802m;
                                                r14.f74791b0 = aVar.a();
                                                bVar = bVar3;
                                                r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                sparseArray2.put(r14.f74794d, r14);
                                                break;
                                            case 18:
                                                byte[] bArr13 = r14.l;
                                                listE2 = bArr13 == null ? null : Uf.E.E(bArr13);
                                                str31 = MimeTypes.VIDEO_VP9;
                                                listE = listE2;
                                                iA2 = -1;
                                                i22 = -1;
                                                str7 = null;
                                                if (r14.f74777P != null) {
                                                    str7 = aVarA.f2541a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z1113 = r14.f74786Y;
                                                if (r14.f74785X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i51111111113 = (z1113 ? 1 : 0) | i23;
                                                aVar = new r.a();
                                                zI = A.i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map19 = f74693p0;
                                                if (zI) {
                                                    aVar.f86931F = r14.f74778Q;
                                                    aVar.f86932G = r14.f74780S;
                                                    aVar.f86933H = iA2;
                                                } else if (A.m(str31)) {
                                                    if (r14.f74808s == 0) {
                                                        i27 = r14.f74806q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f74803n;
                                                        }
                                                        r14.f74806q = i27;
                                                        i28 = r14.f74807r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f74804o;
                                                        }
                                                        r14.f74807r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f74806q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f74814z) {
                                                        if (r14.f74767F == -1.0f) {
                                                        }
                                                        int i51111111114 = r14.f74762A;
                                                        int i51111111115 = r14.f74764C;
                                                        int i51111111116 = r14.f74763B;
                                                        int i51111111117 = r14.f74805p;
                                                        c7049l = new C7049l(i51111111114, i51111111115, i51111111116, i51111111117, i51111111117, bArr);
                                                    } else {
                                                        c7049l = null;
                                                    }
                                                    str9 = r14.f74790b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f74809t == 0) {
                                                        if (Float.compare(r14.w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                            iIntValue = BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f86966u = r14.f74803n;
                                                    aVar.f86967v = r14.f74804o;
                                                    aVar.f86926A = f10;
                                                    aVar.f86970z = iIntValue;
                                                    aVar.f86927B = r14.f74812x;
                                                    aVar.f86928C = r14.f74813y;
                                                    aVar.f86929D = c7049l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw B.a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f74790b;
                                                if (str10 != null) {
                                                    aVar.f86948b = r14.f74790b;
                                                }
                                                aVar.f86947a = Integer.toString(i52);
                                                if (r14.f74788a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f86958m = A.n(str11);
                                                aVar.f86959n = A.n(str31);
                                                aVar.f86960o = i22;
                                                aVar.f86950d = r14.f74787Z;
                                                aVar.f86951e = i51111111113;
                                                aVar.f86962q = listE;
                                                aVar.f86956j = str7;
                                                aVar.f86963r = r14.f74802m;
                                                r14.f74791b0 = aVar.a();
                                                bVar = bVar3;
                                                r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                sparseArray2.put(r14.f74794d, r14);
                                                break;
                                            case 19:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                str31 = MimeTypes.APPLICATION_PGS;
                                                iA2 = -1;
                                                i22 = -1;
                                                listE = null;
                                                str7 = null;
                                                if (r14.f74777P != null) {
                                                    str7 = aVarA.f2541a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z1114 = r14.f74786Y;
                                                if (r14.f74785X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i51111111118 = (z1114 ? 1 : 0) | i23;
                                                aVar = new r.a();
                                                zI = A.i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map110 = f74693p0;
                                                if (zI) {
                                                    aVar.f86931F = r14.f74778Q;
                                                    aVar.f86932G = r14.f74780S;
                                                    aVar.f86933H = iA2;
                                                } else if (A.m(str31)) {
                                                    if (r14.f74808s == 0) {
                                                        i27 = r14.f74806q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f74803n;
                                                        }
                                                        r14.f74806q = i27;
                                                        i28 = r14.f74807r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f74804o;
                                                        }
                                                        r14.f74807r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f74806q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f74814z) {
                                                        if (r14.f74767F == -1.0f) {
                                                        }
                                                        int i51111111119 = r14.f74762A;
                                                        int i511111111110 = r14.f74764C;
                                                        int i511111111111 = r14.f74763B;
                                                        int i511111111112 = r14.f74805p;
                                                        c7049l = new C7049l(i51111111119, i511111111110, i511111111111, i511111111112, i511111111112, bArr);
                                                    } else {
                                                        c7049l = null;
                                                    }
                                                    str9 = r14.f74790b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f74809t == 0) {
                                                        if (Float.compare(r14.w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                            iIntValue = BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f86966u = r14.f74803n;
                                                    aVar.f86967v = r14.f74804o;
                                                    aVar.f86926A = f10;
                                                    aVar.f86970z = iIntValue;
                                                    aVar.f86927B = r14.f74812x;
                                                    aVar.f86928C = r14.f74813y;
                                                    aVar.f86929D = c7049l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw B.a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f74790b;
                                                if (str10 != null) {
                                                    aVar.f86948b = r14.f74790b;
                                                }
                                                aVar.f86947a = Integer.toString(i52);
                                                if (r14.f74788a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f86958m = A.n(str11);
                                                aVar.f86959n = A.n(str31);
                                                aVar.f86960o = i22;
                                                aVar.f86950d = r14.f74787Z;
                                                aVar.f86951e = i51111111118;
                                                aVar.f86962q = listE;
                                                aVar.f86956j = str7;
                                                aVar.f86963r = r14.f74802m;
                                                r14.f74791b0 = aVar.a();
                                                bVar = bVar3;
                                                r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                sparseArray2.put(r14.f74794d, r14);
                                                break;
                                            case 20:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                iA2 = -1;
                                                i22 = -1;
                                                listE = null;
                                                str7 = null;
                                                if (r14.f74777P != null) {
                                                    str7 = aVarA.f2541a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z1115 = r14.f74786Y;
                                                if (r14.f74785X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i511111111113 = (z1115 ? 1 : 0) | i23;
                                                aVar = new r.a();
                                                zI = A.i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map111 = f74693p0;
                                                if (zI) {
                                                    aVar.f86931F = r14.f74778Q;
                                                    aVar.f86932G = r14.f74780S;
                                                    aVar.f86933H = iA2;
                                                } else if (A.m(str31)) {
                                                    if (r14.f74808s == 0) {
                                                        i27 = r14.f74806q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f74803n;
                                                        }
                                                        r14.f74806q = i27;
                                                        i28 = r14.f74807r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f74804o;
                                                        }
                                                        r14.f74807r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f74806q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f74814z) {
                                                        if (r14.f74767F == -1.0f) {
                                                        }
                                                        int i511111111114 = r14.f74762A;
                                                        int i511111111115 = r14.f74764C;
                                                        int i511111111116 = r14.f74763B;
                                                        int i511111111117 = r14.f74805p;
                                                        c7049l = new C7049l(i511111111114, i511111111115, i511111111116, i511111111117, i511111111117, bArr);
                                                    } else {
                                                        c7049l = null;
                                                    }
                                                    str9 = r14.f74790b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f74809t == 0) {
                                                        if (Float.compare(r14.w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                            iIntValue = BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f86966u = r14.f74803n;
                                                    aVar.f86967v = r14.f74804o;
                                                    aVar.f86926A = f10;
                                                    aVar.f86970z = iIntValue;
                                                    aVar.f86927B = r14.f74812x;
                                                    aVar.f86928C = r14.f74813y;
                                                    aVar.f86929D = c7049l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw B.a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f74790b;
                                                if (str10 != null) {
                                                    aVar.f86948b = r14.f74790b;
                                                }
                                                aVar.f86947a = Integer.toString(i52);
                                                if (r14.f74788a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f86958m = A.n(str11);
                                                aVar.f86959n = A.n(str31);
                                                aVar.f86960o = i22;
                                                aVar.f86950d = r14.f74787Z;
                                                aVar.f86951e = i511111111113;
                                                aVar.f86962q = listE;
                                                aVar.f86956j = str7;
                                                aVar.f86963r = r14.f74802m;
                                                r14.f74791b0 = aVar.a();
                                                bVar = bVar3;
                                                r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                sparseArray2.put(r14.f74794d, r14);
                                                break;
                                            case 22:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                if (r14.f74779R == 32) {
                                                    str31 = MimeTypes.AUDIO_RAW;
                                                    iA2 = 4;
                                                } else {
                                                    C1005x.g("Unsupported floating point PCM bit depth: " + r14.f74779R + ". Setting mimeType to audio/x-unknown");
                                                    str31 = MimeTypes.AUDIO_UNKNOWN;
                                                    iA2 = -1;
                                                }
                                                i22 = -1;
                                                listE = null;
                                                str7 = null;
                                                if (r14.f74777P != null) {
                                                    str7 = aVarA.f2541a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z1116 = r14.f74786Y;
                                                if (r14.f74785X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i511111111118 = (z1116 ? 1 : 0) | i23;
                                                aVar = new r.a();
                                                zI = A.i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map112 = f74693p0;
                                                if (zI) {
                                                    aVar.f86931F = r14.f74778Q;
                                                    aVar.f86932G = r14.f74780S;
                                                    aVar.f86933H = iA2;
                                                } else if (A.m(str31)) {
                                                    if (r14.f74808s == 0) {
                                                        i27 = r14.f74806q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f74803n;
                                                        }
                                                        r14.f74806q = i27;
                                                        i28 = r14.f74807r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f74804o;
                                                        }
                                                        r14.f74807r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f74806q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f74814z) {
                                                        if (r14.f74767F == -1.0f) {
                                                        }
                                                        int i511111111119 = r14.f74762A;
                                                        int i5111111111110 = r14.f74764C;
                                                        int i5111111111111 = r14.f74763B;
                                                        int i5111111111112 = r14.f74805p;
                                                        c7049l = new C7049l(i511111111119, i5111111111110, i5111111111111, i5111111111112, i5111111111112, bArr);
                                                    } else {
                                                        c7049l = null;
                                                    }
                                                    str9 = r14.f74790b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f74809t == 0) {
                                                        if (Float.compare(r14.w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                            iIntValue = BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f86966u = r14.f74803n;
                                                    aVar.f86967v = r14.f74804o;
                                                    aVar.f86926A = f10;
                                                    aVar.f86970z = iIntValue;
                                                    aVar.f86927B = r14.f74812x;
                                                    aVar.f86928C = r14.f74813y;
                                                    aVar.f86929D = c7049l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw B.a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f74790b;
                                                if (str10 != null) {
                                                    aVar.f86948b = r14.f74790b;
                                                }
                                                aVar.f86947a = Integer.toString(i52);
                                                if (r14.f74788a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f86958m = A.n(str11);
                                                aVar.f86959n = A.n(str31);
                                                aVar.f86960o = i22;
                                                aVar.f86950d = r14.f74787Z;
                                                aVar.f86951e = i511111111118;
                                                aVar.f86962q = listE;
                                                aVar.f86956j = str7;
                                                aVar.f86963r = r14.f74802m;
                                                r14.f74791b0 = aVar.a();
                                                bVar = bVar3;
                                                r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                sparseArray2.put(r14.f74794d, r14);
                                                break;
                                            case 23:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                int i74 = r14.f74779R;
                                                if (i74 == i30) {
                                                    str31 = MimeTypes.AUDIO_RAW;
                                                    iA2 = 3;
                                                } else {
                                                    if (i74 == 16) {
                                                        iA2 = 268435456;
                                                    } else if (i74 == 24) {
                                                        iA2 = 1342177280;
                                                    } else if (i74 == 32) {
                                                        iA2 = 1610612736;
                                                    } else {
                                                        C1005x.g("Unsupported big endian PCM bit depth: " + r14.f74779R + ". Setting mimeType to audio/x-unknown");
                                                        str31 = MimeTypes.AUDIO_UNKNOWN;
                                                        iA2 = -1;
                                                    }
                                                    str31 = MimeTypes.AUDIO_RAW;
                                                }
                                                i22 = -1;
                                                listE = null;
                                                str7 = null;
                                                if (r14.f74777P != null) {
                                                    str7 = aVarA.f2541a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z1117 = r14.f74786Y;
                                                if (r14.f74785X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i5111111111113 = (z1117 ? 1 : 0) | i23;
                                                aVar = new r.a();
                                                zI = A.i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map113 = f74693p0;
                                                if (zI) {
                                                    aVar.f86931F = r14.f74778Q;
                                                    aVar.f86932G = r14.f74780S;
                                                    aVar.f86933H = iA2;
                                                } else if (A.m(str31)) {
                                                    if (r14.f74808s == 0) {
                                                        i27 = r14.f74806q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f74803n;
                                                        }
                                                        r14.f74806q = i27;
                                                        i28 = r14.f74807r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f74804o;
                                                        }
                                                        r14.f74807r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f74806q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f74814z) {
                                                        if (r14.f74767F == -1.0f) {
                                                        }
                                                        int i5111111111114 = r14.f74762A;
                                                        int i5111111111115 = r14.f74764C;
                                                        int i5111111111116 = r14.f74763B;
                                                        int i5111111111117 = r14.f74805p;
                                                        c7049l = new C7049l(i5111111111114, i5111111111115, i5111111111116, i5111111111117, i5111111111117, bArr);
                                                    } else {
                                                        c7049l = null;
                                                    }
                                                    str9 = r14.f74790b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f74809t == 0) {
                                                        if (Float.compare(r14.w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                            iIntValue = BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f86966u = r14.f74803n;
                                                    aVar.f86967v = r14.f74804o;
                                                    aVar.f86926A = f10;
                                                    aVar.f86970z = iIntValue;
                                                    aVar.f86927B = r14.f74812x;
                                                    aVar.f86928C = r14.f74813y;
                                                    aVar.f86929D = c7049l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw B.a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f74790b;
                                                if (str10 != null) {
                                                    aVar.f86948b = r14.f74790b;
                                                }
                                                aVar.f86947a = Integer.toString(i52);
                                                if (r14.f74788a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f86958m = A.n(str11);
                                                aVar.f86959n = A.n(str31);
                                                aVar.f86960o = i22;
                                                aVar.f86950d = r14.f74787Z;
                                                aVar.f86951e = i5111111111113;
                                                aVar.f86962q = listE;
                                                aVar.f86956j = str7;
                                                aVar.f86963r = r14.f74802m;
                                                r14.f74791b0 = aVar.a();
                                                bVar = bVar3;
                                                r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                sparseArray2.put(r14.f74794d, r14);
                                                break;
                                            case 24:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                int i75 = r14.f74779R;
                                                int i76 = d0.f1720a;
                                                iA2 = d0.A(i75, ByteOrder.LITTLE_ENDIAN);
                                                if (iA2 == 0) {
                                                    C1005x.g("Unsupported little endian PCM bit depth: " + r14.f74779R + ". Setting mimeType to audio/x-unknown");
                                                    str31 = MimeTypes.AUDIO_UNKNOWN;
                                                    iA2 = -1;
                                                } else {
                                                    str31 = MimeTypes.AUDIO_RAW;
                                                }
                                                i22 = -1;
                                                listE = null;
                                                str7 = null;
                                                if (r14.f74777P != null) {
                                                    str7 = aVarA.f2541a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z1118 = r14.f74786Y;
                                                if (r14.f74785X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i5111111111118 = (z1118 ? 1 : 0) | i23;
                                                aVar = new r.a();
                                                zI = A.i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map114 = f74693p0;
                                                if (zI) {
                                                    aVar.f86931F = r14.f74778Q;
                                                    aVar.f86932G = r14.f74780S;
                                                    aVar.f86933H = iA2;
                                                } else if (A.m(str31)) {
                                                    if (r14.f74808s == 0) {
                                                        i27 = r14.f74806q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f74803n;
                                                        }
                                                        r14.f74806q = i27;
                                                        i28 = r14.f74807r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f74804o;
                                                        }
                                                        r14.f74807r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f74806q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f74814z) {
                                                        if (r14.f74767F == -1.0f) {
                                                        }
                                                        int i5111111111119 = r14.f74762A;
                                                        int i51111111111110 = r14.f74764C;
                                                        int i51111111111111 = r14.f74763B;
                                                        int i51111111111112 = r14.f74805p;
                                                        c7049l = new C7049l(i5111111111119, i51111111111110, i51111111111111, i51111111111112, i51111111111112, bArr);
                                                    } else {
                                                        c7049l = null;
                                                    }
                                                    str9 = r14.f74790b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f74809t == 0) {
                                                        if (Float.compare(r14.w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                            iIntValue = BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f86966u = r14.f74803n;
                                                    aVar.f86967v = r14.f74804o;
                                                    aVar.f86926A = f10;
                                                    aVar.f86970z = iIntValue;
                                                    aVar.f86927B = r14.f74812x;
                                                    aVar.f86928C = r14.f74813y;
                                                    aVar.f86929D = c7049l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw B.a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f74790b;
                                                if (str10 != null) {
                                                    aVar.f86948b = r14.f74790b;
                                                }
                                                aVar.f86947a = Integer.toString(i52);
                                                if (r14.f74788a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f86958m = A.n(str11);
                                                aVar.f86959n = A.n(str31);
                                                aVar.f86960o = i22;
                                                aVar.f86950d = r14.f74787Z;
                                                aVar.f86951e = i5111111111118;
                                                aVar.f86962q = listE;
                                                aVar.f86956j = str7;
                                                aVar.f86963r = r14.f74802m;
                                                r14.f74791b0 = aVar.a();
                                                bVar = bVar3;
                                                r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                sparseArray2.put(r14.f74794d, r14);
                                                break;
                                            case 25:
                                            case 26:
                                                listE2 = Uf.E.F(f74689l0, r14.a(str30));
                                                str31 = MimeTypes.TEXT_SSA;
                                                listE = listE2;
                                                iA2 = -1;
                                                i22 = -1;
                                                str7 = null;
                                                if (r14.f74777P != null) {
                                                    str7 = aVarA.f2541a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z1119 = r14.f74786Y;
                                                if (r14.f74785X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i51111111111113 = (z1119 ? 1 : 0) | i23;
                                                aVar = new r.a();
                                                zI = A.i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map115 = f74693p0;
                                                if (zI) {
                                                    aVar.f86931F = r14.f74778Q;
                                                    aVar.f86932G = r14.f74780S;
                                                    aVar.f86933H = iA2;
                                                } else if (A.m(str31)) {
                                                    if (r14.f74808s == 0) {
                                                        i27 = r14.f74806q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f74803n;
                                                        }
                                                        r14.f74806q = i27;
                                                        i28 = r14.f74807r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f74804o;
                                                        }
                                                        r14.f74807r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f74806q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f74814z) {
                                                        if (r14.f74767F == -1.0f) {
                                                        }
                                                        int i51111111111114 = r14.f74762A;
                                                        int i51111111111115 = r14.f74764C;
                                                        int i51111111111116 = r14.f74763B;
                                                        int i51111111111117 = r14.f74805p;
                                                        c7049l = new C7049l(i51111111111114, i51111111111115, i51111111111116, i51111111111117, i51111111111117, bArr);
                                                    } else {
                                                        c7049l = null;
                                                    }
                                                    str9 = r14.f74790b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f74809t == 0) {
                                                        if (Float.compare(r14.w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                            iIntValue = BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f86966u = r14.f74803n;
                                                    aVar.f86967v = r14.f74804o;
                                                    aVar.f86926A = f10;
                                                    aVar.f86970z = iIntValue;
                                                    aVar.f86927B = r14.f74812x;
                                                    aVar.f86928C = r14.f74813y;
                                                    aVar.f86929D = c7049l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw B.a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f74790b;
                                                if (str10 != null) {
                                                    aVar.f86948b = r14.f74790b;
                                                }
                                                aVar.f86947a = Integer.toString(i52);
                                                if (r14.f74788a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f86958m = A.n(str11);
                                                aVar.f86959n = A.n(str31);
                                                aVar.f86960o = i22;
                                                aVar.f86950d = r14.f74787Z;
                                                aVar.f86951e = i51111111111113;
                                                aVar.f86962q = listE;
                                                aVar.f86956j = str7;
                                                aVar.f86963r = r14.f74802m;
                                                r14.f74791b0 = aVar.a();
                                                bVar = bVar3;
                                                r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                sparseArray2.put(r14.f74794d, r14);
                                                break;
                                            case 27:
                                                Z3.A a10 = Z3.A.a(new K(r14.a(r14.f74792c)), false, null);
                                                r14.f74793c0 = a10.f27943b;
                                                str31 = MimeTypes.VIDEO_H265;
                                                list = a10.f27942a;
                                                str8 = a10.f27954n;
                                                str7 = str8;
                                                listE = list;
                                                iA2 = -1;
                                                i22 = -1;
                                                if (r14.f74777P != null) {
                                                    str7 = aVarA.f2541a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z11110 = r14.f74786Y;
                                                if (r14.f74785X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i51111111111118 = (z11110 ? 1 : 0) | i23;
                                                aVar = new r.a();
                                                zI = A.i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map116 = f74693p0;
                                                if (zI) {
                                                    aVar.f86931F = r14.f74778Q;
                                                    aVar.f86932G = r14.f74780S;
                                                    aVar.f86933H = iA2;
                                                } else if (A.m(str31)) {
                                                    if (r14.f74808s == 0) {
                                                        i27 = r14.f74806q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f74803n;
                                                        }
                                                        r14.f74806q = i27;
                                                        i28 = r14.f74807r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f74804o;
                                                        }
                                                        r14.f74807r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f74806q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f74814z) {
                                                        if (r14.f74767F == -1.0f) {
                                                        }
                                                        int i51111111111119 = r14.f74762A;
                                                        int i511111111111110 = r14.f74764C;
                                                        int i511111111111111 = r14.f74763B;
                                                        int i511111111111112 = r14.f74805p;
                                                        c7049l = new C7049l(i51111111111119, i511111111111110, i511111111111111, i511111111111112, i511111111111112, bArr);
                                                    } else {
                                                        c7049l = null;
                                                    }
                                                    str9 = r14.f74790b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f74809t == 0) {
                                                        if (Float.compare(r14.w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                            iIntValue = BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f86966u = r14.f74803n;
                                                    aVar.f86967v = r14.f74804o;
                                                    aVar.f86926A = f10;
                                                    aVar.f86970z = iIntValue;
                                                    aVar.f86927B = r14.f74812x;
                                                    aVar.f86928C = r14.f74813y;
                                                    aVar.f86929D = c7049l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw B.a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f74790b;
                                                if (str10 != null) {
                                                    aVar.f86948b = r14.f74790b;
                                                }
                                                aVar.f86947a = Integer.toString(i52);
                                                if (r14.f74788a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f86958m = A.n(str11);
                                                aVar.f86959n = A.n(str31);
                                                aVar.f86960o = i22;
                                                aVar.f86950d = r14.f74787Z;
                                                aVar.f86951e = i51111111111118;
                                                aVar.f86962q = listE;
                                                aVar.f86956j = str7;
                                                aVar.f86963r = r14.f74802m;
                                                r14.f74791b0 = aVar.a();
                                                bVar = bVar3;
                                                r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                sparseArray2.put(r14.f74794d, r14);
                                                break;
                                            case 28:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                str31 = MimeTypes.TEXT_VTT;
                                                iA2 = -1;
                                                i22 = -1;
                                                listE = null;
                                                str7 = null;
                                                if (r14.f74777P != null) {
                                                    str7 = aVarA.f2541a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z11111 = r14.f74786Y;
                                                if (r14.f74785X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i511111111111113 = (z11111 ? 1 : 0) | i23;
                                                aVar = new r.a();
                                                zI = A.i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map117 = f74693p0;
                                                if (zI) {
                                                    aVar.f86931F = r14.f74778Q;
                                                    aVar.f86932G = r14.f74780S;
                                                    aVar.f86933H = iA2;
                                                } else if (A.m(str31)) {
                                                    if (r14.f74808s == 0) {
                                                        i27 = r14.f74806q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f74803n;
                                                        }
                                                        r14.f74806q = i27;
                                                        i28 = r14.f74807r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f74804o;
                                                        }
                                                        r14.f74807r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f74806q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f74814z) {
                                                        if (r14.f74767F == -1.0f) {
                                                        }
                                                        int i511111111111114 = r14.f74762A;
                                                        int i511111111111115 = r14.f74764C;
                                                        int i511111111111116 = r14.f74763B;
                                                        int i511111111111117 = r14.f74805p;
                                                        c7049l = new C7049l(i511111111111114, i511111111111115, i511111111111116, i511111111111117, i511111111111117, bArr);
                                                    } else {
                                                        c7049l = null;
                                                    }
                                                    str9 = r14.f74790b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f74809t == 0) {
                                                        if (Float.compare(r14.w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                            iIntValue = BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f86966u = r14.f74803n;
                                                    aVar.f86967v = r14.f74804o;
                                                    aVar.f86926A = f10;
                                                    aVar.f86970z = iIntValue;
                                                    aVar.f86927B = r14.f74812x;
                                                    aVar.f86928C = r14.f74813y;
                                                    aVar.f86929D = c7049l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw B.a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f74790b;
                                                if (str10 != null) {
                                                    aVar.f86948b = r14.f74790b;
                                                }
                                                aVar.f86947a = Integer.toString(i52);
                                                if (r14.f74788a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f86958m = A.n(str11);
                                                aVar.f86959n = A.n(str31);
                                                aVar.f86960o = i22;
                                                aVar.f86950d = r14.f74787Z;
                                                aVar.f86951e = i511111111111113;
                                                aVar.f86962q = listE;
                                                aVar.f86956j = str7;
                                                aVar.f86963r = r14.f74802m;
                                                r14.f74791b0 = aVar.a();
                                                bVar = bVar3;
                                                r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                sparseArray2.put(r14.f74794d, r14);
                                                break;
                                            case 29:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                str31 = MimeTypes.APPLICATION_SUBRIP;
                                                iA2 = -1;
                                                i22 = -1;
                                                listE = null;
                                                str7 = null;
                                                if (r14.f74777P != null) {
                                                    str7 = aVarA.f2541a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z11112 = r14.f74786Y;
                                                if (r14.f74785X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i511111111111118 = (z11112 ? 1 : 0) | i23;
                                                aVar = new r.a();
                                                zI = A.i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map118 = f74693p0;
                                                if (zI) {
                                                    aVar.f86931F = r14.f74778Q;
                                                    aVar.f86932G = r14.f74780S;
                                                    aVar.f86933H = iA2;
                                                } else if (A.m(str31)) {
                                                    if (r14.f74808s == 0) {
                                                        i27 = r14.f74806q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f74803n;
                                                        }
                                                        r14.f74806q = i27;
                                                        i28 = r14.f74807r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f74804o;
                                                        }
                                                        r14.f74807r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f74806q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f74814z) {
                                                        if (r14.f74767F == -1.0f) {
                                                        }
                                                        int i511111111111119 = r14.f74762A;
                                                        int i5111111111111110 = r14.f74764C;
                                                        int i5111111111111111 = r14.f74763B;
                                                        int i5111111111111112 = r14.f74805p;
                                                        c7049l = new C7049l(i511111111111119, i5111111111111110, i5111111111111111, i5111111111111112, i5111111111111112, bArr);
                                                    } else {
                                                        c7049l = null;
                                                    }
                                                    str9 = r14.f74790b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f74809t == 0) {
                                                        if (Float.compare(r14.w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                            iIntValue = BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f86966u = r14.f74803n;
                                                    aVar.f86967v = r14.f74804o;
                                                    aVar.f86926A = f10;
                                                    aVar.f86970z = iIntValue;
                                                    aVar.f86927B = r14.f74812x;
                                                    aVar.f86928C = r14.f74813y;
                                                    aVar.f86929D = c7049l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw B.a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f74790b;
                                                if (str10 != null) {
                                                    aVar.f86948b = r14.f74790b;
                                                }
                                                aVar.f86947a = Integer.toString(i52);
                                                if (r14.f74788a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f86958m = A.n(str11);
                                                aVar.f86959n = A.n(str31);
                                                aVar.f86960o = i22;
                                                aVar.f86950d = r14.f74787Z;
                                                aVar.f86951e = i511111111111118;
                                                aVar.f86962q = listE;
                                                aVar.f86956j = str7;
                                                aVar.f86963r = r14.f74802m;
                                                r14.f74791b0 = aVar.a();
                                                bVar = bVar3;
                                                r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                sparseArray2.put(r14.f74794d, r14);
                                                break;
                                            case 30:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                str31 = MimeTypes.VIDEO_MPEG2;
                                                iA2 = -1;
                                                i22 = -1;
                                                listE = null;
                                                str7 = null;
                                                if (r14.f74777P != null) {
                                                    str7 = aVarA.f2541a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z11113 = r14.f74786Y;
                                                if (r14.f74785X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i5111111111111113 = (z11113 ? 1 : 0) | i23;
                                                aVar = new r.a();
                                                zI = A.i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map119 = f74693p0;
                                                if (zI) {
                                                    aVar.f86931F = r14.f74778Q;
                                                    aVar.f86932G = r14.f74780S;
                                                    aVar.f86933H = iA2;
                                                } else if (A.m(str31)) {
                                                    if (r14.f74808s == 0) {
                                                        i27 = r14.f74806q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f74803n;
                                                        }
                                                        r14.f74806q = i27;
                                                        i28 = r14.f74807r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f74804o;
                                                        }
                                                        r14.f74807r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f74806q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f74814z) {
                                                        if (r14.f74767F == -1.0f) {
                                                        }
                                                        int i5111111111111114 = r14.f74762A;
                                                        int i5111111111111115 = r14.f74764C;
                                                        int i5111111111111116 = r14.f74763B;
                                                        int i5111111111111117 = r14.f74805p;
                                                        c7049l = new C7049l(i5111111111111114, i5111111111111115, i5111111111111116, i5111111111111117, i5111111111111117, bArr);
                                                    } else {
                                                        c7049l = null;
                                                    }
                                                    str9 = r14.f74790b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f74809t == 0) {
                                                        if (Float.compare(r14.w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                            iIntValue = BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f86966u = r14.f74803n;
                                                    aVar.f86967v = r14.f74804o;
                                                    aVar.f86926A = f10;
                                                    aVar.f86970z = iIntValue;
                                                    aVar.f86927B = r14.f74812x;
                                                    aVar.f86928C = r14.f74813y;
                                                    aVar.f86929D = c7049l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw B.a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f74790b;
                                                if (str10 != null) {
                                                    aVar.f86948b = r14.f74790b;
                                                }
                                                aVar.f86947a = Integer.toString(i52);
                                                if (r14.f74788a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f86958m = A.n(str11);
                                                aVar.f86959n = A.n(str31);
                                                aVar.f86960o = i22;
                                                aVar.f86950d = r14.f74787Z;
                                                aVar.f86951e = i5111111111111113;
                                                aVar.f86962q = listE;
                                                aVar.f86956j = str7;
                                                aVar.f86963r = r14.f74802m;
                                                r14.f74791b0 = aVar.a();
                                                bVar = bVar3;
                                                r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                sparseArray2.put(r14.f74794d, r14);
                                                break;
                                            case 31:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                str31 = MimeTypes.AUDIO_E_AC3;
                                                iA2 = -1;
                                                i22 = -1;
                                                listE = null;
                                                str7 = null;
                                                if (r14.f74777P != null) {
                                                    str7 = aVarA.f2541a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z11114 = r14.f74786Y;
                                                if (r14.f74785X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i5111111111111118 = (z11114 ? 1 : 0) | i23;
                                                aVar = new r.a();
                                                zI = A.i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map1110 = f74693p0;
                                                if (zI) {
                                                    aVar.f86931F = r14.f74778Q;
                                                    aVar.f86932G = r14.f74780S;
                                                    aVar.f86933H = iA2;
                                                } else if (A.m(str31)) {
                                                    if (r14.f74808s == 0) {
                                                        i27 = r14.f74806q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f74803n;
                                                        }
                                                        r14.f74806q = i27;
                                                        i28 = r14.f74807r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f74804o;
                                                        }
                                                        r14.f74807r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f74806q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f74814z) {
                                                        if (r14.f74767F == -1.0f) {
                                                        }
                                                        int i5111111111111119 = r14.f74762A;
                                                        int i51111111111111110 = r14.f74764C;
                                                        int i51111111111111111 = r14.f74763B;
                                                        int i51111111111111112 = r14.f74805p;
                                                        c7049l = new C7049l(i5111111111111119, i51111111111111110, i51111111111111111, i51111111111111112, i51111111111111112, bArr);
                                                    } else {
                                                        c7049l = null;
                                                    }
                                                    str9 = r14.f74790b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f74809t == 0) {
                                                        if (Float.compare(r14.w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                            iIntValue = BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f86966u = r14.f74803n;
                                                    aVar.f86967v = r14.f74804o;
                                                    aVar.f86926A = f10;
                                                    aVar.f86970z = iIntValue;
                                                    aVar.f86927B = r14.f74812x;
                                                    aVar.f86928C = r14.f74813y;
                                                    aVar.f86929D = c7049l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw B.a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f74790b;
                                                if (str10 != null) {
                                                    aVar.f86948b = r14.f74790b;
                                                }
                                                aVar.f86947a = Integer.toString(i52);
                                                if (r14.f74788a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f86958m = A.n(str11);
                                                aVar.f86959n = A.n(str31);
                                                aVar.f86960o = i22;
                                                aVar.f86950d = r14.f74787Z;
                                                aVar.f86951e = i5111111111111118;
                                                aVar.f86962q = listE;
                                                aVar.f86956j = str7;
                                                aVar.f86963r = r14.f74802m;
                                                r14.f74791b0 = aVar.a();
                                                bVar = bVar3;
                                                r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                sparseArray2.put(r14.f74794d, r14);
                                                break;
                                            case 32:
                                                listE2 = Collections.singletonList(r14.a(str30));
                                                str31 = MimeTypes.AUDIO_FLAC;
                                                listE = listE2;
                                                iA2 = -1;
                                                i22 = -1;
                                                str7 = null;
                                                if (r14.f74777P != null) {
                                                    str7 = aVarA.f2541a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z11115 = r14.f74786Y;
                                                if (r14.f74785X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i51111111111111113 = (z11115 ? 1 : 0) | i23;
                                                aVar = new r.a();
                                                zI = A.i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map1111 = f74693p0;
                                                if (zI) {
                                                    aVar.f86931F = r14.f74778Q;
                                                    aVar.f86932G = r14.f74780S;
                                                    aVar.f86933H = iA2;
                                                } else if (A.m(str31)) {
                                                    if (r14.f74808s == 0) {
                                                        i27 = r14.f74806q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f74803n;
                                                        }
                                                        r14.f74806q = i27;
                                                        i28 = r14.f74807r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f74804o;
                                                        }
                                                        r14.f74807r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f74806q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f74814z) {
                                                        if (r14.f74767F == -1.0f) {
                                                        }
                                                        int i51111111111111114 = r14.f74762A;
                                                        int i51111111111111115 = r14.f74764C;
                                                        int i51111111111111116 = r14.f74763B;
                                                        int i51111111111111117 = r14.f74805p;
                                                        c7049l = new C7049l(i51111111111111114, i51111111111111115, i51111111111111116, i51111111111111117, i51111111111111117, bArr);
                                                    } else {
                                                        c7049l = null;
                                                    }
                                                    str9 = r14.f74790b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f74809t == 0) {
                                                        if (Float.compare(r14.w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                            iIntValue = BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f86966u = r14.f74803n;
                                                    aVar.f86967v = r14.f74804o;
                                                    aVar.f86926A = f10;
                                                    aVar.f86970z = iIntValue;
                                                    aVar.f86927B = r14.f74812x;
                                                    aVar.f86928C = r14.f74813y;
                                                    aVar.f86929D = c7049l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw B.a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f74790b;
                                                if (str10 != null) {
                                                    aVar.f86948b = r14.f74790b;
                                                }
                                                aVar.f86947a = Integer.toString(i52);
                                                if (r14.f74788a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f86958m = A.n(str11);
                                                aVar.f86959n = A.n(str31);
                                                aVar.f86960o = i22;
                                                aVar.f86950d = r14.f74787Z;
                                                aVar.f86951e = i51111111111111113;
                                                aVar.f86962q = listE;
                                                aVar.f86956j = str7;
                                                aVar.f86963r = r14.f74802m;
                                                r14.f74791b0 = aVar.a();
                                                bVar = bVar3;
                                                r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                sparseArray2.put(r14.f74794d, r14);
                                                break;
                                            case 33:
                                                ArrayList arrayList3 = new ArrayList(3);
                                                arrayList3.add(r14.a(r14.f74792c));
                                                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i30);
                                                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                                                str18 = str18;
                                                str19 = str19;
                                                arrayList3.add(byteBufferAllocate.order(byteOrder).putLong(r14.f74781T).array());
                                                str2 = str2;
                                                str6 = str6;
                                                arrayList3.add(ByteBuffer.allocate(i30).order(byteOrder).putLong(r14.f74782U).array());
                                                str31 = MimeTypes.AUDIO_OPUS;
                                                i22 = 5760;
                                                listE = arrayList3;
                                                iA2 = -1;
                                                str7 = null;
                                                if (r14.f74777P != null) {
                                                    str7 = aVarA.f2541a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z11116 = r14.f74786Y;
                                                if (r14.f74785X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i51111111111111118 = (z11116 ? 1 : 0) | i23;
                                                aVar = new r.a();
                                                zI = A.i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map1112 = f74693p0;
                                                if (zI) {
                                                    aVar.f86931F = r14.f74778Q;
                                                    aVar.f86932G = r14.f74780S;
                                                    aVar.f86933H = iA2;
                                                } else if (A.m(str31)) {
                                                    if (r14.f74808s == 0) {
                                                        i27 = r14.f74806q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f74803n;
                                                        }
                                                        r14.f74806q = i27;
                                                        i28 = r14.f74807r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f74804o;
                                                        }
                                                        r14.f74807r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f74806q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f74814z) {
                                                        if (r14.f74767F == -1.0f) {
                                                        }
                                                        int i51111111111111119 = r14.f74762A;
                                                        int i511111111111111110 = r14.f74764C;
                                                        int i511111111111111111 = r14.f74763B;
                                                        int i511111111111111112 = r14.f74805p;
                                                        c7049l = new C7049l(i51111111111111119, i511111111111111110, i511111111111111111, i511111111111111112, i511111111111111112, bArr);
                                                    } else {
                                                        c7049l = null;
                                                    }
                                                    str9 = r14.f74790b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f74809t == 0) {
                                                        if (Float.compare(r14.w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.w, -180.0f) != 0) {
                                                            iIntValue = BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f86966u = r14.f74803n;
                                                    aVar.f86967v = r14.f74804o;
                                                    aVar.f86926A = f10;
                                                    aVar.f86970z = iIntValue;
                                                    aVar.f86927B = r14.f74812x;
                                                    aVar.f86928C = r14.f74813y;
                                                    aVar.f86929D = c7049l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw B.a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f74790b;
                                                if (str10 != null) {
                                                    aVar.f86948b = r14.f74790b;
                                                }
                                                aVar.f86947a = Integer.toString(i52);
                                                if (r14.f74788a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f86958m = A.n(str11);
                                                aVar.f86959n = A.n(str31);
                                                aVar.f86960o = i22;
                                                aVar.f86950d = r14.f74787Z;
                                                aVar.f86951e = i51111111111111118;
                                                aVar.f86962q = listE;
                                                aVar.f86956j = str7;
                                                aVar.f86963r = r14.f74802m;
                                                r14.f74791b0 = aVar.a();
                                                bVar = bVar3;
                                                r14.f74789a0 = bVar.f74739j0.track(r14.f74794d, r14.f74795e);
                                                sparseArray2.put(r14.f74794d, r14);
                                                break;
                                            default:
                                                throw B.a(null, "Unrecognized codec identifier.");
                                        }
                                        break;
                                    default:
                                        str18 = str18;
                                        str19 = str19;
                                        str2 = str2;
                                        str3 = str6;
                                        bVar = bVar3;
                                        str5 = str24;
                                        break;
                                }
                                bVar.f74752y = null;
                            }
                            str24 = str5;
                            z10 = false;
                            z11 = true;
                        } else {
                            str18 = str18;
                            str19 = str19;
                            str = str20;
                            str2 = str21;
                            str3 = str22;
                            str5 = str24;
                            if (bVar3.f74708O != 2) {
                                str24 = str5;
                                z10 = false;
                                z11 = true;
                            } else {
                                c cVar6 = (c) sparseArray2.get(bVar3.f74714U);
                                cVar6.f74789a0.getClass();
                                if (bVar3.f74719Z > 0) {
                                    str24 = str5;
                                    if (str24.equals(cVar6.f74792c)) {
                                        byte[] bArrArray = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(bVar3.f74719Z).array();
                                        K k12 = bVar3.f74744p;
                                        k12.getClass();
                                        k12.L(bArrArray, bArrArray.length);
                                    }
                                } else {
                                    str24 = str5;
                                }
                                int i77 = 0;
                                for (int i78 = 0; i78 < bVar3.f74712S; i78++) {
                                    i77 += bVar3.f74713T[i78];
                                }
                                int i79 = 0;
                                while (i79 < bVar3.f74712S) {
                                    long j25 = bVar3.f74709P + ((long) ((cVar6.f74796f * i79) / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE));
                                    int i80 = bVar3.f74716W;
                                    if (i79 != 0 || bVar3.f74718Y) {
                                        i18 = 1;
                                    } else {
                                        i18 = 1;
                                        i80 |= 1;
                                    }
                                    int i81 = i80;
                                    int i82 = bVar3.f74713T[i79];
                                    int i83 = i77 - i82;
                                    bVar3.h(cVar6, j25, i81, i82, i83);
                                    i79 += i18;
                                    i77 = i83;
                                }
                                z10 = false;
                                z11 = true;
                                bVar3.f74708O = 0;
                            }
                        }
                        z12 = z11;
                        r10 = z10;
                    }
                }
                if (z12) {
                    long position3 = ((C2802j) interfaceC2807o).getPosition();
                    bVar2 = this;
                    if (bVar2.f74703J) {
                        bVar2.f74705L = position3;
                        e10.f27974a = bVar2.f74704K;
                        bVar2.f74703J = r10;
                        return 1;
                    }
                    if (bVar2.f74753z) {
                        long j26 = bVar2.f74705L;
                        if (j26 != -1) {
                            e10.f27974a = j26;
                            bVar2.f74705L = -1L;
                            return 1;
                        }
                    } else {
                        continue;
                    }
                } else {
                    bVar2 = this;
                }
                str24 = str24;
                str20 = str;
                str18 = str18;
                str19 = str19;
                str22 = str3;
                str21 = str2;
            } else {
                if (!z12) {
                    return 0;
                }
                i10 = 0;
                while (true) {
                    sparseArray = bVar2.f74724c;
                    if (i10 < sparseArray.size()) {
                        return -1;
                    }
                    cVarValueAt = sparseArray.valueAt(i10);
                    cVarValueAt.f74789a0.getClass();
                    n10 = cVarValueAt.f74783V;
                    if (n10 != null) {
                        n10.a(cVarValueAt.f74789a0, cVarValueAt.f74801k);
                    }
                    i10++;
                }
            }
        }
        if (!z12) {
            return 0;
        }
        i10 = 0;
        while (true) {
            sparseArray = bVar2.f74724c;
            if (i10 < sparseArray.size()) {
                return -1;
            }
            cVarValueAt = sparseArray.valueAt(i10);
            cVarValueAt.f74789a0.getClass();
            n10 = cVarValueAt.f74783V;
            if (n10 != null) {
                n10.a(cVarValueAt.f74789a0, cVarValueAt.f74801k);
            }
            i10++;
        }
    }

    public final void f(int i10) throws B {
        if (this.f74697D) {
            return;
        }
        throw B.a(null, "Element " + i10 + " must be in a Cues");
    }

    public final void g(int i10) throws B {
        if (this.f74752y != null) {
            return;
        }
        throw B.a(null, "Element " + i10 + " must be in a TrackEntry");
    }

    public final void h(c cVar, long j10, int i10, int i11, int i12) {
        boolean z10;
        byte[] bArrI;
        int i13;
        int i14;
        N n10 = cVar.f74783V;
        if (n10 != null) {
            n10.b(cVar.f74789a0, j10, i10, i11, i12, cVar.f74801k);
            z10 = true;
        } else {
            z10 = true;
            if ("S_TEXT/UTF8".equals(cVar.f74792c) || "S_TEXT/ASS".equals(cVar.f74792c) || "S_TEXT/SSA".equals(cVar.f74792c) || "S_TEXT/WEBVTT".equals(cVar.f74792c)) {
                if (this.f74712S > 1) {
                    C1005x.g("Skipping subtitle sample in laced block.");
                } else {
                    long j11 = this.f74710Q;
                    if (j11 == C.TIME_UNSET) {
                        C1005x.g("Skipping subtitle sample with no duration.");
                    } else {
                        String str = cVar.f74792c;
                        K k10 = this.f74741m;
                        byte[] bArr = k10.f1638a;
                        str.getClass();
                        switch (str) {
                            case "S_TEXT/ASS":
                            case "S_TEXT/SSA":
                                bArrI = i(j11, "%01d:%02d:%02d:%02d", 10000L);
                                i13 = 21;
                                break;
                            case "S_TEXT/WEBVTT":
                                bArrI = i(j11, "%02d:%02d:%02d.%03d", 1000L);
                                i13 = 25;
                                break;
                            case "S_TEXT/UTF8":
                                bArrI = i(j11, "%02d:%02d:%02d,%03d", 1000L);
                                i13 = 19;
                                break;
                            default:
                                throw new IllegalArgumentException();
                        }
                        System.arraycopy(bArrI, 0, bArr, i13, bArrI.length);
                        for (int i15 = k10.f1639b; i15 < k10.f1640c; i15++) {
                            if (k10.f1638a[i15] == 0) {
                                k10.M(i15);
                                cVar.f74789a0.b(k10.f1640c, k10);
                                i14 = i11 + k10.f1640c;
                            }
                        }
                        cVar.f74789a0.b(k10.f1640c, k10);
                        i14 = i11 + k10.f1640c;
                    }
                }
                i14 = i11;
            } else {
                i14 = i11;
            }
            if ((i10 & 268435456) != 0) {
                int i16 = this.f74712S;
                K k11 = this.f74744p;
                if (i16 > 1) {
                    k11.K(0);
                } else {
                    int i17 = k11.f1640c;
                    cVar.f74789a0.d(k11, i17, 2);
                    i14 += i17;
                }
            }
            cVar.f74789a0.e(j10, i10, i14, i12, cVar.f74801k);
        }
        this.f74707N = z10;
    }

    public final void j() {
        if (!this.f74751x) {
            return;
        }
        int i10 = 0;
        while (true) {
            SparseArray<c> sparseArray = this.f74724c;
            if (i10 >= sparseArray.size()) {
                InterfaceC2808p interfaceC2808p = this.f74739j0;
                interfaceC2808p.getClass();
                interfaceC2808p.endTracks();
                this.f74751x = false;
                return;
            }
            if (sparseArray.valueAt(i10).f74784W) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final void k(C2802j c2802j, int i10) throws IOException {
        K k10 = this.f74736i;
        if (k10.f1640c >= i10) {
            return;
        }
        byte[] bArr = k10.f1638a;
        if (bArr.length < i10) {
            k10.c(Math.max(bArr.length * 2, i10));
        }
        byte[] bArr2 = k10.f1638a;
        int i11 = k10.f1640c;
        c2802j.readFully(bArr2, i11, i10 - i11, false);
        k10.M(i10);
    }

    public final void l() {
        this.f74721a0 = 0;
        this.f74723b0 = 0;
        this.f74725c0 = 0;
        this.f74727d0 = false;
        this.f74729e0 = false;
        this.f74731f0 = false;
        this.f74733g0 = 0;
        this.f74735h0 = (byte) 0;
        this.f74737i0 = false;
        this.l.K(0);
    }

    public final long m(long j10) throws B {
        long j11 = this.f74748t;
        if (j11 == C.TIME_UNSET) {
            throw B.a(null, "Can't scale timecode prior to timecodeScale being set.");
        }
        int i10 = d0.f1720a;
        return d0.V(j10, j11, 1000L, RoundingMode.DOWN);
    }

    public final int n(C2802j c2802j, c cVar, int i10, boolean z10) throws IOException {
        int iA;
        int iA2;
        boolean z11;
        int i11;
        if ("S_TEXT/UTF8".equals(cVar.f74792c)) {
            o(c2802j, f74688k0, i10);
            int i12 = this.f74723b0;
            l();
            return i12;
        }
        if ("S_TEXT/ASS".equals(cVar.f74792c) || "S_TEXT/SSA".equals(cVar.f74792c)) {
            o(c2802j, f74690m0, i10);
            int i13 = this.f74723b0;
            l();
            return i13;
        }
        if ("S_TEXT/WEBVTT".equals(cVar.f74792c)) {
            o(c2802j, f74691n0, i10);
            int i14 = this.f74723b0;
            l();
            return i14;
        }
        if (cVar.f74784W) {
            cVar.f74791b0.getClass();
            K k10 = new K(i10);
            if (c2802j.peekFully(k10.f1638a, 0, i10, true)) {
                c2802j.f28094f = 0;
                if (C2805m.b(k10.i()) == 1 && k10.a() >= 10) {
                    byte[] bArr = new byte[10];
                    k10.k(bArr, 0, 10);
                    k10.N(0);
                    int iA3 = C2805m.a(bArr);
                    if (iA3 > 0 && k10.a() >= iA3 + 4) {
                        k10.O(iA3);
                        if (C2805m.b(k10.m()) == 2) {
                            r.a aVarA = cVar.f74791b0.a();
                            aVarA.f86959n = A.n(MimeTypes.AUDIO_DTS_HD);
                            cVar.f74791b0 = new r(aVarA);
                        }
                    }
                }
            }
            cVar.f74789a0.f(cVar.f74791b0);
            cVar.f74784W = false;
            j();
        }
        M m10 = cVar.f74789a0;
        boolean z12 = this.f74727d0;
        K k11 = this.l;
        if (!z12) {
            boolean z13 = cVar.f74799i;
            K k12 = this.f74736i;
            if (z13) {
                this.f74716W &= -1073741825;
                if (!this.f74729e0) {
                    c2802j.readFully(k12.f1638a, 0, 1, false);
                    this.f74721a0++;
                    byte b10 = k12.f1638a[0];
                    if ((b10 & 128) == 128) {
                        throw B.a(null, "Extension bit is set in signal byte");
                    }
                    this.f74735h0 = b10;
                    this.f74729e0 = true;
                }
                byte b11 = this.f74735h0;
                if ((b11 & 1) == 1) {
                    boolean z14 = (b11 & 2) == 2;
                    this.f74716W |= C.BUFFER_FLAG_ENCRYPTED;
                    if (!this.f74737i0) {
                        K k13 = this.f74742n;
                        c2802j.readFully(k13.f1638a, 0, 8, false);
                        this.f74721a0 += 8;
                        this.f74737i0 = true;
                        k12.f1638a[0] = (byte) ((z14 ? 128 : 0) | 8);
                        k12.N(0);
                        m10.d(k12, 1, 1);
                        this.f74723b0++;
                        k13.N(0);
                        m10.d(k13, 8, 1);
                        this.f74723b0 += 8;
                    }
                    if (z14) {
                        if (!this.f74731f0) {
                            c2802j.readFully(k12.f1638a, 0, 1, false);
                            this.f74721a0++;
                            k12.N(0);
                            this.f74733g0 = k12.A();
                            this.f74731f0 = true;
                        }
                        int i15 = this.f74733g0 * 4;
                        k12.K(i15);
                        c2802j.readFully(k12.f1638a, 0, i15, false);
                        this.f74721a0 += i15;
                        short s10 = (short) ((this.f74733g0 / 2) + 1);
                        int i16 = (s10 * 6) + 2;
                        ByteBuffer byteBuffer = this.f74745q;
                        if (byteBuffer == null || byteBuffer.capacity() < i16) {
                            this.f74745q = ByteBuffer.allocate(i16);
                        }
                        this.f74745q.position(0);
                        this.f74745q.putShort(s10);
                        int i17 = 0;
                        int i18 = 0;
                        while (true) {
                            i11 = this.f74733g0;
                            if (i17 >= i11) {
                                break;
                            }
                            int iE = k12.E();
                            if (i17 % 2 == 0) {
                                this.f74745q.putShort((short) (iE - i18));
                            } else {
                                this.f74745q.putInt(iE - i18);
                            }
                            i17++;
                            i18 = iE;
                        }
                        int i19 = (i10 - this.f74721a0) - i18;
                        if (i11 % 2 == 1) {
                            this.f74745q.putInt(i19);
                        } else {
                            this.f74745q.putShort((short) i19);
                            this.f74745q.putInt(0);
                        }
                        byte[] bArrArray = this.f74745q.array();
                        K k14 = this.f74743o;
                        k14.L(bArrArray, i16);
                        m10.d(k14, i16, 1);
                        this.f74723b0 += i16;
                    }
                }
            } else {
                byte[] bArr2 = cVar.f74800j;
                if (bArr2 != null) {
                    k11.L(bArr2, bArr2.length);
                }
            }
            if ("A_OPUS".equals(cVar.f74792c)) {
                z11 = z10;
            } else {
                z11 = cVar.f74797g > 0;
            }
            if (z11) {
                this.f74716W |= 268435456;
                this.f74744p.K(0);
                int i20 = (k11.f1640c + i10) - this.f74721a0;
                k12.K(4);
                byte[] bArr3 = k12.f1638a;
                bArr3[0] = (byte) ((i20 >> 24) & 255);
                bArr3[1] = (byte) ((i20 >> 16) & 255);
                bArr3[2] = (byte) ((i20 >> 8) & 255);
                bArr3[3] = (byte) (i20 & 255);
                m10.d(k12, 4, 2);
                this.f74723b0 += 4;
            }
            this.f74727d0 = true;
        }
        int i21 = i10 + k11.f1640c;
        if (!"V_MPEG4/ISO/AVC".equals(cVar.f74792c) && !"V_MPEGH/ISO/HEVC".equals(cVar.f74792c)) {
            if (cVar.f74783V != null) {
                m.y(k11.f1640c == 0);
                cVar.f74783V.c(c2802j);
            }
            while (true) {
                int i22 = this.f74721a0;
                if (i22 >= i21) {
                    break;
                }
                int i23 = i21 - i22;
                int iA4 = k11.a();
                if (iA4 > 0) {
                    iA2 = Math.min(i23, iA4);
                    m10.b(iA2, k11);
                } else {
                    iA2 = m10.a(c2802j, i23, false);
                }
                this.f74721a0 += iA2;
                this.f74723b0 += iA2;
            }
        } else {
            K k15 = this.f74734h;
            byte[] bArr4 = k15.f1638a;
            bArr4[0] = 0;
            bArr4[1] = 0;
            bArr4[2] = 0;
            int i24 = cVar.f74793c0;
            int i25 = 4 - i24;
            while (this.f74721a0 < i21) {
                int i26 = this.f74725c0;
                if (i26 == 0) {
                    int iMin = Math.min(i24, k11.a());
                    c2802j.readFully(bArr4, i25 + iMin, i24 - iMin, false);
                    if (iMin > 0) {
                        k11.k(bArr4, i25, iMin);
                    }
                    this.f74721a0 += i24;
                    k15.N(0);
                    this.f74725c0 = k15.E();
                    K k16 = this.f74732g;
                    k16.N(0);
                    m10.b(4, k16);
                    this.f74723b0 += 4;
                } else {
                    int iA5 = k11.a();
                    if (iA5 > 0) {
                        iA = Math.min(i26, iA5);
                        m10.b(iA, k11);
                    } else {
                        iA = m10.a(c2802j, i26, false);
                    }
                    this.f74721a0 += iA;
                    this.f74723b0 += iA;
                    this.f74725c0 -= iA;
                }
            }
        }
        if ("A_VORBIS".equals(cVar.f74792c)) {
            K k17 = this.f74738j;
            k17.N(0);
            m10.b(4, k17);
            this.f74723b0 += 4;
        }
        int i27 = this.f74723b0;
        l();
        return i27;
    }

    public final void o(C2802j c2802j, byte[] bArr, int i10) throws IOException {
        int length = bArr.length + i10;
        K k10 = this.f74741m;
        byte[] bArr2 = k10.f1638a;
        if (bArr2.length < length) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, length + i10);
            k10.L(bArrCopyOf, bArrCopyOf.length);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        c2802j.readFully(k10.f1638a, bArr.length, i10, false);
        k10.N(0);
        k10.M(length);
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long j10, long j11) {
        this.f74706M = C.TIME_UNSET;
        this.f74708O = 0;
        p354r4.a aVar = this.f74720a;
        aVar.f74683e = 0;
        aVar.f74680b.clear();
        d dVar = aVar.f74681c;
        dVar.f74819b = 0;
        dVar.f74820c = 0;
        d dVar2 = this.f74722b;
        dVar2.f74819b = 0;
        dVar2.f74820c = 0;
        l();
        this.f74697D = false;
        this.f74698E = C.TIME_UNSET;
        this.f74699F = -1;
        this.f74700G = -1L;
        this.f74701H = -1L;
        if (!this.f74753z) {
            this.f74696C.clear();
        }
        int i10 = 0;
        while (true) {
            SparseArray<c> sparseArray = this.f74724c;
            if (i10 >= sparseArray.size()) {
                return;
            }
            N n10 = sparseArray.valueAt(i10).f74783V;
            if (n10 != null) {
                n10.f28000b = false;
                n10.f28001c = 0;
            }
            i10++;
        }
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
    }
}
