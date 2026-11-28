package p557b;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: b.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC9580a extends IInterface {

    /* JADX INFO: renamed from: c */
    public static final String f34658c = "android$support$customtabs$ICustomTabsService".replace('$', '.');

    /* JADX INFO: renamed from: b.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends Binder implements InterfaceC9580a {

        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ int f34659f = 0;

        /* JADX INFO: renamed from: b.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C26115a implements InterfaceC9580a {

            /* JADX INFO: renamed from: f */
            public IBinder f34660f;

            @Override // p557b.InterfaceC9580a
            /* JADX INFO: renamed from: F3 */
            public final boolean mo13959F3() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC9580a.f34658c);
                    parcelObtain.writeLong(0L);
                    this.f34660f.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f34660f;
            }
        }
    }

    /* JADX INFO: renamed from: F3 */
    boolean mo13959F3() throws RemoteException;
}
