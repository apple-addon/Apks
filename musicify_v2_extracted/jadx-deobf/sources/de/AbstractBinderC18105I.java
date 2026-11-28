package de;

import android.os.Parcel;
import android.os.RemoteException;
import be.C9998k;
import com.google.android.gms.internal.cast.BinderC16555I;
import com.google.android.gms.internal.cast.C16717c0;
import me.C20653a;
import ve.InterfaceC23743a;

/* JADX INFO: renamed from: de.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC18105I extends BinderC16555I implements InterfaceC18106J {
    @Override // com.google.android.gms.internal.cast.BinderC16555I
    /* JADX INFO: renamed from: s */
    public final boolean mo14776s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 == 1) {
            C9998k c9998k = (C9998k) C16717c0.m20494a(parcel, C9998k.CREATOR);
            parcel.readInt();
            C16717c0.m20497d(parcel);
            ((BinderC18110N) this).f58264f.getClass();
            C20653a c20653aM24089a = C18122c.m24089a(c9998k);
            parcel2.writeNoException();
            if (c20653aM24089a == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            c20653aM24089a.writeToParcel(parcel2, 1);
            return true;
        }
        if (i10 == 2) {
            InterfaceC23743a interfaceC23743aMo24082e = ((BinderC18110N) this).mo24082e();
            parcel2.writeNoException();
            C16717c0.m20496c(parcel2, interfaceC23743aMo24082e);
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
        C9998k c9998k2 = (C9998k) C16717c0.m20494a(parcel, C9998k.CREATOR);
        C18121b c18121b = (C18121b) C16717c0.m20494a(parcel, C18121b.CREATOR);
        C16717c0.m20497d(parcel);
        ((BinderC18110N) this).f58264f.getClass();
        int i11 = c18121b.f58282a;
        C20653a c20653aM24089a2 = C18122c.m24089a(c9998k2);
        parcel2.writeNoException();
        if (c20653aM24089a2 == null) {
            parcel2.writeInt(0);
            return true;
        }
        parcel2.writeInt(1);
        c20653aM24089a2.writeToParcel(parcel2, 1);
        return true;
    }
}
