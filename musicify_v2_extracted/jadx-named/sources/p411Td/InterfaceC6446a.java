package p411Td;

import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import p079Dd.BinderC0846b;
import p079Dd.C0845a;
import p079Dd.C0847c;

/* JADX INFO: renamed from: Td.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC6446a extends IInterface {

    /* JADX INFO: renamed from: Td.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends BinderC0846b implements InterfaceC6446a {

        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ int f21720f = 0;

        /* JADX INFO: renamed from: Td.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C26036a extends C0845a implements InterfaceC6446a {
            @Override // p411Td.InterfaceC6446a
            /* JADX INFO: renamed from: k */
            public final Bundle mo8689k(Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
                int i10 = C0847c.f2854a;
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    try {
                        this.f2853f.transact(1, parcelObtain, parcelObtain2, 0);
                        parcelObtain2.readException();
                        parcelObtain.recycle();
                        Bundle bundle2 = (Bundle) (parcelObtain2.readInt() == 0 ? null : (Parcelable) Bundle.CREATOR.createFromParcel(parcelObtain2));
                        parcelObtain2.recycle();
                        return bundle2;
                    } catch (RuntimeException e10) {
                        parcelObtain2.recycle();
                        throw e10;
                    }
                } catch (Throwable th2) {
                    parcelObtain.recycle();
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    Bundle mo8689k(Bundle bundle) throws RemoteException;
}
