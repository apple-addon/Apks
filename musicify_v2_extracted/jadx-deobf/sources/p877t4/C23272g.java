package p877t4;

import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import p025B3.C0230b;
import p047C3.C0497K;
import p069D3.AbstractC0776d;
import p069D3.C0774b;
import p069D3.C0779g;
import p112F3.C1255m;
import p118F9.C1358d;
import p195J3.C2531w;
import p292Nj.C4130u0;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p521Z3.C8174D;
import p521Z3.C8175E;
import p521Z3.C8177G;
import p521Z3.C8184N;
import p521Z3.C8189c;
import p521Z3.C8212z;
import p521Z3.InterfaceC8176F;
import p521Z3.InterfaceC8180J;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8201o;
import p521Z3.InterfaceC8202p;
import p686i4.C19091b;
import p686i4.C19092c;
import p789o4.C21048b;
import p924w4.C24309o;
import p924w4.InterfaceC24308n;
import p987z3.C25700A;
import p987z3.C25701B;
import p987z3.C25739r;
import p987z3.C25747z;

/* JADX INFO: renamed from: t4.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23272g implements InterfaceC8200n {

    /* JADX INFO: renamed from: A */
    public long f77709A;

    /* JADX INFO: renamed from: B */
    public InterfaceC8202p f77710B;

    /* JADX INFO: renamed from: C */
    public b[] f77711C;

    /* JADX INFO: renamed from: D */
    public long[][] f77712D;

    /* JADX INFO: renamed from: E */
    public int f77713E;

    /* JADX INFO: renamed from: F */
    public C19091b f77714F;

    /* JADX INFO: renamed from: a */
    public final InterfaceC24308n.a f77715a;

    /* JADX INFO: renamed from: b */
    public final int f77716b;

    /* JADX INFO: renamed from: c */
    public final boolean f77717c;

    /* JADX INFO: renamed from: d */
    public final C0497K f77718d;

    /* JADX INFO: renamed from: e */
    public final C0497K f77719e;

    /* JADX INFO: renamed from: f */
    public final C0497K f77720f;

    /* JADX INFO: renamed from: g */
    public final C0497K f77721g;

    /* JADX INFO: renamed from: h */
    public final ArrayDeque<AbstractC0776d.a> f77722h;

    /* JADX INFO: renamed from: i */
    public final C23275j f77723i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f77724j;

    /* JADX INFO: renamed from: k */
    public C6809l0 f77725k;

    /* JADX INFO: renamed from: l */
    public int f77726l;

    /* JADX INFO: renamed from: m */
    public int f77727m;

    /* JADX INFO: renamed from: n */
    public long f77728n;

    /* JADX INFO: renamed from: o */
    public int f77729o;

    /* JADX INFO: renamed from: p */
    public C0497K f77730p;

    /* JADX INFO: renamed from: q */
    public int f77731q;

    /* JADX INFO: renamed from: r */
    public int f77732r;

    /* JADX INFO: renamed from: s */
    public int f77733s;

    /* JADX INFO: renamed from: t */
    public int f77734t;

    /* JADX INFO: renamed from: u */
    public boolean f77735u;

    /* JADX INFO: renamed from: v */
    public boolean f77736v;

    /* JADX INFO: renamed from: w */
    public boolean f77737w;

    /* JADX INFO: renamed from: x */
    public long f77738x;

    /* JADX INFO: renamed from: y */
    public boolean f77739y;

    /* JADX INFO: renamed from: z */
    public boolean f77740z;

    /* JADX INFO: renamed from: t4.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC8176F {

        /* JADX INFO: renamed from: a */
        public final long f77741a;

        /* JADX INFO: renamed from: b */
        public final b[] f77742b;

        /* JADX INFO: renamed from: c */
        public final int f77743c;

        public a(long j10, b[] bVarArr, int i10) {
            this.f77741a = j10;
            this.f77742b = bVarArr;
            this.f77743c = i10;
        }

        @Override // p521Z3.InterfaceC8176F
        public final long getDurationUs() {
            return this.f77741a;
        }

        @Override // p521Z3.InterfaceC8176F
        public final InterfaceC8176F.a getSeekPoints(long j10) {
            long j11;
            long j12;
            long j13;
            int i10;
            int iM29595b;
            long j14 = j10;
            b[] bVarArr = this.f77742b;
            int length = bVarArr.length;
            C8177G c8177g = C8177G.f28375c;
            if (length == 0) {
                return new InterfaceC8176F.a(c8177g, c8177g);
            }
            int i11 = -1;
            int i12 = this.f77743c;
            long jMin = -1;
            if (i12 != -1) {
                C23280o c23280o = bVarArr[i12].f77745b;
                int iM29594a = c23280o.m29594a(j14);
                if (iM29594a == -1) {
                    iM29594a = c23280o.m29595b(j14);
                }
                if (iM29594a == -1) {
                    return new InterfaceC8176F.a(c8177g, c8177g);
                }
                long[] jArr = c23280o.f77801f;
                long j15 = jArr[iM29594a];
                long[] jArr2 = c23280o.f77798c;
                j12 = jArr2[iM29594a];
                if (j15 < j14) {
                    j11 = C16311C.TIME_UNSET;
                    if (iM29594a < c23280o.f77797b - 1 && (iM29595b = c23280o.m29595b(j14)) != -1 && iM29595b != iM29594a) {
                        j13 = jArr[iM29595b];
                        jMin = jArr2[iM29595b];
                    }
                    j14 = j15;
                } else {
                    j11 = C16311C.TIME_UNSET;
                }
                j13 = j11;
                j14 = j15;
            } else {
                j11 = C16311C.TIME_UNSET;
                j12 = Long.MAX_VALUE;
                j13 = -9223372036854775807L;
            }
            int i13 = 0;
            long jMin2 = j12;
            while (i13 < bVarArr.length) {
                if (i13 != i12) {
                    C23280o c23280o2 = bVarArr[i13].f77745b;
                    int iM29594a2 = c23280o2.m29594a(j14);
                    if (iM29594a2 == i11) {
                        iM29594a2 = c23280o2.m29595b(j14);
                    }
                    long[] jArr3 = c23280o2.f77798c;
                    if (iM29594a2 != i11) {
                        jMin2 = Math.min(jArr3[iM29594a2], jMin2);
                    }
                    if (j13 != j11) {
                        j13 = j13;
                        int iM29594a3 = c23280o2.m29594a(j13);
                        i10 = -1;
                        if (iM29594a3 == -1) {
                            iM29594a3 = c23280o2.m29595b(j13);
                        }
                        if (iM29594a3 != -1) {
                            jMin = Math.min(jArr3[iM29594a3], jMin);
                        }
                    } else {
                        i10 = -1;
                        j13 = j13;
                    }
                } else {
                    i10 = i11;
                }
                i13++;
                i11 = i10;
            }
            C8177G c8177g2 = new C8177G(j14, jMin2);
            return j13 == j11 ? new InterfaceC8176F.a(c8177g2, c8177g2) : new InterfaceC8176F.a(c8177g2, new C8177G(j13, jMin));
        }

        @Override // p521Z3.InterfaceC8176F
        public final boolean isSeekable() {
            return true;
        }
    }

    /* JADX INFO: renamed from: t4.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final C23277l f77744a;

        /* JADX INFO: renamed from: b */
        public final C23280o f77745b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC8183M f77746c;

        /* JADX INFO: renamed from: d */
        public final C8184N f77747d;

        /* JADX INFO: renamed from: e */
        public int f77748e;

        /* JADX INFO: renamed from: f */
        public C25739r f77749f;

        public b(C23277l c23277l, C23280o c23280o, InterfaceC8183M interfaceC8183M) {
            this.f77744a = c23277l;
            this.f77745b = c23280o;
            this.f77746c = interfaceC8183M;
            this.f77747d = MimeTypes.AUDIO_TRUEHD.equals(c23277l.f77768g.f88847o) ? new C8184N() : null;
        }
    }

    public C23272g(InterfaceC24308n.a aVar, int i10) {
        this.f77715a = aVar;
        this.f77716b = i10;
        this.f77717c = (i10 & 256) != 0;
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        this.f77725k = C6809l0.f23112e;
        this.f77726l = (i10 & 4) != 0 ? 3 : 0;
        this.f77723i = new C23275j();
        this.f77724j = new ArrayList();
        this.f77721g = new C0497K(16);
        this.f77722h = new ArrayDeque<>();
        this.f77718d = new C0497K(C0779g.f2556a);
        this.f77719e = new C0497K(6);
        this.f77720f = new C0497K();
        this.f77731q = -1;
        this.f77710B = InterfaceC8202p.f28517q;
        this.f77711C = new b[0];
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: a */
    public final void mo2597a(InterfaceC8202p interfaceC8202p) {
        if ((this.f77716b & 16) == 0) {
            interfaceC8202p = new C24309o(interfaceC8202p, this.f77715a);
        }
        this.f77710B = interfaceC8202p;
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: b */
    public final boolean mo2598b(InterfaceC8201o interfaceC8201o) throws IOException {
        C6809l0 c6809l0M9119E;
        InterfaceC8180J interfaceC8180JM29592b = C23276k.m29592b(interfaceC8201o, false, (this.f77716b & 2) != 0);
        if (interfaceC8180JM29592b != null) {
            c6809l0M9119E = AbstractC6765E.m9119E(interfaceC8180JM29592b);
        } else {
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            c6809l0M9119E = C6809l0.f23112e;
        }
        this.f77725k = c6809l0M9119E;
        return interfaceC8180JM29592b == null;
    }

    /* JADX WARN: Code duplicated, block: B:193:0x039b  */
    /* JADX WARN: Code duplicated, block: B:195:0x03af  */
    /* JADX WARN: Code duplicated, block: B:197:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:278:0x055f  */
    /* JADX WARN: Code duplicated, block: B:283:0x0573  */
    /* JADX WARN: Code duplicated, block: B:287:0x0578  */
    /* JADX WARN: Code duplicated, block: B:408:0x0791  */
    /* JADX WARN: Code duplicated, block: B:413:0x0576 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:417:0x0013 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:428:0x015f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:430:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:435:0x03c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:438:0x03c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:439:0x03c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00da  */
    /* JADX WARN: Code duplicated, block: B:52:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:53:0x00df  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:66:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:69:0x0113  */
    /* JADX WARN: Code duplicated, block: B:71:0x0125  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: c */
    public final int mo2599c(InterfaceC8201o interfaceC8201o, C8175E c8175e) throws IOException {
        char c10;
        int i10;
        int i11;
        int i12;
        int iM1414e;
        int iM894m;
        int i13;
        long j10;
        int i14;
        char c11;
        int i15;
        ArrayList arrayList;
        List<String> listM8704b;
        int i16;
        List<String> listM8704b2;
        boolean z10;
        boolean z11;
        AbstractC0776d.a aVarPeek;
        boolean z12;
        int i17;
        boolean z13;
        int i18 = 3;
        int i19 = 0;
        int i20 = 2;
        int i21 = 4;
        boolean z14 = true;
        if (!this.f77717c || !this.f77740z) {
            while (true) {
                int i22 = this.f77726l;
                ArrayDeque<AbstractC0776d.a> arrayDeque = this.f77722h;
                C0497K c0497k = this.f77720f;
                int i23 = this.f77716b;
                if (i22 == 0) {
                    boolean z15 = z14;
                    int i24 = this.f77729o;
                    C0497K c0497k2 = this.f77721g;
                    if (i24 == 0) {
                        if (interfaceC8201o.readFully(c0497k2.f1631a, 0, 8, z15)) {
                            this.f77729o = 8;
                            c0497k2.m883N(0);
                            this.f77728n = c0497k2.m872C();
                            this.f77727m = c0497k2.m894m();
                        } else {
                            if (this.f77713E == 2 && (i23 & 2) != 0) {
                                InterfaceC8183M interfaceC8183MTrack = this.f77710B.track(0, 4);
                                C19091b c19091b = this.f77714F;
                                C25747z c25747z = c19091b == null ? null : new C25747z(c19091b);
                                C25739r.a aVar = new C25739r.a();
                                aVar.f88890k = c25747z;
                                C2531w.m4039a(aVar, interfaceC8183MTrack);
                                this.f77710B.endTracks();
                                this.f77710B.mo5365b(new InterfaceC8176F.b(C16311C.TIME_UNSET));
                            }
                            z12 = true;
                            i17 = 0;
                            z13 = false;
                        }
                        if (z13) {
                            z14 = z12;
                            i19 = i17;
                            i18 = 3;
                            i20 = 2;
                            i21 = 4;
                        }
                    }
                    long j11 = this.f77728n;
                    if (j11 == 1) {
                        interfaceC8201o.readFully(c0497k2.f1631a, 8, 8);
                        this.f77729o += 8;
                        this.f77728n = c0497k2.m876G();
                    } else if (j11 == 0) {
                        long length = interfaceC8201o.getLength();
                        if (length == -1 && (aVarPeek = arrayDeque.peek()) != null) {
                            length = aVarPeek.f2547b;
                        }
                        if (length != -1) {
                            this.f77728n = (length - interfaceC8201o.getPosition()) + ((long) this.f77729o);
                        }
                    }
                    long j12 = this.f77728n;
                    int i25 = this.f77729o;
                    long j13 = i25;
                    if (j12 < j13) {
                        if (this.f77727m != 1718773093 || i25 != 8) {
                            throw C25701B.m32073c("Atom size less than header length (unsupported).");
                        }
                        this.f77728n = j13;
                    }
                    int i26 = this.f77727m;
                    if (i26 == 1836019574 || i26 == 1953653099 || i26 == 1835297121 || i26 == 1835626086 || i26 == 1937007212 || i26 == 1701082227 || i26 == 1835365473 || i26 == 1635284069) {
                        z12 = true;
                        long position = interfaceC8201o.getPosition();
                        long j14 = this.f77728n;
                        long j15 = this.f77729o;
                        long j16 = (position + j14) - j15;
                        if (j14 != j15 && this.f77727m == 1835365473) {
                            c0497k.m880K(8);
                            interfaceC8201o.peekFully(c0497k.f1631a, 0, 8);
                            C23267b.m29557a(c0497k);
                            interfaceC8201o.skipFully(c0497k.f1632b);
                            interfaceC8201o.resetPeekPosition();
                        }
                        arrayDeque.push(new AbstractC0776d.a(this.f77727m, j16));
                        if (this.f77728n == this.f77729o) {
                            m29586f(j16);
                        } else {
                            i17 = 0;
                            this.f77726l = 0;
                            this.f77729o = 0;
                        }
                        z13 = z12;
                        if (z13) {
                            z14 = z12;
                            i19 = i17;
                            i18 = 3;
                            i20 = 2;
                            i21 = 4;
                        }
                    } else if (i26 == 1835296868 || i26 == 1836476516 || i26 == 1751411826 || i26 == 1937011556 || i26 == 1937011827 || i26 == 1937011571 || i26 == 1668576371 || i26 == 1701606260 || i26 == 1937011555 || i26 == 1937011578 || i26 == 1937013298 || i26 == 1937007471 || i26 == 1668232756 || i26 == 1953196132 || i26 == 1718909296 || i26 == 1969517665 || i26 == 1801812339 || i26 == 1768715124) {
                        C1255m.m2211y(i25 == 8);
                        C1255m.m2211y(this.f77728n <= 2147483647L);
                        C0497K c0497k3 = new C0497K((int) this.f77728n);
                        System.arraycopy(c0497k2.f1631a, 0, c0497k3.f1631a, 0, 8);
                        this.f77730p = c0497k3;
                        z12 = true;
                        this.f77726l = 1;
                    } else {
                        long position2 = interfaceC8201o.getPosition();
                        long j17 = this.f77729o;
                        long j18 = position2 - j17;
                        if (this.f77727m == 1836086884) {
                            this.f77714F = new C19091b(0L, j18, C16311C.TIME_UNSET, j18 + j17, this.f77728n - j17);
                        }
                        this.f77730p = null;
                        this.f77726l = 1;
                        z12 = true;
                    }
                    i17 = 0;
                    z13 = z12;
                    if (z13) {
                        z14 = z12;
                        i19 = i17;
                        i18 = 3;
                        i20 = 2;
                        i21 = 4;
                    }
                } else {
                    if (i22 != z14) {
                        if (i22 == i20) {
                            int i27 = i21;
                            long position3 = interfaceC8201o.getPosition();
                            if (this.f77731q == -1) {
                                int i28 = -1;
                                int i29 = -1;
                                boolean z16 = true;
                                boolean z17 = true;
                                int i30 = 0;
                                long j19 = Long.MAX_VALUE;
                                long j20 = Long.MAX_VALUE;
                                long j21 = Long.MAX_VALUE;
                                while (true) {
                                    b[] bVarArr = this.f77711C;
                                    if (i30 >= bVarArr.length) {
                                        break;
                                    }
                                    b bVar = bVarArr[i30];
                                    int i31 = bVar.f77748e;
                                    C23280o c23280o = bVar.f77745b;
                                    if (i31 != c23280o.f77797b) {
                                        long j22 = c23280o.f77798c[i31];
                                        long[][] jArr = this.f77712D;
                                        jArr.getClass();
                                        long j23 = jArr[i30][i31];
                                        long j24 = j22 - position3;
                                        boolean z18 = j24 < 0 || j24 >= 262144;
                                        if ((!z18 && z17) || (z18 == z17 && j24 < j21)) {
                                            z17 = z18;
                                            j20 = j23;
                                            i29 = i30;
                                            j21 = j24;
                                        }
                                        if (j23 < j19) {
                                            z16 = z18;
                                            j19 = j23;
                                            i28 = i30;
                                        }
                                    }
                                    i30++;
                                }
                                if (j19 == Long.MAX_VALUE || !z16 || j20 < j19 + 10485760) {
                                    i28 = i29;
                                }
                                this.f77731q = i28;
                                if (i28 == -1) {
                                    return -1;
                                }
                            }
                            b bVar2 = this.f77711C[this.f77731q];
                            InterfaceC8183M interfaceC8183M = bVar2.f77746c;
                            int i32 = bVar2.f77748e;
                            C23280o c23280o2 = bVar2.f77745b;
                            long j25 = c23280o2.f77798c[i32] + this.f77709A;
                            int[] iArr = c23280o2.f77799d;
                            int i33 = iArr[i32];
                            long j26 = (j25 - position3) + ((long) this.f77732r);
                            if (j26 < 0 || j26 >= 262144) {
                                c8175e.f28370a = j25;
                                return 1;
                            }
                            C23277l c23277l = bVar2.f77744a;
                            if (c23277l.f77769h == 1) {
                                j26 += 8;
                                i33 -= 8;
                            }
                            interfaceC8201o.skipFully((int) j26);
                            C25739r c25739r = c23277l.f77768g;
                            boolean zEquals = Objects.equals(c25739r.f88847o, MimeTypes.VIDEO_H264);
                            String str = c25739r.f88847o;
                            if (!zEquals ? !Objects.equals(str, MimeTypes.VIDEO_H265) || (i23 & 128) == 0 : (i23 & 32) == 0) {
                                c10 = 1;
                                this.f77735u = true;
                            } else {
                                c10 = 1;
                            }
                            int i34 = c23277l.f77772k;
                            C8184N c8184n = bVar2.f77747d;
                            if (i34 == 0) {
                                if (MimeTypes.AUDIO_AC4.equals(str)) {
                                    if (this.f77733s == 0) {
                                        C8189c.m10711a(i33, c0497k);
                                        i10 = 7;
                                        interfaceC8183M.mo7219b(7, c0497k);
                                        this.f77733s += 7;
                                    } else {
                                        i10 = 7;
                                    }
                                    i33 += i10;
                                } else if (bVar2.f77749f != null && Objects.equals(str, MimeTypes.AUDIO_MPEG)) {
                                    C25739r c25739r2 = bVar2.f77749f;
                                    c0497k.m880K(4);
                                    interfaceC8201o.peekFully(c0497k.f1631a, 0, 4);
                                    interfaceC8201o.resetPeekPosition();
                                    C8174D.a aVar2 = new C8174D.a();
                                    if (aVar2.m10695a(c0497k.m894m()) && !Objects.equals(c25739r2.f88847o, aVar2.f28364b)) {
                                        C25739r.a aVarM32155a = c25739r2.m32155a();
                                        String str2 = aVar2.f28364b;
                                        str2.getClass();
                                        aVarM32155a.f88893n = C25700A.m32069n(str2);
                                        c25739r2 = new C25739r(aVarM32155a);
                                    }
                                    bVar2.f77746c.mo5385f(c25739r2);
                                    bVar2.f77749f = null;
                                } else if (c8184n != null) {
                                    c8184n.m10700c(interfaceC8201o);
                                }
                                while (true) {
                                    int i35 = this.f77733s;
                                    if (i35 >= i33) {
                                        break;
                                    }
                                    int iMo7218a = interfaceC8183M.mo7218a(interfaceC8201o, i33 - i35, false);
                                    this.f77732r += iMo7218a;
                                    this.f77733s += iMo7218a;
                                    this.f77734t -= iMo7218a;
                                }
                            } else {
                                C0497K c0497k4 = this.f77719e;
                                byte[] bArr = c0497k4.f1631a;
                                bArr[0] = 0;
                                bArr[c10] = 0;
                                bArr[2] = 0;
                                int i36 = 4 - i34;
                                i33 += i36;
                                while (this.f77733s < i33) {
                                    int i37 = this.f77734t;
                                    if (i37 == 0) {
                                        if (this.f77735u) {
                                            i11 = i34;
                                        } else {
                                            i11 = i34;
                                            if (C0779g.m1414e(c25739r) + i34 <= iArr[i32] - this.f77732r) {
                                                iM1414e = C0779g.m1414e(c25739r);
                                                i12 = i11 + iM1414e;
                                            }
                                            interfaceC8201o.readFully(bArr, i36, i12);
                                            this.f77732r += i12;
                                            c0497k4.m883N(0);
                                            iM894m = c0497k4.m894m();
                                            if (iM894m >= 0) {
                                                throw C25701B.m32071a(null, "Invalid NAL length");
                                            }
                                            this.f77734t = iM894m - iM1414e;
                                            C0497K c0497k5 = this.f77718d;
                                            c0497k5.m883N(0);
                                            int i38 = i27;
                                            interfaceC8183M.mo7219b(i38, c0497k5);
                                            this.f77733s += i38;
                                            if (iM1414e > 0) {
                                                interfaceC8183M.mo7219b(iM1414e, c0497k4);
                                                this.f77733s += iM1414e;
                                                if (C0779g.m1413d(bArr, iM1414e, c25739r)) {
                                                    this.f77735u = true;
                                                }
                                            }
                                        }
                                        i12 = i11;
                                        iM1414e = 0;
                                        interfaceC8201o.readFully(bArr, i36, i12);
                                        this.f77732r += i12;
                                        c0497k4.m883N(0);
                                        iM894m = c0497k4.m894m();
                                        if (iM894m >= 0) {
                                            throw C25701B.m32071a(null, "Invalid NAL length");
                                        }
                                        this.f77734t = iM894m - iM1414e;
                                        C0497K c0497k6 = this.f77718d;
                                        c0497k6.m883N(0);
                                        int i39 = i27;
                                        interfaceC8183M.mo7219b(i39, c0497k6);
                                        this.f77733s += i39;
                                        if (iM1414e > 0) {
                                            interfaceC8183M.mo7219b(iM1414e, c0497k4);
                                            this.f77733s += iM1414e;
                                            if (C0779g.m1413d(bArr, iM1414e, c25739r)) {
                                                this.f77735u = true;
                                            }
                                        }
                                    } else {
                                        i11 = i34;
                                        int iMo7218a2 = interfaceC8183M.mo7218a(interfaceC8201o, i37, false);
                                        this.f77732r += iMo7218a2;
                                        this.f77733s += iMo7218a2;
                                        this.f77734t -= iMo7218a2;
                                    }
                                    i34 = i11;
                                    i27 = 4;
                                }
                            }
                            int i40 = i33;
                            long j27 = c23280o2.f77801f[i32];
                            int i41 = c23280o2.f77802g[i32];
                            if (!this.f77735u) {
                                i41 |= 67108864;
                            }
                            int i42 = i41;
                            if (c8184n != null) {
                                c8184n.m10699b(interfaceC8183M, j27, i42, i40, 0, null);
                                if (i32 + 1 == c23280o2.f77797b) {
                                    c8184n.m10698a(interfaceC8183M, null);
                                }
                            } else {
                                interfaceC8183M.mo5384e(j27, i42, i40, 0, null);
                            }
                            bVar2.f77748e++;
                            this.f77731q = -1;
                            this.f77732r = 0;
                            this.f77733s = 0;
                            this.f77734t = 0;
                            this.f77735u = false;
                            return 0;
                        }
                        if (i22 != i18) {
                            throw new IllegalStateException();
                        }
                        ArrayList arrayList2 = this.f77724j;
                        C23275j c23275j = this.f77723i;
                        int i43 = c23275j.f77757b;
                        if (i43 != 0) {
                            if (i43 != z14) {
                                ArrayList arrayList3 = c23275j.f77756a;
                                int i44 = 8;
                                short s10 = 2817;
                                short s11 = 2816;
                                short s12 = 2192;
                                if (i43 == i20) {
                                    long length2 = interfaceC8201o.getLength();
                                    int i45 = c23275j.f77758c - 20;
                                    C0497K c0497k7 = new C0497K(i45);
                                    interfaceC8201o.readFully(c0497k7.f1631a, 0, i45);
                                    int i46 = 0;
                                    while (i46 < i45 / 12) {
                                        c0497k7.m884O(2);
                                        short sM898q = c0497k7.m898q();
                                        if (sM898q != s12 && sM898q != s11 && sM898q != s10) {
                                            if (sM898q != 2819 && sM898q != 2820) {
                                                c0497k7.m884O(i44);
                                                j10 = length2;
                                            }
                                            i46++;
                                            length2 = j10;
                                            s10 = 2817;
                                            s12 = 2192;
                                            s11 = 2816;
                                            i44 = 8;
                                        }
                                        j10 = length2;
                                        arrayList3.add(new C23275j.a((j10 - ((long) c23275j.f77758c)) - ((long) c0497k7.m896o()), c0497k7.m896o()));
                                        i46++;
                                        length2 = j10;
                                        s10 = 2817;
                                        s12 = 2192;
                                        s11 = 2816;
                                        i44 = 8;
                                    }
                                    if (arrayList3.isEmpty()) {
                                        c8175e.f28370a = 0L;
                                    } else {
                                        c23275j.f77757b = i18;
                                        c8175e.f28370a = ((C23275j.a) arrayList3.get(0)).f77759a;
                                    }
                                } else {
                                    if (i43 != i18) {
                                        throw new IllegalStateException();
                                    }
                                    long position4 = interfaceC8201o.getPosition();
                                    int length3 = (int) ((interfaceC8201o.getLength() - interfaceC8201o.getPosition()) - ((long) c23275j.f77758c));
                                    C0497K c0497k8 = new C0497K(length3);
                                    interfaceC8201o.readFully(c0497k8.f1631a, i19, length3);
                                    int i47 = i19;
                                    while (i47 < arrayList3.size()) {
                                        C23275j.a aVar3 = (C23275j.a) arrayList3.get(i47);
                                        c0497k8.m883N((int) (aVar3.f77759a - position4));
                                        c0497k8.m884O(i21);
                                        int iM896o = c0497k8.m896o();
                                        Charset charset = StandardCharsets.UTF_8;
                                        String strM906y = c0497k8.m906y(iM896o, charset);
                                        int i48 = i21;
                                        switch (strM906y.hashCode()) {
                                            case -1711564334:
                                                if (strM906y.equals("SlowMotion_Data")) {
                                                    i14 = 0;
                                                }
                                                switch (i14) {
                                                    case 0:
                                                        c11 = 2192;
                                                        break;
                                                    case 1:
                                                        c11 = 2819;
                                                        break;
                                                    case 2:
                                                        c11 = 2816;
                                                        break;
                                                    case 3:
                                                        c11 = 2820;
                                                        break;
                                                    case 4:
                                                        c11 = 2817;
                                                        break;
                                                    default:
                                                        throw C25701B.m32071a(null, "Invalid SEF name");
                                                }
                                                i15 = aVar3.f77760b - (iM896o + 8);
                                                if (c11 != 2192) {
                                                    arrayList = new ArrayList();
                                                    listM8704b = C23275j.f77755e.m8704b(c0497k8.m906y(i15, charset));
                                                    for (i16 = 0; i16 < listM8704b.size(); i16++) {
                                                        listM8704b2 = C23275j.f77754d.m8704b(listM8704b.get(i16));
                                                        if (listM8704b2.size() == i18) {
                                                            throw C25701B.m32071a(null, null);
                                                        }
                                                        try {
                                                            arrayList.add(new C21048b.a(1 << (Integer.parseInt(listM8704b2.get(2)) - 1), Long.parseLong(listM8704b2.get(0)), Long.parseLong(listM8704b2.get(1))));
                                                        } catch (NumberFormatException e10) {
                                                            throw C25701B.m32071a(e10, null);
                                                        }
                                                    }
                                                    arrayList2.add(new C21048b(arrayList));
                                                } else if (c11 != 2816 && c11 != 2817 && c11 != 2819 && c11 != 2820) {
                                                    throw new IllegalStateException();
                                                }
                                                i47++;
                                                i21 = i48;
                                                break;
                                            case -1332107749:
                                                if (strM906y.equals("Super_SlowMotion_Edit_Data")) {
                                                    i14 = 1;
                                                }
                                                switch (i14) {
                                                    case 0:
                                                        c11 = 2192;
                                                        break;
                                                    case 1:
                                                        c11 = 2819;
                                                        break;
                                                    case 2:
                                                        c11 = 2816;
                                                        break;
                                                    case 3:
                                                        c11 = 2820;
                                                        break;
                                                    case 4:
                                                        c11 = 2817;
                                                        break;
                                                    default:
                                                        throw C25701B.m32071a(null, "Invalid SEF name");
                                                }
                                                i15 = aVar3.f77760b - (iM896o + 8);
                                                if (c11 != 2192) {
                                                    arrayList = new ArrayList();
                                                    listM8704b = C23275j.f77755e.m8704b(c0497k8.m906y(i15, charset));
                                                    while (i16 < listM8704b.size()) {
                                                        listM8704b2 = C23275j.f77754d.m8704b(listM8704b.get(i16));
                                                        if (listM8704b2.size() == i18) {
                                                            throw C25701B.m32071a(null, null);
                                                        }
                                                        arrayList.add(new C21048b.a(1 << (Integer.parseInt(listM8704b2.get(2)) - 1), Long.parseLong(listM8704b2.get(0)), Long.parseLong(listM8704b2.get(1))));
                                                    }
                                                    arrayList2.add(new C21048b(arrayList));
                                                } else if (c11 != 2816) {
                                                    throw new IllegalStateException();
                                                }
                                                i47++;
                                                i21 = i48;
                                                break;
                                            case -1251387154:
                                                if (strM906y.equals("Super_SlowMotion_Data")) {
                                                    i14 = 2;
                                                }
                                                switch (i14) {
                                                    case 0:
                                                        c11 = 2192;
                                                        break;
                                                    case 1:
                                                        c11 = 2819;
                                                        break;
                                                    case 2:
                                                        c11 = 2816;
                                                        break;
                                                    case 3:
                                                        c11 = 2820;
                                                        break;
                                                    case 4:
                                                        c11 = 2817;
                                                        break;
                                                    default:
                                                        throw C25701B.m32071a(null, "Invalid SEF name");
                                                }
                                                i15 = aVar3.f77760b - (iM896o + 8);
                                                if (c11 != 2192) {
                                                    arrayList = new ArrayList();
                                                    listM8704b = C23275j.f77755e.m8704b(c0497k8.m906y(i15, charset));
                                                    while (i16 < listM8704b.size()) {
                                                        listM8704b2 = C23275j.f77754d.m8704b(listM8704b.get(i16));
                                                        if (listM8704b2.size() == i18) {
                                                            throw C25701B.m32071a(null, null);
                                                        }
                                                        arrayList.add(new C21048b.a(1 << (Integer.parseInt(listM8704b2.get(2)) - 1), Long.parseLong(listM8704b2.get(0)), Long.parseLong(listM8704b2.get(1))));
                                                    }
                                                    arrayList2.add(new C21048b(arrayList));
                                                } else if (c11 != 2816) {
                                                    throw new IllegalStateException();
                                                }
                                                i47++;
                                                i21 = i48;
                                                break;
                                            case -830665521:
                                                if (strM906y.equals("Super_SlowMotion_Deflickering_On")) {
                                                    i14 = i18;
                                                }
                                                switch (i14) {
                                                    case 0:
                                                        c11 = 2192;
                                                        break;
                                                    case 1:
                                                        c11 = 2819;
                                                        break;
                                                    case 2:
                                                        c11 = 2816;
                                                        break;
                                                    case 3:
                                                        c11 = 2820;
                                                        break;
                                                    case 4:
                                                        c11 = 2817;
                                                        break;
                                                    default:
                                                        throw C25701B.m32071a(null, "Invalid SEF name");
                                                }
                                                i15 = aVar3.f77760b - (iM896o + 8);
                                                if (c11 != 2192) {
                                                    arrayList = new ArrayList();
                                                    listM8704b = C23275j.f77755e.m8704b(c0497k8.m906y(i15, charset));
                                                    while (i16 < listM8704b.size()) {
                                                        listM8704b2 = C23275j.f77754d.m8704b(listM8704b.get(i16));
                                                        if (listM8704b2.size() == i18) {
                                                            throw C25701B.m32071a(null, null);
                                                        }
                                                        arrayList.add(new C21048b.a(1 << (Integer.parseInt(listM8704b2.get(2)) - 1), Long.parseLong(listM8704b2.get(0)), Long.parseLong(listM8704b2.get(1))));
                                                    }
                                                    arrayList2.add(new C21048b(arrayList));
                                                } else if (c11 != 2816) {
                                                    throw new IllegalStateException();
                                                }
                                                i47++;
                                                i21 = i48;
                                                break;
                                            case 1760745220:
                                                if (strM906y.equals("Super_SlowMotion_BGM")) {
                                                    i14 = i48;
                                                }
                                                switch (i14) {
                                                    case 0:
                                                        c11 = 2192;
                                                        break;
                                                    case 1:
                                                        c11 = 2819;
                                                        break;
                                                    case 2:
                                                        c11 = 2816;
                                                        break;
                                                    case 3:
                                                        c11 = 2820;
                                                        break;
                                                    case 4:
                                                        c11 = 2817;
                                                        break;
                                                    default:
                                                        throw C25701B.m32071a(null, "Invalid SEF name");
                                                }
                                                i15 = aVar3.f77760b - (iM896o + 8);
                                                if (c11 != 2192) {
                                                    arrayList = new ArrayList();
                                                    listM8704b = C23275j.f77755e.m8704b(c0497k8.m906y(i15, charset));
                                                    while (i16 < listM8704b.size()) {
                                                        listM8704b2 = C23275j.f77754d.m8704b(listM8704b.get(i16));
                                                        if (listM8704b2.size() == i18) {
                                                            throw C25701B.m32071a(null, null);
                                                        }
                                                        arrayList.add(new C21048b.a(1 << (Integer.parseInt(listM8704b2.get(2)) - 1), Long.parseLong(listM8704b2.get(0)), Long.parseLong(listM8704b2.get(1))));
                                                    }
                                                    arrayList2.add(new C21048b(arrayList));
                                                } else if (c11 != 2816) {
                                                    throw new IllegalStateException();
                                                }
                                                i47++;
                                                i21 = i48;
                                                break;
                                        }
                                        i14 = -1;
                                        switch (i14) {
                                            case 0:
                                                c11 = 2192;
                                                break;
                                            case 1:
                                                c11 = 2819;
                                                break;
                                            case 2:
                                                c11 = 2816;
                                                break;
                                            case 3:
                                                c11 = 2820;
                                                break;
                                            case 4:
                                                c11 = 2817;
                                                break;
                                            default:
                                                throw C25701B.m32071a(null, "Invalid SEF name");
                                        }
                                        i15 = aVar3.f77760b - (iM896o + 8);
                                        if (c11 != 2192) {
                                            arrayList = new ArrayList();
                                            listM8704b = C23275j.f77755e.m8704b(c0497k8.m906y(i15, charset));
                                            while (i16 < listM8704b.size()) {
                                                listM8704b2 = C23275j.f77754d.m8704b(listM8704b.get(i16));
                                                if (listM8704b2.size() == i18) {
                                                    throw C25701B.m32071a(null, null);
                                                }
                                                arrayList.add(new C21048b.a(1 << (Integer.parseInt(listM8704b2.get(2)) - 1), Long.parseLong(listM8704b2.get(0)), Long.parseLong(listM8704b2.get(1))));
                                            }
                                            arrayList2.add(new C21048b(arrayList));
                                        } else if (c11 != 2816) {
                                            throw new IllegalStateException();
                                        }
                                        i47++;
                                        i21 = i48;
                                    }
                                    c8175e.f28370a = 0L;
                                }
                            } else {
                                C0497K c0497k9 = new C0497K(8);
                                interfaceC8201o.readFully(c0497k9.f1631a, i19, 8);
                                c23275j.f77758c = c0497k9.m896o() + 8;
                                if (c0497k9.m894m() != 1397048916) {
                                    c8175e.f28370a = 0L;
                                } else {
                                    c8175e.f28370a = interfaceC8201o.getPosition() - ((long) (c23275j.f77758c - 12));
                                    c23275j.f77757b = 2;
                                }
                            }
                            i13 = 1;
                        } else {
                            long length4 = interfaceC8201o.getLength();
                            c8175e.f28370a = (length4 == -1 || length4 < 8) ? 0L : length4 - 8;
                            i13 = 1;
                            c23275j.f77757b = 1;
                        }
                        if (c8175e.f28370a != 0) {
                            return i13;
                        }
                        this.f77726l = 0;
                        this.f77729o = 0;
                        return i13;
                    }
                    long j28 = this.f77728n - ((long) this.f77729o);
                    long position5 = interfaceC8201o.getPosition() + j28;
                    C0497K c0497k10 = this.f77730p;
                    if (c0497k10 != null) {
                        interfaceC8201o.readFully(c0497k10.f1631a, this.f77729o, (int) j28);
                        if (this.f77727m == 1718909296) {
                            this.f77736v = true;
                            c0497k10.m883N(8);
                            int iM894m2 = c0497k10.m894m();
                            int i49 = iM894m2 != 1751476579 ? iM894m2 != 1903435808 ? 0 : 1 : 2;
                            if (i49 == 0) {
                                c0497k10.m884O(4);
                                do {
                                    if (c0497k10.m885a() <= 0) {
                                        i49 = 0;
                                        break;
                                    }
                                    int iM894m3 = c0497k10.m894m();
                                    i49 = iM894m3 != 1751476579 ? iM894m3 != 1903435808 ? 0 : 1 : 2;
                                } while (i49 == 0);
                            }
                            this.f77713E = i49;
                        } else if (!arrayDeque.isEmpty()) {
                            arrayDeque.peek().f2548c.add(new AbstractC0776d.b(this.f77727m, c0497k10));
                        }
                    } else {
                        if (!this.f77736v && this.f77727m == 1835295092) {
                            this.f77713E = 1;
                        }
                        if (j28 < 262144) {
                            interfaceC8201o.skipFully((int) j28);
                        } else {
                            c8175e.f28370a = interfaceC8201o.getPosition() + j28;
                            z10 = true;
                        }
                        m29586f(position5);
                        if (this.f77737w) {
                            this.f77739y = true;
                            c8175e.f28370a = this.f77738x;
                            this.f77737w = false;
                            z10 = true;
                        }
                        if (z10 || this.f77726l == 2) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        if (z11) {
                            return 1;
                        }
                        i19 = 0;
                        i20 = 2;
                        i21 = 4;
                        z14 = true;
                    }
                    z10 = false;
                    m29586f(position5);
                    if (this.f77737w) {
                        this.f77739y = true;
                        c8175e.f28370a = this.f77738x;
                        this.f77737w = false;
                        z10 = true;
                    }
                    if (z10) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        return 1;
                    }
                    i19 = 0;
                    i20 = 2;
                    i21 = 4;
                    z14 = true;
                }
            }
        }
        return -1;
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: e */
    public final List mo10740e() {
        return this.f77725k;
    }

    /* JADX WARN: Code duplicated, block: B:164:0x0300  */
    /* JADX WARN: Code duplicated, block: B:165:0x0311  */
    /* JADX WARN: Code duplicated, block: B:167:0x0316  */
    /* JADX WARN: Code duplicated, block: B:174:0x032b  */
    /* JADX WARN: Code duplicated, block: B:176:0x032f  */
    /* JADX WARN: Code duplicated, block: B:179:0x034e  */
    /* JADX WARN: Code duplicated, block: B:181:0x0357  */
    /* JADX WARN: Code duplicated, block: B:184:0x0365 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:20:0x006e  */
    /* JADX WARN: Code duplicated, block: B:258:0x0130 A[EDGE_INSN: B:258:0x0130->B:74:0x0130 BREAK  A[LOOP:9: B:62:0x00ff->B:72:0x0129], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:72:0x0129 A[LOOP:9: B:62:0x00ff->B:72:0x0129, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v30, types: [int] */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v24, types: [int] */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX INFO: renamed from: f */
    public final void m29586f(long j10) throws C25701B {
        ?? r10;
        int i10;
        ArrayList arrayList;
        C25747z c25747zM29562f;
        ArrayDeque<AbstractC0776d.a> arrayDeque;
        boolean z10;
        C25747z c25747zM29566j;
        long[][] jArr;
        String str;
        ArrayList arrayList2;
        int i11;
        long j11;
        ?? r11;
        C25747z c25747z;
        ArrayList arrayList3;
        C25747z c25747z2;
        C25747z c25747z3;
        C25747z c25747z4;
        int i12;
        int i13;
        int i14;
        C25747z.a aVar;
        C25747z.a aVar2;
        C25747z.a aVar3;
        ?? r13;
        int i15 = 0;
        int i16 = 1;
        while (true) {
            ArrayDeque<AbstractC0776d.a> arrayDeque2 = this.f77722h;
            if (arrayDeque2.isEmpty() || arrayDeque2.peek().f2547b != j10) {
                break;
            }
            AbstractC0776d.a aVarPop = arrayDeque2.pop();
            if (aVarPop.f2546a == 1836019574) {
                AbstractC0776d.a aVarM1408b = aVarPop.m1408b(Atom.TYPE_meta);
                ArrayList arrayList4 = new ArrayList();
                boolean z11 = this.f77717c;
                long j12 = 0;
                int i17 = this.f77716b;
                if (aVarM1408b != null) {
                    c25747zM29562f = C23267b.m29562f(aVarM1408b);
                    if (this.f77739y) {
                        c25747zM29562f.getClass();
                        C25747z.a[] aVarArr = c25747zM29562f.f89172a;
                        int length = aVarArr.length;
                        int i18 = i15;
                        while (true) {
                            if (i18 >= length) {
                                aVar2 = null;
                                break;
                            }
                            C25747z.a aVar4 = aVarArr[i18];
                            if (C0774b.class.isAssignableFrom(aVar4.getClass())) {
                                aVar2 = (C25747z.a) C0774b.class.cast(aVar4);
                                if (!((C0774b) aVar2).f2541a.equals("auxiliary.tracks.interleaved")) {
                                    aVar2 = null;
                                }
                            } else {
                                aVar2 = null;
                            }
                            if (aVar2 != null) {
                                break;
                            } else {
                                i18 += i16;
                            }
                        }
                        C0774b c0774b = (C0774b) aVar2;
                        if (c0774b != null && c0774b.f2542b[i15] == 0) {
                            this.f77709A = this.f77738x + 16;
                        }
                        int length2 = aVarArr.length;
                        int i19 = i15;
                        while (true) {
                            if (i19 >= length2) {
                                aVar3 = null;
                                break;
                            }
                            C25747z.a aVar5 = aVarArr[i19];
                            if (C0774b.class.isAssignableFrom(aVar5.getClass())) {
                                aVar3 = (C25747z.a) C0774b.class.cast(aVar5);
                                if (!((C0774b) aVar3).f2541a.equals("auxiliary.tracks.map")) {
                                    aVar3 = null;
                                }
                            } else {
                                aVar3 = null;
                            }
                            if (aVar3 != null) {
                                break;
                            } else {
                                i19 += i16;
                            }
                        }
                        C0774b c0774b2 = (C0774b) aVar3;
                        c0774b2.getClass();
                        ArrayList arrayListM1406b = c0774b2.m1406b();
                        ArrayList arrayList5 = new ArrayList(arrayListM1406b.size());
                        for (int i20 = i15; i20 < arrayListM1406b.size(); i20 += i16) {
                            int iIntValue = ((Integer) arrayListM1406b.get(i20)).intValue();
                            if (iIntValue == 0) {
                                r13 = i16;
                            } else if (iIntValue != i16) {
                                r13 = 3;
                                if (iIntValue != 2) {
                                    r13 = iIntValue != 3 ? i15 : 4;
                                }
                            } else {
                                r13 = 2;
                            }
                            arrayList5.add(Integer.valueOf((int) r13));
                        }
                        i10 = i15;
                        arrayList = arrayList5;
                    } else {
                        if (c25747zM29562f == null || (i17 & 64) == 0) {
                            i10 = i15;
                        } else {
                            C25747z.a[] aVarArr2 = c25747zM29562f.f89172a;
                            int length3 = aVarArr2.length;
                            int i21 = i15;
                            while (true) {
                                if (i21 >= length3) {
                                    i10 = i15;
                                    aVar = null;
                                    break;
                                }
                                C25747z.a aVar6 = aVarArr2[i21];
                                if (C0774b.class.isAssignableFrom(aVar6.getClass())) {
                                    aVar = (C25747z.a) C0774b.class.cast(aVar6);
                                    i10 = i15;
                                    if (!((C0774b) aVar).f2541a.equals("auxiliary.tracks.offset")) {
                                    }
                                    if (aVar != null) {
                                        break;
                                    }
                                    i21 += i16;
                                    i15 = i10;
                                } else {
                                    i10 = i15;
                                }
                                aVar = null;
                                if (aVar != null) {
                                    break;
                                    break;
                                } else {
                                    i21 += i16;
                                    i15 = i10;
                                }
                            }
                            C0774b c0774b3 = (C0774b) aVar;
                            if (c0774b3 != null) {
                                long jM876G = new C0497K(c0774b3.f2542b).m876G();
                                if (jM876G > 0) {
                                    this.f77738x = jM876G;
                                    this.f77737w = i16;
                                    arrayDeque = arrayDeque2;
                                    z10 = z11;
                                }
                                arrayDeque.clear();
                                r10 = 1;
                                r10 = 1;
                                r10 = 1;
                                this.f77740z = true;
                                if (this.f77737w && !z10) {
                                    this.f77726l = 2;
                                }
                            }
                        }
                        arrayList = arrayList4;
                    }
                } else {
                    i10 = i15;
                    arrayList = arrayList4;
                    c25747zM29562f = null;
                }
                ArrayList arrayList6 = new ArrayList();
                ?? r12 = this.f77713E == i16 ? i16 : i10;
                C8212z c8212z = new C8212z();
                AbstractC0776d.b bVarM1409c = aVarPop.m1409c(Atom.TYPE_udta);
                if (bVarM1409c != null) {
                    c25747zM29566j = C23267b.m29566j(bVarM1409c);
                    c8212z.m10751b(c25747zM29566j);
                } else {
                    c25747zM29566j = null;
                }
                AbstractC0776d.b bVarM1409c2 = aVarPop.m1409c(Atom.TYPE_mvhd);
                bVarM1409c2.getClass();
                C25747z.a[] aVarArr3 = new C25747z.a[i16];
                aVarArr3[i10] = C23267b.m29563g(bVarM1409c2.f2550b);
                C25747z c25747z5 = new C25747z(aVarArr3);
                ?? r14 = (i17 & 1) != 0 ? i16 : i10;
                ?? r19 = i16;
                C25747z c25747z6 = c25747zM29566j;
                z10 = z11;
                C25747z c25747z7 = c25747z5;
                ArrayList arrayListM29565i = C23267b.m29565i(aVarPop, c8212z, C16311C.TIME_UNSET, null, r14, r12, new C1358d(7), this.f77717c);
                if (this.f77739y) {
                    ?? r15 = arrayList.size() == arrayListM29565i.size() ? r19 == true ? 1 : 0 : i10;
                    Locale locale = Locale.US;
                    C1255m.m2210x(C0230b.m479a("The number of auxiliary track types from metadata (", arrayList.size(), ") is not same as the number of auxiliary tracks (", arrayListM29565i.size(), ")"), r15);
                }
                String strM6266j = C4130u0.m6266j(arrayListM29565i);
                int i22 = i10;
                int i23 = i22;
                long j13 = C16311C.TIME_UNSET;
                int size = -1;
                ?? r110 = r19;
                while (i22 < arrayListM29565i.size()) {
                    C23280o c23280o = (C23280o) arrayListM29565i.get(i22);
                    if (c23280o.f77797b == 0) {
                        arrayList2 = arrayList;
                        c25747z4 = c25747zM29562f;
                        str = strM6266j;
                        i11 = i22;
                        c25747z3 = c25747z7;
                    } else {
                        InterfaceC8202p interfaceC8202p = this.f77710B;
                        int i24 = i23 + 1;
                        C23277l c23277l = c23280o.f77796a;
                        str = strM6266j;
                        InterfaceC8183M interfaceC8183MTrack = interfaceC8202p.track(i23, c23277l.f77763b);
                        b bVar = new b(c23277l, c23280o, interfaceC8183MTrack);
                        C25747z c25747z8 = c25747zM29562f;
                        long j14 = c23277l.f77766e;
                        if (j14 == C16311C.TIME_UNSET) {
                            j14 = c23280o.f77804i;
                        }
                        interfaceC8183MTrack.mo10697g(j14);
                        long jMax = Math.max(j13, j14);
                        C25739r c25739r = c23277l.f77768g;
                        boolean zEquals = MimeTypes.AUDIO_TRUEHD.equals(c25739r.f88847o);
                        int i25 = c23280o.f77800e;
                        int i26 = zEquals ? i25 * 16 : i25 + 30;
                        C25739r.a aVarM32155a = c25739r.m32155a();
                        aVarM32155a.f88894o = i26;
                        int i27 = c23277l.f77763b;
                        if (i27 == 2) {
                            int i28 = i17 & 8;
                            int i29 = c25739r.f88838f;
                            if (i28 != 0) {
                                i29 |= size == -1 ? r110 : 2;
                            }
                            if (this.f77739y) {
                                i29 |= 32768;
                                aVarM32155a.f88886g = ((Integer) arrayList.get(i22)).intValue();
                            }
                            aVarM32155a.f88885f = i29;
                        }
                        String str2 = c25739r.f88847o;
                        if (C25700A.m32068m(str2)) {
                            long[] jArr2 = c23280o.f77801f;
                            arrayList2 = arrayList;
                            if (jArr2.length > 0) {
                                int[] iArr = c23280o.f77803h;
                                boolean z12 = c23280o.f77805j;
                                int iMin = Math.min(z12 ? c23280o.f77797b : iArr.length, 20);
                                C1255m.m2211y(j14 != C16311C.TIME_UNSET ? r110 : i10);
                                i11 = i22;
                                long jMin = Math.min(j14, 10000000L);
                                int i30 = i10;
                                int i31 = i30;
                                int i32 = -1;
                                while (i30 < iMin) {
                                    int i33 = z12 ? i30 : iArr[i30];
                                    long j15 = jArr2[i33];
                                    if (j15 > jMin) {
                                        break;
                                    }
                                    if (j15 >= 0) {
                                        i14 = iMin;
                                        int i34 = c23280o.f77799d[i33];
                                        if (i34 > i31) {
                                            i31 = i34;
                                            i32 = i33;
                                        }
                                    } else {
                                        i14 = iMin;
                                    }
                                    i30++;
                                    iMin = i14;
                                }
                                if (i32 != -1) {
                                    j11 = jArr2[i32];
                                }
                                if (j11 != C16311C.TIME_UNSET) {
                                    C19092c c19092c = new C19092c(j11);
                                    int i35 = r110;
                                    C25747z.a[] aVarArr4 = new C25747z.a[i35];
                                    aVarArr4[i10] = c19092c;
                                    c25747z = new C25747z(aVarArr4);
                                    r11 = i35;
                                } else {
                                    r11 = r110;
                                    c25747z = null;
                                }
                                if (i27 == r11 && (i12 = c8212z.f28538a) != -1 && (i13 = c8212z.f28539b) != -1) {
                                    aVarM32155a.f88867I = i12;
                                    aVarM32155a.f88868J = i13;
                                }
                                arrayList3 = this.f77724j;
                                if (arrayList3.isEmpty()) {
                                    c25747z2 = null;
                                } else {
                                    c25747z2 = new C25747z(arrayList3);
                                }
                                c25747z3 = c25747z7;
                                C25747z[] c25747zArr = {c25747z2, c25747z6, c25747z3, c25747z};
                                c25747z4 = c25747z8;
                                C23271f.m29585f(i27, c25747z4, aVarM32155a, c25739r.f88844l, c25747zArr);
                                aVarM32155a.f88892m = C25700A.m32069n(str);
                                if (Objects.equals(str2, MimeTypes.AUDIO_MPEG)) {
                                    bVar.f77749f = new C25739r(aVarM32155a);
                                } else {
                                    bVar.f77746c.mo5385f(new C25739r(aVarM32155a));
                                }
                                if (i27 == 2 && size == -1) {
                                    size = arrayList6.size();
                                }
                                arrayList6.add(bVar);
                                i23 = i24;
                                j13 = jMax;
                            }
                            j11 = -9223372036854775807L;
                            if (j11 != C16311C.TIME_UNSET) {
                                C19092c c19092c2 = new C19092c(j11);
                                int i36 = r110;
                                C25747z.a[] aVarArr5 = new C25747z.a[i36];
                                aVarArr5[i10] = c19092c2;
                                c25747z = new C25747z(aVarArr5);
                                r11 = i36;
                            } else {
                                r11 = r110;
                                c25747z = null;
                            }
                            if (i27 == r11) {
                                aVarM32155a.f88867I = i12;
                                aVarM32155a.f88868J = i13;
                            }
                            arrayList3 = this.f77724j;
                            if (arrayList3.isEmpty()) {
                                c25747z2 = null;
                            } else {
                                c25747z2 = new C25747z(arrayList3);
                            }
                            c25747z3 = c25747z7;
                            C25747z[] c25747zArr2 = {c25747z2, c25747z6, c25747z3, c25747z};
                            c25747z4 = c25747z8;
                            C23271f.m29585f(i27, c25747z4, aVarM32155a, c25739r.f88844l, c25747zArr2);
                            aVarM32155a.f88892m = C25700A.m32069n(str);
                            if (Objects.equals(str2, MimeTypes.AUDIO_MPEG)) {
                                bVar.f77749f = new C25739r(aVarM32155a);
                            } else {
                                bVar.f77746c.mo5385f(new C25739r(aVarM32155a));
                            }
                            if (i27 == 2) {
                                size = arrayList6.size();
                            }
                            arrayList6.add(bVar);
                            i23 = i24;
                            j13 = jMax;
                        } else {
                            arrayList2 = arrayList;
                        }
                        i11 = i22;
                        j11 = -9223372036854775807L;
                        if (j11 != C16311C.TIME_UNSET) {
                            C19092c c19092c3 = new C19092c(j11);
                            int i37 = r110;
                            C25747z.a[] aVarArr6 = new C25747z.a[i37];
                            aVarArr6[i10] = c19092c3;
                            c25747z = new C25747z(aVarArr6);
                            r11 = i37;
                        } else {
                            r11 = r110;
                            c25747z = null;
                        }
                        if (i27 == r11) {
                            aVarM32155a.f88867I = i12;
                            aVarM32155a.f88868J = i13;
                        }
                        arrayList3 = this.f77724j;
                        if (arrayList3.isEmpty()) {
                            c25747z2 = null;
                        } else {
                            c25747z2 = new C25747z(arrayList3);
                        }
                        c25747z3 = c25747z7;
                        C25747z[] c25747zArr3 = {c25747z2, c25747z6, c25747z3, c25747z};
                        c25747z4 = c25747z8;
                        C23271f.m29585f(i27, c25747z4, aVarM32155a, c25739r.f88844l, c25747zArr3);
                        aVarM32155a.f88892m = C25700A.m32069n(str);
                        if (Objects.equals(str2, MimeTypes.AUDIO_MPEG)) {
                            bVar.f77749f = new C25739r(aVarM32155a);
                        } else {
                            bVar.f77746c.mo5385f(new C25739r(aVarM32155a));
                        }
                        if (i27 == 2) {
                            size = arrayList6.size();
                        }
                        arrayList6.add(bVar);
                        i23 = i24;
                        j13 = jMax;
                    }
                    i22 = i11 + 1;
                    c25747z7 = c25747z3;
                    c25747zM29562f = c25747z4;
                    arrayDeque2 = arrayDeque2;
                    arrayListM29565i = arrayListM29565i;
                    strM6266j = str;
                    arrayList = arrayList2;
                    r110 = 1;
                }
                arrayDeque = arrayDeque2;
                int i38 = -1;
                b[] bVarArr = (b[]) arrayList6.toArray(new b[i10]);
                this.f77711C = bVarArr;
                if (z10) {
                    jArr = null;
                } else {
                    jArr = new long[bVarArr.length][];
                    int[] iArr2 = new int[bVarArr.length];
                    long[] jArr3 = new long[bVarArr.length];
                    boolean[] zArr = new boolean[bVarArr.length];
                    for (int i39 = 0; i39 < bVarArr.length; i39++) {
                        jArr[i39] = new long[bVarArr[i39].f77745b.f77797b];
                        jArr3[i39] = bVarArr[i39].f77745b.f77801f[0];
                    }
                    int i40 = 0;
                    while (i40 < bVarArr.length) {
                        int i41 = i38;
                        long j16 = Long.MAX_VALUE;
                        for (int i42 = 0; i42 < bVarArr.length; i42++) {
                            if (!zArr[i42]) {
                                long j17 = jArr3[i42];
                                if (j17 <= j16) {
                                    i41 = i42;
                                    j16 = j17;
                                }
                            }
                        }
                        int i43 = iArr2[i41];
                        long[] jArr4 = jArr[i41];
                        jArr4[i43] = j12;
                        C23280o c23280o2 = bVarArr[i41].f77745b;
                        b[] bVarArr2 = bVarArr;
                        j12 += (long) c23280o2.f77799d[i43];
                        int i44 = i43 + 1;
                        iArr2[i41] = i44;
                        if (i44 < jArr4.length) {
                            jArr3[i41] = c23280o2.f77801f[i44];
                        } else {
                            zArr[i41] = true;
                            i40++;
                        }
                        bVarArr = bVarArr2;
                        i38 = -1;
                    }
                }
                this.f77712D = jArr;
                this.f77710B.endTracks();
                this.f77710B.mo5365b(new a(j13, this.f77711C, size));
                arrayDeque.clear();
                r10 = 1;
                r10 = 1;
                r10 = 1;
                this.f77740z = true;
                if (this.f77737w) {
                }
            } else {
                r10 = i16;
                if (!arrayDeque2.isEmpty()) {
                    arrayDeque2.peek().f2549d.add(aVarPop);
                }
            }
            i16 = r10;
            i15 = 0;
        }
        if (this.f77726l != 2) {
            this.f77726l = 0;
            this.f77729o = 0;
        }
    }

    @Override // p521Z3.InterfaceC8200n
    public final void seek(long j10, long j11) {
        this.f77722h.clear();
        this.f77729o = 0;
        this.f77731q = -1;
        this.f77732r = 0;
        this.f77733s = 0;
        this.f77734t = 0;
        this.f77735u = false;
        this.f77740z = false;
        if (j10 == 0) {
            if (this.f77726l != 3) {
                this.f77726l = 0;
                this.f77729o = 0;
                return;
            } else {
                C23275j c23275j = this.f77723i;
                c23275j.f77756a.clear();
                c23275j.f77757b = 0;
                this.f77724j.clear();
                return;
            }
        }
        for (b bVar : this.f77711C) {
            C23280o c23280o = bVar.f77745b;
            int iM29594a = c23280o.m29594a(j11);
            if (iM29594a == -1) {
                iM29594a = c23280o.m29595b(j11);
            }
            bVar.f77748e = iM29594a;
            C8184N c8184n = bVar.f77747d;
            if (c8184n != null) {
                c8184n.f28396b = false;
                c8184n.f28397c = 0;
            }
        }
    }

    @Override // p521Z3.InterfaceC8200n
    public final void release() {
    }
}
