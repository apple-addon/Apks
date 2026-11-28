package p360R3;

import androidx.media3.exoplayer.C9229f;
import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import p154H3.C1890f;
import p174I3.C2180A0;
import p174I3.C2209b0;
import p422U3.InterfaceC6600q;

/* JADX INFO: renamed from: R3.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4973Q implements InterfaceC4998u, InterfaceC4998u.a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4998u f16897a;

    /* JADX INFO: renamed from: b */
    public final long f16898b;

    /* JADX INFO: renamed from: c */
    public InterfaceC4998u.a f16899c;

    /* JADX INFO: renamed from: R3.Q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC4966J {

        /* JADX INFO: renamed from: a */
        public final InterfaceC4966J f16900a;

        /* JADX INFO: renamed from: b */
        public final long f16901b;

        public a(InterfaceC4966J interfaceC4966J, long j10) {
            this.f16900a = interfaceC4966J;
            this.f16901b = j10;
        }

        @Override // p360R3.InterfaceC4966J
        /* JADX INFO: renamed from: a */
        public final int mo2542a(C2209b0 c2209b0, C1890f c1890f, int i10) {
            int iMo2542a = this.f16900a.mo2542a(c2209b0, c1890f, i10);
            if (iMo2542a == -4) {
                c1890f.f6120f += this.f16901b;
            }
            return iMo2542a;
        }

        @Override // p360R3.InterfaceC4966J
        public final boolean isReady() {
            return this.f16900a.isReady();
        }

        @Override // p360R3.InterfaceC4966J
        public final void maybeThrowError() throws IOException {
            this.f16900a.maybeThrowError();
        }

        @Override // p360R3.InterfaceC4966J
        public final int skipData(long j10) {
            return this.f16900a.skipData(j10 - this.f16901b);
        }
    }

    public C4973Q(InterfaceC4998u interfaceC4998u, long j10) {
        this.f16897a = interfaceC4998u;
        this.f16898b = j10;
    }

    @Override // p360R3.InterfaceC4967K
    /* JADX INFO: renamed from: a */
    public final boolean mo5351a(C9229f c9229f) {
        C9229f.a aVar = new C9229f.a();
        aVar.f32465b = c9229f.f32462b;
        aVar.f32466c = c9229f.f32463c;
        aVar.f32464a = c9229f.f32461a - this.f16898b;
        return this.f16897a.mo5351a(new C9229f(aVar));
    }

    @Override // p360R3.InterfaceC4998u.a
    /* JADX INFO: renamed from: b */
    public final void mo7197b(InterfaceC4998u interfaceC4998u) {
        InterfaceC4998u.a aVar = this.f16899c;
        aVar.getClass();
        aVar.mo7197b(this);
    }

    @Override // p360R3.InterfaceC4967K.a
    /* JADX INFO: renamed from: c */
    public final void mo5359c(InterfaceC4967K interfaceC4967K) {
        InterfaceC4998u.a aVar = this.f16899c;
        aVar.getClass();
        aVar.mo5359c(this);
    }

    @Override // p360R3.InterfaceC4998u
    /* JADX INFO: renamed from: d */
    public final void mo5354d(InterfaceC4998u.a aVar, long j10) {
        this.f16899c = aVar;
        this.f16897a.mo5354d(this, j10 - this.f16898b);
    }

    @Override // p360R3.InterfaceC4998u
    public final void discardBuffer(long j10, boolean z10) {
        this.f16897a.discardBuffer(j10 - this.f16898b, z10);
    }

    @Override // p360R3.InterfaceC4998u
    /* JADX INFO: renamed from: g */
    public final long mo5355g(InterfaceC6600q[] interfaceC6600qArr, boolean[] zArr, InterfaceC4966J[] interfaceC4966JArr, boolean[] zArr2, long j10) {
        InterfaceC4966J[] interfaceC4966JArr2 = new InterfaceC4966J[interfaceC4966JArr.length];
        int i10 = 0;
        while (true) {
            InterfaceC4966J interfaceC4966J = null;
            if (i10 >= interfaceC4966JArr.length) {
                break;
            }
            a aVar = (a) interfaceC4966JArr[i10];
            if (aVar != null) {
                interfaceC4966J = aVar.f16900a;
            }
            interfaceC4966JArr2[i10] = interfaceC4966J;
            i10++;
        }
        long j11 = this.f16898b;
        long jMo5355g = this.f16897a.mo5355g(interfaceC6600qArr, zArr, interfaceC4966JArr2, zArr2, j10 - j11);
        for (int i11 = 0; i11 < interfaceC4966JArr.length; i11++) {
            InterfaceC4966J interfaceC4966J2 = interfaceC4966JArr2[i11];
            if (interfaceC4966J2 == null) {
                interfaceC4966JArr[i11] = null;
            } else {
                InterfaceC4966J interfaceC4966J3 = interfaceC4966JArr[i11];
                if (interfaceC4966J3 == null || ((a) interfaceC4966J3).f16900a != interfaceC4966J2) {
                    interfaceC4966JArr[i11] = new a(interfaceC4966J2, j11);
                }
            }
        }
        return jMo5355g + j11;
    }

    @Override // p360R3.InterfaceC4967K
    public final long getBufferedPositionUs() {
        long bufferedPositionUs = this.f16897a.getBufferedPositionUs();
        if (bufferedPositionUs == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return bufferedPositionUs + this.f16898b;
    }

    @Override // p360R3.InterfaceC4967K
    public final long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.f16897a.getNextLoadPositionUs();
        if (nextLoadPositionUs == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return nextLoadPositionUs + this.f16898b;
    }

    @Override // p360R3.InterfaceC4998u
    public final C4975T getTrackGroups() {
        return this.f16897a.getTrackGroups();
    }

    @Override // p360R3.InterfaceC4998u
    /* JADX INFO: renamed from: i */
    public final long mo5357i(long j10, C2180A0 c2180a0) {
        long j11 = this.f16898b;
        return this.f16897a.mo5357i(j10 - j11, c2180a0) + j11;
    }

    @Override // p360R3.InterfaceC4967K
    public final boolean isLoading() {
        return this.f16897a.isLoading();
    }

    @Override // p360R3.InterfaceC4998u
    public final void maybeThrowPrepareError() throws IOException {
        this.f16897a.maybeThrowPrepareError();
    }

    @Override // p360R3.InterfaceC4998u
    public final long readDiscontinuity() {
        long discontinuity = this.f16897a.readDiscontinuity();
        return discontinuity == C16311C.TIME_UNSET ? C16311C.TIME_UNSET : discontinuity + this.f16898b;
    }

    @Override // p360R3.InterfaceC4967K
    public final void reevaluateBuffer(long j10) {
        this.f16897a.reevaluateBuffer(j10 - this.f16898b);
    }

    @Override // p360R3.InterfaceC4998u
    public final long seekToUs(long j10) {
        long j11 = this.f16898b;
        return this.f16897a.seekToUs(j10 - j11) + j11;
    }
}
