package p237L3;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.media3.exoplayer.C9229f;
import androidx.media3.exoplayer.drm.InterfaceC9207f;
import androidx.media3.exoplayer.drm.InterfaceC9211j;
import androidx.media3.exoplayer.drm.InterfaceC9212k;
import com.apple.android.music.library3.librarypin.C13019q;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.source.hls.HlsMediaChunk;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import p000A.C0004e;
import p020Ak.C0201s;
import p047C3.C0497K;
import p047C3.C0506U;
import p047C3.C0507V;
import p047C3.C0519d0;
import p047C3.C0550x;
import p112F3.C1239A;
import p112F3.C1255m;
import p112F3.C1256n;
import p112F3.C1265w;
import p112F3.InterfaceC1248f;
import p118F9.C1357c;
import p195J3.C2456G;
import p195J3.C2491c;
import p196J4.RunnableC2763p4;
import p256M3.C3600b;
import p256M3.C3602d;
import p256M3.C3611m;
import p360R3.C4964H;
import p360R3.C4965I;
import p360R3.C4975T;
import p360R3.C4979b;
import p360R3.C4994q;
import p360R3.C4997t;
import p360R3.C5002y;
import p360R3.InterfaceC4967K;
import p360R3.InterfaceC4999v;
import p360R3.InterfaceC5003z;
import p371Re.C5173M;
import p381S3.AbstractC5728b;
import p381S3.InterfaceC5731e;
import p422U3.InterfaceC6600q;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p441V3.C7034h;
import p441V3.C7036j;
import p441V3.InterfaceC7028b;
import p441V3.InterfaceC7035i;
import p461W3.ExecutorC7398a;
import p521Z3.C8198l;
import p521Z3.InterfaceC8176F;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8202p;
import p727k4.C19673a;
import p727k4.C19674b;
import p773n4.C20742g;
import p773n4.C20747l;
import p987z3.C25700A;
import p987z3.C25713N;
import p987z3.C25737p;
import p987z3.C25739r;
import p987z3.C25747z;
import p987z3.InterfaceC25734m;

