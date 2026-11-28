package androidx.media3.exoplayer;

import java.io.IOException;
import java.util.Objects;
import p047C3.C0503Q;
import p112F3.C1255m;
import p154H3.C1890f;
import p174I3.C2209b0;
import p174I3.C2226k;
import p174I3.C2251w0;
import p174I3.InterfaceC2211c0;
import p195J3.C2478R0;
import p360R3.InterfaceC4966J;
import p360R3.InterfaceC4999v;
import p987z3.AbstractC25712M;
import p987z3.C25739r;

/* JADX INFO: renamed from: androidx.media3.exoplayer.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9198a implements InterfaceC9234j, InterfaceC9235k {

    /* JADX INFO: renamed from: H */
    public boolean f32110H;

    /* JADX INFO: renamed from: L */
    public boolean f32111L;

    /* JADX INFO: renamed from: Q */
    public InterfaceC4999v.b f32113Q;

    /* JADX INFO: renamed from: T */
    public InterfaceC9235k.a f32114T;

    /* JADX INFO: renamed from: b */
    public final int f32116b;

    /* JADX INFO: renamed from: d */
    public C2251w0 f32118d;

    /* JADX INFO: renamed from: e */
    public int f32119e;

    /* JADX INFO: renamed from: f */
    public C2478R0 f32120f;

    /* JADX INFO: renamed from: g */
    public C0503Q f32121g;

    /* JADX INFO: renamed from: h */
    public int f32122h;

    /* JADX INFO: renamed from: j */
    public InterfaceC4966J f32123j;

    /* JADX INFO: renamed from: k */
    public C25739r[] f32124k;

    /* JADX INFO: renamed from: l */
    public long f32125l;

    /* JADX INFO: renamed from: x */
    public long f32126x;

    /* JADX INFO: renamed from: a */
    public final Object f32115a = new Object();

    /* JADX INFO: renamed from: c */
    public final C2209b0 f32117c = new C2209b0();

    /* JADX INFO: renamed from: y */
    public long f32127y = Long.MIN_VALUE;

    /* JADX INFO: renamed from: M */
    public AbstractC25712M f32112M = AbstractC25712M.f88414a;

    public AbstractC9198a(int i10) {
        this.f32116b = i10;
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    public final void disable() {
        C1255m.m2211y(this.f32122h == 1);
        this.f32117c.m3573a();
        this.f32122h = 0;
        this.f32123j = null;
        this.f32124k = null;
        this.f32110H = false;
        mo4999p();
        this.f32113Q = null;
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    /* JADX INFO: renamed from: f */
    public final void mo12831f(C25739r[] c25739rArr, InterfaceC4966J interfaceC4966J, long j10, long j11, InterfaceC4999v.b bVar) throws C2226k {
        C1255m.m2211y(!this.f32110H);
        this.f32123j = interfaceC4966J;
        this.f32113Q = bVar;
        if (this.f32127y == Long.MIN_VALUE) {
            this.f32127y = j10;
        }
        this.f32124k = c25739rArr;
        this.f32125l = j11;
        mo5815w(c25739rArr, j10, j11, bVar);
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    public InterfaceC2211c0 getMediaClock() {
        return null;
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    public final long getReadingPositionUs() {
        return this.f32127y;
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    public final int getState() {
        return this.f32122h;
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    public final InterfaceC4966J getStream() {
        return this.f32123j;
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    public final int getTrackType() {
        return this.f32116b;
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    /* JADX INFO: renamed from: h */
    public final void mo12832h(C2251w0 c2251w0, C25739r[] c25739rArr, InterfaceC4966J interfaceC4966J, boolean z10, boolean z11, long j10, long j11, InterfaceC4999v.b bVar) throws C2226k {
        C1255m.m2211y(this.f32122h == 0);
        this.f32118d = c2251w0;
        this.f32113Q = bVar;
        this.f32122h = 1;
        mo5000q(z10, z11);
        mo12831f(c25739rArr, interfaceC4966J, j10, j11, bVar);
        this.f32110H = false;
        this.f32126x = j10;
        this.f32127y = j10;
        mo5001r(j10, z10, true);
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    public final boolean hasReadStreamToEnd() {
        return this.f32127y == Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    public final boolean isCurrentStreamFinal() {
        return this.f32110H;
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    public boolean isEnded() {
        return hasReadStreamToEnd();
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    /* JADX INFO: renamed from: k */
    public final void mo12833k(long j10, boolean z10) throws C2226k {
        this.f32110H = false;
        this.f32126x = j10;
        this.f32127y = j10;
        if (!z10) {
            InterfaceC4966J interfaceC4966J = this.f32123j;
            interfaceC4966J.getClass();
            z10 = interfaceC4966J.skipData(j10 - this.f32125l) != 0;
        }
        mo5001r(j10, false, z10);
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    /* JADX INFO: renamed from: m */
    public final void mo12834m(int i10, C2478R0 c2478r0, C0503Q c0503q) {
        this.f32119e = i10;
        this.f32120f = c2478r0;
        this.f32121g = c0503q;
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    public final void maybeThrowStreamError() throws IOException {
        InterfaceC4966J interfaceC4966J = this.f32123j;
        interfaceC4966J.getClass();
        interfaceC4966J.maybeThrowError();
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    /* JADX INFO: renamed from: n */
    public final void mo12835n(AbstractC25712M abstractC25712M) {
        if (Objects.equals(this.f32112M, abstractC25712M)) {
            return;
        }
        this.f32112M = abstractC25712M;
        mo10160x();
    }

    /* JADX INFO: renamed from: o */
    public final C2226k m12836o(Exception exc, C25739r c25739r, boolean z10, int i10) {
        int iMo5814a;
        if (c25739r == null || this.f32111L) {
            iMo5814a = 4;
        } else {
            this.f32111L = true;
            try {
                iMo5814a = mo5814a(c25739r) & 7;
                this.f32111L = false;
            } catch (C2226k unused) {
                this.f32111L = false;
                iMo5814a = 4;
            } catch (Throwable th2) {
                this.f32111L = false;
                throw th2;
            }
        }
        return new C2226k(1, exc, i10, getName(), this.f32119e, c25739r, c25739r == null ? 4 : iMo5814a, this.f32113Q, z10);
    }

    /* JADX INFO: renamed from: p */
    public abstract void mo4999p();

    /* JADX INFO: renamed from: r */
    public abstract void mo5001r(long j10, boolean z10, boolean z11) throws C2226k;

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    public final void release() {
        C1255m.m2211y(this.f32122h == 0);
        mo5002s();
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    public final void reset() {
        C1255m.m2211y(this.f32122h == 0);
        this.f32117c.m3573a();
        mo5003t();
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    public final void setCurrentStreamFinal() {
        this.f32110H = true;
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    public final void start() throws C2226k {
        C1255m.m2211y(this.f32122h == 1);
        this.f32122h = 2;
        mo5004u();
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    public final void stop() {
        C1255m.m2211y(this.f32122h == 2);
        this.f32122h = 1;
        mo5005v();
    }

    public int supportsMixedMimeTypeAdaptation() throws C2226k {
        return 0;
    }

    /* JADX INFO: renamed from: y */
    public final int m12837y(C2209b0 c2209b0, C1890f c1890f, int i10) {
        InterfaceC4966J interfaceC4966J = this.f32123j;
        interfaceC4966J.getClass();
        int iMo2542a = interfaceC4966J.mo2542a(c2209b0, c1890f, i10);
        if (iMo2542a == -4) {
            if (c1890f.m3177e(4)) {
                this.f32127y = Long.MIN_VALUE;
                return this.f32110H ? -4 : -3;
            }
            long j10 = c1890f.f6120f + this.f32125l;
            c1890f.f6120f = j10;
            this.f32127y = Math.max(this.f32127y, j10);
            return iMo2542a;
        }
        if (iMo2542a == -5) {
            C25739r c25739r = (C25739r) c2209b0.f7086b;
            c25739r.getClass();
            long j11 = c25739r.f88852t;
            if (j11 != Long.MAX_VALUE) {
                C25739r.a aVarM32155a = c25739r.m32155a();
                aVarM32155a.f88898s = j11 + this.f32125l;
                c2209b0.f7086b = new C25739r(aVarM32155a);
            }
        }
        return iMo2542a;
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    public final AbstractC9198a getCapabilities() {
        return this;
    }

    /* JADX INFO: renamed from: s */
    public void mo5002s() {
    }

    /* JADX INFO: renamed from: t */
    public void mo5003t() {
    }

    /* JADX INFO: renamed from: u */
    public void mo5004u() throws C2226k {
    }

    /* JADX INFO: renamed from: v */
    public void mo5005v() {
    }

    /* JADX INFO: renamed from: x */
    public void mo10160x() {
    }

    @Override // androidx.media3.exoplayer.C9232i.b
    public void handleMessage(int i10, Object obj) throws C2226k {
    }

    /* JADX INFO: renamed from: q */
    public void mo5000q(boolean z10, boolean z11) throws C2226k {
    }

    /* JADX INFO: renamed from: w */
    public void mo5815w(C25739r[] c25739rArr, long j10, long j11, InterfaceC4999v.b bVar) throws C2226k {
    }
}
