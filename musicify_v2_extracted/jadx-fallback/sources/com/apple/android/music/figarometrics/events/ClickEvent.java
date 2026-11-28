package com.apple.android.music.figarometrics.events;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ClickEvent extends com.apple.android.music.figarometrics.events.Event {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum ClickActionDetail extends java.lang.Enum<com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail> {
        private static final /* synthetic */ com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail[] $VALUES = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail ADD_TO_LIBRARY = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail ADD_TO_PLAYLIST = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail BACK = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail DELETE = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail DIALOG = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail DISLIKE = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail DOWNLOAD = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail LOVE = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail OPEN = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail PAUSE = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail PLAY_LATER = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail PLAY_NEXT = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail REMOVE_FROM_LIBRARY = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail SEE_ALL = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail SELECT_TAB = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail SHARE = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail SHOW_LYRICS = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail SHUFFLE = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail STOP = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail TRACK_SELECTION = null;
        final java.lang.String detail;

        private static /* synthetic */ com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail[] $values() {
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.ADD_TO_LIBRARY
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.ADD_TO_PLAYLIST
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.REMOVE_FROM_LIBRARY
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.LOVE
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.DISLIKE
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.SHUFFLE
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r7 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.BACK
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r8 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.DELETE
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r9 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.DIALOG
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r10 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.DOWNLOAD
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r11 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.SEE_ALL
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r12 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.PLAY_NEXT
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r13 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.PLAY_LATER
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r14 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.SHOW_LYRICS
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r15 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.SELECT_TAB
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r16 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.TRACK_SELECTION
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r17 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.OPEN
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r18 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.PAUSE
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r19 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.SHARE
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r20 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.STOP
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail[] r0 = new com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20}
                return r0
        }

        static {
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail
                r1 = 0
                java.lang.String r2 = "addToLibrary"
                java.lang.String r3 = "ADD_TO_LIBRARY"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.ADD_TO_LIBRARY = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail
                r1 = 1
                java.lang.String r2 = "addToPlaylist"
                java.lang.String r3 = "ADD_TO_PLAYLIST"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.ADD_TO_PLAYLIST = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail
                r1 = 2
                java.lang.String r2 = "removeFromLibrary"
                java.lang.String r3 = "REMOVE_FROM_LIBRARY"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.REMOVE_FROM_LIBRARY = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail
                r1 = 3
                java.lang.String r2 = "love"
                java.lang.String r3 = "LOVE"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.LOVE = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail
                r1 = 4
                java.lang.String r2 = "dislike"
                java.lang.String r3 = "DISLIKE"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.DISLIKE = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail
                r1 = 5
                java.lang.String r2 = "shuffle"
                java.lang.String r3 = "SHUFFLE"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.SHUFFLE = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail
                r1 = 6
                java.lang.String r2 = "back"
                java.lang.String r3 = "BACK"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.BACK = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail
                r1 = 7
                java.lang.String r2 = "delete"
                java.lang.String r3 = "DELETE"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.DELETE = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail
                r1 = 8
                java.lang.String r2 = "dialog"
                java.lang.String r3 = "DIALOG"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.DIALOG = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail
                r1 = 9
                java.lang.String r2 = "download"
                java.lang.String r3 = "DOWNLOAD"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.DOWNLOAD = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail
                r1 = 10
                java.lang.String r2 = "seeAll"
                java.lang.String r3 = "SEE_ALL"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.SEE_ALL = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail
                r1 = 11
                java.lang.String r2 = "playNext"
                java.lang.String r3 = "PLAY_NEXT"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.PLAY_NEXT = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail
                r1 = 12
                java.lang.String r2 = "playLater"
                java.lang.String r3 = "PLAY_LATER"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.PLAY_LATER = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail
                r1 = 13
                java.lang.String r2 = "showLyrics"
                java.lang.String r3 = "SHOW_LYRICS"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.SHOW_LYRICS = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail
                r1 = 14
                java.lang.String r2 = "selectTab"
                java.lang.String r3 = "SELECT_TAB"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.SELECT_TAB = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail
                r1 = 15
                java.lang.String r2 = "trackSelection"
                java.lang.String r3 = "TRACK_SELECTION"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.TRACK_SELECTION = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail
                r1 = 16
                java.lang.String r2 = "open"
                java.lang.String r3 = "OPEN"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.OPEN = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail
                r1 = 17
                java.lang.String r2 = "pause"
                java.lang.String r3 = "PAUSE"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.PAUSE = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail
                r1 = 18
                java.lang.String r2 = "share"
                java.lang.String r3 = "SHARE"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.SHARE = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail
                r1 = 19
                java.lang.String r2 = "stop"
                java.lang.String r3 = "STOP"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.STOP = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail[] r0 = $values()
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.$VALUES = r0
                return
        }

        private ClickActionDetail(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.detail = r3
                return
        }

        public static com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail> r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r1 = (com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail) r1
                return r1
        }

        public static com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail[] values() {
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail[] r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail[] r0 = (com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail[]) r0
                return r0
        }

        public java.util.HashMap<java.lang.String, java.lang.Object> getActionDetail() {
                r2 = this;
                java.util.HashMap r0 = new java.util.HashMap
                r0.<init>()
                java.lang.String r1 = "action"
                java.lang.String r2 = r2.detail
                r0.put(r1, r2)
                return r0
        }

        public java.lang.String getDetailName() {
                r0 = this;
                java.lang.String r0 = r0.detail
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum ClickActionType extends java.lang.Enum<com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType> {
        private static final /* synthetic */ com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType[] $VALUES = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType ACTION_SHEET = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType ACTIVATE = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType ADD = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType ADD_SONG = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType ADJUST = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType BACK = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType BUY = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType CANCEL = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType CLOSE = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType CREDITS = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType DEACTIVATE = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType DELETE = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType DESELECT = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType DISMISS = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType DOWNLOAD = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType EDIT_COVER = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType EDIT_PINS = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType FAVORITE = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType NAVIGATE = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType PAUSE = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType PIN = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType PLAY = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType PLAY_AFTER = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType PLAY_NEXT = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType PREVIEW = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType REDO = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType REFRESH = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType REMOVE_DOWNLOAD_OR_FROM_LIBRARY = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType REORDER = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType REPORT = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType REPORTCONCERNS = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType SEARCH = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType SEEK = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType SELECT = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType SHARE = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType SHOW_ON_PROFILE = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType SKIP = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType SLEEPTIMER = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType SUBMIT = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType TOGGLE = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType UNDO = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType UNFAVORITE = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType UNPIN = null;
        final java.lang.String actionName;

        private static /* synthetic */ com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType[] $values() {
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PLAY
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DESELECT
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DISMISS
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ACTIVATE
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r7 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DEACTIVATE
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r8 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SEEK
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r9 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SHARE
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r10 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SUBMIT
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r11 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.CANCEL
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r12 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DELETE
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r13 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ADD
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r14 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.REMOVE_DOWNLOAD_OR_FROM_LIBRARY
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r15 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DOWNLOAD
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r16 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.BUY
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r17 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PAUSE
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r18 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SKIP
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r19 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.BACK
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r20 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.FAVORITE
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r21 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.UNFAVORITE
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r22 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SLEEPTIMER
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r23 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.TOGGLE
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r24 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ADJUST
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r25 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.CREDITS
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r26 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.REPORTCONCERNS
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r27 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PREVIEW
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r28 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.UNDO
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r29 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.REDO
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r30 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ADD_SONG
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r31 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.EDIT_COVER
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r32 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SHOW_ON_PROFILE
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r33 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.REPORT
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r34 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.REORDER
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r35 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.REFRESH
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r36 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PIN
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r37 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.UNPIN
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r38 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.EDIT_PINS
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r39 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ACTION_SHEET
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r40 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PLAY_NEXT
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r41 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PLAY_AFTER
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r42 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SEARCH
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r43 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.CLOSE
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType[] r0 = new com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43}
                return r0
        }

        static {
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 0
                java.lang.String r2 = "navigate"
                java.lang.String r3 = "NAVIGATE"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 1
                java.lang.String r2 = "play"
                java.lang.String r3 = "PLAY"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PLAY = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 2
                java.lang.String r2 = "select"
                java.lang.String r3 = "SELECT"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 3
                java.lang.String r2 = "deselect"
                java.lang.String r3 = "DESELECT"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DESELECT = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 4
                java.lang.String r2 = "dismiss"
                java.lang.String r3 = "DISMISS"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DISMISS = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 5
                java.lang.String r2 = "activate"
                java.lang.String r3 = "ACTIVATE"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ACTIVATE = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 6
                java.lang.String r2 = "deactivate"
                java.lang.String r3 = "DEACTIVATE"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DEACTIVATE = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 7
                java.lang.String r2 = "seek"
                java.lang.String r3 = "SEEK"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SEEK = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 8
                java.lang.String r2 = "share"
                java.lang.String r3 = "SHARE"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SHARE = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 9
                java.lang.String r2 = "submit"
                java.lang.String r3 = "SUBMIT"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SUBMIT = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 10
                java.lang.String r2 = "cancel"
                java.lang.String r3 = "CANCEL"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.CANCEL = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 11
                java.lang.String r2 = "delete"
                java.lang.String r3 = "DELETE"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DELETE = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 12
                java.lang.String r2 = "add"
                java.lang.String r3 = "ADD"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ADD = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 13
                java.lang.String r2 = "removeDownloadOrFromLibrary"
                java.lang.String r3 = "REMOVE_DOWNLOAD_OR_FROM_LIBRARY"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.REMOVE_DOWNLOAD_OR_FROM_LIBRARY = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 14
                java.lang.String r2 = "download"
                java.lang.String r3 = "DOWNLOAD"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DOWNLOAD = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 15
                java.lang.String r2 = "buy"
                java.lang.String r3 = "BUY"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.BUY = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 16
                java.lang.String r2 = "pause"
                java.lang.String r3 = "PAUSE"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PAUSE = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 17
                java.lang.String r2 = "skip"
                java.lang.String r3 = "SKIP"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SKIP = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 18
                java.lang.String r2 = "back"
                java.lang.String r3 = "BACK"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.BACK = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 19
                java.lang.String r2 = "favorite"
                java.lang.String r3 = "FAVORITE"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.FAVORITE = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 20
                java.lang.String r2 = "unfavorite"
                java.lang.String r3 = "UNFAVORITE"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.UNFAVORITE = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 21
                java.lang.String r2 = "sleepTimer"
                java.lang.String r3 = "SLEEPTIMER"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SLEEPTIMER = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 22
                java.lang.String r2 = "toggle"
                java.lang.String r3 = "TOGGLE"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.TOGGLE = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 23
                java.lang.String r2 = "adjust"
                java.lang.String r3 = "ADJUST"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ADJUST = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 24
                java.lang.String r2 = "credits"
                java.lang.String r3 = "CREDITS"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.CREDITS = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 25
                java.lang.String r2 = "reportConcern"
                java.lang.String r3 = "REPORTCONCERNS"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.REPORTCONCERNS = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 26
                java.lang.String r2 = "preview"
                java.lang.String r3 = "PREVIEW"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PREVIEW = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 27
                java.lang.String r2 = "undo"
                java.lang.String r3 = "UNDO"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.UNDO = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 28
                java.lang.String r2 = "redo"
                java.lang.String r3 = "REDO"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.REDO = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 29
                java.lang.String r2 = "addSong"
                java.lang.String r3 = "ADD_SONG"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ADD_SONG = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 30
                java.lang.String r2 = "editCover"
                java.lang.String r3 = "EDIT_COVER"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.EDIT_COVER = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 31
                java.lang.String r2 = "showOnProfile"
                java.lang.String r3 = "SHOW_ON_PROFILE"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SHOW_ON_PROFILE = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 32
                java.lang.String r2 = "report"
                java.lang.String r3 = "REPORT"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.REPORT = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 33
                java.lang.String r2 = "reorder"
                java.lang.String r3 = "REORDER"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.REORDER = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 34
                java.lang.String r2 = "refresh"
                java.lang.String r3 = "REFRESH"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.REFRESH = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 35
                java.lang.String r2 = "pin"
                java.lang.String r3 = "PIN"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PIN = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 36
                java.lang.String r2 = "unpin"
                java.lang.String r3 = "UNPIN"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.UNPIN = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 37
                java.lang.String r2 = "edit"
                java.lang.String r3 = "EDIT_PINS"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.EDIT_PINS = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 38
                java.lang.String r2 = "actionSheet"
                java.lang.String r3 = "ACTION_SHEET"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ACTION_SHEET = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 39
                java.lang.String r2 = "playNext"
                java.lang.String r3 = "PLAY_NEXT"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PLAY_NEXT = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 40
                java.lang.String r2 = "playAfter"
                java.lang.String r3 = "PLAY_AFTER"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PLAY_AFTER = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 41
                java.lang.String r2 = "search"
                java.lang.String r3 = "SEARCH"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SEARCH = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType
                r1 = 42
                java.lang.String r2 = "close"
                java.lang.String r3 = "CLOSE"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.CLOSE = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType[] r0 = $values()
                com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.$VALUES = r0
                return
        }

        private ClickActionType(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.actionName = r3
                return
        }

        public static com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType> r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r1 = (com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType) r1
                return r1
        }

        public static com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType[] values() {
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType[] r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType[] r0 = (com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType[]) r0
                return r0
        }

        public java.lang.String getActionName() {
                r0 = this;
                java.lang.String r0 = r0.actionName
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum ClickDialogId extends java.lang.Enum<com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogId> {
        private static final /* synthetic */ com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogId[] $VALUES = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogId DOWNLOAD_PINS = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogId PINNED_CONTENT = null;
        final java.lang.String dialogId;

        private static /* synthetic */ com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogId[] $values() {
                com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogId r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogId.DOWNLOAD_PINS
                com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogId r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogId.PINNED_CONTENT
                com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogId[] r0 = new com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogId[]{r0, r1}
                return r0
        }

        static {
                com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogId r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogId
                r1 = 0
                java.lang.String r2 = "DownloadPins"
                java.lang.String r3 = "DOWNLOAD_PINS"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogId.DOWNLOAD_PINS = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogId r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogId
                r1 = 1
                java.lang.String r2 = "PinnedContent"
                java.lang.String r3 = "PINNED_CONTENT"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogId.PINNED_CONTENT = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogId[] r0 = $values()
                com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogId.$VALUES = r0
                return
        }

        private ClickDialogId(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.dialogId = r3
                return
        }

        public static com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogId valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogId> r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogId.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogId r1 = (com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogId) r1
                return r1
        }

        public static com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogId[] values() {
                com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogId[] r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogId.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogId[] r0 = (com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogId[]) r0
                return r0
        }

        public java.lang.String getId() {
                r0 = this;
                java.lang.String r0 = r0.dialogId
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum ClickDialogType extends java.lang.Enum<com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogType> {
        private static final /* synthetic */ com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogType[] $VALUES = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogType OK = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogType OK_CANCEL = null;
        final java.lang.String dialogType;

        private static /* synthetic */ com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogType[] $values() {
                com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogType r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogType.OK
                com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogType.OK_CANCEL
                com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogType[] r0 = new com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogType[]{r0, r1}
                return r0
        }

        static {
                com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogType
                r1 = 0
                java.lang.String r2 = "Ok"
                java.lang.String r3 = "OK"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogType.OK = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogType
                r1 = 1
                java.lang.String r2 = "OkCancel"
                java.lang.String r3 = "OK_CANCEL"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogType.OK_CANCEL = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogType[] r0 = $values()
                com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogType.$VALUES = r0
                return
        }

        private ClickDialogType(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.dialogType = r3
                return
        }

        public static com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogType> r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogType r1 = (com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogType) r1
                return r1
        }

        public static com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogType[] values() {
                com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogType[] r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogType[] r0 = (com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogType[]) r0
                return r0
        }

        public java.lang.String getDialogType() {
                r0 = this;
                java.lang.String r0 = r0.dialogType
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum ClickTargetType extends java.lang.Enum<com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType> {
        private static final /* synthetic */ com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType[] $VALUES = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType ContentlistItem = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType GridItemButton = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType Switch = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType albumDetail = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType app = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType banner = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType billboard = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType brick = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType bubbleTip = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType button = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType card = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType category = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType circle = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType controlBar = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType filter = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType flowCard = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType gridItem = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType headerItem = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType link = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType listItem = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType lockup = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType lyricLine = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType menuItem = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType pin = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType platter = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType playlist = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType playlistDetail = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType posterItem = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType powerSwooshItem = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType preview = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType productCard = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType searchBar = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType searchResultItem = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType section = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType selectOption = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType shelf = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType shelfItem = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType slider = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType socialOnBoardingFriendsFinder = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType suggestion = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType tab = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType tabItem = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType textBox = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType titleBar = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType toggle = null;
        public static final com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType video = null;
        private final java.lang.String targetType;

        private static /* synthetic */ com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType[] $values() {
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.billboard
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.brick
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.card
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.circle
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.controlBar
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r7 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.flowCard
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r8 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.link
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r9 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.shelf
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r10 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.shelfItem
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r11 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.lockup
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r12 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.preview
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r13 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.productCard
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r14 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.selectOption
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r15 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.section
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r16 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.slider
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r17 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.Switch
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r18 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.tab
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r19 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.tabItem
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r20 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.titleBar
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r21 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.headerItem
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r22 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.GridItemButton
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r23 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.gridItem
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r24 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.listItem
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r25 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.menuItem
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r26 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.video
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r27 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.banner
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r28 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.socialOnBoardingFriendsFinder
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r29 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.lyricLine
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r30 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.app
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r31 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.filter
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r32 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.ContentlistItem
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r33 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.playlist
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r34 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.platter
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r35 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.posterItem
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r36 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.powerSwooshItem
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r37 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.bubbleTip
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r38 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.textBox
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r39 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.suggestion
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r40 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.playlistDetail
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r41 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.pin
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r42 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.category
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r43 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.searchBar
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r44 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.searchResultItem
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r45 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.toggle
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r46 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.albumDetail
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType[] r0 = new com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46}
                return r0
        }

        static {
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                java.lang.String r1 = "billboard"
                r2 = 0
                r0.<init>(r1, r2, r1)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.billboard = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                java.lang.String r1 = "brick"
                r2 = 1
                r0.<init>(r1, r2, r1)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.brick = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                java.lang.String r1 = "button"
                r2 = 2
                r0.<init>(r1, r2, r1)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                java.lang.String r1 = "card"
                r2 = 3
                r0.<init>(r1, r2, r1)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.card = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                java.lang.String r1 = "circle"
                r2 = 4
                r0.<init>(r1, r2, r1)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.circle = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                java.lang.String r1 = "controlBar"
                r2 = 5
                r0.<init>(r1, r2, r1)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.controlBar = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                java.lang.String r1 = "flowCard"
                r2 = 6
                r0.<init>(r1, r2, r1)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.flowCard = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                java.lang.String r1 = "link"
                r2 = 7
                r0.<init>(r1, r2, r1)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.link = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                r1 = 8
                java.lang.String r2 = "Shelf"
                java.lang.String r3 = "shelf"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.shelf = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                r1 = 9
                java.lang.String r2 = "ShelfItem"
                java.lang.String r3 = "shelfItem"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.shelfItem = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                java.lang.String r1 = "lockup"
                r2 = 10
                r0.<init>(r1, r2, r1)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.lockup = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                java.lang.String r1 = "preview"
                r2 = 11
                r0.<init>(r1, r2, r1)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.preview = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                java.lang.String r1 = "productCard"
                r2 = 12
                r0.<init>(r1, r2, r1)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.productCard = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                java.lang.String r1 = "selectOption"
                r2 = 13
                r0.<init>(r1, r2, r1)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.selectOption = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                java.lang.String r1 = "section"
                r2 = 14
                r0.<init>(r1, r2, r1)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.section = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                java.lang.String r1 = "slider"
                r2 = 15
                r0.<init>(r1, r2, r1)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.slider = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                r1 = 16
                java.lang.String r2 = "switch"
                java.lang.String r3 = "Switch"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.Switch = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                java.lang.String r1 = "tab"
                r2 = 17
                r0.<init>(r1, r2, r1)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.tab = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                java.lang.String r1 = "tabItem"
                r2 = 18
                r0.<init>(r1, r2, r1)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.tabItem = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                java.lang.String r1 = "titleBar"
                r2 = 19
                r0.<init>(r1, r2, r1)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.titleBar = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                r1 = 20
                java.lang.String r2 = "HeaderItem"
                java.lang.String r3 = "headerItem"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.headerItem = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                java.lang.String r1 = "GridItemButton"
                r2 = 21
                r0.<init>(r1, r2, r1)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.GridItemButton = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                r1 = 22
                java.lang.String r2 = "GridItem"
                java.lang.String r3 = "gridItem"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.gridItem = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                java.lang.String r1 = "listItem"
                r2 = 23
                r0.<init>(r1, r2, r1)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.listItem = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                java.lang.String r1 = "menuItem"
                r2 = 24
                r0.<init>(r1, r2, r1)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.menuItem = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                java.lang.String r1 = "video"
                r2 = 25
                r0.<init>(r1, r2, r1)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.video = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                java.lang.String r1 = "banner"
                r2 = 26
                r0.<init>(r1, r2, r1)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.banner = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                r1 = 27
                java.lang.String r2 = "SocialOnboardingFriendsFinder"
                java.lang.String r3 = "socialOnBoardingFriendsFinder"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.socialOnBoardingFriendsFinder = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                r1 = 28
                java.lang.String r2 = "lyricLine"
                java.lang.String r3 = "lyricLine"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.lyricLine = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                r1 = 29
                java.lang.String r2 = "app"
                java.lang.String r3 = "app"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.app = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                r1 = 30
                java.lang.String r2 = "filter"
                java.lang.String r3 = "filter"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.filter = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                r1 = 31
                java.lang.String r2 = "ContentListItem"
                java.lang.String r3 = "ContentlistItem"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.ContentlistItem = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                r1 = 32
                java.lang.String r2 = "playlist"
                java.lang.String r3 = "playlist"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.playlist = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                r1 = 33
                java.lang.String r2 = "platter"
                java.lang.String r3 = "platter"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.platter = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                r1 = 34
                java.lang.String r2 = "PosterItem"
                java.lang.String r3 = "posterItem"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.posterItem = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                r1 = 35
                java.lang.String r2 = "PowerSwooshItem"
                java.lang.String r3 = "powerSwooshItem"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.powerSwooshItem = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                r1 = 36
                java.lang.String r2 = "bubbleTip"
                java.lang.String r3 = "bubbleTip"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.bubbleTip = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                r1 = 37
                java.lang.String r2 = "textBox"
                java.lang.String r3 = "textBox"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.textBox = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                r1 = 38
                java.lang.String r2 = "suggestion"
                java.lang.String r3 = "suggestion"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.suggestion = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                r1 = 39
                java.lang.String r2 = "PlaylistDetail"
                java.lang.String r3 = "playlistDetail"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.playlistDetail = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                r1 = 40
                java.lang.String r2 = "pin"
                java.lang.String r3 = "pin"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.pin = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                r1 = 41
                java.lang.String r2 = "Category"
                java.lang.String r3 = "category"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.category = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                r1 = 42
                java.lang.String r2 = "searchBar"
                java.lang.String r3 = "searchBar"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.searchBar = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                r1 = 43
                java.lang.String r2 = "SearchResultItem"
                java.lang.String r3 = "searchResultItem"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.searchResultItem = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                r1 = 44
                java.lang.String r2 = "toggle"
                java.lang.String r3 = "toggle"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.toggle = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = new com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType
                r1 = 45
                java.lang.String r2 = "AlbumDetail"
                java.lang.String r3 = "albumDetail"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.albumDetail = r0
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType[] r0 = $values()
                com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.$VALUES = r0
                return
        }

        private ClickTargetType(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.targetType = r3
                return
        }

        public static com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType> r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = (com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType) r1
                return r1
        }

        public static com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType[] values() {
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType[] r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType[] r0 = (com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType[]) r0
                return r0
        }

        public java.lang.String getTargetName() {
                r0 = this;
                java.lang.String r0 = r0.targetType
                return r0
        }
    }

    public ClickEvent(N8.q r3, com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType r4, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType r5, java.lang.String r6, java.lang.String r7, java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r8, java.util.Map<java.lang.String, java.lang.Object> r9) {
            r2 = this;
            com.apple.android.music.figarometrics.events.Event$EventType r0 = com.apple.android.music.figarometrics.events.Event.EventType.click
            r2.<init>(r0, r3)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r2.eventData
            java.lang.String r1 = "actionType"
            java.lang.String r4 = r4.getActionName()
            r0.put(r1, r4)
            java.util.HashMap<java.lang.String, java.lang.Object> r4 = r2.eventData
            java.lang.String r0 = "targetType"
            java.lang.String r5 = r5.getTargetName()
            r4.put(r0, r5)
            if (r6 == 0) goto L24
            java.util.HashMap<java.lang.String, java.lang.Object> r4 = r2.eventData
            java.lang.String r5 = "targetId"
            r4.put(r5, r6)
        L24:
            if (r7 == 0) goto L2d
            java.util.HashMap<java.lang.String, java.lang.Object> r4 = r2.eventData
            java.lang.String r5 = "actionUrl"
            r4.put(r5, r7)
        L2d:
            if (r3 == 0) goto L4c
            boolean r4 = r3.isMetricImpressionEnabled()
            if (r4 == 0) goto L4c
            N8.d r3 = r3.getMetricImpressionLogger()
            if (r3 == 0) goto L4c
            java.util.ArrayList r3 = r3.f()
            boolean r4 = r3.isEmpty()
            if (r4 != 0) goto L4c
            java.util.HashMap<java.lang.String, java.lang.Object> r4 = r2.eventData
            java.lang.String r5 = "impressions"
            r4.put(r5, r3)
        L4c:
            if (r8 == 0) goto L59
            java.util.HashMap<java.lang.String, java.lang.Object> r3 = r2.eventData
            java.lang.String r4 = "location"
            java.lang.Object[] r5 = r8.toArray()
            r3.put(r4, r5)
        L59:
            if (r9 == 0) goto L62
            java.util.HashMap<java.lang.String, java.lang.Object> r2 = r2.eventData
            java.lang.String r3 = "actionDetails"
            r2.put(r3, r9)
        L62:
            return
    }

    public ClickEvent(N8.q r1, com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType r2, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType r3, java.lang.String r4, java.lang.String r5, java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r6, java.util.Map<java.lang.String, java.lang.Object> r7, java.lang.String r8) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            if (r8 == 0) goto Lc
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r0.eventData
            java.lang.String r1 = "actionContext"
            r0.put(r1, r8)
        Lc:
            return
    }

    @Override // com.apple.android.music.figarometrics.events.Event
    public int getEventVersion() {
            r0 = this;
            r0 = 5
            return r0
    }
}
