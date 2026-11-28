package R3;

import C3.C1005x;
import C3.d0;
import I3.A0;
import I3.C1281b0;
import J4.X0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N implements InterfaceC1870u, V3.j.a<b> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f16657H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F3.n f16658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F3.f.a f16659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F3.C f16660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V3.i f16661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z.a f16662e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final T f16663f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<a> f16664g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f16665h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final V3.j f16666j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p509z3.r f16667k;
    public final boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f16668x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public byte[] f16669y;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements J {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16670a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f16671b;

        public a() {
        }

        @Override // R3.J
        public final int a(C1281b0 c1281b0, H3.f fVar, int i10) {
            b();
            N n10 = N.this;
            boolean z10 = n10.f16668x;
            if (z10 && n10.f16669y == null) {
                this.f16670a = 2;
            }
            int i11 = this.f16670a;
            if (i11 == 2) {
                fVar.a(4);
                return -4;
            }
            if ((i10 & 2) != 0 || i11 == 0) {
                c1281b0.f7018b = n10.f16667k;
                this.f16670a = 1;
                return -5;
            }
            if (!z10) {
                return -3;
            }
            n10.f16669y.getClass();
            fVar.a(1);
            fVar.f6070f = 0L;
            if ((i10 & 4) == 0) {
                fVar.o(n10.f16657H);
                fVar.f6068d.put(n10.f16669y, 0, n10.f16657H);
            }
            if ((i10 & 1) == 0) {
                this.f16670a = 2;
            }
            return -4;
        }

        public final void b() {
            if (this.f16671b) {
                return;
            }
            N n10 = N.this;
            z.a aVar = n10.f16662e;
            aVar.a(new X0(aVar, 1, new C1869t(1, p509z3.A.h(n10.f16667k.f86915o), n10.f16667k, 0, null, d0.e0(0L), com.google.android.exoplayer2.C.TIME_UNSET)));
            this.f16671b = true;
        }

        @Override // R3.J
        public final boolean isReady() {
            return N.this.f16668x;
        }

        @Override // R3.J
        public final void maybeThrowError() throws IOException {
            IOException iOException;
            N n10 = N.this;
            if (n10.l) {
                return;
            }
            V3.j jVar = n10.f16666j;
            IOException iOException2 = jVar.f23422c;
            if (iOException2 != null) {
                throw iOException2;
            }
            V3.j.c<? extends V3.j.d> cVar = jVar.f23421b;
            if (cVar != null && (iOException = cVar.f23429e) != null && cVar.f23430f > cVar.f23425a) {
                throw iOException;
            }
        }

        @Override // R3.J
        public final int skipData(long j10) {
            b();
            if (j10 <= 0 || this.f16670a == 2) {
                return 0;
            }
            this.f16670a = 2;
            return 1;
        }
    }

    public N(F3.n nVar, F3.f.a aVar, F3.C c10, p509z3.r rVar, long j10, V3.i iVar, z.a aVar2, boolean z10, W3.a aVar3) {
        this.f16658a = nVar;
        this.f16659b = aVar;
        this.f16660c = c10;
        this.f16667k = rVar;
        this.f16665h = j10;
        this.f16661d = iVar;
        this.f16662e = aVar2;
        this.l = z10;
        this.f16663f = new T(new p509z3.N("", rVar));
        this.f16666j = aVar3 != null ? new V3.j(aVar3) : new V3.j("SingleSampleMediaPeriod");
    }

    @Override // R3.K
    public final boolean a(androidx.media3.exoplayer.f fVar) {
        if (this.f16668x) {
            return false;
        }
        V3.j jVar = this.f16666j;
        if (jVar.b() || jVar.f23422c != null) {
            return false;
        }
        F3.f fVarCreateDataSource = this.f16659b.createDataSource();
        F3.C c10 = this.f16660c;
        if (c10 != null) {
            fVarCreateDataSource.a(c10);
        }
        jVar.d(new b(fVarCreateDataSource, this.f16658a), this, this.f16661d.getMinimumLoadableRetryCount(1));
        return true;
    }

    @Override // V3.j.a
    public final void c(V3.j.d dVar, long j10, long j11, boolean z10) {
        b bVar = (b) dVar;
        F3.A a10 = bVar.f16674b;
        C1867q c1867q = new C1867q(bVar.f16673a, a10.f3706c, a10.f3707d, j10, j11, a10.f3705b);
        this.f16661d.getClass();
        this.f16662e.b(c1867q, 1, -1, null, 0, null, 0L, this.f16665h);
    }

    @Override // R3.InterfaceC1870u
    public final void d(InterfaceC1870u.a aVar, long j10) {
        aVar.b(this);
    }

    @Override // V3.j.a
    public final void e(V3.j.d dVar, long j10, long j11, int i10) {
        C1867q c1867q;
        b bVar = (b) dVar;
        F3.A a10 = bVar.f16674b;
        if (i10 == 0) {
            c1867q = new C1867q(bVar.f16673a, j10);
        } else {
            c1867q = new C1867q(bVar.f16673a, a10.f3706c, a10.f3707d, j10, j11, a10.f3705b);
        }
        this.f16662e.e(c1867q, 1, -1, this.f16667k, 0, null, 0L, this.f16665h, i10);
    }

    @Override // V3.j.a
    public final void f(V3.j.d dVar, long j10, long j11) {
        b bVar = (b) dVar;
        this.f16657H = (int) bVar.f16674b.f3705b;
        byte[] bArr = bVar.f16675c;
        bArr.getClass();
        this.f16669y = bArr;
        this.f16668x = true;
        F3.A a10 = bVar.f16674b;
        C1867q c1867q = new C1867q(bVar.f16673a, a10.f3706c, a10.f3707d, j10, j11, this.f16657H);
        this.f16661d.getClass();
        this.f16662e.c(c1867q, 1, -1, this.f16667k, 0, null, 0L, this.f16665h);
    }

    @Override // R3.InterfaceC1870u
    public final long g(U3.q[] qVarArr, boolean[] zArr, J[] jArr, boolean[] zArr2, long j10) {
        for (int i10 = 0; i10 < qVarArr.length; i10++) {
            J j11 = jArr[i10];
            ArrayList<a> arrayList = this.f16664g;
            if (j11 != null && (qVarArr[i10] == null || !zArr[i10])) {
                arrayList.remove(j11);
                jArr[i10] = null;
            }
            if (jArr[i10] == null && qVarArr[i10] != null) {
                a aVar = new a();
                arrayList.add(aVar);
                jArr[i10] = aVar;
                zArr2[i10] = true;
            }
        }
        return j10;
    }

    @Override // R3.K
    public final long getBufferedPositionUs() {
        return this.f16668x ? Long.MIN_VALUE : 0L;
    }

    @Override // R3.K
    public final long getNextLoadPositionUs() {
        return (this.f16668x || this.f16666j.b()) ? Long.MIN_VALUE : 0L;
    }

    @Override // R3.InterfaceC1870u
    public final T getTrackGroups() {
        return this.f16663f;
    }

    @Override // R3.K
    public final boolean isLoading() {
        return this.f16666j.b();
    }

    @Override // V3.j.a
    public final V3.j.b j(V3.j.d dVar, long j10, long j11, IOException iOException, int i10) {
        V3.j.b bVar;
        b bVar2 = (b) dVar;
        F3.A a10 = bVar2.f16674b;
        C1867q c1867q = new C1867q(bVar2.f16673a, a10.f3706c, a10.f3707d, j10, j11, a10.f3705b);
        d0.e0(this.f16665h);
        V3.i.c cVar = new V3.i.c(i10, iOException);
        V3.i iVar = this.f16661d;
        long jA = iVar.a(cVar);
        boolean z10 = jA == com.google.android.exoplayer2.C.TIME_UNSET || i10 >= iVar.getMinimumLoadableRetryCount(1);
        if (this.l && z10) {
            C1005x.h("Loading failed, treating as end-of-stream.", iOException);
            this.f16668x = true;
            bVar = V3.j.f23418e;
        } else {
            bVar = jA != com.google.android.exoplayer2.C.TIME_UNSET ? new V3.j.b(0, jA) : V3.j.f23419f;
        }
        V3.j.b bVar3 = bVar;
        int i11 = bVar3.f23423a;
        this.f16662e.d(c1867q, 1, -1, this.f16667k, 0, null, 0L, this.f16665h, iOException, !(i11 == 0 || i11 == 1));
        return bVar3;
    }

    @Override // R3.InterfaceC1870u
    public final long readDiscontinuity() {
        return com.google.android.exoplayer2.C.TIME_UNSET;
    }

    @Override // R3.InterfaceC1870u
    public final long seekToUs(long j10) {
        int i10 = 0;
        while (true) {
            ArrayList<a> arrayList = this.f16664g;
            if (i10 >= arrayList.size()) {
                return j10;
            }
            a aVar = arrayList.get(i10);
            if (aVar.f16670a == 2) {
                aVar.f16670a = 1;
            }
            i10++;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements V3.j.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final F3.n f16673a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final F3.A f16674b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public byte[] f16675c;

        public b(F3.f fVar, F3.n nVar) {
            C1867q.f16792g.getAndIncrement();
            this.f16673a = nVar;
            this.f16674b = new F3.A(fVar);
        }

        @Override // V3.j.d
        public final void load() throws IOException {
            F3.A a10 = this.f16674b;
            a10.f3705b = 0L;
            try {
                a10.b(this.f16673a);
                int i10 = 0;
                while (i10 != -1) {
                    int i11 = (int) a10.f3705b;
                    byte[] bArr = this.f16675c;
                    if (bArr == null) {
                        this.f16675c = new byte[1024];
                    } else if (i11 == bArr.length) {
                        this.f16675c = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    byte[] bArr2 = this.f16675c;
                    i10 = a10.read(bArr2, i11, bArr2.length - i11);
                }
            } finally {
                F3.m.z(a10);
            }
        }

        @Override // V3.j.d
        public final void cancelLoad() {
        }
    }

    @Override // R3.InterfaceC1870u
    public final void maybeThrowPrepareError() {
    }

    @Override // R3.K
    public final void reevaluateBuffer(long j10) {
    }

    @Override // R3.InterfaceC1870u
    public final void discardBuffer(long j10, boolean z10) {
    }

    @Override // R3.InterfaceC1870u
    public final long i(long j10, A0 a10) {
        return j10;
    }
}
