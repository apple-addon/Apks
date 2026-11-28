package p014Ae;

import android.os.IBinder;
import android.os.IInterface;
import p227Ke.BinderC3292a;

/* JADX INFO: renamed from: Ae.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC0130b extends BinderC3292a implements InterfaceC0131c {
    public AbstractBinderC0130b() {
        attachInterface(this, "com.google.android.gms.flags.IFlagProvider");
    }

    public static InterfaceC0131c asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        return iInterfaceQueryLocalInterface instanceof InterfaceC0131c ? (InterfaceC0131c) iInterfaceQueryLocalInterface : new C0129a(iBinder);
    }
}
