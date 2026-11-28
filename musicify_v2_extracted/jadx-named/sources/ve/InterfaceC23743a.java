package ve;

import android.os.IBinder;
import android.os.IInterface;
import p185Ie.BinderC2390i;

/* JADX INFO: renamed from: ve.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC23743a extends IInterface {

    /* JADX INFO: renamed from: ve.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends BinderC2390i implements InterfaceC23743a {
        /* JADX INFO: renamed from: A */
        public static InterfaceC23743a m30097A(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            return iInterfaceQueryLocalInterface instanceof InterfaceC23743a ? (InterfaceC23743a) iInterfaceQueryLocalInterface : new C23745c(iBinder, "com.google.android.gms.dynamic.IObjectWrapper");
        }
    }
}
