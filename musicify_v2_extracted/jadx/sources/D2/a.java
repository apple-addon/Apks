package D2;

import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.google.android.exoplayer2.util.Log;
import java.util.Set;
import kotlin.jvm.internal.l;
import p042bi.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set<Integer> f2539a = n.q0(new Integer[]{7, 20});

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f2540b = 1;

    /* JADX INFO: renamed from: D2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0025a {
        public static void a(ResultReceiver resultReceiver, String str, String errMsg) {
            l.g(resultReceiver, "<this>");
            l.g(errMsg, "errMsg");
            Bundle bundle = new Bundle();
            bundle.putBoolean("FAILURE_RESPONSE", true);
            bundle.putString("EXCEPTION_TYPE", str);
            bundle.putString("EXCEPTION_MESSAGE", errMsg);
            resultReceiver.send(Log.LOG_LEVEL_OFF, bundle);
        }

        public static void b(ResultReceiver resultReceiver, int i10, int i11, Intent intent) {
            l.g(resultReceiver, "<this>");
            Bundle bundle = new Bundle();
            bundle.putBoolean("FAILURE_RESPONSE", false);
            bundle.putInt("ACTIVITY_REQUEST_CODE", i10);
            bundle.putParcelable("RESULT_DATA", intent);
            resultReceiver.send(i11, bundle);
        }
    }
}
