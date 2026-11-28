package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.ClassLoader f53608a = null;

    static {
            java.lang.Class<com.google.android.gms.internal.measurement.U> r0 = com.google.android.gms.internal.measurement.U.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            com.google.android.gms.internal.measurement.U.f53608a = r0
            return
    }

    public U() {
            r0 = this;
            r0.<init>()
            return
    }

    public static <T extends android.os.Parcelable> T a(android.os.Parcel r1, android.os.Parcelable.Creator<T> r2) {
            int r0 = r1.readInt()
            if (r0 != 0) goto L8
            r1 = 0
            return r1
        L8:
            java.lang.Object r1 = r2.createFromParcel(r1)
            android.os.Parcelable r1 = (android.os.Parcelable) r1
            return r1
    }

    public static void b(android.os.Parcel r0, android.os.IInterface r1) {
            if (r1 != 0) goto L7
            r1 = 0
            r0.writeStrongBinder(r1)
            return
        L7:
            android.os.IBinder r1 = r1.asBinder()
            r0.writeStrongBinder(r1)
            return
    }

    public static void c(android.os.Parcel r2, android.os.Parcelable r3) {
            r0 = 0
            if (r3 != 0) goto L7
            r2.writeInt(r0)
            return
        L7:
            r1 = 1
            r2.writeInt(r1)
            r3.writeToParcel(r2, r0)
            return
    }

    public static void d(android.os.Parcel r2) {
            int r2 = r2.dataAvail()
            if (r2 > 0) goto L7
            return
        L7:
            android.os.BadParcelableException r0 = new android.os.BadParcelableException
            java.lang.String r1 = "Parcel data not fully consumed, unread size: "
            java.lang.String r2 = F9.c.a(r2, r1)
            r0.<init>(r2)
            throw r0
    }
}
