package R3;

import C3.d0;
import I3.A0;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r implements InterfaceC1870u, InterfaceC1870u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1871v.b f16799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f16800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V3.b f16801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public InterfaceC1871v f16802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC1870u f16803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InterfaceC1870u.a f16804f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f16805g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f16806h = com.google.android.exoplayer2.C.TIME_UNSET;

    public r(InterfaceC1871v.b bVar, V3.b bVar2, long j10) {
        this.f16799a = bVar;
        this.f16801c = bVar2;
        this.f16800b = j10;
    }

    @Override // R3.K
    public final boolean a(androidx.media3.exoplayer.f fVar) {
        InterfaceC1870u interfaceC1870u = this.f16803e;
        return interfaceC1870u != null && interfaceC1870u.a(fVar);
    }

    @Override // R3.InterfaceC1870u.a
    public final void b(InterfaceC1870u interfaceC1870u) {
        InterfaceC1870u.a aVar = this.f16804f;
        int i10 = d0.f1720a;
        aVar.b(this);
    }

    @Override // R3.K.a
    public final void c(K k10) {
        InterfaceC1870u.a aVar = this.f16804f;
        int i10 = d0.f1720a;
        aVar.c(this);
    }

    @Override // R3.InterfaceC1870u
    public final void d(InterfaceC1870u.a aVar, long j10) {
        this.f16804f = aVar;
        InterfaceC1870u interfaceC1870u = this.f16803e;
        if (interfaceC1870u != null) {
            long j11 = this.f16806h;
            if (j11 == com.google.android.exoplayer2.C.TIME_UNSET) {
                j11 = this.f16800b;
            }
            interfaceC1870u.d(this, j11);
        }
    }

    @Override // R3.InterfaceC1870u
    public final void discardBuffer(long j10, boolean z10) {
        InterfaceC1870u interfaceC1870u = this.f16803e;
        int i10 = d0.f1720a;
        interfaceC1870u.discardBuffer(j10, z10);
    }

    public final void e(InterfaceC1871v.b bVar) {
        long j10 = this.f16806h;
        if (j10 == com.google.android.exoplayer2.C.TIME_UNSET) {
            j10 = this.f16800b;
        }
        InterfaceC1871v interfaceC1871v = this.f16802d;
        interfaceC1871v.getClass();
        InterfaceC1870u interfaceC1870uH = interfaceC1871v.h(bVar, this.f16801c, j10);
        this.f16803e = interfaceC1870uH;
        if (this.f16804f != null) {
            interfaceC1870uH.d(this, j10);
        }
    }

    @Override // R3.InterfaceC1870u
    public final long g(U3.q[] qVarArr, boolean[] zArr, J[] jArr, boolean[] zArr2, long j10) {
        long j11 = this.f16806h;
        if (j11 != com.google.android.exoplayer2.C.TIME_UNSET && j10 == this.f16800b) {
            j10 = j11;
        }
        this.f16806h = com.google.android.exoplayer2.C.TIME_UNSET;
        InterfaceC1870u interfaceC1870u = this.f16803e;
        int i10 = d0.f1720a;
        return interfaceC1870u.g(qVarArr, zArr, jArr, zArr2, j10);
    }

    @Override // R3.K
    public final long getBufferedPositionUs() {
        InterfaceC1870u interfaceC1870u = this.f16803e;
        int i10 = d0.f1720a;
        return interfaceC1870u.getBufferedPositionUs();
    }

    @Override // R3.K
    public final long getNextLoadPositionUs() {
        InterfaceC1870u interfaceC1870u = this.f16803e;
        int i10 = d0.f1720a;
        return interfaceC1870u.getNextLoadPositionUs();
    }

    @Override // R3.InterfaceC1870u
    public final T getTrackGroups() {
        InterfaceC1870u interfaceC1870u = this.f16803e;
        int i10 = d0.f1720a;
        return interfaceC1870u.getTrackGroups();
    }

    @Override // R3.InterfaceC1870u
    public final void h() {
        InterfaceC1870u interfaceC1870u = this.f16803e;
        if (interfaceC1870u != null) {
            interfaceC1870u.h();
        }
    }

    @Override // R3.InterfaceC1870u
    public final long i(long j10, A0 a10) {
        InterfaceC1870u interfaceC1870u = this.f16803e;
        int i10 = d0.f1720a;
        return interfaceC1870u.i(j10, a10);
    }

    @Override // R3.K
    public final boolean isLoading() {
        InterfaceC1870u interfaceC1870u = this.f16803e;
        return interfaceC1870u != null && interfaceC1870u.isLoading();
    }

    @Override // R3.InterfaceC1870u
    public final void maybeThrowPrepareError() throws IOException {
        try {
            InterfaceC1870u interfaceC1870u = this.f16803e;
            if (interfaceC1870u != null) {
                interfaceC1870u.maybeThrowPrepareError();
                return;
            }
            InterfaceC1871v interfaceC1871v = this.f16802d;
            if (interfaceC1871v != null) {
                interfaceC1871v.maybeThrowSourceInfoRefreshError();
            }
        } catch (IOException e10) {
            throw e10;
        }
    }

    @Override // R3.InterfaceC1870u
    public final long readDiscontinuity() {
        InterfaceC1870u interfaceC1870u = this.f16803e;
        int i10 = d0.f1720a;
        return interfaceC1870u.readDiscontinuity();
    }

    @Override // R3.K
    public final void reevaluateBuffer(long j10) {
        InterfaceC1870u interfaceC1870u = this.f16803e;
        int i10 = d0.f1720a;
        interfaceC1870u.reevaluateBuffer(j10);
    }

    @Override // R3.InterfaceC1870u
    public final long seekToUs(long j10) {
        InterfaceC1870u interfaceC1870u = this.f16803e;
        int i10 = d0.f1720a;
        return interfaceC1870u.seekToUs(j10);
    }
}
