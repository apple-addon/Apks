package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8922d {

    /* JADX INFO: renamed from: a */
    public static final Class<?> f31105a;

    /* JADX INFO: renamed from: b */
    public static final boolean f31106b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f31105a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f31106b = cls2 != null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m11809a() {
        return (f31105a == null || f31106b) ? false : true;
    }
}
