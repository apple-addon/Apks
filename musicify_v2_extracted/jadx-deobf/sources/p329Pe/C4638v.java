package p329Pe;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import p799oe.C21207b;

/* JADX INFO: renamed from: Pe.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4638v implements Parcelable.Creator<LocationRequest> {
    @Override // android.os.Parcelable.Creator
    public final LocationRequest createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        int iM28001q = 102;
        long jM28003s = 3600000;
        long jM28003s2 = 600000;
        boolean zM27996l = false;
        long jM28003s3 = 0;
        float fM27999o = 0.0f;
        int iM28001q2 = Integer.MAX_VALUE;
        long jM28003s4 = Long.MAX_VALUE;
        boolean zM27996l2 = false;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            boolean z10 = zM27996l2;
            switch ((char) i10) {
                case 1:
                    iM28001q = C21207b.m28001q(parcel, i10);
                    break;
                case 2:
                    jM28003s = C21207b.m28003s(parcel, i10);
                    break;
                case 3:
                    jM28003s2 = C21207b.m28003s(parcel, i10);
                    break;
                case 4:
                    zM27996l = C21207b.m27996l(parcel, i10);
                    break;
                case 5:
                    jM28003s4 = C21207b.m28003s(parcel, i10);
                    break;
                case 6:
                    iM28001q2 = C21207b.m28001q(parcel, i10);
                    break;
                case 7:
                    fM27999o = C21207b.m27999o(parcel, i10);
                    break;
                case '\b':
                    jM28003s3 = C21207b.m28003s(parcel, i10);
                    break;
                case '\t':
                    zM27996l2 = C21207b.m27996l(parcel, i10);
                    continue;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
            zM27996l2 = z10;
        }
        C21207b.m27995k(parcel, iM28006v);
        LocationRequest locationRequest = new LocationRequest();
        locationRequest.f55638a = iM28001q;
        locationRequest.f55639b = jM28003s;
        locationRequest.f55640c = jM28003s2;
        locationRequest.f55641d = zM27996l;
        locationRequest.f55642e = jM28003s4;
        locationRequest.f55643f = iM28001q2;
        locationRequest.f55644g = fM27999o;
        locationRequest.f55645h = jM28003s3;
        locationRequest.f55646j = zM27996l2;
        return locationRequest;
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationRequest[] newArray(int i10) {
        return new LocationRequest[i10];
    }
}
