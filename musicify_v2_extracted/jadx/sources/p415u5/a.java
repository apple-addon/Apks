package p415u5;

import android.os.Trace;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final void a(int i10, String methodName) {
        l.g(methodName, "methodName");
        Trace.beginAsyncSection(d(methodName), i10);
    }

    public static final void b(String label) {
        l.g(label, "label");
        Trace.beginSection(d(label));
    }

    public static final void c(int i10, String methodName) {
        l.g(methodName, "methodName");
        Trace.endAsyncSection(d(methodName), i10);
    }

    public static String d(String str) {
        String str2 = str.length() <= 127 ? str : null;
        if (str2 != null) {
            return str2;
        }
        String strSubstring = str.substring(0, 127);
        l.f(strSubstring, "substring(...)");
        return strSubstring;
    }
}
