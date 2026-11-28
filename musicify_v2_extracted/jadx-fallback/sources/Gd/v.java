package Gd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@com.google.auto.value.AutoValue
public abstract class v {
    public v() {
            r0 = this;
            r0.<init>()
            return
    }

    public static Gd.l a(java.io.BufferedReader r3) throws java.io.IOException {
            android.util.JsonReader r0 = new android.util.JsonReader
            r0.<init>(r3)
            r0.beginObject()     // Catch: java.lang.Throwable -> L33
        L8:
            boolean r3 = r0.hasNext()     // Catch: java.lang.Throwable -> L33
            if (r3 == 0) goto L46
            java.lang.String r3 = r0.nextName()     // Catch: java.lang.Throwable -> L33
            java.lang.String r1 = "nextRequestWaitMillis"
            boolean r3 = r3.equals(r1)     // Catch: java.lang.Throwable -> L33
            if (r3 == 0) goto L42
            android.util.JsonToken r3 = r0.peek()     // Catch: java.lang.Throwable -> L33
            android.util.JsonToken r1 = android.util.JsonToken.STRING     // Catch: java.lang.Throwable -> L33
            if (r3 != r1) goto L35
            java.lang.String r3 = r0.nextString()     // Catch: java.lang.Throwable -> L33
            long r1 = java.lang.Long.parseLong(r3)     // Catch: java.lang.Throwable -> L33
            Gd.l r3 = new Gd.l     // Catch: java.lang.Throwable -> L33
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L33
            r0.close()
            return r3
        L33:
            r3 = move-exception
            goto L4e
        L35:
            long r1 = r0.nextLong()     // Catch: java.lang.Throwable -> L33
            Gd.l r3 = new Gd.l     // Catch: java.lang.Throwable -> L33
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L33
            r0.close()
            return r3
        L42:
            r0.skipValue()     // Catch: java.lang.Throwable -> L33
            goto L8
        L46:
            java.io.IOException r3 = new java.io.IOException     // Catch: java.lang.Throwable -> L33
            java.lang.String r1 = "Response is missing nextRequestWaitMillis field."
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L33
            throw r3     // Catch: java.lang.Throwable -> L33
        L4e:
            r0.close()
            throw r3
    }

    public abstract long b();
}
