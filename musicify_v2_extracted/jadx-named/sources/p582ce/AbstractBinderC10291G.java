package p582ce;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.BinderC16555I;
import com.google.android.gms.internal.cast.C16717c0;
import ve.BinderC23744b;
import ve.InterfaceC23743a;

/* JADX INFO: renamed from: ce.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC10291G extends BinderC16555I {
    @Override // com.google.android.gms.internal.cast.BinderC16555I
    /* JADX INFO: renamed from: s */
    public final boolean mo14776s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        InterfaceC10318k interfaceC10318k;
        InterfaceC10318k interfaceC10318k2;
        InterfaceC10318k interfaceC10318k3;
        InterfaceC10318k interfaceC10318k4;
        InterfaceC10318k interfaceC10318k5;
        InterfaceC10318k interfaceC10318k6;
        InterfaceC10318k interfaceC10318k7;
        InterfaceC10318k interfaceC10318k8;
        InterfaceC10318k interfaceC10318k9;
        switch (i10) {
            case 1:
                BinderC23744b binderC23744b = new BinderC23744b(((BinderC10295K) this).f37783f);
                parcel2.writeNoException();
                C16717c0.m20496c(parcel2, binderC23744b);
                return true;
            case 2:
                InterfaceC23743a interfaceC23743aM30097A = InterfaceC23743a.a.m30097A(parcel.readStrongBinder());
                C16717c0.m20497d(parcel);
                BinderC10295K binderC10295K = (BinderC10295K) this;
                AbstractC10316i abstractC10316i = (AbstractC10316i) BinderC23744b.m30098j1(interfaceC23743aM30097A);
                Class cls = binderC10295K.f37784g;
                if (cls.isInstance(abstractC10316i) && (interfaceC10318k = binderC10295K.f37783f) != null) {
                    interfaceC10318k.onSessionStarting((AbstractC10316i) cls.cast(abstractC10316i));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                InterfaceC23743a interfaceC23743aM30097A2 = InterfaceC23743a.a.m30097A(parcel.readStrongBinder());
                String string = parcel.readString();
                C16717c0.m20497d(parcel);
                BinderC10295K binderC10295K2 = (BinderC10295K) this;
                AbstractC10316i abstractC10316i2 = (AbstractC10316i) BinderC23744b.m30098j1(interfaceC23743aM30097A2);
                Class cls2 = binderC10295K2.f37784g;
                if (cls2.isInstance(abstractC10316i2) && (interfaceC10318k2 = binderC10295K2.f37783f) != null) {
                    interfaceC10318k2.onSessionStarted((AbstractC10316i) cls2.cast(abstractC10316i2), string);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                InterfaceC23743a interfaceC23743aM30097A3 = InterfaceC23743a.a.m30097A(parcel.readStrongBinder());
                int i11 = parcel.readInt();
                C16717c0.m20497d(parcel);
                BinderC10295K binderC10295K3 = (BinderC10295K) this;
                AbstractC10316i abstractC10316i3 = (AbstractC10316i) BinderC23744b.m30098j1(interfaceC23743aM30097A3);
                Class cls3 = binderC10295K3.f37784g;
                if (cls3.isInstance(abstractC10316i3) && (interfaceC10318k3 = binderC10295K3.f37783f) != null) {
                    interfaceC10318k3.onSessionStartFailed((AbstractC10316i) cls3.cast(abstractC10316i3), i11);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                InterfaceC23743a interfaceC23743aM30097A4 = InterfaceC23743a.a.m30097A(parcel.readStrongBinder());
                C16717c0.m20497d(parcel);
                BinderC10295K binderC10295K4 = (BinderC10295K) this;
                AbstractC10316i abstractC10316i4 = (AbstractC10316i) BinderC23744b.m30098j1(interfaceC23743aM30097A4);
                Class cls4 = binderC10295K4.f37784g;
                if (cls4.isInstance(abstractC10316i4) && (interfaceC10318k4 = binderC10295K4.f37783f) != null) {
                    interfaceC10318k4.onSessionEnding((AbstractC10316i) cls4.cast(abstractC10316i4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                InterfaceC23743a interfaceC23743aM30097A5 = InterfaceC23743a.a.m30097A(parcel.readStrongBinder());
                int i12 = parcel.readInt();
                C16717c0.m20497d(parcel);
                BinderC10295K binderC10295K5 = (BinderC10295K) this;
                AbstractC10316i abstractC10316i5 = (AbstractC10316i) BinderC23744b.m30098j1(interfaceC23743aM30097A5);
                Class cls5 = binderC10295K5.f37784g;
                if (cls5.isInstance(abstractC10316i5) && (interfaceC10318k5 = binderC10295K5.f37783f) != null) {
                    interfaceC10318k5.onSessionEnded((AbstractC10316i) cls5.cast(abstractC10316i5), i12);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                InterfaceC23743a interfaceC23743aM30097A6 = InterfaceC23743a.a.m30097A(parcel.readStrongBinder());
                String string2 = parcel.readString();
                C16717c0.m20497d(parcel);
                BinderC10295K binderC10295K6 = (BinderC10295K) this;
                AbstractC10316i abstractC10316i6 = (AbstractC10316i) BinderC23744b.m30098j1(interfaceC23743aM30097A6);
                Class cls6 = binderC10295K6.f37784g;
                if (cls6.isInstance(abstractC10316i6) && (interfaceC10318k6 = binderC10295K6.f37783f) != null) {
                    interfaceC10318k6.onSessionResuming((AbstractC10316i) cls6.cast(abstractC10316i6), string2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                InterfaceC23743a interfaceC23743aM30097A7 = InterfaceC23743a.a.m30097A(parcel.readStrongBinder());
                int i13 = C16717c0.f54529a;
                boolean z10 = parcel.readInt() != 0;
                C16717c0.m20497d(parcel);
                BinderC10295K binderC10295K7 = (BinderC10295K) this;
                AbstractC10316i abstractC10316i7 = (AbstractC10316i) BinderC23744b.m30098j1(interfaceC23743aM30097A7);
                Class cls7 = binderC10295K7.f37784g;
                if (cls7.isInstance(abstractC10316i7) && (interfaceC10318k7 = binderC10295K7.f37783f) != null) {
                    interfaceC10318k7.onSessionResumed((AbstractC10316i) cls7.cast(abstractC10316i7), z10);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                InterfaceC23743a interfaceC23743aM30097A8 = InterfaceC23743a.a.m30097A(parcel.readStrongBinder());
                int i14 = parcel.readInt();
                C16717c0.m20497d(parcel);
                BinderC10295K binderC10295K8 = (BinderC10295K) this;
                AbstractC10316i abstractC10316i8 = (AbstractC10316i) BinderC23744b.m30098j1(interfaceC23743aM30097A8);
                Class cls8 = binderC10295K8.f37784g;
                if (cls8.isInstance(abstractC10316i8) && (interfaceC10318k8 = binderC10295K8.f37783f) != null) {
                    interfaceC10318k8.onSessionResumeFailed((AbstractC10316i) cls8.cast(abstractC10316i8), i14);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                InterfaceC23743a interfaceC23743aM30097A9 = InterfaceC23743a.a.m30097A(parcel.readStrongBinder());
                int i15 = parcel.readInt();
                C16717c0.m20497d(parcel);
                BinderC10295K binderC10295K9 = (BinderC10295K) this;
                AbstractC10316i abstractC10316i9 = (AbstractC10316i) BinderC23744b.m30098j1(interfaceC23743aM30097A9);
                Class cls9 = binderC10295K9.f37784g;
                if (cls9.isInstance(abstractC10316i9) && (interfaceC10318k9 = binderC10295K9.f37783f) != null) {
                    interfaceC10318k9.onSessionSuspended((AbstractC10316i) cls9.cast(abstractC10316i9), i15);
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
