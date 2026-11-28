package p582ce;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.BinderC16555I;
import com.google.android.gms.internal.cast.C16717c0;
import java.util.Objects;
import ve.InterfaceC23743a;

/* JADX INFO: renamed from: ce.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC10296L extends BinderC16555I {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AbstractC10319l f37785f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC10296L(AbstractC10319l abstractC10319l) {
        super("com.google.android.gms.cast.framework.ISessionProvider");
        Objects.requireNonNull(abstractC10319l);
        this.f37785f = abstractC10319l;
    }

    @Override // com.google.android.gms.internal.cast.BinderC16555I
    /* JADX INFO: renamed from: s */
    public final boolean mo14776s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        AbstractC10319l abstractC10319l = this.f37785f;
        if (i10 == 1) {
            String string = parcel.readString();
            C16717c0.m20497d(parcel);
            C10312e c10312eMo14807a = abstractC10319l.mo14807a(string);
            InterfaceC23743a interfaceC23743aMo14765e = null;
            InterfaceC10288D interfaceC10288D = c10312eMo14807a.f37852a;
            if (interfaceC10288D != null) {
                try {
                    interfaceC23743aMo14765e = interfaceC10288D.mo14765e();
                } catch (RemoteException unused) {
                    AbstractC10316i.f37851b.m24857b("Unable to call %s on %s.", "getWrappedObject", InterfaceC10288D.class.getSimpleName());
                }
            }
            parcel2.writeNoException();
            C16717c0.m20496c(parcel2, interfaceC23743aMo14765e);
            return true;
        }
        if (i10 == 2) {
            boolean zMo14808b = abstractC10319l.mo14808b();
            parcel2.writeNoException();
            int i11 = C16717c0.f54529a;
            parcel2.writeInt(zMo14808b ? 1 : 0);
            return true;
        }
        if (i10 == 3) {
            String str = abstractC10319l.f37857b;
            parcel2.writeNoException();
            parcel2.writeString(str);
            return true;
        }
        if (i10 != 4) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(12451000);
        return true;
    }
}
