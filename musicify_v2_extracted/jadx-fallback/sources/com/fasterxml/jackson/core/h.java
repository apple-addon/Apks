package com.fasterxml.jackson.core;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class h implements java.io.Closeable {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<com.fasterxml.jackson.core.h.a> {
        private static final /* synthetic */ com.fasterxml.jackson.core.h.a[] $VALUES = null;
        public static final com.fasterxml.jackson.core.h.a ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER = null;
        public static final com.fasterxml.jackson.core.h.a ALLOW_COMMENTS = null;
        public static final com.fasterxml.jackson.core.h.a ALLOW_MISSING_VALUES = null;
        public static final com.fasterxml.jackson.core.h.a ALLOW_NON_NUMERIC_NUMBERS = null;
        public static final com.fasterxml.jackson.core.h.a ALLOW_NUMERIC_LEADING_ZEROS = null;
        public static final com.fasterxml.jackson.core.h.a ALLOW_SINGLE_QUOTES = null;
        public static final com.fasterxml.jackson.core.h.a ALLOW_TRAILING_COMMA = null;
        public static final com.fasterxml.jackson.core.h.a ALLOW_UNQUOTED_CONTROL_CHARS = null;
        public static final com.fasterxml.jackson.core.h.a ALLOW_UNQUOTED_FIELD_NAMES = null;
        public static final com.fasterxml.jackson.core.h.a ALLOW_YAML_COMMENTS = null;
        public static final com.fasterxml.jackson.core.h.a AUTO_CLOSE_SOURCE = null;
        public static final com.fasterxml.jackson.core.h.a IGNORE_UNDEFINED = null;
        public static final com.fasterxml.jackson.core.h.a INCLUDE_SOURCE_IN_LOCATION = null;
        public static final com.fasterxml.jackson.core.h.a STRICT_DUPLICATE_DETECTION = null;
        private final boolean _defaultState;
        private final int _mask;

        static {
                com.fasterxml.jackson.core.h$a r0 = new com.fasterxml.jackson.core.h$a
                java.lang.String r1 = "AUTO_CLOSE_SOURCE"
                r2 = 0
                r3 = 1
                r0.<init>(r1, r2, r3)
                com.fasterxml.jackson.core.h.a.AUTO_CLOSE_SOURCE = r0
                com.fasterxml.jackson.core.h$a r1 = new com.fasterxml.jackson.core.h$a
                java.lang.String r4 = "ALLOW_COMMENTS"
                r1.<init>(r4, r3, r2)
                com.fasterxml.jackson.core.h.a.ALLOW_COMMENTS = r1
                com.fasterxml.jackson.core.h$a r4 = new com.fasterxml.jackson.core.h$a
                java.lang.String r5 = "ALLOW_YAML_COMMENTS"
                r6 = 2
                r4.<init>(r5, r6, r2)
                com.fasterxml.jackson.core.h.a.ALLOW_YAML_COMMENTS = r4
                com.fasterxml.jackson.core.h$a r5 = new com.fasterxml.jackson.core.h$a
                java.lang.String r6 = "ALLOW_UNQUOTED_FIELD_NAMES"
                r7 = 3
                r5.<init>(r6, r7, r2)
                com.fasterxml.jackson.core.h.a.ALLOW_UNQUOTED_FIELD_NAMES = r5
                r6 = r4
                com.fasterxml.jackson.core.h$a r4 = new com.fasterxml.jackson.core.h$a
                java.lang.String r7 = "ALLOW_SINGLE_QUOTES"
                r8 = 4
                r4.<init>(r7, r8, r2)
                com.fasterxml.jackson.core.h.a.ALLOW_SINGLE_QUOTES = r4
                r7 = r5
                com.fasterxml.jackson.core.h$a r5 = new com.fasterxml.jackson.core.h$a
                java.lang.String r8 = "ALLOW_UNQUOTED_CONTROL_CHARS"
                r9 = 5
                r5.<init>(r8, r9, r2)
                com.fasterxml.jackson.core.h.a.ALLOW_UNQUOTED_CONTROL_CHARS = r5
                r8 = r6
                com.fasterxml.jackson.core.h$a r6 = new com.fasterxml.jackson.core.h$a
                java.lang.String r9 = "ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER"
                r10 = 6
                r6.<init>(r9, r10, r2)
                com.fasterxml.jackson.core.h.a.ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER = r6
                r9 = r7
                com.fasterxml.jackson.core.h$a r7 = new com.fasterxml.jackson.core.h$a
                java.lang.String r10 = "ALLOW_NUMERIC_LEADING_ZEROS"
                r11 = 7
                r7.<init>(r10, r11, r2)
                com.fasterxml.jackson.core.h.a.ALLOW_NUMERIC_LEADING_ZEROS = r7
                r10 = r8
                com.fasterxml.jackson.core.h$a r8 = new com.fasterxml.jackson.core.h$a
                java.lang.String r11 = "ALLOW_NON_NUMERIC_NUMBERS"
                r12 = 8
                r8.<init>(r11, r12, r2)
                com.fasterxml.jackson.core.h.a.ALLOW_NON_NUMERIC_NUMBERS = r8
                r11 = r9
                com.fasterxml.jackson.core.h$a r9 = new com.fasterxml.jackson.core.h$a
                java.lang.String r12 = "ALLOW_MISSING_VALUES"
                r13 = 9
                r9.<init>(r12, r13, r2)
                com.fasterxml.jackson.core.h.a.ALLOW_MISSING_VALUES = r9
                r12 = r10
                com.fasterxml.jackson.core.h$a r10 = new com.fasterxml.jackson.core.h$a
                java.lang.String r13 = "ALLOW_TRAILING_COMMA"
                r14 = 10
                r10.<init>(r13, r14, r2)
                com.fasterxml.jackson.core.h.a.ALLOW_TRAILING_COMMA = r10
                r13 = r11
                com.fasterxml.jackson.core.h$a r11 = new com.fasterxml.jackson.core.h$a
                java.lang.String r14 = "STRICT_DUPLICATE_DETECTION"
                r15 = 11
                r11.<init>(r14, r15, r2)
                com.fasterxml.jackson.core.h.a.STRICT_DUPLICATE_DETECTION = r11
                r14 = r12
                com.fasterxml.jackson.core.h$a r12 = new com.fasterxml.jackson.core.h$a
                java.lang.String r15 = "IGNORE_UNDEFINED"
                r3 = 12
                r12.<init>(r15, r3, r2)
                com.fasterxml.jackson.core.h.a.IGNORE_UNDEFINED = r12
                r3 = r13
                com.fasterxml.jackson.core.h$a r13 = new com.fasterxml.jackson.core.h$a
                java.lang.String r2 = "INCLUDE_SOURCE_IN_LOCATION"
                r15 = 13
                r16 = r0
                r0 = 1
                r13.<init>(r2, r15, r0)
                com.fasterxml.jackson.core.h.a.INCLUDE_SOURCE_IN_LOCATION = r13
                r2 = r14
                r0 = r16
                com.fasterxml.jackson.core.h$a[] r0 = new com.fasterxml.jackson.core.h.a[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13}
                com.fasterxml.jackson.core.h.a.$VALUES = r0
                return
        }

        public a(java.lang.String r1, int r2, boolean r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r1 = 1
                int r2 = r0.ordinal()
                int r1 = r1 << r2
                r0._mask = r1
                r0._defaultState = r3
                return
        }

        public static int a() {
                com.fasterxml.jackson.core.h$a[] r0 = values()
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

        public static com.fasterxml.jackson.core.h.a valueOf(java.lang.String r1) {
                java.lang.Class<com.fasterxml.jackson.core.h$a> r0 = com.fasterxml.jackson.core.h.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.fasterxml.jackson.core.h$a r1 = (com.fasterxml.jackson.core.h.a) r1
                return r1
        }

        public static com.fasterxml.jackson.core.h.a[] values() {
                com.fasterxml.jackson.core.h$a[] r0 = com.fasterxml.jackson.core.h.a.$VALUES
                java.lang.Object r0 = r0.clone()
                com.fasterxml.jackson.core.h$a[] r0 = (com.fasterxml.jackson.core.h.a[]) r0
                return r0
        }
    }

    public h() {
            r0 = this;
            r0.<init>()
            return
    }
}
