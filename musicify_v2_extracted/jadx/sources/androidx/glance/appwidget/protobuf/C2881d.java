package androidx.glance.appwidget.protobuf;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2881d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<?> f31263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f31264b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f31263a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f31264b = cls2 != null;
    }

    public static boolean a() {
        return (f31263a == null || f31264b) ? false : true;
    }
}
