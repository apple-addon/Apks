package p020ai;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p287ni.b
public final class q<T> implements java.io.Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f29111a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.io.Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Throwable f29112a;

        public a(java.lang.Throwable r2) {
                r1 = this;
                java.lang.String r0 = "exception"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f29112a = r2
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof ai.q.a
                if (r0 == 0) goto L12
                ai.q$a r2 = (ai.q.a) r2
                java.lang.Throwable r2 = r2.f29112a
                java.lang.Throwable r1 = r1.f29112a
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                if (r1 == 0) goto L12
                r1 = 1
                return r1
            L12:
                r1 = 0
                return r1
        }

        public final int hashCode() {
                r0 = this;
                java.lang.Throwable r0 = r0.f29112a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Failure("
                r0.<init>(r1)
                java.lang.Throwable r2 = r2.f29112a
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    public /* synthetic */ q(java.lang.Object r1) {
            r0 = this;
            r0.<init>()
            r0.f29111a = r1
            return
    }

    public static final java.lang.Throwable a(java.lang.Object r1) {
            boolean r0 = r1 instanceof ai.q.a
            if (r0 == 0) goto L9
            ai.q$a r1 = (ai.q.a) r1
            java.lang.Throwable r1 = r1.f29112a
            return r1
        L9:
            r1 = 0
            return r1
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p020ai.q
            if (r0 != 0) goto L5
            goto L11
        L5:
            ai.q r2 = (p020ai.q) r2
            java.lang.Object r2 = r2.f29111a
            java.lang.Object r1 = r1.f29111a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L13
        L11:
            r1 = 0
            return r1
        L13:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.lang.Object r0 = r0.f29111a
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.Object r2 = r2.f29111a
            boolean r0 = r2 instanceof ai.q.a
            if (r0 == 0) goto Ld
            ai.q$a r2 = (ai.q.a) r2
            java.lang.String r2 = r2.toString()
            return r2
        Ld:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Success("
            r0.<init>(r1)
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
