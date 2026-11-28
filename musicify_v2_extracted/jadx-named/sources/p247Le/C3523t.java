package p247Le;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: Le.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3523t implements Parcelable.Creator<C3522s> {
    @Override // android.os.Parcelable.Creator
    public final C3522s createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        int iM28001q = 1;
        C3520q c3520q = null;
        IBinder iBinderM28000p = null;
        PendingIntent pendingIntent = null;
        IBinder iBinderM28000p2 = null;
        IBinder iBinderM28000p3 = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    iM28001q = C21207b.m28001q(parcel, i10);
                    break;
                case 2:
                    c3520q = (C3520q) C21207b.m27990f(parcel, i10, C3520q.CREATOR);
                    break;
                case 3:
                    iBinderM28000p = C21207b.m28000p(parcel, i10);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) C21207b.m27990f(parcel, i10, PendingIntent.CREATOR);
                    break;
                case 5:
                    iBinderM28000p2 = C21207b.m28000p(parcel, i10);
                    break;
                case 6:
                    iBinderM28000p3 = C21207b.m28000p(parcel, i10);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C3522s(iM28001q, c3520q, iBinderM28000p, pendingIntent, iBinderM28000p2, iBinderM28000p3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ C3522s[] newArray(int i10) {
        return new C3522s[i10];
    }
}
