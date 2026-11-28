package p899ue;

import android.content.Context;

/* JADX INFO: renamed from: ue.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23514c {

    /* JADX INFO: renamed from: b */
    public static final C23514c f78632b;

    /* JADX INFO: renamed from: a */
    public C23513b f78633a;

    static {
        C23514c c23514c = new C23514c();
        c23514c.f78633a = null;
        f78632b = c23514c;
    }

    /* JADX INFO: renamed from: a */
    public static C23513b m29838a(Context context) {
        C23513b c23513b;
        C23514c c23514c = f78632b;
        synchronized (c23514c) {
            try {
                if (c23514c.f78633a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    c23514c.f78633a = new C23513b(context);
                }
                c23513b = c23514c.f78633a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c23513b;
    }
}
