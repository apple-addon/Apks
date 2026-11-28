package p186ie;

import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Messenger f59829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f59830b;

    public u(IBinder iBinder) throws RemoteException {
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.f59829a = new Messenger(iBinder);
            this.f59830b = null;
        } else {
            if (!Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
                "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor));
                throw new RemoteException();
            }
            this.f59830b = new l(iBinder);
            this.f59829a = null;
        }
    }
}
