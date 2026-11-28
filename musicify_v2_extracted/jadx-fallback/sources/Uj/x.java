package Uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f22963a = 0;

    static {
            java.lang.Exception r0 = new java.lang.Exception
            r0.<init>()
            java.lang.Class<a.a> r1 = p002a.a.class
            java.lang.String r1 = r1.getSimpleName()
            java.lang.StackTraceElement[] r0 = r0.getStackTrace()
            r2 = 0
            r0 = r0[r2]
            java.lang.StackTraceElement r2 = new java.lang.StackTraceElement
            java.lang.String r3 = "_COROUTINE."
            java.lang.String r1 = r3.concat(r1)
            java.lang.String r3 = r0.getFileName()
            int r0 = r0.getLineNumber()
            java.lang.String r4 = "_"
            r2.<init>(r1, r4, r3, r0)
            java.lang.Class<gi.a> r0 = p150gi.a.class
            java.lang.String r0 = r0.getCanonicalName()     // Catch: java.lang.Throwable -> L2e
            goto L33
        L2e:
            r0 = move-exception
            ai.q$a r0 = p020ai.r.a(r0)
        L33:
            java.lang.Throwable r1 = p020ai.q.a(r0)
            if (r1 != 0) goto L3a
            goto L3c
        L3a:
            java.lang.String r0 = "kotlin.coroutines.jvm.internal.BaseContinuationImpl"
        L3c:
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Class<Uj.x> r0 = Uj.x.class
            java.lang.String r0 = r0.getCanonicalName()     // Catch: java.lang.Throwable -> L45
            goto L4a
        L45:
            r0 = move-exception
            ai.q$a r0 = p020ai.r.a(r0)
        L4a:
            java.lang.Throwable r1 = p020ai.q.a(r0)
            if (r1 != 0) goto L51
            goto L53
        L51:
            java.lang.String r0 = "kotlinx.coroutines.internal.StackTraceRecoveryKt"
        L53:
            java.lang.String r0 = (java.lang.String) r0
            return
    }
}
