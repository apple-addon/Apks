package p352r2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static <T> T a(android.os.Bundle r0, java.lang.String r1, java.lang.Class<T> r2) {
                java.lang.Object r0 = r0.getParcelable(r1, r2)
                return r0
        }

        public static <T> java.util.ArrayList<T> b(android.os.Bundle r0, java.lang.String r1, java.lang.Class<? extends T> r2) {
                java.util.ArrayList r0 = r0.getParcelableArrayList(r1, r2)
                return r0
        }
    }

    public static <T> T a(android.os.Bundle r2, java.lang.String r3, java.lang.Class<T> r4) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto Lb
            java.lang.Object r2 = r2.b.a.a(r2, r3, r4)
            return r2
        Lb:
            android.os.Parcelable r2 = r2.getParcelable(r3)
            boolean r3 = r4.isInstance(r2)
            if (r3 == 0) goto L16
            return r2
        L16:
            r2 = 0
            return r2
    }
}
