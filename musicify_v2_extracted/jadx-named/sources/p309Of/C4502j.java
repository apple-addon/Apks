package p309Of;

import android.os.Bundle;
import android.os.Process;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import p025B3.C0230b;

/* JADX INFO: renamed from: Of.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4502j {

    /* JADX INFO: renamed from: a */
    public static final HashMap f15254a;

    static {
        new HashSet(Arrays.asList("native", "unity"));
        f15254a = new HashMap();
        C0230b.m479a("UID: [", Process.myUid(), "]  PID: [", Process.myPid(), "] ").concat("PlayCoreVersion");
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m6828a() {
        HashMap map;
        Bundle bundle = new Bundle();
        synchronized (C4502j.class) {
            map = f15254a;
            map.put("java", 11004);
        }
        bundle.putInt("playcore_version_code", ((Integer) map.get("java")).intValue());
        if (map.containsKey("native")) {
            bundle.putInt("playcore_native_version", ((Integer) map.get("native")).intValue());
        }
        if (map.containsKey("unity")) {
            bundle.putInt("playcore_unity_version", ((Integer) map.get("unity")).intValue());
        }
        return bundle;
    }
}
