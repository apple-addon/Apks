package p843r2;

import android.content.Context;
import android.os.UserManager;

/* JADX INFO: renamed from: r2.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C22908i {
    /* JADX INFO: renamed from: a */
    public static boolean m29234a(Context context) {
        return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
    }
}
