package com.fasterxml.jackson.core;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class f implements java.io.Closeable, java.io.Flushable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.fasterxml.jackson.core.m f52471a;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f52472a = null;

        static {
                md.a$a[] r0 = p264md.a.EnumC0774a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.fasterxml.jackson.core.f.a.f52472a = r0
                md.a$a r1 = p264md.a.EnumC0774a.PARENT_PROPERTY     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = com.fasterxml.jackson.core.f.a.f52472a     // Catch: java.lang.NoSuchFieldError -> L1d
                md.a$a r1 = p264md.a.EnumC0774a.PAYLOAD_PROPERTY     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = com.fasterxml.jackson.core.f.a.f52472a     // Catch: java.lang.NoSuchFieldError -> L28
                md.a$a r1 = p264md.a.EnumC0774a.METADATA_PROPERTY     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = com.fasterxml.jackson.core.f.a.f52472a     // Catch: java.lang.NoSuchFieldError -> L33
                md.a$a r1 = p264md.a.EnumC0774a.WRAPPER_OBJECT     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = com.fasterxml.jackson.core.f.a.f52472a     // Catch: java.lang.NoSuchFieldError -> L3e
                md.a$a r1 = p264md.a.EnumC0774a.WRAPPER_ARRAY     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<com.fasterxml.jackson.core.f.b> {
        private static final /* synthetic */ com.fasterxml.jackson.core.f.b[] $VALUES = null;
        public static final com.fasterxml.jackson.core.f.b AUTO_CLOSE_JSON_CONTENT = null;
        public static final com.fasterxml.jackson.core.f.b AUTO_CLOSE_TARGET = null;
        public static final com.fasterxml.jackson.core.f.b ESCAPE_NON_ASCII = null;
        public static final com.fasterxml.jackson.core.f.b FLUSH_PASSED_TO_STREAM = null;
        public static final com.fasterxml.jackson.core.f.b IGNORE_UNKNOWN = null;
        public static final com.fasterxml.jackson.core.f.b QUOTE_FIELD_NAMES = null;
        public static final com.fasterxml.jackson.core.f.b QUOTE_NON_NUMERIC_NUMBERS = null;
        public static final com.fasterxml.jackson.core.f.b STRICT_DUPLICATE_DETECTION = null;
        public static final com.fasterxml.jackson.core.f.b WRITE_BIGDECIMAL_AS_PLAIN = null;
        public static final com.fasterxml.jackson.core.f.b WRITE_NUMBERS_AS_STRINGS = null;
        private final boolean _defaultState;
        private final int _mask;

        static {
                com.fasterxml.jackson.core.f$b r0 = new com.fasterxml.jackson.core.f$b
                java.lang.String r1 = "AUTO_CLOSE_TARGET"
                r2 = 0
                r3 = 1
                r0.<init>(r1, r2, r3)
                com.fasterxml.jackson.core.f.b.AUTO_CLOSE_TARGET = r0
                com.fasterxml.jackson.core.f$b r1 = new com.fasterxml.jackson.core.f$b
                java.lang.String r4 = "AUTO_CLOSE_JSON_CONTENT"
                r1.<init>(r4, r3, r3)
                com.fasterxml.jackson.core.f.b.AUTO_CLOSE_JSON_CONTENT = r1
                r4 = r2
                com.fasterxml.jackson.core.f$b r2 = new com.fasterxml.jackson.core.f$b
                java.lang.String r5 = "FLUSH_PASSED_TO_STREAM"
                r6 = 2
                r2.<init>(r5, r6, r3)
                com.fasterxml.jackson.core.f.b.FLUSH_PASSED_TO_STREAM = r2
                r5 = r3
                com.fasterxml.jackson.core.f$b r3 = new com.fasterxml.jackson.core.f$b
                java.lang.String r6 = "QUOTE_FIELD_NAMES"
                r7 = 3
                r3.<init>(r6, r7, r5)
                com.fasterxml.jackson.core.f.b.QUOTE_FIELD_NAMES = r3
                r6 = r4
                com.fasterxml.jackson.core.f$b r4 = new com.fasterxml.jackson.core.f$b
                java.lang.String r7 = "QUOTE_NON_NUMERIC_NUMBERS"
                r8 = 4
                r4.<init>(r7, r8, r5)
                com.fasterxml.jackson.core.f.b.QUOTE_NON_NUMERIC_NUMBERS = r4
                com.fasterxml.jackson.core.f$b r5 = new com.fasterxml.jackson.core.f$b
                java.lang.String r7 = "WRITE_NUMBERS_AS_STRINGS"
                r8 = 5
                r5.<init>(r7, r8, r6)
                com.fasterxml.jackson.core.f.b.WRITE_NUMBERS_AS_STRINGS = r5
                r7 = r6
                com.fasterxml.jackson.core.f$b r6 = new com.fasterxml.jackson.core.f$b
                java.lang.String r8 = "WRITE_BIGDECIMAL_AS_PLAIN"
                r9 = 6
                r6.<init>(r8, r9, r7)
                com.fasterxml.jackson.core.f.b.WRITE_BIGDECIMAL_AS_PLAIN = r6
                r8 = r7
                com.fasterxml.jackson.core.f$b r7 = new com.fasterxml.jackson.core.f$b
                java.lang.String r9 = "ESCAPE_NON_ASCII"
                r10 = 7
                r7.<init>(r9, r10, r8)
                com.fasterxml.jackson.core.f.b.ESCAPE_NON_ASCII = r7
                r9 = r8
                com.fasterxml.jackson.core.f$b r8 = new com.fasterxml.jackson.core.f$b
                java.lang.String r10 = "STRICT_DUPLICATE_DETECTION"
                r11 = 8
                r8.<init>(r10, r11, r9)
                com.fasterxml.jackson.core.f.b.STRICT_DUPLICATE_DETECTION = r8
                r10 = r9
                com.fasterxml.jackson.core.f$b r9 = new com.fasterxml.jackson.core.f$b
                java.lang.String r11 = "IGNORE_UNKNOWN"
                r12 = 9
                r9.<init>(r11, r12, r10)
                com.fasterxml.jackson.core.f.b.IGNORE_UNKNOWN = r9
                com.fasterxml.jackson.core.f$b[] r0 = new com.fasterxml.jackson.core.f.b[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9}
                com.fasterxml.jackson.core.f.b.$VALUES = r0
                return
        }

        public b(java.lang.String r1, int r2, boolean r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0._defaultState = r3
                r1 = 1
                int r2 = r0.ordinal()
                int r1 = r1 << r2
                r0._mask = r1
                return
        }

        public static int a() {
                com.fasterxml.jackson.core.f$b[] r0 = values()
                int r1 = r0.length
                r2 = 0
                r3 = r2
            L7:
                if (r2 >= r1) goto L15
                r4 = r0[r2]
                boolean r5 = r4._defaultState
                if (r5 == 0) goto L12
                int r4 = r4._mask
                r3 = r3 | r4
            L12:
                int r2 = r2 + 1
                goto L7
            L15:
                return r3
        }

        public static com.fasterxml.jackson.core.f.b valueOf(java.lang.String r1) {
                java.lang.Class<com.fasterxml.jackson.core.f$b> r0 = com.fasterxml.jackson.core.f.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.fasterxml.jackson.core.f$b r1 = (com.fasterxml.jackson.core.f.b) r1
                return r1
        }

        public static com.fasterxml.jackson.core.f.b[] values() {
                com.fasterxml.jackson.core.f$b[] r0 = com.fasterxml.jackson.core.f.b.$VALUES
                java.lang.Object r0 = r0.clone()
                com.fasterxml.jackson.core.f$b[] r0 = (com.fasterxml.jackson.core.f.b[]) r0
                return r0
        }

        public final boolean e(int r1) {
                r0 = this;
                int r0 = r0._mask
                r0 = r0 & r1
                if (r0 == 0) goto L7
                r0 = 1
                return r0
            L7:
                r0 = 0
                return r0
        }

        public final int g() {
                r0 = this;
                int r0 = r0._mask
                return r0
        }
    }

    public static void b(int r2, int r3) {
            if (r3 > r2) goto L3
            return
        L3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r1, r3, r2}
            java.lang.String r3 = "invalid argument(s) (offset=%d, length=%d) for input array of %d element"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            r0.<init>(r2)
            throw r0
    }

    public void A0(java.lang.String r1, java.lang.String r2) throws java.io.IOException {
            r0 = this;
            r0.n(r1)
            r0.o0(r2)
            return
    }

    public abstract void C(short r1) throws java.io.IOException;

    public abstract void G(char r1) throws java.io.IOException;

    public abstract void L(java.lang.String r1) throws java.io.IOException;

    public abstract void S(p205jd.e r1) throws java.io.IOException;

    public final void a(java.lang.String r2) throws com.fasterxml.jackson.core.e {
            r1 = this;
            com.fasterxml.jackson.core.e r0 = new com.fasterxml.jackson.core.e
            r0.<init>(r1, r2)
            throw r0
    }

    public abstract p226kd.c c();

    public abstract void c0(char[] r1, int r2) throws java.io.IOException;

    public abstract void d0(java.lang.String r1) throws java.io.IOException;

    public abstract void e0() throws java.io.IOException;

    public abstract void f0() throws java.io.IOException;

    public void h(java.lang.Object r1) {
            r0 = this;
            kd.c r0 = r0.c()
            if (r0 == 0) goto L8
            r0.f62832g = r1
        L8:
            return
    }

    public abstract int i(com.fasterxml.jackson.core.a r1, Bd.f r2, int r3) throws java.io.IOException;

    public abstract void j(com.fasterxml.jackson.core.a r1, byte[] r2, int r3, int r4) throws java.io.IOException;

    public abstract void k(boolean r1) throws java.io.IOException;

    public abstract void l() throws java.io.IOException;

    public abstract void l0(java.lang.Object r1) throws java.io.IOException;

    public abstract void m() throws java.io.IOException;

    public abstract void n(java.lang.String r1) throws java.io.IOException;

    public abstract void o(p205jd.e r1) throws java.io.IOException;

    public abstract void o0(java.lang.String r1) throws java.io.IOException;

    public abstract void p() throws java.io.IOException;

    public abstract void r(double r1) throws java.io.IOException;

    public abstract void t(float r1) throws java.io.IOException;

    public abstract void u(int r1) throws java.io.IOException;

    public abstract void v(long r1) throws java.io.IOException;

    public abstract void v0(p205jd.e r1) throws java.io.IOException;

    public abstract void w(java.lang.String r1) throws java.io.IOException;

    public abstract void x(java.math.BigDecimal r1) throws java.io.IOException;

    public abstract void z(java.math.BigInteger r1) throws java.io.IOException;

    public abstract void z0(char[] r1, int r2, int r3) throws java.io.IOException;
}
