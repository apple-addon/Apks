package G4;

import C3.U;
import C3.d0;
import Z3.AbstractC2797e;
import Z3.C2802j;
import Z3.InterfaceC2806n;
import Z3.InterfaceC2807o;
import Z3.InterfaceC2808p;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.apple.android.music.playback.BR;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J implements InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<U> f4677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3.K f4678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseIntArray f4679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1141i f4680f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final w4.n.a f4681g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SparseArray<K> f4682h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SparseBooleanArray f4683i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SparseBooleanArray f4684j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final H f4685k;
    public G l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public InterfaceC2808p f4686m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4687n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4688o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4689p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4690q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public K f4691r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4692s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4693t;

    public J(int i10, int i11, w4.n.a aVar, U u9, C1141i c1141i) {
        this.f4680f = c1141i;
        this.f4675a = i10;
        this.f4676b = i11;
        this.f4681g = aVar;
        if (i10 == 1 || i10 == 2) {
            this.f4677c = Collections.singletonList(u9);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f4677c = arrayList;
            arrayList.add(u9);
        }
        this.f4678d = new C3.K(new byte[9400], 0);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.f4683i = sparseBooleanArray;
        this.f4684j = new SparseBooleanArray();
        SparseArray<K> sparseArray = new SparseArray<>();
        this.f4682h = sparseArray;
        this.f4679e = new SparseIntArray();
        this.f4685k = new H();
        this.f4686m = InterfaceC2808p.f28120q;
        this.f4693t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i12 = 0; i12 < size; i12++) {
            sparseArray.put(sparseArray2.keyAt(i12), (K) sparseArray2.valueAt(i12));
        }
        sparseArray.put(0, new D(new a()));
        this.f4691r = null;
    }

    @Override // Z3.InterfaceC2806n
    public final void a(InterfaceC2808p interfaceC2808p) {
        if ((this.f4676b & 1) == 0) {
            interfaceC2808p = new p450w4.o(interfaceC2808p, this.f4681g);
        }
        this.f4686m = interfaceC2808p;
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(InterfaceC2807o interfaceC2807o) throws IOException {
        byte[] bArr = this.f4678d.f1638a;
        C2802j c2802j = (C2802j) interfaceC2807o;
        c2802j.peekFully(bArr, 0, 940, false);
        for (int i10 = 0; i10 < 188; i10++) {
            int i11 = 0;
            while (true) {
                if (i11 >= 5) {
                    c2802j.h(i10, false);
                    return true;
                }
                if (bArr[(i11 * 188) + i10] != 71) {
                    break;
                }
                i11++;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Z3.InterfaceC2806n
    public final int c(InterfaceC2807o interfaceC2807o, Z3.E e10) throws IOException {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        long j10 = ((C2802j) interfaceC2807o).f28091c;
        int i15 = this.f4675a;
        boolean z10 = i15 == 2;
        if (this.f4688o) {
            long j11 = com.google.android.exoplayer2.C.TIME_UNSET;
            H h3 = this.f4685k;
            if (j10 != -1 && !z10 && !h3.f4668c) {
                int i16 = this.f4693t;
                if (i16 <= 0) {
                    h3.a((C2802j) interfaceC2807o);
                    return 0;
                }
                boolean z11 = h3.f4670e;
                C3.K k10 = h3.f4667b;
                if (z11) {
                    if (h3.f4672g == com.google.android.exoplayer2.C.TIME_UNSET) {
                        h3.a((C2802j) interfaceC2807o);
                        return 0;
                    }
                    if (h3.f4669d) {
                        long j12 = h3.f4671f;
                        if (j12 == com.google.android.exoplayer2.C.TIME_UNSET) {
                            h3.a((C2802j) interfaceC2807o);
                            return 0;
                        }
                        U u9 = h3.f4666a;
                        h3.f4673h = u9.c(h3.f4672g) - u9.b(j12);
                        h3.a((C2802j) interfaceC2807o);
                        return 0;
                    }
                    C2802j c2802j = (C2802j) interfaceC2807o;
                    int iMin = (int) Math.min(112800, c2802j.f28091c);
                    long j13 = 0;
                    if (c2802j.f28092d != j13) {
                        e10.f27974a = j13;
                        return 1;
                    }
                    k10.K(iMin);
                    c2802j.f28094f = 0;
                    c2802j.peekFully(k10.f1638a, 0, iMin, false);
                    int i17 = k10.f1640c;
                    for (int i18 = k10.f1639b; i18 < i17; i18++) {
                        if (k10.f1638a[i18] == 71) {
                            long jE = L.e(k10, i18, i16);
                            if (jE != com.google.android.exoplayer2.C.TIME_UNSET) {
                                j11 = jE;
                                break;
                            }
                        }
                    }
                    h3.f4671f = j11;
                    h3.f4669d = true;
                    return 0;
                }
                C2802j c2802j2 = (C2802j) interfaceC2807o;
                long j14 = c2802j2.f28091c;
                int iMin2 = (int) Math.min(112800, j14);
                long j15 = j14 - ((long) iMin2);
                if (c2802j2.f28092d != j15) {
                    e10.f27974a = j15;
                    return 1;
                }
                k10.K(iMin2);
                c2802j2.f28094f = 0;
                c2802j2.peekFully(k10.f1638a, 0, iMin2, false);
                int i19 = k10.f1639b;
                int i20 = k10.f1640c;
                for (int i21 = i20 - 188; i21 >= i19; i21--) {
                    byte[] bArr = k10.f1638a;
                    int i22 = 0;
                    for (int i23 = -4; i23 <= 4; i23++) {
                        int i24 = (i23 * 188) + i21;
                        if (i24 >= i19 && i24 < i20 && bArr[i24] == 71) {
                            i22++;
                            if (i22 == 5) {
                                long jE2 = L.e(k10, i21, i16);
                                if (jE2 == com.google.android.exoplayer2.C.TIME_UNSET) {
                                    break;
                                }
                                j11 = jE2;
                                break;
                            }
                        } else {
                            i22 = 0;
                        }
                    }
                }
                h3.f4672g = j11;
                h3.f4670e = true;
                return 0;
            }
            if (this.f4689p) {
                i11 = i15;
            } else {
                this.f4689p = true;
                long j16 = h3.f4673h;
                if (j16 != com.google.android.exoplayer2.C.TIME_UNSET) {
                    i11 = i15;
                    G g10 = new G(new AbstractC2797e.b(), new G.a(this.f4693t, h3.f4666a), j16, 1 + j16, 0L, j10, 188L, 940);
                    this.l = g10;
                    this.f4686m.b(g10.f28052a);
                } else {
                    i11 = i15;
                    this.f4686m.b(new Z3.F.b(j16));
                }
            }
            if (this.f4690q) {
                this.f4690q = false;
                seek(0L, 0L);
                if (((C2802j) interfaceC2807o).f28092d != 0) {
                    e10.f27974a = 0L;
                    return 1;
                }
            }
            i10 = 1;
            G g11 = this.l;
            if (g11 != null && g11.f28054c != null) {
                return g11.a((C2802j) interfaceC2807o, e10);
            }
        } else {
            i10 = 1;
            i11 = i15;
        }
        C3.K k11 = this.f4678d;
        byte[] bArr2 = k11.f1638a;
        if (9400 - k11.f1639b < 188) {
            int iA = k11.a();
            if (iA > 0) {
                System.arraycopy(bArr2, k11.f1639b, bArr2, 0, iA);
            }
            k11.L(bArr2, iA);
        }
        while (true) {
            int iA2 = k11.a();
            SparseArray<K> sparseArray = this.f4682h;
            if (iA2 >= 188) {
                int i25 = k11.f1639b;
                int i26 = k11.f1640c;
                byte[] bArr3 = k11.f1638a;
                int i27 = i25;
                while (i27 < i26 && bArr3[i27] != 71) {
                    i27++;
                }
                k11.N(i27);
                int i28 = i27 + 188;
                if (i28 > i26) {
                    int i29 = (i27 - i25) + this.f4692s;
                    this.f4692s = i29;
                    i12 = i11;
                    i13 = 2;
                    if (i12 == 2 && i29 > 376) {
                        throw p509z3.B.a(null, "Cannot find sync byte. Most likely not a Transport Stream.");
                    }
                } else {
                    i12 = i11;
                    i13 = 2;
                    this.f4692s = 0;
                }
                int i30 = k11.f1640c;
                if (i28 > i30) {
                    return 0;
                }
                int iM = k11.m();
                if ((8388608 & iM) != 0) {
                    k11.N(i28);
                    return 0;
                }
                int i31 = (4194304 & iM) != 0 ? i10 : 0;
                int i32 = (2096896 & iM) >> 8;
                int i33 = (iM & 32) != 0 ? i10 : 0;
                K k12 = (iM & 16) != 0 ? sparseArray.get(i32) : null;
                if (k12 == null) {
                    k11.N(i28);
                    return 0;
                }
                if (i12 != i13) {
                    int i34 = iM & 15;
                    SparseIntArray sparseIntArray = this.f4679e;
                    i14 = i10;
                    int i35 = sparseIntArray.get(i32, i34 - 1);
                    sparseIntArray.put(i32, i34);
                    if (i35 == i34) {
                        k11.N(i28);
                        return 0;
                    }
                    if (i34 != ((i35 + 1) & 15)) {
                        k12.seek();
                    }
                } else {
                    i14 = i10;
                }
                if (i33 != 0) {
                    int iA3 = k11.A();
                    i31 |= (k11.A() & 64) != 0 ? i13 : 0;
                    k11.O(iA3 - 1);
                }
                boolean z12 = this.f4688o;
                if (i12 == i13 || z12 || !this.f4684j.get(i32, false)) {
                    k11.M(i28);
                    k12.b(i31, k11);
                    k11.M(i30);
                }
                if (i12 != i13 && !z12 && this.f4688o && j10 != -1) {
                    this.f4690q = i14;
                }
                k11.N(i28);
                return 0;
            }
            int i36 = k11.f1640c;
            int i37 = ((C2802j) interfaceC2807o).read(bArr2, i36, 9400 - i36);
            if (i37 == -1) {
                for (int i38 = 0; i38 < sparseArray.size(); i38++) {
                    K kValueAt = sparseArray.valueAt(i38);
                    if (kValueAt instanceof x) {
                        x xVar = (x) kValueAt;
                        int i39 = (!z10 || xVar.d()) ? i10 : 0;
                        if (xVar.f4997c == 3 && xVar.f5004j == -1 && ((!z10 || !(xVar.f4995a instanceof C1145m)) && i39 != 0)) {
                            xVar.b(i10, new C3.K());
                        }
                    }
                }
                return -1;
            }
            k11.M(i36 + i37);
        }
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long j10, long j11) {
        G g10;
        long j12;
        F3.m.y(this.f4675a != 2);
        List<U> list = this.f4677c;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            U u9 = list.get(i10);
            synchronized (u9) {
                j12 = u9.f1695b;
            }
            boolean z10 = j12 == com.google.android.exoplayer2.C.TIME_UNSET;
            if (!z10) {
                long jD = u9.d();
                z10 = (jD == com.google.android.exoplayer2.C.TIME_UNSET || jD == 0 || jD == j11) ? false : true;
            }
            if (z10) {
                u9.f(j11);
            }
        }
        if (j11 != 0 && (g10 = this.l) != null) {
            g10.c(j11);
        }
        this.f4678d.K(0);
        this.f4679e.clear();
        int i11 = 0;
        while (true) {
            SparseArray<K> sparseArray = this.f4682h;
            if (i11 >= sparseArray.size()) {
                this.f4692s = 0;
                return;
            } else {
                sparseArray.valueAt(i11).seek();
                i11++;
            }
        }
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements C {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C3.I f4694a = new C3.I(new byte[4], 4);

        public a() {
        }

        @Override // G4.C
        public final void b(C3.K k10) {
            J j10;
            if (k10.A() == 0 && (k10.A() & 128) != 0) {
                k10.O(6);
                int iA = k10.a() / 4;
                int i10 = 0;
                while (true) {
                    j10 = J.this;
                    if (i10 >= iA) {
                        break;
                    }
                    C3.I i11 = this.f4694a;
                    k10.k(i11.f1630a, 0, 4);
                    i11.m(0);
                    int iG = i11.g(16);
                    i11.o(3);
                    if (iG == 0) {
                        i11.o(13);
                    } else {
                        int iG2 = i11.g(13);
                        if (j10.f4682h.get(iG2) == null) {
                            j10.f4682h.put(iG2, new D(j10.new b(iG2)));
                            j10.f4687n++;
                        }
                    }
                    i10++;
                }
                if (j10.f4675a != 2) {
                    j10.f4682h.remove(0);
                }
            }
        }

        @Override // G4.C
        public final void a(U u9, InterfaceC2808p interfaceC2808p, K.c cVar) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements C {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C3.I f4696a = new C3.I(new byte[5], 5);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final SparseArray<K> f4697b = new SparseArray<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final SparseIntArray f4698c = new SparseIntArray();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f4699d;

        public b(int i10) {
            this.f4699d = i10;
        }

        /* JADX WARN: Code duplicated, block: B:42:0x0130  */
        @Override // G4.C
        public final void b(C3.K k10) {
            U u9;
            SparseBooleanArray sparseBooleanArray;
            SparseArray<K> sparseArray;
            U u10;
            int i10;
            int i11;
            char c10;
            if (k10.A() != 2) {
                return;
            }
            J j10 = J.this;
            int i12 = j10.f4675a;
            int i13 = 0;
            List<U> list = j10.f4677c;
            if (i12 == 1 || i12 == 2 || j10.f4687n == 1) {
                u9 = list.get(0);
            } else {
                u9 = new U(list.get(0).d());
                list.add(u9);
            }
            if ((k10.A() & 128) == 0) {
                return;
            }
            k10.O(1);
            int iH = k10.H();
            int i14 = 3;
            k10.O(3);
            C3.I i15 = this.f4696a;
            k10.k(i15.f1630a, 0, 2);
            i15.m(0);
            i15.o(3);
            j10.f4693t = i15.g(13);
            k10.k(i15.f1630a, 0, 2);
            i15.m(0);
            i15.o(4);
            k10.O(i15.g(12));
            C1141i c1141i = j10.f4680f;
            int i16 = j10.f4675a;
            if (i16 == 2 && j10.f4691r == null) {
                K kA = c1141i.a(21, new K.b(21, null, 0, null, d0.f1725f));
                j10.f4691r = kA;
                if (kA != null) {
                    kA.a(u9, j10.f4686m, new K.c(iH, 21, com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ));
                }
            }
            SparseArray<K> sparseArray2 = this.f4697b;
            sparseArray2.clear();
            SparseIntArray sparseIntArray = this.f4698c;
            sparseIntArray.clear();
            int iA = k10.a();
            while (true) {
                sparseBooleanArray = j10.f4683i;
                if (iA <= 0) {
                    break;
                }
                k10.k(i15.f1630a, i13, 5);
                i15.m(i13);
                int iG = i15.g(8);
                i15.o(i14);
                int iG2 = i15.g(13);
                i15.o(4);
                int iG3 = i15.g(12);
                int i17 = k10.f1639b;
                int i18 = i17 + iG3;
                String str = null;
                ArrayList arrayList = null;
                int i19 = -1;
                int iA2 = 0;
                C3.I i20 = i15;
                while (true) {
                    if (k10.f1639b >= i18) {
                        i11 = iA;
                        break;
                    }
                    int iA3 = k10.A();
                    i11 = iA;
                    int iA4 = k10.f1639b + k10.A();
                    if (iA4 > i18) {
                        break;
                    }
                    if (iA3 == 5) {
                        long jC = k10.C();
                        if (jC == 1094921523) {
                            i19 = 129;
                        } else if (jC == 1161904947) {
                            i19 = 135;
                        } else if (jC == 1094921524) {
                            i19 = 172;
                        } else if (jC == 1212503619) {
                            i19 = 36;
                        }
                    } else if (iA3 == 106) {
                        u9 = u9;
                        iH = iH;
                        i19 = 129;
                    } else if (iA3 == 122) {
                        i19 = 135;
                    } else if (iA3 == 127) {
                        int iA5 = k10.A();
                        if (iA5 == 21) {
                            i19 = 172;
                        } else if (iA5 == 14) {
                            i19 = BR.explanation;
                        } else if (iA5 == 33) {
                            i19 = BR.extendGradientColor;
                        }
                    } else if (iA3 == 123) {
                        i19 = 138;
                    } else if (iA3 == 10) {
                        String strTrim = k10.y(3, StandardCharsets.UTF_8).trim();
                        iA2 = k10.A();
                        str = strTrim;
                    } else if (iA3 == 89) {
                        ArrayList arrayList2 = new ArrayList();
                        while (k10.f1639b < iA4) {
                            String strTrim2 = k10.y(3, StandardCharsets.UTF_8).trim();
                            k10.A();
                            U u11 = u9;
                            byte[] bArr = new byte[4];
                            k10.k(bArr, 0, 4);
                            arrayList2.add(new K.a(strTrim2, bArr));
                            u9 = u11;
                            iA4 = iA4;
                            iH = iH;
                        }
                        u9 = u9;
                        iH = iH;
                        iA4 = iA4;
                        arrayList = arrayList2;
                        i19 = 89;
                    } else {
                        u9 = u9;
                        iH = iH;
                        iA4 = iA4;
                        if (iA3 == 111) {
                            i19 = 257;
                        }
                    }
                    k10.O(iA4 - k10.f1639b);
                    u9 = u9;
                    iA = i11;
                    iH = iH;
                }
                U u12 = u9;
                int i21 = iH;
                k10.N(i18);
                K.b bVar = new K.b(i19, str, iA2, arrayList, Arrays.copyOfRange(k10.f1638a, i17, i18));
                if (iG == 6 || iG == 5) {
                    iG = i19;
                }
                int i22 = i11 - (iG3 + 5);
                int i23 = i16 == 2 ? iG : iG2;
                if (sparseBooleanArray.get(i23)) {
                    c10 = 21;
                } else {
                    c10 = 21;
                    K kA2 = (i16 == 2 && iG == 21) ? j10.f4691r : c1141i.a(iG, bVar);
                    if (i16 != 2 || iG2 < sparseIntArray.get(i23, com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ)) {
                        sparseIntArray.put(i23, iG2);
                        sparseArray2.put(i23, kA2);
                    }
                }
                iA = i22;
                u9 = u12;
                i15 = i20;
                iH = i21;
                i13 = 0;
                i14 = 3;
            }
            U u13 = u9;
            int i24 = iH;
            int size = sparseIntArray.size();
            int i25 = 0;
            while (true) {
                sparseArray = j10.f4682h;
                if (i25 >= size) {
                    break;
                }
                int iKeyAt = sparseIntArray.keyAt(i25);
                int iValueAt = sparseIntArray.valueAt(i25);
                sparseBooleanArray.put(iKeyAt, true);
                j10.f4684j.put(iValueAt, true);
                K kValueAt = sparseArray2.valueAt(i25);
                if (kValueAt != null) {
                    if (kValueAt != j10.f4691r) {
                        InterfaceC2808p interfaceC2808p = j10.f4686m;
                        i10 = i24;
                        K.c cVar = new K.c(i10, iKeyAt, com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ);
                        u10 = u13;
                        kValueAt.a(u10, interfaceC2808p, cVar);
                    } else {
                        u10 = u13;
                        i10 = i24;
                    }
                    sparseArray.put(iValueAt, kValueAt);
                } else {
                    u10 = u13;
                    i10 = i24;
                }
                i25++;
                u13 = u10;
                i24 = i10;
            }
            if (i16 == 2) {
                if (j10.f4688o) {
                    return;
                }
                j10.f4686m.endTracks();
                j10.f4687n = 0;
                j10.f4688o = true;
                return;
            }
            sparseArray.remove(this.f4699d);
            int i26 = i16 == 1 ? 0 : j10.f4687n - 1;
            j10.f4687n = i26;
            if (i26 == 0) {
                j10.f4686m.endTracks();
                j10.f4688o = true;
            }
        }

        @Override // G4.C
        public final void a(U u9, InterfaceC2808p interfaceC2808p, K.c cVar) {
        }
    }
}
