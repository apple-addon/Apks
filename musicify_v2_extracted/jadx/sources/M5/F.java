package M5;

import android.content.Context;
import androidx.work.WorkerParameters;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class F {
    public abstract void a(Context context, String str, WorkerParameters workerParameters);

    public final androidx.work.c b(Context appContext, String workerClassName, WorkerParameters workerParameters) {
        kotlin.jvm.internal.l.g(appContext, "appContext");
        kotlin.jvm.internal.l.g(workerClassName, "workerClassName");
        kotlin.jvm.internal.l.g(workerParameters, "workerParameters");
        a(appContext, workerClassName, workerParameters);
        try {
            Class<? extends U> clsAsSubclass = Class.forName(workerClassName).asSubclass(androidx.work.c.class);
            kotlin.jvm.internal.l.d(clsAsSubclass);
            try {
                Object objNewInstance = clsAsSubclass.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(appContext, workerParameters);
                kotlin.jvm.internal.l.d(objNewInstance);
                androidx.work.c cVar = (androidx.work.c) objNewInstance;
                if (!cVar.isUsed()) {
                    return cVar;
                }
                throw new IllegalStateException("WorkerFactory (" + getClass().getName() + ") returned an instance of a ListenableWorker (" + workerClassName + ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.");
            } catch (Throwable th2) {
                r rVarA = r.a();
                int i10 = G.f12246a;
                rVarA.getClass();
                throw th2;
            }
        } catch (Throwable th3) {
            r rVarA2 = r.a();
            int i11 = G.f12246a;
            rVarA2.getClass();
            throw th3;
        }
    }
}
