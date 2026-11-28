package p423ue;

import android.content.Context;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f76878b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f76879a;

    static {
        c cVar = new c();
        cVar.f76879a = null;
        f76878b = cVar;
    }

    public static b a(Context context) {
        b bVar;
        c cVar = f76878b;
        synchronized (cVar) {
            try {
                if (cVar.f76879a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    cVar.f76879a = new b(context);
                }
                bVar = cVar.f76879a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bVar;
    }
}
