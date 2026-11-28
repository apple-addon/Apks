package p371Re;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.BinderC17076V;
import com.google.android.gms.internal.measurement.C17069U;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import ne.C20856m;

/* JADX INFO: renamed from: Re.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC5207T extends BinderC17076V implements InterfaceC5212U {
    @Override // com.google.android.gms.internal.measurement.BinderC17076V
    /* JADX INFO: renamed from: s */
    public final boolean mo7603s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        boolean z10;
        ArrayList arrayList = null;
        InterfaceC5217V c5227x = null;
        InterfaceC5243a0 c5255c0 = null;
        switch (i10) {
            case 1:
                C5143G c5143g = (C5143G) C17069U.m21328a(parcel, C5143G.CREATOR);
                C5307k4 c5307k4 = (C5307k4) C17069U.m21328a(parcel, C5307k4.CREATOR);
                C17069U.m21331d(parcel);
                ((BinderC5218V0) this).mo7610C2(c5143g, c5307k4);
                parcel2.writeNoException();
                return true;
            case 2:
                C5295i4 c5295i4 = (C5295i4) C17069U.m21328a(parcel, C5295i4.CREATOR);
                C5307k4 c5307k5 = (C5307k4) C17069U.m21328a(parcel, C5307k4.CREATOR);
                C17069U.m21331d(parcel);
                ((BinderC5218V0) this).mo7619M0(c5295i4, c5307k5);
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            case 22:
            case 23:
            case 28:
            default:
                return false;
            case 4:
                C5307k4 c5307k6 = (C5307k4) C17069U.m21328a(parcel, C5307k4.CREATOR);
                C17069U.m21331d(parcel);
                ((BinderC5218V0) this).mo7620Q(c5307k6);
                parcel2.writeNoException();
                return true;
            case 5:
                C5143G c5143g2 = (C5143G) C17069U.m21328a(parcel, C5143G.CREATOR);
                String string = parcel.readString();
                parcel.readString();
                C17069U.m21331d(parcel);
                BinderC5218V0 binderC5218V0 = (BinderC5218V0) this;
                C20856m.m27427h(c5143g2);
                C20856m.m27424e(string);
                binderC5218V0.m7636j1(string, true);
                binderC5218V0.m7634N3(new RunnableC5346r1(binderC5218V0, c5143g2, string));
                parcel2.writeNoException();
                return true;
            case 6:
                C5307k4 c5307k7 = (C5307k4) C17069U.m21328a(parcel, C5307k4.CREATOR);
                C17069U.m21331d(parcel);
                ((BinderC5218V0) this).mo7621V2(c5307k7);
                parcel2.writeNoException();
                return true;
            case 7:
                C5307k4 c5307k8 = (C5307k4) C17069U.m21328a(parcel, C5307k4.CREATOR);
                z10 = parcel.readInt() != 0;
                C17069U.m21331d(parcel);
                BinderC5218V0 binderC5218V1 = (BinderC5218V0) this;
                binderC5218V1.m7633M3(c5307k8);
                String str = c5307k8.f18174a;
                C20856m.m27427h(str);
                C5259c4 c5259c4 = binderC5218V1.f17883f;
                try {
                    List<C5313l4> list = (List) c5259c4.mo7590k().m7521m(new CallableC5256c1(binderC5218V1, str)).get();
                    ArrayList arrayList2 = new ArrayList(list.size());
                    for (C5313l4 c5313l4 : list) {
                        if (z10 || !C5331o4.m7883m0(c5313l4.f18216c)) {
                            arrayList2.add(new C5295i4(c5313l4));
                        }
                        break;
                    }
                    arrayList = arrayList2;
                } catch (InterruptedException | ExecutionException e10) {
                    c5259c4.mo7589j().f18224f.m7869c("Failed to get user properties. appId", C5315m0.m7789m(str), e10);
                }
                parcel2.writeNoException();
                parcel2.writeTypedList(arrayList);
                return true;
            case 9:
                C5143G c5143g3 = (C5143G) C17069U.m21328a(parcel, C5143G.CREATOR);
                String string2 = parcel.readString();
                C17069U.m21331d(parcel);
                byte[] bArrMo7625m3 = ((BinderC5218V0) this).mo7625m3(c5143g3, string2);
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrMo7625m3);
                return true;
            case 10:
                long j10 = parcel.readLong();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                C17069U.m21331d(parcel);
                ((BinderC5218V0) this).mo7607B0(j10, string3, string4, string5);
                parcel2.writeNoException();
                return true;
            case 11:
                C5307k4 c5307k9 = (C5307k4) C17069U.m21328a(parcel, C5307k4.CREATOR);
                C17069U.m21331d(parcel);
                String strMo7628x0 = ((BinderC5218V0) this).mo7628x0(c5307k9);
                parcel2.writeNoException();
                parcel2.writeString(strMo7628x0);
                return true;
            case 12:
                C5290i c5290i = (C5290i) C17069U.m21328a(parcel, C5290i.CREATOR);
                C5307k4 c5307k10 = (C5307k4) C17069U.m21328a(parcel, C5307k4.CREATOR);
                C17069U.m21331d(parcel);
                ((BinderC5218V0) this).mo7626o2(c5290i, c5307k10);
                parcel2.writeNoException();
                return true;
            case 13:
                C5290i c5290i2 = (C5290i) C17069U.m21328a(parcel, C5290i.CREATOR);
                C17069U.m21331d(parcel);
                BinderC5218V0 binderC5218V2 = (BinderC5218V0) this;
                C20856m.m27427h(c5290i2);
                C20856m.m27427h(c5290i2.f18099c);
                C20856m.m27424e(c5290i2.f18097a);
                binderC5218V2.m7636j1(c5290i2.f18097a, true);
                binderC5218V2.m7634N3(new RunnableC5280g1(binderC5218V2, new C5290i(c5290i2)));
                parcel2.writeNoException();
                return true;
            case 14:
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                ClassLoader classLoader = C17069U.f55051a;
                z10 = parcel.readInt() != 0;
                C5307k4 c5307k11 = (C5307k4) C17069U.m21328a(parcel, C5307k4.CREATOR);
                C17069U.m21331d(parcel);
                List<C5295i4> listMo7612E3 = ((BinderC5218V0) this).mo7612E3(string6, string7, z10, c5307k11);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo7612E3);
                return true;
            case 15:
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                ClassLoader classLoader2 = C17069U.f55051a;
                z10 = parcel.readInt() != 0;
                C17069U.m21331d(parcel);
                List<C5295i4> listMo7622b0 = ((BinderC5218V0) this).mo7622b0(string8, string9, string10, z10);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo7622b0);
                return true;
            case 16:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                C5307k4 c5307k12 = (C5307k4) C17069U.m21328a(parcel, C5307k4.CREATOR);
                C17069U.m21331d(parcel);
                List<C5290i> listMo7615J3 = ((BinderC5218V0) this).mo7615J3(string11, string12, c5307k12);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo7615J3);
                return true;
            case 17:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                C17069U.m21331d(parcel);
                List<C5290i> listMo7611E0 = ((BinderC5218V0) this).mo7611E0(string13, string14, string15);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo7611E0);
                return true;
            case 18:
                C5307k4 c5307k13 = (C5307k4) C17069U.m21328a(parcel, C5307k4.CREATOR);
                C17069U.m21331d(parcel);
                ((BinderC5218V0) this).mo7617K3(c5307k13);
                parcel2.writeNoException();
                return true;
            case 19:
                Bundle bundle = (Bundle) C17069U.m21328a(parcel, Bundle.CREATOR);
                C5307k4 c5307k14 = (C5307k4) C17069U.m21328a(parcel, C5307k4.CREATOR);
                C17069U.m21331d(parcel);
                ((BinderC5218V0) this).mo7609C(c5307k14, bundle);
                parcel2.writeNoException();
                return true;
            case 20:
                C5307k4 c5307k15 = (C5307k4) C17069U.m21328a(parcel, C5307k4.CREATOR);
                C17069U.m21331d(parcel);
                ((BinderC5218V0) this).mo7627r3(c5307k15);
                parcel2.writeNoException();
                return true;
            case 21:
                C5307k4 c5307k16 = (C5307k4) C17069U.m21328a(parcel, C5307k4.CREATOR);
                C17069U.m21331d(parcel);
                C5314m c5314mMo7618L0 = ((BinderC5218V0) this).mo7618L0(c5307k16);
                parcel2.writeNoException();
                if (c5314mMo7618L0 == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                c5314mMo7618L0.writeToParcel(parcel2, 1);
                return true;
            case 24:
                C5307k4 c5307k17 = (C5307k4) C17069U.m21328a(parcel, C5307k4.CREATOR);
                Bundle bundle2 = (Bundle) C17069U.m21328a(parcel, Bundle.CREATOR);
                C17069U.m21331d(parcel);
                List<C5187O3> listMo7608C = ((BinderC5218V0) this).mo7608C(c5307k17, bundle2);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo7608C);
                return true;
            case 25:
                C5307k4 c5307k18 = (C5307k4) C17069U.m21328a(parcel, C5307k4.CREATOR);
                C17069U.m21331d(parcel);
                ((BinderC5218V0) this).mo7616K2(c5307k18);
                parcel2.writeNoException();
                return true;
            case 26:
                C5307k4 c5307k19 = (C5307k4) C17069U.m21328a(parcel, C5307k4.CREATOR);
                C17069U.m21331d(parcel);
                ((BinderC5218V0) this).mo7623k3(c5307k19);
                parcel2.writeNoException();
                return true;
            case 27:
                C5307k4 c5307k20 = (C5307k4) C17069U.m21328a(parcel, C5307k4.CREATOR);
                C17069U.m21331d(parcel);
                ((BinderC5218V0) this).mo7624l0(c5307k20);
                parcel2.writeNoException();
                return true;
            case 29:
                C5307k4 c5307k21 = (C5307k4) C17069U.m21328a(parcel, C5307k4.CREATOR);
                C5216U3 c5216u3 = (C5216U3) C17069U.m21328a(parcel, C5216U3.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
                    c5255c0 = iInterfaceQueryLocalInterface instanceof InterfaceC5243a0 ? (InterfaceC5243a0) iInterfaceQueryLocalInterface : new C5255c0(strongBinder, "com.google.android.gms.measurement.internal.IUploadBatchesCallback");
                }
                C17069U.m21331d(parcel);
                ((BinderC5218V0) this).mo7613G3(c5307k21, c5216u3, c5255c0);
                parcel2.writeNoException();
                return true;
            case 30:
                C5307k4 c5307k22 = (C5307k4) C17069U.m21328a(parcel, C5307k4.CREATOR);
                C5278g c5278g = (C5278g) C17069U.m21328a(parcel, C5278g.CREATOR);
                C17069U.m21331d(parcel);
                ((BinderC5218V0) this).mo7614J(c5307k22, c5278g);
                parcel2.writeNoException();
                return true;
            case 31:
                C5307k4 c5307k23 = (C5307k4) C17069U.m21328a(parcel, C5307k4.CREATOR);
                Bundle bundle3 = (Bundle) C17069U.m21328a(parcel, Bundle.CREATOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
                    c5227x = iInterfaceQueryLocalInterface2 instanceof InterfaceC5217V ? (InterfaceC5217V) iInterfaceQueryLocalInterface2 : new C5227X(strongBinder2, "com.google.android.gms.measurement.internal.ITriggerUrisCallback");
                }
                C17069U.m21331d(parcel);
                ((BinderC5218V0) this).mo7629y1(c5307k23, bundle3, c5227x);
                parcel2.writeNoException();
                return true;
        }
    }
}
