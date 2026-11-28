package p237L3;

import android.net.Uri;
import android.util.SparseArray;
import androidx.media3.exoplayer.C9229f;
import androidx.media3.exoplayer.drm.InterfaceC9211j;
import androidx.media3.exoplayer.drm.InterfaceC9212k;
import com.apple.android.music.library3.C12957W;
import com.google.android.exoplayer2.C16311C;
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
import p000A.C0002c;
import p047C3.C0519d0;
import p047C3.C0550x;
import p112F3.C1255m;
import p112F3.InterfaceC1241C;
import p118F9.C1357c;
import p170I.C2084W;
import p174I3.C2180A0;
import p195J3.C2478R0;
import p196J4.RunnableC2561E1;
import p256M3.C3600b;
import p256M3.C3602d;
import p256M3.C3604f;
import p256M3.C3611m;
import p256M3.InterfaceC3608j;
import p360R3.C4975T;
import p360R3.C4985h;
import p360R3.InterfaceC4966J;
import p360R3.InterfaceC4967K;
import p360R3.InterfaceC4998u;
import p360R3.InterfaceC5003z;
import p371Re.C5173M;
import p422U3.InterfaceC6600q;
import p434Uf.AbstractC6765E;
import p434Uf.C6778S;
import p434Uf.C6809l0;
import p441V3.C7034h;
import p441V3.C7036j;
import p441V3.InterfaceC7028b;
import p441V3.InterfaceC7035i;
import p512Yf.C7992b;
import p987z3.C25700A;
import p987z3.C25701B;
import p987z3.C25713N;
import p987z3.C25737p;
import p987z3.C25739r;
import p987z3.C25747z;

