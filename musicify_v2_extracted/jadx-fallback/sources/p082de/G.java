package p082de;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G extends java.util.TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p082de.H f56752a;

    public G(p082de.H r1) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f56752a = r1
            r0.<init>()
            return
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
            r4 = this;
            de.H r0 = r4.f56752a
            de.h r1 = r0.f56757e
            java.util.HashSet r2 = r0.f56753a
            r1.C(r2)
            long r2 = r0.f56754b
            com.google.android.gms.internal.cast.s0 r0 = r1.f56833b
            r0.postDelayed(r4, r2)
            return
    }
}
