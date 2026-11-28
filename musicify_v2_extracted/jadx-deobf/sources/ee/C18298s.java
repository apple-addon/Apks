package ee;

import android.os.RemoteException;
import de.InterfaceC18108L;
import ge.C18732b;
import java.util.List;

/* JADX INFO: renamed from: ee.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18298s {

    /* JADX INFO: renamed from: a */
    public static final C18732b f58831a = new C18732b("MediaSessionUtils", null);

    /* JADX INFO: renamed from: a */
    public static List m24322a(InterfaceC18108L interfaceC18108L) {
        try {
            return interfaceC18108L.mo24086e();
        } catch (RemoteException unused) {
            f58831a.m24858c("Unable to call %s on %s.", "getNotificationActions", InterfaceC18108L.class.getSimpleName());
            return null;
        }
    }
}
