package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4884e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<?> f55849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f55850b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f55849a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f55850b = cls2 != null;
    }

    public static boolean a() {
        return (f55849a == null || f55850b) ? false : true;
    }
}
