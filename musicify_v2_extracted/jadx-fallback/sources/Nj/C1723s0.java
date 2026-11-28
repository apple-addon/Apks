package Nj;

/* JADX INFO: renamed from: Nj.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1723s0 extends java.util.concurrent.CancellationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient Nj.C1733x0 f13654a;

    public C1723s0(java.lang.String r1, java.lang.Throwable r2, Nj.C1733x0 r3) {
            r0 = this;
            r0.<init>(r1)
            r0.f13654a = r3
            if (r2 == 0) goto La
            r0.initCause(r2)
        La:
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 == r2) goto L39
            boolean r0 = r3 instanceof Nj.C1723s0
            if (r0 == 0) goto L37
            Nj.s0 r3 = (Nj.C1723s0) r3
            java.lang.String r0 = r3.getMessage()
            java.lang.String r1 = r2.getMessage()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L37
            Nj.x0 r0 = r3.f13654a
            if (r0 != 0) goto L1c
            Nj.C0 r0 = Nj.C0.f13560a
        L1c:
            Nj.x0 r1 = r2.f13654a
            if (r1 != 0) goto L22
            Nj.C0 r1 = Nj.C0.f13560a
        L22:
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L37
            java.lang.Throwable r3 = r3.getCause()
            java.lang.Throwable r2 = r2.getCause()
            boolean r2 = kotlin.jvm.internal.l.c(r3, r2)
            if (r2 == 0) goto L37
            goto L39
        L37:
            r2 = 0
            return r2
        L39:
            r2 = 1
            return r2
    }

    @Override // java.lang.Throwable
    public final java.lang.Throwable fillInStackTrace() {
            r1 = this;
            r0 = 0
            java.lang.StackTraceElement[] r0 = new java.lang.StackTraceElement[r0]
            r1.setStackTrace(r0)
            return r1
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.getMessage()
            kotlin.jvm.internal.l.d(r0)
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            Nj.x0 r1 = r3.f13654a
            if (r1 != 0) goto L13
            Nj.C0 r1 = Nj.C0.f13560a
        L13:
            r2 = 0
            if (r1 == 0) goto L1b
            int r1 = r1.hashCode()
            goto L1c
        L1b:
            r1 = r2
        L1c:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Throwable r3 = r3.getCause()
            if (r3 == 0) goto L29
            int r2 = r3.hashCode()
        L29:
            int r0 = r0 + r2
            return r0
    }

    @Override // java.lang.Throwable
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = super.toString()
            r0.append(r1)
            java.lang.String r1 = "; job="
            r0.append(r1)
            Nj.x0 r2 = r2.f13654a
            if (r2 != 0) goto L17
            Nj.C0 r2 = Nj.C0.f13560a
        L17:
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
