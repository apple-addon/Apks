package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new C8582a();

    /* JADX INFO: renamed from: a */
    public int f29662a;

    /* JADX INFO: renamed from: b */
    public int f29663b;

    /* JADX INFO: renamed from: c */
    public int f29664c;

    /* JADX INFO: renamed from: d */
    public int f29665d;

    /* JADX INFO: renamed from: e */
    public int f29666e;

    /* JADX INFO: renamed from: android.support.v4.media.session.ParcelableVolumeInfo$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C8582a implements Parcelable.Creator<ParcelableVolumeInfo> {
        @Override // android.os.Parcelable.Creator
        public final ParcelableVolumeInfo createFromParcel(Parcel parcel) {
            ParcelableVolumeInfo parcelableVolumeInfo = new ParcelableVolumeInfo();
            parcelableVolumeInfo.f29662a = parcel.readInt();
            parcelableVolumeInfo.f29664c = parcel.readInt();
            parcelableVolumeInfo.f29665d = parcel.readInt();
            parcelableVolumeInfo.f29666e = parcel.readInt();
            parcelableVolumeInfo.f29663b = parcel.readInt();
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
        parcel.writeInt(this.f29662a);
        parcel.writeInt(this.f29664c);
        parcel.writeInt(this.f29665d);
        parcel.writeInt(this.f29666e);
        parcel.writeInt(this.f29663b);
    }
}
