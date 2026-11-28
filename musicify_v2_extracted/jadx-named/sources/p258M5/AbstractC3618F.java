package p258M5;

import android.content.Context;
import androidx.work.AbstractC9554c;
import androidx.work.WorkerParameters;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: M5.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3618F {
    /* JADX INFO: renamed from: a */
    public abstract void mo5632a(Context context, String str, WorkerParameters workerParameters);

    /* JADX INFO: renamed from: b */
    public final AbstractC9554c m5633b(Context appContext, String workerClassName, WorkerParameters workerParameters) {
        C19981l.m26525g(appContext, "appContext");
        C19981l.m26525g(workerClassName, "workerClassName");
        C19981l.m26525g(workerParameters, "workerParameters");
        mo5632a(appContext, workerClassName, workerParameters);
        try {
            Class<? extends U> clsAsSubclass = Class.forName(workerClassName).asSubclass(AbstractC9554c.class);
            C19981l.m26522d(clsAsSubclass);
            try {
                Object objNewInstance = clsAsSubclass.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(appContext, workerParameters);
                C19981l.m26522d(objNewInstance);
                AbstractC9554c abstractC9554c = (AbstractC9554c) objNewInstance;
                if (!abstractC9554c.isUsed()) {
                    return abstractC9554c;
                }
                throw new IllegalStateException("WorkerFactory (" + getClass().getName() + ") returned an instance of a ListenableWorker (" + workerClassName + ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.");
            } catch (Throwable th2) {
                AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
                int i10 = C3619G.f12398a;
                abstractC3639rM5643a.getClass();
                throw th2;
            }
        } catch (Throwable th3) {
            AbstractC3639r abstractC3639rM5643a2 = AbstractC3639r.m5643a();
            int i11 = C3619G.f12398a;
            abstractC3639rM5643a2.getClass();
            throw th3;
        }
    }
}
