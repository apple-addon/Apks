package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface PlayerRadioMediaItem extends com.apple.android.music.playback.model.PlayerMediaItem {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum StreamType extends java.lang.Enum<com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType> {
        private static final /* synthetic */ com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType[] $VALUES = null;
        public static final com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType HLS = null;
        public static final com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType M3U = null;
        public static final com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType Other = null;
        public static final com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType PLS = null;
        public static final com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType Shoutcast = null;

        private static /* synthetic */ com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType[] $values() {
                com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r0 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.HLS
                com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r1 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.M3U
                com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r2 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.PLS
                com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r3 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.Shoutcast
                com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r4 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.Other
                com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType[] r0 = new com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType[]{r0, r1, r2, r3, r4}
                return r0
        }

        static {
                com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r0 = new com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType
                java.lang.String r1 = "HLS"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.HLS = r0
                com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r0 = new com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType
                java.lang.String r1 = "M3U"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.M3U = r0
                com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r0 = new com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType
                java.lang.String r1 = "PLS"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.PLS = r0
                com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r0 = new com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType
                java.lang.String r1 = "Shoutcast"
                r2 = 3
                r0.<init>(r1, r2)
                com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.Shoutcast = r0
                com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r0 = new com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType
                java.lang.String r1 = "Other"
                r2 = 4
                r0.<init>(r1, r2)
                com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.Other = r0
                com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType[] r0 = $values()
                com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.$VALUES = r0
                return
        }

        private StreamType(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType> r0 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r1 = (com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType) r1
                return r1
        }

        public static com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType[] values() {
                com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType[] r0 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType[] r0 = (com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType[]) r0
                return r0
        }
    }

    com.apple.android.music.playback.model.PlayerMediaItem getMediaItem(java.lang.String[] r1);

    com.apple.android.music.playback.model.PlayerMediaItem getStoreItem();

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType getStreamType();

    boolean isExplicitStation();
}
