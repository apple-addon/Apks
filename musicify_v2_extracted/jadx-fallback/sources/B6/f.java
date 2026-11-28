package B6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<B6.f.a> {
        private static final /* synthetic */ B6.f.a[] $VALUES = null;
        public static final B6.f.a DOWNLOADED = null;
        public static final B6.f.a DOWNLOADING = null;
        public static final B6.f.a NONE = null;
        private static B6.f.a[] allValues;
        private final int state;

        static {
                B6.f$a r0 = new B6.f$a
                java.lang.String r1 = "NONE"
                r2 = 0
                r0.<init>(r1, r2, r2)
                B6.f.a.NONE = r0
                B6.f$a r1 = new B6.f$a
                java.lang.String r2 = "DOWNLOADING"
                r3 = 1
                r1.<init>(r2, r3, r3)
                B6.f.a.DOWNLOADING = r1
                B6.f$a r2 = new B6.f$a
                java.lang.String r3 = "DOWNLOADED"
                r4 = 2
                r2.<init>(r3, r4, r4)
                B6.f.a.DOWNLOADED = r2
                B6.f$a[] r0 = new B6.f.a[]{r0, r1, r2}
                B6.f.a.$VALUES = r0
                B6.f$a[] r0 = values()
                B6.f.a.allValues = r0
                return
        }

        public a(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.state = r3
                return
        }

        public static void a(int r1) {
                B6.f$a[] r0 = B6.f.a.allValues
                r1 = r0[r1]
                return
        }

        public static B6.f.a valueOf(java.lang.String r1) {
                java.lang.Class<B6.f$a> r0 = B6.f.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                B6.f$a r1 = (B6.f.a) r1
                return r1
        }

        public static B6.f.a[] values() {
                B6.f$a[] r0 = B6.f.a.$VALUES
                java.lang.Object r0 = r0.clone()
                B6.f$a[] r0 = (B6.f.a[]) r0
                return r0
        }

        public final int e() {
                r0 = this;
                int r0 = r0.state
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<B6.f.b> {
        private static final /* synthetic */ B6.f.b[] $VALUES = null;
        public static final B6.f.b ALBUM = null;
        public static final B6.f.b ARTIST = null;
        public static final B6.f.b COMPOSER = null;
        public static final B6.f.b GENRE = null;
        public static final B6.f.b ITEM_ARTIST = null;
        public static final B6.f.b NONE = null;
        public static final B6.f.b PLAYLIST = null;
        public static final B6.f.b TRACK = null;

        static {
                B6.f$b r0 = new B6.f$b
                java.lang.String r1 = "NONE"
                r2 = 0
                r0.<init>(r1, r2)
                B6.f.b.NONE = r0
                B6.f$b r1 = new B6.f$b
                java.lang.String r2 = "TRACK"
                r3 = 1
                r1.<init>(r2, r3)
                B6.f.b.TRACK = r1
                B6.f$b r2 = new B6.f$b
                java.lang.String r3 = "ALBUM"
                r4 = 2
                r2.<init>(r3, r4)
                B6.f.b.ALBUM = r2
                B6.f$b r3 = new B6.f$b
                java.lang.String r4 = "ARTIST"
                r5 = 3
                r3.<init>(r4, r5)
                B6.f.b.ARTIST = r3
                B6.f$b r4 = new B6.f$b
                java.lang.String r5 = "ITEM_ARTIST"
                r6 = 4
                r4.<init>(r5, r6)
                B6.f.b.ITEM_ARTIST = r4
                B6.f$b r5 = new B6.f$b
                java.lang.String r6 = "PLAYLIST"
                r7 = 5
                r5.<init>(r6, r7)
                B6.f.b.PLAYLIST = r5
                B6.f$b r6 = new B6.f$b
                java.lang.String r7 = "GENRE"
                r8 = 6
                r6.<init>(r7, r8)
                B6.f.b.GENRE = r6
                B6.f$b r7 = new B6.f$b
                java.lang.String r8 = "COMPOSER"
                r9 = 7
                r7.<init>(r8, r9)
                B6.f.b.COMPOSER = r7
                B6.f$b[] r0 = new B6.f.b[]{r0, r1, r2, r3, r4, r5, r6, r7}
                B6.f.b.$VALUES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static B6.f.b valueOf(java.lang.String r1) {
                java.lang.Class<B6.f$b> r0 = B6.f.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                B6.f$b r1 = (B6.f.b) r1
                return r1
        }

        public static B6.f.b[] values() {
                B6.f$b[] r0 = B6.f.b.$VALUES
                java.lang.Object r0 = r0.clone()
                B6.f$b[] r0 = (B6.f.b[]) r0
                return r0
        }
    }

    public f() {
            r0 = this;
            r0.<init>()
            return
    }
}
