package Re;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class T extends com.google.android.gms.internal.measurement.V implements U {
    @Override // com.google.android.gms.internal.measurement.V
    public final boolean s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        boolean z10;
        ArrayList arrayList = null;
        V x10 = null;
        InterfaceC1887a0 c1897c0 = null;
        switch (i10) {
            case 1:
                G g10 = (G) com.google.android.gms.internal.measurement.U.a(parcel, G.CREATOR);
                k4 k4Var = (k4) com.google.android.gms.internal.measurement.U.a(parcel, k4.CREATOR);
                com.google.android.gms.internal.measurement.U.d(parcel);
                ((V0) this).C2(g10, k4Var);
                parcel2.writeNoException();
                return true;
            case 2:
                i4 i4Var = (i4) com.google.android.gms.internal.measurement.U.a(parcel, i4.CREATOR);
                k4 k4Var2 = (k4) com.google.android.gms.internal.measurement.U.a(parcel, k4.CREATOR);
                com.google.android.gms.internal.measurement.U.d(parcel);
                ((V0) this).M0(i4Var, k4Var2);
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
                k4 k4Var3 = (k4) com.google.android.gms.internal.measurement.U.a(parcel, k4.CREATOR);
                com.google.android.gms.internal.measurement.U.d(parcel);
                ((V0) this).Q(k4Var3);
                parcel2.writeNoException();
                return true;
            case 5:
                G g11 = (G) com.google.android.gms.internal.measurement.U.a(parcel, G.CREATOR);
                String string = parcel.readString();
                parcel.readString();
                com.google.android.gms.internal.measurement.U.d(parcel);
                V0 v9 = (V0) this;
                C5538m.h(g11);
                C5538m.e(string);
                v9.j1(string, true);
                v9.N3(new RunnableC1972r1(v9, g11, string));
                parcel2.writeNoException();
                return true;
            case 6:
                k4 k4Var4 = (k4) com.google.android.gms.internal.measurement.U.a(parcel, k4.CREATOR);
                com.google.android.gms.internal.measurement.U.d(parcel);
                ((V0) this).V2(k4Var4);
                parcel2.writeNoException();
                return true;
            case 7:
                k4 k4Var5 = (k4) com.google.android.gms.internal.measurement.U.a(parcel, k4.CREATOR);
                z10 = parcel.readInt() != 0;
                com.google.android.gms.internal.measurement.U.d(parcel);
                V0 v10 = (V0) this;
                v10.M3(k4Var5);
                String str = k4Var5.f17942a;
                C5538m.h(str);
                c4 c4Var = v10.f17654f;
                try {
                    List<l4> list = (List) c4Var.k().m(new CallableC1898c1(v10, str)).get();
                    ArrayList arrayList2 = new ArrayList(list.size());
                    for (l4 l4Var : list) {
                        if (z10 || !o4.m0(l4Var.f17983c)) {
                            arrayList2.add(new i4(l4Var));
                        }
                        break;
                    }
                    arrayList = arrayList2;
                } catch (InterruptedException | ExecutionException e10) {
                    c4Var.j().f17991f.c("Failed to get user properties. appId", C1947m0.m(str), e10);
                }
                parcel2.writeNoException();
                parcel2.writeTypedList(arrayList);
                return true;
            case 9:
                G g12 = (G) com.google.android.gms.internal.measurement.U.a(parcel, G.CREATOR);
                String string2 = parcel.readString();
                com.google.android.gms.internal.measurement.U.d(parcel);
                byte[] bArrM3 = ((V0) this).m3(g12, string2);
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrM3);
                return true;
            case 10:
                long j10 = parcel.readLong();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                com.google.android.gms.internal.measurement.U.d(parcel);
                ((V0) this).B0(j10, string3, string4, string5);
                parcel2.writeNoException();
                return true;
            case 11:
                k4 k4Var6 = (k4) com.google.android.gms.internal.measurement.U.a(parcel, k4.CREATOR);
                com.google.android.gms.internal.measurement.U.d(parcel);
                String strX0 = ((V0) this).x0(k4Var6);
                parcel2.writeNoException();
                parcel2.writeString(strX0);
                return true;
            case 12:
                C1926i c1926i = (C1926i) com.google.android.gms.internal.measurement.U.a(parcel, C1926i.CREATOR);
                k4 k4Var7 = (k4) com.google.android.gms.internal.measurement.U.a(parcel, k4.CREATOR);
                com.google.android.gms.internal.measurement.U.d(parcel);
                ((V0) this).o2(c1926i, k4Var7);
                parcel2.writeNoException();
                return true;
            case 13:
                C1926i c1926i2 = (C1926i) com.google.android.gms.internal.measurement.U.a(parcel, C1926i.CREATOR);
                com.google.android.gms.internal.measurement.U.d(parcel);
                V0 v11 = (V0) this;
                C5538m.h(c1926i2);
                C5538m.h(c1926i2.f17868c);
                C5538m.e(c1926i2.f17866a);
                v11.j1(c1926i2.f17866a, true);
                v11.N3(new RunnableC1918g1(v11, new C1926i(c1926i2)));
                parcel2.writeNoException();
                return true;
            case 14:
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                ClassLoader classLoader = com.google.android.gms.internal.measurement.U.f53608a;
                z10 = parcel.readInt() != 0;
                k4 k4Var8 = (k4) com.google.android.gms.internal.measurement.U.a(parcel, k4.CREATOR);
                com.google.android.gms.internal.measurement.U.d(parcel);
                List<i4> listE3 = ((V0) this).E3(string6, string7, z10, k4Var8);
                parcel2.writeNoException();
                parcel2.writeTypedList(listE3);
                return true;
            case 15:
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                ClassLoader classLoader2 = com.google.android.gms.internal.measurement.U.f53608a;
                z10 = parcel.readInt() != 0;
                com.google.android.gms.internal.measurement.U.d(parcel);
                List<i4> listB0 = ((V0) this).b0(string8, string9, string10, z10);
                parcel2.writeNoException();
                parcel2.writeTypedList(listB0);
                return true;
            case 16:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                k4 k4Var9 = (k4) com.google.android.gms.internal.measurement.U.a(parcel, k4.CREATOR);
                com.google.android.gms.internal.measurement.U.d(parcel);
                List<C1926i> listJ3 = ((V0) this).J3(string11, string12, k4Var9);
                parcel2.writeNoException();
                parcel2.writeTypedList(listJ3);
                return true;
            case 17:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                com.google.android.gms.internal.measurement.U.d(parcel);
                List<C1926i> listE0 = ((V0) this).E0(string13, string14, string15);
                parcel2.writeNoException();
                parcel2.writeTypedList(listE0);
                return true;
            case 18:
                k4 k4Var10 = (k4) com.google.android.gms.internal.measurement.U.a(parcel, k4.CREATOR);
                com.google.android.gms.internal.measurement.U.d(parcel);
                ((V0) this).K3(k4Var10);
                parcel2.writeNoException();
                return true;
            case 19:
                Bundle bundle = (Bundle) com.google.android.gms.internal.measurement.U.a(parcel, Bundle.CREATOR);
                k4 k4Var11 = (k4) com.google.android.gms.internal.measurement.U.a(parcel, k4.CREATOR);
                com.google.android.gms.internal.measurement.U.d(parcel);
                ((V0) this).mo6C(k4Var11, bundle);
                parcel2.writeNoException();
                return true;
            case 20:
                k4 k4Var12 = (k4) com.google.android.gms.internal.measurement.U.a(parcel, k4.CREATOR);
                com.google.android.gms.internal.measurement.U.d(parcel);
                ((V0) this).r3(k4Var12);
                parcel2.writeNoException();
                return true;
            case 21:
                k4 k4Var13 = (k4) com.google.android.gms.internal.measurement.U.a(parcel, k4.CREATOR);
                com.google.android.gms.internal.measurement.U.d(parcel);
                C1946m c1946mL0 = ((V0) this).L0(k4Var13);
                parcel2.writeNoException();
                if (c1946mL0 == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                c1946mL0.writeToParcel(parcel2, 1);
                return true;
            case 24:
                k4 k4Var14 = (k4) com.google.android.gms.internal.measurement.U.a(parcel, k4.CREATOR);
                Bundle bundle2 = (Bundle) com.google.android.gms.internal.measurement.U.a(parcel, Bundle.CREATOR);
                com.google.android.gms.internal.measurement.U.d(parcel);
                List<O3> listC = ((V0) this).C(k4Var14, bundle2);
                parcel2.writeNoException();
                parcel2.writeTypedList(listC);
                return true;
            case 25:
                k4 k4Var15 = (k4) com.google.android.gms.internal.measurement.U.a(parcel, k4.CREATOR);
                com.google.android.gms.internal.measurement.U.d(parcel);
                ((V0) this).K2(k4Var15);
                parcel2.writeNoException();
                return true;
            case 26:
                k4 k4Var16 = (k4) com.google.android.gms.internal.measurement.U.a(parcel, k4.CREATOR);
                com.google.android.gms.internal.measurement.U.d(parcel);
                ((V0) this).k3(k4Var16);
                parcel2.writeNoException();
                return true;
            case 27:
                k4 k4Var17 = (k4) com.google.android.gms.internal.measurement.U.a(parcel, k4.CREATOR);
                com.google.android.gms.internal.measurement.U.d(parcel);
                ((V0) this).l0(k4Var17);
                parcel2.writeNoException();
                return true;
            case 29:
                k4 k4Var18 = (k4) com.google.android.gms.internal.measurement.U.a(parcel, k4.CREATOR);
                U3 u9 = (U3) com.google.android.gms.internal.measurement.U.a(parcel, U3.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
                    c1897c0 = iInterfaceQueryLocalInterface instanceof InterfaceC1887a0 ? (InterfaceC1887a0) iInterfaceQueryLocalInterface : new C1897c0(strongBinder, "com.google.android.gms.measurement.internal.IUploadBatchesCallback");
                }
                com.google.android.gms.internal.measurement.U.d(parcel);
                ((V0) this).G3(k4Var18, u9, c1897c0);
                parcel2.writeNoException();
                return true;
            case 30:
                k4 k4Var19 = (k4) com.google.android.gms.internal.measurement.U.a(parcel, k4.CREATOR);
                C1916g c1916g = (C1916g) com.google.android.gms.internal.measurement.U.a(parcel, C1916g.CREATOR);
                com.google.android.gms.internal.measurement.U.d(parcel);
                ((V0) this).J(k4Var19, c1916g);
                parcel2.writeNoException();
                return true;
            case 31:
                k4 k4Var20 = (k4) com.google.android.gms.internal.measurement.U.a(parcel, k4.CREATOR);
                Bundle bundle3 = (Bundle) com.google.android.gms.internal.measurement.U.a(parcel, Bundle.CREATOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
                    x10 = iInterfaceQueryLocalInterface2 instanceof V ? (V) iInterfaceQueryLocalInterface2 : new X(strongBinder2, "com.google.android.gms.measurement.internal.ITriggerUrisCallback");
                }
                com.google.android.gms.internal.measurement.U.d(parcel);
                ((V0) this).y1(k4Var20, bundle3, x10);
                parcel2.writeNoException();
                return true;
        }
    }
}
