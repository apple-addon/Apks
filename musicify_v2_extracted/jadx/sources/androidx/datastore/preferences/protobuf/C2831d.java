package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2831d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<?> f30650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f30651b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f30650a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f30651b = cls2 != null;
    }

    public static boolean a() {
        return (f30650a == null || f30651b) ? false : true;
    }
}
