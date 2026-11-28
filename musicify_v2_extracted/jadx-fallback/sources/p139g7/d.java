package p139g7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f58661a;

    public d(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            r0.f58661a = r1
            return
    }

    public final byte[] a() {
            r2 = this;
            android.content.Context r2 = r2.f58661a
            android.content.ContentResolver r2 = r2.getContentResolver()
            java.lang.String r0 = "android_id"
            java.lang.String r2 = android.provider.Settings.Secure.getString(r2, r0)
            int r0 = r2.length()
            r1 = 8
            if (r0 >= r1) goto L15
            r2 = 0
        L15:
            if (r2 == 0) goto L2d
            r0 = 16
            r1 = 48
            java.lang.String r2 = Gj.A.T(r2, r0, r1)
            if (r2 == 0) goto L2d
            java.nio.charset.Charset r0 = Gj.C1150b.f5517b
            byte[] r2 = r2.getBytes(r0)
            java.lang.String r0 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
        L2d:
            r2 = 0
            byte[] r2 = new byte[r2]
            return r2
    }

    public final java.io.File b() {
            r1 = this;
            android.content.Context r1 = r1.f58661a
            java.io.File r1 = r1.getFilesDir()
            java.lang.String r0 = "getFilesDir(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }
}
