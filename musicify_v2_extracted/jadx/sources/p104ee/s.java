package p104ee;

import android.os.RemoteException;
import java.util.List;
import p082de.L;
import p146ge.C4993b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4993b f57311a = new C4993b("MediaSessionUtils", null);

    public static List a(L l) {
        try {
            return l.e();
        } catch (RemoteException unused) {
            f57311a.c("Unable to call %s on %s.", "getNotificationActions", L.class.getSimpleName());
            return null;
        }
    }
}
