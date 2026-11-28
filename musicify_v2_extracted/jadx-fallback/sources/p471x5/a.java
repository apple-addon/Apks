package p471x5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public a() {
            r0 = this;
            r0.<init>()
            return
    }

    public static p471x5.d a(android.os.Bundle r1) {
            java.lang.String r0 = "android.support.v4.media.session.SESSION_TOKEN2"
            android.os.Parcelable r1 = r1.getParcelable(r0)     // Catch: java.lang.RuntimeException -> L2b
            android.os.Bundle r1 = (android.os.Bundle) r1     // Catch: java.lang.RuntimeException -> L2b
            if (r1 != 0) goto Lb
            goto L2b
        Lb:
            java.lang.Class<x5.a> r0 = p471x5.a.class
            java.lang.ClassLoader r0 = r0.getClassLoader()     // Catch: java.lang.RuntimeException -> L2b
            r1.setClassLoader(r0)     // Catch: java.lang.RuntimeException -> L2b
            java.lang.String r0 = "a"
            android.os.Parcelable r1 = r1.getParcelable(r0)     // Catch: java.lang.RuntimeException -> L2b
            boolean r0 = r1 instanceof androidx.versionedparcelable.ParcelImpl     // Catch: java.lang.RuntimeException -> L2b
            if (r0 == 0) goto L23
            androidx.versionedparcelable.ParcelImpl r1 = (androidx.versionedparcelable.ParcelImpl) r1     // Catch: java.lang.RuntimeException -> L2b
            x5.d r1 = r1.f33887a     // Catch: java.lang.RuntimeException -> L2b
            return r1
        L23:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch: java.lang.RuntimeException -> L2b
            java.lang.String r0 = "Invalid parcel"
            r1.<init>(r0)     // Catch: java.lang.RuntimeException -> L2b
            throw r1     // Catch: java.lang.RuntimeException -> L2b
        L2b:
            r1 = 0
            return r1
    }

    public static void b(android.os.Bundle r2, p471x5.d r3) {
            if (r3 != 0) goto L3
            return
        L3:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            androidx.versionedparcelable.ParcelImpl r1 = new androidx.versionedparcelable.ParcelImpl
            r1.<init>(r3)
            java.lang.String r3 = "a"
            r0.putParcelable(r3, r1)
            java.lang.String r3 = "android.support.v4.media.session.SESSION_TOKEN2"
            r2.putParcelable(r3, r0)
            return
    }
}
