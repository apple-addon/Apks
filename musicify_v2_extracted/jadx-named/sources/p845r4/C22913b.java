package p845r4;

import android.util.Pair;
import android.util.SparseArray;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C16311C;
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
import p000A.C0001b;
import p047C3.C0495I;
import p047C3.C0497K;
import p047C3.C0519d0;
import p047C3.C0550x;
import p069D3.C0773a;
import p069D3.C0779g;
import p112F3.C1255m;
import p434Uf.AbstractC6765E;
import p521Z3.C8171A;
import p521Z3.C8175E;
import p521Z3.C8177G;
import p521Z3.C8184N;
import p521Z3.C8187a;
import p521Z3.C8190d;
import p521Z3.C8193g;
import p521Z3.C8196j;
import p521Z3.C8199m;
import p521Z3.InterfaceC8176F;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8201o;
import p521Z3.InterfaceC8202p;
import p686i4.C19092c;
import p924w4.C24309o;
import p924w4.InterfaceC24308n;
import p987z3.C25700A;
import p987z3.C25701B;
import p987z3.C25732k;
import p987z3.C25733l;
import p987z3.C25737p;
import p987z3.C25739r;
import p987z3.C25747z;

/* JADX INFO: renamed from: r4.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C22913b implements InterfaceC8200n {

    /* JADX INFO: renamed from: k0 */
    public static final byte[] f76406k0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* JADX INFO: renamed from: l0 */
    public static final byte[] f76407l0;

    /* JADX INFO: renamed from: m0 */
    public static final byte[] f76408m0;

    /* JADX INFO: renamed from: n0 */
    public static final byte[] f76409n0;

    /* JADX INFO: renamed from: o0 */
    public static final UUID f76410o0;

    /* JADX INFO: renamed from: p0 */
    public static final Map<String, Integer> f76411p0;

    /* JADX INFO: renamed from: A */
    public int f76412A;

    /* JADX INFO: renamed from: B */
    public long f76413B;

    /* JADX INFO: renamed from: C */
    public final SparseArray<List<b.a>> f76414C;

    /* JADX INFO: renamed from: D */
    public boolean f76415D;

    /* JADX INFO: renamed from: E */
    public long f76416E;

    /* JADX INFO: renamed from: F */
    public int f76417F;

    /* JADX INFO: renamed from: G */
    public long f76418G;

    /* JADX INFO: renamed from: H */
    public long f76419H;

    /* JADX INFO: renamed from: I */
    public int f76420I;

    /* JADX INFO: renamed from: J */
    public boolean f76421J;

    /* JADX INFO: renamed from: K */
    public long f76422K;

    /* JADX INFO: renamed from: L */
    public long f76423L;

    /* JADX INFO: renamed from: M */
    public long f76424M;

    /* JADX INFO: renamed from: N */
    public boolean f76425N;

    /* JADX INFO: renamed from: O */
    public int f76426O;

    /* JADX INFO: renamed from: P */
    public long f76427P;

    /* JADX INFO: renamed from: Q */
    public long f76428Q;

    /* JADX INFO: renamed from: R */
    public int f76429R;

    /* JADX INFO: renamed from: S */
    public int f76430S;

    /* JADX INFO: renamed from: T */
    public int[] f76431T;

    /* JADX INFO: renamed from: U */
    public int f76432U;

    /* JADX INFO: renamed from: V */
    public int f76433V;

    /* JADX INFO: renamed from: W */
    public int f76434W;

    /* JADX INFO: renamed from: X */
    public int f76435X;

    /* JADX INFO: renamed from: Y */
    public boolean f76436Y;

    /* JADX INFO: renamed from: Z */
    public long f76437Z;

    /* JADX INFO: renamed from: a */
    public final C22912a f76438a;

    /* JADX INFO: renamed from: a0 */
    public int f76439a0;

    /* JADX INFO: renamed from: b */
    public final C22915d f76440b;

    /* JADX INFO: renamed from: b0 */
    public int f76441b0;

    /* JADX INFO: renamed from: c */
    public final SparseArray<c> f76442c;

    /* JADX INFO: renamed from: c0 */
    public int f76443c0;

    /* JADX INFO: renamed from: d */
    public final boolean f76444d;

    /* JADX INFO: renamed from: d0 */
    public boolean f76445d0;

    /* JADX INFO: renamed from: e */
    public final boolean f76446e;

    /* JADX INFO: renamed from: e0 */
    public boolean f76447e0;

    /* JADX INFO: renamed from: f */
    public final InterfaceC24308n.a f76448f;

    /* JADX INFO: renamed from: f0 */
    public boolean f76449f0;

    /* JADX INFO: renamed from: g */
    public final C0497K f76450g;

    /* JADX INFO: renamed from: g0 */
    public int f76451g0;

    /* JADX INFO: renamed from: h */
    public final C0497K f76452h;

    /* JADX INFO: renamed from: h0 */
    public byte f76453h0;

    /* JADX INFO: renamed from: i */
    public final C0497K f76454i;

    /* JADX INFO: renamed from: i0 */
    public boolean f76455i0;

    /* JADX INFO: renamed from: j */
    public final C0497K f76456j;

    /* JADX INFO: renamed from: j0 */
    public InterfaceC8202p f76457j0;

    /* JADX INFO: renamed from: k */
    public final C0497K f76458k;

    /* JADX INFO: renamed from: l */
    public final C0497K f76459l;

    /* JADX INFO: renamed from: m */
    public final C0497K f76460m;

    /* JADX INFO: renamed from: n */
    public final C0497K f76461n;

    /* JADX INFO: renamed from: o */
    public final C0497K f76462o;

    /* JADX INFO: renamed from: p */
    public final C0497K f76463p;

    /* JADX INFO: renamed from: q */
    public ByteBuffer f76464q;

    /* JADX INFO: renamed from: r */
    public long f76465r;

    /* JADX INFO: renamed from: s */
    public long f76466s;

    /* JADX INFO: renamed from: t */
    public long f76467t;

    /* JADX INFO: renamed from: u */
    public long f76468u;

    /* JADX INFO: renamed from: v */
    public long f76469v;

    /* JADX INFO: renamed from: w */
    public boolean f76470w;

    /* JADX INFO: renamed from: x */
    public boolean f76471x;

    /* JADX INFO: renamed from: y */
    public c f76472y;

    /* JADX INFO: renamed from: z */
    public boolean f76473z;

    /* JADX INFO: renamed from: r4.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a {
        public a() {
        }

        /* JADX WARN: Code duplicated, block: B:131:0x02a5  */
        /* JADX INFO: renamed from: a */
        public final void m29247a(int i10, int i11, C8196j c8196j) throws IOException {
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
            C22913b c22913b = C22913b.this;
            SparseArray<c> sparseArray = c22913b.f76442c;
            int i25 = 2;
            int i26 = 1;
            int i27 = 0;
            if (i10 != 161 && i10 != 163) {
                if (i10 == 165) {
                    if (c22913b.f76426O != 2) {
                        return;
                    }
                    c cVar = sparseArray.get(c22913b.f76432U);
                    if (c22913b.f76435X != 4 || !"V_VP9".equals(cVar.f76512c)) {
                        c8196j.m10730h(i11, false);
                        return;
                    }
                    C0497K c0497k = c22913b.f76463p;
                    c0497k.m880K(i11);
                    c8196j.readFully(c0497k.f1631a, 0, i11, false);
                    return;
                }
                if (i10 == 16877) {
                    c22913b.m29239g(i10);
                    c cVar2 = c22913b.f76472y;
                    int i28 = cVar2.f76518h;
                    if (i28 != 1685485123 && i28 != 1685480259) {
                        c8196j.m10730h(i11, false);
                        return;
                    }
                    byte[] bArr = new byte[i11];
                    cVar2.f76497P = bArr;
                    c8196j.readFully(bArr, 0, i11, false);
                    return;
                }
                if (i10 == 16981) {
                    c22913b.m29239g(i10);
                    c cVar3 = c22913b.f76472y;
                    byte[] bArr2 = new byte[i11];
                    cVar3.f76520j = bArr2;
                    c8196j.readFully(bArr2, 0, i11, false);
                    return;
                }
                if (i10 == 18402) {
                    byte[] bArr3 = new byte[i11];
                    c8196j.readFully(bArr3, 0, i11, false);
                    c22913b.m29239g(i10);
                    c22913b.f76472y.f76521k = new InterfaceC8183M.a(1, bArr3, 0, 0);
                    return;
                }
                if (i10 == 21419) {
                    C0497K c0497k2 = c22913b.f76458k;
                    Arrays.fill(c0497k2.f1631a, (byte) 0);
                    c8196j.readFully(c0497k2.f1631a, 4 - i11, i11, false);
                    c0497k2.m883N(0);
                    c22913b.f76412A = (int) c0497k2.m872C();
                    return;
                }
                if (i10 == 25506) {
                    c22913b.m29239g(i10);
                    c cVar4 = c22913b.f76472y;
                    byte[] bArr4 = new byte[i11];
                    cVar4.f76522l = bArr4;
                    c8196j.readFully(bArr4, 0, i11, false);
                    return;
                }
                if (i10 != 30322) {
                    throw C25701B.m32071a(null, "Unexpected id: " + i10);
                }
                c22913b.m29239g(i10);
                c cVar5 = c22913b.f76472y;
                byte[] bArr5 = new byte[i11];
                cVar5.f76534x = bArr5;
                c8196j.readFully(bArr5, 0, i11, false);
                return;
            }
            int i29 = c22913b.f76426O;
            int i30 = 8;
            C0497K c0497k3 = c22913b.f76454i;
            if (i29 == 0) {
                C22915d c22915d = c22913b.f76440b;
                c22913b.f76432U = (int) c22915d.m29256c(c8196j, false, true, 8);
                c22913b.f76433V = c22915d.f76542c;
                c22913b.f76428Q = C16311C.TIME_UNSET;
                c22913b.f76426O = 1;
                c0497k3.m880K(0);
            }
            c cVar6 = sparseArray.get(c22913b.f76432U);
            if (cVar6 == null) {
                c8196j.m10730h(i11 - c22913b.f76433V, false);
                c22913b.f76426O = 0;
                return;
            }
            cVar6.f76509a0.getClass();
            if (c22913b.f76426O == 1) {
                c22913b.m29242k(c8196j, 3);
                int i31 = (c0497k3.f1631a[2] & 6) >> 1;
                if (i31 == 0) {
                    c22913b.f76430S = 1;
                    int[] iArr = c22913b.f76431T;
                    if (iArr == null) {
                        iArr = new int[1];
                    } else if (iArr.length < 1) {
                        iArr = new int[Math.max(iArr.length * 2, 1)];
                    }
                    c22913b.f76431T = iArr;
                    iArr[0] = (i11 - c22913b.f76433V) - 3;
                } else {
                    c22913b.m29242k(c8196j, 4);
                    int i32 = (c0497k3.f1631a[3] & 255) + 1;
                    c22913b.f76430S = i32;
                    int[] iArr2 = c22913b.f76431T;
                    if (iArr2 == null) {
                        iArr2 = new int[i32];
                    } else if (iArr2.length < i32) {
                        iArr2 = new int[Math.max(iArr2.length * 2, i32)];
                    }
                    c22913b.f76431T = iArr2;
                    if (i31 == 2) {
                        int i33 = (i11 - c22913b.f76433V) - 4;
                        int i34 = c22913b.f76430S;
                        Arrays.fill(iArr2, 0, i34, i33 / i34);
                    } else {
                        if (i31 == 1) {
                            int i35 = 4;
                            int i36 = 0;
                            int i37 = 0;
                            while (true) {
                                i21 = c22913b.f76430S - 1;
                                if (i36 >= i21) {
                                    break;
                                }
                                c22913b.f76431T[i36] = 0;
                                while (true) {
                                    i22 = i35 + 1;
                                    c22913b.m29242k(c8196j, i22);
                                    int i38 = c0497k3.f1631a[i35] & 255;
                                    int[] iArr3 = c22913b.f76431T;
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
                            c22913b.f76431T[i21] = ((i11 - c22913b.f76433V) - i35) - i37;
                        } else {
                            if (i31 != 3) {
                                throw C25701B.m32071a(null, "Unexpected lacing value: " + i31);
                            }
                            int i39 = 4;
                            int i40 = 0;
                            int i41 = 0;
                            while (true) {
                                int i42 = c22913b.f76430S - i26;
                                if (i40 >= i42) {
                                    i13 = i25;
                                    i14 = i27;
                                    i15 = i26;
                                    c22913b.f76431T[i42] = ((i11 - c22913b.f76433V) - i39) - i41;
                                    break;
                                }
                                c22913b.f76431T[i40] = i27;
                                int i43 = i39 + 1;
                                c22913b.m29242k(c8196j, i43);
                                if (c0497k3.f1631a[i39] == 0) {
                                    throw C25701B.m32071a(null, "No valid varint length mask found");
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
                                    if ((c0497k3.f1631a[i39] & i45) != 0) {
                                        int i46 = i43 + i44;
                                        c22913b.m29242k(c8196j, i46);
                                        i16 = i25;
                                        j10 = c0497k3.f1631a[i39] & 255 & (~i45);
                                        while (i43 < i46) {
                                            j10 = (j10 << i18) | ((long) (c0497k3.f1631a[i43] & 255));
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
                                    throw C25701B.m32071a(null, "EBML lacing sample size out of range.");
                                }
                                int i47 = (int) j10;
                                int[] iArr4 = c22913b.f76431T;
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
                        byte[] bArr6 = c0497k3.f1631a;
                        c22913b.f76427P = c22913b.m29244m((bArr6[i15] & 255) | (bArr6[i14] << 8)) + c22913b.f76424M;
                        if (cVar6.f76515e != i15 || (i10 == 163 && (c0497k3.f1631a[i13] & 128) == 128)) {
                            i24 = 1;
                        } else {
                            i24 = i14;
                        }
                        c22913b.f76434W = i24;
                        c22913b.f76426O = i13;
                        c22913b.f76429R = i14;
                        i12 = C13449BR.heroBGColor;
                    }
                }
                i13 = 2;
                i14 = 0;
                i15 = 1;
                byte[] bArr7 = c0497k3.f1631a;
                c22913b.f76427P = c22913b.m29244m((bArr7[i15] & 255) | (bArr7[i14] << 8)) + c22913b.f76424M;
                if (cVar6.f76515e != i15) {
                    i24 = 1;
                } else {
                    i24 = 1;
                }
                c22913b.f76434W = i24;
                c22913b.f76426O = i13;
                c22913b.f76429R = i14;
                i12 = C13449BR.heroBGColor;
            } else {
                i12 = 163;
            }
            if (i10 == i12) {
                while (true) {
                    int i48 = c22913b.f76429R;
                    if (i48 >= c22913b.f76430S) {
                        c22913b.f76426O = 0;
                        return;
                    }
                    c22913b.m29240h(cVar6, ((long) ((c22913b.f76429R * cVar6.f76516f) / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE)) + c22913b.f76427P, c22913b.f76434W, c22913b.m29245n(c8196j, cVar6, c22913b.f76431T[i48], false), 0);
                    c22913b.f76429R++;
                }
            } else {
                while (true) {
                    int i49 = c22913b.f76429R;
                    if (i49 >= c22913b.f76430S) {
                        return;
                    }
                    int[] iArr5 = c22913b.f76431T;
                    iArr5[i49] = c22913b.m29245n(c8196j, cVar6, iArr5[i49], true);
                    c22913b.f76429R++;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m29248b(int i10, double d10) throws C25701B {
            C22913b c22913b = C22913b.this;
            if (i10 == 181) {
                c22913b.m29239g(i10);
                c22913b.f76472y.f76500S = (int) d10;
                return;
            }
            if (i10 == 17545) {
                c22913b.f76468u = (long) d10;
                return;
            }
            switch (i10) {
                case 21969:
                    c22913b.m29239g(i10);
                    c22913b.f76472y.f76487F = (float) d10;
                    break;
                case 21970:
                    c22913b.m29239g(i10);
                    c22913b.f76472y.f76488G = (float) d10;
                    break;
                case 21971:
                    c22913b.m29239g(i10);
                    c22913b.f76472y.f76489H = (float) d10;
                    break;
                case 21972:
                    c22913b.m29239g(i10);
                    c22913b.f76472y.f76490I = (float) d10;
                    break;
                case 21973:
                    c22913b.m29239g(i10);
                    c22913b.f76472y.f76491J = (float) d10;
                    break;
                case 21974:
                    c22913b.m29239g(i10);
                    c22913b.f76472y.f76492K = (float) d10;
                    break;
                case 21975:
                    c22913b.m29239g(i10);
                    c22913b.f76472y.f76493L = (float) d10;
                    break;
                case 21976:
                    c22913b.m29239g(i10);
                    c22913b.f76472y.f76494M = (float) d10;
                    break;
                case 21977:
                    c22913b.m29239g(i10);
                    c22913b.f76472y.f76495N = (float) d10;
                    break;
                case 21978:
                    c22913b.m29239g(i10);
                    c22913b.f76472y.f76496O = (float) d10;
                    break;
                default:
                    switch (i10) {
                        case 30323:
                            c22913b.m29239g(i10);
                            c22913b.f76472y.f76531u = (float) d10;
                            break;
                        case 30324:
                            c22913b.m29239g(i10);
                            c22913b.f76472y.f76532v = (float) d10;
                            break;
                        case 30325:
                            c22913b.m29239g(i10);
                            c22913b.f76472y.f76533w = (float) d10;
                            break;
                        default:
                            c22913b.getClass();
                            break;
                    }
                    break;
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m29249c(int i10, long j10) throws C25701B {
            C22913b c22913b = C22913b.this;
            c22913b.getClass();
            if (i10 == 240) {
                if (c22913b.f76473z) {
                    return;
                }
                c22913b.m29238f(i10);
                if (c22913b.f76419H == -1) {
                    c22913b.f76419H = j10;
                    return;
                }
                return;
            }
            if (i10 == 241) {
                if (c22913b.f76473z) {
                    return;
                }
                c22913b.m29238f(i10);
                if (c22913b.f76418G == -1) {
                    c22913b.f76418G = j10;
                    return;
                }
                return;
            }
            if (i10 == 20529) {
                if (j10 == 0) {
                    return;
                }
                throw C25701B.m32071a(null, "ContentEncodingOrder " + j10 + " not supported");
            }
            if (i10 == 20530) {
                if (j10 == 1) {
                    return;
                }
                throw C25701B.m32071a(null, "ContentEncodingScope " + j10 + " not supported");
            }
            switch (i10) {
                case 131:
                    int i11 = (int) j10;
                    if (i11 == 1) {
                        c22913b.m29239g(i10);
                        c22913b.f76472y.f76515e = 2;
                        return;
                    }
                    if (i11 == 2) {
                        c22913b.m29239g(i10);
                        c22913b.f76472y.f76515e = 1;
                        return;
                    } else if (i11 == 17) {
                        c22913b.m29239g(i10);
                        c22913b.f76472y.f76515e = 3;
                        return;
                    } else if (i11 != 33) {
                        c22913b.m29239g(i10);
                        c22913b.f76472y.f76515e = -1;
                        return;
                    } else {
                        c22913b.m29239g(i10);
                        c22913b.f76472y.f76515e = 5;
                        return;
                    }
                case C13449BR.explanation /* 136 */:
                    c22913b.m29239g(i10);
                    c22913b.f76472y.f76506Y = j10 == 1;
                    return;
                case C13449BR.hasCollab /* 155 */:
                    c22913b.f76428Q = c22913b.m29244m(j10);
                    return;
                case C13449BR.hasProfile /* 159 */:
                    c22913b.m29239g(i10);
                    c22913b.f76472y.f76498Q = (int) j10;
                    return;
                case C13449BR.hideTitle /* 176 */:
                    c22913b.m29239g(i10);
                    c22913b.f76472y.f76524n = (int) j10;
                    return;
                case C13449BR.hometown /* 179 */:
                    if (c22913b.f76473z) {
                        return;
                    }
                    c22913b.m29238f(i10);
                    c22913b.f76416E = c22913b.m29244m(j10);
                    return;
                case C13449BR.imageAspectRatio /* 186 */:
                    c22913b.m29239g(i10);
                    c22913b.f76472y.f76525o = (int) j10;
                    return;
                case C13449BR.isDescriptionVisible /* 215 */:
                    c22913b.m29239g(i10);
                    c22913b.f76472y.f76514d = (int) j10;
                    return;
                case C13449BR.isInUberHeader /* 231 */:
                    c22913b.f76424M = c22913b.m29244m(j10);
                    return;
                case C13449BR.isLyricRtl /* 238 */:
                    c22913b.f76435X = (int) j10;
                    return;
                case C13449BR.isPreviewPlaying /* 247 */:
                    if (c22913b.f76473z) {
                        return;
                    }
                    c22913b.m29238f(i10);
                    c22913b.f76417F = (int) j10;
                    return;
                case C13449BR.isSeeAllVisible /* 251 */:
                    c22913b.f76436Y = true;
                    return;
                case 16871:
                    c22913b.m29239g(i10);
                    c22913b.f76472y.f76518h = (int) j10;
                    return;
                case 16980:
                    if (j10 == 3) {
                        return;
                    }
                    throw C25701B.m32071a(null, "ContentCompAlgo " + j10 + " not supported");
                case 17029:
                    if (j10 < 1 || j10 > 2) {
                        throw C25701B.m32071a(null, "DocTypeReadVersion " + j10 + " not supported");
                    }
                    return;
                case 17143:
                    if (j10 == 1) {
                        return;
                    }
                    throw C25701B.m32071a(null, "EBMLReadVersion " + j10 + " not supported");
                case 18401:
                    if (j10 == 5) {
                        return;
                    }
                    throw C25701B.m32071a(null, "ContentEncAlgo " + j10 + " not supported");
                case 18408:
                    if (j10 == 1) {
                        return;
                    }
                    throw C25701B.m32071a(null, "AESSettingsCipherMode " + j10 + " not supported");
                case 21420:
                    c22913b.f76413B = j10 + c22913b.f76466s;
                    return;
                case 21432:
                    int i12 = (int) j10;
                    c22913b.m29239g(i10);
                    if (i12 == 0) {
                        c22913b.f76472y.f76535y = 0;
                        return;
                    }
                    if (i12 == 1) {
                        c22913b.f76472y.f76535y = 2;
                        return;
                    } else if (i12 == 3) {
                        c22913b.f76472y.f76535y = 1;
                        return;
                    } else {
                        if (i12 != 15) {
                            return;
                        }
                        c22913b.f76472y.f76535y = 3;
                        return;
                    }
                case 21680:
                    c22913b.m29239g(i10);
                    c22913b.f76472y.f76527q = (int) j10;
                    return;
                case 21682:
                    c22913b.m29239g(i10);
                    c22913b.f76472y.f76529s = (int) j10;
                    return;
                case 21690:
                    c22913b.m29239g(i10);
                    c22913b.f76472y.f76528r = (int) j10;
                    return;
                case 21930:
                    c22913b.m29239g(i10);
                    c22913b.f76472y.f76505X = j10 == 1;
                    return;
                case 21938:
                    c22913b.m29239g(i10);
                    c cVar = c22913b.f76472y;
                    cVar.f76536z = true;
                    cVar.f76526p = (int) j10;
                    return;
                case 21998:
                    c22913b.m29239g(i10);
                    c22913b.f76472y.f76517g = (int) j10;
                    return;
                case 22186:
                    c22913b.m29239g(i10);
                    c22913b.f76472y.f76501T = j10;
                    return;
                case 22203:
                    c22913b.m29239g(i10);
                    c22913b.f76472y.f76502U = j10;
                    return;
                case 25188:
                    c22913b.m29239g(i10);
                    c22913b.f76472y.f76499R = (int) j10;
                    return;
                case 30114:
                    c22913b.f76437Z = j10;
                    return;
                case 30321:
                    c22913b.m29239g(i10);
                    int i13 = (int) j10;
                    if (i13 == 0) {
                        c22913b.f76472y.f76530t = 0;
                        return;
                    }
                    if (i13 == 1) {
                        c22913b.f76472y.f76530t = 1;
                        return;
                    } else if (i13 == 2) {
                        c22913b.f76472y.f76530t = 2;
                        return;
                    } else {
                        if (i13 != 3) {
                            return;
                        }
                        c22913b.f76472y.f76530t = 3;
                        return;
                    }
                case 2352003:
                    c22913b.m29239g(i10);
                    c22913b.f76472y.f76516f = (int) j10;
                    return;
                case 2807729:
                    c22913b.f76467t = j10;
                    return;
                default:
                    switch (i10) {
                        case 21945:
                            c22913b.m29239g(i10);
                            int i14 = (int) j10;
                            if (i14 == 1) {
                                c22913b.f76472y.f76484C = 2;
                                return;
                            } else {
                                if (i14 != 2) {
                                    return;
                                }
                                c22913b.f76472y.f76484C = 1;
                                return;
                            }
                        case 21946:
                            c22913b.m29239g(i10);
                            int iM32143g = C25733l.m32143g((int) j10);
                            if (iM32143g != -1) {
                                c22913b.f76472y.f76483B = iM32143g;
                                return;
                            }
                            return;
                        case 21947:
                            c22913b.m29239g(i10);
                            c22913b.f76472y.f76536z = true;
                            int iM32142f = C25733l.m32142f((int) j10);
                            if (iM32142f != -1) {
                                c22913b.f76472y.f76482A = iM32142f;
                                return;
                            }
                            return;
                        case 21948:
                            c22913b.m29239g(i10);
                            c22913b.f76472y.f76485D = (int) j10;
                            return;
                        case 21949:
                            c22913b.m29239g(i10);
                            c22913b.f76472y.f76486E = (int) j10;
                            return;
                        default:
                            return;
                    }
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m29250d(int i10, long j10, long j11) throws C25701B {
            C22913b c22913b = C22913b.this;
            c22913b.f76457j0.getClass();
            if (i10 == 160) {
                c22913b.f76436Y = false;
                c22913b.f76437Z = 0L;
                return;
            }
            if (i10 == 174) {
                c cVar = new c();
                c22913b.f76472y = cVar;
                cVar.f76508a = c22913b.f76470w;
                return;
            }
            if (i10 == 183) {
                if (c22913b.f76473z) {
                    return;
                }
                c22913b.m29238f(i10);
                c22913b.f76417F = -1;
                c22913b.f76418G = -1L;
                c22913b.f76419H = -1L;
                return;
            }
            if (i10 == 187) {
                if (c22913b.f76473z) {
                    return;
                }
                c22913b.m29238f(i10);
                c22913b.f76416E = C16311C.TIME_UNSET;
                return;
            }
            if (i10 == 19899) {
                c22913b.f76412A = -1;
                c22913b.f76413B = -1L;
                return;
            }
            if (i10 == 20533) {
                c22913b.m29239g(i10);
                c22913b.f76472y.f76519i = true;
                return;
            }
            if (i10 == 21968) {
                c22913b.m29239g(i10);
                c22913b.f76472y.f76536z = true;
                return;
            }
            if (i10 == 408125543) {
                long j12 = c22913b.f76466s;
                if (j12 != -1 && j12 != j10) {
                    throw C25701B.m32071a(null, "Multiple Segment elements not supported");
                }
                c22913b.f76466s = j10;
                c22913b.f76465r = j11;
                return;
            }
            if (i10 == 475249515) {
                if (c22913b.f76473z) {
                    return;
                }
                c22913b.f76415D = true;
            } else if (i10 == 524531317 && !c22913b.f76473z) {
                if (c22913b.f76444d && c22913b.f76422K != -1) {
                    c22913b.f76421J = true;
                } else {
                    c22913b.f76457j0.mo5365b(new InterfaceC8176F.b(c22913b.f76469v));
                    c22913b.f76473z = true;
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m29251e(int i10, String str) throws C25701B {
            C22913b c22913b = C22913b.this;
            c22913b.getClass();
            if (i10 == 134) {
                c22913b.m29239g(i10);
                c22913b.f76472y.f76512c = str;
                return;
            }
            if (i10 == 17026) {
                if ("webm".equals(str) || "matroska".equals(str)) {
                    c22913b.f76470w = str.equals("webm");
                    return;
                }
                throw C25701B.m32071a(null, "DocType " + str + " not supported");
            }
            if (i10 == 21358) {
                c22913b.m29239g(i10);
                c22913b.f76472y.f76510b = str;
            } else {
                if (i10 != 2274716) {
                    return;
                }
                c22913b.m29239g(i10);
                c22913b.f76472y.f76507Z = str;
            }
        }
    }

    /* JADX INFO: renamed from: r4.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC8176F {

        /* JADX INFO: renamed from: a */
        public final C8193g f76475a;

        /* JADX INFO: renamed from: b */
        public final SparseArray<List<a>> f76476b;

        /* JADX INFO: renamed from: c */
        public final long f76477c;

        /* JADX INFO: renamed from: d */
        public final int f76478d;

        /* JADX INFO: renamed from: r4.b$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements Comparable<a> {

            /* JADX INFO: renamed from: a */
            public final long f76479a;

            /* JADX INFO: renamed from: b */
            public final long f76480b;

            /* JADX INFO: renamed from: c */
            public final long f76481c;

            public a(long j10, long j11, long j12) {
                this.f76479a = j10;
                this.f76480b = j11;
                this.f76481c = j12;
            }

            @Override // java.lang.Comparable
            public final int compareTo(a aVar) {
                return Long.compare(this.f76479a, aVar.f76479a);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return this.f76479a == aVar.f76479a && this.f76480b == aVar.f76480b && this.f76481c == aVar.f76481c;
            }

            public final int hashCode() {
                return Objects.hash(Long.valueOf(this.f76479a), Long.valueOf(this.f76480b), Long.valueOf(this.f76481c));
            }
        }

        public b(SparseArray<List<a>> sparseArray, long j10, int i10, long j11, long j12) {
            C8193g c8193g;
            int i11;
            this.f76476b = sparseArray;
            this.f76477c = j10;
            this.f76478d = i10;
            List<a> list = sparseArray.get(i10);
            if (list == null || list.isEmpty()) {
                c8193g = null;
            } else {
                int size = list.size();
                int[] iArrCopyOf = new int[size];
                long[] jArrCopyOf = new long[size];
                long[] jArrCopyOf2 = new long[size];
                long[] jArrCopyOf3 = new long[size];
                int i12 = 0;
                for (int i13 = 0; i13 < size; i13++) {
                    a aVar = list.get(i13);
                    jArrCopyOf3[i13] = aVar.f76479a;
                    jArrCopyOf[i13] = aVar.f76480b;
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
                    C0550x.m1062g("Discarding trailing cue points with timestamps greater than total duration.");
                    int i16 = i15 + 1;
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i16);
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i16);
                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i16);
                    jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i16);
                }
                c8193g = new C8193g(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
            }
            this.f76475a = c8193g;
        }

        @Override // p521Z3.InterfaceC8176F
        public final long getDurationUs() {
            return this.f76477c;
        }

        @Override // p521Z3.InterfaceC8176F
        public final InterfaceC8176F.a getSeekPoints(long j10) {
            C8193g c8193g = this.f76475a;
            if (c8193g != null) {
                return c8193g.getSeekPoints(j10);
            }
            C8177G c8177g = C8177G.f28375c;
            return new InterfaceC8176F.a(c8177g, c8177g);
        }

        @Override // p521Z3.InterfaceC8176F
        public final boolean isSeekable() {
            List<a> list = this.f76476b.get(this.f76478d);
            return (list == null || list.isEmpty()) ? false : true;
        }
    }

    /* JADX INFO: renamed from: r4.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: P */
        public byte[] f76497P;

        /* JADX INFO: renamed from: V */
        public C8184N f76503V;

        /* JADX INFO: renamed from: X */
        public boolean f76505X;

        /* JADX INFO: renamed from: a */
        public boolean f76508a;

        /* JADX INFO: renamed from: a0 */
        public InterfaceC8183M f76509a0;

        /* JADX INFO: renamed from: b */
        public String f76510b;

        /* JADX INFO: renamed from: b0 */
        public C25739r f76511b0;

        /* JADX INFO: renamed from: c */
        public String f76512c;

        /* JADX INFO: renamed from: c0 */
        public int f76513c0;

        /* JADX INFO: renamed from: d */
        public int f76514d;

        /* JADX INFO: renamed from: e */
        public int f76515e;

        /* JADX INFO: renamed from: f */
        public int f76516f;

        /* JADX INFO: renamed from: g */
        public int f76517g;

        /* JADX INFO: renamed from: h */
        public int f76518h;

        /* JADX INFO: renamed from: i */
        public boolean f76519i;

        /* JADX INFO: renamed from: j */
        public byte[] f76520j;

        /* JADX INFO: renamed from: k */
        public InterfaceC8183M.a f76521k;

        /* JADX INFO: renamed from: l */
        public byte[] f76522l;

        /* JADX INFO: renamed from: m */
        public C25737p f76523m;

        /* JADX INFO: renamed from: n */
        public int f76524n = -1;

        /* JADX INFO: renamed from: o */
        public int f76525o = -1;

        /* JADX INFO: renamed from: p */
        public int f76526p = -1;

        /* JADX INFO: renamed from: q */
        public int f76527q = -1;

        /* JADX INFO: renamed from: r */
        public int f76528r = -1;

        /* JADX INFO: renamed from: s */
        public int f76529s = 0;

        /* JADX INFO: renamed from: t */
        public int f76530t = -1;

        /* JADX INFO: renamed from: u */
        public float f76531u = 0.0f;

        /* JADX INFO: renamed from: v */
        public float f76532v = 0.0f;

        /* JADX INFO: renamed from: w */
        public float f76533w = 0.0f;

        /* JADX INFO: renamed from: x */
        public byte[] f76534x = null;

        /* JADX INFO: renamed from: y */
        public int f76535y = -1;

        /* JADX INFO: renamed from: z */
        public boolean f76536z = false;

        /* JADX INFO: renamed from: A */
        public int f76482A = -1;

        /* JADX INFO: renamed from: B */
        public int f76483B = -1;

        /* JADX INFO: renamed from: C */
        public int f76484C = -1;

        /* JADX INFO: renamed from: D */
        public int f76485D = ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;

        /* JADX INFO: renamed from: E */
        public int f76486E = 200;

        /* JADX INFO: renamed from: F */
        public float f76487F = -1.0f;

        /* JADX INFO: renamed from: G */
        public float f76488G = -1.0f;

        /* JADX INFO: renamed from: H */
        public float f76489H = -1.0f;

        /* JADX INFO: renamed from: I */
        public float f76490I = -1.0f;

        /* JADX INFO: renamed from: J */
        public float f76491J = -1.0f;

        /* JADX INFO: renamed from: K */
        public float f76492K = -1.0f;

        /* JADX INFO: renamed from: L */
        public float f76493L = -1.0f;

        /* JADX INFO: renamed from: M */
        public float f76494M = -1.0f;

        /* JADX INFO: renamed from: N */
        public float f76495N = -1.0f;

        /* JADX INFO: renamed from: O */
        public float f76496O = -1.0f;

        /* JADX INFO: renamed from: Q */
        public int f76498Q = 1;

        /* JADX INFO: renamed from: R */
        public int f76499R = -1;

        /* JADX INFO: renamed from: S */
        public int f76500S = 8000;

        /* JADX INFO: renamed from: T */
        public long f76501T = 0;

        /* JADX INFO: renamed from: U */
        public long f76502U = 0;

        /* JADX INFO: renamed from: W */
        public boolean f76504W = false;

        /* JADX INFO: renamed from: Y */
        public boolean f76506Y = true;

        /* JADX INFO: renamed from: Z */
        public String f76507Z = "eng";

        /* JADX INFO: renamed from: a */
        public final byte[] m29252a(String str) throws C25701B {
            byte[] bArr = this.f76522l;
            if (bArr != null) {
                return bArr;
            }
            throw C25701B.m32071a(null, "Missing CodecPrivate for codec " + str);
        }
    }

    static {
        int i10 = C0519d0.f1713a;
        f76407l0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        f76408m0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        f76409n0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        f76410o0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap map = new HashMap();
        C0001b.m6f(0, map, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        C0001b.m6f(C13449BR.horizontalMargin, map, "htc_video_rotA-180", C13449BR.likeEnabled, "htc_video_rotA-270");
        f76411p0 = Collections.unmodifiableMap(map);
    }

    public C22913b(InterfaceC24308n.a aVar, int i10) {
        C22912a c22912a = new C22912a();
        this.f76466s = -1L;
        this.f76467t = C16311C.TIME_UNSET;
        this.f76468u = C16311C.TIME_UNSET;
        this.f76469v = C16311C.TIME_UNSET;
        this.f76416E = C16311C.TIME_UNSET;
        this.f76417F = -1;
        this.f76418G = -1L;
        this.f76419H = -1L;
        this.f76420I = -1;
        this.f76422K = -1L;
        this.f76423L = -1L;
        this.f76424M = C16311C.TIME_UNSET;
        this.f76438a = c22912a;
        c22912a.f76400d = new a();
        this.f76448f = aVar;
        this.f76414C = new SparseArray<>();
        this.f76444d = (i10 & 1) == 0;
        this.f76446e = (i10 & 2) == 0;
        this.f76440b = new C22915d();
        this.f76442c = new SparseArray<>();
        this.f76454i = new C0497K(4);
        this.f76456j = new C0497K(ByteBuffer.allocate(4).putInt(-1).array());
        this.f76458k = new C0497K(4);
        this.f76450g = new C0497K(C0779g.f2556a);
        this.f76452h = new C0497K(4);
        this.f76459l = new C0497K();
        this.f76460m = new C0497K();
        this.f76461n = new C0497K(8);
        this.f76462o = new C0497K();
        this.f76463p = new C0497K();
        this.f76431T = new int[1];
        this.f76471x = true;
    }

    /* JADX INFO: renamed from: i */
    public static byte[] m29237i(long j10, String str, long j11) {
        C1255m.m2200n(j10 != C16311C.TIME_UNSET);
        int i10 = (int) (j10 / 3600000000L);
        long j12 = j10 - (((long) i10) * 3600000000L);
        int i11 = (int) (j12 / 60000000);
        long j13 = j12 - (((long) i11) * 60000000);
        int i12 = (int) (j13 / 1000000);
        String str2 = String.format(Locale.US, str, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf((int) ((j13 - (((long) i12) * 1000000)) / j11)));
        int i13 = C0519d0.f1713a;
        return str2.getBytes(StandardCharsets.UTF_8);
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: a */
    public final void mo2597a(InterfaceC8202p interfaceC8202p) {
        if (this.f76446e) {
            interfaceC8202p = new C24309o(interfaceC8202p, this.f76448f);
        }
        this.f76457j0 = interfaceC8202p;
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: b */
    public final boolean mo2598b(InterfaceC8201o interfaceC8201o) throws IOException {
        C22914c c22914c = new C22914c();
        C8196j c8196j = (C8196j) interfaceC8201o;
        long j10 = c8196j.f28488c;
        long j11 = 1024;
        if (j10 != -1 && j10 <= 1024) {
            j11 = j10;
        }
        int i10 = (int) j11;
        C0497K c0497k = c22914c.f76537a;
        c8196j.peekFully(c0497k.f1631a, 0, 4, false);
        c22914c.f76538b = 4;
        for (long jM872C = c0497k.m872C(); jM872C != 440786851; jM872C = ((jM872C << 8) & (-256)) | ((long) (c0497k.f1631a[0] & 255))) {
            int i11 = c22914c.f76538b + 1;
            c22914c.f76538b = i11;
            if (i11 == i10) {
                return false;
            }
            c8196j.peekFully(c0497k.f1631a, 0, 1, false);
        }
        long jM29253a = c22914c.m29253a(c8196j);
        long j12 = c22914c.f76538b;
        if (jM29253a != Long.MIN_VALUE && (j10 == -1 || j12 + jM29253a < j10)) {
            while (true) {
                long j13 = c22914c.f76538b;
                long j14 = j12 + jM29253a;
                if (j13 < j14) {
                    if (c22914c.m29253a(c8196j) == Long.MIN_VALUE) {
                        break;
                    }
                    long jM29253a2 = c22914c.m29253a(c8196j);
                    if (jM29253a2 < 0 || jM29253a2 > 2147483647L) {
                        break;
                    }
                    if (jM29253a2 != 0) {
                        int i12 = (int) jM29253a2;
                        c8196j.m10725c(i12, false);
                        c22914c.f76538b += i12;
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
    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: c */
    public final int mo2599c(InterfaceC8201o interfaceC8201o, C8175E c8175e) throws IOException {
        int i10;
        SparseArray<c> sparseArray;
        c cVarValueAt;
        C8184N c8184n;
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
        long jM29236a;
        double dLongBitsToDouble;
        ?? r10;
        int iM29255b;
        int iM29254a;
        String str5;
        boolean z10;
        boolean z11;
        int i18;
        String str6;
        int i19;
        int i20;
        int i21;
        List<byte[]> listM9119E;
        int iM956A;
        int i22;
        String str7;
        char c10;
        RuntimeException runtimeException;
        char c11;
        Pair pair;
        List<byte[]> list;
        String str8;
        List<byte[]> listM9119E2;
        int i23;
        C25739r.a aVar;
        boolean zM32064i;
        int i24;
        int i25;
        float f10;
        C25733l c25733l;
        String str9;
        int iIntValue;
        byte[] bArr;
        int i26;
        int i27;
        int i28;
        String str10;
        String str11;
        C22913b c22913b;
        C0773a c0773aM1405a;
        String str12;
        String str13;
        int i29;
        List<b.a> list2;
        String str14;
        String str15;
        String str16;
        String str17;
        long j13;
        long j14;
        long j15;
        C19092c c19092c;
        C25747z c25747z;
        C25747z c25747zM32176a;
        C22913b c22913b2 = this;
        String str18 = "A_MPEG/L2";
        String str19 = "A_VORBIS";
        String str20 = "A_TRUEHD";
        String str21 = "A_MS/ACM";
        String str22 = "V_MPEG4/ISO/SP";
        String str23 = "V_MPEG4/ISO/AP";
        String str24 = "A_OPUS";
        c22913b2.f76425N = false;
        boolean z12 = true;
        while (z12) {
            int i30 = 8;
            if (!c22913b2.f76425N) {
                C22912a c22912a = c22913b2.f76438a;
                c22912a.f76400d.getClass();
                while (true) {
                    ArrayDeque<C22912a.a> arrayDeque = c22912a.f76398b;
                    C22912a.a aVarPeek = arrayDeque.peek();
                    if (aVarPeek == null || ((C8196j) interfaceC8201o).getPosition() < aVarPeek.f76405b) {
                        str18 = str18;
                        str19 = str19;
                        str = str20;
                        str2 = str21;
                        str3 = str22;
                        str24 = str24;
                        boolean z13 = true;
                        ?? r11 = 0;
                        int i31 = c22912a.f76401e;
                        ?? r12 = c22912a.f76399c;
                        if (i31 == 0) {
                            ?? r13 = (C8196j) interfaceC8201o;
                            int i32 = 4;
                            long jM29256c = r12.m29256c(r13, true, false, 4);
                            if (jM29256c == -2) {
                                r13.resetPeekPosition();
                                while (true) {
                                    byte[] bArr2 = c22912a.f76397a;
                                    r13.peekFully(bArr2, r11, i32);
                                    iM29255b = C22915d.m29255b(bArr2[r11]);
                                    if (iM29255b != -1 && iM29255b <= i32) {
                                        iM29254a = (int) C22915d.m29254a(bArr2, iM29255b, r11);
                                        C22913b.this.getClass();
                                        if (iM29254a == 357149030 || iM29254a == 524531317 || iM29254a == 475249515 || iM29254a == 374648427) {
                                        }
                                    }
                                    r13.skipFully(1);
                                    i32 = 4;
                                    r11 = 0;
                                }
                                r13.skipFully(iM29255b);
                                jM29256c = iM29254a;
                            }
                            z13 = true;
                            if (jM29256c == -1) {
                                r10 = 0;
                                z12 = false;
                            } else {
                                c22912a.f76402f = (int) jM29256c;
                                c22912a.f76401e = 1;
                                if (c22912a.f76401e == z13) {
                                    i11 = 8;
                                    c22912a.f76403g = r12.m29256c((C8196j) interfaceC8201o, false, z13, 8);
                                    c22912a.f76401e = 2;
                                } else {
                                    i11 = 8;
                                }
                                a aVar2 = c22912a.f76400d;
                                i12 = c22912a.f76402f;
                                C22913b.this.getClass();
                                switch (i12) {
                                    case 131:
                                    case C13449BR.explanation /* 136 */:
                                    case C13449BR.hasCollab /* 155 */:
                                    case C13449BR.hasProfile /* 159 */:
                                    case C13449BR.hideTitle /* 176 */:
                                    case C13449BR.hometown /* 179 */:
                                    case C13449BR.imageAspectRatio /* 186 */:
                                    case C13449BR.isDescriptionVisible /* 215 */:
                                    case C13449BR.isInUberHeader /* 231 */:
                                    case C13449BR.isLyricRtl /* 238 */:
                                    case 240:
                                    case C13449BR.isPageHeader /* 241 */:
                                    case C13449BR.isPreviewPlaying /* 247 */:
                                    case C13449BR.isSeeAllVisible /* 251 */:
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
                                    case C13449BR.hasVariation /* 160 */:
                                    case C13449BR.heroOverlayTitle /* 166 */:
                                    case C13449BR.hideSeparator /* 174 */:
                                    case C13449BR.horizontalPaddingOverride /* 183 */:
                                    case C13449BR.imageHeight /* 187 */:
                                    case 224:
                                    case C13449BR.isFirst /* 225 */:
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
                                    case C13449BR.height /* 161 */:
                                    case C13449BR.heroBGColor /* 163 */:
                                    case C13449BR.heroOverlayDesc /* 165 */:
                                    case 16877:
                                    case 16981:
                                    case 18402:
                                    case 21419:
                                    case 25506:
                                    case 30322:
                                        i13 = 4;
                                        break;
                                    case C13449BR.horizontalMarginOverride /* 181 */:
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
                                        long position = ((C8196j) interfaceC8201o).getPosition();
                                        arrayDeque.push(new C22912a.a(c22912a.f76402f, position + c22912a.f76403g));
                                        c22912a.f76400d.m29250d(c22912a.f76402f, position, c22912a.f76403g);
                                        i14 = 0;
                                        c22912a.f76401e = 0;
                                    } else if (i13 != 2) {
                                        j10 = c22912a.f76403g;
                                        if (j10 <= 8) {
                                            throw C25701B.m32071a(null, "Invalid integer size: " + c22912a.f76403g);
                                        }
                                        c22912a.f76400d.m29249c(c22912a.f76402f, c22912a.m29236a((C8196j) interfaceC8201o, (int) j10));
                                        i14 = 0;
                                        c22912a.f76401e = 0;
                                    } else if (i13 != 3) {
                                        j11 = c22912a.f76403g;
                                        if (j11 <= 2147483647L) {
                                            throw C25701B.m32071a(null, "String element size: " + c22912a.f76403g);
                                        }
                                        a aVar3 = c22912a.f76400d;
                                        int i33 = c22912a.f76402f;
                                        i15 = (int) j11;
                                        if (i15 == 0) {
                                            str4 = "";
                                            i16 = 0;
                                        } else {
                                            byte[] bArr3 = new byte[i15];
                                            i16 = 0;
                                            ((C8196j) interfaceC8201o).readFully(bArr3, 0, i15);
                                            while (i15 > 0 && bArr3[i15 - 1] == 0) {
                                                i15--;
                                            }
                                            str4 = new String(bArr3, 0, i15);
                                        }
                                        aVar3.m29251e(i33, str4);
                                        c22912a.f76401e = i16;
                                        i14 = i16;
                                    } else if (i13 != 4) {
                                        c22912a.f76400d.m29247a(c22912a.f76402f, (int) c22912a.f76403g, (C8196j) interfaceC8201o);
                                        i14 = 0;
                                        c22912a.f76401e = 0;
                                    } else {
                                        if (i13 == 5) {
                                            throw C25701B.m32071a(null, "Invalid element type " + i13);
                                        }
                                        j12 = c22912a.f76403g;
                                        if (j12 == 4 && j12 != 8) {
                                            throw C25701B.m32071a(null, "Invalid float size: " + c22912a.f76403g);
                                        }
                                        a aVar4 = c22912a.f76400d;
                                        int i34 = c22912a.f76402f;
                                        i17 = (int) j12;
                                        jM29236a = c22912a.m29236a((C8196j) interfaceC8201o, i17);
                                        if (i17 == 4) {
                                            dLongBitsToDouble = Float.intBitsToFloat((int) jM29236a);
                                        } else {
                                            dLongBitsToDouble = Double.longBitsToDouble(jM29236a);
                                        }
                                        aVar4.m29248b(i34, dLongBitsToDouble);
                                        i14 = 0;
                                        c22912a.f76401e = 0;
                                    }
                                    z12 = true;
                                    r10 = i14;
                                } else {
                                    ((C8196j) interfaceC8201o).skipFully((int) c22912a.f76403g);
                                    c22912a.f76401e = 0;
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
                            if (c22912a.f76401e == z13) {
                                i11 = 8;
                                c22912a.f76403g = r12.m29256c((C8196j) interfaceC8201o, false, z13, 8);
                                c22912a.f76401e = 2;
                            } else {
                                i11 = 8;
                            }
                            a aVar5 = c22912a.f76400d;
                            i12 = c22912a.f76402f;
                            C22913b.this.getClass();
                            switch (i12) {
                                case 131:
                                case C13449BR.explanation /* 136 */:
                                case C13449BR.hasCollab /* 155 */:
                                case C13449BR.hasProfile /* 159 */:
                                case C13449BR.hideTitle /* 176 */:
                                case C13449BR.hometown /* 179 */:
                                case C13449BR.imageAspectRatio /* 186 */:
                                case C13449BR.isDescriptionVisible /* 215 */:
                                case C13449BR.isInUberHeader /* 231 */:
                                case C13449BR.isLyricRtl /* 238 */:
                                case 240:
                                case C13449BR.isPageHeader /* 241 */:
                                case C13449BR.isPreviewPlaying /* 247 */:
                                case C13449BR.isSeeAllVisible /* 251 */:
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
                                case C13449BR.hasVariation /* 160 */:
                                case C13449BR.heroOverlayTitle /* 166 */:
                                case C13449BR.hideSeparator /* 174 */:
                                case C13449BR.horizontalPaddingOverride /* 183 */:
                                case C13449BR.imageHeight /* 187 */:
                                case 224:
                                case C13449BR.isFirst /* 225 */:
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
                                case C13449BR.height /* 161 */:
                                case C13449BR.heroBGColor /* 163 */:
                                case C13449BR.heroOverlayDesc /* 165 */:
                                case 16877:
                                case 16981:
                                case 18402:
                                case 21419:
                                case 25506:
                                case 30322:
                                    i13 = 4;
                                    break;
                                case C13449BR.horizontalMarginOverride /* 181 */:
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
                                    long position2 = ((C8196j) interfaceC8201o).getPosition();
                                    arrayDeque.push(new C22912a.a(c22912a.f76402f, position2 + c22912a.f76403g));
                                    c22912a.f76400d.m29250d(c22912a.f76402f, position2, c22912a.f76403g);
                                    i14 = 0;
                                    c22912a.f76401e = 0;
                                } else if (i13 != 2) {
                                    j10 = c22912a.f76403g;
                                    if (j10 <= 8) {
                                        throw C25701B.m32071a(null, "Invalid integer size: " + c22912a.f76403g);
                                    }
                                    c22912a.f76400d.m29249c(c22912a.f76402f, c22912a.m29236a((C8196j) interfaceC8201o, (int) j10));
                                    i14 = 0;
                                    c22912a.f76401e = 0;
                                } else if (i13 != 3) {
                                    j11 = c22912a.f76403g;
                                    if (j11 <= 2147483647L) {
                                        throw C25701B.m32071a(null, "String element size: " + c22912a.f76403g);
                                    }
                                    a aVar6 = c22912a.f76400d;
                                    int i35 = c22912a.f76402f;
                                    i15 = (int) j11;
                                    if (i15 == 0) {
                                        str4 = "";
                                        i16 = 0;
                                    } else {
                                        byte[] bArr4 = new byte[i15];
                                        i16 = 0;
                                        ((C8196j) interfaceC8201o).readFully(bArr4, 0, i15);
                                        while (i15 > 0) {
                                            i15--;
                                        }
                                        str4 = new String(bArr4, 0, i15);
                                    }
                                    aVar6.m29251e(i35, str4);
                                    c22912a.f76401e = i16;
                                    i14 = i16;
                                } else if (i13 != 4) {
                                    c22912a.f76400d.m29247a(c22912a.f76402f, (int) c22912a.f76403g, (C8196j) interfaceC8201o);
                                    i14 = 0;
                                    c22912a.f76401e = 0;
                                } else {
                                    if (i13 == 5) {
                                        throw C25701B.m32071a(null, "Invalid element type " + i13);
                                    }
                                    j12 = c22912a.f76403g;
                                    if (j12 == 4) {
                                    }
                                    a aVar7 = c22912a.f76400d;
                                    int i36 = c22912a.f76402f;
                                    i17 = (int) j12;
                                    jM29236a = c22912a.m29236a((C8196j) interfaceC8201o, i17);
                                    if (i17 == 4) {
                                        dLongBitsToDouble = Float.intBitsToFloat((int) jM29236a);
                                    } else {
                                        dLongBitsToDouble = Double.longBitsToDouble(jM29236a);
                                    }
                                    aVar7.m29248b(i36, dLongBitsToDouble);
                                    i14 = 0;
                                    c22912a.f76401e = 0;
                                }
                                z12 = true;
                                r10 = i14;
                            } else {
                                ((C8196j) interfaceC8201o).skipFully((int) c22912a.f76403g);
                                c22912a.f76401e = 0;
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
                        a aVar8 = c22912a.f76400d;
                        int i37 = arrayDeque.pop().f76404a;
                        C22913b c22913b3 = C22913b.this;
                        c22913b3.f76457j0.getClass();
                        SparseArray sparseArray2 = c22913b3.f76442c;
                        if (i37 != 160) {
                            if (i37 != 174) {
                                SparseArray<List<b.a>> sparseArray3 = c22913b3.f76414C;
                                if (i37 == 183) {
                                    str = str20;
                                    str2 = str21;
                                    str12 = str22;
                                    str13 = str23;
                                    if (!c22913b3.f76473z) {
                                        c22913b3.m29238f(i37);
                                        if (c22913b3.f76416E != C16311C.TIME_UNSET && (i29 = c22913b3.f76417F) != -1 && c22913b3.f76418G != -1) {
                                            List<b.a> arrayList = sparseArray3.get(i29);
                                            if (arrayList == null) {
                                                arrayList = new ArrayList<>();
                                                sparseArray3.put(c22913b3.f76417F, arrayList);
                                            }
                                            arrayList.add(new b.a(c22913b3.f76416E, c22913b3.f76466s + c22913b3.f76418G, c22913b3.f76419H));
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
                                        int i38 = c22913b3.f76412A;
                                        if (i38 != -1) {
                                            long j16 = c22913b3.f76413B;
                                            if (j16 != -1) {
                                                if (i38 == 475249515) {
                                                    c22913b3.f76422K = j16;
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
                                        throw C25701B.m32071a(null, "Mandatory element SeekID or SeekPosition not found");
                                    }
                                    if (i37 != 25152) {
                                        if (i37 == 28032) {
                                            str = str20;
                                            str2 = str21;
                                            str12 = str22;
                                            str13 = str23;
                                            c22913b3.m29239g(i37);
                                            c cVar = c22913b3.f76472y;
                                            if (cVar.f76519i && cVar.f76520j != null) {
                                                throw C25701B.m32071a(null, "Combining encryption and compression is not supported");
                                            }
                                        } else if (i37 == 357149030) {
                                            str = str20;
                                            str2 = str21;
                                            str12 = str22;
                                            str13 = str23;
                                            if (c22913b3.f76467t == C16311C.TIME_UNSET) {
                                                c22913b3.f76467t = 1000000L;
                                            }
                                            long j17 = c22913b3.f76468u;
                                            if (j17 != C16311C.TIME_UNSET) {
                                                c22913b3.f76469v = c22913b3.m29244m(j17);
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
                                                throw C25701B.m32071a(null, "No valid tracks were found");
                                            }
                                            boolean z14 = !c22913b3.f76444d || c22913b3.f76422K == -1;
                                            int i39 = -1;
                                            int i40 = -1;
                                            int i41 = -1;
                                            int i42 = -1;
                                            for (int i43 = 0; i43 < sparseArray2.size(); i43++) {
                                                c cVar2 = (c) sparseArray2.valueAt(i43);
                                                int i44 = cVar2.f76515e;
                                                if (i44 == 2) {
                                                    if (cVar2.f76506Y) {
                                                        i39 = cVar2.f76514d;
                                                    }
                                                    if (i40 == -1) {
                                                        i40 = cVar2.f76514d;
                                                    }
                                                } else if (i44 == 1) {
                                                    if (cVar2.f76506Y) {
                                                        i41 = cVar2.f76514d;
                                                    }
                                                    if (i42 == -1) {
                                                        i42 = cVar2.f76514d;
                                                    }
                                                }
                                                if (z14) {
                                                    cVar2.f76509a0.getClass();
                                                    if (!cVar2.f76504W) {
                                                        InterfaceC8183M interfaceC8183M = cVar2.f76509a0;
                                                        C25739r c25739r = cVar2.f76511b0;
                                                        c25739r.getClass();
                                                        interfaceC8183M.mo5385f(c25739r);
                                                    }
                                                }
                                            }
                                            if (i39 != -1) {
                                                c22913b3.f76420I = i39;
                                            } else if (i40 != -1) {
                                                c22913b3.f76420I = i40;
                                            } else if (i41 != -1) {
                                                c22913b3.f76420I = i41;
                                            } else if (i42 != -1) {
                                                c22913b3.f76420I = i42;
                                            } else {
                                                c22913b3.f76420I = sparseArray2.size() > 0 ? ((c) sparseArray2.valueAt(0)).f76514d : -1;
                                            }
                                            if (z14) {
                                                c22913b3.m29241j();
                                                str3 = str12;
                                                str23 = str13;
                                                z10 = false;
                                                z11 = true;
                                            }
                                        } else if (i37 == 475249515 && !c22913b3.f76473z) {
                                            int i45 = 0;
                                            while (true) {
                                                if (i45 < sparseArray3.size()) {
                                                    if (sparseArray3.valueAt(i45).isEmpty()) {
                                                        i45++;
                                                    } else if (c22913b3.f76469v != C16311C.TIME_UNSET) {
                                                        for (int i46 = 0; i46 < sparseArray3.size(); i46++) {
                                                            Collections.sort(sparseArray3.valueAt(i46));
                                                        }
                                                        b bVar = new b(sparseArray3, c22913b3.f76469v, c22913b3.f76420I, c22913b3.f76466s, c22913b3.f76465r);
                                                        sparseArray3 = sparseArray3;
                                                        c22913b3.f76457j0.mo5365b(bVar);
                                                    }
                                                }
                                                c22913b3.f76457j0.mo5365b(new InterfaceC8176F.b(c22913b3.f76469v));
                                            }
                                            c22913b3.f76473z = true;
                                            c22913b3.f76415D = false;
                                            int i47 = 0;
                                            while (i47 < sparseArray2.size()) {
                                                c cVar3 = (c) sparseArray2.valueAt(i47);
                                                long j18 = c22913b3.f76469v;
                                                long j19 = c22913b3.f76466s;
                                                long j20 = c22913b3.f76465r;
                                                int i48 = i47;
                                                if (cVar3.f76515e != 2 || (list2 = sparseArray3.get(cVar3.f76514d)) == null || list2.isEmpty()) {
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
                                                                b.a aVar9 = list2.get(i49);
                                                                str14 = str22;
                                                                str15 = str23;
                                                                if (aVar9.f76479a <= 10000000) {
                                                                    int size = list2.size() - 1;
                                                                    String str25 = str20;
                                                                    String str26 = str21;
                                                                    long j21 = aVar9.f76479a;
                                                                    long j22 = aVar9.f76481c;
                                                                    long j23 = aVar9.f76480b;
                                                                    if (i49 < size) {
                                                                        b.a aVar10 = list2.get(i49 + 1);
                                                                        long j24 = (aVar10.f76480b + aVar10.f76481c) - (j23 + j22);
                                                                        j15 = aVar10.f76479a - j21;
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
                                                            j13 = list2.get(i50).f76479a;
                                                        }
                                                        if (j13 != C16311C.TIME_UNSET) {
                                                            C25739r c25739r2 = cVar3.f76511b0;
                                                            c25739r2.getClass();
                                                            c19092c = new C19092c(j13);
                                                            c25747z = c25739r2.f88844l;
                                                            if (c25747z == null) {
                                                                c25747zM32176a = new C25747z(c19092c);
                                                            } else {
                                                                c25747zM32176a = c25747z.m32176a(c19092c);
                                                            }
                                                            C25739r.a aVarM32155a = cVar3.f76511b0.m32155a();
                                                            aVarM32155a.f88890k = c25747zM32176a;
                                                            cVar3.f76511b0 = aVarM32155a.m32158a();
                                                        }
                                                    }
                                                    j13 = -9223372036854775807L;
                                                    if (j13 != C16311C.TIME_UNSET) {
                                                        C25739r c25739r3 = cVar3.f76511b0;
                                                        c25739r3.getClass();
                                                        c19092c = new C19092c(j13);
                                                        c25747z = c25739r3.f88844l;
                                                        if (c25747z == null) {
                                                            c25747zM32176a = new C25747z(c19092c);
                                                        } else {
                                                            c25747zM32176a = c25747z.m32176a(c19092c);
                                                        }
                                                        C25739r.a aVarM32155a2 = cVar3.f76511b0.m32155a();
                                                        aVarM32155a2.f88890k = c25747zM32176a;
                                                        cVar3.f76511b0 = aVarM32155a2.m32158a();
                                                    }
                                                }
                                                if (!cVar3.f76504W) {
                                                    cVar3.f76509a0.getClass();
                                                    InterfaceC8183M interfaceC8183M2 = cVar3.f76509a0;
                                                    C25739r c25739r4 = cVar3.f76511b0;
                                                    c25739r4.getClass();
                                                    interfaceC8183M2.mo5385f(c25739r4);
                                                }
                                                i47 = i48 + 1;
                                                str20 = str16;
                                                str22 = str14;
                                                str23 = str15;
                                                str21 = str17;
                                            }
                                            str = str20;
                                            str2 = str21;
                                            c22913b3.m29241j();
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
                                        c22913b3.m29239g(i37);
                                        c cVar4 = c22913b3.f76472y;
                                        if (cVar4.f76519i) {
                                            InterfaceC8183M.a aVar11 = cVar4.f76521k;
                                            if (aVar11 == null) {
                                                throw C25701B.m32071a(null, "Encrypted Track found but ContentEncKeyID was not found");
                                            }
                                            cVar4.f76523m = new C25737p(null, true, new C25737p.b(C25732k.f88694b, MimeTypes.VIDEO_WEBM, aVar11.f28392b));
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
                                ?? r14 = c22913b3.f76472y;
                                r14.getClass();
                                String str30 = r14.f76512c;
                                if (str30 == null) {
                                    throw C25701B.m32071a(null, "CodecId is missing in TrackEntry element");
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
                                        int i52 = r14.f76514d;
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
                                                byte[] bArr5 = r14.f76522l;
                                                List<byte[]> listSingletonList = bArr5 == null ? null : Collections.singletonList(bArr5);
                                                str31 = MimeTypes.VIDEO_MP4V;
                                                listM9119E = listSingletonList;
                                                iM956A = -1;
                                                i22 = -1;
                                                str7 = null;
                                                if (r14.f76497P != null && (c0773aM1405a = C0773a.m1405a(new C0497K(r14.f76497P))) != null) {
                                                    str7 = c0773aM1405a.f2540a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z15 = r14.f76506Y;
                                                if (r14.f76505X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i53 = (z15 ? 1 : 0) | i23;
                                                aVar = new C25739r.a();
                                                zM32064i = C25700A.m32064i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map = f76411p0;
                                                if (zM32064i) {
                                                    aVar.f88864F = r14.f76498Q;
                                                    aVar.f88865G = r14.f76500S;
                                                    aVar.f88866H = iM956A;
                                                } else if (C25700A.m32068m(str31)) {
                                                    if (r14.f76529s == 0) {
                                                        i27 = r14.f76527q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f76524n;
                                                        }
                                                        r14.f76527q = i27;
                                                        i28 = r14.f76528r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f76525o;
                                                        }
                                                        r14.f76528r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f76527q;
                                                    if (i25 != i24 || (i26 = r14.f76528r) == i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = (r14.f76525o * i25) / (r14.f76524n * i26);
                                                    }
                                                    if (r14.f76536z) {
                                                        if (r14.f76487F == -1.0f && r14.f76488G != -1.0f && r14.f76489H != -1.0f && r14.f76490I != -1.0f && r14.f76491J != -1.0f && r14.f76492K != -1.0f && r14.f76493L != -1.0f && r14.f76494M != -1.0f && r14.f76495N != -1.0f && r14.f76496O != -1.0f) {
                                                            byte[] bArr6 = new byte[25];
                                                            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr6).order(ByteOrder.LITTLE_ENDIAN);
                                                            byteBufferOrder.put((byte) 0);
                                                            byteBufferOrder.putShort((short) ((r14.f76487F * 50000.0f) + 0.5f));
                                                            byteBufferOrder.putShort((short) ((r14.f76488G * 50000.0f) + 0.5f));
                                                            byteBufferOrder.putShort((short) ((r14.f76489H * 50000.0f) + 0.5f));
                                                            byteBufferOrder.putShort((short) ((r14.f76490I * 50000.0f) + 0.5f));
                                                            byteBufferOrder.putShort((short) ((r14.f76491J * 50000.0f) + 0.5f));
                                                            byteBufferOrder.putShort((short) ((r14.f76492K * 50000.0f) + 0.5f));
                                                            byteBufferOrder.putShort((short) ((r14.f76493L * 50000.0f) + 0.5f));
                                                            byteBufferOrder.putShort((short) ((r14.f76494M * 50000.0f) + 0.5f));
                                                            byteBufferOrder.putShort((short) (r14.f76495N + 0.5f));
                                                            byteBufferOrder.putShort((short) (r14.f76496O + 0.5f));
                                                            byteBufferOrder.putShort((short) r14.f76485D);
                                                            byteBufferOrder.putShort((short) r14.f76486E);
                                                            bArr = bArr6;
                                                        }
                                                        int i54 = r14.f76482A;
                                                        int i55 = r14.f76484C;
                                                        int i56 = r14.f76483B;
                                                        int i57 = r14.f76526p;
                                                        c25733l = new C25733l(i54, i55, i56, i57, i57, bArr);
                                                    } else {
                                                        c25733l = null;
                                                    }
                                                    str9 = r14.f76510b;
                                                    if (str9 == null && map.containsKey(str9)) {
                                                        iIntValue = map.get(r14.f76510b).intValue();
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f76530t == 0 && Float.compare(r14.f76531u, 0.0f) == 0 && Float.compare(r14.f76532v, 0.0f) == 0) {
                                                        if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.f76533w, -180.0f) != 0 || Float.compare(r14.f76533w, 180.0f) == 0) {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        } else if (Float.compare(r14.f76533w, -90.0f) == 0) {
                                                            iIntValue = C13449BR.likeEnabled;
                                                        }
                                                    }
                                                    aVar.f88900u = r14.f76524n;
                                                    aVar.f88901v = r14.f76525o;
                                                    aVar.f88859A = f10;
                                                    aVar.f88905z = iIntValue;
                                                    aVar.f88860B = r14.f76534x;
                                                    aVar.f88861C = r14.f76535y;
                                                    aVar.f88862D = c25733l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31) && !MimeTypes.TEXT_SSA.equals(str31) && !MimeTypes.TEXT_VTT.equals(str31) && !MimeTypes.APPLICATION_VOBSUB.equals(str31) && !MimeTypes.APPLICATION_PGS.equals(str31) && !MimeTypes.APPLICATION_DVBSUBS.equals(str31)) {
                                                    throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f76510b;
                                                if (str10 != null && !map.containsKey(str10)) {
                                                    aVar.f88881b = r14.f76510b;
                                                }
                                                aVar.f88880a = Integer.toString(i52);
                                                if (r14.f76508a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f88892m = C25700A.m32069n(str11);
                                                aVar.f88893n = C25700A.m32069n(str31);
                                                aVar.f88894o = i22;
                                                aVar.f88883d = r14.f76507Z;
                                                aVar.f88884e = i53;
                                                aVar.f88896q = listM9119E;
                                                aVar.f88889j = str7;
                                                aVar.f88897r = r14.f76523m;
                                                r14.f76511b0 = aVar.m32158a();
                                                c22913b = c22913b3;
                                                r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                sparseArray2.put(r14.f76514d, r14);
                                                break;
                                            case 2:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                C0497K c0497k = new C0497K(r14.m29252a(r14.f76512c));
                                                try {
                                                    int iM901t = c0497k.m901t();
                                                    if (iM901t != 1) {
                                                        if (iM901t == 65534) {
                                                            c0497k.m883N(24);
                                                            long jM902u = c0497k.m902u();
                                                            UUID uuid = f76410o0;
                                                            if (jM902u != uuid.getMostSignificantBits() || c0497k.m902u() != uuid.getLeastSignificantBits()) {
                                                            }
                                                            str31 = MimeTypes.AUDIO_UNKNOWN;
                                                            iM956A = -1;
                                                            i22 = -1;
                                                            listM9119E = null;
                                                            str7 = null;
                                                            if (r14.f76497P != null) {
                                                                str7 = c0773aM1405a.f2540a;
                                                                str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                            }
                                                            boolean z16 = r14.f76506Y;
                                                            if (r14.f76505X) {
                                                                i23 = 2;
                                                            } else {
                                                                i23 = 0;
                                                            }
                                                            int i58 = (z16 ? 1 : 0) | i23;
                                                            aVar = new C25739r.a();
                                                            zM32064i = C25700A.m32064i(str31);
                                                            str3 = str6;
                                                            Map<String, Integer> map2 = f76411p0;
                                                            if (zM32064i) {
                                                                aVar.f88864F = r14.f76498Q;
                                                                aVar.f88865G = r14.f76500S;
                                                                aVar.f88866H = iM956A;
                                                            } else if (C25700A.m32068m(str31)) {
                                                                if (r14.f76529s == 0) {
                                                                    i27 = r14.f76527q;
                                                                    i24 = -1;
                                                                    if (i27 == -1) {
                                                                        i27 = r14.f76524n;
                                                                    }
                                                                    r14.f76527q = i27;
                                                                    i28 = r14.f76528r;
                                                                    if (i28 == -1) {
                                                                        i28 = r14.f76525o;
                                                                    }
                                                                    r14.f76528r = i28;
                                                                } else {
                                                                    i24 = -1;
                                                                }
                                                                i25 = r14.f76527q;
                                                                if (i25 != i24) {
                                                                    f10 = -1.0f;
                                                                } else {
                                                                    f10 = -1.0f;
                                                                }
                                                                if (r14.f76536z) {
                                                                    bArr = r14.f76487F == -1.0f ? null : null;
                                                                    int i59 = r14.f76482A;
                                                                    int i510 = r14.f76484C;
                                                                    int i511 = r14.f76483B;
                                                                    int i512 = r14.f76526p;
                                                                    c25733l = new C25733l(i59, i510, i511, i512, i512, bArr);
                                                                } else {
                                                                    c25733l = null;
                                                                }
                                                                str9 = r14.f76510b;
                                                                if (str9 == null) {
                                                                    iIntValue = -1;
                                                                } else {
                                                                    iIntValue = -1;
                                                                }
                                                                if (r14.f76530t == 0) {
                                                                    if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                                        iIntValue = 0;
                                                                    } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                                        iIntValue = 90;
                                                                    } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                                        iIntValue = C13449BR.horizontalMargin;
                                                                    } else {
                                                                        iIntValue = C13449BR.horizontalMargin;
                                                                    }
                                                                }
                                                                aVar.f88900u = r14.f76524n;
                                                                aVar.f88901v = r14.f76525o;
                                                                aVar.f88859A = f10;
                                                                aVar.f88905z = iIntValue;
                                                                aVar.f88860B = r14.f76534x;
                                                                aVar.f88861C = r14.f76535y;
                                                                aVar.f88862D = c25733l;
                                                            } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                                throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                            }
                                                            str10 = r14.f76510b;
                                                            if (str10 != null) {
                                                                aVar.f88881b = r14.f76510b;
                                                            }
                                                            aVar.f88880a = Integer.toString(i52);
                                                            if (r14.f76508a) {
                                                                str11 = MimeTypes.VIDEO_WEBM;
                                                            } else {
                                                                str11 = "video/x-matroska";
                                                            }
                                                            aVar.f88892m = C25700A.m32069n(str11);
                                                            aVar.f88893n = C25700A.m32069n(str31);
                                                            aVar.f88894o = i22;
                                                            aVar.f88883d = r14.f76507Z;
                                                            aVar.f88884e = i58;
                                                            aVar.f88896q = listM9119E;
                                                            aVar.f88889j = str7;
                                                            aVar.f88897r = r14.f76523m;
                                                            r14.f76511b0 = aVar.m32158a();
                                                            c22913b = c22913b3;
                                                            r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                            sparseArray2.put(r14.f76514d, r14);
                                                            break;
                                                        }
                                                        C0550x.m1062g("Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                                                        str31 = MimeTypes.AUDIO_UNKNOWN;
                                                        iM956A = -1;
                                                        i22 = -1;
                                                        listM9119E = null;
                                                        str7 = null;
                                                        if (r14.f76497P != null) {
                                                            str7 = c0773aM1405a.f2540a;
                                                            str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                        }
                                                        boolean z17 = r14.f76506Y;
                                                        if (r14.f76505X) {
                                                            i23 = 2;
                                                        } else {
                                                            i23 = 0;
                                                        }
                                                        int i513 = (z17 ? 1 : 0) | i23;
                                                        aVar = new C25739r.a();
                                                        zM32064i = C25700A.m32064i(str31);
                                                        str3 = str6;
                                                        Map<String, Integer> map3 = f76411p0;
                                                        if (zM32064i) {
                                                            aVar.f88864F = r14.f76498Q;
                                                            aVar.f88865G = r14.f76500S;
                                                            aVar.f88866H = iM956A;
                                                        } else if (C25700A.m32068m(str31)) {
                                                            if (r14.f76529s == 0) {
                                                                i27 = r14.f76527q;
                                                                i24 = -1;
                                                                if (i27 == -1) {
                                                                    i27 = r14.f76524n;
                                                                }
                                                                r14.f76527q = i27;
                                                                i28 = r14.f76528r;
                                                                if (i28 == -1) {
                                                                    i28 = r14.f76525o;
                                                                }
                                                                r14.f76528r = i28;
                                                            } else {
                                                                i24 = -1;
                                                            }
                                                            i25 = r14.f76527q;
                                                            if (i25 != i24) {
                                                                f10 = -1.0f;
                                                            } else {
                                                                f10 = -1.0f;
                                                            }
                                                            if (r14.f76536z) {
                                                                if (r14.f76487F == -1.0f) {
                                                                }
                                                                int i514 = r14.f76482A;
                                                                int i515 = r14.f76484C;
                                                                int i516 = r14.f76483B;
                                                                int i517 = r14.f76526p;
                                                                c25733l = new C25733l(i514, i515, i516, i517, i517, bArr);
                                                            } else {
                                                                c25733l = null;
                                                            }
                                                            str9 = r14.f76510b;
                                                            if (str9 == null) {
                                                                iIntValue = -1;
                                                            } else {
                                                                iIntValue = -1;
                                                            }
                                                            if (r14.f76530t == 0) {
                                                                if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                                    iIntValue = 0;
                                                                } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                                    iIntValue = 90;
                                                                } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                                    iIntValue = C13449BR.horizontalMargin;
                                                                } else {
                                                                    iIntValue = C13449BR.horizontalMargin;
                                                                }
                                                            }
                                                            aVar.f88900u = r14.f76524n;
                                                            aVar.f88901v = r14.f76525o;
                                                            aVar.f88859A = f10;
                                                            aVar.f88905z = iIntValue;
                                                            aVar.f88860B = r14.f76534x;
                                                            aVar.f88861C = r14.f76535y;
                                                            aVar.f88862D = c25733l;
                                                        } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                            throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                        }
                                                        str10 = r14.f76510b;
                                                        if (str10 != null) {
                                                            aVar.f88881b = r14.f76510b;
                                                        }
                                                        aVar.f88880a = Integer.toString(i52);
                                                        if (r14.f76508a) {
                                                            str11 = MimeTypes.VIDEO_WEBM;
                                                        } else {
                                                            str11 = "video/x-matroska";
                                                        }
                                                        aVar.f88892m = C25700A.m32069n(str11);
                                                        aVar.f88893n = C25700A.m32069n(str31);
                                                        aVar.f88894o = i22;
                                                        aVar.f88883d = r14.f76507Z;
                                                        aVar.f88884e = i513;
                                                        aVar.f88896q = listM9119E;
                                                        aVar.f88889j = str7;
                                                        aVar.f88897r = r14.f76523m;
                                                        r14.f76511b0 = aVar.m32158a();
                                                        c22913b = c22913b3;
                                                        r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                        sparseArray2.put(r14.f76514d, r14);
                                                        break;
                                                    }
                                                    int i60 = r14.f76499R;
                                                    int i61 = C0519d0.f1713a;
                                                    iM956A = C0519d0.m956A(i60, ByteOrder.LITTLE_ENDIAN);
                                                    if (iM956A == 0) {
                                                        C0550x.m1062g("Unsupported PCM bit depth: " + r14.f76499R + ". Setting mimeType to audio/x-unknown");
                                                        str31 = MimeTypes.AUDIO_UNKNOWN;
                                                        iM956A = -1;
                                                    } else {
                                                        str31 = MimeTypes.AUDIO_RAW;
                                                    }
                                                    i22 = -1;
                                                    listM9119E = null;
                                                    str7 = null;
                                                    if (r14.f76497P != null) {
                                                        str7 = c0773aM1405a.f2540a;
                                                        str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                    }
                                                    boolean z18 = r14.f76506Y;
                                                    if (r14.f76505X) {
                                                        i23 = 2;
                                                    } else {
                                                        i23 = 0;
                                                    }
                                                    int i518 = (z18 ? 1 : 0) | i23;
                                                    aVar = new C25739r.a();
                                                    zM32064i = C25700A.m32064i(str31);
                                                    str3 = str6;
                                                    Map<String, Integer> map4 = f76411p0;
                                                    if (zM32064i) {
                                                        aVar.f88864F = r14.f76498Q;
                                                        aVar.f88865G = r14.f76500S;
                                                        aVar.f88866H = iM956A;
                                                    } else if (C25700A.m32068m(str31)) {
                                                        if (r14.f76529s == 0) {
                                                            i27 = r14.f76527q;
                                                            i24 = -1;
                                                            if (i27 == -1) {
                                                                i27 = r14.f76524n;
                                                            }
                                                            r14.f76527q = i27;
                                                            i28 = r14.f76528r;
                                                            if (i28 == -1) {
                                                                i28 = r14.f76525o;
                                                            }
                                                            r14.f76528r = i28;
                                                        } else {
                                                            i24 = -1;
                                                        }
                                                        i25 = r14.f76527q;
                                                        if (i25 != i24) {
                                                            f10 = -1.0f;
                                                        } else {
                                                            f10 = -1.0f;
                                                        }
                                                        if (r14.f76536z) {
                                                            if (r14.f76487F == -1.0f) {
                                                            }
                                                            int i519 = r14.f76482A;
                                                            int i5110 = r14.f76484C;
                                                            int i5111 = r14.f76483B;
                                                            int i5112 = r14.f76526p;
                                                            c25733l = new C25733l(i519, i5110, i5111, i5112, i5112, bArr);
                                                        } else {
                                                            c25733l = null;
                                                        }
                                                        str9 = r14.f76510b;
                                                        if (str9 == null) {
                                                            iIntValue = -1;
                                                        } else {
                                                            iIntValue = -1;
                                                        }
                                                        if (r14.f76530t == 0) {
                                                            if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                                iIntValue = 0;
                                                            } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                                iIntValue = 90;
                                                            } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                                iIntValue = C13449BR.horizontalMargin;
                                                            } else {
                                                                iIntValue = C13449BR.horizontalMargin;
                                                            }
                                                        }
                                                        aVar.f88900u = r14.f76524n;
                                                        aVar.f88901v = r14.f76525o;
                                                        aVar.f88859A = f10;
                                                        aVar.f88905z = iIntValue;
                                                        aVar.f88860B = r14.f76534x;
                                                        aVar.f88861C = r14.f76535y;
                                                        aVar.f88862D = c25733l;
                                                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                        throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                    }
                                                    str10 = r14.f76510b;
                                                    if (str10 != null) {
                                                        aVar.f88881b = r14.f76510b;
                                                    }
                                                    aVar.f88880a = Integer.toString(i52);
                                                    if (r14.f76508a) {
                                                        str11 = MimeTypes.VIDEO_WEBM;
                                                    } else {
                                                        str11 = "video/x-matroska";
                                                    }
                                                    aVar.f88892m = C25700A.m32069n(str11);
                                                    aVar.f88893n = C25700A.m32069n(str31);
                                                    aVar.f88894o = i22;
                                                    aVar.f88883d = r14.f76507Z;
                                                    aVar.f88884e = i518;
                                                    aVar.f88896q = listM9119E;
                                                    aVar.f88889j = str7;
                                                    aVar.f88897r = r14.f76523m;
                                                    r14.f76511b0 = aVar.m32158a();
                                                    c22913b = c22913b3;
                                                    r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                    sparseArray2.put(r14.f76514d, r14);
                                                } catch (ArrayIndexOutOfBoundsException unused) {
                                                    throw C25701B.m32071a(null, "Error parsing MS/ACM codec private");
                                                }
                                                break;
                                            case 3:
                                                r14.f76503V = new C8184N();
                                                str31 = MimeTypes.AUDIO_TRUEHD;
                                                iM956A = -1;
                                                i22 = -1;
                                                listM9119E = null;
                                                str7 = null;
                                                if (r14.f76497P != null) {
                                                    str7 = c0773aM1405a.f2540a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z19 = r14.f76506Y;
                                                if (r14.f76505X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i5113 = (z19 ? 1 : 0) | i23;
                                                aVar = new C25739r.a();
                                                zM32064i = C25700A.m32064i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map5 = f76411p0;
                                                if (zM32064i) {
                                                    aVar.f88864F = r14.f76498Q;
                                                    aVar.f88865G = r14.f76500S;
                                                    aVar.f88866H = iM956A;
                                                } else if (C25700A.m32068m(str31)) {
                                                    if (r14.f76529s == 0) {
                                                        i27 = r14.f76527q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f76524n;
                                                        }
                                                        r14.f76527q = i27;
                                                        i28 = r14.f76528r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f76525o;
                                                        }
                                                        r14.f76528r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f76527q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f76536z) {
                                                        if (r14.f76487F == -1.0f) {
                                                        }
                                                        int i5114 = r14.f76482A;
                                                        int i5115 = r14.f76484C;
                                                        int i5116 = r14.f76483B;
                                                        int i5117 = r14.f76526p;
                                                        c25733l = new C25733l(i5114, i5115, i5116, i5117, i5117, bArr);
                                                    } else {
                                                        c25733l = null;
                                                    }
                                                    str9 = r14.f76510b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f76530t == 0) {
                                                        if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f88900u = r14.f76524n;
                                                    aVar.f88901v = r14.f76525o;
                                                    aVar.f88859A = f10;
                                                    aVar.f88905z = iIntValue;
                                                    aVar.f88860B = r14.f76534x;
                                                    aVar.f88861C = r14.f76535y;
                                                    aVar.f88862D = c25733l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f76510b;
                                                if (str10 != null) {
                                                    aVar.f88881b = r14.f76510b;
                                                }
                                                aVar.f88880a = Integer.toString(i52);
                                                if (r14.f76508a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f88892m = C25700A.m32069n(str11);
                                                aVar.f88893n = C25700A.m32069n(str31);
                                                aVar.f88894o = i22;
                                                aVar.f88883d = r14.f76507Z;
                                                aVar.f88884e = i5113;
                                                aVar.f88896q = listM9119E;
                                                aVar.f88889j = str7;
                                                aVar.f88897r = r14.f76523m;
                                                r14.f76511b0 = aVar.m32158a();
                                                c22913b = c22913b3;
                                                r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                sparseArray2.put(r14.f76514d, r14);
                                                break;
                                            case 4:
                                                byte[] bArrM29252a = r14.m29252a(str30);
                                                try {
                                                    try {
                                                        if (bArrM29252a[0] != 2) {
                                                            throw C25701B.m32071a(null, "Error parsing vorbis codec private");
                                                        }
                                                        int i62 = 0;
                                                        int i63 = 1;
                                                        while (true) {
                                                            int i64 = bArrM29252a[i63] & 255;
                                                            if (i64 != 255) {
                                                                int i65 = i63 + 1;
                                                                int i66 = i62 + i64;
                                                                int i67 = 0;
                                                                while (true) {
                                                                    int i68 = bArrM29252a[i65] & 255;
                                                                    if (i68 != 255) {
                                                                        int i69 = i65 + 1;
                                                                        int i70 = i67 + i68;
                                                                        if (bArrM29252a[i69] != 1) {
                                                                            throw C25701B.m32071a(null, "Error parsing vorbis codec private");
                                                                        }
                                                                        byte[] bArr7 = new byte[i66];
                                                                        System.arraycopy(bArrM29252a, i69, bArr7, 0, i66);
                                                                        int i71 = i69 + i66;
                                                                        if (bArrM29252a[i71] != 3) {
                                                                            throw C25701B.m32071a(null, "Error parsing vorbis codec private");
                                                                        }
                                                                        int i72 = i71 + i70;
                                                                        if (bArrM29252a[i72] != 5) {
                                                                            throw C25701B.m32071a(null, "Error parsing vorbis codec private");
                                                                        }
                                                                        byte[] bArr8 = new byte[bArrM29252a.length - i72];
                                                                        System.arraycopy(bArrM29252a, i72, bArr8, 0, bArrM29252a.length - i72);
                                                                        ArrayList arrayList2 = new ArrayList(2);
                                                                        arrayList2.add(bArr7);
                                                                        arrayList2.add(bArr8);
                                                                        str31 = MimeTypes.AUDIO_VORBIS;
                                                                        listM9119E = arrayList2;
                                                                        i22 = 8192;
                                                                        iM956A = -1;
                                                                        str7 = null;
                                                                        if (r14.f76497P != null) {
                                                                            str7 = c0773aM1405a.f2540a;
                                                                            str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                                        }
                                                                        boolean z110 = r14.f76506Y;
                                                                        if (r14.f76505X) {
                                                                            i23 = 2;
                                                                        } else {
                                                                            i23 = 0;
                                                                        }
                                                                        int i5118 = (z110 ? 1 : 0) | i23;
                                                                        aVar = new C25739r.a();
                                                                        zM32064i = C25700A.m32064i(str31);
                                                                        str3 = str6;
                                                                        Map<String, Integer> map6 = f76411p0;
                                                                        if (zM32064i) {
                                                                            aVar.f88864F = r14.f76498Q;
                                                                            aVar.f88865G = r14.f76500S;
                                                                            aVar.f88866H = iM956A;
                                                                        } else if (C25700A.m32068m(str31)) {
                                                                            if (r14.f76529s == 0) {
                                                                                i27 = r14.f76527q;
                                                                                i24 = -1;
                                                                                if (i27 == -1) {
                                                                                    i27 = r14.f76524n;
                                                                                }
                                                                                r14.f76527q = i27;
                                                                                i28 = r14.f76528r;
                                                                                if (i28 == -1) {
                                                                                    i28 = r14.f76525o;
                                                                                }
                                                                                r14.f76528r = i28;
                                                                            } else {
                                                                                i24 = -1;
                                                                            }
                                                                            i25 = r14.f76527q;
                                                                            if (i25 != i24) {
                                                                                f10 = -1.0f;
                                                                            } else {
                                                                                f10 = -1.0f;
                                                                            }
                                                                            if (r14.f76536z) {
                                                                                if (r14.f76487F == -1.0f) {
                                                                                }
                                                                                int i5119 = r14.f76482A;
                                                                                int i51110 = r14.f76484C;
                                                                                int i51111 = r14.f76483B;
                                                                                int i51112 = r14.f76526p;
                                                                                c25733l = new C25733l(i5119, i51110, i51111, i51112, i51112, bArr);
                                                                            } else {
                                                                                c25733l = null;
                                                                            }
                                                                            str9 = r14.f76510b;
                                                                            if (str9 == null) {
                                                                                iIntValue = -1;
                                                                            } else {
                                                                                iIntValue = -1;
                                                                            }
                                                                            if (r14.f76530t == 0) {
                                                                                if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                                                    iIntValue = 0;
                                                                                } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                                                    iIntValue = 90;
                                                                                } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                                                    iIntValue = C13449BR.horizontalMargin;
                                                                                } else {
                                                                                    iIntValue = C13449BR.horizontalMargin;
                                                                                }
                                                                            }
                                                                            aVar.f88900u = r14.f76524n;
                                                                            aVar.f88901v = r14.f76525o;
                                                                            aVar.f88859A = f10;
                                                                            aVar.f88905z = iIntValue;
                                                                            aVar.f88860B = r14.f76534x;
                                                                            aVar.f88861C = r14.f76535y;
                                                                            aVar.f88862D = c25733l;
                                                                        } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                                            throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                                        }
                                                                        str10 = r14.f76510b;
                                                                        if (str10 != null) {
                                                                            aVar.f88881b = r14.f76510b;
                                                                        }
                                                                        aVar.f88880a = Integer.toString(i52);
                                                                        if (r14.f76508a) {
                                                                            str11 = MimeTypes.VIDEO_WEBM;
                                                                        } else {
                                                                            str11 = "video/x-matroska";
                                                                        }
                                                                        aVar.f88892m = C25700A.m32069n(str11);
                                                                        aVar.f88893n = C25700A.m32069n(str31);
                                                                        aVar.f88894o = i22;
                                                                        aVar.f88883d = r14.f76507Z;
                                                                        aVar.f88884e = i5118;
                                                                        aVar.f88896q = listM9119E;
                                                                        aVar.f88889j = str7;
                                                                        aVar.f88897r = r14.f76523m;
                                                                        r14.f76511b0 = aVar.m32158a();
                                                                        c22913b = c22913b3;
                                                                        r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                                        sparseArray2.put(r14.f76514d, r14);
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
                                                        throw C25701B.m32071a(r14, "Error parsing vorbis codec private");
                                                    }
                                                } catch (ArrayIndexOutOfBoundsException unused3) {
                                                    r14 = 0;
                                                }
                                                break;
                                            case 5:
                                                c10 = 15;
                                                str31 = MimeTypes.AUDIO_MPEG_L2;
                                                iM956A = -1;
                                                i22 = 4096;
                                                listM9119E = null;
                                                str7 = null;
                                                if (r14.f76497P != null) {
                                                    str7 = c0773aM1405a.f2540a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z111 = r14.f76506Y;
                                                if (r14.f76505X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i51113 = (z111 ? 1 : 0) | i23;
                                                aVar = new C25739r.a();
                                                zM32064i = C25700A.m32064i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map7 = f76411p0;
                                                if (zM32064i) {
                                                    aVar.f88864F = r14.f76498Q;
                                                    aVar.f88865G = r14.f76500S;
                                                    aVar.f88866H = iM956A;
                                                } else if (C25700A.m32068m(str31)) {
                                                    if (r14.f76529s == 0) {
                                                        i27 = r14.f76527q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f76524n;
                                                        }
                                                        r14.f76527q = i27;
                                                        i28 = r14.f76528r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f76525o;
                                                        }
                                                        r14.f76528r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f76527q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f76536z) {
                                                        if (r14.f76487F == -1.0f) {
                                                        }
                                                        int i51114 = r14.f76482A;
                                                        int i51115 = r14.f76484C;
                                                        int i51116 = r14.f76483B;
                                                        int i51117 = r14.f76526p;
                                                        c25733l = new C25733l(i51114, i51115, i51116, i51117, i51117, bArr);
                                                    } else {
                                                        c25733l = null;
                                                    }
                                                    str9 = r14.f76510b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f76530t == 0) {
                                                        if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f88900u = r14.f76524n;
                                                    aVar.f88901v = r14.f76525o;
                                                    aVar.f88859A = f10;
                                                    aVar.f88905z = iIntValue;
                                                    aVar.f88860B = r14.f76534x;
                                                    aVar.f88861C = r14.f76535y;
                                                    aVar.f88862D = c25733l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f76510b;
                                                if (str10 != null) {
                                                    aVar.f88881b = r14.f76510b;
                                                }
                                                aVar.f88880a = Integer.toString(i52);
                                                if (r14.f76508a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f88892m = C25700A.m32069n(str11);
                                                aVar.f88893n = C25700A.m32069n(str31);
                                                aVar.f88894o = i22;
                                                aVar.f88883d = r14.f76507Z;
                                                aVar.f88884e = i51113;
                                                aVar.f88896q = listM9119E;
                                                aVar.f88889j = str7;
                                                aVar.f88897r = r14.f76523m;
                                                r14.f76511b0 = aVar.m32158a();
                                                c22913b = c22913b3;
                                                r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                sparseArray2.put(r14.f76514d, r14);
                                                break;
                                            case 6:
                                                c10 = 15;
                                                str31 = MimeTypes.AUDIO_MPEG;
                                                iM956A = -1;
                                                i22 = 4096;
                                                listM9119E = null;
                                                str7 = null;
                                                if (r14.f76497P != null) {
                                                    str7 = c0773aM1405a.f2540a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z112 = r14.f76506Y;
                                                if (r14.f76505X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i51118 = (z112 ? 1 : 0) | i23;
                                                aVar = new C25739r.a();
                                                zM32064i = C25700A.m32064i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map8 = f76411p0;
                                                if (zM32064i) {
                                                    aVar.f88864F = r14.f76498Q;
                                                    aVar.f88865G = r14.f76500S;
                                                    aVar.f88866H = iM956A;
                                                } else if (C25700A.m32068m(str31)) {
                                                    if (r14.f76529s == 0) {
                                                        i27 = r14.f76527q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f76524n;
                                                        }
                                                        r14.f76527q = i27;
                                                        i28 = r14.f76528r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f76525o;
                                                        }
                                                        r14.f76528r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f76527q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f76536z) {
                                                        if (r14.f76487F == -1.0f) {
                                                        }
                                                        int i51119 = r14.f76482A;
                                                        int i511110 = r14.f76484C;
                                                        int i511111 = r14.f76483B;
                                                        int i511112 = r14.f76526p;
                                                        c25733l = new C25733l(i51119, i511110, i511111, i511112, i511112, bArr);
                                                    } else {
                                                        c25733l = null;
                                                    }
                                                    str9 = r14.f76510b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f76530t == 0) {
                                                        if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f88900u = r14.f76524n;
                                                    aVar.f88901v = r14.f76525o;
                                                    aVar.f88859A = f10;
                                                    aVar.f88905z = iIntValue;
                                                    aVar.f88860B = r14.f76534x;
                                                    aVar.f88861C = r14.f76535y;
                                                    aVar.f88862D = c25733l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f76510b;
                                                if (str10 != null) {
                                                    aVar.f88881b = r14.f76510b;
                                                }
                                                aVar.f88880a = Integer.toString(i52);
                                                if (r14.f76508a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f88892m = C25700A.m32069n(str11);
                                                aVar.f88893n = C25700A.m32069n(str31);
                                                aVar.f88894o = i22;
                                                aVar.f88883d = r14.f76507Z;
                                                aVar.f88884e = i51118;
                                                aVar.f88896q = listM9119E;
                                                aVar.f88889j = str7;
                                                aVar.f88897r = r14.f76523m;
                                                r14.f76511b0 = aVar.m32158a();
                                                c22913b = c22913b3;
                                                r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                sparseArray2.put(r14.f76514d, r14);
                                                break;
                                            case 7:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                C0497K c0497k2 = new C0497K(r14.m29252a(r14.f76512c));
                                                try {
                                                    c0497k2.m884O(16);
                                                    long jM899r = c0497k2.m899r();
                                                    if (jM899r == 1482049860) {
                                                        runtimeException = null;
                                                        try {
                                                            pair = new Pair(MimeTypes.VIDEO_DIVX, null);
                                                            str7 = null;
                                                            c11 = 15;
                                                        } catch (ArrayIndexOutOfBoundsException unused4) {
                                                        }
                                                    } else if (jM899r == 859189832) {
                                                        pair = new Pair(MimeTypes.VIDEO_H263, null);
                                                        str7 = null;
                                                        c11 = 15;
                                                    } else {
                                                        if (jM899r == 826496599) {
                                                            int i73 = c0497k2.f1632b + 20;
                                                            byte[] bArr9 = c0497k2.f1631a;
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
                                                                        throw C25701B.m32071a(null, "Failed to find FourCC VC1 initialization data");
                                                                    } catch (ArrayIndexOutOfBoundsException unused5) {
                                                                        runtimeException = null;
                                                                    }
                                                                }
                                                                throw C25701B.m32071a(runtimeException, "Error parsing FourCC private data");
                                                            }
                                                        }
                                                        c11 = 15;
                                                        C0550x.m1062g("Unknown FourCC. Setting mimeType to video/x-unknown");
                                                        str7 = null;
                                                        pair = new Pair(MimeTypes.VIDEO_UNKNOWN, null);
                                                    }
                                                    str31 = (String) pair.first;
                                                    listM9119E = (List) pair.second;
                                                    iM956A = -1;
                                                    i22 = -1;
                                                    if (r14.f76497P != null) {
                                                        str7 = c0773aM1405a.f2540a;
                                                        str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                    }
                                                    boolean z113 = r14.f76506Y;
                                                    if (r14.f76505X) {
                                                        i23 = 2;
                                                    } else {
                                                        i23 = 0;
                                                    }
                                                    int i511113 = (z113 ? 1 : 0) | i23;
                                                    aVar = new C25739r.a();
                                                    zM32064i = C25700A.m32064i(str31);
                                                    str3 = str6;
                                                    Map<String, Integer> map9 = f76411p0;
                                                    if (zM32064i) {
                                                        aVar.f88864F = r14.f76498Q;
                                                        aVar.f88865G = r14.f76500S;
                                                        aVar.f88866H = iM956A;
                                                    } else if (C25700A.m32068m(str31)) {
                                                        if (r14.f76529s == 0) {
                                                            i27 = r14.f76527q;
                                                            i24 = -1;
                                                            if (i27 == -1) {
                                                                i27 = r14.f76524n;
                                                            }
                                                            r14.f76527q = i27;
                                                            i28 = r14.f76528r;
                                                            if (i28 == -1) {
                                                                i28 = r14.f76525o;
                                                            }
                                                            r14.f76528r = i28;
                                                        } else {
                                                            i24 = -1;
                                                        }
                                                        i25 = r14.f76527q;
                                                        if (i25 != i24) {
                                                            f10 = -1.0f;
                                                        } else {
                                                            f10 = -1.0f;
                                                        }
                                                        if (r14.f76536z) {
                                                            if (r14.f76487F == -1.0f) {
                                                            }
                                                            int i511114 = r14.f76482A;
                                                            int i511115 = r14.f76484C;
                                                            int i511116 = r14.f76483B;
                                                            int i511117 = r14.f76526p;
                                                            c25733l = new C25733l(i511114, i511115, i511116, i511117, i511117, bArr);
                                                        } else {
                                                            c25733l = null;
                                                        }
                                                        str9 = r14.f76510b;
                                                        if (str9 == null) {
                                                            iIntValue = -1;
                                                        } else {
                                                            iIntValue = -1;
                                                        }
                                                        if (r14.f76530t == 0) {
                                                            if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                                iIntValue = 0;
                                                            } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                                iIntValue = 90;
                                                            } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                                iIntValue = C13449BR.horizontalMargin;
                                                            } else {
                                                                iIntValue = C13449BR.horizontalMargin;
                                                            }
                                                        }
                                                        aVar.f88900u = r14.f76524n;
                                                        aVar.f88901v = r14.f76525o;
                                                        aVar.f88859A = f10;
                                                        aVar.f88905z = iIntValue;
                                                        aVar.f88860B = r14.f76534x;
                                                        aVar.f88861C = r14.f76535y;
                                                        aVar.f88862D = c25733l;
                                                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                        throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                    }
                                                    str10 = r14.f76510b;
                                                    if (str10 != null) {
                                                        aVar.f88881b = r14.f76510b;
                                                    }
                                                    aVar.f88880a = Integer.toString(i52);
                                                    if (r14.f76508a) {
                                                        str11 = MimeTypes.VIDEO_WEBM;
                                                    } else {
                                                        str11 = "video/x-matroska";
                                                    }
                                                    aVar.f88892m = C25700A.m32069n(str11);
                                                    aVar.f88893n = C25700A.m32069n(str31);
                                                    aVar.f88894o = i22;
                                                    aVar.f88883d = r14.f76507Z;
                                                    aVar.f88884e = i511113;
                                                    aVar.f88896q = listM9119E;
                                                    aVar.f88889j = str7;
                                                    aVar.f88897r = r14.f76523m;
                                                    r14.f76511b0 = aVar.m32158a();
                                                    c22913b = c22913b3;
                                                    r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                    sparseArray2.put(r14.f76514d, r14);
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
                                                System.arraycopy(r14.m29252a(str30), 0, bArr10, 0, 4);
                                                listM9119E = AbstractC6765E.m9119E(bArr10);
                                                str31 = MimeTypes.APPLICATION_DVBSUBS;
                                                iM956A = -1;
                                                i22 = -1;
                                                str7 = null;
                                                if (r14.f76497P != null) {
                                                    str7 = c0773aM1405a.f2540a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z114 = r14.f76506Y;
                                                if (r14.f76505X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i511118 = (z114 ? 1 : 0) | i23;
                                                aVar = new C25739r.a();
                                                zM32064i = C25700A.m32064i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map10 = f76411p0;
                                                if (zM32064i) {
                                                    aVar.f88864F = r14.f76498Q;
                                                    aVar.f88865G = r14.f76500S;
                                                    aVar.f88866H = iM956A;
                                                } else if (C25700A.m32068m(str31)) {
                                                    if (r14.f76529s == 0) {
                                                        i27 = r14.f76527q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f76524n;
                                                        }
                                                        r14.f76527q = i27;
                                                        i28 = r14.f76528r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f76525o;
                                                        }
                                                        r14.f76528r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f76527q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f76536z) {
                                                        if (r14.f76487F == -1.0f) {
                                                        }
                                                        int i511119 = r14.f76482A;
                                                        int i5111110 = r14.f76484C;
                                                        int i5111111 = r14.f76483B;
                                                        int i5111112 = r14.f76526p;
                                                        c25733l = new C25733l(i511119, i5111110, i5111111, i5111112, i5111112, bArr);
                                                    } else {
                                                        c25733l = null;
                                                    }
                                                    str9 = r14.f76510b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f76530t == 0) {
                                                        if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f88900u = r14.f76524n;
                                                    aVar.f88901v = r14.f76525o;
                                                    aVar.f88859A = f10;
                                                    aVar.f88905z = iIntValue;
                                                    aVar.f88860B = r14.f76534x;
                                                    aVar.f88861C = r14.f76535y;
                                                    aVar.f88862D = c25733l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f76510b;
                                                if (str10 != null) {
                                                    aVar.f88881b = r14.f76510b;
                                                }
                                                aVar.f88880a = Integer.toString(i52);
                                                if (r14.f76508a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f88892m = C25700A.m32069n(str11);
                                                aVar.f88893n = C25700A.m32069n(str31);
                                                aVar.f88894o = i22;
                                                aVar.f88883d = r14.f76507Z;
                                                aVar.f88884e = i511118;
                                                aVar.f88896q = listM9119E;
                                                aVar.f88889j = str7;
                                                aVar.f88897r = r14.f76523m;
                                                r14.f76511b0 = aVar.m32158a();
                                                c22913b = c22913b3;
                                                r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                sparseArray2.put(r14.f76514d, r14);
                                                break;
                                            case 10:
                                                C8190d c8190dM10716a = C8190d.m10716a(new C0497K(r14.m29252a(r14.f76512c)));
                                                r14.f76513c0 = c8190dM10716a.f28438b;
                                                list = c8190dM10716a.f28437a;
                                                str31 = MimeTypes.VIDEO_H264;
                                                str8 = c8190dM10716a.f28448l;
                                                str7 = str8;
                                                listM9119E = list;
                                                iM956A = -1;
                                                i22 = -1;
                                                if (r14.f76497P != null) {
                                                    str7 = c0773aM1405a.f2540a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z115 = r14.f76506Y;
                                                if (r14.f76505X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i5111113 = (z115 ? 1 : 0) | i23;
                                                aVar = new C25739r.a();
                                                zM32064i = C25700A.m32064i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map11 = f76411p0;
                                                if (zM32064i) {
                                                    aVar.f88864F = r14.f76498Q;
                                                    aVar.f88865G = r14.f76500S;
                                                    aVar.f88866H = iM956A;
                                                } else if (C25700A.m32068m(str31)) {
                                                    if (r14.f76529s == 0) {
                                                        i27 = r14.f76527q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f76524n;
                                                        }
                                                        r14.f76527q = i27;
                                                        i28 = r14.f76528r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f76525o;
                                                        }
                                                        r14.f76528r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f76527q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f76536z) {
                                                        if (r14.f76487F == -1.0f) {
                                                        }
                                                        int i5111114 = r14.f76482A;
                                                        int i5111115 = r14.f76484C;
                                                        int i5111116 = r14.f76483B;
                                                        int i5111117 = r14.f76526p;
                                                        c25733l = new C25733l(i5111114, i5111115, i5111116, i5111117, i5111117, bArr);
                                                    } else {
                                                        c25733l = null;
                                                    }
                                                    str9 = r14.f76510b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f76530t == 0) {
                                                        if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f88900u = r14.f76524n;
                                                    aVar.f88901v = r14.f76525o;
                                                    aVar.f88859A = f10;
                                                    aVar.f88905z = iIntValue;
                                                    aVar.f88860B = r14.f76534x;
                                                    aVar.f88861C = r14.f76535y;
                                                    aVar.f88862D = c25733l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f76510b;
                                                if (str10 != null) {
                                                    aVar.f88881b = r14.f76510b;
                                                }
                                                aVar.f88880a = Integer.toString(i52);
                                                if (r14.f76508a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f88892m = C25700A.m32069n(str11);
                                                aVar.f88893n = C25700A.m32069n(str31);
                                                aVar.f88894o = i22;
                                                aVar.f88883d = r14.f76507Z;
                                                aVar.f88884e = i5111113;
                                                aVar.f88896q = listM9119E;
                                                aVar.f88889j = str7;
                                                aVar.f88897r = r14.f76523m;
                                                r14.f76511b0 = aVar.m32158a();
                                                c22913b = c22913b3;
                                                r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                sparseArray2.put(r14.f76514d, r14);
                                                break;
                                            case 11:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                listM9119E = AbstractC6765E.m9119E(r14.m29252a(str30));
                                                str31 = MimeTypes.APPLICATION_VOBSUB;
                                                iM956A = -1;
                                                i22 = -1;
                                                str7 = null;
                                                if (r14.f76497P != null) {
                                                    str7 = c0773aM1405a.f2540a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z116 = r14.f76506Y;
                                                if (r14.f76505X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i5111118 = (z116 ? 1 : 0) | i23;
                                                aVar = new C25739r.a();
                                                zM32064i = C25700A.m32064i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map12 = f76411p0;
                                                if (zM32064i) {
                                                    aVar.f88864F = r14.f76498Q;
                                                    aVar.f88865G = r14.f76500S;
                                                    aVar.f88866H = iM956A;
                                                } else if (C25700A.m32068m(str31)) {
                                                    if (r14.f76529s == 0) {
                                                        i27 = r14.f76527q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f76524n;
                                                        }
                                                        r14.f76527q = i27;
                                                        i28 = r14.f76528r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f76525o;
                                                        }
                                                        r14.f76528r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f76527q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f76536z) {
                                                        if (r14.f76487F == -1.0f) {
                                                        }
                                                        int i5111119 = r14.f76482A;
                                                        int i51111110 = r14.f76484C;
                                                        int i51111111 = r14.f76483B;
                                                        int i51111112 = r14.f76526p;
                                                        c25733l = new C25733l(i5111119, i51111110, i51111111, i51111112, i51111112, bArr);
                                                    } else {
                                                        c25733l = null;
                                                    }
                                                    str9 = r14.f76510b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f76530t == 0) {
                                                        if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f88900u = r14.f76524n;
                                                    aVar.f88901v = r14.f76525o;
                                                    aVar.f88859A = f10;
                                                    aVar.f88905z = iIntValue;
                                                    aVar.f88860B = r14.f76534x;
                                                    aVar.f88861C = r14.f76535y;
                                                    aVar.f88862D = c25733l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f76510b;
                                                if (str10 != null) {
                                                    aVar.f88881b = r14.f76510b;
                                                }
                                                aVar.f88880a = Integer.toString(i52);
                                                if (r14.f76508a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f88892m = C25700A.m32069n(str11);
                                                aVar.f88893n = C25700A.m32069n(str31);
                                                aVar.f88894o = i22;
                                                aVar.f88883d = r14.f76507Z;
                                                aVar.f88884e = i5111118;
                                                aVar.f88896q = listM9119E;
                                                aVar.f88889j = str7;
                                                aVar.f88897r = r14.f76523m;
                                                r14.f76511b0 = aVar.m32158a();
                                                c22913b = c22913b3;
                                                r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                sparseArray2.put(r14.f76514d, r14);
                                                break;
                                            case 12:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                str31 = MimeTypes.AUDIO_DTS_HD;
                                                iM956A = -1;
                                                i22 = -1;
                                                listM9119E = null;
                                                str7 = null;
                                                if (r14.f76497P != null) {
                                                    str7 = c0773aM1405a.f2540a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z117 = r14.f76506Y;
                                                if (r14.f76505X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i51111113 = (z117 ? 1 : 0) | i23;
                                                aVar = new C25739r.a();
                                                zM32064i = C25700A.m32064i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map13 = f76411p0;
                                                if (zM32064i) {
                                                    aVar.f88864F = r14.f76498Q;
                                                    aVar.f88865G = r14.f76500S;
                                                    aVar.f88866H = iM956A;
                                                } else if (C25700A.m32068m(str31)) {
                                                    if (r14.f76529s == 0) {
                                                        i27 = r14.f76527q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f76524n;
                                                        }
                                                        r14.f76527q = i27;
                                                        i28 = r14.f76528r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f76525o;
                                                        }
                                                        r14.f76528r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f76527q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f76536z) {
                                                        if (r14.f76487F == -1.0f) {
                                                        }
                                                        int i51111114 = r14.f76482A;
                                                        int i51111115 = r14.f76484C;
                                                        int i51111116 = r14.f76483B;
                                                        int i51111117 = r14.f76526p;
                                                        c25733l = new C25733l(i51111114, i51111115, i51111116, i51111117, i51111117, bArr);
                                                    } else {
                                                        c25733l = null;
                                                    }
                                                    str9 = r14.f76510b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f76530t == 0) {
                                                        if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f88900u = r14.f76524n;
                                                    aVar.f88901v = r14.f76525o;
                                                    aVar.f88859A = f10;
                                                    aVar.f88905z = iIntValue;
                                                    aVar.f88860B = r14.f76534x;
                                                    aVar.f88861C = r14.f76535y;
                                                    aVar.f88862D = c25733l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f76510b;
                                                if (str10 != null) {
                                                    aVar.f88881b = r14.f76510b;
                                                }
                                                aVar.f88880a = Integer.toString(i52);
                                                if (r14.f76508a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f88892m = C25700A.m32069n(str11);
                                                aVar.f88893n = C25700A.m32069n(str31);
                                                aVar.f88894o = i22;
                                                aVar.f88883d = r14.f76507Z;
                                                aVar.f88884e = i51111113;
                                                aVar.f88896q = listM9119E;
                                                aVar.f88889j = str7;
                                                aVar.f88897r = r14.f76523m;
                                                r14.f76511b0 = aVar.m32158a();
                                                c22913b = c22913b3;
                                                r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                sparseArray2.put(r14.f76514d, r14);
                                                break;
                                            case 13:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                List<byte[]> listSingletonList2 = Collections.singletonList(r14.m29252a(str30));
                                                byte[] bArr11 = r14.f76522l;
                                                C8187a.a aVarM10709b = C8187a.m10709b(new C0495I(bArr11, bArr11.length), false);
                                                r14.f76500S = aVarM10709b.f28417a;
                                                r14.f76498Q = aVarM10709b.f28418b;
                                                str31 = MimeTypes.AUDIO_AAC;
                                                String str32 = aVarM10709b.f28419c;
                                                listM9119E = listSingletonList2;
                                                str7 = str32;
                                                iM956A = -1;
                                                i22 = -1;
                                                if (r14.f76497P != null) {
                                                    str7 = c0773aM1405a.f2540a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z118 = r14.f76506Y;
                                                if (r14.f76505X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i51111118 = (z118 ? 1 : 0) | i23;
                                                aVar = new C25739r.a();
                                                zM32064i = C25700A.m32064i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map14 = f76411p0;
                                                if (zM32064i) {
                                                    aVar.f88864F = r14.f76498Q;
                                                    aVar.f88865G = r14.f76500S;
                                                    aVar.f88866H = iM956A;
                                                } else if (C25700A.m32068m(str31)) {
                                                    if (r14.f76529s == 0) {
                                                        i27 = r14.f76527q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f76524n;
                                                        }
                                                        r14.f76527q = i27;
                                                        i28 = r14.f76528r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f76525o;
                                                        }
                                                        r14.f76528r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f76527q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f76536z) {
                                                        if (r14.f76487F == -1.0f) {
                                                        }
                                                        int i51111119 = r14.f76482A;
                                                        int i511111110 = r14.f76484C;
                                                        int i511111111 = r14.f76483B;
                                                        int i511111112 = r14.f76526p;
                                                        c25733l = new C25733l(i51111119, i511111110, i511111111, i511111112, i511111112, bArr);
                                                    } else {
                                                        c25733l = null;
                                                    }
                                                    str9 = r14.f76510b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f76530t == 0) {
                                                        if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f88900u = r14.f76524n;
                                                    aVar.f88901v = r14.f76525o;
                                                    aVar.f88859A = f10;
                                                    aVar.f88905z = iIntValue;
                                                    aVar.f88860B = r14.f76534x;
                                                    aVar.f88861C = r14.f76535y;
                                                    aVar.f88862D = c25733l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f76510b;
                                                if (str10 != null) {
                                                    aVar.f88881b = r14.f76510b;
                                                }
                                                aVar.f88880a = Integer.toString(i52);
                                                if (r14.f76508a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f88892m = C25700A.m32069n(str11);
                                                aVar.f88893n = C25700A.m32069n(str31);
                                                aVar.f88894o = i22;
                                                aVar.f88883d = r14.f76507Z;
                                                aVar.f88884e = i51111118;
                                                aVar.f88896q = listM9119E;
                                                aVar.f88889j = str7;
                                                aVar.f88897r = r14.f76523m;
                                                r14.f76511b0 = aVar.m32158a();
                                                c22913b = c22913b3;
                                                r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                sparseArray2.put(r14.f76514d, r14);
                                                break;
                                            case 14:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                str31 = MimeTypes.AUDIO_AC3;
                                                iM956A = -1;
                                                i22 = -1;
                                                listM9119E = null;
                                                str7 = null;
                                                if (r14.f76497P != null) {
                                                    str7 = c0773aM1405a.f2540a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z119 = r14.f76506Y;
                                                if (r14.f76505X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i511111113 = (z119 ? 1 : 0) | i23;
                                                aVar = new C25739r.a();
                                                zM32064i = C25700A.m32064i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map15 = f76411p0;
                                                if (zM32064i) {
                                                    aVar.f88864F = r14.f76498Q;
                                                    aVar.f88865G = r14.f76500S;
                                                    aVar.f88866H = iM956A;
                                                } else if (C25700A.m32068m(str31)) {
                                                    if (r14.f76529s == 0) {
                                                        i27 = r14.f76527q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f76524n;
                                                        }
                                                        r14.f76527q = i27;
                                                        i28 = r14.f76528r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f76525o;
                                                        }
                                                        r14.f76528r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f76527q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f76536z) {
                                                        if (r14.f76487F == -1.0f) {
                                                        }
                                                        int i511111114 = r14.f76482A;
                                                        int i511111115 = r14.f76484C;
                                                        int i511111116 = r14.f76483B;
                                                        int i511111117 = r14.f76526p;
                                                        c25733l = new C25733l(i511111114, i511111115, i511111116, i511111117, i511111117, bArr);
                                                    } else {
                                                        c25733l = null;
                                                    }
                                                    str9 = r14.f76510b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f76530t == 0) {
                                                        if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f88900u = r14.f76524n;
                                                    aVar.f88901v = r14.f76525o;
                                                    aVar.f88859A = f10;
                                                    aVar.f88905z = iIntValue;
                                                    aVar.f88860B = r14.f76534x;
                                                    aVar.f88861C = r14.f76535y;
                                                    aVar.f88862D = c25733l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f76510b;
                                                if (str10 != null) {
                                                    aVar.f88881b = r14.f76510b;
                                                }
                                                aVar.f88880a = Integer.toString(i52);
                                                if (r14.f76508a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f88892m = C25700A.m32069n(str11);
                                                aVar.f88893n = C25700A.m32069n(str31);
                                                aVar.f88894o = i22;
                                                aVar.f88883d = r14.f76507Z;
                                                aVar.f88884e = i511111113;
                                                aVar.f88896q = listM9119E;
                                                aVar.f88889j = str7;
                                                aVar.f88897r = r14.f76523m;
                                                r14.f76511b0 = aVar.m32158a();
                                                c22913b = c22913b3;
                                                r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                sparseArray2.put(r14.f76514d, r14);
                                                break;
                                            case 15:
                                            case 21:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                r14.f76504W = true;
                                                str31 = MimeTypes.AUDIO_DTS;
                                                iM956A = -1;
                                                i22 = -1;
                                                listM9119E = null;
                                                str7 = null;
                                                if (r14.f76497P != null) {
                                                    str7 = c0773aM1405a.f2540a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z1110 = r14.f76506Y;
                                                if (r14.f76505X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i511111118 = (z1110 ? 1 : 0) | i23;
                                                aVar = new C25739r.a();
                                                zM32064i = C25700A.m32064i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map16 = f76411p0;
                                                if (zM32064i) {
                                                    aVar.f88864F = r14.f76498Q;
                                                    aVar.f88865G = r14.f76500S;
                                                    aVar.f88866H = iM956A;
                                                } else if (C25700A.m32068m(str31)) {
                                                    if (r14.f76529s == 0) {
                                                        i27 = r14.f76527q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f76524n;
                                                        }
                                                        r14.f76527q = i27;
                                                        i28 = r14.f76528r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f76525o;
                                                        }
                                                        r14.f76528r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f76527q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f76536z) {
                                                        if (r14.f76487F == -1.0f) {
                                                        }
                                                        int i511111119 = r14.f76482A;
                                                        int i5111111110 = r14.f76484C;
                                                        int i5111111111 = r14.f76483B;
                                                        int i5111111112 = r14.f76526p;
                                                        c25733l = new C25733l(i511111119, i5111111110, i5111111111, i5111111112, i5111111112, bArr);
                                                    } else {
                                                        c25733l = null;
                                                    }
                                                    str9 = r14.f76510b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f76530t == 0) {
                                                        if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f88900u = r14.f76524n;
                                                    aVar.f88901v = r14.f76525o;
                                                    aVar.f88859A = f10;
                                                    aVar.f88905z = iIntValue;
                                                    aVar.f88860B = r14.f76534x;
                                                    aVar.f88861C = r14.f76535y;
                                                    aVar.f88862D = c25733l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f76510b;
                                                if (str10 != null) {
                                                    aVar.f88881b = r14.f76510b;
                                                }
                                                aVar.f88880a = Integer.toString(i52);
                                                if (r14.f76508a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f88892m = C25700A.m32069n(str11);
                                                aVar.f88893n = C25700A.m32069n(str31);
                                                aVar.f88894o = i22;
                                                aVar.f88883d = r14.f76507Z;
                                                aVar.f88884e = i511111118;
                                                aVar.f88896q = listM9119E;
                                                aVar.f88889j = str7;
                                                aVar.f88897r = r14.f76523m;
                                                r14.f76511b0 = aVar.m32158a();
                                                c22913b = c22913b3;
                                                r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                sparseArray2.put(r14.f76514d, r14);
                                                break;
                                            case 16:
                                                byte[] bArr12 = r14.f76522l;
                                                listM9119E2 = bArr12 == null ? null : AbstractC6765E.m9119E(bArr12);
                                                str31 = MimeTypes.VIDEO_AV1;
                                                listM9119E = listM9119E2;
                                                iM956A = -1;
                                                i22 = -1;
                                                str7 = null;
                                                if (r14.f76497P != null) {
                                                    str7 = c0773aM1405a.f2540a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z1111 = r14.f76506Y;
                                                if (r14.f76505X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i5111111113 = (z1111 ? 1 : 0) | i23;
                                                aVar = new C25739r.a();
                                                zM32064i = C25700A.m32064i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map17 = f76411p0;
                                                if (zM32064i) {
                                                    aVar.f88864F = r14.f76498Q;
                                                    aVar.f88865G = r14.f76500S;
                                                    aVar.f88866H = iM956A;
                                                } else if (C25700A.m32068m(str31)) {
                                                    if (r14.f76529s == 0) {
                                                        i27 = r14.f76527q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f76524n;
                                                        }
                                                        r14.f76527q = i27;
                                                        i28 = r14.f76528r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f76525o;
                                                        }
                                                        r14.f76528r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f76527q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f76536z) {
                                                        if (r14.f76487F == -1.0f) {
                                                        }
                                                        int i5111111114 = r14.f76482A;
                                                        int i5111111115 = r14.f76484C;
                                                        int i5111111116 = r14.f76483B;
                                                        int i5111111117 = r14.f76526p;
                                                        c25733l = new C25733l(i5111111114, i5111111115, i5111111116, i5111111117, i5111111117, bArr);
                                                    } else {
                                                        c25733l = null;
                                                    }
                                                    str9 = r14.f76510b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f76530t == 0) {
                                                        if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f88900u = r14.f76524n;
                                                    aVar.f88901v = r14.f76525o;
                                                    aVar.f88859A = f10;
                                                    aVar.f88905z = iIntValue;
                                                    aVar.f88860B = r14.f76534x;
                                                    aVar.f88861C = r14.f76535y;
                                                    aVar.f88862D = c25733l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f76510b;
                                                if (str10 != null) {
                                                    aVar.f88881b = r14.f76510b;
                                                }
                                                aVar.f88880a = Integer.toString(i52);
                                                if (r14.f76508a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f88892m = C25700A.m32069n(str11);
                                                aVar.f88893n = C25700A.m32069n(str31);
                                                aVar.f88894o = i22;
                                                aVar.f88883d = r14.f76507Z;
                                                aVar.f88884e = i5111111113;
                                                aVar.f88896q = listM9119E;
                                                aVar.f88889j = str7;
                                                aVar.f88897r = r14.f76523m;
                                                r14.f76511b0 = aVar.m32158a();
                                                c22913b = c22913b3;
                                                r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                sparseArray2.put(r14.f76514d, r14);
                                                break;
                                            case 17:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                str31 = MimeTypes.VIDEO_VP8;
                                                iM956A = -1;
                                                i22 = -1;
                                                listM9119E = null;
                                                str7 = null;
                                                if (r14.f76497P != null) {
                                                    str7 = c0773aM1405a.f2540a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z1112 = r14.f76506Y;
                                                if (r14.f76505X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i5111111118 = (z1112 ? 1 : 0) | i23;
                                                aVar = new C25739r.a();
                                                zM32064i = C25700A.m32064i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map18 = f76411p0;
                                                if (zM32064i) {
                                                    aVar.f88864F = r14.f76498Q;
                                                    aVar.f88865G = r14.f76500S;
                                                    aVar.f88866H = iM956A;
                                                } else if (C25700A.m32068m(str31)) {
                                                    if (r14.f76529s == 0) {
                                                        i27 = r14.f76527q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f76524n;
                                                        }
                                                        r14.f76527q = i27;
                                                        i28 = r14.f76528r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f76525o;
                                                        }
                                                        r14.f76528r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f76527q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f76536z) {
                                                        if (r14.f76487F == -1.0f) {
                                                        }
                                                        int i5111111119 = r14.f76482A;
                                                        int i51111111110 = r14.f76484C;
                                                        int i51111111111 = r14.f76483B;
                                                        int i51111111112 = r14.f76526p;
                                                        c25733l = new C25733l(i5111111119, i51111111110, i51111111111, i51111111112, i51111111112, bArr);
                                                    } else {
                                                        c25733l = null;
                                                    }
                                                    str9 = r14.f76510b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f76530t == 0) {
                                                        if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f88900u = r14.f76524n;
                                                    aVar.f88901v = r14.f76525o;
                                                    aVar.f88859A = f10;
                                                    aVar.f88905z = iIntValue;
                                                    aVar.f88860B = r14.f76534x;
                                                    aVar.f88861C = r14.f76535y;
                                                    aVar.f88862D = c25733l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f76510b;
                                                if (str10 != null) {
                                                    aVar.f88881b = r14.f76510b;
                                                }
                                                aVar.f88880a = Integer.toString(i52);
                                                if (r14.f76508a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f88892m = C25700A.m32069n(str11);
                                                aVar.f88893n = C25700A.m32069n(str31);
                                                aVar.f88894o = i22;
                                                aVar.f88883d = r14.f76507Z;
                                                aVar.f88884e = i5111111118;
                                                aVar.f88896q = listM9119E;
                                                aVar.f88889j = str7;
                                                aVar.f88897r = r14.f76523m;
                                                r14.f76511b0 = aVar.m32158a();
                                                c22913b = c22913b3;
                                                r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                sparseArray2.put(r14.f76514d, r14);
                                                break;
                                            case 18:
                                                byte[] bArr13 = r14.f76522l;
                                                listM9119E2 = bArr13 == null ? null : AbstractC6765E.m9119E(bArr13);
                                                str31 = MimeTypes.VIDEO_VP9;
                                                listM9119E = listM9119E2;
                                                iM956A = -1;
                                                i22 = -1;
                                                str7 = null;
                                                if (r14.f76497P != null) {
                                                    str7 = c0773aM1405a.f2540a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z1113 = r14.f76506Y;
                                                if (r14.f76505X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i51111111113 = (z1113 ? 1 : 0) | i23;
                                                aVar = new C25739r.a();
                                                zM32064i = C25700A.m32064i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map19 = f76411p0;
                                                if (zM32064i) {
                                                    aVar.f88864F = r14.f76498Q;
                                                    aVar.f88865G = r14.f76500S;
                                                    aVar.f88866H = iM956A;
                                                } else if (C25700A.m32068m(str31)) {
                                                    if (r14.f76529s == 0) {
                                                        i27 = r14.f76527q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f76524n;
                                                        }
                                                        r14.f76527q = i27;
                                                        i28 = r14.f76528r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f76525o;
                                                        }
                                                        r14.f76528r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f76527q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f76536z) {
                                                        if (r14.f76487F == -1.0f) {
                                                        }
                                                        int i51111111114 = r14.f76482A;
                                                        int i51111111115 = r14.f76484C;
                                                        int i51111111116 = r14.f76483B;
                                                        int i51111111117 = r14.f76526p;
                                                        c25733l = new C25733l(i51111111114, i51111111115, i51111111116, i51111111117, i51111111117, bArr);
                                                    } else {
                                                        c25733l = null;
                                                    }
                                                    str9 = r14.f76510b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f76530t == 0) {
                                                        if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f88900u = r14.f76524n;
                                                    aVar.f88901v = r14.f76525o;
                                                    aVar.f88859A = f10;
                                                    aVar.f88905z = iIntValue;
                                                    aVar.f88860B = r14.f76534x;
                                                    aVar.f88861C = r14.f76535y;
                                                    aVar.f88862D = c25733l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f76510b;
                                                if (str10 != null) {
                                                    aVar.f88881b = r14.f76510b;
                                                }
                                                aVar.f88880a = Integer.toString(i52);
                                                if (r14.f76508a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f88892m = C25700A.m32069n(str11);
                                                aVar.f88893n = C25700A.m32069n(str31);
                                                aVar.f88894o = i22;
                                                aVar.f88883d = r14.f76507Z;
                                                aVar.f88884e = i51111111113;
                                                aVar.f88896q = listM9119E;
                                                aVar.f88889j = str7;
                                                aVar.f88897r = r14.f76523m;
                                                r14.f76511b0 = aVar.m32158a();
                                                c22913b = c22913b3;
                                                r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                sparseArray2.put(r14.f76514d, r14);
                                                break;
                                            case 19:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                str31 = MimeTypes.APPLICATION_PGS;
                                                iM956A = -1;
                                                i22 = -1;
                                                listM9119E = null;
                                                str7 = null;
                                                if (r14.f76497P != null) {
                                                    str7 = c0773aM1405a.f2540a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z1114 = r14.f76506Y;
                                                if (r14.f76505X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i51111111118 = (z1114 ? 1 : 0) | i23;
                                                aVar = new C25739r.a();
                                                zM32064i = C25700A.m32064i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map110 = f76411p0;
                                                if (zM32064i) {
                                                    aVar.f88864F = r14.f76498Q;
                                                    aVar.f88865G = r14.f76500S;
                                                    aVar.f88866H = iM956A;
                                                } else if (C25700A.m32068m(str31)) {
                                                    if (r14.f76529s == 0) {
                                                        i27 = r14.f76527q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f76524n;
                                                        }
                                                        r14.f76527q = i27;
                                                        i28 = r14.f76528r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f76525o;
                                                        }
                                                        r14.f76528r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f76527q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f76536z) {
                                                        if (r14.f76487F == -1.0f) {
                                                        }
                                                        int i51111111119 = r14.f76482A;
                                                        int i511111111110 = r14.f76484C;
                                                        int i511111111111 = r14.f76483B;
                                                        int i511111111112 = r14.f76526p;
                                                        c25733l = new C25733l(i51111111119, i511111111110, i511111111111, i511111111112, i511111111112, bArr);
                                                    } else {
                                                        c25733l = null;
                                                    }
                                                    str9 = r14.f76510b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f76530t == 0) {
                                                        if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f88900u = r14.f76524n;
                                                    aVar.f88901v = r14.f76525o;
                                                    aVar.f88859A = f10;
                                                    aVar.f88905z = iIntValue;
                                                    aVar.f88860B = r14.f76534x;
                                                    aVar.f88861C = r14.f76535y;
                                                    aVar.f88862D = c25733l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f76510b;
                                                if (str10 != null) {
                                                    aVar.f88881b = r14.f76510b;
                                                }
                                                aVar.f88880a = Integer.toString(i52);
                                                if (r14.f76508a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f88892m = C25700A.m32069n(str11);
                                                aVar.f88893n = C25700A.m32069n(str31);
                                                aVar.f88894o = i22;
                                                aVar.f88883d = r14.f76507Z;
                                                aVar.f88884e = i51111111118;
                                                aVar.f88896q = listM9119E;
                                                aVar.f88889j = str7;
                                                aVar.f88897r = r14.f76523m;
                                                r14.f76511b0 = aVar.m32158a();
                                                c22913b = c22913b3;
                                                r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                sparseArray2.put(r14.f76514d, r14);
                                                break;
                                            case 20:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                iM956A = -1;
                                                i22 = -1;
                                                listM9119E = null;
                                                str7 = null;
                                                if (r14.f76497P != null) {
                                                    str7 = c0773aM1405a.f2540a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z1115 = r14.f76506Y;
                                                if (r14.f76505X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i511111111113 = (z1115 ? 1 : 0) | i23;
                                                aVar = new C25739r.a();
                                                zM32064i = C25700A.m32064i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map111 = f76411p0;
                                                if (zM32064i) {
                                                    aVar.f88864F = r14.f76498Q;
                                                    aVar.f88865G = r14.f76500S;
                                                    aVar.f88866H = iM956A;
                                                } else if (C25700A.m32068m(str31)) {
                                                    if (r14.f76529s == 0) {
                                                        i27 = r14.f76527q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f76524n;
                                                        }
                                                        r14.f76527q = i27;
                                                        i28 = r14.f76528r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f76525o;
                                                        }
                                                        r14.f76528r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f76527q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f76536z) {
                                                        if (r14.f76487F == -1.0f) {
                                                        }
                                                        int i511111111114 = r14.f76482A;
                                                        int i511111111115 = r14.f76484C;
                                                        int i511111111116 = r14.f76483B;
                                                        int i511111111117 = r14.f76526p;
                                                        c25733l = new C25733l(i511111111114, i511111111115, i511111111116, i511111111117, i511111111117, bArr);
                                                    } else {
                                                        c25733l = null;
                                                    }
                                                    str9 = r14.f76510b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f76530t == 0) {
                                                        if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f88900u = r14.f76524n;
                                                    aVar.f88901v = r14.f76525o;
                                                    aVar.f88859A = f10;
                                                    aVar.f88905z = iIntValue;
                                                    aVar.f88860B = r14.f76534x;
                                                    aVar.f88861C = r14.f76535y;
                                                    aVar.f88862D = c25733l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f76510b;
                                                if (str10 != null) {
                                                    aVar.f88881b = r14.f76510b;
                                                }
                                                aVar.f88880a = Integer.toString(i52);
                                                if (r14.f76508a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f88892m = C25700A.m32069n(str11);
                                                aVar.f88893n = C25700A.m32069n(str31);
                                                aVar.f88894o = i22;
                                                aVar.f88883d = r14.f76507Z;
                                                aVar.f88884e = i511111111113;
                                                aVar.f88896q = listM9119E;
                                                aVar.f88889j = str7;
                                                aVar.f88897r = r14.f76523m;
                                                r14.f76511b0 = aVar.m32158a();
                                                c22913b = c22913b3;
                                                r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                sparseArray2.put(r14.f76514d, r14);
                                                break;
                                            case 22:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                if (r14.f76499R == 32) {
                                                    str31 = MimeTypes.AUDIO_RAW;
                                                    iM956A = 4;
                                                } else {
                                                    C0550x.m1062g("Unsupported floating point PCM bit depth: " + r14.f76499R + ". Setting mimeType to audio/x-unknown");
                                                    str31 = MimeTypes.AUDIO_UNKNOWN;
                                                    iM956A = -1;
                                                }
                                                i22 = -1;
                                                listM9119E = null;
                                                str7 = null;
                                                if (r14.f76497P != null) {
                                                    str7 = c0773aM1405a.f2540a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z1116 = r14.f76506Y;
                                                if (r14.f76505X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i511111111118 = (z1116 ? 1 : 0) | i23;
                                                aVar = new C25739r.a();
                                                zM32064i = C25700A.m32064i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map112 = f76411p0;
                                                if (zM32064i) {
                                                    aVar.f88864F = r14.f76498Q;
                                                    aVar.f88865G = r14.f76500S;
                                                    aVar.f88866H = iM956A;
                                                } else if (C25700A.m32068m(str31)) {
                                                    if (r14.f76529s == 0) {
                                                        i27 = r14.f76527q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f76524n;
                                                        }
                                                        r14.f76527q = i27;
                                                        i28 = r14.f76528r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f76525o;
                                                        }
                                                        r14.f76528r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f76527q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f76536z) {
                                                        if (r14.f76487F == -1.0f) {
                                                        }
                                                        int i511111111119 = r14.f76482A;
                                                        int i5111111111110 = r14.f76484C;
                                                        int i5111111111111 = r14.f76483B;
                                                        int i5111111111112 = r14.f76526p;
                                                        c25733l = new C25733l(i511111111119, i5111111111110, i5111111111111, i5111111111112, i5111111111112, bArr);
                                                    } else {
                                                        c25733l = null;
                                                    }
                                                    str9 = r14.f76510b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f76530t == 0) {
                                                        if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f88900u = r14.f76524n;
                                                    aVar.f88901v = r14.f76525o;
                                                    aVar.f88859A = f10;
                                                    aVar.f88905z = iIntValue;
                                                    aVar.f88860B = r14.f76534x;
                                                    aVar.f88861C = r14.f76535y;
                                                    aVar.f88862D = c25733l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f76510b;
                                                if (str10 != null) {
                                                    aVar.f88881b = r14.f76510b;
                                                }
                                                aVar.f88880a = Integer.toString(i52);
                                                if (r14.f76508a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f88892m = C25700A.m32069n(str11);
                                                aVar.f88893n = C25700A.m32069n(str31);
                                                aVar.f88894o = i22;
                                                aVar.f88883d = r14.f76507Z;
                                                aVar.f88884e = i511111111118;
                                                aVar.f88896q = listM9119E;
                                                aVar.f88889j = str7;
                                                aVar.f88897r = r14.f76523m;
                                                r14.f76511b0 = aVar.m32158a();
                                                c22913b = c22913b3;
                                                r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                sparseArray2.put(r14.f76514d, r14);
                                                break;
                                            case 23:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                int i74 = r14.f76499R;
                                                if (i74 == i30) {
                                                    str31 = MimeTypes.AUDIO_RAW;
                                                    iM956A = 3;
                                                } else {
                                                    if (i74 == 16) {
                                                        iM956A = 268435456;
                                                    } else if (i74 == 24) {
                                                        iM956A = 1342177280;
                                                    } else if (i74 == 32) {
                                                        iM956A = 1610612736;
                                                    } else {
                                                        C0550x.m1062g("Unsupported big endian PCM bit depth: " + r14.f76499R + ". Setting mimeType to audio/x-unknown");
                                                        str31 = MimeTypes.AUDIO_UNKNOWN;
                                                        iM956A = -1;
                                                    }
                                                    str31 = MimeTypes.AUDIO_RAW;
                                                }
                                                i22 = -1;
                                                listM9119E = null;
                                                str7 = null;
                                                if (r14.f76497P != null) {
                                                    str7 = c0773aM1405a.f2540a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z1117 = r14.f76506Y;
                                                if (r14.f76505X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i5111111111113 = (z1117 ? 1 : 0) | i23;
                                                aVar = new C25739r.a();
                                                zM32064i = C25700A.m32064i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map113 = f76411p0;
                                                if (zM32064i) {
                                                    aVar.f88864F = r14.f76498Q;
                                                    aVar.f88865G = r14.f76500S;
                                                    aVar.f88866H = iM956A;
                                                } else if (C25700A.m32068m(str31)) {
                                                    if (r14.f76529s == 0) {
                                                        i27 = r14.f76527q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f76524n;
                                                        }
                                                        r14.f76527q = i27;
                                                        i28 = r14.f76528r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f76525o;
                                                        }
                                                        r14.f76528r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f76527q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f76536z) {
                                                        if (r14.f76487F == -1.0f) {
                                                        }
                                                        int i5111111111114 = r14.f76482A;
                                                        int i5111111111115 = r14.f76484C;
                                                        int i5111111111116 = r14.f76483B;
                                                        int i5111111111117 = r14.f76526p;
                                                        c25733l = new C25733l(i5111111111114, i5111111111115, i5111111111116, i5111111111117, i5111111111117, bArr);
                                                    } else {
                                                        c25733l = null;
                                                    }
                                                    str9 = r14.f76510b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f76530t == 0) {
                                                        if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f88900u = r14.f76524n;
                                                    aVar.f88901v = r14.f76525o;
                                                    aVar.f88859A = f10;
                                                    aVar.f88905z = iIntValue;
                                                    aVar.f88860B = r14.f76534x;
                                                    aVar.f88861C = r14.f76535y;
                                                    aVar.f88862D = c25733l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f76510b;
                                                if (str10 != null) {
                                                    aVar.f88881b = r14.f76510b;
                                                }
                                                aVar.f88880a = Integer.toString(i52);
                                                if (r14.f76508a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f88892m = C25700A.m32069n(str11);
                                                aVar.f88893n = C25700A.m32069n(str31);
                                                aVar.f88894o = i22;
                                                aVar.f88883d = r14.f76507Z;
                                                aVar.f88884e = i5111111111113;
                                                aVar.f88896q = listM9119E;
                                                aVar.f88889j = str7;
                                                aVar.f88897r = r14.f76523m;
                                                r14.f76511b0 = aVar.m32158a();
                                                c22913b = c22913b3;
                                                r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                sparseArray2.put(r14.f76514d, r14);
                                                break;
                                            case 24:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                int i75 = r14.f76499R;
                                                int i76 = C0519d0.f1713a;
                                                iM956A = C0519d0.m956A(i75, ByteOrder.LITTLE_ENDIAN);
                                                if (iM956A == 0) {
                                                    C0550x.m1062g("Unsupported little endian PCM bit depth: " + r14.f76499R + ". Setting mimeType to audio/x-unknown");
                                                    str31 = MimeTypes.AUDIO_UNKNOWN;
                                                    iM956A = -1;
                                                } else {
                                                    str31 = MimeTypes.AUDIO_RAW;
                                                }
                                                i22 = -1;
                                                listM9119E = null;
                                                str7 = null;
                                                if (r14.f76497P != null) {
                                                    str7 = c0773aM1405a.f2540a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z1118 = r14.f76506Y;
                                                if (r14.f76505X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i5111111111118 = (z1118 ? 1 : 0) | i23;
                                                aVar = new C25739r.a();
                                                zM32064i = C25700A.m32064i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map114 = f76411p0;
                                                if (zM32064i) {
                                                    aVar.f88864F = r14.f76498Q;
                                                    aVar.f88865G = r14.f76500S;
                                                    aVar.f88866H = iM956A;
                                                } else if (C25700A.m32068m(str31)) {
                                                    if (r14.f76529s == 0) {
                                                        i27 = r14.f76527q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f76524n;
                                                        }
                                                        r14.f76527q = i27;
                                                        i28 = r14.f76528r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f76525o;
                                                        }
                                                        r14.f76528r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f76527q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f76536z) {
                                                        if (r14.f76487F == -1.0f) {
                                                        }
                                                        int i5111111111119 = r14.f76482A;
                                                        int i51111111111110 = r14.f76484C;
                                                        int i51111111111111 = r14.f76483B;
                                                        int i51111111111112 = r14.f76526p;
                                                        c25733l = new C25733l(i5111111111119, i51111111111110, i51111111111111, i51111111111112, i51111111111112, bArr);
                                                    } else {
                                                        c25733l = null;
                                                    }
                                                    str9 = r14.f76510b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f76530t == 0) {
                                                        if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f88900u = r14.f76524n;
                                                    aVar.f88901v = r14.f76525o;
                                                    aVar.f88859A = f10;
                                                    aVar.f88905z = iIntValue;
                                                    aVar.f88860B = r14.f76534x;
                                                    aVar.f88861C = r14.f76535y;
                                                    aVar.f88862D = c25733l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f76510b;
                                                if (str10 != null) {
                                                    aVar.f88881b = r14.f76510b;
                                                }
                                                aVar.f88880a = Integer.toString(i52);
                                                if (r14.f76508a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f88892m = C25700A.m32069n(str11);
                                                aVar.f88893n = C25700A.m32069n(str31);
                                                aVar.f88894o = i22;
                                                aVar.f88883d = r14.f76507Z;
                                                aVar.f88884e = i5111111111118;
                                                aVar.f88896q = listM9119E;
                                                aVar.f88889j = str7;
                                                aVar.f88897r = r14.f76523m;
                                                r14.f76511b0 = aVar.m32158a();
                                                c22913b = c22913b3;
                                                r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                sparseArray2.put(r14.f76514d, r14);
                                                break;
                                            case 25:
                                            case 26:
                                                listM9119E2 = AbstractC6765E.m9120F(f76407l0, r14.m29252a(str30));
                                                str31 = MimeTypes.TEXT_SSA;
                                                listM9119E = listM9119E2;
                                                iM956A = -1;
                                                i22 = -1;
                                                str7 = null;
                                                if (r14.f76497P != null) {
                                                    str7 = c0773aM1405a.f2540a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z1119 = r14.f76506Y;
                                                if (r14.f76505X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i51111111111113 = (z1119 ? 1 : 0) | i23;
                                                aVar = new C25739r.a();
                                                zM32064i = C25700A.m32064i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map115 = f76411p0;
                                                if (zM32064i) {
                                                    aVar.f88864F = r14.f76498Q;
                                                    aVar.f88865G = r14.f76500S;
                                                    aVar.f88866H = iM956A;
                                                } else if (C25700A.m32068m(str31)) {
                                                    if (r14.f76529s == 0) {
                                                        i27 = r14.f76527q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f76524n;
                                                        }
                                                        r14.f76527q = i27;
                                                        i28 = r14.f76528r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f76525o;
                                                        }
                                                        r14.f76528r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f76527q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f76536z) {
                                                        if (r14.f76487F == -1.0f) {
                                                        }
                                                        int i51111111111114 = r14.f76482A;
                                                        int i51111111111115 = r14.f76484C;
                                                        int i51111111111116 = r14.f76483B;
                                                        int i51111111111117 = r14.f76526p;
                                                        c25733l = new C25733l(i51111111111114, i51111111111115, i51111111111116, i51111111111117, i51111111111117, bArr);
                                                    } else {
                                                        c25733l = null;
                                                    }
                                                    str9 = r14.f76510b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f76530t == 0) {
                                                        if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f88900u = r14.f76524n;
                                                    aVar.f88901v = r14.f76525o;
                                                    aVar.f88859A = f10;
                                                    aVar.f88905z = iIntValue;
                                                    aVar.f88860B = r14.f76534x;
                                                    aVar.f88861C = r14.f76535y;
                                                    aVar.f88862D = c25733l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f76510b;
                                                if (str10 != null) {
                                                    aVar.f88881b = r14.f76510b;
                                                }
                                                aVar.f88880a = Integer.toString(i52);
                                                if (r14.f76508a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f88892m = C25700A.m32069n(str11);
                                                aVar.f88893n = C25700A.m32069n(str31);
                                                aVar.f88894o = i22;
                                                aVar.f88883d = r14.f76507Z;
                                                aVar.f88884e = i51111111111113;
                                                aVar.f88896q = listM9119E;
                                                aVar.f88889j = str7;
                                                aVar.f88897r = r14.f76523m;
                                                r14.f76511b0 = aVar.m32158a();
                                                c22913b = c22913b3;
                                                r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                sparseArray2.put(r14.f76514d, r14);
                                                break;
                                            case 27:
                                                C8171A c8171aM10692a = C8171A.m10692a(new C0497K(r14.m29252a(r14.f76512c)), false, null);
                                                r14.f76513c0 = c8171aM10692a.f28338b;
                                                str31 = MimeTypes.VIDEO_H265;
                                                list = c8171aM10692a.f28337a;
                                                str8 = c8171aM10692a.f28350n;
                                                str7 = str8;
                                                listM9119E = list;
                                                iM956A = -1;
                                                i22 = -1;
                                                if (r14.f76497P != null) {
                                                    str7 = c0773aM1405a.f2540a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z11110 = r14.f76506Y;
                                                if (r14.f76505X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i51111111111118 = (z11110 ? 1 : 0) | i23;
                                                aVar = new C25739r.a();
                                                zM32064i = C25700A.m32064i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map116 = f76411p0;
                                                if (zM32064i) {
                                                    aVar.f88864F = r14.f76498Q;
                                                    aVar.f88865G = r14.f76500S;
                                                    aVar.f88866H = iM956A;
                                                } else if (C25700A.m32068m(str31)) {
                                                    if (r14.f76529s == 0) {
                                                        i27 = r14.f76527q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f76524n;
                                                        }
                                                        r14.f76527q = i27;
                                                        i28 = r14.f76528r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f76525o;
                                                        }
                                                        r14.f76528r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f76527q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f76536z) {
                                                        if (r14.f76487F == -1.0f) {
                                                        }
                                                        int i51111111111119 = r14.f76482A;
                                                        int i511111111111110 = r14.f76484C;
                                                        int i511111111111111 = r14.f76483B;
                                                        int i511111111111112 = r14.f76526p;
                                                        c25733l = new C25733l(i51111111111119, i511111111111110, i511111111111111, i511111111111112, i511111111111112, bArr);
                                                    } else {
                                                        c25733l = null;
                                                    }
                                                    str9 = r14.f76510b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f76530t == 0) {
                                                        if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f88900u = r14.f76524n;
                                                    aVar.f88901v = r14.f76525o;
                                                    aVar.f88859A = f10;
                                                    aVar.f88905z = iIntValue;
                                                    aVar.f88860B = r14.f76534x;
                                                    aVar.f88861C = r14.f76535y;
                                                    aVar.f88862D = c25733l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f76510b;
                                                if (str10 != null) {
                                                    aVar.f88881b = r14.f76510b;
                                                }
                                                aVar.f88880a = Integer.toString(i52);
                                                if (r14.f76508a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f88892m = C25700A.m32069n(str11);
                                                aVar.f88893n = C25700A.m32069n(str31);
                                                aVar.f88894o = i22;
                                                aVar.f88883d = r14.f76507Z;
                                                aVar.f88884e = i51111111111118;
                                                aVar.f88896q = listM9119E;
                                                aVar.f88889j = str7;
                                                aVar.f88897r = r14.f76523m;
                                                r14.f76511b0 = aVar.m32158a();
                                                c22913b = c22913b3;
                                                r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                sparseArray2.put(r14.f76514d, r14);
                                                break;
                                            case 28:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                str31 = MimeTypes.TEXT_VTT;
                                                iM956A = -1;
                                                i22 = -1;
                                                listM9119E = null;
                                                str7 = null;
                                                if (r14.f76497P != null) {
                                                    str7 = c0773aM1405a.f2540a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z11111 = r14.f76506Y;
                                                if (r14.f76505X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i511111111111113 = (z11111 ? 1 : 0) | i23;
                                                aVar = new C25739r.a();
                                                zM32064i = C25700A.m32064i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map117 = f76411p0;
                                                if (zM32064i) {
                                                    aVar.f88864F = r14.f76498Q;
                                                    aVar.f88865G = r14.f76500S;
                                                    aVar.f88866H = iM956A;
                                                } else if (C25700A.m32068m(str31)) {
                                                    if (r14.f76529s == 0) {
                                                        i27 = r14.f76527q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f76524n;
                                                        }
                                                        r14.f76527q = i27;
                                                        i28 = r14.f76528r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f76525o;
                                                        }
                                                        r14.f76528r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f76527q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f76536z) {
                                                        if (r14.f76487F == -1.0f) {
                                                        }
                                                        int i511111111111114 = r14.f76482A;
                                                        int i511111111111115 = r14.f76484C;
                                                        int i511111111111116 = r14.f76483B;
                                                        int i511111111111117 = r14.f76526p;
                                                        c25733l = new C25733l(i511111111111114, i511111111111115, i511111111111116, i511111111111117, i511111111111117, bArr);
                                                    } else {
                                                        c25733l = null;
                                                    }
                                                    str9 = r14.f76510b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f76530t == 0) {
                                                        if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f88900u = r14.f76524n;
                                                    aVar.f88901v = r14.f76525o;
                                                    aVar.f88859A = f10;
                                                    aVar.f88905z = iIntValue;
                                                    aVar.f88860B = r14.f76534x;
                                                    aVar.f88861C = r14.f76535y;
                                                    aVar.f88862D = c25733l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f76510b;
                                                if (str10 != null) {
                                                    aVar.f88881b = r14.f76510b;
                                                }
                                                aVar.f88880a = Integer.toString(i52);
                                                if (r14.f76508a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f88892m = C25700A.m32069n(str11);
                                                aVar.f88893n = C25700A.m32069n(str31);
                                                aVar.f88894o = i22;
                                                aVar.f88883d = r14.f76507Z;
                                                aVar.f88884e = i511111111111113;
                                                aVar.f88896q = listM9119E;
                                                aVar.f88889j = str7;
                                                aVar.f88897r = r14.f76523m;
                                                r14.f76511b0 = aVar.m32158a();
                                                c22913b = c22913b3;
                                                r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                sparseArray2.put(r14.f76514d, r14);
                                                break;
                                            case 29:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                str31 = MimeTypes.APPLICATION_SUBRIP;
                                                iM956A = -1;
                                                i22 = -1;
                                                listM9119E = null;
                                                str7 = null;
                                                if (r14.f76497P != null) {
                                                    str7 = c0773aM1405a.f2540a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z11112 = r14.f76506Y;
                                                if (r14.f76505X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i511111111111118 = (z11112 ? 1 : 0) | i23;
                                                aVar = new C25739r.a();
                                                zM32064i = C25700A.m32064i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map118 = f76411p0;
                                                if (zM32064i) {
                                                    aVar.f88864F = r14.f76498Q;
                                                    aVar.f88865G = r14.f76500S;
                                                    aVar.f88866H = iM956A;
                                                } else if (C25700A.m32068m(str31)) {
                                                    if (r14.f76529s == 0) {
                                                        i27 = r14.f76527q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f76524n;
                                                        }
                                                        r14.f76527q = i27;
                                                        i28 = r14.f76528r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f76525o;
                                                        }
                                                        r14.f76528r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f76527q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f76536z) {
                                                        if (r14.f76487F == -1.0f) {
                                                        }
                                                        int i511111111111119 = r14.f76482A;
                                                        int i5111111111111110 = r14.f76484C;
                                                        int i5111111111111111 = r14.f76483B;
                                                        int i5111111111111112 = r14.f76526p;
                                                        c25733l = new C25733l(i511111111111119, i5111111111111110, i5111111111111111, i5111111111111112, i5111111111111112, bArr);
                                                    } else {
                                                        c25733l = null;
                                                    }
                                                    str9 = r14.f76510b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f76530t == 0) {
                                                        if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f88900u = r14.f76524n;
                                                    aVar.f88901v = r14.f76525o;
                                                    aVar.f88859A = f10;
                                                    aVar.f88905z = iIntValue;
                                                    aVar.f88860B = r14.f76534x;
                                                    aVar.f88861C = r14.f76535y;
                                                    aVar.f88862D = c25733l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f76510b;
                                                if (str10 != null) {
                                                    aVar.f88881b = r14.f76510b;
                                                }
                                                aVar.f88880a = Integer.toString(i52);
                                                if (r14.f76508a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f88892m = C25700A.m32069n(str11);
                                                aVar.f88893n = C25700A.m32069n(str31);
                                                aVar.f88894o = i22;
                                                aVar.f88883d = r14.f76507Z;
                                                aVar.f88884e = i511111111111118;
                                                aVar.f88896q = listM9119E;
                                                aVar.f88889j = str7;
                                                aVar.f88897r = r14.f76523m;
                                                r14.f76511b0 = aVar.m32158a();
                                                c22913b = c22913b3;
                                                r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                sparseArray2.put(r14.f76514d, r14);
                                                break;
                                            case 30:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                str31 = MimeTypes.VIDEO_MPEG2;
                                                iM956A = -1;
                                                i22 = -1;
                                                listM9119E = null;
                                                str7 = null;
                                                if (r14.f76497P != null) {
                                                    str7 = c0773aM1405a.f2540a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z11113 = r14.f76506Y;
                                                if (r14.f76505X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i5111111111111113 = (z11113 ? 1 : 0) | i23;
                                                aVar = new C25739r.a();
                                                zM32064i = C25700A.m32064i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map119 = f76411p0;
                                                if (zM32064i) {
                                                    aVar.f88864F = r14.f76498Q;
                                                    aVar.f88865G = r14.f76500S;
                                                    aVar.f88866H = iM956A;
                                                } else if (C25700A.m32068m(str31)) {
                                                    if (r14.f76529s == 0) {
                                                        i27 = r14.f76527q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f76524n;
                                                        }
                                                        r14.f76527q = i27;
                                                        i28 = r14.f76528r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f76525o;
                                                        }
                                                        r14.f76528r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f76527q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f76536z) {
                                                        if (r14.f76487F == -1.0f) {
                                                        }
                                                        int i5111111111111114 = r14.f76482A;
                                                        int i5111111111111115 = r14.f76484C;
                                                        int i5111111111111116 = r14.f76483B;
                                                        int i5111111111111117 = r14.f76526p;
                                                        c25733l = new C25733l(i5111111111111114, i5111111111111115, i5111111111111116, i5111111111111117, i5111111111111117, bArr);
                                                    } else {
                                                        c25733l = null;
                                                    }
                                                    str9 = r14.f76510b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f76530t == 0) {
                                                        if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f88900u = r14.f76524n;
                                                    aVar.f88901v = r14.f76525o;
                                                    aVar.f88859A = f10;
                                                    aVar.f88905z = iIntValue;
                                                    aVar.f88860B = r14.f76534x;
                                                    aVar.f88861C = r14.f76535y;
                                                    aVar.f88862D = c25733l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f76510b;
                                                if (str10 != null) {
                                                    aVar.f88881b = r14.f76510b;
                                                }
                                                aVar.f88880a = Integer.toString(i52);
                                                if (r14.f76508a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f88892m = C25700A.m32069n(str11);
                                                aVar.f88893n = C25700A.m32069n(str31);
                                                aVar.f88894o = i22;
                                                aVar.f88883d = r14.f76507Z;
                                                aVar.f88884e = i5111111111111113;
                                                aVar.f88896q = listM9119E;
                                                aVar.f88889j = str7;
                                                aVar.f88897r = r14.f76523m;
                                                r14.f76511b0 = aVar.m32158a();
                                                c22913b = c22913b3;
                                                r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                sparseArray2.put(r14.f76514d, r14);
                                                break;
                                            case 31:
                                                str18 = str18;
                                                str19 = str19;
                                                str2 = str2;
                                                str6 = str6;
                                                str31 = MimeTypes.AUDIO_E_AC3;
                                                iM956A = -1;
                                                i22 = -1;
                                                listM9119E = null;
                                                str7 = null;
                                                if (r14.f76497P != null) {
                                                    str7 = c0773aM1405a.f2540a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z11114 = r14.f76506Y;
                                                if (r14.f76505X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i5111111111111118 = (z11114 ? 1 : 0) | i23;
                                                aVar = new C25739r.a();
                                                zM32064i = C25700A.m32064i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map1110 = f76411p0;
                                                if (zM32064i) {
                                                    aVar.f88864F = r14.f76498Q;
                                                    aVar.f88865G = r14.f76500S;
                                                    aVar.f88866H = iM956A;
                                                } else if (C25700A.m32068m(str31)) {
                                                    if (r14.f76529s == 0) {
                                                        i27 = r14.f76527q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f76524n;
                                                        }
                                                        r14.f76527q = i27;
                                                        i28 = r14.f76528r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f76525o;
                                                        }
                                                        r14.f76528r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f76527q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f76536z) {
                                                        if (r14.f76487F == -1.0f) {
                                                        }
                                                        int i5111111111111119 = r14.f76482A;
                                                        int i51111111111111110 = r14.f76484C;
                                                        int i51111111111111111 = r14.f76483B;
                                                        int i51111111111111112 = r14.f76526p;
                                                        c25733l = new C25733l(i5111111111111119, i51111111111111110, i51111111111111111, i51111111111111112, i51111111111111112, bArr);
                                                    } else {
                                                        c25733l = null;
                                                    }
                                                    str9 = r14.f76510b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f76530t == 0) {
                                                        if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f88900u = r14.f76524n;
                                                    aVar.f88901v = r14.f76525o;
                                                    aVar.f88859A = f10;
                                                    aVar.f88905z = iIntValue;
                                                    aVar.f88860B = r14.f76534x;
                                                    aVar.f88861C = r14.f76535y;
                                                    aVar.f88862D = c25733l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f76510b;
                                                if (str10 != null) {
                                                    aVar.f88881b = r14.f76510b;
                                                }
                                                aVar.f88880a = Integer.toString(i52);
                                                if (r14.f76508a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f88892m = C25700A.m32069n(str11);
                                                aVar.f88893n = C25700A.m32069n(str31);
                                                aVar.f88894o = i22;
                                                aVar.f88883d = r14.f76507Z;
                                                aVar.f88884e = i5111111111111118;
                                                aVar.f88896q = listM9119E;
                                                aVar.f88889j = str7;
                                                aVar.f88897r = r14.f76523m;
                                                r14.f76511b0 = aVar.m32158a();
                                                c22913b = c22913b3;
                                                r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                sparseArray2.put(r14.f76514d, r14);
                                                break;
                                            case 32:
                                                listM9119E2 = Collections.singletonList(r14.m29252a(str30));
                                                str31 = MimeTypes.AUDIO_FLAC;
                                                listM9119E = listM9119E2;
                                                iM956A = -1;
                                                i22 = -1;
                                                str7 = null;
                                                if (r14.f76497P != null) {
                                                    str7 = c0773aM1405a.f2540a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z11115 = r14.f76506Y;
                                                if (r14.f76505X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i51111111111111113 = (z11115 ? 1 : 0) | i23;
                                                aVar = new C25739r.a();
                                                zM32064i = C25700A.m32064i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map1111 = f76411p0;
                                                if (zM32064i) {
                                                    aVar.f88864F = r14.f76498Q;
                                                    aVar.f88865G = r14.f76500S;
                                                    aVar.f88866H = iM956A;
                                                } else if (C25700A.m32068m(str31)) {
                                                    if (r14.f76529s == 0) {
                                                        i27 = r14.f76527q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f76524n;
                                                        }
                                                        r14.f76527q = i27;
                                                        i28 = r14.f76528r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f76525o;
                                                        }
                                                        r14.f76528r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f76527q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f76536z) {
                                                        if (r14.f76487F == -1.0f) {
                                                        }
                                                        int i51111111111111114 = r14.f76482A;
                                                        int i51111111111111115 = r14.f76484C;
                                                        int i51111111111111116 = r14.f76483B;
                                                        int i51111111111111117 = r14.f76526p;
                                                        c25733l = new C25733l(i51111111111111114, i51111111111111115, i51111111111111116, i51111111111111117, i51111111111111117, bArr);
                                                    } else {
                                                        c25733l = null;
                                                    }
                                                    str9 = r14.f76510b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f76530t == 0) {
                                                        if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f88900u = r14.f76524n;
                                                    aVar.f88901v = r14.f76525o;
                                                    aVar.f88859A = f10;
                                                    aVar.f88905z = iIntValue;
                                                    aVar.f88860B = r14.f76534x;
                                                    aVar.f88861C = r14.f76535y;
                                                    aVar.f88862D = c25733l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f76510b;
                                                if (str10 != null) {
                                                    aVar.f88881b = r14.f76510b;
                                                }
                                                aVar.f88880a = Integer.toString(i52);
                                                if (r14.f76508a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f88892m = C25700A.m32069n(str11);
                                                aVar.f88893n = C25700A.m32069n(str31);
                                                aVar.f88894o = i22;
                                                aVar.f88883d = r14.f76507Z;
                                                aVar.f88884e = i51111111111111113;
                                                aVar.f88896q = listM9119E;
                                                aVar.f88889j = str7;
                                                aVar.f88897r = r14.f76523m;
                                                r14.f76511b0 = aVar.m32158a();
                                                c22913b = c22913b3;
                                                r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                sparseArray2.put(r14.f76514d, r14);
                                                break;
                                            case 33:
                                                ArrayList arrayList3 = new ArrayList(3);
                                                arrayList3.add(r14.m29252a(r14.f76512c));
                                                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i30);
                                                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                                                str18 = str18;
                                                str19 = str19;
                                                arrayList3.add(byteBufferAllocate.order(byteOrder).putLong(r14.f76501T).array());
                                                str2 = str2;
                                                str6 = str6;
                                                arrayList3.add(ByteBuffer.allocate(i30).order(byteOrder).putLong(r14.f76502U).array());
                                                str31 = MimeTypes.AUDIO_OPUS;
                                                i22 = 5760;
                                                listM9119E = arrayList3;
                                                iM956A = -1;
                                                str7 = null;
                                                if (r14.f76497P != null) {
                                                    str7 = c0773aM1405a.f2540a;
                                                    str31 = MimeTypes.VIDEO_DOLBY_VISION;
                                                }
                                                boolean z11116 = r14.f76506Y;
                                                if (r14.f76505X) {
                                                    i23 = 2;
                                                } else {
                                                    i23 = 0;
                                                }
                                                int i51111111111111118 = (z11116 ? 1 : 0) | i23;
                                                aVar = new C25739r.a();
                                                zM32064i = C25700A.m32064i(str31);
                                                str3 = str6;
                                                Map<String, Integer> map1112 = f76411p0;
                                                if (zM32064i) {
                                                    aVar.f88864F = r14.f76498Q;
                                                    aVar.f88865G = r14.f76500S;
                                                    aVar.f88866H = iM956A;
                                                } else if (C25700A.m32068m(str31)) {
                                                    if (r14.f76529s == 0) {
                                                        i27 = r14.f76527q;
                                                        i24 = -1;
                                                        if (i27 == -1) {
                                                            i27 = r14.f76524n;
                                                        }
                                                        r14.f76527q = i27;
                                                        i28 = r14.f76528r;
                                                        if (i28 == -1) {
                                                            i28 = r14.f76525o;
                                                        }
                                                        r14.f76528r = i28;
                                                    } else {
                                                        i24 = -1;
                                                    }
                                                    i25 = r14.f76527q;
                                                    if (i25 != i24) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (r14.f76536z) {
                                                        if (r14.f76487F == -1.0f) {
                                                        }
                                                        int i51111111111111119 = r14.f76482A;
                                                        int i511111111111111110 = r14.f76484C;
                                                        int i511111111111111111 = r14.f76483B;
                                                        int i511111111111111112 = r14.f76526p;
                                                        c25733l = new C25733l(i51111111111111119, i511111111111111110, i511111111111111111, i511111111111111112, i511111111111111112, bArr);
                                                    } else {
                                                        c25733l = null;
                                                    }
                                                    str9 = r14.f76510b;
                                                    if (str9 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r14.f76530t == 0) {
                                                        if (Float.compare(r14.f76533w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(r14.f76533w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(r14.f76533w, -180.0f) != 0) {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        } else {
                                                            iIntValue = C13449BR.horizontalMargin;
                                                        }
                                                    }
                                                    aVar.f88900u = r14.f76524n;
                                                    aVar.f88901v = r14.f76525o;
                                                    aVar.f88859A = f10;
                                                    aVar.f88905z = iIntValue;
                                                    aVar.f88860B = r14.f76534x;
                                                    aVar.f88861C = r14.f76535y;
                                                    aVar.f88862D = c25733l;
                                                } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str31)) {
                                                    throw C25701B.m32071a(null, "Unexpected MIME type.");
                                                }
                                                str10 = r14.f76510b;
                                                if (str10 != null) {
                                                    aVar.f88881b = r14.f76510b;
                                                }
                                                aVar.f88880a = Integer.toString(i52);
                                                if (r14.f76508a) {
                                                    str11 = MimeTypes.VIDEO_WEBM;
                                                } else {
                                                    str11 = "video/x-matroska";
                                                }
                                                aVar.f88892m = C25700A.m32069n(str11);
                                                aVar.f88893n = C25700A.m32069n(str31);
                                                aVar.f88894o = i22;
                                                aVar.f88883d = r14.f76507Z;
                                                aVar.f88884e = i51111111111111118;
                                                aVar.f88896q = listM9119E;
                                                aVar.f88889j = str7;
                                                aVar.f88897r = r14.f76523m;
                                                r14.f76511b0 = aVar.m32158a();
                                                c22913b = c22913b3;
                                                r14.f76509a0 = c22913b.f76457j0.track(r14.f76514d, r14.f76515e);
                                                sparseArray2.put(r14.f76514d, r14);
                                                break;
                                            default:
                                                throw C25701B.m32071a(null, "Unrecognized codec identifier.");
                                        }
                                        break;
                                    default:
                                        str18 = str18;
                                        str19 = str19;
                                        str2 = str2;
                                        str3 = str6;
                                        c22913b = c22913b3;
                                        str5 = str24;
                                        break;
                                }
                                c22913b.f76472y = null;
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
                            if (c22913b3.f76426O != 2) {
                                str24 = str5;
                                z10 = false;
                                z11 = true;
                            } else {
                                c cVar5 = (c) sparseArray2.get(c22913b3.f76432U);
                                cVar5.f76509a0.getClass();
                                if (c22913b3.f76437Z > 0) {
                                    str24 = str5;
                                    if (str24.equals(cVar5.f76512c)) {
                                        byte[] bArrArray = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(c22913b3.f76437Z).array();
                                        C0497K c0497k3 = c22913b3.f76463p;
                                        c0497k3.getClass();
                                        c0497k3.m881L(bArrArray, bArrArray.length);
                                    }
                                } else {
                                    str24 = str5;
                                }
                                int i77 = 0;
                                for (int i78 = 0; i78 < c22913b3.f76430S; i78++) {
                                    i77 += c22913b3.f76431T[i78];
                                }
                                int i79 = 0;
                                while (i79 < c22913b3.f76430S) {
                                    long j25 = c22913b3.f76427P + ((long) ((cVar5.f76516f * i79) / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE));
                                    int i80 = c22913b3.f76434W;
                                    if (i79 != 0 || c22913b3.f76436Y) {
                                        i18 = 1;
                                    } else {
                                        i18 = 1;
                                        i80 |= 1;
                                    }
                                    int i81 = i80;
                                    int i82 = c22913b3.f76431T[i79];
                                    int i83 = i77 - i82;
                                    c22913b3.m29240h(cVar5, j25, i81, i82, i83);
                                    i79 += i18;
                                    i77 = i83;
                                }
                                z10 = false;
                                z11 = true;
                                c22913b3.f76426O = 0;
                            }
                        }
                        z12 = z11;
                        r10 = z10;
                    }
                }
                if (z12) {
                    long position3 = ((C8196j) interfaceC8201o).getPosition();
                    c22913b2 = this;
                    if (c22913b2.f76421J) {
                        c22913b2.f76423L = position3;
                        c8175e.f28370a = c22913b2.f76422K;
                        c22913b2.f76421J = r10;
                        return 1;
                    }
                    if (c22913b2.f76473z) {
                        long j26 = c22913b2.f76423L;
                        if (j26 != -1) {
                            c8175e.f28370a = j26;
                            c22913b2.f76423L = -1L;
                            return 1;
                        }
                    } else {
                        continue;
                    }
                } else {
                    c22913b2 = this;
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
                    sparseArray = c22913b2.f76442c;
                    if (i10 < sparseArray.size()) {
                        return -1;
                    }
                    cVarValueAt = sparseArray.valueAt(i10);
                    cVarValueAt.f76509a0.getClass();
                    c8184n = cVarValueAt.f76503V;
                    if (c8184n != null) {
                        c8184n.m10698a(cVarValueAt.f76509a0, cVarValueAt.f76521k);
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
            sparseArray = c22913b2.f76442c;
            if (i10 < sparseArray.size()) {
                return -1;
            }
            cVarValueAt = sparseArray.valueAt(i10);
            cVarValueAt.f76509a0.getClass();
            c8184n = cVarValueAt.f76503V;
            if (c8184n != null) {
                c8184n.m10698a(cVarValueAt.f76509a0, cVarValueAt.f76521k);
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m29238f(int i10) throws C25701B {
        if (this.f76415D) {
            return;
        }
        throw C25701B.m32071a(null, "Element " + i10 + " must be in a Cues");
    }

    /* JADX INFO: renamed from: g */
    public final void m29239g(int i10) throws C25701B {
        if (this.f76472y != null) {
            return;
        }
        throw C25701B.m32071a(null, "Element " + i10 + " must be in a TrackEntry");
    }

    /* JADX INFO: renamed from: h */
    public final void m29240h(c cVar, long j10, int i10, int i11, int i12) {
        boolean z10;
        byte[] bArrM29237i;
        int i13;
        int i14;
        C8184N c8184n = cVar.f76503V;
        if (c8184n != null) {
            c8184n.m10699b(cVar.f76509a0, j10, i10, i11, i12, cVar.f76521k);
            z10 = true;
        } else {
            z10 = true;
            if ("S_TEXT/UTF8".equals(cVar.f76512c) || "S_TEXT/ASS".equals(cVar.f76512c) || "S_TEXT/SSA".equals(cVar.f76512c) || "S_TEXT/WEBVTT".equals(cVar.f76512c)) {
                if (this.f76430S > 1) {
                    C0550x.m1062g("Skipping subtitle sample in laced block.");
                } else {
                    long j11 = this.f76428Q;
                    if (j11 == C16311C.TIME_UNSET) {
                        C0550x.m1062g("Skipping subtitle sample with no duration.");
                    } else {
                        String str = cVar.f76512c;
                        C0497K c0497k = this.f76460m;
                        byte[] bArr = c0497k.f1631a;
                        str.getClass();
                        switch (str) {
                            case "S_TEXT/ASS":
                            case "S_TEXT/SSA":
                                bArrM29237i = m29237i(j11, "%01d:%02d:%02d:%02d", 10000L);
                                i13 = 21;
                                break;
                            case "S_TEXT/WEBVTT":
                                bArrM29237i = m29237i(j11, "%02d:%02d:%02d.%03d", 1000L);
                                i13 = 25;
                                break;
                            case "S_TEXT/UTF8":
                                bArrM29237i = m29237i(j11, "%02d:%02d:%02d,%03d", 1000L);
                                i13 = 19;
                                break;
                            default:
                                throw new IllegalArgumentException();
                        }
                        System.arraycopy(bArrM29237i, 0, bArr, i13, bArrM29237i.length);
                        for (int i15 = c0497k.f1632b; i15 < c0497k.f1633c; i15++) {
                            if (c0497k.f1631a[i15] == 0) {
                                c0497k.m882M(i15);
                                cVar.f76509a0.mo7219b(c0497k.f1633c, c0497k);
                                i14 = i11 + c0497k.f1633c;
                            }
                        }
                        cVar.f76509a0.mo7219b(c0497k.f1633c, c0497k);
                        i14 = i11 + c0497k.f1633c;
                    }
                }
                i14 = i11;
            } else {
                i14 = i11;
            }
            if ((i10 & 268435456) != 0) {
                int i16 = this.f76430S;
                C0497K c0497k2 = this.f76463p;
                if (i16 > 1) {
                    c0497k2.m880K(0);
                } else {
                    int i17 = c0497k2.f1633c;
                    cVar.f76509a0.mo5383d(c0497k2, i17, 2);
                    i14 += i17;
                }
            }
            cVar.f76509a0.mo5384e(j10, i10, i14, i12, cVar.f76521k);
        }
        this.f76425N = z10;
    }

    /* JADX INFO: renamed from: j */
    public final void m29241j() {
        if (!this.f76471x) {
            return;
        }
        int i10 = 0;
        while (true) {
            SparseArray<c> sparseArray = this.f76442c;
            if (i10 >= sparseArray.size()) {
                InterfaceC8202p interfaceC8202p = this.f76457j0;
                interfaceC8202p.getClass();
                interfaceC8202p.endTracks();
                this.f76471x = false;
                return;
            }
            if (sparseArray.valueAt(i10).f76504W) {
                return;
            } else {
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m29242k(C8196j c8196j, int i10) throws IOException {
        C0497K c0497k = this.f76454i;
        if (c0497k.f1633c >= i10) {
            return;
        }
        byte[] bArr = c0497k.f1631a;
        if (bArr.length < i10) {
            c0497k.m886c(Math.max(bArr.length * 2, i10));
        }
        byte[] bArr2 = c0497k.f1631a;
        int i11 = c0497k.f1633c;
        c8196j.readFully(bArr2, i11, i10 - i11, false);
        c0497k.m882M(i10);
    }

    /* JADX INFO: renamed from: l */
    public final void m29243l() {
        this.f76439a0 = 0;
        this.f76441b0 = 0;
        this.f76443c0 = 0;
        this.f76445d0 = false;
        this.f76447e0 = false;
        this.f76449f0 = false;
        this.f76451g0 = 0;
        this.f76453h0 = (byte) 0;
        this.f76455i0 = false;
        this.f76459l.m880K(0);
    }

    /* JADX INFO: renamed from: m */
    public final long m29244m(long j10) throws C25701B {
        long j11 = this.f76467t;
        if (j11 == C16311C.TIME_UNSET) {
            throw C25701B.m32071a(null, "Can't scale timecode prior to timecodeScale being set.");
        }
        int i10 = C0519d0.f1713a;
        return C0519d0.m977V(j10, j11, 1000L, RoundingMode.DOWN);
    }

    /* JADX INFO: renamed from: n */
    public final int m29245n(C8196j c8196j, c cVar, int i10, boolean z10) throws IOException {
        int iMo7218a;
        int iMo7218a2;
        boolean z11;
        int i11;
        if ("S_TEXT/UTF8".equals(cVar.f76512c)) {
            m29246o(c8196j, f76406k0, i10);
            int i12 = this.f76441b0;
            m29243l();
            return i12;
        }
        if ("S_TEXT/ASS".equals(cVar.f76512c) || "S_TEXT/SSA".equals(cVar.f76512c)) {
            m29246o(c8196j, f76408m0, i10);
            int i13 = this.f76441b0;
            m29243l();
            return i13;
        }
        if ("S_TEXT/WEBVTT".equals(cVar.f76512c)) {
            m29246o(c8196j, f76409n0, i10);
            int i14 = this.f76441b0;
            m29243l();
            return i14;
        }
        if (cVar.f76504W) {
            cVar.f76511b0.getClass();
            C0497K c0497k = new C0497K(i10);
            if (c8196j.peekFully(c0497k.f1631a, 0, i10, true)) {
                c8196j.f28491f = 0;
                if (C8199m.m10736b(c0497k.m890i()) == 1 && c0497k.m885a() >= 10) {
                    byte[] bArr = new byte[10];
                    c0497k.m892k(bArr, 0, 10);
                    c0497k.m883N(0);
                    int iM10735a = C8199m.m10735a(bArr);
                    if (iM10735a > 0 && c0497k.m885a() >= iM10735a + 4) {
                        c0497k.m884O(iM10735a);
                        if (C8199m.m10736b(c0497k.m894m()) == 2) {
                            C25739r.a aVarM32155a = cVar.f76511b0.m32155a();
                            aVarM32155a.f88893n = C25700A.m32069n(MimeTypes.AUDIO_DTS_HD);
                            cVar.f76511b0 = new C25739r(aVarM32155a);
                        }
                    }
                }
            }
            cVar.f76509a0.mo5385f(cVar.f76511b0);
            cVar.f76504W = false;
            m29241j();
        }
        InterfaceC8183M interfaceC8183M = cVar.f76509a0;
        boolean z12 = this.f76445d0;
        C0497K c0497k2 = this.f76459l;
        if (!z12) {
            boolean z13 = cVar.f76519i;
            C0497K c0497k3 = this.f76454i;
            if (z13) {
                this.f76434W &= -1073741825;
                if (!this.f76447e0) {
                    c8196j.readFully(c0497k3.f1631a, 0, 1, false);
                    this.f76439a0++;
                    byte b10 = c0497k3.f1631a[0];
                    if ((b10 & 128) == 128) {
                        throw C25701B.m32071a(null, "Extension bit is set in signal byte");
                    }
                    this.f76453h0 = b10;
                    this.f76447e0 = true;
                }
                byte b11 = this.f76453h0;
                if ((b11 & 1) == 1) {
                    boolean z14 = (b11 & 2) == 2;
                    this.f76434W |= C16311C.BUFFER_FLAG_ENCRYPTED;
                    if (!this.f76455i0) {
                        C0497K c0497k4 = this.f76461n;
                        c8196j.readFully(c0497k4.f1631a, 0, 8, false);
                        this.f76439a0 += 8;
                        this.f76455i0 = true;
                        c0497k3.f1631a[0] = (byte) ((z14 ? 128 : 0) | 8);
                        c0497k3.m883N(0);
                        interfaceC8183M.mo5383d(c0497k3, 1, 1);
                        this.f76441b0++;
                        c0497k4.m883N(0);
                        interfaceC8183M.mo5383d(c0497k4, 8, 1);
                        this.f76441b0 += 8;
                    }
                    if (z14) {
                        if (!this.f76449f0) {
                            c8196j.readFully(c0497k3.f1631a, 0, 1, false);
                            this.f76439a0++;
                            c0497k3.m883N(0);
                            this.f76451g0 = c0497k3.m870A();
                            this.f76449f0 = true;
                        }
                        int i15 = this.f76451g0 * 4;
                        c0497k3.m880K(i15);
                        c8196j.readFully(c0497k3.f1631a, 0, i15, false);
                        this.f76439a0 += i15;
                        short s10 = (short) ((this.f76451g0 / 2) + 1);
                        int i16 = (s10 * 6) + 2;
                        ByteBuffer byteBuffer = this.f76464q;
                        if (byteBuffer == null || byteBuffer.capacity() < i16) {
                            this.f76464q = ByteBuffer.allocate(i16);
                        }
                        this.f76464q.position(0);
                        this.f76464q.putShort(s10);
                        int i17 = 0;
                        int i18 = 0;
                        while (true) {
                            i11 = this.f76451g0;
                            if (i17 >= i11) {
                                break;
                            }
                            int iM874E = c0497k3.m874E();
                            if (i17 % 2 == 0) {
                                this.f76464q.putShort((short) (iM874E - i18));
                            } else {
                                this.f76464q.putInt(iM874E - i18);
                            }
                            i17++;
                            i18 = iM874E;
                        }
                        int i19 = (i10 - this.f76439a0) - i18;
                        if (i11 % 2 == 1) {
                            this.f76464q.putInt(i19);
                        } else {
                            this.f76464q.putShort((short) i19);
                            this.f76464q.putInt(0);
                        }
                        byte[] bArrArray = this.f76464q.array();
                        C0497K c0497k5 = this.f76462o;
                        c0497k5.m881L(bArrArray, i16);
                        interfaceC8183M.mo5383d(c0497k5, i16, 1);
                        this.f76441b0 += i16;
                    }
                }
            } else {
                byte[] bArr2 = cVar.f76520j;
                if (bArr2 != null) {
                    c0497k2.m881L(bArr2, bArr2.length);
                }
            }
            if ("A_OPUS".equals(cVar.f76512c)) {
                z11 = z10;
            } else {
                z11 = cVar.f76517g > 0;
            }
            if (z11) {
                this.f76434W |= 268435456;
                this.f76463p.m880K(0);
                int i20 = (c0497k2.f1633c + i10) - this.f76439a0;
                c0497k3.m880K(4);
                byte[] bArr3 = c0497k3.f1631a;
                bArr3[0] = (byte) ((i20 >> 24) & 255);
                bArr3[1] = (byte) ((i20 >> 16) & 255);
                bArr3[2] = (byte) ((i20 >> 8) & 255);
                bArr3[3] = (byte) (i20 & 255);
                interfaceC8183M.mo5383d(c0497k3, 4, 2);
                this.f76441b0 += 4;
            }
            this.f76445d0 = true;
        }
        int i21 = i10 + c0497k2.f1633c;
        if (!"V_MPEG4/ISO/AVC".equals(cVar.f76512c) && !"V_MPEGH/ISO/HEVC".equals(cVar.f76512c)) {
            if (cVar.f76503V != null) {
                C1255m.m2211y(c0497k2.f1633c == 0);
                cVar.f76503V.m10700c(c8196j);
            }
            while (true) {
                int i22 = this.f76439a0;
                if (i22 >= i21) {
                    break;
                }
                int i23 = i21 - i22;
                int iM885a = c0497k2.m885a();
                if (iM885a > 0) {
                    iMo7218a2 = Math.min(i23, iM885a);
                    interfaceC8183M.mo7219b(iMo7218a2, c0497k2);
                } else {
                    iMo7218a2 = interfaceC8183M.mo7218a(c8196j, i23, false);
                }
                this.f76439a0 += iMo7218a2;
                this.f76441b0 += iMo7218a2;
            }
        } else {
            C0497K c0497k6 = this.f76452h;
            byte[] bArr4 = c0497k6.f1631a;
            bArr4[0] = 0;
            bArr4[1] = 0;
            bArr4[2] = 0;
            int i24 = cVar.f76513c0;
            int i25 = 4 - i24;
            while (this.f76439a0 < i21) {
                int i26 = this.f76443c0;
                if (i26 == 0) {
                    int iMin = Math.min(i24, c0497k2.m885a());
                    c8196j.readFully(bArr4, i25 + iMin, i24 - iMin, false);
                    if (iMin > 0) {
                        c0497k2.m892k(bArr4, i25, iMin);
                    }
                    this.f76439a0 += i24;
                    c0497k6.m883N(0);
                    this.f76443c0 = c0497k6.m874E();
                    C0497K c0497k7 = this.f76450g;
                    c0497k7.m883N(0);
                    interfaceC8183M.mo7219b(4, c0497k7);
                    this.f76441b0 += 4;
                } else {
                    int iM885a2 = c0497k2.m885a();
                    if (iM885a2 > 0) {
                        iMo7218a = Math.min(i26, iM885a2);
                        interfaceC8183M.mo7219b(iMo7218a, c0497k2);
                    } else {
                        iMo7218a = interfaceC8183M.mo7218a(c8196j, i26, false);
                    }
                    this.f76439a0 += iMo7218a;
                    this.f76441b0 += iMo7218a;
                    this.f76443c0 -= iMo7218a;
                }
            }
        }
        if ("A_VORBIS".equals(cVar.f76512c)) {
            C0497K c0497k8 = this.f76456j;
            c0497k8.m883N(0);
            interfaceC8183M.mo7219b(4, c0497k8);
            this.f76441b0 += 4;
        }
        int i27 = this.f76441b0;
        m29243l();
        return i27;
    }

    /* JADX INFO: renamed from: o */
    public final void m29246o(C8196j c8196j, byte[] bArr, int i10) throws IOException {
        int length = bArr.length + i10;
        C0497K c0497k = this.f76460m;
        byte[] bArr2 = c0497k.f1631a;
        if (bArr2.length < length) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, length + i10);
            c0497k.m881L(bArrCopyOf, bArrCopyOf.length);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        c8196j.readFully(c0497k.f1631a, bArr.length, i10, false);
        c0497k.m883N(0);
        c0497k.m882M(length);
    }

    @Override // p521Z3.InterfaceC8200n
    public final void seek(long j10, long j11) {
        this.f76424M = C16311C.TIME_UNSET;
        this.f76426O = 0;
        C22912a c22912a = this.f76438a;
        c22912a.f76401e = 0;
        c22912a.f76398b.clear();
        C22915d c22915d = c22912a.f76399c;
        c22915d.f76541b = 0;
        c22915d.f76542c = 0;
        C22915d c22915d2 = this.f76440b;
        c22915d2.f76541b = 0;
        c22915d2.f76542c = 0;
        m29243l();
        this.f76415D = false;
        this.f76416E = C16311C.TIME_UNSET;
        this.f76417F = -1;
        this.f76418G = -1L;
        this.f76419H = -1L;
        if (!this.f76473z) {
            this.f76414C.clear();
        }
        int i10 = 0;
        while (true) {
            SparseArray<c> sparseArray = this.f76442c;
            if (i10 >= sparseArray.size()) {
                return;
            }
            C8184N c8184n = sparseArray.valueAt(i10).f76503V;
            if (c8184n != null) {
                c8184n.f28396b = false;
                c8184n.f28397c = 0;
            }
            i10++;
        }
    }

    @Override // p521Z3.InterfaceC8200n
    public final void release() {
    }
}
