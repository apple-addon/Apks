package com.apple.android.music.settings.events;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MediaTransferStatusEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f49123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.apple.android.music.settings.events.MediaTransferStatusEvent.a f49124b;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<com.apple.android.music.settings.events.MediaTransferStatusEvent.a> {
        private static final /* synthetic */ com.apple.android.music.settings.events.MediaTransferStatusEvent.a[] $VALUES = null;
        public static final com.apple.android.music.settings.events.MediaTransferStatusEvent.a CANCELLED = null;
        public static final com.apple.android.music.settings.events.MediaTransferStatusEvent.a FAIL_FILE_NOT_FOUND = null;
        public static final com.apple.android.music.settings.events.MediaTransferStatusEvent.a FAIL_IOEXCEPTION = null;
        public static final com.apple.android.music.settings.events.MediaTransferStatusEvent.a FAIL_NO_SPACE = null;
        public static final com.apple.android.music.settings.events.MediaTransferStatusEvent.a FAIL_WRONGFOLDER = null;
        public static final com.apple.android.music.settings.events.MediaTransferStatusEvent.a PARTIAL_SUCCESS = null;
        public static final com.apple.android.music.settings.events.MediaTransferStatusEvent.a SUCCESS = null;
        public static final com.apple.android.music.settings.events.MediaTransferStatusEvent.a SUCCESS_NO_CONTENT = null;
        private int statusMessageId;
        private int statusTitleId;

        static {
                com.apple.android.music.settings.events.MediaTransferStatusEvent$a r0 = new com.apple.android.music.settings.events.MediaTransferStatusEvent$a
                java.lang.String r1 = "SUCCESS"
                r2 = 0
                r3 = 2132018906(0x7f1406da, float:1.9676132E38)
                r0.<init>(r2, r3, r1, r3)
                com.apple.android.music.settings.events.MediaTransferStatusEvent.a.SUCCESS = r0
                com.apple.android.music.settings.events.MediaTransferStatusEvent$a r1 = new com.apple.android.music.settings.events.MediaTransferStatusEvent$a
                r2 = 1
                r4 = 2132018907(0x7f1406db, float:1.9676134E38)
                java.lang.String r5 = "SUCCESS_NO_CONTENT"
                r1.<init>(r2, r4, r5, r4)
                com.apple.android.music.settings.events.MediaTransferStatusEvent.a.SUCCESS_NO_CONTENT = r1
                com.apple.android.music.settings.events.MediaTransferStatusEvent$a r2 = new com.apple.android.music.settings.events.MediaTransferStatusEvent$a
                r4 = 2
                r5 = 2132018905(0x7f1406d9, float:1.967613E38)
                java.lang.String r6 = "PARTIAL_SUCCESS"
                r2.<init>(r4, r3, r6, r5)
                com.apple.android.music.settings.events.MediaTransferStatusEvent.a.PARTIAL_SUCCESS = r2
                com.apple.android.music.settings.events.MediaTransferStatusEvent$a r3 = new com.apple.android.music.settings.events.MediaTransferStatusEvent$a
                r4 = 2132018375(0x7f1404c7, float:1.9675055E38)
                r5 = 2132018374(0x7f1404c6, float:1.9675053E38)
                java.lang.String r6 = "FAIL_NO_SPACE"
                r7 = 3
                r3.<init>(r7, r4, r6, r5)
                com.apple.android.music.settings.events.MediaTransferStatusEvent.a.FAIL_NO_SPACE = r3
                com.apple.android.music.settings.events.MediaTransferStatusEvent$a r4 = new com.apple.android.music.settings.events.MediaTransferStatusEvent$a
                r5 = 2132018373(0x7f1404c5, float:1.967505E38)
                r6 = 2132018372(0x7f1404c4, float:1.9675049E38)
                java.lang.String r7 = "FAIL_FILE_NOT_FOUND"
                r8 = 4
                r4.<init>(r8, r5, r7, r6)
                com.apple.android.music.settings.events.MediaTransferStatusEvent.a.FAIL_FILE_NOT_FOUND = r4
                com.apple.android.music.settings.events.MediaTransferStatusEvent$a r5 = new com.apple.android.music.settings.events.MediaTransferStatusEvent$a
                java.lang.String r6 = "FAIL_IOEXCEPTION"
                r7 = 5
                r8 = 2132018377(0x7f1404c9, float:1.9675059E38)
                r9 = 2132018376(0x7f1404c8, float:1.9675057E38)
                r5.<init>(r7, r8, r6, r9)
                com.apple.android.music.settings.events.MediaTransferStatusEvent.a.FAIL_IOEXCEPTION = r5
                com.apple.android.music.settings.events.MediaTransferStatusEvent$a r6 = new com.apple.android.music.settings.events.MediaTransferStatusEvent$a
                java.lang.String r7 = "FAIL_WRONGFOLDER"
                r10 = 6
                r6.<init>(r10, r8, r7, r9)
                com.apple.android.music.settings.events.MediaTransferStatusEvent.a.FAIL_WRONGFOLDER = r6
                com.apple.android.music.settings.events.MediaTransferStatusEvent$a r7 = new com.apple.android.music.settings.events.MediaTransferStatusEvent$a
                r8 = 2132018904(0x7f1406d8, float:1.9676128E38)
                r9 = 2132018903(0x7f1406d7, float:1.9676126E38)
                java.lang.String r10 = "CANCELLED"
                r11 = 7
                r7.<init>(r11, r8, r10, r9)
                com.apple.android.music.settings.events.MediaTransferStatusEvent.a.CANCELLED = r7
                com.apple.android.music.settings.events.MediaTransferStatusEvent$a[] r0 = new com.apple.android.music.settings.events.MediaTransferStatusEvent.a[]{r0, r1, r2, r3, r4, r5, r6, r7}
                com.apple.android.music.settings.events.MediaTransferStatusEvent.a.$VALUES = r0
                return
        }

        public a(int r1, int r2, java.lang.String r3, int r4) {
                r0 = this;
                r0.<init>(r3, r1)
                r0.statusTitleId = r2
                r0.statusMessageId = r4
                return
        }

        public static com.apple.android.music.settings.events.MediaTransferStatusEvent.a valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.settings.events.MediaTransferStatusEvent$a> r0 = com.apple.android.music.settings.events.MediaTransferStatusEvent.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.settings.events.MediaTransferStatusEvent$a r1 = (com.apple.android.music.settings.events.MediaTransferStatusEvent.a) r1
                return r1
        }

        public static com.apple.android.music.settings.events.MediaTransferStatusEvent.a[] values() {
                com.apple.android.music.settings.events.MediaTransferStatusEvent$a[] r0 = com.apple.android.music.settings.events.MediaTransferStatusEvent.a.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.settings.events.MediaTransferStatusEvent$a[] r0 = (com.apple.android.music.settings.events.MediaTransferStatusEvent.a[]) r0
                return r0
        }

        public final int a() {
                r0 = this;
                int r0 = r0.statusMessageId
                return r0
        }

        public final int e() {
                r0 = this;
                int r0 = r0.statusTitleId
                return r0
        }

        public final void g(int r1) {
                r0 = this;
                r0.statusTitleId = r1
                return
        }
    }

    public MediaTransferStatusEvent(boolean r1, com.apple.android.music.settings.events.MediaTransferStatusEvent.a r2) {
            r0 = this;
            r0.<init>()
            r0.f49123a = r1
            r0.f49124b = r2
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MediaTransferStatusEvent [status="
            r0.<init>(r1)
            boolean r1 = r2.f49123a
            r0.append(r1)
            java.lang.String r1 = ", statusString="
            r0.append(r1)
            com.apple.android.music.settings.events.MediaTransferStatusEvent$a r2 = r2.f49124b
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
