package p247Le;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import java.util.List;
import ne.C20836c;
import p799oe.C21207b;

/* JADX INFO: renamed from: Le.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3521r implements Parcelable.Creator<C3520q> {
    @Override // android.os.Parcelable.Creator
    public final C3520q createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        List<C20836c> listM27994j = C3520q.f11838x;
        LocationRequest locationRequest = null;
        String strM27991g = null;
        String strM27991g2 = null;
        String strM27991g3 = null;
        boolean zM27996l = false;
        boolean zM27996l2 = false;
        boolean zM27996l3 = false;
        boolean zM27996l4 = false;
        boolean zM27996l5 = false;
        long jM28003s = Long.MAX_VALUE;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 != 1) {
                switch (c10) {
                    case 5:
                        listM27994j = C21207b.m27994j(parcel, i10, C20836c.CREATOR);
                        break;
                    case 6:
                        strM27991g = C21207b.m27991g(parcel, i10);
                        break;
                    case 7:
                        zM27996l = C21207b.m27996l(parcel, i10);
                        break;
                    case '\b':
                        zM27996l2 = C21207b.m27996l(parcel, i10);
                        break;
                    case '\t':
                        zM27996l3 = C21207b.m27996l(parcel, i10);
                        break;
                    case '\n':
                        strM27991g2 = C21207b.m27991g(parcel, i10);
                        break;
                    case 11:
                        zM27996l4 = C21207b.m27996l(parcel, i10);
                        break;
                    case '\f':
                        zM27996l5 = C21207b.m27996l(parcel, i10);
                        break;
                    case '\r':
                        strM27991g3 = C21207b.m27991g(parcel, i10);
                        break;
                    case 14:
                        jM28003s = C21207b.m28003s(parcel, i10);
                        break;
                    default:
                        C21207b.m28005u(parcel, i10);
                        break;
                }
            } else {
                locationRequest = (LocationRequest) C21207b.m27990f(parcel, i10, LocationRequest.CREATOR);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C3520q(locationRequest, listM27994j, strM27991g, zM27996l, zM27996l2, zM27996l3, strM27991g2, zM27996l4, zM27996l5, strM27991g3, jM28003s);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ C3520q[] newArray(int i10) {
        return new C3520q[i10];
    }
}
