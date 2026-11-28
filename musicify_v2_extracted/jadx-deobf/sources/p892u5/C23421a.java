package p892u5;

import android.os.Trace;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: u5.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23421a {
    /* JADX INFO: renamed from: a */
    public static final void m29713a(int i10, String methodName) {
        C19981l.m26525g(methodName, "methodName");
        Trace.beginAsyncSection(m29716d(methodName), i10);
    }

    /* JADX INFO: renamed from: b */
    public static final void m29714b(String label) {
        C19981l.m26525g(label, "label");
        Trace.beginSection(m29716d(label));
    }

    /* JADX INFO: renamed from: c */
    public static final void m29715c(int i10, String methodName) {
        C19981l.m26525g(methodName, "methodName");
        Trace.endAsyncSection(m29716d(methodName), i10);
    }

    /* JADX INFO: renamed from: d */
    public static String m29716d(String str) {
        String str2 = str.length() <= 127 ? str : null;
        if (str2 != null) {
            return str2;
        }
        String strSubstring = str.substring(0, 127);
        C19981l.m26524f(strSubstring, "substring(...)");
        return strSubstring;
    }
}
