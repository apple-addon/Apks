package hk;

/* JADX INFO: renamed from: hk.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5025g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f59350a = 0;

    static {
            r0 = 0
            java.lang.String r1 = "kotlinx.serialization.json.pool.size"
            java.lang.String r1 = java.lang.System.getProperty(r1)     // Catch: java.lang.Throwable -> Le
            if (r1 == 0) goto L10
            java.lang.Integer r1 = Gj.v.q(r1)     // Catch: java.lang.Throwable -> Le
            goto L16
        Le:
            r1 = move-exception
            goto L12
        L10:
            r1 = r0
            goto L16
        L12:
            ai.q$a r1 = p020ai.r.a(r1)
        L16:
            boolean r2 = r1 instanceof ai.q.a
            if (r2 == 0) goto L1b
            goto L1c
        L1b:
            r0 = r1
        L1c:
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L25
            int r0 = r0.intValue()
            goto L27
        L25:
            r0 = 2097152(0x200000, float:2.938736E-39)
        L27:
            hk.C5025g.f59350a = r0
            return
    }
}