/* JADX INFO: renamed from: L3.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3450i implements InterfaceC4998u, InterfaceC3608j {

    /* JADX INFO: renamed from: c0 */
    public static final /* synthetic */ int f11580c0 = 0;

    /* JADX INFO: renamed from: H */
    public final boolean f11581H;

    /* JADX INFO: renamed from: L */
    public final int f11582L;

    /* JADX INFO: renamed from: M */
    public final C2478R0 f11583M;

    /* JADX INFO: renamed from: Q */
    public final a f11584Q = new a();

    /* JADX INFO: renamed from: T */
    public InterfaceC4998u.a f11585T;

    /* JADX INFO: renamed from: U */
    public int f11586U;

    /* JADX INFO: renamed from: V */
    public C4975T f11587V;

    /* JADX INFO: renamed from: W */
    public C3454m[] f11588W;

    /* JADX INFO: renamed from: X */
    public C3454m[] f11589X;

    /* JADX INFO: renamed from: Y */
    public int f11590Y;

    /* JADX INFO: renamed from: Z */
    public C4985h f11591Z;

    /* JADX INFO: renamed from: a */
    public final C3445d f11592a;

    /* JADX INFO: renamed from: a0 */
    public final long f11593a0;

    /* JADX INFO: renamed from: b */
    public final C3600b f11594b;

    /* JADX INFO: renamed from: b0 */
    public boolean f11595b0;

    /* JADX INFO: renamed from: c */
    public final C3444c f11596c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC1241C f11597d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC9212k f11598e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC9211j.a f11599f;

    /* JADX INFO: renamed from: g */
    public final C7034h f11600g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC5003z.a f11601h;

    /* JADX INFO: renamed from: j */
    public final InterfaceC7028b f11602j;

    /* JADX INFO: renamed from: k */
    public final IdentityHashMap<InterfaceC4966J, Integer> f11603k;

    /* JADX INFO: renamed from: l */
    public final C3457p f11604l;

    /* JADX INFO: renamed from: x */
    public final C12957W f11605x;

    /* JADX INFO: renamed from: y */
    public final boolean f11606y;

    /* JADX INFO: renamed from: L3.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC4967K.a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final void m5358a() {
            C3450i c3450i = C3450i.this;
            int i10 = c3450i.f11586U - 1;
            c3450i.f11586U = i10;
            if (i10 > 0) {
                return;
            }
            C3454m[] c3454mArr = c3450i.f11588W;
            int length = c3454mArr.length;
            int i11 = 0;
            for (C3454m c3454m : c3454mArr) {
                c3454m.m5371l();
                i11 += c3454m.f11649l0.f16906a;
            }
            C25713N[] c25713nArr = new C25713N[i11];
            int i12 = 0;
            for (C3454m c3454m2 : c3450i.f11588W) {
                c3454m2.m5371l();
                int i13 = c3454m2.f11649l0.f16906a;
                int i14 = 0;
                while (i14 < i13) {
                    c3454m2.m5371l();
                    c25713nArr[i12] = c3454m2.f11649l0.m7255a(i14);
                    i14++;
                    i12++;
                }
            }
            c3450i.f11587V = new C4975T(c25713nArr);
            c3450i.f11585T.mo7197b(c3450i);
        }

        @Override // p360R3.InterfaceC4967K.a
        /* JADX INFO: renamed from: c */
        public final void mo5359c(InterfaceC4967K interfaceC4967K) {
            C3450i c3450i = C3450i.this;
            c3450i.f11585T.mo5359c(c3450i);
        }
    }

    public C3450i(C3445d c3445d, C3600b c3600b, C3444c c3444c, InterfaceC1241C interfaceC1241C, InterfaceC9212k interfaceC9212k, InterfaceC9211j.a aVar, C7034h c7034h, InterfaceC5003z.a aVar2, InterfaceC7028b interfaceC7028b, C12957W c12957w, boolean z10, boolean z11, int i10, C2478R0 c2478r0) {
        this.f11592a = c3445d;
        this.f11594b = c3600b;
        this.f11596c = c3444c;
        this.f11597d = interfaceC1241C;
        this.f11598e = interfaceC9212k;
        this.f11599f = aVar;
        this.f11600g = c7034h;
        this.f11601h = aVar2;
        this.f11602j = interfaceC7028b;
        this.f11605x = c12957w;
        this.f11606y = z10;
        this.f11581H = z11;
        this.f11582L = i10;
        this.f11583M = c2478r0;
        c12957w.getClass();
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        C6809l0 c6809l0 = C6809l0.f23112e;
        this.f11591Z = new C4985h(c6809l0, c6809l0);
        this.f11603k = new IdentityHashMap<>();
        C3457p c3457p = new C3457p();
        c3457p.f11688a = new SparseArray();
        this.f11604l = c3457p;
        this.f11588W = new C3454m[0];
        this.f11589X = new C3454m[0];
        this.f11593a0 = Long.MIN_VALUE;
    }

    /* JADX INFO: renamed from: e */
    public static C25739r m5350e(C25739r c25739r, C25739r c25739r2, boolean z10) {
        C25747z c25747z;
        int i10;
        String str;
        String str2;
        AbstractC6765E abstractC6765E;
        int i11;
        int i12;
        String str3;
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        C6809l0 c6809l0 = C6809l0.f23112e;
        if (c25739r2 != null) {
            str2 = c25739r2.f88843k;
            c25747z = c25739r2.f88844l;
            i11 = c25739r2.f88816G;
            i10 = c25739r2.f88837e;
            i12 = c25739r2.f88838f;
            str = c25739r2.f88836d;
            str3 = c25739r2.f88834b;
            abstractC6765E = c25739r2.f88835c;
        } else {
            String strM1007u = C0519d0.m1007u(c25739r.f88843k, 1);
            c25747z = c25739r.f88844l;
            if (z10) {
                i11 = c25739r.f88816G;
                i10 = c25739r.f88837e;
                i12 = c25739r.f88838f;
                str = c25739r.f88836d;
                str3 = c25739r.f88834b;
                str2 = strM1007u;
                abstractC6765E = c25739r.f88835c;
            } else {
                i10 = 0;
                str = null;
                str2 = strM1007u;
                abstractC6765E = c6809l0;
                i11 = -1;
                i12 = 0;
                str3 = null;
            }
        }
        String strM32059d = C25700A.m32059d(str2);
        int i13 = z10 ? c25739r.f88840h : -1;
        int i14 = z10 ? c25739r.f88841i : -1;
        C25739r.a aVar = new C25739r.a();
        aVar.f88880a = c25739r.f88833a;
        aVar.f88881b = str3;
        aVar.f88882c = AbstractC6765E.m9125y(abstractC6765E);
        aVar.f88892m = C25700A.m32069n(c25739r.f88846n);
        aVar.f88893n = C25700A.m32069n(strM32059d);
        aVar.f88889j = str2;
        aVar.f88890k = c25747z;
        aVar.f88887h = i13;
        aVar.f88888i = i14;
        aVar.f88864F = i11;
        aVar.f88884e = i10;
        aVar.f88885f = i12;
        aVar.f88883d = str;
        return new C25739r(aVar);
    }

    @Override // p360R3.InterfaceC4967K
    /* JADX INFO: renamed from: a */
    public final boolean mo5351a(C9229f c9229f) {
        if (this.f11587V != null) {
            return this.f11591Z.mo5351a(c9229f);
        }
        for (C3454m c3454m : this.f11588W) {
            if (!c3454m.f11640g0) {
                C9229f.a aVar = new C9229f.a();
                aVar.f32464a = c3454m.f11656s0;
                c3454m.mo5351a(new C9229f(aVar));
            }
        }
        return false;
    }

    @Override // p256M3.InterfaceC3608j
    /* JADX INFO: renamed from: b */
    public final boolean mo5352b(Uri uri, InterfaceC7035i.c cVar, boolean z10) {
        boolean zM5583d;
        int iIndexOf;
        boolean z11 = false;
        for (C3454m c3454m : this.f11588W) {
            C3447f c3447f = c3454m.f11633d;
            C3611m[] c3611mArr = c3447f.f11525e;
            int length = c3611mArr.length;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    C3611m c3611m = c3611mArr[i10];
                    C3600b c3600b = c3447f.f11527g;
                    if (c3611m.equals(c3600b.m5585h(uri))) {
                        InterfaceC7035i.b bVarM9535b = !z10 ? c3454m.f11646k.m9535b(c3447f.m5339a(uri), cVar) : null;
                        c3447f.f11535o = uri;
                        if (bVarM9535b != null) {
                            zM5583d = true;
                            int i11 = bVarM9535b.f23717a;
                            long j10 = bVarM9535b.f23718b;
                            if (i11 == 1) {
                                zM5583d = c3600b.m5583d(uri, j10);
                                break;
                            }
                            if (i11 != 2) {
                                throw new IllegalStateException(C1357c.m2282a(i11, "Invalid fallback selection type: "));
                            }
                            int i12 = 0;
                            while (true) {
                                C3611m[] c3611mArr2 = c3447f.f11525e;
                                if (i12 >= c3611mArr2.length) {
                                    i12 = -1;
                                    break;
                                }
                                if (c3611mArr2[i12].equals(c3600b.m5585h(uri))) {
                                    break;
                                }
                                i12++;
                            }
                            if (i12 == -1 || (iIndexOf = c3447f.f11538r.indexOf(i12)) == -1 || !c3447f.f11538r.mo8921c(iIndexOf, j10) || !c3600b.m5583d(uri, j10)) {
                                break;
                            }
                            break;
                        }
                    } else {
                        i10++;
                    }
                }
                zM5583d = false;
                break;
            }
            z11 |= zM5583d;
        }
        this.f11585T.mo5359c(this);
        return z11;
    }

    /* JADX INFO: renamed from: c */
    public final C3454m m5353c(String str, int i10, C3611m[] c3611mArr, C25739r[] c25739rArr, C25739r c25739r, List<C25739r> list, Map<String, C25737p> map, long j10) throws Throwable {
        int length = c3611mArr.length;
        int length2 = c25739rArr.length;
        if (list != null) {
            list.size();
        }
        C3454m c3454m = new C3454m(str, i10, this.f11584Q, new C3447f(this.f11592a, this.f11594b, c3611mArr, c25739rArr, this.f11596c, this.f11597d, this.f11604l, list, this.f11583M), map, this.f11602j, j10, c25739r, list, this.f11598e, this.f11599f, this.f11600g, this.f11601h, this.f11582L, null);
        long j11 = this.f11593a0;
        c3454m.f11662x0 = j11;
        if (c3454m.f11638f0) {
            for (C3454m.b bVar : c3454m.f11625Y) {
                bVar.m7231B(j11);
            }
        }
        return c3454m;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x007a  */
    /* JADX WARN: Code duplicated, block: B:37:0x00df A[PHI: r23
      0x00df: PHI (r23v11 z3.r[]) = (r23v9 z3.r[]), (r23v12 z3.r[]) binds: [B:35:0x00dc, B:30:0x00d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p360R3.InterfaceC4998u
    /* JADX INFO: renamed from: d */
    public final void mo5354d(InterfaceC4998u.a aVar, long j10) throws Throwable {
        ArrayList arrayList;
        Map<String, C25737p> map;
        boolean z10;
        AbstractC6765E abstractC6765E;
        AbstractC6765E abstractC6765E2;
        String str;
        C3445d c3445d;
        HashSet hashSet;
        int i10;
        ArrayList arrayList2;
        int i11;
        HashSet hashSet2;
        Map<String, C25737p> map2;
        int i12;
        boolean z11;
        int i13;
        boolean z12;
        C25739r[] c25739rArr;
        int i14;
        int i15;
        this.f11585T = aVar;
        C3600b c3600b = this.f11594b;
        c3600b.f12130e.add(this);
        C3604f c3604f = c3600b.f12135k;
        c3604f.getClass();
        Map<String, C25737p> map3 = Collections.EMPTY_MAP;
        c3604f.f12249e.size();
        int i16 = 0;
        AbstractC6765E abstractC6765EM5586i = c3600b.m5586i(0);
        abstractC6765EM5586i.getClass();
        AbstractC6765E abstractC6765EM5586i2 = c3600b.m5586i(2);
        abstractC6765EM5586i2.getClass();
        abstractC6765EM5586i2.size();
        AbstractC6765E abstractC6765EM5586i3 = c3600b.m5586i(3);
        abstractC6765EM5586i3.getClass();
        abstractC6765EM5586i3.size();
        boolean zIsEmpty = abstractC6765EM5586i.isEmpty();
        this.f11586U = 0;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        C3445d c3445d2 = this.f11592a;
        boolean z13 = this.f11606y;
        if (zIsEmpty) {
            arrayList = arrayList4;
            map = map3;
            z10 = z13;
            abstractC6765E = abstractC6765EM5586i2;
            abstractC6765E2 = abstractC6765EM5586i3;
            str = "ID3";
            c3445d = c3445d2;
        } else {
            int size = abstractC6765EM5586i.size();
            int[] iArr = new int[size];
            int i17 = 0;
            int i18 = 0;
            while (i16 < abstractC6765EM5586i.size()) {
                C25739r c25739r = ((C3611m) abstractC6765EM5586i.get(i16)).f12369a.f12373a;
                if (c25739r.f88855w <= 0) {
                    String str2 = c25739r.f88843k;
                    if (C0519d0.m1007u(str2, 2) != null) {
                        i15 = 1;
                        iArr[i16] = 2;
                        i17++;
                    } else {
                        i15 = 1;
                        if (C0519d0.m1007u(str2, 1) != null) {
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
            C3611m[] c3611mArr = new C3611m[i13];
            C25739r[] c25739rArr2 = new C25739r[i13];
            boolean z14 = z11;
            int[] iArr2 = new int[i13];
            int i20 = 0;
            int i21 = 0;
            boolean z15 = z12;
            while (i20 < abstractC6765EM5586i.size()) {
                if (z15) {
                    c25739rArr = c25739rArr2;
                    if (iArr[i20] != 2) {
                        i14 = 1;
                    }
                    i20 += i14;
                    c25739rArr2 = c25739rArr;
                } else {
                    c25739rArr = c25739rArr2;
                }
                if (z14 && iArr[i20] == 1) {
                    i14 = 1;
                } else {
                    C3611m c3611m = (C3611m) abstractC6765EM5586i.get(i20);
                    Objects.toString(c3611m.f12369a.f12373a);
                    c3611mArr[i21] = c3611m;
                    c25739rArr[i21] = c3611m.f12369a.f12373a;
                    i14 = 1;
                    iArr2[i21] = i20;
                    i21++;
                }
                i20 += i14;
                c25739rArr2 = c25739rArr;
            }
            C25739r[] c25739rArr3 = c25739rArr2;
            String str3 = c25739rArr3[0].f88843k;
            int iM1006t = C0519d0.m1006t(2, str3);
            int iM1006t2 = C0519d0.m1006t(1, str3);
            boolean z16 = (iM1006t2 == 1 || (iM1006t2 == 0 && abstractC6765EM5586i2.isEmpty())) && iM1006t <= 1 && iM1006t2 + iM1006t > 0;
            int i22 = (z15 || iM1006t2 <= 0) ? 0 : 1;
            C25739r c25739r2 = c3604f.f12254j;
            List<C25739r> list = c3604f.f12255k;
            z10 = z13;
            abstractC6765E = abstractC6765EM5586i2;
            c3445d = c3445d2;
            C25739r[] c25739rArr4 = c25739rArr3;
            arrayList = arrayList4;
            abstractC6765E2 = abstractC6765EM5586i3;
            str = "ID3";
            C3454m c3454mM5353c = m5353c("main", i22, c3611mArr, c25739rArr4, c25739r2, list, map3, j10);
            arrayList3.add(c3454mM5353c);
            arrayList.add(iArr2);
            if (z10 && z16) {
                ArrayList arrayList5 = new ArrayList();
                if (iM1006t > 0) {
                    C25739r[] c25739rArr5 = new C25739r[i13];
                    int i23 = 0;
                    while (i23 < i13) {
                        C25739r c25739r3 = c25739rArr4[i23];
                        C25739r[] c25739rArr6 = c25739rArr4;
                        String strM1007u = C0519d0.m1007u(c25739r3.f88843k, 2);
                        String strM32059d = C25700A.m32059d(strM1007u);
                        C25739r.a aVar2 = new C25739r.a();
                        aVar2.f88880a = c25739r3.f88833a;
                        aVar2.f88881b = c25739r3.f88834b;
                        aVar2.f88882c = AbstractC6765E.m9125y(c25739r3.f88835c);
                        aVar2.f88892m = C25700A.m32069n(c25739r3.f88846n);
                        aVar2.f88893n = C25700A.m32069n(strM32059d);
                        aVar2.f88889j = strM1007u;
                        aVar2.f88890k = c25739r3.f88844l;
                        aVar2.f88887h = c25739r3.f88840h;
                        aVar2.f88888i = c25739r3.f88841i;
                        aVar2.f88900u = c25739r3.f88854v;
                        aVar2.f88901v = c25739r3.f88855w;
                        aVar2.f88904y = c25739r3.f88858z;
                        aVar2.f88884e = c25739r3.f88837e;
                        aVar2.f88885f = c25739r3.f88838f;
                        aVar2.f88862D = c25739r3.f88814E;
                        aVar2.f88875Q = c25739r3.f88827R;
                        aVar2.f88876R = c25739r3.f88828S;
                        aVar2.f88877S = c25739r3.f88829T;
                        aVar2.f88874P = c25739r3.f88826Q;
                        aVar2.f88878T = c25739r3.f88830U;
                        aVar2.f88879U = c25739r3.f88831V;
                        c25739rArr5[i23] = new C25739r(aVar2);
                        i23++;
                        c25739rArr4 = c25739rArr6;
                        map3 = map3;
                    }
                    C25739r[] c25739rArr7 = c25739rArr4;
                    map = map3;
                    arrayList5.add(new C25713N("main", c25739rArr5));
                    if (iM1006t2 > 0 && (c25739r2 != null || abstractC6765E.isEmpty())) {
                        C25739r.a aVarM32155a = m5350e(c25739rArr7[0], c25739r2, false).m32155a();
                        aVarM32155a.f88891l = "main";
                        arrayList5.add(new C25713N("main:audio", new C25739r(aVarM32155a)));
                    }
                    if (list != null) {
                        for (int i24 = 0; i24 < list.size(); i24++) {
                            String strM2282a = C1357c.m2282a(i24, "main:cc:");
                            C25739r.a aVarM32155a2 = c3445d.m5337b(list.get(i24)).m32155a();
                            aVarM32155a2.f88891l = "main";
                            arrayList5.add(new C25713N(strM2282a, new C25739r(aVarM32155a2)));
                        }
                    }
                } else {
                    map = map3;
                    C25739r[] c25739rArr8 = new C25739r[i13];
                    for (int i25 = 0; i25 < i13; i25++) {
                        c25739rArr8[i25] = m5350e(c25739rArr4[i25], c25739r2, true);
                    }
                    arrayList5.add(new C25713N("main", c25739rArr8));
                }
                C25739r.a aVar3 = new C25739r.a();
                aVar3.f88880a = str;
                aVar3.f88893n = C25700A.m32069n(MimeTypes.APPLICATION_ID3);
                aVar3.f88891l = "main";
                C25713N c25713n = new C25713N("main:id3", new C25739r(aVar3));
                arrayList5.add(c25713n);
                c3454mM5353c.m5379w((C25713N[]) arrayList5.toArray(new C25713N[0]), arrayList5.indexOf(c25713n));
            } else {
                map = map3;
            }
        }
        abstractC6765E.size();
        ArrayList arrayList6 = new ArrayList(abstractC6765E.size());
        ArrayList arrayList7 = new ArrayList(abstractC6765E.size());
        ArrayList arrayList8 = new ArrayList(abstractC6765E.size());
        HashSet hashSet3 = new HashSet();
        int i26 = 0;
        while (i26 < abstractC6765E.size()) {
            AbstractC6765E abstractC6765E3 = abstractC6765E;
            String str4 = ((C3611m) abstractC6765E3.get(i26)).f12369a.f12375c;
            str4.getClass();
            if (hashSet3.add(str4)) {
                arrayList6.clear();
                arrayList7.clear();
                arrayList8.clear();
                int i27 = 0;
                boolean z17 = true;
                while (i27 < abstractC6765E3.size()) {
                    if (str4.equals(((C3611m) abstractC6765E3.get(i27)).f12369a.f12375c)) {
                        C3611m c3611m2 = (C3611m) abstractC6765E3.get(i27);
                        C3611m.a aVar4 = c3611m2.f12369a;
                        arrayList8.add(Integer.valueOf(i27));
                        arrayList6.add(c3611m2);
                        C25739r c25739r4 = aVar4.f12373a;
                        arrayList7.add(c25739r4);
                        i12 = 1;
                        z17 &= C0519d0.m1006t(1, c25739r4.f88843k) >= 1;
                    } else {
                        i12 = 1;
                    }
                    i27 += i12;
                }
                String strConcat = "audio:".concat(str4);
                int i28 = C0519d0.f1713a;
                abstractC6765E = abstractC6765E3;
                arrayList2 = arrayList8;
                i11 = i26;
                hashSet2 = hashSet3;
                map2 = map;
                C3454m c3454mM5353c2 = m5353c(strConcat, 1, (C3611m[]) arrayList6.toArray(new C3611m[0]), (C25739r[]) arrayList7.toArray(new C25739r[0]), null, Collections.EMPTY_LIST, map2, j10);
                arrayList.add(C7992b.m10454n1(arrayList2));
                arrayList3.add(c3454mM5353c2);
                if (z10 && z17) {
                    String strM10d = C0002c.m10d(strConcat, ":id3");
                    C25739r.a aVar5 = new C25739r.a();
                    aVar5.f88880a = str;
                    aVar5.f88893n = C25700A.m32069n(MimeTypes.APPLICATION_ID3);
                    aVar5.f88891l = strConcat;
                    c3454mM5353c2.m5379w(new C25713N[]{new C25713N(strConcat, (C25739r[]) arrayList7.toArray(new C25739r[0])), new C25713N(strM10d, new C25739r(aVar5))}, 1);
                }
            } else {
                arrayList2 = arrayList8;
                hashSet2 = hashSet3;
                i11 = i26;
                abstractC6765E = abstractC6765E3;
                map2 = map;
            }
            i26 = i11 + 1;
            map = map2;
            arrayList8 = arrayList2;
            hashSet3 = hashSet2;
        }
        Map<String, C25737p> map4 = map;
        this.f11590Y = arrayList3.size();
        abstractC6765E2.size();
        ArrayList arrayList9 = new ArrayList(abstractC6765E2.size());
        ArrayList arrayList10 = new ArrayList(abstractC6765E2.size());
        ArrayList arrayList11 = new ArrayList(abstractC6765E2.size());
        HashSet hashSet4 = new HashSet();
        int i29 = 0;
        while (i29 < abstractC6765E2.size()) {
            abstractC6765E2 = abstractC6765E2;
            String str5 = ((C3611m) abstractC6765E2.get(i29)).f12369a.f12375c;
            str5.getClass();
            if (hashSet4.add(str5)) {
                arrayList9.clear();
                arrayList10.clear();
                arrayList11.clear();
                for (int i30 = 0; i30 < abstractC6765E2.size(); i30++) {
                    if (str5.equals(((C3611m) abstractC6765E2.get(i30)).f12369a.f12375c)) {
                        C3611m c3611m3 = (C3611m) abstractC6765E2.get(i30);
                        arrayList11.add(Integer.valueOf(i30));
                        arrayList9.add(c3611m3);
                        arrayList10.add(c3611m3.f12369a.f12373a);
                    }
                }
                String strConcat2 = "subtitle:".concat(str5);
                C25739r[] c25739rArr9 = (C25739r[]) arrayList10.toArray(new C25739r[0]);
                int i31 = C0519d0.f1713a;
                C3611m[] c3611mArr2 = (C3611m[]) arrayList9.toArray(new C3611m[0]);
                AbstractC6765E.b bVar = AbstractC6765E.f22962b;
                hashSet = hashSet4;
                i10 = i29;
                C3454m c3454mM5353c3 = m5353c(strConcat2, 3, c3611mArr2, c25739rArr9, null, C6809l0.f23112e, map4, j10);
                arrayList.add(C7992b.m10454n1(arrayList11));
                arrayList3.add(c3454mM5353c3);
                int length = c25739rArr9.length;
                C25739r[] c25739rArr10 = new C25739r[length];
                for (int i32 = 0; i32 < length; i32++) {
                    c25739rArr10[i32] = c3445d.m5337b(c25739rArr9[i32]);
                }
                c3454mM5353c3.m5379w(new C25713N[]{new C25713N(strConcat2, c25739rArr10)}, new int[0]);
            } else {
                hashSet = hashSet4;
                i10 = i29;
            }
            i29 = i10 + 1;
            hashSet4 = hashSet;
        }
        this.f11588W = (C3454m[]) arrayList3.toArray(new C3454m[0]);
        this.f11586U = this.f11588W.length;
        for (int i33 = 0; i33 < this.f11590Y; i33++) {
            this.f11588W[i33].f11633d.f11532l = true;
        }
        for (C3454m c3454m : this.f11588W) {
            if (!c3454m.f11640g0) {
                C9229f.a aVar6 = new C9229f.a();
                aVar6.f32464a = c3454m.f11656s0;
                c3454m.mo5351a(new C9229f(aVar6));
            }
        }
        this.f11589X = this.f11588W;
    }

    @Override // p360R3.InterfaceC4998u
    public final void discardBuffer(long j10, boolean z10) throws Throwable {
        for (C3454m c3454m : this.f11589X) {
            if (c3454m.f11638f0 && !c3454m.m5376t()) {
                int length = c3454m.f11625Y.length;
                for (int i10 = 0; i10 < length; i10++) {
                    c3454m.f11625Y[i10].m7234i(j10, z10, c3454m.f11654q0[i10]);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:120:0x02db  */
    /* JADX WARN: Code duplicated, block: B:122:0x02df  */
    /* JADX WARN: Code duplicated, block: B:124:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:196:0x02e1 A[SYNTHETIC] */
    @Override // p360R3.InterfaceC4998u
    /* JADX INFO: renamed from: g */
    public final long mo5355g(InterfaceC6600q[] interfaceC6600qArr, boolean[] zArr, InterfaceC4966J[] interfaceC4966JArr, boolean[] zArr2, long j10) throws Throwable {
        IdentityHashMap<InterfaceC4966J, Integer> identityHashMap;
        InterfaceC4966J[] interfaceC4966JArr2;
        C3600b c3600b;
        int[] iArr;
        C3611m[] c3611mArr;
        C3447f c3447f;
        int i10;
        int i11;
        InterfaceC4966J[] interfaceC4966JArr3;
        int i12;
        C3454m[] c3454mArr;
        C3454m c3454m;
        boolean z10;
        boolean z11;
        int i13;
        int i14;
        InterfaceC4966J[] interfaceC4966JArr4;
        int i15;
        int i16;
        int[] iArr2 = new int[interfaceC6600qArr.length];
        int[] iArr3 = new int[interfaceC6600qArr.length];
        int i17 = 0;
        while (true) {
            int length = interfaceC6600qArr.length;
            identityHashMap = this.f11603k;
            if (i17 >= length) {
                break;
            }
            InterfaceC4966J interfaceC4966J = interfaceC4966JArr[i17];
            iArr2[i17] = interfaceC4966J == null ? -1 : identityHashMap.get(interfaceC4966J).intValue();
            iArr3[i17] = -1;
            InterfaceC6600q interfaceC6600q = interfaceC6600qArr[i17];
            if (interfaceC6600q != null) {
                C25713N trackGroup = interfaceC6600q.getTrackGroup();
                int i18 = 0;
                while (true) {
                    C3454m[] c3454mArr2 = this.f11588W;
                    if (i18 >= c3454mArr2.length) {
                        break;
                    }
                    C3454m c3454m2 = c3454mArr2[i18];
                    c3454m2.m5371l();
                    if (c3454m2.f11649l0.m7256b(trackGroup) != -1) {
                        iArr3[i17] = i18;
                        break;
                    }
                    i18++;
                }
            }
            i17++;
        }
        identityHashMap.clear();
        int length2 = interfaceC6600qArr.length;
        InterfaceC4966J[] interfaceC4966JArr5 = new InterfaceC4966J[length2];
        int length3 = interfaceC6600qArr.length;
        InterfaceC4966J[] interfaceC4966JArr6 = new InterfaceC4966J[length3];
        int length4 = interfaceC6600qArr.length;
        InterfaceC6600q[] interfaceC6600qArr2 = new InterfaceC6600q[length4];
        C3454m[] c3454mArr3 = new C3454m[this.f11588W.length];
        int i19 = length3;
        int i20 = 0;
        boolean z12 = false;
        int i21 = 0;
        while (i20 < this.f11588W.length) {
            int i22 = length2;
            int i23 = 0;
            while (true) {
                interfaceC4966JArr2 = interfaceC4966JArr5;
                if (i23 >= interfaceC6600qArr.length) {
                    break;
                }
                interfaceC4966JArr6[i23] = iArr2[i23] == i20 ? interfaceC4966JArr[i23] : null;
                interfaceC6600qArr2[i23] = iArr3[i23] == i20 ? interfaceC6600qArr[i23] : null;
                i23++;
                interfaceC4966JArr5 = interfaceC4966JArr2;
            }
            C3454m c3454m3 = this.f11588W[i20];
            c3454m3.m5371l();
            int i24 = c3454m3.f11642h0;
            int i25 = i20;
            C0550x.m1057b(" selectTracks() " + c3454m3.f11627a + ", positionUs: " + j10 + ", forceReset: " + z12 + ", oldEnabledTrackGroupCount: " + i24 + ", enabledTrackGroupCount: " + c3454m3.f11642h0);
            int i26 = 0;
            while (i26 < length4) {
                C3451j c3451j = (C3451j) interfaceC4966JArr6[i26];
                if (c3451j == null || (interfaceC6600qArr2[i26] != null && zArr[i26])) {
                    i16 = i26;
                    z12 = z12;
                } else {
                    i16 = i26;
                    c3454m3.f11642h0--;
                    if (c3451j.f11610c != -1) {
                        C3454m c3454m4 = c3451j.f11609b;
                        StringBuilder sb2 = new StringBuilder("unbindSampleQueue() trackGroupIndex: ");
                        int i27 = c3451j.f11608a;
                        sb2.append(i27);
                        C0550x.m1057b(sb2.toString());
                        c3454m4.m5371l();
                        c3454m4.f11651n0.getClass();
                        int i28 = c3454m4.f11651n0[i27];
                        if (i28 >= 0) {
                            C1255m.m2211y(c3454m4.f11654q0[i28]);
                            c3454m4.f11654q0[i28] = false;
                        }
                        c3451j.f11610c = -1;
                    }
                    interfaceC4966JArr6[i16] = null;
                }
                i26 = i16 + 1;
                i24 = i24;
                z12 = z12;
            }
            boolean z13 = z12;
            boolean z14 = true;
            boolean z15 = z13 || (!c3454m3.f11659v0 ? j10 == c3454m3.f11656s0 : i24 != 0);
            C3447f c3447f2 = c3454m3.f11633d;
            InterfaceC6600q interfaceC6600q2 = c3447f2.f11538r;
            InterfaceC6600q[] interfaceC6600qArr3 = interfaceC6600qArr2;
            int[] iArr4 = iArr2;
            int i29 = 0;
            InterfaceC6600q interfaceC6600q3 = interfaceC6600q2;
            while (true) {
                c3600b = c3447f2.f11527g;
                iArr = iArr3;
                c3611mArr = c3447f2.f11525e;
                if (i29 >= length4) {
                    break;
                }
                int i30 = i29;
                InterfaceC6600q interfaceC6600q4 = interfaceC6600qArr3[i30];
                if (interfaceC6600q4 == null) {
                    i15 = length4;
                } else {
                    i15 = length4;
                    int iM7256b = c3454m3.f11649l0.m7256b(interfaceC6600q4.getTrackGroup());
                    if (iM7256b == c3454m3.f11652o0) {
                        C0550x.m1057b("selectTracks() index: " + interfaceC6600q4.getSelectedIndexInTrackGroup() + " seekRequired: " + z15);
                        c3600b.m5582b(c3611mArr[c3447f2.f11538r.getSelectedIndexInTrackGroup()].m5624c());
                        c3447f2.f11538r = interfaceC6600q4;
                        interfaceC6600q3 = interfaceC6600q4;
                    }
                    if (interfaceC4966JArr6[i30] == null) {
                        c3454m3.f11642h0++;
                        C3451j c3451j2 = new C3451j(c3454m3, iM7256b);
                        interfaceC4966JArr6[i30] = c3451j2;
                        zArr2[i30] = z14;
                        if (c3454m3.f11651n0 != null) {
                            c3451j2.m5360b();
                            int i31 = c3454m3.f11651n0[iM7256b];
                            if (!z15 && i31 >= 0) {
                                C3454m.b bVar = c3454m3.f11625Y[i31];
                                z15 = (bVar.m7240p() == 0 || bVar.m7230A(j10, z14)) ? false : true;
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
            int i33 = c3454m3.f11642h0;
            ArrayList<C3448g> arrayList = c3454m3.f11617L;
            if (i33 == 0) {
                c3600b.m5582b(c3611mArr[c3447f2.f11538r.getSelectedIndexInTrackGroup()].m5624c());
                c3447f2.f11534n = null;
                c3454m3.f11645j0 = null;
                c3454m3.f11658u0 = true;
                arrayList.clear();
                C7036j c7036j = c3454m3.f11648l;
                if (c7036j.m9537b()) {
                    if (c3454m3.f11638f0) {
                        for (C3454m.b bVar2 : c3454m3.f11625Y) {
                            bVar2.m7235j();
                        }
                    }
                    c7036j.m9536a();
                } else {
                    c3454m3.m5380x();
                }
                C3454m[] c3454mArr4 = c3454mArr3;
                c3454m = c3454m3;
                i13 = i19;
                c3454mArr = c3454mArr4;
                c3447f = c3447f2;
                i11 = i22;
                interfaceC4966JArr3 = interfaceC4966JArr2;
                i12 = i25;
            } else {
                boolean z16 = true;
                if (arrayList.isEmpty() || Objects.equals(interfaceC6600q3, interfaceC6600q2)) {
                    c3447f = c3447f2;
                    i10 = i19;
                    i11 = i22;
                    interfaceC4966JArr3 = interfaceC4966JArr2;
                    i12 = i25;
                    c3454mArr = c3454mArr3;
                    c3454m = c3454m3;
                } else {
                    if (c3454m3.f11659v0) {
                        c3447f = c3447f2;
                        i10 = i19;
                        i11 = i22;
                        interfaceC4966JArr3 = interfaceC4966JArr2;
                        i12 = i25;
                        c3454mArr = c3454mArr3;
                        c3454m = c3454m3;
                    } else {
                        long j11 = j10 < 0 ? -j10 : 0L;
                        C3448g c3448gM5375r = c3454m3.m5375r();
                        InterfaceC6600q interfaceC6600q5 = interfaceC6600q3;
                        i10 = i19;
                        i11 = i22;
                        interfaceC4966JArr3 = interfaceC4966JArr2;
                        i12 = i25;
                        c3454mArr = c3454mArr3;
                        c3454m = c3454m3;
                        c3447f = c3447f2;
                        interfaceC6600q5.mo5345b(j10, j11, C16311C.TIME_UNSET, c3454m3.f11618M, c3447f2.m5340b(c3448gM5375r, j10));
                        if (interfaceC6600q5.getSelectedIndexInTrackGroup() != c3447f.f11528h.m32106b(c3448gM5375r.f19352d)) {
                            z16 = true;
                        } else {
                            z16 = true;
                        }
                    }
                    c3454m.f11658u0 = z16;
                    z10 = z16;
                    z11 = z10;
                    if (z10) {
                        c3454m.m5381y(j10, z11);
                        i14 = 0;
                        i13 = i10;
                        while (i14 < i13) {
                            if (interfaceC4966JArr6[i14] != null) {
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
                    c3454m.m5381y(j10, z11);
                    i14 = 0;
                    i13 = i10;
                    while (i14 < i13) {
                        if (interfaceC4966JArr6[i14] != null) {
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
            ArrayList<C3451j> arrayList2 = c3454m.f11622V;
            arrayList2.clear();
            for (int i34 = 0; i34 < i13; i34++) {
                InterfaceC4966J interfaceC4966J2 = interfaceC4966JArr6[i34];
                if (interfaceC4966J2 != null) {
                    arrayList2.add((C3451j) interfaceC4966J2);
                }
            }
            c3454m.f11659v0 = true;
            int i35 = 0;
            boolean z17 = false;
            while (i35 < interfaceC6600qArr.length) {
                InterfaceC4966J interfaceC4966J3 = interfaceC4966JArr6[i35];
                int i36 = i12;
                if (iArr[i35] == i36) {
                    interfaceC4966J3.getClass();
                    interfaceC4966JArr4 = interfaceC4966JArr3;
                    interfaceC4966JArr4[i35] = interfaceC4966J3;
                    identityHashMap.put(interfaceC4966J3, Integer.valueOf(i36));
                    z17 = true;
                } else {
                    interfaceC4966JArr4 = interfaceC4966JArr3;
                    if (iArr4[i35] == i36) {
                        C1255m.m2211y(interfaceC4966J3 == null);
                    }
                }
                i35++;
                interfaceC4966JArr3 = interfaceC4966JArr4;
                i12 = i36;
            }
            InterfaceC4966J[] interfaceC4966JArr7 = interfaceC4966JArr3;
            int i37 = i12;
            int i38 = i21;
            if (z17) {
                c3454mArr[i38] = c3454m;
                i21 = i38 + 1;
                if (i38 == 0) {
                    c3447f.f11532l = true;
                    if (!z15) {
                        C3454m[] c3454mArr5 = this.f11589X;
                        if (c3454mArr5.length == 0 || c3454m != c3454mArr5[0]) {
                        }
                    }
                    ((SparseArray) this.f11604l.f11688a).clear();
                    z12 = true;
                } else {
                    c3447f.f11532l = i37 < this.f11590Y;
                }
                z12 = z13;
            } else {
                z12 = z13;
            }
            i20 = i37 + 1;
            interfaceC4966JArr5 = interfaceC4966JArr7;
            c3454mArr3 = c3454mArr;
            interfaceC6600qArr2 = interfaceC6600qArr3;
            iArr2 = iArr4;
            iArr3 = iArr;
            length4 = i32;
            i19 = i13;
            length2 = i11;
        }
        System.arraycopy(interfaceC4966JArr5, 0, interfaceC4966JArr, 0, length2);
        C3454m[] c3454mArr6 = (C3454m[]) C0519d0.m971P(c3454mArr3, i21);
        this.f11589X = c3454mArr6;
        C6809l0 c6809l0M9117A = AbstractC6765E.m9117A(c3454mArr6);
        AbstractList abstractListM9160a = C6778S.m9160a(new C2084W(3), c6809l0M9117A);
        this.f11605x.getClass();
        this.f11591Z = new C4985h(c6809l0M9117A, abstractListM9160a);
        return j10;
    }

    @Override // p360R3.InterfaceC4967K
    public final long getBufferedPositionUs() {
        return this.f11591Z.getBufferedPositionUs();
    }

    @Override // p360R3.InterfaceC4967K
    public final long getNextLoadPositionUs() {
        return this.f11591Z.getNextLoadPositionUs();
    }

    @Override // p360R3.InterfaceC4998u
    public final C4975T getTrackGroups() {
        C4975T c4975t = this.f11587V;
        c4975t.getClass();
        return c4975t;
    }

    @Override // p360R3.InterfaceC4998u
    /* JADX INFO: renamed from: h */
    public final void mo5356h() {
        if (!this.f11581H || this.f11595b0) {
            return;
        }
        this.f11595b0 = true;
        for (C3454m c3454m : this.f11588W) {
            if (c3454m.f11629b == 1) {
                C3447f c3447f = c3454m.f11633d;
                Uri uriM5624c = c3447f.f11525e[c3447f.f11538r.getSelectedIndexInTrackGroup()].m5624c();
                C3600b c3600b = c3447f.f11527g;
                if (!c3600b.m5590n(uriM5624c)) {
                    c3600b.m5593q(uriM5624c);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p360R3.InterfaceC4998u
    /* JADX INFO: renamed from: i */
    public final long mo5357i(long j10, C2180A0 c2180a0) {
        for (C3454m c3454m : this.f11589X) {
            if (c3454m.f11634d0 == 2) {
                C3447f c3447f = c3454m.f11633d;
                int selectedIndex = c3447f.f11538r.getSelectedIndex();
                C3611m[] c3611mArr = c3447f.f11525e;
                int length = c3611mArr.length;
                C3600b c3600b = c3447f.f11527g;
                C3602d c3602dM5584g = (selectedIndex >= length || selectedIndex == -1) ? null : c3600b.m5584g(c3611mArr[c3447f.f11538r.getSelectedIndexInTrackGroup()].m5624c(), true);
                if (c3602dM5584g == null) {
                    break;
                }
                AbstractC6765E abstractC6765E = c3602dM5584g.f12172r;
                if (abstractC6765E.isEmpty()) {
                    break;
                }
                long j11 = c3602dM5584g.f12162h - c3600b.f12125U;
                long j12 = j10 - j11;
                int iM988d = C0519d0.m988d(abstractC6765E, Long.valueOf(j12), true);
                long j13 = ((C3602d.e) abstractC6765E.get(iM988d)).f12235e;
                return c2180a0.m3555a(j12, j13, (!c3602dM5584g.f12279c || iM988d == abstractC6765E.size() - 1) ? j13 : ((C3602d.e) abstractC6765E.get(iM988d + 1)).f12235e) + j11;
            }
        }
        return j10;
    }

    @Override // p360R3.InterfaceC4967K
    public final boolean isLoading() {
        return this.f11591Z.isLoading();
    }

    @Override // p360R3.InterfaceC4998u
    public final void maybeThrowPrepareError() throws IOException {
        for (C3454m c3454m : this.f11588W) {
            c3454m.m5378v();
            if (c3454m.f11660w0 && !c3454m.f11640g0) {
                throw C25701B.m32071a(null, "Loading finished before preparation is complete.");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p256M3.InterfaceC3608j
    public final void onPlaylistChanged() {
        long j10;
        for (C3454m c3454m : this.f11588W) {
            ArrayList<C3448g> arrayList = c3454m.f11617L;
            if (!arrayList.isEmpty()) {
                C3448g c3448g = (C3448g) C5173M.m7511d(arrayList);
                C3447f c3447f = c3454m.f11633d;
                int iM5341c = c3447f.m5341c(c3448g);
                if (iM5341c == 1) {
                    if (!c3448g.m5348c()) {
                        int i10 = c3448g.f11568o;
                        C1255m.m2211y(i10 != -1);
                        C3602d c3602dM5584g = c3447f.f11527g.m5584g(c3448g.f11566m, false);
                        c3602dM5584g.getClass();
                        int i11 = (int) (c3448g.f19360j - c3602dM5584g.f12165k);
                        if (i11 < 0) {
                            j10 = 0;
                        } else {
                            AbstractC6765E abstractC6765E = c3602dM5584g.f12172r;
                            j10 = ((C3602d.c) (i11 < abstractC6765E.size() ? ((C3602d.e) abstractC6765E.get(i11)).f12230y : c3602dM5584g.f12173s).get(i10)).f12233c;
                        }
                        c3448g.f11562K = j10;
                    }
                } else if (iM5341c == 0) {
                    c3454m.f11621U.post(new RunnableC2561E1(c3454m, 2, c3448g));
                } else if (iM5341c == 2 && !c3454m.f11660w0) {
                    C7036j c7036j = c3454m.f11648l;
                    if (c7036j.m9537b()) {
                        c7036j.m9536a();
                    }
                }
            }
        }
        this.f11585T.mo5359c(this);
    }

    @Override // p360R3.InterfaceC4998u
    public final long readDiscontinuity() {
        return C16311C.TIME_UNSET;
    }

    @Override // p360R3.InterfaceC4967K
    public final void reevaluateBuffer(long j10) {
        this.f11591Z.reevaluateBuffer(j10);
    }

    @Override // p360R3.InterfaceC4998u
    public final long seekToUs(long j10) throws Throwable {
        C3454m[] c3454mArr = this.f11589X;
        if (c3454mArr.length > 0) {
            boolean zM5381y = c3454mArr[0].m5381y(j10, false);
            int i10 = 1;
            while (true) {
                C3454m[] c3454mArr2 = this.f11589X;
                if (i10 >= c3454mArr2.length) {
                    break;
                }
                c3454mArr2[i10].m5381y(j10, zM5381y);
                i10++;
            }
            if (zM5381y) {
                ((SparseArray) this.f11604l.f11688a).clear();
            }
        }
        return j10;
    }
}
