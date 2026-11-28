package L3;

import C3.C1005x;
import C3.d0;
import F3.C;
import I3.A0;
import J3.R0;
import J4.E1;
import R3.C1858h;
import R3.InterfaceC1870u;
import R3.J;
import R3.K;
import R3.T;
import R3.z;
import Re.M;
import Uf.E;
import Uf.S;
import Uf.l0;
import android.net.Uri;
import android.util.SparseArray;
import com.apple.android.music.library3.W;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p509z3.A;
import p509z3.B;
import p509z3.C7053p;
import p509z3.N;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements InterfaceC1870u, M3.j {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final /* synthetic */ int f11450c0 = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final boolean f11451H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final int f11452L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final R0 f11453M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final a f11454Q = new a();

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public InterfaceC1870u.a f11455T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f11456U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public T f11457V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public m[] f11458W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public m[] f11459X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public int f11460Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public C1858h f11461Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f11462a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final long f11463a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final M3.b f11464b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f11465b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f11466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C f11467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.k f11468e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.j.a f11469f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final V3.h f11470g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final z.a f11471h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final V3.b f11472j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final IdentityHashMap<J, Integer> f11473k;
    public final p l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final W f11474x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f11475y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements K.a {
        public a() {
        }

        public final void a() {
            i iVar = i.this;
            int i10 = iVar.f11456U - 1;
            iVar.f11456U = i10;
            if (i10 > 0) {
                return;
            }
            m[] mVarArr = iVar.f11458W;
            int length = mVarArr.length;
            int i11 = 0;
            for (m mVar : mVarArr) {
                mVar.l();
                i11 += mVar.f11517l0.f16696a;
            }
            N[] nArr = new N[i11];
            int i12 = 0;
            for (m mVar2 : iVar.f11458W) {
                mVar2.l();
                int i13 = mVar2.f11517l0.f16696a;
                int i14 = 0;
                while (i14 < i13) {
                    mVar2.l();
                    nArr[i12] = mVar2.f11517l0.a(i14);
                    i14++;
                    i12++;
                }
            }
            iVar.f11457V = new T(nArr);
            iVar.f11455T.b(iVar);
        }

        @Override // R3.K.a
        public final void c(K k10) {
            i iVar = i.this;
            iVar.f11455T.c(iVar);
        }
    }

    public i(d dVar, M3.b bVar, c cVar, C c10, androidx.media3.exoplayer.drm.k kVar, androidx.media3.exoplayer.drm.j.a aVar, V3.h hVar, z.a aVar2, V3.b bVar2, W w, boolean z10, boolean z11, int i10, R0 r10) {
        this.f11462a = dVar;
        this.f11464b = bVar;
        this.f11466c = cVar;
        this.f11467d = c10;
        this.f11468e = kVar;
        this.f11469f = aVar;
        this.f11470g = hVar;
        this.f11471h = aVar2;
        this.f11472j = bVar2;
        this.f11474x = w;
        this.f11475y = z10;
        this.f11451H = z11;
        this.f11452L = i10;
        this.f11453M = r10;
        w.getClass();
        E.b bVar3 = E.f22670b;
        l0 l0Var = l0.f22820e;
        this.f11461Z = new C1858h(l0Var, l0Var);
        this.f11473k = new IdentityHashMap<>();
        p pVar = new p();
        pVar.f11556a = new SparseArray();
        this.l = pVar;
        this.f11458W = new m[0];
        this.f11459X = new m[0];
        this.f11463a0 = Long.MIN_VALUE;
    }

    public static r e(r rVar, r rVar2, boolean z10) {
        p509z3.z zVar;
        int i10;
        String str;
        String str2;
        E e10;
        int i11;
        int i12;
        String str3;
        E.b bVar = E.f22670b;
        l0 l0Var = l0.f22820e;
        if (rVar2 != null) {
            str2 = rVar2.f86912k;
            zVar = rVar2.l;
            i11 = rVar2.f86885G;
            i10 = rVar2.f86906e;
            i12 = rVar2.f86907f;
            str = rVar2.f86905d;
            str3 = rVar2.f86903b;
            e10 = rVar2.f86904c;
        } else {
            String strU = d0.u(rVar.f86912k, 1);
            zVar = rVar.l;
            if (z10) {
                i11 = rVar.f86885G;
                i10 = rVar.f86906e;
                i12 = rVar.f86907f;
                str = rVar.f86905d;
                str3 = rVar.f86903b;
                str2 = strU;
                e10 = rVar.f86904c;
            } else {
                i10 = 0;
                str = null;
                str2 = strU;
                e10 = l0Var;
                i11 = -1;
                i12 = 0;
                str3 = null;
            }
        }
        String strD = A.d(str2);
        int i13 = z10 ? rVar.f86909h : -1;
        int i14 = z10 ? rVar.f86910i : -1;
        r.a aVar = new r.a();
        aVar.f86947a = rVar.f86902a;
        aVar.f86948b = str3;
        aVar.f86949c = E.y(e10);
        aVar.f86958m = A.n(rVar.f86914n);
        aVar.f86959n = A.n(strD);
        aVar.f86956j = str2;
        aVar.f86957k = zVar;
        aVar.f86954h = i13;
        aVar.f86955i = i14;
        aVar.f86931F = i11;
        aVar.f86951e = i10;
        aVar.f86952f = i12;
        aVar.f86950d = str;
        return new r(aVar);
    }

    @Override // R3.K
    public final boolean a(androidx.media3.exoplayer.f fVar) {
        if (this.f11457V != null) {
            return this.f11461Z.a(fVar);
        }
        for (m mVar : this.f11458W) {
            if (!mVar.f11509g0) {
                androidx.media3.exoplayer.f.a aVar = new androidx.media3.exoplayer.f.a();
                aVar.f31988a = mVar.f11524s0;
                mVar.a(new androidx.media3.exoplayer.f(aVar));
            }
        }
        return false;
    }

    @Override // M3.j
    public final boolean b(Uri uri, V3.i.c cVar, boolean z10) {
        boolean zD;
        int iIndexOf;
        boolean z11 = false;
        for (m mVar : this.f11458W) {
            f fVar = mVar.f11502d;
            M3.m[] mVarArr = fVar.f11399e;
            int length = mVarArr.length;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    M3.m mVar2 = mVarArr[i10];
                    M3.b bVar = fVar.f11401g;
                    if (mVar2.equals(bVar.h(uri))) {
                        V3.i.b bVarB = !z10 ? mVar.f11515k.b(fVar.a(uri), cVar) : null;
                        fVar.f11408o = uri;
                        if (bVarB != null) {
                            zD = true;
                            int i11 = bVarB.f23413a;
                            long j10 = bVarB.f23414b;
                            if (i11 == 1) {
                                zD = bVar.d(uri, j10);
                                break;
                            }
                            if (i11 != 2) {
                                throw new IllegalStateException(F9.c.a(i11, "Invalid fallback selection type: "));
                            }
                            int i12 = 0;
                            while (true) {
                                M3.m[] mVarArr2 = fVar.f11399e;
                                if (i12 >= mVarArr2.length) {
                                    i12 = -1;
                                    break;
                                }
                                if (mVarArr2[i12].equals(bVar.h(uri))) {
                                    break;
                                }
                                i12++;
                            }
                            if (i12 == -1 || (iIndexOf = fVar.f11411r.indexOf(i12)) == -1 || !fVar.f11411r.c(iIndexOf, j10) || !bVar.d(uri, j10)) {
                                break;
                            }
                            break;
                        }
                    } else {
                        i10++;
                    }
                }
                zD = false;
                break;
            }
            z11 |= zD;
        }
        this.f11455T.c(this);
        return z11;
    }

    public final m c(String str, int i10, M3.m[] mVarArr, r[] rVarArr, r rVar, List<r> list, Map<String, C7053p> map, long j10) throws Throwable {
        int length = mVarArr.length;
        int length2 = rVarArr.length;
        if (list != null) {
            list.size();
        }
        m mVar = new m(str, i10, this.f11454Q, new f(this.f11462a, this.f11464b, mVarArr, rVarArr, this.f11466c, this.f11467d, this.l, list, this.f11453M), map, this.f11472j, j10, rVar, list, this.f11468e, this.f11469f, this.f11470g, this.f11471h, this.f11452L, null);
        long j11 = this.f11463a0;
        mVar.f11530x0 = j11;
        if (mVar.f11507f0) {
            for (m.b bVar : mVar.f11494Y) {
                bVar.B(j11);
            }
        }
        return mVar;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x007a  */
    /* JADX WARN: Code duplicated, block: B:37:0x00df A[PHI: r23
      0x00df: PHI (r23v11 z3.r[]) = (r23v9 z3.r[]), (r23v12 z3.r[]) binds: [B:35:0x00dc, B:30:0x00d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // R3.InterfaceC1870u
    public final void d(InterfaceC1870u.a aVar, long j10) throws Throwable {
        ArrayList arrayList;
        Map<String, C7053p> map;
        boolean z10;
        E e10;
        E e11;
        String str;
        d dVar;
        HashSet hashSet;
        int i10;
        ArrayList arrayList2;
        int i11;
        HashSet hashSet2;
        Map<String, C7053p> map2;
        int i12;
        boolean z11;
        int i13;
        boolean z12;
        r[] rVarArr;
        int i14;
        int i15;
        this.f11455T = aVar;
        M3.b bVar = this.f11464b;
        bVar.f11989e.add(this);
        M3.f fVar = bVar.f11994k;
        fVar.getClass();
        Map<String, C7053p> map3 = Collections.EMPTY_MAP;
        fVar.f12101e.size();
        int i16 = 0;
        E eI = bVar.i(0);
        eI.getClass();
        E eI2 = bVar.i(2);
        eI2.getClass();
        eI2.size();
        E eI3 = bVar.i(3);
        eI3.getClass();
        eI3.size();
        boolean zIsEmpty = eI.isEmpty();
        this.f11456U = 0;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        d dVar2 = this.f11462a;
        boolean z13 = this.f11475y;
        if (zIsEmpty) {
            arrayList = arrayList4;
            map = map3;
            z10 = z13;
            e10 = eI2;
            e11 = eI3;
            str = "ID3";
            dVar = dVar2;
        } else {
            int size = eI.size();
            int[] iArr = new int[size];
            int i17 = 0;
            int i18 = 0;
            while (i16 < eI.size()) {
                r rVar = ((M3.m) eI.get(i16)).f12218a.f12222a;
                if (rVar.w <= 0) {
                    String str2 = rVar.f86912k;
                    if (d0.u(str2, 2) != null) {
                        i15 = 1;
                        iArr[i16] = 2;
                        i17++;
                    } else {
                        i15 = 1;
                        if (d0.u(str2, 1) != null) {
                            iArr[i16] = 1;
                            i18++;
                        } else {
                            iArr[i16] = -1;
                        }
                    }
                    i18 = i18;
                } else {
                    i15 = 1;
                    iArr[i16] = 2;
                    i17++;
                    i18 = i18;
                }
                i16 += i15;
            }
            int i19 = i18;
            if (i17 > 0) {
                z11 = false;
                i13 = i17;
                z12 = true;
            } else if (i19 < size) {
                i13 = size - i19;
                z11 = true;
                z12 = false;
            } else {
                z11 = false;
                i13 = size;
                z12 = false;
            }
            M3.m[] mVarArr = new M3.m[i13];
            r[] rVarArr2 = new r[i13];
            boolean z14 = z11;
            int[] iArr2 = new int[i13];
            int i20 = 0;
            int i21 = 0;
            boolean z15 = z12;
            while (i20 < eI.size()) {
                if (z15) {
                    rVarArr = rVarArr2;
                    if (iArr[i20] != 2) {
                        i14 = 1;
                    }
                    i20 += i14;
                    rVarArr2 = rVarArr;
                } else {
                    rVarArr = rVarArr2;
                }
                if (z14 && iArr[i20] == 1) {
                    i14 = 1;
                } else {
                    M3.m mVar = (M3.m) eI.get(i20);
                    Objects.toString(mVar.f12218a.f12222a);
                    mVarArr[i21] = mVar;
                    rVarArr[i21] = mVar.f12218a.f12222a;
                    i14 = 1;
                    iArr2[i21] = i20;
                    i21++;
                }
                i20 += i14;
                rVarArr2 = rVarArr;
            }
            r[] rVarArr3 = rVarArr2;
            String str3 = rVarArr3[0].f86912k;
            int iT = d0.t(2, str3);
            int iT2 = d0.t(1, str3);
            boolean z16 = (iT2 == 1 || (iT2 == 0 && eI2.isEmpty())) && iT <= 1 && iT2 + iT > 0;
            int i22 = (z15 || iT2 <= 0) ? 0 : 1;
            r rVar2 = fVar.f12106j;
            List<r> list = fVar.f12107k;
            z10 = z13;
            e10 = eI2;
            dVar = dVar2;
            r[] rVarArr4 = rVarArr3;
            arrayList = arrayList4;
            e11 = eI3;
            str = "ID3";
            m mVarC = c("main", i22, mVarArr, rVarArr4, rVar2, list, map3, j10);
            arrayList3.add(mVarC);
            arrayList.add(iArr2);
            if (z10 && z16) {
                ArrayList arrayList5 = new ArrayList();
                if (iT > 0) {
                    r[] rVarArr5 = new r[i13];
                    int i23 = 0;
                    while (i23 < i13) {
                        r rVar3 = rVarArr4[i23];
                        r[] rVarArr6 = rVarArr4;
                        String strU = d0.u(rVar3.f86912k, 2);
                        String strD = A.d(strU);
                        r.a aVar2 = new r.a();
                        aVar2.f86947a = rVar3.f86902a;
                        aVar2.f86948b = rVar3.f86903b;
                        aVar2.f86949c = E.y(rVar3.f86904c);
                        aVar2.f86958m = A.n(rVar3.f86914n);
                        aVar2.f86959n = A.n(strD);
                        aVar2.f86956j = strU;
                        aVar2.f86957k = rVar3.l;
                        aVar2.f86954h = rVar3.f86909h;
                        aVar2.f86955i = rVar3.f86910i;
                        aVar2.f86966u = rVar3.f86922v;
                        aVar2.f86967v = rVar3.w;
                        aVar2.f86969y = rVar3.f86925z;
                        aVar2.f86951e = rVar3.f86906e;
                        aVar2.f86952f = rVar3.f86907f;
                        aVar2.f86929D = rVar3.f86883E;
                        aVar2.f86942Q = rVar3.f86896R;
                        aVar2.f86943R = rVar3.f86897S;
                        aVar2.f86944S = rVar3.f86898T;
                        aVar2.f86941P = rVar3.f86895Q;
                        aVar2.f86945T = rVar3.f86899U;
                        aVar2.f86946U = rVar3.f86900V;
                        rVarArr5[i23] = new r(aVar2);
                        i23++;
                        rVarArr4 = rVarArr6;
                        map3 = map3;
                    }
                    r[] rVarArr7 = rVarArr4;
                    map = map3;
                    arrayList5.add(new N("main", rVarArr5));
                    if (iT2 > 0 && (rVar2 != null || e10.isEmpty())) {
                        r.a aVarA = e(rVarArr7[0], rVar2, false).a();
                        aVarA.l = "main";
                        arrayList5.add(new N("main:audio", new r(aVarA)));
                    }
                    if (list != null) {
                        for (int i24 = 0; i24 < list.size(); i24++) {
                            String strA = F9.c.a(i24, "main:cc:");
                            r.a aVarA2 = dVar.b(list.get(i24)).a();
                            aVarA2.l = "main";
                            arrayList5.add(new N(strA, new r(aVarA2)));
                        }
                    }
                } else {
                    map = map3;
                    r[] rVarArr8 = new r[i13];
                    for (int i25 = 0; i25 < i13; i25++) {
                        rVarArr8[i25] = e(rVarArr4[i25], rVar2, true);
                    }
                    arrayList5.add(new N("main", rVarArr8));
                }
                r.a aVar3 = new r.a();
                aVar3.f86947a = str;
                aVar3.f86959n = A.n(MimeTypes.APPLICATION_ID3);
                aVar3.l = "main";
                N n10 = new N("main:id3", new r(aVar3));
                arrayList5.add(n10);
                mVarC.w((N[]) arrayList5.toArray(new N[0]), arrayList5.indexOf(n10));
            } else {
                map = map3;
            }
        }
        e10.size();
        ArrayList arrayList6 = new ArrayList(e10.size());
        ArrayList arrayList7 = new ArrayList(e10.size());
        ArrayList arrayList8 = new ArrayList(e10.size());
        HashSet hashSet3 = new HashSet();
        int i26 = 0;
        while (i26 < e10.size()) {
            E e12 = e10;
            String str4 = ((M3.m) e12.get(i26)).f12218a.f12224c;
            str4.getClass();
            if (hashSet3.add(str4)) {
                arrayList6.clear();
                arrayList7.clear();
                arrayList8.clear();
                int i27 = 0;
                boolean z17 = true;
                while (i27 < e12.size()) {
                    if (str4.equals(((M3.m) e12.get(i27)).f12218a.f12224c)) {
                        M3.m mVar2 = (M3.m) e12.get(i27);
                        M3.m.a aVar4 = mVar2.f12218a;
                        arrayList8.add(Integer.valueOf(i27));
                        arrayList6.add(mVar2);
                        r rVar4 = aVar4.f12222a;
                        arrayList7.add(rVar4);
                        i12 = 1;
                        z17 &= d0.t(1, rVar4.f86912k) >= 1;
                    } else {
                        i12 = 1;
                    }
                    i27 += i12;
                }
                String strConcat = "audio:".concat(str4);
                int i28 = d0.f1720a;
                e10 = e12;
                arrayList2 = arrayList8;
                i11 = i26;
                hashSet2 = hashSet3;
                map2 = map;
                m mVarC2 = c(strConcat, 1, (M3.m[]) arrayList6.toArray(new M3.m[0]), (r[]) arrayList7.toArray(new r[0]), null, Collections.EMPTY_LIST, map2, j10);
                arrayList.add(Yf.b.n1(arrayList2));
                arrayList3.add(mVarC2);
                if (z10 && z17) {
                    String strD2 = A.c.d(strConcat, ":id3");
                    r.a aVar5 = new r.a();
                    aVar5.f86947a = str;
                    aVar5.f86959n = A.n(MimeTypes.APPLICATION_ID3);
                    aVar5.l = strConcat;
                    mVarC2.w(new N[]{new N(strConcat, (r[]) arrayList7.toArray(new r[0])), new N(strD2, new r(aVar5))}, 1);
                }
            } else {
                arrayList2 = arrayList8;
                hashSet2 = hashSet3;
                i11 = i26;
                e10 = e12;
                map2 = map;
            }
            i26 = i11 + 1;
            map = map2;
            arrayList8 = arrayList2;
            hashSet3 = hashSet2;
        }
        Map<String, C7053p> map4 = map;
        this.f11460Y = arrayList3.size();
        e11.size();
        ArrayList arrayList9 = new ArrayList(e11.size());
        ArrayList arrayList10 = new ArrayList(e11.size());
        ArrayList arrayList11 = new ArrayList(e11.size());
        HashSet hashSet4 = new HashSet();
        int i29 = 0;
        while (i29 < e11.size()) {
            e11 = e11;
            String str5 = ((M3.m) e11.get(i29)).f12218a.f12224c;
            str5.getClass();
            if (hashSet4.add(str5)) {
                arrayList9.clear();
                arrayList10.clear();
                arrayList11.clear();
                for (int i30 = 0; i30 < e11.size(); i30++) {
                    if (str5.equals(((M3.m) e11.get(i30)).f12218a.f12224c)) {
                        M3.m mVar3 = (M3.m) e11.get(i30);
                        arrayList11.add(Integer.valueOf(i30));
                        arrayList9.add(mVar3);
                        arrayList10.add(mVar3.f12218a.f12222a);
                    }
                }
                String strConcat2 = "subtitle:".concat(str5);
                r[] rVarArr9 = (r[]) arrayList10.toArray(new r[0]);
                int i31 = d0.f1720a;
                M3.m[] mVarArr2 = (M3.m[]) arrayList9.toArray(new M3.m[0]);
                E.b bVar2 = E.f22670b;
                hashSet = hashSet4;
                i10 = i29;
                m mVarC3 = c(strConcat2, 3, mVarArr2, rVarArr9, null, l0.f22820e, map4, j10);
                arrayList.add(Yf.b.n1(arrayList11));
                arrayList3.add(mVarC3);
                int length = rVarArr9.length;
                r[] rVarArr10 = new r[length];
                for (int i32 = 0; i32 < length; i32++) {
                    rVarArr10[i32] = dVar.b(rVarArr9[i32]);
                }
                mVarC3.w(new N[]{new N(strConcat2, rVarArr10)}, new int[0]);
            } else {
                hashSet = hashSet4;
                i10 = i29;
            }
            i29 = i10 + 1;
            hashSet4 = hashSet;
        }
        this.f11458W = (m[]) arrayList3.toArray(new m[0]);
        this.f11456U = this.f11458W.length;
        for (int i33 = 0; i33 < this.f11460Y; i33++) {
            this.f11458W[i33].f11502d.l = true;
        }
        for (m mVar4 : this.f11458W) {
            if (!mVar4.f11509g0) {
                androidx.media3.exoplayer.f.a aVar6 = new androidx.media3.exoplayer.f.a();
                aVar6.f31988a = mVar4.f11524s0;
                mVar4.a(new androidx.media3.exoplayer.f(aVar6));
            }
        }
        this.f11459X = this.f11458W;
    }

    @Override // R3.InterfaceC1870u
    public final void discardBuffer(long j10, boolean z10) throws Throwable {
        for (m mVar : this.f11459X) {
            if (mVar.f11507f0 && !mVar.t()) {
                int length = mVar.f11494Y.length;
                for (int i10 = 0; i10 < length; i10++) {
                    mVar.f11494Y[i10].i(j10, z10, mVar.f11522q0[i10]);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:120:0x02db  */
    /* JADX WARN: Code duplicated, block: B:122:0x02df  */
    /* JADX WARN: Code duplicated, block: B:124:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:196:0x02e1 A[SYNTHETIC] */
    @Override // R3.InterfaceC1870u
    public final long g(U3.q[] qVarArr, boolean[] zArr, J[] jArr, boolean[] zArr2, long j10) throws Throwable {
        IdentityHashMap<J, Integer> identityHashMap;
        J[] jArr2;
        M3.b bVar;
        int[] iArr;
        M3.m[] mVarArr;
        f fVar;
        int i10;
        int i11;
        J[] jArr3;
        int i12;
        m[] mVarArr2;
        m mVar;
        boolean z10;
        boolean z11;
        int i13;
        int i14;
        J[] jArr4;
        int i15;
        int i16;
        int[] iArr2 = new int[qVarArr.length];
        int[] iArr3 = new int[qVarArr.length];
        int i17 = 0;
        while (true) {
            int length = qVarArr.length;
            identityHashMap = this.f11473k;
            if (i17 >= length) {
                break;
            }
            J j11 = jArr[i17];
            iArr2[i17] = j11 == null ? -1 : identityHashMap.get(j11).intValue();
            iArr3[i17] = -1;
            U3.q qVar = qVarArr[i17];
            if (qVar != null) {
                N trackGroup = qVar.getTrackGroup();
                int i18 = 0;
                while (true) {
                    m[] mVarArr3 = this.f11458W;
                    if (i18 >= mVarArr3.length) {
                        break;
                    }
                    m mVar2 = mVarArr3[i18];
                    mVar2.l();
                    if (mVar2.f11517l0.b(trackGroup) != -1) {
                        iArr3[i17] = i18;
                        break;
                    }
                    i18++;
                }
            }
            i17++;
        }
        identityHashMap.clear();
        int length2 = qVarArr.length;
        J[] jArr5 = new J[length2];
        int length3 = qVarArr.length;
        J[] jArr6 = new J[length3];
        int length4 = qVarArr.length;
        U3.q[] qVarArr2 = new U3.q[length4];
        m[] mVarArr4 = new m[this.f11458W.length];
        int i19 = length3;
        int i20 = 0;
        boolean z12 = false;
        int i21 = 0;
        while (i20 < this.f11458W.length) {
            int i22 = length2;
            int i23 = 0;
            while (true) {
                jArr2 = jArr5;
                if (i23 >= qVarArr.length) {
                    break;
                }
                jArr6[i23] = iArr2[i23] == i20 ? jArr[i23] : null;
                qVarArr2[i23] = iArr3[i23] == i20 ? qVarArr[i23] : null;
                i23++;
                jArr5 = jArr2;
            }
            m mVar3 = this.f11458W[i20];
            mVar3.l();
            int i24 = mVar3.f11511h0;
            int i25 = i20;
            C1005x.b(" selectTracks() " + mVar3.f11496a + ", positionUs: " + j10 + ", forceReset: " + z12 + ", oldEnabledTrackGroupCount: " + i24 + ", enabledTrackGroupCount: " + mVar3.f11511h0);
            int i26 = 0;
            while (i26 < length4) {
                j jVar = (j) jArr6[i26];
                if (jVar == null || (qVarArr2[i26] != null && zArr[i26])) {
                    i16 = i26;
                    z12 = z12;
                } else {
                    i16 = i26;
                    mVar3.f11511h0--;
                    if (jVar.f11479c != -1) {
                        m mVar4 = jVar.f11478b;
                        StringBuilder sb2 = new StringBuilder("unbindSampleQueue() trackGroupIndex: ");
                        int i27 = jVar.f11477a;
                        sb2.append(i27);
                        C1005x.b(sb2.toString());
                        mVar4.l();
                        mVar4.f11519n0.getClass();
                        int i28 = mVar4.f11519n0[i27];
                        if (i28 >= 0) {
                            F3.m.y(mVar4.f11522q0[i28]);
                            mVar4.f11522q0[i28] = false;
                        }
                        jVar.f11479c = -1;
                    }
                    jArr6[i16] = null;
                }
                i26 = i16 + 1;
                i24 = i24;
                z12 = z12;
            }
            boolean z13 = z12;
            boolean z14 = true;
            boolean z15 = z13 || (!mVar3.f11527v0 ? j10 == mVar3.f11524s0 : i24 != 0);
            f fVar2 = mVar3.f11502d;
            U3.q qVar2 = fVar2.f11411r;
            U3.q[] qVarArr3 = qVarArr2;
            int[] iArr4 = iArr2;
            int i29 = 0;
            U3.q qVar3 = qVar2;
            while (true) {
                bVar = fVar2.f11401g;
                iArr = iArr3;
                mVarArr = fVar2.f11399e;
                if (i29 >= length4) {
                    break;
                }
                int i30 = i29;
                U3.q qVar4 = qVarArr3[i30];
                if (qVar4 == null) {
                    i15 = length4;
                } else {
                    i15 = length4;
                    int iB = mVar3.f11517l0.b(qVar4.getTrackGroup());
                    if (iB == mVar3.f11520o0) {
                        C1005x.b("selectTracks() index: " + qVar4.getSelectedIndexInTrackGroup() + " seekRequired: " + z15);
                        bVar.b(mVarArr[fVar2.f11411r.getSelectedIndexInTrackGroup()].c());
                        fVar2.f11411r = qVar4;
                        qVar3 = qVar4;
                    }
                    if (jArr6[i30] == null) {
                        mVar3.f11511h0++;
                        j jVar2 = new j(mVar3, iB);
                        jArr6[i30] = jVar2;
                        zArr2[i30] = z14;
                        if (mVar3.f11519n0 != null) {
                            jVar2.b();
                            int i31 = mVar3.f11519n0[iB];
                            if (!z15 && i31 >= 0) {
                                m.b bVar2 = mVar3.f11494Y[i31];
                                z15 = (bVar2.p() == 0 || bVar2.A(j10, z14)) ? false : true;
                            }
                        }
                    }
                }
                i29 = i30 + 1;
                iArr3 = iArr;
                length4 = i15;
                z14 = true;
            }
            int i32 = length4;
            int i33 = mVar3.f11511h0;
            ArrayList<g> arrayList = mVar3.f11486L;
            if (i33 == 0) {
                bVar.b(mVarArr[fVar2.f11411r.getSelectedIndexInTrackGroup()].c());
                fVar2.f11407n = null;
                mVar3.f11514j0 = null;
                mVar3.f11526u0 = true;
                arrayList.clear();
                V3.j jVar3 = mVar3.l;
                if (jVar3.b()) {
                    if (mVar3.f11507f0) {
                        for (m.b bVar3 : mVar3.f11494Y) {
                            bVar3.j();
                        }
                    }
                    jVar3.a();
                } else {
                    mVar3.x();
                }
                m[] mVarArr5 = mVarArr4;
                mVar = mVar3;
                i13 = i19;
                mVarArr2 = mVarArr5;
                fVar = fVar2;
                i11 = i22;
                jArr3 = jArr2;
                i12 = i25;
            } else {
                boolean z16 = true;
                if (arrayList.isEmpty() || Objects.equals(qVar3, qVar2)) {
                    fVar = fVar2;
                    i10 = i19;
                    i11 = i22;
                    jArr3 = jArr2;
                    i12 = i25;
                    mVarArr2 = mVarArr4;
                    mVar = mVar3;
                } else {
                    if (mVar3.f11527v0) {
                        fVar = fVar2;
                        i10 = i19;
                        i11 = i22;
                        jArr3 = jArr2;
                        i12 = i25;
                        mVarArr2 = mVarArr4;
                        mVar = mVar3;
                    } else {
                        long j12 = j10 < 0 ? -j10 : 0L;
                        g gVarR = mVar3.r();
                        U3.q qVar5 = qVar3;
                        i10 = i19;
                        i11 = i22;
                        jArr3 = jArr2;
                        i12 = i25;
                        mVarArr2 = mVarArr4;
                        mVar = mVar3;
                        fVar = fVar2;
                        qVar5.b(j10, j12, com.google.android.exoplayer2.C.TIME_UNSET, mVar3.f11487M, fVar2.b(gVarR, j10));
                        if (qVar5.getSelectedIndexInTrackGroup() != fVar.f11402h.b(gVarR.f19107d)) {
                            z16 = true;
                        } else {
                            z16 = true;
                        }
                    }
                    mVar.f11526u0 = z16;
                    z10 = z16;
                    z11 = z10;
                    if (z10) {
                        mVar.y(j10, z11);
                        i14 = 0;
                        i13 = i10;
                        while (i14 < i13) {
                            if (jArr6[i14] != null) {
                                zArr2[i14] = z16;
                            }
                            i14++;
                            z16 = true;
                        }
                    } else {
                        i13 = i10;
                    }
                    z15 = z10;
                }
                z10 = z15;
                z11 = z13;
                if (z10) {
                    mVar.y(j10, z11);
                    i14 = 0;
                    i13 = i10;
                    while (i14 < i13) {
                        if (jArr6[i14] != null) {
                            zArr2[i14] = z16;
                        }
                        i14++;
                        z16 = true;
                    }
                } else {
                    i13 = i10;
                }
                z15 = z10;
            }
            ArrayList<j> arrayList2 = mVar.f11491V;
            arrayList2.clear();
            for (int i34 = 0; i34 < i13; i34++) {
                J j13 = jArr6[i34];
                if (j13 != null) {
                    arrayList2.add((j) j13);
                }
            }
            mVar.f11527v0 = true;
            int i35 = 0;
            boolean z17 = false;
            while (i35 < qVarArr.length) {
                J j14 = jArr6[i35];
                int i36 = i12;
                if (iArr[i35] == i36) {
                    j14.getClass();
                    jArr4 = jArr3;
                    jArr4[i35] = j14;
                    identityHashMap.put(j14, Integer.valueOf(i36));
                    z17 = true;
                } else {
                    jArr4 = jArr3;
                    if (iArr4[i35] == i36) {
                        F3.m.y(j14 == null);
                    }
                }
                i35++;
                jArr3 = jArr4;
                i12 = i36;
            }
            J[] jArr7 = jArr3;
            int i37 = i12;
            int i38 = i21;
            if (z17) {
                mVarArr2[i38] = mVar;
                i21 = i38 + 1;
                if (i38 == 0) {
                    fVar.l = true;
                    if (!z15) {
                        m[] mVarArr6 = this.f11459X;
                        if (mVarArr6.length == 0 || mVar != mVarArr6[0]) {
                        }
                    }
                    ((SparseArray) this.l.f11556a).clear();
                    z12 = true;
                } else {
                    fVar.l = i37 < this.f11460Y;
                }
                z12 = z13;
            } else {
                z12 = z13;
            }
            i20 = i37 + 1;
            jArr5 = jArr7;
            mVarArr4 = mVarArr2;
            qVarArr2 = qVarArr3;
            iArr2 = iArr4;
            iArr3 = iArr;
            length4 = i32;
            i19 = i13;
            length2 = i11;
        }
        System.arraycopy(jArr5, 0, jArr, 0, length2);
        m[] mVarArr7 = (m[]) d0.P(mVarArr4, i21);
        this.f11459X = mVarArr7;
        l0 l0VarA = E.A(mVarArr7);
        AbstractList abstractListA = S.a(new I.W(3), l0VarA);
        this.f11474x.getClass();
        this.f11461Z = new C1858h(l0VarA, abstractListA);
        return j10;
    }

    @Override // R3.K
    public final long getBufferedPositionUs() {
        return this.f11461Z.getBufferedPositionUs();
    }

    @Override // R3.K
    public final long getNextLoadPositionUs() {
        return this.f11461Z.getNextLoadPositionUs();
    }

    @Override // R3.InterfaceC1870u
    public final T getTrackGroups() {
        T t9 = this.f11457V;
        t9.getClass();
        return t9;
    }

    @Override // R3.InterfaceC1870u
    public final void h() {
        if (!this.f11451H || this.f11465b0) {
            return;
        }
        this.f11465b0 = true;
        for (m mVar : this.f11458W) {
            if (mVar.f11498b == 1) {
                f fVar = mVar.f11502d;
                Uri uriC = fVar.f11399e[fVar.f11411r.getSelectedIndexInTrackGroup()].c();
                M3.b bVar = fVar.f11401g;
                if (!bVar.n(uriC)) {
                    bVar.q(uriC);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // R3.InterfaceC1870u
    public final long i(long j10, A0 a10) {
        for (m mVar : this.f11459X) {
            if (mVar.f11503d0 == 2) {
                f fVar = mVar.f11502d;
                int selectedIndex = fVar.f11411r.getSelectedIndex();
                M3.m[] mVarArr = fVar.f11399e;
                int length = mVarArr.length;
                M3.b bVar = fVar.f11401g;
                M3.d dVarG = (selectedIndex >= length || selectedIndex == -1) ? null : bVar.g(mVarArr[fVar.f11411r.getSelectedIndexInTrackGroup()].c(), true);
                if (dVarG == null) {
                    break;
                }
                E e10 = dVarG.f12028r;
                if (e10.isEmpty()) {
                    break;
                }
                long j11 = dVarG.f12019h - bVar.f11984U;
                long j12 = j10 - j11;
                int iD = d0.d(e10, Long.valueOf(j12), true);
                long j13 = ((M3.d.e) e10.get(iD)).f12088e;
                return a10.a(j12, j13, (!dVarG.f12130c || iD == e10.size() - 1) ? j13 : ((M3.d.e) e10.get(iD + 1)).f12088e) + j11;
            }
        }
        return j10;
    }

    @Override // R3.K
    public final boolean isLoading() {
        return this.f11461Z.isLoading();
    }

    @Override // R3.InterfaceC1870u
    public final void maybeThrowPrepareError() throws IOException {
        for (m mVar : this.f11458W) {
            mVar.v();
            if (mVar.f11528w0 && !mVar.f11509g0) {
                throw B.a(null, "Loading finished before preparation is complete.");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // M3.j
    public final void onPlaylistChanged() {
        long j10;
        for (m mVar : this.f11458W) {
            ArrayList<g> arrayList = mVar.f11486L;
            if (!arrayList.isEmpty()) {
                g gVar = (g) M.d(arrayList);
                f fVar = mVar.f11502d;
                int iC = fVar.c(gVar);
                if (iC == 1) {
                    if (!gVar.c()) {
                        int i10 = gVar.f11439o;
                        F3.m.y(i10 != -1);
                        M3.d dVarG = fVar.f11401g.g(gVar.f11437m, false);
                        dVarG.getClass();
                        int i11 = (int) (gVar.f19115j - dVarG.f12022k);
                        if (i11 < 0) {
                            j10 = 0;
                        } else {
                            E e10 = dVarG.f12028r;
                            j10 = ((M3.d.c) (i11 < e10.size() ? ((M3.d.e) e10.get(i11)).f12083y : dVarG.f12029s).get(i10)).f12086c;
                        }
                        gVar.f11434K = j10;
                    }
                } else if (iC == 0) {
                    mVar.f11490U.post(new E1(mVar, 2, gVar));
                } else if (iC == 2 && !mVar.f11528w0) {
                    V3.j jVar = mVar.l;
                    if (jVar.b()) {
                        jVar.a();
                    }
                }
            }
        }
        this.f11455T.c(this);
    }

    @Override // R3.InterfaceC1870u
    public final long readDiscontinuity() {
        return com.google.android.exoplayer2.C.TIME_UNSET;
    }

    @Override // R3.K
    public final void reevaluateBuffer(long j10) {
        this.f11461Z.reevaluateBuffer(j10);
    }

    @Override // R3.InterfaceC1870u
    public final long seekToUs(long j10) throws Throwable {
        m[] mVarArr = this.f11459X;
        if (mVarArr.length > 0) {
            boolean zY = mVarArr[0].y(j10, false);
            int i10 = 1;
            while (true) {
                m[] mVarArr2 = this.f11459X;
                if (i10 >= mVarArr2.length) {
                    break;
                }
                mVarArr2[i10].y(j10, zY);
                i10++;
            }
            if (zY) {
                ((SparseArray) this.l.f11556a).clear();
            }
        }
        return j10;
    }
}
