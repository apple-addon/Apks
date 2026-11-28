package jk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.util.regex.Pattern f61470e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.util.regex.Pattern f61471f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f61472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f61473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f61474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String[] f61475d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static jk.w a(java.lang.String r12) {
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r12, r0)
                java.util.regex.Pattern r0 = jk.w.f61470e
                java.util.regex.Matcher r0 = r0.matcher(r12)
                boolean r1 = r0.lookingAt()
                r2 = 34
                if (r1 == 0) goto Ld9
                r1 = 1
                java.lang.String r3 = r0.group(r1)
                java.lang.String r4 = "typeSubtype.group(1)"
                kotlin.jvm.internal.l.f(r3, r4)
                java.util.Locale r4 = java.util.Locale.US
                java.lang.String r5 = "US"
                kotlin.jvm.internal.l.f(r4, r5)
                java.lang.String r3 = r3.toLowerCase(r4)
                java.lang.String r5 = "this as java.lang.String).toLowerCase(locale)"
                kotlin.jvm.internal.l.f(r3, r5)
                r6 = 2
                java.lang.String r7 = r0.group(r6)
                java.lang.String r8 = "typeSubtype.group(2)"
                kotlin.jvm.internal.l.f(r7, r8)
                java.lang.String r4 = r7.toLowerCase(r4)
                kotlin.jvm.internal.l.f(r4, r5)
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>()
                java.util.regex.Pattern r7 = jk.w.f61471f
                java.util.regex.Matcher r7 = r7.matcher(r12)
                int r0 = r0.end()
            L4d:
                int r8 = r12.length()
                r9 = 0
                if (r0 >= r8) goto Lcb
                int r8 = r12.length()
                r7.region(r0, r8)
                boolean r8 = r7.lookingAt()
                if (r8 == 0) goto La5
                java.lang.String r0 = r7.group(r1)
                if (r0 != 0) goto L6c
                int r0 = r7.end()
                goto L4d
            L6c:
                java.lang.String r8 = r7.group(r6)
                if (r8 != 0) goto L78
                r8 = 3
                java.lang.String r8 = r7.group(r8)
                goto L9a
            L78:
                java.lang.String r10 = "'"
                boolean r11 = Gj.w.E(r8, r10, r9)
                if (r11 == 0) goto L9a
                boolean r9 = Gj.w.x(r8, r10, r9)
                if (r9 == 0) goto L9a
                int r9 = r8.length()
                if (r9 <= r6) goto L9a
                int r9 = r8.length()
                int r9 = r9 - r1
                java.lang.String r8 = r8.substring(r1, r9)
                java.lang.String r9 = "this as java.lang.String…ing(startIndex, endIndex)"
                kotlin.jvm.internal.l.f(r8, r9)
            L9a:
                r5.add(r0)
                r5.add(r8)
                int r0 = r7.end()
                goto L4d
            La5:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r3 = "Parameter is not formatted correctly: \""
                r1.<init>(r3)
                java.lang.String r0 = r12.substring(r0)
                java.lang.String r3 = "this as java.lang.String).substring(startIndex)"
                kotlin.jvm.internal.l.f(r0, r3)
                r1.append(r0)
                java.lang.String r0 = "\" for: \""
                r1.append(r0)
                java.lang.String r12 = H.C1151a.f(r1, r12, r2)
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r12 = r12.toString()
                r0.<init>(r12)
                throw r0
            Lcb:
                jk.w r0 = new jk.w
                java.lang.String[] r1 = new java.lang.String[r9]
                java.lang.Object[] r1 = r5.toArray(r1)
                java.lang.String[] r1 = (java.lang.String[]) r1
                r0.<init>(r12, r3, r1, r4)
                return r0
            Ld9:
                java.lang.String r0 = "No subtype found for: \""
                java.lang.String r12 = J3.J.c(r2, r0, r12)
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r12 = r12.toString()
                r0.<init>(r12)
                throw r0
        }

        public static jk.w b(java.lang.String r1) {
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r1, r0)
                jk.w r1 = a(r1)     // Catch: java.lang.IllegalArgumentException -> La
                return r1
            La:
                r1 = 0
                return r1
        }
    }

    static {
            java.lang.String r0 = "([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            jk.w.f61470e = r0
            java.lang.String r0 = ";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            jk.w.f61471f = r0
            return
    }

    public w(java.lang.String r1, java.lang.String r2, java.lang.String[] r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.f61472a = r1
            r0.f61473b = r2
            r0.f61474c = r4
            r0.f61475d = r3
            return
    }

    public final java.nio.charset.Charset a(java.nio.charset.Charset r6) {
            r5 = this;
            java.lang.String[] r5 = r5.f61475d
            int r0 = r5.length
            int r0 = r0 + (-1)
            r1 = 0
            r2 = 2
            int r0 = P0.o.k(r1, r0, r2)
            if (r0 < 0) goto L21
        Ld:
            r2 = r5[r1]
            java.lang.String r3 = "charset"
            r4 = 1
            boolean r2 = Gj.w.y(r2, r3, r4)
            if (r2 == 0) goto L1c
            int r1 = r1 + r4
            r5 = r5[r1]
            goto L22
        L1c:
            if (r1 == r0) goto L21
            int r1 = r1 + 2
            goto Ld
        L21:
            r5 = 0
        L22:
            if (r5 != 0) goto L25
            goto L2a
        L25:
            java.nio.charset.Charset r5 = java.nio.charset.Charset.forName(r5)     // Catch: java.lang.IllegalArgumentException -> L2a
            return r5
        L2a:
            return r6
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof jk.w
            if (r0 == 0) goto L12
            jk.w r2 = (jk.w) r2
            java.lang.String r2 = r2.f61472a
            java.lang.String r1 = r1.f61472a
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f61472a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.f61472a
            return r0
    }
}
