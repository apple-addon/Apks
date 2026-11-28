package p277n7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p277n7.a f65763a = null;

    /* JADX INFO: renamed from: n7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0776a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f65764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f65765b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.List<java.lang.String> f65766c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.Integer f65767d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.lang.Integer f65768e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final android.graphics.drawable.Drawable f65769f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final android.graphics.drawable.Drawable f65770g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final p312p1.AbstractC5643a f65771h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final java.util.List<java.lang.String> f65772i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f65773j;

        public C0776a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public C0776a(java.lang.String r3, int r4, java.util.List r5, java.lang.Integer r6, java.lang.Integer r7, android.graphics.drawable.Drawable r8, android.graphics.drawable.Drawable r9, p123fc.d r10, java.util.List r11, int r12) {
                r2 = this;
                r0 = r12 & 1
                r1 = 0
                if (r0 == 0) goto L6
                r3 = r1
            L6:
                r0 = r12 & 16
                if (r0 == 0) goto Lb
                r7 = r1
            Lb:
                r0 = r12 & 32
                if (r0 == 0) goto L10
                r8 = r1
            L10:
                r0 = r12 & 64
                if (r0 == 0) goto L15
                r9 = r1
            L15:
                r0 = r12 & 128(0x80, float:1.8E-43)
                if (r0 == 0) goto L1a
                r10 = r1
            L1a:
                r0 = r12 & 256(0x100, float:3.59E-43)
                if (r0 == 0) goto L1f
                r11 = r1
            L1f:
                r12 = r12 & 512(0x200, float:7.17E-43)
                if (r12 == 0) goto L25
                r12 = 0
                goto L26
            L25:
                r12 = 1
            L26:
                java.lang.String r0 = "colors"
                kotlin.jvm.internal.l.g(r5, r0)
                r2.<init>()
                r2.f65764a = r3
                r2.f65765b = r4
                r2.f65766c = r5
                r2.f65767d = r6
                r2.f65768e = r7
                r2.f65769f = r8
                r2.f65770g = r9
                r2.f65771h = r10
                r2.f65772i = r11
                r2.f65773j = r12
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof p277n7.a.C0776a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                n7.a$a r5 = (p277n7.a.C0776a) r5
                java.lang.String r1 = r5.f65764a
                java.lang.String r3 = r4.f65764a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                int r1 = r4.f65765b
                int r3 = r5.f65765b
                if (r1 == r3) goto L1e
                return r2
            L1e:
                java.util.List<java.lang.String> r1 = r4.f65766c
                java.util.List<java.lang.String> r3 = r5.f65766c
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L29
                return r2
            L29:
                java.lang.Integer r1 = r4.f65767d
                java.lang.Integer r3 = r5.f65767d
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L34
                return r2
            L34:
                java.lang.Integer r1 = r4.f65768e
                java.lang.Integer r3 = r5.f65768e
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L3f
                return r2
            L3f:
                android.graphics.drawable.Drawable r1 = r4.f65769f
                android.graphics.drawable.Drawable r3 = r5.f65769f
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L4a
                return r2
            L4a:
                android.graphics.drawable.Drawable r1 = r4.f65770g
                android.graphics.drawable.Drawable r3 = r5.f65770g
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L55
                return r2
            L55:
                p1.a r1 = r4.f65771h
                p1.a r3 = r5.f65771h
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L60
                return r2
            L60:
                java.util.List<java.lang.String> r1 = r4.f65772i
                java.util.List<java.lang.String> r3 = r5.f65772i
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L6b
                return r2
            L6b:
                boolean r4 = r4.f65773j
                boolean r5 = r5.f65773j
                if (r4 == r5) goto L72
                return r2
            L72:
                return r0
        }

        public final int hashCode() {
                r4 = this;
                r0 = 0
                java.lang.String r1 = r4.f65764a
                if (r1 != 0) goto L7
                r1 = r0
                goto Lb
            L7:
                int r1 = r1.hashCode()
            Lb:
                r2 = 31
                int r1 = r1 * r2
                int r3 = r4.f65765b
                int r1 = I.W.a(r3, r1, r2)
                java.util.List<java.lang.String> r3 = r4.f65766c
                int r1 = F9.i.d(r1, r2, r3)
                java.lang.Integer r3 = r4.f65767d
                if (r3 != 0) goto L20
                r3 = r0
                goto L24
            L20:
                int r3 = r3.hashCode()
            L24:
                int r1 = r1 + r3
                int r1 = r1 * r2
                java.lang.Integer r3 = r4.f65768e
                if (r3 != 0) goto L2c
                r3 = r0
                goto L30
            L2c:
                int r3 = r3.hashCode()
            L30:
                int r1 = r1 + r3
                int r1 = r1 * r2
                android.graphics.drawable.Drawable r3 = r4.f65769f
                if (r3 != 0) goto L38
                r3 = r0
                goto L3c
            L38:
                int r3 = r3.hashCode()
            L3c:
                int r1 = r1 + r3
                int r1 = r1 * r2
                android.graphics.drawable.Drawable r3 = r4.f65770g
                if (r3 != 0) goto L44
                r3 = r0
                goto L48
            L44:
                int r3 = r3.hashCode()
            L48:
                int r1 = r1 + r3
                int r1 = r1 * r2
                p1.a r3 = r4.f65771h
                if (r3 != 0) goto L50
                r3 = r0
                goto L54
            L50:
                int r3 = r3.hashCode()
            L54:
                int r1 = r1 + r3
                int r1 = r1 * r2
                java.util.List<java.lang.String> r3 = r4.f65772i
                if (r3 != 0) goto L5b
                goto L5f
            L5b:
                int r0 = r3.hashCode()
            L5f:
                int r1 = r1 + r0
                int r1 = r1 * r2
                boolean r4 = r4.f65773j
                int r4 = java.lang.Boolean.hashCode(r4)
                int r4 = r4 + r1
                return r4
        }

        public final java.lang.String toString() {
                r8 = this;
                java.util.List<java.lang.String> r0 = r8.f65772i
                if (r0 == 0) goto L12
                r1 = r0
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                r4 = 0
                r5 = 0
                r2 = 0
                r3 = 0
                r6 = 63
                java.lang.String r0 = p042bi.v.j0(r1, r2, r3, r4, r5, r6)
                goto L13
            L12:
                r0 = 0
            L13:
                java.util.List<java.lang.String> r1 = r8.f65766c
                r2 = r1
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                r5 = 0
                r6 = 0
                r3 = 0
                r4 = 0
                r7 = 63
                java.lang.String r1 = p042bi.v.j0(r2, r3, r4, r5, r6, r7)
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "ArtworkCover(playlistTitle="
                r2.<init>(r3)
                java.lang.String r3 = r8.f65764a
                r2.append(r3)
                java.lang.String r3 = ", backgroundColor="
                r2.append(r3)
                java.lang.Integer r3 = r8.f65768e
                r2.append(r3)
                java.lang.String r3 = ", artworkExpression="
                r2.append(r3)
                int r3 = r8.f65765b
                r2.append(r3)
                java.lang.String r3 = ", backgroundDrawable="
                r2.append(r3)
                android.graphics.drawable.Drawable r3 = r8.f65769f
                r2.append(r3)
                java.lang.String r3 = ", foregroundDrawable="
                r2.append(r3)
                android.graphics.drawable.Drawable r3 = r8.f65770g
                r2.append(r3)
                java.lang.String r3 = ", textColor="
                r2.append(r3)
                java.lang.Integer r8 = r8.f65767d
                r2.append(r8)
                java.lang.String r8 = ", legacyArtwork="
                r2.append(r8)
                r2.append(r0)
                java.lang.String r8 = ", colors="
                r2.append(r8)
                java.lang.String r8 = ")"
                java.lang.String r8 = J3.B.a(r2, r1, r8)
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<n7.a.b> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ n7.a.b[] $VALUES = null;
        public static final n7.a.b EXPRESSION_0 = null;
        public static final n7.a.b EXPRESSION_1 = null;
        public static final n7.a.b EXPRESSION_2 = null;
        public static final n7.a.b EXPRESSION_3 = null;
        public static final n7.a.b EXPRESSION_4 = null;
        public static final n7.a.b EXPRESSION_5 = null;
        public static final n7.a.b EXPRESSION_6 = null;
        public static final n7.a.b EXPRESSION_7 = null;
        public static final n7.a.b EXPRESSION_8 = null;
        public static final n7.a.b EXPRESSION_9 = null;
        private final int value;

        static {
                n7.a$b r0 = new n7.a$b
                java.lang.String r1 = "EXPRESSION_0"
                r2 = 0
                r0.<init>(r1, r2, r2)
                n7.a.b.EXPRESSION_0 = r0
                n7.a$b r1 = new n7.a$b
                java.lang.String r2 = "EXPRESSION_1"
                r3 = 1
                r1.<init>(r2, r3, r3)
                n7.a.b.EXPRESSION_1 = r1
                n7.a$b r2 = new n7.a$b
                java.lang.String r3 = "EXPRESSION_2"
                r4 = 2
                r2.<init>(r3, r4, r4)
                n7.a.b.EXPRESSION_2 = r2
                n7.a$b r3 = new n7.a$b
                java.lang.String r4 = "EXPRESSION_3"
                r5 = 3
                r3.<init>(r4, r5, r5)
                n7.a.b.EXPRESSION_3 = r3
                n7.a$b r4 = new n7.a$b
                java.lang.String r5 = "EXPRESSION_4"
                r6 = 4
                r4.<init>(r5, r6, r6)
                n7.a.b.EXPRESSION_4 = r4
                n7.a$b r5 = new n7.a$b
                java.lang.String r6 = "EXPRESSION_5"
                r7 = 5
                r5.<init>(r6, r7, r7)
                n7.a.b.EXPRESSION_5 = r5
                n7.a$b r6 = new n7.a$b
                java.lang.String r7 = "EXPRESSION_6"
                r8 = 6
                r6.<init>(r7, r8, r8)
                n7.a.b.EXPRESSION_6 = r6
                n7.a$b r7 = new n7.a$b
                java.lang.String r8 = "EXPRESSION_7"
                r9 = 7
                r7.<init>(r8, r9, r9)
                n7.a.b.EXPRESSION_7 = r7
                n7.a$b r8 = new n7.a$b
                java.lang.String r9 = "EXPRESSION_8"
                r10 = 8
                r8.<init>(r9, r10, r10)
                n7.a.b.EXPRESSION_8 = r8
                n7.a$b r9 = new n7.a$b
                java.lang.String r10 = "EXPRESSION_9"
                r11 = 9
                r9.<init>(r10, r11, r11)
                n7.a.b.EXPRESSION_9 = r9
                n7.a$b[] r0 = new n7.a.b[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9}
                n7.a.b.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                n7.a.b.$ENTRIES = r0
                return
        }

        public b(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static n7.a.b valueOf(java.lang.String r1) {
                java.lang.Class<n7.a$b> r0 = n7.a.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                n7.a$b r1 = (n7.a.b) r1
                return r1
        }

        public static n7.a.b[] values() {
                n7.a$b[] r0 = n7.a.b.$VALUES
                java.lang.Object r0 = r0.clone()
                n7.a$b[] r0 = (n7.a.b[]) r0
                return r0
        }

        public final int a() {
                r0 = this;
                int r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f65774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f65775b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f65776c;

        public c(float r1, float r2, float r3) {
                r0 = this;
                r0.<init>()
                r0.f65774a = r1
                r0.f65775b = r2
                r0.f65776c = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof n7.a.c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                n7.a$c r5 = (n7.a.c) r5
                float r1 = r5.f65774a
                float r3 = r4.f65774a
                int r1 = java.lang.Float.compare(r3, r1)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r1 = r4.f65775b
                float r3 = r5.f65775b
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L22
                return r2
            L22:
                float r4 = r4.f65776c
                float r5 = r5.f65776c
                int r4 = java.lang.Float.compare(r4, r5)
                if (r4 == 0) goto L2d
                return r2
            L2d:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                float r0 = r3.f65774a
                int r0 = java.lang.Float.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                float r2 = r3.f65775b
                int r0 = F9.g.b(r2, r0, r1)
                float r3 = r3.f65776c
                int r3 = java.lang.Float.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "HSB(hue="
                r0.<init>(r1)
                float r1 = r2.f65774a
                r0.append(r1)
                java.lang.String r1 = ", saturation="
                r0.append(r1)
                float r1 = r2.f65775b
                r0.append(r1)
                java.lang.String r1 = ", brightness="
                r0.append(r1)
                float r2 = r2.f65776c
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum d extends java.lang.Enum<n7.a.d> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ n7.a.d[] $VALUES = null;
        public static final n7.a.d CUSTOM_ARTWORK = null;
        public static final n7.a.d FOUR_UP = null;
        public static final n7.a.d GENERATED_ARTWORK = null;
        public static final n7.a.d NONE = null;

        static {
                n7.a$d r0 = new n7.a$d
                java.lang.String r1 = "NONE"
                r2 = 0
                r0.<init>(r1, r2)
                n7.a.d.NONE = r0
                n7.a$d r1 = new n7.a$d
                java.lang.String r2 = "CUSTOM_ARTWORK"
                r3 = 1
                r1.<init>(r2, r3)
                n7.a.d.CUSTOM_ARTWORK = r1
                n7.a$d r2 = new n7.a$d
                java.lang.String r3 = "FOUR_UP"
                r4 = 2
                r2.<init>(r3, r4)
                n7.a.d.FOUR_UP = r2
                n7.a$d r3 = new n7.a$d
                java.lang.String r4 = "GENERATED_ARTWORK"
                r5 = 3
                r3.<init>(r4, r5)
                n7.a.d.GENERATED_ARTWORK = r3
                n7.a$d[] r0 = new n7.a.d[]{r0, r1, r2, r3}
                n7.a.d.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                n7.a.d.$ENTRIES = r0
                return
        }

        public d() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static n7.a.d valueOf(java.lang.String r1) {
                java.lang.Class<n7.a$d> r0 = n7.a.d.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                n7.a$d r1 = (n7.a.d) r1
                return r1
        }

        public static n7.a.d[] values() {
                n7.a$d[] r0 = n7.a.d.$VALUES
                java.lang.Object r0 = r0.clone()
                n7.a$d[] r0 = (n7.a.d[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e<T> implements java.util.Comparator {
        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
                r0 = this;
                n7.a$c r2 = (n7.a.c) r2
                float r0 = r2.f65776c
                java.lang.Float r0 = java.lang.Float.valueOf(r0)
                n7.a$c r1 = (n7.a.c) r1
                float r1 = r1.f65776c
                java.lang.Float r1 = java.lang.Float.valueOf(r1)
                int r0 = com.apple.android.music.library3.librarypin.o.g(r0, r1)
                return r0
        }
    }

    static {
            n7.a r0 = new n7.a
            r0.<init>()
            p277n7.a.f65763a = r0
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<n7.a> r1 = p277n7.a.class
            vi.d r0 = r0.b(r1)
            r0.i()
            return
    }

    public a() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.lang.String a(int r1) {
            r0 = 16777215(0xffffff, float:2.3509886E-38)
            r1 = r1 & r0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r0 = 1
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r0)
            java.lang.String r0 = "#%06X"
            java.lang.String r1 = java.lang.String.format(r0, r1)
            return r1
    }

    @android.annotation.SuppressLint({"ResourceType"})
    public static final java.util.List<java.lang.String> b(com.apple.android.music.mediaapi.models.MediaEntity r14) {
            r0 = 2
            r1 = 0
            r2 = 3
            r3 = 1
            java.lang.String[] r4 = r14.getArtworkJoeColors()
            com.apple.android.music.AppleMusicApplication r5 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r5 = com.apple.android.music.AppleMusicApplication.a.a()
            java.lang.String r6 = r14.getArtworkBGColor()
            n7.a r7 = p277n7.a.f65763a
            if (r6 == 0) goto L182
            int r6 = r4.length
            if (r6 >= r2) goto L1b
            goto L182
        L1b:
            java.lang.String r14 = r14.getArtworkBGColor()
            java.lang.String r5 = "#"
            java.lang.String r14 = A.b.e(r5, r14)
            r6 = r4[r1]
            java.lang.String r6 = A.b.e(r5, r6)
            r8 = r4[r3]
            java.lang.String r8 = A.b.e(r5, r8)
            r4 = r4[r0]
            java.lang.String r4 = A.b.e(r5, r4)
            java.lang.String[] r14 = new java.lang.String[]{r14, r6, r8, r4}
            java.util.List r14 = p042bi.o.t(r14)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r14 = r14.iterator()
        L48:
            boolean r5 = r14.hasNext()
            if (r5 == 0) goto L6c
            java.lang.Object r5 = r14.next()
            java.lang.String r5 = (java.lang.String) r5
            float[] r6 = new float[r2]
            int r5 = android.graphics.Color.parseColor(r5)
            android.graphics.Color.colorToHSV(r5, r6)
            n7.a$c r5 = new n7.a$c
            r8 = r6[r1]
            r9 = r6[r3]
            r6 = r6[r0]
            r5.<init>(r8, r9, r6)
            r4.add(r5)
            goto L48
        L6c:
            n7.a$c r14 = new n7.a$c
            r5 = 0
            r6 = 1064178811(0x3f6e147b, float:0.93)
            r14.<init>(r5, r5, r6)
            n7.a$c r6 = new n7.a$c
            r8 = 1060823368(0x3f3ae148, float:0.73)
            r6.<init>(r5, r5, r8)
            n7.a$c r8 = new n7.a$c
            r9 = 1047233823(0x3e6b851f, float:0.23)
            r8.<init>(r5, r5, r9)
            n7.a$c r9 = new n7.a$c
            r10 = 1032805417(0x3d8f5c29, float:0.07)
            r9.<init>(r5, r5, r10)
            n7.a$c[] r14 = new n7.a.c[]{r14, r6, r8, r9}
            java.util.List r14 = p042bi.o.t(r14)
            n7.a$c r6 = new n7.a$c
            r8 = 1051931443(0x3eb33333, float:0.35)
            r9 = 1064514355(0x3f733333, float:0.95)
            r6.<init>(r5, r8, r9)
            n7.a$c r8 = new n7.a$c
            r9 = 1061158912(0x3f400000, float:0.75)
            r10 = 1065353216(0x3f800000, float:1.0)
            r8.<init>(r5, r9, r10)
            n7.a$c r11 = new n7.a$c
            r12 = 1060320051(0x3f333333, float:0.7)
            r11.<init>(r5, r10, r12)
            n7.a$c r12 = new n7.a$c
            r13 = 1048576000(0x3e800000, float:0.25)
            r12.<init>(r5, r10, r13)
            n7.a$c[] r5 = new n7.a.c[]{r6, r8, r11, r12}
            java.util.List r5 = p042bi.o.t(r5)
            boolean r6 = r4.isEmpty()
            if (r6 == 0) goto Lc8
            goto L147
        Lc8:
            java.util.Iterator r6 = r4.iterator()
        Lcc:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L147
            java.lang.Object r8 = r6.next()
            n7.a$c r8 = (n7.a.c) r8
            float r10 = r8.f65775b
            r11 = 1022739087(0x3cf5c28f, float:0.03)
            int r11 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r11 <= 0) goto Lcc
            r11 = 1036831949(0x3dcccccd, float:0.1)
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            float r8 = r8.f65776c
            if (r10 > 0) goto Lf2
            int r10 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            if (r10 <= 0) goto Lcc
            int r10 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r10 >= 0) goto Lcc
        Lf2:
            r10 = 1031127695(0x3d75c28f, float:0.06)
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 > 0) goto Lfa
            goto Lcc
        Lfa:
            n7.a$e r14 = new n7.a$e
            r14.<init>()
            java.util.List r14 = p042bi.v.E0(r4, r14)
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.ArrayList r4 = new java.util.ArrayList
            r6 = 10
            int r6 = p042bi.p.A(r14, r6)
            r4.<init>(r6)
            java.util.Iterator r14 = r14.iterator()
            r6 = r1
        L115:
            boolean r8 = r14.hasNext()
            if (r8 == 0) goto L146
            java.lang.Object r8 = r14.next()
            int r9 = r6 + 1
            if (r6 < 0) goto L141
            n7.a$c r8 = (n7.a.c) r8
            n7.a$c r10 = new n7.a$c
            float r8 = r8.f65774a
            java.lang.Object r11 = r5.get(r6)
            n7.a$c r11 = (n7.a.c) r11
            float r11 = r11.f65775b
            java.lang.Object r6 = r5.get(r6)
            n7.a$c r6 = (n7.a.c) r6
            float r6 = r6.f65776c
            r10.<init>(r8, r11, r6)
            r4.add(r10)
            r6 = r9
            goto L115
        L141:
            p042bi.o.z()
            r14 = 0
            throw r14
        L146:
            r14 = r4
        L147:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r14 = r14.iterator()
        L150:
            boolean r5 = r14.hasNext()
            if (r5 == 0) goto L181
            java.lang.Object r5 = r14.next()
            n7.a$c r5 = (n7.a.c) r5
            float r6 = r5.f65774a
            int r6 = p347qi.a.b(r6)
            float r6 = (float) r6
            float r8 = r5.f65775b
            float r5 = r5.f65776c
            float[] r9 = new float[r2]
            r9[r1] = r6
            r9[r3] = r8
            r9[r0] = r5
            int r5 = android.graphics.Color.HSVToColor(r9)
            r7.getClass()
            java.lang.String r5 = a(r5)
            r4.size()
            r4.add(r5)
            goto L150
        L181:
            return r4
        L182:
            r14 = 2131100628(0x7f0603d4, float:1.7813643E38)
            int r14 = r5.getColor(r14)
            r7.getClass()
            java.lang.String r14 = a(r14)
            r0 = 2131100629(0x7f0603d5, float:1.7813645E38)
            int r0 = r5.getColor(r0)
            java.lang.String r0 = a(r0)
            r1 = 2131100630(0x7f0603d6, float:1.7813647E38)
            int r1 = r5.getColor(r1)
            java.lang.String r1 = a(r1)
            r2 = 2131100631(0x7f0603d7, float:1.7813649E38)
            int r2 = r5.getColor(r2)
            java.lang.String r2 = a(r2)
            java.lang.String[] r14 = new java.lang.String[]{r14, r0, r1, r2}
            java.util.List r14 = p042bi.o.t(r14)
            return r14
    }

    public static int c(int r4, java.util.List r5) {
            r0 = 0
            if (r5 == 0) goto L1e
            r1 = r5
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        La:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L1c
            java.lang.Object r2 = r1.next()
            r3 = r2
            n7.a$a r3 = (p277n7.a.C0776a) r3
            int r3 = r3.f65765b
            if (r3 != r4) goto La
            r0 = r2
        L1c:
            n7.a$a r0 = (p277n7.a.C0776a) r0
        L1e:
            if (r0 != 0) goto L22
            r4 = 0
            return r4
        L22:
            int r4 = r5.indexOf(r0)
            return r4
    }

    public static java.util.ArrayList d(android.content.Context r57, java.lang.String r58, java.util.List r59, J9.a r60, n7.a.d r61, java.lang.String r62, java.util.List r63, boolean r64) {
            r0 = r57
            r4 = r59
            r12 = r61
            r14 = 0
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 0
            r5 = 4
            r6 = 2
            r7 = 3
            java.lang.String r8 = "colors"
            kotlin.jvm.internal.l.g(r4, r8)
            java.lang.String r8 = "initState"
            kotlin.jvm.internal.l.g(r12, r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            n7.a$d r9 = n7.a.d.CUSTOM_ARTWORK
            r10 = 0
            if (r12 != r9) goto L2e
            if (r62 == 0) goto L28
            java.util.List r11 = Bd.c.l(r62)
            goto L29
        L28:
            r11 = r10
        L29:
            if (r11 != 0) goto L2f
            r11 = r63
            goto L2f
        L2e:
            r11 = r10
        L2f:
            if (r11 == 0) goto L33
            r1 = r10
            goto L3e
        L33:
            r1 = 2131100632(0x7f0603d8, float:1.781365E38)
            int r1 = r0.getColor(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
        L3e:
            n7.a$b r17 = n7.a.b.EXPRESSION_0
            int r17 = r17.a()
            r18 = r6
            r6 = r1
            n7.a$a r1 = new n7.a$a
            r19 = r8
            r8 = 0
            r20 = r9
            r9 = 0
            r21 = r2
            r2 = 0
            r22 = r5
            r5 = 0
            r23 = r7
            r7 = 0
            r24 = r10
            r10 = r11
            r11 = 225(0xe1, float:3.15E-43)
            r3 = r17
            r15 = r19
            r13 = r20
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            if (r64 == 0) goto L6a
            if (r12 != r13) goto L6d
        L6a:
            r15.add(r1)
        L6d:
            n7.a$d r1 = n7.a.d.FOUR_UP
            if (r12 != r1) goto L93
            if (r63 != 0) goto L7d
            if (r62 == 0) goto L7b
            java.util.List r1 = Bd.c.l(r62)
            r10 = r1
            goto L7f
        L7b:
            r10 = 0
            goto L7f
        L7d:
            r10 = r63
        L7f:
            n7.a$a r1 = new n7.a$a
            r8 = 0
            r9 = 0
            r2 = 0
            r3 = -1
            r5 = 0
            r6 = 0
            r7 = 0
            r11 = 753(0x2f1, float:1.055E-42)
            r4 = r59
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r15.add(r1)
            goto L95
        L93:
            r4 = r59
        L95:
            r1 = r4
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L1055
            android.graphics.drawable.Drawable[] r1 = new android.graphics.drawable.Drawable[r14]
            fc.d r9 = new fc.d
            r2 = 0
            r9.<init>(r0, r2, r14)
            r9.setIncomingColors(r4)
            fc.a r13 = new fc.a
            r13.<init>(r1)
            android.content.res.Resources r1 = r0.getResources()
            r2 = 2131165289(0x7f070069, float:1.794479E38)
            float r1 = r1.getDimension(r2)
            int r3 = (int) r1
            android.graphics.Bitmap$Config r5 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r6 = android.graphics.Bitmap.createBitmap(r3, r3, r5)
            android.graphics.Bitmap r7 = android.graphics.Bitmap.createBitmap(r3, r3, r5)
            android.graphics.Bitmap r8 = android.graphics.Bitmap.createBitmap(r3, r3, r5)
            android.graphics.Bitmap r3 = android.graphics.Bitmap.createBitmap(r3, r3, r5)
            r10 = 1073741824(0x40000000, float:2.0)
            float r10 = r1 / r10
            android.graphics.Canvas r11 = new android.graphics.Canvas
            r11.<init>(r7)
            android.graphics.Canvas r2 = new android.graphics.Canvas
            r2.<init>(r6)
            android.graphics.Canvas r14 = new android.graphics.Canvas
            r14.<init>(r8)
            r63 = r5
            r5 = -30
            float r5 = (float) r5
            r14.rotate(r5, r10, r10)
            r18 = r9
            android.graphics.Canvas r9 = new android.graphics.Canvas
            r9.<init>(r3)
            r19 = r3
            android.content.res.Resources r3 = r0.getResources()
            r20 = r15
            r15 = 2131165547(0x7f07016b, float:1.7945314E38)
            int r3 = r3.getDimensionPixelSize(r15)
            android.content.res.Resources r15 = r0.getResources()
            r21 = r3
            r3 = 2131165546(0x7f07016a, float:1.7945312E38)
            int r3 = r15.getDimensionPixelSize(r3)
            r15 = 2
            java.lang.Object r22 = r4.get(r15)
            java.lang.String r22 = (java.lang.String) r22
            int r29 = android.graphics.Color.parseColor(r22)
            java.lang.Object r22 = r4.get(r15)
            java.lang.String r22 = (java.lang.String) r22
            int r30 = android.graphics.Color.parseColor(r22)
            r15 = 3
            java.lang.Object r22 = r4.get(r15)
            java.lang.String r22 = (java.lang.String) r22
            int r31 = android.graphics.Color.parseColor(r22)
            java.lang.Object r22 = r4.get(r15)
            java.lang.String r22 = (java.lang.String) r22
            int r32 = android.graphics.Color.parseColor(r22)
            r15 = 0
            java.lang.Object r17 = r4.get(r15)
            java.lang.String r17 = (java.lang.String) r17
            int r33 = android.graphics.Color.parseColor(r17)
            java.lang.Object r22 = r4.get(r15)
            java.lang.String r22 = (java.lang.String) r22
            int r34 = android.graphics.Color.parseColor(r22)
            r15 = 3
            java.lang.Object r22 = r4.get(r15)
            java.lang.String r22 = (java.lang.String) r22
            int r35 = android.graphics.Color.parseColor(r22)
            java.lang.Object r22 = r4.get(r15)
            java.lang.String r22 = (java.lang.String) r22
            int r36 = android.graphics.Color.parseColor(r22)
            r15 = 2
            java.lang.Object r22 = r4.get(r15)
            java.lang.String r22 = (java.lang.String) r22
            int r37 = android.graphics.Color.parseColor(r22)
            java.lang.Object r22 = r4.get(r15)
            java.lang.String r22 = (java.lang.String) r22
            int r38 = android.graphics.Color.parseColor(r22)
            r15 = 3
            java.lang.Object r22 = r4.get(r15)
            java.lang.String r22 = (java.lang.String) r22
            int r39 = android.graphics.Color.parseColor(r22)
            java.lang.Object r22 = r4.get(r15)
            java.lang.String r22 = (java.lang.String) r22
            int r15 = android.graphics.Color.parseColor(r22)
            r22 = r3
            r3 = 80
            int r40 = p123fc.b.a(r15, r3)
            r15 = 3
            java.lang.Object r23 = r4.get(r15)
            java.lang.String r23 = (java.lang.String) r23
            int r3 = android.graphics.Color.parseColor(r23)
            r12 = 50
            int r41 = p123fc.b.a(r3, r12)
            java.lang.Object r3 = r4.get(r15)
            java.lang.String r3 = (java.lang.String) r3
            int r3 = android.graphics.Color.parseColor(r3)
            int r42 = p123fc.b.a(r3, r12)
            java.lang.Object r3 = r4.get(r15)
            java.lang.String r3 = (java.lang.String) r3
            int r3 = android.graphics.Color.parseColor(r3)
            r12 = 80
            int r43 = p123fc.b.a(r3, r12)
            java.lang.Object r3 = r4.get(r15)
            java.lang.String r3 = (java.lang.String) r3
            int r44 = android.graphics.Color.parseColor(r3)
            r15 = 2
            java.lang.Object r3 = r4.get(r15)
            java.lang.String r3 = (java.lang.String) r3
            int r45 = android.graphics.Color.parseColor(r3)
            java.lang.Object r3 = r4.get(r15)
            java.lang.String r3 = (java.lang.String) r3
            int r46 = android.graphics.Color.parseColor(r3)
            int[] r3 = new int[]{r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46}
            r12 = 18
            float[] r12 = new float[r12]
            r12 = {x1056: FILL_ARRAY_DATA , data: [0, 1017370378, 1034147594, 1041194025, 1050589266, 1051595899, 1053944709, 1054615798, 1056293519, 1057467924, 1058139013, 1058977874, 1062165545, 1062668861, 1063843267, 1064178811, 1065017672, 1065353216} // fill-array
            android.graphics.SweepGradient r15 = new android.graphics.SweepGradient
            r15.<init>(r10, r10, r3, r12)
            android.graphics.Paint r3 = new android.graphics.Paint
            r12 = 4
            r3.<init>(r12)
            r3.setShader(r15)
            r15 = 2
            float r12 = (float) r15
            r26 = r15
            float r15 = r1 / r12
            r2.drawCircle(r15, r15, r1, r3)
            android.graphics.RectF r1 = new android.graphics.RectF
            int r3 = r21 / 2
            float r2 = (float) r3
            float r3 = r10 - r2
            int r15 = r22 / 2
            float r15 = (float) r15
            r21 = r2
            float r2 = r10 - r15
            r22 = r12
            float r12 = r10 + r21
            float r15 = r15 + r10
            r1.<init>(r3, r2, r12, r15)
            r11.rotate(r5, r10, r10)
            android.graphics.Paint r2 = new android.graphics.Paint
            r12 = 1
            r2.<init>(r12)
            r15 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r2.setColor(r15)
            r11.drawOval(r1, r2)
            android.graphics.Paint r1 = new android.graphics.Paint
            r1.<init>(r12)
            r1.setColor(r15)
            r2 = 0
            r9.drawBitmap(r7, r2, r2, r1)
            android.graphics.PorterDuffXfermode r3 = new android.graphics.PorterDuffXfermode
            android.graphics.PorterDuff$Mode r5 = android.graphics.PorterDuff.Mode.SRC_IN
            r3.<init>(r5)
            r1.setXfermode(r3)
            r9.drawBitmap(r6, r2, r2, r1)
            r3 = 0
            r1.setXfermode(r3)
            android.content.res.Resources r1 = r0.getResources()
            r3 = 2131165549(0x7f07016d, float:1.7945318E38)
            int r1 = r1.getDimensionPixelSize(r3)
            android.content.res.Resources r3 = r0.getResources()
            r5 = 2131165548(0x7f07016c, float:1.7945316E38)
            int r3 = r3.getDimensionPixelSize(r5)
            android.graphics.RectF r5 = new android.graphics.RectF
            r26 = 2
            int r1 = r1 / 2
            float r1 = (float) r1
            float r11 = r10 - r1
            int r3 = r3 / 2
            float r3 = (float) r3
            r21 = r15
            float r15 = r10 - r3
            float r1 = r1 + r10
            float r10 = r10 + r3
            r5.<init>(r11, r15, r1, r10)
            android.graphics.Paint r1 = new android.graphics.Paint
            r1.<init>(r12)
            r15 = 3
            java.lang.Object r3 = r4.get(r15)
            java.lang.String r3 = (java.lang.String) r3
            int r3 = android.graphics.Color.parseColor(r3)
            r10 = 55
            int r3 = p123fc.b.a(r3, r10)
            r1.setColor(r3)
            android.graphics.Paint$Style r3 = android.graphics.Paint.Style.FILL
            r1.setStyle(r3)
            android.graphics.BlurMaskFilter r10 = new android.graphics.BlurMaskFilter
            r11 = 1126825984(0x432a0000, float:170.0)
            android.graphics.BlurMaskFilter$Blur r15 = android.graphics.BlurMaskFilter.Blur.NORMAL
            r10.<init>(r11, r15)
            r1.setMaskFilter(r10)
            r14.drawOval(r5, r1)
            android.graphics.Paint r1 = new android.graphics.Paint
            r1.<init>(r12)
            r15 = 0
            java.lang.Object r10 = r4.get(r15)
            java.lang.String r10 = (java.lang.String) r10
            int r10 = android.graphics.Color.parseColor(r10)
            r1.setColor(r10)
            r1.setStyle(r3)
            r14.drawOval(r5, r1)
            android.content.res.Resources r1 = r0.getResources()
            r3 = 2131165289(0x7f070069, float:1.794479E38)
            int r1 = r1.getDimensionPixelSize(r3)
            android.content.res.Resources r5 = r0.getResources()
            int r5 = r5.getDimensionPixelSize(r3)
            r15 = 3
            java.lang.Object r10 = r4.get(r15)
            java.lang.String r10 = (java.lang.String) r10
            int r10 = android.graphics.Color.parseColor(r10)
            r15 = 0
            int[] r32 = new int[]{r10, r15}
            android.graphics.RadialGradient r28 = new android.graphics.RadialGradient
            r26 = 2
            int r10 = r1 / 2
            float r10 = (float) r10
            android.graphics.Shader$TileMode r39 = android.graphics.Shader.TileMode.CLAMP
            r30 = 0
            r33 = 0
            r31 = r10
            r29 = r10
            r34 = r39
            r28.<init>(r29, r30, r31, r32, r33, r34)
            r10 = r28
            android.graphics.Paint r11 = new android.graphics.Paint
            r11.<init>(r12)
            r11.setDither(r12)
            r11.setShader(r10)
            android.graphics.RectF r10 = new android.graphics.RectF
            float r1 = (float) r1
            float r5 = (float) r5
            r10.<init>(r2, r2, r1, r5)
            r14.drawRect(r10, r11)
            r1 = 0
            r9.drawBitmap(r8, r2, r2, r1)
            r6.recycle()
            r7.recycle()
            r8.recycle()
            fc.c r14 = new fc.c
            r14.<init>(r0, r4)
            r15 = 3
            java.lang.Object r1 = r4.get(r15)
            java.lang.String r1 = (java.lang.String) r1
            int r1 = android.graphics.Color.parseColor(r1)
            java.lang.Object r5 = r4.get(r15)
            java.lang.String r5 = (java.lang.String) r5
            int r5 = android.graphics.Color.parseColor(r5)
            r15 = 0
            java.lang.Object r6 = r4.get(r15)
            java.lang.String r6 = (java.lang.String) r6
            int r6 = android.graphics.Color.parseColor(r6)
            java.lang.Object r7 = r4.get(r15)
            java.lang.String r7 = (java.lang.String) r7
            int r7 = android.graphics.Color.parseColor(r7)
            int[] r1 = new int[]{r1, r5, r6, r7}
            r5 = 4
            float[] r6 = new float[r5]
            r6 = {x107e: FILL_ARRAY_DATA , data: [0, 1048576000, 1061158912, 1065353216} // fill-array
            android.graphics.drawable.GradientDrawable r5 = new android.graphics.drawable.GradientDrawable
            r5.<init>()
            android.graphics.drawable.GradientDrawable$Orientation r7 = android.graphics.drawable.GradientDrawable.Orientation.TL_BR
            r5.setOrientation(r7)
            r5.setColors(r1, r6)
            r13.addLayer(r5)
            n7.a$b r1 = n7.a.b.EXPRESSION_9
            int r1 = r1.a()
            n7.a$a r28 = new n7.a$a
            r15 = -1
            java.lang.Integer r5 = java.lang.Integer.valueOf(r15)
            r8 = 0
            r10 = 0
            r6 = 0
            r7 = 0
            r11 = 880(0x370, float:1.233E-42)
            r2 = r58
            r12 = r63
            r62 = r15
            r9 = r18
            r47 = r19
            r15 = r3
            r3 = r1
            r1 = r28
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r1 = 0
            java.lang.Object r2 = r4.get(r1)
            java.lang.String r2 = (java.lang.String) r2
            int r1 = android.graphics.Color.parseColor(r2)
            android.content.res.Resources r2 = r0.getResources()
            float r2 = r2.getDimension(r15)
            int r3 = (int) r2
            android.graphics.Bitmap r3 = android.graphics.Bitmap.createBitmap(r3, r3, r12)
            android.graphics.Canvas r5 = new android.graphics.Canvas
            r5.<init>(r3)
            r6 = 3
            java.lang.Object r7 = r4.get(r6)
            java.lang.String r7 = (java.lang.String) r7
            int r6 = android.graphics.Color.parseColor(r7)
            r7 = 0
            java.lang.Object r8 = r4.get(r7)
            java.lang.String r8 = (java.lang.String) r8
            int r7 = android.graphics.Color.parseColor(r8)
            int[] r34 = new int[]{r6, r7}
            r6 = 2
            float[] r7 = new float[r6]
            r7 = {x108a: FILL_ARRAY_DATA , data: [1036831949, 1065353216} // fill-array
            r8 = 4638953906796232704(0x4060e00000000000, double:135.0)
            double r8 = java.lang.Math.toRadians(r8)
            double r10 = java.lang.Math.cos(r8)
            r35 = r7
            double r6 = (double) r2
            double r10 = r10 * r6
            float r10 = (float) r10
            double r8 = java.lang.Math.sin(r8)
            double r8 = r8 * r6
            float r6 = (float) r8
            android.graphics.LinearGradient r29 = new android.graphics.LinearGradient
            android.graphics.Shader$TileMode r56 = android.graphics.Shader.TileMode.REPEAT
            r31 = r2
            r30 = r2
            r33 = r6
            r32 = r10
            r36 = r56
            r29.<init>(r30, r31, r32, r33, r34, r35, r36)
            r6 = r29
            android.graphics.Paint r7 = new android.graphics.Paint
            r7.<init>()
            r7.setShader(r6)
            android.graphics.RectF r6 = new android.graphics.RectF
            r8 = 0
            r6.<init>(r8, r8, r2, r2)
            r5.drawRect(r6, r7)
            r6 = 3
            java.lang.Object r7 = r4.get(r6)
            java.lang.String r7 = (java.lang.String) r7
            int r7 = android.graphics.Color.parseColor(r7)
            java.lang.Object r9 = r4.get(r6)
            java.lang.String r9 = (java.lang.String) r9
            int r9 = android.graphics.Color.parseColor(r9)
            r10 = 0
            int[] r37 = new int[]{r7, r9, r10}
            float[] r7 = new float[r6]
            r7 = {x1092: FILL_ARRAY_DATA , data: [0, 1036831949, 1065353216} // fill-array
            android.graphics.RadialGradient r33 = new android.graphics.RadialGradient
            r35 = r2
            r36 = r2
            r34 = r2
            r38 = r7
            r33.<init>(r34, r35, r36, r37, r38, r39)
            r6 = r33
            android.graphics.Paint r7 = new android.graphics.Paint
            r7.<init>()
            r7.setShader(r6)
            android.graphics.RectF r6 = new android.graphics.RectF
            r6.<init>(r8, r8, r2, r2)
            r5.drawRect(r6, r7)
            r6 = 1
            java.lang.Object r7 = r4.get(r6)
            java.lang.String r7 = (java.lang.String) r7
            int r6 = android.graphics.Color.parseColor(r7)
            r10 = 0
            int[] r37 = new int[]{r6, r10, r10}
            r6 = 3
            float[] r7 = new float[r6]
            r7 = {x109c: FILL_ARRAY_DATA , data: [0, 1063675494, 1065353216} // fill-array
            android.graphics.RadialGradient r33 = new android.graphics.RadialGradient
            r34 = 0
            r38 = r7
            r33.<init>(r34, r35, r36, r37, r38, r39)
            r6 = r33
            android.graphics.Paint r7 = new android.graphics.Paint
            r7.<init>()
            r7.setShader(r6)
            android.graphics.RectF r6 = new android.graphics.RectF
            r6.<init>(r8, r8, r2, r2)
            r5.drawRect(r6, r7)
            r6 = 1
            java.lang.Object r7 = r4.get(r6)
            java.lang.String r7 = (java.lang.String) r7
            int r6 = android.graphics.Color.parseColor(r7)
            r10 = 0
            int[] r37 = new int[]{r6, r10, r10}
            r6 = 3
            float[] r7 = new float[r6]
            r7 = {x10a6: FILL_ARRAY_DATA , data: [0, 1063675494, 1065353216} // fill-array
            android.graphics.RadialGradient r33 = new android.graphics.RadialGradient
            r35 = 0
            r34 = r2
            r38 = r7
            r33.<init>(r34, r35, r36, r37, r38, r39)
            r6 = r33
            android.graphics.Paint r7 = new android.graphics.Paint
            r7.<init>()
            r7.setShader(r6)
            android.graphics.RectF r6 = new android.graphics.RectF
            r6.<init>(r8, r8, r2, r2)
            r5.drawRect(r6, r7)
            r10 = 0
            java.lang.Object r6 = r4.get(r10)
            java.lang.String r6 = (java.lang.String) r6
            int r6 = android.graphics.Color.parseColor(r6)
            int[] r37 = new int[]{r6, r10}
            r6 = 2
            float[] r7 = new float[r6]
            r7 = {x10b0: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.graphics.RadialGradient r33 = new android.graphics.RadialGradient
            r34 = 0
            r38 = r7
            r33.<init>(r34, r35, r36, r37, r38, r39)
            r6 = r33
            android.graphics.Paint r7 = new android.graphics.Paint
            r7.<init>()
            r7.setShader(r6)
            android.graphics.RectF r6 = new android.graphics.RectF
            r6.<init>(r8, r8, r2, r2)
            r5.drawRect(r6, r7)
            android.content.res.Resources r2 = r0.getResources()
            java.lang.String r5 = "getResources(...)"
            kotlin.jvm.internal.l.f(r2, r5)
            r27 = r8
            android.graphics.drawable.BitmapDrawable r8 = new android.graphics.drawable.BitmapDrawable
            r8.<init>(r2, r3)
            n7.a$b r2 = n7.a.b.EXPRESSION_1
            int r3 = r2.a()
            n7.a$a r29 = new n7.a$a
            r2 = r5
            java.lang.Integer r5 = java.lang.Integer.valueOf(r21)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r1)
            r9 = 0
            r10 = 0
            r7 = 0
            r11 = 928(0x3a0, float:1.3E-42)
            r15 = r2
            r63 = r13
            r13 = r27
            r1 = r29
            r2 = r58
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            android.content.res.Resources r1 = r0.getResources()
            kotlin.jvm.internal.l.f(r1, r15)
            android.graphics.drawable.BitmapDrawable r8 = new android.graphics.drawable.BitmapDrawable
            r2 = r47
            r8.<init>(r1, r2)
            n7.a$b r1 = n7.a.b.EXPRESSION_2
            int r3 = r1.a()
            n7.a$a r1 = new n7.a$a
            java.lang.Integer r5 = java.lang.Integer.valueOf(r62)
            r6 = 0
            r11 = 912(0x390, float:1.278E-42)
            r2 = r58
            r4 = r59
            r7 = r63
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r30 = r1
            r6 = 3
            java.lang.Object r1 = r4.get(r6)
            java.lang.String r1 = (java.lang.String) r1
            int r1 = android.graphics.Color.parseColor(r1)
            android.content.res.Resources r2 = r0.getResources()
            r3 = 2131165289(0x7f070069, float:1.794479E38)
            float r2 = r2.getDimension(r3)
            int r3 = (int) r2
            android.graphics.Bitmap r3 = android.graphics.Bitmap.createBitmap(r3, r3, r12)
            android.graphics.Canvas r5 = new android.graphics.Canvas
            r5.<init>(r3)
            float r6 = r2 / r22
            r10 = 0
            java.lang.Object r7 = r4.get(r10)
            java.lang.String r7 = (java.lang.String) r7
            int r31 = android.graphics.Color.parseColor(r7)
            java.lang.Object r7 = r4.get(r10)
            java.lang.String r7 = (java.lang.String) r7
            int r32 = android.graphics.Color.parseColor(r7)
            r7 = 1
            java.lang.Object r8 = r4.get(r7)
            java.lang.String r8 = (java.lang.String) r8
            int r33 = android.graphics.Color.parseColor(r8)
            r8 = 2
            java.lang.Object r9 = r4.get(r8)
            java.lang.String r9 = (java.lang.String) r9
            int r34 = android.graphics.Color.parseColor(r9)
            java.lang.Object r8 = r4.get(r7)
            java.lang.String r8 = (java.lang.String) r8
            int r35 = android.graphics.Color.parseColor(r8)
            java.lang.Object r8 = r4.get(r7)
            java.lang.String r8 = (java.lang.String) r8
            int r36 = android.graphics.Color.parseColor(r8)
            int[] r54 = new int[]{r31, r32, r33, r34, r35, r36}
            java.lang.Object r8 = r4.get(r7)
            java.lang.String r8 = (java.lang.String) r8
            int r31 = android.graphics.Color.parseColor(r8)
            java.lang.Object r8 = r4.get(r7)
            java.lang.String r8 = (java.lang.String) r8
            int r32 = android.graphics.Color.parseColor(r8)
            r8 = 2
            java.lang.Object r9 = r4.get(r8)
            java.lang.String r9 = (java.lang.String) r9
            int r33 = android.graphics.Color.parseColor(r9)
            java.lang.Object r8 = r4.get(r7)
            java.lang.String r8 = (java.lang.String) r8
            int r34 = android.graphics.Color.parseColor(r8)
            r10 = 0
            java.lang.Object r7 = r4.get(r10)
            java.lang.String r7 = (java.lang.String) r7
            int r35 = android.graphics.Color.parseColor(r7)
            java.lang.Object r7 = r4.get(r10)
            java.lang.String r7 = (java.lang.String) r7
            int r36 = android.graphics.Color.parseColor(r7)
            int[] r7 = new int[]{r31, r32, r33, r34, r35, r36}
            r8 = 6
            float[] r9 = new float[r8]
            r9 = {x10b8: FILL_ARRAY_DATA , data: [0, 1042536202, 1050589266, 1056964608, 1061997773, 1065353216} // fill-array
            float[] r10 = new float[r8]
            r10 = {x10c8: FILL_ARRAY_DATA , data: [0, 1045220557, 1056964608, 1060152279, 1062668861, 1065353216} // fill-array
            android.graphics.LinearGradient r49 = new android.graphics.LinearGradient
            r52 = 0
            r50 = 0
            r51 = 0
            r53 = r2
            r55 = r9
            r49.<init>(r50, r51, r52, r53, r54, r55, r56)
            r8 = r49
            android.graphics.Paint r9 = new android.graphics.Paint
            r9.<init>()
            r9.setShader(r8)
            android.graphics.RectF r8 = new android.graphics.RectF
            r8.<init>(r13, r13, r6, r2)
            r5.drawRect(r8, r9)
            android.graphics.LinearGradient r49 = new android.graphics.LinearGradient
            r54 = r7
            r55 = r10
            r49.<init>(r50, r51, r52, r53, r54, r55, r56)
            r7 = r49
            android.graphics.Paint r8 = new android.graphics.Paint
            r8.<init>()
            r8.setShader(r7)
            android.graphics.RectF r7 = new android.graphics.RectF
            r7.<init>(r6, r13, r2, r2)
            r5.drawRect(r7, r8)
            r10 = 0
            java.lang.Object r7 = r4.get(r10)
            java.lang.String r7 = (java.lang.String) r7
            int r7 = android.graphics.Color.parseColor(r7)
            int[] r54 = new int[]{r7, r10}
            r8 = 2
            float[] r7 = new float[r8]
            r7 = {x10d8: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.graphics.LinearGradient r49 = new android.graphics.LinearGradient
            r53 = r6
            r55 = r7
            r49.<init>(r50, r51, r52, r53, r54, r55, r56)
            r7 = r49
            android.graphics.Paint r8 = new android.graphics.Paint
            r8.<init>()
            r8.setShader(r7)
            android.graphics.RectF r7 = new android.graphics.RectF
            r7.<init>(r13, r13, r2, r6)
            r5.drawRect(r7, r8)
            android.content.res.Resources r2 = r0.getResources()
            kotlin.jvm.internal.l.f(r2, r15)
            android.graphics.drawable.BitmapDrawable r8 = new android.graphics.drawable.BitmapDrawable
            r8.<init>(r2, r3)
            n7.a$b r2 = n7.a.b.EXPRESSION_3
            int r3 = r2.a()
            n7.a$a r31 = new n7.a$a
            java.lang.Integer r5 = java.lang.Integer.valueOf(r21)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r1)
            r9 = 0
            r10 = 0
            r7 = 0
            r11 = 928(0x3a0, float:1.3E-42)
            r2 = r58
            r1 = r31
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r6 = 3
            java.lang.Object r1 = r4.get(r6)
            java.lang.String r1 = (java.lang.String) r1
            int r1 = android.graphics.Color.parseColor(r1)
            android.content.res.Resources r2 = r0.getResources()
            r3 = 2131165289(0x7f070069, float:1.794479E38)
            float r2 = r2.getDimension(r3)
            int r3 = (int) r2
            android.graphics.Bitmap r3 = android.graphics.Bitmap.createBitmap(r3, r3, r12)
            android.graphics.Canvas r5 = new android.graphics.Canvas
            r5.<init>(r3)
            android.content.res.Resources r6 = r0.getResources()
            r7 = 2131165559(0x7f070177, float:1.7945339E38)
            float r6 = r6.getDimension(r7)
            android.content.res.Resources r7 = r0.getResources()
            r8 = 2131165550(0x7f07016e, float:1.794532E38)
            float r7 = r7.getDimension(r8)
            java.lang.Float r32 = java.lang.Float.valueOf(r7)
            android.content.res.Resources r7 = r0.getResources()
            r8 = 2131165551(0x7f07016f, float:1.7945322E38)
            float r7 = r7.getDimension(r8)
            java.lang.Float r33 = java.lang.Float.valueOf(r7)
            android.content.res.Resources r7 = r0.getResources()
            r8 = 2131165552(0x7f070170, float:1.7945324E38)
            float r7 = r7.getDimension(r8)
            java.lang.Float r34 = java.lang.Float.valueOf(r7)
            android.content.res.Resources r7 = r0.getResources()
            r8 = 2131165553(0x7f070171, float:1.7945326E38)
            float r7 = r7.getDimension(r8)
            java.lang.Float r35 = java.lang.Float.valueOf(r7)
            android.content.res.Resources r7 = r0.getResources()
            r8 = 2131165554(0x7f070172, float:1.7945328E38)
            float r7 = r7.getDimension(r8)
            java.lang.Float r36 = java.lang.Float.valueOf(r7)
            android.content.res.Resources r7 = r0.getResources()
            r8 = 2131165555(0x7f070173, float:1.794533E38)
            float r7 = r7.getDimension(r8)
            java.lang.Float r37 = java.lang.Float.valueOf(r7)
            android.content.res.Resources r7 = r0.getResources()
            r8 = 2131165556(0x7f070174, float:1.7945332E38)
            float r7 = r7.getDimension(r8)
            java.lang.Float r38 = java.lang.Float.valueOf(r7)
            android.content.res.Resources r7 = r0.getResources()
            r8 = 2131165557(0x7f070175, float:1.7945334E38)
            float r7 = r7.getDimension(r8)
            java.lang.Float r39 = java.lang.Float.valueOf(r7)
            android.content.res.Resources r7 = r0.getResources()
            r8 = 2131165558(0x7f070176, float:1.7945337E38)
            float r7 = r7.getDimension(r8)
            java.lang.Float r40 = java.lang.Float.valueOf(r7)
            java.lang.Float[] r7 = new java.lang.Float[]{r32, r33, r34, r35, r36, r37, r38, r39, r40}
            r8 = 3
            float[] r9 = new float[r8]
            r9 = {x10e0: FILL_ARRAY_DATA , data: [0, 1056964608, 1065353216} // fill-array
            float[] r10 = new float[r8]
            r10 = {x10ea: FILL_ARRAY_DATA , data: [0, 1056629064, 1065185444} // fill-array
            float[] r11 = new float[r8]
            r11 = {x10f4: FILL_ARRAY_DATA , data: [0, 1055286886, 1065353216} // fill-array
            float[] r12 = new float[r8]
            r12 = {x10fe: FILL_ARRAY_DATA , data: [0, 1056629064, 1065017672} // fill-array
            float[] r13 = new float[r8]
            r13 = {x1108: FILL_ARRAY_DATA , data: [0, 1058474557, 1065017672} // fill-array
            r63 = r1
            float[] r1 = new float[r8]
            r1 = {x1112: FILL_ARRAY_DATA , data: [0, 1058474557, 1065017672} // fill-array
            r37 = r1
            float[] r1 = new float[r8]
            r1 = {x111c: FILL_ARRAY_DATA , data: [0, 1059313418, 1065017672} // fill-array
            r38 = r1
            float[] r1 = new float[r8]
            r1 = {x1126: FILL_ARRAY_DATA , data: [0, 1058474557, 1065017672} // fill-array
            r39 = r1
            float[] r1 = new float[r8]
            r1 = {x1130: FILL_ARRAY_DATA , data: [0, 1058474557, 1065017672} // fill-array
            r40 = r1
            r32 = r9
            r33 = r10
            r34 = r11
            r35 = r12
            r36 = r13
            float[][] r1 = new float[][]{r32, r33, r34, r35, r36, r37, r38, r39, r40}
            r10 = 0
            java.lang.Object r8 = r4.get(r10)
            java.lang.String r8 = (java.lang.String) r8
            int r8 = android.graphics.Color.parseColor(r8)
            r12 = 1
            java.lang.Object r9 = r4.get(r12)
            java.lang.String r9 = (java.lang.String) r9
            int r9 = android.graphics.Color.parseColor(r9)
            int[] r37 = new int[]{r8, r9, r10}
            r8 = 0
        L781:
            r9 = 9
            if (r8 >= r9) goto L7b9
            r9 = r7[r8]
            float r9 = r9.floatValue()
            android.graphics.LinearGradient r32 = new android.graphics.LinearGradient
            float r36 = r2 - r9
            r38 = r1[r8]
            android.graphics.Shader$TileMode r39 = android.graphics.Shader.TileMode.REPEAT
            r33 = 0
            r35 = 0
            r34 = r2
            r32.<init>(r33, r34, r35, r36, r37, r38, r39)
            r9 = r32
            r10 = r36
            android.graphics.Paint r11 = new android.graphics.Paint
            r11.<init>()
            r11.setShader(r9)
            android.graphics.RectF r9 = new android.graphics.RectF
            float r12 = (float) r8
            float r12 = r12 * r6
            float r13 = r12 + r6
            r9.<init>(r12, r10, r13, r2)
            r5.drawRect(r9, r11)
            r18 = 1
            int r8 = r8 + 1
            goto L781
        L7b9:
            android.content.res.Resources r1 = r0.getResources()
            kotlin.jvm.internal.l.f(r1, r15)
            android.graphics.drawable.BitmapDrawable r8 = new android.graphics.drawable.BitmapDrawable
            r8.<init>(r1, r3)
            n7.a$b r1 = n7.a.b.EXPRESSION_4
            int r3 = r1.a()
            n7.a$a r1 = new n7.a$a
            java.lang.Integer r5 = java.lang.Integer.valueOf(r62)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r63)
            r9 = 0
            r10 = 0
            r7 = 0
            r11 = 928(0x3a0, float:1.3E-42)
            r2 = r58
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r32 = r1
            float r1 = r14.f58085c
            int r2 = (int) r1
            android.graphics.Bitmap$Config r12 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r2 = android.graphics.Bitmap.createBitmap(r2, r2, r12)
            android.graphics.Canvas r3 = new android.graphics.Canvas
            r3.<init>(r2)
            android.graphics.Paint r4 = new android.graphics.Paint
            r4.<init>()
            java.util.List<java.lang.String> r5 = r14.f58084b
            r10 = 0
            java.lang.Object r6 = r5.get(r10)
            java.lang.String r6 = (java.lang.String) r6
            int r33 = android.graphics.Color.parseColor(r6)
            r8 = 2
            java.lang.Object r6 = r5.get(r8)
            java.lang.String r6 = (java.lang.String) r6
            int r34 = android.graphics.Color.parseColor(r6)
            r6 = 3
            java.lang.Object r7 = r5.get(r6)
            java.lang.String r7 = (java.lang.String) r7
            int r35 = android.graphics.Color.parseColor(r7)
            java.lang.Object r7 = r5.get(r10)
            java.lang.String r7 = (java.lang.String) r7
            int r36 = android.graphics.Color.parseColor(r7)
            java.lang.Object r7 = r5.get(r8)
            java.lang.String r7 = (java.lang.String) r7
            int r37 = android.graphics.Color.parseColor(r7)
            java.lang.Object r7 = r5.get(r6)
            java.lang.String r7 = (java.lang.String) r7
            int r38 = android.graphics.Color.parseColor(r7)
            int[] r6 = new int[]{r33, r34, r35, r36, r37, r38}
            r8 = 6
            float[] r7 = new float[r8]
            r7 = {x113a: FILL_ARRAY_DATA , data: [0, 1048240456, 1056920987, 1056927698, 1061157234, 1065353048} // fill-array
            android.graphics.SweepGradient r8 = new android.graphics.SweepGradient
            float r9 = r1 / r22
            r8.<init>(r9, r9, r6, r7)
            android.graphics.Matrix r6 = new android.graphics.Matrix
            r6.<init>()
            r7 = -1036926321(0xffffffffc231c28f, float:-44.44)
            r6.preRotate(r7, r9, r9)
            r8.setLocalMatrix(r6)
            r4.setShader(r8)
            android.graphics.RectF r6 = new android.graphics.RectF
            float r7 = r14.f58087e
            float r7 = -r7
            float r8 = r14.f58086d
            r6.<init>(r7, r7, r8, r8)
            r3.drawRect(r6, r4)
            r10 = 0
            java.lang.Object r4 = r5.get(r10)
            java.lang.String r4 = (java.lang.String) r4
            int r4 = android.graphics.Color.parseColor(r4)
            int[] r38 = new int[]{r4, r10}
            r8 = 2
            float[] r4 = new float[r8]
            r4 = {x114a: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.graphics.LinearGradient r33 = new android.graphics.LinearGradient
            android.graphics.Shader$TileMode r46 = android.graphics.Shader.TileMode.REPEAT
            r36 = 0
            r34 = 0
            r35 = 0
            r39 = r4
            r37 = r9
            r40 = r46
            r33.<init>(r34, r35, r36, r37, r38, r39, r40)
            r5 = r33
            r4 = r37
            android.graphics.Paint r6 = new android.graphics.Paint
            r6.<init>()
            r6.setShader(r5)
            android.graphics.RectF r5 = new android.graphics.RectF
            r8 = 0
            r5.<init>(r8, r8, r1, r4)
            r3.drawRect(r5, r6)
            android.content.Context r1 = r14.f58083a
            android.content.res.Resources r1 = r1.getResources()
            kotlin.jvm.internal.l.f(r1, r15)
            android.graphics.drawable.BitmapDrawable r7 = new android.graphics.drawable.BitmapDrawable
            r7.<init>(r1, r2)
            n7.a$b r1 = n7.a.b.EXPRESSION_5
            int r3 = r1.a()
            n7.a$a r1 = new n7.a$a
            java.lang.Integer r5 = java.lang.Integer.valueOf(r21)
            r9 = 0
            r10 = 0
            r6 = 0
            r8 = 0
            r11 = 976(0x3d0, float:1.368E-42)
            r2 = r58
            r4 = r59
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r33 = r1
            android.content.res.Resources r1 = r0.getResources()
            r3 = 2131165289(0x7f070069, float:1.794479E38)
            float r1 = r1.getDimension(r3)
            android.content.res.Resources r2 = r0.getResources()
            float r2 = r2.getDimension(r3)
            int r3 = (int) r2
            android.graphics.Bitmap r3 = android.graphics.Bitmap.createBitmap(r3, r3, r12)
            android.graphics.Canvas r5 = new android.graphics.Canvas
            r5.<init>(r3)
            r6 = 3
            java.lang.Object r7 = r4.get(r6)
            java.lang.String r7 = (java.lang.String) r7
            int r7 = android.graphics.Color.parseColor(r7)
            r10 = 0
            java.lang.Object r8 = r4.get(r10)
            java.lang.String r8 = (java.lang.String) r8
            int r8 = android.graphics.Color.parseColor(r8)
            r9 = 1
            java.lang.Object r10 = r4.get(r9)
            java.lang.String r10 = (java.lang.String) r10
            int r9 = android.graphics.Color.parseColor(r10)
            int[] r44 = new int[]{r7, r8, r9}
            float[] r7 = new float[r6]
            r7 = {x1152: FILL_ARRAY_DATA , data: [0, 1060320051, 1065353216} // fill-array
            android.graphics.LinearGradient r39 = new android.graphics.LinearGradient
            r41 = 0
            r42 = 0
            r40 = 0
            r43 = r2
            r45 = r7
            r39.<init>(r40, r41, r42, r43, r44, r45, r46)
            r6 = r39
            android.graphics.Paint r7 = new android.graphics.Paint
            r7.<init>()
            r7.setShader(r6)
            android.graphics.RectF r6 = new android.graphics.RectF
            r8 = 0
            r6.<init>(r8, r8, r2, r2)
            r5.drawRect(r6, r7)
            int r6 = android.os.Build.VERSION.SDK_INT
            r7 = 31
            if (r6 < r7) goto Lb17
            android.graphics.Paint r6 = new android.graphics.Paint
            r6.<init>()
            r8 = 3
            java.lang.Object r7 = r4.get(r8)
            java.lang.String r7 = (java.lang.String) r7
            int r7 = android.graphics.Color.parseColor(r7)
            android.graphics.Color r7 = android.graphics.Color.valueOf(r7)
            java.lang.String r9 = "valueOf(...)"
            kotlin.jvm.internal.l.f(r7, r9)
            java.lang.Object r10 = r4.get(r8)
            java.lang.String r10 = (java.lang.String) r10
            int r10 = android.graphics.Color.parseColor(r10)
            android.graphics.Color r10 = android.graphics.Color.valueOf(r10)
            kotlin.jvm.internal.l.f(r10, r9)
            java.lang.Object r11 = r4.get(r8)
            java.lang.String r11 = (java.lang.String) r11
            int r8 = android.graphics.Color.parseColor(r11)
            android.graphics.Color r8 = android.graphics.Color.valueOf(r8)
            kotlin.jvm.internal.l.f(r8, r9)
            android.graphics.ColorSpace$Named r11 = android.graphics.ColorSpace.Named.SRGB
            android.graphics.ColorSpace r14 = android.graphics.ColorSpace.get(r11)
            java.lang.String r13 = "get(...)"
            kotlin.jvm.internal.l.f(r14, r13)
            float r13 = r7.red()
            r25 = r1
            float r1 = r7.green()
            float r7 = r7.blue()
            r34 = r8
            r8 = 1065353216(0x3f800000, float:1.0)
            long r35 = android.graphics.Color.pack(r13, r1, r7, r8, r14)
            float r1 = r10.red()
            float r7 = r10.green()
            float r10 = r10.blue()
            long r37 = android.graphics.Color.pack(r1, r7, r10, r8, r14)
            float r1 = r34.red()
            float r7 = r34.green()
            float r10 = r34.blue()
            r13 = 0
            long r39 = android.graphics.Color.pack(r1, r7, r10, r13, r14)
            r1 = 3
            long[] r7 = new long[r1]
            r17 = 0
            r7[r17] = r35
            r18 = 1
            r7[r18] = r37
            r26 = 2
            r7[r26] = r39
            float[] r10 = new float[r1]
            r10 = {x115c: FILL_ARRAY_DATA , data: [0, 1061997773, 1065353216} // fill-array
            android.graphics.RadialGradient r1 = new android.graphics.RadialGradient
            android.content.res.Resources r1 = r0.getResources()
            r13 = 2131165541(0x7f070165, float:1.7945302E38)
            float r47 = r1.getDimension(r13)
            android.content.res.Resources r1 = r0.getResources()
            r13 = 2131165542(0x7f070166, float:1.7945304E38)
            float r48 = r1.getDimension(r13)
            android.content.res.Resources r1 = r0.getResources()
            r13 = 2131165540(0x7f070164, float:1.79453E38)
            float r49 = r1.getDimension(r13)
            android.content.res.Resources r1 = r0.getResources()
            r13 = 2131165562(0x7f07017a, float:1.7945345E38)
            float r1 = r1.getDimension(r13)
            float r50 = r25 - r1
            android.content.res.Resources r1 = r0.getResources()
            r13 = 2131165563(0x7f07017b, float:1.7945347E38)
            float r51 = r1.getDimension(r13)
            android.content.res.Resources r1 = r0.getResources()
            r13 = 2131165561(0x7f070179, float:1.7945343E38)
            float r52 = r1.getDimension(r13)
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.CLAMP
            r53 = r7
            r54 = r10
            android.graphics.RadialGradient r1 = J3.T.a(r47, r48, r49, r50, r51, r52, r53, r54)
            r6.setShader(r1)
            float r2 = r2 / r22
            r5.drawCircle(r2, r2, r2, r6)
            android.graphics.Paint r1 = new android.graphics.Paint
            r1.<init>()
            r10 = 0
            java.lang.Object r6 = r4.get(r10)
            java.lang.String r6 = (java.lang.String) r6
            int r6 = android.graphics.Color.parseColor(r6)
            android.graphics.Color r6 = android.graphics.Color.valueOf(r6)
            java.lang.Object r7 = r4.get(r10)
            java.lang.String r7 = (java.lang.String) r7
            int r7 = android.graphics.Color.parseColor(r7)
            android.graphics.Color r7 = android.graphics.Color.valueOf(r7)
            r10 = 3
            java.lang.Object r13 = r4.get(r10)
            java.lang.String r13 = (java.lang.String) r13
            int r13 = android.graphics.Color.parseColor(r13)
            android.graphics.Color r13 = android.graphics.Color.valueOf(r13)
            java.lang.Object r14 = r4.get(r10)
            java.lang.String r14 = (java.lang.String) r14
            int r10 = android.graphics.Color.parseColor(r14)
            android.graphics.Color r10 = android.graphics.Color.valueOf(r10)
            kotlin.jvm.internal.l.f(r10, r9)
            android.graphics.ColorSpace r9 = android.graphics.ColorSpace.get(r11)
            float r11 = r6.red()
            float r14 = r6.green()
            float r6 = r6.blue()
            long r34 = android.graphics.Color.pack(r11, r14, r6, r8, r9)
            float r6 = r7.red()
            float r11 = r7.green()
            float r7 = r7.blue()
            long r6 = android.graphics.Color.pack(r6, r11, r7, r8, r9)
            float r8 = r13.red()
            float r11 = r13.green()
            float r13 = r13.blue()
            r14 = 0
            long r36 = android.graphics.Color.pack(r8, r11, r13, r14, r9)
            float r8 = r10.red()
            float r11 = r10.green()
            float r10 = r10.blue()
            long r8 = android.graphics.Color.pack(r8, r11, r10, r14, r9)
            r10 = 4
            long[] r11 = new long[r10]
            r17 = 0
            r11[r17] = r34
            r18 = 1
            r11[r18] = r6
            r26 = 2
            r11[r26] = r36
            r23 = 3
            r11[r23] = r8
            float[] r6 = new float[r10]
            r6 = {x1166: FILL_ARRAY_DATA , data: [0, 1055286886, 1061997773, 1065353216} // fill-array
            android.graphics.RadialGradient r7 = new android.graphics.RadialGradient
            android.content.res.Resources r7 = r0.getResources()
            r8 = 2131165544(0x7f070168, float:1.7945308E38)
            float r38 = r7.getDimension(r8)
            android.content.res.Resources r7 = r0.getResources()
            r8 = 2131165545(0x7f070169, float:1.794531E38)
            float r39 = r7.getDimension(r8)
            android.content.res.Resources r7 = r0.getResources()
            r8 = 2131165543(0x7f070167, float:1.7945306E38)
            float r40 = r7.getDimension(r8)
            android.content.res.Resources r7 = r0.getResources()
            r8 = 2131165577(0x7f070189, float:1.7945375E38)
            float r7 = r7.getDimension(r8)
            float r41 = r25 - r7
            android.content.res.Resources r7 = r0.getResources()
            r8 = 2131165578(0x7f07018a, float:1.7945377E38)
            float r42 = r7.getDimension(r8)
            android.content.res.Resources r7 = r0.getResources()
            r8 = 2131165576(0x7f070188, float:1.7945373E38)
            float r43 = r7.getDimension(r8)
            r45 = r6
            r44 = r11
            android.graphics.RadialGradient r6 = J3.T.a(r38, r39, r40, r41, r42, r43, r44, r45)
            r1.setShader(r6)
            r5.drawCircle(r2, r2, r2, r1)
            goto Lc6f
        Lb17:
            r6 = 3
            java.lang.Object r1 = r4.get(r6)
            java.lang.String r1 = (java.lang.String) r1
            int r1 = android.graphics.Color.parseColor(r1)
            int r6 = android.graphics.Color.red(r1)
            int r7 = android.graphics.Color.green(r1)
            int r8 = android.graphics.Color.blue(r1)
            r9 = 255(0xff, float:3.57E-43)
            int r6 = android.graphics.Color.argb(r9, r6, r7, r8)
            int r7 = android.graphics.Color.red(r1)
            int r8 = android.graphics.Color.green(r1)
            int r1 = android.graphics.Color.blue(r1)
            r10 = 0
            int r1 = android.graphics.Color.argb(r10, r7, r8, r1)
            int[] r38 = new int[]{r6, r6, r1}
            android.graphics.Paint r1 = new android.graphics.Paint
            r1.<init>()
            android.graphics.RadialGradient r34 = new android.graphics.RadialGradient
            android.content.res.Resources r7 = r0.getResources()
            r8 = 2131165565(0x7f07017d, float:1.794535E38)
            float r35 = r7.getDimension(r8)
            android.content.res.Resources r7 = r0.getResources()
            float r36 = r7.getDimension(r8)
            android.content.res.Resources r7 = r0.getResources()
            r8 = 2131165564(0x7f07017c, float:1.7945349E38)
            float r37 = r7.getDimension(r8)
            r8 = 3
            float[] r7 = new float[r8]
            r7 = {x1172: FILL_ARRAY_DATA , data: [0, 1061158912, 1065353216} // fill-array
            android.graphics.Shader$TileMode r40 = android.graphics.Shader.TileMode.CLAMP
            r39 = r7
            r34.<init>(r35, r36, r37, r38, r39, r40)
            r7 = r34
            r1.setShader(r7)
            float r7 = r2 / r22
            r5.drawCircle(r7, r7, r7, r1)
            android.graphics.Paint r1 = new android.graphics.Paint
            r1.<init>()
            r1.setColor(r6)
            android.content.res.Resources r6 = r0.getResources()
            r7 = 2131165567(0x7f07017f, float:1.7945355E38)
            float r6 = r6.getDimension(r7)
            android.content.res.Resources r7 = r0.getResources()
            r8 = 2131165568(0x7f070180, float:1.7945357E38)
            float r7 = r7.getDimension(r8)
            android.content.res.Resources r8 = r0.getResources()
            r9 = 2131165566(0x7f07017e, float:1.7945353E38)
            float r8 = r8.getDimension(r9)
            r5.drawCircle(r6, r7, r8, r1)
            r10 = 0
            java.lang.Object r1 = r4.get(r10)
            java.lang.String r1 = (java.lang.String) r1
            int r1 = android.graphics.Color.parseColor(r1)
            int r6 = android.graphics.Color.red(r1)
            int r7 = android.graphics.Color.green(r1)
            int r8 = android.graphics.Color.blue(r1)
            r9 = 255(0xff, float:3.57E-43)
            int r6 = android.graphics.Color.argb(r9, r6, r7, r8)
            int r7 = android.graphics.Color.red(r1)
            int r8 = android.graphics.Color.green(r1)
            int r1 = android.graphics.Color.blue(r1)
            int r1 = android.graphics.Color.argb(r10, r7, r8, r1)
            int[] r43 = new int[]{r6, r6, r1}
            android.graphics.Paint r1 = new android.graphics.Paint
            r1.<init>()
            android.graphics.RadialGradient r39 = new android.graphics.RadialGradient
            android.content.res.Resources r7 = r0.getResources()
            r8 = 2131165571(0x7f070183, float:1.7945363E38)
            float r7 = r7.getDimension(r8)
            android.content.res.Resources r8 = r0.getResources()
            r9 = 2131165572(0x7f070184, float:1.7945365E38)
            float r41 = r8.getDimension(r9)
            android.content.res.Resources r8 = r0.getResources()
            r10 = 2131165570(0x7f070182, float:1.794536E38)
            float r42 = r8.getDimension(r10)
            r8 = 3
            float[] r11 = new float[r8]
            r11 = {x117c: FILL_ARRAY_DATA , data: [0, 1051931443, 1065353216} // fill-array
            r44 = r11
            r45 = r40
            r40 = r7
            r39.<init>(r40, r41, r42, r43, r44, r45)
            r7 = r39
            r1.setShader(r7)
            android.graphics.RectF r7 = new android.graphics.RectF
            android.content.res.Resources r8 = r0.getResources()
            r11 = 2131165569(0x7f070181, float:1.7945359E38)
            float r8 = r8.getDimension(r11)
            android.content.res.Resources r11 = r0.getResources()
            float r9 = r11.getDimension(r9)
            android.content.res.Resources r11 = r0.getResources()
            float r10 = r11.getDimension(r10)
            float r10 = r10 + r9
            r13 = 0
            r7.<init>(r13, r8, r2, r10)
            r5.drawOval(r7, r1)
            android.graphics.Paint r1 = new android.graphics.Paint
            r1.<init>()
            r1.setColor(r6)
            android.content.res.Resources r2 = r0.getResources()
            r6 = 2131165574(0x7f070186, float:1.7945369E38)
            float r2 = r2.getDimension(r6)
            android.content.res.Resources r6 = r0.getResources()
            r7 = 2131165575(0x7f070187, float:1.794537E38)
            float r6 = r6.getDimension(r7)
            android.content.res.Resources r7 = r0.getResources()
            r8 = 2131165573(0x7f070185, float:1.7945367E38)
            float r7 = r7.getDimension(r8)
            r5.drawCircle(r2, r6, r7, r1)
        Lc6f:
            android.content.res.Resources r1 = r0.getResources()
            kotlin.jvm.internal.l.f(r1, r15)
            android.graphics.drawable.BitmapDrawable r7 = new android.graphics.drawable.BitmapDrawable
            r7.<init>(r1, r3)
            n7.a$b r1 = n7.a.b.EXPRESSION_6
            int r3 = r1.a()
            n7.a$a r1 = new n7.a$a
            java.lang.Integer r5 = java.lang.Integer.valueOf(r62)
            r9 = 0
            r10 = 0
            r6 = 0
            r8 = 0
            r11 = 976(0x3d0, float:1.368E-42)
            r2 = r58
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r34 = r1
            android.content.res.Resources r1 = r0.getResources()
            r3 = 2131165289(0x7f070069, float:1.794479E38)
            float r1 = r1.getDimension(r3)
            int r2 = (int) r1
            android.graphics.Bitmap r2 = android.graphics.Bitmap.createBitmap(r2, r2, r12)
            android.graphics.Canvas r3 = new android.graphics.Canvas
            r3.<init>(r2)
            r10 = 0
            java.lang.Object r5 = r4.get(r10)
            java.lang.String r5 = (java.lang.String) r5
            int r5 = android.graphics.Color.parseColor(r5)
            java.lang.Object r6 = r4.get(r10)
            java.lang.String r6 = (java.lang.String) r6
            int r6 = android.graphics.Color.parseColor(r6)
            r9 = 1
            java.lang.Object r7 = r4.get(r9)
            java.lang.String r7 = (java.lang.String) r7
            int r7 = android.graphics.Color.parseColor(r7)
            r8 = 3
            java.lang.Object r9 = r4.get(r8)
            java.lang.String r9 = (java.lang.String) r9
            int r8 = android.graphics.Color.parseColor(r9)
            int[] r44 = new int[]{r5, r6, r7, r8}
            r10 = 4
            float[] r5 = new float[r10]
            r5 = {x1186: FILL_ARRAY_DATA , data: [0, 1044549468, 1060152279, 1065353216} // fill-array
            r6 = 111(0x6f, float:1.56E-43)
            android.util.Pair r6 = com.apple.android.music.utils.i1.w(r1, r1, r6)
            android.graphics.LinearGradient r39 = new android.graphics.LinearGradient
            java.lang.Object r7 = r6.first
            android.util.Pair r7 = (android.util.Pair) r7
            java.lang.Object r7 = r7.first
            java.lang.String r8 = "first"
            kotlin.jvm.internal.l.f(r7, r8)
            java.lang.Number r7 = (java.lang.Number) r7
            float r40 = r7.floatValue()
            java.lang.Object r7 = r6.first
            android.util.Pair r7 = (android.util.Pair) r7
            java.lang.Object r7 = r7.second
            java.lang.String r9 = "second"
            kotlin.jvm.internal.l.f(r7, r9)
            java.lang.Number r7 = (java.lang.Number) r7
            float r41 = r7.floatValue()
            java.lang.Object r7 = r6.second
            android.util.Pair r7 = (android.util.Pair) r7
            java.lang.Object r7 = r7.first
            kotlin.jvm.internal.l.f(r7, r8)
            java.lang.Number r7 = (java.lang.Number) r7
            float r42 = r7.floatValue()
            java.lang.Object r6 = r6.second
            android.util.Pair r6 = (android.util.Pair) r6
            java.lang.Object r6 = r6.second
            kotlin.jvm.internal.l.f(r6, r9)
            java.lang.Number r6 = (java.lang.Number) r6
            float r43 = r6.floatValue()
            r45 = r5
            r39.<init>(r40, r41, r42, r43, r44, r45, r46)
            r5 = r39
            android.graphics.Paint r6 = new android.graphics.Paint
            r7 = 1
            r6.<init>(r7)
            r6.setShader(r5)
            r6.setDither(r7)
            android.graphics.RectF r5 = new android.graphics.RectF
            r13 = 0
            r5.<init>(r13, r13, r1, r1)
            r3.drawRect(r5, r6)
            android.content.res.Resources r1 = r0.getResources()
            kotlin.jvm.internal.l.f(r1, r15)
            android.graphics.drawable.BitmapDrawable r7 = new android.graphics.drawable.BitmapDrawable
            r7.<init>(r1, r2)
            android.content.res.Resources r1 = r0.getResources()
            r3 = 2131165289(0x7f070069, float:1.794479E38)
            float r1 = r1.getDimension(r3)
            r2 = 2131231879(0x7f080487, float:1.8079851E38)
            android.graphics.drawable.Drawable r2 = r0.getDrawable(r2)
            if (r2 == 0) goto Le9b
            int r3 = r2.getIntrinsicWidth()
            int r5 = r2.getIntrinsicHeight()
            android.graphics.Bitmap r3 = android.graphics.Bitmap.createBitmap(r3, r5, r12)
            android.graphics.Canvas r5 = new android.graphics.Canvas
            r5.<init>(r3)
            int r6 = r5.getWidth()
            int r10 = r5.getHeight()
            r11 = 0
            r2.setBounds(r11, r11, r6, r10)
            r2.draw(r5)
            int r2 = r3.getWidth()
            int r5 = r3.getHeight()
            android.graphics.Bitmap r2 = android.graphics.Bitmap.createBitmap(r2, r5, r12)
            android.graphics.Canvas r5 = new android.graphics.Canvas
            r5.<init>(r2)
            r6 = 0
            r13 = 0
            r5.drawBitmap(r3, r13, r13, r6)
            java.lang.Object r6 = r4.get(r11)
            java.lang.String r6 = (java.lang.String) r6
            int r6 = android.graphics.Color.parseColor(r6)
            java.lang.Object r10 = r4.get(r11)
            java.lang.String r10 = (java.lang.String) r10
            int r10 = android.graphics.Color.parseColor(r10)
            r11 = 1
            java.lang.Object r13 = r4.get(r11)
            java.lang.String r13 = (java.lang.String) r13
            int r11 = android.graphics.Color.parseColor(r13)
            r13 = 3
            java.lang.Object r14 = r4.get(r13)
            java.lang.String r14 = (java.lang.String) r14
            int r13 = android.graphics.Color.parseColor(r14)
            int[] r44 = new int[]{r6, r10, r11, r13}
            r10 = 4
            float[] r6 = new float[r10]
            r6 = {x1192: FILL_ARRAY_DATA , data: [0, 1041865114, 1053273620, 1065353216} // fill-array
            r10 = 135(0x87, float:1.89E-43)
            android.util.Pair r10 = com.apple.android.music.utils.i1.w(r1, r1, r10)
            android.graphics.LinearGradient r39 = new android.graphics.LinearGradient
            java.lang.Object r11 = r10.first
            android.util.Pair r11 = (android.util.Pair) r11
            java.lang.Object r11 = r11.first
            kotlin.jvm.internal.l.f(r11, r8)
            java.lang.Number r11 = (java.lang.Number) r11
            float r40 = r11.floatValue()
            java.lang.Object r11 = r10.first
            android.util.Pair r11 = (android.util.Pair) r11
            java.lang.Object r11 = r11.second
            kotlin.jvm.internal.l.f(r11, r9)
            java.lang.Number r11 = (java.lang.Number) r11
            float r41 = r11.floatValue()
            java.lang.Object r11 = r10.second
            android.util.Pair r11 = (android.util.Pair) r11
            java.lang.Object r11 = r11.first
            kotlin.jvm.internal.l.f(r11, r8)
            java.lang.Number r11 = (java.lang.Number) r11
            float r42 = r11.floatValue()
            java.lang.Object r8 = r10.second
            android.util.Pair r8 = (android.util.Pair) r8
            java.lang.Object r8 = r8.second
            kotlin.jvm.internal.l.f(r8, r9)
            java.lang.Number r8 = (java.lang.Number) r8
            float r43 = r8.floatValue()
            r45 = r6
            r39.<init>(r40, r41, r42, r43, r44, r45, r46)
            r6 = r39
            android.graphics.Paint r8 = new android.graphics.Paint
            r9 = 1
            r8.<init>(r9)
            r8.setShader(r6)
            android.graphics.PorterDuffXfermode r6 = new android.graphics.PorterDuffXfermode
            android.graphics.PorterDuff$Mode r10 = android.graphics.PorterDuff.Mode.SRC_IN
            r6.<init>(r10)
            r8.setXfermode(r6)
            r8.setDither(r9)
            android.graphics.RectF r6 = new android.graphics.RectF
            r13 = 0
            r6.<init>(r13, r13, r1, r1)
            r5.drawRect(r6, r8)
            r6 = 0
            r8.setXfermode(r6)
            java.lang.Object r6 = r4.get(r9)
            java.lang.String r6 = (java.lang.String) r6
            int r6 = android.graphics.Color.parseColor(r6)
            int r8 = r6 >> 16
            r9 = 255(0xff, float:3.57E-43)
            r8 = r8 & r9
            int r10 = r6 >> 8
            r10 = r10 & r9
            r6 = r6 & r9
            r11 = 0
            int r6 = android.graphics.Color.argb(r11, r8, r10, r6)
            java.lang.Object r8 = r4.get(r11)
            java.lang.String r8 = (java.lang.String) r8
            int r8 = android.graphics.Color.parseColor(r8)
            int[] r44 = new int[]{r8, r6}
            r8 = 2
            float[] r6 = new float[r8]
            r6 = {x119e: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.graphics.LinearGradient r39 = new android.graphics.LinearGradient
            float r43 = r1 / r22
            r42 = 0
            r40 = 0
            r41 = 0
            r45 = r6
            r39.<init>(r40, r41, r42, r43, r44, r45, r46)
            r6 = r39
            r8 = r43
            android.graphics.Paint r9 = new android.graphics.Paint
            r9.<init>()
            r9.setShader(r6)
            android.graphics.RectF r6 = new android.graphics.RectF
            r13 = 0
            r6.<init>(r13, r13, r1, r8)
            r5.drawRect(r6, r9)
            r3.recycle()
            android.content.res.Resources r1 = r0.getResources()
            kotlin.jvm.internal.l.f(r1, r15)
            android.graphics.drawable.BitmapDrawable r3 = new android.graphics.drawable.BitmapDrawable
            r3.<init>(r1, r2)
        Le99:
            r8 = r3
            goto Lea2
        Le9b:
            android.graphics.drawable.ColorDrawable r3 = new android.graphics.drawable.ColorDrawable
            r10 = 0
            r3.<init>(r10)
            goto Le99
        Lea2:
            n7.a$b r1 = n7.a.b.EXPRESSION_7
            int r3 = r1.a()
            n7.a$a r1 = new n7.a$a
            java.lang.Integer r5 = java.lang.Integer.valueOf(r21)
            r9 = 0
            r10 = 0
            r6 = 0
            r11 = 912(0x390, float:1.278E-42)
            r2 = r58
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r35 = r1
            android.content.res.Resources r1 = r0.getResources()
            r3 = 2131165289(0x7f070069, float:1.794479E38)
            float r1 = r1.getDimension(r3)
            int r2 = (int) r1
            android.graphics.Bitmap r2 = android.graphics.Bitmap.createBitmap(r2, r2, r12)
            android.graphics.Canvas r3 = new android.graphics.Canvas
            r3.<init>(r2)
            r6 = 3
            java.lang.Object r5 = r4.get(r6)
            java.lang.String r5 = (java.lang.String) r5
            int r5 = android.graphics.Color.parseColor(r5)
            int r6 = r5 >> 24
            r9 = 255(0xff, float:3.57E-43)
            r6 = r6 & r9
            int r7 = r5 >> 16
            r7 = r7 & r9
            int r8 = r5 >> 8
            r8 = r8 & r9
            r5 = r5 & r9
            int r6 = r6 * 90
            int r5 = android.graphics.Color.argb(r6, r7, r8, r5)
            r10 = 0
            java.lang.Object r6 = r4.get(r10)
            java.lang.String r6 = (java.lang.String) r6
            int r6 = android.graphics.Color.parseColor(r6)
            java.lang.Object r7 = r4.get(r10)
            java.lang.String r7 = (java.lang.String) r7
            int r7 = android.graphics.Color.parseColor(r7)
            r8 = 2
            java.lang.Object r9 = r4.get(r8)
            java.lang.String r9 = (java.lang.String) r9
            int r8 = android.graphics.Color.parseColor(r9)
            r10 = 3
            java.lang.Object r9 = r4.get(r10)
            java.lang.String r9 = (java.lang.String) r9
            int r9 = android.graphics.Color.parseColor(r9)
            int[] r44 = new int[]{r6, r7, r8, r5, r9}
            r5 = 5
            float[] r6 = new float[r5]
            r6 = {x11a6: FILL_ARRAY_DATA , data: [0, 1045220557, 1056964608, 1061158912, 1065353216} // fill-array
            android.graphics.LinearGradient r39 = new android.graphics.LinearGradient
            r42 = 0
            r43 = 0
            r41 = r1
            r40 = r1
            r45 = r6
            r39.<init>(r40, r41, r42, r43, r44, r45, r46)
            r5 = r39
            android.graphics.Paint r6 = new android.graphics.Paint
            r6.<init>()
            r6.setShader(r5)
            android.graphics.RectF r5 = new android.graphics.RectF
            r13 = 0
            r5.<init>(r13, r13, r1, r1)
            r3.drawRect(r5, r6)
            r6 = 3
            java.lang.Object r5 = r4.get(r6)
            java.lang.String r5 = (java.lang.String) r5
            int r5 = android.graphics.Color.parseColor(r5)
            r10 = 0
            int[] r44 = new int[]{r5, r10}
            r8 = 2
            float[] r5 = new float[r8]
            r5 = {x11b4: FILL_ARRAY_DATA , data: [1025758986, 1056964608} // fill-array
            android.graphics.LinearGradient r39 = new android.graphics.LinearGradient
            r40 = 0
            r41 = 0
            r43 = r1
            r45 = r5
            r39.<init>(r40, r41, r42, r43, r44, r45, r46)
            r5 = r39
            android.graphics.Paint r6 = new android.graphics.Paint
            r6.<init>()
            r6.setShader(r5)
            android.graphics.RectF r5 = new android.graphics.RectF
            r13 = 0
            r5.<init>(r13, r13, r1, r1)
            r3.drawRect(r5, r6)
            android.content.res.Resources r1 = r0.getResources()
            kotlin.jvm.internal.l.f(r1, r15)
            android.graphics.drawable.BitmapDrawable r6 = new android.graphics.drawable.BitmapDrawable
            r6.<init>(r1, r2)
            r8 = 3
            java.lang.Object r1 = r4.get(r8)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "color"
            kotlin.jvm.internal.l.g(r1, r2)
            android.content.res.Resources r2 = r0.getResources()
            r3 = 2131165289(0x7f070069, float:1.794479E38)
            float r2 = r2.getDimension(r3)
            int r2 = (int) r2
            android.graphics.Bitmap r3 = android.graphics.Bitmap.createBitmap(r2, r2, r12)
            r10 = 0
            r3.eraseColor(r10)
            android.graphics.Canvas r5 = new android.graphics.Canvas
            r5.<init>(r3)
            int r1 = android.graphics.Color.parseColor(r1)
            r5.drawColor(r1)
            android.graphics.Paint r1 = new android.graphics.Paint
            r9 = 1
            r1.<init>(r9)
            android.graphics.Paint$Style r7 = android.graphics.Paint.Style.FILL
            r1.setStyle(r7)
            r7 = r62
            r1.setColor(r7)
            android.graphics.PorterDuffXfermode r7 = new android.graphics.PorterDuffXfermode
            android.graphics.PorterDuff$Mode r8 = android.graphics.PorterDuff.Mode.CLEAR
            r7.<init>(r8)
            r1.setXfermode(r7)
            r16 = 6
            int r2 = r2 / 6
            float r2 = (float) r2
            r5.drawCircle(r2, r2, r2, r1)
            r8 = 3
            float r7 = (float) r8
            float r7 = r7 * r2
            r5.drawCircle(r2, r7, r2, r1)
            r8 = 5
            float r8 = (float) r8
            float r8 = r8 * r2
            r5.drawCircle(r2, r8, r2, r1)
            r5.drawCircle(r7, r2, r2, r1)
            r5.drawCircle(r7, r7, r2, r1)
            r5.drawCircle(r7, r8, r2, r1)
            r5.drawCircle(r8, r2, r2, r1)
            r5.drawCircle(r8, r7, r2, r1)
            r5.drawCircle(r8, r8, r2, r1)
            r11 = 0
            r1.setXfermode(r11)
            android.content.res.Resources r0 = r0.getResources()
            kotlin.jvm.internal.l.f(r0, r15)
            android.graphics.drawable.BitmapDrawable r7 = new android.graphics.drawable.BitmapDrawable
            r7.<init>(r0, r3)
            n7.a$b r0 = n7.a.b.EXPRESSION_8
            int r2 = r0.a()
            n7.a$a r0 = new n7.a$a
            r1 = -1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r8 = 0
            r9 = 0
            r5 = 0
            r10 = 912(0x390, float:1.278E-42)
            r3 = r4
            r4 = r1
            r1 = r58
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r36 = r0
            n7.a$a[] r0 = new p277n7.a.C0776a[]{r28, r29, r30, r31, r32, r33, r34, r35, r36}
            java.util.ArrayList r0 = p042bi.o.v(r0)
            if (r60 == 0) goto L1031
            com.apple.android.music.model.CoverArtworkRecipe r1 = r60.v()
            if (r1 == 0) goto L1031
            java.lang.Integer r10 = r1.getId()
            goto L1032
        L1031:
            r10 = r11
        L1032:
            if (r10 == 0) goto L104e
            if (r64 == 0) goto L104e
            n7.a$d r1 = n7.a.d.GENERATED_ARTWORK
            r12 = r61
            if (r12 != r1) goto L104e
            int r1 = r10.intValue()
            r18 = 1
            int r1 = r1 + (-1)
            java.lang.Object r0 = r0.get(r1)
            r15 = r20
            r15.add(r0)
            return r15
        L104e:
            r15 = r20
            if (r64 != 0) goto L1055
            r15.addAll(r0)
        L1055:
            return r15
    }
}
