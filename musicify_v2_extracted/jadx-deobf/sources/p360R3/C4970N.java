package p360R3;

import androidx.media3.exoplayer.C9229f;
import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import p047C3.C0519d0;
import p047C3.C0550x;
import p112F3.C1239A;
import p112F3.C1255m;
import p112F3.C1256n;
import p112F3.InterfaceC1241C;
import p112F3.InterfaceC1248f;
import p154H3.C1890f;
import p174I3.C2180A0;
import p174I3.C2209b0;
import p196J4.C2654X0;
import p422U3.InterfaceC6600q;
import p441V3.C7036j;
import p441V3.InterfaceC7035i;
import p461W3.ExecutorC7398a;
import p987z3.C25700A;
import p987z3.C25713N;
import p987z3.C25739r;

/* JADX INFO: renamed from: R3.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4970N implements InterfaceC4998u, C7036j.a<b> {

    /* JADX INFO: renamed from: H */
    public int f16865H;

    /* JADX INFO: renamed from: a */
    public final C1256n f16866a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1248f.a f16867b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1241C f16868c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC7035i f16869d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC5003z.a f16870e;

    /* JADX INFO: renamed from: f */
    public final C4975T f16871f;

    /* JADX INFO: renamed from: g */
    public final ArrayList<a> f16872g = new ArrayList<>();

    /* JADX INFO: renamed from: h */
    public final long f16873h;

    /* JADX INFO: renamed from: j */
    public final C7036j f16874j;

    /* JADX INFO: renamed from: k */
    public final C25739r f16875k;

    /* JADX INFO: renamed from: l */
    public final boolean f16876l;

    /* JADX INFO: renamed from: x */
    public boolean f16877x;

    /* JADX INFO: renamed from: y */
    public byte[] f16878y;

    /* JADX INFO: renamed from: R3.N$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC4966J {

        /* JADX INFO: renamed from: a */
        public int f16879a;

        /* JADX INFO: renamed from: b */
        public boolean f16880b;

        public a() {
        }

        @Override // p360R3.InterfaceC4966J
        /* JADX INFO: renamed from: a */
        public final int mo2542a(C2209b0 c2209b0, C1890f c1890f, int i10) {
            m7253b();
            C4970N c4970n = C4970N.this;
            boolean z10 = c4970n.f16877x;
            if (z10 && c4970n.f16878y == null) {
                this.f16879a = 2;
            }
            int i11 = this.f16879a;
            if (i11 == 2) {
                c1890f.m3176a(4);
                return -4;
            }
            if ((i10 & 2) != 0 || i11 == 0) {
                c2209b0.f7086b = c4970n.f16875k;
                this.f16879a = 1;
                return -5;
            }
            if (!z10) {
                return -3;
            }
            c4970n.f16878y.getClass();
            c1890f.m3176a(1);
            c1890f.f6120f = 0L;
            if ((i10 & 4) == 0) {
                c1890f.m3182o(c4970n.f16865H);
                c1890f.f6118d.put(c4970n.f16878y, 0, c4970n.f16865H);
            }
            if ((i10 & 1) == 0) {
                this.f16879a = 2;
            }
            return -4;
        }

        /* JADX INFO: renamed from: b */
        public final void m7253b() {
            if (this.f16880b) {
                return;
            }
            C4970N c4970n = C4970N.this;
            InterfaceC5003z.a aVar = c4970n.f16870e;
            aVar.m7294a(new C2654X0(aVar, 1, new C4997t(1, C25700A.m32063h(c4970n.f16875k.f88847o), c4970n.f16875k, 0, null, C0519d0.m991e0(0L), C16311C.TIME_UNSET)));
            this.f16880b = true;
        }

        @Override // p360R3.InterfaceC4966J
        public final boolean isReady() {
            return C4970N.this.f16877x;
        }

        @Override // p360R3.InterfaceC4966J
        public final void maybeThrowError() throws IOException {
            IOException iOException;
            C4970N c4970n = C4970N.this;
            if (c4970n.f16876l) {
                return;
            }
            C7036j c7036j = c4970n.f16874j;
            IOException iOException2 = c7036j.f23726c;
            if (iOException2 != null) {
                throw iOException2;
            }
            C7036j.c<? extends C7036j.d> cVar = c7036j.f23725b;
            if (cVar != null && (iOException = cVar.f23733e) != null && cVar.f23734f > cVar.f23729a) {
                throw iOException;
            }
        }

        @Override // p360R3.InterfaceC4966J
        public final int skipData(long j10) {
            m7253b();
            if (j10 <= 0 || this.f16879a == 2) {
                return 0;
            }
            this.f16879a = 2;
            return 1;
        }
    }

    public C4970N(C1256n c1256n, InterfaceC1248f.a aVar, InterfaceC1241C interfaceC1241C, C25739r c25739r, long j10, InterfaceC7035i interfaceC7035i, InterfaceC5003z.a aVar2, boolean z10, ExecutorC7398a executorC7398a) {
        this.f16866a = c1256n;
        this.f16867b = aVar;
        this.f16868c = interfaceC1241C;
        this.f16875k = c25739r;
        this.f16873h = j10;
        this.f16869d = interfaceC7035i;
        this.f16870e = aVar2;
        this.f16876l = z10;
        this.f16871f = new C4975T(new C25713N("", c25739r));
        this.f16874j = executorC7398a != null ? new C7036j(executorC7398a) : new C7036j("SingleSampleMediaPeriod");
    }

    @Override // p360R3.InterfaceC4967K
    /* JADX INFO: renamed from: a */
    public final boolean mo5351a(C9229f c9229f) {
        if (this.f16877x) {
            return false;
        }
        C7036j c7036j = this.f16874j;
        if (c7036j.m9537b() || c7036j.f23726c != null) {
            return false;
        }
        InterfaceC1248f interfaceC1248fCreateDataSource = this.f16867b.createDataSource();
        InterfaceC1241C interfaceC1241C = this.f16868c;
        if (interfaceC1241C != null) {
            interfaceC1248fCreateDataSource.mo2165a(interfaceC1241C);
        }
        c7036j.m9539d(new b(interfaceC1248fCreateDataSource, this.f16866a), this, this.f16869d.getMinimumLoadableRetryCount(1));
        return true;
    }

    @Override // p441V3.C7036j.a
    /* JADX INFO: renamed from: c */
    public final void mo5366c(C7036j.d dVar, long j10, long j11, boolean z10) {
        b bVar = (b) dVar;
        C1239A c1239a = bVar.f16883b;
        C4994q c4994q = new C4994q(bVar.f16882a, c1239a.f3716c, c1239a.f3717d, j10, j11, c1239a.f3715b);
        this.f16869d.getClass();
        this.f16870e.m7295b(c4994q, 1, -1, null, 0, null, 0L, this.f16873h);
    }

    @Override // p360R3.InterfaceC4998u
    /* JADX INFO: renamed from: d */
    public final void mo5354d(InterfaceC4998u.a aVar, long j10) {
        aVar.mo7197b(this);
    }

    @Override // p441V3.C7036j.a
    /* JADX INFO: renamed from: e */
    public final void mo5367e(C7036j.d dVar, long j10, long j11, int i10) {
        C4994q c4994q;
        b bVar = (b) dVar;
        C1239A c1239a = bVar.f16883b;
        if (i10 == 0) {
            c4994q = new C4994q(bVar.f16882a, j10);
        } else {
            c4994q = new C4994q(bVar.f16882a, c1239a.f3716c, c1239a.f3717d, j10, j11, c1239a.f3715b);
        }
        this.f16870e.m7298e(c4994q, 1, -1, this.f16875k, 0, null, 0L, this.f16873h, i10);
    }

    @Override // p441V3.C7036j.a
    /* JADX INFO: renamed from: f */
    public final void mo5368f(C7036j.d dVar, long j10, long j11) {
        b bVar = (b) dVar;
        this.f16865H = (int) bVar.f16883b.f3715b;
        byte[] bArr = bVar.f16884c;
        bArr.getClass();
        this.f16878y = bArr;
        this.f16877x = true;
        C1239A c1239a = bVar.f16883b;
        C4994q c4994q = new C4994q(bVar.f16882a, c1239a.f3716c, c1239a.f3717d, j10, j11, this.f16865H);
        this.f16869d.getClass();
        this.f16870e.m7296c(c4994q, 1, -1, this.f16875k, 0, null, 0L, this.f16873h);
    }

    @Override // p360R3.InterfaceC4998u
    /* JADX INFO: renamed from: g */
    public final long mo5355g(InterfaceC6600q[] interfaceC6600qArr, boolean[] zArr, InterfaceC4966J[] interfaceC4966JArr, boolean[] zArr2, long j10) {
        for (int i10 = 0; i10 < interfaceC6600qArr.length; i10++) {
            InterfaceC4966J interfaceC4966J = interfaceC4966JArr[i10];
            ArrayList<a> arrayList = this.f16872g;
            if (interfaceC4966J != null && (interfaceC6600qArr[i10] == null || !zArr[i10])) {
                arrayList.remove(interfaceC4966J);
                interfaceC4966JArr[i10] = null;
            }
            if (interfaceC4966JArr[i10] == null && interfaceC6600qArr[i10] != null) {
                a aVar = new a();
                arrayList.add(aVar);
                interfaceC4966JArr[i10] = aVar;
                zArr2[i10] = true;
            }
        }
        return j10;
    }

    @Override // p360R3.InterfaceC4967K
    public final long getBufferedPositionUs() {
        return this.f16877x ? Long.MIN_VALUE : 0L;
    }

    @Override // p360R3.InterfaceC4967K
    public final long getNextLoadPositionUs() {
        return (this.f16877x || this.f16874j.m9537b()) ? Long.MIN_VALUE : 0L;
    }

    @Override // p360R3.InterfaceC4998u
    public final C4975T getTrackGroups() {
        return this.f16871f;
    }

    @Override // p360R3.InterfaceC4967K
    public final boolean isLoading() {
        return this.f16874j.m9537b();
    }

    @Override // p441V3.C7036j.a
    /* JADX INFO: renamed from: j */
    public final C7036j.b mo5369j(C7036j.d dVar, long j10, long j11, IOException iOException, int i10) {
        C7036j.b bVar;
        b bVar2 = (b) dVar;
        C1239A c1239a = bVar2.f16883b;
        C4994q c4994q = new C4994q(bVar2.f16882a, c1239a.f3716c, c1239a.f3717d, j10, j11, c1239a.f3715b);
        C0519d0.m991e0(this.f16873h);
        InterfaceC7035i.c cVar = new InterfaceC7035i.c(i10, iOException);
        InterfaceC7035i interfaceC7035i = this.f16869d;
        long jMo9534a = interfaceC7035i.mo9534a(cVar);
        boolean z10 = jMo9534a == C16311C.TIME_UNSET || i10 >= interfaceC7035i.getMinimumLoadableRetryCount(1);
        if (this.f16876l && z10) {
            C0550x.m1063h("Loading failed, treating as end-of-stream.", iOException);
            this.f16877x = true;
            bVar = C7036j.f23722e;
        } else {
            bVar = jMo9534a != C16311C.TIME_UNSET ? new C7036j.b(0, jMo9534a) : C7036j.f23723f;
        }
        C7036j.b bVar3 = bVar;
        int i11 = bVar3.f23727a;
        this.f16870e.m7297d(c4994q, 1, -1, this.f16875k, 0, null, 0L, this.f16873h, iOException, !(i11 == 0 || i11 == 1));
        return bVar3;
    }

    @Override // p360R3.InterfaceC4998u
    public final long readDiscontinuity() {
        return C16311C.TIME_UNSET;
    }

    @Override // p360R3.InterfaceC4998u
    public final long seekToUs(long j10) {
        int i10 = 0;
        while (true) {
            ArrayList<a> arrayList = this.f16872g;
            if (i10 >= arrayList.size()) {
                return j10;
            }
            a aVar = arrayList.get(i10);
            if (aVar.f16879a == 2) {
                aVar.f16879a = 1;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: R3.N$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements C7036j.d {

        /* JADX INFO: renamed from: a */
        public final C1256n f16882a;

        /* JADX INFO: renamed from: b */
        public final C1239A f16883b;

        /* JADX INFO: renamed from: c */
        public byte[] f16884c;

        public b(InterfaceC1248f interfaceC1248f, C1256n c1256n) {
            C4994q.f17004g.getAndIncrement();
            this.f16882a = c1256n;
            this.f16883b = new C1239A(interfaceC1248f);
        }

        @Override // p441V3.C7036j.d
        public final void load() throws IOException {
            C1239A c1239a = this.f16883b;
            c1239a.f3715b = 0L;
            try {
                c1239a.mo2166b(this.f16882a);
                int i10 = 0;
                while (i10 != -1) {
                    int i11 = (int) c1239a.f3715b;
                    byte[] bArr = this.f16884c;
                    if (bArr == null) {
                        this.f16884c = new byte[1024];
                    } else if (i11 == bArr.length) {
                        this.f16884c = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    byte[] bArr2 = this.f16884c;
                    i10 = c1239a.read(bArr2, i11, bArr2.length - i11);
                }
            } finally {
                C1255m.m2212z(c1239a);
            }
        }

        @Override // p441V3.C7036j.d
        public final void cancelLoad() {
        }
    }

    @Override // p360R3.InterfaceC4998u
    public final void maybeThrowPrepareError() {
    }

    @Override // p360R3.InterfaceC4967K
    public final void reevaluateBuffer(long j10) {
    }

    @Override // p360R3.InterfaceC4998u
    public final void discardBuffer(long j10, boolean z10) {
    }

    @Override // p360R3.InterfaceC4998u
    /* JADX INFO: renamed from: i */
    public final long mo5357i(long j10, C2180A0 c2180a0) {
        return j10;
    }
}
