package Wi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f25152a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static Wi.x a(p065cj.d r3) {
                boolean r0 = r3 instanceof cj.d.b
                java.lang.String r1 = "desc"
                java.lang.String r2 = "name"
                if (r0 == 0) goto L1e
                cj.d$b r3 = (cj.d.b) r3
                java.lang.String r0 = r3.f37351a
                kotlin.jvm.internal.l.g(r0, r2)
                java.lang.String r3 = r3.f37352b
                kotlin.jvm.internal.l.g(r3, r1)
                Wi.x r1 = new Wi.x
                java.lang.String r3 = r0.concat(r3)
                r1.<init>(r3)
                return r1
            L1e:
                boolean r0 = r3 instanceof cj.d.a
                if (r0 == 0) goto L48
                cj.d$a r3 = (cj.d.a) r3
                java.lang.String r0 = r3.f37349a
                kotlin.jvm.internal.l.g(r0, r2)
                java.lang.String r3 = r3.f37350b
                kotlin.jvm.internal.l.g(r3, r1)
                Wi.x r1 = new Wi.x
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                r2.append(r0)
                r0 = 35
                r2.append(r0)
                r2.append(r3)
                java.lang.String r3 = r2.toString()
                r1.<init>(r3)
                return r1
            L48:
                ai.n r3 = new ai.n
                r3.<init>()
                throw r3
        }
    }

    public x(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f25152a = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof Wi.x
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Wi.x r4 = (Wi.x) r4
            java.lang.String r3 = r3.f25152a
            java.lang.String r4 = r4.f25152a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f25152a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MemberSignature(signature="
            r0.<init>(r1)
            java.lang.String r2 = r2.f25152a
            r1 = 41
            java.lang.String r2 = H.C1151a.f(r0, r2, r1)
            return r2
    }
}
