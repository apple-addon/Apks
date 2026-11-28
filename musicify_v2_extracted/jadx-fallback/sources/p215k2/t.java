package p215k2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.CharSequence f61830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.core.graphics.drawable.IconCompat f61831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f61832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f61833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f61834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f61835f;

    public static p215k2.t a(android.os.Bundle r6) {
            java.lang.String r0 = "icon"
            android.os.Bundle r0 = r6.getBundle(r0)
            java.lang.String r1 = "name"
            java.lang.CharSequence r1 = r6.getCharSequence(r1)
            if (r0 == 0) goto L13
            androidx.core.graphics.drawable.IconCompat r0 = androidx.core.graphics.drawable.IconCompat.a(r0)
            goto L14
        L13:
            r0 = 0
        L14:
            java.lang.String r2 = "uri"
            java.lang.String r2 = r6.getString(r2)
            java.lang.String r3 = "key"
            java.lang.String r3 = r6.getString(r3)
            java.lang.String r4 = "isBot"
            boolean r4 = r6.getBoolean(r4)
            java.lang.String r5 = "isImportant"
            boolean r6 = r6.getBoolean(r5)
            k2.t r5 = new k2.t
            r5.<init>()
            r5.f61830a = r1
            r5.f61831b = r0
            r5.f61832c = r2
            r5.f61833d = r3
            r5.f61834e = r4
            r5.f61835f = r6
            return r5
    }

    public final android.os.Bundle b() {
            r3 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "name"
            java.lang.CharSequence r2 = r3.f61830a
            r0.putCharSequence(r1, r2)
            androidx.core.graphics.drawable.IconCompat r1 = r3.f61831b
            if (r1 == 0) goto L15
            android.os.Bundle r1 = r1.h()
            goto L16
        L15:
            r1 = 0
        L16:
            java.lang.String r2 = "icon"
            r0.putBundle(r2, r1)
            java.lang.String r1 = "uri"
            java.lang.String r2 = r3.f61832c
            r0.putString(r1, r2)
            java.lang.String r1 = "key"
            java.lang.String r2 = r3.f61833d
            r0.putString(r1, r2)
            java.lang.String r1 = "isBot"
            boolean r2 = r3.f61834e
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "isImportant"
            boolean r3 = r3.f61835f
            r0.putBoolean(r1, r3)
            return r0
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof p215k2.t
            if (r1 != 0) goto L9
            return r0
        L9:
            k2.t r4 = (p215k2.t) r4
            java.lang.String r1 = r3.f61833d
            java.lang.String r2 = r4.f61833d
            if (r1 != 0) goto L57
            if (r2 == 0) goto L14
            goto L57
        L14:
            java.lang.CharSequence r1 = r3.f61830a
            java.lang.String r1 = java.util.Objects.toString(r1)
            java.lang.CharSequence r2 = r4.f61830a
            java.lang.String r2 = java.util.Objects.toString(r2)
            boolean r1 = java.util.Objects.equals(r1, r2)
            if (r1 == 0) goto L56
            java.lang.String r1 = r3.f61832c
            java.lang.String r2 = r4.f61832c
            boolean r1 = java.util.Objects.equals(r1, r2)
            if (r1 == 0) goto L56
            boolean r1 = r3.f61834e
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            boolean r2 = r4.f61834e
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L56
            boolean r3 = r3.f61835f
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            boolean r4 = r4.f61835f
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L56
            r3 = 1
            return r3
        L56:
            return r0
        L57:
            boolean r3 = java.util.Objects.equals(r1, r2)
            return r3
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f61833d
            if (r0 == 0) goto L9
            int r3 = r0.hashCode()
            return r3
        L9:
            boolean r0 = r3.f61834e
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r1 = r3.f61835f
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.CharSequence r2 = r3.f61830a
            java.lang.String r3 = r3.f61832c
            java.lang.Object[] r3 = new java.lang.Object[]{r2, r3, r0, r1}
            int r3 = java.util.Objects.hash(r3)
            return r3
    }
}
