package p443vg;

import Bg.g;
import Dg.h;
import Ve.k;
import Ve.n;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import p042bi.y;
import p481xg.c;

/* JADX INFO: renamed from: vg.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC6361p implements Callable<k<Void>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f77827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Throwable f77828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Thread f77829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f77830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f77831e;

    public CallableC6361p(u uVar, long j10, Throwable th2, Thread thread, h hVar) {
        this.f77831e = uVar;
        this.f77827a = j10;
        this.f77828b = th2;
        this.f77829c = thread;
        this.f77830d = hVar;
    }

    @Override // java.util.concurrent.Callable
    public final k<Void> call() throws Exception {
        long j10 = this.f77827a;
        long j11 = j10 / 1000;
        u uVar = this.f77831e;
        String strE = uVar.e();
        if (strE == null) {
            return n.e(null);
        }
        A a10 = uVar.f77840c;
        a10.getClass();
        try {
            String str = a10.f77743a;
            g gVar = a10.f77744b;
            gVar.getClass();
            new File(gVar.f1436c, str).createNewFile();
        } catch (IOException unused) {
        }
        S s10 = uVar.f77849m;
        s10.getClass();
        Log.isLoggable("FirebaseCrashlytics", 2);
        s10.e(this.f77828b, this.f77829c, "crash", new c(strE, j11, y.f36259a), true);
        uVar.d(j10);
        h hVar = this.f77830d;
        uVar.b(false, hVar, false);
        uVar.c(new C6352g().f77816a, Boolean.FALSE);
        return !uVar.f77839b.b() ? n.e(null) : hVar.f2888i.get().f24187a.q(uVar.f77842e.f82338a, new C6360o(this, strE));
    }
}
