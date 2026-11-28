package p127fg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.SharedPreferences f58153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f58154b;

    public d(android.content.Context r2, java.lang.String r3) throws java.io.IOException {
            r1 = this;
            r1.<init>()
            r1.f58154b = r3
            android.content.Context r2 = r2.getApplicationContext()
            r3 = 0
            java.lang.String r0 = "storeapi_encrypted_keystore"
            android.content.SharedPreferences r2 = r2.getSharedPreferences(r0, r3)
            r1.f58153a = r2
            return
    }

    public final byte[] a() throws java.io.IOException {
            r4 = this;
            java.lang.String r0 = r4.f58154b
            java.lang.String r1 = "can't read keyset; the pref value "
            android.content.SharedPreferences r4 = r4.f58153a     // Catch: java.lang.Throwable -> L29
            r2 = 0
            java.lang.String r4 = r4.getString(r0, r2)     // Catch: java.lang.Throwable -> L29
            if (r4 == 0) goto L12
            byte[] r4 = J2.a.e(r4)     // Catch: java.lang.Throwable -> L29
            return r4
        L12:
            java.io.FileNotFoundException r4 = new java.io.FileNotFoundException     // Catch: java.lang.Throwable -> L29
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L29
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L29
            r2.append(r0)     // Catch: java.lang.Throwable -> L29
            java.lang.String r3 = " does not exist"
            r2.append(r3)     // Catch: java.lang.Throwable -> L29
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L29
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L29
            throw r4     // Catch: java.lang.Throwable -> L29
        L29:
            java.io.CharConversionException r4 = new java.io.CharConversionException
            java.lang.String r2 = " is not a valid hex string"
            java.lang.String r0 = F9.j.c(r1, r0, r2)
            r4.<init>(r0)
            throw r4
    }
}
