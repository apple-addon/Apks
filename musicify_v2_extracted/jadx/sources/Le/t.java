package Le;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t implements Parcelable.Creator<s> {
    @Override // android.os.Parcelable.Creator
    public final s createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        int iQ = 1;
        q qVar = null;
        IBinder iBinderP = null;
        PendingIntent pendingIntent = null;
        IBinder iBinderP2 = null;
        IBinder iBinderP3 = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    iQ = p304oe.b.q(parcel, i10);
                    break;
                case 2:
                    qVar = (q) p304oe.b.f(parcel, i10, q.CREATOR);
                    break;
                case 3:
                    iBinderP = p304oe.b.p(parcel, i10);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) p304oe.b.f(parcel, i10, PendingIntent.CREATOR);
                    break;
                case 5:
                    iBinderP2 = p304oe.b.p(parcel, i10);
                    break;
                case 6:
                    iBinderP3 = p304oe.b.p(parcel, i10);
                    break;
                default:
                    p304oe.b.u(parcel, i10);
                    break;
            }
        }
        p304oe.b.k(parcel, iV);
        return new s(iQ, qVar, iBinderP, pendingIntent, iBinderP2, iBinderP3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ s[] newArray(int i10) {
        return new s[i10];
    }
}
