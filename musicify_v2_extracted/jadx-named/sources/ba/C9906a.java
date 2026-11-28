package ba;

import com.apple.android.music.common.C11952u0;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.queue.PlaybackQueueManager;
import com.apple.android.music.remoteclient.generated.Container;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.remoteclient.generated.Item;
import com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf;
import com.apple.android.music.remoteclient.generated.RepeatModeProtobuf;
import com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf;
import com.apple.android.music.utils.C15483B0;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0308c0;
import p149Gj.C1731v;
import sa.C23133a;

/* JADX INFO: renamed from: ba.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C9906a {

    /* JADX INFO: renamed from: ba.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f36137a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f36138b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f36139c;

        static {
            int[] iArr = new int[PlaybackStateProtobuf.values().length];
            try {
                iArr[PlaybackStateProtobuf.PlaybackStateProtobuf_Playing.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlaybackStateProtobuf.PlaybackStateProtobuf_Paused.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlaybackStateProtobuf.PlaybackStateProtobuf_Stopped.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PlaybackStateProtobuf.PlaybackStateProtobuf_Interrupted.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PlaybackStateProtobuf.PlaybackStateProtobuf_Seeking.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PlaybackStateProtobuf.PlaybackStateProtobuf_Unknown.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f36137a = iArr;
            int[] iArr2 = new int[RepeatModeProtobuf.values().length];
            try {
                iArr2[RepeatModeProtobuf.RepeatModeProtobuf_Unknown.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[RepeatModeProtobuf.RepeatModeProtobuf_None.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[RepeatModeProtobuf.RepeatModeProtobuf_One.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[RepeatModeProtobuf.RepeatModeProtobuf_All.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            f36138b = iArr2;
            int[] iArr3 = new int[ShuffleModeProtobuf.values().length];
            try {
                iArr3[ShuffleModeProtobuf.ShuffleModeProtobuf_Unknown.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[ShuffleModeProtobuf.ShuffleModeProtobuf_Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[ShuffleModeProtobuf.ShuffleModeProtobuf_Songs.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[ShuffleModeProtobuf.ShuffleModeProtobuf_Albums.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            f36139c = iArr3;
            int[] iArr4 = new int[Item.MediaType.values().length];
            try {
                iArr4[Item.MediaType.UNKNOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr4[Item.MediaType.SONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr4[Item.MediaType.MUSIC_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr4[Item.MediaType.AUDIO_PODCAST.ordinal()] = 4;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr4[Item.MediaType.AUDIOBOOK.ordinal()] = 5;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr4[Item.MediaType.MOVIE.ordinal()] = 6;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr4[Item.MediaType.TV_EPISODE.ordinal()] = 7;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr4[Item.MediaType.VIDEO_PODCAST.ordinal()] = 8;
            } catch (NoSuchFieldError unused22) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static final int m14188a(ContentItemMetadataProtobuf contentItemMetadataProtobuf) {
        int iDoubleValue;
        Container.ContainerType containerType;
        Object obj;
        Object obj2;
        int iDoubleValue2 = 0;
        try {
            LinkedHashMap linkedHashMapM19286q = C15483B0.m19286q(contentItemMetadataProtobuf.getUserInfoData().m23438B(Charset.defaultCharset()));
            if (linkedHashMapM19286q != null) {
                obj = linkedHashMapM19286q.get("raTy");
                if (obj == null) {
                    obj = 1;
                }
            } else {
                obj = null;
            }
            Double d10 = obj instanceof Double ? (Double) obj : null;
            iDoubleValue = d10 != null ? (int) d10.doubleValue() : 0;
            if (linkedHashMapM19286q != null) {
                try {
                    obj2 = linkedHashMapM19286q.get("raSty");
                    if (obj2 == null) {
                        obj2 = 1;
                    }
                } catch (Exception unused) {
                }
            } else {
                obj2 = null;
            }
            Double d11 = obj2 instanceof Double ? (Double) obj2 : null;
            if (d11 != null) {
                iDoubleValue2 = (int) d11.doubleValue();
            }
        } catch (Exception unused2) {
            iDoubleValue = 0;
        }
        contentItemMetadataProtobuf.getMediaType();
        contentItemMetadataProtobuf.getRadioStationName();
        contentItemMetadataProtobuf.getIsAlwaysLive();
        String radioStationName = contentItemMetadataProtobuf.getRadioStationName();
        C19981l.m26524f(radioStationName, "getRadioStationName(...)");
        if (radioStationName.length() > 0) {
            return 9;
        }
        if (iDoubleValue == 4 && iDoubleValue2 == 1) {
            return 27;
        }
        switch (contentItemMetadataProtobuf.getMediaType()) {
            case 0:
                containerType = Container.ContainerType.UNKNOWN;
                break;
            case 1:
                containerType = Container.ContainerType.ALBUM;
                break;
            case 2:
                containerType = Container.ContainerType.PLAYLIST;
                break;
            case 3:
                containerType = Container.ContainerType.RADIO_STATION;
                break;
            case 4:
                containerType = Container.ContainerType.ARTIST;
                break;
            case 5:
                containerType = Container.ContainerType.SEASON;
                break;
            case 6:
                containerType = Container.ContainerType.UNKNOWN;
                break;
            default:
                containerType = Container.ContainerType.UNKNOWN;
                break;
        }
        return containerType.ordinal();
    }

    /* JADX INFO: renamed from: b */
    public static final ArrayList m14189b(PlaybackQueueManager playbackQueueManager, int i10, int i11, C0308c0 shouldInclude) {
        Long lM2968r;
        Item.MediaType mediaType;
        C19981l.m26525g(playbackQueueManager, "<this>");
        C19981l.m26525g(shouldInclude, "shouldInclude");
        ArrayList arrayList = new ArrayList();
        while (i10 < i11) {
            PlayerQueueItem itemAtIndex = playbackQueueManager.getItemAtIndex(i10);
            if (itemAtIndex != null) {
                if (((Boolean) shouldInclude.invoke(itemAtIndex)).booleanValue()) {
                    String subscriptionStoreId = itemAtIndex.getItem().getSubscriptionStoreId();
                    if (subscriptionStoreId == null || (lM2968r = C1731v.m2968r(subscriptionStoreId)) == null) {
                        String playbackStoreId = itemAtIndex.getItem().getPlaybackStoreId();
                        lM2968r = playbackStoreId != null ? C1731v.m2968r(playbackStoreId) : null;
                    }
                    if (lM2968r != null) {
                        long jLongValue = lM2968r.longValue();
                        switch (itemAtIndex.getItem().getType()) {
                            case 0:
                                mediaType = Item.MediaType.UNKNOWN;
                                break;
                            case 1:
                                mediaType = Item.MediaType.SONG;
                                break;
                            case 2:
                                mediaType = Item.MediaType.MUSIC_VIDEO;
                                break;
                            case 3:
                                mediaType = Item.MediaType.MOVIE;
                                break;
                            case 4:
                                mediaType = Item.MediaType.TV_EPISODE;
                                break;
                            case 5:
                                mediaType = Item.MediaType.SONG;
                                break;
                            case 6:
                                mediaType = Item.MediaType.MUSIC_VIDEO;
                                break;
                            case 7:
                                mediaType = Item.MediaType.MUSIC_VIDEO;
                                break;
                            default:
                                mediaType = Item.MediaType.UNKNOWN;
                                break;
                        }
                        arrayList.add(new C23133a(jLongValue, mediaType));
                    }
                } else {
                    itemAtIndex.getPlaybackQueueId();
                }
            }
            i10++;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static final int m14190c(int i10) {
        int i11 = C11952u0.f42979a;
        if (i10 == 3) {
            return 1;
        }
        if (i10 == 4) {
            return 2;
        }
        if (i10 == 6) {
            return 4;
        }
        if (i10 != 9) {
            return i10 != 27 ? 0 : 5;
        }
        return 3;
    }

    /* JADX INFO: renamed from: d */
    public static final int m14191d(RepeatModeProtobuf repeatModeProtobuf) {
        C19981l.m26525g(repeatModeProtobuf, "<this>");
        int i10 = a.f36138b[repeatModeProtobuf.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return 0;
        }
        if (i10 != 3) {
            return i10 != 4 ? 0 : 2;
        }
        return 1;
    }

    /* JADX INFO: renamed from: e */
    public static final int m14192e(ShuffleModeProtobuf shuffleModeProtobuf) {
        C19981l.m26525g(shuffleModeProtobuf, "<this>");
        int i10 = a.f36139c[shuffleModeProtobuf.ordinal()];
        if (i10 == 1) {
            return -1;
        }
        if (i10 != 2) {
            return i10 != 3 ? -1 : 1;
        }
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public static final int m14193f(PlaybackStateProtobuf playbackStateProtobuf) {
        C19981l.m26525g(playbackStateProtobuf, "<this>");
        switch (a.f36137a[playbackStateProtobuf.ordinal()]) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
            case 4:
            case 5:
                return 0;
            case 6:
                return 3;
            default:
                return 0;
        }
    }
}
