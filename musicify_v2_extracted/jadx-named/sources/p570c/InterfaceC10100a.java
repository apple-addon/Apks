package p570c;

import android.app.Notification;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: c.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC10100a extends IInterface {

    /* JADX INFO: renamed from: d */
    public static final String f36919d = "android$support$v4$app$INotificationSideChannel".replace('$', '.');

    /* JADX INFO: renamed from: c.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends Binder implements InterfaceC10100a {

        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ int f36920f = 0;

        /* JADX INFO: renamed from: c.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C26135a implements InterfaceC10100a {

            /* JADX INFO: renamed from: f */
            public IBinder f36921f;

            @Override // p570c.InterfaceC10100a
            /* JADX INFO: renamed from: V0 */
            public final void mo14490V0(String str, Notification notification) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC10100a.f36919d);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(41251);
                    parcelObtain.writeString(null);
                    parcelObtain.writeInt(1);
                    notification.writeToParcel(parcelObtain, 0);
                    this.f36921f.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f36921f;
            }
        }
    }

    /* JADX INFO: renamed from: V0 */
    void mo14490V0(String str, Notification notification) throws RemoteException;
}
