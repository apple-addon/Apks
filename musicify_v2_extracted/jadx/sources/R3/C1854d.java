package R3;

import C3.d0;
import I3.A0;
import I3.C1281b0;
import java.io.IOException;

/* JADX INFO: renamed from: R3.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1854d implements InterfaceC1870u, InterfaceC1870u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1870u f16711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC1870u.a f16712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a[] f16713c = new a[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f16714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f16715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f16716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f16717g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C1855e.c f16718h;

    /* JADX INFO: renamed from: R3.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements J {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final J f16719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f16720b;

        public a(J j10) {
            this.f16719a = j10;
        }

        @Override // R3.J
        public final int a(C1281b0 c1281b0, H3.f fVar, int i10) {
            C1854d c1854d = C1854d.this;
            if (c1854d.e()) {
                return -3;
            }
            J j10 = this.f16719a;
            if (this.f16720b) {
                fVar.f6053a = 4;
                return -4;
            }
            long bufferedPositionUs = c1854d.getBufferedPositionUs();
            int iA = j10.a(c1281b0, fVar, i10);
            if (c1854d.f16715e != com.google.android.exoplayer2.C.TIME_UNSET && iA != -3) {
                c1854d.f16715e = com.google.android.exoplayer2.C.TIME_UNSET;
            }
            if (iA != -5) {
                long j11 = c1854d.f16717g;
                if (j11 == Long.MIN_VALUE || ((iA != -4 || fVar.f6070f < j11) && !(iA == -3 && bufferedPositionUs == Long.MIN_VALUE && !fVar.f6069e))) {
                    return iA;
                }
                fVar.g();
                fVar.f6053a = 4;
                this.f16720b = true;
                return -4;
            }
            long j12 = c1854d.f16716f;
            long j13 = c1854d.f16717g;
            p509z3.r rVar = (p509z3.r) c1281b0.f7018b;
            rVar.getClass();
            int i11 = rVar.f86889K;
            int i12 = rVar.f86888J;
            if (i12 != 0 || i11 != 0) {
                if (j12 != 0) {
                    i12 = 0;
                }
                if (j13 != Long.MIN_VALUE) {
                    i11 = 0;
                }
                z3.r.a aVarA = rVar.a();
                aVarA.f86934I = i12;
                aVarA.f86935J = i11;
                c1281b0.f7018b = new p509z3.r(aVarA);
            }
            return -5;
        }

        @Override // R3.J
        public final boolean isReady() {
            return !C1854d.this.e() && this.f16719a.isReady();
        }

        @Override // R3.J
        public final void maybeThrowError() throws IOException {
            this.f16719a.maybeThrowError();
        }

        @Override // R3.J
        public final int skipData(long j10) {
            if (C1854d.this.e()) {
                return -3;
            }
            return this.f16719a.skipData(j10);
        }
    }

    public C1854d(InterfaceC1870u interfaceC1870u, boolean z10, long j10, long j11) {
        this.f16711a = interfaceC1870u;
        this.f16714d = z10 ? j10 : -9223372036854775807L;
        this.f16715e = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f16716f = j10;
        this.f16717g = j11;
    }

    @Override // R3.K
    public final boolean a(androidx.media3.exoplayer.f fVar) {
        return this.f16711a.a(fVar);
    }

    @Override // R3.InterfaceC1870u.a
    public final void b(InterfaceC1870u interfaceC1870u) {
        if (this.f16718h != null) {
            return;
        }
        InterfaceC1870u.a aVar = this.f16712b;
        aVar.getClass();
        aVar.b(this);
    }

    @Override // R3.K.a
    public final void c(K k10) {
        InterfaceC1870u.a aVar = this.f16712b;
        aVar.getClass();
        aVar.c(this);
    }

    @Override // R3.InterfaceC1870u
    public final void d(InterfaceC1870u.a aVar, long j10) {
        this.f16712b = aVar;
        this.f16711a.d(this, j10);
    }

    @Override // R3.InterfaceC1870u
    public final void discardBuffer(long j10, boolean z10) {
        this.f16711a.discardBuffer(j10, z10);
    }

    public final boolean e() {
        return this.f16714d != com.google.android.exoplayer2.C.TIME_UNSET;
    }

    @Override // R3.InterfaceC1870u
    public final long g(U3.q[] qVarArr, boolean[] zArr, J[] jArr, boolean[] zArr2, long j10) {
        long j11;
        this.f16713c = new a[jArr.length];
        J[] jArr2 = new J[jArr.length];
        for (int i10 = 0; i10 < jArr.length; i10++) {
            a[] aVarArr = this.f16713c;
            a aVar = (a) jArr[i10];
            aVarArr[i10] = aVar;
            jArr2[i10] = aVar != null ? aVar.f16719a : null;
        }
        long jG = this.f16711a.g(qVarArr, zArr, jArr2, zArr2, j10);
        long j12 = this.f16717g;
        long jMax = Math.max(jG, j10);
        if (j12 != Long.MIN_VALUE) {
            jMax = Math.min(jMax, j12);
        }
        if (e()) {
            if (jG >= j10) {
                if (jG != 0) {
                    int length = qVarArr.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 < length) {
                            U3.q qVar = qVarArr[i11];
                            if (qVar != null) {
                                p509z3.r selectedFormat = qVar.getSelectedFormat();
                                if (!p509z3.A.a(selectedFormat.f86915o, selectedFormat.f86912k)) {
                                }
                            }
                            i11++;
                        }
                    }
                }
                j11 = com.google.android.exoplayer2.C.TIME_UNSET;
            }
            j11 = jMax;
        } else {
            j11 = com.google.android.exoplayer2.C.TIME_UNSET;
        }
        this.f16714d = j11;
        for (int i12 = 0; i12 < jArr.length; i12++) {
            J j13 = jArr2[i12];
            if (j13 == null) {
                this.f16713c[i12] = null;
            } else {
                a[] aVarArr2 = this.f16713c;
                a aVar2 = aVarArr2[i12];
                if (aVar2 == null || aVar2.f16719a != j13) {
                    aVarArr2[i12] = new a(j13);
                }
            }
            jArr[i12] = this.f16713c[i12];
        }
        return jMax;
    }

    @Override // R3.K
    public final long getBufferedPositionUs() {
        long bufferedPositionUs = this.f16711a.getBufferedPositionUs();
        if (bufferedPositionUs != Long.MIN_VALUE) {
            long j10 = this.f16717g;
            if (j10 == Long.MIN_VALUE || bufferedPositionUs < j10) {
                return bufferedPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // R3.K
    public final long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.f16711a.getNextLoadPositionUs();
        if (nextLoadPositionUs != Long.MIN_VALUE) {
            long j10 = this.f16717g;
            if (j10 == Long.MIN_VALUE || nextLoadPositionUs < j10) {
                return nextLoadPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // R3.InterfaceC1870u
    public final T getTrackGroups() {
        return this.f16711a.getTrackGroups();
    }

    @Override // R3.InterfaceC1870u
    public final long i(long j10, A0 a10) {
        long j11 = this.f16716f;
        if (j10 == j11) {
            return j11;
        }
        long jK = d0.k(a10.f6967a, 0L, j10 - j11);
        long j12 = this.f16717g;
        long jK2 = d0.k(a10.f6968b, 0L, j12 == Long.MIN_VALUE ? Long.MAX_VALUE : j12 - j10);
        if (jK != a10.f6967a || jK2 != a10.f6968b) {
            a10 = new A0(jK, jK2);
        }
        return this.f16711a.i(j10, a10);
    }

    @Override // R3.K
    public final boolean isLoading() {
        return this.f16711a.isLoading();
    }

    @Override // R3.InterfaceC1870u
    public final void maybeThrowPrepareError() throws IOException {
        C1855e.c cVar = this.f16718h;
        if (cVar != null) {
            throw cVar;
        }
        this.f16711a.maybeThrowPrepareError();
    }

    @Override // R3.InterfaceC1870u
    public final long readDiscontinuity() {
        if (e()) {
            long j10 = this.f16714d;
            this.f16714d = com.google.android.exoplayer2.C.TIME_UNSET;
            this.f16715e = j10;
            long discontinuity = readDiscontinuity();
            return discontinuity != com.google.android.exoplayer2.C.TIME_UNSET ? discontinuity : j10;
        }
        long discontinuity2 = this.f16711a.readDiscontinuity();
        if (discontinuity2 != com.google.android.exoplayer2.C.TIME_UNSET) {
            long j11 = this.f16716f;
            long j12 = this.f16717g;
            long jMax = Math.max(discontinuity2, j11);
            if (j12 != Long.MIN_VALUE) {
                jMax = Math.min(jMax, j12);
            }
            if (jMax != this.f16715e) {
                this.f16715e = jMax;
                return jMax;
            }
        }
        return com.google.android.exoplayer2.C.TIME_UNSET;
    }

    @Override // R3.K
    public final void reevaluateBuffer(long j10) {
        this.f16711a.reevaluateBuffer(j10);
    }

    @Override // R3.InterfaceC1870u
    public final long seekToUs(long j10) {
        this.f16714d = com.google.android.exoplayer2.C.TIME_UNSET;
        for (a aVar : this.f16713c) {
            if (aVar != null) {
                aVar.f16720b = false;
            }
        }
        long jSeekToUs = this.f16711a.seekToUs(j10);
        long j11 = this.f16716f;
        long j12 = this.f16717g;
        long jMax = Math.max(jSeekToUs, j11);
        return j12 != Long.MIN_VALUE ? Math.min(jMax, j12) : jMax;
    }
}
