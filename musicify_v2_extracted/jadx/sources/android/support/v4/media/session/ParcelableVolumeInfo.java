package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new a();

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
    public class a implements Parcelable.Creator<ParcelableVolumeInfo> {
        @Override // android.os.Parcelable.Creator
        public final ParcelableVolumeInfo createFromParcel(Parcel parcel) {
            ParcelableVolumeInfo parcelableVolumeInfo = new ParcelableVolumeInfo();
            parcelableVolumeInfo.f29246a = parcel.readInt();
            parcelableVolumeInfo.f29248c = parcel.readInt();
            parcelableVolumeInfo.f29249d = parcel.readInt();
            parcelableVolumeInfo.f29250e = parcel.readInt();
            parcelableVolumeInfo.f29247b = parcel.readInt();
            return parcelableVolumeInfo;
        }

        @Override // android.os.Parcelable.Creator
        public final ParcelableVolumeInfo[] newArray(int i10) {
            return new ParcelableVolumeInfo[i10];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f29246a);
        parcel.writeInt(this.f29248c);
        parcel.writeInt(this.f29249d);
        parcel.writeInt(this.f29250e);
        parcel.writeInt(this.f29247b);
    }
}
