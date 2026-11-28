package p151H0;

import android.os.Looper;

/* JADX INFO: renamed from: H0.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1863s {

    /* JADX INFO: renamed from: a */
    public static final long f6017a;

    static {
        long id2;
        try {
            id2 = Looper.getMainLooper().getThread().getId();
        } catch (Exception unused) {
            id2 = -1;
        }
        f6017a = id2;
    }
}
