package p829q8;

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
import com.apple.android.music.utils.C15501J;
import com.apple.android.music.utils.C15506L0;
import com.apple.android.music.utils.C15564i;
import com.google.android.exoplayer2.C16311C;
import java.time.Instant;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: q8.H7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21996H7 extends C22014I8 {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f71804c = 0;

    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    /* JADX INFO: renamed from: K */
    public static int m28646K(CollectionItemView collectionItemView) {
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
        String strM28822B = C22245W2.m28822B(collectionItemView);
        return (!z10 || strM28822B == null || strM28822B.isEmpty()) ? 8 : 0;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002b  */
    /* JADX INFO: renamed from: L */
    public static int m28647L(CollectionItemView collectionItemView) {
        boolean z10;
        boolean zIsEmpty = TextUtils.isEmpty(m28650O(collectionItemView));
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

    /* JADX INFO: renamed from: M */
    public static String m28648M(Context context, CollectionItemView collectionItemView) {
        Date dateFrom;
        String start;
        if (collectionItemView instanceof RadioShow) {
            RadioShow radioShow = (RadioShow) collectionItemView;
            return C15506L0.m19369d(radioShow.getStartTime(), radioShow.getEndTime(), Locale.US.equals(Locale.getDefault()), C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK);
        }
        if (collectionItemView instanceof RadioStation) {
            RadioStation radioStation = (RadioStation) collectionItemView;
            if (radioStation.getAirTime() != null) {
                AirTime airTime = radioStation.getAirTime();
                int i10 = C15501J.f52517b;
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
                C19981l.m26522d(dateFrom);
            } else {
                dateFrom = null;
            }
            String description = radioStation.getDescription();
            if (radioStation.getEpisodeNumber() != -1) {
                return context.getString(R.string.episode, Integer.valueOf(radioStation.getEpisodeNumber())).toUpperCase();
            }
            if (dateFrom != null) {
                return C15501J.m19355s(context, dateFrom, C15501J.a.MONTH_DAY_YEAR, null).toUpperCase();
            }
            if (description != null && !TextUtils.isEmpty(description)) {
                C15564i c15564i = C15564i.f52666a;
                return Html.fromHtml(description, 0).toString().toUpperCase();
            }
        }
        return collectionItemView.getSecondarySubTitle();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    /* JADX INFO: renamed from: N */
    public static int m28649N(Context context, CollectionItemView collectionItemView) {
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
        String strM28648M = m28648M(context, collectionItemView);
        return (z10 || strM28648M == null || strM28648M.isEmpty()) ? 8 : 0;
    }

    /* JADX INFO: renamed from: O */
    public static String m28650O(CollectionItemView collectionItemView) {
        return collectionItemView instanceof RadioShow ? collectionItemView.getDescription() : collectionItemView.getSubTitle();
    }

    /* JADX INFO: renamed from: P */
    public static float m28651P(CollectionItemView collectionItemView, boolean z10) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Resources resources = AppleMusicApplication.C10541a.m15193a().getResources();
        int contentType = collectionItemView.getContentType();
        if (contentType != 4) {
            return contentType != 6 ? resources.getDimension(R.dimen.large_list_playlist_padding) : resources.getDimension(R.dimen.large_list_artist_padding);
        }
        return z10 ? resources.getDimension(R.dimen.large_list_playlist_swiping_padding) : resources.getDimension(R.dimen.large_list_playlist_padding);
    }
}
