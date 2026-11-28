package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4853d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<?> f55423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f55424b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f55423a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f55424b = cls2 != null;
    }

    public static boolean a() {
        return (f55423a == null || f55424b) ? false : true;
    }
}
