package p360R3;

import androidx.media3.exoplayer.C9229f;
import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import p047C3.C0519d0;
import p174I3.C2180A0;
import p422U3.InterfaceC6600q;
import p441V3.InterfaceC7028b;

/* JADX INFO: renamed from: R3.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4995r implements InterfaceC4998u, InterfaceC4998u.a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4999v.b f17011a;

    /* JADX INFO: renamed from: b */
    public final long f17012b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC7028b f17013c;

    /* JADX INFO: renamed from: d */
    public InterfaceC4999v f17014d;

    /* JADX INFO: renamed from: e */
    public InterfaceC4998u f17015e;

    /* JADX INFO: renamed from: f */
    public InterfaceC4998u.a f17016f;

    /* JADX INFO: renamed from: g */
    public boolean f17017g;

    /* JADX INFO: renamed from: h */
    public long f17018h = C16311C.TIME_UNSET;

    public C4995r(InterfaceC4999v.b bVar, InterfaceC7028b interfaceC7028b, long j10) {
        this.f17011a = bVar;
        this.f17013c = interfaceC7028b;
        this.f17012b = j10;
    }

    @Override // p360R3.InterfaceC4967K
    /* JADX INFO: renamed from: a */
    public final boolean mo5351a(C9229f c9229f) {
        InterfaceC4998u interfaceC4998u = this.f17015e;
        return interfaceC4998u != null && interfaceC4998u.mo5351a(c9229f);
    }

    @Override // p360R3.InterfaceC4998u.a
    /* JADX INFO: renamed from: b */
    public final void mo7197b(InterfaceC4998u interfaceC4998u) {
        InterfaceC4998u.a aVar = this.f17016f;
        int i10 = C0519d0.f1713a;
        aVar.mo7197b(this);
    }

    @Override // p360R3.InterfaceC4967K.a
    /* JADX INFO: renamed from: c */
    public final void mo5359c(InterfaceC4967K interfaceC4967K) {
        InterfaceC4998u.a aVar = this.f17016f;
        int i10 = C0519d0.f1713a;
        aVar.mo5359c(this);
    }

    @Override // p360R3.InterfaceC4998u
    /* JADX INFO: renamed from: d */
    public final void mo5354d(InterfaceC4998u.a aVar, long j10) {
        this.f17016f = aVar;
        InterfaceC4998u interfaceC4998u = this.f17015e;
        if (interfaceC4998u != null) {
            long j11 = this.f17018h;
            if (j11 == C16311C.TIME_UNSET) {
                j11 = this.f17012b;
            }
            interfaceC4998u.mo5354d(this, j11);
        }
    }

    @Override // p360R3.InterfaceC4998u
    public final void discardBuffer(long j10, boolean z10) {
        InterfaceC4998u interfaceC4998u = this.f17015e;
        int i10 = C0519d0.f1713a;
        interfaceC4998u.discardBuffer(j10, z10);
    }

    /* JADX INFO: renamed from: e */
    public final void m7289e(InterfaceC4999v.b bVar) {
        long j10 = this.f17018h;
        if (j10 == C16311C.TIME_UNSET) {
            j10 = this.f17012b;
        }
        InterfaceC4999v interfaceC4999v = this.f17014d;
        interfaceC4999v.getClass();
        InterfaceC4998u interfaceC4998uMo7200h = interfaceC4999v.mo7200h(bVar, this.f17013c, j10);
        this.f17015e = interfaceC4998uMo7200h;
        if (this.f17016f != null) {
            interfaceC4998uMo7200h.mo5354d(this, j10);
        }
    }

    @Override // p360R3.InterfaceC4998u
    /* JADX INFO: renamed from: g */
    public final long mo5355g(InterfaceC6600q[] interfaceC6600qArr, boolean[] zArr, InterfaceC4966J[] interfaceC4966JArr, boolean[] zArr2, long j10) {
        long j11 = this.f17018h;
        if (j11 != C16311C.TIME_UNSET && j10 == this.f17012b) {
            j10 = j11;
        }
        this.f17018h = C16311C.TIME_UNSET;
        InterfaceC4998u interfaceC4998u = this.f17015e;
        int i10 = C0519d0.f1713a;
        return interfaceC4998u.mo5355g(interfaceC6600qArr, zArr, interfaceC4966JArr, zArr2, j10);
    }

    @Override // p360R3.InterfaceC4967K
    public final long getBufferedPositionUs() {
        InterfaceC4998u interfaceC4998u = this.f17015e;
        int i10 = C0519d0.f1713a;
        return interfaceC4998u.getBufferedPositionUs();
    }

    @Override // p360R3.InterfaceC4967K
    public final long getNextLoadPositionUs() {
        InterfaceC4998u interfaceC4998u = this.f17015e;
        int i10 = C0519d0.f1713a;
        return interfaceC4998u.getNextLoadPositionUs();
    }

    @Override // p360R3.InterfaceC4998u
    public final C4975T getTrackGroups() {
        InterfaceC4998u interfaceC4998u = this.f17015e;
        int i10 = C0519d0.f1713a;
        return interfaceC4998u.getTrackGroups();
    }

    @Override // p360R3.InterfaceC4998u
    /* JADX INFO: renamed from: h */
    public final void mo5356h() {
        InterfaceC4998u interfaceC4998u = this.f17015e;
        if (interfaceC4998u != null) {
            interfaceC4998u.mo5356h();
        }
    }

    @Override // p360R3.InterfaceC4998u
    /* JADX INFO: renamed from: i */
    public final long mo5357i(long j10, C2180A0 c2180a0) {
        InterfaceC4998u interfaceC4998u = this.f17015e;
        int i10 = C0519d0.f1713a;
        return interfaceC4998u.mo5357i(j10, c2180a0);
    }

    @Override // p360R3.InterfaceC4967K
    public final boolean isLoading() {
        InterfaceC4998u interfaceC4998u = this.f17015e;
        return interfaceC4998u != null && interfaceC4998u.isLoading();
    }

    @Override // p360R3.InterfaceC4998u
    public final void maybeThrowPrepareError() throws IOException {
        try {
            InterfaceC4998u interfaceC4998u = this.f17015e;
            if (interfaceC4998u != null) {
                interfaceC4998u.maybeThrowPrepareError();
                return;
            }
            InterfaceC4999v interfaceC4999v = this.f17014d;
            if (interfaceC4999v != null) {
                interfaceC4999v.maybeThrowSourceInfoRefreshError();
            }
        } catch (IOException e10) {
            throw e10;
        }
    }

    @Override // p360R3.InterfaceC4998u
    public final long readDiscontinuity() {
        InterfaceC4998u interfaceC4998u = this.f17015e;
        int i10 = C0519d0.f1713a;
        return interfaceC4998u.readDiscontinuity();
    }

    @Override // p360R3.InterfaceC4967K
    public final void reevaluateBuffer(long j10) {
        InterfaceC4998u interfaceC4998u = this.f17015e;
        int i10 = C0519d0.f1713a;
        interfaceC4998u.reevaluateBuffer(j10);
    }

    @Override // p360R3.InterfaceC4998u
    public final long seekToUs(long j10) {
        InterfaceC4998u interfaceC4998u = this.f17015e;
        int i10 = C0519d0.f1713a;
        return interfaceC4998u.seekToUs(j10);
    }
}
