package p384se;

import android.app.Application;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f75682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f75683b;

    public static String a() {
        if (f75682a == null) {
            f75682a = Application.getProcessName();
        }
        return f75682a;
    }
}
