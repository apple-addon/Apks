package vg;

import android.util.Log;
import bi.C10086y;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import p038Bg.C0402g;
import p082Dg.C0864h;
import p452Ve.AbstractC7201k;
import p452Ve.C7204n;
import p957xg.C25122c;

/* JADX INFO: renamed from: vg.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC23797p implements Callable<AbstractC7201k<Void>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f79589a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Throwable f79590b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Thread f79591c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0864h f79592d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C23802u f79593e;

    public CallableC23797p(C23802u c23802u, long j10, Throwable th2, Thread thread, C0864h c0864h) {
        this.f79593e = c23802u;
        this.f79589a = j10;
        this.f79590b = th2;
        this.f79591c = thread;
        this.f79592d = c0864h;
    }

    @Override // java.util.concurrent.Callable
    public final AbstractC7201k<Void> call() throws Exception {
        long j10 = this.f79589a;
        long j11 = j10 / 1000;
        C23802u c23802u = this.f79593e;
        String strM30165e = c23802u.m30165e();
        if (strM30165e == null) {
            return C7204n.m9693e(null);
        }
        C23763A c23763a = c23802u.f79602c;
        c23763a.getClass();
        try {
            String str = c23763a.f79505a;
            C0402g c0402g = c23763a.f79506b;
            c0402g.getClass();
            new File(c0402g.f1424c, str).createNewFile();
        } catch (IOException unused) {
        }
        C23780S c23780s = c23802u.f79612m;
        c23780s.getClass();
        Log.isLoggable("FirebaseCrashlytics", 2);
        c23780s.m30143e(this.f79590b, this.f79591c, "crash", new C25122c(strM30165e, j11, C10086y.f36820a), true);
        c23802u.m30164d(j10);
        C0864h c0864h = this.f79592d;
        c23802u.m30162b(false, c0864h, false);
        c23802u.m30163c(new C23788g().f79578a, Boolean.FALSE);
        return !c23802u.f79601b.m30127b() ? C7204n.m9693e(null) : c0864h.f2890i.get().f24506a.mo9677q(c23802u.f79604e.f84182a, new C23796o(this, strM30165e));
    }
}
