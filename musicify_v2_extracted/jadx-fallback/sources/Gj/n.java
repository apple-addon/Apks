package Gj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements java.io.Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.regex.Pattern f5566a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.io.Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f5567a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f5568b;

        public a(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f5567a = r1
                r0.f5568b = r2
                return
        }

        private final java.lang.Object readResolve() {
                r2 = this;
                Gj.n r0 = new Gj.n
                java.lang.String r1 = r2.f5567a
                int r2 = r2.f5568b
                java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r1, r2)
                java.lang.String r1 = "compile(...)"
                kotlin.jvm.internal.l.f(r2, r1)
                r0.<init>(r2)
                return r0
        }
    }

    public n(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "pattern"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            java.lang.String r0 = "compile(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            r1.<init>()
            r1.f5566a = r2
            return
    }

    public n(java.lang.String r2, Gj.q r3) {
            r1 = this;
            java.lang.String r0 = "pattern"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "option"
            kotlin.jvm.internal.l.g(r3, r0)
            int r3 = r3.a()
            r0 = r3 & 2
            if (r0 == 0) goto L14
            r3 = r3 | 64
        L14:
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2, r3)
            java.lang.String r3 = "compile(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            r1.<init>()
            r1.f5566a = r2
            return
    }

    public n(java.util.regex.Pattern r1) {
            r0 = this;
            r0.<init>()
            r0.f5566a = r1
            return
    }

    public static Fj.g c(Gj.n r3, java.lang.String r4) {
            r3.getClass()
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r4.length()
            if (r0 < 0) goto L21
            Gj.m r0 = new Gj.m
            r1 = 0
            r0.<init>(r3, r1, r4)
            Gj.o r3 = Gj.o.f5569a
            java.lang.String r4 = "nextFunction"
            kotlin.jvm.internal.l.g(r3, r4)
            Fj.g r4 = new Fj.g
            r4.<init>(r0, r3)
            return r4
        L21:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.String r0 = "Start index out of bounds: "
            r1 = 0
            java.lang.String r2 = ", input length: "
            java.lang.StringBuilder r0 = J3.C1334e.c(r1, r0, r2)
            int r4 = r4.length()
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r3.<init>(r4)
            throw r3
    }

    private final java.lang.Object writeReplace() {
            r3 = this;
            Gj.n$a r0 = new Gj.n$a
            java.util.regex.Pattern r3 = r3.f5566a
            java.lang.String r1 = r3.pattern()
            java.lang.String r2 = "pattern(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            int r3 = r3.flags()
            r0.<init>(r1, r3)
            return r0
    }

    public final boolean a(java.lang.CharSequence r2) {
            r1 = this;
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.regex.Pattern r1 = r1.f5566a
            java.util.regex.Matcher r1 = r1.matcher(r2)
            boolean r1 = r1.find()
            return r1
    }

    public final Gj.k b(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.regex.Pattern r1 = r1.f5566a
            java.util.regex.Matcher r1 = r1.matcher(r2)
            java.lang.String r0 = "matcher(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            r0 = 0
            Gj.k r1 = Gj.p.d(r1, r0, r2)
            return r1
    }

    public final Gj.k d(java.lang.CharSequence r2) {
            r1 = this;
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.regex.Pattern r1 = r1.f5566a
            java.util.regex.Matcher r1 = r1.matcher(r2)
            java.lang.String r0 = "matcher(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            boolean r0 = r1.matches()
            if (r0 != 0) goto L18
            r1 = 0
            return r1
        L18:
            Gj.k r0 = new Gj.k
            r0.<init>(r1, r2)
            return r0
    }

    public final boolean e(java.lang.CharSequence r2) {
            r1 = this;
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.regex.Pattern r1 = r1.f5566a
            java.util.regex.Matcher r1 = r1.matcher(r2)
            boolean r1 = r1.matches()
            return r1
    }

    public final java.lang.String f(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            java.util.regex.Pattern r0 = r0.f5566a
            java.util.regex.Matcher r0 = r0.matcher(r1)
            java.lang.String r0 = r0.replaceAll(r2)
            java.lang.String r1 = "replaceAll(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            return r0
    }

    public final java.lang.String g(java.lang.String r5, p308oi.l r6) {
            r4 = this;
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.g(r5, r0)
            Gj.k r4 = r4.b(r5)
            if (r4 != 0) goto L10
            java.lang.String r4 = r5.toString()
            return r4
        L10:
            int r0 = r5.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            r2 = 0
        L1a:
            ui.f r3 = r4.a()
            int r3 = r3.f76976a
            r1.append(r5, r2, r3)
            java.lang.Object r2 = r6.invoke(r4)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r1.append(r2)
            ui.f r2 = r4.a()
            int r2 = r2.f76977b
            int r2 = r2 + 1
            Gj.k r4 = r4.next()
            if (r2 >= r0) goto L3c
            if (r4 != 0) goto L1a
        L3c:
            if (r2 >= r0) goto L41
            r1.append(r5, r2, r0)
        L41:
            java.lang.String r4 = r1.toString()
            java.lang.String r5 = "toString(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }

    public final java.util.List h(int r4, java.lang.CharSequence r5) {
            r3 = this;
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.g(r5, r0)
            Gj.A.Y(r4)
            java.util.regex.Pattern r3 = r3.f5566a
            java.util.regex.Matcher r3 = r3.matcher(r5)
            r0 = 1
            if (r4 == r0) goto L58
            boolean r1 = r3.find()
            if (r1 != 0) goto L18
            goto L58
        L18:
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            if (r4 <= 0) goto L22
            if (r4 <= r2) goto L21
            goto L22
        L21:
            r2 = r4
        L22:
            r1.<init>(r2)
            int r4 = r4 - r0
            r0 = 0
        L27:
            int r2 = r3.start()
            java.lang.CharSequence r0 = r5.subSequence(r0, r2)
            java.lang.String r0 = r0.toString()
            r1.add(r0)
            int r0 = r3.end()
            if (r4 < 0) goto L42
            int r2 = r1.size()
            if (r2 == r4) goto L48
        L42:
            boolean r2 = r3.find()
            if (r2 != 0) goto L27
        L48:
            int r3 = r5.length()
            java.lang.CharSequence r3 = r5.subSequence(r0, r3)
            java.lang.String r3 = r3.toString()
            r1.add(r3)
            return r1
        L58:
            java.lang.String r3 = r5.toString()
            java.util.List r3 = Bd.c.l(r3)
            return r3
    }

    public final java.lang.String toString() {
            r1 = this;
            java.util.regex.Pattern r1 = r1.f5566a
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }
}
