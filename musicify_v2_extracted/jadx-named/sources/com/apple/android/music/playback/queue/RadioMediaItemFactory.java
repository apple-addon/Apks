package com.apple.android.music.playback.queue;

import ai.C8537n;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.playback.model.HlsRadioMediaItem;
import com.apple.android.music.playback.model.M3uRadioMediaItem;
import com.apple.android.music.playback.model.PlayerRadioStation;
import com.apple.android.music.playback.model.PlsRadioMediaItem;
import com.apple.android.music.playback.model.RadioMediaItem;
import com.apple.android.music.playback.model.ShoutcastRadioMediaItem;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/playback/queue/RadioMediaItemFactory;", "", "<init>", "()V", "Companion", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class RadioMediaItemFactory {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, m26487d2 = {"Lcom/apple/android/music/playback/queue/RadioMediaItemFactory$Companion;", "", "<init>", "()V", "create", "Lcom/apple/android/music/playback/model/RadioMediaItem;", "streamType", "Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;", "radioStation", "Lcom/apple/android/music/model/RadioStation;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[StreamTypeDetector.StreamType.values().length];
                try {
                    iArr[StreamTypeDetector.StreamType.M3U8.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[StreamTypeDetector.StreamType.M3U.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[StreamTypeDetector.StreamType.PLS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[StreamTypeDetector.StreamType.Shoutcast.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[StreamTypeDetector.StreamType.Unknown.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final RadioMediaItem create(StreamTypeDetector.StreamType streamType, RadioStation radioStation) {
            C19981l.m26525g(streamType, "streamType");
            C19981l.m26525g(radioStation, "radioStation");
            PlayerRadioStation playerRadioStationConvertToPlaybackRadioStation = UtilsKt.convertToPlaybackRadioStation(radioStation);
            int i10 = WhenMappings.$EnumSwitchMapping$0[streamType.ordinal()];
            if (i10 == 1) {
                return new HlsRadioMediaItem(playerRadioStationConvertToPlaybackRadioStation);
            }
            if (i10 == 2) {
                return new M3uRadioMediaItem(playerRadioStationConvertToPlaybackRadioStation);
            }
            if (i10 == 3) {
                return new PlsRadioMediaItem(playerRadioStationConvertToPlaybackRadioStation);
            }
            if (i10 == 4) {
                return new ShoutcastRadioMediaItem(playerRadioStationConvertToPlaybackRadioStation);
            }
            if (i10 == 5) {
                return new ShoutcastRadioMediaItem(playerRadioStationConvertToPlaybackRadioStation);
            }
            throw new C8537n();
        }

        private Companion() {
        }
    }
}
