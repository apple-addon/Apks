package ne;

import android.content.Context;
import android.os.HandlerThread;

/* JADX INFO: renamed from: ne.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC20846h {

    /* JADX INFO: renamed from: a */
    public static final Object f67675a = new Object();

    /* JADX INFO: renamed from: b */
    public static C20843f0 f67676b;

    /* JADX INFO: renamed from: c */
    public static HandlerThread f67677c;

    /* JADX INFO: renamed from: a */
    public static C20843f0 m27416a(Context context) {
        synchronized (f67675a) {
            try {
                if (f67676b == null) {
                    f67676b = new C20843f0(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f67676b;
    }
}
