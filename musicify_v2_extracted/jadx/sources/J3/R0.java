package J3;

import android.media.metrics.LogSessionId;
import android.os.Build;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class R0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final R0 f7944c = new R0("");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final R0 f7945d = new R0("preload");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f7947b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public LogSessionId f7948a;
    }

    public R0(String str) {
        a aVar;
        this.f7946a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            aVar = new a();
            aVar.f7948a = LogSessionId.LOG_SESSION_ID_NONE;
        } else {
            aVar = null;
        }
        this.f7947b = aVar;
    }

    public final synchronized LogSessionId a() {
        a aVar;
        aVar = this.f7947b;
        aVar.getClass();
        return aVar.f7948a;
    }
}
