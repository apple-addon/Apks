package Z8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z8.a.c f28249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.regex.Pattern f28250b;

    /* JADX INFO: renamed from: Z8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C0317a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28251a = null;

        static {
                Z8.a$c[] r0 = Z8.a.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Z8.a.C0317a.f28251a = r0
                Z8.a$c r1 = Z8.a.c.ICLOUD_EMAIL     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = Z8.a.C0317a.f28251a     // Catch: java.lang.NoSuchFieldError -> L1d
                Z8.a$c r1 = Z8.a.c.ICLOUD_PASSWORD     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<Z8.a.b> {
        private static final /* synthetic */ Z8.a.b[] $VALUES = null;
        public static final Z8.a.b FAILURE_GENERIC = null;
        public static final Z8.a.b PASSWORD_LENGTH_SHORT = null;
        public static final Z8.a.b PASSWORD_LOWERCASE_MISSING = null;
        public static final Z8.a.b PASSWORD_NUMBER_MISSING = null;
        public static final Z8.a.b PASSWORD_UPPERCASE_MISSING = null;
        public static final Z8.a.b SUCCESS = null;

        static {
                Z8.a$b r0 = new Z8.a$b
                java.lang.String r1 = "SUCCESS"
                r2 = 0
                r0.<init>(r1, r2)
                Z8.a.b.SUCCESS = r0
                Z8.a$b r1 = new Z8.a$b
                java.lang.String r2 = "PASSWORD_UPPERCASE_MISSING"
                r3 = 1
                r1.<init>(r2, r3)
                Z8.a.b.PASSWORD_UPPERCASE_MISSING = r1
                Z8.a$b r2 = new Z8.a$b
                java.lang.String r3 = "PASSWORD_LOWERCASE_MISSING"
                r4 = 2
                r2.<init>(r3, r4)
                Z8.a.b.PASSWORD_LOWERCASE_MISSING = r2
                Z8.a$b r3 = new Z8.a$b
                java.lang.String r4 = "PASSWORD_LENGTH_SHORT"
                r5 = 3
                r3.<init>(r4, r5)
                Z8.a.b.PASSWORD_LENGTH_SHORT = r3
                Z8.a$b r4 = new Z8.a$b
                java.lang.String r5 = "PASSWORD_NUMBER_MISSING"
                r6 = 4
                r4.<init>(r5, r6)
                Z8.a.b.PASSWORD_NUMBER_MISSING = r4
                Z8.a$b r5 = new Z8.a$b
                java.lang.String r6 = "FAILURE_GENERIC"
                r7 = 5
                r5.<init>(r6, r7)
                Z8.a.b.FAILURE_GENERIC = r5
                Z8.a$b[] r0 = new Z8.a.b[]{r0, r1, r2, r3, r4, r5}
                Z8.a.b.$VALUES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Z8.a.b valueOf(java.lang.String r1) {
                java.lang.Class<Z8.a$b> r0 = Z8.a.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Z8.a$b r1 = (Z8.a.b) r1
                return r1
        }

        public static Z8.a.b[] values() {
                Z8.a$b[] r0 = Z8.a.b.$VALUES
                java.lang.Object r0 = r0.clone()
                Z8.a$b[] r0 = (Z8.a.b[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<Z8.a.c> {
        private static final /* synthetic */ Z8.a.c[] $VALUES = null;
        public static final Z8.a.c ICLOUD_BIRTHDAY = null;
        public static final Z8.a.c ICLOUD_EMAIL = null;
        public static final Z8.a.c ICLOUD_PASSWORD = null;

        static {
                Z8.a$c r0 = new Z8.a$c
                java.lang.String r1 = "ICLOUD_EMAIL"
                r2 = 0
                r0.<init>(r1, r2)
                Z8.a.c.ICLOUD_EMAIL = r0
                Z8.a$c r1 = new Z8.a$c
                java.lang.String r2 = "ICLOUD_PASSWORD"
                r3 = 1
                r1.<init>(r2, r3)
                Z8.a.c.ICLOUD_PASSWORD = r1
                Z8.a$c r2 = new Z8.a$c
                java.lang.String r3 = "ICLOUD_BIRTHDAY"
                r4 = 2
                r2.<init>(r3, r4)
                Z8.a.c.ICLOUD_BIRTHDAY = r2
                Z8.a$c[] r0 = new Z8.a.c[]{r0, r1, r2}
                Z8.a.c.$VALUES = r0
                return
        }

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Z8.a.c valueOf(java.lang.String r1) {
                java.lang.Class<Z8.a$c> r0 = Z8.a.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Z8.a$c r1 = (Z8.a.c) r1
                return r1
        }

        public static Z8.a.c[] values() {
                Z8.a$c[] r0 = Z8.a.c.$VALUES
                java.lang.Object r0 = r0.clone()
                Z8.a$c[] r0 = (Z8.a.c[]) r0
                return r0
        }
    }

    public a(Z8.a.c r2) {
            r1 = this;
            r1.<init>()
            r1.f28249a = r2
            int[] r0 = Z8.a.C0317a.f28251a
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            if (r2 == r0) goto L1d
            r0 = 2
            if (r2 == r0) goto L14
            return
        L14:
            java.lang.String r2 = "((?=.*\\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%]).{8,20})"
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            r1.f28250b = r2
            return
        L1d:
            java.lang.String r2 = "^[_A-Za-z0-9-]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$"
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            r1.f28250b = r2
            return
    }

    public final Z8.a.b a(java.lang.String r3) {
            r2 = this;
            Z8.a$c r0 = r2.f28249a
            Z8.a$c r1 = Z8.a.c.ICLOUD_PASSWORD
            java.util.regex.Pattern r2 = r2.f28250b
            if (r0 != r1) goto L64
            java.util.regex.Matcher r2 = r2.matcher(r3)
            boolean r2 = r2.matches()
            if (r2 != 0) goto L61
            java.lang.String r2 = "(.{8,20})"
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            java.util.regex.Matcher r2 = r2.matcher(r3)
            boolean r2 = r2.matches()
            if (r2 == 0) goto L5e
            java.lang.String r2 = ".*[A-Z].*"
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            java.util.regex.Matcher r2 = r2.matcher(r3)
            boolean r2 = r2.matches()
            if (r2 == 0) goto L5b
            java.lang.String r2 = ".*[a-z].*"
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            java.util.regex.Matcher r2 = r2.matcher(r3)
            boolean r2 = r2.matches()
            if (r2 == 0) goto L58
            java.lang.String r2 = "(.*\\d.*)"
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            java.util.regex.Matcher r2 = r2.matcher(r3)
            boolean r2 = r2.matches()
            if (r2 == 0) goto L55
            Z8.a$b r2 = Z8.a.b.SUCCESS
            return r2
        L55:
            Z8.a$b r2 = Z8.a.b.PASSWORD_NUMBER_MISSING
            return r2
        L58:
            Z8.a$b r2 = Z8.a.b.PASSWORD_LOWERCASE_MISSING
            return r2
        L5b:
            Z8.a$b r2 = Z8.a.b.PASSWORD_UPPERCASE_MISSING
            return r2
        L5e:
            Z8.a$b r2 = Z8.a.b.PASSWORD_LENGTH_SHORT
            return r2
        L61:
            Z8.a$b r2 = Z8.a.b.SUCCESS
            return r2
        L64:
            java.util.regex.Matcher r2 = r2.matcher(r3)
            boolean r2 = r2.matches()
            if (r2 == 0) goto L71
            Z8.a$b r2 = Z8.a.b.SUCCESS
            return r2
        L71:
            Z8.a$b r2 = Z8.a.b.FAILURE_GENERIC
            return r2
    }
}
