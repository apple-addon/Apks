package android.support.v4.media.session;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"BanParcelableUsage"})
public class ParcelableVolumeInfo implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<android.support.v4.media.session.ParcelableVolumeInfo> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f29250e;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.os.Parcelable.Creator<android.support.v4.media.session.ParcelableVolumeInfo> {
        @Override // android.os.Parcelable.Creator
        public final android.support.v4.media.session.ParcelableVolumeInfo createFromParcel(android.os.Parcel r2) {
                r1 = this;
                android.support.v4.media.session.ParcelableVolumeInfo r1 = new android.support.v4.media.session.ParcelableVolumeInfo
                r1.<init>()
                int r0 = r2.readInt()
                r1.f29246a = r0
                int r0 = r2.readInt()
                r1.f29248c = r0
                int r0 = r2.readInt()
                r1.f29249d = r0
                int r0 = r2.readInt()
                r1.f29250e = r0
                int r2 = r2.readInt()
                r1.f29247b = r2
                return r1
        }

        @Override // android.os.Parcelable.Creator
        public final android.support.v4.media.session.ParcelableVolumeInfo[] newArray(int r1) {
                r0 = this;
                android.support.v4.media.session.ParcelableVolumeInfo[] r0 = new android.support.v4.media.session.ParcelableVolumeInfo[r1]
                return r0
        }
    }

    static {
            android.support.v4.media.session.ParcelableVolumeInfo$a r0 = new android.support.v4.media.session.ParcelableVolumeInfo$a
            r0.<init>()
            android.support.v4.media.session.ParcelableVolumeInfo.CREATOR = r0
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
            int r2 = r0.f29246a
            r1.writeInt(r2)
            int r2 = r0.f29248c
            r1.writeInt(r2)
            int r2 = r0.f29249d
            r1.writeInt(r2)
            int r2 = r0.f29250e
            r1.writeInt(r2)
            int r0 = r0.f29247b
            r1.writeInt(r0)
            return
    }
}
