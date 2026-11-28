package com.apple.android.music.mediaapi.network.adapters;

import com.apple.android.music.mediaapi.models.Link;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicVideo;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.model.ForYouModuleType;
import com.apple.android.music.playback.queue.LookupType;
import com.google.android.gms.internal.measurement.C17167h0;
import java.io.Serializable;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p660gk.C18810e;
import p660gk.C18818m;
import p660gk.C18831z;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 \u00192\u00020\u0001:\u0002\u0019\u001aB\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0003J\u001e\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0003J\u0016\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0003J\u0006\u0010\u0016\u001a\u00020\rJ\u0006\u0010\u0017\u001a\u00020\u0011J\u0006\u0010\u0018\u001a\u00020\u0003R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "Ljava/io/Serializable;", "name", "", "targetContent", "Lcom/apple/android/music/mediaapi/network/adapters/TargetContent;", "<init>", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/TargetContent;)V", "offered", "", "Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;", "selected", "addOfferedSuggestion", "", LookupType.ITEM, "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "impressed", "", "previewed", "source", "addSuggestionPreviewed", "addSelectedSuggestion", "clearSuggestionsData", "isSuggestionsDataEmpty", "getRequestBodyWithImpressions", "Companion", "SuggestedSongsSourceName", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlaylistSuggestionData implements Serializable {
    private static final String TAG = "PlaylistSuggestionData";
    private final String name;
    private final Map<String, Map<String, SuggestionImpressions>> offered;
    private final Map<String, SuggestionImpressions> selected;
    private final TargetContent targetContent;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;", "", "id", "", "title", "", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "SUGGESTED", "FAVORITED", "REPLAY", ForYouModuleType.RECENTLY_PLAYED, "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum SuggestedSongsSourceName {
        SUGGESTED(1, "suggested"),
        FAVORITED(2, "recently-favorited"),
        REPLAY(4, Link.FEATURE_REPLAY),
        RECENTLY_PLAYED(5, Recommendation.AttributeKind.RECENTLY_PLAYED);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final int id;
        private final String title;

        SuggestedSongsSourceName(int i10, String str) {
            this.id = i10;
            this.title = str;
        }

        public static InterfaceC18961a<SuggestedSongsSourceName> getEntries() {
            return $ENTRIES;
        }

        public final int getId() {
            return this.id;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    public PlaylistSuggestionData(String str, TargetContent targetContent) {
        C19981l.m26525g(targetContent, "targetContent");
        this.name = str;
        this.targetContent = targetContent;
        this.offered = new LinkedHashMap();
        this.selected = new LinkedHashMap();
    }

    public final void addOfferedSuggestion(MediaEntity item, boolean impressed, boolean previewed, String source) {
        String universalCloudLibraryId;
        C19981l.m26525g(item, "item");
        C19981l.m26525g(source, "source");
        item.getId();
        Attributes attributes = item.getAttributes();
        if (attributes != null) {
            attributes.getName();
        }
        int contentType = item.getContentType();
        String str = "";
        if (contentType == 1 ? (universalCloudLibraryId = ((Song) item).getUniversalCloudLibraryId()) != null || (universalCloudLibraryId = item.getId()) != null : contentType == 2 ? (universalCloudLibraryId = ((MusicVideo) item).getUniversalCloudLibraryId()) != null || (universalCloudLibraryId = item.getId()) != null : (universalCloudLibraryId = item.getId()) != null) {
            str = universalCloudLibraryId;
        }
        Map<String, SuggestionImpressions> linkedHashMap = this.offered.get(source);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        if (!linkedHashMap.containsKey(str)) {
            linkedHashMap.put(str, new SuggestionImpressions(str, item.getType(), new Meta(Boolean.valueOf(impressed), Boolean.valueOf(previewed), source)));
        }
        this.offered.put(source, linkedHashMap);
    }

    public final void addSelectedSuggestion(MediaEntity item, String source) {
        String universalCloudLibraryId;
        C19981l.m26525g(item, "item");
        C19981l.m26525g(source, "source");
        int contentType = item.getContentType();
        String str = "";
        if (contentType == 1 ? (universalCloudLibraryId = ((Song) item).getUniversalCloudLibraryId()) != null || (universalCloudLibraryId = item.getId()) != null : contentType == 2 ? (universalCloudLibraryId = ((MusicVideo) item).getUniversalCloudLibraryId()) != null || (universalCloudLibraryId = item.getId()) != null : (universalCloudLibraryId = item.getId()) != null) {
            str = universalCloudLibraryId;
        }
        if (this.selected.containsKey(str)) {
            this.selected.remove(str);
            return;
        }
        String type = item.getType();
        Boolean bool = Boolean.TRUE;
        this.selected.put(str, new SuggestionImpressions(str, type, new Meta(bool, bool, source)));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0029 A[PHI: r4
      0x0029: PHI (r4v7 java.lang.String) = (r4v1 java.lang.String), (r4v8 java.lang.String), (r4v9 java.lang.String) binds: [B:22:0x004a, B:16:0x0038, B:10:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x003b A[PHI: r0
      0x003b: PHI (r0v7 java.lang.String) = (r0v6 java.lang.String), (r0v14 java.lang.String) binds: [B:20:0x0044, B:14:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    public final void addSuggestionPreviewed(MediaEntity item, boolean previewed, String source) {
        String universalCloudLibraryId;
        String id2;
        SuggestionImpressions suggestionImpressions;
        Meta meta;
        C19981l.m26525g(item, "item");
        C19981l.m26525g(source, "source");
        item.getId();
        Attributes attributes = item.getAttributes();
        if (attributes != null) {
            attributes.getName();
        }
        int contentType = item.getContentType();
        String str = "";
        if (contentType == 1) {
            universalCloudLibraryId = ((Song) item).getUniversalCloudLibraryId();
            if (universalCloudLibraryId == null) {
                id2 = item.getId();
                if (id2 != null) {
                    str = id2;
                }
            } else {
                str = universalCloudLibraryId;
            }
        } else if (contentType != 2) {
            id2 = item.getId();
            if (id2 != null) {
                str = id2;
            }
        } else {
            universalCloudLibraryId = ((MusicVideo) item).getUniversalCloudLibraryId();
            if (universalCloudLibraryId == null) {
                id2 = item.getId();
                if (id2 != null) {
                    str = id2;
                }
            } else {
                str = universalCloudLibraryId;
            }
        }
        Map<String, SuggestionImpressions> linkedHashMap = this.offered.get(source);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        if (linkedHashMap.containsKey(str) && (suggestionImpressions = linkedHashMap.get(str)) != null && (meta = suggestionImpressions.getMeta()) != null) {
            meta.setPreviewed(Boolean.valueOf(previewed));
        }
        this.offered.put(source, linkedHashMap);
    }

    public final void clearSuggestionsData() {
        this.offered.clear();
        this.selected.clear();
    }

    public final String getRequestBodyWithImpressions() {
        Collection<SuggestionImpressions> collectionValues;
        C18831z c18831z = new C18831z();
        String id2 = this.targetContent.getId();
        if (id2 == null || id2.length() == 0) {
            String str = this.name;
            if (str == null) {
                str = " ";
            }
            c18831z.m25080b(C18818m.m25061c(str), "playlistName");
        } else {
            C18831z c18831z2 = new C18831z();
            c18831z2.m25080b(C18818m.m25061c(this.targetContent.getId()), "id");
            c18831z2.m25080b(C18818m.m25061c(this.targetContent.getType()), "type");
            Unit unit = Unit.f64582a;
            c18831z.m25080b(c18831z2.m25079a(), "targetContent");
        }
        C18831z c18831z3 = new C18831z();
        for (String str2 : this.offered.keySet()) {
            C18810e c18810e = new C18810e();
            Map<String, SuggestionImpressions> map = this.offered.get(str2);
            if (map != null && (collectionValues = map.values()) != null) {
                for (SuggestionImpressions suggestionImpressions : collectionValues) {
                    C18831z c18831z4 = new C18831z();
                    c18831z4.m25080b(C18818m.m25061c(suggestionImpressions.getId()), "id");
                    c18831z4.m25080b(C18818m.m25061c(suggestionImpressions.getType()), "type");
                    C18831z c18831z5 = new C18831z();
                    c18831z5.m25080b(C18818m.m25059a(suggestionImpressions.getMeta().getImpressed()), "impressed");
                    c18831z5.m25080b(C18818m.m25059a(suggestionImpressions.getMeta().getPreviewed()), "previewed");
                    Unit unit2 = Unit.f64582a;
                    c18831z4.m25080b(c18831z5.m25079a(), "meta");
                    c18810e.m25055a(c18831z4.m25079a());
                }
            }
            Unit unit3 = Unit.f64582a;
            c18831z3.m25080b(c18810e.m25056b(), str2);
        }
        Unit unit4 = Unit.f64582a;
        c18831z.m25080b(c18831z3.m25079a(), "offered");
        C18810e c18810e2 = new C18810e();
        for (SuggestionImpressions suggestionImpressions2 : this.selected.values()) {
            C18831z c18831z6 = new C18831z();
            c18831z6.m25080b(C18818m.m25061c(suggestionImpressions2.getId()), "id");
            c18831z6.m25080b(C18818m.m25061c(suggestionImpressions2.getType()), "type");
            C18831z c18831z7 = new C18831z();
            c18831z7.m25080b(C18818m.m25061c(suggestionImpressions2.getMeta().getSource()), "source");
            Unit unit5 = Unit.f64582a;
            c18831z6.m25080b(c18831z7.m25079a(), "meta");
            c18810e2.m25055a(c18831z6.m25079a());
        }
        Unit unit6 = Unit.f64582a;
        c18831z.m25080b(c18810e2.m25056b(), "selected");
        return c18831z.m25079a().toString();
    }

    public final boolean isSuggestionsDataEmpty() {
        return this.offered.isEmpty() && this.selected.isEmpty();
    }
}
