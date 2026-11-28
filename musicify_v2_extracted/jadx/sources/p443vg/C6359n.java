package p443vg;

import Dg.h;
import J4.P2;
import Ve.k;
import android.util.Log;
import java.util.Objects;
import java.util.concurrent.TimeoutException;
import p462wg.b;

/* JADX INFO: renamed from: vg.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6359n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f77825a;

    public C6359n(u uVar) {
        this.f77825a = uVar;
    }

    public final void a(h hVar, Thread thread, Throwable th2) {
        k kVarI;
        u uVar = this.f77825a;
        synchronized (uVar) {
            Objects.toString(th2);
            thread.getName();
            Log.isLoggable("FirebaseCrashlytics", 3);
            long jCurrentTimeMillis = System.currentTimeMillis();
            b bVar = uVar.f77842e.f82338a;
            CallableC6361p callableC6361p = new CallableC6361p(uVar, jCurrentTimeMillis, th2, thread, hVar);
            synchronized (bVar.f82332b) {
                kVarI = bVar.f82333c.i(bVar.f82331a, new P2(callableC6361p));
                bVar.f82333c = kVarI;
            }
            try {
                T.a(kVarI);
            } catch (TimeoutException | Exception unused) {
            }
        }
    }
}
