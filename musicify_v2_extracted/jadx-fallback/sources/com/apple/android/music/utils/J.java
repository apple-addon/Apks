package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class J extends Bj.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f51137b = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<com.apple.android.music.utils.J.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.utils.J.a[] $VALUES = null;
        public static final com.apple.android.music.utils.J.a DAY_MONTH_DAY = null;
        public static final com.apple.android.music.utils.J.a MONTH_AND_DAY = null;
        public static final com.apple.android.music.utils.J.a MONTH_DAY_YEAR = null;
        public static final com.apple.android.music.utils.J.a SHORT_DAY_AND_TIME = null;
        public static final com.apple.android.music.utils.J.a SHORT_DAY_MONTH_DAY = null;
        public static final com.apple.android.music.utils.J.a SHORT_TIME = null;

        static {
                com.apple.android.music.utils.J$a r0 = new com.apple.android.music.utils.J$a
                java.lang.String r1 = "SHORT_TIME"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.utils.J.a.SHORT_TIME = r0
                com.apple.android.music.utils.J$a r1 = new com.apple.android.music.utils.J$a
                java.lang.String r2 = "SHORT_DAY_AND_TIME"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.utils.J.a.SHORT_DAY_AND_TIME = r1
                com.apple.android.music.utils.J$a r2 = new com.apple.android.music.utils.J$a
                java.lang.String r3 = "MONTH_AND_DAY"
                r4 = 2
                r2.<init>(r3, r4)
                com.apple.android.music.utils.J.a.MONTH_AND_DAY = r2
                com.apple.android.music.utils.J$a r3 = new com.apple.android.music.utils.J$a
                java.lang.String r4 = "MONTH_DAY_YEAR"
                r5 = 3
                r3.<init>(r4, r5)
                com.apple.android.music.utils.J.a.MONTH_DAY_YEAR = r3
                com.apple.android.music.utils.J$a r4 = new com.apple.android.music.utils.J$a
                java.lang.String r5 = "SHORT_DAY_MONTH_DAY"
                r6 = 4
                r4.<init>(r5, r6)
                com.apple.android.music.utils.J.a.SHORT_DAY_MONTH_DAY = r4
                com.apple.android.music.utils.J$a r5 = new com.apple.android.music.utils.J$a
                java.lang.String r6 = "DAY_MONTH_DAY"
                r7 = 5
                r5.<init>(r6, r7)
                com.apple.android.music.utils.J.a.DAY_MONTH_DAY = r5
                com.apple.android.music.utils.J$a[] r0 = new com.apple.android.music.utils.J.a[]{r0, r1, r2, r3, r4, r5}
                com.apple.android.music.utils.J.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.utils.J.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.utils.J.a valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.utils.J$a> r0 = com.apple.android.music.utils.J.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.utils.J$a r1 = (com.apple.android.music.utils.J.a) r1
                return r1
        }

        public static com.apple.android.music.utils.J.a[] values() {
                com.apple.android.music.utils.J$a[] r0 = com.apple.android.music.utils.J.a.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.utils.J$a[] r0 = (com.apple.android.music.utils.J.a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51138a = null;

        static {
                com.apple.android.music.utils.J$a[] r0 = com.apple.android.music.utils.J.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.utils.J$a r1 = com.apple.android.music.utils.J.a.SHORT_TIME     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.utils.J$a r1 = com.apple.android.music.utils.J.a.SHORT_DAY_AND_TIME     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.utils.J$a r1 = com.apple.android.music.utils.J.a.MONTH_AND_DAY     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.utils.J$a r1 = com.apple.android.music.utils.J.a.MONTH_DAY_YEAR     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.utils.J$a r1 = com.apple.android.music.utils.J.a.SHORT_DAY_MONTH_DAY     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.android.music.utils.J$a r1 = com.apple.android.music.utils.J.a.DAY_MONTH_DAY     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                com.apple.android.music.utils.J.b.f51138a = r0
                return
        }
    }

    static {
            com.apple.android.music.utils.J r0 = new com.apple.android.music.utils.J
            r1 = 4
            r0.<init>(r1)
            return
    }

    public static final java.lang.String q(android.content.Context r4, int r5, int r6, int r7) {
            java.lang.String r0 = "ctx"
            kotlin.jvm.internal.l.g(r4, r0)
            android.content.res.Resources r0 = r4.getResources()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r2 = 2131886088(0x7f120008, float:1.9406745E38)
            java.lang.String r5 = r0.getQuantityString(r2, r5, r1)
            java.lang.String r0 = "getQuantityString(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            android.content.res.Resources r1 = r4.getResources()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r3 = 2131886089(0x7f120009, float:1.9406747E38)
            java.lang.String r6 = r1.getQuantityString(r3, r6, r2)
            kotlin.jvm.internal.l.f(r6, r0)
            android.content.res.Resources r1 = r4.getResources()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r3 = 2131886090(0x7f12000a, float:1.940675E38)
            java.lang.String r7 = r1.getQuantityString(r3, r7, r2)
            kotlin.jvm.internal.l.f(r7, r0)
            r0 = 2132017743(0x7f14024f, float:1.9673773E38)
            java.lang.String r4 = r4.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            r0 = 3
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6, r7}
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r0)
            java.lang.String r4 = java.lang.String.format(r4, r5)
            return r4
    }

    public static final java.lang.String r(android.content.Context r4, int r5, int r6) {
            java.lang.String r0 = "ctx"
            kotlin.jvm.internal.l.g(r4, r0)
            android.content.res.Resources r0 = r4.getResources()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r2 = 2131886089(0x7f120009, float:1.9406747E38)
            java.lang.String r5 = r0.getQuantityString(r2, r5, r1)
            java.lang.String r0 = "getQuantityString(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            android.content.res.Resources r1 = r4.getResources()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r3 = 2131886090(0x7f12000a, float:1.940675E38)
            java.lang.String r6 = r1.getQuantityString(r3, r6, r2)
            kotlin.jvm.internal.l.f(r6, r0)
            r0 = 2132017744(0x7f140250, float:1.9673775E38)
            java.lang.String r4 = r4.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            r0 = 2
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6}
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r0)
            java.lang.String r4 = java.lang.String.format(r4, r5)
            return r4
    }

    public static final java.lang.String s(android.content.Context r11, java.util.Date r12, com.apple.android.music.utils.J.a r13, java.time.ZoneId r14) {
            java.lang.String r0 = "ctx"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r11 = "formatStyle"
            kotlin.jvm.internal.l.g(r13, r11)
            java.util.Locale r11 = java.util.Locale.getDefault()
            java.lang.String r0 = "MMM d"
            java.lang.String r11 = android.text.format.DateFormat.getBestDateTimePattern(r11, r0)
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r1 = "MMMM d yyyy"
            java.lang.String r0 = android.text.format.DateFormat.getBestDateTimePattern(r0, r1)
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r2 = "EEEE, MMM d"
            java.lang.String r1 = android.text.format.DateFormat.getBestDateTimePattern(r1, r2)
            java.util.Locale r2 = java.util.Locale.getDefault()
            java.lang.String r3 = "EEE, MMM d"
            java.lang.String r2 = android.text.format.DateFormat.getBestDateTimePattern(r2, r3)
            java.util.Calendar r3 = java.util.Calendar.getInstance()
            r3.setTime(r12)
            r4 = 1
            int r5 = r3.get(r4)
            r6 = 2
            int r6 = r3.get(r6)
            int r6 = r6 + r4
            r4 = 5
            int r7 = r3.get(r4)
            r4 = 11
            int r8 = r3.get(r4)
            r4 = 12
            int r9 = r3.get(r4)
            r4 = 13
            int r10 = r3.get(r4)
            java.time.LocalDateTime r3 = java.time.LocalDateTime.of(r5, r6, r7, r8, r9, r10)
            if (r14 != 0) goto L65
            java.time.ZoneId r14 = java.time.ZoneId.systemDefault()
        L65:
            java.time.Instant r12 = r12.toInstant()
            java.time.ZonedDateTime r12 = r12.atZone(r14)
            java.time.LocalDate r12 = r12.toLocalDate()
            java.time.format.FormatStyle r14 = java.time.format.FormatStyle.SHORT
            java.time.format.DateTimeFormatter r14 = java.time.format.DateTimeFormatter.ofLocalizedTime(r14)
            java.util.Locale r4 = java.util.Locale.getDefault()
            java.time.format.DecimalStyle r4 = java.time.format.DecimalStyle.of(r4)
            java.time.format.DateTimeFormatter r14 = r14.withDecimalStyle(r4)
            int[] r4 = com.apple.android.music.utils.J.b.f51138a
            int r13 = r13.ordinal()
            r13 = r4[r13]
            switch(r13) {
                case 1: goto L11d;
                case 2: goto L104;
                case 3: goto Le8;
                case 4: goto Lcc;
                case 5: goto Lb0;
                case 6: goto L94;
                default: goto L8e;
            }
        L8e:
            ai.n r11 = new ai.n
            r11.<init>()
            throw r11
        L94:
            java.util.Locale r11 = java.util.Locale.getDefault()
            java.time.format.DateTimeFormatter r11 = java.time.format.DateTimeFormatter.ofPattern(r1, r11)
            java.util.Locale r13 = java.util.Locale.getDefault()
            java.time.format.DecimalStyle r13 = java.time.format.DecimalStyle.of(r13)
            java.time.format.DateTimeFormatter r11 = r11.withDecimalStyle(r13)
            java.lang.String r11 = r12.format(r11)
            kotlin.jvm.internal.l.d(r11)
            return r11
        Lb0:
            java.util.Locale r11 = java.util.Locale.getDefault()
            java.time.format.DateTimeFormatter r11 = java.time.format.DateTimeFormatter.ofPattern(r2, r11)
            java.util.Locale r13 = java.util.Locale.getDefault()
            java.time.format.DecimalStyle r13 = java.time.format.DecimalStyle.of(r13)
            java.time.format.DateTimeFormatter r11 = r11.withDecimalStyle(r13)
            java.lang.String r11 = r12.format(r11)
            kotlin.jvm.internal.l.d(r11)
            return r11
        Lcc:
            java.util.Locale r11 = java.util.Locale.getDefault()
            java.time.format.DateTimeFormatter r11 = java.time.format.DateTimeFormatter.ofPattern(r0, r11)
            java.util.Locale r13 = java.util.Locale.getDefault()
            java.time.format.DecimalStyle r13 = java.time.format.DecimalStyle.of(r13)
            java.time.format.DateTimeFormatter r11 = r11.withDecimalStyle(r13)
            java.lang.String r11 = r12.format(r11)
            kotlin.jvm.internal.l.d(r11)
            return r11
        Le8:
            java.util.Locale r13 = java.util.Locale.getDefault()
            java.time.format.DateTimeFormatter r11 = java.time.format.DateTimeFormatter.ofPattern(r11, r13)
            java.util.Locale r13 = java.util.Locale.getDefault()
            java.time.format.DecimalStyle r13 = java.time.format.DecimalStyle.of(r13)
            java.time.format.DateTimeFormatter r11 = r11.withDecimalStyle(r13)
            java.lang.String r11 = r12.format(r11)
            kotlin.jvm.internal.l.d(r11)
            return r11
        L104:
            java.time.DayOfWeek r11 = r3.getDayOfWeek()
            java.time.format.TextStyle r12 = java.time.format.TextStyle.SHORT
            java.util.Locale r13 = java.util.Locale.getDefault()
            java.lang.String r11 = r11.getDisplayName(r12, r13)
            java.lang.String r12 = r3.format(r14)
            java.lang.String r13 = " "
            java.lang.String r11 = J3.C1334e.a(r11, r13, r12)
            return r11
        L11d:
            java.lang.String r11 = r3.format(r14)
            kotlin.jvm.internal.l.d(r11)
            return r11
    }

    public static final java.lang.String t(android.content.Context r2, java.util.Date r3, java.time.ZoneId r4) {
            java.lang.String r0 = "ctx"
            kotlin.jvm.internal.l.g(r2, r0)
            java.time.Instant r3 = r3.toInstant()
            java.time.ZonedDateTime r3 = r3.atZone(r4)
            java.time.DayOfWeek r4 = r3.getDayOfWeek()
            java.time.format.TextStyle r0 = java.time.format.TextStyle.SHORT
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r4 = r4.getDisplayName(r0, r1)
            boolean r2 = android.text.format.DateFormat.is24HourFormat(r2)
            if (r2 == 0) goto L24
            java.lang.String r2 = "HH:mm"
            goto L26
        L24:
            java.lang.String r2 = "h:mm a"
        L26:
            java.util.Locale r0 = java.util.Locale.getDefault()     // Catch: java.lang.IllegalArgumentException -> L53 java.time.DateTimeException -> L57
            java.lang.String r2 = android.text.format.DateFormat.getBestDateTimePattern(r0, r2)     // Catch: java.lang.IllegalArgumentException -> L53 java.time.DateTimeException -> L57
            java.util.Locale r0 = java.util.Locale.getDefault()     // Catch: java.lang.IllegalArgumentException -> L53 java.time.DateTimeException -> L57
            java.time.format.DateTimeFormatter r2 = java.time.format.DateTimeFormatter.ofPattern(r2, r0)     // Catch: java.lang.IllegalArgumentException -> L53 java.time.DateTimeException -> L57
            java.time.LocalTime r3 = r3.toLocalTime()     // Catch: java.lang.IllegalArgumentException -> L53 java.time.DateTimeException -> L57
            java.lang.String r2 = r3.format(r2)     // Catch: java.lang.IllegalArgumentException -> L53 java.time.DateTimeException -> L57
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.IllegalArgumentException -> L53 java.time.DateTimeException -> L57
            r3.<init>()     // Catch: java.lang.IllegalArgumentException -> L53 java.time.DateTimeException -> L57
            r3.append(r4)     // Catch: java.lang.IllegalArgumentException -> L53 java.time.DateTimeException -> L57
            java.lang.String r0 = " • "
            r3.append(r0)     // Catch: java.lang.IllegalArgumentException -> L53 java.time.DateTimeException -> L57
            r3.append(r2)     // Catch: java.lang.IllegalArgumentException -> L53 java.time.DateTimeException -> L57
            java.lang.String r2 = r3.toString()     // Catch: java.lang.IllegalArgumentException -> L53 java.time.DateTimeException -> L57
            return r2
        L53:
            kotlin.jvm.internal.l.d(r4)
            goto L5a
        L57:
            kotlin.jvm.internal.l.d(r4)
        L5a:
            return r4
    }
}
