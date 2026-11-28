package p360R3;

import androidx.media3.exoplayer.C9229f;
import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import p047C3.C0519d0;
import p154H3.C1890f;
import p174I3.C2180A0;
import p174I3.C2209b0;
import p422U3.InterfaceC6600q;
import p987z3.C25700A;
import p987z3.C25739r;

/* JADX INFO: renamed from: R3.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4981d implements InterfaceC4998u, InterfaceC4998u.a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4998u f16921a;

    /* JADX INFO: renamed from: b */
    public InterfaceC4998u.a f16922b;

    /* JADX INFO: renamed from: c */
    public a[] f16923c = new a[0];

    /* JADX INFO: renamed from: d */
    public long f16924d;

    /* JADX INFO: renamed from: e */
    public long f16925e;

    /* JADX INFO: renamed from: f */
    public long f16926f;

    /* JADX INFO: renamed from: g */
    public long f16927g;

    /* JADX INFO: renamed from: h */
    public C4982e.c f16928h;

    /* JADX INFO: renamed from: R3.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC4966J {

        /* JADX INFO: renamed from: a */
        public final InterfaceC4966J f16929a;

        /* JADX INFO: renamed from: b */
        public boolean f16930b;

        public a(InterfaceC4966J interfaceC4966J) {
            this.f16929a = interfaceC4966J;
        }

        @Override // p360R3.InterfaceC4966J
        /* JADX INFO: renamed from: a */
        public final int mo2542a(C2209b0 c2209b0, C1890f c1890f, int i10) {
            C4981d c4981d = C4981d.this;
            if (c4981d.m7278e()) {
                return -3;
            }
            InterfaceC4966J interfaceC4966J = this.f16929a;
            if (this.f16930b) {
                c1890f.f6103a = 4;
                return -4;
            }
            long bufferedPositionUs = c4981d.getBufferedPositionUs();
            int iMo2542a = interfaceC4966J.mo2542a(c2209b0, c1890f, i10);
            if (c4981d.f16925e != C16311C.TIME_UNSET && iMo2542a != -3) {
                c4981d.f16925e = C16311C.TIME_UNSET;
            }
            if (iMo2542a != -5) {
                long j10 = c4981d.f16927g;
                if (j10 == Long.MIN_VALUE || ((iMo2542a != -4 || c1890f.f6120f < j10) && !(iMo2542a == -3 && bufferedPositionUs == Long.MIN_VALUE && !c1890f.f6119e))) {
                    return iMo2542a;
                }
                c1890f.mo3180g();
                c1890f.f6103a = 4;
                this.f16930b = true;
                return -4;
            }
            long j11 = c4981d.f16926f;
            long j12 = c4981d.f16927g;
            C25739r c25739r = (C25739r) c2209b0.f7086b;
            c25739r.getClass();
            int i11 = c25739r.f88820K;
            int i12 = c25739r.f88819J;
            if (i12 != 0 || i11 != 0) {
                if (j11 != 0) {
                    i12 = 0;
                }
                if (j12 != Long.MIN_VALUE) {
                    i11 = 0;
                }
                C25739r.a aVarM32155a = c25739r.m32155a();
                aVarM32155a.f88867I = i12;
                aVarM32155a.f88868J = i11;
                c2209b0.f7086b = new C25739r(aVarM32155a);
            }
            return -5;
        }

        @Override // p360R3.InterfaceC4966J
        public final boolean isReady() {
            return !C4981d.this.m7278e() && this.f16929a.isReady();
        }

        @Override // p360R3.InterfaceC4966J
        public final void maybeThrowError() throws IOException {
            this.f16929a.maybeThrowError();
        }

        @Override // p360R3.InterfaceC4966J
        public final int skipData(long j10) {
            if (C4981d.this.m7278e()) {
                return -3;
            }
            return this.f16929a.skipData(j10);
        }
    }

    public C4981d(InterfaceC4998u interfaceC4998u, boolean z10, long j10, long j11) {
        this.f16921a = interfaceC4998u;
        this.f16924d = z10 ? j10 : -9223372036854775807L;
        this.f16925e = C16311C.TIME_UNSET;
        this.f16926f = j10;
        this.f16927g = j11;
    }

    @Override // p360R3.InterfaceC4967K
    /* JADX INFO: renamed from: a */
    public final boolean mo5351a(C9229f c9229f) {
        return this.f16921a.mo5351a(c9229f);
    }

    @Override // p360R3.InterfaceC4998u.a
    /* JADX INFO: renamed from: b */
    public final void mo7197b(InterfaceC4998u interfaceC4998u) {
        if (this.f16928h != null) {
            return;
        }
        InterfaceC4998u.a aVar = this.f16922b;
        aVar.getClass();
        aVar.mo7197b(this);
    }

    @Override // p360R3.InterfaceC4967K.a
    /* JADX INFO: renamed from: c */
    public final void mo5359c(InterfaceC4967K interfaceC4967K) {
        InterfaceC4998u.a aVar = this.f16922b;
        aVar.getClass();
        aVar.mo5359c(this);
    }

    @Override // p360R3.InterfaceC4998u
    /* JADX INFO: renamed from: d */
    public final void mo5354d(InterfaceC4998u.a aVar, long j10) {
        this.f16922b = aVar;
        this.f16921a.mo5354d(this, j10);
    }

    @Override // p360R3.InterfaceC4998u
    public final void discardBuffer(long j10, boolean z10) {
        this.f16921a.discardBuffer(j10, z10);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m7278e() {
        return this.f16924d != C16311C.TIME_UNSET;
    }

    @Override // p360R3.InterfaceC4998u
    /* JADX INFO: renamed from: g */
    public final long mo5355g(InterfaceC6600q[] interfaceC6600qArr, boolean[] zArr, InterfaceC4966J[] interfaceC4966JArr, boolean[] zArr2, long j10) {
        long j11;
        this.f16923c = new a[interfaceC4966JArr.length];
        InterfaceC4966J[] interfaceC4966JArr2 = new InterfaceC4966J[interfaceC4966JArr.length];
        for (int i10 = 0; i10 < interfaceC4966JArr.length; i10++) {
            a[] aVarArr = this.f16923c;
            a aVar = (a) interfaceC4966JArr[i10];
            aVarArr[i10] = aVar;
            interfaceC4966JArr2[i10] = aVar != null ? aVar.f16929a : null;
        }
        long jMo5355g = this.f16921a.mo5355g(interfaceC6600qArr, zArr, interfaceC4966JArr2, zArr2, j10);
        long j12 = this.f16927g;
        long jMax = Math.max(jMo5355g, j10);
        if (j12 != Long.MIN_VALUE) {
            jMax = Math.min(jMax, j12);
        }
        if (m7278e()) {
            if (jMo5355g >= j10) {
                if (jMo5355g != 0) {
                    int length = interfaceC6600qArr.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 < length) {
                            InterfaceC6600q interfaceC6600q = interfaceC6600qArr[i11];
                            if (interfaceC6600q != null) {
                                C25739r selectedFormat = interfaceC6600q.getSelectedFormat();
                                if (!C25700A.m32056a(selectedFormat.f88847o, selectedFormat.f88843k)) {
                                }
                            }
                            i11++;
                        }
                    }
                }
                j11 = C16311C.TIME_UNSET;
            }
            j11 = jMax;
        } else {
            j11 = C16311C.TIME_UNSET;
        }
        this.f16924d = j11;
        for (int i12 = 0; i12 < interfaceC4966JArr.length; i12++) {
            InterfaceC4966J interfaceC4966J = interfaceC4966JArr2[i12];
            if (interfaceC4966J == null) {
                this.f16923c[i12] = null;
            } else {
                a[] aVarArr2 = this.f16923c;
                a aVar2 = aVarArr2[i12];
                if (aVar2 == null || aVar2.f16929a != interfaceC4966J) {
                    aVarArr2[i12] = new a(interfaceC4966J);
                }
            }
            interfaceC4966JArr[i12] = this.f16923c[i12];
        }
        return jMax;
    }

    @Override // p360R3.InterfaceC4967K
    public final long getBufferedPositionUs() {
        long bufferedPositionUs = this.f16921a.getBufferedPositionUs();
        if (bufferedPositionUs != Long.MIN_VALUE) {
            long j10 = this.f16927g;
            if (j10 == Long.MIN_VALUE || bufferedPositionUs < j10) {
                return bufferedPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // p360R3.InterfaceC4967K
    public final long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.f16921a.getNextLoadPositionUs();
        if (nextLoadPositionUs != Long.MIN_VALUE) {
            long j10 = this.f16927g;
            if (j10 == Long.MIN_VALUE || nextLoadPositionUs < j10) {
                return nextLoadPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // p360R3.InterfaceC4998u
    public final C4975T getTrackGroups() {
        return this.f16921a.getTrackGroups();
    }

    @Override // p360R3.InterfaceC4998u
    /* JADX INFO: renamed from: i */
    public final long mo5357i(long j10, C2180A0 c2180a0) {
        long j11 = this.f16926f;
        if (j10 == j11) {
            return j11;
        }
        long jM997k = C0519d0.m997k(c2180a0.f7035a, 0L, j10 - j11);
        long j12 = this.f16927g;
        long jM997k2 = C0519d0.m997k(c2180a0.f7036b, 0L, j12 == Long.MIN_VALUE ? Long.MAX_VALUE : j12 - j10);
        if (jM997k != c2180a0.f7035a || jM997k2 != c2180a0.f7036b) {
            c2180a0 = new C2180A0(jM997k, jM997k2);
        }
        return this.f16921a.mo5357i(j10, c2180a0);
    }

    @Override // p360R3.InterfaceC4967K
    public final boolean isLoading() {
        return this.f16921a.isLoading();
    }

    @Override // p360R3.InterfaceC4998u
    public final void maybeThrowPrepareError() throws IOException {
        C4982e.c cVar = this.f16928h;
        if (cVar != null) {
            throw cVar;
        }
        this.f16921a.maybeThrowPrepareError();
    }

    @Override // p360R3.InterfaceC4998u
    public final long readDiscontinuity() {
        if (m7278e()) {
            long j10 = this.f16924d;
            this.f16924d = C16311C.TIME_UNSET;
            this.f16925e = j10;
            long discontinuity = readDiscontinuity();
            return discontinuity != C16311C.TIME_UNSET ? discontinuity : j10;
        }
        long discontinuity2 = this.f16921a.readDiscontinuity();
        if (discontinuity2 != C16311C.TIME_UNSET) {
            long j11 = this.f16926f;
            long j12 = this.f16927g;
            long jMax = Math.max(discontinuity2, j11);
            if (j12 != Long.MIN_VALUE) {
                jMax = Math.min(jMax, j12);
            }
            if (jMax != this.f16925e) {
                this.f16925e = jMax;
                return jMax;
            }
        }
        return C16311C.TIME_UNSET;
    }

    @Override // p360R3.InterfaceC4967K
    public final void reevaluateBuffer(long j10) {
        this.f16921a.reevaluateBuffer(j10);
    }

    @Override // p360R3.InterfaceC4998u
    public final long seekToUs(long j10) {
        this.f16924d = C16311C.TIME_UNSET;
        for (a aVar : this.f16923c) {
            if (aVar != null) {
                aVar.f16930b = false;
            }
        }
        long jSeekToUs = this.f16921a.seekToUs(j10);
        long j11 = this.f16926f;
        long j12 = this.f16927g;
        long jMax = Math.max(jSeekToUs, j11);
        return j12 != Long.MIN_VALUE ? Math.min(jMax, j12) : jMax;
    }
}
