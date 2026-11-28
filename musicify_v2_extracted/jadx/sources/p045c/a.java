package p045c;

import android.app.Notification;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f36355d = "android$support$v4$app$INotificationSideChannel".replace('$', '.');

    /* JADX INFO: renamed from: c.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractBinderC0443a extends Binder implements a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int f36356f = 0;

        /* JADX INFO: renamed from: c.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0444a implements a {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public IBinder f36357f;

            @Override // p045c.a
            public final void V0(String str, Notification notification) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f36355d);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(41251);
                    parcelObtain.writeString(null);
                    parcelObtain.writeInt(1);
                    notification.writeToParcel(parcelObtain, 0);
                    this.f36357f.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f36357f;
            }
        }
    }

    void V0(String str, Notification notification) throws RemoteException;
}
