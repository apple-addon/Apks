package X5;

import android.content.Context;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f25787a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static g f25788b;

    public static final g a(Context context) {
        g gVar = f25788b;
        if (gVar != null) {
            return gVar;
        }
        synchronized (f25787a) {
            try {
                g gVar2 = f25788b;
                if (gVar2 != null) {
                    return gVar2;
                }
                Object applicationContext = context.getApplicationContext();
                h hVar = applicationContext instanceof h ? (h) applicationContext : null;
                n nVarA = hVar != null ? hVar.a() : new g.a(context).a();
                f25788b = nVarA;
                return nVarA;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
