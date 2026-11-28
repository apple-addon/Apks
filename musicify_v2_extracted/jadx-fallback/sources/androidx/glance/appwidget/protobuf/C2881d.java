package androidx.glance.appwidget.protobuf;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2881d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.Class<?> f31263a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f31264b = false;

    static {
            java.lang.String r0 = "libcore.io.Memory"
            r1 = 0
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.Throwable -> L8
            goto L9
        L8:
            r0 = r1
        L9:
            androidx.glance.appwidget.protobuf.C2881d.f31263a = r0
            java.lang.String r0 = "org.robolectric.Robolectric"
            java.lang.Class r1 = java.lang.Class.forName(r0)     // Catch: java.lang.Throwable -> L11
        L11:
            if (r1 == 0) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            androidx.glance.appwidget.protobuf.C2881d.f31264b = r0
            return
    }

    public static boolean a() {
            java.lang.Class<?> r0 = androidx.glance.appwidget.protobuf.C2881d.f31263a
            if (r0 == 0) goto La
            boolean r0 = androidx.glance.appwidget.protobuf.C2881d.f31264b
            if (r0 != 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }
}
