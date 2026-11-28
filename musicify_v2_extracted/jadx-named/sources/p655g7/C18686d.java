package p655g7;

import android.content.Context;
import android.provider.Settings;
import java.io.File;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p149Gj.C1711b;

/* JADX INFO: renamed from: g7.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18686d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f60216a;

    public C18686d(Context context) {
        this.f60216a = context;
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m24818a() {
        String strM2863T;
        String string = Settings.Secure.getString(this.f60216a.getContentResolver(), "android_id");
        if (string.length() < 8) {
            string = null;
        }
        if (string == null || (strM2863T = C1708A.m2863T(string, 16, '0')) == null) {
            return new byte[0];
        }
        byte[] bytes = strM2863T.getBytes(C1711b.f5563b);
        C19981l.m26524f(bytes, "getBytes(...)");
        return bytes;
    }

    /* JADX INFO: renamed from: b */
    public final File m24819b() {
        File filesDir = this.f60216a.getFilesDir();
        C19981l.m26524f(filesDir, "getFilesDir(...)");
        return filesDir;
    }
}
