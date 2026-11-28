package kotlin.jvm.internal;

import ai.C8522E;
import java.util.Arrays;
import p006A6.C0087m;
import p118F9.C1364j;

/* JADX INFO: renamed from: kotlin.jvm.internal.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19981l {

    /* JADX INFO: renamed from: kotlin.jvm.internal.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m26519a(float f10, Float f11) {
        return f11 != null && f10 == f11.floatValue();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m26520b(Float f10, float f11) {
        return f10 != null && f10.floatValue() == f11;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m26521c(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: d */
    public static void m26522d(Object obj) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException();
        m26529k(nullPointerException, C19981l.class.getName());
        throw nullPointerException;
    }

    /* JADX INFO: renamed from: e */
    public static void m26523e(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str);
        m26529k(nullPointerException, C19981l.class.getName());
        throw nullPointerException;
    }

    /* JADX INFO: renamed from: f */
    public static void m26524f(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str.concat(" must not be null"));
        m26529k(nullPointerException, C19981l.class.getName());
        throw nullPointerException;
    }

    /* JADX INFO: renamed from: g */
    public static void m26525g(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(m26528j(str));
        m26529k(nullPointerException, C19981l.class.getName());
        throw nullPointerException;
    }

    /* JADX INFO: renamed from: h */
    public static int m26526h(int i10, int i11) {
        if (i10 < i11) {
            return -1;
        }
        return i10 == i11 ? 0 : 1;
    }

    /* JADX INFO: renamed from: i */
    public static int m26527i(long j10, long j11) {
        if (j10 < j11) {
            return -1;
        }
        return j10 == j11 ? 0 : 1;
    }

    /* JADX INFO: renamed from: j */
    public static String m26528j(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String name = C19981l.class.getName();
        int i10 = 0;
        while (!stackTrace[i10].getClassName().equals(name)) {
            i10++;
        }
        while (stackTrace[i10].getClassName().equals(name)) {
            i10++;
        }
        StackTraceElement stackTraceElement = stackTrace[i10];
        StringBuilder sbM226b = C0087m.m226b("Parameter specified as non-null is null: method ", stackTraceElement.getClassName(), ".", stackTraceElement.getMethodName(), ", parameter ");
        sbM226b.append(str);
        return sbM226b.toString();
    }

    /* JADX INFO: renamed from: k */
    public static void m26529k(RuntimeException runtimeException, String str) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i10 = -1;
        for (int i11 = 0; i11 < length; i11++) {
            if (str.equals(stackTrace[i11].getClassName())) {
                i10 = i11;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i10 + 1, length));
    }

    /* JADX INFO: renamed from: l */
    public static void m26530l() {
        throw new UnsupportedOperationException("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    /* JADX INFO: renamed from: m */
    public static void m26531m(String str) {
        C8522E c8522e = new C8522E(C1364j.m2297c("lateinit property ", str, " has not been initialized"));
        m26529k(c8522e, C19981l.class.getName());
        throw c8522e;
    }
}
