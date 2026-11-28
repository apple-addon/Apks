package p139g7;

import Gj.A;
import Gj.C1150b;
import android.content.Context;
import android.provider.Settings;
import java.io.File;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f58661a;

    public d(Context context) {
        this.f58661a = context;
    }

    public final byte[] a() {
        String strT;
        String string = Settings.Secure.getString(this.f58661a.getContentResolver(), "android_id");
        if (string.length() < 8) {
            string = null;
        }
        if (string == null || (strT = A.T(string, 16, '0')) == null) {
            return new byte[0];
        }
        byte[] bytes = strT.getBytes(C1150b.f5517b);
        l.f(bytes, "getBytes(...)");
        return bytes;
    }

    public final File b() {
        File filesDir = this.f58661a.getFilesDir();
        l.f(filesDir, "getFilesDir(...)");
        return filesDir;
    }
}
