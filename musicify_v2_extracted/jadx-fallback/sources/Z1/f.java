package Z1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I3.W f27595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f27596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.HashMap<java.lang.Object, Z1.e> f27597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.HashMap<java.lang.Object, Z1.d> f27598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.HashMap<java.lang.String, java.util.ArrayList<java.lang.String>> f27599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Z1.a f27600f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f27601g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.ArrayList<java.lang.Object> f27602h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.util.ArrayList<p048c2.e> f27603i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f27604j;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<Z1.f.a> {
        private static final /* synthetic */ Z1.f.a[] $VALUES = null;
        public static final Z1.f.a PACKED = null;
        public static final Z1.f.a SPREAD = null;
        public static final Z1.f.a SPREAD_INSIDE = null;
        public static java.util.Map<java.lang.String, Z1.f.a> chainMap;
        public static java.util.Map<java.lang.String, java.lang.Integer> valueMap;

        static {
                Z1.f$a r0 = new Z1.f$a
                java.lang.String r1 = "SPREAD"
                r2 = 0
                r0.<init>(r1, r2)
                Z1.f.a.SPREAD = r0
                Z1.f$a r1 = new Z1.f$a
                java.lang.String r3 = "SPREAD_INSIDE"
                r4 = 1
                r1.<init>(r3, r4)
                Z1.f.a.SPREAD_INSIDE = r1
                Z1.f$a r3 = new Z1.f$a
                java.lang.String r5 = "PACKED"
                r6 = 2
                r3.<init>(r5, r6)
                Z1.f.a.PACKED = r3
                Z1.f$a[] r5 = new Z1.f.a[]{r0, r1, r3}
                Z1.f.a.$VALUES = r5
                java.util.HashMap r5 = new java.util.HashMap
                r5.<init>()
                Z1.f.a.chainMap = r5
                java.util.HashMap r5 = new java.util.HashMap
                r5.<init>()
                Z1.f.a.valueMap = r5
                java.util.Map<java.lang.String, Z1.f$a> r5 = Z1.f.a.chainMap
                java.lang.String r7 = "packed"
                r5.put(r7, r3)
                java.util.Map<java.lang.String, Z1.f$a> r3 = Z1.f.a.chainMap
                java.lang.String r5 = "spread_inside"
                r3.put(r5, r1)
                java.util.Map<java.lang.String, Z1.f$a> r1 = Z1.f.a.chainMap
                java.lang.String r3 = "spread"
                r1.put(r3, r0)
                java.util.Map<java.lang.String, java.lang.Integer> r0 = Z1.f.a.valueMap
                java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
                r0.put(r7, r1)
                java.util.Map<java.lang.String, java.lang.Integer> r0 = Z1.f.a.valueMap
                java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
                r0.put(r5, r1)
                java.util.Map<java.lang.String, java.lang.Integer> r0 = Z1.f.a.valueMap
                java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
                r0.put(r3, r1)
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static int a(java.lang.String r1) {
                java.util.Map<java.lang.String, java.lang.Integer> r0 = Z1.f.a.valueMap
                boolean r0 = r0.containsKey(r1)
                if (r0 == 0) goto L15
                java.util.Map<java.lang.String, java.lang.Integer> r0 = Z1.f.a.valueMap
                java.lang.Object r1 = r0.get(r1)
                java.lang.Integer r1 = (java.lang.Integer) r1
                int r1 = r1.intValue()
                return r1
            L15:
                r1 = -1
                return r1
        }

        public static Z1.f.a valueOf(java.lang.String r1) {
                java.lang.Class<Z1.f$a> r0 = Z1.f.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Z1.f$a r1 = (Z1.f.a) r1
                return r1
        }

        public static Z1.f.a[] values() {
                Z1.f$a[] r0 = Z1.f.a.$VALUES
                java.lang.Object r0 = r0.clone()
                Z1.f$a[] r0 = (Z1.f.a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<Z1.f.b> {
        private static final /* synthetic */ Z1.f.b[] $VALUES = null;
        public static final Z1.f.b BASELINE_TO_BASELINE = null;
        public static final Z1.f.b BASELINE_TO_BOTTOM = null;
        public static final Z1.f.b BASELINE_TO_TOP = null;
        public static final Z1.f.b BOTTOM_TO_BASELINE = null;
        public static final Z1.f.b BOTTOM_TO_BOTTOM = null;
        public static final Z1.f.b BOTTOM_TO_TOP = null;
        public static final Z1.f.b CENTER_HORIZONTALLY = null;
        public static final Z1.f.b CENTER_VERTICALLY = null;
        public static final Z1.f.b CIRCULAR_CONSTRAINT = null;
        public static final Z1.f.b END_TO_END = null;
        public static final Z1.f.b END_TO_START = null;
        public static final Z1.f.b LEFT_TO_LEFT = null;
        public static final Z1.f.b LEFT_TO_RIGHT = null;
        public static final Z1.f.b RIGHT_TO_LEFT = null;
        public static final Z1.f.b RIGHT_TO_RIGHT = null;
        public static final Z1.f.b START_TO_END = null;
        public static final Z1.f.b START_TO_START = null;
        public static final Z1.f.b TOP_TO_BASELINE = null;
        public static final Z1.f.b TOP_TO_BOTTOM = null;
        public static final Z1.f.b TOP_TO_TOP = null;

        static {
                Z1.f$b r1 = new Z1.f$b
                java.lang.String r0 = "LEFT_TO_LEFT"
                r2 = 0
                r1.<init>(r0, r2)
                Z1.f.b.LEFT_TO_LEFT = r1
                Z1.f$b r2 = new Z1.f$b
                java.lang.String r0 = "LEFT_TO_RIGHT"
                r3 = 1
                r2.<init>(r0, r3)
                Z1.f.b.LEFT_TO_RIGHT = r2
                Z1.f$b r3 = new Z1.f$b
                java.lang.String r0 = "RIGHT_TO_LEFT"
                r4 = 2
                r3.<init>(r0, r4)
                Z1.f.b.RIGHT_TO_LEFT = r3
                Z1.f$b r4 = new Z1.f$b
                java.lang.String r0 = "RIGHT_TO_RIGHT"
                r5 = 3
                r4.<init>(r0, r5)
                Z1.f.b.RIGHT_TO_RIGHT = r4
                Z1.f$b r5 = new Z1.f$b
                java.lang.String r0 = "START_TO_START"
                r6 = 4
                r5.<init>(r0, r6)
                Z1.f.b.START_TO_START = r5
                Z1.f$b r6 = new Z1.f$b
                java.lang.String r0 = "START_TO_END"
                r7 = 5
                r6.<init>(r0, r7)
                Z1.f.b.START_TO_END = r6
                Z1.f$b r7 = new Z1.f$b
                java.lang.String r0 = "END_TO_START"
                r8 = 6
                r7.<init>(r0, r8)
                Z1.f.b.END_TO_START = r7
                Z1.f$b r8 = new Z1.f$b
                java.lang.String r0 = "END_TO_END"
                r9 = 7
                r8.<init>(r0, r9)
                Z1.f.b.END_TO_END = r8
                Z1.f$b r9 = new Z1.f$b
                java.lang.String r0 = "TOP_TO_TOP"
                r10 = 8
                r9.<init>(r0, r10)
                Z1.f.b.TOP_TO_TOP = r9
                Z1.f$b r10 = new Z1.f$b
                java.lang.String r0 = "TOP_TO_BOTTOM"
                r11 = 9
                r10.<init>(r0, r11)
                Z1.f.b.TOP_TO_BOTTOM = r10
                Z1.f$b r11 = new Z1.f$b
                java.lang.String r0 = "TOP_TO_BASELINE"
                r12 = 10
                r11.<init>(r0, r12)
                Z1.f.b.TOP_TO_BASELINE = r11
                Z1.f$b r12 = new Z1.f$b
                java.lang.String r0 = "BOTTOM_TO_TOP"
                r13 = 11
                r12.<init>(r0, r13)
                Z1.f.b.BOTTOM_TO_TOP = r12
                Z1.f$b r13 = new Z1.f$b
                java.lang.String r0 = "BOTTOM_TO_BOTTOM"
                r14 = 12
                r13.<init>(r0, r14)
                Z1.f.b.BOTTOM_TO_BOTTOM = r13
                Z1.f$b r14 = new Z1.f$b
                java.lang.String r0 = "BOTTOM_TO_BASELINE"
                r15 = 13
                r14.<init>(r0, r15)
                Z1.f.b.BOTTOM_TO_BASELINE = r14
                Z1.f$b r15 = new Z1.f$b
                java.lang.String r0 = "BASELINE_TO_BASELINE"
                r16 = r1
                r1 = 14
                r15.<init>(r0, r1)
                Z1.f.b.BASELINE_TO_BASELINE = r15
                Z1.f$b r0 = new Z1.f$b
                java.lang.String r1 = "BASELINE_TO_TOP"
                r17 = r2
                r2 = 15
                r0.<init>(r1, r2)
                Z1.f.b.BASELINE_TO_TOP = r0
                Z1.f$b r1 = new Z1.f$b
                java.lang.String r2 = "BASELINE_TO_BOTTOM"
                r18 = r0
                r0 = 16
                r1.<init>(r2, r0)
                Z1.f.b.BASELINE_TO_BOTTOM = r1
                Z1.f$b r0 = new Z1.f$b
                java.lang.String r2 = "CENTER_HORIZONTALLY"
                r19 = r1
                r1 = 17
                r0.<init>(r2, r1)
                Z1.f.b.CENTER_HORIZONTALLY = r0
                Z1.f$b r1 = new Z1.f$b
                java.lang.String r2 = "CENTER_VERTICALLY"
                r20 = r0
                r0 = 18
                r1.<init>(r2, r0)
                Z1.f.b.CENTER_VERTICALLY = r1
                Z1.f$b r0 = new Z1.f$b
                java.lang.String r2 = "CIRCULAR_CONSTRAINT"
                r21 = r1
                r1 = 19
                r0.<init>(r2, r1)
                Z1.f.b.CIRCULAR_CONSTRAINT = r0
                r1 = r16
                r2 = r17
                r16 = r18
                r17 = r19
                r18 = r20
                r19 = r21
                r20 = r0
                Z1.f$b[] r0 = new Z1.f.b[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20}
                Z1.f.b.$VALUES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Z1.f.b valueOf(java.lang.String r1) {
                java.lang.Class<Z1.f$b> r0 = Z1.f.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Z1.f$b r1 = (Z1.f.b) r1
                return r1
        }

        public static Z1.f.b[] values() {
                Z1.f$b[] r0 = Z1.f.b.$VALUES
                java.lang.Object r0 = r0.clone()
                Z1.f$b[] r0 = (Z1.f.b[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<Z1.f.c> {
        private static final /* synthetic */ Z1.f.c[] $VALUES = null;
        public static final Z1.f.c BOTTOM = null;
        public static final Z1.f.c END = null;
        public static final Z1.f.c LEFT = null;
        public static final Z1.f.c RIGHT = null;
        public static final Z1.f.c START = null;
        public static final Z1.f.c TOP = null;

        static {
                Z1.f$c r0 = new Z1.f$c
                java.lang.String r1 = "LEFT"
                r2 = 0
                r0.<init>(r1, r2)
                Z1.f.c.LEFT = r0
                Z1.f$c r1 = new Z1.f$c
                java.lang.String r2 = "RIGHT"
                r3 = 1
                r1.<init>(r2, r3)
                Z1.f.c.RIGHT = r1
                Z1.f$c r2 = new Z1.f$c
                java.lang.String r3 = "START"
                r4 = 2
                r2.<init>(r3, r4)
                Z1.f.c.START = r2
                Z1.f$c r3 = new Z1.f$c
                java.lang.String r4 = "END"
                r5 = 3
                r3.<init>(r4, r5)
                Z1.f.c.END = r3
                Z1.f$c r4 = new Z1.f$c
                java.lang.String r5 = "TOP"
                r6 = 4
                r4.<init>(r5, r6)
                Z1.f.c.TOP = r4
                Z1.f$c r5 = new Z1.f$c
                java.lang.String r6 = "BOTTOM"
                r7 = 5
                r5.<init>(r6, r7)
                Z1.f.c.BOTTOM = r5
                Z1.f$c[] r0 = new Z1.f.c[]{r0, r1, r2, r3, r4, r5}
                Z1.f.c.$VALUES = r0
                return
        }

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Z1.f.c valueOf(java.lang.String r1) {
                java.lang.Class<Z1.f$c> r0 = Z1.f.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Z1.f$c r1 = (Z1.f.c) r1
                return r1
        }

        public static Z1.f.c[] values() {
                Z1.f$c[] r0 = Z1.f.c.$VALUES
                java.lang.Object r0 = r0.clone()
                Z1.f$c[] r0 = (Z1.f.c[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum d extends java.lang.Enum<Z1.f.d> {
        private static final /* synthetic */ Z1.f.d[] $VALUES = null;
        public static final Z1.f.d ALIGN_HORIZONTALLY = null;
        public static final Z1.f.d ALIGN_VERTICALLY = null;
        public static final Z1.f.d BARRIER = null;
        public static final Z1.f.d COLUMN = null;
        public static final Z1.f.d FLOW = null;
        public static final Z1.f.d GRID = null;
        public static final Z1.f.d HORIZONTAL_CHAIN = null;
        public static final Z1.f.d HORIZONTAL_FLOW = null;
        public static final Z1.f.d LAYER = null;
        public static final Z1.f.d ROW = null;
        public static final Z1.f.d VERTICAL_CHAIN = null;
        public static final Z1.f.d VERTICAL_FLOW = null;

        static {
                Z1.f$d r0 = new Z1.f$d
                java.lang.String r1 = "HORIZONTAL_CHAIN"
                r2 = 0
                r0.<init>(r1, r2)
                Z1.f.d.HORIZONTAL_CHAIN = r0
                Z1.f$d r1 = new Z1.f$d
                java.lang.String r2 = "VERTICAL_CHAIN"
                r3 = 1
                r1.<init>(r2, r3)
                Z1.f.d.VERTICAL_CHAIN = r1
                Z1.f$d r2 = new Z1.f$d
                java.lang.String r3 = "ALIGN_HORIZONTALLY"
                r4 = 2
                r2.<init>(r3, r4)
                Z1.f.d.ALIGN_HORIZONTALLY = r2
                Z1.f$d r3 = new Z1.f$d
                java.lang.String r4 = "ALIGN_VERTICALLY"
                r5 = 3
                r3.<init>(r4, r5)
                Z1.f.d.ALIGN_VERTICALLY = r3
                Z1.f$d r4 = new Z1.f$d
                java.lang.String r5 = "BARRIER"
                r6 = 4
                r4.<init>(r5, r6)
                Z1.f.d.BARRIER = r4
                Z1.f$d r5 = new Z1.f$d
                java.lang.String r6 = "LAYER"
                r7 = 5
                r5.<init>(r6, r7)
                Z1.f.d.LAYER = r5
                Z1.f$d r6 = new Z1.f$d
                java.lang.String r7 = "HORIZONTAL_FLOW"
                r8 = 6
                r6.<init>(r7, r8)
                Z1.f.d.HORIZONTAL_FLOW = r6
                Z1.f$d r7 = new Z1.f$d
                java.lang.String r8 = "VERTICAL_FLOW"
                r9 = 7
                r7.<init>(r8, r9)
                Z1.f.d.VERTICAL_FLOW = r7
                Z1.f$d r8 = new Z1.f$d
                java.lang.String r9 = "GRID"
                r10 = 8
                r8.<init>(r9, r10)
                Z1.f.d.GRID = r8
                Z1.f$d r9 = new Z1.f$d
                java.lang.String r10 = "ROW"
                r11 = 9
                r9.<init>(r10, r11)
                Z1.f.d.ROW = r9
                Z1.f$d r10 = new Z1.f$d
                java.lang.String r11 = "COLUMN"
                r12 = 10
                r10.<init>(r11, r12)
                Z1.f.d.COLUMN = r10
                Z1.f$d r11 = new Z1.f$d
                java.lang.String r12 = "FLOW"
                r13 = 11
                r11.<init>(r12, r13)
                Z1.f.d.FLOW = r11
                Z1.f$d[] r0 = new Z1.f.d[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11}
                Z1.f.d.$VALUES = r0
                return
        }

        public d() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Z1.f.d valueOf(java.lang.String r1) {
                java.lang.Class<Z1.f$d> r0 = Z1.f.d.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Z1.f$d r1 = (Z1.f.d) r1
                return r1
        }

        public static Z1.f.d[] values() {
                Z1.f$d[] r0 = Z1.f.d.$VALUES
                java.lang.Object r0 = r0.clone()
                Z1.f$d[] r0 = (Z1.f.d[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum e extends java.lang.Enum<Z1.f.e> {
        private static final /* synthetic */ Z1.f.e[] $VALUES = null;
        public static final Z1.f.e ALIGNED = null;
        public static final Z1.f.e CHAIN = null;
        public static final Z1.f.e NONE = null;
        public static java.util.Map<java.lang.String, java.lang.Integer> valueMap;
        public static java.util.Map<java.lang.String, Z1.f.e> wrapMap;

        static {
                Z1.f$e r0 = new Z1.f$e
                java.lang.String r1 = "NONE"
                r2 = 0
                r0.<init>(r1, r2)
                Z1.f.e.NONE = r0
                Z1.f$e r1 = new Z1.f$e
                java.lang.String r3 = "CHAIN"
                r4 = 1
                r1.<init>(r3, r4)
                Z1.f.e.CHAIN = r1
                Z1.f$e r3 = new Z1.f$e
                java.lang.String r4 = "ALIGNED"
                r5 = 2
                r3.<init>(r4, r5)
                Z1.f.e.ALIGNED = r3
                Z1.f$e[] r4 = new Z1.f.e[]{r0, r1, r3}
                Z1.f.e.$VALUES = r4
                java.util.HashMap r4 = new java.util.HashMap
                r4.<init>()
                Z1.f.e.wrapMap = r4
                java.util.HashMap r4 = new java.util.HashMap
                r4.<init>()
                Z1.f.e.valueMap = r4
                java.util.Map<java.lang.String, Z1.f$e> r4 = Z1.f.e.wrapMap
                java.lang.String r6 = "none"
                r4.put(r6, r0)
                java.util.Map<java.lang.String, Z1.f$e> r0 = Z1.f.e.wrapMap
                java.lang.String r4 = "chain"
                r0.put(r4, r1)
                java.util.Map<java.lang.String, Z1.f$e> r0 = Z1.f.e.wrapMap
                java.lang.String r1 = "aligned"
                r0.put(r1, r3)
                java.util.Map<java.lang.String, java.lang.Integer> r0 = Z1.f.e.valueMap
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                r0.put(r6, r2)
                java.util.Map<java.lang.String, java.lang.Integer> r0 = Z1.f.e.valueMap
                r2 = 3
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                r0.put(r4, r2)
                java.util.Map<java.lang.String, java.lang.Integer> r0 = Z1.f.e.valueMap
                java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
                r0.put(r1, r2)
                return
        }

        public e() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Z1.f.e valueOf(java.lang.String r1) {
                java.lang.Class<Z1.f$e> r0 = Z1.f.e.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Z1.f$e r1 = (Z1.f.e) r1
                return r1
        }

        public static Z1.f.e[] values() {
                Z1.f$e[] r0 = Z1.f.e.$VALUES
                java.lang.Object r0 = r0.clone()
                Z1.f$e[] r0 = (Z1.f.e[]) r0
                return r0
        }
    }

    public f() {
            r5 = this;
            r5.<init>()
            r0 = 1
            r5.f27596b = r0
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r5.f27597c = r1
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r5.f27598d = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r5.f27599e = r2
            Z1.a r2 = new Z1.a
            r2.<init>(r5)
            r5.f27600f = r2
            r3 = 0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r5.f27601g = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r5.f27602h = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r5.f27603i = r3
            r5.f27604j = r0
            r2.f27535a = r4
            r1.put(r4, r2)
            return
    }

    public final void a(java.lang.Object r2) {
            r1 = this;
            java.util.ArrayList<java.lang.Object> r0 = r1.f27602h
            r0.add(r2)
            r2 = 1
            r1.f27604j = r2
            return
    }

    public final Z1.a b(java.lang.Object r3) {
            r2 = this;
            java.util.HashMap<java.lang.Object, Z1.e> r0 = r2.f27597c
            java.lang.Object r1 = r0.get(r3)
            Z1.e r1 = (Z1.e) r1
            if (r1 != 0) goto L14
            Z1.a r1 = new Z1.a
            r1.<init>(r2)
            r0.put(r3, r1)
            r1.f27535a = r3
        L14:
            boolean r2 = r1 instanceof Z1.a
            if (r2 == 0) goto L1b
            Z1.a r1 = (Z1.a) r1
            return r1
        L1b:
            r2 = 0
            return r2
    }

    public int c(java.lang.Float r1) {
            r0 = this;
            float r0 = r1.floatValue()
            int r0 = java.lang.Math.round(r0)
            return r0
    }

    public final a2.h d(int r3, java.lang.String r4) {
            r2 = this;
            Z1.a r0 = r2.b(r4)
            java.lang.Object r1 = r0.f27539c
            if (r1 == 0) goto Lc
            boolean r1 = r1 instanceof a2.h
            if (r1 != 0) goto L1e
        Lc:
            a2.h r1 = new a2.h
            r1.<init>(r2)
            r1.f28734b = r3
            r1.f28739g = r4
            r0.f27539c = r1
            c2.e r2 = r1.b()
            r0.a(r2)
        L1e:
            java.lang.Object r2 = r0.f27539c
            a2.h r2 = (a2.h) r2
            return r2
    }

    public final Z1.d e(Z1.f.d r5) {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "__HELPER_KEY_"
            r0.<init>(r1)
            int r1 = r4.f27601g
            int r2 = r1 + 1
            r4.f27601g = r2
            java.lang.String r2 = "__"
            java.lang.String r0 = G8.m.b(r1, r2, r0)
            java.util.HashMap<java.lang.Object, Z1.d> r1 = r4.f27598d
            java.lang.Object r2 = r1.get(r0)
            Z1.d r2 = (Z1.d) r2
            if (r2 != 0) goto L66
            int r2 = r5.ordinal()
            r3 = 1056964608(0x3f000000, float:0.5)
            switch(r2) {
                case 0: goto L5a;
                case 1: goto L52;
                case 2: goto L48;
                case 3: goto L3e;
                case 4: goto L38;
                case 5: goto L26;
                case 6: goto L32;
                case 7: goto L32;
                case 8: goto L2c;
                case 9: goto L2c;
                case 10: goto L2c;
                default: goto L26;
            }
        L26:
            Z1.d r2 = new Z1.d
            r2.<init>(r4, r5)
            goto L61
        L2c:
            a2.g r2 = new a2.g
            r2.<init>(r4, r5)
            goto L61
        L32:
            a2.f r2 = new a2.f
            r2.<init>(r4, r5)
            goto L61
        L38:
            a2.c r2 = new a2.c
            r2.<init>(r4)
            goto L61
        L3e:
            a2.b r2 = new a2.b
            Z1.f$d r5 = Z1.f.d.ALIGN_VERTICALLY
            r2.<init>(r4, r5)
            r2.f28681n0 = r3
            goto L61
        L48:
            a2.a r2 = new a2.a
            Z1.f$d r5 = Z1.f.d.ALIGN_VERTICALLY
            r2.<init>(r4, r5)
            r2.f28680n0 = r3
            goto L61
        L52:
            a2.j r2 = new a2.j
            Z1.f$d r5 = Z1.f.d.VERTICAL_CHAIN
            r2.<init>(r4, r5)
            goto L61
        L5a:
            a2.i r2 = new a2.i
            Z1.f$d r5 = Z1.f.d.HORIZONTAL_CHAIN
            r2.<init>(r4, r5)
        L61:
            r2.f27535a = r0
            r1.put(r0, r2)
        L66:
            return r2
    }
}
