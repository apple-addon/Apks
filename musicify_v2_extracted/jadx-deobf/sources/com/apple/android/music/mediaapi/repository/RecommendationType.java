package com.apple.android.music.mediaapi.repository;

import bi.C10076o;
import bi.C10083v;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.model.ForYouModuleType;
import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/RecommendationType;", "", "moduleName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getModuleName", "()Ljava/lang/String;", "TOP_PICKS", "MADE_FOR_YOU", "MOODS_FOR_YOU", ForYouModuleType.NEW_RELEASES, "STATIONS_FOR_YOU", "FRIENDS_ARE_LISTENING_TO", ForYouModuleType.RECENTLY_PLAYED, "APPWIDGET_RECOMMENDATIONS", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class RecommendationType {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ RecommendationType[] $VALUES;
    private final String moduleName;
    public static final RecommendationType TOP_PICKS = new RecommendationType("TOP_PICKS", 0, "top-picks");
    public static final RecommendationType MADE_FOR_YOU = new RecommendationType("MADE_FOR_YOU", 1, "made-for-you");
    public static final RecommendationType MOODS_FOR_YOU = new RecommendationType("MOODS_FOR_YOU", 2, "moods-for-you");
    public static final RecommendationType NEW_RELEASES = new RecommendationType(ForYouModuleType.NEW_RELEASES, 3, "new-releases");
    public static final RecommendationType STATIONS_FOR_YOU = new RecommendationType("STATIONS_FOR_YOU", 4, "stations-for-you");
    public static final RecommendationType FRIENDS_ARE_LISTENING_TO = new RecommendationType("FRIENDS_ARE_LISTENING_TO", 5, "friends-listening");
    public static final RecommendationType RECENTLY_PLAYED = new RecommendationType(ForYouModuleType.RECENTLY_PLAYED, 6, Recommendation.AttributeKind.RECENTLY_PLAYED);
    public static final RecommendationType APPWIDGET_RECOMMENDATIONS = new APPWIDGET_RECOMMENDATIONS("APPWIDGET_RECOMMENDATIONS", 7);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m26487d2 = {"com/apple/android/music/mediaapi/repository/RecommendationType.APPWIDGET_RECOMMENDATIONS", "Lcom/apple/android/music/mediaapi/repository/RecommendationType;", "moduleName", "", "getModuleName", "()Ljava/lang/String;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class APPWIDGET_RECOMMENDATIONS extends RecommendationType {
        public APPWIDGET_RECOMMENDATIONS(String str, int i10) {
            super(str, i10, "", null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence _get_moduleName_$lambda$0(RecommendationType it) {
            C19981l.m26525g(it, "it");
            return it.getModuleName();
        }

        @Override // com.apple.android.music.mediaapi.repository.RecommendationType
        public String getModuleName() {
            return C10083v.m14454j0(C10076o.m14390t(RecommendationType.TOP_PICKS, RecommendationType.MADE_FOR_YOU, RecommendationType.MOODS_FOR_YOU, RecommendationType.NEW_RELEASES, RecommendationType.STATIONS_FOR_YOU, RecommendationType.FRIENDS_ARE_LISTENING_TO), ",", null, null, new C13309b(), 30);
        }
    }

    private static final /* synthetic */ RecommendationType[] $values() {
        return new RecommendationType[]{TOP_PICKS, MADE_FOR_YOU, MOODS_FOR_YOU, NEW_RELEASES, STATIONS_FOR_YOU, FRIENDS_ARE_LISTENING_TO, RECENTLY_PLAYED, APPWIDGET_RECOMMENDATIONS};
    }

    static {
        RecommendationType[] recommendationTypeArr$values = $values();
        $VALUES = recommendationTypeArr$values;
        $ENTRIES = C17167h0.m21477e(recommendationTypeArr$values);
    }

    public /* synthetic */ RecommendationType(String str, int i10, String str2, C19976g c19976g) {
        this(str, i10, str2);
    }

    public static InterfaceC18961a<RecommendationType> getEntries() {
        return $ENTRIES;
    }

    public static RecommendationType valueOf(String str) {
        return (RecommendationType) Enum.valueOf(RecommendationType.class, str);
    }

    public static RecommendationType[] values() {
        return (RecommendationType[]) $VALUES.clone();
    }

    public String getModuleName() {
        return this.moduleName;
    }

    private RecommendationType(String str, int i10, String str2) {
        super(str, i10);
        this.moduleName = str2;
    }
}
