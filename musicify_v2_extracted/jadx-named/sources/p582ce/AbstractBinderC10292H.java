package p582ce;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.BinderC16555I;
import com.google.android.gms.internal.cast.C16717c0;
import ve.BinderC23744b;

/* JADX INFO: renamed from: ce.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC10292H extends BinderC16555I {
    @Override // com.google.android.gms.internal.cast.BinderC16555I
    /* JADX INFO: renamed from: s */
    public final boolean mo14776s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        switch (i10) {
            case 1:
                BinderC23744b binderC23744b = new BinderC23744b(((BinderC10294J) this).f37782f);
                parcel2.writeNoException();
                C16717c0.m20496c(parcel2, binderC23744b);
                return true;
            case 2:
                Bundle bundle = (Bundle) C16717c0.m20494a(parcel, Bundle.CREATOR);
                C16717c0.m20497d(parcel);
                ((BinderC10294J) this).f37782f.mo14790g(bundle);
                parcel2.writeNoException();
                return true;
            case 3:
                Bundle bundle2 = (Bundle) C16717c0.m20494a(parcel, Bundle.CREATOR);
                C16717c0.m20497d(parcel);
                ((BinderC10294J) this).f37782f.mo14789f(bundle2);
                parcel2.writeNoException();
                return true;
            case 4:
                int i11 = C16717c0.f54529a;
                boolean z10 = parcel.readInt() != 0;
                C16717c0.m20497d(parcel);
                ((BinderC10294J) this).f37782f.mo14785a(z10);
                parcel2.writeNoException();
                return true;
            case 5:
                long jMo14786b = ((BinderC10294J) this).f37782f.mo14786b();
                parcel2.writeNoException();
                parcel2.writeLong(jMo14786b);
                return true;
            case 6:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            case 7:
                Bundle bundle3 = (Bundle) C16717c0.m20494a(parcel, Bundle.CREATOR);
                C16717c0.m20497d(parcel);
                ((BinderC10294J) this).f37782f.mo14788e(bundle3);
                parcel2.writeNoException();
                return true;
            case 8:
                Bundle bundle4 = (Bundle) C16717c0.m20494a(parcel, Bundle.CREATOR);
                C16717c0.m20497d(parcel);
                ((BinderC10294J) this).f37782f.mo14787d(bundle4);
                parcel2.writeNoException();
                return true;
            case 9:
                Bundle bundle5 = (Bundle) C16717c0.m20494a(parcel, Bundle.CREATOR);
                C16717c0.m20497d(parcel);
                ((BinderC10294J) this).f37782f.mo14791h(bundle5);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
