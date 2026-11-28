package p394t4;

import A3.f;
import C2.c;
import C3.C1005x;
import C3.K;
import C3.U;
import C3.d0;
import D3.g;
import D3.j;
import F3.m;
import J3.C1334e;
import Ni.E;
import Nj.C1727u0;
import Uf.l0;
import Z3.C2795c;
import Z3.C2799g;
import Z3.C2800h;
import Z3.C2802j;
import Z3.F;
import Z3.InterfaceC2806n;
import Z3.InterfaceC2807o;
import Z3.InterfaceC2808p;
import Z3.J;
import Z3.M;
import android.util.Pair;
import android.util.SparseArray;
import com.apple.mediaservices.amskit.bindings.IMescalProvider;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import p450w4.n;
import p450w4.o;
import p509z3.A;
import p509z3.B;
import p509z3.C7053p;
import p509z3.r;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements InterfaceC2806n {

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final byte[] f75911O = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, IMescalProvider.accountCreate, -115, -12};

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final r f75912P;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f75913A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public b f75914B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f75915C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f75916D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f75917E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f75918F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f75919G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public InterfaceC2808p f75920H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public M[] f75921I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public M[] f75922J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int[] f75923K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f75924L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f75925M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public long f75926N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n.a f75927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f75928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<r> f75929c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f75934h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final K f75935i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final U f75936j;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final j f75940o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C2800h f75941p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public l0 f75942q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f75943r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f75944s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f75945t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f75946u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public K f75947v;
    public long w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f75948x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f75949y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f75950z;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final E f75937k = new E();
    public final K l = new K(16);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final K f75931e = new K(g.f2557a);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final K f75932f = new K(6);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final K f75933g = new K();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayDeque<D3.d.a> f75938m = new ArrayDeque<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayDeque<a> f75939n = new ArrayDeque<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseArray<b> f75930d = new SparseArray<>();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f75951a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f75952b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f75953c;

        public a(int i10, long j10, boolean z10) {
            this.f75951a = j10;
            this.f75952b = z10;
            this.f75953c = i10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final M f75954a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public o f75957d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c f75958e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f75959f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f75960g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f75961h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f75962i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final r f75963j;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f75965m;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final n f75955b = new n();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final K f75956c = new K();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final K f75964k = new K(1);
        public final K l = new K();

        public b(M m10, o oVar, c cVar, r rVar) {
            this.f75954a = m10;
            this.f75957d = oVar;
            this.f75958e = cVar;
            this.f75963j = rVar;
            this.f75957d = oVar;
            this.f75958e = cVar;
            m10.f(rVar);
            e();
        }

        public final int a() {
            int i10;
            if (this.f75965m) {
                i10 = this.f75955b.f76045j[this.f75959f] ? 1 : 0;
            } else {
                i10 = this.f75957d.f76058g[this.f75959f];
            }
            return b() != null ? 1073741824 | i10 : i10;
        }

        public final m b() {
            if (!this.f75965m) {
                return null;
            }
            n nVar = this.f75955b;
            c cVar = nVar.f76036a;
            int i10 = d0.f1720a;
            int i11 = cVar.f75907a;
            m mVar = nVar.f76047m;
            if (mVar == null) {
                mVar = this.f75957d.f76052a.l[i11];
            }
            if (mVar == null || !mVar.f76031a) {
                return null;
            }
            return mVar;
        }

        public final boolean c() {
            this.f75959f++;
            if (!this.f75965m) {
                return false;
            }
            int i10 = this.f75960g + 1;
            this.f75960g = i10;
            int[] iArr = this.f75955b.f76042g;
            int i11 = this.f75961h;
            if (i10 != iArr[i11]) {
                return true;
            }
            this.f75961h = i11 + 1;
            this.f75960g = 0;
            return false;
        }

        public final int d(int i10, int i11) {
            K k10;
            m mVarB = b();
            if (mVarB == null) {
                return 0;
            }
            n nVar = this.f75955b;
            int length = mVarB.f76034d;
            if (length != 0) {
                k10 = nVar.f76048n;
            } else {
                int i12 = d0.f1720a;
                byte[] bArr = mVarB.f76035e;
                int length2 = bArr.length;
                K k11 = this.l;
                k11.L(bArr, length2);
                length = bArr.length;
                k10 = k11;
            }
            boolean z10 = nVar.f76046k && nVar.l[this.f75959f];
            boolean z11 = z10 || i11 != 0;
            K k12 = this.f75964k;
            k12.f1638a[0] = (byte) ((z11 ? 128 : 0) | length);
            k12.N(0);
            M m10 = this.f75954a;
            m10.d(k12, 1, 1);
            m10.d(k10, length, 1);
            if (!z11) {
                return length + 1;
            }
            K k13 = this.f75956c;
            if (!z10) {
                k13.K(8);
                byte[] bArr2 = k13.f1638a;
                bArr2[0] = 0;
                bArr2[1] = 1;
                bArr2[2] = (byte) 0;
                bArr2[3] = (byte) (i11 & 255);
                bArr2[4] = (byte) ((i10 >> 24) & 255);
                bArr2[5] = (byte) ((i10 >> 16) & 255);
                bArr2[6] = (byte) ((i10 >> 8) & 255);
                bArr2[7] = (byte) (i10 & 255);
                m10.d(k13, 8, 1);
                return length + 9;
            }
            K k14 = nVar.f76048n;
            int iH = k14.H();
            k14.O(-2);
            int i13 = (iH * 6) + 2;
            if (i11 != 0) {
                k13.K(i13);
                byte[] bArr3 = k13.f1638a;
                k14.k(bArr3, 0, i13);
                int i14 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i11;
                bArr3[2] = (byte) ((i14 >> 8) & 255);
                bArr3[3] = (byte) (i14 & 255);
            } else {
                k13 = k14;
            }
            m10.d(k13, i13, 1);
            return length + 1 + i13;
        }

        public final void e() {
            n nVar = this.f75955b;
            nVar.f76039d = 0;
            nVar.f76050p = 0L;
            nVar.f76051q = false;
            nVar.f76046k = false;
            nVar.f76049o = false;
            nVar.f76047m = null;
            this.f75959f = 0;
            this.f75961h = 0;
            this.f75960g = 0;
            this.f75962i = 0;
            this.f75965m = false;
        }
    }

    static {
        r.a aVar = new r.a();
        aVar.f86959n = A.n(MimeTypes.APPLICATION_EMSG);
        f75912P = new r(aVar);
    }

    public d(n.a aVar, int i10, U u9, List list) {
        this.f75927a = aVar;
        this.f75928b = i10;
        this.f75936j = u9;
        this.f75929c = Collections.unmodifiableList(list);
        byte[] bArr = new byte[16];
        this.f75934h = bArr;
        this.f75935i = new K(bArr);
        Uf.E.b bVar = Uf.E.f22670b;
        this.f75942q = l0.f22820e;
        this.f75950z = C.TIME_UNSET;
        this.f75949y = C.TIME_UNSET;
        this.f75913A = C.TIME_UNSET;
        this.f75920H = InterfaceC2808p.f28120q;
        this.f75921I = new M[0];
        this.f75922J = new M[0];
        this.f75923K = new int[]{-1};
        this.f75940o = new j(new c(this, 10));
        this.f75941p = new C2800h();
        this.f75926N = -1L;
    }

    public static C7053p g(ArrayList arrayList) {
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i10 = 0; i10 < size; i10++) {
            D3.d.b bVar = (D3.d.b) arrayList.get(i10);
            if (bVar.f2547a == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = bVar.f2551b.f1638a;
                i.a aVarC = i.c(bArr);
                UUID uuid = aVarC == null ? null : aVarC.f76009a;
                if (uuid == null) {
                    C1005x.g("Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new C7053p.b(uuid, null, MimeTypes.VIDEO_MP4, bArr, null, null, null));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new C7053p(arrayList2);
    }

    public static void h(K k10, int i10, n nVar) throws B {
        k10.N(i10 + 8);
        int iM = k10.m();
        byte[] bArr = p394t4.b.f75874a;
        if ((iM & 1) != 0) {
            throw B.c("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z10 = (iM & 2) != 0;
        int iE = k10.E();
        if (iE == 0) {
            Arrays.fill(nVar.l, 0, nVar.f76040e, false);
            return;
        }
        if (iE != nVar.f76040e) {
            StringBuilder sbC = C1334e.c(iE, "Senc sample count ", " is different from fragment sample count");
            sbC.append(nVar.f76040e);
            throw B.a(null, sbC.toString());
        }
        Arrays.fill(nVar.l, 0, iE, z10);
        int iA = k10.a();
        K k11 = nVar.f76048n;
        k11.K(iA);
        nVar.f76046k = true;
        nVar.f76049o = true;
        k10.k(k11.f1638a, 0, k11.f1640c);
        k11.N(0);
        nVar.f76049o = false;
    }

    public static Pair i(long j10, K k10) throws B {
        long jG;
        long jG2;
        K k11 = k10;
        k11.N(8);
        int iE = p394t4.b.e(k11.m());
        k11.O(4);
        long jC = k11.C();
        if (iE == 0) {
            jG = k11.C();
            jG2 = k11.C();
        } else {
            jG = k11.G();
            jG2 = k11.G();
        }
        long j11 = jG2 + j10;
        int i10 = d0.f1720a;
        long jV = d0.V(jG, 1000000L, jC, RoundingMode.DOWN);
        k11.O(2);
        int iH = k11.H();
        int[] iArr = new int[iH];
        long[] jArr = new long[iH];
        long[] jArr2 = new long[iH];
        long[] jArr3 = new long[iH];
        long j12 = j11;
        long j13 = jV;
        int i11 = 0;
        while (i11 < iH) {
            int iM = k11.m();
            if ((Integer.MIN_VALUE & iM) != 0) {
                throw B.a(null, "Unhandled indirect reference");
            }
            long jC2 = k11.C();
            iArr[i11] = iM & Log.LOG_LEVEL_OFF;
            jArr[i11] = j12;
            jArr3[i11] = j13;
            jG += jC2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            long jV2 = d0.V(jG, 1000000L, jC, RoundingMode.DOWN);
            jArr4[i11] = jV2 - jArr5[i11];
            k11.O(4);
            j12 += (long) iArr[i11];
            i11++;
            iH = iH;
            k11 = k10;
            j13 = jV2;
            jArr2 = jArr4;
            jArr3 = jArr5;
        }
        return Pair.create(Long.valueOf(jV), new C2799g(iArr, jArr, jArr2, jArr3));
    }

    @Override // Z3.InterfaceC2806n
    public final void a(InterfaceC2808p interfaceC2808p) {
        int i10;
        int i11 = this.f75928b;
        if ((i11 & 32) == 0) {
            interfaceC2808p = new o(interfaceC2808p, this.f75927a);
        }
        this.f75920H = interfaceC2808p;
        f();
        M[] mArr = new M[2];
        this.f75921I = mArr;
        int i12 = 0;
        int i13 = 100;
        if ((i11 & 4) != 0) {
            mArr[0] = this.f75920H.track(100, 5);
            i10 = 1;
            i13 = 101;
        } else {
            i10 = 0;
        }
        M[] mArr2 = (M[]) d0.P(this.f75921I, i10);
        this.f75921I = mArr2;
        for (M m10 : mArr2) {
            m10.f(f75912P);
        }
        List<r> list = this.f75929c;
        this.f75922J = new M[list.size()];
        this.f75923K = new int[list.size()];
        while (i12 < this.f75922J.length) {
            M mTrack = this.f75920H.track(i13, 3);
            mTrack.f(list.get(i12));
            this.f75922J[i12] = mTrack;
            this.f75923K[i12] = i13;
            i12++;
            i13++;
        }
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(InterfaceC2807o interfaceC2807o) throws IOException {
        l0 l0VarE;
        J jB = k.b(interfaceC2807o, true, false);
        if (jB != null) {
            l0VarE = Uf.E.E(jB);
        } else {
            Uf.E.b bVar = Uf.E.f22670b;
            l0VarE = l0.f22820e;
        }
        this.f75942q = l0VarE;
        return jB == null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:118:0x0237  */
    /* JADX WARN: Code duplicated, block: B:126:0x0262  */
    /* JADX WARN: Code duplicated, block: B:149:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:150:0x02af A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:151:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:483:0x02d4 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:139:0x0281. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // Z3.InterfaceC2806n
    public final int c(InterfaceC2807o interfaceC2807o, Z3.E e10) throws IOException {
        j jVar;
        K k10;
        ArrayDeque<a> arrayDeque;
        U u9;
        int i10;
        String str;
        String strV;
        String strV2;
        long jV;
        long jC;
        long j10;
        long jV2;
        long j11;
        int i11;
        b bVar;
        int i12;
        int i13;
        ArrayDeque<a> arrayDeque2;
        U u10;
        String str2;
        int iA;
        l lVar;
        int i14;
        int i15;
        int iM;
        boolean z10;
        String strC;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        InterfaceC2807o interfaceC2807o2 = interfaceC2807o;
        String str3 = MimeTypes.VIDEO_H265;
        String str4 = MimeTypes.VIDEO_H264;
        int i22 = 2;
        loop0: while (true) {
            int i23 = 1;
            while (true) {
                int i24 = this.f75943r;
                ArrayDeque<D3.d.a> arrayDeque3 = this.f75938m;
                SparseArray<b> sparseArray = this.f75930d;
                jVar = this.f75940o;
                k10 = this.f75935i;
                C2800h c2800h = this.f75941p;
                if (i24 != 0) {
                    arrayDeque = this.f75939n;
                    u9 = this.f75936j;
                    i10 = this.f75928b;
                    if (i24 == i23) {
                        int i25 = i22;
                        int i26 = (int) (this.f75945t - ((long) this.f75946u));
                        K k11 = this.f75947v;
                        if (k11 != null) {
                            ((C2802j) interfaceC2807o2).readFully(k11.f1638a, 8, i26, false);
                            int i27 = this.f75944s;
                            D3.d.b bVar2 = new D3.d.b(i27, k11);
                            if (!arrayDeque3.isEmpty()) {
                                arrayDeque3.peek().f2549c.add(bVar2);
                            } else if (i27 == 1936286840) {
                                C2802j c2802j = (C2802j) interfaceC2807o2;
                                Pair pairI = i(c2802j.f28092d, k11);
                                c2800h.a((C2799g) pairI.second);
                                this.f75913A = ((Long) pairI.first).longValue();
                                boolean z11 = this.f75925M;
                                LinkedHashMap linkedHashMap = (LinkedHashMap) c2800h.f28080a;
                                if (z11) {
                                    i11 = 1;
                                } else {
                                    i11 = 1;
                                    this.f75920H.b(linkedHashMap.size() == 1 ? (F) pairI.second : c2800h.b());
                                    this.f75924L = true;
                                }
                                if ((i10 & 256) != 0 && !this.f75925M && linkedHashMap.size() > i11) {
                                    this.f75926N = c2802j.f28092d;
                                }
                            } else if (i27 == 1701671783 && this.f75921I.length != 0) {
                                k11.N(8);
                                int iE = p394t4.b.e(k11.m());
                                if (iE == 0) {
                                    strV = k11.v();
                                    strV.getClass();
                                    strV2 = k11.v();
                                    strV2.getClass();
                                    long jC2 = k11.C();
                                    long jC3 = k11.C();
                                    RoundingMode roundingMode = RoundingMode.DOWN;
                                    long jV3 = d0.V(jC3, 1000000L, jC2, roundingMode);
                                    long j12 = this.f75913A;
                                    jV = j12 != C.TIME_UNSET ? j12 + jV3 : -9223372036854775807L;
                                    long jV4 = d0.V(k11.C(), 1000L, jC2, roundingMode);
                                    jC = k11.C();
                                    j10 = jV3;
                                    jV2 = jV4;
                                    j11 = -9223372036854775807L;
                                } else if (iE != 1) {
                                    f.f(iE, "Skipping unsupported emsg version: ");
                                } else {
                                    long jC4 = k11.C();
                                    long jG = k11.G();
                                    RoundingMode roundingMode2 = RoundingMode.DOWN;
                                    jV = d0.V(jG, 1000000L, jC4, roundingMode2);
                                    jV2 = d0.V(k11.C(), 1000L, jC4, roundingMode2);
                                    long jC5 = k11.C();
                                    strV = k11.v();
                                    strV.getClass();
                                    strV2 = k11.v();
                                    strV2.getClass();
                                    j11 = -9223372036854775807L;
                                    jC = jC5;
                                    j10 = -9223372036854775807L;
                                }
                                long jA = jV;
                                byte[] bArr = new byte[k11.a()];
                                str = str4;
                                k11.k(bArr, 0, k11.a());
                                E e11 = this.f75937k;
                                ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) e11.f13488b;
                                byteArrayOutputStream.reset();
                                DataOutputStream dataOutputStream = (DataOutputStream) e11.f13489c;
                                try {
                                    dataOutputStream.writeBytes(strV);
                                    dataOutputStream.writeByte(0);
                                    dataOutputStream.writeBytes(strV2);
                                    dataOutputStream.writeByte(0);
                                    dataOutputStream.writeLong(jV2);
                                    dataOutputStream.writeLong(jC);
                                    dataOutputStream.write(bArr);
                                    dataOutputStream.flush();
                                    K k12 = new K(byteArrayOutputStream.toByteArray());
                                    int iA2 = k12.a();
                                    for (M m10 : this.f75921I) {
                                        k12.N(0);
                                        m10.b(iA2, k12);
                                    }
                                    if (jA == j11) {
                                        arrayDeque.addLast(new a(iA2, j10, true));
                                        this.f75948x += iA2;
                                    } else if (!arrayDeque.isEmpty()) {
                                        arrayDeque.addLast(new a(iA2, jA, false));
                                        this.f75948x += iA2;
                                    } else if (u9 == null || u9.e()) {
                                        if (u9 != null) {
                                            jA = u9.a(jA);
                                        }
                                        long j13 = jA;
                                        for (M m11 : this.f75921I) {
                                            m11.e(j13, 1, iA2, 0, null);
                                        }
                                    } else {
                                        arrayDeque.addLast(new a(iA2, jA, false));
                                        this.f75948x += iA2;
                                    }
                                } catch (IOException e12) {
                                    throw new RuntimeException(e12);
                                }
                            }
                            str = str4;
                        } else {
                            str = str4;
                            ((C2802j) interfaceC2807o).h(i26, false);
                        }
                        j(((C2802j) interfaceC2807o).f28092d);
                        interfaceC2807o2 = interfaceC2807o;
                        i22 = i25;
                        str4 = str;
                        break;
                    }
                    long j14 = Long.MAX_VALUE;
                    if (i24 == i22) {
                        int i28 = i22;
                        int size = sparseArray.size();
                        b bVarValueAt = null;
                        for (int i29 = 0; i29 < size; i29++) {
                            n nVar = sparseArray.valueAt(i29).f75955b;
                            if (nVar.f76049o) {
                                long j15 = nVar.f76038c;
                                if (j15 < j14) {
                                    bVarValueAt = sparseArray.valueAt(i29);
                                    j14 = j15;
                                }
                            }
                        }
                        if (bVarValueAt == null) {
                            this.f75943r = 3;
                        } else {
                            int i30 = (int) (j14 - ((C2802j) interfaceC2807o2).f28092d);
                            if (i30 < 0) {
                                throw B.a(null, "Offset to encryption data was negative.");
                            }
                            C2802j c2802j2 = (C2802j) interfaceC2807o2;
                            c2802j2.h(i30, false);
                            n nVar2 = bVarValueAt.f75955b;
                            K k13 = nVar2.f76048n;
                            c2802j2.readFully(k13.f1638a, 0, k13.f1640c, false);
                            k13.N(0);
                            nVar2.f76049o = false;
                        }
                        i22 = i28;
                        break;
                    }
                    bVar = this.f75914B;
                    if (bVar != null) {
                        i12 = i22;
                        i13 = i23;
                        break loop0;
                    }
                    int size2 = sparseArray.size();
                    i12 = i22;
                    i13 = i23;
                    b bVar3 = null;
                    int i31 = 0;
                    while (i31 < size2) {
                        b bVarValueAt2 = sparseArray.valueAt(i31);
                        boolean z12 = bVarValueAt2.f75965m;
                        if (z12) {
                            i18 = i31;
                        } else {
                            i18 = i31;
                            if (bVarValueAt2.f75959f == bVarValueAt2.f75957d.f76053b) {
                                i19 = size2;
                            }
                            i31 = i18 + 1;
                            size2 = i19;
                        }
                        n nVar3 = bVarValueAt2.f75955b;
                        if (z12) {
                            i19 = size2;
                            if (bVarValueAt2.f75961h == nVar3.f76039d) {
                            }
                            i31 = i18 + 1;
                            size2 = i19;
                        } else {
                            i19 = size2;
                        }
                        long j16 = !z12 ? bVarValueAt2.f75957d.f76054c[bVarValueAt2.f75959f] : nVar3.f76041f[bVarValueAt2.f75961h];
                        if (j16 < j14) {
                            j14 = j16;
                            bVar3 = bVarValueAt2;
                        }
                        i31 = i18 + 1;
                        size2 = i19;
                    }
                    if (bVar3 != null) {
                        int i32 = (int) ((!bVar3.f75965m ? bVar3.f75957d.f76054c[bVar3.f75959f] : bVar3.f75955b.f76041f[bVar3.f75961h]) - ((C2802j) interfaceC2807o2).f28092d);
                        if (i32 < 0) {
                            C1005x.g("Ignoring negative offset to sample data.");
                            i32 = 0;
                        }
                        ((C2802j) interfaceC2807o2).h(i32, false);
                        this.f75914B = bVar3;
                        bVar = bVar3;
                        break loop0;
                    }
                    int i33 = (int) (this.w - ((C2802j) interfaceC2807o2).f28092d);
                    if (i33 < 0) {
                        throw B.a(null, "Offset to end of mdat was negative.");
                    }
                    ((C2802j) interfaceC2807o2).h(i33, false);
                    f();
                    i22 = i12;
                    i23 = i13;
                } else {
                    String str5 = str3;
                    String str6 = str4;
                    int i34 = i22;
                    int i35 = this.f75946u;
                    K k14 = this.l;
                    if (i35 == 0) {
                        if (!((C2802j) interfaceC2807o).readFully(k14.f1638a, 0, 8, true)) {
                            long j17 = this.f75926N;
                            if (j17 == -1) {
                                jVar.b(0);
                                return -1;
                            }
                            e10.f27974a = j17;
                            this.f75926N = -1L;
                            this.f75920H.b(c2800h.b());
                            this.f75925M = true;
                            return 1;
                        }
                        this.f75946u = 8;
                        k14.N(0);
                        this.f75945t = k14.C();
                        this.f75944s = k14.m();
                    }
                    long j18 = this.f75945t;
                    if (j18 == 1) {
                        ((C2802j) interfaceC2807o).readFully(k14.f1638a, 8, 8, false);
                        this.f75946u += 8;
                        this.f75945t = k14.G();
                    } else if (j18 == 0) {
                        long j19 = ((C2802j) interfaceC2807o).f28091c;
                        if (j19 == -1 && !arrayDeque3.isEmpty()) {
                            j19 = arrayDeque3.peek().f2548b;
                        }
                        if (j19 != -1) {
                            this.f75945t = (j19 - ((C2802j) interfaceC2807o).f28092d) + ((long) this.f75946u);
                        }
                    }
                    long j20 = this.f75945t;
                    int i36 = this.f75946u;
                    long j21 = i36;
                    if (j20 < j21) {
                        if (this.f75944s != 1718773093 || i36 != 8) {
                            throw B.c("Atom size less than header length (unsupported).");
                        }
                        this.f75945t = j21;
                    }
                    if (this.f75926N != -1) {
                        if (this.f75944s == 1936286840) {
                            k10.K((int) this.f75945t);
                            System.arraycopy(k14.f1638a, 0, k10.f1638a, 0, 8);
                            ((C2802j) interfaceC2807o).readFully(k10.f1638a, 8, (int) (this.f75945t - ((long) this.f75946u)), false);
                            c2800h.a((C2799g) i(((C2802j) interfaceC2807o).getPeekPosition(), k10).second);
                        } else {
                            ((C2802j) interfaceC2807o).h((int) (this.f75945t - j21), true);
                        }
                        f();
                        i20 = i34;
                    } else {
                        long j22 = ((C2802j) interfaceC2807o).f28092d - ((long) i36);
                        int i37 = this.f75944s;
                        if ((i37 == 1836019558 || i37 == 1835295092) && !this.f75924L) {
                            this.f75920H.b(new F.b(this.f75950z, j22));
                            this.f75924L = true;
                        }
                        if (this.f75944s == 1836019558) {
                            int size3 = sparseArray.size();
                            for (int i38 = 0; i38 < size3; i38++) {
                                n nVar4 = sparseArray.valueAt(i38).f75955b;
                                nVar4.getClass();
                                nVar4.f76038c = j22;
                                nVar4.f76037b = j22;
                            }
                        }
                        int i39 = this.f75944s;
                        if (i39 == 1835295092) {
                            this.f75914B = null;
                            this.w = j22 + this.f75945t;
                            i20 = i34;
                            this.f75943r = i20;
                        } else {
                            i20 = i34;
                            if (i39 == 1836019574 || i39 == 1953653099 || i39 == 1835297121 || i39 == 1835626086 || i39 == 1937007212 || i39 == 1836019558 || i39 == 1953653094 || i39 == 1836475768 || i39 == 1701082227 || i39 == 1835365473) {
                                i21 = 1;
                                C2802j c2802j3 = (C2802j) interfaceC2807o;
                                long j23 = c2802j3.f28092d;
                                long j24 = this.f75945t;
                                long j25 = (j23 + j24) - 8;
                                if (j24 != this.f75946u && i39 == 1835365473) {
                                    k10.K(8);
                                    c2802j3.peekFully(k10.f1638a, 0, 8, false);
                                    p394t4.b.a(k10);
                                    c2802j3.h(k10.f1639b, false);
                                    c2802j3.f28094f = 0;
                                }
                                arrayDeque3.push(new D3.d.a(this.f75944s, j25));
                                if (this.f75945t == this.f75946u) {
                                    j(j25);
                                } else {
                                    f();
                                }
                            } else if (i39 == 1751411826 || i39 == 1835296868 || i39 == 1836476516 || i39 == 1936286840 || i39 == 1937011556 || i39 == 1937011827 || i39 == 1668576371 || i39 == 1937011555 || i39 == 1937011578 || i39 == 1937013298 || i39 == 1937007471 || i39 == 1668232756 || i39 == 1937011571 || i39 == 1952867444 || i39 == 1952868452 || i39 == 1953196132 || i39 == 1953654136 || i39 == 1953658222 || i39 == 1886614376 || i39 == 1935763834 || i39 == 1935763823 || i39 == 1936027235 || i39 == 1970628964 || i39 == 1935828848 || i39 == 1936158820 || i39 == 1701606260 || i39 == 1835362404 || i39 == 1701671783 || i39 == 1969517665 || i39 == 1801812339 || i39 == 1768715124) {
                                if (this.f75946u != 8) {
                                    throw B.c("Leaf atom defines extended atom size (unsupported).");
                                }
                                if (this.f75945t > 2147483647L) {
                                    throw B.c("Leaf atom with length > 2147483647 (unsupported).");
                                }
                                K k15 = new K((int) this.f75945t);
                                System.arraycopy(k14.f1638a, 0, k15.f1638a, 0, 8);
                                this.f75947v = k15;
                                i21 = 1;
                                this.f75943r = 1;
                            } else {
                                if (this.f75945t > 2147483647L) {
                                    throw B.c("Skipping atom with length > 2147483647 (unsupported).");
                                }
                                this.f75947v = null;
                                i21 = 1;
                                this.f75943r = 1;
                            }
                        }
                        interfaceC2807o2 = interfaceC2807o;
                        i22 = i20;
                        i23 = i21;
                        str4 = str6;
                        str3 = str5;
                    }
                    i21 = 1;
                    interfaceC2807o2 = interfaceC2807o;
                    i22 = i20;
                    i23 = i21;
                    str4 = str6;
                    str3 = str5;
                }
            }
            str3 = str3;
        }
        int i40 = this.f75943r;
        M m12 = bVar.f75954a;
        n nVar5 = bVar.f75955b;
        if (i40 == 3) {
            this.f75915C = !bVar.f75965m ? bVar.f75957d.f76055d[bVar.f75959f] : nVar5.f76043h[bVar.f75959f];
            r rVar = bVar.f75957d.f76052a.f76026g;
            this.f75918F = ((!Objects.equals(rVar.f86915o, str4) ? !(!Objects.equals(rVar.f86915o, str3) || (i10 & 128) == 0) : (i10 & 64) != 0) ? 0 : i13) ^ 1;
            if (bVar.f75959f < bVar.f75962i) {
                ((C2802j) interfaceC2807o2).h(this.f75915C, false);
                m mVarB = bVar.b();
                if (mVarB != null) {
                    K k16 = nVar5.f76048n;
                    int i41 = mVarB.f76034d;
                    if (i41 != 0) {
                        k16.O(i41);
                    }
                    int i42 = bVar.f75959f;
                    if (nVar5.f76046k && nVar5.l[i42]) {
                        k16.O(k16.H() * 6);
                    }
                }
                if (!bVar.c()) {
                    this.f75914B = null;
                }
                this.f75943r = 3;
                return 0;
            }
            if (bVar.f75957d.f76052a.f76027h == i13) {
                this.f75915C -= 8;
                ((C2802j) interfaceC2807o2).h(8, false);
            }
            if (MimeTypes.AUDIO_AC4.equals(bVar.f75957d.f76052a.f76026g.f86915o)) {
                this.f75916D = bVar.d(this.f75915C, 7);
                C2795c.a(this.f75915C, k10);
                m12.b(7, k10);
                this.f75916D += 7;
                i17 = 0;
            } else {
                i17 = 0;
                this.f75916D = bVar.d(this.f75915C, 0);
            }
            this.f75915C += this.f75916D;
            this.f75943r = 4;
            this.f75917E = i17;
        }
        o oVar = bVar.f75957d;
        long jA2 = !bVar.f75965m ? oVar.f76057f[bVar.f75959f] : nVar5.f76044i[bVar.f75959f];
        if (u9 != null) {
            jA2 = u9.a(jA2);
        }
        l lVar2 = oVar.f76052a;
        int i43 = lVar2.f76030k;
        if (i43 == 0) {
            arrayDeque2 = arrayDeque;
            bVar = bVar;
            u10 = u9;
            while (true) {
                int i44 = this.f75916D;
                int i45 = this.f75915C;
                if (i44 >= i45) {
                    break;
                }
                this.f75916D += m12.a(interfaceC2807o2, i45 - i44, false);
            }
        } else {
            K k17 = this.f75932f;
            byte[] bArr2 = k17.f1638a;
            bArr2[0] = 0;
            bArr2[1] = 0;
            bArr2[i12] = 0;
            int i46 = 4 - i43;
            while (true) {
                bVar = bVar;
                if (this.f75916D < this.f75915C) {
                    int i47 = this.f75917E;
                    r rVar2 = lVar2.f76026g;
                    if (i47 == 0) {
                        int length = this.f75922J.length;
                        int i48 = lVar2.f76030k;
                        if (length <= 0) {
                            lVar = lVar2;
                            if (this.f75918F) {
                                i14 = i48;
                            }
                            ((C2802j) interfaceC2807o2).readFully(bArr2, i46, i14 + i15, false);
                            k17.N(0);
                            iM = k17.m();
                            if (iM >= 0) {
                                throw B.a(null, "Invalid NAL length");
                            }
                            this.f75917E = iM - i15;
                            K k18 = this.f75931e;
                            k18.N(0);
                            m12.b(4, k18);
                            this.f75916D += 4;
                            this.f75915C += i46;
                            if (this.f75922J.length <= 0 && i15 > 0 && (strC = g.c(rVar2)) != null) {
                                switch (strC.hashCode()) {
                                    case -1662541442:
                                        if (strC.equals(str3)) {
                                            i16 = 0;
                                        } else {
                                            i16 = -1;
                                        }
                                        break;
                                    case 1331836730:
                                        if (strC.equals(str4)) {
                                            i16 = 1;
                                        } else {
                                            i16 = -1;
                                        }
                                        break;
                                    case 1331856911:
                                        if (strC.equals("video/vvc")) {
                                            i16 = i12;
                                        } else {
                                            i16 = -1;
                                        }
                                        break;
                                    default:
                                        i16 = -1;
                                        break;
                                }
                                switch (i16) {
                                    case 0:
                                        if (((bArr2[4] & 126) >> 1) == 39) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        break;
                                    case 1:
                                        if ((bArr2[4] & 31) == 6) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        break;
                                    case 2:
                                        if (((bArr2[5] & 248) >> 3) == 23) {
                                            z10 = true;
                                            break;
                                        }
                                    default:
                                        z10 = false;
                                        break;
                                }
                            } else {
                                z10 = false;
                            }
                            this.f75919G = z10;
                            m12.b(i15, k17);
                            this.f75916D += i15;
                            if (i15 > 0 && !this.f75918F && g.d(bArr2, i15, rVar2)) {
                                this.f75918F = true;
                            }
                            lVar2 = lVar;
                        } else {
                            lVar = lVar2;
                        }
                        int iE2 = g.e(rVar2);
                        i14 = i48;
                        i15 = i48 + iE2 <= this.f75915C - this.f75916D ? iE2 : 0;
                        ((C2802j) interfaceC2807o2).readFully(bArr2, i46, i14 + i15, false);
                        k17.N(0);
                        iM = k17.m();
                        if (iM >= 0) {
                            throw B.a(null, "Invalid NAL length");
                        }
                        this.f75917E = iM - i15;
                        K k19 = this.f75931e;
                        k19.N(0);
                        m12.b(4, k19);
                        this.f75916D += 4;
                        this.f75915C += i46;
                        if (this.f75922J.length <= 0) {
                            z10 = false;
                        } else {
                            z10 = false;
                        }
                        this.f75919G = z10;
                        m12.b(i15, k17);
                        this.f75916D += i15;
                        if (i15 > 0) {
                            this.f75918F = true;
                        }
                        lVar2 = lVar;
                    } else {
                        l lVar3 = lVar2;
                        if (this.f75919G) {
                            K k20 = this.f75933g;
                            k20.K(i47);
                            str2 = str3;
                            ((C2802j) interfaceC2807o2).readFully(k20.f1638a, 0, this.f75917E, false);
                            m12.b(this.f75917E, k20);
                            iA = this.f75917E;
                            int iM2 = g.m(k20.f1638a, k20.f1640c);
                            k20.N(0);
                            k20.M(iM2);
                            int i49 = rVar2.f86917q;
                            if (i49 == -1) {
                                if (jVar.f2649e != 0) {
                                    jVar.c(0);
                                }
                            } else if (jVar.f2649e != i49) {
                                jVar.c(i49);
                            }
                            jVar.a(jA2, k20);
                            if ((bVar.a() & 4) != 0) {
                                jVar.b(0);
                            }
                        } else {
                            str2 = str3;
                            iA = m12.a(interfaceC2807o2, i47, false);
                        }
                        this.f75916D += iA;
                        this.f75917E -= iA;
                        lVar2 = lVar3;
                        str3 = str2;
                    }
                    arrayDeque = arrayDeque;
                    u9 = u9;
                } else {
                    arrayDeque2 = arrayDeque;
                    u10 = u9;
                }
            }
        }
        int iA3 = bVar.a();
        if (!this.f75918F) {
            iA3 |= 67108864;
        }
        int i50 = iA3;
        m mVarB2 = bVar.b();
        long j26 = jA2;
        m12.e(j26, i50, this.f75915C, 0, mVarB2 != null ? mVarB2.f76033c : null);
        while (!arrayDeque2.isEmpty()) {
            a aVarRemoveFirst = arrayDeque2.removeFirst();
            this.f75948x -= aVarRemoveFirst.f75953c;
            boolean z13 = aVarRemoveFirst.f75952b;
            long jA3 = aVarRemoveFirst.f75951a;
            if (z13) {
                jA3 += j26;
            }
            U u11 = u10;
            if (u10 != null) {
                jA3 = u11.a(jA3);
            }
            long j27 = jA3;
            for (M m13 : this.f75921I) {
                m13.e(j27, 1, aVarRemoveFirst.f75953c, this.f75948x, null);
            }
            u10 = u11;
        }
        if (!bVar.c()) {
            this.f75914B = null;
        }
        this.f75943r = 3;
        return 0;
    }

    @Override // Z3.InterfaceC2806n
    public final List e() {
        return this.f75942q;
    }

    public final void f() {
        this.f75943r = 0;
        this.f75946u = 0;
    }

    /* JADX WARN: Code duplicated, block: B:132:0x0389  */
    public final void j(long j10) throws B {
        z zVar;
        c cVar;
        String str;
        int i10;
        long j11;
        c cVar2;
        int i11;
        int i12;
        ArrayList arrayList;
        int i13;
        int i14;
        ArrayList arrayList2;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        byte[] bArr;
        int i20;
        boolean z10;
        int i21;
        boolean z11;
        long[] jArr;
        while (true) {
            ArrayDeque<D3.d.a> arrayDeque = this.f75938m;
            if (arrayDeque.isEmpty() || arrayDeque.peek().f2548b != j10) {
                break;
            }
            D3.d.a aVarPop = arrayDeque.pop();
            int i22 = aVarPop.f2547a;
            SparseArray<b> sparseArray = this.f75930d;
            ArrayList arrayList3 = aVarPop.f2549c;
            int i23 = this.f75928b;
            int i24 = 12;
            int i25 = 2;
            int i26 = 16;
            if (i22 == 1836019574) {
                C7053p c7053pG = g(arrayList3);
                D3.d.a aVarB = aVarPop.b(Atom.TYPE_mvex);
                aVarB.getClass();
                SparseArray sparseArray2 = new SparseArray();
                ArrayList arrayList4 = aVarB.f2549c;
                int size = arrayList4.size();
                int i27 = 0;
                long jC = C.TIME_UNSET;
                while (i27 < size) {
                    D3.d.b bVar = (D3.d.b) arrayList4.get(i27);
                    int i28 = bVar.f2547a;
                    K k10 = bVar.f2551b;
                    if (i28 == 1953654136) {
                        k10.N(i24);
                        i12 = i27;
                        Pair pairCreate = Pair.create(Integer.valueOf(k10.m()), new c(k10.m() - 1, k10.m(), k10.m(), k10.m()));
                        sparseArray2.put(((Integer) pairCreate.first).intValue(), (c) pairCreate.second);
                    } else {
                        i12 = i27;
                        if (i28 == 1835362404) {
                            k10.N(8);
                            jC = p394t4.b.e(k10.m()) == 0 ? k10.C() : k10.G();
                        }
                    }
                    i27 = i12 + 1;
                    i24 = 12;
                }
                int i29 = 0;
                D3.d.a aVarB2 = aVarPop.b(Atom.TYPE_meta);
                z zVarF = aVarB2 != null ? p394t4.b.f(aVarB2) : null;
                Z3.z zVar2 = new Z3.z();
                D3.d.b bVarC = aVarPop.c(Atom.TYPE_udta);
                if (bVarC != null) {
                    z zVarJ = p394t4.b.j(bVarC);
                    zVar2.b(zVarJ);
                    zVar = zVarJ;
                } else {
                    zVar = null;
                }
                D3.d.b bVarC2 = aVarPop.c(Atom.TYPE_mvhd);
                bVarC2.getClass();
                z zVar3 = new z(p394t4.b.g(bVarC2.f2551b));
                ArrayList arrayListI = p394t4.b.i(aVarPop, zVar2, jC, c7053pG, (i23 & 16) != 0, false, new C2.b(this, 9), false);
                int size2 = arrayListI.size();
                if (sparseArray.size() == 0) {
                    String strJ = C1727u0.j(arrayListI);
                    int i30 = 0;
                    while (i30 < size2) {
                        o oVar = (o) arrayListI.get(i30);
                        l lVar = oVar.f76052a;
                        int i31 = lVar.f76021b;
                        r rVar = lVar.f76026g;
                        if (i31 == 3 && MimeTypes.APPLICATION_MP4CEA608.equals(rVar.f86915o) && this.f75923K.length > 0) {
                            int i32 = i29;
                            while (true) {
                                List<r> list = this.f75929c;
                                str = strJ;
                                if (i32 >= list.size()) {
                                    i10 = this.f75923K[i29];
                                    break;
                                } else if (Objects.equals(list.get(i32).f86905d, rVar.f86905d)) {
                                    i10 = this.f75923K[i32];
                                    break;
                                } else {
                                    i32++;
                                    strJ = str;
                                }
                            }
                        } else {
                            str = strJ;
                            i10 = i30;
                        }
                        InterfaceC2808p interfaceC2808p = this.f75920H;
                        int i33 = lVar.f76021b;
                        M mTrack = interfaceC2808p.track(i10, i33);
                        ArrayList arrayList5 = arrayListI;
                        int i34 = size2;
                        long j12 = lVar.f76024e;
                        mTrack.g(j12);
                        int i35 = i30;
                        r.a aVarA = rVar.a();
                        aVarA.f86958m = A.n(str);
                        if (i33 == 1) {
                            int i36 = zVar2.f28140a;
                            j11 = j12;
                            if (i36 != -1 && (i11 = zVar2.f28141b) != -1) {
                                aVarA.f86934I = i36;
                                aVarA.f86935J = i11;
                            }
                        } else {
                            j11 = j12;
                        }
                        f.f(i33, zVarF, aVarA, rVar.l, zVar, zVar3);
                        int size3 = sparseArray2.size();
                        int i37 = lVar.f76020a;
                        if (size3 == 1) {
                            cVar2 = (c) sparseArray2.valueAt(i29);
                        } else {
                            cVar2 = (c) sparseArray2.get(i37);
                            cVar2.getClass();
                        }
                        sparseArray.put(i37, new b(mTrack, oVar, cVar2, new r(aVarA)));
                        this.f75950z = Math.max(this.f75950z, j11);
                        i30 = i35 + 1;
                        strJ = str;
                        size2 = i34;
                        arrayListI = arrayList5;
                        i29 = 0;
                    }
                    this.f75920H.endTracks();
                } else {
                    ArrayList arrayList6 = arrayListI;
                    m.y(sparseArray.size() == size2);
                    int i38 = 0;
                    while (i38 < size2) {
                        ArrayList arrayList7 = arrayList6;
                        o oVar2 = (o) arrayList7.get(i38);
                        l lVar2 = oVar2.f76052a;
                        b bVar2 = sparseArray.get(lVar2.f76020a);
                        if (sparseArray2.size() == 1) {
                            cVar = (c) sparseArray2.valueAt(0);
                        } else {
                            cVar = (c) sparseArray2.get(lVar2.f76020a);
                            cVar.getClass();
                        }
                        bVar2.f75957d = oVar2;
                        bVar2.f75958e = cVar;
                        bVar2.f75954a.f(bVar2.f75963j);
                        bVar2.e();
                        i38++;
                        arrayList6 = arrayList7;
                    }
                }
            } else {
                int i39 = 4;
                if (i22 == 1836019558) {
                    ArrayList arrayList8 = aVarPop.f2550d;
                    int size4 = arrayList8.size();
                    int i40 = 0;
                    while (i40 < size4) {
                        D3.d.a aVar = (D3.d.a) arrayList8.get(i40);
                        if (aVar.f2547a == 1953653094) {
                            D3.d.b bVarC3 = aVar.c(Atom.TYPE_tfhd);
                            bVarC3.getClass();
                            K k11 = bVarC3.f2551b;
                            k11.N(8);
                            int iM = k11.m();
                            byte[] bArr2 = p394t4.b.f75874a;
                            b bVar3 = sparseArray.get(k11.m());
                            if (bVar3 == null) {
                                bVar3 = null;
                            } else {
                                int i41 = iM & 1;
                                n nVar = bVar3.f75955b;
                                if (i41 != 0) {
                                    long jG = k11.G();
                                    nVar.f76037b = jG;
                                    nVar.f76038c = jG;
                                }
                                c cVar3 = bVar3.f75958e;
                                nVar.f76036a = new c((iM & 2) != 0 ? k11.m() - 1 : cVar3.f75907a, (iM & 8) != 0 ? k11.m() : cVar3.f75908b, (iM & 16) != 0 ? k11.m() : cVar3.f75909c, (iM & 32) != 0 ? k11.m() : cVar3.f75910d);
                            }
                            if (bVar3 == null) {
                                arrayList = arrayList8;
                                i13 = size4;
                                i14 = i40;
                                arrayList2 = arrayList3;
                                i15 = i23;
                                i16 = i26;
                                i17 = i39;
                            } else {
                                n nVar2 = bVar3.f75955b;
                                long j13 = nVar2.f76050p;
                                boolean z12 = nVar2.f76051q;
                                bVar3.e();
                                bVar3.f75965m = true;
                                D3.d.b bVarC4 = aVar.c(Atom.TYPE_tfdt);
                                if (bVarC4 == null || (i23 & 2) != 0) {
                                    nVar2.f76050p = j13;
                                    nVar2.f76051q = z12;
                                } else {
                                    K k12 = bVarC4.f2551b;
                                    k12.N(8);
                                    nVar2.f76050p = p394t4.b.e(k12.m()) == 1 ? k12.G() : k12.C();
                                    nVar2.f76051q = true;
                                }
                                ArrayList arrayList9 = aVar.f2549c;
                                int size5 = arrayList9.size();
                                int i42 = 0;
                                int i43 = 0;
                                int i44 = 0;
                                while (true) {
                                    i18 = Atom.TYPE_trun;
                                    if (i42 >= size5) {
                                        break;
                                    }
                                    ArrayList arrayList10 = arrayList8;
                                    D3.d.b bVar4 = (D3.d.b) arrayList9.get(i42);
                                    int i45 = size4;
                                    if (bVar4.f2547a == 1953658222) {
                                        K k13 = bVar4.f2551b;
                                        k13.N(12);
                                        int iE = k13.E();
                                        if (iE > 0) {
                                            i44 += iE;
                                            i43++;
                                        }
                                    }
                                    i42++;
                                    size4 = i45;
                                    arrayList8 = arrayList10;
                                }
                                arrayList = arrayList8;
                                i13 = size4;
                                bVar3.f75961h = 0;
                                bVar3.f75960g = 0;
                                bVar3.f75959f = 0;
                                nVar2.f76039d = i43;
                                nVar2.f76040e = i44;
                                if (nVar2.f76042g.length < i43) {
                                    nVar2.f76041f = new long[i43];
                                    nVar2.f76042g = new int[i43];
                                }
                                if (nVar2.f76043h.length < i44) {
                                    int i46 = (i44 * 125) / 100;
                                    nVar2.f76043h = new int[i46];
                                    nVar2.f76044i = new long[i46];
                                    nVar2.f76045j = new boolean[i46];
                                    nVar2.l = new boolean[i46];
                                }
                                int i47 = 0;
                                int i48 = 0;
                                int i49 = 0;
                                while (i47 < size5) {
                                    long j14 = 0;
                                    D3.d.b bVar5 = (D3.d.b) arrayList9.get(i47);
                                    if (bVar5.f2547a == i18) {
                                        int i50 = i48 + 1;
                                        K k14 = bVar5.f2551b;
                                        k14.N(8);
                                        int iM2 = k14.m();
                                        byte[] bArr3 = p394t4.b.f75874a;
                                        o oVar3 = bVar3.f75957d;
                                        int i51 = i48;
                                        c cVar4 = nVar2.f76036a;
                                        int i52 = d0.f1720a;
                                        nVar2.f76042g[i51] = k14.E();
                                        long[] jArr2 = nVar2.f76041f;
                                        int i53 = i49;
                                        long j15 = nVar2.f76037b;
                                        jArr2[i51] = j15;
                                        if ((iM2 & 1) != 0) {
                                            jArr2[i51] = j15 + ((long) k14.m());
                                        }
                                        boolean z13 = (iM2 & 4) != 0;
                                        int iM3 = cVar4.f75910d;
                                        if (z13) {
                                            iM3 = k14.m();
                                        }
                                        boolean z14 = (iM2 & 256) != 0;
                                        boolean z15 = z13;
                                        boolean z16 = (iM2 & 512) != 0;
                                        boolean z17 = (iM2 & 1024) != 0;
                                        boolean z18 = (iM2 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
                                        l lVar3 = oVar3.f76052a;
                                        boolean z19 = z17;
                                        long[] jArr3 = lVar3.f76028i;
                                        int i54 = iM3;
                                        if (jArr3 == null || jArr3.length != 1 || (jArr = lVar3.f76029j) == null) {
                                            z11 = z14;
                                        } else {
                                            long j16 = jArr3[0];
                                            if (j16 == 0) {
                                                z11 = z14;
                                            } else {
                                                RoundingMode roundingMode = RoundingMode.DOWN;
                                                z11 = z14;
                                                if (d0.V(j16, 1000000L, lVar3.f76023d, roundingMode) + d0.V(jArr[0], 1000000L, lVar3.f76022c, roundingMode) >= lVar3.f76024e) {
                                                }
                                            }
                                            j14 = jArr[0];
                                        }
                                        int[] iArr = nVar2.f76043h;
                                        long[] jArr4 = nVar2.f76044i;
                                        boolean[] zArr = nVar2.f76045j;
                                        boolean z20 = lVar3.f76021b == i25 && (i23 & 1) != 0;
                                        int i55 = i53 + nVar2.f76042g[i51];
                                        long j17 = nVar2.f76050p;
                                        int i56 = i53;
                                        while (i56 < i55) {
                                            int iM4 = z11 ? k14.m() : cVar4.f75908b;
                                            int i57 = i55;
                                            if (iM4 < 0) {
                                                throw B.a(null, "Unexpected negative value: " + iM4);
                                            }
                                            int iM5 = z16 ? k14.m() : cVar4.f75909c;
                                            if (iM5 < 0) {
                                                throw B.a(null, "Unexpected negative value: " + iM5);
                                            }
                                            int iM6 = z19 ? k14.m() : (i56 == 0 && z15) ? i54 : cVar4.f75910d;
                                            int i58 = i23;
                                            boolean z21 = z18;
                                            long jV = d0.V((((long) (z18 ? k14.m() : 0)) + j17) - j14, 1000000L, lVar3.f76022c, RoundingMode.DOWN);
                                            jArr4[i56] = jV;
                                            if (!nVar2.f76051q) {
                                                jArr4[i56] = jV + bVar3.f75957d.f76060i;
                                            }
                                            iArr[i56] = iM5;
                                            zArr[i56] = ((iM6 >> 16) & 1) == 0 && (!z20 || i56 == 0);
                                            j17 += (long) iM4;
                                            i56++;
                                            i55 = i57;
                                            z20 = z20;
                                            zArr = zArr;
                                            cVar4 = cVar4;
                                            i23 = i58;
                                            z18 = z21;
                                        }
                                        i21 = i23;
                                        nVar2.f76050p = j17;
                                        i49 = i55;
                                        i48 = i50;
                                    } else {
                                        i21 = i23;
                                    }
                                    i47++;
                                    i40 = i40;
                                    size5 = size5;
                                    arrayList3 = arrayList3;
                                    i23 = i21;
                                    i18 = Atom.TYPE_trun;
                                    i25 = 2;
                                }
                                i14 = i40;
                                arrayList2 = arrayList3;
                                i15 = i23;
                                o oVar4 = bVar3.f75957d;
                                c cVar5 = nVar2.f76036a;
                                cVar5.getClass();
                                m mVar = oVar4.f76052a.l[cVar5.f75907a];
                                D3.d.b bVarC5 = aVar.c(Atom.TYPE_saiz);
                                if (bVarC5 != null) {
                                    mVar.getClass();
                                    K k15 = bVarC5.f2551b;
                                    k15.N(8);
                                    int iM7 = k15.m();
                                    byte[] bArr4 = p394t4.b.f75874a;
                                    if ((iM7 & 1) == 1) {
                                        k15.O(8);
                                    }
                                    int iA = k15.A();
                                    int iE2 = k15.E();
                                    if (iE2 > nVar2.f76040e) {
                                        StringBuilder sbC = C1334e.c(iE2, "Saiz sample count ", " is greater than fragment sample count");
                                        sbC.append(nVar2.f76040e);
                                        throw B.a(null, sbC.toString());
                                    }
                                    int i59 = mVar.f76034d;
                                    if (iA == 0) {
                                        boolean[] zArr2 = nVar2.l;
                                        i20 = 0;
                                        for (int i60 = 0; i60 < iE2; i60++) {
                                            int iA2 = k15.A();
                                            i20 += iA2;
                                            zArr2[i60] = iA2 > i59;
                                        }
                                        z10 = false;
                                    } else {
                                        boolean z22 = iA > i59;
                                        i20 = iA * iE2;
                                        z10 = false;
                                        Arrays.fill(nVar2.l, 0, iE2, z22);
                                    }
                                    Arrays.fill(nVar2.l, iE2, nVar2.f76040e, z10);
                                    if (i20 > 0) {
                                        nVar2.f76048n.K(i20);
                                        nVar2.f76046k = true;
                                        nVar2.f76049o = true;
                                    }
                                }
                                D3.d.b bVarC6 = aVar.c(Atom.TYPE_saio);
                                if (bVarC6 != null) {
                                    K k16 = bVarC6.f2551b;
                                    k16.N(8);
                                    int iM8 = k16.m();
                                    byte[] bArr5 = p394t4.b.f75874a;
                                    if ((iM8 & 1) == 1) {
                                        k16.O(8);
                                    }
                                    int iE3 = k16.E();
                                    if (iE3 != 1) {
                                        throw B.a(null, "Unexpected saio entry count: " + iE3);
                                    }
                                    nVar2.f76038c += p394t4.b.e(iM8) == 0 ? k16.C() : k16.G();
                                }
                                D3.d.b bVarC7 = aVar.c(Atom.TYPE_senc);
                                if (bVarC7 != null) {
                                    h(bVarC7.f2551b, 0, nVar2);
                                }
                                String str2 = mVar != null ? mVar.f76032b : null;
                                K k17 = null;
                                K k18 = null;
                                for (int i61 = 0; i61 < arrayList9.size(); i61++) {
                                    D3.d.b bVar6 = (D3.d.b) arrayList9.get(i61);
                                    K k19 = bVar6.f2551b;
                                    int i62 = bVar6.f2547a;
                                    if (i62 == 1935828848) {
                                        k19.N(12);
                                        if (k19.m() == 1936025959) {
                                            k17 = k19;
                                        }
                                    } else if (i62 == 1936158820) {
                                        k19.N(12);
                                        if (k19.m() == 1936025959) {
                                            k18 = k19;
                                        }
                                    }
                                }
                                if (k17 == null || k18 == null) {
                                    i17 = i39;
                                    i25 = 2;
                                } else {
                                    k17.N(8);
                                    int iE4 = p394t4.b.e(k17.m());
                                    i17 = i39;
                                    k17.O(i17);
                                    if (iE4 == 1) {
                                        k17.O(i17);
                                    }
                                    if (k17.m() != 1) {
                                        throw B.c("Entry count in sbgp != 1 (unsupported).");
                                    }
                                    k18.N(8);
                                    int iE5 = p394t4.b.e(k18.m());
                                    k18.O(i17);
                                    if (iE5 != 1) {
                                        i19 = 2;
                                        if (iE5 >= 2) {
                                            k18.O(i17);
                                        }
                                    } else {
                                        if (k18.C() == 0) {
                                            throw B.c("Variable length description in sgpd found (unsupported)");
                                        }
                                        i19 = 2;
                                    }
                                    if (k18.C() != 1) {
                                        throw B.c("Entry count in sgpd != 1 (unsupported).");
                                    }
                                    k18.O(1);
                                    int iA3 = k18.A();
                                    int i63 = (iA3 & 240) >> 4;
                                    int i64 = iA3 & 15;
                                    i25 = i19;
                                    boolean z23 = k18.A() == 1;
                                    if (z23) {
                                        int iA4 = k18.A();
                                        int i65 = i26;
                                        byte[] bArr6 = new byte[i65];
                                        k18.k(bArr6, 0, i65);
                                        if (iA4 == 0) {
                                            int iA5 = k18.A();
                                            byte[] bArr7 = new byte[iA5];
                                            k18.k(bArr7, 0, iA5);
                                            bArr = bArr7;
                                        } else {
                                            bArr = null;
                                        }
                                        nVar2.f76046k = true;
                                        nVar2.f76047m = new m(z23, str2, iA4, bArr6, i63, i64, bArr);
                                    }
                                }
                                int size6 = arrayList9.size();
                                for (int i66 = 0; i66 < size6; i66++) {
                                    D3.d.b bVar7 = (D3.d.b) arrayList9.get(i66);
                                    if (bVar7.f2547a == 1970628964) {
                                        K k20 = bVar7.f2551b;
                                        k20.N(8);
                                        byte[] bArr8 = this.f75934h;
                                        k20.k(bArr8, 0, 16);
                                        if (Arrays.equals(bArr8, f75911O)) {
                                            h(k20, 16, nVar2);
                                        }
                                    }
                                }
                                i16 = 16;
                            }
                        } else {
                            arrayList = arrayList8;
                            i13 = size4;
                            i14 = i40;
                            arrayList2 = arrayList3;
                            i15 = i23;
                            i16 = i26;
                            i17 = i39;
                        }
                        i40 = i14 + 1;
                        i26 = i16;
                        i39 = i17;
                        size4 = i13;
                        arrayList8 = arrayList;
                        arrayList3 = arrayList2;
                        i23 = i15;
                    }
                    C7053p c7053pG2 = g(arrayList3);
                    if (c7053pG2 != null) {
                        int size7 = sparseArray.size();
                        for (int i67 = 0; i67 < size7; i67++) {
                            b bVarValueAt = sparseArray.valueAt(i67);
                            o oVar5 = bVarValueAt.f75957d;
                            c cVar6 = bVarValueAt.f75955b.f76036a;
                            int i68 = d0.f1720a;
                            m mVar2 = oVar5.f76052a.l[cVar6.f75907a];
                            C7053p c7053pA = c7053pG2.a(mVar2 != null ? mVar2.f76032b : null);
                            r.a aVarA2 = bVarValueAt.f75963j.a();
                            aVarA2.f86963r = c7053pA;
                            bVarValueAt.f75954a.f(new r(aVarA2));
                        }
                    }
                    if (this.f75949y != C.TIME_UNSET) {
                        int size8 = sparseArray.size();
                        for (int i69 = 0; i69 < size8; i69++) {
                            b bVarValueAt2 = sparseArray.valueAt(i69);
                            long j18 = this.f75949y;
                            int i70 = bVarValueAt2.f75959f;
                            while (true) {
                                n nVar3 = bVarValueAt2.f75955b;
                                if (i70 >= nVar3.f76040e || nVar3.f76044i[i70] > j18) {
                                    break;
                                }
                                if (nVar3.f76045j[i70]) {
                                    bVarValueAt2.f75962i = i70;
                                }
                                i70++;
                            }
                        }
                        this.f75949y = C.TIME_UNSET;
                    }
                } else if (!arrayDeque.isEmpty()) {
                    arrayDeque.peek().f2550d.add(aVarPop);
                }
            }
        }
        f();
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long j10, long j11) {
        SparseArray<b> sparseArray = this.f75930d;
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            sparseArray.valueAt(i10).e();
        }
        this.f75939n.clear();
        this.f75948x = 0;
        this.f75940o.f2648d.clear();
        this.f75949y = j11;
        this.f75938m.clear();
        f();
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
    }
}
