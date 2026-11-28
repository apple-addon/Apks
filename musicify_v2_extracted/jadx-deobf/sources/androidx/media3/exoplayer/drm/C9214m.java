package androidx.media3.exoplayer.drm;

import android.os.Build;

/* JADX INFO: renamed from: androidx.media3.exoplayer.drm.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9214m {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f32424a = 0;

    /* JADX INFO: renamed from: a */
    public static boolean m12993a(Throwable th2) {
        return Build.VERSION.SDK_INT == 34 && (th2 instanceof NoSuchMethodError) && th2.getMessage() != null && th2.getMessage().contains("Landroid/media/NotProvisionedException;.<init>(");
    }

    /* JADX INFO: renamed from: b */
    public static boolean m12994b(Throwable th2) {
        return Build.VERSION.SDK_INT == 34 && (th2 instanceof NoSuchMethodError) && th2.getMessage() != null && th2.getMessage().contains("Landroid/media/ResourceBusyException;.<init>(");
    }
}
