package Le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f11720a = 0;

    static {
            java.lang.Class<Le.u> r0 = Le.u.class
            r0.getClassLoader()
            return
    }

    public u() {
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
}
