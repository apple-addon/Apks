package p068D2;

import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import bi.C10075n;
import com.google.android.exoplayer2.util.Log;
import java.util.Set;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: D2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0772a {

    /* JADX INFO: renamed from: a */
    public static final Set<Integer> f2538a = C10075n.m14383q0(new Integer[]{7, 20});

    /* JADX INFO: renamed from: b */
    public static final int f2539b = 1;

    /* JADX INFO: renamed from: D2.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static void m1403a(ResultReceiver resultReceiver, String str, String errMsg) {
            C19981l.m26525g(resultReceiver, "<this>");
            C19981l.m26525g(errMsg, "errMsg");
            Bundle bundle = new Bundle();
            bundle.putBoolean("FAILURE_RESPONSE", true);
            bundle.putString("EXCEPTION_TYPE", str);
            bundle.putString("EXCEPTION_MESSAGE", errMsg);
            resultReceiver.send(Log.LOG_LEVEL_OFF, bundle);
        }

        /* JADX INFO: renamed from: b */
        public static void m1404b(ResultReceiver resultReceiver, int i10, int i11, Intent intent) {
            C19981l.m26525g(resultReceiver, "<this>");
            Bundle bundle = new Bundle();
            bundle.putBoolean("FAILURE_RESPONSE", false);
            bundle.putInt("ACTIVITY_REQUEST_CODE", i10);
            bundle.putParcelable("RESULT_DATA", intent);
            resultReceiver.send(i11, bundle);
        }
    }
}
