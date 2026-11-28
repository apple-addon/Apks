package Tf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c implements Tf.j<java.lang.Character> {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Tf.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Tf.c f21473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Tf.c f21474b;

        public a(Tf.c r1, Tf.c r2) {
                r0 = this;
                r0.<init>()
                r1.getClass()
                r0.f21473a = r1
                r2.getClass()
                r0.f21474b = r2
                return
        }

        @Override // Tf.j
        @java.lang.Deprecated
        public final boolean apply(java.lang.Character r1) {
                r0 = this;
                java.lang.Character r1 = (java.lang.Character) r1
                char r1 = r1.charValue()
                boolean r0 = r0.c(r1)
                return r0
        }

        @Override // Tf.c
        public final boolean c(char r2) {
                r1 = this;
                Tf.c r0 = r1.f21473a
                boolean r0 = r0.c(r2)
                if (r0 == 0) goto L12
                Tf.c r1 = r1.f21474b
                boolean r1 = r1.c(r2)
                if (r1 == 0) goto L12
                r1 = 1
                return r1
            L12:
                r1 = 0
                return r1
        }

        public final java.lang.String toString() {
                r3 = this;
                Tf.c r0 = r3.f21473a
                java.lang.String r0 = java.lang.String.valueOf(r0)
                Tf.c r3 = r3.f21474b
                java.lang.String r3 = java.lang.String.valueOf(r3)
                int r1 = r0.length()
                int r1 = r1 + 19
                int r2 = r3.length()
                int r2 = r2 + r1
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>(r2)
                java.lang.String r2 = "CharMatcher.and("
                r1.append(r2)
                r1.append(r0)
                java.lang.String r0 = ", "
                r1.append(r0)
                r1.append(r3)
                java.lang.String r3 = ")"
                r1.append(r3)
                java.lang.String r3 = r1.toString()
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Tf.c.j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Tf.c.b f21475b = null;

        static {
                Tf.c$b r0 = new Tf.c$b
                java.lang.String r1 = "CharMatcher.any()"
                r0.<init>(r1)
                Tf.c.b.f21475b = r0
                return
        }

        @Override // Tf.c
        public final boolean c(char r1) {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // Tf.c.e, Tf.c
        public final Tf.c d() {
                r0 = this;
                Tf.c$m r0 = Tf.c.m.f21485b
                return r0
        }
    }

    /* JADX INFO: renamed from: Tf.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0225c extends Tf.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final char[] f21476a;

        public C0225c(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                java.lang.String r1 = r1.toString()
                char[] r1 = r1.toCharArray()
                r0.f21476a = r1
                java.util.Arrays.sort(r1)
                return
        }

        @Override // Tf.j
        @java.lang.Deprecated
        public final boolean apply(java.lang.Character r1) {
                r0 = this;
                java.lang.Character r1 = (java.lang.Character) r1
                char r1 = r1.charValue()
                boolean r0 = r0.c(r1)
                return r0
        }

        @Override // Tf.c
        public final boolean c(char r1) {
                r0 = this;
                char[] r0 = r0.f21476a
                int r0 = java.util.Arrays.binarySearch(r0, r1)
                if (r0 < 0) goto La
                r0 = 1
                return r0
            La:
                r0 = 0
                return r0
        }

        public final java.lang.String toString() {
                r4 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "CharMatcher.anyOf(\""
                r0.<init>(r1)
                char[] r4 = r4.f21476a
                int r1 = r4.length
                r2 = 0
            Lb:
                if (r2 >= r1) goto L19
                char r3 = r4[r2]
                java.lang.String r3 = Tf.c.a(r3)
                r0.append(r3)
                int r2 = r2 + 1
                goto Lb
            L19:
                java.lang.String r4 = "\")"
                r0.append(r4)
                java.lang.String r4 = r0.toString()
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends Tf.c.j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Tf.c.d f21477b = null;

        static {
                Tf.c$d r0 = new Tf.c$d
                java.lang.String r1 = "CharMatcher.ascii()"
                r0.<init>(r1)
                Tf.c.d.f21477b = r0
                return
        }

        @Override // Tf.c
        public final boolean c(char r1) {
                r0 = this;
                r0 = 127(0x7f, float:1.78E-43)
                if (r1 > r0) goto L6
                r0 = 1
                return r0
            L6:
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e extends Tf.c {
        @Override // Tf.j
        @java.lang.Deprecated
        public final boolean apply(java.lang.Character r1) {
                r0 = this;
                java.lang.Character r1 = (java.lang.Character) r1
                char r1 = r1.charValue()
                boolean r0 = r0.c(r1)
                return r0
        }

        @Override // Tf.c
        public Tf.c d() {
                r1 = this;
                Tf.c$l r0 = new Tf.c$l
                r0.<init>(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends Tf.c.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final char f21478a;

        public f(char r1) {
                r0 = this;
                r0.<init>()
                r0.f21478a = r1
                return
        }

        @Override // Tf.c
        public final boolean c(char r1) {
                r0 = this;
                char r0 = r0.f21478a
                if (r1 != r0) goto L6
                r0 = 1
                return r0
            L6:
                r0 = 0
                return r0
        }

        @Override // Tf.c.e, Tf.c
        public final Tf.c d() {
                r1 = this;
                Tf.c$h r0 = new Tf.c$h
                char r1 = r1.f21478a
                r0.<init>(r1)
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                char r2 = r2.f21478a
                java.lang.String r2 = Tf.c.a(r2)
                r0 = 18
                int r0 = A.c.c(r0, r2)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>(r0)
                java.lang.String r0 = "CharMatcher.is('"
                r1.append(r0)
                r1.append(r2)
                java.lang.String r2 = "')"
                r1.append(r2)
                java.lang.String r2 = r1.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends Tf.c.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final char f21479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final char f21480b;

        public g(char r1, char r2) {
                r0 = this;
                r0.<init>()
                r0.f21479a = r1
                r0.f21480b = r2
                return
        }

        @Override // Tf.c
        public final boolean c(char r2) {
                r1 = this;
                char r0 = r1.f21479a
                if (r2 == r0) goto Lb
                char r1 = r1.f21480b
                if (r2 != r1) goto L9
                goto Lb
            L9:
                r1 = 0
                return r1
            Lb:
                r1 = 1
                return r1
        }

        public final java.lang.String toString() {
                r3 = this;
                char r0 = r3.f21479a
                java.lang.String r0 = Tf.c.a(r0)
                char r3 = r3.f21480b
                java.lang.String r3 = Tf.c.a(r3)
                r1 = 21
                int r1 = A.c.c(r1, r0)
                int r1 = A.c.c(r1, r3)
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>(r1)
                java.lang.String r1 = "CharMatcher.anyOf(\""
                r2.append(r1)
                r2.append(r0)
                r2.append(r3)
                java.lang.String r3 = "\")"
                r2.append(r3)
                java.lang.String r3 = r2.toString()
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends Tf.c.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final char f21481a;

        public h(char r1) {
                r0 = this;
                r0.<init>()
                r0.f21481a = r1
                return
        }

        @Override // Tf.c
        public final boolean c(char r1) {
                r0 = this;
                char r0 = r0.f21481a
                if (r1 == r0) goto L6
                r0 = 1
                return r0
            L6:
                r0 = 0
                return r0
        }

        @Override // Tf.c.e, Tf.c
        public final Tf.c d() {
                r1 = this;
                Tf.c$f r0 = new Tf.c$f
                char r1 = r1.f21481a
                r0.<init>(r1)
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                char r2 = r2.f21481a
                java.lang.String r2 = Tf.c.a(r2)
                r0 = 21
                int r0 = A.c.c(r0, r2)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>(r0)
                java.lang.String r0 = "CharMatcher.isNot('"
                r1.append(r0)
                r1.append(r2)
                java.lang.String r2 = "')"
                r1.append(r2)
                java.lang.String r2 = r1.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends Tf.c.j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Tf.c.i f21482b = null;

        static {
                Tf.c$i r0 = new Tf.c$i
                java.lang.String r1 = "CharMatcher.javaIsoControl()"
                r0.<init>(r1)
                Tf.c.i.f21482b = r0
                return
        }

        @Override // Tf.c
        public final boolean c(char r1) {
                r0 = this;
                r0 = 31
                if (r1 <= r0) goto Lf
                r0 = 127(0x7f, float:1.78E-43)
                if (r1 < r0) goto Ld
                r0 = 159(0x9f, float:2.23E-43)
                if (r1 > r0) goto Ld
                goto Lf
            Ld:
                r0 = 0
                return r0
            Lf:
                r0 = 1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class j extends Tf.c.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f21483a;

        public j(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f21483a = r1
                return
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = r0.f21483a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class k extends Tf.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Tf.c f21484a;

        public k(Tf.c r1) {
                r0 = this;
                r0.<init>()
                r1.getClass()
                r0.f21484a = r1
                return
        }

        @Override // Tf.j
        @java.lang.Deprecated
        public final boolean apply(java.lang.Character r1) {
                r0 = this;
                java.lang.Character r1 = (java.lang.Character) r1
                char r1 = r1.charValue()
                boolean r0 = r0.c(r1)
                return r0
        }

        @Override // Tf.c
        public final boolean c(char r1) {
                r0 = this;
                Tf.c r0 = r0.f21484a
                boolean r0 = r0.c(r1)
                r0 = r0 ^ 1
                return r0
        }

        @Override // Tf.c
        public final Tf.c d() {
                r0 = this;
                Tf.c r0 = r0.f21484a
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                Tf.c r2 = r2.f21484a
                java.lang.String r2 = java.lang.String.valueOf(r2)
                int r0 = r2.length()
                int r0 = r0 + 9
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>(r0)
                r1.append(r2)
                java.lang.String r2 = ".negate()"
                r1.append(r2)
                java.lang.String r2 = r1.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class l extends Tf.c.k {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends Tf.c.j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Tf.c.m f21485b = null;

        static {
                Tf.c$m r0 = new Tf.c$m
                java.lang.String r1 = "CharMatcher.none()"
                r0.<init>(r1)
                Tf.c.m.f21485b = r0
                return
        }

        @Override // Tf.c
        public final boolean c(char r1) {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Tf.c.e, Tf.c
        public final Tf.c d() {
                r0 = this;
                Tf.c$b r0 = Tf.c.b.f21475b
                return r0
        }
    }

    public c() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.lang.String a(char r6) {
            r0 = 6
            char[] r0 = new char[r0]
            r1 = 0
            r2 = 92
            r0[r1] = r2
            r2 = 117(0x75, float:1.64E-43)
            r3 = 1
            r0[r3] = r2
            r2 = 2
            r0[r2] = r1
            r2 = 3
            r0[r2] = r1
            r2 = 4
            r0[r2] = r1
            r3 = 5
            r0[r3] = r1
        L19:
            if (r1 >= r2) goto L2c
            int r3 = 5 - r1
            r4 = r6 & 15
            java.lang.String r5 = "0123456789ABCDEF"
            char r4 = r5.charAt(r4)
            r0[r3] = r4
            int r6 = r6 >> r2
            char r6 = (char) r6
            int r1 = r1 + 1
            goto L19
        L2c:
            java.lang.String r6 = java.lang.String.copyValueOf(r0)
            return r6
    }

    public static Tf.c b(java.lang.String r4) {
            int r0 = r4.length()
            if (r0 == 0) goto L2b
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L21
            r3 = 2
            if (r0 == r3) goto L13
            Tf.c$c r0 = new Tf.c$c
            r0.<init>(r4)
            return r0
        L13:
            char r0 = r4.charAt(r1)
            char r4 = r4.charAt(r2)
            Tf.c$g r1 = new Tf.c$g
            r1.<init>(r0, r4)
            return r1
        L21:
            char r4 = r4.charAt(r1)
            Tf.c$f r0 = new Tf.c$f
            r0.<init>(r4)
            return r0
        L2b:
            Tf.c$m r4 = Tf.c.m.f21485b
            return r4
    }

    public abstract boolean c(char r1);

    public Tf.c d() {
            r1 = this;
            Tf.c$k r0 = new Tf.c$k
            r0.<init>(r1)
            return r0
    }
}
