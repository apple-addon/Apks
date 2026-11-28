package Zg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.String f28540a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.String f28541b = null;

    static {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto L10
            java.lang.String r0 = p385sg.f.a()
            java.lang.String r1 = "myProcessName()"
            kotlin.jvm.internal.l.f(r0, r1)
            goto L20
        L10:
            java.lang.String r0 = android.app.Application.getProcessName()
            if (r0 == 0) goto L17
            goto L20
        L17:
            java.lang.String r0 = p384se.f.a()
            if (r0 == 0) goto L1e
            goto L20
        L1e:
            java.lang.String r0 = ""
        L20:
            java.nio.charset.Charset r1 = Gj.C1150b.f5517b
            byte[] r0 = r0.getBytes(r1)
            java.lang.String r1 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r1 = 10
            java.lang.String r0 = android.util.Base64.encodeToString(r0, r1)
            java.lang.String r1 = "firebase_session_"
            java.lang.String r2 = "_data"
            java.lang.String r2 = F9.j.c(r1, r0, r2)
            Zg.s.f28540a = r2
            java.lang.String r2 = "_settings"
            java.lang.String r0 = F9.j.c(r1, r0, r2)
            Zg.s.f28541b = r0
            return
    }
}
