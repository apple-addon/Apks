package p195J3;

import android.media.metrics.LogSessionId;
import android.os.Build;

/* JADX INFO: renamed from: J3.R0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2478R0 {

    /* JADX INFO: renamed from: c */
    public static final C2478R0 f8035c = new C2478R0("");

    /* JADX INFO: renamed from: d */
    public static final C2478R0 f8036d = new C2478R0("preload");

    /* JADX INFO: renamed from: a */
    public final String f8037a;

    /* JADX INFO: renamed from: b */
    public final a f8038b;

    /* JADX INFO: renamed from: J3.R0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public LogSessionId f8039a;
    }

    public C2478R0(String str) {
        a aVar;
        this.f8037a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            aVar = new a();
            aVar.f8039a = LogSessionId.LOG_SESSION_ID_NONE;
        } else {
            aVar = null;
        }
        this.f8038b = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized LogSessionId m3951a() {
        a aVar;
        aVar = this.f8038b;
        aVar.getClass();
        return aVar.f8039a;
    }
}
