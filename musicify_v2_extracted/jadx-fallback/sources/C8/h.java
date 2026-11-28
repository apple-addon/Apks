package C8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C8.h.a f1945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List<H8.b> f1946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.apple.android.music.model.BaseContentItem f1947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1948d;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<C8.h.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ C8.h.a[] $VALUES = null;
        public static final C8.h.a NONE = null;
        public static final C8.h.a ON_COLLECTIONS_DOWNLOADING_REFRESH = null;
        public static final C8.h.a ON_COLLECTION_DOWNLOADED = null;
        public static final C8.h.a ON_COLLECTION_DOWNLOADING = null;
        public static final C8.h.a ON_DOWNLOAD_AUDIO_ANALYSIS = null;
        public static final C8.h.a ON_DOWNLOAD_LYRICS = null;
        public static final C8.h.a ON_ITEMS_ADDED = null;
        public static final C8.h.a ON_ITEM_ADDED = null;
        public static final C8.h.a ON_ITEM_PAUSED = null;
        public static final C8.h.a ON_ITEM_REMOVED = null;
        public static final C8.h.a ON_QUEUE_CHANGED = null;
        public static final C8.h.a ON_QUEUE_CLEARED = null;
        public static final C8.h.a ON_QUEUE_CONSUMED = null;
        public static final C8.h.a ON_QUEUE_RESTORED = null;
        public static final C8.h.a ON_START_SANITIZER = null;

        static {
                C8.h$a r0 = new C8.h$a
                java.lang.String r1 = "NONE"
                r2 = 0
                r0.<init>(r1, r2)
                C8.h.a.NONE = r0
                C8.h$a r1 = new C8.h$a
                java.lang.String r2 = "ON_QUEUE_RESTORED"
                r3 = 1
                r1.<init>(r2, r3)
                C8.h.a.ON_QUEUE_RESTORED = r1
                C8.h$a r2 = new C8.h$a
                java.lang.String r3 = "ON_QUEUE_CHANGED"
                r4 = 2
                r2.<init>(r3, r4)
                C8.h.a.ON_QUEUE_CHANGED = r2
                C8.h$a r3 = new C8.h$a
                java.lang.String r4 = "ON_QUEUE_CONSUMED"
                r5 = 3
                r3.<init>(r4, r5)
                C8.h.a.ON_QUEUE_CONSUMED = r3
                C8.h$a r4 = new C8.h$a
                java.lang.String r5 = "ON_COLLECTION_DOWNLOADING"
                r6 = 4
                r4.<init>(r5, r6)
                C8.h.a.ON_COLLECTION_DOWNLOADING = r4
                C8.h$a r5 = new C8.h$a
                java.lang.String r6 = "ON_COLLECTIONS_DOWNLOADING_REFRESH"
                r7 = 5
                r5.<init>(r6, r7)
                C8.h.a.ON_COLLECTIONS_DOWNLOADING_REFRESH = r5
                C8.h$a r6 = new C8.h$a
                java.lang.String r7 = "ON_COLLECTION_DOWNLOADED"
                r8 = 6
                r6.<init>(r7, r8)
                C8.h.a.ON_COLLECTION_DOWNLOADED = r6
                C8.h$a r7 = new C8.h$a
                java.lang.String r8 = "ON_ITEM_ADDED"
                r9 = 7
                r7.<init>(r8, r9)
                C8.h.a.ON_ITEM_ADDED = r7
                C8.h$a r8 = new C8.h$a
                java.lang.String r9 = "ON_ITEMS_ADDED"
                r10 = 8
                r8.<init>(r9, r10)
                C8.h.a.ON_ITEMS_ADDED = r8
                C8.h$a r9 = new C8.h$a
                java.lang.String r10 = "ON_ITEM_REMOVED"
                r11 = 9
                r9.<init>(r10, r11)
                C8.h.a.ON_ITEM_REMOVED = r9
                C8.h$a r10 = new C8.h$a
                java.lang.String r11 = "ON_QUEUE_CLEARED"
                r12 = 10
                r10.<init>(r11, r12)
                C8.h.a.ON_QUEUE_CLEARED = r10
                C8.h$a r11 = new C8.h$a
                java.lang.String r12 = "ON_START_SANITIZER"
                r13 = 11
                r11.<init>(r12, r13)
                C8.h.a.ON_START_SANITIZER = r11
                C8.h$a r12 = new C8.h$a
                java.lang.String r13 = "ON_ITEM_PAUSED"
                r14 = 12
                r12.<init>(r13, r14)
                C8.h.a.ON_ITEM_PAUSED = r12
                C8.h$a r13 = new C8.h$a
                java.lang.String r14 = "ON_DOWNLOAD_AUDIO_ANALYSIS"
                r15 = 13
                r13.<init>(r14, r15)
                C8.h.a.ON_DOWNLOAD_AUDIO_ANALYSIS = r13
                C8.h$a r14 = new C8.h$a
                java.lang.String r15 = "ON_DOWNLOAD_LYRICS"
                r16 = r0
                r0 = 14
                r14.<init>(r15, r0)
                C8.h.a.ON_DOWNLOAD_LYRICS = r14
                r0 = r16
                C8.h$a[] r0 = new C8.h.a[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14}
                C8.h.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                C8.h.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static C8.h.a valueOf(java.lang.String r1) {
                java.lang.Class<C8.h$a> r0 = C8.h.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                C8.h$a r1 = (C8.h.a) r1
                return r1
        }

        public static C8.h.a[] values() {
                C8.h$a[] r0 = C8.h.a.$VALUES
                java.lang.Object r0 = r0.clone()
                C8.h$a[] r0 = (C8.h.a[]) r0
                return r0
        }
    }

    public h(C8.h.a r2, java.util.List<H8.b> r3, int r4, com.apple.android.music.model.BaseContentItem r5) {
            r1 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "queueItems"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f1945a = r2
            r1.f1946b = r3
            r1.f1947c = r5
            r1.f1948d = r4
            return
    }

    public /* synthetic */ h(C8.h.a r2, java.util.List r3, int r4, com.apple.android.music.model.BaseContentItem r5, int r6) {
            r1 = this;
            r0 = r6 & 2
            if (r0 == 0) goto L6
            bi.x r3 = p042bi.x.f36258a
        L6:
            r0 = r6 & 4
            if (r0 == 0) goto Lb
            r4 = 0
        Lb:
            r6 = r6 & 8
            if (r6 == 0) goto L10
            r5 = 0
        L10:
            r1.<init>(r2, r3, r4, r5)
            return
    }
}