/* JADX INFO: renamed from: L3.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3454m implements C7036j.a<AbstractC5728b>, C7036j.e, InterfaceC4967K, InterfaceC8202p, C4965I.c {

    /* JADX INFO: renamed from: C0 */
    public static final Set<Integer> f11613C0 = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));

    /* JADX INFO: renamed from: A0 */
    public C25737p f11614A0;

    /* JADX INFO: renamed from: B0 */
    public C3448g f11615B0;

    /* JADX INFO: renamed from: H */
    public final C3447f.b f11616H;

    /* JADX INFO: renamed from: L */
    public final ArrayList<C3448g> f11617L;

    /* JADX INFO: renamed from: M */
    public final List<C3448g> f11618M;

    /* JADX INFO: renamed from: Q */
    public final RunnableC3452k f11619Q;

    /* JADX INFO: renamed from: T */
    public final RunnableC2763p4 f11620T;

    /* JADX INFO: renamed from: U */
    public final Handler f11621U;

    /* JADX INFO: renamed from: V */
    public final ArrayList<C3451j> f11622V;

    /* JADX INFO: renamed from: W */
    public final Map<String, C25737p> f11623W;

    /* JADX INFO: renamed from: X */
    public AbstractC5728b f11624X;

    /* JADX INFO: renamed from: Y */
    public b[] f11625Y;

    /* JADX INFO: renamed from: Z */
    public int[] f11626Z;

    /* JADX INFO: renamed from: a */
    public final String f11627a;

    /* JADX INFO: renamed from: a0 */
    public final HashSet f11628a0;

    /* JADX INFO: renamed from: b */
    public final int f11629b;

    /* JADX INFO: renamed from: b0 */
    public final SparseIntArray f11630b0;

    /* JADX INFO: renamed from: c */
    public final C3450i.a f11631c;

    /* JADX INFO: renamed from: c0 */
    public a f11632c0;

    /* JADX INFO: renamed from: d */
    public final C3447f f11633d;

    /* JADX INFO: renamed from: d0 */
    public int f11634d0;

    /* JADX INFO: renamed from: e */
    public final InterfaceC7028b f11635e;

    /* JADX INFO: renamed from: e0 */
    public int f11636e0;

    /* JADX INFO: renamed from: f */
    public final C25739r f11637f;

    /* JADX INFO: renamed from: f0 */
    public boolean f11638f0;

    /* JADX INFO: renamed from: g */
    public final List<C25739r> f11639g;

    /* JADX INFO: renamed from: g0 */
    public boolean f11640g0;

    /* JADX INFO: renamed from: h */
    public final InterfaceC9212k f11641h;

    /* JADX INFO: renamed from: h0 */
    public int f11642h0;

    /* JADX INFO: renamed from: i0 */
    public C25739r f11643i0;

    /* JADX INFO: renamed from: j */
    public final InterfaceC9211j.a f11644j;

    /* JADX INFO: renamed from: j0 */
    public C25739r f11645j0;

    /* JADX INFO: renamed from: k */
    public final C7034h f11646k;

    /* JADX INFO: renamed from: k0 */
    public boolean f11647k0;

    /* JADX INFO: renamed from: l */
    public final C7036j f11648l;

    /* JADX INFO: renamed from: l0 */
    public C4975T f11649l0;

    /* JADX INFO: renamed from: m0 */
    public Set<C25713N> f11650m0;

    /* JADX INFO: renamed from: n0 */
    public int[] f11651n0;

    /* JADX INFO: renamed from: o0 */
    public int f11652o0;

    /* JADX INFO: renamed from: p0 */
    public boolean f11653p0;

    /* JADX INFO: renamed from: q0 */
    public boolean[] f11654q0;

    /* JADX INFO: renamed from: r0 */
    public boolean[] f11655r0;

    /* JADX INFO: renamed from: s0 */
    public long f11656s0;

    /* JADX INFO: renamed from: t0 */
    public long f11657t0;

    /* JADX INFO: renamed from: u0 */
    public boolean f11658u0;

    /* JADX INFO: renamed from: v0 */
    public boolean f11659v0;

    /* JADX INFO: renamed from: w0 */
    public boolean f11660w0;

    /* JADX INFO: renamed from: x */
    public final InterfaceC5003z.a f11661x;

    /* JADX INFO: renamed from: x0 */
    public long f11662x0;

    /* JADX INFO: renamed from: y */
    public final int f11663y;

    /* JADX INFO: renamed from: y0 */
    public boolean f11664y0;

    /* JADX INFO: renamed from: z0 */
    public long f11665z0;

    /* JADX INFO: renamed from: L3.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC8183M {

        /* JADX INFO: renamed from: f */
        public static final C25739r f11666f;

        /* JADX INFO: renamed from: g */
        public static final C25739r f11667g;

        /* JADX INFO: renamed from: a */
        public final InterfaceC8183M f11668a;

        /* JADX INFO: renamed from: b */
        public final C25739r f11669b;

        /* JADX INFO: renamed from: c */
        public C25739r f11670c;

        /* JADX INFO: renamed from: d */
        public byte[] f11671d;

        /* JADX INFO: renamed from: e */
        public int f11672e;

        static {
            C25739r.a aVar = new C25739r.a();
            aVar.f88893n = C25700A.m32069n(MimeTypes.APPLICATION_ID3);
            f11666f = new C25739r(aVar);
            C25739r.a aVar2 = new C25739r.a();
            aVar2.f88893n = C25700A.m32069n(MimeTypes.APPLICATION_EMSG);
            f11667g = new C25739r(aVar2);
        }

        public a(InterfaceC8183M interfaceC8183M, int i10) {
            this.f11668a = interfaceC8183M;
            if (i10 == 1) {
                this.f11669b = f11666f;
            } else {
                if (i10 != 3) {
                    throw new IllegalArgumentException(C1357c.m2282a(i10, "Unknown metadataType: "));
                }
                this.f11669b = f11667g;
            }
            this.f11671d = new byte[0];
            this.f11672e = 0;
        }

        @Override // p521Z3.InterfaceC8183M
        /* JADX INFO: renamed from: c */
        public final int mo5382c(InterfaceC25734m interfaceC25734m, int i10, boolean z10) throws IOException {
            int i11 = this.f11672e + i10;
            byte[] bArr = this.f11671d;
            if (bArr.length < i11) {
                this.f11671d = Arrays.copyOf(bArr, (i11 / 2) + i11);
            }
            int i12 = interfaceC25734m.read(this.f11671d, this.f11672e, i10);
            if (i12 != -1) {
                this.f11672e += i12;
                return i12;
            }
            if (z10) {
                return -1;
            }
            throw new EOFException();
        }

        @Override // p521Z3.InterfaceC8183M
        /* JADX INFO: renamed from: d */
        public final void mo5383d(C0497K c0497k, int i10, int i11) {
            int i12 = this.f11672e + i10;
            byte[] bArr = this.f11671d;
            if (bArr.length < i12) {
                this.f11671d = Arrays.copyOf(bArr, (i12 / 2) + i12);
            }
            c0497k.m892k(this.f11671d, this.f11672e, i10);
            this.f11672e += i10;
        }

        @Override // p521Z3.InterfaceC8183M
        /* JADX INFO: renamed from: e */
        public final void mo5384e(long j10, int i10, int i11, int i12, InterfaceC8183M.a aVar) {
            this.f11670c.getClass();
            int i13 = this.f11672e - i12;
            C0497K c0497k = new C0497K(Arrays.copyOfRange(this.f11671d, i13 - i11, i13));
            byte[] bArr = this.f11671d;
            System.arraycopy(bArr, i13, bArr, 0, i12);
            this.f11672e = i12;
            String str = this.f11670c.f88847o;
            C25739r c25739r = this.f11669b;
            if (!Objects.equals(str, c25739r.f88847o)) {
                if (!MimeTypes.APPLICATION_EMSG.equals(this.f11670c.f88847o)) {
                    C0550x.m1062g("Ignoring sample for unsupported format: " + this.f11670c.f88847o);
                    return;
                }
                C19673a c19673aM26252h1 = C19674b.m26252h1(c0497k);
                C25739r wrappedMetadataFormat = c19673aM26252h1.getWrappedMetadataFormat();
                String str2 = c25739r.f88847o;
                if (wrappedMetadataFormat == null || !Objects.equals(str2, wrappedMetadataFormat.f88847o)) {
                    C0550x.m1062g("Ignoring EMSG. Expected it to contain wrapped " + str2 + " but actual wrapped format: " + c19673aM26252h1.getWrappedMetadataFormat());
                    return;
                }
                byte[] wrappedMetadataBytes = c19673aM26252h1.getWrappedMetadataBytes();
                wrappedMetadataBytes.getClass();
                c0497k = new C0497K(wrappedMetadataBytes);
            }
            int iM885a = c0497k.m885a();
            InterfaceC8183M interfaceC8183M = this.f11668a;
            interfaceC8183M.mo7219b(iM885a, c0497k);
            interfaceC8183M.mo5384e(j10, i10, iM885a, 0, aVar);
        }

        @Override // p521Z3.InterfaceC8183M
        /* JADX INFO: renamed from: f */
        public final void mo5385f(C25739r c25739r) {
            this.f11670c = c25739r;
            this.f11668a.mo5385f(this.f11669b);
        }
    }

    /* JADX INFO: renamed from: L3.m$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends C4965I {

        /* JADX INFO: renamed from: J */
        public final Map<String, C25737p> f11673J;

        /* JADX INFO: renamed from: K */
        public C25737p f11674K;

        public b() {
            throw null;
        }

        public b(InterfaceC7028b interfaceC7028b, InterfaceC9212k interfaceC9212k, InterfaceC9211j.a aVar, Map map) {
            super(interfaceC7028b, interfaceC9212k, aVar);
            this.f11673J = map;
        }

        @Override // p360R3.C4965I
        /* JADX INFO: renamed from: n */
        public final C25739r mo5386n(C25739r c25739r) {
            C25737p c25737p;
            C25737p c25737p2 = this.f11674K;
            if (c25737p2 == null) {
                c25737p2 = c25739r.f88851s;
            }
            if (c25737p2 != null && (c25737p = this.f11673J.get(c25737p2.f88753c)) != null) {
                c25737p2 = c25737p;
            }
            C25747z c25747z = c25739r.f88844l;
            C25747z c25747z2 = null;
            if (c25747z == null) {
                c25747z = c25747z2;
            } else {
                C25747z.a[] aVarArr = c25747z.f89172a;
                int length = aVarArr.length;
                int i10 = 0;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        i11 = -1;
                        break;
                    }
                    C25747z.a aVar = aVarArr[i11];
                    if ((aVar instanceof C20747l) && HlsMediaChunk.PRIV_TIMESTAMP_FRAME_OWNER.equals(((C20747l) aVar).f67374b)) {
                        break;
                    }
                    i11++;
                }
                if (i11 != -1) {
                    if (length != 1) {
                        C25747z.a[] aVarArr2 = new C25747z.a[length - 1];
                        while (i10 < length) {
                            if (i10 != i11) {
                                aVarArr2[i10 < i11 ? i10 : i10 - 1] = aVarArr[i10];
                            }
                            i10++;
                        }
                        c25747z2 = new C25747z(aVarArr2);
                    }
                    c25747z = c25747z2;
                }
            }
            C25739r.a aVarM32155a = c25739r.m32155a();
            if (c25737p2 != c25739r.f88851s || c25747z != c25739r.f88844l) {
                aVarM32155a.f88897r = c25737p2;
                aVarM32155a.f88890k = c25747z;
            }
            return super.mo5386n(new C25739r(aVarM32155a));
        }
    }

    /* JADX WARN: Type inference failed for: r5v19, types: [L3.k] */
    public C3454m(String str, int i10, C3450i.a aVar, C3447f c3447f, Map map, InterfaceC7028b interfaceC7028b, long j10, C25739r c25739r, List list, InterfaceC9212k interfaceC9212k, InterfaceC9211j.a aVar2, C7034h c7034h, InterfaceC5003z.a aVar3, int i11, ExecutorC7398a executorC7398a) {
        StringBuilder sbM3869c = C2456G.m3869c("HlsSampleStreamWrapper() uid: ", i10, str, " trackType: ", " positionUs: ");
        sbM3869c.append(j10);
        C0550x.m1057b(sbM3869c.toString());
        this.f11627a = str;
        this.f11629b = i10;
        this.f11631c = aVar;
        this.f11633d = c3447f;
        this.f11623W = map;
        this.f11635e = interfaceC7028b;
        this.f11637f = c25739r;
        this.f11639g = list;
        this.f11641h = interfaceC9212k;
        this.f11644j = aVar2;
        this.f11646k = c7034h;
        this.f11661x = aVar3;
        this.f11663y = i11;
        this.f11648l = executorC7398a != null ? new C7036j(executorC7398a) : new C7036j("Loader:HlsSampleStreamWrapper");
        C3447f.b bVar = new C3447f.b();
        bVar.f11541a = null;
        bVar.f11542b = false;
        bVar.f11543c = null;
        this.f11616H = bVar;
        this.f11626Z = new int[0];
        Set<Integer> set = f11613C0;
        this.f11628a0 = new HashSet(set.size());
        this.f11630b0 = new SparseIntArray(set.size());
        this.f11625Y = new b[0];
        this.f11655r0 = new boolean[0];
        this.f11654q0 = new boolean[0];
        ArrayList<C3448g> arrayList = new ArrayList<>();
        this.f11617L = arrayList;
        this.f11618M = Collections.unmodifiableList(arrayList);
        this.f11622V = new ArrayList<>();
        this.f11619Q = new Runnable() { // from class: L3.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f11611a.m5377u();
            }
        };
        this.f11620T = new RunnableC2763p4(this, 1);
        this.f11621U = C0519d0.m1002p(null);
        this.f11656s0 = j10;
        this.f11657t0 = j10;
        this.f11662x0 = Long.MIN_VALUE;
    }

    /* JADX INFO: renamed from: n */
    public static C8198l m5362n(int i10, int i11) {
        C0550x.m1062g("Unmapped track with id " + i10 + " of type " + i11);
        return new C8198l();
    }

    /* JADX INFO: renamed from: p */
    public static C25739r m5363p(C25739r c25739r, C25739r c25739r2, boolean z10) {
        String strM32059d;
        String strM1007u;
        if (c25739r == null) {
            return c25739r2;
        }
        String str = c25739r2.f88847o;
        int iM32063h = C25700A.m32063h(str);
        String str2 = c25739r.f88843k;
        if (C0519d0.m1006t(iM32063h, str2) == 1) {
            strM1007u = C0519d0.m1007u(str2, iM32063h);
            strM32059d = C25700A.m32059d(strM1007u);
        } else {
            String strM32057b = C25700A.m32057b(str2, str);
            strM32059d = str;
            strM1007u = strM32057b;
        }
        C25739r.a aVarM32155a = c25739r2.m32155a();
        aVarM32155a.f88880a = c25739r.f88833a;
        aVarM32155a.f88881b = c25739r.f88834b;
        aVarM32155a.f88882c = AbstractC6765E.m9125y(c25739r.f88835c);
        aVarM32155a.f88883d = c25739r.f88836d;
        aVarM32155a.f88884e = c25739r.f88837e;
        aVarM32155a.f88885f = c25739r.f88838f;
        aVarM32155a.f88887h = z10 ? c25739r.f88840h : -1;
        aVarM32155a.f88888i = z10 ? c25739r.f88841i : -1;
        aVarM32155a.f88889j = strM1007u;
        if (iM32063h == 2) {
            aVarM32155a.f88900u = c25739r.f88854v;
            aVarM32155a.f88901v = c25739r.f88855w;
            aVarM32155a.f88904y = c25739r.f88858z;
            aVarM32155a.f88875Q = c25739r.f88827R;
            aVarM32155a.f88877S = c25739r.f88829T;
            aVarM32155a.f88876R = c25739r.f88828S;
            aVarM32155a.f88874P = c25739r.f88826Q;
            aVarM32155a.f88879U = c25739r.f88831V;
        }
        if (strM32059d != null) {
            aVarM32155a.f88893n = C25700A.m32069n(strM32059d);
        }
        int i10 = c25739r.f88816G;
        if (i10 != -1 && iM32063h == 1) {
            aVarM32155a.f88864F = i10;
        }
        C25747z c25747zM32177b = c25739r.f88844l;
        if (c25747zM32177b != null) {
            C25747z c25747z = c25739r2.f88844l;
            if (c25747z != null) {
                c25747zM32177b = c25747z.m32177b(c25747zM32177b);
            }
            aVarM32155a.f88890k = c25747zM32177b;
        }
        String str3 = c25739r.f88830U;
        if (str3 != null) {
            aVarM32155a.f88878T = str3;
        }
        return new C25739r(aVarM32155a);
    }

    /* JADX INFO: renamed from: s */
    public static int m5364s(int i10) {
        if (i10 == 1) {
            return 2;
        }
        if (i10 != 2) {
            return i10 != 3 ? 0 : 1;
        }
        return 3;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:107:0x0211  */
    /* JADX WARN: Code duplicated, block: B:108:0x021a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0220  */
    /* JADX WARN: Code duplicated, block: B:112:0x0224  */
    /* JADX WARN: Code duplicated, block: B:113:0x022a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x022c  */
    /* JADX WARN: Code duplicated, block: B:117:0x0236  */
    /* JADX WARN: Code duplicated, block: B:118:0x024c A[PHI: r1
      0x024c: PHI (r1v19 L3.f$e) = (r1v18 L3.f$e), (r1v26 L3.f$e) binds: [B:109:0x021e, B:117:0x0236] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:122:0x025d  */
    /* JADX WARN: Code duplicated, block: B:127:0x026a  */
    /* JADX WARN: Code duplicated, block: B:131:0x0276  */
    /* JADX WARN: Code duplicated, block: B:133:0x027a  */
    /* JADX WARN: Code duplicated, block: B:135:0x027d  */
    /* JADX WARN: Code duplicated, block: B:139:0x028e  */
    /* JADX WARN: Code duplicated, block: B:141:0x0294  */
    /* JADX WARN: Code duplicated, block: B:143:0x029b  */
    /* JADX WARN: Code duplicated, block: B:148:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:149:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:152:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:154:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:156:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:159:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:161:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:166:0x02ce A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:168:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:170:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:171:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:173:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:174:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:177:0x030f  */
    /* JADX WARN: Code duplicated, block: B:178:0x0311  */
    /* JADX WARN: Code duplicated, block: B:181:0x0320 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:185:0x0328  */
    /* JADX WARN: Code duplicated, block: B:188:0x0351  */
    /* JADX WARN: Code duplicated, block: B:189:0x0354  */
    /* JADX WARN: Code duplicated, block: B:191:0x0358  */
    /* JADX WARN: Code duplicated, block: B:192:0x0362  */
    /* JADX WARN: Code duplicated, block: B:195:0x0367  */
    /* JADX WARN: Code duplicated, block: B:196:0x0372  */
    /* JADX WARN: Code duplicated, block: B:199:0x0378 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:200:0x037a  */
    /* JADX WARN: Code duplicated, block: B:201:0x037c  */
    /* JADX WARN: Code duplicated, block: B:203:0x037f  */
    /* JADX WARN: Code duplicated, block: B:205:0x038b  */
    /* JADX WARN: Code duplicated, block: B:208:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:209:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:211:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:214:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:216:0x03d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:224:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:227:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:230:0x0401  */
    /* JADX WARN: Code duplicated, block: B:232:0x0404 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:238:0x0413  */
    /* JADX WARN: Code duplicated, block: B:241:0x0420  */
    /* JADX WARN: Code duplicated, block: B:244:0x0446  */
    /* JADX WARN: Code duplicated, block: B:248:0x0488  */
    /* JADX WARN: Code duplicated, block: B:250:0x0490 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:251:0x0492 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:252:0x0494  */
    /* JADX WARN: Code duplicated, block: B:254:0x04a0 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:257:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:260:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:262:0x04be  */
    /* JADX WARN: Code duplicated, block: B:263:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:266:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:270:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:273:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:274:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:280:0x051c A[LOOP:2: B:279:0x051a->B:280:0x051c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:283:0x053d  */
    /* JADX WARN: Code duplicated, block: B:285:0x054b  */
    /* JADX WARN: Code duplicated, block: B:286:0x054f  */
    /* JADX WARN: Code duplicated, block: B:297:0x04ff A[EDGE_INSN: B:297:0x04ff->B:278:0x04ff BREAK  A[LOOP:1: B:269:0x04da->B:277:0x04fa], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x04fa A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0115  */
    /* JADX WARN: Code duplicated, block: B:71:0x0127  */
    /* JADX WARN: Code duplicated, block: B:72:0x012a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0147  */
    /* JADX WARN: Code duplicated, block: B:77:0x014a  */
    /* JADX WARN: Code duplicated, block: B:80:0x015c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0162  */
    /* JADX WARN: Code duplicated, block: B:83:0x0173  */
    /* JADX WARN: Code duplicated, block: B:84:0x0178  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:88:0x01aa A[ADDED_TO_REGION] */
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
    @Override // p360R3.InterfaceC4967K
    /* JADX INFO: renamed from: a */
    public final boolean mo5351a(C9229f c9229f) {
        long jMax;
        List<C3448g> list;
        boolean z10;
        long j10;
        long j11;
        long j12;
        long j13;
        boolean z11;
        long jMax2;
        long j14;
        long j15;
        long jMax3;
        long j16;
        int i10;
        C3448g c3448g;
        int selectedIndexInTrackGroup;
        boolean z12;
        C3611m[] c3611mArr;
        Uri uriM5624c;
        C3600b c3600b;
        C3602d c3602dM5584g;
        long j17;
        long j18;
        long jLongValue;
        int iIntValue;
        C3447f.e eVarM5338f;
        long j19;
        C3447f.e eVarM5338f2;
        C3602d.f fVar;
        C3602d.e eVar;
        Uri uriM939d;
        C3447f.a aVarM5344g;
        String str;
        Uri uriM939d2;
        C3447f.a aVarM5344g2;
        boolean z13;
        boolean z14;
        boolean z15;
        long j20;
        boolean z16;
        boolean z17;
        C25739r c25739r;
        C0201s c0201s;
        byte[] bArr;
        byte[] bArr2;
        boolean z18;
        Map map;
        String str2;
        int i11;
        boolean z19;
        byte[] bArrM16762j;
        InterfaceC1248f interfaceC1248f;
        InterfaceC1248f c3442a;
        C3602d.e eVar2;
        C1256n c1256n;
        InterfaceC1248f interfaceC1248f2;
        boolean z20;
        int i12;
        C20742g c20742g;
        InterfaceC3449h interfaceC3449h;
        C0497K c0497k;
        SparseArray sparseArray;
        C0506U c0506u;
        C1256n c1256n2;
        boolean z21;
        boolean z22;
        InterfaceC3449h interfaceC3449h2;
        boolean z23;
        byte[] bArrM16762j2;
        InterfaceC1248f c3442a2;
        String str3;
        AbstractC6765E abstractC6765E;
        boolean z24;
        AbstractC5728b abstractC5728b;
        Uri uri;
        C3448g c3448g2;
        ArrayList<C3448g> arrayList;
        AbstractC6765E.a aVar;
        int i13;
        b[] bVarArr;
        int length;
        int i14;
        b bVar;
        int i15;
        int size;
        long j21;
        long j22;
        boolean z25 = true;
        if (!this.f11660w0) {
            C7036j c7036j = this.f11648l;
            if (!c7036j.m9537b()) {
                if (c7036j.f23726c != null) {
                    return false;
                }
                boolean zM5376t = m5376t();
                long j23 = C16311C.TIME_UNSET;
                if (zM5376t) {
                    List<C3448g> list2 = Collections.EMPTY_LIST;
                    long j24 = this.f11657t0;
                    for (b bVar2 : this.f11625Y) {
                        bVar2.f16835t = this.f11657t0;
                    }
                    z10 = true;
                    list = list2;
                    j10 = -9223372036854775807L;
                    j11 = j24;
                    j12 = j11;
                } else {
                    C3448g c3448gM5375r = m5375r();
                    boolean z26 = c3448gM5375r.f11559H;
                    long j25 = c3448gM5375r.f19355g;
                    if (z26 && c3448gM5375r.m5348c()) {
                        long j26 = c3448gM5375r.f11562K;
                        jMax = j26 != C16311C.TIME_UNSET ? j25 + j26 : -9223372036854775807L;
                    } else {
                        jMax = Math.max(this.f11656s0, j25);
                    }
                    long jMax4 = this.f11656s0;
                    boolean z27 = this.f11638f0;
                    list = this.f11618M;
                    if (z27) {
                        b[] bVarArr2 = this.f11625Y;
                        int length2 = bVarArr2.length;
                        int i16 = 0;
                        while (i16 < length2) {
                            b bVar3 = bVarArr2[i16];
                            synchronized (bVar3) {
                                j13 = j23;
                                z11 = z25;
                                jMax2 = Math.max(bVar3.f16837v, bVar3.m7239o(bVar3.f16834s));
                            }
                            jMax4 = Math.max(jMax4, jMax2);
                            i16++;
                            j23 = j13;
                            z25 = z11;
                        }
                    }
                    z10 = z25;
                    j10 = j23;
                    j11 = jMax;
                    j12 = jMax4;
                }
                C3447f.b bVar4 = this.f11616H;
                bVar4.f11541a = null;
                bVar4.f11542b = false;
                bVar4.f11543c = null;
                boolean z28 = (this.f11640g0 || !list.isEmpty()) ? z10 : false;
                C3447f c3447f = this.f11633d;
                c3447f.getClass();
                C3448g c3448g3 = list.isEmpty() ? null : (C3448g) C5173M.m7511d(list);
                int iM32106b = c3448g3 == null ? -1 : c3447f.f11528h.m32106b(c3448g3.f19352d);
                long j27 = c9229f.f32461a;
                long jMax5 = j11 - j27;
                long j28 = c3447f.f11539s;
                long j29 = j28 != j10 ? j28 - j27 : j10;
                if (c3448g3 != null && !c3447f.f11537q) {
                    j14 = j29;
                    long j30 = c3448g3.f19356h - c3448g3.f19355g;
                    j15 = j27;
                    jMax5 = Math.max(0L, jMax5 - j30);
                    if (j14 != j10) {
                        jMax3 = Math.max(0L, j14 - j30);
                    }
                    InterfaceC5731e[] interfaceC5731eArrM5340b = c3447f.m5340b(c3448g3, j11);
                    if (iM32106b != -1) {
                        InterfaceC6600q interfaceC6600q = c3447f.f11538r;
                        j16 = j11;
                        boolean z29 = interfaceC6600q.mo8920a(interfaceC6600q.indexOf(iM32106b), SystemClock.elapsedRealtime()) ? z10 : false;
                        boolean z30 = z29;
                        i10 = iM32106b;
                        c3448g = c3448g3;
                        c3447f.f11538r.mo5345b(j15, jMax5, jMax3, list, interfaceC5731eArrM5340b);
                        selectedIndexInTrackGroup = c3447f.f11538r.getSelectedIndexInTrackGroup();
                        if (i10 != selectedIndexInTrackGroup) {
                            z12 = z10;
                        } else {
                            z12 = false;
                        }
                        c3611mArr = c3447f.f11525e;
                        uriM5624c = c3611mArr[selectedIndexInTrackGroup].m5624c();
                        c3600b = c3447f.f11527g;
                        if (c3600b.m5590n(uriM5624c)) {
                            c3602dM5584g = c3600b.m5584g(uriM5624c, z10);
                            c3602dM5584g.getClass();
                            c3447f.f11537q = c3602dM5584g.f12279c;
                            if (c3602dM5584g.f12169o) {
                                j17 = j10;
                            } else {
                                j17 = (c3602dM5584g.f12162h + c3602dM5584g.f12175u) - c3600b.f12125U;
                            }
                            c3447f.f11539s = j17;
                            j18 = c3602dM5584g.f12162h - c3600b.f12125U;
                            Pair<Long, Integer> pairM5343e = c3447f.m5343e(c3448g, z12, c3602dM5584g, j18, j16);
                            jLongValue = ((Long) pairM5343e.first).longValue();
                            iIntValue = ((Integer) pairM5343e.second).intValue();
                            if (z12 && !z30 && c3448g != null && (jLongValue < c3602dM5584g.f12165k || ((eVarM5338f = C3447f.m5338f(c3602dM5584g, jLongValue, iIntValue)) != null && j18 + eVarM5338f.f11547a.f12235e < j12))) {
                                Uri uriM5624c2 = c3611mArr[i10].m5624c();
                                C3602d c3602dM5584g2 = c3600b.m5584g(uriM5624c2, true);
                                c3602dM5584g2.getClass();
                                j18 = c3602dM5584g2.f12162h - c3600b.f12125U;
                                Pair<Long, Integer> pairM5343e2 = c3447f.m5343e(c3448g, false, c3602dM5584g2, j18, j16);
                                long jLongValue2 = ((Long) pairM5343e2.first).longValue();
                                iIntValue = ((Integer) pairM5343e2.second).intValue();
                                uriM5624c = uriM5624c2;
                                jLongValue = jLongValue2;
                                c3602dM5584g = c3602dM5584g2;
                                selectedIndexInTrackGroup = i10;
                            }
                            if (selectedIndexInTrackGroup != i10 && i10 != -1) {
                                c3600b.m5582b(c3611mArr[i10].m5624c());
                            }
                            j19 = c3602dM5584g.f12165k;
                            if (jLongValue < j19) {
                                c3447f.f11534n = new C4979b();
                            } else {
                                eVarM5338f2 = C3447f.m5338f(c3602dM5584g, jLongValue, iIntValue);
                                if (eVarM5338f2 != null) {
                                    r20.f11536p = null;
                                    SystemClock.elapsedRealtime();
                                    fVar = eVarM5338f2.f11547a;
                                    eVar = fVar.f12232b;
                                    if (eVar != null || (str3 = eVar.f12237g) == null) {
                                        uriM939d = null;
                                    } else {
                                        uriM939d = C0507V.m939d(c3602dM5584g.f12277a, str3);
                                    }
                                    aVarM5344g = r20.m5344g(uriM939d, selectedIndexInTrackGroup, true);
                                    bVar4.f11541a = aVarM5344g;
                                    if (aVarM5344g == null) {
                                        str = fVar.f12237g;
                                        if (str == null) {
                                            uriM939d2 = null;
                                        } else {
                                            uriM939d2 = C0507V.m939d(c3602dM5584g.f12277a, str);
                                        }
                                        aVarM5344g2 = r20.m5344g(uriM939d2, selectedIndexInTrackGroup, false);
                                        bVar4.f11541a = aVarM5344g2;
                                        if (aVarM5344g2 == null) {
                                            z13 = fVar instanceof C3602d.c;
                                            z14 = c3602dM5584g.f12279c;
                                            if (z13) {
                                                z15 = z14;
                                            } else if (!((C3602d.c) fVar).f12224x || (eVarM5338f2.f11549c == 0 && z14)) {
                                                z15 = true;
                                            } else {
                                                z15 = false;
                                            }
                                            j20 = fVar.f12235e;
                                            if (c3448g == 0) {
                                                AtomicInteger atomicInteger = C3448g.f11551M;
                                            } else {
                                                if (uriM5624c.equals(c3448g.f11566m) || !c3448g.f11559H) {
                                                    z16 = z15 || j18 + j20 < j16;
                                                }
                                                z17 = eVarM5338f2.f11550d;
                                                if (z16 || !z17) {
                                                    c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                                    int selectionReason = r20.f11538r.getSelectionReason();
                                                    Object selectionData = r20.f11538r.getSelectionData();
                                                    boolean z31 = r20.f11532l;
                                                    c0201s = r20.f11530j;
                                                    if (uriM939d2 == null) {
                                                        c0201s.getClass();
                                                        bArr = null;
                                                    } else {
                                                        bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                                    }
                                                    if (uriM939d == null) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                                    }
                                                    AtomicInteger atomicInteger2 = C3448g.f11551M;
                                                    if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                        z18 = true;
                                                    } else {
                                                        z18 = false;
                                                    }
                                                    map = Collections.EMPTY_MAP;
                                                    str2 = c3602dM5584g.f12277a;
                                                    boolean z32 = z18;
                                                    Uri uriM939d3 = C0507V.m939d(str2, fVar.f12231a);
                                                    if (!z17 || z32) {
                                                        i11 = 8;
                                                    } else {
                                                        i11 = 0;
                                                    }
                                                    C1255m.m2207u(uriM939d3, "The uri must be set.");
                                                    C1256n c1256n3 = new C1256n(uriM939d3, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                                    if (bArr != null) {
                                                        z19 = true;
                                                    } else {
                                                        z19 = false;
                                                    }
                                                    if (z19) {
                                                        String str4 = fVar.f12238h;
                                                        str4.getClass();
                                                        bArrM16762j = C13019q.m16762j(str4);
                                                    } else {
                                                        bArrM16762j = null;
                                                    }
                                                    interfaceC1248f = r20.f11522b;
                                                    if (bArr != null) {
                                                        bArrM16762j.getClass();
                                                        c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                                    } else {
                                                        c3442a = interfaceC1248f;
                                                    }
                                                    eVar2 = fVar.f12232b;
                                                    if (eVar2 != null) {
                                                        if (bArr2 != null) {
                                                            z23 = true;
                                                        } else {
                                                            z23 = false;
                                                        }
                                                        if (z23) {
                                                            String str5 = eVar2.f12238h;
                                                            str5.getClass();
                                                            bArrM16762j2 = C13019q.m16762j(str5);
                                                        } else {
                                                            bArrM16762j2 = null;
                                                        }
                                                        boolean z33 = z23;
                                                        Uri uriM939d4 = C0507V.m939d(str2, eVar2.f12231a);
                                                        C1255m.m2207u(uriM939d4, "The uri must be set.");
                                                        C1256n c1256n4 = new C1256n(uriM939d4, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                        if (bArr2 != null) {
                                                            bArrM16762j2.getClass();
                                                            c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                        } else {
                                                            c3442a2 = interfaceC1248f;
                                                        }
                                                        z20 = z33;
                                                        interfaceC1248f2 = c3442a2;
                                                        c1256n = c1256n4;
                                                    } else {
                                                        c1256n = null;
                                                        interfaceC1248f2 = null;
                                                        z20 = false;
                                                    }
                                                    long j31 = j18 + j20;
                                                    long j32 = j31 + fVar.f12233c;
                                                    i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                                    if (c3448g != 0) {
                                                        c1256n2 = c3448g.f11570q;
                                                        if (c1256n != c1256n2 || (c1256n != null && c1256n2 != null && c1256n.f3770a.equals(c1256n2.f3770a) && c1256n.f3775f == c1256n2.f3775f)) {
                                                            z21 = true;
                                                        } else {
                                                            z21 = false;
                                                        }
                                                        if (uriM5624c.equals(c3448g.f11566m) || !c3448g.f11559H) {
                                                            z22 = false;
                                                        } else {
                                                            z22 = true;
                                                        }
                                                        if (z21 || !z22 || c3448g.f11561J || c3448g.f11565l != i12) {
                                                            interfaceC3449h2 = null;
                                                        } else {
                                                            interfaceC3449h2 = c3448g.f11554C;
                                                        }
                                                        c20742g = c3448g.f11578y;
                                                        c0497k = c3448g.f11579z;
                                                        interfaceC3449h = interfaceC3449h2;
                                                    } else {
                                                        c20742g = new C20742g(null);
                                                        interfaceC3449h = null;
                                                        c0497k = new C0497K(10);
                                                    }
                                                    C20742g c20742g2 = c20742g;
                                                    boolean z34 = !z17;
                                                    sparseArray = (SparseArray) r20.f11524d.f11688a;
                                                    c0506u = (C0506U) sparseArray.get(i12);
                                                    if (c0506u == null) {
                                                        c0506u = new C0506U(9223372036854775806L);
                                                        sparseArray.put(i12, c0506u);
                                                    }
                                                    bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n3, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason, selectionData, j31, j32, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z34, i12, fVar.f12241l, z31, c0506u, fVar.f12236f, interfaceC3449h, c20742g2, c0497k, z16, z15, r20.f11531k);
                                                }
                                            }
                                            z17 = eVarM5338f2.f11550d;
                                            if (z16) {
                                                c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                                int selectionReason2 = r20.f11538r.getSelectionReason();
                                                Object selectionData2 = r20.f11538r.getSelectionData();
                                                boolean z35 = r20.f11532l;
                                                c0201s = r20.f11530j;
                                                if (uriM939d2 == null) {
                                                    c0201s.getClass();
                                                    bArr = null;
                                                } else {
                                                    bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                                }
                                                if (uriM939d == null) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                                }
                                                AtomicInteger atomicInteger3 = C3448g.f11551M;
                                                if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                    z18 = true;
                                                } else {
                                                    z18 = false;
                                                }
                                                map = Collections.EMPTY_MAP;
                                                str2 = c3602dM5584g.f12277a;
                                                boolean z36 = z18;
                                                Uri uriM939d5 = C0507V.m939d(str2, fVar.f12231a);
                                                if (z17) {
                                                    i11 = 8;
                                                } else {
                                                    i11 = 8;
                                                }
                                                C1255m.m2207u(uriM939d5, "The uri must be set.");
                                                C1256n c1256n5 = new C1256n(uriM939d5, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                                if (bArr != null) {
                                                    z19 = true;
                                                } else {
                                                    z19 = false;
                                                }
                                                if (z19) {
                                                    String str6 = fVar.f12238h;
                                                    str6.getClass();
                                                    bArrM16762j = C13019q.m16762j(str6);
                                                } else {
                                                    bArrM16762j = null;
                                                }
                                                interfaceC1248f = r20.f11522b;
                                                if (bArr != null) {
                                                    bArrM16762j.getClass();
                                                    c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                                } else {
                                                    c3442a = interfaceC1248f;
                                                }
                                                eVar2 = fVar.f12232b;
                                                if (eVar2 != null) {
                                                    if (bArr2 != null) {
                                                        z23 = true;
                                                    } else {
                                                        z23 = false;
                                                    }
                                                    if (z23) {
                                                        String str7 = eVar2.f12238h;
                                                        str7.getClass();
                                                        bArrM16762j2 = C13019q.m16762j(str7);
                                                    } else {
                                                        bArrM16762j2 = null;
                                                    }
                                                    boolean z37 = z23;
                                                    Uri uriM939d6 = C0507V.m939d(str2, eVar2.f12231a);
                                                    C1255m.m2207u(uriM939d6, "The uri must be set.");
                                                    C1256n c1256n6 = new C1256n(uriM939d6, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                    if (bArr2 != null) {
                                                        bArrM16762j2.getClass();
                                                        c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                    } else {
                                                        c3442a2 = interfaceC1248f;
                                                    }
                                                    z20 = z37;
                                                    interfaceC1248f2 = c3442a2;
                                                    c1256n = c1256n6;
                                                } else {
                                                    c1256n = null;
                                                    interfaceC1248f2 = null;
                                                    z20 = false;
                                                }
                                                long j33 = j18 + j20;
                                                long j34 = j33 + fVar.f12233c;
                                                i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                                if (c3448g != 0) {
                                                    c1256n2 = c3448g.f11570q;
                                                    if (c1256n != c1256n2) {
                                                        z21 = true;
                                                    } else {
                                                        z21 = true;
                                                    }
                                                    if (uriM5624c.equals(c3448g.f11566m)) {
                                                        z22 = false;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    if (z21) {
                                                        interfaceC3449h2 = null;
                                                    } else {
                                                        interfaceC3449h2 = null;
                                                    }
                                                    c20742g = c3448g.f11578y;
                                                    c0497k = c3448g.f11579z;
                                                    interfaceC3449h = interfaceC3449h2;
                                                } else {
                                                    c20742g = new C20742g(null);
                                                    interfaceC3449h = null;
                                                    c0497k = new C0497K(10);
                                                }
                                                C20742g c20742g3 = c20742g;
                                                boolean z38 = !z17;
                                                sparseArray = (SparseArray) r20.f11524d.f11688a;
                                                c0506u = (C0506U) sparseArray.get(i12);
                                                if (c0506u == null) {
                                                    c0506u = new C0506U(9223372036854775806L);
                                                    sparseArray.put(i12, c0506u);
                                                }
                                                bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n5, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason2, selectionData2, j33, j34, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z38, i12, fVar.f12241l, z35, c0506u, fVar.f12236f, interfaceC3449h, c20742g3, c0497k, z16, z15, r20.f11531k);
                                            } else {
                                                c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                                int selectionReason3 = r20.f11538r.getSelectionReason();
                                                Object selectionData3 = r20.f11538r.getSelectionData();
                                                boolean z39 = r20.f11532l;
                                                c0201s = r20.f11530j;
                                                if (uriM939d2 == null) {
                                                    c0201s.getClass();
                                                    bArr = null;
                                                } else {
                                                    bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                                }
                                                if (uriM939d == null) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                                }
                                                AtomicInteger atomicInteger4 = C3448g.f11551M;
                                                if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                    z18 = true;
                                                } else {
                                                    z18 = false;
                                                }
                                                map = Collections.EMPTY_MAP;
                                                str2 = c3602dM5584g.f12277a;
                                                boolean z310 = z18;
                                                Uri uriM939d7 = C0507V.m939d(str2, fVar.f12231a);
                                                if (z17) {
                                                    i11 = 8;
                                                } else {
                                                    i11 = 8;
                                                }
                                                C1255m.m2207u(uriM939d7, "The uri must be set.");
                                                C1256n c1256n7 = new C1256n(uriM939d7, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                                if (bArr != null) {
                                                    z19 = true;
                                                } else {
                                                    z19 = false;
                                                }
                                                if (z19) {
                                                    String str8 = fVar.f12238h;
                                                    str8.getClass();
                                                    bArrM16762j = C13019q.m16762j(str8);
                                                } else {
                                                    bArrM16762j = null;
                                                }
                                                interfaceC1248f = r20.f11522b;
                                                if (bArr != null) {
                                                    bArrM16762j.getClass();
                                                    c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                                } else {
                                                    c3442a = interfaceC1248f;
                                                }
                                                eVar2 = fVar.f12232b;
                                                if (eVar2 != null) {
                                                    if (bArr2 != null) {
                                                        z23 = true;
                                                    } else {
                                                        z23 = false;
                                                    }
                                                    if (z23) {
                                                        String str9 = eVar2.f12238h;
                                                        str9.getClass();
                                                        bArrM16762j2 = C13019q.m16762j(str9);
                                                    } else {
                                                        bArrM16762j2 = null;
                                                    }
                                                    boolean z311 = z23;
                                                    Uri uriM939d8 = C0507V.m939d(str2, eVar2.f12231a);
                                                    C1255m.m2207u(uriM939d8, "The uri must be set.");
                                                    C1256n c1256n8 = new C1256n(uriM939d8, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                    if (bArr2 != null) {
                                                        bArrM16762j2.getClass();
                                                        c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                    } else {
                                                        c3442a2 = interfaceC1248f;
                                                    }
                                                    z20 = z311;
                                                    interfaceC1248f2 = c3442a2;
                                                    c1256n = c1256n8;
                                                } else {
                                                    c1256n = null;
                                                    interfaceC1248f2 = null;
                                                    z20 = false;
                                                }
                                                long j35 = j18 + j20;
                                                long j36 = j35 + fVar.f12233c;
                                                i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                                if (c3448g != 0) {
                                                    c1256n2 = c3448g.f11570q;
                                                    if (c1256n != c1256n2) {
                                                        z21 = true;
                                                    } else {
                                                        z21 = true;
                                                    }
                                                    if (uriM5624c.equals(c3448g.f11566m)) {
                                                        z22 = false;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    if (z21) {
                                                        interfaceC3449h2 = null;
                                                    } else {
                                                        interfaceC3449h2 = null;
                                                    }
                                                    c20742g = c3448g.f11578y;
                                                    c0497k = c3448g.f11579z;
                                                    interfaceC3449h = interfaceC3449h2;
                                                } else {
                                                    c20742g = new C20742g(null);
                                                    interfaceC3449h = null;
                                                    c0497k = new C0497K(10);
                                                }
                                                C20742g c20742g4 = c20742g;
                                                boolean z312 = !z17;
                                                sparseArray = (SparseArray) r20.f11524d.f11688a;
                                                c0506u = (C0506U) sparseArray.get(i12);
                                                if (c0506u == null) {
                                                    c0506u = new C0506U(9223372036854775806L);
                                                    sparseArray.put(i12, c0506u);
                                                }
                                                bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n7, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason3, selectionData3, j35, j36, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z312, i12, fVar.f12241l, z39, c0506u, fVar.f12236f, interfaceC3449h, c20742g4, c0497k, z16, z15, r20.f11531k);
                                            }
                                        }
                                    }
                                } else if (c3602dM5584g.f12169o) {
                                    if (!z28) {
                                        abstractC6765E = c3602dM5584g.f12172r;
                                        if (abstractC6765E.isEmpty()) {
                                            eVarM5338f2 = new C3447f.e((C3602d.f) C5173M.m7511d(abstractC6765E), (j19 + ((long) abstractC6765E.size())) - 1, -1);
                                            r20.f11536p = null;
                                            SystemClock.elapsedRealtime();
                                            fVar = eVarM5338f2.f11547a;
                                            eVar = fVar.f12232b;
                                            if (eVar != null) {
                                                uriM939d = null;
                                            } else {
                                                uriM939d = null;
                                            }
                                            aVarM5344g = r20.m5344g(uriM939d, selectedIndexInTrackGroup, true);
                                            bVar4.f11541a = aVarM5344g;
                                            if (aVarM5344g == null) {
                                                str = fVar.f12237g;
                                                if (str == null) {
                                                    uriM939d2 = null;
                                                } else {
                                                    uriM939d2 = C0507V.m939d(c3602dM5584g.f12277a, str);
                                                }
                                                aVarM5344g2 = r20.m5344g(uriM939d2, selectedIndexInTrackGroup, false);
                                                bVar4.f11541a = aVarM5344g2;
                                                if (aVarM5344g2 == null) {
                                                    z13 = fVar instanceof C3602d.c;
                                                    z14 = c3602dM5584g.f12279c;
                                                    if (z13) {
                                                        z15 = z14;
                                                    } else if (((C3602d.c) fVar).f12224x) {
                                                        z15 = true;
                                                    } else {
                                                        z15 = true;
                                                    }
                                                    j20 = fVar.f12235e;
                                                    if (c3448g == 0) {
                                                        AtomicInteger atomicInteger5 = C3448g.f11551M;
                                                    } else {
                                                        if (uriM5624c.equals(c3448g.f11566m)) {
                                                            if (z15) {
                                                            }
                                                        } else if (z15) {
                                                        }
                                                        z17 = eVarM5338f2.f11550d;
                                                        if (z16) {
                                                            c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                                            int selectionReason4 = r20.f11538r.getSelectionReason();
                                                            Object selectionData4 = r20.f11538r.getSelectionData();
                                                            boolean z313 = r20.f11532l;
                                                            c0201s = r20.f11530j;
                                                            if (uriM939d2 == null) {
                                                                c0201s.getClass();
                                                                bArr = null;
                                                            } else {
                                                                bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                                            }
                                                            if (uriM939d == null) {
                                                                bArr2 = null;
                                                            } else {
                                                                bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                                            }
                                                            AtomicInteger atomicInteger6 = C3448g.f11551M;
                                                            if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                                z18 = true;
                                                            } else {
                                                                z18 = false;
                                                            }
                                                            map = Collections.EMPTY_MAP;
                                                            str2 = c3602dM5584g.f12277a;
                                                            boolean z314 = z18;
                                                            Uri uriM939d9 = C0507V.m939d(str2, fVar.f12231a);
                                                            if (z17) {
                                                                i11 = 8;
                                                            } else {
                                                                i11 = 8;
                                                            }
                                                            C1255m.m2207u(uriM939d9, "The uri must be set.");
                                                            C1256n c1256n9 = new C1256n(uriM939d9, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                                            if (bArr != null) {
                                                                z19 = true;
                                                            } else {
                                                                z19 = false;
                                                            }
                                                            if (z19) {
                                                                String str10 = fVar.f12238h;
                                                                str10.getClass();
                                                                bArrM16762j = C13019q.m16762j(str10);
                                                            } else {
                                                                bArrM16762j = null;
                                                            }
                                                            interfaceC1248f = r20.f11522b;
                                                            if (bArr != null) {
                                                                bArrM16762j.getClass();
                                                                c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                                            } else {
                                                                c3442a = interfaceC1248f;
                                                            }
                                                            eVar2 = fVar.f12232b;
                                                            if (eVar2 != null) {
                                                                if (bArr2 != null) {
                                                                    z23 = true;
                                                                } else {
                                                                    z23 = false;
                                                                }
                                                                if (z23) {
                                                                    String str11 = eVar2.f12238h;
                                                                    str11.getClass();
                                                                    bArrM16762j2 = C13019q.m16762j(str11);
                                                                } else {
                                                                    bArrM16762j2 = null;
                                                                }
                                                                boolean z315 = z23;
                                                                Uri uriM939d10 = C0507V.m939d(str2, eVar2.f12231a);
                                                                C1255m.m2207u(uriM939d10, "The uri must be set.");
                                                                C1256n c1256n10 = new C1256n(uriM939d10, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                                if (bArr2 != null) {
                                                                    bArrM16762j2.getClass();
                                                                    c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                                } else {
                                                                    c3442a2 = interfaceC1248f;
                                                                }
                                                                z20 = z315;
                                                                interfaceC1248f2 = c3442a2;
                                                                c1256n = c1256n10;
                                                            } else {
                                                                c1256n = null;
                                                                interfaceC1248f2 = null;
                                                                z20 = false;
                                                            }
                                                            long j37 = j18 + j20;
                                                            long j38 = j37 + fVar.f12233c;
                                                            i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                                            if (c3448g != 0) {
                                                                c1256n2 = c3448g.f11570q;
                                                                if (c1256n != c1256n2) {
                                                                    z21 = true;
                                                                } else {
                                                                    z21 = true;
                                                                }
                                                                if (uriM5624c.equals(c3448g.f11566m)) {
                                                                    z22 = false;
                                                                } else {
                                                                    z22 = false;
                                                                }
                                                                if (z21) {
                                                                    interfaceC3449h2 = null;
                                                                } else {
                                                                    interfaceC3449h2 = null;
                                                                }
                                                                c20742g = c3448g.f11578y;
                                                                c0497k = c3448g.f11579z;
                                                                interfaceC3449h = interfaceC3449h2;
                                                            } else {
                                                                c20742g = new C20742g(null);
                                                                interfaceC3449h = null;
                                                                c0497k = new C0497K(10);
                                                            }
                                                            C20742g c20742g5 = c20742g;
                                                            boolean z316 = !z17;
                                                            sparseArray = (SparseArray) r20.f11524d.f11688a;
                                                            c0506u = (C0506U) sparseArray.get(i12);
                                                            if (c0506u == null) {
                                                                c0506u = new C0506U(9223372036854775806L);
                                                                sparseArray.put(i12, c0506u);
                                                            }
                                                            bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n9, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason4, selectionData4, j37, j38, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z316, i12, fVar.f12241l, z313, c0506u, fVar.f12236f, interfaceC3449h, c20742g5, c0497k, z16, z15, r20.f11531k);
                                                        } else {
                                                            c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                                            int selectionReason5 = r20.f11538r.getSelectionReason();
                                                            Object selectionData5 = r20.f11538r.getSelectionData();
                                                            boolean z317 = r20.f11532l;
                                                            c0201s = r20.f11530j;
                                                            if (uriM939d2 == null) {
                                                                c0201s.getClass();
                                                                bArr = null;
                                                            } else {
                                                                bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                                            }
                                                            if (uriM939d == null) {
                                                                bArr2 = null;
                                                            } else {
                                                                bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                                            }
                                                            AtomicInteger atomicInteger7 = C3448g.f11551M;
                                                            if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                                z18 = true;
                                                            } else {
                                                                z18 = false;
                                                            }
                                                            map = Collections.EMPTY_MAP;
                                                            str2 = c3602dM5584g.f12277a;
                                                            boolean z318 = z18;
                                                            Uri uriM939d11 = C0507V.m939d(str2, fVar.f12231a);
                                                            if (z17) {
                                                                i11 = 8;
                                                            } else {
                                                                i11 = 8;
                                                            }
                                                            C1255m.m2207u(uriM939d11, "The uri must be set.");
                                                            C1256n c1256n11 = new C1256n(uriM939d11, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                                            if (bArr != null) {
                                                                z19 = true;
                                                            } else {
                                                                z19 = false;
                                                            }
                                                            if (z19) {
                                                                String str12 = fVar.f12238h;
                                                                str12.getClass();
                                                                bArrM16762j = C13019q.m16762j(str12);
                                                            } else {
                                                                bArrM16762j = null;
                                                            }
                                                            interfaceC1248f = r20.f11522b;
                                                            if (bArr != null) {
                                                                bArrM16762j.getClass();
                                                                c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                                            } else {
                                                                c3442a = interfaceC1248f;
                                                            }
                                                            eVar2 = fVar.f12232b;
                                                            if (eVar2 != null) {
                                                                if (bArr2 != null) {
                                                                    z23 = true;
                                                                } else {
                                                                    z23 = false;
                                                                }
                                                                if (z23) {
                                                                    String str13 = eVar2.f12238h;
                                                                    str13.getClass();
                                                                    bArrM16762j2 = C13019q.m16762j(str13);
                                                                } else {
                                                                    bArrM16762j2 = null;
                                                                }
                                                                boolean z319 = z23;
                                                                Uri uriM939d12 = C0507V.m939d(str2, eVar2.f12231a);
                                                                C1255m.m2207u(uriM939d12, "The uri must be set.");
                                                                C1256n c1256n12 = new C1256n(uriM939d12, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                                if (bArr2 != null) {
                                                                    bArrM16762j2.getClass();
                                                                    c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                                } else {
                                                                    c3442a2 = interfaceC1248f;
                                                                }
                                                                z20 = z319;
                                                                interfaceC1248f2 = c3442a2;
                                                                c1256n = c1256n12;
                                                            } else {
                                                                c1256n = null;
                                                                interfaceC1248f2 = null;
                                                                z20 = false;
                                                            }
                                                            long j39 = j18 + j20;
                                                            long j310 = j39 + fVar.f12233c;
                                                            i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                                            if (c3448g != 0) {
                                                                c1256n2 = c3448g.f11570q;
                                                                if (c1256n != c1256n2) {
                                                                    z21 = true;
                                                                } else {
                                                                    z21 = true;
                                                                }
                                                                if (uriM5624c.equals(c3448g.f11566m)) {
                                                                    z22 = false;
                                                                } else {
                                                                    z22 = false;
                                                                }
                                                                if (z21) {
                                                                    interfaceC3449h2 = null;
                                                                } else {
                                                                    interfaceC3449h2 = null;
                                                                }
                                                                c20742g = c3448g.f11578y;
                                                                c0497k = c3448g.f11579z;
                                                                interfaceC3449h = interfaceC3449h2;
                                                            } else {
                                                                c20742g = new C20742g(null);
                                                                interfaceC3449h = null;
                                                                c0497k = new C0497K(10);
                                                            }
                                                            C20742g c20742g6 = c20742g;
                                                            boolean z3110 = !z17;
                                                            sparseArray = (SparseArray) r20.f11524d.f11688a;
                                                            c0506u = (C0506U) sparseArray.get(i12);
                                                            if (c0506u == null) {
                                                                c0506u = new C0506U(9223372036854775806L);
                                                                sparseArray.put(i12, c0506u);
                                                            }
                                                            bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n11, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason5, selectionData5, j39, j310, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z3110, i12, fVar.f12241l, z317, c0506u, fVar.f12236f, interfaceC3449h, c20742g6, c0497k, z16, z15, r20.f11531k);
                                                        }
                                                    }
                                                    z17 = eVarM5338f2.f11550d;
                                                    if (z16) {
                                                        c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                                        int selectionReason6 = r20.f11538r.getSelectionReason();
                                                        Object selectionData6 = r20.f11538r.getSelectionData();
                                                        boolean z3111 = r20.f11532l;
                                                        c0201s = r20.f11530j;
                                                        if (uriM939d2 == null) {
                                                            c0201s.getClass();
                                                            bArr = null;
                                                        } else {
                                                            bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                                        }
                                                        if (uriM939d == null) {
                                                            bArr2 = null;
                                                        } else {
                                                            bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                                        }
                                                        AtomicInteger atomicInteger8 = C3448g.f11551M;
                                                        if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                            z18 = true;
                                                        } else {
                                                            z18 = false;
                                                        }
                                                        map = Collections.EMPTY_MAP;
                                                        str2 = c3602dM5584g.f12277a;
                                                        boolean z3112 = z18;
                                                        Uri uriM939d13 = C0507V.m939d(str2, fVar.f12231a);
                                                        if (z17) {
                                                            i11 = 8;
                                                        } else {
                                                            i11 = 8;
                                                        }
                                                        C1255m.m2207u(uriM939d13, "The uri must be set.");
                                                        C1256n c1256n13 = new C1256n(uriM939d13, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                                        if (bArr != null) {
                                                            z19 = true;
                                                        } else {
                                                            z19 = false;
                                                        }
                                                        if (z19) {
                                                            String str14 = fVar.f12238h;
                                                            str14.getClass();
                                                            bArrM16762j = C13019q.m16762j(str14);
                                                        } else {
                                                            bArrM16762j = null;
                                                        }
                                                        interfaceC1248f = r20.f11522b;
                                                        if (bArr != null) {
                                                            bArrM16762j.getClass();
                                                            c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                                        } else {
                                                            c3442a = interfaceC1248f;
                                                        }
                                                        eVar2 = fVar.f12232b;
                                                        if (eVar2 != null) {
                                                            if (bArr2 != null) {
                                                                z23 = true;
                                                            } else {
                                                                z23 = false;
                                                            }
                                                            if (z23) {
                                                                String str15 = eVar2.f12238h;
                                                                str15.getClass();
                                                                bArrM16762j2 = C13019q.m16762j(str15);
                                                            } else {
                                                                bArrM16762j2 = null;
                                                            }
                                                            boolean z3113 = z23;
                                                            Uri uriM939d14 = C0507V.m939d(str2, eVar2.f12231a);
                                                            C1255m.m2207u(uriM939d14, "The uri must be set.");
                                                            C1256n c1256n14 = new C1256n(uriM939d14, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                            if (bArr2 != null) {
                                                                bArrM16762j2.getClass();
                                                                c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                            } else {
                                                                c3442a2 = interfaceC1248f;
                                                            }
                                                            z20 = z3113;
                                                            interfaceC1248f2 = c3442a2;
                                                            c1256n = c1256n14;
                                                        } else {
                                                            c1256n = null;
                                                            interfaceC1248f2 = null;
                                                            z20 = false;
                                                        }
                                                        long j311 = j18 + j20;
                                                        long j312 = j311 + fVar.f12233c;
                                                        i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                                        if (c3448g != 0) {
                                                            c1256n2 = c3448g.f11570q;
                                                            if (c1256n != c1256n2) {
                                                                z21 = true;
                                                            } else {
                                                                z21 = true;
                                                            }
                                                            if (uriM5624c.equals(c3448g.f11566m)) {
                                                                z22 = false;
                                                            } else {
                                                                z22 = false;
                                                            }
                                                            if (z21) {
                                                                interfaceC3449h2 = null;
                                                            } else {
                                                                interfaceC3449h2 = null;
                                                            }
                                                            c20742g = c3448g.f11578y;
                                                            c0497k = c3448g.f11579z;
                                                            interfaceC3449h = interfaceC3449h2;
                                                        } else {
                                                            c20742g = new C20742g(null);
                                                            interfaceC3449h = null;
                                                            c0497k = new C0497K(10);
                                                        }
                                                        C20742g c20742g7 = c20742g;
                                                        boolean z3114 = !z17;
                                                        sparseArray = (SparseArray) r20.f11524d.f11688a;
                                                        c0506u = (C0506U) sparseArray.get(i12);
                                                        if (c0506u == null) {
                                                            c0506u = new C0506U(9223372036854775806L);
                                                            sparseArray.put(i12, c0506u);
                                                        }
                                                        bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n13, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason6, selectionData6, j311, j312, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z3114, i12, fVar.f12241l, z3111, c0506u, fVar.f12236f, interfaceC3449h, c20742g7, c0497k, z16, z15, r20.f11531k);
                                                    } else {
                                                        c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                                        int selectionReason7 = r20.f11538r.getSelectionReason();
                                                        Object selectionData7 = r20.f11538r.getSelectionData();
                                                        boolean z3115 = r20.f11532l;
                                                        c0201s = r20.f11530j;
                                                        if (uriM939d2 == null) {
                                                            c0201s.getClass();
                                                            bArr = null;
                                                        } else {
                                                            bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                                        }
                                                        if (uriM939d == null) {
                                                            bArr2 = null;
                                                        } else {
                                                            bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                                        }
                                                        AtomicInteger atomicInteger9 = C3448g.f11551M;
                                                        if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                            z18 = true;
                                                        } else {
                                                            z18 = false;
                                                        }
                                                        map = Collections.EMPTY_MAP;
                                                        str2 = c3602dM5584g.f12277a;
                                                        boolean z3116 = z18;
                                                        Uri uriM939d15 = C0507V.m939d(str2, fVar.f12231a);
                                                        if (z17) {
                                                            i11 = 8;
                                                        } else {
                                                            i11 = 8;
                                                        }
                                                        C1255m.m2207u(uriM939d15, "The uri must be set.");
                                                        C1256n c1256n15 = new C1256n(uriM939d15, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                                        if (bArr != null) {
                                                            z19 = true;
                                                        } else {
                                                            z19 = false;
                                                        }
                                                        if (z19) {
                                                            String str16 = fVar.f12238h;
                                                            str16.getClass();
                                                            bArrM16762j = C13019q.m16762j(str16);
                                                        } else {
                                                            bArrM16762j = null;
                                                        }
                                                        interfaceC1248f = r20.f11522b;
                                                        if (bArr != null) {
                                                            bArrM16762j.getClass();
                                                            c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                                        } else {
                                                            c3442a = interfaceC1248f;
                                                        }
                                                        eVar2 = fVar.f12232b;
                                                        if (eVar2 != null) {
                                                            if (bArr2 != null) {
                                                                z23 = true;
                                                            } else {
                                                                z23 = false;
                                                            }
                                                            if (z23) {
                                                                String str17 = eVar2.f12238h;
                                                                str17.getClass();
                                                                bArrM16762j2 = C13019q.m16762j(str17);
                                                            } else {
                                                                bArrM16762j2 = null;
                                                            }
                                                            boolean z3117 = z23;
                                                            Uri uriM939d16 = C0507V.m939d(str2, eVar2.f12231a);
                                                            C1255m.m2207u(uriM939d16, "The uri must be set.");
                                                            C1256n c1256n16 = new C1256n(uriM939d16, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                            if (bArr2 != null) {
                                                                bArrM16762j2.getClass();
                                                                c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                            } else {
                                                                c3442a2 = interfaceC1248f;
                                                            }
                                                            z20 = z3117;
                                                            interfaceC1248f2 = c3442a2;
                                                            c1256n = c1256n16;
                                                        } else {
                                                            c1256n = null;
                                                            interfaceC1248f2 = null;
                                                            z20 = false;
                                                        }
                                                        long j313 = j18 + j20;
                                                        long j314 = j313 + fVar.f12233c;
                                                        i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                                        if (c3448g != 0) {
                                                            c1256n2 = c3448g.f11570q;
                                                            if (c1256n != c1256n2) {
                                                                z21 = true;
                                                            } else {
                                                                z21 = true;
                                                            }
                                                            if (uriM5624c.equals(c3448g.f11566m)) {
                                                                z22 = false;
                                                            } else {
                                                                z22 = false;
                                                            }
                                                            if (z21) {
                                                                interfaceC3449h2 = null;
                                                            } else {
                                                                interfaceC3449h2 = null;
                                                            }
                                                            c20742g = c3448g.f11578y;
                                                            c0497k = c3448g.f11579z;
                                                            interfaceC3449h = interfaceC3449h2;
                                                        } else {
                                                            c20742g = new C20742g(null);
                                                            interfaceC3449h = null;
                                                            c0497k = new C0497K(10);
                                                        }
                                                        C20742g c20742g8 = c20742g;
                                                        boolean z3118 = !z17;
                                                        sparseArray = (SparseArray) r20.f11524d.f11688a;
                                                        c0506u = (C0506U) sparseArray.get(i12);
                                                        if (c0506u == null) {
                                                            c0506u = new C0506U(9223372036854775806L);
                                                            sparseArray.put(i12, c0506u);
                                                        }
                                                        bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n15, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason7, selectionData7, j313, j314, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z3118, i12, fVar.f12241l, z3115, c0506u, fVar.f12236f, interfaceC3449h, c20742g8, c0497k, z16, z15, r20.f11531k);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    bVar4.f11542b = true;
                                } else {
                                    bVar4.f11543c = uriM5624c;
                                    r20.f11536p = uriM5624c;
                                }
                            }
                        } else {
                            bVar4.f11543c = uriM5624c;
                            c3447f.f11536p = uriM5624c;
                        }
                        z24 = bVar4.f11542b;
                        abstractC5728b = bVar4.f11541a;
                        uri = bVar4.f11543c;
                        if (z24) {
                            this.f11657t0 = j10;
                            this.f11660w0 = true;
                            return true;
                        }
                        if (abstractC5728b == null) {
                            if (uri != null) {
                                return false;
                            }
                            C3450i.this.f11594b.m5593q(uri);
                            return false;
                        }
                        if (abstractC5728b instanceof C3448g) {
                            c3448g2 = (C3448g) abstractC5728b;
                            arrayList = this.f11617L;
                            if (!arrayList.isEmpty()) {
                                if (!m5375r().m5348c()) {
                                    m5374q(arrayList.size() - 1);
                                }
                                if (c3448g2.f11567n && c3448g2.f11563L) {
                                    for (size = arrayList.size() - 1; size >= 0; size--) {
                                        j21 = arrayList.get(size).f19355g;
                                        j22 = c3448g2.f19355g;
                                        if (j21 >= j22) {
                                            break;
                                        }
                                        if (j21 != j22 && m5372m(size)) {
                                            m5374q(size);
                                            c3448g2.f11563L = false;
                                            break;
                                        }
                                    }
                                }
                            }
                            this.f11615B0 = c3448g2;
                            this.f11643i0 = c3448g2.f19352d;
                            this.f11657t0 = C16311C.TIME_UNSET;
                            arrayList.add(c3448g2);
                            AbstractC6765E.b bVar5 = AbstractC6765E.f22962b;
                            aVar = new AbstractC6765E.a();
                            for (b bVar6 : this.f11625Y) {
                                aVar.m9111c(Integer.valueOf(bVar6.f16832q + bVar6.f16831p));
                            }
                            C6809l0 c6809l0M9128g = aVar.m9128g();
                            c3448g2.f11555D = this;
                            c3448g2.f11560I = c6809l0M9128g;
                            bVarArr = this.f11625Y;
                            length = bVarArr.length;
                            i14 = 0;
                            while (i14 < length) {
                                bVar = bVarArr[i14];
                                bVar.getClass();
                                bVar.f16811E = c3448g2.f11564k;
                                if (c3448g2.f11563L) {
                                    i15 = 1;
                                    bVar.f16815I = true;
                                } else {
                                    i15 = 1;
                                }
                                i14 += i15;
                            }
                        }
                        this.f11624X = abstractC5728b;
                        c7036j.m9539d(abstractC5728b, this, this.f11646k.getMinimumLoadableRetryCount(abstractC5728b.f19351c));
                        return true;
                    }
                    j16 = j11;
                    boolean z320 = z29;
                    i10 = iM32106b;
                    c3448g = c3448g3;
                    c3447f.f11538r.mo5345b(j15, jMax5, jMax3, list, interfaceC5731eArrM5340b);
                    selectedIndexInTrackGroup = c3447f.f11538r.getSelectedIndexInTrackGroup();
                    if (i10 != selectedIndexInTrackGroup) {
                        z12 = z10;
                    } else {
                        z12 = false;
                    }
                    c3611mArr = c3447f.f11525e;
                    uriM5624c = c3611mArr[selectedIndexInTrackGroup].m5624c();
                    c3600b = c3447f.f11527g;
                    if (c3600b.m5590n(uriM5624c)) {
                        bVar4.f11543c = uriM5624c;
                        c3447f.f11536p = uriM5624c;
                    } else {
                        c3602dM5584g = c3600b.m5584g(uriM5624c, z10);
                        c3602dM5584g.getClass();
                        c3447f.f11537q = c3602dM5584g.f12279c;
                        if (c3602dM5584g.f12169o) {
                            j17 = j10;
                        } else {
                            j17 = (c3602dM5584g.f12162h + c3602dM5584g.f12175u) - c3600b.f12125U;
                        }
                        c3447f.f11539s = j17;
                        j18 = c3602dM5584g.f12162h - c3600b.f12125U;
                        Pair<Long, Integer> pairM5343e3 = c3447f.m5343e(c3448g, z12, c3602dM5584g, j18, j16);
                        jLongValue = ((Long) pairM5343e3.first).longValue();
                        iIntValue = ((Integer) pairM5343e3.second).intValue();
                        if (z12) {
                            Uri uriM5624c3 = c3611mArr[i10].m5624c();
                            C3602d c3602dM5584g3 = c3600b.m5584g(uriM5624c3, true);
                            c3602dM5584g3.getClass();
                            j18 = c3602dM5584g3.f12162h - c3600b.f12125U;
                            Pair<Long, Integer> pairM5343e4 = c3447f.m5343e(c3448g, false, c3602dM5584g3, j18, j16);
                            long jLongValue3 = ((Long) pairM5343e4.first).longValue();
                            iIntValue = ((Integer) pairM5343e4.second).intValue();
                            uriM5624c = uriM5624c3;
                            jLongValue = jLongValue3;
                            c3602dM5584g = c3602dM5584g3;
                            selectedIndexInTrackGroup = i10;
                        }
                        if (selectedIndexInTrackGroup != i10) {
                            c3600b.m5582b(c3611mArr[i10].m5624c());
                        }
                        j19 = c3602dM5584g.f12165k;
                        if (jLongValue < j19) {
                            c3447f.f11534n = new C4979b();
                        } else {
                            eVarM5338f2 = C3447f.m5338f(c3602dM5584g, jLongValue, iIntValue);
                            if (eVarM5338f2 != null) {
                                r20.f11536p = null;
                                SystemClock.elapsedRealtime();
                                fVar = eVarM5338f2.f11547a;
                                eVar = fVar.f12232b;
                                if (eVar != null) {
                                    uriM939d = null;
                                } else {
                                    uriM939d = null;
                                }
                                aVarM5344g = r20.m5344g(uriM939d, selectedIndexInTrackGroup, true);
                                bVar4.f11541a = aVarM5344g;
                                if (aVarM5344g == null) {
                                    str = fVar.f12237g;
                                    if (str == null) {
                                        uriM939d2 = null;
                                    } else {
                                        uriM939d2 = C0507V.m939d(c3602dM5584g.f12277a, str);
                                    }
                                    aVarM5344g2 = r20.m5344g(uriM939d2, selectedIndexInTrackGroup, false);
                                    bVar4.f11541a = aVarM5344g2;
                                    if (aVarM5344g2 == null) {
                                        z13 = fVar instanceof C3602d.c;
                                        z14 = c3602dM5584g.f12279c;
                                        if (z13) {
                                            z15 = z14;
                                        } else if (((C3602d.c) fVar).f12224x) {
                                            z15 = true;
                                        } else {
                                            z15 = true;
                                        }
                                        j20 = fVar.f12235e;
                                        if (c3448g == 0) {
                                            AtomicInteger atomicInteger10 = C3448g.f11551M;
                                        } else {
                                            if (uriM5624c.equals(c3448g.f11566m)) {
                                                if (z15) {
                                                }
                                            } else if (z15) {
                                            }
                                            z17 = eVarM5338f2.f11550d;
                                            if (z16) {
                                                c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                                int selectionReason8 = r20.f11538r.getSelectionReason();
                                                Object selectionData8 = r20.f11538r.getSelectionData();
                                                boolean z3119 = r20.f11532l;
                                                c0201s = r20.f11530j;
                                                if (uriM939d2 == null) {
                                                    c0201s.getClass();
                                                    bArr = null;
                                                } else {
                                                    bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                                }
                                                if (uriM939d == null) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                                }
                                                AtomicInteger atomicInteger11 = C3448g.f11551M;
                                                if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                    z18 = true;
                                                } else {
                                                    z18 = false;
                                                }
                                                map = Collections.EMPTY_MAP;
                                                str2 = c3602dM5584g.f12277a;
                                                boolean z31110 = z18;
                                                Uri uriM939d17 = C0507V.m939d(str2, fVar.f12231a);
                                                if (z17) {
                                                    i11 = 8;
                                                } else {
                                                    i11 = 8;
                                                }
                                                C1255m.m2207u(uriM939d17, "The uri must be set.");
                                                C1256n c1256n17 = new C1256n(uriM939d17, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                                if (bArr != null) {
                                                    z19 = true;
                                                } else {
                                                    z19 = false;
                                                }
                                                if (z19) {
                                                    String str18 = fVar.f12238h;
                                                    str18.getClass();
                                                    bArrM16762j = C13019q.m16762j(str18);
                                                } else {
                                                    bArrM16762j = null;
                                                }
                                                interfaceC1248f = r20.f11522b;
                                                if (bArr != null) {
                                                    bArrM16762j.getClass();
                                                    c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                                } else {
                                                    c3442a = interfaceC1248f;
                                                }
                                                eVar2 = fVar.f12232b;
                                                if (eVar2 != null) {
                                                    if (bArr2 != null) {
                                                        z23 = true;
                                                    } else {
                                                        z23 = false;
                                                    }
                                                    if (z23) {
                                                        String str19 = eVar2.f12238h;
                                                        str19.getClass();
                                                        bArrM16762j2 = C13019q.m16762j(str19);
                                                    } else {
                                                        bArrM16762j2 = null;
                                                    }
                                                    boolean z31111 = z23;
                                                    Uri uriM939d18 = C0507V.m939d(str2, eVar2.f12231a);
                                                    C1255m.m2207u(uriM939d18, "The uri must be set.");
                                                    C1256n c1256n18 = new C1256n(uriM939d18, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                    if (bArr2 != null) {
                                                        bArrM16762j2.getClass();
                                                        c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                    } else {
                                                        c3442a2 = interfaceC1248f;
                                                    }
                                                    z20 = z31111;
                                                    interfaceC1248f2 = c3442a2;
                                                    c1256n = c1256n18;
                                                } else {
                                                    c1256n = null;
                                                    interfaceC1248f2 = null;
                                                    z20 = false;
                                                }
                                                long j315 = j18 + j20;
                                                long j316 = j315 + fVar.f12233c;
                                                i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                                if (c3448g != 0) {
                                                    c1256n2 = c3448g.f11570q;
                                                    if (c1256n != c1256n2) {
                                                        z21 = true;
                                                    } else {
                                                        z21 = true;
                                                    }
                                                    if (uriM5624c.equals(c3448g.f11566m)) {
                                                        z22 = false;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    if (z21) {
                                                        interfaceC3449h2 = null;
                                                    } else {
                                                        interfaceC3449h2 = null;
                                                    }
                                                    c20742g = c3448g.f11578y;
                                                    c0497k = c3448g.f11579z;
                                                    interfaceC3449h = interfaceC3449h2;
                                                } else {
                                                    c20742g = new C20742g(null);
                                                    interfaceC3449h = null;
                                                    c0497k = new C0497K(10);
                                                }
                                                C20742g c20742g9 = c20742g;
                                                boolean z31112 = !z17;
                                                sparseArray = (SparseArray) r20.f11524d.f11688a;
                                                c0506u = (C0506U) sparseArray.get(i12);
                                                if (c0506u == null) {
                                                    c0506u = new C0506U(9223372036854775806L);
                                                    sparseArray.put(i12, c0506u);
                                                }
                                                bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n17, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason8, selectionData8, j315, j316, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z31112, i12, fVar.f12241l, z3119, c0506u, fVar.f12236f, interfaceC3449h, c20742g9, c0497k, z16, z15, r20.f11531k);
                                            } else {
                                                c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                                int selectionReason9 = r20.f11538r.getSelectionReason();
                                                Object selectionData9 = r20.f11538r.getSelectionData();
                                                boolean z31113 = r20.f11532l;
                                                c0201s = r20.f11530j;
                                                if (uriM939d2 == null) {
                                                    c0201s.getClass();
                                                    bArr = null;
                                                } else {
                                                    bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                                }
                                                if (uriM939d == null) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                                }
                                                AtomicInteger atomicInteger12 = C3448g.f11551M;
                                                if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                    z18 = true;
                                                } else {
                                                    z18 = false;
                                                }
                                                map = Collections.EMPTY_MAP;
                                                str2 = c3602dM5584g.f12277a;
                                                boolean z31114 = z18;
                                                Uri uriM939d19 = C0507V.m939d(str2, fVar.f12231a);
                                                if (z17) {
                                                    i11 = 8;
                                                } else {
                                                    i11 = 8;
                                                }
                                                C1255m.m2207u(uriM939d19, "The uri must be set.");
                                                C1256n c1256n19 = new C1256n(uriM939d19, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                                if (bArr != null) {
                                                    z19 = true;
                                                } else {
                                                    z19 = false;
                                                }
                                                if (z19) {
                                                    String str110 = fVar.f12238h;
                                                    str110.getClass();
                                                    bArrM16762j = C13019q.m16762j(str110);
                                                } else {
                                                    bArrM16762j = null;
                                                }
                                                interfaceC1248f = r20.f11522b;
                                                if (bArr != null) {
                                                    bArrM16762j.getClass();
                                                    c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                                } else {
                                                    c3442a = interfaceC1248f;
                                                }
                                                eVar2 = fVar.f12232b;
                                                if (eVar2 != null) {
                                                    if (bArr2 != null) {
                                                        z23 = true;
                                                    } else {
                                                        z23 = false;
                                                    }
                                                    if (z23) {
                                                        String str111 = eVar2.f12238h;
                                                        str111.getClass();
                                                        bArrM16762j2 = C13019q.m16762j(str111);
                                                    } else {
                                                        bArrM16762j2 = null;
                                                    }
                                                    boolean z31115 = z23;
                                                    Uri uriM939d110 = C0507V.m939d(str2, eVar2.f12231a);
                                                    C1255m.m2207u(uriM939d110, "The uri must be set.");
                                                    C1256n c1256n110 = new C1256n(uriM939d110, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                    if (bArr2 != null) {
                                                        bArrM16762j2.getClass();
                                                        c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                    } else {
                                                        c3442a2 = interfaceC1248f;
                                                    }
                                                    z20 = z31115;
                                                    interfaceC1248f2 = c3442a2;
                                                    c1256n = c1256n110;
                                                } else {
                                                    c1256n = null;
                                                    interfaceC1248f2 = null;
                                                    z20 = false;
                                                }
                                                long j317 = j18 + j20;
                                                long j318 = j317 + fVar.f12233c;
                                                i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                                if (c3448g != 0) {
                                                    c1256n2 = c3448g.f11570q;
                                                    if (c1256n != c1256n2) {
                                                        z21 = true;
                                                    } else {
                                                        z21 = true;
                                                    }
                                                    if (uriM5624c.equals(c3448g.f11566m)) {
                                                        z22 = false;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    if (z21) {
                                                        interfaceC3449h2 = null;
                                                    } else {
                                                        interfaceC3449h2 = null;
                                                    }
                                                    c20742g = c3448g.f11578y;
                                                    c0497k = c3448g.f11579z;
                                                    interfaceC3449h = interfaceC3449h2;
                                                } else {
                                                    c20742g = new C20742g(null);
                                                    interfaceC3449h = null;
                                                    c0497k = new C0497K(10);
                                                }
                                                C20742g c20742g10 = c20742g;
                                                boolean z31116 = !z17;
                                                sparseArray = (SparseArray) r20.f11524d.f11688a;
                                                c0506u = (C0506U) sparseArray.get(i12);
                                                if (c0506u == null) {
                                                    c0506u = new C0506U(9223372036854775806L);
                                                    sparseArray.put(i12, c0506u);
                                                }
                                                bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n19, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason9, selectionData9, j317, j318, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z31116, i12, fVar.f12241l, z31113, c0506u, fVar.f12236f, interfaceC3449h, c20742g10, c0497k, z16, z15, r20.f11531k);
                                            }
                                        }
                                        z17 = eVarM5338f2.f11550d;
                                        if (z16) {
                                            c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                            int selectionReason10 = r20.f11538r.getSelectionReason();
                                            Object selectionData10 = r20.f11538r.getSelectionData();
                                            boolean z31117 = r20.f11532l;
                                            c0201s = r20.f11530j;
                                            if (uriM939d2 == null) {
                                                c0201s.getClass();
                                                bArr = null;
                                            } else {
                                                bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                            }
                                            if (uriM939d == null) {
                                                bArr2 = null;
                                            } else {
                                                bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                            }
                                            AtomicInteger atomicInteger13 = C3448g.f11551M;
                                            if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                z18 = true;
                                            } else {
                                                z18 = false;
                                            }
                                            map = Collections.EMPTY_MAP;
                                            str2 = c3602dM5584g.f12277a;
                                            boolean z31118 = z18;
                                            Uri uriM939d111 = C0507V.m939d(str2, fVar.f12231a);
                                            if (z17) {
                                                i11 = 8;
                                            } else {
                                                i11 = 8;
                                            }
                                            C1255m.m2207u(uriM939d111, "The uri must be set.");
                                            C1256n c1256n111 = new C1256n(uriM939d111, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                            if (bArr != null) {
                                                z19 = true;
                                            } else {
                                                z19 = false;
                                            }
                                            if (z19) {
                                                String str112 = fVar.f12238h;
                                                str112.getClass();
                                                bArrM16762j = C13019q.m16762j(str112);
                                            } else {
                                                bArrM16762j = null;
                                            }
                                            interfaceC1248f = r20.f11522b;
                                            if (bArr != null) {
                                                bArrM16762j.getClass();
                                                c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                            } else {
                                                c3442a = interfaceC1248f;
                                            }
                                            eVar2 = fVar.f12232b;
                                            if (eVar2 != null) {
                                                if (bArr2 != null) {
                                                    z23 = true;
                                                } else {
                                                    z23 = false;
                                                }
                                                if (z23) {
                                                    String str113 = eVar2.f12238h;
                                                    str113.getClass();
                                                    bArrM16762j2 = C13019q.m16762j(str113);
                                                } else {
                                                    bArrM16762j2 = null;
                                                }
                                                boolean z31119 = z23;
                                                Uri uriM939d112 = C0507V.m939d(str2, eVar2.f12231a);
                                                C1255m.m2207u(uriM939d112, "The uri must be set.");
                                                C1256n c1256n112 = new C1256n(uriM939d112, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                if (bArr2 != null) {
                                                    bArrM16762j2.getClass();
                                                    c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                } else {
                                                    c3442a2 = interfaceC1248f;
                                                }
                                                z20 = z31119;
                                                interfaceC1248f2 = c3442a2;
                                                c1256n = c1256n112;
                                            } else {
                                                c1256n = null;
                                                interfaceC1248f2 = null;
                                                z20 = false;
                                            }
                                            long j319 = j18 + j20;
                                            long j3110 = j319 + fVar.f12233c;
                                            i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                            if (c3448g != 0) {
                                                c1256n2 = c3448g.f11570q;
                                                if (c1256n != c1256n2) {
                                                    z21 = true;
                                                } else {
                                                    z21 = true;
                                                }
                                                if (uriM5624c.equals(c3448g.f11566m)) {
                                                    z22 = false;
                                                } else {
                                                    z22 = false;
                                                }
                                                if (z21) {
                                                    interfaceC3449h2 = null;
                                                } else {
                                                    interfaceC3449h2 = null;
                                                }
                                                c20742g = c3448g.f11578y;
                                                c0497k = c3448g.f11579z;
                                                interfaceC3449h = interfaceC3449h2;
                                            } else {
                                                c20742g = new C20742g(null);
                                                interfaceC3449h = null;
                                                c0497k = new C0497K(10);
                                            }
                                            C20742g c20742g11 = c20742g;
                                            boolean z311110 = !z17;
                                            sparseArray = (SparseArray) r20.f11524d.f11688a;
                                            c0506u = (C0506U) sparseArray.get(i12);
                                            if (c0506u == null) {
                                                c0506u = new C0506U(9223372036854775806L);
                                                sparseArray.put(i12, c0506u);
                                            }
                                            bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n111, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason10, selectionData10, j319, j3110, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z311110, i12, fVar.f12241l, z31117, c0506u, fVar.f12236f, interfaceC3449h, c20742g11, c0497k, z16, z15, r20.f11531k);
                                        } else {
                                            c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                            int selectionReason11 = r20.f11538r.getSelectionReason();
                                            Object selectionData11 = r20.f11538r.getSelectionData();
                                            boolean z311111 = r20.f11532l;
                                            c0201s = r20.f11530j;
                                            if (uriM939d2 == null) {
                                                c0201s.getClass();
                                                bArr = null;
                                            } else {
                                                bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                            }
                                            if (uriM939d == null) {
                                                bArr2 = null;
                                            } else {
                                                bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                            }
                                            AtomicInteger atomicInteger14 = C3448g.f11551M;
                                            if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                z18 = true;
                                            } else {
                                                z18 = false;
                                            }
                                            map = Collections.EMPTY_MAP;
                                            str2 = c3602dM5584g.f12277a;
                                            boolean z311112 = z18;
                                            Uri uriM939d113 = C0507V.m939d(str2, fVar.f12231a);
                                            if (z17) {
                                                i11 = 8;
                                            } else {
                                                i11 = 8;
                                            }
                                            C1255m.m2207u(uriM939d113, "The uri must be set.");
                                            C1256n c1256n113 = new C1256n(uriM939d113, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                            if (bArr != null) {
                                                z19 = true;
                                            } else {
                                                z19 = false;
                                            }
                                            if (z19) {
                                                String str114 = fVar.f12238h;
                                                str114.getClass();
                                                bArrM16762j = C13019q.m16762j(str114);
                                            } else {
                                                bArrM16762j = null;
                                            }
                                            interfaceC1248f = r20.f11522b;
                                            if (bArr != null) {
                                                bArrM16762j.getClass();
                                                c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                            } else {
                                                c3442a = interfaceC1248f;
                                            }
                                            eVar2 = fVar.f12232b;
                                            if (eVar2 != null) {
                                                if (bArr2 != null) {
                                                    z23 = true;
                                                } else {
                                                    z23 = false;
                                                }
                                                if (z23) {
                                                    String str115 = eVar2.f12238h;
                                                    str115.getClass();
                                                    bArrM16762j2 = C13019q.m16762j(str115);
                                                } else {
                                                    bArrM16762j2 = null;
                                                }
                                                boolean z311113 = z23;
                                                Uri uriM939d114 = C0507V.m939d(str2, eVar2.f12231a);
                                                C1255m.m2207u(uriM939d114, "The uri must be set.");
                                                C1256n c1256n114 = new C1256n(uriM939d114, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                if (bArr2 != null) {
                                                    bArrM16762j2.getClass();
                                                    c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                } else {
                                                    c3442a2 = interfaceC1248f;
                                                }
                                                z20 = z311113;
                                                interfaceC1248f2 = c3442a2;
                                                c1256n = c1256n114;
                                            } else {
                                                c1256n = null;
                                                interfaceC1248f2 = null;
                                                z20 = false;
                                            }
                                            long j3111 = j18 + j20;
                                            long j3112 = j3111 + fVar.f12233c;
                                            i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                            if (c3448g != 0) {
                                                c1256n2 = c3448g.f11570q;
                                                if (c1256n != c1256n2) {
                                                    z21 = true;
                                                } else {
                                                    z21 = true;
                                                }
                                                if (uriM5624c.equals(c3448g.f11566m)) {
                                                    z22 = false;
                                                } else {
                                                    z22 = false;
                                                }
                                                if (z21) {
                                                    interfaceC3449h2 = null;
                                                } else {
                                                    interfaceC3449h2 = null;
                                                }
                                                c20742g = c3448g.f11578y;
                                                c0497k = c3448g.f11579z;
                                                interfaceC3449h = interfaceC3449h2;
                                            } else {
                                                c20742g = new C20742g(null);
                                                interfaceC3449h = null;
                                                c0497k = new C0497K(10);
                                            }
                                            C20742g c20742g12 = c20742g;
                                            boolean z311114 = !z17;
                                            sparseArray = (SparseArray) r20.f11524d.f11688a;
                                            c0506u = (C0506U) sparseArray.get(i12);
                                            if (c0506u == null) {
                                                c0506u = new C0506U(9223372036854775806L);
                                                sparseArray.put(i12, c0506u);
                                            }
                                            bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n113, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason11, selectionData11, j3111, j3112, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z311114, i12, fVar.f12241l, z311111, c0506u, fVar.f12236f, interfaceC3449h, c20742g12, c0497k, z16, z15, r20.f11531k);
                                        }
                                    }
                                }
                            } else if (c3602dM5584g.f12169o) {
                                bVar4.f11543c = uriM5624c;
                                r20.f11536p = uriM5624c;
                            } else {
                                if (!z28) {
                                    abstractC6765E = c3602dM5584g.f12172r;
                                    if (abstractC6765E.isEmpty()) {
                                        eVarM5338f2 = new C3447f.e((C3602d.f) C5173M.m7511d(abstractC6765E), (j19 + ((long) abstractC6765E.size())) - 1, -1);
                                        r20.f11536p = null;
                                        SystemClock.elapsedRealtime();
                                        fVar = eVarM5338f2.f11547a;
                                        eVar = fVar.f12232b;
                                        if (eVar != null) {
                                            uriM939d = null;
                                        } else {
                                            uriM939d = null;
                                        }
                                        aVarM5344g = r20.m5344g(uriM939d, selectedIndexInTrackGroup, true);
                                        bVar4.f11541a = aVarM5344g;
                                        if (aVarM5344g == null) {
                                            str = fVar.f12237g;
                                            if (str == null) {
                                                uriM939d2 = null;
                                            } else {
                                                uriM939d2 = C0507V.m939d(c3602dM5584g.f12277a, str);
                                            }
                                            aVarM5344g2 = r20.m5344g(uriM939d2, selectedIndexInTrackGroup, false);
                                            bVar4.f11541a = aVarM5344g2;
                                            if (aVarM5344g2 == null) {
                                                z13 = fVar instanceof C3602d.c;
                                                z14 = c3602dM5584g.f12279c;
                                                if (z13) {
                                                    z15 = z14;
                                                } else if (((C3602d.c) fVar).f12224x) {
                                                    z15 = true;
                                                } else {
                                                    z15 = true;
                                                }
                                                j20 = fVar.f12235e;
                                                if (c3448g == 0) {
                                                    AtomicInteger atomicInteger15 = C3448g.f11551M;
                                                } else {
                                                    if (uriM5624c.equals(c3448g.f11566m)) {
                                                        if (z15) {
                                                        }
                                                    } else if (z15) {
                                                    }
                                                    z17 = eVarM5338f2.f11550d;
                                                    if (z16) {
                                                        c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                                        int selectionReason12 = r20.f11538r.getSelectionReason();
                                                        Object selectionData12 = r20.f11538r.getSelectionData();
                                                        boolean z311115 = r20.f11532l;
                                                        c0201s = r20.f11530j;
                                                        if (uriM939d2 == null) {
                                                            c0201s.getClass();
                                                            bArr = null;
                                                        } else {
                                                            bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                                        }
                                                        if (uriM939d == null) {
                                                            bArr2 = null;
                                                        } else {
                                                            bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                                        }
                                                        AtomicInteger atomicInteger16 = C3448g.f11551M;
                                                        if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                            z18 = true;
                                                        } else {
                                                            z18 = false;
                                                        }
                                                        map = Collections.EMPTY_MAP;
                                                        str2 = c3602dM5584g.f12277a;
                                                        boolean z311116 = z18;
                                                        Uri uriM939d115 = C0507V.m939d(str2, fVar.f12231a);
                                                        if (z17) {
                                                            i11 = 8;
                                                        } else {
                                                            i11 = 8;
                                                        }
                                                        C1255m.m2207u(uriM939d115, "The uri must be set.");
                                                        C1256n c1256n115 = new C1256n(uriM939d115, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                                        if (bArr != null) {
                                                            z19 = true;
                                                        } else {
                                                            z19 = false;
                                                        }
                                                        if (z19) {
                                                            String str116 = fVar.f12238h;
                                                            str116.getClass();
                                                            bArrM16762j = C13019q.m16762j(str116);
                                                        } else {
                                                            bArrM16762j = null;
                                                        }
                                                        interfaceC1248f = r20.f11522b;
                                                        if (bArr != null) {
                                                            bArrM16762j.getClass();
                                                            c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                                        } else {
                                                            c3442a = interfaceC1248f;
                                                        }
                                                        eVar2 = fVar.f12232b;
                                                        if (eVar2 != null) {
                                                            if (bArr2 != null) {
                                                                z23 = true;
                                                            } else {
                                                                z23 = false;
                                                            }
                                                            if (z23) {
                                                                String str117 = eVar2.f12238h;
                                                                str117.getClass();
                                                                bArrM16762j2 = C13019q.m16762j(str117);
                                                            } else {
                                                                bArrM16762j2 = null;
                                                            }
                                                            boolean z311117 = z23;
                                                            Uri uriM939d116 = C0507V.m939d(str2, eVar2.f12231a);
                                                            C1255m.m2207u(uriM939d116, "The uri must be set.");
                                                            C1256n c1256n116 = new C1256n(uriM939d116, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                            if (bArr2 != null) {
                                                                bArrM16762j2.getClass();
                                                                c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                            } else {
                                                                c3442a2 = interfaceC1248f;
                                                            }
                                                            z20 = z311117;
                                                            interfaceC1248f2 = c3442a2;
                                                            c1256n = c1256n116;
                                                        } else {
                                                            c1256n = null;
                                                            interfaceC1248f2 = null;
                                                            z20 = false;
                                                        }
                                                        long j3113 = j18 + j20;
                                                        long j3114 = j3113 + fVar.f12233c;
                                                        i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                                        if (c3448g != 0) {
                                                            c1256n2 = c3448g.f11570q;
                                                            if (c1256n != c1256n2) {
                                                                z21 = true;
                                                            } else {
                                                                z21 = true;
                                                            }
                                                            if (uriM5624c.equals(c3448g.f11566m)) {
                                                                z22 = false;
                                                            } else {
                                                                z22 = false;
                                                            }
                                                            if (z21) {
                                                                interfaceC3449h2 = null;
                                                            } else {
                                                                interfaceC3449h2 = null;
                                                            }
                                                            c20742g = c3448g.f11578y;
                                                            c0497k = c3448g.f11579z;
                                                            interfaceC3449h = interfaceC3449h2;
                                                        } else {
                                                            c20742g = new C20742g(null);
                                                            interfaceC3449h = null;
                                                            c0497k = new C0497K(10);
                                                        }
                                                        C20742g c20742g13 = c20742g;
                                                        boolean z311118 = !z17;
                                                        sparseArray = (SparseArray) r20.f11524d.f11688a;
                                                        c0506u = (C0506U) sparseArray.get(i12);
                                                        if (c0506u == null) {
                                                            c0506u = new C0506U(9223372036854775806L);
                                                            sparseArray.put(i12, c0506u);
                                                        }
                                                        bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n115, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason12, selectionData12, j3113, j3114, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z311118, i12, fVar.f12241l, z311115, c0506u, fVar.f12236f, interfaceC3449h, c20742g13, c0497k, z16, z15, r20.f11531k);
                                                    } else {
                                                        c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                                        int selectionReason13 = r20.f11538r.getSelectionReason();
                                                        Object selectionData13 = r20.f11538r.getSelectionData();
                                                        boolean z311119 = r20.f11532l;
                                                        c0201s = r20.f11530j;
                                                        if (uriM939d2 == null) {
                                                            c0201s.getClass();
                                                            bArr = null;
                                                        } else {
                                                            bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                                        }
                                                        if (uriM939d == null) {
                                                            bArr2 = null;
                                                        } else {
                                                            bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                                        }
                                                        AtomicInteger atomicInteger17 = C3448g.f11551M;
                                                        if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                            z18 = true;
                                                        } else {
                                                            z18 = false;
                                                        }
                                                        map = Collections.EMPTY_MAP;
                                                        str2 = c3602dM5584g.f12277a;
                                                        boolean z3111110 = z18;
                                                        Uri uriM939d117 = C0507V.m939d(str2, fVar.f12231a);
                                                        if (z17) {
                                                            i11 = 8;
                                                        } else {
                                                            i11 = 8;
                                                        }
                                                        C1255m.m2207u(uriM939d117, "The uri must be set.");
                                                        C1256n c1256n117 = new C1256n(uriM939d117, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                                        if (bArr != null) {
                                                            z19 = true;
                                                        } else {
                                                            z19 = false;
                                                        }
                                                        if (z19) {
                                                            String str118 = fVar.f12238h;
                                                            str118.getClass();
                                                            bArrM16762j = C13019q.m16762j(str118);
                                                        } else {
                                                            bArrM16762j = null;
                                                        }
                                                        interfaceC1248f = r20.f11522b;
                                                        if (bArr != null) {
                                                            bArrM16762j.getClass();
                                                            c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                                        } else {
                                                            c3442a = interfaceC1248f;
                                                        }
                                                        eVar2 = fVar.f12232b;
                                                        if (eVar2 != null) {
                                                            if (bArr2 != null) {
                                                                z23 = true;
                                                            } else {
                                                                z23 = false;
                                                            }
                                                            if (z23) {
                                                                String str119 = eVar2.f12238h;
                                                                str119.getClass();
                                                                bArrM16762j2 = C13019q.m16762j(str119);
                                                            } else {
                                                                bArrM16762j2 = null;
                                                            }
                                                            boolean z3111111 = z23;
                                                            Uri uriM939d118 = C0507V.m939d(str2, eVar2.f12231a);
                                                            C1255m.m2207u(uriM939d118, "The uri must be set.");
                                                            C1256n c1256n118 = new C1256n(uriM939d118, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                            if (bArr2 != null) {
                                                                bArrM16762j2.getClass();
                                                                c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                            } else {
                                                                c3442a2 = interfaceC1248f;
                                                            }
                                                            z20 = z3111111;
                                                            interfaceC1248f2 = c3442a2;
                                                            c1256n = c1256n118;
                                                        } else {
                                                            c1256n = null;
                                                            interfaceC1248f2 = null;
                                                            z20 = false;
                                                        }
                                                        long j3115 = j18 + j20;
                                                        long j3116 = j3115 + fVar.f12233c;
                                                        i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                                        if (c3448g != 0) {
                                                            c1256n2 = c3448g.f11570q;
                                                            if (c1256n != c1256n2) {
                                                                z21 = true;
                                                            } else {
                                                                z21 = true;
                                                            }
                                                            if (uriM5624c.equals(c3448g.f11566m)) {
                                                                z22 = false;
                                                            } else {
                                                                z22 = false;
                                                            }
                                                            if (z21) {
                                                                interfaceC3449h2 = null;
                                                            } else {
                                                                interfaceC3449h2 = null;
                                                            }
                                                            c20742g = c3448g.f11578y;
                                                            c0497k = c3448g.f11579z;
                                                            interfaceC3449h = interfaceC3449h2;
                                                        } else {
                                                            c20742g = new C20742g(null);
                                                            interfaceC3449h = null;
                                                            c0497k = new C0497K(10);
                                                        }
                                                        C20742g c20742g14 = c20742g;
                                                        boolean z3111112 = !z17;
                                                        sparseArray = (SparseArray) r20.f11524d.f11688a;
                                                        c0506u = (C0506U) sparseArray.get(i12);
                                                        if (c0506u == null) {
                                                            c0506u = new C0506U(9223372036854775806L);
                                                            sparseArray.put(i12, c0506u);
                                                        }
                                                        bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n117, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason13, selectionData13, j3115, j3116, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z3111112, i12, fVar.f12241l, z311119, c0506u, fVar.f12236f, interfaceC3449h, c20742g14, c0497k, z16, z15, r20.f11531k);
                                                    }
                                                }
                                                z17 = eVarM5338f2.f11550d;
                                                if (z16) {
                                                    c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                                    int selectionReason14 = r20.f11538r.getSelectionReason();
                                                    Object selectionData14 = r20.f11538r.getSelectionData();
                                                    boolean z3111113 = r20.f11532l;
                                                    c0201s = r20.f11530j;
                                                    if (uriM939d2 == null) {
                                                        c0201s.getClass();
                                                        bArr = null;
                                                    } else {
                                                        bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                                    }
                                                    if (uriM939d == null) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                                    }
                                                    AtomicInteger atomicInteger18 = C3448g.f11551M;
                                                    if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                        z18 = true;
                                                    } else {
                                                        z18 = false;
                                                    }
                                                    map = Collections.EMPTY_MAP;
                                                    str2 = c3602dM5584g.f12277a;
                                                    boolean z3111114 = z18;
                                                    Uri uriM939d119 = C0507V.m939d(str2, fVar.f12231a);
                                                    if (z17) {
                                                        i11 = 8;
                                                    } else {
                                                        i11 = 8;
                                                    }
                                                    C1255m.m2207u(uriM939d119, "The uri must be set.");
                                                    C1256n c1256n119 = new C1256n(uriM939d119, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                                    if (bArr != null) {
                                                        z19 = true;
                                                    } else {
                                                        z19 = false;
                                                    }
                                                    if (z19) {
                                                        String str1110 = fVar.f12238h;
                                                        str1110.getClass();
                                                        bArrM16762j = C13019q.m16762j(str1110);
                                                    } else {
                                                        bArrM16762j = null;
                                                    }
                                                    interfaceC1248f = r20.f11522b;
                                                    if (bArr != null) {
                                                        bArrM16762j.getClass();
                                                        c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                                    } else {
                                                        c3442a = interfaceC1248f;
                                                    }
                                                    eVar2 = fVar.f12232b;
                                                    if (eVar2 != null) {
                                                        if (bArr2 != null) {
                                                            z23 = true;
                                                        } else {
                                                            z23 = false;
                                                        }
                                                        if (z23) {
                                                            String str1111 = eVar2.f12238h;
                                                            str1111.getClass();
                                                            bArrM16762j2 = C13019q.m16762j(str1111);
                                                        } else {
                                                            bArrM16762j2 = null;
                                                        }
                                                        boolean z3111115 = z23;
                                                        Uri uriM939d1110 = C0507V.m939d(str2, eVar2.f12231a);
                                                        C1255m.m2207u(uriM939d1110, "The uri must be set.");
                                                        C1256n c1256n1110 = new C1256n(uriM939d1110, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                        if (bArr2 != null) {
                                                            bArrM16762j2.getClass();
                                                            c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                        } else {
                                                            c3442a2 = interfaceC1248f;
                                                        }
                                                        z20 = z3111115;
                                                        interfaceC1248f2 = c3442a2;
                                                        c1256n = c1256n1110;
                                                    } else {
                                                        c1256n = null;
                                                        interfaceC1248f2 = null;
                                                        z20 = false;
                                                    }
                                                    long j3117 = j18 + j20;
                                                    long j3118 = j3117 + fVar.f12233c;
                                                    i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                                    if (c3448g != 0) {
                                                        c1256n2 = c3448g.f11570q;
                                                        if (c1256n != c1256n2) {
                                                            z21 = true;
                                                        } else {
                                                            z21 = true;
                                                        }
                                                        if (uriM5624c.equals(c3448g.f11566m)) {
                                                            z22 = false;
                                                        } else {
                                                            z22 = false;
                                                        }
                                                        if (z21) {
                                                            interfaceC3449h2 = null;
                                                        } else {
                                                            interfaceC3449h2 = null;
                                                        }
                                                        c20742g = c3448g.f11578y;
                                                        c0497k = c3448g.f11579z;
                                                        interfaceC3449h = interfaceC3449h2;
                                                    } else {
                                                        c20742g = new C20742g(null);
                                                        interfaceC3449h = null;
                                                        c0497k = new C0497K(10);
                                                    }
                                                    C20742g c20742g15 = c20742g;
                                                    boolean z3111116 = !z17;
                                                    sparseArray = (SparseArray) r20.f11524d.f11688a;
                                                    c0506u = (C0506U) sparseArray.get(i12);
                                                    if (c0506u == null) {
                                                        c0506u = new C0506U(9223372036854775806L);
                                                        sparseArray.put(i12, c0506u);
                                                    }
                                                    bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n119, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason14, selectionData14, j3117, j3118, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z3111116, i12, fVar.f12241l, z3111113, c0506u, fVar.f12236f, interfaceC3449h, c20742g15, c0497k, z16, z15, r20.f11531k);
                                                } else {
                                                    c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                                    int selectionReason15 = r20.f11538r.getSelectionReason();
                                                    Object selectionData15 = r20.f11538r.getSelectionData();
                                                    boolean z3111117 = r20.f11532l;
                                                    c0201s = r20.f11530j;
                                                    if (uriM939d2 == null) {
                                                        c0201s.getClass();
                                                        bArr = null;
                                                    } else {
                                                        bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                                    }
                                                    if (uriM939d == null) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                                    }
                                                    AtomicInteger atomicInteger19 = C3448g.f11551M;
                                                    if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                        z18 = true;
                                                    } else {
                                                        z18 = false;
                                                    }
                                                    map = Collections.EMPTY_MAP;
                                                    str2 = c3602dM5584g.f12277a;
                                                    boolean z3111118 = z18;
                                                    Uri uriM939d1111 = C0507V.m939d(str2, fVar.f12231a);
                                                    if (z17) {
                                                        i11 = 8;
                                                    } else {
                                                        i11 = 8;
                                                    }
                                                    C1255m.m2207u(uriM939d1111, "The uri must be set.");
                                                    C1256n c1256n1111 = new C1256n(uriM939d1111, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                                    if (bArr != null) {
                                                        z19 = true;
                                                    } else {
                                                        z19 = false;
                                                    }
                                                    if (z19) {
                                                        String str1112 = fVar.f12238h;
                                                        str1112.getClass();
                                                        bArrM16762j = C13019q.m16762j(str1112);
                                                    } else {
                                                        bArrM16762j = null;
                                                    }
                                                    interfaceC1248f = r20.f11522b;
                                                    if (bArr != null) {
                                                        bArrM16762j.getClass();
                                                        c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                                    } else {
                                                        c3442a = interfaceC1248f;
                                                    }
                                                    eVar2 = fVar.f12232b;
                                                    if (eVar2 != null) {
                                                        if (bArr2 != null) {
                                                            z23 = true;
                                                        } else {
                                                            z23 = false;
                                                        }
                                                        if (z23) {
                                                            String str1113 = eVar2.f12238h;
                                                            str1113.getClass();
                                                            bArrM16762j2 = C13019q.m16762j(str1113);
                                                        } else {
                                                            bArrM16762j2 = null;
                                                        }
                                                        boolean z3111119 = z23;
                                                        Uri uriM939d1112 = C0507V.m939d(str2, eVar2.f12231a);
                                                        C1255m.m2207u(uriM939d1112, "The uri must be set.");
                                                        C1256n c1256n1112 = new C1256n(uriM939d1112, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                        if (bArr2 != null) {
                                                            bArrM16762j2.getClass();
                                                            c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                        } else {
                                                            c3442a2 = interfaceC1248f;
                                                        }
                                                        z20 = z3111119;
                                                        interfaceC1248f2 = c3442a2;
                                                        c1256n = c1256n1112;
                                                    } else {
                                                        c1256n = null;
                                                        interfaceC1248f2 = null;
                                                        z20 = false;
                                                    }
                                                    long j3119 = j18 + j20;
                                                    long j31110 = j3119 + fVar.f12233c;
                                                    i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                                    if (c3448g != 0) {
                                                        c1256n2 = c3448g.f11570q;
                                                        if (c1256n != c1256n2) {
                                                            z21 = true;
                                                        } else {
                                                            z21 = true;
                                                        }
                                                        if (uriM5624c.equals(c3448g.f11566m)) {
                                                            z22 = false;
                                                        } else {
                                                            z22 = false;
                                                        }
                                                        if (z21) {
                                                            interfaceC3449h2 = null;
                                                        } else {
                                                            interfaceC3449h2 = null;
                                                        }
                                                        c20742g = c3448g.f11578y;
                                                        c0497k = c3448g.f11579z;
                                                        interfaceC3449h = interfaceC3449h2;
                                                    } else {
                                                        c20742g = new C20742g(null);
                                                        interfaceC3449h = null;
                                                        c0497k = new C0497K(10);
                                                    }
                                                    C20742g c20742g16 = c20742g;
                                                    boolean z31111110 = !z17;
                                                    sparseArray = (SparseArray) r20.f11524d.f11688a;
                                                    c0506u = (C0506U) sparseArray.get(i12);
                                                    if (c0506u == null) {
                                                        c0506u = new C0506U(9223372036854775806L);
                                                        sparseArray.put(i12, c0506u);
                                                    }
                                                    bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n1111, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason15, selectionData15, j3119, j31110, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z31111110, i12, fVar.f12241l, z3111117, c0506u, fVar.f12236f, interfaceC3449h, c20742g16, c0497k, z16, z15, r20.f11531k);
                                                }
                                            }
                                        }
                                    }
                                }
                                bVar4.f11542b = true;
                            }
                        }
                    }
                    z24 = bVar4.f11542b;
                    abstractC5728b = bVar4.f11541a;
                    uri = bVar4.f11543c;
                    if (z24) {
                        this.f11657t0 = j10;
                        this.f11660w0 = true;
                        return true;
                    }
                    if (abstractC5728b == null) {
                        if (uri != null) {
                            return false;
                        }
                        C3450i.this.f11594b.m5593q(uri);
                        return false;
                    }
                    if (abstractC5728b instanceof C3448g) {
                        c3448g2 = (C3448g) abstractC5728b;
                        arrayList = this.f11617L;
                        if (!arrayList.isEmpty()) {
                            if (!m5375r().m5348c()) {
                                m5374q(arrayList.size() - 1);
                            }
                            if (c3448g2.f11567n) {
                                while (size >= 0) {
                                    j21 = arrayList.get(size).f19355g;
                                    j22 = c3448g2.f19355g;
                                    if (j21 >= j22) {
                                        break;
                                        break;
                                    }
                                    if (j21 != j22) {
                                    }
                                }
                            }
                        }
                        this.f11615B0 = c3448g2;
                        this.f11643i0 = c3448g2.f19352d;
                        this.f11657t0 = C16311C.TIME_UNSET;
                        arrayList.add(c3448g2);
                        AbstractC6765E.b bVar7 = AbstractC6765E.f22962b;
                        aVar = new AbstractC6765E.a();
                        while (i13 < r6) {
                            aVar.m9111c(Integer.valueOf(bVar6.f16832q + bVar6.f16831p));
                        }
                        C6809l0 c6809l0M9128g2 = aVar.m9128g();
                        c3448g2.f11555D = this;
                        c3448g2.f11560I = c6809l0M9128g2;
                        bVarArr = this.f11625Y;
                        length = bVarArr.length;
                        i14 = 0;
                        while (i14 < length) {
                            bVar = bVarArr[i14];
                            bVar.getClass();
                            bVar.f16811E = c3448g2.f11564k;
                            if (c3448g2.f11563L) {
                                i15 = 1;
                                bVar.f16815I = true;
                            } else {
                                i15 = 1;
                            }
                            i14 += i15;
                        }
                    }
                    this.f11624X = abstractC5728b;
                    c7036j.m9539d(abstractC5728b, this, this.f11646k.getMinimumLoadableRetryCount(abstractC5728b.f19351c));
                    return true;
                }
                j14 = j29;
                j15 = j27;
                jMax3 = j14;
                InterfaceC5731e[] interfaceC5731eArrM5340b2 = c3447f.m5340b(c3448g3, j11);
                if (iM32106b != -1) {
                    InterfaceC6600q interfaceC6600q2 = c3447f.f11538r;
                    j16 = j11;
                    if (interfaceC6600q2.mo8920a(interfaceC6600q2.indexOf(iM32106b), SystemClock.elapsedRealtime())) {
                    }
                    boolean z321 = z29;
                    i10 = iM32106b;
                    c3448g = c3448g3;
                    c3447f.f11538r.mo5345b(j15, jMax5, jMax3, list, interfaceC5731eArrM5340b2);
                    selectedIndexInTrackGroup = c3447f.f11538r.getSelectedIndexInTrackGroup();
                    if (i10 != selectedIndexInTrackGroup) {
                        z12 = z10;
                    } else {
                        z12 = false;
                    }
                    c3611mArr = c3447f.f11525e;
                    uriM5624c = c3611mArr[selectedIndexInTrackGroup].m5624c();
                    c3600b = c3447f.f11527g;
                    if (c3600b.m5590n(uriM5624c)) {
                        bVar4.f11543c = uriM5624c;
                        c3447f.f11536p = uriM5624c;
                    } else {
                        c3602dM5584g = c3600b.m5584g(uriM5624c, z10);
                        c3602dM5584g.getClass();
                        c3447f.f11537q = c3602dM5584g.f12279c;
                        if (c3602dM5584g.f12169o) {
                            j17 = j10;
                        } else {
                            j17 = (c3602dM5584g.f12162h + c3602dM5584g.f12175u) - c3600b.f12125U;
                        }
                        c3447f.f11539s = j17;
                        j18 = c3602dM5584g.f12162h - c3600b.f12125U;
                        Pair<Long, Integer> pairM5343e5 = c3447f.m5343e(c3448g, z12, c3602dM5584g, j18, j16);
                        jLongValue = ((Long) pairM5343e5.first).longValue();
                        iIntValue = ((Integer) pairM5343e5.second).intValue();
                        if (z12) {
                            Uri uriM5624c4 = c3611mArr[i10].m5624c();
                            C3602d c3602dM5584g4 = c3600b.m5584g(uriM5624c4, true);
                            c3602dM5584g4.getClass();
                            j18 = c3602dM5584g4.f12162h - c3600b.f12125U;
                            Pair<Long, Integer> pairM5343e6 = c3447f.m5343e(c3448g, false, c3602dM5584g4, j18, j16);
                            long jLongValue4 = ((Long) pairM5343e6.first).longValue();
                            iIntValue = ((Integer) pairM5343e6.second).intValue();
                            uriM5624c = uriM5624c4;
                            jLongValue = jLongValue4;
                            c3602dM5584g = c3602dM5584g4;
                            selectedIndexInTrackGroup = i10;
                        }
                        if (selectedIndexInTrackGroup != i10) {
                            c3600b.m5582b(c3611mArr[i10].m5624c());
                        }
                        j19 = c3602dM5584g.f12165k;
                        if (jLongValue < j19) {
                            c3447f.f11534n = new C4979b();
                        } else {
                            eVarM5338f2 = C3447f.m5338f(c3602dM5584g, jLongValue, iIntValue);
                            if (eVarM5338f2 != null) {
                                r20.f11536p = null;
                                SystemClock.elapsedRealtime();
                                fVar = eVarM5338f2.f11547a;
                                eVar = fVar.f12232b;
                                if (eVar != null) {
                                    uriM939d = null;
                                } else {
                                    uriM939d = null;
                                }
                                aVarM5344g = r20.m5344g(uriM939d, selectedIndexInTrackGroup, true);
                                bVar4.f11541a = aVarM5344g;
                                if (aVarM5344g == null) {
                                    str = fVar.f12237g;
                                    if (str == null) {
                                        uriM939d2 = null;
                                    } else {
                                        uriM939d2 = C0507V.m939d(c3602dM5584g.f12277a, str);
                                    }
                                    aVarM5344g2 = r20.m5344g(uriM939d2, selectedIndexInTrackGroup, false);
                                    bVar4.f11541a = aVarM5344g2;
                                    if (aVarM5344g2 == null) {
                                        z13 = fVar instanceof C3602d.c;
                                        z14 = c3602dM5584g.f12279c;
                                        if (z13) {
                                            z15 = z14;
                                        } else if (((C3602d.c) fVar).f12224x) {
                                            z15 = true;
                                        } else {
                                            z15 = true;
                                        }
                                        j20 = fVar.f12235e;
                                        if (c3448g == 0) {
                                            AtomicInteger atomicInteger110 = C3448g.f11551M;
                                        } else {
                                            if (uriM5624c.equals(c3448g.f11566m)) {
                                                if (z15) {
                                                }
                                            } else if (z15) {
                                            }
                                            z17 = eVarM5338f2.f11550d;
                                            if (z16) {
                                                c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                                int selectionReason16 = r20.f11538r.getSelectionReason();
                                                Object selectionData16 = r20.f11538r.getSelectionData();
                                                boolean z31111111 = r20.f11532l;
                                                c0201s = r20.f11530j;
                                                if (uriM939d2 == null) {
                                                    c0201s.getClass();
                                                    bArr = null;
                                                } else {
                                                    bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                                }
                                                if (uriM939d == null) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                                }
                                                AtomicInteger atomicInteger111 = C3448g.f11551M;
                                                if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                    z18 = true;
                                                } else {
                                                    z18 = false;
                                                }
                                                map = Collections.EMPTY_MAP;
                                                str2 = c3602dM5584g.f12277a;
                                                boolean z31111112 = z18;
                                                Uri uriM939d1113 = C0507V.m939d(str2, fVar.f12231a);
                                                if (z17) {
                                                    i11 = 8;
                                                } else {
                                                    i11 = 8;
                                                }
                                                C1255m.m2207u(uriM939d1113, "The uri must be set.");
                                                C1256n c1256n1113 = new C1256n(uriM939d1113, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                                if (bArr != null) {
                                                    z19 = true;
                                                } else {
                                                    z19 = false;
                                                }
                                                if (z19) {
                                                    String str1114 = fVar.f12238h;
                                                    str1114.getClass();
                                                    bArrM16762j = C13019q.m16762j(str1114);
                                                } else {
                                                    bArrM16762j = null;
                                                }
                                                interfaceC1248f = r20.f11522b;
                                                if (bArr != null) {
                                                    bArrM16762j.getClass();
                                                    c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                                } else {
                                                    c3442a = interfaceC1248f;
                                                }
                                                eVar2 = fVar.f12232b;
                                                if (eVar2 != null) {
                                                    if (bArr2 != null) {
                                                        z23 = true;
                                                    } else {
                                                        z23 = false;
                                                    }
                                                    if (z23) {
                                                        String str1115 = eVar2.f12238h;
                                                        str1115.getClass();
                                                        bArrM16762j2 = C13019q.m16762j(str1115);
                                                    } else {
                                                        bArrM16762j2 = null;
                                                    }
                                                    boolean z31111113 = z23;
                                                    Uri uriM939d1114 = C0507V.m939d(str2, eVar2.f12231a);
                                                    C1255m.m2207u(uriM939d1114, "The uri must be set.");
                                                    C1256n c1256n1114 = new C1256n(uriM939d1114, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                    if (bArr2 != null) {
                                                        bArrM16762j2.getClass();
                                                        c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                    } else {
                                                        c3442a2 = interfaceC1248f;
                                                    }
                                                    z20 = z31111113;
                                                    interfaceC1248f2 = c3442a2;
                                                    c1256n = c1256n1114;
                                                } else {
                                                    c1256n = null;
                                                    interfaceC1248f2 = null;
                                                    z20 = false;
                                                }
                                                long j31111 = j18 + j20;
                                                long j31112 = j31111 + fVar.f12233c;
                                                i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                                if (c3448g != 0) {
                                                    c1256n2 = c3448g.f11570q;
                                                    if (c1256n != c1256n2) {
                                                        z21 = true;
                                                    } else {
                                                        z21 = true;
                                                    }
                                                    if (uriM5624c.equals(c3448g.f11566m)) {
                                                        z22 = false;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    if (z21) {
                                                        interfaceC3449h2 = null;
                                                    } else {
                                                        interfaceC3449h2 = null;
                                                    }
                                                    c20742g = c3448g.f11578y;
                                                    c0497k = c3448g.f11579z;
                                                    interfaceC3449h = interfaceC3449h2;
                                                } else {
                                                    c20742g = new C20742g(null);
                                                    interfaceC3449h = null;
                                                    c0497k = new C0497K(10);
                                                }
                                                C20742g c20742g17 = c20742g;
                                                boolean z31111114 = !z17;
                                                sparseArray = (SparseArray) r20.f11524d.f11688a;
                                                c0506u = (C0506U) sparseArray.get(i12);
                                                if (c0506u == null) {
                                                    c0506u = new C0506U(9223372036854775806L);
                                                    sparseArray.put(i12, c0506u);
                                                }
                                                bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n1113, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason16, selectionData16, j31111, j31112, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z31111114, i12, fVar.f12241l, z31111111, c0506u, fVar.f12236f, interfaceC3449h, c20742g17, c0497k, z16, z15, r20.f11531k);
                                            } else {
                                                c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                                int selectionReason17 = r20.f11538r.getSelectionReason();
                                                Object selectionData17 = r20.f11538r.getSelectionData();
                                                boolean z31111115 = r20.f11532l;
                                                c0201s = r20.f11530j;
                                                if (uriM939d2 == null) {
                                                    c0201s.getClass();
                                                    bArr = null;
                                                } else {
                                                    bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                                }
                                                if (uriM939d == null) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                                }
                                                AtomicInteger atomicInteger112 = C3448g.f11551M;
                                                if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                    z18 = true;
                                                } else {
                                                    z18 = false;
                                                }
                                                map = Collections.EMPTY_MAP;
                                                str2 = c3602dM5584g.f12277a;
                                                boolean z31111116 = z18;
                                                Uri uriM939d1115 = C0507V.m939d(str2, fVar.f12231a);
                                                if (z17) {
                                                    i11 = 8;
                                                } else {
                                                    i11 = 8;
                                                }
                                                C1255m.m2207u(uriM939d1115, "The uri must be set.");
                                                C1256n c1256n1115 = new C1256n(uriM939d1115, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                                if (bArr != null) {
                                                    z19 = true;
                                                } else {
                                                    z19 = false;
                                                }
                                                if (z19) {
                                                    String str1116 = fVar.f12238h;
                                                    str1116.getClass();
                                                    bArrM16762j = C13019q.m16762j(str1116);
                                                } else {
                                                    bArrM16762j = null;
                                                }
                                                interfaceC1248f = r20.f11522b;
                                                if (bArr != null) {
                                                    bArrM16762j.getClass();
                                                    c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                                } else {
                                                    c3442a = interfaceC1248f;
                                                }
                                                eVar2 = fVar.f12232b;
                                                if (eVar2 != null) {
                                                    if (bArr2 != null) {
                                                        z23 = true;
                                                    } else {
                                                        z23 = false;
                                                    }
                                                    if (z23) {
                                                        String str1117 = eVar2.f12238h;
                                                        str1117.getClass();
                                                        bArrM16762j2 = C13019q.m16762j(str1117);
                                                    } else {
                                                        bArrM16762j2 = null;
                                                    }
                                                    boolean z31111117 = z23;
                                                    Uri uriM939d1116 = C0507V.m939d(str2, eVar2.f12231a);
                                                    C1255m.m2207u(uriM939d1116, "The uri must be set.");
                                                    C1256n c1256n1116 = new C1256n(uriM939d1116, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                    if (bArr2 != null) {
                                                        bArrM16762j2.getClass();
                                                        c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                    } else {
                                                        c3442a2 = interfaceC1248f;
                                                    }
                                                    z20 = z31111117;
                                                    interfaceC1248f2 = c3442a2;
                                                    c1256n = c1256n1116;
                                                } else {
                                                    c1256n = null;
                                                    interfaceC1248f2 = null;
                                                    z20 = false;
                                                }
                                                long j31113 = j18 + j20;
                                                long j31114 = j31113 + fVar.f12233c;
                                                i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                                if (c3448g != 0) {
                                                    c1256n2 = c3448g.f11570q;
                                                    if (c1256n != c1256n2) {
                                                        z21 = true;
                                                    } else {
                                                        z21 = true;
                                                    }
                                                    if (uriM5624c.equals(c3448g.f11566m)) {
                                                        z22 = false;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    if (z21) {
                                                        interfaceC3449h2 = null;
                                                    } else {
                                                        interfaceC3449h2 = null;
                                                    }
                                                    c20742g = c3448g.f11578y;
                                                    c0497k = c3448g.f11579z;
                                                    interfaceC3449h = interfaceC3449h2;
                                                } else {
                                                    c20742g = new C20742g(null);
                                                    interfaceC3449h = null;
                                                    c0497k = new C0497K(10);
                                                }
                                                C20742g c20742g18 = c20742g;
                                                boolean z31111118 = !z17;
                                                sparseArray = (SparseArray) r20.f11524d.f11688a;
                                                c0506u = (C0506U) sparseArray.get(i12);
                                                if (c0506u == null) {
                                                    c0506u = new C0506U(9223372036854775806L);
                                                    sparseArray.put(i12, c0506u);
                                                }
                                                bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n1115, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason17, selectionData17, j31113, j31114, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z31111118, i12, fVar.f12241l, z31111115, c0506u, fVar.f12236f, interfaceC3449h, c20742g18, c0497k, z16, z15, r20.f11531k);
                                            }
                                        }
                                        z17 = eVarM5338f2.f11550d;
                                        if (z16) {
                                            c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                            int selectionReason18 = r20.f11538r.getSelectionReason();
                                            Object selectionData18 = r20.f11538r.getSelectionData();
                                            boolean z31111119 = r20.f11532l;
                                            c0201s = r20.f11530j;
                                            if (uriM939d2 == null) {
                                                c0201s.getClass();
                                                bArr = null;
                                            } else {
                                                bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                            }
                                            if (uriM939d == null) {
                                                bArr2 = null;
                                            } else {
                                                bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                            }
                                            AtomicInteger atomicInteger113 = C3448g.f11551M;
                                            if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                z18 = true;
                                            } else {
                                                z18 = false;
                                            }
                                            map = Collections.EMPTY_MAP;
                                            str2 = c3602dM5584g.f12277a;
                                            boolean z311111110 = z18;
                                            Uri uriM939d1117 = C0507V.m939d(str2, fVar.f12231a);
                                            if (z17) {
                                                i11 = 8;
                                            } else {
                                                i11 = 8;
                                            }
                                            C1255m.m2207u(uriM939d1117, "The uri must be set.");
                                            C1256n c1256n1117 = new C1256n(uriM939d1117, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                            if (bArr != null) {
                                                z19 = true;
                                            } else {
                                                z19 = false;
                                            }
                                            if (z19) {
                                                String str1118 = fVar.f12238h;
                                                str1118.getClass();
                                                bArrM16762j = C13019q.m16762j(str1118);
                                            } else {
                                                bArrM16762j = null;
                                            }
                                            interfaceC1248f = r20.f11522b;
                                            if (bArr != null) {
                                                bArrM16762j.getClass();
                                                c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                            } else {
                                                c3442a = interfaceC1248f;
                                            }
                                            eVar2 = fVar.f12232b;
                                            if (eVar2 != null) {
                                                if (bArr2 != null) {
                                                    z23 = true;
                                                } else {
                                                    z23 = false;
                                                }
                                                if (z23) {
                                                    String str1119 = eVar2.f12238h;
                                                    str1119.getClass();
                                                    bArrM16762j2 = C13019q.m16762j(str1119);
                                                } else {
                                                    bArrM16762j2 = null;
                                                }
                                                boolean z311111111 = z23;
                                                Uri uriM939d1118 = C0507V.m939d(str2, eVar2.f12231a);
                                                C1255m.m2207u(uriM939d1118, "The uri must be set.");
                                                C1256n c1256n1118 = new C1256n(uriM939d1118, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                if (bArr2 != null) {
                                                    bArrM16762j2.getClass();
                                                    c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                } else {
                                                    c3442a2 = interfaceC1248f;
                                                }
                                                z20 = z311111111;
                                                interfaceC1248f2 = c3442a2;
                                                c1256n = c1256n1118;
                                            } else {
                                                c1256n = null;
                                                interfaceC1248f2 = null;
                                                z20 = false;
                                            }
                                            long j31115 = j18 + j20;
                                            long j31116 = j31115 + fVar.f12233c;
                                            i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                            if (c3448g != 0) {
                                                c1256n2 = c3448g.f11570q;
                                                if (c1256n != c1256n2) {
                                                    z21 = true;
                                                } else {
                                                    z21 = true;
                                                }
                                                if (uriM5624c.equals(c3448g.f11566m)) {
                                                    z22 = false;
                                                } else {
                                                    z22 = false;
                                                }
                                                if (z21) {
                                                    interfaceC3449h2 = null;
                                                } else {
                                                    interfaceC3449h2 = null;
                                                }
                                                c20742g = c3448g.f11578y;
                                                c0497k = c3448g.f11579z;
                                                interfaceC3449h = interfaceC3449h2;
                                            } else {
                                                c20742g = new C20742g(null);
                                                interfaceC3449h = null;
                                                c0497k = new C0497K(10);
                                            }
                                            C20742g c20742g19 = c20742g;
                                            boolean z311111112 = !z17;
                                            sparseArray = (SparseArray) r20.f11524d.f11688a;
                                            c0506u = (C0506U) sparseArray.get(i12);
                                            if (c0506u == null) {
                                                c0506u = new C0506U(9223372036854775806L);
                                                sparseArray.put(i12, c0506u);
                                            }
                                            bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n1117, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason18, selectionData18, j31115, j31116, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z311111112, i12, fVar.f12241l, z31111119, c0506u, fVar.f12236f, interfaceC3449h, c20742g19, c0497k, z16, z15, r20.f11531k);
                                        } else {
                                            c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                            int selectionReason19 = r20.f11538r.getSelectionReason();
                                            Object selectionData19 = r20.f11538r.getSelectionData();
                                            boolean z311111113 = r20.f11532l;
                                            c0201s = r20.f11530j;
                                            if (uriM939d2 == null) {
                                                c0201s.getClass();
                                                bArr = null;
                                            } else {
                                                bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                            }
                                            if (uriM939d == null) {
                                                bArr2 = null;
                                            } else {
                                                bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                            }
                                            AtomicInteger atomicInteger114 = C3448g.f11551M;
                                            if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                z18 = true;
                                            } else {
                                                z18 = false;
                                            }
                                            map = Collections.EMPTY_MAP;
                                            str2 = c3602dM5584g.f12277a;
                                            boolean z311111114 = z18;
                                            Uri uriM939d1119 = C0507V.m939d(str2, fVar.f12231a);
                                            if (z17) {
                                                i11 = 8;
                                            } else {
                                                i11 = 8;
                                            }
                                            C1255m.m2207u(uriM939d1119, "The uri must be set.");
                                            C1256n c1256n1119 = new C1256n(uriM939d1119, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                            if (bArr != null) {
                                                z19 = true;
                                            } else {
                                                z19 = false;
                                            }
                                            if (z19) {
                                                String str11110 = fVar.f12238h;
                                                str11110.getClass();
                                                bArrM16762j = C13019q.m16762j(str11110);
                                            } else {
                                                bArrM16762j = null;
                                            }
                                            interfaceC1248f = r20.f11522b;
                                            if (bArr != null) {
                                                bArrM16762j.getClass();
                                                c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                            } else {
                                                c3442a = interfaceC1248f;
                                            }
                                            eVar2 = fVar.f12232b;
                                            if (eVar2 != null) {
                                                if (bArr2 != null) {
                                                    z23 = true;
                                                } else {
                                                    z23 = false;
                                                }
                                                if (z23) {
                                                    String str11111 = eVar2.f12238h;
                                                    str11111.getClass();
                                                    bArrM16762j2 = C13019q.m16762j(str11111);
                                                } else {
                                                    bArrM16762j2 = null;
                                                }
                                                boolean z311111115 = z23;
                                                Uri uriM939d11110 = C0507V.m939d(str2, eVar2.f12231a);
                                                C1255m.m2207u(uriM939d11110, "The uri must be set.");
                                                C1256n c1256n11110 = new C1256n(uriM939d11110, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                if (bArr2 != null) {
                                                    bArrM16762j2.getClass();
                                                    c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                } else {
                                                    c3442a2 = interfaceC1248f;
                                                }
                                                z20 = z311111115;
                                                interfaceC1248f2 = c3442a2;
                                                c1256n = c1256n11110;
                                            } else {
                                                c1256n = null;
                                                interfaceC1248f2 = null;
                                                z20 = false;
                                            }
                                            long j31117 = j18 + j20;
                                            long j31118 = j31117 + fVar.f12233c;
                                            i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                            if (c3448g != 0) {
                                                c1256n2 = c3448g.f11570q;
                                                if (c1256n != c1256n2) {
                                                    z21 = true;
                                                } else {
                                                    z21 = true;
                                                }
                                                if (uriM5624c.equals(c3448g.f11566m)) {
                                                    z22 = false;
                                                } else {
                                                    z22 = false;
                                                }
                                                if (z21) {
                                                    interfaceC3449h2 = null;
                                                } else {
                                                    interfaceC3449h2 = null;
                                                }
                                                c20742g = c3448g.f11578y;
                                                c0497k = c3448g.f11579z;
                                                interfaceC3449h = interfaceC3449h2;
                                            } else {
                                                c20742g = new C20742g(null);
                                                interfaceC3449h = null;
                                                c0497k = new C0497K(10);
                                            }
                                            C20742g c20742g110 = c20742g;
                                            boolean z311111116 = !z17;
                                            sparseArray = (SparseArray) r20.f11524d.f11688a;
                                            c0506u = (C0506U) sparseArray.get(i12);
                                            if (c0506u == null) {
                                                c0506u = new C0506U(9223372036854775806L);
                                                sparseArray.put(i12, c0506u);
                                            }
                                            bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n1119, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason19, selectionData19, j31117, j31118, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z311111116, i12, fVar.f12241l, z311111113, c0506u, fVar.f12236f, interfaceC3449h, c20742g110, c0497k, z16, z15, r20.f11531k);
                                        }
                                    }
                                }
                            } else if (c3602dM5584g.f12169o) {
                                bVar4.f11543c = uriM5624c;
                                r20.f11536p = uriM5624c;
                            } else {
                                if (!z28) {
                                    abstractC6765E = c3602dM5584g.f12172r;
                                    if (abstractC6765E.isEmpty()) {
                                        eVarM5338f2 = new C3447f.e((C3602d.f) C5173M.m7511d(abstractC6765E), (j19 + ((long) abstractC6765E.size())) - 1, -1);
                                        r20.f11536p = null;
                                        SystemClock.elapsedRealtime();
                                        fVar = eVarM5338f2.f11547a;
                                        eVar = fVar.f12232b;
                                        if (eVar != null) {
                                            uriM939d = null;
                                        } else {
                                            uriM939d = null;
                                        }
                                        aVarM5344g = r20.m5344g(uriM939d, selectedIndexInTrackGroup, true);
                                        bVar4.f11541a = aVarM5344g;
                                        if (aVarM5344g == null) {
                                            str = fVar.f12237g;
                                            if (str == null) {
                                                uriM939d2 = null;
                                            } else {
                                                uriM939d2 = C0507V.m939d(c3602dM5584g.f12277a, str);
                                            }
                                            aVarM5344g2 = r20.m5344g(uriM939d2, selectedIndexInTrackGroup, false);
                                            bVar4.f11541a = aVarM5344g2;
                                            if (aVarM5344g2 == null) {
                                                z13 = fVar instanceof C3602d.c;
                                                z14 = c3602dM5584g.f12279c;
                                                if (z13) {
                                                    z15 = z14;
                                                } else if (((C3602d.c) fVar).f12224x) {
                                                    z15 = true;
                                                } else {
                                                    z15 = true;
                                                }
                                                j20 = fVar.f12235e;
                                                if (c3448g == 0) {
                                                    AtomicInteger atomicInteger115 = C3448g.f11551M;
                                                } else {
                                                    if (uriM5624c.equals(c3448g.f11566m)) {
                                                        if (z15) {
                                                        }
                                                    } else if (z15) {
                                                    }
                                                    z17 = eVarM5338f2.f11550d;
                                                    if (z16) {
                                                        c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                                        int selectionReason110 = r20.f11538r.getSelectionReason();
                                                        Object selectionData110 = r20.f11538r.getSelectionData();
                                                        boolean z311111117 = r20.f11532l;
                                                        c0201s = r20.f11530j;
                                                        if (uriM939d2 == null) {
                                                            c0201s.getClass();
                                                            bArr = null;
                                                        } else {
                                                            bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                                        }
                                                        if (uriM939d == null) {
                                                            bArr2 = null;
                                                        } else {
                                                            bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                                        }
                                                        AtomicInteger atomicInteger116 = C3448g.f11551M;
                                                        if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                            z18 = true;
                                                        } else {
                                                            z18 = false;
                                                        }
                                                        map = Collections.EMPTY_MAP;
                                                        str2 = c3602dM5584g.f12277a;
                                                        boolean z311111118 = z18;
                                                        Uri uriM939d11111 = C0507V.m939d(str2, fVar.f12231a);
                                                        if (z17) {
                                                            i11 = 8;
                                                        } else {
                                                            i11 = 8;
                                                        }
                                                        C1255m.m2207u(uriM939d11111, "The uri must be set.");
                                                        C1256n c1256n11111 = new C1256n(uriM939d11111, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                                        if (bArr != null) {
                                                            z19 = true;
                                                        } else {
                                                            z19 = false;
                                                        }
                                                        if (z19) {
                                                            String str11112 = fVar.f12238h;
                                                            str11112.getClass();
                                                            bArrM16762j = C13019q.m16762j(str11112);
                                                        } else {
                                                            bArrM16762j = null;
                                                        }
                                                        interfaceC1248f = r20.f11522b;
                                                        if (bArr != null) {
                                                            bArrM16762j.getClass();
                                                            c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                                        } else {
                                                            c3442a = interfaceC1248f;
                                                        }
                                                        eVar2 = fVar.f12232b;
                                                        if (eVar2 != null) {
                                                            if (bArr2 != null) {
                                                                z23 = true;
                                                            } else {
                                                                z23 = false;
                                                            }
                                                            if (z23) {
                                                                String str11113 = eVar2.f12238h;
                                                                str11113.getClass();
                                                                bArrM16762j2 = C13019q.m16762j(str11113);
                                                            } else {
                                                                bArrM16762j2 = null;
                                                            }
                                                            boolean z311111119 = z23;
                                                            Uri uriM939d11112 = C0507V.m939d(str2, eVar2.f12231a);
                                                            C1255m.m2207u(uriM939d11112, "The uri must be set.");
                                                            C1256n c1256n11112 = new C1256n(uriM939d11112, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                            if (bArr2 != null) {
                                                                bArrM16762j2.getClass();
                                                                c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                            } else {
                                                                c3442a2 = interfaceC1248f;
                                                            }
                                                            z20 = z311111119;
                                                            interfaceC1248f2 = c3442a2;
                                                            c1256n = c1256n11112;
                                                        } else {
                                                            c1256n = null;
                                                            interfaceC1248f2 = null;
                                                            z20 = false;
                                                        }
                                                        long j31119 = j18 + j20;
                                                        long j311110 = j31119 + fVar.f12233c;
                                                        i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                                        if (c3448g != 0) {
                                                            c1256n2 = c3448g.f11570q;
                                                            if (c1256n != c1256n2) {
                                                                z21 = true;
                                                            } else {
                                                                z21 = true;
                                                            }
                                                            if (uriM5624c.equals(c3448g.f11566m)) {
                                                                z22 = false;
                                                            } else {
                                                                z22 = false;
                                                            }
                                                            if (z21) {
                                                                interfaceC3449h2 = null;
                                                            } else {
                                                                interfaceC3449h2 = null;
                                                            }
                                                            c20742g = c3448g.f11578y;
                                                            c0497k = c3448g.f11579z;
                                                            interfaceC3449h = interfaceC3449h2;
                                                        } else {
                                                            c20742g = new C20742g(null);
                                                            interfaceC3449h = null;
                                                            c0497k = new C0497K(10);
                                                        }
                                                        C20742g c20742g111 = c20742g;
                                                        boolean z3111111110 = !z17;
                                                        sparseArray = (SparseArray) r20.f11524d.f11688a;
                                                        c0506u = (C0506U) sparseArray.get(i12);
                                                        if (c0506u == null) {
                                                            c0506u = new C0506U(9223372036854775806L);
                                                            sparseArray.put(i12, c0506u);
                                                        }
                                                        bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n11111, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason110, selectionData110, j31119, j311110, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z3111111110, i12, fVar.f12241l, z311111117, c0506u, fVar.f12236f, interfaceC3449h, c20742g111, c0497k, z16, z15, r20.f11531k);
                                                    } else {
                                                        c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                                        int selectionReason111 = r20.f11538r.getSelectionReason();
                                                        Object selectionData111 = r20.f11538r.getSelectionData();
                                                        boolean z3111111111 = r20.f11532l;
                                                        c0201s = r20.f11530j;
                                                        if (uriM939d2 == null) {
                                                            c0201s.getClass();
                                                            bArr = null;
                                                        } else {
                                                            bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                                        }
                                                        if (uriM939d == null) {
                                                            bArr2 = null;
                                                        } else {
                                                            bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                                        }
                                                        AtomicInteger atomicInteger117 = C3448g.f11551M;
                                                        if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                            z18 = true;
                                                        } else {
                                                            z18 = false;
                                                        }
                                                        map = Collections.EMPTY_MAP;
                                                        str2 = c3602dM5584g.f12277a;
                                                        boolean z3111111112 = z18;
                                                        Uri uriM939d11113 = C0507V.m939d(str2, fVar.f12231a);
                                                        if (z17) {
                                                            i11 = 8;
                                                        } else {
                                                            i11 = 8;
                                                        }
                                                        C1255m.m2207u(uriM939d11113, "The uri must be set.");
                                                        C1256n c1256n11113 = new C1256n(uriM939d11113, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                                        if (bArr != null) {
                                                            z19 = true;
                                                        } else {
                                                            z19 = false;
                                                        }
                                                        if (z19) {
                                                            String str11114 = fVar.f12238h;
                                                            str11114.getClass();
                                                            bArrM16762j = C13019q.m16762j(str11114);
                                                        } else {
                                                            bArrM16762j = null;
                                                        }
                                                        interfaceC1248f = r20.f11522b;
                                                        if (bArr != null) {
                                                            bArrM16762j.getClass();
                                                            c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                                        } else {
                                                            c3442a = interfaceC1248f;
                                                        }
                                                        eVar2 = fVar.f12232b;
                                                        if (eVar2 != null) {
                                                            if (bArr2 != null) {
                                                                z23 = true;
                                                            } else {
                                                                z23 = false;
                                                            }
                                                            if (z23) {
                                                                String str11115 = eVar2.f12238h;
                                                                str11115.getClass();
                                                                bArrM16762j2 = C13019q.m16762j(str11115);
                                                            } else {
                                                                bArrM16762j2 = null;
                                                            }
                                                            boolean z3111111113 = z23;
                                                            Uri uriM939d11114 = C0507V.m939d(str2, eVar2.f12231a);
                                                            C1255m.m2207u(uriM939d11114, "The uri must be set.");
                                                            C1256n c1256n11114 = new C1256n(uriM939d11114, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                            if (bArr2 != null) {
                                                                bArrM16762j2.getClass();
                                                                c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                            } else {
                                                                c3442a2 = interfaceC1248f;
                                                            }
                                                            z20 = z3111111113;
                                                            interfaceC1248f2 = c3442a2;
                                                            c1256n = c1256n11114;
                                                        } else {
                                                            c1256n = null;
                                                            interfaceC1248f2 = null;
                                                            z20 = false;
                                                        }
                                                        long j311111 = j18 + j20;
                                                        long j311112 = j311111 + fVar.f12233c;
                                                        i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                                        if (c3448g != 0) {
                                                            c1256n2 = c3448g.f11570q;
                                                            if (c1256n != c1256n2) {
                                                                z21 = true;
                                                            } else {
                                                                z21 = true;
                                                            }
                                                            if (uriM5624c.equals(c3448g.f11566m)) {
                                                                z22 = false;
                                                            } else {
                                                                z22 = false;
                                                            }
                                                            if (z21) {
                                                                interfaceC3449h2 = null;
                                                            } else {
                                                                interfaceC3449h2 = null;
                                                            }
                                                            c20742g = c3448g.f11578y;
                                                            c0497k = c3448g.f11579z;
                                                            interfaceC3449h = interfaceC3449h2;
                                                        } else {
                                                            c20742g = new C20742g(null);
                                                            interfaceC3449h = null;
                                                            c0497k = new C0497K(10);
                                                        }
                                                        C20742g c20742g112 = c20742g;
                                                        boolean z3111111114 = !z17;
                                                        sparseArray = (SparseArray) r20.f11524d.f11688a;
                                                        c0506u = (C0506U) sparseArray.get(i12);
                                                        if (c0506u == null) {
                                                            c0506u = new C0506U(9223372036854775806L);
                                                            sparseArray.put(i12, c0506u);
                                                        }
                                                        bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n11113, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason111, selectionData111, j311111, j311112, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z3111111114, i12, fVar.f12241l, z3111111111, c0506u, fVar.f12236f, interfaceC3449h, c20742g112, c0497k, z16, z15, r20.f11531k);
                                                    }
                                                }
                                                z17 = eVarM5338f2.f11550d;
                                                if (z16) {
                                                    c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                                    int selectionReason112 = r20.f11538r.getSelectionReason();
                                                    Object selectionData112 = r20.f11538r.getSelectionData();
                                                    boolean z3111111115 = r20.f11532l;
                                                    c0201s = r20.f11530j;
                                                    if (uriM939d2 == null) {
                                                        c0201s.getClass();
                                                        bArr = null;
                                                    } else {
                                                        bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                                    }
                                                    if (uriM939d == null) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                                    }
                                                    AtomicInteger atomicInteger118 = C3448g.f11551M;
                                                    if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                        z18 = true;
                                                    } else {
                                                        z18 = false;
                                                    }
                                                    map = Collections.EMPTY_MAP;
                                                    str2 = c3602dM5584g.f12277a;
                                                    boolean z3111111116 = z18;
                                                    Uri uriM939d11115 = C0507V.m939d(str2, fVar.f12231a);
                                                    if (z17) {
                                                        i11 = 8;
                                                    } else {
                                                        i11 = 8;
                                                    }
                                                    C1255m.m2207u(uriM939d11115, "The uri must be set.");
                                                    C1256n c1256n11115 = new C1256n(uriM939d11115, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                                    if (bArr != null) {
                                                        z19 = true;
                                                    } else {
                                                        z19 = false;
                                                    }
                                                    if (z19) {
                                                        String str11116 = fVar.f12238h;
                                                        str11116.getClass();
                                                        bArrM16762j = C13019q.m16762j(str11116);
                                                    } else {
                                                        bArrM16762j = null;
                                                    }
                                                    interfaceC1248f = r20.f11522b;
                                                    if (bArr != null) {
                                                        bArrM16762j.getClass();
                                                        c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                                    } else {
                                                        c3442a = interfaceC1248f;
                                                    }
                                                    eVar2 = fVar.f12232b;
                                                    if (eVar2 != null) {
                                                        if (bArr2 != null) {
                                                            z23 = true;
                                                        } else {
                                                            z23 = false;
                                                        }
                                                        if (z23) {
                                                            String str11117 = eVar2.f12238h;
                                                            str11117.getClass();
                                                            bArrM16762j2 = C13019q.m16762j(str11117);
                                                        } else {
                                                            bArrM16762j2 = null;
                                                        }
                                                        boolean z3111111117 = z23;
                                                        Uri uriM939d11116 = C0507V.m939d(str2, eVar2.f12231a);
                                                        C1255m.m2207u(uriM939d11116, "The uri must be set.");
                                                        C1256n c1256n11116 = new C1256n(uriM939d11116, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                        if (bArr2 != null) {
                                                            bArrM16762j2.getClass();
                                                            c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                        } else {
                                                            c3442a2 = interfaceC1248f;
                                                        }
                                                        z20 = z3111111117;
                                                        interfaceC1248f2 = c3442a2;
                                                        c1256n = c1256n11116;
                                                    } else {
                                                        c1256n = null;
                                                        interfaceC1248f2 = null;
                                                        z20 = false;
                                                    }
                                                    long j311113 = j18 + j20;
                                                    long j311114 = j311113 + fVar.f12233c;
                                                    i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                                    if (c3448g != 0) {
                                                        c1256n2 = c3448g.f11570q;
                                                        if (c1256n != c1256n2) {
                                                            z21 = true;
                                                        } else {
                                                            z21 = true;
                                                        }
                                                        if (uriM5624c.equals(c3448g.f11566m)) {
                                                            z22 = false;
                                                        } else {
                                                            z22 = false;
                                                        }
                                                        if (z21) {
                                                            interfaceC3449h2 = null;
                                                        } else {
                                                            interfaceC3449h2 = null;
                                                        }
                                                        c20742g = c3448g.f11578y;
                                                        c0497k = c3448g.f11579z;
                                                        interfaceC3449h = interfaceC3449h2;
                                                    } else {
                                                        c20742g = new C20742g(null);
                                                        interfaceC3449h = null;
                                                        c0497k = new C0497K(10);
                                                    }
                                                    C20742g c20742g113 = c20742g;
                                                    boolean z3111111118 = !z17;
                                                    sparseArray = (SparseArray) r20.f11524d.f11688a;
                                                    c0506u = (C0506U) sparseArray.get(i12);
                                                    if (c0506u == null) {
                                                        c0506u = new C0506U(9223372036854775806L);
                                                        sparseArray.put(i12, c0506u);
                                                    }
                                                    bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n11115, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason112, selectionData112, j311113, j311114, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z3111111118, i12, fVar.f12241l, z3111111115, c0506u, fVar.f12236f, interfaceC3449h, c20742g113, c0497k, z16, z15, r20.f11531k);
                                                } else {
                                                    c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                                    int selectionReason113 = r20.f11538r.getSelectionReason();
                                                    Object selectionData113 = r20.f11538r.getSelectionData();
                                                    boolean z3111111119 = r20.f11532l;
                                                    c0201s = r20.f11530j;
                                                    if (uriM939d2 == null) {
                                                        c0201s.getClass();
                                                        bArr = null;
                                                    } else {
                                                        bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                                    }
                                                    if (uriM939d == null) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                                    }
                                                    AtomicInteger atomicInteger119 = C3448g.f11551M;
                                                    if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                        z18 = true;
                                                    } else {
                                                        z18 = false;
                                                    }
                                                    map = Collections.EMPTY_MAP;
                                                    str2 = c3602dM5584g.f12277a;
                                                    boolean z31111111110 = z18;
                                                    Uri uriM939d11117 = C0507V.m939d(str2, fVar.f12231a);
                                                    if (z17) {
                                                        i11 = 8;
                                                    } else {
                                                        i11 = 8;
                                                    }
                                                    C1255m.m2207u(uriM939d11117, "The uri must be set.");
                                                    C1256n c1256n11117 = new C1256n(uriM939d11117, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                                    if (bArr != null) {
                                                        z19 = true;
                                                    } else {
                                                        z19 = false;
                                                    }
                                                    if (z19) {
                                                        String str11118 = fVar.f12238h;
                                                        str11118.getClass();
                                                        bArrM16762j = C13019q.m16762j(str11118);
                                                    } else {
                                                        bArrM16762j = null;
                                                    }
                                                    interfaceC1248f = r20.f11522b;
                                                    if (bArr != null) {
                                                        bArrM16762j.getClass();
                                                        c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                                    } else {
                                                        c3442a = interfaceC1248f;
                                                    }
                                                    eVar2 = fVar.f12232b;
                                                    if (eVar2 != null) {
                                                        if (bArr2 != null) {
                                                            z23 = true;
                                                        } else {
                                                            z23 = false;
                                                        }
                                                        if (z23) {
                                                            String str11119 = eVar2.f12238h;
                                                            str11119.getClass();
                                                            bArrM16762j2 = C13019q.m16762j(str11119);
                                                        } else {
                                                            bArrM16762j2 = null;
                                                        }
                                                        boolean z31111111111 = z23;
                                                        Uri uriM939d11118 = C0507V.m939d(str2, eVar2.f12231a);
                                                        C1255m.m2207u(uriM939d11118, "The uri must be set.");
                                                        C1256n c1256n11118 = new C1256n(uriM939d11118, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                        if (bArr2 != null) {
                                                            bArrM16762j2.getClass();
                                                            c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                        } else {
                                                            c3442a2 = interfaceC1248f;
                                                        }
                                                        z20 = z31111111111;
                                                        interfaceC1248f2 = c3442a2;
                                                        c1256n = c1256n11118;
                                                    } else {
                                                        c1256n = null;
                                                        interfaceC1248f2 = null;
                                                        z20 = false;
                                                    }
                                                    long j311115 = j18 + j20;
                                                    long j311116 = j311115 + fVar.f12233c;
                                                    i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                                    if (c3448g != 0) {
                                                        c1256n2 = c3448g.f11570q;
                                                        if (c1256n != c1256n2) {
                                                            z21 = true;
                                                        } else {
                                                            z21 = true;
                                                        }
                                                        if (uriM5624c.equals(c3448g.f11566m)) {
                                                            z22 = false;
                                                        } else {
                                                            z22 = false;
                                                        }
                                                        if (z21) {
                                                            interfaceC3449h2 = null;
                                                        } else {
                                                            interfaceC3449h2 = null;
                                                        }
                                                        c20742g = c3448g.f11578y;
                                                        c0497k = c3448g.f11579z;
                                                        interfaceC3449h = interfaceC3449h2;
                                                    } else {
                                                        c20742g = new C20742g(null);
                                                        interfaceC3449h = null;
                                                        c0497k = new C0497K(10);
                                                    }
                                                    C20742g c20742g114 = c20742g;
                                                    boolean z31111111112 = !z17;
                                                    sparseArray = (SparseArray) r20.f11524d.f11688a;
                                                    c0506u = (C0506U) sparseArray.get(i12);
                                                    if (c0506u == null) {
                                                        c0506u = new C0506U(9223372036854775806L);
                                                        sparseArray.put(i12, c0506u);
                                                    }
                                                    bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n11117, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason113, selectionData113, j311115, j311116, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z31111111112, i12, fVar.f12241l, z3111111119, c0506u, fVar.f12236f, interfaceC3449h, c20742g114, c0497k, z16, z15, r20.f11531k);
                                                }
                                            }
                                        }
                                    }
                                }
                                bVar4.f11542b = true;
                            }
                        }
                    }
                    z24 = bVar4.f11542b;
                    abstractC5728b = bVar4.f11541a;
                    uri = bVar4.f11543c;
                    if (z24) {
                        this.f11657t0 = j10;
                        this.f11660w0 = true;
                        return true;
                    }
                    if (abstractC5728b == null) {
                        if (uri != null) {
                            return false;
                        }
                        C3450i.this.f11594b.m5593q(uri);
                        return false;
                    }
                    if (abstractC5728b instanceof C3448g) {
                        c3448g2 = (C3448g) abstractC5728b;
                        arrayList = this.f11617L;
                        if (!arrayList.isEmpty()) {
                            if (!m5375r().m5348c()) {
                                m5374q(arrayList.size() - 1);
                            }
                            if (c3448g2.f11567n) {
                                while (size >= 0) {
                                    j21 = arrayList.get(size).f19355g;
                                    j22 = c3448g2.f19355g;
                                    if (j21 >= j22) {
                                        break;
                                        break;
                                    }
                                    if (j21 != j22) {
                                    }
                                }
                            }
                        }
                        this.f11615B0 = c3448g2;
                        this.f11643i0 = c3448g2.f19352d;
                        this.f11657t0 = C16311C.TIME_UNSET;
                        arrayList.add(c3448g2);
                        AbstractC6765E.b bVar8 = AbstractC6765E.f22962b;
                        aVar = new AbstractC6765E.a();
                        while (i13 < r6) {
                            aVar.m9111c(Integer.valueOf(bVar6.f16832q + bVar6.f16831p));
                        }
                        C6809l0 c6809l0M9128g3 = aVar.m9128g();
                        c3448g2.f11555D = this;
                        c3448g2.f11560I = c6809l0M9128g3;
                        bVarArr = this.f11625Y;
                        length = bVarArr.length;
                        i14 = 0;
                        while (i14 < length) {
                            bVar = bVarArr[i14];
                            bVar.getClass();
                            bVar.f16811E = c3448g2.f11564k;
                            if (c3448g2.f11563L) {
                                i15 = 1;
                                bVar.f16815I = true;
                            } else {
                                i15 = 1;
                            }
                            i14 += i15;
                        }
                    }
                    this.f11624X = abstractC5728b;
                    c7036j.m9539d(abstractC5728b, this, this.f11646k.getMinimumLoadableRetryCount(abstractC5728b.f19351c));
                    return true;
                }
                j16 = j11;
                boolean z322 = z29;
                i10 = iM32106b;
                c3448g = c3448g3;
                c3447f.f11538r.mo5345b(j15, jMax5, jMax3, list, interfaceC5731eArrM5340b2);
                selectedIndexInTrackGroup = c3447f.f11538r.getSelectedIndexInTrackGroup();
                if (i10 != selectedIndexInTrackGroup) {
                    z12 = z10;
                } else {
                    z12 = false;
                }
                c3611mArr = c3447f.f11525e;
                uriM5624c = c3611mArr[selectedIndexInTrackGroup].m5624c();
                c3600b = c3447f.f11527g;
                if (c3600b.m5590n(uriM5624c)) {
                    bVar4.f11543c = uriM5624c;
                    c3447f.f11536p = uriM5624c;
                } else {
                    c3602dM5584g = c3600b.m5584g(uriM5624c, z10);
                    c3602dM5584g.getClass();
                    c3447f.f11537q = c3602dM5584g.f12279c;
                    if (c3602dM5584g.f12169o) {
                        j17 = j10;
                    } else {
                        j17 = (c3602dM5584g.f12162h + c3602dM5584g.f12175u) - c3600b.f12125U;
                    }
                    c3447f.f11539s = j17;
                    j18 = c3602dM5584g.f12162h - c3600b.f12125U;
                    Pair<Long, Integer> pairM5343e7 = c3447f.m5343e(c3448g, z12, c3602dM5584g, j18, j16);
                    jLongValue = ((Long) pairM5343e7.first).longValue();
                    iIntValue = ((Integer) pairM5343e7.second).intValue();
                    if (z12) {
                        Uri uriM5624c5 = c3611mArr[i10].m5624c();
                        C3602d c3602dM5584g5 = c3600b.m5584g(uriM5624c5, true);
                        c3602dM5584g5.getClass();
                        j18 = c3602dM5584g5.f12162h - c3600b.f12125U;
                        Pair<Long, Integer> pairM5343e8 = c3447f.m5343e(c3448g, false, c3602dM5584g5, j18, j16);
                        long jLongValue5 = ((Long) pairM5343e8.first).longValue();
                        iIntValue = ((Integer) pairM5343e8.second).intValue();
                        uriM5624c = uriM5624c5;
                        jLongValue = jLongValue5;
                        c3602dM5584g = c3602dM5584g5;
                        selectedIndexInTrackGroup = i10;
                    }
                    if (selectedIndexInTrackGroup != i10) {
                        c3600b.m5582b(c3611mArr[i10].m5624c());
                    }
                    j19 = c3602dM5584g.f12165k;
                    if (jLongValue < j19) {
                        c3447f.f11534n = new C4979b();
                    } else {
                        eVarM5338f2 = C3447f.m5338f(c3602dM5584g, jLongValue, iIntValue);
                        if (eVarM5338f2 != null) {
                            r20.f11536p = null;
                            SystemClock.elapsedRealtime();
                            fVar = eVarM5338f2.f11547a;
                            eVar = fVar.f12232b;
                            if (eVar != null) {
                                uriM939d = null;
                            } else {
                                uriM939d = null;
                            }
                            aVarM5344g = r20.m5344g(uriM939d, selectedIndexInTrackGroup, true);
                            bVar4.f11541a = aVarM5344g;
                            if (aVarM5344g == null) {
                                str = fVar.f12237g;
                                if (str == null) {
                                    uriM939d2 = null;
                                } else {
                                    uriM939d2 = C0507V.m939d(c3602dM5584g.f12277a, str);
                                }
                                aVarM5344g2 = r20.m5344g(uriM939d2, selectedIndexInTrackGroup, false);
                                bVar4.f11541a = aVarM5344g2;
                                if (aVarM5344g2 == null) {
                                    z13 = fVar instanceof C3602d.c;
                                    z14 = c3602dM5584g.f12279c;
                                    if (z13) {
                                        z15 = z14;
                                    } else if (((C3602d.c) fVar).f12224x) {
                                        z15 = true;
                                    } else {
                                        z15 = true;
                                    }
                                    j20 = fVar.f12235e;
                                    if (c3448g == 0) {
                                        AtomicInteger atomicInteger1110 = C3448g.f11551M;
                                    } else {
                                        if (uriM5624c.equals(c3448g.f11566m)) {
                                            if (z15) {
                                            }
                                        } else if (z15) {
                                        }
                                        z17 = eVarM5338f2.f11550d;
                                        if (z16) {
                                            c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                            int selectionReason114 = r20.f11538r.getSelectionReason();
                                            Object selectionData114 = r20.f11538r.getSelectionData();
                                            boolean z31111111113 = r20.f11532l;
                                            c0201s = r20.f11530j;
                                            if (uriM939d2 == null) {
                                                c0201s.getClass();
                                                bArr = null;
                                            } else {
                                                bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                            }
                                            if (uriM939d == null) {
                                                bArr2 = null;
                                            } else {
                                                bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                            }
                                            AtomicInteger atomicInteger1111 = C3448g.f11551M;
                                            if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                z18 = true;
                                            } else {
                                                z18 = false;
                                            }
                                            map = Collections.EMPTY_MAP;
                                            str2 = c3602dM5584g.f12277a;
                                            boolean z31111111114 = z18;
                                            Uri uriM939d11119 = C0507V.m939d(str2, fVar.f12231a);
                                            if (z17) {
                                                i11 = 8;
                                            } else {
                                                i11 = 8;
                                            }
                                            C1255m.m2207u(uriM939d11119, "The uri must be set.");
                                            C1256n c1256n11119 = new C1256n(uriM939d11119, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                            if (bArr != null) {
                                                z19 = true;
                                            } else {
                                                z19 = false;
                                            }
                                            if (z19) {
                                                String str111110 = fVar.f12238h;
                                                str111110.getClass();
                                                bArrM16762j = C13019q.m16762j(str111110);
                                            } else {
                                                bArrM16762j = null;
                                            }
                                            interfaceC1248f = r20.f11522b;
                                            if (bArr != null) {
                                                bArrM16762j.getClass();
                                                c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                            } else {
                                                c3442a = interfaceC1248f;
                                            }
                                            eVar2 = fVar.f12232b;
                                            if (eVar2 != null) {
                                                if (bArr2 != null) {
                                                    z23 = true;
                                                } else {
                                                    z23 = false;
                                                }
                                                if (z23) {
                                                    String str111111 = eVar2.f12238h;
                                                    str111111.getClass();
                                                    bArrM16762j2 = C13019q.m16762j(str111111);
                                                } else {
                                                    bArrM16762j2 = null;
                                                }
                                                boolean z31111111115 = z23;
                                                Uri uriM939d111110 = C0507V.m939d(str2, eVar2.f12231a);
                                                C1255m.m2207u(uriM939d111110, "The uri must be set.");
                                                C1256n c1256n111110 = new C1256n(uriM939d111110, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                if (bArr2 != null) {
                                                    bArrM16762j2.getClass();
                                                    c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                } else {
                                                    c3442a2 = interfaceC1248f;
                                                }
                                                z20 = z31111111115;
                                                interfaceC1248f2 = c3442a2;
                                                c1256n = c1256n111110;
                                            } else {
                                                c1256n = null;
                                                interfaceC1248f2 = null;
                                                z20 = false;
                                            }
                                            long j311117 = j18 + j20;
                                            long j311118 = j311117 + fVar.f12233c;
                                            i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                            if (c3448g != 0) {
                                                c1256n2 = c3448g.f11570q;
                                                if (c1256n != c1256n2) {
                                                    z21 = true;
                                                } else {
                                                    z21 = true;
                                                }
                                                if (uriM5624c.equals(c3448g.f11566m)) {
                                                    z22 = false;
                                                } else {
                                                    z22 = false;
                                                }
                                                if (z21) {
                                                    interfaceC3449h2 = null;
                                                } else {
                                                    interfaceC3449h2 = null;
                                                }
                                                c20742g = c3448g.f11578y;
                                                c0497k = c3448g.f11579z;
                                                interfaceC3449h = interfaceC3449h2;
                                            } else {
                                                c20742g = new C20742g(null);
                                                interfaceC3449h = null;
                                                c0497k = new C0497K(10);
                                            }
                                            C20742g c20742g115 = c20742g;
                                            boolean z31111111116 = !z17;
                                            sparseArray = (SparseArray) r20.f11524d.f11688a;
                                            c0506u = (C0506U) sparseArray.get(i12);
                                            if (c0506u == null) {
                                                c0506u = new C0506U(9223372036854775806L);
                                                sparseArray.put(i12, c0506u);
                                            }
                                            bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n11119, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason114, selectionData114, j311117, j311118, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z31111111116, i12, fVar.f12241l, z31111111113, c0506u, fVar.f12236f, interfaceC3449h, c20742g115, c0497k, z16, z15, r20.f11531k);
                                        } else {
                                            c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                            int selectionReason115 = r20.f11538r.getSelectionReason();
                                            Object selectionData115 = r20.f11538r.getSelectionData();
                                            boolean z31111111117 = r20.f11532l;
                                            c0201s = r20.f11530j;
                                            if (uriM939d2 == null) {
                                                c0201s.getClass();
                                                bArr = null;
                                            } else {
                                                bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                            }
                                            if (uriM939d == null) {
                                                bArr2 = null;
                                            } else {
                                                bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                            }
                                            AtomicInteger atomicInteger1112 = C3448g.f11551M;
                                            if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                z18 = true;
                                            } else {
                                                z18 = false;
                                            }
                                            map = Collections.EMPTY_MAP;
                                            str2 = c3602dM5584g.f12277a;
                                            boolean z31111111118 = z18;
                                            Uri uriM939d111111 = C0507V.m939d(str2, fVar.f12231a);
                                            if (z17) {
                                                i11 = 8;
                                            } else {
                                                i11 = 8;
                                            }
                                            C1255m.m2207u(uriM939d111111, "The uri must be set.");
                                            C1256n c1256n111111 = new C1256n(uriM939d111111, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                            if (bArr != null) {
                                                z19 = true;
                                            } else {
                                                z19 = false;
                                            }
                                            if (z19) {
                                                String str111112 = fVar.f12238h;
                                                str111112.getClass();
                                                bArrM16762j = C13019q.m16762j(str111112);
                                            } else {
                                                bArrM16762j = null;
                                            }
                                            interfaceC1248f = r20.f11522b;
                                            if (bArr != null) {
                                                bArrM16762j.getClass();
                                                c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                            } else {
                                                c3442a = interfaceC1248f;
                                            }
                                            eVar2 = fVar.f12232b;
                                            if (eVar2 != null) {
                                                if (bArr2 != null) {
                                                    z23 = true;
                                                } else {
                                                    z23 = false;
                                                }
                                                if (z23) {
                                                    String str111113 = eVar2.f12238h;
                                                    str111113.getClass();
                                                    bArrM16762j2 = C13019q.m16762j(str111113);
                                                } else {
                                                    bArrM16762j2 = null;
                                                }
                                                boolean z31111111119 = z23;
                                                Uri uriM939d111112 = C0507V.m939d(str2, eVar2.f12231a);
                                                C1255m.m2207u(uriM939d111112, "The uri must be set.");
                                                C1256n c1256n111112 = new C1256n(uriM939d111112, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                if (bArr2 != null) {
                                                    bArrM16762j2.getClass();
                                                    c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                } else {
                                                    c3442a2 = interfaceC1248f;
                                                }
                                                z20 = z31111111119;
                                                interfaceC1248f2 = c3442a2;
                                                c1256n = c1256n111112;
                                            } else {
                                                c1256n = null;
                                                interfaceC1248f2 = null;
                                                z20 = false;
                                            }
                                            long j311119 = j18 + j20;
                                            long j3111110 = j311119 + fVar.f12233c;
                                            i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                            if (c3448g != 0) {
                                                c1256n2 = c3448g.f11570q;
                                                if (c1256n != c1256n2) {
                                                    z21 = true;
                                                } else {
                                                    z21 = true;
                                                }
                                                if (uriM5624c.equals(c3448g.f11566m)) {
                                                    z22 = false;
                                                } else {
                                                    z22 = false;
                                                }
                                                if (z21) {
                                                    interfaceC3449h2 = null;
                                                } else {
                                                    interfaceC3449h2 = null;
                                                }
                                                c20742g = c3448g.f11578y;
                                                c0497k = c3448g.f11579z;
                                                interfaceC3449h = interfaceC3449h2;
                                            } else {
                                                c20742g = new C20742g(null);
                                                interfaceC3449h = null;
                                                c0497k = new C0497K(10);
                                            }
                                            C20742g c20742g116 = c20742g;
                                            boolean z311111111110 = !z17;
                                            sparseArray = (SparseArray) r20.f11524d.f11688a;
                                            c0506u = (C0506U) sparseArray.get(i12);
                                            if (c0506u == null) {
                                                c0506u = new C0506U(9223372036854775806L);
                                                sparseArray.put(i12, c0506u);
                                            }
                                            bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n111111, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason115, selectionData115, j311119, j3111110, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z311111111110, i12, fVar.f12241l, z31111111117, c0506u, fVar.f12236f, interfaceC3449h, c20742g116, c0497k, z16, z15, r20.f11531k);
                                        }
                                    }
                                    z17 = eVarM5338f2.f11550d;
                                    if (z16) {
                                        c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                        int selectionReason116 = r20.f11538r.getSelectionReason();
                                        Object selectionData116 = r20.f11538r.getSelectionData();
                                        boolean z311111111111 = r20.f11532l;
                                        c0201s = r20.f11530j;
                                        if (uriM939d2 == null) {
                                            c0201s.getClass();
                                            bArr = null;
                                        } else {
                                            bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                        }
                                        if (uriM939d == null) {
                                            bArr2 = null;
                                        } else {
                                            bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                        }
                                        AtomicInteger atomicInteger1113 = C3448g.f11551M;
                                        if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                            z18 = true;
                                        } else {
                                            z18 = false;
                                        }
                                        map = Collections.EMPTY_MAP;
                                        str2 = c3602dM5584g.f12277a;
                                        boolean z311111111112 = z18;
                                        Uri uriM939d111113 = C0507V.m939d(str2, fVar.f12231a);
                                        if (z17) {
                                            i11 = 8;
                                        } else {
                                            i11 = 8;
                                        }
                                        C1255m.m2207u(uriM939d111113, "The uri must be set.");
                                        C1256n c1256n111113 = new C1256n(uriM939d111113, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                        if (bArr != null) {
                                            z19 = true;
                                        } else {
                                            z19 = false;
                                        }
                                        if (z19) {
                                            String str111114 = fVar.f12238h;
                                            str111114.getClass();
                                            bArrM16762j = C13019q.m16762j(str111114);
                                        } else {
                                            bArrM16762j = null;
                                        }
                                        interfaceC1248f = r20.f11522b;
                                        if (bArr != null) {
                                            bArrM16762j.getClass();
                                            c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                        } else {
                                            c3442a = interfaceC1248f;
                                        }
                                        eVar2 = fVar.f12232b;
                                        if (eVar2 != null) {
                                            if (bArr2 != null) {
                                                z23 = true;
                                            } else {
                                                z23 = false;
                                            }
                                            if (z23) {
                                                String str111115 = eVar2.f12238h;
                                                str111115.getClass();
                                                bArrM16762j2 = C13019q.m16762j(str111115);
                                            } else {
                                                bArrM16762j2 = null;
                                            }
                                            boolean z311111111113 = z23;
                                            Uri uriM939d111114 = C0507V.m939d(str2, eVar2.f12231a);
                                            C1255m.m2207u(uriM939d111114, "The uri must be set.");
                                            C1256n c1256n111114 = new C1256n(uriM939d111114, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                            if (bArr2 != null) {
                                                bArrM16762j2.getClass();
                                                c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                            } else {
                                                c3442a2 = interfaceC1248f;
                                            }
                                            z20 = z311111111113;
                                            interfaceC1248f2 = c3442a2;
                                            c1256n = c1256n111114;
                                        } else {
                                            c1256n = null;
                                            interfaceC1248f2 = null;
                                            z20 = false;
                                        }
                                        long j3111111 = j18 + j20;
                                        long j3111112 = j3111111 + fVar.f12233c;
                                        i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                        if (c3448g != 0) {
                                            c1256n2 = c3448g.f11570q;
                                            if (c1256n != c1256n2) {
                                                z21 = true;
                                            } else {
                                                z21 = true;
                                            }
                                            if (uriM5624c.equals(c3448g.f11566m)) {
                                                z22 = false;
                                            } else {
                                                z22 = false;
                                            }
                                            if (z21) {
                                                interfaceC3449h2 = null;
                                            } else {
                                                interfaceC3449h2 = null;
                                            }
                                            c20742g = c3448g.f11578y;
                                            c0497k = c3448g.f11579z;
                                            interfaceC3449h = interfaceC3449h2;
                                        } else {
                                            c20742g = new C20742g(null);
                                            interfaceC3449h = null;
                                            c0497k = new C0497K(10);
                                        }
                                        C20742g c20742g117 = c20742g;
                                        boolean z311111111114 = !z17;
                                        sparseArray = (SparseArray) r20.f11524d.f11688a;
                                        c0506u = (C0506U) sparseArray.get(i12);
                                        if (c0506u == null) {
                                            c0506u = new C0506U(9223372036854775806L);
                                            sparseArray.put(i12, c0506u);
                                        }
                                        bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n111113, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason116, selectionData116, j3111111, j3111112, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z311111111114, i12, fVar.f12241l, z311111111111, c0506u, fVar.f12236f, interfaceC3449h, c20742g117, c0497k, z16, z15, r20.f11531k);
                                    } else {
                                        c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                        int selectionReason117 = r20.f11538r.getSelectionReason();
                                        Object selectionData117 = r20.f11538r.getSelectionData();
                                        boolean z311111111115 = r20.f11532l;
                                        c0201s = r20.f11530j;
                                        if (uriM939d2 == null) {
                                            c0201s.getClass();
                                            bArr = null;
                                        } else {
                                            bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                        }
                                        if (uriM939d == null) {
                                            bArr2 = null;
                                        } else {
                                            bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                        }
                                        AtomicInteger atomicInteger1114 = C3448g.f11551M;
                                        if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                            z18 = true;
                                        } else {
                                            z18 = false;
                                        }
                                        map = Collections.EMPTY_MAP;
                                        str2 = c3602dM5584g.f12277a;
                                        boolean z311111111116 = z18;
                                        Uri uriM939d111115 = C0507V.m939d(str2, fVar.f12231a);
                                        if (z17) {
                                            i11 = 8;
                                        } else {
                                            i11 = 8;
                                        }
                                        C1255m.m2207u(uriM939d111115, "The uri must be set.");
                                        C1256n c1256n111115 = new C1256n(uriM939d111115, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                        if (bArr != null) {
                                            z19 = true;
                                        } else {
                                            z19 = false;
                                        }
                                        if (z19) {
                                            String str111116 = fVar.f12238h;
                                            str111116.getClass();
                                            bArrM16762j = C13019q.m16762j(str111116);
                                        } else {
                                            bArrM16762j = null;
                                        }
                                        interfaceC1248f = r20.f11522b;
                                        if (bArr != null) {
                                            bArrM16762j.getClass();
                                            c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                        } else {
                                            c3442a = interfaceC1248f;
                                        }
                                        eVar2 = fVar.f12232b;
                                        if (eVar2 != null) {
                                            if (bArr2 != null) {
                                                z23 = true;
                                            } else {
                                                z23 = false;
                                            }
                                            if (z23) {
                                                String str111117 = eVar2.f12238h;
                                                str111117.getClass();
                                                bArrM16762j2 = C13019q.m16762j(str111117);
                                            } else {
                                                bArrM16762j2 = null;
                                            }
                                            boolean z311111111117 = z23;
                                            Uri uriM939d111116 = C0507V.m939d(str2, eVar2.f12231a);
                                            C1255m.m2207u(uriM939d111116, "The uri must be set.");
                                            C1256n c1256n111116 = new C1256n(uriM939d111116, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                            if (bArr2 != null) {
                                                bArrM16762j2.getClass();
                                                c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                            } else {
                                                c3442a2 = interfaceC1248f;
                                            }
                                            z20 = z311111111117;
                                            interfaceC1248f2 = c3442a2;
                                            c1256n = c1256n111116;
                                        } else {
                                            c1256n = null;
                                            interfaceC1248f2 = null;
                                            z20 = false;
                                        }
                                        long j3111113 = j18 + j20;
                                        long j3111114 = j3111113 + fVar.f12233c;
                                        i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                        if (c3448g != 0) {
                                            c1256n2 = c3448g.f11570q;
                                            if (c1256n != c1256n2) {
                                                z21 = true;
                                            } else {
                                                z21 = true;
                                            }
                                            if (uriM5624c.equals(c3448g.f11566m)) {
                                                z22 = false;
                                            } else {
                                                z22 = false;
                                            }
                                            if (z21) {
                                                interfaceC3449h2 = null;
                                            } else {
                                                interfaceC3449h2 = null;
                                            }
                                            c20742g = c3448g.f11578y;
                                            c0497k = c3448g.f11579z;
                                            interfaceC3449h = interfaceC3449h2;
                                        } else {
                                            c20742g = new C20742g(null);
                                            interfaceC3449h = null;
                                            c0497k = new C0497K(10);
                                        }
                                        C20742g c20742g118 = c20742g;
                                        boolean z311111111118 = !z17;
                                        sparseArray = (SparseArray) r20.f11524d.f11688a;
                                        c0506u = (C0506U) sparseArray.get(i12);
                                        if (c0506u == null) {
                                            c0506u = new C0506U(9223372036854775806L);
                                            sparseArray.put(i12, c0506u);
                                        }
                                        bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n111115, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason117, selectionData117, j3111113, j3111114, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z311111111118, i12, fVar.f12241l, z311111111115, c0506u, fVar.f12236f, interfaceC3449h, c20742g118, c0497k, z16, z15, r20.f11531k);
                                    }
                                }
                            }
                        } else if (c3602dM5584g.f12169o) {
                            bVar4.f11543c = uriM5624c;
                            r20.f11536p = uriM5624c;
                        } else {
                            if (!z28) {
                                abstractC6765E = c3602dM5584g.f12172r;
                                if (abstractC6765E.isEmpty()) {
                                    eVarM5338f2 = new C3447f.e((C3602d.f) C5173M.m7511d(abstractC6765E), (j19 + ((long) abstractC6765E.size())) - 1, -1);
                                    r20.f11536p = null;
                                    SystemClock.elapsedRealtime();
                                    fVar = eVarM5338f2.f11547a;
                                    eVar = fVar.f12232b;
                                    if (eVar != null) {
                                        uriM939d = null;
                                    } else {
                                        uriM939d = null;
                                    }
                                    aVarM5344g = r20.m5344g(uriM939d, selectedIndexInTrackGroup, true);
                                    bVar4.f11541a = aVarM5344g;
                                    if (aVarM5344g == null) {
                                        str = fVar.f12237g;
                                        if (str == null) {
                                            uriM939d2 = null;
                                        } else {
                                            uriM939d2 = C0507V.m939d(c3602dM5584g.f12277a, str);
                                        }
                                        aVarM5344g2 = r20.m5344g(uriM939d2, selectedIndexInTrackGroup, false);
                                        bVar4.f11541a = aVarM5344g2;
                                        if (aVarM5344g2 == null) {
                                            z13 = fVar instanceof C3602d.c;
                                            z14 = c3602dM5584g.f12279c;
                                            if (z13) {
                                                z15 = z14;
                                            } else if (((C3602d.c) fVar).f12224x) {
                                                z15 = true;
                                            } else {
                                                z15 = true;
                                            }
                                            j20 = fVar.f12235e;
                                            if (c3448g == 0) {
                                                AtomicInteger atomicInteger1115 = C3448g.f11551M;
                                            } else {
                                                if (uriM5624c.equals(c3448g.f11566m)) {
                                                    if (z15) {
                                                    }
                                                } else if (z15) {
                                                }
                                                z17 = eVarM5338f2.f11550d;
                                                if (z16) {
                                                    c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                                    int selectionReason118 = r20.f11538r.getSelectionReason();
                                                    Object selectionData118 = r20.f11538r.getSelectionData();
                                                    boolean z311111111119 = r20.f11532l;
                                                    c0201s = r20.f11530j;
                                                    if (uriM939d2 == null) {
                                                        c0201s.getClass();
                                                        bArr = null;
                                                    } else {
                                                        bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                                    }
                                                    if (uriM939d == null) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                                    }
                                                    AtomicInteger atomicInteger1116 = C3448g.f11551M;
                                                    if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                        z18 = true;
                                                    } else {
                                                        z18 = false;
                                                    }
                                                    map = Collections.EMPTY_MAP;
                                                    str2 = c3602dM5584g.f12277a;
                                                    boolean z3111111111110 = z18;
                                                    Uri uriM939d111117 = C0507V.m939d(str2, fVar.f12231a);
                                                    if (z17) {
                                                        i11 = 8;
                                                    } else {
                                                        i11 = 8;
                                                    }
                                                    C1255m.m2207u(uriM939d111117, "The uri must be set.");
                                                    C1256n c1256n111117 = new C1256n(uriM939d111117, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                                    if (bArr != null) {
                                                        z19 = true;
                                                    } else {
                                                        z19 = false;
                                                    }
                                                    if (z19) {
                                                        String str111118 = fVar.f12238h;
                                                        str111118.getClass();
                                                        bArrM16762j = C13019q.m16762j(str111118);
                                                    } else {
                                                        bArrM16762j = null;
                                                    }
                                                    interfaceC1248f = r20.f11522b;
                                                    if (bArr != null) {
                                                        bArrM16762j.getClass();
                                                        c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                                    } else {
                                                        c3442a = interfaceC1248f;
                                                    }
                                                    eVar2 = fVar.f12232b;
                                                    if (eVar2 != null) {
                                                        if (bArr2 != null) {
                                                            z23 = true;
                                                        } else {
                                                            z23 = false;
                                                        }
                                                        if (z23) {
                                                            String str111119 = eVar2.f12238h;
                                                            str111119.getClass();
                                                            bArrM16762j2 = C13019q.m16762j(str111119);
                                                        } else {
                                                            bArrM16762j2 = null;
                                                        }
                                                        boolean z3111111111111 = z23;
                                                        Uri uriM939d111118 = C0507V.m939d(str2, eVar2.f12231a);
                                                        C1255m.m2207u(uriM939d111118, "The uri must be set.");
                                                        C1256n c1256n111118 = new C1256n(uriM939d111118, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                        if (bArr2 != null) {
                                                            bArrM16762j2.getClass();
                                                            c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                        } else {
                                                            c3442a2 = interfaceC1248f;
                                                        }
                                                        z20 = z3111111111111;
                                                        interfaceC1248f2 = c3442a2;
                                                        c1256n = c1256n111118;
                                                    } else {
                                                        c1256n = null;
                                                        interfaceC1248f2 = null;
                                                        z20 = false;
                                                    }
                                                    long j3111115 = j18 + j20;
                                                    long j3111116 = j3111115 + fVar.f12233c;
                                                    i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                                    if (c3448g != 0) {
                                                        c1256n2 = c3448g.f11570q;
                                                        if (c1256n != c1256n2) {
                                                            z21 = true;
                                                        } else {
                                                            z21 = true;
                                                        }
                                                        if (uriM5624c.equals(c3448g.f11566m)) {
                                                            z22 = false;
                                                        } else {
                                                            z22 = false;
                                                        }
                                                        if (z21) {
                                                            interfaceC3449h2 = null;
                                                        } else {
                                                            interfaceC3449h2 = null;
                                                        }
                                                        c20742g = c3448g.f11578y;
                                                        c0497k = c3448g.f11579z;
                                                        interfaceC3449h = interfaceC3449h2;
                                                    } else {
                                                        c20742g = new C20742g(null);
                                                        interfaceC3449h = null;
                                                        c0497k = new C0497K(10);
                                                    }
                                                    C20742g c20742g119 = c20742g;
                                                    boolean z3111111111112 = !z17;
                                                    sparseArray = (SparseArray) r20.f11524d.f11688a;
                                                    c0506u = (C0506U) sparseArray.get(i12);
                                                    if (c0506u == null) {
                                                        c0506u = new C0506U(9223372036854775806L);
                                                        sparseArray.put(i12, c0506u);
                                                    }
                                                    bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n111117, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason118, selectionData118, j3111115, j3111116, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z3111111111112, i12, fVar.f12241l, z311111111119, c0506u, fVar.f12236f, interfaceC3449h, c20742g119, c0497k, z16, z15, r20.f11531k);
                                                } else {
                                                    c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                                    int selectionReason119 = r20.f11538r.getSelectionReason();
                                                    Object selectionData119 = r20.f11538r.getSelectionData();
                                                    boolean z3111111111113 = r20.f11532l;
                                                    c0201s = r20.f11530j;
                                                    if (uriM939d2 == null) {
                                                        c0201s.getClass();
                                                        bArr = null;
                                                    } else {
                                                        bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                                    }
                                                    if (uriM939d == null) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                                    }
                                                    AtomicInteger atomicInteger1117 = C3448g.f11551M;
                                                    if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                        z18 = true;
                                                    } else {
                                                        z18 = false;
                                                    }
                                                    map = Collections.EMPTY_MAP;
                                                    str2 = c3602dM5584g.f12277a;
                                                    boolean z3111111111114 = z18;
                                                    Uri uriM939d111119 = C0507V.m939d(str2, fVar.f12231a);
                                                    if (z17) {
                                                        i11 = 8;
                                                    } else {
                                                        i11 = 8;
                                                    }
                                                    C1255m.m2207u(uriM939d111119, "The uri must be set.");
                                                    C1256n c1256n111119 = new C1256n(uriM939d111119, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                                    if (bArr != null) {
                                                        z19 = true;
                                                    } else {
                                                        z19 = false;
                                                    }
                                                    if (z19) {
                                                        String str1111110 = fVar.f12238h;
                                                        str1111110.getClass();
                                                        bArrM16762j = C13019q.m16762j(str1111110);
                                                    } else {
                                                        bArrM16762j = null;
                                                    }
                                                    interfaceC1248f = r20.f11522b;
                                                    if (bArr != null) {
                                                        bArrM16762j.getClass();
                                                        c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                                    } else {
                                                        c3442a = interfaceC1248f;
                                                    }
                                                    eVar2 = fVar.f12232b;
                                                    if (eVar2 != null) {
                                                        if (bArr2 != null) {
                                                            z23 = true;
                                                        } else {
                                                            z23 = false;
                                                        }
                                                        if (z23) {
                                                            String str1111111 = eVar2.f12238h;
                                                            str1111111.getClass();
                                                            bArrM16762j2 = C13019q.m16762j(str1111111);
                                                        } else {
                                                            bArrM16762j2 = null;
                                                        }
                                                        boolean z3111111111115 = z23;
                                                        Uri uriM939d1111110 = C0507V.m939d(str2, eVar2.f12231a);
                                                        C1255m.m2207u(uriM939d1111110, "The uri must be set.");
                                                        C1256n c1256n1111110 = new C1256n(uriM939d1111110, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                        if (bArr2 != null) {
                                                            bArrM16762j2.getClass();
                                                            c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                        } else {
                                                            c3442a2 = interfaceC1248f;
                                                        }
                                                        z20 = z3111111111115;
                                                        interfaceC1248f2 = c3442a2;
                                                        c1256n = c1256n1111110;
                                                    } else {
                                                        c1256n = null;
                                                        interfaceC1248f2 = null;
                                                        z20 = false;
                                                    }
                                                    long j3111117 = j18 + j20;
                                                    long j3111118 = j3111117 + fVar.f12233c;
                                                    i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                                    if (c3448g != 0) {
                                                        c1256n2 = c3448g.f11570q;
                                                        if (c1256n != c1256n2) {
                                                            z21 = true;
                                                        } else {
                                                            z21 = true;
                                                        }
                                                        if (uriM5624c.equals(c3448g.f11566m)) {
                                                            z22 = false;
                                                        } else {
                                                            z22 = false;
                                                        }
                                                        if (z21) {
                                                            interfaceC3449h2 = null;
                                                        } else {
                                                            interfaceC3449h2 = null;
                                                        }
                                                        c20742g = c3448g.f11578y;
                                                        c0497k = c3448g.f11579z;
                                                        interfaceC3449h = interfaceC3449h2;
                                                    } else {
                                                        c20742g = new C20742g(null);
                                                        interfaceC3449h = null;
                                                        c0497k = new C0497K(10);
                                                    }
                                                    C20742g c20742g1110 = c20742g;
                                                    boolean z3111111111116 = !z17;
                                                    sparseArray = (SparseArray) r20.f11524d.f11688a;
                                                    c0506u = (C0506U) sparseArray.get(i12);
                                                    if (c0506u == null) {
                                                        c0506u = new C0506U(9223372036854775806L);
                                                        sparseArray.put(i12, c0506u);
                                                    }
                                                    bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n111119, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason119, selectionData119, j3111117, j3111118, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z3111111111116, i12, fVar.f12241l, z3111111111113, c0506u, fVar.f12236f, interfaceC3449h, c20742g1110, c0497k, z16, z15, r20.f11531k);
                                                }
                                            }
                                            z17 = eVarM5338f2.f11550d;
                                            if (z16) {
                                                c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                                int selectionReason1110 = r20.f11538r.getSelectionReason();
                                                Object selectionData1110 = r20.f11538r.getSelectionData();
                                                boolean z3111111111117 = r20.f11532l;
                                                c0201s = r20.f11530j;
                                                if (uriM939d2 == null) {
                                                    c0201s.getClass();
                                                    bArr = null;
                                                } else {
                                                    bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                                }
                                                if (uriM939d == null) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                                }
                                                AtomicInteger atomicInteger1118 = C3448g.f11551M;
                                                if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                    z18 = true;
                                                } else {
                                                    z18 = false;
                                                }
                                                map = Collections.EMPTY_MAP;
                                                str2 = c3602dM5584g.f12277a;
                                                boolean z3111111111118 = z18;
                                                Uri uriM939d1111111 = C0507V.m939d(str2, fVar.f12231a);
                                                if (z17) {
                                                    i11 = 8;
                                                } else {
                                                    i11 = 8;
                                                }
                                                C1255m.m2207u(uriM939d1111111, "The uri must be set.");
                                                C1256n c1256n1111111 = new C1256n(uriM939d1111111, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                                if (bArr != null) {
                                                    z19 = true;
                                                } else {
                                                    z19 = false;
                                                }
                                                if (z19) {
                                                    String str1111112 = fVar.f12238h;
                                                    str1111112.getClass();
                                                    bArrM16762j = C13019q.m16762j(str1111112);
                                                } else {
                                                    bArrM16762j = null;
                                                }
                                                interfaceC1248f = r20.f11522b;
                                                if (bArr != null) {
                                                    bArrM16762j.getClass();
                                                    c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                                } else {
                                                    c3442a = interfaceC1248f;
                                                }
                                                eVar2 = fVar.f12232b;
                                                if (eVar2 != null) {
                                                    if (bArr2 != null) {
                                                        z23 = true;
                                                    } else {
                                                        z23 = false;
                                                    }
                                                    if (z23) {
                                                        String str1111113 = eVar2.f12238h;
                                                        str1111113.getClass();
                                                        bArrM16762j2 = C13019q.m16762j(str1111113);
                                                    } else {
                                                        bArrM16762j2 = null;
                                                    }
                                                    boolean z3111111111119 = z23;
                                                    Uri uriM939d1111112 = C0507V.m939d(str2, eVar2.f12231a);
                                                    C1255m.m2207u(uriM939d1111112, "The uri must be set.");
                                                    C1256n c1256n1111112 = new C1256n(uriM939d1111112, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                    if (bArr2 != null) {
                                                        bArrM16762j2.getClass();
                                                        c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                    } else {
                                                        c3442a2 = interfaceC1248f;
                                                    }
                                                    z20 = z3111111111119;
                                                    interfaceC1248f2 = c3442a2;
                                                    c1256n = c1256n1111112;
                                                } else {
                                                    c1256n = null;
                                                    interfaceC1248f2 = null;
                                                    z20 = false;
                                                }
                                                long j3111119 = j18 + j20;
                                                long j31111110 = j3111119 + fVar.f12233c;
                                                i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                                if (c3448g != 0) {
                                                    c1256n2 = c3448g.f11570q;
                                                    if (c1256n != c1256n2) {
                                                        z21 = true;
                                                    } else {
                                                        z21 = true;
                                                    }
                                                    if (uriM5624c.equals(c3448g.f11566m)) {
                                                        z22 = false;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    if (z21) {
                                                        interfaceC3449h2 = null;
                                                    } else {
                                                        interfaceC3449h2 = null;
                                                    }
                                                    c20742g = c3448g.f11578y;
                                                    c0497k = c3448g.f11579z;
                                                    interfaceC3449h = interfaceC3449h2;
                                                } else {
                                                    c20742g = new C20742g(null);
                                                    interfaceC3449h = null;
                                                    c0497k = new C0497K(10);
                                                }
                                                C20742g c20742g1111 = c20742g;
                                                boolean z31111111111110 = !z17;
                                                sparseArray = (SparseArray) r20.f11524d.f11688a;
                                                c0506u = (C0506U) sparseArray.get(i12);
                                                if (c0506u == null) {
                                                    c0506u = new C0506U(9223372036854775806L);
                                                    sparseArray.put(i12, c0506u);
                                                }
                                                bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n1111111, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason1110, selectionData1110, j3111119, j31111110, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z31111111111110, i12, fVar.f12241l, z3111111111117, c0506u, fVar.f12236f, interfaceC3449h, c20742g1111, c0497k, z16, z15, r20.f11531k);
                                            } else {
                                                c25739r = r20.f11526f[selectedIndexInTrackGroup];
                                                int selectionReason1111 = r20.f11538r.getSelectionReason();
                                                Object selectionData1111 = r20.f11538r.getSelectionData();
                                                boolean z31111111111111 = r20.f11532l;
                                                c0201s = r20.f11530j;
                                                if (uriM939d2 == null) {
                                                    c0201s.getClass();
                                                    bArr = null;
                                                } else {
                                                    bArr = ((C3446e) c0201s.f662a).get(uriM939d2);
                                                }
                                                if (uriM939d == null) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = ((C3446e) c0201s.f662a).get(uriM939d);
                                                }
                                                AtomicInteger atomicInteger1119 = C3448g.f11551M;
                                                if ((c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                    z18 = true;
                                                } else {
                                                    z18 = false;
                                                }
                                                map = Collections.EMPTY_MAP;
                                                str2 = c3602dM5584g.f12277a;
                                                boolean z31111111111112 = z18;
                                                Uri uriM939d1111113 = C0507V.m939d(str2, fVar.f12231a);
                                                if (z17) {
                                                    i11 = 8;
                                                } else {
                                                    i11 = 8;
                                                }
                                                C1255m.m2207u(uriM939d1111113, "The uri must be set.");
                                                C1256n c1256n1111113 = new C1256n(uriM939d1111113, 1, null, 0L, fVar.f12239j, fVar.f12240k, null, i11, map);
                                                if (bArr != null) {
                                                    z19 = true;
                                                } else {
                                                    z19 = false;
                                                }
                                                if (z19) {
                                                    String str1111114 = fVar.f12238h;
                                                    str1111114.getClass();
                                                    bArrM16762j = C13019q.m16762j(str1111114);
                                                } else {
                                                    bArrM16762j = null;
                                                }
                                                interfaceC1248f = r20.f11522b;
                                                if (bArr != null) {
                                                    bArrM16762j.getClass();
                                                    c3442a = new C3442a(interfaceC1248f, bArr, bArrM16762j);
                                                } else {
                                                    c3442a = interfaceC1248f;
                                                }
                                                eVar2 = fVar.f12232b;
                                                if (eVar2 != null) {
                                                    if (bArr2 != null) {
                                                        z23 = true;
                                                    } else {
                                                        z23 = false;
                                                    }
                                                    if (z23) {
                                                        String str1111115 = eVar2.f12238h;
                                                        str1111115.getClass();
                                                        bArrM16762j2 = C13019q.m16762j(str1111115);
                                                    } else {
                                                        bArrM16762j2 = null;
                                                    }
                                                    boolean z31111111111113 = z23;
                                                    Uri uriM939d1111114 = C0507V.m939d(str2, eVar2.f12231a);
                                                    C1255m.m2207u(uriM939d1111114, "The uri must be set.");
                                                    C1256n c1256n1111114 = new C1256n(uriM939d1111114, 1, null, 0L, eVar2.f12239j, eVar2.f12240k, null, 0, map);
                                                    if (bArr2 != null) {
                                                        bArrM16762j2.getClass();
                                                        c3442a2 = new C3442a(interfaceC1248f, bArr2, bArrM16762j2);
                                                    } else {
                                                        c3442a2 = interfaceC1248f;
                                                    }
                                                    z20 = z31111111111113;
                                                    interfaceC1248f2 = c3442a2;
                                                    c1256n = c1256n1111114;
                                                } else {
                                                    c1256n = null;
                                                    interfaceC1248f2 = null;
                                                    z20 = false;
                                                }
                                                long j31111111 = j18 + j20;
                                                long j31111112 = j31111111 + fVar.f12233c;
                                                i12 = c3602dM5584g.f12164j + fVar.f12234d;
                                                if (c3448g != 0) {
                                                    c1256n2 = c3448g.f11570q;
                                                    if (c1256n != c1256n2) {
                                                        z21 = true;
                                                    } else {
                                                        z21 = true;
                                                    }
                                                    if (uriM5624c.equals(c3448g.f11566m)) {
                                                        z22 = false;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    if (z21) {
                                                        interfaceC3449h2 = null;
                                                    } else {
                                                        interfaceC3449h2 = null;
                                                    }
                                                    c20742g = c3448g.f11578y;
                                                    c0497k = c3448g.f11579z;
                                                    interfaceC3449h = interfaceC3449h2;
                                                } else {
                                                    c20742g = new C20742g(null);
                                                    interfaceC3449h = null;
                                                    c0497k = new C0497K(10);
                                                }
                                                C20742g c20742g1112 = c20742g;
                                                boolean z31111111111114 = !z17;
                                                sparseArray = (SparseArray) r20.f11524d.f11688a;
                                                c0506u = (C0506U) sparseArray.get(i12);
                                                if (c0506u == null) {
                                                    c0506u = new C0506U(9223372036854775806L);
                                                    sparseArray.put(i12, c0506u);
                                                }
                                                bVar4.f11541a = new C3448g(r20.f11521a, c3442a, c1256n1111113, c25739r, z19, interfaceC1248f2, c1256n, z20, uriM5624c, r20.f11529i, selectionReason1111, selectionData1111, j31111111, j31111112, eVarM5338f2.f11548b, eVarM5338f2.f11549c, z31111111111114, i12, fVar.f12241l, z31111111111111, c0506u, fVar.f12236f, interfaceC3449h, c20742g1112, c0497k, z16, z15, r20.f11531k);
                                            }
                                        }
                                    }
                                }
                            }
                            bVar4.f11542b = true;
                        }
                    }
                }
                z24 = bVar4.f11542b;
                abstractC5728b = bVar4.f11541a;
                uri = bVar4.f11543c;
                if (z24) {
                    this.f11657t0 = j10;
                    this.f11660w0 = true;
                    return true;
                }
                if (abstractC5728b == null) {
                    if (uri != null) {
                        return false;
                    }
                    C3450i.this.f11594b.m5593q(uri);
                    return false;
                }
                if (abstractC5728b instanceof C3448g) {
                    c3448g2 = (C3448g) abstractC5728b;
                    arrayList = this.f11617L;
                    if (!arrayList.isEmpty()) {
                        if (!m5375r().m5348c()) {
                            m5374q(arrayList.size() - 1);
                        }
                        if (c3448g2.f11567n) {
                            while (size >= 0) {
                                j21 = arrayList.get(size).f19355g;
                                j22 = c3448g2.f19355g;
                                if (j21 >= j22) {
                                    break;
                                    break;
                                }
                                if (j21 != j22) {
                                }
                            }
                        }
                    }
                    this.f11615B0 = c3448g2;
                    this.f11643i0 = c3448g2.f19352d;
                    this.f11657t0 = C16311C.TIME_UNSET;
                    arrayList.add(c3448g2);
                    AbstractC6765E.b bVar9 = AbstractC6765E.f22962b;
                    aVar = new AbstractC6765E.a();
                    while (i13 < r6) {
                        aVar.m9111c(Integer.valueOf(bVar6.f16832q + bVar6.f16831p));
                    }
                    C6809l0 c6809l0M9128g4 = aVar.m9128g();
                    c3448g2.f11555D = this;
                    c3448g2.f11560I = c6809l0M9128g4;
                    bVarArr = this.f11625Y;
                    length = bVarArr.length;
                    i14 = 0;
                    while (i14 < length) {
                        bVar = bVarArr[i14];
                        bVar.getClass();
                        bVar.f16811E = c3448g2.f11564k;
                        if (c3448g2.f11563L) {
                            i15 = 1;
                            bVar.f16815I = true;
                        } else {
                            i15 = 1;
                        }
                        i14 += i15;
                    }
                }
                this.f11624X = abstractC5728b;
                c7036j.m9539d(abstractC5728b, this, this.f11646k.getMinimumLoadableRetryCount(abstractC5728b.f19351c));
                return true;
            }
        }
        return false;
    }

    @Override // p441V3.C7036j.a
    /* JADX INFO: renamed from: c */
    public final void mo5366c(C7036j.d dVar, long j10, long j11, boolean z10) {
        AbstractC5728b abstractC5728b = (AbstractC5728b) dVar;
        this.f11624X = null;
        long j12 = abstractC5728b.f19349a;
        C1239A c1239a = abstractC5728b.f19357i;
        C4994q c4994q = new C4994q(abstractC5728b.f19350b, c1239a.f3716c, c1239a.f3717d, j10, j11, c1239a.f3715b);
        this.f11646k.getClass();
        this.f11661x.m7295b(c4994q, abstractC5728b.f19351c, this.f11629b, abstractC5728b.f19352d, abstractC5728b.f19353e, abstractC5728b.f19354f, abstractC5728b.f19355g, abstractC5728b.f19356h);
        if (z10) {
            return;
        }
        if (m5376t() || this.f11642h0 == 0) {
            m5380x();
        }
        if (this.f11642h0 > 0) {
            this.f11631c.mo5359c(this);
        }
    }

    @Override // p441V3.C7036j.a
    /* JADX INFO: renamed from: e */
    public final void mo5367e(C7036j.d dVar, long j10, long j11, int i10) {
        C4994q c4994q;
        AbstractC5728b abstractC5728b = (AbstractC5728b) dVar;
        if (i10 == 0) {
            long j12 = abstractC5728b.f19349a;
            c4994q = new C4994q(abstractC5728b.f19350b, j10);
        } else {
            long j13 = abstractC5728b.f19349a;
            C1239A c1239a = abstractC5728b.f19357i;
            c4994q = new C4994q(abstractC5728b.f19350b, c1239a.f3716c, c1239a.f3717d, j10, j11, c1239a.f3715b);
        }
        this.f11661x.m7298e(c4994q, abstractC5728b.f19351c, this.f11629b, abstractC5728b.f19352d, abstractC5728b.f19353e, abstractC5728b.f19354f, abstractC5728b.f19355g, abstractC5728b.f19356h, i10);
    }

    @Override // p521Z3.InterfaceC8202p
    public final void endTracks() {
        this.f11664y0 = true;
        this.f11621U.post(this.f11620T);
    }

    @Override // p441V3.C7036j.a
    /* JADX INFO: renamed from: f */
    public final void mo5368f(C7036j.d dVar, long j10, long j11) {
        AbstractC5728b abstractC5728b = (AbstractC5728b) dVar;
        this.f11624X = null;
        C3447f c3447f = this.f11633d;
        c3447f.getClass();
        if (abstractC5728b instanceof C3447f.a) {
            C3447f.a aVar = (C3447f.a) abstractC5728b;
            c3447f.f11533m = aVar.f19358j;
            Uri uri = aVar.f19350b.f3770a;
            byte[] bArr = aVar.f11540l;
            bArr.getClass();
            C0201s c0201s = c3447f.f11530j;
            c0201s.getClass();
            uri.getClass();
            ((C3446e) c0201s.f662a).put(uri, bArr);
        }
        long j12 = abstractC5728b.f19349a;
        C1239A c1239a = abstractC5728b.f19357i;
        C4994q c4994q = new C4994q(abstractC5728b.f19350b, c1239a.f3716c, c1239a.f3717d, j10, j11, c1239a.f3715b);
        this.f11646k.getClass();
        this.f11661x.m7296c(c4994q, abstractC5728b.f19351c, this.f11629b, abstractC5728b.f19352d, abstractC5728b.f19353e, abstractC5728b.f19354f, abstractC5728b.f19355g, abstractC5728b.f19356h);
        if (this.f11640g0) {
            this.f11631c.mo5359c(this);
            return;
        }
        C9229f.a aVar2 = new C9229f.a();
        aVar2.f32464a = this.f11656s0;
        mo5351a(new C9229f(aVar2));
    }

    @Override // p360R3.InterfaceC4967K
    public final long getBufferedPositionUs() {
        long j10;
        if (this.f11660w0) {
            return Long.MIN_VALUE;
        }
        if (m5376t()) {
            return this.f11657t0;
        }
        long jMax = this.f11656s0;
        C3448g c3448gM5375r = m5375r();
        if (!c3448gM5375r.f11559H) {
            ArrayList<C3448g> arrayList = this.f11617L;
            c3448gM5375r = arrayList.size() > 1 ? (C3448g) C2491c.m3973b(2, arrayList) : null;
        }
        if (c3448gM5375r != null) {
            jMax = Math.max(jMax, c3448gM5375r.f19356h);
        }
        if (this.f11638f0) {
            for (b bVar : this.f11625Y) {
                synchronized (bVar) {
                    j10 = bVar.f16838w;
                }
                jMax = Math.max(jMax, j10);
            }
        }
        return jMax;
    }

    @Override // p360R3.InterfaceC4967K
    public final long getNextLoadPositionUs() {
        if (m5376t()) {
            return this.f11657t0;
        }
        if (this.f11660w0) {
            return Long.MIN_VALUE;
        }
        return m5375r().f19356h;
    }

    @Override // p360R3.InterfaceC4967K
    public final boolean isLoading() {
        return this.f11648l.m9537b();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0084  */
    @Override // p441V3.C7036j.a
    /* JADX INFO: renamed from: j */
    public final C7036j.b mo5369j(C7036j.d dVar, long j10, long j11, IOException iOException, int i10) {
        boolean zM5583d;
        boolean z10;
        int iIndexOf;
        C7036j.b bVar;
        int i11;
        AbstractC5728b abstractC5728b = (AbstractC5728b) dVar;
        boolean z11 = abstractC5728b instanceof C3448g;
        if (z11 && !((C3448g) abstractC5728b).m5348c() && (iOException instanceof C1265w) && ((i11 = ((C1265w) iOException).f3823c) == 410 || i11 == 404)) {
            return C7036j.f23721d;
        }
        long j12 = abstractC5728b.f19357i.f3715b;
        C1239A c1239a = abstractC5728b.f19357i;
        C4994q c4994q = new C4994q(abstractC5728b.f19350b, c1239a.f3716c, c1239a.f3717d, j10, j11, j12);
        C0519d0.m991e0(abstractC5728b.f19355g);
        C0519d0.m991e0(abstractC5728b.f19356h);
        InterfaceC7035i.c cVar = new InterfaceC7035i.c(i10, iOException);
        C3447f c3447f = this.f11633d;
        c3447f.getClass();
        boolean z12 = abstractC5728b instanceof C3448g;
        InterfaceC7035i.a aVarM5339a = z12 ? c3447f.m5339a(((C3448g) abstractC5728b).f11566m) : new InterfaceC7035i.a(1, 0, c3447f.f11538r.length(), c3447f.m5342d(SystemClock.elapsedRealtime()));
        C7034h c7034h = this.f11646k;
        InterfaceC7035i.b bVarM9535b = c7034h.m9535b(aVarM5339a, cVar);
        if (bVarM9535b == null) {
            z10 = false;
        } else {
            int i12 = bVarM9535b.f23717a;
            long j13 = bVarM9535b.f23718b;
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException(C1357c.m2282a(i12, "Invalid fallback selection type: "));
                }
                int iM32106b = c3447f.f11528h.m32106b(abstractC5728b.f19352d);
                if (iM32106b == -1 || (iIndexOf = c3447f.f11538r.indexOf(iM32106b)) == -1) {
                    z10 = false;
                } else {
                    zM5583d = c3447f.f11538r.mo8921c(iIndexOf, j13);
                    z10 = zM5583d;
                }
            } else if (z12) {
                zM5583d = c3447f.f11527g.m5583d(((C3448g) abstractC5728b).f11566m, j13);
                z10 = zM5583d;
            } else {
                z10 = false;
            }
        }
        if (z10) {
            if (z11 && j12 == 0) {
                ArrayList<C3448g> arrayList = this.f11617L;
                C1255m.m2211y(arrayList.remove(arrayList.size() - 1) == abstractC5728b);
                if (arrayList.isEmpty()) {
                    this.f11657t0 = this.f11656s0;
                } else {
                    ((C3448g) C5173M.m7511d(arrayList)).f11561J = true;
                }
            }
            bVar = C7036j.f23722e;
        } else {
            long jMo9534a = c7034h.mo9534a(cVar);
            bVar = jMo9534a != C16311C.TIME_UNSET ? new C7036j.b(0, jMo9534a) : C7036j.f23723f;
        }
        C7036j.b bVar2 = bVar;
        int i13 = bVar2.f23727a;
        boolean z13 = i13 == 0 || i13 == 1;
        this.f11661x.m7297d(c4994q, abstractC5728b.f19351c, this.f11629b, abstractC5728b.f19352d, abstractC5728b.f19353e, abstractC5728b.f19354f, abstractC5728b.f19355g, abstractC5728b.f19356h, iOException, !z13);
        if (!z13) {
            this.f11624X = null;
        }
        if (z10) {
            if (!this.f11640g0) {
                C9229f.a aVar = new C9229f.a();
                aVar.f32464a = this.f11656s0;
                mo5351a(new C9229f(aVar));
                return bVar2;
            }
            this.f11631c.mo5359c(this);
        }
        return bVar2;
    }

    @Override // p360R3.C4965I.c
    /* JADX INFO: renamed from: k */
    public final void mo5370k() {
        this.f11621U.post(this.f11619Q);
    }

    /* JADX INFO: renamed from: l */
    public final void m5371l() {
        C1255m.m2211y(this.f11640g0);
        this.f11649l0.getClass();
        this.f11650m0.getClass();
    }

    /* JADX INFO: renamed from: m */
    public final boolean m5372m(int i10) {
        int i11 = i10;
        while (true) {
            ArrayList<C3448g> arrayList = this.f11617L;
            if (i11 >= arrayList.size()) {
                C3448g c3448g = arrayList.get(i10);
                for (int i12 = 0; i12 < this.f11625Y.length; i12++) {
                    if (this.f11625Y[i12].m7240p() > c3448g.m5347b(i12)) {
                        return false;
                    }
                }
                return true;
            }
            if (arrayList.get(i11).f11563L) {
                return false;
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: o */
    public final C4975T m5373o(C25713N[] c25713nArr) {
        for (int i10 = 0; i10 < c25713nArr.length; i10++) {
            C25713N c25713n = c25713nArr[i10];
            C25739r[] c25739rArr = new C25739r[c25713n.f88472a];
            for (int i11 = 0; i11 < c25713n.f88472a; i11++) {
                C25739r c25739r = c25713n.f88475d[i11];
                int iMo12974a = this.f11641h.mo12974a(c25739r);
                C25739r.a aVarM32155a = c25739r.m32155a();
                aVarM32155a.f88873O = iMo12974a;
                c25739rArr[i11] = new C25739r(aVarM32155a);
            }
            c25713nArr[i10] = new C25713N(c25713n.f88473b, c25739rArr);
        }
        return new C4975T(c25713nArr);
    }

    @Override // p441V3.C7036j.e
    public final void onLoaderReleased() {
        for (b bVar : this.f11625Y) {
            bVar.m7249y(true);
            InterfaceC9207f interfaceC9207f = bVar.f16823h;
            if (interfaceC9207f != null) {
                interfaceC9207f.mo12962d(bVar.f16820e);
                bVar.f16823h = null;
                bVar.f16822g = null;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m5374q(int i10) {
        ArrayList<C3448g> arrayList;
        ArrayList<C3448g> arrayList2;
        C1255m.m2211y(!this.f11648l.m9537b());
        int i11 = i10;
        while (true) {
            arrayList = this.f11617L;
            if (i11 >= arrayList.size()) {
                i11 = -1;
                break;
            } else if (m5372m(i11)) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 == -1) {
            return;
        }
        long j10 = m5375r().f19356h;
        C3448g c3448g = arrayList.get(i11);
        int size = arrayList.size();
        int i12 = C0519d0.f1713a;
        if (i11 < 0 || size > arrayList.size() || i11 > size) {
            throw new IllegalArgumentException();
        }
        if (i11 != size) {
            arrayList.subList(i11, size).clear();
        }
        int i13 = 0;
        while (i13 < this.f11625Y.length) {
            int iM5347b = c3448g.m5347b(i13);
            b bVar = this.f11625Y[i13];
            long jM7236k = bVar.m7236k(iM5347b);
            C4964H c4964h = bVar.f16816a;
            C1255m.m2200n(jM7236k <= c4964h.f16802g);
            c4964h.f16802g = jM7236k;
            InterfaceC7028b interfaceC7028b = c4964h.f16796a;
            int i14 = c4964h.f16797b;
            if (jM7236k != 0) {
                C4964H.a aVar = c4964h.f16799d;
                arrayList2 = arrayList;
                if (jM7236k != aVar.f16803a) {
                    while (c4964h.f16802g > aVar.f16804b) {
                        aVar = aVar.f16806d;
                    }
                    C4964H.a aVar2 = aVar.f16806d;
                    aVar2.getClass();
                    if (aVar2.f16805c != null) {
                        interfaceC7028b.mo9528b(aVar2);
                        aVar2.f16805c = null;
                        aVar2.f16806d = null;
                    }
                    C4964H.a aVar3 = new C4964H.a(aVar.f16804b, i14);
                    aVar.f16806d = aVar3;
                    if (c4964h.f16802g == aVar.f16804b) {
                        aVar = aVar3;
                    }
                    c4964h.f16801f = aVar;
                    if (c4964h.f16800e == aVar2) {
                        c4964h.f16800e = aVar3;
                    }
                }
                i13++;
                arrayList = arrayList2;
            } else {
                arrayList2 = arrayList;
            }
            C4964H.a aVar4 = c4964h.f16799d;
            if (aVar4.f16805c != null) {
                interfaceC7028b.mo9528b(aVar4);
                aVar4.f16805c = null;
                aVar4.f16806d = null;
            }
            C4964H.a aVar5 = new C4964H.a(c4964h.f16802g, i14);
            c4964h.f16799d = aVar5;
            c4964h.f16800e = aVar5;
            c4964h.f16801f = aVar5;
            i13++;
            arrayList = arrayList2;
        }
        ArrayList<C3448g> arrayList3 = arrayList;
        if (arrayList3.isEmpty()) {
            this.f11657t0 = this.f11656s0;
        } else {
            ((C3448g) C5173M.m7511d(arrayList3)).f11561J = true;
        }
        this.f11660w0 = false;
        int i15 = this.f11634d0;
        long j11 = c3448g.f19355g;
        InterfaceC5003z.a aVar6 = this.f11661x;
        aVar6.getClass();
        C4997t c4997t = new C4997t(1, i15, null, 3, null, C0519d0.m991e0(j11), C0519d0.m991e0(j10));
        InterfaceC4999v.b bVar2 = aVar6.f17056b;
        bVar2.getClass();
        aVar6.m7294a(new C5002y(aVar6, bVar2, c4997t));
    }

    /* JADX INFO: renamed from: r */
    public final C3448g m5375r() {
        return (C3448g) C2491c.m3973b(1, this.f11617L);
    }

    @Override // p360R3.InterfaceC4967K
    public final void reevaluateBuffer(long j10) {
        boolean z10;
        C7036j c7036j = this.f11648l;
        if (c7036j.f23726c == null && !m5376t()) {
            boolean zM9537b = c7036j.m9537b();
            C3447f c3447f = this.f11633d;
            List<C3448g> list = this.f11618M;
            boolean z11 = false;
            if (zM9537b) {
                this.f11624X.getClass();
                if (c3447f.f11534n == null ? c3447f.f11538r.mo8954d(j10, this.f11624X, list) : false) {
                    c7036j.m9536a();
                    return;
                }
                return;
            }
            int size = list.size();
            while (size > 0 && c3447f.m5341c(list.get(size - 1)) == 2) {
                size--;
            }
            if (size < list.size()) {
                m5374q(size);
            }
            int size2 = (c3447f.f11534n != null || c3447f.f11538r.length() < 2) ? list.size() : c3447f.f11538r.evaluateQueueSize(j10, list);
            if (size2 < this.f11617L.size()) {
                m5374q(size2);
            }
            if (this.f11638f0 && this.f11662x0 != Long.MIN_VALUE) {
                boolean z12 = true;
                int i10 = 0;
                while (true) {
                    b[] bVarArr = this.f11625Y;
                    if (i10 >= bVarArr.length) {
                        break;
                    }
                    if (this.f11654q0[i10] && (this.f11655r0[i10] || !this.f11653p0)) {
                        b bVar = bVarArr[i10];
                        synchronized (bVar) {
                            z10 = bVar.f16839x != -1;
                        }
                        z12 &= z10;
                    }
                    i10++;
                }
                z11 = z12;
            }
            if (z11) {
                this.f11660w0 = true;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m5376t() {
        return this.f11657t0 != C16311C.TIME_UNSET;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v15, types: [L3.m$b[]] */
    /* JADX WARN: Type inference failed for: r2v1, types: [L3.m$b[]] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [Z3.M] */
    /* JADX WARN: Type inference failed for: r6v4, types: [L3.m$b, R3.I] */
    /* JADX WARN: Type inference failed for: r6v5, types: [Z3.l] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // p521Z3.InterfaceC8202p
    public final InterfaceC8183M track(int i10, int i11) {
        Integer numValueOf = Integer.valueOf(i11);
        Set<Integer> set = f11613C0;
        boolean zContains = set.contains(numValueOf);
        HashSet hashSet = this.f11628a0;
        SparseIntArray sparseIntArray = this.f11630b0;
        ?? bVar = 0;
        bVar = 0;
        if (zContains) {
            C1255m.m2200n(set.contains(Integer.valueOf(i11)));
            int i12 = sparseIntArray.get(i11, -1);
            if (i12 != -1) {
                if (hashSet.add(Integer.valueOf(i11))) {
                    this.f11626Z[i12] = i10;
                }
                bVar = this.f11626Z[i12] == i10 ? this.f11625Y[i12] : m5362n(i10, i11);
            }
        } else {
            int i13 = 0;
            while (true) {
                ?? r10 = this.f11625Y;
                if (i13 >= r10.length) {
                    break;
                }
                if (this.f11626Z[i13] == i10) {
                    bVar = r10[i13];
                    break;
                }
                i13++;
            }
        }
        if (bVar == 0) {
            if (this.f11664y0) {
                return m5362n(i10, i11);
            }
            int length = this.f11625Y.length;
            boolean z10 = i11 == 1 || i11 == 2;
            bVar = new b(this.f11635e, this.f11641h, this.f11644j, this.f11623W);
            bVar.f16835t = this.f11656s0;
            if (z10) {
                bVar.f11674K = this.f11614A0;
                bVar.f16808B = true;
            }
            long j10 = this.f11665z0;
            if (bVar.f16814H != j10) {
                bVar.f16814H = j10;
                bVar.f16808B = true;
            }
            C3448g c3448g = this.f11615B0;
            if (c3448g != null) {
                bVar.f16811E = c3448g.f11564k;
            }
            bVar.f16821f = this;
            int i14 = length + 1;
            int[] iArrCopyOf = Arrays.copyOf(this.f11626Z, i14);
            this.f11626Z = iArrCopyOf;
            iArrCopyOf[length] = i10;
            b[] bVarArr = this.f11625Y;
            int i15 = C0519d0.f1713a;
            ?? CopyOf = Arrays.copyOf(bVarArr, bVarArr.length + 1);
            CopyOf[bVarArr.length] = bVar;
            this.f11625Y = (b[]) CopyOf;
            boolean[] zArrCopyOf = Arrays.copyOf(this.f11655r0, i14);
            this.f11655r0 = zArrCopyOf;
            zArrCopyOf[length] = z10;
            this.f11653p0 |= z10;
            hashSet.add(Integer.valueOf(i11));
            sparseIntArray.append(i11, length);
            if (m5364s(i11) > m5364s(this.f11634d0)) {
                this.f11636e0 = length;
                this.f11634d0 = i11;
            }
            this.f11654q0 = Arrays.copyOf(this.f11654q0, i14);
        }
        if (i11 != 5) {
            return bVar;
        }
        if (this.f11632c0 == null) {
            this.f11632c0 = new a(bVar, this.f11663y);
        }
        return this.f11632c0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u */
    public final void m5377u() {
        List<C25739r> list;
        int i10;
        if (!this.f11647k0 && this.f11651n0 == null && this.f11638f0) {
            int i11 = 0;
            for (b bVar : this.f11625Y) {
                if (bVar.m7243s() == null) {
                    return;
                }
            }
            C4975T c4975t = this.f11649l0;
            if (c4975t != null) {
                int i12 = c4975t.f16906a;
                int[] iArr = new int[i12];
                this.f11651n0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i13 = 0; i13 < i12; i13++) {
                    int i14 = 0;
                    while (true) {
                        b[] bVarArr = this.f11625Y;
                        if (i14 >= bVarArr.length) {
                            break;
                        }
                        C25739r c25739rM7243s = bVarArr[i14].m7243s();
                        c25739rM7243s.getClass();
                        C25739r c25739r = this.f11649l0.m7255a(i13).f88475d[0];
                        String str = c25739r.f88847o;
                        String str2 = c25739rM7243s.f88847o;
                        int iM32063h = C25700A.m32063h(str2);
                        if (iM32063h == 3) {
                            if ((Objects.equals(str2, str) || ((MimeTypes.APPLICATION_MP4CEA608.equals(str2) || MimeTypes.APPLICATION_CEA608.equals(str2)) && (MimeTypes.APPLICATION_MP4CEA608.equals(str) || MimeTypes.APPLICATION_CEA608.equals(str)))) && ((!MimeTypes.APPLICATION_CEA608.equals(str2) && !MimeTypes.APPLICATION_MP4CEA608.equals(str2) && !MimeTypes.APPLICATION_CEA708.equals(str2)) || c25739rM7243s.f88821L == c25739r.f88821L)) {
                                this.f11651n0[i13] = i14;
                                break;
                                break;
                            }
                            i14++;
                        } else {
                            if (iM32063h == C25700A.m32063h(str)) {
                                this.f11651n0[i13] = i14;
                                break;
                            }
                            i14++;
                        }
                    }
                }
                Iterator<C3451j> it = this.f11622V.iterator();
                while (it.hasNext()) {
                    it.next().m5360b();
                }
                return;
            }
            int length = this.f11625Y.length;
            int i15 = 0;
            int i16 = -1;
            int i17 = -2;
            while (true) {
                int i18 = 1;
                if (i15 >= length) {
                    break;
                }
                C25739r c25739rM7243s2 = this.f11625Y[i15].m7243s();
                c25739rM7243s2.getClass();
                String str3 = c25739rM7243s2.f88847o;
                if (C25700A.m32068m(str3)) {
                    i18 = 2;
                } else if (!C25700A.m32064i(str3)) {
                    i18 = C25700A.m32067l(str3) ? 3 : -2;
                }
                if (m5364s(i18) > m5364s(i17)) {
                    i16 = i15;
                    i17 = i18;
                } else if (i18 == i17 && i16 != -1) {
                    i16 = -1;
                }
                i15++;
            }
            C25713N c25713n = this.f11633d.f11528h;
            int i19 = c25713n.f88472a;
            this.f11652o0 = -1;
            this.f11651n0 = new int[length];
            for (int i20 = 0; i20 < length; i20++) {
                this.f11651n0[i20] = i20;
            }
            C25713N[] c25713nArr = new C25713N[length];
            int i21 = 0;
            while (i21 < length) {
                C25739r c25739rM7243s3 = this.f11625Y[i21].m7243s();
                c25739rM7243s3.getClass();
                C25739r c25739r2 = this.f11637f;
                String str4 = this.f11627a;
                if (i21 == i16) {
                    C25739r[] c25739rArr = new C25739r[i19];
                    for (int i22 = i11; i22 < i19; i22++) {
                        C25739r c25739rM32157d = c25713n.f88475d[i22];
                        if (i17 == 1 && c25739r2 != null) {
                            c25739rM32157d = c25739rM32157d.m32157d(c25739r2);
                        }
                        c25739rArr[i22] = i19 == 1 ? c25739rM7243s3.m32157d(c25739rM32157d) : m5363p(c25739rM32157d, c25739rM7243s3, true);
                    }
                    c25713nArr[i21] = new C25713N(str4, c25739rArr);
                    this.f11652o0 = i21;
                    i10 = 0;
                } else {
                    String str5 = c25739rM7243s3.f88847o;
                    if (i17 != 2 || !C25700A.m32064i(str5)) {
                        c25739r2 = null;
                        if (i17 == 2 && C25700A.m32067l(str5) && (list = this.f11639g) != null && list.size() == 1) {
                            c25739r2 = list.get(0);
                        }
                    }
                    StringBuilder sbM32e = C0004e.m32e(str4, ":muxed:");
                    sbM32e.append(i21 < i16 ? i21 : i21 - 1);
                    String string = sbM32e.toString();
                    i10 = 0;
                    C25739r.a aVarM32155a = m5363p(c25739r2, c25739rM7243s3, false).m32155a();
                    aVarM32155a.f88891l = str4;
                    c25713nArr[i21] = new C25713N(string, new C25739r(aVarM32155a));
                }
                i21++;
                i11 = i10;
            }
            int i23 = i11;
            this.f11649l0 = m5373o(c25713nArr);
            C1255m.m2211y(this.f11650m0 == null ? 1 : i23);
            this.f11650m0 = Collections.EMPTY_SET;
            this.f11640g0 = true;
            this.f11631c.m5358a();
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m5378v() throws IOException {
        IOException iOException;
        C7036j c7036j = this.f11648l;
        IOException iOException2 = c7036j.f23726c;
        if (iOException2 != null) {
            throw iOException2;
        }
        C7036j.c<? extends C7036j.d> cVar = c7036j.f23725b;
        if (cVar != null && (iOException = cVar.f23733e) != null && cVar.f23734f > cVar.f23729a) {
            throw iOException;
        }
        C3447f c3447f = this.f11633d;
        C4979b c4979b = c3447f.f11534n;
        if (c4979b != null) {
            throw c4979b;
        }
        Uri uri = c3447f.f11535o;
        if (uri == null || !uri.equals(c3447f.f11536p)) {
            return;
        }
        c3447f.f11527g.m5592p(c3447f.f11535o);
    }

    /* JADX INFO: renamed from: w */
    public final void m5379w(C25713N[] c25713nArr, int... iArr) {
        this.f11649l0 = m5373o(c25713nArr);
        this.f11650m0 = new HashSet();
        for (int i10 : iArr) {
            this.f11650m0.add(this.f11649l0.m7255a(i10));
        }
        this.f11652o0 = 0;
        Handler handler = this.f11621U;
        final C3450i.a aVar = this.f11631c;
        Objects.requireNonNull(aVar);
        handler.post(new Runnable() { // from class: L3.l
            @Override // java.lang.Runnable
            public final void run() {
                aVar.m5358a();
            }
        });
        this.f11640g0 = true;
    }

    /* JADX INFO: renamed from: x */
    public final void m5380x() {
        for (b bVar : this.f11625Y) {
            bVar.m7249y(this.f11658u0);
        }
        this.f11658u0 = false;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m5381y(long j10, boolean z10) throws Throwable {
        C3448g c3448g;
        boolean z11;
        boolean zM7230A;
        this.f11656s0 = j10;
        if (m5376t()) {
            this.f11657t0 = j10;
            return true;
        }
        boolean z12 = this.f11633d.f11537q;
        ArrayList<C3448g> arrayList = this.f11617L;
        if (!z12) {
            c3448g = null;
            break;
        }
        int i10 = 0;
        while (true) {
            if (i10 >= arrayList.size()) {
                c3448g = null;
                break;
            }
            c3448g = arrayList.get(i10);
            if (c3448g.f19355g == j10) {
                break;
            }
            i10++;
        }
        if (this.f11638f0 && !z10 && !arrayList.isEmpty()) {
            int length = this.f11625Y.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    z11 = true;
                    break;
                }
                b bVar = this.f11625Y[i11];
                if (c3448g != null) {
                    zM7230A = bVar.m7250z(c3448g.m5347b(i11));
                } else {
                    long nextLoadPositionUs = getNextLoadPositionUs();
                    zM7230A = bVar.m7230A(j10, nextLoadPositionUs == Long.MIN_VALUE || j10 < nextLoadPositionUs);
                }
                if (!zM7230A && (this.f11655r0[i11] || !this.f11653p0)) {
                    z11 = false;
                    break;
                }
                i11++;
            }
            if (z11) {
                return false;
            }
        }
        this.f11657t0 = j10;
        this.f11660w0 = false;
        arrayList.clear();
        C7036j c7036j = this.f11648l;
        if (!c7036j.m9537b()) {
            c7036j.f23726c = null;
            m5380x();
            return true;
        }
        if (this.f11638f0) {
            for (b bVar2 : this.f11625Y) {
                bVar2.m7235j();
            }
        }
        c7036j.m9536a();
        return true;
    }

    @Override // p521Z3.InterfaceC8202p
    /* JADX INFO: renamed from: b */
    public final void mo5365b(InterfaceC8176F interfaceC8176F) {
    }
}
