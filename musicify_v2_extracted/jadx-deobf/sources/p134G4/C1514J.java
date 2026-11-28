package p134G4;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p047C3.C0495I;
import p047C3.C0497K;
import p047C3.C0506U;
import p047C3.C0519d0;
import p112F3.C1255m;
import p521Z3.AbstractC8191e;
import p521Z3.C8175E;
import p521Z3.C8196j;
import p521Z3.InterfaceC8176F;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8201o;
import p521Z3.InterfaceC8202p;
import p924w4.C24309o;
import p924w4.InterfaceC24308n;
import p987z3.C25701B;

/* JADX INFO: renamed from: G4.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1514J implements InterfaceC8200n {

    /* JADX INFO: renamed from: a */
    public final int f4696a;

    /* JADX INFO: renamed from: b */
    public final int f4697b;

    /* JADX INFO: renamed from: c */
    public final List<C0506U> f4698c;

    /* JADX INFO: renamed from: d */
    public final C0497K f4699d;

    /* JADX INFO: renamed from: e */
    public final SparseIntArray f4700e;

    /* JADX INFO: renamed from: f */
    public final C1527i f4701f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC24308n.a f4702g;

    /* JADX INFO: renamed from: h */
    public final SparseArray<InterfaceC1515K> f4703h;

    /* JADX INFO: renamed from: i */
    public final SparseBooleanArray f4704i;

    /* JADX INFO: renamed from: j */
    public final SparseBooleanArray f4705j;

    /* JADX INFO: renamed from: k */
    public final C1512H f4706k;

    /* JADX INFO: renamed from: l */
    public C1511G f4707l;

    /* JADX INFO: renamed from: m */
    public InterfaceC8202p f4708m;

    /* JADX INFO: renamed from: n */
    public int f4709n;

    /* JADX INFO: renamed from: o */
    public boolean f4710o;

    /* JADX INFO: renamed from: p */
    public boolean f4711p;

    /* JADX INFO: renamed from: q */
    public boolean f4712q;

    /* JADX INFO: renamed from: r */
    public InterfaceC1515K f4713r;

    /* JADX INFO: renamed from: s */
    public int f4714s;

    /* JADX INFO: renamed from: t */
    public int f4715t;

    public C1514J(int i10, int i11, InterfaceC24308n.a aVar, C0506U c0506u, C1527i c1527i) {
        this.f4701f = c1527i;
        this.f4696a = i10;
        this.f4697b = i11;
        this.f4702g = aVar;
        if (i10 == 1 || i10 == 2) {
            this.f4698c = Collections.singletonList(c0506u);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f4698c = arrayList;
            arrayList.add(c0506u);
        }
        this.f4699d = new C0497K(new byte[9400], 0);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.f4704i = sparseBooleanArray;
        this.f4705j = new SparseBooleanArray();
        SparseArray<InterfaceC1515K> sparseArray = new SparseArray<>();
        this.f4703h = sparseArray;
        this.f4700e = new SparseIntArray();
        this.f4706k = new C1512H();
        this.f4708m = InterfaceC8202p.f28517q;
        this.f4715t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i12 = 0; i12 < size; i12++) {
            sparseArray.put(sparseArray2.keyAt(i12), (InterfaceC1515K) sparseArray2.valueAt(i12));
        }
        sparseArray.put(0, new C1508D(new a()));
        this.f4713r = null;
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: a */
    public final void mo2597a(InterfaceC8202p interfaceC8202p) {
        if ((this.f4697b & 1) == 0) {
            interfaceC8202p = new C24309o(interfaceC8202p, this.f4702g);
        }
        this.f4708m = interfaceC8202p;
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: b */
    public final boolean mo2598b(InterfaceC8201o interfaceC8201o) throws IOException {
        byte[] bArr = this.f4699d.f1631a;
        C8196j c8196j = (C8196j) interfaceC8201o;
        c8196j.peekFully(bArr, 0, 940, false);
        for (int i10 = 0; i10 < 188; i10++) {
            int i11 = 0;
            while (true) {
                if (i11 >= 5) {
                    c8196j.m10730h(i10, false);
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
    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: c */
    public final int mo2599c(InterfaceC8201o interfaceC8201o, C8175E c8175e) throws IOException {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        long j10 = ((C8196j) interfaceC8201o).f28488c;
        int i15 = this.f4696a;
        boolean z10 = i15 == 2;
        if (this.f4710o) {
            long j11 = C16311C.TIME_UNSET;
            C1512H c1512h = this.f4706k;
            if (j10 != -1 && !z10 && !c1512h.f4689c) {
                int i16 = this.f4715t;
                if (i16 <= 0) {
                    c1512h.m2607a((C8196j) interfaceC8201o);
                    return 0;
                }
                boolean z11 = c1512h.f4691e;
                C0497K c0497k = c1512h.f4688b;
                if (z11) {
                    if (c1512h.f4693g == C16311C.TIME_UNSET) {
                        c1512h.m2607a((C8196j) interfaceC8201o);
                        return 0;
                    }
                    if (c1512h.f4690d) {
                        long j12 = c1512h.f4692f;
                        if (j12 == C16311C.TIME_UNSET) {
                            c1512h.m2607a((C8196j) interfaceC8201o);
                            return 0;
                        }
                        C0506U c0506u = c1512h.f4687a;
                        c1512h.f4694h = c0506u.m931c(c1512h.f4693g) - c0506u.m930b(j12);
                        c1512h.m2607a((C8196j) interfaceC8201o);
                        return 0;
                    }
                    C8196j c8196j = (C8196j) interfaceC8201o;
                    int iMin = (int) Math.min(112800, c8196j.f28488c);
                    long j13 = 0;
                    if (c8196j.f28489d != j13) {
                        c8175e.f28370a = j13;
                        return 1;
                    }
                    c0497k.m880K(iMin);
                    c8196j.f28491f = 0;
                    c8196j.peekFully(c0497k.f1631a, 0, iMin, false);
                    int i17 = c0497k.f1633c;
                    for (int i18 = c0497k.f1632b; i18 < i17; i18++) {
                        if (c0497k.f1631a[i18] == 71) {
                            long jM2616e = C1516L.m2616e(c0497k, i18, i16);
                            if (jM2616e != C16311C.TIME_UNSET) {
                                j11 = jM2616e;
                                break;
                            }
                        }
                    }
                    c1512h.f4692f = j11;
                    c1512h.f4690d = true;
                    return 0;
                }
                C8196j c8196j2 = (C8196j) interfaceC8201o;
                long j14 = c8196j2.f28488c;
                int iMin2 = (int) Math.min(112800, j14);
                long j15 = j14 - ((long) iMin2);
                if (c8196j2.f28489d != j15) {
                    c8175e.f28370a = j15;
                    return 1;
                }
                c0497k.m880K(iMin2);
                c8196j2.f28491f = 0;
                c8196j2.peekFully(c0497k.f1631a, 0, iMin2, false);
                int i19 = c0497k.f1632b;
                int i20 = c0497k.f1633c;
                for (int i21 = i20 - 188; i21 >= i19; i21--) {
                    byte[] bArr = c0497k.f1631a;
                    int i22 = 0;
                    for (int i23 = -4; i23 <= 4; i23++) {
                        int i24 = (i23 * 188) + i21;
                        if (i24 >= i19 && i24 < i20 && bArr[i24] == 71) {
                            i22++;
                            if (i22 == 5) {
                                long jM2616e2 = C1516L.m2616e(c0497k, i21, i16);
                                if (jM2616e2 == C16311C.TIME_UNSET) {
                                    break;
                                }
                                j11 = jM2616e2;
                                break;
                            }
                        } else {
                            i22 = 0;
                        }
                    }
                }
                c1512h.f4693g = j11;
                c1512h.f4691e = true;
                return 0;
            }
            if (this.f4711p) {
                i11 = i15;
            } else {
                this.f4711p = true;
                long j16 = c1512h.f4694h;
                if (j16 != C16311C.TIME_UNSET) {
                    i11 = i15;
                    C1511G c1511g = new C1511G(new AbstractC8191e.b(), new C1511G.a(this.f4715t, c1512h.f4687a), j16, 1 + j16, 0L, j10, 188L, 940);
                    this.f4707l = c1511g;
                    this.f4708m.mo5365b(c1511g.f28449a);
                } else {
                    i11 = i15;
                    this.f4708m.mo5365b(new InterfaceC8176F.b(j16));
                }
            }
            if (this.f4712q) {
                this.f4712q = false;
                seek(0L, 0L);
                if (((C8196j) interfaceC8201o).f28489d != 0) {
                    c8175e.f28370a = 0L;
                    return 1;
                }
            }
            i10 = 1;
            C1511G c1511g2 = this.f4707l;
            if (c1511g2 != null && c1511g2.f28451c != null) {
                return c1511g2.m10718a((C8196j) interfaceC8201o, c8175e);
            }
        } else {
            i10 = 1;
            i11 = i15;
        }
        C0497K c0497k2 = this.f4699d;
        byte[] bArr2 = c0497k2.f1631a;
        if (9400 - c0497k2.f1632b < 188) {
            int iM885a = c0497k2.m885a();
            if (iM885a > 0) {
                System.arraycopy(bArr2, c0497k2.f1632b, bArr2, 0, iM885a);
            }
            c0497k2.m881L(bArr2, iM885a);
        }
        while (true) {
            int iM885a2 = c0497k2.m885a();
            SparseArray<InterfaceC1515K> sparseArray = this.f4703h;
            if (iM885a2 >= 188) {
                int i25 = c0497k2.f1632b;
                int i26 = c0497k2.f1633c;
                byte[] bArr3 = c0497k2.f1631a;
                int i27 = i25;
                while (i27 < i26 && bArr3[i27] != 71) {
                    i27++;
                }
                c0497k2.m883N(i27);
                int i28 = i27 + 188;
                if (i28 > i26) {
                    int i29 = (i27 - i25) + this.f4714s;
                    this.f4714s = i29;
                    i12 = i11;
                    i13 = 2;
                    if (i12 == 2 && i29 > 376) {
                        throw C25701B.m32071a(null, "Cannot find sync byte. Most likely not a Transport Stream.");
                    }
                } else {
                    i12 = i11;
                    i13 = 2;
                    this.f4714s = 0;
                }
                int i30 = c0497k2.f1633c;
                if (i28 > i30) {
                    return 0;
                }
                int iM894m = c0497k2.m894m();
                if ((8388608 & iM894m) != 0) {
                    c0497k2.m883N(i28);
                    return 0;
                }
                int i31 = (4194304 & iM894m) != 0 ? i10 : 0;
                int i32 = (2096896 & iM894m) >> 8;
                int i33 = (iM894m & 32) != 0 ? i10 : 0;
                InterfaceC1515K interfaceC1515K = (iM894m & 16) != 0 ? sparseArray.get(i32) : null;
                if (interfaceC1515K == null) {
                    c0497k2.m883N(i28);
                    return 0;
                }
                if (i12 != i13) {
                    int i34 = iM894m & 15;
                    SparseIntArray sparseIntArray = this.f4700e;
                    i14 = i10;
                    int i35 = sparseIntArray.get(i32, i34 - 1);
                    sparseIntArray.put(i32, i34);
                    if (i35 == i34) {
                        c0497k2.m883N(i28);
                        return 0;
                    }
                    if (i34 != ((i35 + 1) & 15)) {
                        interfaceC1515K.seek();
                    }
                } else {
                    i14 = i10;
                }
                if (i33 != 0) {
                    int iM870A = c0497k2.m870A();
                    i31 |= (c0497k2.m870A() & 64) != 0 ? i13 : 0;
                    c0497k2.m884O(iM870A - 1);
                }
                boolean z12 = this.f4710o;
                if (i12 == i13 || z12 || !this.f4705j.get(i32, false)) {
                    c0497k2.m882M(i28);
                    interfaceC1515K.mo2603b(i31, c0497k2);
                    c0497k2.m882M(i30);
                }
                if (i12 != i13 && !z12 && this.f4710o && j10 != -1) {
                    this.f4712q = i14;
                }
                c0497k2.m883N(i28);
                return 0;
            }
            int i36 = c0497k2.f1633c;
            int i37 = ((C8196j) interfaceC8201o).read(bArr2, i36, 9400 - i36);
            if (i37 == -1) {
                for (int i38 = 0; i38 < sparseArray.size(); i38++) {
                    InterfaceC1515K interfaceC1515KValueAt = sparseArray.valueAt(i38);
                    if (interfaceC1515KValueAt instanceof C1542x) {
                        C1542x c1542x = (C1542x) interfaceC1515KValueAt;
                        int i39 = (!z10 || c1542x.m2653d()) ? i10 : 0;
                        if (c1542x.f5034c == 3 && c1542x.f5041j == -1 && ((!z10 || !(c1542x.f5032a instanceof C1531m)) && i39 != 0)) {
                            c1542x.mo2603b(i10, new C0497K());
                        }
                    }
                }
                return -1;
            }
            c0497k2.m882M(i36 + i37);
        }
    }

    @Override // p521Z3.InterfaceC8200n
    public final void seek(long j10, long j11) {
        C1511G c1511g;
        long j12;
        C1255m.m2211y(this.f4696a != 2);
        List<C0506U> list = this.f4698c;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            C0506U c0506u = list.get(i10);
            synchronized (c0506u) {
                j12 = c0506u.f1688b;
            }
            boolean z10 = j12 == C16311C.TIME_UNSET;
            if (!z10) {
                long jM932d = c0506u.m932d();
                z10 = (jM932d == C16311C.TIME_UNSET || jM932d == 0 || jM932d == j11) ? false : true;
            }
            if (z10) {
                c0506u.m934f(j11);
            }
        }
        if (j11 != 0 && (c1511g = this.f4707l) != null) {
            c1511g.m10719c(j11);
        }
        this.f4699d.m880K(0);
        this.f4700e.clear();
        int i11 = 0;
        while (true) {
            SparseArray<InterfaceC1515K> sparseArray = this.f4703h;
            if (i11 >= sparseArray.size()) {
                this.f4714s = 0;
                return;
            } else {
                sparseArray.valueAt(i11).seek();
                i11++;
            }
        }
    }

    @Override // p521Z3.InterfaceC8200n
    public final void release() {
    }

    /* JADX INFO: renamed from: G4.J$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC1507C {

        /* JADX INFO: renamed from: a */
        public final C0495I f4716a = new C0495I(new byte[4], 4);

        public a() {
        }

        @Override // p134G4.InterfaceC1507C
        /* JADX INFO: renamed from: b */
        public final void mo2601b(C0497K c0497k) {
            C1514J c1514j;
            if (c0497k.m870A() == 0 && (c0497k.m870A() & 128) != 0) {
                c0497k.m884O(6);
                int iM885a = c0497k.m885a() / 4;
                int i10 = 0;
                while (true) {
                    c1514j = C1514J.this;
                    if (i10 >= iM885a) {
                        break;
                    }
                    C0495I c0495i = this.f4716a;
                    c0497k.m892k(c0495i.f1623a, 0, 4);
                    c0495i.m861m(0);
                    int iM855g = c0495i.m855g(16);
                    c0495i.m863o(3);
                    if (iM855g == 0) {
                        c0495i.m863o(13);
                    } else {
                        int iM855g2 = c0495i.m855g(13);
                        if (c1514j.f4703h.get(iM855g2) == null) {
                            c1514j.f4703h.put(iM855g2, new C1508D(c1514j.new b(iM855g2)));
                            c1514j.f4709n++;
                        }
                    }
                    i10++;
                }
                if (c1514j.f4696a != 2) {
                    c1514j.f4703h.remove(0);
                }
            }
        }

        @Override // p134G4.InterfaceC1507C
        /* JADX INFO: renamed from: a */
        public final void mo2600a(C0506U c0506u, InterfaceC8202p interfaceC8202p, InterfaceC1515K.c cVar) {
        }
    }

    /* JADX INFO: renamed from: G4.J$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements InterfaceC1507C {

        /* JADX INFO: renamed from: a */
        public final C0495I f4718a = new C0495I(new byte[5], 5);

        /* JADX INFO: renamed from: b */
        public final SparseArray<InterfaceC1515K> f4719b = new SparseArray<>();

        /* JADX INFO: renamed from: c */
        public final SparseIntArray f4720c = new SparseIntArray();

        /* JADX INFO: renamed from: d */
        public final int f4721d;

        public b(int i10) {
            this.f4721d = i10;
        }

        /* JADX WARN: Code duplicated, block: B:42:0x0130  */
        @Override // p134G4.InterfaceC1507C
        /* JADX INFO: renamed from: b */
        public final void mo2601b(C0497K c0497k) {
            C0506U c0506u;
            SparseBooleanArray sparseBooleanArray;
            SparseArray<InterfaceC1515K> sparseArray;
            C0506U c0506u2;
            int i10;
            int i11;
            char c10;
            if (c0497k.m870A() != 2) {
                return;
            }
            C1514J c1514j = C1514J.this;
            int i12 = c1514j.f4696a;
            int i13 = 0;
            List<C0506U> list = c1514j.f4698c;
            if (i12 == 1 || i12 == 2 || c1514j.f4709n == 1) {
                c0506u = list.get(0);
            } else {
                c0506u = new C0506U(list.get(0).m932d());
                list.add(c0506u);
            }
            if ((c0497k.m870A() & 128) == 0) {
                return;
            }
            c0497k.m884O(1);
            int iM877H = c0497k.m877H();
            int i14 = 3;
            c0497k.m884O(3);
            C0495I c0495i = this.f4718a;
            c0497k.m892k(c0495i.f1623a, 0, 2);
            c0495i.m861m(0);
            c0495i.m863o(3);
            c1514j.f4715t = c0495i.m855g(13);
            c0497k.m892k(c0495i.f1623a, 0, 2);
            c0495i.m861m(0);
            c0495i.m863o(4);
            c0497k.m884O(c0495i.m855g(12));
            C1527i c1527i = c1514j.f4701f;
            int i15 = c1514j.f4696a;
            if (i15 == 2 && c1514j.f4713r == null) {
                InterfaceC1515K interfaceC1515KM2629a = c1527i.m2629a(21, new InterfaceC1515K.b(21, null, 0, null, C0519d0.f1718f));
                c1514j.f4713r = interfaceC1515KM2629a;
                if (interfaceC1515KM2629a != null) {
                    interfaceC1515KM2629a.mo2602a(c0506u, c1514j.f4708m, new InterfaceC1515K.c(iM877H, 21, C16311C.ROLE_FLAG_EASY_TO_READ));
                }
            }
            SparseArray<InterfaceC1515K> sparseArray2 = this.f4719b;
            sparseArray2.clear();
            SparseIntArray sparseIntArray = this.f4720c;
            sparseIntArray.clear();
            int iM885a = c0497k.m885a();
            while (true) {
                sparseBooleanArray = c1514j.f4704i;
                if (iM885a <= 0) {
                    break;
                }
                c0497k.m892k(c0495i.f1623a, i13, 5);
                c0495i.m861m(i13);
                int iM855g = c0495i.m855g(8);
                c0495i.m863o(i14);
                int iM855g2 = c0495i.m855g(13);
                c0495i.m863o(4);
                int iM855g3 = c0495i.m855g(12);
                int i16 = c0497k.f1632b;
                int i17 = i16 + iM855g3;
                String str = null;
                ArrayList arrayList = null;
                int i18 = -1;
                int iM870A = 0;
                C0495I c0495i2 = c0495i;
                while (true) {
                    if (c0497k.f1632b >= i17) {
                        i11 = iM885a;
                        break;
                    }
                    int iM870A2 = c0497k.m870A();
                    i11 = iM885a;
                    int iM870A3 = c0497k.f1632b + c0497k.m870A();
                    if (iM870A3 > i17) {
                        break;
                    }
                    if (iM870A2 == 5) {
                        long jM872C = c0497k.m872C();
                        if (jM872C == 1094921523) {
                            i18 = 129;
                        } else if (jM872C == 1161904947) {
                            i18 = 135;
                        } else if (jM872C == 1094921524) {
                            i18 = 172;
                        } else if (jM872C == 1212503619) {
                            i18 = 36;
                        }
                    } else if (iM870A2 == 106) {
                        c0506u = c0506u;
                        iM877H = iM877H;
                        i18 = 129;
                    } else if (iM870A2 == 122) {
                        i18 = 135;
                    } else if (iM870A2 == 127) {
                        int iM870A4 = c0497k.m870A();
                        if (iM870A4 == 21) {
                            i18 = 172;
                        } else if (iM870A4 == 14) {
                            i18 = C13449BR.explanation;
                        } else if (iM870A4 == 33) {
                            i18 = C13449BR.extendGradientColor;
                        }
                    } else if (iM870A2 == 123) {
                        i18 = 138;
                    } else if (iM870A2 == 10) {
                        String strTrim = c0497k.m906y(3, StandardCharsets.UTF_8).trim();
                        iM870A = c0497k.m870A();
                        str = strTrim;
                    } else if (iM870A2 == 89) {
                        ArrayList arrayList2 = new ArrayList();
                        while (c0497k.f1632b < iM870A3) {
                            String strTrim2 = c0497k.m906y(3, StandardCharsets.UTF_8).trim();
                            c0497k.m870A();
                            C0506U c0506u3 = c0506u;
                            byte[] bArr = new byte[4];
                            c0497k.m892k(bArr, 0, 4);
                            arrayList2.add(new InterfaceC1515K.a(strTrim2, bArr));
                            c0506u = c0506u3;
                            iM870A3 = iM870A3;
                            iM877H = iM877H;
                        }
                        c0506u = c0506u;
                        iM877H = iM877H;
                        iM870A3 = iM870A3;
                        arrayList = arrayList2;
                        i18 = 89;
                    } else {
                        c0506u = c0506u;
                        iM877H = iM877H;
                        iM870A3 = iM870A3;
                        if (iM870A2 == 111) {
                            i18 = 257;
                        }
                    }
                    c0497k.m884O(iM870A3 - c0497k.f1632b);
                    c0506u = c0506u;
                    iM885a = i11;
                    iM877H = iM877H;
                }
                C0506U c0506u4 = c0506u;
                int i19 = iM877H;
                c0497k.m883N(i17);
                InterfaceC1515K.b bVar = new InterfaceC1515K.b(i18, str, iM870A, arrayList, Arrays.copyOfRange(c0497k.f1631a, i16, i17));
                if (iM855g == 6 || iM855g == 5) {
                    iM855g = i18;
                }
                int i20 = i11 - (iM855g3 + 5);
                int i21 = i15 == 2 ? iM855g : iM855g2;
                if (sparseBooleanArray.get(i21)) {
                    c10 = 21;
                } else {
                    c10 = 21;
                    InterfaceC1515K interfaceC1515KM2629a2 = (i15 == 2 && iM855g == 21) ? c1514j.f4713r : c1527i.m2629a(iM855g, bVar);
                    if (i15 != 2 || iM855g2 < sparseIntArray.get(i21, C16311C.ROLE_FLAG_EASY_TO_READ)) {
                        sparseIntArray.put(i21, iM855g2);
                        sparseArray2.put(i21, interfaceC1515KM2629a2);
                    }
                }
                iM885a = i20;
                c0506u = c0506u4;
                c0495i = c0495i2;
                iM877H = i19;
                i13 = 0;
                i14 = 3;
            }
            C0506U c0506u5 = c0506u;
            int i22 = iM877H;
            int size = sparseIntArray.size();
            int i23 = 0;
            while (true) {
                sparseArray = c1514j.f4703h;
                if (i23 >= size) {
                    break;
                }
                int iKeyAt = sparseIntArray.keyAt(i23);
                int iValueAt = sparseIntArray.valueAt(i23);
                sparseBooleanArray.put(iKeyAt, true);
                c1514j.f4705j.put(iValueAt, true);
                InterfaceC1515K interfaceC1515KValueAt = sparseArray2.valueAt(i23);
                if (interfaceC1515KValueAt != null) {
                    if (interfaceC1515KValueAt != c1514j.f4713r) {
                        InterfaceC8202p interfaceC8202p = c1514j.f4708m;
                        i10 = i22;
                        InterfaceC1515K.c cVar = new InterfaceC1515K.c(i10, iKeyAt, C16311C.ROLE_FLAG_EASY_TO_READ);
                        c0506u2 = c0506u5;
                        interfaceC1515KValueAt.mo2602a(c0506u2, interfaceC8202p, cVar);
                    } else {
                        c0506u2 = c0506u5;
                        i10 = i22;
                    }
                    sparseArray.put(iValueAt, interfaceC1515KValueAt);
                } else {
                    c0506u2 = c0506u5;
                    i10 = i22;
                }
                i23++;
                c0506u5 = c0506u2;
                i22 = i10;
            }
            if (i15 == 2) {
                if (c1514j.f4710o) {
                    return;
                }
                c1514j.f4708m.endTracks();
                c1514j.f4709n = 0;
                c1514j.f4710o = true;
                return;
            }
            sparseArray.remove(this.f4721d);
            int i24 = i15 == 1 ? 0 : c1514j.f4709n - 1;
            c1514j.f4709n = i24;
            if (i24 == 0) {
                c1514j.f4708m.endTracks();
                c1514j.f4710o = true;
            }
        }

        @Override // p134G4.InterfaceC1507C
        /* JADX INFO: renamed from: a */
        public final void mo2600a(C0506U c0506u, InterfaceC8202p interfaceC8202p, InterfaceC1515K.c cVar) {
        }
    }
}
