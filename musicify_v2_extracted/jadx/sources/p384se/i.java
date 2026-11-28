package p384se;

import android.os.Process;
import android.os.WorkSource;
import com.apple.android.music.playback.util.PlayerConstants;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Method f75685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Method f75686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Boolean f75687c;

    static {
        Method method;
        Method method2;
        Class cls = Integer.TYPE;
        Process.myUid();
        try {
            method = WorkSource.class.getMethod("add", cls);
        } catch (Exception unused) {
            method = null;
        }
        f75685a = method;
        try {
            method2 = WorkSource.class.getMethod("add", cls, String.class);
        } catch (Exception unused2) {
            method2 = null;
        }
        f75686b = method2;
        try {
            WorkSource.class.getMethod(PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, new Class[0]);
        } catch (Exception unused3) {
        }
        try {
            WorkSource.class.getMethod("get", cls);
        } catch (Exception unused4) {
        }
        try {
            WorkSource.class.getMethod("getName", cls);
        } catch (Exception unused5) {
        }
        try {
            WorkSource.class.getMethod("createWorkChain", new Class[0]);
        } catch (Exception unused6) {
        }
        try {
            Class.forName("android.os.WorkSource$WorkChain").getMethod("addNode", cls, String.class);
        } catch (Exception unused7) {
        }
        try {
            WorkSource.class.getMethod("isEmpty", new Class[0]).setAccessible(true);
        } catch (Exception unused8) {
        }
        f75687c = null;
    }
}
