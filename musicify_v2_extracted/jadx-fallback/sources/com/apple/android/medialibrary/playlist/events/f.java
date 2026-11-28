package com.apple.android.medialibrary.playlist.events;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.medialibrary.playlist.events.f.a f37813a;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<com.apple.android.medialibrary.playlist.events.f.a> {
        private static final /* synthetic */ com.apple.android.medialibrary.playlist.events.f.a[] $VALUES = null;
        public static final com.apple.android.medialibrary.playlist.events.f.a ANTHEM = null;
        public static final com.apple.android.medialibrary.playlist.events.f.a DUPLICATES_DIALOG = null;
        public static final com.apple.android.medialibrary.playlist.events.f.a ERROR = null;
        public static final com.apple.android.medialibrary.playlist.events.f.a ITEMS_PROCESSED = null;
        public static final com.apple.android.medialibrary.playlist.events.f.a ITEM_UNDO_SELECT_PROCESSED = null;
        public static final com.apple.android.medialibrary.playlist.events.f.a PROCESSING_COMPLETE = null;
        public static final com.apple.android.medialibrary.playlist.events.f.a START_PROCESSING_ITEMS = null;
        private final int type;

        static {
                com.apple.android.medialibrary.playlist.events.f$a r0 = new com.apple.android.medialibrary.playlist.events.f$a
                java.lang.String r1 = "START_PROCESSING_ITEMS"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.medialibrary.playlist.events.f.a.START_PROCESSING_ITEMS = r0
                com.apple.android.medialibrary.playlist.events.f$a r1 = new com.apple.android.medialibrary.playlist.events.f$a
                java.lang.String r2 = "ITEMS_PROCESSED"
                r3 = 1
                r1.<init>(r2, r3, r3)
                com.apple.android.medialibrary.playlist.events.f.a.ITEMS_PROCESSED = r1
                com.apple.android.medialibrary.playlist.events.f$a r2 = new com.apple.android.medialibrary.playlist.events.f$a
                java.lang.String r3 = "PROCESSING_COMPLETE"
                r4 = 2
                r2.<init>(r3, r4, r4)
                com.apple.android.medialibrary.playlist.events.f.a.PROCESSING_COMPLETE = r2
                com.apple.android.medialibrary.playlist.events.f$a r3 = new com.apple.android.medialibrary.playlist.events.f$a
                java.lang.String r4 = "DUPLICATES_DIALOG"
                r5 = 3
                r3.<init>(r4, r5, r5)
                com.apple.android.medialibrary.playlist.events.f.a.DUPLICATES_DIALOG = r3
                com.apple.android.medialibrary.playlist.events.f$a r4 = new com.apple.android.medialibrary.playlist.events.f$a
                java.lang.String r5 = "ITEM_UNDO_SELECT_PROCESSED"
                r6 = 4
                r4.<init>(r5, r6, r6)
                com.apple.android.medialibrary.playlist.events.f.a.ITEM_UNDO_SELECT_PROCESSED = r4
                com.apple.android.medialibrary.playlist.events.f$a r5 = new com.apple.android.medialibrary.playlist.events.f$a
                java.lang.String r7 = "ANTHEM"
                r8 = 5
                r5.<init>(r7, r8, r6)
                com.apple.android.medialibrary.playlist.events.f.a.ANTHEM = r5
                com.apple.android.medialibrary.playlist.events.f$a r6 = new com.apple.android.medialibrary.playlist.events.f$a
                java.lang.String r7 = "ERROR"
                r9 = 6
                r6.<init>(r7, r9, r8)
                com.apple.android.medialibrary.playlist.events.f.a.ERROR = r6
                com.apple.android.medialibrary.playlist.events.f$a[] r0 = new com.apple.android.medialibrary.playlist.events.f.a[]{r0, r1, r2, r3, r4, r5, r6}
                com.apple.android.medialibrary.playlist.events.f.a.$VALUES = r0
                return
        }

        public a(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.type = r3
                return
        }

        public static com.apple.android.medialibrary.playlist.events.f.a valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.medialibrary.playlist.events.f$a> r0 = com.apple.android.medialibrary.playlist.events.f.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.medialibrary.playlist.events.f$a r1 = (com.apple.android.medialibrary.playlist.events.f.a) r1
                return r1
        }

        public static com.apple.android.medialibrary.playlist.events.f.a[] values() {
                com.apple.android.medialibrary.playlist.events.f$a[] r0 = com.apple.android.medialibrary.playlist.events.f.a.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.medialibrary.playlist.events.f$a[] r0 = (com.apple.android.medialibrary.playlist.events.f.a[]) r0
                return r0
        }
    }

    public f(com.apple.android.medialibrary.playlist.events.f.a r1) {
            r0 = this;
            r0.<init>()
            r0.f37813a = r1
            return
    }
}
