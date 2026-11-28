package se;

import android.app.Application;

/* JADX INFO: renamed from: se.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23192f {

    /* JADX INFO: renamed from: a */
    public static String f77416a;

    /* JADX INFO: renamed from: b */
    public static Boolean f77417b;

    /* JADX INFO: renamed from: a */
    public static String m29490a() {
        if (f77416a == null) {
            f77416a = Application.getProcessName();
        }
        return f77416a;
    }
}
