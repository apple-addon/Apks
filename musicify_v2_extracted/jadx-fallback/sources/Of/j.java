package Of;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.HashMap f15065a = null;

    static {
            java.util.HashSet r0 = new java.util.HashSet
            java.lang.String r1 = "native"
            java.lang.String r2 = "unity"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            java.util.List r1 = java.util.Arrays.asList(r1)
            r0.<init>(r1)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            Of.j.f15065a = r0
            int r0 = android.os.Process.myUid()
            int r1 = android.os.Process.myPid()
            java.lang.String r2 = "UID: ["
            java.lang.String r3 = "]  PID: ["
            java.lang.String r4 = "] "
            java.lang.String r0 = B3.b.a(r2, r0, r3, r1, r4)
            java.lang.String r1 = "PlayCoreVersion"
            r0.concat(r1)
            return
    }

    public static android.os.Bundle a() {
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.Class<Of.j> r1 = Of.j.class
            monitor-enter(r1)
            java.util.HashMap r2 = Of.j.f15065a     // Catch: java.lang.Throwable -> L5a
            java.lang.String r3 = "java"
            r4 = 11004(0x2afc, float:1.542E-41)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L5a
            r2.put(r3, r4)     // Catch: java.lang.Throwable -> L5a
            monitor-exit(r1)
            java.lang.String r1 = "playcore_version_code"
            java.lang.String r3 = "java"
            java.lang.Object r3 = r2.get(r3)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r0.putInt(r1, r3)
            java.lang.String r1 = "native"
            boolean r1 = r2.containsKey(r1)
            if (r1 == 0) goto L40
            java.lang.String r1 = "playcore_native_version"
            java.lang.String r3 = "native"
            java.lang.Object r3 = r2.get(r3)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r0.putInt(r1, r3)
        L40:
            java.lang.String r1 = "unity"
            boolean r1 = r2.containsKey(r1)
            if (r1 == 0) goto L59
            java.lang.String r1 = "playcore_unity_version"
            java.lang.String r3 = "unity"
            java.lang.Object r2 = r2.get(r3)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r0.putInt(r1, r2)
        L59:
            return r0
        L5a:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5a
            throw r0
    }
}
