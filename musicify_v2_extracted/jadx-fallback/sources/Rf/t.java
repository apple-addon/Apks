package Rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f18292a = 0;

    static {
            java.lang.Class<Rf.t> r0 = Rf.t.class
            r0.getClassLoader()
            return
    }

    public t() {
            r0 = this;
            r0.<init>()
            return
    }

    public static android.os.Parcelable a(android.os.Parcel r2) {
            android.os.Parcelable$Creator r0 = android.os.Bundle.CREATOR
            int r1 = r2.readInt()
            if (r1 != 0) goto La
            r2 = 0
            return r2
        La:
            java.lang.Object r2 = r0.createFromParcel(r2)
            android.os.Parcelable r2 = (android.os.Parcelable) r2
            return r2
    }

    public static void b(android.os.Parcel r2) {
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
