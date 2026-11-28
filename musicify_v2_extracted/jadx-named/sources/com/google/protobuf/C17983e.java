package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17983e {

    /* JADX INFO: renamed from: a */
    public static final Class<?> f57327a;

    /* JADX INFO: renamed from: b */
    public static final boolean f57328b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f57327a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f57328b = cls2 != null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m23430a() {
        return (f57327a == null || f57328b) ? false : true;
    }
}
