package p582ce;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.BinderC16531F;
import com.google.android.gms.internal.cast.BinderC16555I;
import com.google.android.gms.internal.cast.C16717c0;
import com.google.android.gms.internal.cast.InterfaceC16523E;
import java.util.Iterator;
import ve.BinderC23744b;

/* JADX INFO: renamed from: ce.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC10322o extends BinderC16555I {
    @Override // com.google.android.gms.internal.cast.BinderC16555I
    /* JADX INFO: renamed from: s */
    public final boolean mo14776s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 == 1) {
            BinderC23744b binderC23744b = new BinderC23744b((BinderC16531F) this);
            parcel2.writeNoException();
            C16717c0.m20496c(parcel2, binderC23744b);
            return true;
        }
        if (i10 == 2) {
            BinderC16531F binderC16531F = (BinderC16531F) this;
            BinderC16531F.f54332h.m24858c("onAppEnteredForeground", new Object[0]);
            binderC16531F.f54335g = 1;
            Iterator it = binderC16531F.f54334f.iterator();
            while (it.hasNext()) {
                ((InterfaceC16523E) it.next()).mo20380a();
            }
            parcel2.writeNoException();
            return true;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                return false;
            }
            parcel2.writeNoException();
            parcel2.writeInt(12451000);
            return true;
        }
        BinderC16531F binderC16531F2 = (BinderC16531F) this;
        BinderC16531F.f54332h.m24858c("onAppEnteredBackground", new Object[0]);
        binderC16531F2.f54335g = 2;
        Iterator it2 = binderC16531F2.f54334f.iterator();
        while (it2.hasNext()) {
            ((InterfaceC16523E) it2.next()).mo20381b();
        }
        parcel2.writeNoException();
        return true;
    }
}
