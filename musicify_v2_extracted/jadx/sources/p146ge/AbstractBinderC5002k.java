package p146ge;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C4369c0;
import com.google.android.gms.internal.cast.I;
import p038be.C3115d;

/* JADX INFO: renamed from: ge.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC5002k extends I implements l {
    public AbstractBinderC5002k() {
        super("com.google.android.gms.cast.internal.ICastDeviceControllerListener");
    }

    @Override // com.google.android.gms.internal.cast.I
    public final boolean s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        switch (i10) {
            case 1:
                int i11 = parcel.readInt();
                C4369c0.d(parcel);
                m0(i11);
                return true;
            case 2:
                C3115d c3115d = (C3115d) C4369c0.a(parcel, C3115d.CREATOR);
                String string = parcel.readString();
                String string2 = parcel.readString();
                boolean z10 = parcel.readInt() != 0;
                C4369c0.d(parcel);
                Q1(c3115d, string, string2, z10);
                return true;
            case 3:
                int i12 = parcel.readInt();
                C4369c0.d(parcel);
                m(i12);
                return true;
            case 4:
                parcel.readString();
                parcel.readDouble();
                int i13 = C4369c0.f53090a;
                parcel.readInt();
                C4369c0.d(parcel);
                I0();
                return true;
            case 5:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                C4369c0.d(parcel);
                m2(string3, string4);
                return true;
            case 6:
                String string5 = parcel.readString();
                byte[] bArrCreateByteArray = parcel.createByteArray();
                C4369c0.d(parcel);
                T(string5, bArrCreateByteArray);
                return true;
            case 7:
                int i14 = parcel.readInt();
                C4369c0.d(parcel);
                N1(i14);
                return true;
            case 8:
                int i15 = parcel.readInt();
                C4369c0.d(parcel);
                z1(i15);
                return true;
            case 9:
                int i16 = parcel.readInt();
                C4369c0.d(parcel);
                q(i16);
                return true;
            case 10:
                parcel.readString();
                long j10 = parcel.readLong();
                int i17 = parcel.readInt();
                C4369c0.d(parcel);
                l3(i17, j10);
                return true;
            case 11:
                parcel.readString();
                long j11 = parcel.readLong();
                C4369c0.d(parcel);
                D3(j11);
                return true;
            case 12:
                C4994c c4994c = (C4994c) C4369c0.a(parcel, C4994c.CREATOR);
                C4369c0.d(parcel);
                A0(c4994c);
                return true;
            case 13:
                C4997f c4997f = (C4997f) C4369c0.a(parcel, C4997f.CREATOR);
                C4369c0.d(parcel);
                t0(c4997f);
                return true;
            case 14:
                int i18 = parcel.readInt();
                C4369c0.d(parcel);
                C0(i18);
                return true;
            case 15:
                int i19 = parcel.readInt();
                C4369c0.d(parcel);
                p(i19);
                return true;
            default:
                return false;
        }
    }
}
