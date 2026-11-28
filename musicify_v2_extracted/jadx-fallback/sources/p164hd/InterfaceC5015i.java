package p164hd;

/* JADX INFO: renamed from: hd.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@java.lang.annotation.Target({java.lang.annotation.ElementType.ANNOTATION_TYPE, java.lang.annotation.ElementType.FIELD, java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.PARAMETER, java.lang.annotation.ElementType.TYPE})
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
public @interface InterfaceC5015i {

    /* JADX INFO: renamed from: hd.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<p164hd.InterfaceC5015i.a> {
        private static final /* synthetic */ p164hd.InterfaceC5015i.a[] $VALUES = null;
        public static final p164hd.InterfaceC5015i.a ACCEPT_CASE_INSENSITIVE_PROPERTIES = null;
        public static final p164hd.InterfaceC5015i.a ACCEPT_SINGLE_VALUE_AS_ARRAY = null;
        public static final p164hd.InterfaceC5015i.a ADJUST_DATES_TO_CONTEXT_TIME_ZONE = null;
        public static final p164hd.InterfaceC5015i.a WRITE_DATES_WITH_ZONE_ID = null;
        public static final p164hd.InterfaceC5015i.a WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS = null;
        public static final p164hd.InterfaceC5015i.a WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED = null;
        public static final p164hd.InterfaceC5015i.a WRITE_SORTED_MAP_ENTRIES = null;

        static {
                hd.i$a r0 = new hd.i$a
                java.lang.String r1 = "ACCEPT_SINGLE_VALUE_AS_ARRAY"
                r2 = 0
                r0.<init>(r1, r2)
                p164hd.InterfaceC5015i.a.ACCEPT_SINGLE_VALUE_AS_ARRAY = r0
                hd.i$a r1 = new hd.i$a
                java.lang.String r2 = "ACCEPT_CASE_INSENSITIVE_PROPERTIES"
                r3 = 1
                r1.<init>(r2, r3)
                p164hd.InterfaceC5015i.a.ACCEPT_CASE_INSENSITIVE_PROPERTIES = r1
                hd.i$a r2 = new hd.i$a
                java.lang.String r3 = "WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS"
                r4 = 2
                r2.<init>(r3, r4)
                p164hd.InterfaceC5015i.a.WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS = r2
                hd.i$a r3 = new hd.i$a
                java.lang.String r4 = "WRITE_DATES_WITH_ZONE_ID"
                r5 = 3
                r3.<init>(r4, r5)
                p164hd.InterfaceC5015i.a.WRITE_DATES_WITH_ZONE_ID = r3
                hd.i$a r4 = new hd.i$a
                java.lang.String r5 = "WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED"
                r6 = 4
                r4.<init>(r5, r6)
                p164hd.InterfaceC5015i.a.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED = r4
                hd.i$a r5 = new hd.i$a
                java.lang.String r6 = "WRITE_SORTED_MAP_ENTRIES"
                r7 = 5
                r5.<init>(r6, r7)
                p164hd.InterfaceC5015i.a.WRITE_SORTED_MAP_ENTRIES = r5
                hd.i$a r6 = new hd.i$a
                java.lang.String r7 = "ADJUST_DATES_TO_CONTEXT_TIME_ZONE"
                r8 = 6
                r6.<init>(r7, r8)
                p164hd.InterfaceC5015i.a.ADJUST_DATES_TO_CONTEXT_TIME_ZONE = r6
                hd.i$a[] r0 = new p164hd.InterfaceC5015i.a[]{r0, r1, r2, r3, r4, r5, r6}
                p164hd.InterfaceC5015i.a.$VALUES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static p164hd.InterfaceC5015i.a valueOf(java.lang.String r1) {
                java.lang.Class<hd.i$a> r0 = p164hd.InterfaceC5015i.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                hd.i$a r1 = (p164hd.InterfaceC5015i.a) r1
                return r1
        }

        public static p164hd.InterfaceC5015i.a[] values() {
                hd.i$a[] r0 = p164hd.InterfaceC5015i.a.$VALUES
                java.lang.Object r0 = r0.clone()
                hd.i$a[] r0 = (p164hd.InterfaceC5015i.a[]) r0
                return r0
        }
    }

    /* JADX INFO: renamed from: hd.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final p164hd.InterfaceC5015i.b f59199c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f59200a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f59201b;

        static {
                hd.i$b r0 = new hd.i$b
                r1 = 0
                r0.<init>(r1, r1)
                p164hd.InterfaceC5015i.b.f59199c = r0
                return
        }

        public b(int r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f59200a = r1
                r0.f59201b = r2
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r5 != r4) goto L4
                return r0
            L4:
                r1 = 0
                if (r5 != 0) goto L8
                return r1
            L8:
                java.lang.Class r2 = r5.getClass()
                java.lang.Class<hd.i$b> r3 = p164hd.InterfaceC5015i.b.class
                if (r2 == r3) goto L11
                return r1
            L11:
                hd.i$b r5 = (p164hd.InterfaceC5015i.b) r5
                int r2 = r5.f59200a
                int r3 = r4.f59200a
                if (r2 != r3) goto L20
                int r5 = r5.f59201b
                int r4 = r4.f59201b
                if (r5 != r4) goto L20
                return r0
            L20:
                return r1
        }

        public final int hashCode() {
                r1 = this;
                int r0 = r1.f59201b
                int r1 = r1.f59200a
                int r0 = r0 + r1
                return r0
        }

        public final java.lang.String toString() {
                r1 = this;
                hd.i$b r0 = p164hd.InterfaceC5015i.b.f59199c
                if (r1 != r0) goto L7
                java.lang.String r1 = "EMPTY"
                return r1
            L7:
                int r0 = r1.f59200a
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                int r1 = r1.f59201b
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
                java.lang.String r0 = "(enabled=0x%x,disabled=0x%x)"
                java.lang.String r1 = java.lang.String.format(r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: hd.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<p164hd.InterfaceC5015i.c> {
        private static final /* synthetic */ p164hd.InterfaceC5015i.c[] $VALUES = null;
        public static final p164hd.InterfaceC5015i.c ANY = null;
        public static final p164hd.InterfaceC5015i.c ARRAY = null;
        public static final p164hd.InterfaceC5015i.c BOOLEAN = null;
        public static final p164hd.InterfaceC5015i.c NATURAL = null;
        public static final p164hd.InterfaceC5015i.c NUMBER = null;
        public static final p164hd.InterfaceC5015i.c NUMBER_FLOAT = null;
        public static final p164hd.InterfaceC5015i.c NUMBER_INT = null;
        public static final p164hd.InterfaceC5015i.c OBJECT = null;
        public static final p164hd.InterfaceC5015i.c SCALAR = null;
        public static final p164hd.InterfaceC5015i.c STRING = null;

        static {
                hd.i$c r0 = new hd.i$c
                java.lang.String r1 = "ANY"
                r2 = 0
                r0.<init>(r1, r2)
                p164hd.InterfaceC5015i.c.ANY = r0
                hd.i$c r1 = new hd.i$c
                java.lang.String r2 = "NATURAL"
                r3 = 1
                r1.<init>(r2, r3)
                p164hd.InterfaceC5015i.c.NATURAL = r1
                hd.i$c r2 = new hd.i$c
                java.lang.String r3 = "SCALAR"
                r4 = 2
                r2.<init>(r3, r4)
                p164hd.InterfaceC5015i.c.SCALAR = r2
                hd.i$c r3 = new hd.i$c
                java.lang.String r4 = "ARRAY"
                r5 = 3
                r3.<init>(r4, r5)
                p164hd.InterfaceC5015i.c.ARRAY = r3
                hd.i$c r4 = new hd.i$c
                java.lang.String r5 = "OBJECT"
                r6 = 4
                r4.<init>(r5, r6)
                p164hd.InterfaceC5015i.c.OBJECT = r4
                hd.i$c r5 = new hd.i$c
                java.lang.String r6 = "NUMBER"
                r7 = 5
                r5.<init>(r6, r7)
                p164hd.InterfaceC5015i.c.NUMBER = r5
                hd.i$c r6 = new hd.i$c
                java.lang.String r7 = "NUMBER_FLOAT"
                r8 = 6
                r6.<init>(r7, r8)
                p164hd.InterfaceC5015i.c.NUMBER_FLOAT = r6
                hd.i$c r7 = new hd.i$c
                java.lang.String r8 = "NUMBER_INT"
                r9 = 7
                r7.<init>(r8, r9)
                p164hd.InterfaceC5015i.c.NUMBER_INT = r7
                hd.i$c r8 = new hd.i$c
                java.lang.String r9 = "STRING"
                r10 = 8
                r8.<init>(r9, r10)
                p164hd.InterfaceC5015i.c.STRING = r8
                hd.i$c r9 = new hd.i$c
                java.lang.String r10 = "BOOLEAN"
                r11 = 9
                r9.<init>(r10, r11)
                p164hd.InterfaceC5015i.c.BOOLEAN = r9
                hd.i$c[] r0 = new p164hd.InterfaceC5015i.c[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9}
                p164hd.InterfaceC5015i.c.$VALUES = r0
                return
        }

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static p164hd.InterfaceC5015i.c valueOf(java.lang.String r1) {
                java.lang.Class<hd.i$c> r0 = p164hd.InterfaceC5015i.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                hd.i$c r1 = (p164hd.InterfaceC5015i.c) r1
                return r1
        }

        public static p164hd.InterfaceC5015i.c[] values() {
                hd.i$c[] r0 = p164hd.InterfaceC5015i.c.$VALUES
                java.lang.Object r0 = r0.clone()
                hd.i$c[] r0 = (p164hd.InterfaceC5015i.c[]) r0
                return r0
        }

        public final boolean a() {
                r1 = this;
                hd.i$c r0 = p164hd.InterfaceC5015i.c.NUMBER
                if (r1 == r0) goto Lf
                hd.i$c r0 = p164hd.InterfaceC5015i.c.NUMBER_INT
                if (r1 == r0) goto Lf
                hd.i$c r0 = p164hd.InterfaceC5015i.c.NUMBER_FLOAT
                if (r1 != r0) goto Ld
                goto Lf
            Ld:
                r1 = 0
                return r1
            Lf:
                r1 = 1
                return r1
        }
    }

    /* JADX INFO: renamed from: hd.i$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d implements java.io.Serializable {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final p164hd.InterfaceC5015i.d f59202h = null;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f59203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p164hd.InterfaceC5015i.c f59204b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.Locale f59205c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f59206d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.lang.Boolean f59207e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final p164hd.InterfaceC5015i.b f59208f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public transient java.util.TimeZone f59209g;

        static {
                hd.i$d r0 = new hd.i$d
                r0.<init>()
                p164hd.InterfaceC5015i.d.f59202h = r0
                return
        }

        public d() {
                r7 = this;
                hd.i$c r2 = p164hd.InterfaceC5015i.c.ANY
                hd.i$b r5 = p164hd.InterfaceC5015i.b.f59199c
                r6 = 0
                java.lang.String r1 = ""
                java.lang.String r3 = ""
                java.lang.String r4 = ""
                r0 = r7
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return
        }

        public d(java.lang.String r14, p164hd.InterfaceC5015i.c r15, java.lang.String r16, java.lang.String r17, p164hd.InterfaceC5015i.b r18, java.lang.Boolean r19) {
                r13 = this;
                r0 = r16
                r1 = r17
                r2 = 0
                java.lang.String r3 = "##default"
                if (r0 == 0) goto L1d
                int r4 = r0.length()
                if (r4 == 0) goto L1d
                boolean r4 = r3.equals(r0)
                if (r4 == 0) goto L16
                goto L1d
            L16:
                java.util.Locale r4 = new java.util.Locale
                r4.<init>(r0)
                r8 = r4
                goto L1e
            L1d:
                r8 = r2
            L1e:
                if (r1 == 0) goto L2f
                int r0 = r1.length()
                if (r0 == 0) goto L2f
                boolean r0 = r3.equals(r1)
                if (r0 == 0) goto L2d
                goto L2f
            L2d:
                r9 = r1
                goto L30
            L2f:
                r9 = r2
            L30:
                r10 = 0
                r5 = r13
                r6 = r14
                r7 = r15
                r11 = r18
                r12 = r19
                r5.<init>(r6, r7, r8, r9, r10, r11, r12)
                return
        }

        public d(java.lang.String r1, p164hd.InterfaceC5015i.c r2, java.util.Locale r3, java.lang.String r4, java.util.TimeZone r5, p164hd.InterfaceC5015i.b r6, java.lang.Boolean r7) {
                r0 = this;
                r0.<init>()
                r0.f59203a = r1
                if (r2 != 0) goto L9
                hd.i$c r2 = p164hd.InterfaceC5015i.c.ANY
            L9:
                r0.f59204b = r2
                r0.f59205c = r3
                r0.f59209g = r5
                r0.f59206d = r4
                if (r6 != 0) goto L15
                hd.i$b r6 = p164hd.InterfaceC5015i.b.f59199c
            L15:
                r0.f59208f = r6
                r0.f59207e = r7
                return
        }

        public static boolean a(java.io.Serializable r1, java.lang.Object r2) {
                r0 = 0
                if (r2 != 0) goto L8
                if (r1 != 0) goto L7
                r1 = 1
                return r1
            L7:
                return r0
            L8:
                if (r1 != 0) goto Lb
                return r0
            Lb:
                boolean r1 = r2.equals(r1)
                return r1
        }

        public final java.lang.Boolean b(p164hd.InterfaceC5015i.a r2) {
                r1 = this;
                hd.i$b r1 = r1.f59208f
                r1.getClass()
                r0 = 1
                int r2 = r2.ordinal()
                int r2 = r0 << r2
                int r0 = r1.f59201b
                r0 = r0 & r2
                if (r0 == 0) goto L14
                java.lang.Boolean r1 = java.lang.Boolean.FALSE
                return r1
            L14:
                int r1 = r1.f59200a
                r1 = r1 & r2
                if (r1 == 0) goto L1c
                java.lang.Boolean r1 = java.lang.Boolean.TRUE
                return r1
            L1c:
                r1 = 0
                return r1
        }

        public final boolean c() {
                r1 = this;
                java.util.TimeZone r0 = r1.f59209g
                if (r0 != 0) goto L11
                java.lang.String r1 = r1.f59206d
                if (r1 == 0) goto Lf
                boolean r1 = r1.isEmpty()
                if (r1 != 0) goto Lf
                goto L11
            Lf:
                r1 = 0
                return r1
            L11:
                r1 = 1
                return r1
        }

        public final p164hd.InterfaceC5015i.d d(p164hd.InterfaceC5015i.d r10) {
                r9 = this;
                if (r10 == 0) goto L7f
                hd.i$d r0 = p164hd.InterfaceC5015i.d.f59202h
                if (r10 == r0) goto L7f
                if (r10 != r9) goto La
                goto L7f
            La:
                if (r9 != r0) goto Ld
                return r10
            Ld:
                java.lang.String r0 = r10.f59203a
                if (r0 == 0) goto L1a
                boolean r1 = r0.isEmpty()
                if (r1 == 0) goto L18
                goto L1a
            L18:
                r2 = r0
                goto L1d
            L1a:
                java.lang.String r0 = r9.f59203a
                goto L18
            L1d:
                hd.i$c r0 = p164hd.InterfaceC5015i.c.ANY
                hd.i$c r1 = r10.f59204b
                if (r1 != r0) goto L25
                hd.i$c r1 = r9.f59204b
            L25:
                r3 = r1
                java.util.Locale r0 = r10.f59205c
                if (r0 != 0) goto L2c
                java.util.Locale r0 = r9.f59205c
            L2c:
                r4 = r0
                hd.i$b r0 = r10.f59208f
                hd.i$b r1 = r9.f59208f
                if (r1 != 0) goto L35
            L33:
                r7 = r0
                goto L5c
            L35:
                if (r0 != 0) goto L38
                goto L54
            L38:
                int r5 = r0.f59201b
                int r6 = r0.f59200a
                if (r5 != 0) goto L41
                if (r6 != 0) goto L41
                goto L54
            L41:
                int r7 = r1.f59201b
                int r8 = r1.f59200a
                if (r8 != 0) goto L4a
                if (r7 != 0) goto L4a
                goto L33
            L4a:
                int r0 = ~r5
                r0 = r0 & r8
                r0 = r0 | r6
                int r6 = ~r6
                r6 = r6 & r7
                r5 = r5 | r6
                if (r0 != r8) goto L56
                if (r5 != r7) goto L56
            L54:
                r0 = r1
                goto L33
            L56:
                hd.i$b r1 = new hd.i$b
                r1.<init>(r0, r5)
                goto L54
            L5c:
                java.lang.Boolean r0 = r10.f59207e
                if (r0 != 0) goto L62
                java.lang.Boolean r0 = r9.f59207e
            L62:
                r8 = r0
                java.lang.String r0 = r10.f59206d
                if (r0 == 0) goto L73
                boolean r1 = r0.isEmpty()
                if (r1 == 0) goto L6e
                goto L73
            L6e:
                java.util.TimeZone r9 = r10.f59209g
                r6 = r9
            L71:
                r5 = r0
                goto L79
            L73:
                java.util.TimeZone r10 = r9.f59209g
                java.lang.String r0 = r9.f59206d
                r6 = r10
                goto L71
            L79:
                hd.i$d r1 = new hd.i$d
                r1.<init>(r2, r3, r4, r5, r6, r7, r8)
                return r1
            L7f:
                return r9
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r3 != r2) goto L3
                goto L54
            L3:
                if (r3 != 0) goto L6
                goto L56
            L6:
                java.lang.Class r0 = r3.getClass()
                java.lang.Class<hd.i$d> r1 = p164hd.InterfaceC5015i.d.class
                if (r0 == r1) goto Lf
                goto L56
            Lf:
                hd.i$d r3 = (p164hd.InterfaceC5015i.d) r3
                hd.i$c r0 = r2.f59204b
                hd.i$c r1 = r3.f59204b
                if (r0 != r1) goto L56
                hd.i$b r0 = r2.f59208f
                hd.i$b r1 = r3.f59208f
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L22
                goto L56
            L22:
                java.lang.Boolean r0 = r2.f59207e
                java.lang.Boolean r1 = r3.f59207e
                boolean r0 = a(r1, r0)
                if (r0 == 0) goto L56
                java.lang.String r0 = r2.f59206d
                java.lang.String r1 = r3.f59206d
                boolean r0 = a(r1, r0)
                if (r0 == 0) goto L56
                java.lang.String r0 = r2.f59203a
                java.lang.String r1 = r3.f59203a
                boolean r0 = a(r1, r0)
                if (r0 == 0) goto L56
                java.util.TimeZone r0 = r2.f59209g
                java.util.TimeZone r1 = r3.f59209g
                boolean r0 = a(r1, r0)
                if (r0 == 0) goto L56
                java.util.Locale r2 = r2.f59205c
                java.util.Locale r3 = r3.f59205c
                boolean r2 = a(r3, r2)
                if (r2 == 0) goto L56
            L54:
                r2 = 1
                return r2
            L56:
                r2 = 0
                return r2
        }

        public final int hashCode() {
                r2 = this;
                java.lang.String r0 = r2.f59206d
                if (r0 != 0) goto L6
                r0 = 1
                goto La
            L6:
                int r0 = r0.hashCode()
            La:
                java.lang.String r1 = r2.f59203a
                if (r1 == 0) goto L13
                int r1 = r1.hashCode()
                r0 = r0 ^ r1
            L13:
                hd.i$c r1 = r2.f59204b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                java.lang.Boolean r0 = r2.f59207e
                if (r0 == 0) goto L23
                int r0 = r0.hashCode()
                r1 = r1 ^ r0
            L23:
                java.util.Locale r0 = r2.f59205c
                if (r0 == 0) goto L2c
                int r0 = r0.hashCode()
                int r1 = r1 + r0
            L2c:
                hd.i$b r2 = r2.f59208f
                int r2 = r2.hashCode()
                r2 = r2 ^ r1
                return r2
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "JsonFormat.Value(pattern="
                r0.<init>(r1)
                java.lang.String r1 = r2.f59203a
                r0.append(r1)
                java.lang.String r1 = ",shape="
                r0.append(r1)
                hd.i$c r1 = r2.f59204b
                r0.append(r1)
                java.lang.String r1 = ",lenient="
                r0.append(r1)
                java.lang.Boolean r1 = r2.f59207e
                r0.append(r1)
                java.lang.String r1 = ",locale="
                r0.append(r1)
                java.util.Locale r1 = r2.f59205c
                r0.append(r1)
                java.lang.String r1 = ",timezone="
                r0.append(r1)
                java.lang.String r1 = r2.f59206d
                r0.append(r1)
                java.lang.String r1 = ",features="
                r0.append(r1)
                hd.i$b r2 = r2.f59208f
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    p164hd.J lenient() default p164hd.J.DEFAULT;

    java.lang.String locale() default "##default";

    java.lang.String pattern() default "";

    p164hd.InterfaceC5015i.c shape() default p164hd.InterfaceC5015i.c.ANY;

    java.lang.String timezone() default "##default";

    p164hd.InterfaceC5015i.a[] with() default {};

    p164hd.InterfaceC5015i.a[] without() default {};
}
