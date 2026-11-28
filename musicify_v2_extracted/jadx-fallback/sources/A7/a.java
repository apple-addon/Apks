package A7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface a {

    /* JADX INFO: renamed from: A7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0004a implements A7.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f348b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f349c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f350d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.lang.String f351e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.util.ArrayList f352f;

        public C0004a(int r1, long r2, boolean r4, java.lang.String r5, java.lang.String r6, java.util.ArrayList r7) {
                r0 = this;
                r0.<init>()
                r0.f347a = r1
                r0.f348b = r2
                r0.f349c = r4
                r0.f350d = r5
                r0.f351e = r6
                r0.f352f = r7
                return
        }

        @Override // A7.a
        public final long a() {
                r2 = this;
                long r0 = r2.f348b
                return r0
        }

        @Override // A7.a
        public final int b() {
                r0 = this;
                int r0 = r0.f347a
                return r0
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                if (r4 != r5) goto L3
                goto L43
            L3:
                boolean r0 = r5 instanceof A7.a.C0004a
                if (r0 != 0) goto L8
                goto L41
            L8:
                A7.a$a r5 = (A7.a.C0004a) r5
                int r0 = r5.f347a
                int r1 = r4.f347a
                if (r1 == r0) goto L11
                goto L41
            L11:
                long r0 = r4.f348b
                long r2 = r5.f348b
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 == 0) goto L1a
                goto L41
            L1a:
                boolean r0 = r4.f349c
                boolean r1 = r5.f349c
                if (r0 == r1) goto L21
                goto L41
            L21:
                java.lang.String r0 = r4.f350d
                java.lang.String r1 = r5.f350d
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L2c
                goto L41
            L2c:
                java.lang.String r0 = r4.f351e
                java.lang.String r1 = r5.f351e
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L37
                goto L41
            L37:
                java.util.ArrayList r4 = r4.f352f
                java.util.ArrayList r5 = r5.f352f
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L43
            L41:
                r4 = 0
                return r4
            L43:
                r4 = 1
                return r4
        }

        public final int hashCode() {
                r4 = this;
                int r0 = r4.f347a
                int r0 = java.lang.Integer.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                long r2 = r4.f348b
                int r0 = F9.h.b(r0, r1, r2)
                boolean r2 = r4.f349c
                int r0 = F9.j.b(r0, r1, r2)
                r2 = 0
                java.lang.String r3 = r4.f350d
                if (r3 != 0) goto L1c
                r3 = r2
                goto L20
            L1c:
                int r3 = r3.hashCode()
            L20:
                int r0 = r0 + r3
                int r0 = r0 * r1
                java.lang.String r3 = r4.f351e
                if (r3 != 0) goto L28
                r3 = r2
                goto L2c
            L28:
                int r3 = r3.hashCode()
            L2c:
                int r0 = r0 + r3
                int r0 = r0 * r1
                java.util.ArrayList r4 = r4.f352f
                if (r4 != 0) goto L33
                goto L37
            L33:
                int r2 = r4.hashCode()
            L37:
                int r0 = r0 + r2
                return r0
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "AlbumFooter(trackCount="
                r0.<init>(r1)
                int r1 = r3.f347a
                r0.append(r1)
                java.lang.String r1 = ", durationInMillis="
                r0.append(r1)
                long r1 = r3.f348b
                r0.append(r1)
                java.lang.String r1 = ", isDigitalMasters="
                r0.append(r1)
                boolean r1 = r3.f349c
                r0.append(r1)
                java.lang.String r1 = ", releaseDate="
                r0.append(r1)
                java.lang.String r1 = r3.f350d
                r0.append(r1)
                java.lang.String r1 = ", copyright="
                r0.append(r1)
                java.lang.String r1 = r3.f351e
                r0.append(r1)
                java.lang.String r1 = ", recordLabels="
                r0.append(r1)
                java.util.ArrayList r3 = r3.f352f
                r0.append(r3)
                java.lang.String r3 = ")"
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    long a();

    int b();
}
