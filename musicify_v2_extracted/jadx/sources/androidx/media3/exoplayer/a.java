package androidx.media3.exoplayer;

import C3.Q;
import F3.m;
import I3.C1281b0;
import I3.C1290k;
import I3.c0;
import I3.w0;
import J3.R0;
import R3.InterfaceC1871v;
import R3.J;
import java.io.IOException;
import java.util.Objects;
import p509z3.M;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements j, k {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f31643H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f31644L;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public InterfaceC1871v.b f31646Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public k.a f31647T;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31649b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public w0 f31651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f31652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public R0 f31653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Q f31654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f31655h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public J f31656j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public r[] f31657k;
    public long l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f31658x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f31648a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1281b0 f31650c = new C1281b0();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f31659y = Long.MIN_VALUE;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public M f31645M = M.f86495a;

    public a(int i10) {
        this.f31649b = i10;
    }

    @Override // androidx.media3.exoplayer.j
    public final void disable() {
        m.y(this.f31655h == 1);
        this.f31650c.a();
        this.f31655h = 0;
        this.f31656j = null;
        this.f31657k = null;
        this.f31643H = false;
        p();
        this.f31646Q = null;
    }

    @Override // androidx.media3.exoplayer.j
    public final void f(r[] rVarArr, J j10, long j11, long j12, InterfaceC1871v.b bVar) throws C1290k {
        m.y(!this.f31643H);
        this.f31656j = j10;
        this.f31646Q = bVar;
        if (this.f31659y == Long.MIN_VALUE) {
            this.f31659y = j11;
        }
        this.f31657k = rVarArr;
        this.l = j12;
        w(rVarArr, j11, j12, bVar);
    }

    @Override // androidx.media3.exoplayer.j
    public c0 getMediaClock() {
        return null;
    }

    @Override // androidx.media3.exoplayer.j
    public final long getReadingPositionUs() {
        return this.f31659y;
    }

    @Override // androidx.media3.exoplayer.j
    public final int getState() {
        return this.f31655h;
    }

    @Override // androidx.media3.exoplayer.j
    public final J getStream() {
        return this.f31656j;
    }

    @Override // androidx.media3.exoplayer.j
    public final int getTrackType() {
        return this.f31649b;
    }

    @Override // androidx.media3.exoplayer.j
    public final void h(w0 w0Var, r[] rVarArr, J j10, boolean z10, boolean z11, long j11, long j12, InterfaceC1871v.b bVar) throws C1290k {
        m.y(this.f31655h == 0);
        this.f31651d = w0Var;
        this.f31646Q = bVar;
        this.f31655h = 1;
        q(z10, z11);
        f(rVarArr, j10, j11, j12, bVar);
        this.f31643H = false;
        this.f31658x = j11;
        this.f31659y = j11;
        r(j11, z10, true);
    }

    @Override // androidx.media3.exoplayer.j
    public final boolean hasReadStreamToEnd() {
        return this.f31659y == Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.j
    public final boolean isCurrentStreamFinal() {
        return this.f31643H;
    }

    @Override // androidx.media3.exoplayer.j
    public boolean isEnded() {
        return hasReadStreamToEnd();
    }

    @Override // androidx.media3.exoplayer.j
    public final void k(long j10, boolean z10) throws C1290k {
        this.f31643H = false;
        this.f31658x = j10;
        this.f31659y = j10;
        if (!z10) {
            J j11 = this.f31656j;
            j11.getClass();
            z10 = j11.skipData(j10 - this.l) != 0;
        }
        r(j10, false, z10);
    }

    @Override // androidx.media3.exoplayer.j
    public final void m(int i10, R0 r10, Q q2) {
        this.f31652e = i10;
        this.f31653f = r10;
        this.f31654g = q2;
    }

    @Override // androidx.media3.exoplayer.j
    public final void maybeThrowStreamError() throws IOException {
        J j10 = this.f31656j;
        j10.getClass();
        j10.maybeThrowError();
    }

    @Override // androidx.media3.exoplayer.j
    public final void n(M m10) {
        if (Objects.equals(this.f31645M, m10)) {
            return;
        }
        this.f31645M = m10;
        x();
    }

    public final C1290k o(Exception exc, r rVar, boolean z10, int i10) {
        int iA;
        if (rVar == null || this.f31644L) {
            iA = 4;
        } else {
            this.f31644L = true;
            try {
                iA = a(rVar) & 7;
                this.f31644L = false;
            } catch (C1290k unused) {
                this.f31644L = false;
                iA = 4;
            } catch (Throwable th2) {
                this.f31644L = false;
                throw th2;
            }
        }
        return new C1290k(1, exc, i10, getName(), this.f31652e, rVar, rVar == null ? 4 : iA, this.f31646Q, z10);
    }

    public abstract void p();

    public abstract void r(long j10, boolean z10, boolean z11) throws C1290k;

    @Override // androidx.media3.exoplayer.j
    public final void release() {
        m.y(this.f31655h == 0);
        s();
    }

    @Override // androidx.media3.exoplayer.j
    public final void reset() {
        m.y(this.f31655h == 0);
        this.f31650c.a();
        t();
    }

    @Override // androidx.media3.exoplayer.j
    public final void setCurrentStreamFinal() {
        this.f31643H = true;
    }

    @Override // androidx.media3.exoplayer.j
    public final void start() throws C1290k {
        m.y(this.f31655h == 1);
        this.f31655h = 2;
        u();
    }

    @Override // androidx.media3.exoplayer.j
    public final void stop() {
        m.y(this.f31655h == 2);
        this.f31655h = 1;
        v();
    }

    public int supportsMixedMimeTypeAdaptation() throws C1290k {
        return 0;
    }

    public final int y(C1281b0 c1281b0, H3.f fVar, int i10) {
        J j10 = this.f31656j;
        j10.getClass();
        int iA = j10.a(c1281b0, fVar, i10);
        if (iA == -4) {
            if (fVar.e(4)) {
                this.f31659y = Long.MIN_VALUE;
                return this.f31643H ? -4 : -3;
            }
            long j11 = fVar.f6070f + this.l;
            fVar.f6070f = j11;
            this.f31659y = Math.max(this.f31659y, j11);
            return iA;
        }
        if (iA == -5) {
            r rVar = (r) c1281b0.f7018b;
            rVar.getClass();
            long j12 = rVar.f86920t;
            if (j12 != Long.MAX_VALUE) {
                r.a aVarA = rVar.a();
                aVarA.f86964s = j12 + this.l;
                c1281b0.f7018b = new r(aVarA);
            }
        }
        return iA;
    }

    @Override // androidx.media3.exoplayer.j
    public final a getCapabilities() {
        return this;
    }

    public void s() {
    }

    public void t() {
    }

    public void u() throws C1290k {
    }

    public void v() {
    }

    public void x() {
    }

    @Override // androidx.media3.exoplayer.i.b
    public void handleMessage(int i10, Object obj) throws C1290k {
    }

    public void q(boolean z10, boolean z11) throws C1290k {
    }

    public void w(r[] rVarArr, long j10, long j11, InterfaceC1871v.b bVar) throws C1290k {
    }
}
