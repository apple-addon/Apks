package com.apple.android.music.collection.mediaapi.controller;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f38569g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f38570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f38571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f38572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Boolean f38573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.text.DateFormat f38574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f38575f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.apple.android.music.mediaapi.models.internals.Artwork f38576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f38577b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f38578c;

        public a(com.apple.android.music.mediaapi.models.internals.Artwork r1, boolean r2, java.lang.String r3) {
                r0 = this;
                r0.<init>()
                r0.f38576a = r1
                r0.f38577b = r2
                r0.f38578c = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.collection.mediaapi.controller.b.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.collection.mediaapi.controller.b$a r5 = (com.apple.android.music.collection.mediaapi.controller.b.a) r5
                com.apple.android.music.mediaapi.models.internals.Artwork r1 = r5.f38576a
                com.apple.android.music.mediaapi.models.internals.Artwork r3 = r4.f38576a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                boolean r1 = r4.f38577b
                boolean r3 = r5.f38577b
                if (r1 == r3) goto L1e
                return r2
            L1e:
                java.lang.String r4 = r4.f38578c
                java.lang.String r5 = r5.f38578c
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L29
                return r2
            L29:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                com.apple.android.music.mediaapi.models.internals.Artwork r0 = r3.f38576a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                boolean r2 = r3.f38577b
                int r0 = F9.j.b(r0, r1, r2)
                java.lang.String r3 = r3.f38578c
                if (r3 != 0) goto L15
                r3 = 0
                goto L19
            L15:
                int r3 = r3.hashCode()
            L19:
                int r0 = r0 + r3
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ArtistArtworkResolution(artwork="
                r0.<init>(r1)
                com.apple.android.music.mediaapi.models.internals.Artwork r1 = r2.f38576a
                r0.append(r1)
                java.lang.String r1 = ", isWideFriendly="
                r0.append(r1)
                boolean r1 = r2.f38577b
                r0.append(r1)
                java.lang.String r1 = ", cropCode="
                r0.append(r1)
                java.lang.String r2 = r2.f38578c
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0463b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f38579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.apple.android.music.mediaapi.models.Concert f38580b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f38581c;

        public C0463b(int r1, com.apple.android.music.mediaapi.models.Concert r2, java.lang.String r3) {
                r0 = this;
                r0.<init>()
                r0.f38579a = r1
                r0.f38580b = r2
                r0.f38581c = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.collection.mediaapi.controller.b.C0463b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.collection.mediaapi.controller.b$b r5 = (com.apple.android.music.collection.mediaapi.controller.b.C0463b) r5
                int r1 = r5.f38579a
                int r3 = r4.f38579a
                if (r3 == r1) goto L13
                return r2
            L13:
                com.apple.android.music.mediaapi.models.Concert r1 = r4.f38580b
                com.apple.android.music.mediaapi.models.Concert r3 = r5.f38580b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L1e
                return r2
            L1e:
                java.lang.String r4 = r4.f38581c
                java.lang.String r5 = r5.f38581c
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L29
                return r2
            L29:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                int r0 = r3.f38579a
                int r0 = java.lang.Integer.hashCode(r0)
                int r0 = r0 * 31
                r1 = 0
                com.apple.android.music.mediaapi.models.Concert r2 = r3.f38580b
                if (r2 != 0) goto Lf
                r2 = r1
                goto L13
            Lf:
                int r2 = r2.hashCode()
            L13:
                int r0 = r0 + r2
                int r0 = r0 * 31
                java.lang.String r3 = r3.f38581c
                if (r3 != 0) goto L1b
                goto L1f
            L1b:
                int r1 = r3.hashCode()
            L1f:
                int r0 = r0 + r1
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "BadgeConcertCounts(nearbyCount="
                r0.<init>(r1)
                int r1 = r2.f38579a
                r0.append(r1)
                java.lang.String r1 = ", firstNearbyConcert="
                r0.append(r1)
                com.apple.android.music.mediaapi.models.Concert r1 = r2.f38580b
                r0.append(r1)
                java.lang.String r1 = ", selectedCity="
                r0.append(r1)
                java.lang.String r2 = r2.f38581c
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        public static boolean a(java.lang.Integer r3) {
                r0 = 1
                if (r3 != 0) goto L4
                goto Lb
            L4:
                int r1 = r3.intValue()
                r2 = 4
                if (r1 == r2) goto L4a
            Lb:
                if (r3 != 0) goto Le
                goto L15
            Le:
                int r1 = r3.intValue()
                r2 = 6
                if (r1 == r2) goto L4a
            L15:
                if (r3 != 0) goto L18
                goto L1f
            L18:
                int r1 = r3.intValue()
                r2 = 3
                if (r1 == r2) goto L4a
            L1f:
                if (r3 != 0) goto L22
                goto L28
            L22:
                int r1 = r3.intValue()
                if (r1 == r0) goto L4a
            L28:
                if (r3 != 0) goto L2b
                goto L33
            L2b:
                int r1 = r3.intValue()
                r2 = 36
                if (r1 == r2) goto L4a
            L33:
                if (r3 != 0) goto L36
                goto L3d
            L36:
                int r1 = r3.intValue()
                r2 = 2
                if (r1 == r2) goto L4a
            L3d:
                if (r3 != 0) goto L40
                goto L48
            L40:
                int r3 = r3.intValue()
                r1 = 5
                if (r3 != r1) goto L48
                goto L4a
            L48:
                r3 = 0
                return r3
            L4a:
                return r0
        }

        public static java.lang.String b(android.content.Context r4, com.apple.android.music.mediaapi.models.MediaEntity r5, boolean r6) {
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r4, r0)
                boolean r0 = r5 instanceof com.apple.android.music.mediaapi.models.Concert
                r1 = 0
                if (r0 == 0) goto Ld
                com.apple.android.music.mediaapi.models.Concert r5 = (com.apple.android.music.mediaapi.models.Concert) r5
                goto Le
            Ld:
                r5 = r1
            Le:
                if (r5 == 0) goto L15
                java.time.LocalDateTime r5 = r5.getStartLocalDateTime()
                goto L16
            L15:
                r5 = r1
            L16:
                if (r5 == 0) goto L29
                java.time.DayOfWeek r0 = r5.getDayOfWeek()
                if (r0 == 0) goto L29
                java.time.format.TextStyle r2 = java.time.format.TextStyle.FULL_STANDALONE
                java.util.Locale r3 = java.util.Locale.getDefault()
                java.lang.String r0 = r0.getDisplayName(r2, r3)
                goto L2a
            L29:
                r0 = r1
            L2a:
                if (r5 == 0) goto L30
                java.lang.String r1 = com.apple.android.music.utils.C4153i.o(r4, r5, r6)
            L30:
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                if (r0 == 0) goto L41
                int r5 = r0.length()
                if (r5 != 0) goto L3e
                goto L41
            L3e:
                r4.append(r0)
            L41:
                if (r1 == 0) goto L52
                int r5 = r1.length()
                if (r5 != 0) goto L4a
                goto L52
            L4a:
                java.lang.String r5 = " • "
                r4.append(r5)
                r4.append(r1)
            L52:
                java.lang.String r4 = r4.toString()
                return r4
        }

        public static java.lang.String c(com.apple.android.music.mediaapi.models.MediaEntity r9, java.lang.String r10) {
                int r0 = r9.getContentType()
                r1 = 2
                java.lang.String r2 = "Spotlight+ShortCopy"
                java.lang.String r3 = "Grid+ShortCopy"
                java.lang.String r4 = "Default+Copy"
                r5 = 0
                if (r0 == r1) goto L16f
                r1 = 3
                if (r0 == r1) goto L15e
                r1 = 4
                if (r0 == r1) goto L123
                r1 = 6
                r6 = -4463014(0xffffffffffbbe65a, float:NaN)
                r7 = 854434316(0x32eda20c, float:2.7664122E-8)
                r8 = -535407425(0xffffffffe01654bf, float:-4.332997E19)
                if (r0 == r1) goto Lee
                r1 = 9
                if (r0 == r1) goto Lc5
                r1 = 27
                if (r0 == r1) goto L8a
                r1 = 33
                if (r0 == r1) goto L55
                if (r10 == 0) goto L1a7
                int r0 = r10.hashCode()
                if (r0 == r8) goto L4a
                if (r0 == r6) goto L42
                if (r0 == r7) goto L3a
                goto L1a7
            L3a:
                boolean r10 = r10.equals(r3)
                if (r10 != 0) goto L50
                goto L1a7
            L42:
                boolean r10 = r10.equals(r2)
                if (r10 != 0) goto L50
                goto L1a7
            L4a:
                boolean r10 = r10.equals(r4)
                if (r10 == 0) goto L1a7
            L50:
                java.lang.String r9 = r9.getShortName()
                return r9
            L55:
                if (r10 == 0) goto L1a7
                int r0 = r10.hashCode()
                if (r0 == r8) goto L73
                if (r0 == r6) goto L6b
                if (r0 == r7) goto L63
                goto L1a7
            L63:
                boolean r10 = r10.equals(r3)
                if (r10 != 0) goto L79
                goto L1a7
            L6b:
                boolean r10 = r10.equals(r2)
                if (r10 != 0) goto L79
                goto L1a7
            L73:
                boolean r10 = r10.equals(r4)
                if (r10 == 0) goto L1a7
            L79:
                com.apple.android.music.mediaapi.models.internals.Attributes r9 = r9.getAttributes()
                if (r9 == 0) goto L1a7
                com.apple.android.music.mediaapi.models.internals.EditorialNotes r9 = r9.getEditorialNotes()
                if (r9 == 0) goto L1a7
                java.lang.String r9 = r9.getShort()
                return r9
            L8a:
                if (r10 == 0) goto L1a7
                int r0 = r10.hashCode()
                if (r0 == r8) goto Lac
                if (r0 == r7) goto La4
                r1 = 1384221068(0x5281898c, float:2.7817922E11)
                if (r0 == r1) goto L9b
                goto L1a7
            L9b:
                java.lang.String r0 = "Spotlight+Copy"
                boolean r10 = r10.equals(r0)
                if (r10 == 0) goto L1a7
                goto Lb4
            La4:
                boolean r10 = r10.equals(r3)
                if (r10 != 0) goto Lb4
                goto L1a7
            Lac:
                boolean r10 = r10.equals(r4)
                if (r10 != 0) goto Lb4
                goto L1a7
            Lb4:
                com.apple.android.music.mediaapi.models.internals.Attributes r9 = r9.getAttributes()
                if (r9 == 0) goto L1a7
                com.apple.android.music.mediaapi.models.internals.EditorialNotes r9 = r9.getEditorialNotes()
                if (r9 == 0) goto L1a7
                java.lang.String r9 = r9.getShort()
                return r9
            Lc5:
                boolean r10 = kotlin.jvm.internal.l.c(r10, r4)
                if (r10 == 0) goto L1a7
                boolean r10 = r9 instanceof com.apple.android.music.mediaapi.models.RadioStation
                if (r10 == 0) goto Ld3
                r10 = r9
                com.apple.android.music.mediaapi.models.RadioStation r10 = (com.apple.android.music.mediaapi.models.RadioStation) r10
                goto Ld4
            Ld3:
                r10 = r5
            Ld4:
                if (r10 == 0) goto L1a7
                boolean r10 = r10.isVideo()
                r0 = 1
                if (r10 != r0) goto L1a7
                com.apple.android.music.mediaapi.models.internals.Attributes r9 = r9.getAttributes()
                if (r9 == 0) goto L1a7
                com.apple.android.music.mediaapi.models.internals.EditorialNotes r9 = r9.getEditorialNotes()
                if (r9 == 0) goto L1a7
                java.lang.String r9 = r9.getShort()
                return r9
            Lee:
                if (r10 == 0) goto L1a7
                int r0 = r10.hashCode()
                if (r0 == r8) goto L10c
                if (r0 == r6) goto L104
                if (r0 == r7) goto Lfc
                goto L1a7
            Lfc:
                boolean r10 = r10.equals(r3)
                if (r10 != 0) goto L112
                goto L1a7
            L104:
                boolean r10 = r10.equals(r2)
                if (r10 != 0) goto L112
                goto L1a7
            L10c:
                boolean r10 = r10.equals(r4)
                if (r10 == 0) goto L1a7
            L112:
                com.apple.android.music.mediaapi.models.internals.Attributes r9 = r9.getAttributes()
                if (r9 == 0) goto L1a7
                com.apple.android.music.mediaapi.models.internals.EditorialNotes r9 = r9.getEditorialNotes()
                if (r9 == 0) goto L1a7
                java.lang.String r9 = r9.getShort()
                return r9
            L123:
                if (r10 == 0) goto L1a7
                int r0 = r10.hashCode()
                switch(r0) {
                    case -535407425: goto L147;
                    case -4463014: goto L140;
                    case 2228070: goto L136;
                    case 854434316: goto L12e;
                    default: goto L12c;
                }
            L12c:
                goto L1a7
            L12e:
                boolean r10 = r10.equals(r3)
                if (r10 != 0) goto L14d
                goto L1a7
            L136:
                java.lang.String r0 = "Grid"
                boolean r10 = r10.equals(r0)
                if (r10 != 0) goto L14d
                goto L1a7
            L140:
                boolean r10 = r10.equals(r2)
                if (r10 != 0) goto L14d
                goto L1a7
            L147:
                boolean r10 = r10.equals(r4)
                if (r10 == 0) goto L1a7
            L14d:
                com.apple.android.music.mediaapi.models.internals.Attributes r9 = r9.getAttributes()
                if (r9 == 0) goto L1a7
                com.apple.android.music.mediaapi.models.internals.EditorialNotes r9 = r9.getEditorialNotes()
                if (r9 == 0) goto L1a7
                java.lang.String r9 = r9.getShort()
                return r9
            L15e:
                boolean r0 = kotlin.jvm.internal.l.c(r10, r2)
                if (r0 != 0) goto L16a
                boolean r10 = kotlin.jvm.internal.l.c(r10, r4)
                if (r10 == 0) goto L1a7
            L16a:
                java.lang.String r9 = r9.getShortName()
                return r9
            L16f:
                if (r10 == 0) goto L1a7
                int r0 = r10.hashCode()
                switch(r0) {
                    case -535407425: goto L190;
                    case -4463014: goto L189;
                    case 854434316: goto L182;
                    case 1694602882: goto L179;
                    default: goto L178;
                }
            L178:
                goto L1a7
            L179:
                java.lang.String r0 = "Exclusive+Copy"
                boolean r10 = r10.equals(r0)
                if (r10 != 0) goto L196
                goto L1a7
            L182:
                boolean r10 = r10.equals(r3)
                if (r10 != 0) goto L196
                goto L1a7
            L189:
                boolean r10 = r10.equals(r2)
                if (r10 != 0) goto L196
                goto L1a7
            L190:
                boolean r10 = r10.equals(r4)
                if (r10 == 0) goto L1a7
            L196:
                com.apple.android.music.mediaapi.models.internals.Attributes r9 = r9.getAttributes()
                if (r9 == 0) goto L1a7
                com.apple.android.music.mediaapi.models.internals.EditorialNotes r9 = r9.getEditorialNotes()
                if (r9 == 0) goto L1a7
                java.lang.String r9 = r9.getShort()
                return r9
            L1a7:
                return r5
        }

        public static java.lang.String d(long r6) {
                r0 = 1000(0x3e8, float:1.401E-42)
                long r0 = (long) r0
                long r6 = r6 / r0
                r0 = 3600(0xe10, float:5.045E-42)
                long r0 = (long) r0
                long r2 = r6 / r0
                long r0 = r6 % r0
                r4 = 60
                long r4 = (long) r4
                long r0 = r0 / r4
                long r6 = r6 % r4
                r4 = 0
                int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r4 <= 0) goto L32
                java.lang.Long r2 = java.lang.Long.valueOf(r2)
                java.lang.Long r0 = java.lang.Long.valueOf(r0)
                java.lang.Long r6 = java.lang.Long.valueOf(r6)
                java.lang.Object[] r6 = new java.lang.Object[]{r2, r0, r6}
                r7 = 3
                java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r7)
                java.lang.String r7 = "%d:%02d:%02d"
                java.lang.String r6 = java.lang.String.format(r7, r6)
                return r6
            L32:
                java.lang.Long r0 = java.lang.Long.valueOf(r0)
                java.lang.Long r6 = java.lang.Long.valueOf(r6)
                java.lang.Object[] r6 = new java.lang.Object[]{r0, r6}
                r7 = 2
                java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r7)
                java.lang.String r7 = "%d:%02d"
                java.lang.String r6 = java.lang.String.format(r7, r6)
                return r6
        }

        public static float e(com.apple.android.music.mediaapi.models.MediaEntity r1, p089e.i r2, java.lang.Integer r3, java.lang.String r4) {
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r2, r0)
                if (r3 != 0) goto L8
                goto L58
            L8:
                int r3 = r3.intValue()
                r0 = 27
                if (r3 != r0) goto L58
                if (r4 == 0) goto L43
                int r3 = r4.hashCode()
                switch(r3) {
                    case -535407425: goto L35;
                    case -4463014: goto L2c;
                    case 2228070: goto L23;
                    case 854434316: goto L1a;
                    default: goto L19;
                }
            L19:
                goto L3e
            L1a:
                java.lang.String r3 = "Grid+ShortCopy"
                boolean r3 = r4.equals(r3)
                if (r3 != 0) goto L43
                goto L3e
            L23:
                java.lang.String r3 = "Grid"
                boolean r3 = r4.equals(r3)
                if (r3 != 0) goto L43
                goto L3e
            L2c:
                java.lang.String r3 = "Spotlight+ShortCopy"
                boolean r3 = r4.equals(r3)
                if (r3 != 0) goto L43
                goto L3e
            L35:
                java.lang.String r3 = "Default+Copy"
                boolean r3 = r4.equals(r3)
                if (r3 == 0) goto L3e
                goto L43
            L3e:
                float r1 = r1.getImageAspectRatio()
                return r1
            L43:
                android.util.TypedValue r1 = new android.util.TypedValue
                r1.<init>()
                android.content.res.Resources r2 = r2.getResources()
                r3 = 2131427434(0x7f0b006a, float:1.8476484E38)
                r4 = 1
                r2.getValue(r3, r1, r4)
                float r1 = r1.getFloat()
                return r1
            L58:
                float r1 = r1.getImageAspectRatio()
                return r1
        }

        public static java.lang.String f(com.apple.android.music.mediaapi.models.MediaEntity r2, p089e.i r3, java.lang.Integer r4, java.lang.String r5) {
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r3, r0)
                if (r4 != 0) goto L8
                goto L19
            L8:
                int r0 = r4.intValue()
                r1 = 6
                if (r0 != r1) goto L19
                java.lang.String r0 = "Default+Copy"
                boolean r5 = kotlin.jvm.internal.l.c(r5, r0)
                if (r5 == 0) goto L19
                goto L86
            L19:
                if (r4 != 0) goto L1c
                goto L23
            L1c:
                int r5 = r4.intValue()
                r0 = 4
                if (r5 == r0) goto L88
            L23:
                if (r4 != 0) goto L26
                goto L2e
            L26:
                int r5 = r4.intValue()
                r0 = 2
                if (r5 != r0) goto L2e
                goto L88
            L2e:
                if (r4 != 0) goto L31
                goto L4a
            L31:
                int r5 = r4.intValue()
                r0 = 9
                if (r5 != r0) goto L4a
                com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
                if (r2 == 0) goto L86
                com.apple.android.music.mediaapi.models.internals.EditorialNotes r2 = r2.getEditorialNotes()
                if (r2 == 0) goto L86
                java.lang.String r2 = r2.getShort()
                return r2
            L4a:
                if (r4 != 0) goto L4d
                goto L7b
            L4d:
                int r4 = r4.intValue()
                r5 = 33
                if (r4 != r5) goto L7b
                com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
                if (r2 == 0) goto L66
                java.lang.String r2 = r2.getEpisodeCount()
                if (r2 == 0) goto L66
                int r2 = java.lang.Integer.parseInt(r2)
                goto L67
            L66:
                r2 = -1
            L67:
                android.content.res.Resources r3 = r3.getResources()
                java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
                java.lang.Object[] r4 = new java.lang.Object[]{r4}
                r5 = 2131886124(0x7f12002c, float:1.9406818E38)
                java.lang.String r2 = r3.getQuantityString(r5, r2, r4)
                return r2
            L7b:
                com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
                if (r2 == 0) goto L86
                java.lang.String r2 = r2.getArtistName()
                return r2
            L86:
                r2 = 0
                return r2
            L88:
                java.lang.String r2 = r2.getSubtitle()
                return r2
        }

        public static boolean g(com.apple.android.music.mediaapi.models.MediaEntity r3) {
                r0 = 0
                r1 = 1
                if (r3 == 0) goto Lc
                boolean r2 = r3.isFavorite()
                if (r2 != r1) goto Lc
                r2 = r1
                goto Ld
            Lc:
                r2 = r0
            Ld:
                if (r3 == 0) goto L18
                int r3 = r3.getContentType()
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                goto L19
            L18:
                r3 = 0
            L19:
                boolean r3 = a(r3)
                if (r2 == 0) goto L22
                if (r3 == 0) goto L22
                return r1
            L22:
                return r0
        }

        public static boolean h(android.content.Context r1, java.lang.Integer r2) {
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.playback.preferences.MediaPlaybackPreferences r1 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
                boolean r1 = r1.isEnhancedAudioEnabled()
                if (r1 == 0) goto L29
                com.apple.android.music.model.AudioCapability r1 = com.apple.android.music.model.AudioCapability.DolbyAtmos
                boolean r1 = com.apple.android.music.util.AudioDeviceCapabilities.a(r2, r1)
                if (r1 != 0) goto L27
                com.apple.android.music.model.AudioCapability r1 = com.apple.android.music.model.AudioCapability.Lossless
                boolean r1 = com.apple.android.music.util.AudioDeviceCapabilities.a(r2, r1)
                if (r1 != 0) goto L27
                com.apple.android.music.model.AudioCapability r1 = com.apple.android.music.model.AudioCapability.HiResLossless
                boolean r1 = com.apple.android.music.util.AudioDeviceCapabilities.a(r2, r1)
                if (r1 == 0) goto L29
            L27:
                r1 = 1
                return r1
            L29:
                r1 = 0
                return r1
        }
    }

    public b(android.content.Context r1, boolean r2, boolean r3, java.lang.Boolean r4) {
            r0 = this;
            r0.<init>()
            r0.f38570a = r1
            r0.f38571b = r2
            r0.f38572c = r3
            r0.f38573d = r4
            android.content.res.Resources r2 = r1.getResources()
            android.content.res.Configuration r2 = r2.getConfiguration()
            android.os.LocaleList r2 = r2.getLocales()
            r2.f r3 = new r2.f
            r3 = 0
            java.util.Locale r2 = r2.get(r3)
            r3 = 1
            java.text.DateFormat r2 = java.text.DateFormat.getDateInstance(r3, r2)
            java.lang.String r3 = "getDateInstance(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            r0.f38574e = r2
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131034133(0x7f050015, float:1.7678775E38)
            boolean r1 = r1.getBoolean(r2)
            r0.f38575f = r1
            return
    }

    public static com.apple.android.music.mediaapi.models.internals.EditorialVideo g(com.apple.android.music.mediaapi.models.MediaEntity r1, boolean r2) {
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r1, r0)
            if (r2 == 0) goto Le
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r2 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_SQUARE
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r1 = r1.getEditorialVideo(r2)
            return r1
        Le:
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r2 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_TALL
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r1 = r1.getEditorialVideo(r2)
            return r1
    }

    public static com.apple.android.music.mediaapi.models.internals.Artwork i(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r0 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_TALL
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r0 = r0.getFallbackArt()
            r1 = 1
            com.apple.android.music.mediaapi.models.internals.Artwork r2 = r2.getEditorialArtwork(r0, r1)
            return r2
    }

    public static java.lang.String j(com.apple.android.music.mediaapi.models.MediaEntity r1, boolean r2) {
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 1
            if (r2 == 0) goto L13
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r2 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_SQUARE
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r2 = r2.getFallbackArt()
            java.lang.String r1 = r1.getEditorialArtworkBGColor(r2, r0)
            return r1
        L13:
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r2 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_TALL
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r2 = r2.getFallbackArt()
            java.lang.String r1 = r1.getEditorialArtworkBGColor(r2, r0)
            return r1
    }

    public static java.lang.String k(com.apple.android.music.mediaapi.models.MediaEntity r1, boolean r2) {
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 1
            if (r2 == 0) goto L13
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r2 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_SQUARE
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r2 = r2.getFallbackArt()
            java.lang.String r1 = r1.getEditorialArtworkImageUrl(r2, r0)
            return r1
        L13:
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r2 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_TALL
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r2 = r2.getFallbackArt()
            java.lang.String r1 = r1.getEditorialArtworkImageUrl(r2, r0)
            return r1
    }

    public static final boolean p(com.apple.android.music.model.CollectionItemView r4) {
            r0 = 1
            r1 = 0
            if (r4 == 0) goto Ld
            int r2 = r4.getLikeState()
            r3 = 2
            if (r2 != r3) goto Ld
            r2 = r0
            goto Le
        Ld:
            r2 = r1
        Le:
            if (r4 == 0) goto L19
            int r4 = r4.getContentType()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L1a
        L19:
            r4 = 0
        L1a:
            boolean r4 = com.apple.android.music.collection.mediaapi.controller.b.c.a(r4)
            if (r2 == 0) goto L23
            if (r4 == 0) goto L23
            return r0
        L23:
            return r1
    }

    public static void r(com.apple.android.music.mediaapi.models.MediaEntity r8, com.apple.android.music.model.ArtworkVariantType r9, androidx.lifecycle.MutableLiveData r10) {
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "artworkTokenFlavor"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "liveImageUrls"
            kotlin.jvm.internal.l.g(r10, r0)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r8.getLibraryAttributes()
            r1 = 0
            if (r0 == 0) goto L23
            java.util.Map r0 = r0.getAllArtworkTokens()
            if (r0 == 0) goto L23
            java.lang.Object r0 = r0.get(r9)
            java.lang.String r0 = (java.lang.String) r0
            goto L24
        L23:
            r0 = r1
        L24:
            if (r0 == 0) goto L45
            int r0 = r0.length()
            if (r0 != 0) goto L2d
            goto L45
        L2d:
            com.apple.android.music.model.CollectionItemView r3 = r8.toCollectionItemView(r1)
            if (r3 != 0) goto L34
            goto L45
        L34:
            com.apple.android.music.model.extensions.DelegatingCollectionItemView r2 = new com.apple.android.music.model.extensions.DelegatingCollectionItemView
            r7 = 0
            r5 = 0
            r6 = 4
            r4 = r10
            r2.<init>(r3, r4, r5, r6, r7)
            r9.toString()
            com.apple.android.music.common.N r8 = com.apple.android.music.common.N.INSTANCE
            r8.x(r2, r9)
        L45:
            return
    }

    public static com.apple.android.music.collection.mediaapi.controller.b.C0463b t(com.apple.android.music.mediaapi.models.MediaEntity r8) {
            boolean r0 = p200j8.w.c()
            r1 = 0
            if (r0 != 0) goto L9
            goto L7e
        L9:
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r8, r0)
            la.d0 r0 = p242la.C5329d0.f63910a
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = p242la.C5335f0.s(r8, r0)
            if (r0 == 0) goto L1d
            java.lang.Object r0 = p042bi.n.S(r0)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            goto L1e
        L1d:
            r0 = r1
        L1e:
            boolean r2 = r0 instanceof com.apple.android.music.mediaapi.models.Concert
            if (r2 == 0) goto L29
            boolean r0 = Hj.d.c(r0)
            if (r0 == 0) goto L29
            goto L7e
        L29:
            java.util.Map r8 = r8.getViews()
            if (r8 == 0) goto L3e
            java.lang.String r0 = "canvas"
            java.lang.Object r8 = r8.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r8 = (com.apple.android.music.mediaapi.models.internals.Relationship) r8
            if (r8 == 0) goto L3e
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r8.getEntities()
            goto L3f
        L3e:
            r8 = r1
        L3f:
            java.lang.String r0 = "contents"
            r2 = 0
            if (r8 == 0) goto L7b
            int r3 = r8.length
            r4 = r2
        L46:
            if (r4 >= r3) goto L62
            r5 = r8[r4]
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r5.getAttributes()
            if (r6 == 0) goto L55
            java.lang.String r6 = r6.getKind()
            goto L56
        L55:
            r6 = r1
        L56:
            java.lang.String r7 = "ALL_UPCOMING_CONCERTS"
            boolean r6 = kotlin.jvm.internal.l.c(r6, r7)
            if (r6 == 0) goto L5f
            goto L63
        L5f:
            int r4 = r4 + 1
            goto L46
        L62:
            r5 = r1
        L63:
            if (r5 == 0) goto L7b
            java.util.Map r3 = r5.getRelationships()
            if (r3 == 0) goto L7b
            java.lang.Object r3 = r3.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r3 = (com.apple.android.music.mediaapi.models.internals.Relationship) r3
            if (r3 == 0) goto L7b
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r3.getEntities()
            if (r3 == 0) goto L7b
            int r3 = r3.length
            goto L7c
        L7b:
            r3 = r2
        L7c:
            if (r3 > 0) goto L7f
        L7e:
            return r1
        L7f:
            if (r8 == 0) goto Lb5
            int r3 = r8.length
            r4 = r2
        L83:
            if (r4 >= r3) goto L9f
            r5 = r8[r4]
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r5.getAttributes()
            if (r6 == 0) goto L92
            java.lang.String r6 = r6.getKind()
            goto L93
        L92:
            r6 = r1
        L93:
            java.lang.String r7 = "nearby-upcoming-concerts"
            boolean r6 = kotlin.jvm.internal.l.c(r6, r7)
            if (r6 == 0) goto L9c
            goto La0
        L9c:
            int r4 = r4 + 1
            goto L83
        L9f:
            r5 = r1
        La0:
            if (r5 == 0) goto Lb5
            java.util.Map r8 = r5.getRelationships()
            if (r8 == 0) goto Lb5
            java.lang.Object r8 = r8.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r8 = (com.apple.android.music.mediaapi.models.internals.Relationship) r8
            if (r8 == 0) goto Lb5
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r8.getEntities()
            goto Lb6
        Lb5:
            r8 = r1
        Lb6:
            java.lang.String r0 = p202ja.r.c()
            if (r8 == 0) goto Lbe
            int r3 = r8.length
            goto Lbf
        Lbe:
            r3 = r2
        Lbf:
            if (r8 == 0) goto Lc8
            java.lang.Object r8 = p042bi.n.S(r8)
            com.apple.android.music.mediaapi.models.MediaEntity r8 = (com.apple.android.music.mediaapi.models.MediaEntity) r8
            goto Lc9
        Lc8:
            r8 = r1
        Lc9:
            boolean r4 = r8 instanceof com.apple.android.music.mediaapi.models.Concert
            if (r4 == 0) goto Ld0
            com.apple.android.music.mediaapi.models.Concert r8 = (com.apple.android.music.mediaapi.models.Concert) r8
            goto Ld1
        Ld0:
            r8 = r1
        Ld1:
            int r4 = r0.length()
            if (r4 != 0) goto Ld8
            r2 = 1
        Ld8:
            if (r2 == 0) goto Ldb
            goto Ldc
        Ldb:
            r1 = r0
        Ldc:
            com.apple.android.music.collection.mediaapi.controller.b$b r0 = new com.apple.android.music.collection.mediaapi.controller.b$b
            r0.<init>(r3, r8, r1)
            return r0
    }

    public final p258m7.f a(com.apple.android.music.mediaapi.models.MediaEntity r7, boolean r8) {
            r6 = this;
            r0 = 1
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r1 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_TALL
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r2 = r7.getEditorialVideo(r1)
            r3 = 0
            if (r8 == 0) goto L35
            r4 = 0
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r4 = g(r7, r4)
            boolean r5 = r6.q()
            if (r5 == 0) goto L26
            if (r4 == 0) goto L1d
            com.apple.android.music.mediaapi.models.internals.Gradient r4 = r4.getPreviewFrameArtworkGradient()
            if (r4 != 0) goto L2e
        L1d:
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r1 = r1.getFallbackArt()
            com.apple.android.music.mediaapi.models.internals.Gradient r4 = r7.getEditorialArtworkGradient(r1, r0)
            goto L2e
        L26:
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r1 = r1.getFallbackArt()
            com.apple.android.music.mediaapi.models.internals.Gradient r4 = r7.getEditorialArtworkGradient(r1, r0)
        L2e:
            if (r4 == 0) goto L35
            java.lang.String r1 = r4.getColor()
            goto L36
        L35:
            r1 = r3
        L36:
            r0 = r0 ^ r8
            if (r1 == 0) goto L3b
            goto L125
        L3b:
            com.apple.android.music.model.CollectionItemView r1 = r7.toCollectionItemView(r3)
            if (r1 == 0) goto L46
            com.apple.android.music.model.ArtworkVariantsInfo r4 = r1.getArtworkVariantsInfo()
            goto L47
        L46:
            r4 = r3
        L47:
            if (r4 == 0) goto Ldf
            com.apple.android.music.model.ArtworkVariants r4 = r4.getArtworkContentMap()
            if (r4 == 0) goto Ldf
            boolean r5 = r6.q()
            if (r5 == 0) goto Lad
            if (r8 != 0) goto L82
            com.apple.android.music.model.ArtworkVariant r8 = r4.getMotionSquare()
            if (r8 == 0) goto L69
            com.apple.android.music.model.JoeColor r8 = r8.getJoeColor()
            if (r8 == 0) goto L69
            java.lang.String r8 = r8.getBgColor()
            if (r8 != 0) goto Ldc
        L69:
            com.apple.android.music.model.ArtworkVariant r8 = r4.getStaticSquare()
            if (r8 == 0) goto L7a
            com.apple.android.music.model.JoeColor r8 = r8.getJoeColor()
            if (r8 == 0) goto L7a
            java.lang.String r8 = r8.getBgColor()
            goto L7b
        L7a:
            r8 = r3
        L7b:
            if (r8 != 0) goto Ldc
            java.lang.String r8 = r1.getArtworkBGColor()
            goto Ldc
        L82:
            com.apple.android.music.model.ArtworkVariant r8 = r4.getMotion3x4()
            if (r8 == 0) goto L94
            com.apple.android.music.model.JoeColor r8 = r8.getJoeColor()
            if (r8 == 0) goto L94
            java.lang.String r8 = r8.getBgColor()
            if (r8 != 0) goto Ldc
        L94:
            com.apple.android.music.model.ArtworkVariant r8 = r4.getStatic3x4()
            if (r8 == 0) goto La5
            com.apple.android.music.model.JoeColor r8 = r8.getJoeColor()
            if (r8 == 0) goto La5
            java.lang.String r8 = r8.getBgColor()
            goto La6
        La5:
            r8 = r3
        La6:
            if (r8 != 0) goto Ldc
            java.lang.String r8 = r1.getArtworkBGColor()
            goto Ldc
        Lad:
            if (r8 != 0) goto Lc6
            com.apple.android.music.model.ArtworkVariant r8 = r4.getStaticSquare()
            if (r8 == 0) goto Lc1
            com.apple.android.music.model.JoeColor r8 = r8.getJoeColor()
            if (r8 == 0) goto Lc1
            java.lang.String r8 = r8.getBgColor()
            if (r8 != 0) goto Ldc
        Lc1:
            java.lang.String r8 = r1.getArtworkBGColor()
            goto Ldc
        Lc6:
            com.apple.android.music.model.ArtworkVariant r8 = r4.getStatic3x4()
            if (r8 == 0) goto Ld8
            com.apple.android.music.model.JoeColor r8 = r8.getJoeColor()
            if (r8 == 0) goto Ld8
            java.lang.String r8 = r8.getBgColor()
            if (r8 != 0) goto Ldc
        Ld8:
            java.lang.String r8 = r1.getArtworkBGColor()
        Ldc:
            if (r8 == 0) goto Ldf
            goto Le0
        Ldf:
            r8 = r3
        Le0:
            if (r8 != 0) goto L124
            if (r1 == 0) goto Lf8
            com.apple.android.music.model.CoverArtworkRecipe r8 = r1.getCoverArtworkRecipe()
            if (r8 == 0) goto Lf8
            com.apple.android.music.model.ColorInfo r8 = r8.getColorInfo()
            if (r8 == 0) goto Lf8
            java.lang.String r8 = r8.getColor4()
            if (r8 == 0) goto Lf8
            r1 = r8
            goto Lf9
        Lf8:
            r1 = r3
        Lf9:
            if (r1 != 0) goto L125
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r8 = g(r7, r0)
            boolean r1 = r6.q()
            if (r1 == 0) goto L119
            if (r8 == 0) goto L10d
            java.lang.String r8 = r8.getPreviewFrameArtworkBGColor()
            if (r8 != 0) goto L124
        L10d:
            java.lang.String r8 = j(r7, r0)
            if (r8 != 0) goto L124
            java.lang.String r7 = r7.getArtworkBGColor()
        L117:
            r1 = r7
            goto L125
        L119:
            java.lang.String r8 = j(r7, r0)
            if (r8 != 0) goto L124
            java.lang.String r7 = r7.getArtworkBGColor()
            goto L117
        L124:
            r1 = r8
        L125:
            int r7 = p258m7.f.f65148k
            if (r2 == 0) goto L12d
            com.apple.android.music.mediaapi.models.internals.Artwork r3 = r2.getPreviewFrame()
        L12d:
            android.content.Context r6 = r6.f38570a
            m7.f r6 = m7.f.a.c(r6, r1, r3)
            return r6
    }

    public final java.lang.String b(com.apple.android.music.mediaapi.models.Album r5) {
            r4 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r5.getAttributes()
            r1 = 0
            if (r0 == 0) goto L15
            java.lang.String[] r0 = r0.getGenreNames()
            if (r0 == 0) goto L15
            r2 = 0
            java.lang.Object r0 = p042bi.n.W(r2, r0)
            java.lang.String r0 = (java.lang.String) r0
            goto L16
        L15:
            r0 = r1
        L16:
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r5.getAttributes()
            if (r5 == 0) goto L21
            java.util.Date r5 = r5.getReleaseDate()
            goto L22
        L21:
            r5 = r1
        L22:
            java.util.Calendar r2 = java.util.Calendar.getInstance()
            java.util.Date r2 = r2.getTime()
            android.content.Context r4 = r4.f38570a
            r3 = 1
            if (r5 == 0) goto L41
            boolean r2 = r5.after(r2)
            if (r2 != r3) goto L41
            android.content.res.Resources r4 = r4.getResources()
            r5 = 2132020101(0x7f140b85, float:1.9678556E38)
            java.lang.String r4 = r4.getString(r5)
            return r4
        L41:
            if (r0 == 0) goto L6c
            boolean r2 = Gj.A.Q(r0)
            if (r2 == 0) goto L4a
            goto L6c
        L4a:
            if (r5 == 0) goto L6b
            android.content.res.Resources r4 = r4.getResources()
            java.util.Calendar r1 = java.util.Calendar.getInstance()
            r1.setTime(r5)
            int r5 = r1.get(r3)
            java.lang.String r5 = java.lang.String.valueOf(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r0, r5}
            r0 = 2132018001(0x7f140351, float:1.9674296E38)
            java.lang.String r4 = r4.getString(r0, r5)
            return r4
        L6b:
            return r0
        L6c:
            if (r5 == 0) goto L7e
            java.util.Calendar r4 = java.util.Calendar.getInstance()
            r4.setTime(r5)
            int r4 = r4.get(r3)
            java.lang.String r4 = java.lang.String.valueOf(r4)
            return r4
        L7e:
            return r1
    }

    public final java.lang.String c(int r9, long r10) {
            r8 = this;
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 > 0) goto L9
            java.lang.String r8 = ""
            return r8
        L9:
            android.content.Context r8 = r8.f38570a
            android.content.res.Resources r8 = r8.getResources()
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r3 = r2.toHours(r10)
            long r10 = r2.toMinutes(r10)
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.HOURS
            long r5 = r2.toMinutes(r3)
            long r10 = r10 - r5
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            r5 = 2132017998(0x7f14034e, float:1.967429E38)
            r6 = 2131886099(0x7f120013, float:1.9406767E38)
            r7 = 2131886128(0x7f120030, float:1.9406826E38)
            if (r2 <= 0) goto L8e
            int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            r1 = 2131886098(0x7f120012, float:1.9406765E38)
            if (r0 <= 0) goto L69
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r9 = r8.getQuantityString(r7, r9, r0)
            int r0 = (int) r3
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r0 = r8.getQuantityString(r1, r0, r2)
            int r10 = (int) r10
            java.lang.Integer r11 = java.lang.Integer.valueOf(r10)
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            java.lang.String r10 = r8.getQuantityString(r6, r10, r11)
            java.lang.Object[] r9 = new java.lang.Object[]{r9, r0, r10}
            r10 = 2132017999(0x7f14034f, float:1.9674292E38)
            java.lang.String r8 = r8.getString(r10, r9)
            kotlin.jvm.internal.l.d(r8)
            return r8
        L69:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            java.lang.String r9 = r8.getQuantityString(r7, r9, r10)
            int r10 = (int) r3
            java.lang.Integer r11 = java.lang.Integer.valueOf(r10)
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            java.lang.String r10 = r8.getQuantityString(r1, r10, r11)
            java.lang.Object[] r9 = new java.lang.Object[]{r9, r10}
            java.lang.String r8 = r8.getString(r5, r9)
            kotlin.jvm.internal.l.d(r8)
            return r8
        L8e:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r9 = r8.getQuantityString(r7, r9, r0)
            int r10 = (int) r10
            java.lang.Integer r11 = java.lang.Integer.valueOf(r10)
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            java.lang.String r10 = r8.getQuantityString(r6, r10, r11)
            java.lang.Object[] r9 = new java.lang.Object[]{r9, r10}
            java.lang.String r8 = r8.getString(r5, r9)
            kotlin.jvm.internal.l.d(r8)
            return r8
    }

    public final com.apple.android.music.model.ArtworkVariantType d(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r1 = this;
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r2.getLibraryAttributes()
            if (r2 == 0) goto L10
            java.util.Map r2 = r2.getAllArtworkTokens()
            goto L11
        L10:
            r2 = 0
        L11:
            if (r2 == 0) goto L53
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L1a
            goto L53
        L1a:
            boolean r1 = r1.q()
            if (r1 == 0) goto L47
            com.apple.android.music.model.ArtworkVariantType r1 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT_MOTION
            java.lang.Object r0 = r2.get(r1)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            if (r0 == 0) goto L32
            int r0 = r0.length()
            if (r0 != 0) goto L31
            goto L32
        L31:
            return r1
        L32:
            com.apple.android.music.model.ArtworkVariantType r1 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT
            java.lang.Object r2 = r2.get(r1)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            if (r2 == 0) goto L44
            int r2 = r2.length()
            if (r2 != 0) goto L43
            goto L44
        L43:
            return r1
        L44:
            com.apple.android.music.model.ArtworkVariantType r1 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            return r1
        L47:
            com.apple.android.music.model.ArtworkVariantType r1 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT
            java.lang.Object r2 = r2.get(r1)
            if (r2 == 0) goto L50
            return r1
        L50:
            com.apple.android.music.model.ArtworkVariantType r1 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            return r1
        L53:
            com.apple.android.music.model.ArtworkVariantType r1 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            return r1
    }

    public final java.lang.String e(com.apple.android.music.mediaapi.models.MediaEntity r7, com.apple.android.music.model.ArtworkVariantType r8, com.apple.android.music.mediaapi.models.internals.EditorialVideo r9, boolean r10) {
            r6 = this;
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "artworkTokenFlavor"
            kotlin.jvm.internal.l.g(r8, r0)
            boolean r0 = r7 instanceof com.apple.android.music.mediaapi.models.LibraryAlbum
            r1 = 0
            if (r0 != 0) goto L13
            boolean r0 = r7 instanceof com.apple.android.music.mediaapi.models.LibraryPlaylist
            if (r0 == 0) goto L6d
        L13:
            java.lang.Long r0 = r7.getPersistentId()
            if (r0 == 0) goto L1e
            long r2 = r0.longValue()
            goto L20
        L1e:
            r2 = 0
        L20:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r7.getLibraryAttributes()
            if (r0 == 0) goto L86
            java.util.Map r0 = r0.getAllArtworkTokens()
            if (r0 != 0) goto L2d
            goto L86
        L2d:
            java.lang.Object r4 = r0.get(r8)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L4d
            int r5 = r4.length()
            if (r5 != 0) goto L3c
            goto L4d
        L3c:
            java.lang.String r4 = com.apple.android.music.common.N.q(r2, r4, r8)
            if (r4 == 0) goto L49
            i7.j r5 = p179i7.j.INSTANCE
            java.lang.String r4 = r5.q(r4)
            goto L4a
        L49:
            r4 = r1
        L4a:
            if (r4 == 0) goto L4d
            return r4
        L4d:
            com.apple.android.music.model.ArtworkVariantType r4 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            if (r8 == r4) goto L6d
            java.lang.Object r8 = r0.get(r4)
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto L6d
            int r0 = r8.length()
            if (r0 != 0) goto L60
            goto L6d
        L60:
            java.lang.String r6 = com.apple.android.music.common.N.q(r2, r8, r4)
            if (r6 == 0) goto L86
            i7.j r7 = p179i7.j.INSTANCE
            java.lang.String r6 = r7.q(r6)
            return r6
        L6d:
            boolean r6 = r6.q()
            if (r6 == 0) goto L81
            if (r9 == 0) goto L79
            java.lang.String r1 = r9.getPreviewFrameImageUrl()
        L79:
            java.lang.String r6 = k(r7, r10)
            if (r1 != 0) goto L80
            return r6
        L80:
            return r1
        L81:
            java.lang.String r6 = k(r7, r10)
            return r6
        L86:
            return r1
    }

    public final java.lang.String f(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r1 = this;
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2 instanceof com.apple.android.music.mediaapi.models.LibraryAlbum
            if (r0 != 0) goto Le
            boolean r0 = r2 instanceof com.apple.android.music.mediaapi.models.LibraryPlaylist
            if (r0 != 0) goto Le
            goto L67
        Le:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r2.getLibraryAttributes()
            if (r0 == 0) goto L67
            java.util.Map r0 = r0.getAllArtworkTokens()
            if (r0 != 0) goto L1b
            goto L67
        L1b:
            boolean r2 = r1.o(r2)
            boolean r1 = r1.q()
            if (r2 == 0) goto L3a
            if (r1 == 0) goto L3a
            com.apple.android.music.model.ArtworkVariantType r1 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT_MOTION
            java.lang.Object r1 = r0.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L39
            com.apple.android.music.model.ArtworkVariantType r1 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT
            java.lang.Object r1 = r0.get(r1)
            java.lang.String r1 = (java.lang.String) r1
        L39:
            return r1
        L3a:
            if (r2 == 0) goto L47
            if (r1 != 0) goto L47
            com.apple.android.music.model.ArtworkVariantType r1 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT
            java.lang.Object r1 = r0.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            return r1
        L47:
            if (r2 != 0) goto L5e
            if (r1 == 0) goto L5e
            com.apple.android.music.model.ArtworkVariantType r1 = com.apple.android.music.model.ArtworkVariantType.MOTION
            java.lang.Object r1 = r0.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L5d
            com.apple.android.music.model.ArtworkVariantType r1 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            java.lang.Object r1 = r0.get(r1)
            java.lang.String r1 = (java.lang.String) r1
        L5d:
            return r1
        L5e:
            com.apple.android.music.model.ArtworkVariantType r1 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            java.lang.Object r1 = r0.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            return r1
        L67:
            r1 = 0
            return r1
    }

    public final com.apple.android.music.model.ArtworkVariantType h(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r1 = this;
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r2.getLibraryAttributes()
            if (r2 == 0) goto L10
            java.util.Map r2 = r2.getAllArtworkTokens()
            goto L11
        L10:
            r2 = 0
        L11:
            boolean r1 = r1.q()
            if (r1 == 0) goto L23
            if (r2 == 0) goto L23
            com.apple.android.music.model.ArtworkVariantType r1 = com.apple.android.music.model.ArtworkVariantType.MOTION
            boolean r2 = r2.containsKey(r1)
            r0 = 1
            if (r2 != r0) goto L23
            return r1
        L23:
            com.apple.android.music.model.ArtworkVariantType r1 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            return r1
    }

    public final int l(com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.mediaapi.models.internals.EditorialVideo r3, com.apple.android.music.mediaapi.models.internals.Artwork r4, java.lang.String r5, java.lang.String r6, boolean r7) {
            r1 = this;
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r2, r0)
            mb.a r0 = p080dc.d.a()
            android.content.Context r1 = r1.f38570a
            boolean r1 = r0.g(r1)
            if (r1 != 0) goto L12
            goto L44
        L12:
            if (r3 != 0) goto L33
            if (r4 == 0) goto L29
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r2.getAttributes()
            if (r1 == 0) goto L21
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = r1.getArtwork()
            goto L22
        L21:
            r1 = 0
        L22:
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L29
            goto L33
        L29:
            q8.W2 r1 = new q8.W2
            r1.<init>()
            int r1 = r1.b(r2)
            return r1
        L33:
            if (r5 == 0) goto L3b
            int r1 = r5.length()
            if (r1 != 0) goto L44
        L3b:
            if (r6 == 0) goto L46
            int r1 = r6.length()
            if (r1 != 0) goto L44
            goto L46
        L44:
            r1 = 0
            return r1
        L46:
            q8.W2 r1 = new q8.W2
            r1.<init>()
            int r1 = p338q8.W2.O(r2, r7)
            return r1
    }

    public final boolean m(com.apple.android.music.mediaapi.models.MediaEntity r12) {
            r11 = this;
            boolean r0 = r11.q()
            r1 = 0
            r3 = 0
            r4 = 2131034133(0x7f050015, float:1.7678775E38)
            android.content.Context r11 = r11.f38570a
            r5 = 1
            r6 = 0
            if (r0 == 0) goto L70
            android.content.res.Resources r0 = r11.getResources()
            boolean r0 = r0.getBoolean(r4)
            if (r0 == 0) goto L1c
        L1a:
            r0 = r6
            goto L6c
        L1c:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r12.getLibraryAttributes()
            if (r0 == 0) goto L27
            java.util.Map r0 = r0.getAllArtworkTokens()
            goto L28
        L27:
            r0 = r3
        L28:
            if (r0 == 0) goto L1a
            com.apple.android.music.model.ArtworkVariantType r7 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT_MOTION
            java.lang.Object r8 = r0.get(r7)
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto L1a
            int r8 = r8.length()
            if (r8 <= 0) goto L1a
            java.lang.Object r0 = r0.get(r7)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Long r8 = r12.getPersistentId()
            if (r8 == 0) goto L4b
            long r8 = r8.longValue()
            goto L4c
        L4b:
            r8 = r1
        L4c:
            int r10 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r10 != 0) goto L51
            goto L1a
        L51:
            java.lang.String r0 = com.apple.android.music.common.N.q(r8, r0, r7)
            if (r0 == 0) goto L5e
            i7.j r7 = p179i7.j.INSTANCE
            java.lang.String r0 = r7.q(r0)
            goto L5f
        L5e:
            r0 = r3
        L5f:
            if (r0 == 0) goto L6a
            int r0 = r0.length()
            if (r0 != 0) goto L68
            goto L6a
        L68:
            r0 = r6
            goto L6b
        L6a:
            r0 = r5
        L6b:
            r0 = r0 ^ r5
        L6c:
            if (r0 == 0) goto L70
            r0 = r5
            goto L71
        L70:
            r0 = r6
        L71:
            android.content.res.Resources r11 = r11.getResources()
            boolean r11 = r11.getBoolean(r4)
            if (r11 == 0) goto L7d
        L7b:
            r11 = r6
            goto Lcb
        L7d:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r12.getLibraryAttributes()
            if (r11 == 0) goto L88
            java.util.Map r11 = r11.getAllArtworkTokens()
            goto L89
        L88:
            r11 = r3
        L89:
            if (r11 == 0) goto L7b
            com.apple.android.music.model.ArtworkVariantType r4 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT
            java.lang.Object r7 = r11.get(r4)
            java.lang.String r7 = (java.lang.String) r7
            if (r7 == 0) goto L7b
            int r7 = r7.length()
            if (r7 <= 0) goto L7b
            java.lang.Object r11 = r11.get(r4)
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Long r12 = r12.getPersistentId()
            if (r12 == 0) goto Lac
            long r7 = r12.longValue()
            goto Lad
        Lac:
            r7 = r1
        Lad:
            int r12 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r12 != 0) goto Lb2
            goto L7b
        Lb2:
            java.lang.String r11 = com.apple.android.music.common.N.q(r7, r11, r4)
            if (r11 == 0) goto Lbe
            i7.j r12 = p179i7.j.INSTANCE
            java.lang.String r3 = r12.q(r11)
        Lbe:
            if (r3 == 0) goto Lc9
            int r11 = r3.length()
            if (r11 != 0) goto Lc7
            goto Lc9
        Lc7:
            r11 = r6
            goto Lca
        Lc9:
            r11 = r5
        Lca:
            r11 = r11 ^ r5
        Lcb:
            if (r0 != 0) goto Ld1
            if (r11 == 0) goto Ld0
            goto Ld1
        Ld0:
            return r6
        Ld1:
            return r5
    }

    public final boolean n(com.apple.android.music.mediaapi.models.MediaEntity r5) {
            r4 = this;
            boolean r0 = r4.q()
            r1 = 1
            r2 = 2131034133(0x7f050015, float:1.7678775E38)
            android.content.Context r4 = r4.f38570a
            r3 = 0
            if (r0 == 0) goto L23
            android.content.res.Resources r0 = r4.getResources()
            boolean r0 = r0.getBoolean(r2)
            if (r0 == 0) goto L19
            r0 = r3
            goto L1f
        L19:
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r0 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_TALL
            boolean r0 = r5.hasEditorialVideo(r0)
        L1f:
            if (r0 == 0) goto L23
            r0 = r1
            goto L24
        L23:
            r0 = r3
        L24:
            android.content.res.Resources r4 = r4.getResources()
            boolean r4 = r4.getBoolean(r2)
            if (r4 == 0) goto L30
            r4 = r3
            goto L3a
        L30:
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r4 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_TALL
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r4 = r4.getFallbackArt()
            boolean r4 = r5.hasEditorialArtwork(r4)
        L3a:
            if (r0 != 0) goto L40
            if (r4 == 0) goto L3f
            goto L40
        L3f:
            return r3
        L40:
            return r1
    }

    public final boolean o(com.apple.android.music.mediaapi.models.MediaEntity r5) {
            r4 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r5.getLibraryAttributes()
            if (r0 == 0) goto L10
            java.util.Map r0 = r0.getAllArtworkTokens()
            goto L11
        L10:
            r0 = 0
        L11:
            java.util.Objects.toString(r0)
            boolean r0 = r4.f38571b
            r1 = 0
            if (r0 != 0) goto L67
            boolean r0 = r4.f38572c
            if (r0 == 0) goto L1e
            goto L67
        L1e:
            boolean r0 = r5 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r0 == 0) goto L2c
            r2 = r5
            com.apple.android.music.mediaapi.models.Playlist r2 = (com.apple.android.music.mediaapi.models.Playlist) r2
            boolean r2 = r2.isFavoritePlaylist()
            if (r2 == 0) goto L2c
            return r1
        L2c:
            android.content.Context r2 = r4.f38570a
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131034133(0x7f050015, float:1.7678775E38)
            boolean r2 = r2.getBoolean(r3)
            if (r2 == 0) goto L3c
            return r1
        L3c:
            if (r0 == 0) goto L54
            boolean r0 = r5.isUserCreatedPlaylist()
            if (r0 == 0) goto L54
            boolean r0 = r4.m(r5)
            if (r0 != 0) goto L52
            boolean r4 = r4.n(r5)
            if (r4 == 0) goto L51
            goto L52
        L51:
            return r1
        L52:
            r4 = 1
            return r4
        L54:
            boolean r0 = r5 instanceof com.apple.android.music.mediaapi.models.LibraryPlaylist
            if (r0 != 0) goto L62
            boolean r0 = r5 instanceof com.apple.android.music.mediaapi.models.LibraryAlbum
            if (r0 == 0) goto L5d
            goto L62
        L5d:
            boolean r4 = r4.n(r5)
            return r4
        L62:
            boolean r4 = r4.m(r5)
            return r4
        L67:
            return r1
    }

    public final boolean q() {
            r1 = this;
            boolean r0 = p202ja.C5143u0.c()
            if (r0 == 0) goto L14
            mb.a r0 = p080dc.d.a()
            android.content.Context r1 = r1.f38570a
            boolean r1 = r0.g(r1)
            if (r1 == 0) goto L14
            r1 = 1
            return r1
        L14:
            r1 = 0
            return r1
    }

    public final com.apple.android.music.collection.mediaapi.controller.b.a s(com.apple.android.music.mediaapi.models.MediaEntity r8) {
            r7 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r8, r0)
            boolean r0 = r7.q()
            boolean r7 = r7.f38575f
            r1 = 0
            if (r0 == 0) goto L20
            if (r7 == 0) goto L13
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r0 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.MOTION_ARTIST_WIDE_16X9
            goto L15
        L13:
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r0 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.MOTION_ARTIST_SQUARE_1X1
        L15:
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r0 = r8.getEditorialVideo(r0)
            if (r0 == 0) goto L20
            com.apple.android.music.mediaapi.models.internals.Artwork r0 = r0.getPreviewFrame()
            goto L21
        L20:
            r0 = r1
        L21:
            r2 = 1
            if (r0 == 0) goto L2a
            com.apple.android.music.collection.mediaapi.controller.b$a r7 = new com.apple.android.music.collection.mediaapi.controller.b$a
            r7.<init>(r0, r2, r1)
            return r7
        L2a:
            if (r7 == 0) goto L2f
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r7 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.CENTERED_FULLSCREEN
            goto L31
        L2f:
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r7 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.VIP_SQUARE
        L31:
            r0 = 0
            r3 = 2
            com.apple.android.music.mediaapi.models.internals.Artwork r7 = com.apple.android.music.mediaapi.models.MediaEntity.getEditorialArtwork$default(r8, r7, r0, r3, r1)
            if (r7 == 0) goto L3f
            com.apple.android.music.collection.mediaapi.controller.b$a r8 = new com.apple.android.music.collection.mediaapi.controller.b$a
            r8.<init>(r7, r2, r1)
            return r8
        L3f:
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r8.getAttributes()
            if (r7 == 0) goto L77
            com.apple.android.music.mediaapi.models.internals.Artwork r7 = r7.getHero()
            if (r7 != 0) goto L4c
            goto L77
        L4c:
            java.lang.String[] r8 = r7.getRecommendedCropCodes()
            if (r8 == 0) goto L68
            int r3 = r8.length
            r4 = r0
        L54:
            if (r4 >= r3) goto L68
            r5 = r8[r4]
            j7.a r6 = p199j7.a.f60236vc
            java.lang.String r6 = r6.a()
            boolean r5 = Gj.w.y(r5, r6, r2)
            if (r5 == 0) goto L65
            goto L69
        L65:
            int r4 = r4 + 1
            goto L54
        L68:
            r2 = r0
        L69:
            com.apple.android.music.collection.mediaapi.controller.b$a r8 = new com.apple.android.music.collection.mediaapi.controller.b$a
            if (r2 == 0) goto L73
            j7.a r0 = p199j7.a.f60236vc
            java.lang.String r1 = r0.a()
        L73:
            r8.<init>(r7, r2, r1)
            return r8
        L77:
            return r1
    }
}
