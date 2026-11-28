package p023b;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f34137c = "android$support$customtabs$ICustomTabsService".replace('$', '.');

    /* JADX INFO: renamed from: b.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractBinderC0410a extends Binder implements a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int f34138f = 0;

        /* JADX INFO: renamed from: b.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0411a implements a {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public IBinder f34139f;

            @Override // p023b.a
            public final boolean F3() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f34137c);
                    parcelObtain.writeLong(0L);
                    this.f34139f.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f34139f;
            }
        }
    }

    boolean F3() throws RemoteException;
}
