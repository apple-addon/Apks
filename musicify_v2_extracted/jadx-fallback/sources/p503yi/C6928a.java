package p503yi;

/* JADX INFO: renamed from: yi.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6928a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f85703a = 0;

    static {
            java.lang.String r0 = "java.lang.ClassValue"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.Throwable -> L7
            goto Lc
        L7:
            r0 = move-exception
            ai.q$a r0 = p020ai.r.a(r0)
        Lc:
            boolean r1 = r0 instanceof ai.q.a
            if (r1 != 0) goto L14
            java.lang.Class r0 = (java.lang.Class) r0
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
        L14:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            boolean r2 = r0 instanceof ai.q.a
            if (r2 == 0) goto L1b
            r0 = r1
        L1b:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            return
    }
}
