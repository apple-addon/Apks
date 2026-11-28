package p082de;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C4369c0;
import p038be.C3122k;
import p265me.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class I extends com.google.android.gms.internal.cast.I implements J {
    @Override // com.google.android.gms.internal.cast.I
    public final boolean s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 == 1) {
            C3122k c3122k = (C3122k) C4369c0.a(parcel, C3122k.CREATOR);
            parcel.readInt();
            C4369c0.d(parcel);
            ((N) this).f56758f.getClass();
            a aVarA = C4924c.a(c3122k);
            parcel2.writeNoException();
            if (aVarA == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            aVarA.writeToParcel(parcel2, 1);
            return true;
        }
        if (i10 == 2) {
            p441ve.a aVarE = ((N) this).e();
            parcel2.writeNoException();
            C4369c0.c(parcel2, aVarE);
            return true;
        }
        if (i10 == 3) {
            parcel2.writeNoException();
            parcel2.writeInt(12451000);
            return true;
        }
        if (i10 != 4) {
            return false;
        }
        C3122k c3122k2 = (C3122k) C4369c0.a(parcel, C3122k.CREATOR);
        C4923b c4923b = (C4923b) C4369c0.a(parcel, C4923b.CREATOR);
        C4369c0.d(parcel);
        ((N) this).f56758f.getClass();
        int i11 = c4923b.f56776a;
        a aVarA2 = C4924c.a(c3122k2);
        parcel2.writeNoException();
        if (aVarA2 == null) {
            parcel2.writeInt(0);
            return true;
        }
        parcel2.writeInt(1);
        aVarA2.writeToParcel(parcel2, 1);
        return true;
    }
}
