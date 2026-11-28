package N4;

import android.media.MediaRoute2Info;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.apple.android.music.data.emoji.db.entities.EmojiClass;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static Set<String> a(MediaRoute2Info mediaRoute2Info) {
            return mediaRoute2Info.getDeduplicationIds();
        }

        public static int b(MediaRoute2Info mediaRoute2Info) {
            return mediaRoute2Info.getType();
        }
    }

    public static ArrayList a(List list) {
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaRoute2Info mediaRoute2Info = (MediaRoute2Info) it.next();
            if (mediaRoute2Info != null) {
                arrayList.add(mediaRoute2Info.getId());
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00d5  */
    public static g b(MediaRoute2Info mediaRoute2Info) {
        int i10;
        ArrayList<String> stringArrayList;
        if (mediaRoute2Info != null) {
            g.a aVar = new g.a(mediaRoute2Info.getId(), mediaRoute2Info.getName().toString());
            int connectionState = mediaRoute2Info.getConnectionState();
            Bundle bundle = aVar.f12788a;
            bundle.putInt("connectionState", connectionState);
            bundle.putInt("volumeHandling", mediaRoute2Info.getVolumeHandling());
            bundle.putInt("volumeMax", mediaRoute2Info.getVolumeMax());
            bundle.putInt("volume", mediaRoute2Info.getVolume());
            Bundle extras = mediaRoute2Info.getExtras();
            if (extras == null) {
                bundle.putBundle("extras", null);
            } else {
                bundle.putBundle("extras", new Bundle(extras));
            }
            bundle.putBoolean("enabled", true);
            bundle.putBoolean("canDisconnect", false);
            if (Build.VERSION.SDK_INT >= 34) {
                bundle.putStringArrayList("deduplicationIds", new ArrayList<>(a.a(mediaRoute2Info)));
                int iB = a.b(mediaRoute2Info);
                i10 = 2;
                if (iB == 2) {
                    i10 = 12;
                } else if (iB == 3) {
                    i10 = 13;
                } else if (iB == 4) {
                    i10 = 14;
                } else if (iB == 22) {
                    i10 = 20;
                } else if (iB == 23) {
                    i10 = 21;
                } else if (iB == 26) {
                    i10 = 22;
                } else if (iB == 29) {
                    i10 = 24;
                } else if (iB != 2000) {
                    switch (iB) {
                        case 8:
                            i10 = 3;
                            break;
                        case 9:
                            i10 = 16;
                            break;
                        case 10:
                            i10 = 23;
                            break;
                        case 11:
                            i10 = 17;
                            break;
                        case 12:
                            i10 = 18;
                            break;
                        case 13:
                            i10 = 19;
                            break;
                        default:
                            switch (iB) {
                                case 1001:
                                    i10 = 1;
                                    break;
                                case 1002:
                                    break;
                                case 1003:
                                    i10 = 4;
                                    break;
                                case 1004:
                                    i10 = 5;
                                    break;
                                case 1005:
                                    i10 = 6;
                                    break;
                                case 1006:
                                    i10 = 7;
                                    break;
                                case 1007:
                                    i10 = 8;
                                    break;
                                case 1008:
                                    i10 = 9;
                                    break;
                                case 1009:
                                    i10 = 10;
                                    break;
                                case 1010:
                                    i10 = 11;
                                    break;
                                default:
                                    i10 = 0;
                                    break;
                            }
                            break;
                    }
                } else {
                    i10 = ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
                }
            } else {
                i10 = 0;
            }
            CharSequence description = mediaRoute2Info.getDescription();
            if (description != null) {
                bundle.putString(EmojiClass.COLUMN_EMOJI_STATUS, description.toString());
            }
            Uri iconUri = mediaRoute2Info.getIconUri();
            if (iconUri != null) {
                bundle.putString("iconUri", iconUri.toString());
            }
            Bundle extras2 = mediaRoute2Info.getExtras();
            if (extras2 != null && extras2.containsKey("androidx.mediarouter.media.KEY_EXTRAS") && extras2.containsKey("androidx.mediarouter.media.KEY_DEVICE_TYPE") && extras2.containsKey("androidx.mediarouter.media.KEY_CONTROL_FILTERS")) {
                Bundle bundle2 = extras2.getBundle("androidx.mediarouter.media.KEY_EXTRAS");
                if (bundle2 == null) {
                    bundle.putBundle("extras", null);
                } else {
                    bundle.putBundle("extras", new Bundle(bundle2));
                }
                if (i10 == 0) {
                    i10 = extras2.getInt("androidx.mediarouter.media.KEY_DEVICE_TYPE", 0);
                }
                bundle.putInt("deviceType", i10);
                bundle.putInt("playbackType", extras2.getInt("androidx.mediarouter.media.KEY_PLAYBACK_TYPE", 1));
                ArrayList parcelableArrayList = extras2.getParcelableArrayList("androidx.mediarouter.media.KEY_CONTROL_FILTERS");
                if (parcelableArrayList != null) {
                    aVar.a(parcelableArrayList);
                }
                List<String> features = mediaRoute2Info.getFeatures();
                if (features.contains("android.media.route.feature.REMOTE_DYNAMIC_GROUP_ROUTE")) {
                    bundle.putBoolean("isDynamicGroupRoute", true);
                }
                if (features.contains("android.media.route.feature.REMOTE_GROUP_PLAYBACK") && (stringArrayList = extras2.getStringArrayList("androidx.mediarouter.media.KEY_GROUP_MEMBER_IDS")) != null && !stringArrayList.isEmpty()) {
                    aVar.b(stringArrayList);
                }
                return aVar.c();
            }
        }
        return null;
    }
}
