package p360R3;

import android.net.Uri;
import android.os.Handler;
import androidx.media3.exoplayer.C9229f;
import androidx.media3.exoplayer.drm.InterfaceC9207f;
import androidx.media3.exoplayer.drm.InterfaceC9211j;
import androidx.media3.exoplayer.drm.InterfaceC9212k;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import p047C3.C0497K;
import p047C3.C0519d0;
import p047C3.C0538n;
import p047C3.C0550x;
import p112F3.C1239A;
import p112F3.C1255m;
import p112F3.C1256n;
import p112F3.InterfaceC1248f;
import p154H3.C1890f;
import p174I3.C2180A0;
import p174I3.C2209b0;
import p195J3.RunnableC2467L0;
import p196J4.C2654X0;
import p196J4.RunnableC2741m0;
import p422U3.InterfaceC6600q;
import p434Uf.AbstractC6767G;
import p441V3.C7036j;
import p441V3.InterfaceC7028b;
import p441V3.InterfaceC7035i;
import p461W3.ExecutorC7398a;
import p521Z3.C8173C;
import p521Z3.C8175E;
import p521Z3.C8196j;
import p521Z3.C8198l;
import p521Z3.C8210x;
import p521Z3.InterfaceC8176F;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8202p;
import p760m4.C20574b;
import p866s4.C23023d;
import p987z3.C25700A;
import p987z3.C25701B;
import p987z3.C25713N;
import p987z3.C25739r;
import p987z3.C25747z;
import p987z3.InterfaceC25734m;

