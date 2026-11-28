package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17738d {

    /* JADX INFO: renamed from: a */
    public static final Class<?> f56897a;

    /* JADX INFO: renamed from: b */
    public static final boolean f56898b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f56897a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f56898b = cls2 != null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m22692a() {
        return (f56897a == null || f56898b) ? false : true;
    }
}
