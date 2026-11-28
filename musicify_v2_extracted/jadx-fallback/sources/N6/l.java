package N6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.query.params.SVSortDescriptor f13206a;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<N6.l.a> {
        private static final /* synthetic */ N6.l.a[] $VALUES = null;
        public static final N6.l.a BY_ALBUM_NAME = null;
        public static final N6.l.a BY_ARTIST_NAME = null;
        public static final N6.l.a BY_DATE_ADDED = null;
        public static final N6.l.a BY_DATE_MODIFIED = null;
        public static final N6.l.a BY_DATE_PLAYED = null;
        public static final N6.l.a BY_DATE_RELEASED = null;
        public static final N6.l.a BY_ENTITY_FILTER = null;
        public static final N6.l.a BY_ENTITY_LIKE_DATE = null;
        public static final N6.l.a BY_EXPECTED_RELEASE_DATE = null;
        public static final N6.l.a BY_FOLDERS_FIRST = null;
        public static final N6.l.a BY_PIN_POSITION = null;
        public static final N6.l.a BY_PLAYBACK_INFO = null;
        public static final N6.l.a BY_RECENTLY_ADDED = null;
        public static final N6.l.a BY_RECENTLY_DOWNLOADED = null;
        public static final N6.l.a BY_TITLE = null;
        public static final N6.l.a BY_TITLE_ONLY = null;
        public static final N6.l.a NONE = null;
        private static N6.l.a[] allValues;
        private int descriptor;

        static {
                N6.l$a r1 = new N6.l$a
                java.lang.String r0 = "NONE"
                r2 = 0
                r1.<init>(r0, r2, r2)
                N6.l.a.NONE = r1
                N6.l$a r2 = new N6.l$a
                java.lang.String r0 = "BY_TITLE"
                r3 = 1
                r2.<init>(r0, r3, r3)
                N6.l.a.BY_TITLE = r2
                N6.l$a r3 = new N6.l$a
                java.lang.String r0 = "BY_DATE_ADDED"
                r4 = 2
                r3.<init>(r0, r4, r4)
                N6.l.a.BY_DATE_ADDED = r3
                N6.l$a r4 = new N6.l$a
                java.lang.String r0 = "BY_ARTIST_NAME"
                r5 = 3
                r4.<init>(r0, r5, r5)
                N6.l.a.BY_ARTIST_NAME = r4
                N6.l$a r5 = new N6.l$a
                java.lang.String r0 = "BY_ALBUM_NAME"
                r6 = 4
                r5.<init>(r0, r6, r6)
                N6.l.a.BY_ALBUM_NAME = r5
                N6.l$a r6 = new N6.l$a
                java.lang.String r0 = "BY_RECENTLY_ADDED"
                r7 = 5
                r6.<init>(r0, r7, r7)
                N6.l.a.BY_RECENTLY_ADDED = r6
                N6.l$a r7 = new N6.l$a
                java.lang.String r0 = "BY_DATE_MODIFIED"
                r8 = 6
                r7.<init>(r0, r8, r8)
                N6.l.a.BY_DATE_MODIFIED = r7
                N6.l$a r8 = new N6.l$a
                java.lang.String r0 = "BY_DATE_RELEASED"
                r9 = 7
                r8.<init>(r0, r9, r9)
                N6.l.a.BY_DATE_RELEASED = r8
                N6.l$a r9 = new N6.l$a
                java.lang.String r0 = "BY_TITLE_ONLY"
                r10 = 8
                r9.<init>(r0, r10, r10)
                N6.l.a.BY_TITLE_ONLY = r9
                N6.l$a r10 = new N6.l$a
                java.lang.String r0 = "BY_PLAYBACK_INFO"
                r11 = 9
                r10.<init>(r0, r11, r11)
                N6.l.a.BY_PLAYBACK_INFO = r10
                N6.l$a r11 = new N6.l$a
                java.lang.String r0 = "BY_DATE_PLAYED"
                r12 = 10
                r11.<init>(r0, r12, r12)
                N6.l.a.BY_DATE_PLAYED = r11
                N6.l$a r12 = new N6.l$a
                java.lang.String r0 = "BY_RECENTLY_DOWNLOADED"
                r13 = 11
                r12.<init>(r0, r13, r13)
                N6.l.a.BY_RECENTLY_DOWNLOADED = r12
                N6.l$a r13 = new N6.l$a
                java.lang.String r0 = "BY_ENTITY_FILTER"
                r14 = 12
                r13.<init>(r0, r14, r14)
                N6.l.a.BY_ENTITY_FILTER = r13
                N6.l$a r14 = new N6.l$a
                java.lang.String r0 = "BY_ENTITY_LIKE_DATE"
                r15 = 13
                r14.<init>(r0, r15, r15)
                N6.l.a.BY_ENTITY_LIKE_DATE = r14
                N6.l$a r15 = new N6.l$a
                java.lang.String r0 = "BY_FOLDERS_FIRST"
                r16 = r1
                r1 = 14
                r15.<init>(r0, r1, r1)
                N6.l.a.BY_FOLDERS_FIRST = r15
                N6.l$a r0 = new N6.l$a
                java.lang.String r1 = "BY_PIN_POSITION"
                r17 = r2
                r2 = 15
                r0.<init>(r1, r2, r2)
                N6.l.a.BY_PIN_POSITION = r0
                N6.l$a r1 = new N6.l$a
                java.lang.String r2 = "BY_EXPECTED_RELEASE_DATE"
                r18 = r0
                r0 = 16
                r1.<init>(r2, r0, r0)
                N6.l.a.BY_EXPECTED_RELEASE_DATE = r1
                r2 = r17
                r17 = r1
                r1 = r16
                r16 = r18
                N6.l$a[] r0 = new N6.l.a[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17}
                N6.l.a.$VALUES = r0
                N6.l$a[] r0 = values()
                N6.l.a.allValues = r0
                return
        }

        public a(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.descriptor = r3
                return
        }

        public static N6.l.a a(int r1) {
                N6.l$a[] r0 = N6.l.a.allValues
                r1 = r0[r1]
                return r1
        }

        public static N6.l.a valueOf(java.lang.String r1) {
                java.lang.Class<N6.l$a> r0 = N6.l.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                N6.l$a r1 = (N6.l.a) r1
                return r1
        }

        public static N6.l.a[] values() {
                N6.l$a[] r0 = N6.l.a.$VALUES
                java.lang.Object r0 = r0.clone()
                N6.l$a[] r0 = (N6.l.a[]) r0
                return r0
        }

        public final int e() {
                r0 = this;
                int r0 = r0.descriptor
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<N6.l.b> {
        private static final /* synthetic */ N6.l.b[] $VALUES = null;
        public static final N6.l.b ASCENDING_ORDER = null;
        public static final N6.l.b DESCENDING_ORDER = null;
        private static N6.l.b[] allValues;
        private int ordering;

        static {
                N6.l$b r0 = new N6.l$b
                java.lang.String r1 = "ASCENDING_ORDER"
                r2 = 0
                r0.<init>(r1, r2, r2)
                N6.l.b.ASCENDING_ORDER = r0
                N6.l$b r1 = new N6.l$b
                java.lang.String r2 = "DESCENDING_ORDER"
                r3 = 1
                r1.<init>(r2, r3, r3)
                N6.l.b.DESCENDING_ORDER = r1
                N6.l$b[] r0 = new N6.l.b[]{r0, r1}
                N6.l.b.$VALUES = r0
                N6.l$b[] r0 = values()
                N6.l.b.allValues = r0
                return
        }

        public b(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.ordering = r3
                return
        }

        public static N6.l.b valueOf(java.lang.String r1) {
                java.lang.Class<N6.l$b> r0 = N6.l.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                N6.l$b r1 = (N6.l.b) r1
                return r1
        }

        public static N6.l.b[] values() {
                N6.l$b[] r0 = N6.l.b.$VALUES
                java.lang.Object r0 = r0.clone()
                N6.l$b[] r0 = (N6.l.b[]) r0
                return r0
        }

        public final int a() {
                r0 = this;
                int r0 = r0.ordering
                return r0
        }
    }

    public l(N6.l.a r2, N6.l.b r3) {
            r1 = this;
            r1.<init>()
            com.apple.android.medialibrary.javanative.medialibrary.query.params.SVSortDescriptor r0 = new com.apple.android.medialibrary.javanative.medialibrary.query.params.SVSortDescriptor
            int r2 = r2.e()
            int r3 = r3.a()
            r0.<init>(r2, r3)
            r1.f13206a = r0
            return
    }

    public static N6.l a(N6.l.a r2) {
            N6.l$b r0 = N6.l.b.ASCENDING_ORDER
            N6.l$a r1 = N6.l.a.BY_RECENTLY_ADDED
            if (r1 != r2) goto L8
            N6.l$b r0 = N6.l.b.DESCENDING_ORDER
        L8:
            N6.l r1 = new N6.l
            r1.<init>(r2, r0)
            return r1
    }

    public final void finalize() throws java.lang.Throwable {
            r1 = this;
            com.apple.android.medialibrary.javanative.medialibrary.query.params.SVSortDescriptor r0 = r1.f13206a
            if (r0 == 0) goto La
            r0.deallocate()
            r0 = 0
            r1.f13206a = r0
        La:
            return
    }
}
