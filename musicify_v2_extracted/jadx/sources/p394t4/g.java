package p394t4;

import C3.K;
import D3.d;
import F3.m;
import J3.C1365w;
import Nj.C1727u0;
import Uf.E;
import Uf.l0;
import Z3.C2795c;
import Z3.D;
import Z3.F;
import Z3.G;
import Z3.InterfaceC2806n;
import Z3.InterfaceC2807o;
import Z3.InterfaceC2808p;
import Z3.J;
import Z3.M;
import Z3.N;
import com.google.android.exoplayer2.C;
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
import p176i4.c;
import p450w4.n;
import p450w4.o;
import p509z3.A;
import p509z3.B;
import p509z3.r;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements InterfaceC2806n {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f75969A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public InterfaceC2808p f75970B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public b[] f75971C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public long[][] f75972D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f75973E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public p176i4.b f75974F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n.a f75975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f75976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f75977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final K f75978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final K f75979e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final K f75980f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final K f75981g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayDeque<d.a> f75982h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j f75983i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f75984j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public l0 f75985k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f75986m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f75987n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f75988o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public K f75989p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f75990q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f75991r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f75992s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f75993t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f75994u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f75995v;
    public boolean w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f75996x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f75997y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f75998z;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f75999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b[] f76000b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f76001c;

        public a(long j10, b[] bVarArr, int i10) {
            this.f75999a = j10;
            this.f76000b = bVarArr;
            this.f76001c = i10;
        }

        @Override // Z3.F
        public final long getDurationUs() {
            return this.f75999a;
        }

        @Override // Z3.F
        public final F.a getSeekPoints(long j10) {
            long j11;
            long j12;
            long j13;
            int i10;
            int iB;
            long j14 = j10;
            b[] bVarArr = this.f76000b;
            int length = bVarArr.length;
            G g10 = G.f27979c;
            if (length == 0) {
                return new F.a(g10, g10);
            }
            int i11 = -1;
            int i12 = this.f76001c;
            long jMin = -1;
            if (i12 != -1) {
                o oVar = bVarArr[i12].f76003b;
                int iA = oVar.a(j14);
                if (iA == -1) {
                    iA = oVar.b(j14);
                }
                if (iA == -1) {
                    return new F.a(g10, g10);
                }
                long[] jArr = oVar.f76057f;
                long j15 = jArr[iA];
                long[] jArr2 = oVar.f76054c;
                j12 = jArr2[iA];
                if (j15 < j14) {
                    j11 = C.TIME_UNSET;
                    if (iA < oVar.f76053b - 1 && (iB = oVar.b(j14)) != -1 && iB != iA) {
                        j13 = jArr[iB];
                        jMin = jArr2[iB];
                    }
                    j14 = j15;
                } else {
                    j11 = C.TIME_UNSET;
                }
                j13 = j11;
                j14 = j15;
            } else {
                j11 = C.TIME_UNSET;
                j12 = Long.MAX_VALUE;
                j13 = -9223372036854775807L;
            }
            int i13 = 0;
            long jMin2 = j12;
            while (i13 < bVarArr.length) {
                if (i13 != i12) {
                    o oVar2 = bVarArr[i13].f76003b;
                    int iA2 = oVar2.a(j14);
                    if (iA2 == i11) {
                        iA2 = oVar2.b(j14);
                    }
                    long[] jArr3 = oVar2.f76054c;
                    if (iA2 != i11) {
                        jMin2 = Math.min(jArr3[iA2], jMin2);
                    }
                    if (j13 != j11) {
                        j13 = j13;
                        int iA3 = oVar2.a(j13);
                        i10 = -1;
                        if (iA3 == -1) {
                            iA3 = oVar2.b(j13);
                        }
                        if (iA3 != -1) {
                            jMin = Math.min(jArr3[iA3], jMin);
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
            G g11 = new G(j14, jMin2);
            return j13 == j11 ? new F.a(g11, g11) : new F.a(g11, new G(j13, jMin));
        }

        @Override // Z3.F
        public final boolean isSeekable() {
            return true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l f76002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final o f76003b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final M f76004c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final N f76005d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f76006e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public r f76007f;

        public b(l lVar, o oVar, M m10) {
            this.f76002a = lVar;
            this.f76003b = oVar;
            this.f76004c = m10;
            this.f76005d = MimeTypes.AUDIO_TRUEHD.equals(lVar.f76026g.f86915o) ? new N() : null;
        }
    }

    public g(n.a aVar, int i10) {
        this.f75975a = aVar;
        this.f75976b = i10;
        this.f75977c = (i10 & 256) != 0;
        E.b bVar = E.f22670b;
        this.f75985k = l0.f22820e;
        this.l = (i10 & 4) != 0 ? 3 : 0;
        this.f75983i = new j();
        this.f75984j = new ArrayList();
        this.f75981g = new K(16);
        this.f75982h = new ArrayDeque<>();
        this.f75978d = new K(D3.g.f2557a);
        this.f75979e = new K(6);
        this.f75980f = new K();
        this.f75990q = -1;
        this.f75970B = InterfaceC2808p.f28120q;
        this.f75971C = new b[0];
    }

    @Override // Z3.InterfaceC2806n
    public final void a(InterfaceC2808p interfaceC2808p) {
        if ((this.f75976b & 16) == 0) {
            interfaceC2808p = new o(interfaceC2808p, this.f75975a);
        }
        this.f75970B = interfaceC2808p;
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(InterfaceC2807o interfaceC2807o) throws IOException {
        l0 l0VarE;
        J jB = k.b(interfaceC2807o, false, (this.f75976b & 2) != 0);
        if (jB != null) {
            l0VarE = E.E(jB);
        } else {
            E.b bVar = E.f22670b;
            l0VarE = l0.f22820e;
        }
        this.f75985k = l0VarE;
        return jB == null;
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
    @Override // Z3.InterfaceC2806n
    public final int c(InterfaceC2807o interfaceC2807o, Z3.E e10) throws IOException {
        char c10;
        int i10;
        int i11;
        int i12;
        int iE;
        int iM;
        int i13;
        long j10;
        int i14;
        char c11;
        int i15;
        ArrayList arrayList;
        List<String> listB;
        int i16;
        List<String> listB2;
        boolean z10;
        boolean z11;
        d.a aVarPeek;
        boolean z12;
        int i17;
        boolean z13;
        int i18 = 3;
        int i19 = 0;
        int i20 = 2;
        int i21 = 4;
        boolean z14 = true;
        if (!this.f75977c || !this.f75998z) {
            while (true) {
                int i22 = this.l;
                ArrayDeque<d.a> arrayDeque = this.f75982h;
                K k10 = this.f75980f;
                int i23 = this.f75976b;
                if (i22 == 0) {
                    boolean z15 = z14;
                    int i24 = this.f75988o;
                    K k11 = this.f75981g;
                    if (i24 == 0) {
                        if (interfaceC2807o.readFully(k11.f1638a, 0, 8, z15)) {
                            this.f75988o = 8;
                            k11.N(0);
                            this.f75987n = k11.C();
                            this.f75986m = k11.m();
                        } else {
                            if (this.f75973E == 2 && (i23 & 2) != 0) {
                                M mTrack = this.f75970B.track(0, 4);
                                p176i4.b bVar = this.f75974F;
                                z zVar = bVar == null ? null : new z(bVar);
                                r.a aVar = new r.a();
                                aVar.f86957k = zVar;
                                C1365w.a(aVar, mTrack);
                                this.f75970B.endTracks();
                                this.f75970B.b(new F.b(C.TIME_UNSET));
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
                    long j11 = this.f75987n;
                    if (j11 == 1) {
                        interfaceC2807o.readFully(k11.f1638a, 8, 8);
                        this.f75988o += 8;
                        this.f75987n = k11.G();
                    } else if (j11 == 0) {
                        long length = interfaceC2807o.getLength();
                        if (length == -1 && (aVarPeek = arrayDeque.peek()) != null) {
                            length = aVarPeek.f2548b;
                        }
                        if (length != -1) {
                            this.f75987n = (length - interfaceC2807o.getPosition()) + ((long) this.f75988o);
                        }
                    }
                    long j12 = this.f75987n;
                    int i25 = this.f75988o;
                    long j13 = i25;
                    if (j12 < j13) {
                        if (this.f75986m != 1718773093 || i25 != 8) {
                            throw B.c("Atom size less than header length (unsupported).");
                        }
                        this.f75987n = j13;
                    }
                    int i26 = this.f75986m;
                    if (i26 == 1836019574 || i26 == 1953653099 || i26 == 1835297121 || i26 == 1835626086 || i26 == 1937007212 || i26 == 1701082227 || i26 == 1835365473 || i26 == 1635284069) {
                        z12 = true;
                        long position = interfaceC2807o.getPosition();
                        long j14 = this.f75987n;
                        long j15 = this.f75988o;
                        long j16 = (position + j14) - j15;
                        if (j14 != j15 && this.f75986m == 1835365473) {
                            k10.K(8);
                            interfaceC2807o.peekFully(k10.f1638a, 0, 8);
                            p394t4.b.a(k10);
                            interfaceC2807o.skipFully(k10.f1639b);
                            interfaceC2807o.resetPeekPosition();
                        }
                        arrayDeque.push(new d.a(this.f75986m, j16));
                        if (this.f75987n == this.f75988o) {
                            f(j16);
                        } else {
                            i17 = 0;
                            this.l = 0;
                            this.f75988o = 0;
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
                        m.y(i25 == 8);
                        m.y(this.f75987n <= 2147483647L);
                        K k12 = new K((int) this.f75987n);
                        System.arraycopy(k11.f1638a, 0, k12.f1638a, 0, 8);
                        this.f75989p = k12;
                        z12 = true;
                        this.l = 1;
                    } else {
                        long position2 = interfaceC2807o.getPosition();
                        long j17 = this.f75988o;
                        long j18 = position2 - j17;
                        if (this.f75986m == 1836086884) {
                            this.f75974F = new p176i4.b(0L, j18, C.TIME_UNSET, j18 + j17, this.f75987n - j17);
                        }
                        this.f75989p = null;
                        this.l = 1;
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
                            long position3 = interfaceC2807o.getPosition();
                            if (this.f75990q == -1) {
                                int i28 = -1;
                                int i29 = -1;
                                boolean z16 = true;
                                boolean z17 = true;
                                int i30 = 0;
                                long j19 = Long.MAX_VALUE;
                                long j20 = Long.MAX_VALUE;
                                long j21 = Long.MAX_VALUE;
                                while (true) {
                                    b[] bVarArr = this.f75971C;
                                    if (i30 >= bVarArr.length) {
                                        break;
                                    }
                                    b bVar2 = bVarArr[i30];
                                    int i31 = bVar2.f76006e;
                                    o oVar = bVar2.f76003b;
                                    if (i31 != oVar.f76053b) {
                                        long j22 = oVar.f76054c[i31];
                                        long[][] jArr = this.f75972D;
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
                                this.f75990q = i28;
                                if (i28 == -1) {
                                    return -1;
                                }
                            }
                            b bVar3 = this.f75971C[this.f75990q];
                            M m10 = bVar3.f76004c;
                            int i32 = bVar3.f76006e;
                            o oVar2 = bVar3.f76003b;
                            long j25 = oVar2.f76054c[i32] + this.f75969A;
                            int[] iArr = oVar2.f76055d;
                            int i33 = iArr[i32];
                            long j26 = (j25 - position3) + ((long) this.f75991r);
                            if (j26 < 0 || j26 >= 262144) {
                                e10.f27974a = j25;
                                return 1;
                            }
                            l lVar = bVar3.f76002a;
                            if (lVar.f76027h == 1) {
                                j26 += 8;
                                i33 -= 8;
                            }
                            interfaceC2807o.skipFully((int) j26);
                            r rVar = lVar.f76026g;
                            boolean zEquals = Objects.equals(rVar.f86915o, MimeTypes.VIDEO_H264);
                            String str = rVar.f86915o;
                            if (!zEquals ? !Objects.equals(str, MimeTypes.VIDEO_H265) || (i23 & 128) == 0 : (i23 & 32) == 0) {
                                c10 = 1;
                                this.f75994u = true;
                            } else {
                                c10 = 1;
                            }
                            int i34 = lVar.f76030k;
                            N n10 = bVar3.f76005d;
                            if (i34 == 0) {
                                if (MimeTypes.AUDIO_AC4.equals(str)) {
                                    if (this.f75992s == 0) {
                                        C2795c.a(i33, k10);
                                        i10 = 7;
                                        m10.b(7, k10);
                                        this.f75992s += 7;
                                    } else {
                                        i10 = 7;
                                    }
                                    i33 += i10;
                                } else if (bVar3.f76007f != null && Objects.equals(str, MimeTypes.AUDIO_MPEG)) {
                                    r rVar2 = bVar3.f76007f;
                                    k10.K(4);
                                    interfaceC2807o.peekFully(k10.f1638a, 0, 4);
                                    interfaceC2807o.resetPeekPosition();
                                    D.a aVar2 = new D.a();
                                    if (aVar2.a(k10.m()) && !Objects.equals(rVar2.f86915o, aVar2.f27968b)) {
                                        r.a aVarA = rVar2.a();
                                        String str2 = aVar2.f27968b;
                                        str2.getClass();
                                        aVarA.f86959n = A.n(str2);
                                        rVar2 = new r(aVarA);
                                    }
                                    bVar3.f76004c.f(rVar2);
                                    bVar3.f76007f = null;
                                } else if (n10 != null) {
                                    n10.c(interfaceC2807o);
                                }
                                while (true) {
                                    int i35 = this.f75992s;
                                    if (i35 >= i33) {
                                        break;
                                    }
                                    int iA = m10.a(interfaceC2807o, i33 - i35, false);
                                    this.f75991r += iA;
                                    this.f75992s += iA;
                                    this.f75993t -= iA;
                                }
                            } else {
                                K k13 = this.f75979e;
                                byte[] bArr = k13.f1638a;
                                bArr[0] = 0;
                                bArr[c10] = 0;
                                bArr[2] = 0;
                                int i36 = 4 - i34;
                                i33 += i36;
                                while (this.f75992s < i33) {
                                    int i37 = this.f75993t;
                                    if (i37 == 0) {
                                        if (this.f75994u) {
                                            i11 = i34;
                                        } else {
                                            i11 = i34;
                                            if (D3.g.e(rVar) + i34 <= iArr[i32] - this.f75991r) {
                                                iE = D3.g.e(rVar);
                                                i12 = i11 + iE;
                                            }
                                            interfaceC2807o.readFully(bArr, i36, i12);
                                            this.f75991r += i12;
                                            k13.N(0);
                                            iM = k13.m();
                                            if (iM >= 0) {
                                                throw B.a(null, "Invalid NAL length");
                                            }
                                            this.f75993t = iM - iE;
                                            K k14 = this.f75978d;
                                            k14.N(0);
                                            int i38 = i27;
                                            m10.b(i38, k14);
                                            this.f75992s += i38;
                                            if (iE > 0) {
                                                m10.b(iE, k13);
                                                this.f75992s += iE;
                                                if (D3.g.d(bArr, iE, rVar)) {
                                                    this.f75994u = true;
                                                }
                                            }
                                        }
                                        i12 = i11;
                                        iE = 0;
                                        interfaceC2807o.readFully(bArr, i36, i12);
                                        this.f75991r += i12;
                                        k13.N(0);
                                        iM = k13.m();
                                        if (iM >= 0) {
                                            throw B.a(null, "Invalid NAL length");
                                        }
                                        this.f75993t = iM - iE;
                                        K k15 = this.f75978d;
                                        k15.N(0);
                                        int i39 = i27;
                                        m10.b(i39, k15);
                                        this.f75992s += i39;
                                        if (iE > 0) {
                                            m10.b(iE, k13);
                                            this.f75992s += iE;
                                            if (D3.g.d(bArr, iE, rVar)) {
                                                this.f75994u = true;
                                            }
                                        }
                                    } else {
                                        i11 = i34;
                                        int iA2 = m10.a(interfaceC2807o, i37, false);
                                        this.f75991r += iA2;
                                        this.f75992s += iA2;
                                        this.f75993t -= iA2;
                                    }
                                    i34 = i11;
                                    i27 = 4;
                                }
                            }
                            int i40 = i33;
                            long j27 = oVar2.f76057f[i32];
                            int i41 = oVar2.f76058g[i32];
                            if (!this.f75994u) {
                                i41 |= 67108864;
                            }
                            int i42 = i41;
                            if (n10 != null) {
                                n10.b(m10, j27, i42, i40, 0, null);
                                if (i32 + 1 == oVar2.f76053b) {
                                    n10.a(m10, null);
                                }
                            } else {
                                m10.e(j27, i42, i40, 0, null);
                            }
                            bVar3.f76006e++;
                            this.f75990q = -1;
                            this.f75991r = 0;
                            this.f75992s = 0;
                            this.f75993t = 0;
                            this.f75994u = false;
                            return 0;
                        }
                        if (i22 != i18) {
                            throw new IllegalStateException();
                        }
                        ArrayList arrayList2 = this.f75984j;
                        j jVar = this.f75983i;
                        int i43 = jVar.f76015b;
                        if (i43 != 0) {
                            if (i43 != z14) {
                                ArrayList arrayList3 = jVar.f76014a;
                                int i44 = 8;
                                short s10 = 2817;
                                short s11 = 2816;
                                short s12 = 2192;
                                if (i43 == i20) {
                                    long length2 = interfaceC2807o.getLength();
                                    int i45 = jVar.f76016c - 20;
                                    K k16 = new K(i45);
                                    interfaceC2807o.readFully(k16.f1638a, 0, i45);
                                    int i46 = 0;
                                    while (i46 < i45 / 12) {
                                        k16.O(2);
                                        short sQ = k16.q();
                                        if (sQ != s12 && sQ != s11 && sQ != s10) {
                                            if (sQ != 2819 && sQ != 2820) {
                                                k16.O(i44);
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
                                        arrayList3.add(new j.a((j10 - ((long) jVar.f76016c)) - ((long) k16.o()), k16.o()));
                                        i46++;
                                        length2 = j10;
                                        s10 = 2817;
                                        s12 = 2192;
                                        s11 = 2816;
                                        i44 = 8;
                                    }
                                    if (arrayList3.isEmpty()) {
                                        e10.f27974a = 0L;
                                    } else {
                                        jVar.f76015b = i18;
                                        e10.f27974a = ((j.a) arrayList3.get(0)).f76017a;
                                    }
                                } else {
                                    if (i43 != i18) {
                                        throw new IllegalStateException();
                                    }
                                    long position4 = interfaceC2807o.getPosition();
                                    int length3 = (int) ((interfaceC2807o.getLength() - interfaceC2807o.getPosition()) - ((long) jVar.f76016c));
                                    K k17 = new K(length3);
                                    interfaceC2807o.readFully(k17.f1638a, i19, length3);
                                    int i47 = i19;
                                    while (i47 < arrayList3.size()) {
                                        j.a aVar3 = (j.a) arrayList3.get(i47);
                                        k17.N((int) (aVar3.f76017a - position4));
                                        k17.O(i21);
                                        int iO = k17.o();
                                        Charset charset = StandardCharsets.UTF_8;
                                        String strY = k17.y(iO, charset);
                                        int i48 = i21;
                                        switch (strY.hashCode()) {
                                            case -1711564334:
                                                if (strY.equals("SlowMotion_Data")) {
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
                                                        throw B.a(null, "Invalid SEF name");
                                                }
                                                i15 = aVar3.f76018b - (iO + 8);
                                                if (c11 != 2192) {
                                                    arrayList = new ArrayList();
                                                    listB = j.f76013e.b(k17.y(i15, charset));
                                                    for (i16 = 0; i16 < listB.size(); i16++) {
                                                        listB2 = j.f76012d.b(listB.get(i16));
                                                        if (listB2.size() == i18) {
                                                            throw B.a(null, null);
                                                        }
                                                        try {
                                                            arrayList.add(new o4.b.a(1 << (Integer.parseInt(listB2.get(2)) - 1), Long.parseLong(listB2.get(0)), Long.parseLong(listB2.get(1))));
                                                        } catch (NumberFormatException e11) {
                                                            throw B.a(e11, null);
                                                        }
                                                    }
                                                    arrayList2.add(new p294o4.b(arrayList));
                                                } else if (c11 != 2816 && c11 != 2817 && c11 != 2819 && c11 != 2820) {
                                                    throw new IllegalStateException();
                                                }
                                                i47++;
                                                i21 = i48;
                                                break;
                                            case -1332107749:
                                                if (strY.equals("Super_SlowMotion_Edit_Data")) {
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
                                                        throw B.a(null, "Invalid SEF name");
                                                }
                                                i15 = aVar3.f76018b - (iO + 8);
                                                if (c11 != 2192) {
                                                    arrayList = new ArrayList();
                                                    listB = j.f76013e.b(k17.y(i15, charset));
                                                    while (i16 < listB.size()) {
                                                        listB2 = j.f76012d.b(listB.get(i16));
                                                        if (listB2.size() == i18) {
                                                            throw B.a(null, null);
                                                        }
                                                        arrayList.add(new o4.b.a(1 << (Integer.parseInt(listB2.get(2)) - 1), Long.parseLong(listB2.get(0)), Long.parseLong(listB2.get(1))));
                                                    }
                                                    arrayList2.add(new p294o4.b(arrayList));
                                                } else if (c11 != 2816) {
                                                    throw new IllegalStateException();
                                                }
                                                i47++;
                                                i21 = i48;
                                                break;
                                            case -1251387154:
                                                if (strY.equals("Super_SlowMotion_Data")) {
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
                                                        throw B.a(null, "Invalid SEF name");
                                                }
                                                i15 = aVar3.f76018b - (iO + 8);
                                                if (c11 != 2192) {
                                                    arrayList = new ArrayList();
                                                    listB = j.f76013e.b(k17.y(i15, charset));
                                                    while (i16 < listB.size()) {
                                                        listB2 = j.f76012d.b(listB.get(i16));
                                                        if (listB2.size() == i18) {
                                                            throw B.a(null, null);
                                                        }
                                                        arrayList.add(new o4.b.a(1 << (Integer.parseInt(listB2.get(2)) - 1), Long.parseLong(listB2.get(0)), Long.parseLong(listB2.get(1))));
                                                    }
                                                    arrayList2.add(new p294o4.b(arrayList));
                                                } else if (c11 != 2816) {
                                                    throw new IllegalStateException();
                                                }
                                                i47++;
                                                i21 = i48;
                                                break;
                                            case -830665521:
                                                if (strY.equals("Super_SlowMotion_Deflickering_On")) {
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
                                                        throw B.a(null, "Invalid SEF name");
                                                }
                                                i15 = aVar3.f76018b - (iO + 8);
                                                if (c11 != 2192) {
                                                    arrayList = new ArrayList();
                                                    listB = j.f76013e.b(k17.y(i15, charset));
                                                    while (i16 < listB.size()) {
                                                        listB2 = j.f76012d.b(listB.get(i16));
                                                        if (listB2.size() == i18) {
                                                            throw B.a(null, null);
                                                        }
                                                        arrayList.add(new o4.b.a(1 << (Integer.parseInt(listB2.get(2)) - 1), Long.parseLong(listB2.get(0)), Long.parseLong(listB2.get(1))));
                                                    }
                                                    arrayList2.add(new p294o4.b(arrayList));
                                                } else if (c11 != 2816) {
                                                    throw new IllegalStateException();
                                                }
                                                i47++;
                                                i21 = i48;
                                                break;
                                            case 1760745220:
                                                if (strY.equals("Super_SlowMotion_BGM")) {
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
                                                        throw B.a(null, "Invalid SEF name");
                                                }
                                                i15 = aVar3.f76018b - (iO + 8);
                                                if (c11 != 2192) {
                                                    arrayList = new ArrayList();
                                                    listB = j.f76013e.b(k17.y(i15, charset));
                                                    while (i16 < listB.size()) {
                                                        listB2 = j.f76012d.b(listB.get(i16));
                                                        if (listB2.size() == i18) {
                                                            throw B.a(null, null);
                                                        }
                                                        arrayList.add(new o4.b.a(1 << (Integer.parseInt(listB2.get(2)) - 1), Long.parseLong(listB2.get(0)), Long.parseLong(listB2.get(1))));
                                                    }
                                                    arrayList2.add(new p294o4.b(arrayList));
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
                                                throw B.a(null, "Invalid SEF name");
                                        }
                                        i15 = aVar3.f76018b - (iO + 8);
                                        if (c11 != 2192) {
                                            arrayList = new ArrayList();
                                            listB = j.f76013e.b(k17.y(i15, charset));
                                            while (i16 < listB.size()) {
                                                listB2 = j.f76012d.b(listB.get(i16));
                                                if (listB2.size() == i18) {
                                                    throw B.a(null, null);
                                                }
                                                arrayList.add(new o4.b.a(1 << (Integer.parseInt(listB2.get(2)) - 1), Long.parseLong(listB2.get(0)), Long.parseLong(listB2.get(1))));
                                            }
                                            arrayList2.add(new p294o4.b(arrayList));
                                        } else if (c11 != 2816) {
                                            throw new IllegalStateException();
                                        }
                                        i47++;
                                        i21 = i48;
                                    }
                                    e10.f27974a = 0L;
                                }
                            } else {
                                K k18 = new K(8);
                                interfaceC2807o.readFully(k18.f1638a, i19, 8);
                                jVar.f76016c = k18.o() + 8;
                                if (k18.m() != 1397048916) {
                                    e10.f27974a = 0L;
                                } else {
                                    e10.f27974a = interfaceC2807o.getPosition() - ((long) (jVar.f76016c - 12));
                                    jVar.f76015b = 2;
                                }
                            }
                            i13 = 1;
                        } else {
                            long length4 = interfaceC2807o.getLength();
                            e10.f27974a = (length4 == -1 || length4 < 8) ? 0L : length4 - 8;
                            i13 = 1;
                            jVar.f76015b = 1;
                        }
                        if (e10.f27974a != 0) {
                            return i13;
                        }
                        this.l = 0;
                        this.f75988o = 0;
                        return i13;
                    }
                    long j28 = this.f75987n - ((long) this.f75988o);
                    long position5 = interfaceC2807o.getPosition() + j28;
                    K k19 = this.f75989p;
                    if (k19 != null) {
                        interfaceC2807o.readFully(k19.f1638a, this.f75988o, (int) j28);
                        if (this.f75986m == 1718909296) {
                            this.f75995v = true;
                            k19.N(8);
                            int iM2 = k19.m();
                            int i49 = iM2 != 1751476579 ? iM2 != 1903435808 ? 0 : 1 : 2;
                            if (i49 == 0) {
                                k19.O(4);
                                do {
                                    if (k19.a() <= 0) {
                                        i49 = 0;
                                        break;
                                    }
                                    int iM3 = k19.m();
                                    i49 = iM3 != 1751476579 ? iM3 != 1903435808 ? 0 : 1 : 2;
                                } while (i49 == 0);
                            }
                            this.f75973E = i49;
                        } else if (!arrayDeque.isEmpty()) {
                            arrayDeque.peek().f2549c.add(new d.b(this.f75986m, k19));
                        }
                    } else {
                        if (!this.f75995v && this.f75986m == 1835295092) {
                            this.f75973E = 1;
                        }
                        if (j28 < 262144) {
                            interfaceC2807o.skipFully((int) j28);
                        } else {
                            e10.f27974a = interfaceC2807o.getPosition() + j28;
                            z10 = true;
                        }
                        f(position5);
                        if (this.w) {
                            this.f75997y = true;
                            e10.f27974a = this.f75996x;
                            this.w = false;
                            z10 = true;
                        }
                        if (z10 || this.l == 2) {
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
                    f(position5);
                    if (this.w) {
                        this.f75997y = true;
                        e10.f27974a = this.f75996x;
                        this.w = false;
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

    @Override // Z3.InterfaceC2806n
    public final List e() {
        return this.f75985k;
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
    public final void f(long j10) throws B {
        ?? r10;
        int i10;
        ArrayList arrayList;
        z zVarF;
        ArrayDeque<d.a> arrayDeque;
        boolean z10;
        z zVarJ;
        long[][] jArr;
        String str;
        ArrayList arrayList2;
        int i11;
        long j11;
        ?? r11;
        z zVar;
        ArrayList arrayList3;
        z zVar2;
        z zVar3;
        z zVar4;
        int i12;
        int i13;
        int i14;
        z.a aVar;
        z.a aVar2;
        z.a aVar3;
        ?? r13;
        int i15 = 0;
        int i16 = 1;
        while (true) {
            ArrayDeque<d.a> arrayDeque2 = this.f75982h;
            if (arrayDeque2.isEmpty() || arrayDeque2.peek().f2548b != j10) {
                break;
            }
            d.a aVarPop = arrayDeque2.pop();
            if (aVarPop.f2547a == 1836019574) {
                d.a aVarB = aVarPop.b(Atom.TYPE_meta);
                ArrayList arrayList4 = new ArrayList();
                boolean z11 = this.f75977c;
                long j12 = 0;
                int i17 = this.f75976b;
                if (aVarB != null) {
                    zVarF = p394t4.b.f(aVarB);
                    if (this.f75997y) {
                        zVarF.getClass();
                        z.a[] aVarArr = zVarF.f87227a;
                        int length = aVarArr.length;
                        int i18 = i15;
                        while (true) {
                            if (i18 >= length) {
                                aVar2 = null;
                                break;
                            }
                            z.a aVar4 = aVarArr[i18];
                            if (D3.b.class.isAssignableFrom(aVar4.getClass())) {
                                aVar2 = (z.a) D3.b.class.cast(aVar4);
                                if (!((D3.b) aVar2).f2542a.equals("auxiliary.tracks.interleaved")) {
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
                        D3.b bVar = (D3.b) aVar2;
                        if (bVar != null && bVar.f2543b[i15] == 0) {
                            this.f75969A = this.f75996x + 16;
                        }
                        int length2 = aVarArr.length;
                        int i19 = i15;
                        while (true) {
                            if (i19 >= length2) {
                                aVar3 = null;
                                break;
                            }
                            z.a aVar5 = aVarArr[i19];
                            if (D3.b.class.isAssignableFrom(aVar5.getClass())) {
                                aVar3 = (z.a) D3.b.class.cast(aVar5);
                                if (!((D3.b) aVar3).f2542a.equals("auxiliary.tracks.map")) {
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
                        D3.b bVar2 = (D3.b) aVar3;
                        bVar2.getClass();
                        ArrayList arrayListB = bVar2.b();
                        ArrayList arrayList5 = new ArrayList(arrayListB.size());
                        for (int i20 = i15; i20 < arrayListB.size(); i20 += i16) {
                            int iIntValue = ((Integer) arrayListB.get(i20)).intValue();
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
                        if (zVarF == null || (i17 & 64) == 0) {
                            i10 = i15;
                        } else {
                            z.a[] aVarArr2 = zVarF.f87227a;
                            int length3 = aVarArr2.length;
                            int i21 = i15;
                            while (true) {
                                if (i21 >= length3) {
                                    i10 = i15;
                                    aVar = null;
                                    break;
                                }
                                z.a aVar6 = aVarArr2[i21];
                                if (D3.b.class.isAssignableFrom(aVar6.getClass())) {
                                    aVar = (z.a) D3.b.class.cast(aVar6);
                                    i10 = i15;
                                    if (!((D3.b) aVar).f2542a.equals("auxiliary.tracks.offset")) {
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
                            D3.b bVar3 = (D3.b) aVar;
                            if (bVar3 != null) {
                                long jG = new K(bVar3.f2543b).G();
                                if (jG > 0) {
                                    this.f75996x = jG;
                                    this.w = i16;
                                    arrayDeque = arrayDeque2;
                                    z10 = z11;
                                }
                                arrayDeque.clear();
                                r10 = 1;
                                r10 = 1;
                                r10 = 1;
                                this.f75998z = true;
                                if (this.w && !z10) {
                                    this.l = 2;
                                }
                            }
                        }
                        arrayList = arrayList4;
                    }
                } else {
                    i10 = i15;
                    arrayList = arrayList4;
                    zVarF = null;
                }
                ArrayList arrayList6 = new ArrayList();
                ?? r12 = this.f75973E == i16 ? i16 : i10;
                Z3.z zVar5 = new Z3.z();
                d.b bVarC = aVarPop.c(Atom.TYPE_udta);
                if (bVarC != null) {
                    zVarJ = p394t4.b.j(bVarC);
                    zVar5.b(zVarJ);
                } else {
                    zVarJ = null;
                }
                d.b bVarC2 = aVarPop.c(Atom.TYPE_mvhd);
                bVarC2.getClass();
                z.a[] aVarArr3 = new z.a[i16];
                aVarArr3[i10] = p394t4.b.g(bVarC2.f2551b);
                z zVar6 = new z(aVarArr3);
                ?? r14 = (i17 & 1) != 0 ? i16 : i10;
                ?? r19 = i16;
                z zVar7 = zVarJ;
                z10 = z11;
                z zVar8 = zVar6;
                ArrayList arrayListI = p394t4.b.i(aVarPop, zVar5, C.TIME_UNSET, null, r14, r12, new F9.d(7), this.f75977c);
                if (this.f75997y) {
                    ?? r15 = arrayList.size() == arrayListI.size() ? r19 == true ? 1 : 0 : i10;
                    Locale locale = Locale.US;
                    m.x(B3.b.a("The number of auxiliary track types from metadata (", arrayList.size(), ") is not same as the number of auxiliary tracks (", arrayListI.size(), ")"), r15);
                }
                String strJ = C1727u0.j(arrayListI);
                int i22 = i10;
                int i23 = i22;
                long j13 = C.TIME_UNSET;
                int size = -1;
                ?? r110 = r19;
                while (i22 < arrayListI.size()) {
                    o oVar = (o) arrayListI.get(i22);
                    if (oVar.f76053b == 0) {
                        arrayList2 = arrayList;
                        zVar4 = zVarF;
                        str = strJ;
                        i11 = i22;
                        zVar3 = zVar8;
                    } else {
                        InterfaceC2808p interfaceC2808p = this.f75970B;
                        int i24 = i23 + 1;
                        l lVar = oVar.f76052a;
                        str = strJ;
                        M mTrack = interfaceC2808p.track(i23, lVar.f76021b);
                        b bVar4 = new b(lVar, oVar, mTrack);
                        z zVar9 = zVarF;
                        long j14 = lVar.f76024e;
                        if (j14 == C.TIME_UNSET) {
                            j14 = oVar.f76060i;
                        }
                        mTrack.g(j14);
                        long jMax = Math.max(j13, j14);
                        r rVar = lVar.f76026g;
                        boolean zEquals = MimeTypes.AUDIO_TRUEHD.equals(rVar.f86915o);
                        int i25 = oVar.f76056e;
                        int i26 = zEquals ? i25 * 16 : i25 + 30;
                        r.a aVarA = rVar.a();
                        aVarA.f86960o = i26;
                        int i27 = lVar.f76021b;
                        if (i27 == 2) {
                            int i28 = i17 & 8;
                            int i29 = rVar.f86907f;
                            if (i28 != 0) {
                                i29 |= size == -1 ? r110 : 2;
                            }
                            if (this.f75997y) {
                                i29 |= 32768;
                                aVarA.f86953g = ((Integer) arrayList.get(i22)).intValue();
                            }
                            aVarA.f86952f = i29;
                        }
                        String str2 = rVar.f86915o;
                        if (A.m(str2)) {
                            long[] jArr2 = oVar.f76057f;
                            arrayList2 = arrayList;
                            if (jArr2.length > 0) {
                                int[] iArr = oVar.f76059h;
                                boolean z12 = oVar.f76061j;
                                int iMin = Math.min(z12 ? oVar.f76053b : iArr.length, 20);
                                m.y(j14 != C.TIME_UNSET ? r110 : i10);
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
                                        int i34 = oVar.f76055d[i33];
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
                                if (j11 != C.TIME_UNSET) {
                                    c cVar = new c(j11);
                                    int i35 = r110;
                                    z.a[] aVarArr4 = new z.a[i35];
                                    aVarArr4[i10] = cVar;
                                    zVar = new z(aVarArr4);
                                    r11 = i35;
                                } else {
                                    r11 = r110;
                                    zVar = null;
                                }
                                if (i27 == r11 && (i12 = zVar5.f28140a) != -1 && (i13 = zVar5.f28141b) != -1) {
                                    aVarA.f86934I = i12;
                                    aVarA.f86935J = i13;
                                }
                                arrayList3 = this.f75984j;
                                if (arrayList3.isEmpty()) {
                                    zVar2 = null;
                                } else {
                                    zVar2 = new z(arrayList3);
                                }
                                zVar3 = zVar8;
                                z[] zVarArr = {zVar2, zVar7, zVar3, zVar};
                                zVar4 = zVar9;
                                f.f(i27, zVar4, aVarA, rVar.l, zVarArr);
                                aVarA.f86958m = A.n(str);
                                if (Objects.equals(str2, MimeTypes.AUDIO_MPEG)) {
                                    bVar4.f76007f = new r(aVarA);
                                } else {
                                    bVar4.f76004c.f(new r(aVarA));
                                }
                                if (i27 == 2 && size == -1) {
                                    size = arrayList6.size();
                                }
                                arrayList6.add(bVar4);
                                i23 = i24;
                                j13 = jMax;
                            }
                            j11 = -9223372036854775807L;
                            if (j11 != C.TIME_UNSET) {
                                c cVar2 = new c(j11);
                                int i36 = r110;
                                z.a[] aVarArr5 = new z.a[i36];
                                aVarArr5[i10] = cVar2;
                                zVar = new z(aVarArr5);
                                r11 = i36;
                            } else {
                                r11 = r110;
                                zVar = null;
                            }
                            if (i27 == r11) {
                                aVarA.f86934I = i12;
                                aVarA.f86935J = i13;
                            }
                            arrayList3 = this.f75984j;
                            if (arrayList3.isEmpty()) {
                                zVar2 = null;
                            } else {
                                zVar2 = new z(arrayList3);
                            }
                            zVar3 = zVar8;
                            z[] zVarArr2 = {zVar2, zVar7, zVar3, zVar};
                            zVar4 = zVar9;
                            f.f(i27, zVar4, aVarA, rVar.l, zVarArr2);
                            aVarA.f86958m = A.n(str);
                            if (Objects.equals(str2, MimeTypes.AUDIO_MPEG)) {
                                bVar4.f76007f = new r(aVarA);
                            } else {
                                bVar4.f76004c.f(new r(aVarA));
                            }
                            if (i27 == 2) {
                                size = arrayList6.size();
                            }
                            arrayList6.add(bVar4);
                            i23 = i24;
                            j13 = jMax;
                        } else {
                            arrayList2 = arrayList;
                        }
                        i11 = i22;
                        j11 = -9223372036854775807L;
                        if (j11 != C.TIME_UNSET) {
                            c cVar3 = new c(j11);
                            int i37 = r110;
                            z.a[] aVarArr6 = new z.a[i37];
                            aVarArr6[i10] = cVar3;
                            zVar = new z(aVarArr6);
                            r11 = i37;
                        } else {
                            r11 = r110;
                            zVar = null;
                        }
                        if (i27 == r11) {
                            aVarA.f86934I = i12;
                            aVarA.f86935J = i13;
                        }
                        arrayList3 = this.f75984j;
                        if (arrayList3.isEmpty()) {
                            zVar2 = null;
                        } else {
                            zVar2 = new z(arrayList3);
                        }
                        zVar3 = zVar8;
                        z[] zVarArr3 = {zVar2, zVar7, zVar3, zVar};
                        zVar4 = zVar9;
                        f.f(i27, zVar4, aVarA, rVar.l, zVarArr3);
                        aVarA.f86958m = A.n(str);
                        if (Objects.equals(str2, MimeTypes.AUDIO_MPEG)) {
                            bVar4.f76007f = new r(aVarA);
                        } else {
                            bVar4.f76004c.f(new r(aVarA));
                        }
                        if (i27 == 2) {
                            size = arrayList6.size();
                        }
                        arrayList6.add(bVar4);
                        i23 = i24;
                        j13 = jMax;
                    }
                    i22 = i11 + 1;
                    zVar8 = zVar3;
                    zVarF = zVar4;
                    arrayDeque2 = arrayDeque2;
                    arrayListI = arrayListI;
                    strJ = str;
                    arrayList = arrayList2;
                    r110 = 1;
                }
                arrayDeque = arrayDeque2;
                int i38 = -1;
                b[] bVarArr = (b[]) arrayList6.toArray(new b[i10]);
                this.f75971C = bVarArr;
                if (z10) {
                    jArr = null;
                } else {
                    jArr = new long[bVarArr.length][];
                    int[] iArr2 = new int[bVarArr.length];
                    long[] jArr3 = new long[bVarArr.length];
                    boolean[] zArr = new boolean[bVarArr.length];
                    for (int i39 = 0; i39 < bVarArr.length; i39++) {
                        jArr[i39] = new long[bVarArr[i39].f76003b.f76053b];
                        jArr3[i39] = bVarArr[i39].f76003b.f76057f[0];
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
                        o oVar2 = bVarArr[i41].f76003b;
                        b[] bVarArr2 = bVarArr;
                        j12 += (long) oVar2.f76055d[i43];
                        int i44 = i43 + 1;
                        iArr2[i41] = i44;
                        if (i44 < jArr4.length) {
                            jArr3[i41] = oVar2.f76057f[i44];
                        } else {
                            zArr[i41] = true;
                            i40++;
                        }
                        bVarArr = bVarArr2;
                        i38 = -1;
                    }
                }
                this.f75972D = jArr;
                this.f75970B.endTracks();
                this.f75970B.b(new a(j13, this.f75971C, size));
                arrayDeque.clear();
                r10 = 1;
                r10 = 1;
                r10 = 1;
                this.f75998z = true;
                if (this.w) {
                }
            } else {
                r10 = i16;
                if (!arrayDeque2.isEmpty()) {
                    arrayDeque2.peek().f2550d.add(aVarPop);
                }
            }
            i16 = r10;
            i15 = 0;
        }
        if (this.l != 2) {
            this.l = 0;
            this.f75988o = 0;
        }
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long j10, long j11) {
        this.f75982h.clear();
        this.f75988o = 0;
        this.f75990q = -1;
        this.f75991r = 0;
        this.f75992s = 0;
        this.f75993t = 0;
        this.f75994u = false;
        this.f75998z = false;
        if (j10 == 0) {
            if (this.l != 3) {
                this.l = 0;
                this.f75988o = 0;
                return;
            } else {
                j jVar = this.f75983i;
                jVar.f76014a.clear();
                jVar.f76015b = 0;
                this.f75984j.clear();
                return;
            }
        }
        for (b bVar : this.f75971C) {
            o oVar = bVar.f76003b;
            int iA = oVar.a(j11);
            if (iA == -1) {
                iA = oVar.b(j11);
            }
            bVar.f76006e = iA;
            N n10 = bVar.f76005d;
            if (n10 != null) {
                n10.f28000b = false;
                n10.f28001c = 0;
            }
        }
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
    }
}
