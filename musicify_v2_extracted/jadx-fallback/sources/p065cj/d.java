package p065cj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p065cj.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f37349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f37350b;

        public a(java.lang.String r2, java.lang.String r3) {
                r1 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "desc"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.f37349a = r2
                r1.f37350b = r3
                return
        }

        @Override // p065cj.d
        public final java.lang.String a() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = r2.f37349a
                r0.append(r1)
                r1 = 58
                r0.append(r1)
                java.lang.String r2 = r2.f37350b
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof cj.d.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                cj.d$a r5 = (cj.d.a) r5
                java.lang.String r1 = r5.f37349a
                java.lang.String r3 = r4.f37349a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r4 = r4.f37350b
                java.lang.String r5 = r5.f37350b
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                java.lang.String r0 = r1.f37349a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                java.lang.String r1 = r1.f37350b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p065cj.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f37351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f37352b;

        public b(java.lang.String r2, java.lang.String r3) {
                r1 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "desc"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.f37351a = r2
                r1.f37352b = r3
                return
        }

        @Override // p065cj.d
        public final java.lang.String a() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = r2.f37351a
                r0.append(r1)
                java.lang.String r2 = r2.f37352b
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof cj.d.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                cj.d$b r5 = (cj.d.b) r5
                java.lang.String r1 = r5.f37351a
                java.lang.String r3 = r4.f37351a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r4 = r4.f37352b
                java.lang.String r5 = r5.f37352b
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                java.lang.String r0 = r1.f37351a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                java.lang.String r1 = r1.f37352b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }
    }

    public d() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract java.lang.String a();

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.a()
            return r0
    }
}
