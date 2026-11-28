package p329Pe;

import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.gms.location.LocationAvailability;
import p799oe.C21207b;

/* JADX INFO: renamed from: Pe.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4637u implements Parcelable.Creator<LocationAvailability> {
    @Override // android.os.Parcelable.Creator
    public final LocationAvailability createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        int iM28001q = ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
        long jM28003s = 0;
        C4641y[] c4641yArr = null;
        int iM28001q2 = 1;
        int iM28001q3 = 1;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iM28001q2 = C21207b.m28001q(parcel, i10);
            } else if (c10 == 2) {
                iM28001q3 = C21207b.m28001q(parcel, i10);
            } else if (c10 == 3) {
                jM28003s = C21207b.m28003s(parcel, i10);
            } else if (c10 == 4) {
                iM28001q = C21207b.m28001q(parcel, i10);
            } else if (c10 != 5) {
                C21207b.m28005u(parcel, i10);
            } else {
                c4641yArr = (C4641y[]) C21207b.m27993i(parcel, i10, C4641y.CREATOR);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        LocationAvailability locationAvailability = new LocationAvailability();
        locationAvailability.f55636d = iM28001q;
        locationAvailability.f55633a = iM28001q2;
        locationAvailability.f55634b = iM28001q3;
        locationAvailability.f55635c = jM28003s;
        locationAvailability.f55637e = c4641yArr;
        return locationAvailability;
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationAvailability[] newArray(int i10) {
        return new LocationAvailability[i10];
    }
}
