package ge;

import android.os.Parcel;
import android.os.RemoteException;
import be.C9984d;
import com.google.android.gms.internal.cast.BinderC16555I;
import com.google.android.gms.internal.cast.C16717c0;

/* JADX INFO: renamed from: ge.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC18741k extends BinderC16555I implements InterfaceC18742l {
    public AbstractBinderC18741k() {
        super("com.google.android.gms.cast.internal.ICastDeviceControllerListener");
    }

    @Override // com.google.android.gms.internal.cast.BinderC16555I
    /* JADX INFO: renamed from: s */
    public final boolean mo14776s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        switch (i10) {
            case 1:
                int i11 = parcel.readInt();
                C16717c0.m20497d(parcel);
                mo14212m0(i11);
                return true;
            case 2:
                C9984d c9984d = (C9984d) C16717c0.m20494a(parcel, C9984d.CREATOR);
                String string = parcel.readString();
                String string2 = parcel.readString();
                boolean z10 = parcel.readInt() != 0;
                C16717c0.m20497d(parcel);
                mo14208Q1(c9984d, string, string2, z10);
                return true;
            case 3:
                int i12 = parcel.readInt();
                C16717c0.m20497d(parcel);
                mo14211m(i12);
                return true;
            case 4:
                parcel.readString();
                parcel.readDouble();
                int i13 = C16717c0.f54529a;
                parcel.readInt();
                C16717c0.m20497d(parcel);
                mo14206I0();
                return true;
            case 5:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                C16717c0.m20497d(parcel);
                mo14213m2(string3, string4);
                return true;
            case 6:
                String string5 = parcel.readString();
                byte[] bArrCreateByteArray = parcel.createByteArray();
                C16717c0.m20497d(parcel);
                mo14209T(string5, bArrCreateByteArray);
                return true;
            case 7:
                int i14 = parcel.readInt();
                C16717c0.m20497d(parcel);
                mo14207N1(i14);
                return true;
            case 8:
                int i15 = parcel.readInt();
                C16717c0.m20497d(parcel);
                mo14217z1(i15);
                return true;
            case 9:
                int i16 = parcel.readInt();
                C16717c0.m20497d(parcel);
                mo14215q(i16);
                return true;
            case 10:
                parcel.readString();
                long j10 = parcel.readLong();
                int i17 = parcel.readInt();
                C16717c0.m20497d(parcel);
                mo14210l3(i17, j10);
                return true;
            case 11:
                parcel.readString();
                long j11 = parcel.readLong();
                C16717c0.m20497d(parcel);
                mo14205D3(j11);
                return true;
            case 12:
                C18733c c18733c = (C18733c) C16717c0.m20494a(parcel, C18733c.CREATOR);
                C16717c0.m20497d(parcel);
                mo14203A0(c18733c);
                return true;
            case 13:
                C18736f c18736f = (C18736f) C16717c0.m20494a(parcel, C18736f.CREATOR);
                C16717c0.m20497d(parcel);
                mo14216t0(c18736f);
                return true;
            case 14:
                int i18 = parcel.readInt();
                C16717c0.m20497d(parcel);
                mo14204C0(i18);
                return true;
            case 15:
                int i19 = parcel.readInt();
                C16717c0.m20497d(parcel);
                mo14214p(i19);
                return true;
            default:
                return false;
        }
    }
}
