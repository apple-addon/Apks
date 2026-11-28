package p020ai;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r {
    public static final ai.q.a a(java.lang.Throwable r1) {
            java.lang.String r0 = "exception"
            kotlin.jvm.internal.l.g(r1, r0)
            ai.q$a r0 = new ai.q$a
            r0.<init>(r1)
            return r0
    }

    public static final void b(java.lang.Object r1) {
            boolean r0 = r1 instanceof ai.q.a
            if (r0 != 0) goto L5
            return
        L5:
            ai.q$a r1 = (ai.q.a) r1
            java.lang.Throwable r1 = r1.f29112a
            throw r1
    }
}
