package K4;

/* JADX INFO: renamed from: K4.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1623c {
    public static <T extends android.os.Parcelable, U extends android.os.Parcelable> T a(U r2, android.os.Parcelable.Creator<T> r3) {
            if (r2 != 0) goto L4
            r2 = 0
            return r2
        L4:
            android.os.Parcel r0 = android.os.Parcel.obtain()
            r1 = 0
            r2.writeToParcel(r0, r1)     // Catch: java.lang.Throwable -> L19
            r0.setDataPosition(r1)     // Catch: java.lang.Throwable -> L19
            java.lang.Object r2 = r3.createFromParcel(r0)     // Catch: java.lang.Throwable -> L19
            android.os.Parcelable r2 = (android.os.Parcelable) r2     // Catch: java.lang.Throwable -> L19
            r0.recycle()
            return r2
        L19:
            r2 = move-exception
            r0.recycle()
            throw r2
    }

    public static <T extends android.os.Parcelable, U extends android.os.Parcelable> java.util.ArrayList<T> b(java.util.List<U> r3, android.os.Parcelable.Creator<T> r4) {
            if (r3 != 0) goto L4
            r3 = 0
            return r3
        L4:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
        La:
            int r2 = r3.size()
            if (r1 >= r2) goto L20
            java.lang.Object r2 = r3.get(r1)
            android.os.Parcelable r2 = (android.os.Parcelable) r2
            android.os.Parcelable r2 = a(r2, r4)
            r0.add(r2)
            int r1 = r1 + 1
            goto La
        L20:
            return r0
    }
}
