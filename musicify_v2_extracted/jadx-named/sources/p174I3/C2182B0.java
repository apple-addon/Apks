package p174I3;

import android.os.SystemClock;
import p047C3.C0503Q;
import p047C3.C0519d0;
import p987z3.C25704E;

/* JADX INFO: renamed from: I3.B0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2182B0 implements InterfaceC2211c0 {

    /* JADX INFO: renamed from: a */
    public final C0503Q f7038a;

    /* JADX INFO: renamed from: b */
    public boolean f7039b;

    /* JADX INFO: renamed from: c */
    public long f7040c;

    /* JADX INFO: renamed from: d */
    public long f7041d;

    /* JADX INFO: renamed from: e */
    public C25704E f7042e = C25704E.f88369d;

    public C2182B0(C0503Q c0503q) {
        this.f7038a = c0503q;
    }

    /* JADX INFO: renamed from: a */
    public final void m3556a(long j10) {
        this.f7040c = j10;
        if (this.f7039b) {
            this.f7038a.getClass();
            this.f7041d = SystemClock.elapsedRealtime();
        }
    }

    @Override // p174I3.InterfaceC2211c0
    /* JADX INFO: renamed from: b */
    public final void mo3557b(C25704E c25704e) {
        if (this.f7039b) {
            m3556a(getPositionUs());
        }
        this.f7042e = c25704e;
    }

    @Override // p174I3.InterfaceC2211c0
    public final C25704E getPlaybackParameters() {
        return this.f7042e;
    }

    @Override // p174I3.InterfaceC2211c0
    public final long getPositionUs() {
        long j10 = this.f7040c;
        if (!this.f7039b) {
            return j10;
        }
        this.f7038a.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f7041d;
        C25704E c25704e = this.f7042e;
        return c25704e.f88372a == 1.0f ? C0519d0.m969N(jElapsedRealtime) + j10 : (jElapsedRealtime * ((long) c25704e.f88374c)) + j10;
    }
}
