package p060ce;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C4369c0;
import com.google.android.gms.internal.cast.I;
import p441ve.a;
import p441ve.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class G extends I {
    @Override // com.google.android.gms.internal.cast.I
    public final boolean s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        InterfaceC3211k interfaceC3211k;
        InterfaceC3211k interfaceC3211k2;
        InterfaceC3211k interfaceC3211k3;
        InterfaceC3211k interfaceC3211k4;
        InterfaceC3211k interfaceC3211k5;
        InterfaceC3211k interfaceC3211k6;
        InterfaceC3211k interfaceC3211k7;
        InterfaceC3211k interfaceC3211k8;
        InterfaceC3211k interfaceC3211k9;
        switch (i10) {
            case 1:
                b bVar = new b(((K) this).f37204f);
                parcel2.writeNoException();
                C4369c0.c(parcel2, bVar);
                return true;
            case 2:
                a aVarA = a.AbstractBinderC0855a.A(parcel.readStrongBinder());
                C4369c0.d(parcel);
                K k10 = (K) this;
                AbstractC3209i abstractC3209i = (AbstractC3209i) b.j1(aVarA);
                Class cls = k10.f37205g;
                if (cls.isInstance(abstractC3209i) && (interfaceC3211k = k10.f37204f) != null) {
                    interfaceC3211k.onSessionStarting((AbstractC3209i) cls.cast(abstractC3209i));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                a aVarA2 = a.AbstractBinderC0855a.A(parcel.readStrongBinder());
                String string = parcel.readString();
                C4369c0.d(parcel);
                K k11 = (K) this;
                AbstractC3209i abstractC3209i2 = (AbstractC3209i) b.j1(aVarA2);
                Class cls2 = k11.f37205g;
                if (cls2.isInstance(abstractC3209i2) && (interfaceC3211k2 = k11.f37204f) != null) {
                    interfaceC3211k2.onSessionStarted((AbstractC3209i) cls2.cast(abstractC3209i2), string);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                a aVarA3 = a.AbstractBinderC0855a.A(parcel.readStrongBinder());
                int i11 = parcel.readInt();
                C4369c0.d(parcel);
                K k12 = (K) this;
                AbstractC3209i abstractC3209i3 = (AbstractC3209i) b.j1(aVarA3);
                Class cls3 = k12.f37205g;
                if (cls3.isInstance(abstractC3209i3) && (interfaceC3211k3 = k12.f37204f) != null) {
                    interfaceC3211k3.onSessionStartFailed((AbstractC3209i) cls3.cast(abstractC3209i3), i11);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                a aVarA4 = a.AbstractBinderC0855a.A(parcel.readStrongBinder());
                C4369c0.d(parcel);
                K k13 = (K) this;
                AbstractC3209i abstractC3209i4 = (AbstractC3209i) b.j1(aVarA4);
                Class cls4 = k13.f37205g;
                if (cls4.isInstance(abstractC3209i4) && (interfaceC3211k4 = k13.f37204f) != null) {
                    interfaceC3211k4.onSessionEnding((AbstractC3209i) cls4.cast(abstractC3209i4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                a aVarA5 = a.AbstractBinderC0855a.A(parcel.readStrongBinder());
                int i12 = parcel.readInt();
                C4369c0.d(parcel);
                K k14 = (K) this;
                AbstractC3209i abstractC3209i5 = (AbstractC3209i) b.j1(aVarA5);
                Class cls5 = k14.f37205g;
                if (cls5.isInstance(abstractC3209i5) && (interfaceC3211k5 = k14.f37204f) != null) {
                    interfaceC3211k5.onSessionEnded((AbstractC3209i) cls5.cast(abstractC3209i5), i12);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                a aVarA6 = a.AbstractBinderC0855a.A(parcel.readStrongBinder());
                String string2 = parcel.readString();
                C4369c0.d(parcel);
                K k15 = (K) this;
                AbstractC3209i abstractC3209i6 = (AbstractC3209i) b.j1(aVarA6);
                Class cls6 = k15.f37205g;
                if (cls6.isInstance(abstractC3209i6) && (interfaceC3211k6 = k15.f37204f) != null) {
                    interfaceC3211k6.onSessionResuming((AbstractC3209i) cls6.cast(abstractC3209i6), string2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                a aVarA7 = a.AbstractBinderC0855a.A(parcel.readStrongBinder());
                int i13 = C4369c0.f53090a;
                boolean z10 = parcel.readInt() != 0;
                C4369c0.d(parcel);
                K k16 = (K) this;
                AbstractC3209i abstractC3209i7 = (AbstractC3209i) b.j1(aVarA7);
                Class cls7 = k16.f37205g;
                if (cls7.isInstance(abstractC3209i7) && (interfaceC3211k7 = k16.f37204f) != null) {
                    interfaceC3211k7.onSessionResumed((AbstractC3209i) cls7.cast(abstractC3209i7), z10);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                a aVarA8 = a.AbstractBinderC0855a.A(parcel.readStrongBinder());
                int i14 = parcel.readInt();
                C4369c0.d(parcel);
                K k17 = (K) this;
                AbstractC3209i abstractC3209i8 = (AbstractC3209i) b.j1(aVarA8);
                Class cls8 = k17.f37205g;
                if (cls8.isInstance(abstractC3209i8) && (interfaceC3211k8 = k17.f37204f) != null) {
                    interfaceC3211k8.onSessionResumeFailed((AbstractC3209i) cls8.cast(abstractC3209i8), i14);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                a aVarA9 = a.AbstractBinderC0855a.A(parcel.readStrongBinder());
                int i15 = parcel.readInt();
                C4369c0.d(parcel);
                K k18 = (K) this;
                AbstractC3209i abstractC3209i9 = (AbstractC3209i) b.j1(aVarA9);
                Class cls9 = k18.f37205g;
                if (cls9.isInstance(abstractC3209i9) && (interfaceC3211k9 = k18.f37204f) != null) {
                    interfaceC3211k9.onSessionSuspended((AbstractC3209i) cls9.cast(abstractC3209i9), i15);
                }
                parcel2.writeNoException();
                return true;
            case 11:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            default:
                return false;
        }
    }
}
