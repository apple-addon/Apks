package android.support.v4.media;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"BanParcelableUsage"})
public class MediaBrowserCompat$MediaItem implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<android.support.v4.media.MediaBrowserCompat$MediaItem> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.support.v4.media.MediaDescriptionCompat f29185b;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.os.Parcelable.Creator<android.support.v4.media.MediaBrowserCompat$MediaItem> {
        @Override // android.os.Parcelable.Creator
        public final android.support.v4.media.MediaBrowserCompat$MediaItem createFromParcel(android.os.Parcel r1) {
                r0 = this;
                android.support.v4.media.MediaBrowserCompat$MediaItem r0 = new android.support.v4.media.MediaBrowserCompat$MediaItem
                r0.<init>(r1)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final android.support.v4.media.MediaBrowserCompat$MediaItem[] newArray(int r1) {
                r0 = this;
                android.support.v4.media.MediaBrowserCompat$MediaItem[] r0 = new android.support.v4.media.MediaBrowserCompat$MediaItem[r1]
                return r0
        }
    }

    static {
            android.support.v4.media.MediaBrowserCompat$MediaItem$a r0 = new android.support.v4.media.MediaBrowserCompat$MediaItem$a
            r0.<init>()
            android.support.v4.media.MediaBrowserCompat$MediaItem.CREATOR = r0
            return
    }

    public MediaBrowserCompat$MediaItem(android.os.Parcel r2) {
            r1 = this;
            r1.<init>()
            int r0 = r2.readInt()
            r1.f29184a = r0
            android.os.Parcelable$Creator<android.support.v4.media.MediaDescriptionCompat> r0 = android.support.v4.media.MediaDescriptionCompat.CREATOR
            java.lang.Object r2 = r0.createFromParcel(r2)
            android.support.v4.media.MediaDescriptionCompat r2 = (android.support.v4.media.MediaDescriptionCompat) r2
            r1.f29185b = r2
            return
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MediaItem{mFlags="
            r0.<init>(r1)
            int r1 = r2.f29184a
            r0.append(r1)
            java.lang.String r1 = ", mDescription="
            r0.append(r1)
            android.support.v4.media.MediaDescriptionCompat r2 = r2.f29185b
            r0.append(r2)
            r2 = 125(0x7d, float:1.75E-43)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r2, int r3) {
            r1 = this;
            int r0 = r1.f29184a
            r2.writeInt(r0)
            android.support.v4.media.MediaDescriptionCompat r1 = r1.f29185b
            r1.writeToParcel(r2, r3)
            return
    }
}
