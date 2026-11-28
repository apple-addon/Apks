package vg;

import android.util.Log;
import java.util.Objects;
import java.util.concurrent.TimeoutException;
import p082Dg.C0864h;
import p196J4.C2617P2;
import p452Ve.AbstractC7201k;
import p935wg.ExecutorC24698b;

/* JADX INFO: renamed from: vg.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23795n {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23802u f79587a;

    public C23795n(C23802u c23802u) {
        this.f79587a = c23802u;
    }

    /* JADX INFO: renamed from: a */
    public final void m30160a(C0864h c0864h, Thread thread, Throwable th2) {
        AbstractC7201k abstractC7201kMo9669i;
        C23802u c23802u = this.f79587a;
        synchronized (c23802u) {
            Objects.toString(th2);
            thread.getName();
            Log.isLoggable("FirebaseCrashlytics", 3);
            long jCurrentTimeMillis = System.currentTimeMillis();
            ExecutorC24698b executorC24698b = c23802u.f79604e.f84182a;
            CallableC23797p callableC23797p = new CallableC23797p(c23802u, jCurrentTimeMillis, th2, thread, c0864h);
            synchronized (executorC24698b.f84176b) {
                abstractC7201kMo9669i = executorC24698b.f84177c.mo9669i(executorC24698b.f84175a, new C2617P2(callableC23797p));
                executorC24698b.f84177c = abstractC7201kMo9669i;
            }
            try {
                C23781T.m30145a(abstractC7201kMo9669i);
            } catch (TimeoutException | Exception unused) {
            }
        }
    }
}
