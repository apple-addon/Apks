package R3;

import I3.A0;
import I3.C1281b0;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q implements InterfaceC1870u, InterfaceC1870u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1870u f16687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f16688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC1870u.a f16689c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements J {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final J f16690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f16691b;

        public a(J j10, long j11) {
            this.f16690a = j10;
            this.f16691b = j11;
        }

        @Override // R3.J
        public final int a(C1281b0 c1281b0, H3.f fVar, int i10) {
            int iA = this.f16690a.a(c1281b0, fVar, i10);
            if (iA == -4) {
                fVar.f6070f += this.f16691b;
            }
            return iA;
        }

        @Override // R3.J
        public final boolean isReady() {
            return this.f16690a.isReady();
        }

        @Override // R3.J
        public final void maybeThrowError() throws IOException {
            this.f16690a.maybeThrowError();
        }

        @Override // R3.J
        public final int skipData(long j10) {
            return this.f16690a.skipData(j10 - this.f16691b);
        }
    }

    public Q(InterfaceC1870u interfaceC1870u, long j10) {
        this.f16687a = interfaceC1870u;
        this.f16688b = j10;
    }

    @Override // R3.K
    public final boolean a(androidx.media3.exoplayer.f fVar) {
        androidx.media3.exoplayer.f.a aVar = new androidx.media3.exoplayer.f.a();
        aVar.f31989b = fVar.f31986b;
        aVar.f31990c = fVar.f31987c;
        aVar.f31988a = fVar.f31985a - this.f16688b;
        return this.f16687a.a(new androidx.media3.exoplayer.f(aVar));
    }

    @Override // R3.InterfaceC1870u.a
    public final void b(InterfaceC1870u interfaceC1870u) {
        InterfaceC1870u.a aVar = this.f16689c;
        aVar.getClass();
        aVar.b(this);
    }

    @Override // R3.K.a
    public final void c(K k10) {
        InterfaceC1870u.a aVar = this.f16689c;
        aVar.getClass();
        aVar.c(this);
    }

    @Override // R3.InterfaceC1870u
    public final void d(InterfaceC1870u.a aVar, long j10) {
        this.f16689c = aVar;
        this.f16687a.d(this, j10 - this.f16688b);
    }

    @Override // R3.InterfaceC1870u
    public final void discardBuffer(long j10, boolean z10) {
        this.f16687a.discardBuffer(j10 - this.f16688b, z10);
    }

    @Override // R3.InterfaceC1870u
    public final long g(U3.q[] qVarArr, boolean[] zArr, J[] jArr, boolean[] zArr2, long j10) {
        J[] jArr2 = new J[jArr.length];
        int i10 = 0;
        while (true) {
            J j11 = null;
            if (i10 >= jArr.length) {
                break;
            }
            a aVar = (a) jArr[i10];
            if (aVar != null) {
                j11 = aVar.f16690a;
            }
            jArr2[i10] = j11;
            i10++;
        }
        long j12 = this.f16688b;
        long jG = this.f16687a.g(qVarArr, zArr, jArr2, zArr2, j10 - j12);
        for (int i11 = 0; i11 < jArr.length; i11++) {
            J j13 = jArr2[i11];
            if (j13 == null) {
                jArr[i11] = null;
            } else {
                J j14 = jArr[i11];
                if (j14 == null || ((a) j14).f16690a != j13) {
                    jArr[i11] = new a(j13, j12);
                }
            }
        }
        return jG + j12;
    }

    @Override // R3.K
    public final long getBufferedPositionUs() {
        long bufferedPositionUs = this.f16687a.getBufferedPositionUs();
        if (bufferedPositionUs == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return bufferedPositionUs + this.f16688b;
    }

    @Override // R3.K
    public final long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.f16687a.getNextLoadPositionUs();
        if (nextLoadPositionUs == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return nextLoadPositionUs + this.f16688b;
    }

    @Override // R3.InterfaceC1870u
    public final T getTrackGroups() {
        return this.f16687a.getTrackGroups();
    }

    @Override // R3.InterfaceC1870u
    public final long i(long j10, A0 a10) {
        long j11 = this.f16688b;
        return this.f16687a.i(j10 - j11, a10) + j11;
    }

    @Override // R3.K
    public final boolean isLoading() {
        return this.f16687a.isLoading();
    }

    @Override // R3.InterfaceC1870u
    public final void maybeThrowPrepareError() throws IOException {
        this.f16687a.maybeThrowPrepareError();
    }

    @Override // R3.InterfaceC1870u
    public final long readDiscontinuity() {
        long discontinuity = this.f16687a.readDiscontinuity();
        return discontinuity == com.google.android.exoplayer2.C.TIME_UNSET ? com.google.android.exoplayer2.C.TIME_UNSET : discontinuity + this.f16688b;
    }

    @Override // R3.K
    public final void reevaluateBuffer(long j10) {
        this.f16687a.reevaluateBuffer(j10 - this.f16688b);
    }

    @Override // R3.InterfaceC1870u
    public final long seekToUs(long j10) {
        long j11 = this.f16688b;
        return this.f16687a.seekToUs(j10 - j11) + j11;
    }
}
