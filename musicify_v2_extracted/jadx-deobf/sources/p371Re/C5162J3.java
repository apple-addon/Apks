package p371Re;

import android.app.ActivityManager;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import p118F9.C1361g;

/* JADX INFO: renamed from: Re.J3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5162J3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5122B3 f17667a;

    public C5162J3(C5122B3 c5122b3) {
        this.f17667a = c5122b3;
    }

    /* JADX INFO: renamed from: a */
    public final void m7485a() {
        C5122B3 c5122b3 = this.f17667a;
        c5122b3.mo7517g();
        C5381x0 c5381x0M7964d = c5122b3.m7964d();
        C5198R0 c5198r0 = c5122b3.f18376a;
        c5198r0.f17800H.getClass();
        if (c5381x0M7964d.m7985m(System.currentTimeMillis())) {
            c5122b3.m7964d().f18442y.m7978a(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                c5122b3.mo7589j().f18220H.m7868b("Detected application was in foreground");
                c5198r0.f17800H.getClass();
                m7487c(System.currentTimeMillis());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m7486b(long j10) {
        C5122B3 c5122b3 = this.f17667a;
        c5122b3.mo7517g();
        c5122b3.m7419p();
        if (c5122b3.m7964d().m7985m(j10)) {
            c5122b3.m7964d().f18442y.m7978a(true);
            c5122b3.f18376a.m7594o().m7644r();
        }
        c5122b3.m7964d().f18422Q.m8000b(j10);
        if (c5122b3.m7964d().f18442y.m7979b()) {
            m7487c(j10);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m7487c(long j10) {
        C5122B3 c5122b3 = this.f17667a;
        c5122b3.mo7517g();
        C5198R0 c5198r0 = c5122b3.f18376a;
        if (c5198r0.m7588i()) {
            c5122b3.m7964d().f18422Q.m8000b(j10);
            c5198r0.f17800H.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C5315m0 c5315m0Mo7589j = c5122b3.mo7589j();
            c5315m0Mo7589j.f18220H.m7867a(Long.valueOf(jElapsedRealtime), "Session started, time");
            long j11 = j10 / 1000;
            c5122b3.m7518h().m7471q(j10, Long.valueOf(j11), "auto", "_sid");
            c5122b3.m7964d().f18423T.m8000b(j11);
            c5122b3.m7964d().f18442y.m7978a(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j11);
            c5122b3.m7518h().m7470p(j10, bundle, "auto", "_s");
            String strM7413a = c5122b3.m7964d().f18428Y.m7413a();
            if (TextUtils.isEmpty(strM7413a)) {
                return;
            }
            c5122b3.m7518h().m7470p(j10, C1361g.m2291d("_ffr", strM7413a), "auto", "_ssr");
        }
    }
}
