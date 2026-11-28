package C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public a() {
            r0 = this;
            r0.<init>()
            return
    }

    public static int a() {
            java.lang.String r0 = "Unrecognized Car API level: "
            java.lang.Class<C.a> r1 = C.a.class
            java.lang.ClassLoader r1 = r1.getClassLoader()
            java.util.Objects.requireNonNull(r1)
            java.lang.String r2 = "car-app-api.level"
            java.io.InputStream r1 = r1.getResourceAsStream(r2)
            if (r1 == 0) goto L46
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.io.IOException -> L3e
            r2.<init>(r1)     // Catch: java.io.IOException -> L3e
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.io.IOException -> L3e
            r1.<init>(r2)     // Catch: java.io.IOException -> L3e
            java.lang.String r1 = r1.readLine()     // Catch: java.io.IOException -> L3e
            int r2 = java.lang.Integer.parseInt(r1)     // Catch: java.io.IOException -> L3e
            r3 = 1
            if (r2 < r3) goto L2c
            r3 = 7
            if (r2 > r3) goto L2c
            return r2
        L2c:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.io.IOException -> L3e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L3e
            r3.<init>(r0)     // Catch: java.io.IOException -> L3e
            r3.append(r1)     // Catch: java.io.IOException -> L3e
            java.lang.String r0 = r3.toString()     // Catch: java.io.IOException -> L3e
            r2.<init>(r0)     // Catch: java.io.IOException -> L3e
            throw r2     // Catch: java.io.IOException -> L3e
        L3e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Unable to read Car API level file"
            r0.<init>(r1)
            throw r0
        L46:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Car API level file car-app-api.level not found"
            r0.<init>(r1)
            throw r0
    }
}
