package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/playback/queue/RadioMediaItemFactory;", "", "<init>", "()V", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RadioMediaItemFactory {
    public static final int $stable = 0;
    public static final com.apple.android.music.playback.queue.RadioMediaItemFactory.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/apple/android/music/playback/queue/RadioMediaItemFactory$Companion;", "", "<init>", "()V", "create", "Lcom/apple/android/music/playback/model/RadioMediaItem;", "streamType", "Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;", "radioStation", "Lcom/apple/android/music/model/RadioStation;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

            static {
                    com.apple.android.music.playback.queue.StreamTypeDetector$StreamType[] r0 = com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r1 = com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.M3U8     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r1 = com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.M3U     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r1 = com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.PLS     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r1 = com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.Shoutcast     // Catch: java.lang.NoSuchFieldError -> L2b
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                    r2 = 4
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
                L2b:
                    com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r1 = com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.Unknown     // Catch: java.lang.NoSuchFieldError -> L34
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                    r2 = 5
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
                L34:
                    com.apple.android.music.playback.queue.RadioMediaItemFactory.Companion.WhenMappings.$EnumSwitchMapping$0 = r0
                    return
            }
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.android.music.playback.model.RadioMediaItem create(com.apple.android.music.playback.queue.StreamTypeDetector.StreamType r1, com.apple.android.music.model.RadioStation r2) {
                r0 = this;
                java.lang.String r0 = "streamType"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "radioStation"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.playback.model.PlayerRadioStation r0 = com.apple.android.music.playback.queue.UtilsKt.convertToPlaybackRadioStation(r2)
                int[] r2 = com.apple.android.music.playback.queue.RadioMediaItemFactory.Companion.WhenMappings.$EnumSwitchMapping$0
                int r1 = r1.ordinal()
                r1 = r2[r1]
                r2 = 1
                if (r1 == r2) goto L43
                r2 = 2
                if (r1 == r2) goto L3d
                r2 = 3
                if (r1 == r2) goto L37
                r2 = 4
                if (r1 == r2) goto L31
                r2 = 5
                if (r1 != r2) goto L2b
                com.apple.android.music.playback.model.ShoutcastRadioMediaItem r1 = new com.apple.android.music.playback.model.ShoutcastRadioMediaItem
                r1.<init>(r0)
                return r1
            L2b:
                ai.n r0 = new ai.n
                r0.<init>()
                throw r0
            L31:
                com.apple.android.music.playback.model.ShoutcastRadioMediaItem r1 = new com.apple.android.music.playback.model.ShoutcastRadioMediaItem
                r1.<init>(r0)
                return r1
            L37:
                com.apple.android.music.playback.model.PlsRadioMediaItem r1 = new com.apple.android.music.playback.model.PlsRadioMediaItem
                r1.<init>(r0)
                return r1
            L3d:
                com.apple.android.music.playback.model.M3uRadioMediaItem r1 = new com.apple.android.music.playback.model.M3uRadioMediaItem
                r1.<init>(r0)
                return r1
            L43:
                com.apple.android.music.playback.model.HlsRadioMediaItem r1 = new com.apple.android.music.playback.model.HlsRadioMediaItem
                r1.<init>(r0)
                return r1
        }
    }

    static {
            com.apple.android.music.playback.queue.RadioMediaItemFactory$Companion r0 = new com.apple.android.music.playback.queue.RadioMediaItemFactory$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.queue.RadioMediaItemFactory.Companion = r0
            return
    }

    public RadioMediaItemFactory() {
            r0 = this;
            r0.<init>()
            return
    }
}
