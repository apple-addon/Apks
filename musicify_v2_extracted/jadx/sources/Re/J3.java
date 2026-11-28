package Re;

import android.app.ActivityManager;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B3 f17443a;

    public J3(B3 b10) {
        this.f17443a = b10;
    }

    public final void a() {
        B3 b10 = this.f17443a;
        b10.g();
        C2001x0 c2001x0D = b10.d();
        R0 r10 = b10.f18141a;
        r10.f17572H.getClass();
        if (c2001x0D.m(System.currentTimeMillis())) {
            b10.d().f18206y.a(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                b10.j().f17987H.b("Detected application was in foreground");
                r10.f17572H.getClass();
                c(System.currentTimeMillis());
            }
        }
    }

    public final void b(long j10) {
        B3 b10 = this.f17443a;
        b10.g();
        b10.p();
        if (b10.d().m(j10)) {
            b10.d().f18206y.a(true);
            b10.f18141a.o().r();
        }
        b10.d().f18187Q.b(j10);
        if (b10.d().f18206y.b()) {
            c(j10);
        }
    }

    public final void c(long j10) {
        B3 b10 = this.f17443a;
        b10.g();
        R0 r10 = b10.f18141a;
        if (r10.i()) {
            b10.d().f18187Q.b(j10);
            r10.f17572H.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C1947m0 c1947m0J = b10.j();
            c1947m0J.f17987H.a(Long.valueOf(jElapsedRealtime), "Session started, time");
            long j11 = j10 / 1000;
            b10.h().q(j10, Long.valueOf(j11), "auto", "_sid");
            b10.d().f18188T.b(j11);
            b10.d().f18206y.a(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j11);
            b10.h().p(j10, bundle, "auto", "_s");
            String strA = b10.d().f18193Y.a();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            b10.h().p(j10, F9.g.d("_ffr", strA), "auto", "_ssr");
        }
    }
}
