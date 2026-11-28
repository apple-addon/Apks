package ie;

import android.util.Log;
import java.util.Objects;

/* JADX INFO: renamed from: ie.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19156k extends ClassLoader {
    @Override // java.lang.ClassLoader
    public final Class loadClass(String str, boolean z10) throws ClassNotFoundException {
        if (!Objects.equals(str, "com.google.android.gms.iid.MessengerCompat")) {
            return super.loadClass(str, z10);
        }
        Log.isLoggable("CloudMessengerCompat", 3);
        return C19157l.class;
    }
}
