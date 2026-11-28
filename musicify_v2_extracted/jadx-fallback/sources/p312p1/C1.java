package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.LinkedHashMap f67783a = null;

    static {
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            p312p1.C1.f67783a = r0
            return
    }

    public static final Qj.x0 a(android.content.Context r9) {
            java.util.LinkedHashMap r1 = p312p1.C1.f67783a
            monitor-enter(r1)
            java.lang.Object r0 = r1.get(r9)     // Catch: java.lang.Throwable -> L54
            if (r0 != 0) goto L57
            android.content.ContentResolver r3 = r9.getContentResolver()     // Catch: java.lang.Throwable -> L54
            java.lang.String r0 = "animator_duration_scale"
            android.net.Uri r4 = android.provider.Settings.Global.getUriFor(r0)     // Catch: java.lang.Throwable -> L54
            r0 = 0
            r2 = -1
            r5 = 6
            Pj.c r6 = Pj.k.a(r2, r5, r0)     // Catch: java.lang.Throwable -> L54
            android.os.Looper r0 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L54
            android.os.Handler r0 = android.os.Handler.createAsync(r0)     // Catch: java.lang.Throwable -> L54
            p1.B1 r5 = new p1.B1     // Catch: java.lang.Throwable -> L54
            r5.<init>(r6, r0)     // Catch: java.lang.Throwable -> L54
            p1.A1 r2 = new p1.A1     // Catch: java.lang.Throwable -> L54
            r8 = 0
            r7 = r9
            r2.<init>(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L54
            Qj.m0 r9 = new Qj.m0     // Catch: java.lang.Throwable -> L54
            r9.<init>(r2)     // Catch: java.lang.Throwable -> L54
            Uj.d r0 = Nj.H.b()     // Catch: java.lang.Throwable -> L54
            r2 = 3
            Qj.w0 r2 = Qj.u0.a.a(r2)     // Catch: java.lang.Throwable -> L54
            android.content.ContentResolver r3 = r7.getContentResolver()     // Catch: java.lang.Throwable -> L54
            java.lang.String r4 = "animator_duration_scale"
            r5 = 1065353216(0x3f800000, float:1.0)
            float r3 = android.provider.Settings.Global.getFloat(r3, r4, r5)     // Catch: java.lang.Throwable -> L54
            java.lang.Float r3 = java.lang.Float.valueOf(r3)     // Catch: java.lang.Throwable -> L54
            Qj.l0 r0 = com.apple.android.music.library3.Q0.E(r9, r0, r2, r3)     // Catch: java.lang.Throwable -> L54
            r1.put(r7, r0)     // Catch: java.lang.Throwable -> L54
            goto L57
        L54:
            r0 = move-exception
            r9 = r0
            goto L5b
        L57:
            Qj.x0 r0 = (Qj.x0) r0     // Catch: java.lang.Throwable -> L54
            monitor-exit(r1)
            return r0
        L5b:
            monitor-exit(r1)
            throw r9
    }

    public static final p506z0.AbstractC7007x b(android.view.View r1) {
            r0 = 2131361994(0x7f0a00ca, float:1.8343756E38)
            java.lang.Object r1 = r1.getTag(r0)
            boolean r0 = r1 instanceof p506z0.AbstractC7007x
            if (r0 == 0) goto Le
            z0.x r1 = (p506z0.AbstractC7007x) r1
            return r1
        Le:
            r1 = 0
            return r1
    }
}