/* JADX INFO: renamed from: R3.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4962F implements InterfaceC4998u, InterfaceC8202p, C7036j.a<b>, C7036j.e, C4965I.c {

    /* JADX INFO: renamed from: u0 */
    public static final Map<String, String> f16708u0;

    /* JADX INFO: renamed from: v0 */
    public static final C25739r f16709v0;

    /* JADX INFO: renamed from: H */
    public final C4980c f16710H;

    /* JADX INFO: renamed from: L */
    public final C0538n f16711L;

    /* JADX INFO: renamed from: M */
    public final RunnableC4959C f16712M;

    /* JADX INFO: renamed from: Q */
    public final RunnableC4960D f16713Q;

    /* JADX INFO: renamed from: T */
    public final Handler f16714T;

    /* JADX INFO: renamed from: U */
    public InterfaceC4998u.a f16715U;

    /* JADX INFO: renamed from: V */
    public C20574b f16716V;

    /* JADX INFO: renamed from: W */
    public a[] f16717W;

    /* JADX INFO: renamed from: X */
    public C4965I[] f16718X;

    /* JADX INFO: renamed from: Y */
    public d[] f16719Y;

    /* JADX INFO: renamed from: Z */
    public boolean f16720Z;

    /* JADX INFO: renamed from: a */
    public final Uri f16721a;

    /* JADX INFO: renamed from: a0 */
    public boolean f16722a0;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1248f f16723b;

    /* JADX INFO: renamed from: b0 */
    public boolean f16724b0;

    /* JADX INFO: renamed from: c */
    public final InterfaceC9212k f16725c;

    /* JADX INFO: renamed from: c0 */
    public boolean f16726c0;

    /* JADX INFO: renamed from: d */
    public final InterfaceC7035i f16727d;

    /* JADX INFO: renamed from: d0 */
    public e f16728d0;

    /* JADX INFO: renamed from: e */
    public final InterfaceC5003z.a f16729e;

    /* JADX INFO: renamed from: e0 */
    public InterfaceC8176F f16730e0;

    /* JADX INFO: renamed from: f */
    public final InterfaceC9211j.a f16731f;

    /* JADX INFO: renamed from: f0 */
    public long f16732f0;

    /* JADX INFO: renamed from: g */
    public final C4963G f16733g;

    /* JADX INFO: renamed from: g0 */
    public boolean f16734g0;

    /* JADX INFO: renamed from: h */
    public final InterfaceC7028b f16735h;

    /* JADX INFO: renamed from: h0 */
    public int f16736h0;

    /* JADX INFO: renamed from: i0 */
    public final long f16737i0 = Long.MIN_VALUE;

    /* JADX INFO: renamed from: j */
    public final String f16738j;

    /* JADX INFO: renamed from: j0 */
    public boolean f16739j0;

    /* JADX INFO: renamed from: k */
    public final long f16740k;

    /* JADX INFO: renamed from: k0 */
    public boolean f16741k0;

    /* JADX INFO: renamed from: l */
    public final C25739r f16742l;

    /* JADX INFO: renamed from: l0 */
    public boolean f16743l0;

    /* JADX INFO: renamed from: m0 */
    public int f16744m0;

    /* JADX INFO: renamed from: n0 */
    public boolean f16745n0;

    /* JADX INFO: renamed from: o0 */
    public long f16746o0;

    /* JADX INFO: renamed from: p0 */
    public long f16747p0;

    /* JADX INFO: renamed from: q0 */
    public boolean f16748q0;

    /* JADX INFO: renamed from: r0 */
    public int f16749r0;

    /* JADX INFO: renamed from: s0 */
    public boolean f16750s0;

    /* JADX INFO: renamed from: t0 */
    public boolean f16751t0;

    /* JADX INFO: renamed from: x */
    public final long f16752x;

    /* JADX INFO: renamed from: y */
    public final C7036j f16753y;

    /* JADX INFO: renamed from: R3.F$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends C8210x {

        /* JADX INFO: renamed from: b */
        public final C4965I f16754b;

        /* JADX INFO: renamed from: c */
        public final C8198l f16755c;

        /* JADX INFO: renamed from: d */
        public final AtomicReference<EnumC26013a> f16756d;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: R3.F$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class EnumC26013a {
            private static final /* synthetic */ EnumC26013a[] $VALUES;
            public static final EnumC26013a DISCARDING;
            public static final EnumC26013a DISCARD_AFTER_NEXT_SAMPLE_METADATA;
            public static final EnumC26013a PASS_THROUGH;

            static {
                EnumC26013a enumC26013a = new EnumC26013a("PASS_THROUGH", 0);
                PASS_THROUGH = enumC26013a;
                EnumC26013a enumC26013a2 = new EnumC26013a("DISCARD_AFTER_NEXT_SAMPLE_METADATA", 1);
                DISCARD_AFTER_NEXT_SAMPLE_METADATA = enumC26013a2;
                EnumC26013a enumC26013a3 = new EnumC26013a("DISCARDING", 2);
                DISCARDING = enumC26013a3;
                $VALUES = new EnumC26013a[]{enumC26013a, enumC26013a2, enumC26013a3};
            }

            public EnumC26013a() {
                throw null;
            }

            public static EnumC26013a valueOf(String str) {
                return (EnumC26013a) Enum.valueOf(EnumC26013a.class, str);
            }

            public static EnumC26013a[] values() {
                return (EnumC26013a[]) $VALUES.clone();
            }
        }

        public a(C4965I c4965i) {
            super(c4965i);
            this.f16754b = c4965i;
            this.f16755c = new C8198l();
            this.f16756d = new AtomicReference<>(EnumC26013a.PASS_THROUGH);
        }

        @Override // p521Z3.InterfaceC8183M
        /* JADX INFO: renamed from: a */
        public final int mo7218a(InterfaceC25734m interfaceC25734m, int i10, boolean z10) throws IOException {
            return m7220h().mo7218a(interfaceC25734m, i10, z10);
        }

        @Override // p521Z3.InterfaceC8183M
        /* JADX INFO: renamed from: b */
        public final void mo7219b(int i10, C0497K c0497k) {
            m7220h().mo7219b(i10, c0497k);
        }

        @Override // p521Z3.InterfaceC8183M
        /* JADX INFO: renamed from: c */
        public final int mo5382c(InterfaceC25734m interfaceC25734m, int i10, boolean z10) throws IOException {
            return m7220h().mo5382c(interfaceC25734m, i10, z10);
        }

        @Override // p521Z3.InterfaceC8183M
        /* JADX INFO: renamed from: d */
        public final void mo5383d(C0497K c0497k, int i10, int i11) {
            m7220h().mo5383d(c0497k, i10, i11);
        }

        @Override // p521Z3.InterfaceC8183M
        /* JADX INFO: renamed from: e */
        public final void mo5384e(long j10, int i10, int i11, int i12, InterfaceC8183M.a aVar) {
            m7220h().mo5384e(j10, i10, i11, i12, aVar);
            AtomicReference<EnumC26013a> atomicReference = this.f16756d;
            if (atomicReference.get() == EnumC26013a.DISCARD_AFTER_NEXT_SAMPLE_METADATA) {
                this.f16754b.m7249y(false);
                atomicReference.set(EnumC26013a.DISCARDING);
            }
        }

        /* JADX INFO: renamed from: h */
        public final InterfaceC8183M m7220h() {
            return this.f16756d.get() == EnumC26013a.DISCARDING ? this.f16755c : this.f16754b;
        }
    }

    /* JADX INFO: renamed from: R3.F$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b implements C7036j.d {

        /* JADX INFO: renamed from: a */
        public final Uri f16757a;

        /* JADX INFO: renamed from: b */
        public final C1239A f16758b;

        /* JADX INFO: renamed from: c */
        public final C4980c f16759c;

        /* JADX INFO: renamed from: d */
        public final C4962F f16760d;

        /* JADX INFO: renamed from: e */
        public final C0538n f16761e;

        /* JADX INFO: renamed from: g */
        public volatile boolean f16763g;

        /* JADX INFO: renamed from: i */
        public long f16765i;

        /* JADX INFO: renamed from: j */
        public C1256n f16766j;

        /* JADX INFO: renamed from: k */
        public InterfaceC8183M f16767k;

        /* JADX INFO: renamed from: l */
        public boolean f16768l;

        /* JADX INFO: renamed from: f */
        public final C8175E f16762f = new C8175E();

        /* JADX INFO: renamed from: h */
        public boolean f16764h = true;

        public b(Uri uri, InterfaceC1248f interfaceC1248f, C4980c c4980c, C4962F c4962f, C0538n c0538n) {
            this.f16757a = uri;
            this.f16758b = new C1239A(interfaceC1248f);
            this.f16759c = c4980c;
            this.f16760d = c4962f;
            this.f16761e = c0538n;
            C4994q.f17004g.getAndIncrement();
            this.f16766j = m7221a(0L, null);
        }

        /* JADX INFO: renamed from: a */
        public final C1256n m7221a(long j10, String str) {
            Map mapMo9096b = C4962F.f16708u0;
            if (str != null && !str.startsWith("W/")) {
                mapMo9096b = AbstractC6767G.m9131a().mo9100f(mapMo9096b).mo9098d("If-Range", str).mo9096b();
            }
            Map map = Collections.EMPTY_MAP;
            String str2 = C4962F.this.f16738j;
            Uri uri = this.f16757a;
            C1255m.m2207u(uri, "The uri must be set.");
            return new C1256n(uri, 1, null, 0L, j10, -1L, str2, 6, mapMo9096b);
        }

        @Override // p441V3.C7036j.d
        public final void cancelLoad() {
            this.f16763g = true;
        }

        @Override // p441V3.C7036j.d
        public final void load() throws IOException {
            InterfaceC1248f c4993p;
            InterfaceC8200n interfaceC8200n;
            int i10;
            int iMo2599c = 0;
            String str = null;
            while (iMo2599c == 0 && !this.f16763g) {
                try {
                    long j10 = this.f16762f.f28370a;
                    C1256n c1256nM7221a = m7221a(j10, str);
                    this.f16766j = c1256nM7221a;
                    long jMo2166b = this.f16758b.mo2166b(c1256nM7221a);
                    if (this.f16763g) {
                        if (iMo2599c != 1 && this.f16759c.m7276a() != -1) {
                            this.f16762f.f28370a = this.f16759c.m7276a();
                        }
                        C1255m.m2212z(this.f16758b);
                        return;
                    }
                    List<String> list = this.f16758b.f3714a.getResponseHeaders().get("ETag");
                    str = (list == null || list.isEmpty()) ? null : list.get(0);
                    if (jMo2166b != -1) {
                        jMo2166b += j10;
                        C4962F c4962f = C4962F.this;
                        c4962f.f16714T.post(new RunnableC2741m0(c4962f, 1));
                    }
                    long j11 = jMo2166b;
                    C4962F.this.f16716V = C20574b.m27122b(this.f16758b.f3714a.getResponseHeaders());
                    C1239A c1239a = this.f16758b;
                    C20574b c20574b = C4962F.this.f16716V;
                    if (c20574b == null || (i10 = c20574b.f66743f) == -1) {
                        c4993p = c1239a;
                    } else {
                        c4993p = new C4993p(c1239a, i10, this);
                        C4962F c4962f2 = C4962F.this;
                        c4962f2.getClass();
                        InterfaceC8183M interfaceC8183MM7214s = c4962f2.m7214s(new d(0, true));
                        this.f16767k = interfaceC8183MM7214s;
                        interfaceC8183MM7214s.mo5385f(C4962F.f16709v0);
                    }
                    this.f16759c.m7277b(c4993p, this.f16757a, this.f16758b.f3714a.getResponseHeaders(), j10, j11, this.f16760d);
                    if (C4962F.this.f16716V != null && (interfaceC8200n = this.f16759c.f16919b) != null) {
                        InterfaceC8200n interfaceC8200nM10739d = interfaceC8200n.m10739d();
                        if (interfaceC8200nM10739d instanceof C23023d) {
                            ((C23023d) interfaceC8200nM10739d).f76934s = true;
                        }
                    }
                    if (this.f16764h) {
                        C4980c c4980c = this.f16759c;
                        long j12 = this.f16765i;
                        InterfaceC8200n interfaceC8200n2 = c4980c.f16919b;
                        interfaceC8200n2.getClass();
                        interfaceC8200n2.seek(j10, j12);
                        this.f16764h = false;
                    }
                    while (iMo2599c == 0 && !this.f16763g) {
                        try {
                            this.f16761e.m1035a();
                            C4980c c4980c2 = this.f16759c;
                            C8175E c8175e = this.f16762f;
                            InterfaceC8200n interfaceC8200n3 = c4980c2.f16919b;
                            interfaceC8200n3.getClass();
                            C8196j c8196j = c4980c2.f16920c;
                            c8196j.getClass();
                            iMo2599c = interfaceC8200n3.mo2599c(c8196j, c8175e);
                            long jM7276a = this.f16759c.m7276a();
                            if (jM7276a > C4962F.this.f16740k + j10) {
                                C0538n c0538n = this.f16761e;
                                synchronized (c0538n) {
                                    c0538n.f1784b = false;
                                }
                                C4962F c4962f3 = C4962F.this;
                                c4962f3.f16714T.post(c4962f3.f16713Q);
                                j10 = jM7276a;
                            }
                        } catch (InterruptedException unused) {
                            throw new InterruptedIOException();
                        }
                    }
                    if (iMo2599c == 1) {
                        iMo2599c = 0;
                    } else if (this.f16759c.m7276a() != -1) {
                        this.f16762f.f28370a = this.f16759c.m7276a();
                    }
                    C1255m.m2212z(this.f16758b);
                } catch (Throwable th2) {
                    if (iMo2599c != 1 && this.f16759c.m7276a() != -1) {
                        this.f16762f.f28370a = this.f16759c.m7276a();
                    }
                    C1255m.m2212z(this.f16758b);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: R3.F$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c implements InterfaceC4966J {

        /* JADX INFO: renamed from: a */
        public final int f16770a;

        public c(int i10) {
            this.f16770a = i10;
        }

        @Override // p360R3.InterfaceC4966J
        /* JADX INFO: renamed from: a */
        public final int mo2542a(C2209b0 c2209b0, C1890f c1890f, int i10) {
            C4962F c4962f = C4962F.this;
            if (c4962f.m7217v()) {
                return -3;
            }
            int i11 = this.f16770a;
            c4962f.m7212q(i11);
            int iM7248x = c4962f.f16718X[i11].m7248x(c2209b0, c1890f, i10, c4962f.f16750s0);
            if (iM7248x == -3) {
                c4962f.m7213r(i11);
            }
            return iM7248x;
        }

        @Override // p360R3.InterfaceC4966J
        public final boolean isReady() {
            C4962F c4962f = C4962F.this;
            return !c4962f.m7217v() && c4962f.f16718X[this.f16770a].m7244t(c4962f.f16750s0);
        }

        @Override // p360R3.InterfaceC4966J
        public final void maybeThrowError() throws IOException {
            C4962F c4962f = C4962F.this;
            C4965I c4965i = c4962f.f16718X[this.f16770a];
            InterfaceC9207f interfaceC9207f = c4965i.f16823h;
            if (interfaceC9207f != null && interfaceC9207f.getState() == 1) {
                InterfaceC9207f.a error = c4965i.f16823h.getError();
                error.getClass();
                throw error;
            }
            int minimumLoadableRetryCount = c4962f.f16727d.getMinimumLoadableRetryCount(c4962f.f16736h0);
            C7036j c7036j = c4962f.f16753y;
            IOException iOException = c7036j.f23726c;
            if (iOException != null) {
                throw iOException;
            }
            C7036j.c<? extends C7036j.d> cVar = c7036j.f23725b;
            if (cVar != null) {
                if (minimumLoadableRetryCount == Integer.MIN_VALUE) {
                    minimumLoadableRetryCount = cVar.f23729a;
                }
                IOException iOException2 = cVar.f23733e;
                if (iOException2 != null && cVar.f23734f > minimumLoadableRetryCount) {
                    throw iOException2;
                }
            }
        }

        @Override // p360R3.InterfaceC4966J
        public final int skipData(long j10) throws Throwable {
            C4962F c4962f = C4962F.this;
            if (c4962f.m7217v()) {
                return 0;
            }
            int i10 = this.f16770a;
            c4962f.m7212q(i10);
            C4965I c4965i = c4962f.f16718X[i10];
            int iM7242r = c4965i.m7242r(j10, c4962f.f16750s0);
            c4965i.m7232C(iM7242r);
            if (iM7242r == 0) {
                c4962f.m7213r(i10);
            }
            return iM7242r;
        }
    }

    /* JADX INFO: renamed from: R3.F$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final int f16772a;

        /* JADX INFO: renamed from: b */
        public final boolean f16773b;

        public d(int i10, boolean z10) {
            this.f16772a = i10;
            this.f16773b = z10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.f16772a == dVar.f16772a && this.f16773b == dVar.f16773b;
        }

        public final int hashCode() {
            return (this.f16772a * 31) + (this.f16773b ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: R3.F$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public final C4975T f16774a;

        /* JADX INFO: renamed from: b */
        public final boolean[] f16775b;

        /* JADX INFO: renamed from: c */
        public final boolean[] f16776c;

        /* JADX INFO: renamed from: d */
        public final boolean[] f16777d;

        public e(C4975T c4975t, boolean[] zArr) {
            this.f16774a = c4975t;
            this.f16775b = zArr;
            int i10 = c4975t.f16906a;
            this.f16776c = new boolean[i10];
            this.f16777d = new boolean[i10];
        }
    }

    static {
        HashMap map = new HashMap();
        map.put(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_NAME, "1");
        f16708u0 = Collections.unmodifiableMap(map);
        C25739r.a aVar = new C25739r.a();
        aVar.f88880a = "icy";
        aVar.f88893n = C25700A.m32069n(MimeTypes.APPLICATION_ICY);
        f16709v0 = new C25739r(aVar);
    }

    public C4962F(Uri uri, InterfaceC1248f interfaceC1248f, C4980c c4980c, InterfaceC9212k interfaceC9212k, InterfaceC9211j.a aVar, InterfaceC7035i interfaceC7035i, InterfaceC5003z.a aVar2, C4963G c4963g, InterfaceC7028b interfaceC7028b, String str, int i10, C25739r c25739r, long j10, ExecutorC7398a executorC7398a) {
        this.f16721a = uri;
        this.f16723b = interfaceC1248f;
        this.f16725c = interfaceC9212k;
        this.f16731f = aVar;
        this.f16727d = interfaceC7035i;
        this.f16729e = aVar2;
        this.f16733g = c4963g;
        this.f16735h = interfaceC7028b;
        this.f16738j = str;
        this.f16740k = i10;
        this.f16742l = c25739r;
        this.f16753y = executorC7398a != null ? new C7036j(executorC7398a) : new C7036j("ProgressiveMediaPeriod");
        this.f16710H = c4980c;
        this.f16752x = j10;
        this.f16711L = new C0538n();
        this.f16712M = new RunnableC4959C(this, 0);
        this.f16713Q = new RunnableC4960D(this, 0);
        this.f16714T = C0519d0.m1002p(null);
        this.f16719Y = new d[0];
        this.f16718X = new C4965I[0];
        this.f16717W = new a[0];
        this.f16747p0 = C16311C.TIME_UNSET;
        this.f16736h0 = 1;
    }

    @Override // p360R3.InterfaceC4967K
    /* JADX INFO: renamed from: a */
    public final boolean mo5351a(C9229f c9229f) {
        if (this.f16750s0) {
            return false;
        }
        C7036j c7036j = this.f16753y;
        if (c7036j.f23726c != null || this.f16748q0) {
            return false;
        }
        if ((this.f16722a0 || this.f16742l != null) && this.f16744m0 == 0) {
            return false;
        }
        boolean zM1038d = this.f16711L.m1038d();
        if (c7036j.m9537b()) {
            return zM1038d;
        }
        m7216u();
        return true;
    }

    @Override // p521Z3.InterfaceC8202p
    /* JADX INFO: renamed from: b */
    public final void mo5365b(InterfaceC8176F interfaceC8176F) {
        this.f16714T.post(new RunnableC2467L0(this, 1, interfaceC8176F));
    }

    @Override // p441V3.C7036j.a
    /* JADX INFO: renamed from: c */
    public final void mo5366c(C7036j.d dVar, long j10, long j11, boolean z10) {
        b bVar = (b) dVar;
        C1239A c1239a = bVar.f16758b;
        C4994q c4994q = new C4994q(bVar.f16766j, c1239a.f3716c, c1239a.f3717d, j10, j11, c1239a.f3715b);
        this.f16727d.getClass();
        this.f16729e.m7295b(c4994q, 1, -1, null, 0, null, bVar.f16765i, this.f16732f0);
        if (z10) {
            return;
        }
        for (C4965I c4965i : this.f16718X) {
            c4965i.m7249y(false);
        }
        if (this.f16744m0 > 0) {
            InterfaceC4998u.a aVar = this.f16715U;
            aVar.getClass();
            aVar.mo5359c(this);
        }
    }

    @Override // p360R3.InterfaceC4998u
    /* JADX INFO: renamed from: d */
    public final void mo5354d(InterfaceC4998u.a aVar, long j10) {
        this.f16715U = aVar;
        C25739r c25739r = this.f16742l;
        if (c25739r == null) {
            this.f16711L.m1038d();
            m7216u();
        } else {
            track(0, 3).mo5385f(c25739r);
            m7215t(new C8173C(C16311C.TIME_UNSET, new long[]{0}, new long[]{0}));
            endTracks();
            this.f16747p0 = j10;
        }
    }

    @Override // p360R3.InterfaceC4998u
    public final void discardBuffer(long j10, boolean z10) throws Throwable {
        if (this.f16726c0) {
            return;
        }
        m7207l();
        if (m7210o()) {
            return;
        }
        boolean[] zArr = this.f16728d0.f16776c;
        int length = this.f16718X.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f16718X[i10].m7234i(j10, z10, zArr[i10]);
        }
    }

    @Override // p441V3.C7036j.a
    /* JADX INFO: renamed from: e */
    public final void mo5367e(C7036j.d dVar, long j10, long j11, int i10) {
        b bVar = (b) dVar;
        C1239A c1239a = bVar.f16758b;
        this.f16729e.m7298e(i10 == 0 ? new C4994q(bVar.f16766j, j10) : new C4994q(bVar.f16766j, c1239a.f3716c, c1239a.f3717d, j10, j11, c1239a.f3715b), 1, -1, null, 0, null, bVar.f16765i, this.f16732f0, i10);
    }

    @Override // p521Z3.InterfaceC8202p
    public final void endTracks() {
        this.f16720Z = true;
        this.f16714T.post(this.f16712M);
    }

    @Override // p441V3.C7036j.a
    /* JADX INFO: renamed from: f */
    public final void mo5368f(C7036j.d dVar, long j10, long j11) {
        b bVar = (b) dVar;
        if (this.f16732f0 == C16311C.TIME_UNSET && this.f16730e0 != null) {
            long jM7209n = m7209n(true);
            long j12 = jM7209n == Long.MIN_VALUE ? 0L : jM7209n + 10000;
            this.f16732f0 = j12;
            this.f16733g.m7223v(j12, this.f16730e0, this.f16734g0);
        }
        C1239A c1239a = bVar.f16758b;
        C4994q c4994q = new C4994q(bVar.f16766j, c1239a.f3716c, c1239a.f3717d, j10, j11, c1239a.f3715b);
        this.f16727d.getClass();
        this.f16729e.m7296c(c4994q, 1, -1, null, 0, null, bVar.f16765i, this.f16732f0);
        this.f16750s0 = true;
        InterfaceC4998u.a aVar = this.f16715U;
        aVar.getClass();
        aVar.mo5359c(this);
    }

    @Override // p360R3.InterfaceC4998u
    /* JADX INFO: renamed from: g */
    public final long mo5355g(InterfaceC6600q[] interfaceC6600qArr, boolean[] zArr, InterfaceC4966J[] interfaceC4966JArr, boolean[] zArr2, long j10) {
        InterfaceC6600q interfaceC6600q;
        m7207l();
        e eVar = this.f16728d0;
        C4975T c4975t = eVar.f16774a;
        boolean[] zArr3 = eVar.f16776c;
        int i10 = this.f16744m0;
        int i11 = 0;
        for (int i12 = 0; i12 < interfaceC6600qArr.length; i12++) {
            InterfaceC4966J interfaceC4966J = interfaceC4966JArr[i12];
            if (interfaceC4966J != null && (interfaceC6600qArr[i12] == null || !zArr[i12])) {
                int i13 = ((c) interfaceC4966J).f16770a;
                C1255m.m2211y(zArr3[i13]);
                this.f16744m0--;
                zArr3[i13] = false;
                interfaceC4966JArr[i12] = null;
            }
        }
        boolean z10 = !this.f16739j0 ? j10 == 0 || this.f16726c0 : i10 != 0;
        for (int i14 = 0; i14 < interfaceC6600qArr.length; i14++) {
            if (interfaceC4966JArr[i14] == null && (interfaceC6600q = interfaceC6600qArr[i14]) != null) {
                C1255m.m2211y(interfaceC6600q.length() == 1);
                C1255m.m2211y(interfaceC6600q.getIndexInTrackGroup(0) == 0);
                int iM7256b = c4975t.m7256b(interfaceC6600q.getTrackGroup());
                C1255m.m2211y(!zArr3[iM7256b]);
                this.f16744m0++;
                zArr3[iM7256b] = true;
                this.f16743l0 = interfaceC6600q.getSelectedFormat().f88853u | this.f16743l0;
                interfaceC4966JArr[i14] = new c(iM7256b);
                zArr2[i14] = true;
                if (!z10) {
                    C4965I c4965i = this.f16718X[iM7256b];
                    z10 = (c4965i.m7240p() == 0 || c4965i.m7230A(j10, true)) ? false : true;
                }
            }
        }
        if (this.f16744m0 == 0) {
            this.f16748q0 = false;
            this.f16741k0 = false;
            this.f16743l0 = false;
            C7036j c7036j = this.f16753y;
            if (c7036j.m9537b()) {
                C4965I[] c4965iArr = this.f16718X;
                int length = c4965iArr.length;
                while (i11 < length) {
                    c4965iArr[i11].m7235j();
                    i11++;
                }
                c7036j.m9536a();
            } else {
                this.f16750s0 = false;
                for (C4965I c4965i2 : this.f16718X) {
                    c4965i2.m7249y(false);
                }
            }
        } else if (z10) {
            j10 = seekToUs(j10);
            while (i11 < interfaceC4966JArr.length) {
                if (interfaceC4966JArr[i11] != null) {
                    zArr2[i11] = true;
                }
                i11++;
            }
        }
        this.f16739j0 = true;
        return j10;
    }

    @Override // p360R3.InterfaceC4967K
    public final long getBufferedPositionUs() {
        long jM7209n;
        boolean z10;
        long j10;
        m7207l();
        if (this.f16750s0 || this.f16744m0 == 0) {
            return Long.MIN_VALUE;
        }
        if (m7210o()) {
            return this.f16747p0;
        }
        if (this.f16724b0) {
            int length = this.f16718X.length;
            jM7209n = Long.MAX_VALUE;
            for (int i10 = 0; i10 < length; i10++) {
                e eVar = this.f16728d0;
                if (eVar.f16775b[i10] && eVar.f16776c[i10]) {
                    C4965I c4965i = this.f16718X[i10];
                    synchronized (c4965i) {
                        z10 = c4965i.f16840y;
                    }
                    if (z10) {
                        continue;
                    } else {
                        C4965I c4965i2 = this.f16718X[i10];
                        synchronized (c4965i2) {
                            j10 = c4965i2.f16838w;
                        }
                        jM7209n = Math.min(jM7209n, j10);
                    }
                }
            }
        } else {
            jM7209n = Long.MAX_VALUE;
        }
        if (jM7209n == Long.MAX_VALUE) {
            jM7209n = m7209n(false);
        }
        return jM7209n == Long.MIN_VALUE ? this.f16746o0 : jM7209n;
    }

    @Override // p360R3.InterfaceC4967K
    public final long getNextLoadPositionUs() {
        return getBufferedPositionUs();
    }

    @Override // p360R3.InterfaceC4998u
    public final C4975T getTrackGroups() {
        m7207l();
        return this.f16728d0.f16774a;
    }

    @Override // p360R3.InterfaceC4998u
    /* JADX INFO: renamed from: i */
    public final long mo5357i(long j10, C2180A0 c2180a0) {
        m7207l();
        if (!this.f16730e0.isSeekable()) {
            return 0L;
        }
        InterfaceC8176F.a seekPoints = this.f16730e0.getSeekPoints(j10);
        return c2180a0.m3555a(j10, seekPoints.f28371a.f28376a, seekPoints.f28372b.f28376a);
    }

    @Override // p360R3.InterfaceC4967K
    public final boolean isLoading() {
        boolean z10;
        if (this.f16750s0 || !this.f16753y.m9537b()) {
            return false;
        }
        C0538n c0538n = this.f16711L;
        synchronized (c0538n) {
            z10 = c0538n.f1784b;
        }
        return z10;
    }

    @Override // p441V3.C7036j.a
    /* JADX INFO: renamed from: j */
    public final C7036j.b mo5369j(C7036j.d dVar, long j10, long j11, IOException iOException, int i10) {
        C7036j.b bVar;
        InterfaceC8176F interfaceC8176F;
        b bVar2 = (b) dVar;
        C1239A c1239a = bVar2.f16758b;
        C4994q c4994q = new C4994q(bVar2.f16766j, c1239a.f3716c, c1239a.f3717d, j10, j11, c1239a.f3715b);
        C0519d0.m991e0(bVar2.f16765i);
        C0519d0.m991e0(this.f16732f0);
        long jMo9534a = this.f16727d.mo9534a(new InterfaceC7035i.c(i10, iOException));
        if (jMo9534a == C16311C.TIME_UNSET) {
            bVar = C7036j.f23723f;
        } else {
            int iM7208m = m7208m();
            int i11 = iM7208m > this.f16749r0 ? 1 : 0;
            if (this.f16745n0 || !((interfaceC8176F = this.f16730e0) == null || interfaceC8176F.getDurationUs() == C16311C.TIME_UNSET)) {
                this.f16749r0 = iM7208m;
            } else if (!this.f16722a0 || m7217v()) {
                this.f16741k0 = this.f16722a0;
                this.f16746o0 = 0L;
                this.f16749r0 = 0;
                for (C4965I c4965i : this.f16718X) {
                    c4965i.m7249y(false);
                }
                bVar2.f16762f.f28370a = 0L;
                bVar2.f16765i = 0L;
                bVar2.f16764h = true;
                bVar2.f16768l = false;
            } else {
                this.f16748q0 = true;
                bVar = C7036j.f23722e;
            }
            bVar = new C7036j.b(i11, jMo9534a);
        }
        int i12 = bVar.f23727a;
        this.f16729e.m7297d(c4994q, 1, -1, null, 0, null, bVar2.f16765i, this.f16732f0, iOException, !(i12 == 0 || i12 == 1));
        return bVar;
    }

    @Override // p360R3.C4965I.c
    /* JADX INFO: renamed from: k */
    public final void mo5370k() {
        this.f16714T.post(this.f16712M);
    }

    /* JADX INFO: renamed from: l */
    public final void m7207l() {
        C1255m.m2211y(this.f16722a0);
        this.f16728d0.getClass();
        this.f16730e0.getClass();
    }

    /* JADX INFO: renamed from: m */
    public final int m7208m() {
        int i10 = 0;
        for (C4965I c4965i : this.f16718X) {
            i10 += c4965i.f16832q + c4965i.f16831p;
        }
        return i10;
    }

    @Override // p360R3.InterfaceC4998u
    public final void maybeThrowPrepareError() throws IOException {
        int minimumLoadableRetryCount = this.f16727d.getMinimumLoadableRetryCount(this.f16736h0);
        C7036j c7036j = this.f16753y;
        IOException iOException = c7036j.f23726c;
        if (iOException != null) {
            throw iOException;
        }
        C7036j.c<? extends C7036j.d> cVar = c7036j.f23725b;
        if (cVar != null) {
            if (minimumLoadableRetryCount == Integer.MIN_VALUE) {
                minimumLoadableRetryCount = cVar.f23729a;
            }
            IOException iOException2 = cVar.f23733e;
            if (iOException2 != null && cVar.f23734f > minimumLoadableRetryCount) {
                throw iOException2;
            }
        }
        if (this.f16750s0 && !this.f16722a0) {
            throw C25701B.m32071a(null, "Loading finished before preparation is complete.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x001a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    /* JADX INFO: renamed from: n */
    public final long m7209n(boolean z10) {
        C4965I c4965i;
        long jMax = Long.MIN_VALUE;
        for (int i10 = 0; i10 < this.f16718X.length; i10++) {
            if (z10) {
                c4965i = this.f16718X[i10];
                synchronized (c4965i) {
                    jMax = Math.max(jMax, c4965i.f16838w);
                }
            } else {
                e eVar = this.f16728d0;
                eVar.getClass();
                if (eVar.f16776c[i10]) {
                    c4965i = this.f16718X[i10];
                    synchronized (c4965i) {
                    }
                    jMax = Math.max(jMax, c4965i.f16838w);
                } else {
                    continue;
                }
            }
        }
        return jMax;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m7210o() {
        return this.f16747p0 != C16311C.TIME_UNSET;
    }

    @Override // p441V3.C7036j.e
    public final void onLoaderReleased() {
        for (C4965I c4965i : this.f16718X) {
            c4965i.m7249y(true);
            InterfaceC9207f interfaceC9207f = c4965i.f16823h;
            if (interfaceC9207f != null) {
                interfaceC9207f.mo12962d(c4965i.f16820e);
                c4965i.f16823h = null;
                c4965i.f16822g = null;
            }
        }
        C4980c c4980c = this.f16710H;
        InterfaceC8200n interfaceC8200n = c4980c.f16919b;
        if (interfaceC8200n != null) {
            interfaceC8200n.release();
            c4980c.f16919b = null;
        }
        c4980c.f16920c = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public final void m7211p() {
        long j10;
        C25747z c25747zM32176a;
        int i10;
        char c10;
        char c11 = 0;
        if (this.f16751t0 || this.f16722a0 || !this.f16720Z || this.f16730e0 == null) {
            return;
        }
        for (C4965I c4965i : this.f16718X) {
            if (c4965i.m7243s() == null) {
                return;
            }
        }
        C0538n c0538n = this.f16711L;
        synchronized (c0538n) {
            c0538n.f1784b = false;
        }
        int length = this.f16718X.length;
        int i11 = 0;
        int i12 = -1;
        for (int i13 = 0; i13 < length; i13++) {
            C25739r c25739rM7243s = this.f16718X[i13].m7243s();
            c25739rM7243s.getClass();
            int iM32063h = C25700A.m32063h(c25739rM7243s.f88847o);
            char c12 = 2;
            if (iM32063h == 1) {
                c10 = 3;
            } else if (iM32063h == 2) {
                c10 = 4;
            } else if (iM32063h != 3) {
                c10 = iM32063h != 4 ? (char) 0 : (char) 2;
            } else {
                c10 = 1;
            }
            if (i12 == 1) {
                c12 = 3;
            } else if (i12 == 2) {
                c12 = 4;
            } else if (i12 == 3) {
                c12 = 1;
            } else if (i12 != 4) {
                c12 = 0;
            }
            if (c10 > c12) {
                i11 = i13;
                i12 = iM32063h;
            }
        }
        C25713N[] c25713nArr = new C25713N[length];
        boolean[] zArr = new boolean[length];
        int i14 = 0;
        while (true) {
            j10 = this.f16752x;
            if (i14 >= length) {
                break;
            }
            C25739r c25739rM7243s2 = this.f16718X[i14].m7243s();
            c25739rM7243s2.getClass();
            String str = c25739rM7243s2.f88847o;
            boolean zM32064i = C25700A.m32064i(str);
            boolean z10 = (zM32064i || C25700A.m32068m(str)) ? true : c11;
            zArr[i14] = z10;
            char c13 = c11;
            this.f16724b0 = (this.f16724b0 ? 1 : 0) | (z10 ? 1 : 0);
            this.f16726c0 = (j10 != C16311C.TIME_UNSET && length == 1 && C25700A.m32066k(str)) ? 1 : c13;
            C20574b c20574b = this.f16716V;
            if (c20574b != null) {
                if (zM32064i || this.f16719Y[i14].f16773b) {
                    C25747z c25747z = c25739rM7243s2.f88844l;
                    if (c25747z == null) {
                        C25747z.a[] aVarArr = new C25747z.a[1];
                        aVarArr[c13] = c20574b;
                        c25747zM32176a = new C25747z(aVarArr);
                    } else {
                        C25747z.a[] aVarArr2 = new C25747z.a[1];
                        aVarArr2[c13] = c20574b;
                        c25747zM32176a = c25747z.m32176a(aVarArr2);
                    }
                    C25739r.a aVarM32155a = c25739rM7243s2.m32155a();
                    aVarM32155a.f88890k = c25747zM32176a;
                    c25739rM7243s2 = new C25739r(aVarM32155a);
                }
                if (zM32064i && c25739rM7243s2.f88840h == -1 && c25739rM7243s2.f88841i == -1 && (i10 = c20574b.f66738a) != -1) {
                    C25739r.a aVarM32155a2 = c25739rM7243s2.m32155a();
                    aVarM32155a2.f88887h = i10;
                    c25739rM7243s2 = new C25739r(aVarM32155a2);
                }
            }
            int iMo12974a = this.f16725c.mo12974a(c25739rM7243s2);
            C25739r.a aVarM32155a3 = c25739rM7243s2.m32155a();
            aVarM32155a3.f88873O = iMo12974a;
            C25739r c25739r = new C25739r(aVarM32155a3);
            if (i14 != i11) {
                C25739r.a aVarM32155a4 = c25739r.m32155a();
                aVarM32155a4.f88891l = Integer.toString(i11);
                c25739r = new C25739r(aVarM32155a4);
            }
            c25713nArr[i14] = new C25713N(Integer.toString(i14), c25739r);
            this.f16743l0 = c25739r.f88853u | this.f16743l0;
            this.f16718X[i14].m7231B(this.f16737i0);
            i14++;
            c11 = c13;
        }
        this.f16728d0 = new e(new C4975T(c25713nArr), zArr);
        if (this.f16726c0 && this.f16732f0 == C16311C.TIME_UNSET) {
            this.f16732f0 = j10;
            this.f16730e0 = new C4961E(this, this.f16730e0);
        }
        this.f16733g.m7223v(this.f16732f0, this.f16730e0, this.f16734g0);
        this.f16722a0 = true;
        InterfaceC4998u.a aVar = this.f16715U;
        aVar.getClass();
        aVar.mo7197b(this);
    }

    /* JADX INFO: renamed from: q */
    public final void m7212q(int i10) {
        m7207l();
        e eVar = this.f16728d0;
        boolean[] zArr = eVar.f16777d;
        if (zArr[i10]) {
            return;
        }
        C25739r c25739r = eVar.f16774a.m7255a(i10).f88475d[0];
        int iM32063h = C25700A.m32063h(c25739r.f88847o);
        long j10 = this.f16746o0;
        InterfaceC5003z.a aVar = this.f16729e;
        aVar.m7294a(new C2654X0(aVar, 1, new C4997t(1, iM32063h, c25739r, 0, null, C0519d0.m991e0(j10), C16311C.TIME_UNSET)));
        zArr[i10] = true;
    }

    /* JADX INFO: renamed from: r */
    public final void m7213r(int i10) {
        m7207l();
        if (this.f16748q0) {
            if ((!this.f16724b0 || this.f16728d0.f16775b[i10]) && !this.f16718X[i10].m7244t(false)) {
                this.f16747p0 = 0L;
                this.f16748q0 = false;
                this.f16741k0 = true;
                this.f16746o0 = 0L;
                this.f16749r0 = 0;
                for (C4965I c4965i : this.f16718X) {
                    c4965i.m7249y(false);
                }
                InterfaceC4998u.a aVar = this.f16715U;
                aVar.getClass();
                aVar.mo5359c(this);
            }
        }
    }

    @Override // p360R3.InterfaceC4998u
    public final long readDiscontinuity() {
        if (this.f16743l0) {
            this.f16743l0 = false;
            return this.f16746o0;
        }
        if (!this.f16741k0) {
            return C16311C.TIME_UNSET;
        }
        if (!this.f16750s0 && m7208m() <= this.f16749r0) {
            return C16311C.TIME_UNSET;
        }
        this.f16741k0 = false;
        return this.f16746o0;
    }

    @Override // p360R3.InterfaceC4967K
    public final void reevaluateBuffer(long j10) {
        boolean z10;
        if (this.f16744m0 <= 0 || m7210o()) {
            return;
        }
        boolean z11 = false;
        if (this.f16737i0 != Long.MIN_VALUE) {
            m7207l();
            int i10 = 0;
            boolean z12 = true;
            while (true) {
                C4965I[] c4965iArr = this.f16718X;
                if (i10 >= c4965iArr.length) {
                    break;
                }
                e eVar = this.f16728d0;
                if (eVar.f16776c[i10] && (eVar.f16775b[i10] || !this.f16724b0)) {
                    C4965I c4965i = c4965iArr[i10];
                    synchronized (c4965i) {
                        z10 = c4965i.f16839x != -1;
                    }
                    z12 &= z10;
                }
                i10++;
            }
            z11 = z12;
        }
        if (z11) {
            this.f16750s0 = true;
        }
    }

    /* JADX INFO: renamed from: s */
    public final InterfaceC8183M m7214s(d dVar) {
        int length = this.f16718X.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (dVar.equals(this.f16719Y[i10])) {
                return this.f16718X[i10];
            }
        }
        if (this.f16720Z) {
            C0550x.m1062g("Extractor added new track (id=" + dVar.f16772a + ") after finishing tracks.");
            return new C8198l();
        }
        InterfaceC9212k interfaceC9212k = this.f16725c;
        interfaceC9212k.getClass();
        C4965I c4965i = new C4965I(this.f16735h, interfaceC9212k, this.f16731f);
        a aVar = new a(c4965i);
        c4965i.f16821f = this;
        int i11 = length + 1;
        d[] dVarArr = (d[]) Arrays.copyOf(this.f16719Y, i11);
        dVarArr[length] = dVar;
        this.f16719Y = dVarArr;
        C4965I[] c4965iArr = (C4965I[]) Arrays.copyOf(this.f16718X, i11);
        c4965iArr[length] = c4965i;
        this.f16718X = c4965iArr;
        a[] aVarArr = (a[]) Arrays.copyOf(this.f16717W, i11);
        aVarArr[length] = aVar;
        this.f16717W = aVarArr;
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    /* JADX WARN: Code duplicated, block: B:43:0x008d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0092 A[LOOP:1: B:44:0x0090->B:45:0x0092, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x009e  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a7 A[LOOP:2: B:49:0x00a5->B:50:0x00a7, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x008d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x009e, please report this as an issue */
    @Override // p360R3.InterfaceC4998u
    public final long seekToUs(long j10) {
        int i10;
        m7207l();
        boolean[] zArr = this.f16728d0.f16775b;
        if (!this.f16730e0.isSeekable()) {
            j10 = 0;
        }
        this.f16741k0 = false;
        boolean z10 = true;
        boolean z11 = this.f16746o0 == j10;
        this.f16746o0 = j10;
        if (m7210o()) {
            this.f16747p0 = j10;
            return j10;
        }
        int i11 = this.f16736h0;
        C7036j c7036j = this.f16753y;
        if (i11 == 7 || !(this.f16750s0 || c7036j.m9537b())) {
            this.f16748q0 = false;
            this.f16747p0 = j10;
            this.f16750s0 = false;
            this.f16743l0 = false;
            if (c7036j.m9537b()) {
                for (C4965I c4965i : this.f16718X) {
                    c4965i.m7235j();
                }
                c7036j.m9536a();
                return j10;
            }
            c7036j.f23726c = null;
            for (C4965I c4965i2 : this.f16718X) {
                c4965i2.m7249y(false);
            }
        } else {
            int length = this.f16718X.length;
            for (int i12 = 0; i12 < length; i12++) {
                C4965I c4965i3 = this.f16718X[i12];
                if (this.f16717W[i12].f16756d.get() == a.EnumC26013a.PASS_THROUGH && (c4965i3.m7240p() != 0 || !z11)) {
                    if (!(this.f16726c0 ? c4965i3.m7250z(c4965i3.f16832q) : c4965i3.m7230A(j10, this.f16750s0)) && (zArr[i12] || !this.f16724b0)) {
                        z10 = false;
                        break;
                    }
                }
            }
            if (!z10) {
                this.f16748q0 = false;
                this.f16747p0 = j10;
                this.f16750s0 = false;
                this.f16743l0 = false;
                if (c7036j.m9537b()) {
                    while (i < r0) {
                        c4965i.m7235j();
                    }
                    c7036j.m9536a();
                    return j10;
                }
                c7036j.f23726c = null;
                while (i10 < r0) {
                    c4965i2.m7249y(false);
                }
            }
        }
        return j10;
    }

    /* JADX INFO: renamed from: t */
    public final void m7215t(InterfaceC8176F interfaceC8176F) {
        this.f16730e0 = this.f16716V == null ? interfaceC8176F : new InterfaceC8176F.b(C16311C.TIME_UNSET);
        this.f16732f0 = interfaceC8176F.getDurationUs();
        boolean z10 = !this.f16745n0 && interfaceC8176F.getDurationUs() == C16311C.TIME_UNSET;
        this.f16734g0 = z10;
        this.f16736h0 = z10 ? 7 : 1;
        if (this.f16722a0) {
            this.f16733g.m7223v(this.f16732f0, interfaceC8176F, z10);
        } else {
            m7211p();
        }
    }

    @Override // p521Z3.InterfaceC8202p
    public final InterfaceC8183M track(int i10, int i11) {
        return m7214s(new d(i10, false));
    }

    /* JADX INFO: renamed from: u */
    public final void m7216u() {
        b bVar = new b(this.f16721a, this.f16723b, this.f16710H, this, this.f16711L);
        if (this.f16722a0) {
            C1255m.m2211y(m7210o());
            long j10 = this.f16737i0;
            if (j10 == Long.MIN_VALUE) {
                j10 = this.f16732f0;
            }
            if (j10 != C16311C.TIME_UNSET && this.f16747p0 > j10) {
                this.f16750s0 = true;
                this.f16747p0 = C16311C.TIME_UNSET;
                return;
            }
            InterfaceC8176F interfaceC8176F = this.f16730e0;
            interfaceC8176F.getClass();
            long j11 = interfaceC8176F.getSeekPoints(this.f16747p0).f28371a.f28377b;
            long j12 = this.f16747p0;
            bVar.f16762f.f28370a = j11;
            bVar.f16765i = j12;
            bVar.f16764h = true;
            bVar.f16768l = false;
            for (C4965I c4965i : this.f16718X) {
                c4965i.f16835t = this.f16747p0;
            }
            this.f16747p0 = C16311C.TIME_UNSET;
        }
        this.f16749r0 = m7208m();
        this.f16753y.m9539d(bVar, this, this.f16727d.getMinimumLoadableRetryCount(this.f16736h0));
    }

    /* JADX INFO: renamed from: v */
    public final boolean m7217v() {
        return this.f16741k0 || m7210o();
    }
}
