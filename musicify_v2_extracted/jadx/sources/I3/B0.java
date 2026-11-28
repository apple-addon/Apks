package I3;

import android.os.SystemClock;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B0 implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.Q f6970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f6972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f6973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p509z3.E f6974e = p509z3.E.f86451d;

    public B0(C3.Q q2) {
        this.f6970a = q2;
    }

    public final void a(long j10) {
        this.f6972c = j10;
        if (this.f6971b) {
            this.f6970a.getClass();
            this.f6973d = SystemClock.elapsedRealtime();
        }
    }

    @Override // I3.c0
    public final void b(p509z3.E e10) {
        if (this.f6971b) {
            a(getPositionUs());
        }
        this.f6974e = e10;
    }

    @Override // I3.c0
    public final p509z3.E getPlaybackParameters() {
        return this.f6974e;
    }

    @Override // I3.c0
    public final long getPositionUs() {
        long j10 = this.f6972c;
        if (!this.f6971b) {
            return j10;
        }
        this.f6970a.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f6973d;
        p509z3.E e10 = this.f6974e;
        return e10.f86454a == 1.0f ? C3.d0.N(jElapsedRealtime) + j10 : (jElapsedRealtime * ((long) e10.f86456c)) + j10;
    }
}
