package p060ce;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C4369c0;
import com.google.android.gms.internal.cast.I;
import java.util.Objects;
import p441ve.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L extends I {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractC3212l f37206f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(AbstractC3212l abstractC3212l) {
        super("com.google.android.gms.cast.framework.ISessionProvider");
        Objects.requireNonNull(abstractC3212l);
        this.f37206f = abstractC3212l;
    }

    @Override // com.google.android.gms.internal.cast.I
    public final boolean s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        AbstractC3212l abstractC3212l = this.f37206f;
        if (i10 == 1) {
            String string = parcel.readString();
            C4369c0.d(parcel);
            C3205e c3205eA = abstractC3212l.a(string);
            a aVarE = null;
            D d10 = c3205eA.f37270a;
            if (d10 != null) {
                try {
                    aVarE = d10.e();
                } catch (RemoteException unused) {
                    AbstractC3209i.f37269b.b("Unable to call %s on %s.", "getWrappedObject", D.class.getSimpleName());
                }
            }
            parcel2.writeNoException();
            C4369c0.c(parcel2, aVarE);
            return true;
        }
        if (i10 == 2) {
            boolean zB = abstractC3212l.b();
            parcel2.writeNoException();
            int i11 = C4369c0.f53090a;
            parcel2.writeInt(zB ? 1 : 0);
            return true;
        }
        if (i10 == 3) {
            String str = abstractC3212l.f37275b;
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
