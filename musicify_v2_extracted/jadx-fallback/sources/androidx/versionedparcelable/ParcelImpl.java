package androidx.versionedparcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"BanParcelableUsage"})
public class ParcelImpl implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<androidx.versionedparcelable.ParcelImpl> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p471x5.d f33887a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements android.os.Parcelable.Creator<androidx.versionedparcelable.ParcelImpl> {
        @Override // android.os.Parcelable.Creator
        public final androidx.versionedparcelable.ParcelImpl createFromParcel(android.os.Parcel r1) {
                r0 = this;
                androidx.versionedparcelable.ParcelImpl r0 = new androidx.versionedparcelable.ParcelImpl
                r0.<init>(r1)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final androidx.versionedparcelable.ParcelImpl[] newArray(int r1) {
                r0 = this;
                androidx.versionedparcelable.ParcelImpl[] r0 = new androidx.versionedparcelable.ParcelImpl[r1]
                return r0
        }
    }

    static {
            androidx.versionedparcelable.ParcelImpl$a r0 = new androidx.versionedparcelable.ParcelImpl$a
            r0.<init>()
            androidx.versionedparcelable.ParcelImpl.CREATOR = r0
            return
    }

    public ParcelImpl(android.os.Parcel r2) {
            r1 = this;
            r1.<init>()
            x5.c r0 = new x5.c
            r0.<init>(r2)
            x5.d r2 = r0.m()
            r1.f33887a = r2
            return
    }

    public ParcelImpl(p471x5.d r1) {
            r0 = this;
            r0.<init>()
            r0.f33887a = r1
            return
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            x5.c r2 = new x5.c
            r2.<init>(r1)
            x5.d r0 = r0.f33887a
            r2.v(r0)
            return
    }
}
