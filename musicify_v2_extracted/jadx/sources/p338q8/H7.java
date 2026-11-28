package p338q8;

import android.content.Context;
import android.content.res.Resources;
import android.text.Html;
import android.text.TextUtils;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.model.AirTime;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.RadioShow;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.J;
import com.apple.android.music.utils.L0;
import com.google.android.exoplayer2.C;
import java.time.Instant;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H7 extends I8 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f70096c = 0;

    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    public static int K(CollectionItemView collectionItemView) {
        boolean z10;
        if (collectionItemView instanceof RadioStation) {
            RadioStation radioStation = (RadioStation) collectionItemView;
            if (com.apple.android.music.mediaapi.models.RadioStation.StreamingRadioSubType.EPISODE.name().equalsIgnoreCase(radioStation.getStreamingRadioSubType()) || radioStation.getRadioStationTypeId() != RadioStation.StationType.Streaming.typeId) {
                z10 = false;
            } else {
                z10 = true;
            }
        } else {
            z10 = false;
        }
        String strB = W2.B(collectionItemView);
        return (!z10 || strB == null || strB.isEmpty()) ? 8 : 0;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002b  */
    public static int L(CollectionItemView collectionItemView) {
        boolean z10;
        boolean zIsEmpty = TextUtils.isEmpty(O(collectionItemView));
        if (collectionItemView instanceof RadioStation) {
            RadioStation radioStation = (RadioStation) collectionItemView;
            if (com.apple.android.music.mediaapi.models.RadioStation.StreamingRadioSubType.EPISODE.name().equalsIgnoreCase(radioStation.getStreamingRadioSubType()) || radioStation.getRadioStationTypeId() != RadioStation.StationType.Streaming.typeId) {
                z10 = false;
            } else {
                z10 = true;
            }
        } else {
            z10 = false;
        }
        return (zIsEmpty || z10) ? 8 : 0;
    }

    public static String M(Context context, CollectionItemView collectionItemView) {
        Date dateFrom;
        String start;
        if (collectionItemView instanceof RadioShow) {
            RadioShow radioShow = (RadioShow) collectionItemView;
            return L0.d(radioShow.getStartTime(), radioShow.getEndTime(), Locale.US.equals(Locale.getDefault()), C.ROLE_FLAG_HAS_CHAPTER_TRACK);
        }
        if (collectionItemView instanceof RadioStation) {
            RadioStation radioStation = (RadioStation) collectionItemView;
            if (radioStation.getAirTime() != null) {
                AirTime airTime = radioStation.getAirTime();
                int i10 = J.f51137b;
                if (airTime != null) {
                    try {
                        start = airTime.getStart();
                    } catch (Exception unused) {
                        if (airTime != null) {
                            airTime.getStart();
                        }
                        dateFrom = null;
                    }
                } else {
                    start = null;
                }
                dateFrom = Date.from(Instant.parse(start));
                l.d(dateFrom);
            } else {
                dateFrom = null;
            }
            String description = radioStation.getDescription();
            if (radioStation.getEpisodeNumber() != -1) {
                return context.getString(R.string.episode, Integer.valueOf(radioStation.getEpisodeNumber())).toUpperCase();
            }
            if (dateFrom != null) {
                return J.s(context, dateFrom, J.a.MONTH_DAY_YEAR, null).toUpperCase();
            }
            if (description != null && !TextUtils.isEmpty(description)) {
                C4153i c4153i = C4153i.f51285a;
                return Html.fromHtml(description, 0).toString().toUpperCase();
            }
        }
        return collectionItemView.getSecondarySubTitle();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    public static int N(Context context, CollectionItemView collectionItemView) {
        boolean z10;
        if (collectionItemView instanceof RadioStation) {
            RadioStation radioStation = (RadioStation) collectionItemView;
            if (com.apple.android.music.mediaapi.models.RadioStation.StreamingRadioSubType.EPISODE.name().equalsIgnoreCase(radioStation.getStreamingRadioSubType()) || radioStation.getRadioStationTypeId() != RadioStation.StationType.Streaming.typeId) {
                z10 = false;
            } else {
                z10 = true;
            }
        } else {
            z10 = false;
        }
        String strM = M(context, collectionItemView);
        return (z10 || strM == null || strM.isEmpty()) ? 8 : 0;
    }

    public static String O(CollectionItemView collectionItemView) {
        return collectionItemView instanceof RadioShow ? collectionItemView.getDescription() : collectionItemView.getSubTitle();
    }

    public static float P(CollectionItemView collectionItemView, boolean z10) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Resources resources = AppleMusicApplication.a.a().getResources();
        int contentType = collectionItemView.getContentType();
        if (contentType != 4) {
            return contentType != 6 ? resources.getDimension(R.dimen.large_list_playlist_padding) : resources.getDimension(R.dimen.large_list_artist_padding);
        }
        return z10 ? resources.getDimension(R.dimen.large_list_playlist_swiping_padding) : resources.getDimension(R.dimen.large_list_playlist_padding);
    }
}
