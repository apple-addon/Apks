package ie;

import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: renamed from: ie.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19166u {

    /* JADX INFO: renamed from: a */
    public final Messenger f61397a;

    /* JADX INFO: renamed from: b */
    public final C19157l f61398b;

    public C19166u(IBinder iBinder) throws RemoteException {
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.f61397a = new Messenger(iBinder);
            this.f61398b = null;
        } else {
            if (!Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
                "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor));
                throw new RemoteException();
            }
            this.f61398b = new C19157l(iBinder);
            this.f61397a = null;
        }
    }
}
