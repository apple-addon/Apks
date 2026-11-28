package androidx.glance.appwidget.protobuf;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9084d {

    /* JADX INFO: renamed from: a */
    public static final Class<?> f31727a;

    /* JADX INFO: renamed from: b */
    public static final boolean f31728b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f31727a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f31728b = cls2 != null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m12475a() {
        return (f31727a == null || f31728b) ? false : true;
    }
}
