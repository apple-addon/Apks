package com.apple.android.music.mediaapi.repository;

import N6.g;
import Nj.G;
import Qj.InterfaceC1832g;
import Sa.C2135i;
import androidx.lifecycle.H;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.pushnotifications.controllers.PushNotificationsService;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p020ai.InterfaceC2824d;
import p020ai.k;
import p020ai.l;
import p020ai.m;
import p042bi.y;
import p044bk.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0004789:J\u0010\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\f\u0010\rJ0\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000eH¦@¢\u0006\u0004\b\u0011\u0010\u0012J>\u0010\u0017\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00142\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000eH¦@¢\u0006\u0004\b\u0017\u0010\u0018J=\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000eH'¢\u0006\u0004\b\u001a\u0010\u001bJC\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00142\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000eH'¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010%\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"H&¢\u0006\u0004\b%\u0010&J+\u0010+\u001a\u00020*2\u0006\u0010!\u001a\u00020 2\u0006\u0010'\u001a\u00020\b2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(H&¢\u0006\u0004\b+\u0010,J?\u00105\u001a\u0002042\u0006\u0010.\u001a\u00020-2\u0006\u0010!\u001a\u00020 2\b\b\u0002\u00100\u001a\u00020/2\n\b\u0002\u00102\u001a\u0004\u0018\u0001012\b\b\u0002\u00103\u001a\u00020/H&¢\u0006\u0004\b5\u00106¨\u0006;"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;", "", "", "reset", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "queryCmd", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "queryEntity", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)Landroidx/lifecycle/H;", "LQj/g;", "queryEntityWithFlow", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)LQj/g;", "", "", "extendedParams", "getGroupResponse", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "type", "", "ids", "queryParams", "getEntitiesWithIds", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "id", "getEntity", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Landroidx/lifecycle/H;", "getEntities", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)Landroidx/lifecycle/H;", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "searchSessionType", "LNj/G;", "scope", "LN6/g;", "mediaLibraryQueryParams", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "createMediaApiSearchSession", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;LNj/G;LN6/g;)Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "mediaApiResponseForSearch", "", "onlyDownloads", "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;", "createMediaApiPlaylistSearchSession", "(LNj/G;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/lang/Boolean;)Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;", "playlistEditSessionType", "", "playlistId", "Lcom/apple/android/medialibrary/results/l;", "svQueryResults", "parentPid", "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;", "createMediaApiPlaylistEditSession", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;LNj/G;JLcom/apple/android/medialibrary/results/l;J)Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;", "CATALOGUE_TYPE", "SearchSessionType", "PlaylistEditSessionType", "GroupType", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface MediaApiRepository {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;", "", "<init>", "(Ljava/lang/String;I)V", "HINTS", "STORE", PushNotificationsService.NOTIFICATIONS_CHANNEL_SOCIAL, "STATIONS", "LOADMOREWITH", "STOREANDSOCIAL", "Companion", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @h
    public enum CATALOGUE_TYPE {
        HINTS,
        STORE,
        SOCIAL,
        STATIONS,
        LOADMOREWITH,
        STOREANDSOCIAL;

        private static final /* synthetic */ p169hi.a $ENTRIES = C4609h0.e(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final k<p044bk.c<Object>> $cachedSerializer$delegate = l.a(m.PUBLICATION, new C2135i(3));

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            private final /* synthetic */ p044bk.c get$cachedSerializer() {
                return (p044bk.c) CATALOGUE_TYPE.$cachedSerializer$delegate.getValue();
            }

            public final p044bk.c<CATALOGUE_TYPE> serializer() {
                return get$cachedSerializer();
            }

            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ p044bk.c _init_$_anonymous_() {
            return L0.a.k("com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE", values());
        }

        public static p169hi.a<CATALOGUE_TYPE> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ MediaApiPlaylistSession createMediaApiPlaylistEditSession$default(MediaApiRepository mediaApiRepository, PlaylistEditSessionType playlistEditSessionType, G g10, long j10, com.apple.android.medialibrary.results.l lVar, long j11, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createMediaApiPlaylistEditSession");
            }
            if ((i10 & 4) != 0) {
                j10 = 0;
            }
            if ((i10 & 8) != 0) {
                lVar = null;
            }
            if ((i10 & 16) != 0) {
                j11 = 0;
            }
            return mediaApiRepository.createMediaApiPlaylistEditSession(playlistEditSessionType, g10, j10, lVar, j11);
        }

        public static /* synthetic */ MediaApiPlaylistSearchSession createMediaApiPlaylistSearchSession$default(MediaApiRepository mediaApiRepository, G g10, MediaApiResponse mediaApiResponse, Boolean bool, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createMediaApiPlaylistSearchSession");
            }
            if ((i10 & 4) != 0) {
                bool = Boolean.FALSE;
            }
            return mediaApiRepository.createMediaApiPlaylistSearchSession(g10, mediaApiResponse, bool);
        }

        public static /* synthetic */ MediaApiSearchSession createMediaApiSearchSession$default(MediaApiRepository mediaApiRepository, SearchSessionType searchSessionType, G g10, g gVar, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createMediaApiSearchSession");
            }
            if ((i10 & 4) != 0) {
                gVar = null;
            }
            return mediaApiRepository.createMediaApiSearchSession(searchSessionType, g10, gVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ H getEntities$default(MediaApiRepository mediaApiRepository, String str, List list, Map map, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEntities");
            }
            if ((i10 & 4) != 0) {
                map = y.f36259a;
            }
            return mediaApiRepository.getEntities(str, list, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object getEntitiesWithIds$default(MediaApiRepository mediaApiRepository, String str, List list, Map map, Continuation continuation, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEntitiesWithIds");
            }
            if ((i10 & 4) != 0) {
                map = y.f36259a;
            }
            return mediaApiRepository.getEntitiesWithIds(str, list, map, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ H getEntity$default(MediaApiRepository mediaApiRepository, String str, String str2, Map map, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEntity");
            }
            if ((i10 & 4) != 0) {
                map = y.f36259a;
            }
            return mediaApiRepository.getEntity(str, str2, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object getGroupResponse$default(MediaApiRepository mediaApiRepository, MediaApiQueryCmd mediaApiQueryCmd, Map map, Continuation continuation, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getGroupResponse");
            }
            if ((i10 & 2) != 0) {
                map = y.f36259a;
            }
            return mediaApiRepository.getGroupResponse(mediaApiQueryCmd, map, continuation);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;", "", "<init>", "(Ljava/lang/String;I)V", "EDITORIAL_GROUPING", "EDITORIAL_GROUPING_BY_ID", "APPLE_CURATOR_ID", "ROOM_ID", "FROM_PATH", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum GroupType {
        EDITORIAL_GROUPING,
        EDITORIAL_GROUPING_BY_ID,
        APPLE_CURATOR_ID,
        ROOM_ID,
        FROM_PATH;

        private static final /* synthetic */ p169hi.a $ENTRIES = C4609h0.e(values());

        public static p169hi.a<GroupType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;", "", "e", "<init>", "(Ljava/lang/String;ILjava/lang/Enum;)V", "getE", "()Ljava/lang/Enum;", "NEW", "EXISTING", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum PlaylistEditSessionType {
        NEW(null, 1, null),
        EXISTING(null, 1, null);

        private static final /* synthetic */ p169hi.a $ENTRIES = C4609h0.e(values());
        private final Enum<?> e;

        PlaylistEditSessionType(Enum r10) {
            this.e = r10;
        }

        public static p169hi.a<PlaylistEditSessionType> getEntries() {
            return $ENTRIES;
        }

        public final Enum<?> getE() {
            return this.e;
        }

        /* synthetic */ PlaylistEditSessionType(Enum r10, int i10, C5263g c5263g) {
            this((i10 & 1) != 0 ? null : r10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "", "e", "<init>", "(Ljava/lang/String;ILjava/lang/Enum;)V", "getE", "()Ljava/lang/Enum;", "LIBRARY", "CATALOGUE", "RECENTLY", "LANDING", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum SearchSessionType {
        LIBRARY(null, 1, null),
        CATALOGUE(null, 1, null),
        RECENTLY(null, 1, null),
        LANDING(null, 1, null);

        private static final /* synthetic */ p169hi.a $ENTRIES = C4609h0.e(values());
        private final Enum<?> e;

        SearchSessionType(Enum r10) {
            this.e = r10;
        }

        public static p169hi.a<SearchSessionType> getEntries() {
            return $ENTRIES;
        }

        public final Enum<?> getE() {
            return this.e;
        }

        /* synthetic */ SearchSessionType(Enum r10, int i10, C5263g c5263g) {
            this((i10 & 1) != 0 ? null : r10);
        }
    }

    MediaApiPlaylistSession createMediaApiPlaylistEditSession(PlaylistEditSessionType playlistEditSessionType, G scope, long playlistId, com.apple.android.medialibrary.results.l svQueryResults, long parentPid);

    MediaApiPlaylistSearchSession createMediaApiPlaylistSearchSession(G scope, MediaApiResponse mediaApiResponseForSearch, Boolean onlyDownloads);

    MediaApiSearchSession createMediaApiSearchSession(SearchSessionType searchSessionType, G scope, g mediaLibraryQueryParams);

    @InterfaceC2824d
    H<MediaApiResponse> getEntities(String type, List<String> ids, Map<String, String> queryParams);

    Object getEntitiesWithIds(String str, List<String> list, Map<String, String> map, Continuation<? super MediaApiResponse> continuation);

    @InterfaceC2824d
    H<MediaApiResponse> getEntity(String type, String id2, Map<String, String> queryParams);

    Object getGroupResponse(MediaApiQueryCmd mediaApiQueryCmd, Map<String, String> map, Continuation<? super MediaApiResponse> continuation);

    H<MediaApiResponse> queryEntity(MediaApiQueryCmd queryCmd);

    InterfaceC1832g<MediaApiResponse> queryEntityWithFlow(MediaApiQueryCmd queryCmd);

    Object reset(Continuation<? super Unit> continuation);
}
