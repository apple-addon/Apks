package com.apple.android.music.collection.mediaapi.viewmodel;

import Ba.k0;
import Nj.C1699g;
import Nj.D;
import Nj.L0;
import Nj.Y;
import Sb.N2;
import android.os.Bundle;
import androidx.lifecycle.H;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.c0;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.BaseViewModel;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mediaapi.models.LibraryPlaylist;
import com.apple.android.music.mediaapi.models.LibrarySong;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData;
import com.apple.android.music.mediaapi.network.adapters.TargetContent;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.utils.P0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import jk.C;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.G;
import p042bi.C3140d;
import p057cb.F;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\b\u0007\u0018\u0000  \u00012\u00020\u0001:\u0002¡\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b¢\u0006\u0004\b\u0013\u0010\u000fJ\u001b\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b¢\u0006\u0004\b\u0014\u0010\u000fJ\u001b\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b¢\u0006\u0004\b\u0015\u0010\u000fJ?\u0010\u001f\u001a\u00020\u001e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001d\u001a\u00020\u0016¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b¢\u0006\u0004\b!\u0010\u000fJ\r\u0010\"\u001a\u00020\u001e¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u001e¢\u0006\u0004\b(\u0010#J\u000f\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u001eH\u0016¢\u0006\u0004\b,\u0010#J\r\u0010-\u001a\u00020\u001e¢\u0006\u0004\b-\u0010#J\u0011\u0010.\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b.\u0010\u0012J\u001d\u00100\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0/H\u0002¢\u0006\u0004\b0\u00101J\u001d\u00102\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0/H\u0002¢\u0006\u0004\b2\u00101J\u001d\u00106\u001a\b\u0012\u0004\u0012\u00020\r052\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b6\u00107J\u001d\u00108\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0/H\u0002¢\u0006\u0004\b8\u00101J0\u0010=\u001a\b\u0012\u0004\u0012\u00020\r052\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u0001092\b\u0010<\u001a\u0004\u0018\u00010;H\u0082@¢\u0006\u0004\b=\u0010>J\u001d\u0010?\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0/H\u0002¢\u0006\u0004\b?\u00101J&\u0010A\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u0001092\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\r09H\u0082@¢\u0006\u0004\bA\u0010BR\"\u0010C\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR$\u0010J\u001a\u0004\u0018\u00010I8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00020I0P8\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR$\u0010U\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR$\u0010[\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010+\"\u0004\b^\u0010_R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010`R\u0016\u0010\u001d\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010DR$\u0010b\u001a\u0004\u0018\u00010a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010h\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010`\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010l\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010`\u001a\u0004\bl\u0010i\"\u0004\bm\u0010kR$\u0010o\u001a\u0004\u0018\u00010n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\u0018\u0010u\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0018\u0010w\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010VR\u001d\u0010y\u001a\b\u0012\u0004\u0012\u00020x0/8\u0006¢\u0006\f\n\u0004\by\u0010z\u001a\u0004\b{\u00101R\u0016\u0010}\u001a\u00020|8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R&\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180\u007f8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R-\u0010\u0087\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0/8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0085\u0001\u0010\u0081\u0001\u001a\u0005\b\u0086\u0001\u00101R-\u0010\u008a\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0/8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0088\u0001\u0010\u0081\u0001\u001a\u0005\b\u0089\u0001\u00101R-\u0010\u008d\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0/8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u008b\u0001\u0010\u0081\u0001\u001a\u0005\b\u008c\u0001\u00101R-\u0010\u0090\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0/8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u008e\u0001\u0010\u0081\u0001\u001a\u0005\b\u008f\u0001\u00101R%\u0010\u0091\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R%\u0010\u0093\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0092\u0001R%\u0010\u0094\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0092\u0001R%\u0010\u0095\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0092\u0001R&\u0010\u0096\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0096\u0001\u0010`\u001a\u0005\b\u0096\u0001\u0010i\"\u0005\b\u0097\u0001\u0010kR&\u0010\u0098\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0098\u0001\u0010`\u001a\u0005\b\u0098\u0001\u0010i\"\u0005\b\u0099\u0001\u0010kR&\u0010\u009a\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009a\u0001\u0010`\u001a\u0005\b\u009a\u0001\u0010i\"\u0005\b\u009b\u0001\u0010kR&\u0010\u009c\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009c\u0001\u0010`\u001a\u0005\b\u009c\u0001\u0010i\"\u0005\b\u009d\u0001\u0010kR&\u0010\u009e\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009e\u0001\u0010`\u001a\u0005\b\u009e\u0001\u0010i\"\u0005\b\u009f\u0001\u0010k¨\u0006¢\u0001"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;", "Lcom/apple/android/music/common/BaseViewModel;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "Landroidx/lifecycle/H;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getLikedTracksResult", "()Landroidx/lifecycle/H;", "LJ9/a;", "getEditPlaylistSession", "()LJ9/a;", "getRecentlyPlayedTracksResult", "getSuggestedTracksResult", "getReplayTracksResult", "", "pid", "", "isLibraryContext", "Landroid/os/Bundle;", "extra", "existingEntity", "parentPid", "", "setArgs", "(Ljava/lang/Long;ZLandroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;J)V", "createEditSessionForPlaylist", "saveSuggestedItemsImpressions", "()V", "", "progress", "updatePreviewPlayProgress", "(F)V", "refreshTrackModels", "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "getSuggestedSongsImpressionData", "()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "reloadFromCloudServiceEvent", "updateLibrarySectionsEmptyStatus", "getExistingPlaylistSession", "Landroidx/lifecycle/MutableLiveData;", "getSuggestedSongsForPlaylist", "()Landroidx/lifecycle/MutableLiveData;", "getRecentlyPlayedTracks", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "recentlyPlayedResponse", "", "processRecentlyPlayedResponse", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Ljava/util/List;", "getRecentReplayedTracks", "", "data", "", "latestYear", "getLatestReplayMixPlaylist", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserFavoriteTracks", "entities", "queryEntitiesFromServer", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "persistentId", "J", "getPersistentId", "()J", "setPersistentId", "(J)V", "", "playlistItemId", "Ljava/lang/String;", "getPlaylistItemId", "()Ljava/lang/String;", "setPlaylistItemId", "(Ljava/lang/String;)V", "", "selectedItemIds", "Ljava/util/Set;", "getSelectedItemIds", "()Ljava/util/Set;", "itemPreviewed", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getItemPreviewed", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setItemPreviewed", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "suggestionsDataImpressions", "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "getSuggestionsDataImpressions", "setSuggestionsDataImpressions", "(Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;)V", "Z", "LF9/a;", "filterByEntity", "LF9/a;", "getFilterByEntity", "()LF9/a;", "setFilterByEntity", "(LF9/a;)V", "isShowOfflineContentOnly", "()Z", "setShowOfflineContentOnly", "(Z)V", "isAddItemToPlaylist", "setAddItemToPlaylist", "Lcom/apple/android/music/model/CollectionItemView;", "itemToAddToPlaylist", "Lcom/apple/android/music/model/CollectionItemView;", "getItemToAddToPlaylist", "()Lcom/apple/android/music/model/CollectionItemView;", "setItemToAddToPlaylist", "(Lcom/apple/android/music/model/CollectionItemView;)V", "playlistSession", "LJ9/a;", "existingPlaylist", "Lcom/apple/android/music/collection/mediaapi/viewmodel/h;", "errorLiveData", "Landroidx/lifecycle/MutableLiveData;", "getErrorLiveData", "Lw9/a;", "mediaApi", "Lw9/a;", "Landroidx/lifecycle/MediatorLiveData;", "mEditSessionForPlaylistLiveData$delegate", "Lai/k;", "getMEditSessionForPlaylistLiveData", "()Landroidx/lifecycle/MediatorLiveData;", "mEditSessionForPlaylistLiveData", "mTrackSuggestionsResult$delegate", "getMTrackSuggestionsResult", "mTrackSuggestionsResult", "mLikedTracksResult$delegate", "getMLikedTracksResult", "mLikedTracksResult", "mRecentlyPlayedTracksResult$delegate", "getMRecentlyPlayedTracksResult", "mRecentlyPlayedTracksResult", "mReplayTracksResult$delegate", "getMReplayTracksResult", "mReplayTracksResult", "suggestedTracksResult", "Landroidx/lifecycle/H;", "likedTracksResult", "recentlyPlayedResult", "replayTracksResult", "isArtistSectionEmpty", "setArtistSectionEmpty", "isAlbumsSectionEmpty", "setAlbumsSectionEmpty", "isSongsSectionEmpty", "setSongsSectionEmpty", "isPlaylistSectionEmpty", "setPlaylistSectionEmpty", "isRecentlyAddedSectionEmpty", "setRecentlyAddedSectionEmpty", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AddMusicSuggestionsViewModel extends BaseViewModel {
    public static final int $stable = 8;
    private static final String TAG = G.f62970a.b(AddMusicSuggestionsViewModel.class).i();
    private final MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.h> errorLiveData;
    private MediaEntity existingPlaylist;
    private F9.a filterByEntity;
    private boolean isAddItemToPlaylist;
    private boolean isAlbumsSectionEmpty;
    private boolean isArtistSectionEmpty;
    private boolean isLibraryContext;
    private boolean isPlaylistSectionEmpty;
    private boolean isRecentlyAddedSectionEmpty;
    private boolean isShowOfflineContentOnly;
    private boolean isSongsSectionEmpty;
    private MediaEntity itemPreviewed;
    private CollectionItemView itemToAddToPlaylist;
    private final H<List<MediaEntity>> likedTracksResult;

    /* JADX INFO: renamed from: mEditSessionForPlaylistLiveData$delegate, reason: from kotlin metadata */
    private final p020ai.k mEditSessionForPlaylistLiveData;

    /* JADX INFO: renamed from: mLikedTracksResult$delegate, reason: from kotlin metadata */
    private final p020ai.k mLikedTracksResult;

    /* JADX INFO: renamed from: mRecentlyPlayedTracksResult$delegate, reason: from kotlin metadata */
    private final p020ai.k mRecentlyPlayedTracksResult;

    /* JADX INFO: renamed from: mReplayTracksResult$delegate, reason: from kotlin metadata */
    private final p020ai.k mReplayTracksResult;

    /* JADX INFO: renamed from: mTrackSuggestionsResult$delegate, reason: from kotlin metadata */
    private final p020ai.k mTrackSuggestionsResult;
    private InterfaceC6589a mediaApi;
    private long parentPid;
    private long persistentId;
    private String playlistItemId;
    private J9.a playlistSession;
    private final H<List<MediaEntity>> recentlyPlayedResult;
    private final H<List<MediaEntity>> replayTracksResult;
    private final Set<String> selectedItemIds;
    private final H<List<MediaEntity>> suggestedTracksResult;
    private PlaylistSuggestionData suggestionsDataImpressions;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel", f = "AddMusicSuggestionsViewModel.kt", l = {BR.outlineResource}, m = "getLatestReplayMixPlaylist")
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f39348a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f39350c;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f39348a = obj;
            this.f39350c |= Integer.MIN_VALUE;
            return AddMusicSuggestionsViewModel.this.getLatestReplayMixPlaylist(null, null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$getRecentReplayedTracks$1", f = "AddMusicSuggestionsViewModel.kt", l = {BR.maxLevelText, BR.menuItem}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public MutableLiveData f39351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f39352b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Object f39354d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Map<String, String> map, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f39354d = map;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AddMusicSuggestionsViewModel.this.new c(this.f39354d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            MutableLiveData mutableLiveData;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39352b;
            AddMusicSuggestionsViewModel addMusicSuggestionsViewModel = AddMusicSuggestionsViewModel.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                InterfaceC6589a interfaceC6589a = addMusicSuggestionsViewModel.mediaApi;
                this.f39352b = 1;
                obj = interfaceC6589a.j(this.f39354d, this);
                if (obj != aVar) {
                }
                return aVar;
            }
            if (i10 == 1) {
                p020ai.r.b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutableLiveData = this.f39351a;
                p020ai.r.b(obj);
            }
            mutableLiveData.postValue(p042bi.v.O0((Collection) obj));
            return Unit.f62964a;
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            if (mediaApiResponse != null) {
                String unused = AddMusicSuggestionsViewModel.TAG;
                MediaEntity[] data = mediaApiResponse.getData();
                if (data != null && data.length != 0) {
                    MutableLiveData mReplayTracksResult = addMusicSuggestionsViewModel.getMReplayTracksResult();
                    MediaEntity[] data2 = mediaApiResponse.getData();
                    Meta meta = mediaApiResponse.getMeta();
                    Integer latestYear = meta != null ? meta.getLatestYear() : null;
                    this.f39351a = mReplayTracksResult;
                    this.f39352b = 2;
                    obj = addMusicSuggestionsViewModel.getLatestReplayMixPlaylist(data2, latestYear, this);
                    if (obj != aVar) {
                        mutableLiveData = mReplayTracksResult;
                        mutableLiveData.postValue(p042bi.v.O0((Collection) obj));
                    }
                    return aVar;
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$getRecentlyPlayedTracks$1", f = "AddMusicSuggestionsViewModel.kt", l = {BR.isSelectAllChecked}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39355a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Object f39357c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Map<String, String> map, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f39357c = map;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AddMusicSuggestionsViewModel.this.new d(this.f39357c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39355a;
            AddMusicSuggestionsViewModel addMusicSuggestionsViewModel = AddMusicSuggestionsViewModel.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                InterfaceC6589a interfaceC6589a = addMusicSuggestionsViewModel.mediaApi;
                this.f39355a = 1;
                obj = interfaceC6589a.k(this.f39357c, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            if (mediaApiResponse != null) {
                String unused = AddMusicSuggestionsViewModel.TAG;
                List listProcessRecentlyPlayedResponse = addMusicSuggestionsViewModel.processRecentlyPlayedResponse(mediaApiResponse);
                if (!listProcessRecentlyPlayedResponse.isEmpty()) {
                    addMusicSuggestionsViewModel.getMRecentlyPlayedTracksResult().postValue(p042bi.v.O0(listProcessRecentlyPlayedResponse));
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$getSuggestedSongsForPlaylist$1", f = "AddMusicSuggestionsViewModel.kt", l = {BR.isAddMusicMode}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ jk.B f39359b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AddMusicSuggestionsViewModel f39360c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ LinkedHashMap f39361d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AddMusicSuggestionsViewModel addMusicSuggestionsViewModel, LinkedHashMap linkedHashMap, jk.B b10, Continuation continuation) {
            super(2, continuation);
            this.f39359b = b10;
            this.f39360c = addMusicSuggestionsViewModel;
            this.f39361d = linkedHashMap;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f39360c, this.f39361d, this.f39359b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39358a;
            AddMusicSuggestionsViewModel addMusicSuggestionsViewModel = this.f39360c;
            if (i10 == 0) {
                p020ai.r.b(obj);
                jk.B b10 = this.f39359b;
                InterfaceC6589a interfaceC6589a = addMusicSuggestionsViewModel.mediaApi;
                this.f39358a = 1;
                obj = interfaceC6589a.p(this.f39361d, b10, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            MediaApiSuggestedEntitiesResponse mediaApiSuggestedEntitiesResponse = (MediaApiSuggestedEntitiesResponse) obj;
            if (mediaApiSuggestedEntitiesResponse != null) {
                String unused = AddMusicSuggestionsViewModel.TAG;
                if (mediaApiSuggestedEntitiesResponse.getSuggestedEntities() != null) {
                    MediaApiResponse suggestedEntities = mediaApiSuggestedEntitiesResponse.getSuggestedEntities();
                    addMusicSuggestionsViewModel.getMTrackSuggestionsResult().postValue((suggestedEntities == null || (data = suggestedEntities.getData()) == null) ? null : p042bi.n.p0(data));
                    PlaylistSuggestionData suggestionsDataImpressions = addMusicSuggestionsViewModel.getSuggestionsDataImpressions();
                    if (suggestionsDataImpressions != null) {
                        suggestionsDataImpressions.clearSuggestionsData();
                    }
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends p108ei.a implements D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = AddMusicSuggestionsViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$getUserFavoriteTracks$2", f = "AddMusicSuggestionsViewModel.kt", l = {340, 355}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39362a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ N6.f.a f39363b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AddMusicSuggestionsViewModel f39364c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(N6.f.a aVar, AddMusicSuggestionsViewModel addMusicSuggestionsViewModel, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f39363b = aVar;
            this.f39364c = addMusicSuggestionsViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f39363b, this.f39364c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:40:0x00b4, code lost:
        
            if (r9 == r0) goto L41;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 201
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel", f = "AddMusicSuggestionsViewModel.kt", l = {367}, m = "queryEntitiesFromServer")
    public static final class h extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f39365a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f39367c;

        public h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f39365a = obj;
            this.f39367c |= Integer.MIN_VALUE;
            return AddMusicSuggestionsViewModel.this.queryEntitiesFromServer(null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$saveSuggestedItemsImpressions$1", f = "AddMusicSuggestionsViewModel.kt", l = {BR.isLaunchAsLibraryItem}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39368a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ LinkedHashMap f39370c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ jk.B f39371d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(LinkedHashMap linkedHashMap, jk.B b10, Continuation continuation) {
            super(2, continuation);
            this.f39370c = linkedHashMap;
            this.f39371d = b10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AddMusicSuggestionsViewModel.this.new i(this.f39370c, this.f39371d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39368a;
            AddMusicSuggestionsViewModel addMusicSuggestionsViewModel = AddMusicSuggestionsViewModel.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                InterfaceC6589a interfaceC6589a = addMusicSuggestionsViewModel.mediaApi;
                this.f39368a = 1;
                obj = interfaceC6589a.p(this.f39370c, this.f39371d, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            if (((MediaApiSuggestedEntitiesResponse) obj) != null) {
                String unused = AddMusicSuggestionsViewModel.TAG;
                PlaylistSuggestionData suggestionsDataImpressions = addMusicSuggestionsViewModel.getSuggestionsDataImpressions();
                if (suggestionsDataImpressions != null) {
                    suggestionsDataImpressions.clearSuggestionsData();
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends p108ei.a implements D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = AddMusicSuggestionsViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$updateLibrarySectionsEmptyStatus$2", f = "AddMusicSuggestionsViewModel.kt", l = {BR.startMargin, BR.startTime, BR.stationProviderName, BR.stationSubTitle, BR.stationTitle}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public AddMusicSuggestionsViewModel f39372a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f39373b;

        public k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AddMusicSuggestionsViewModel.this.new k(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((k) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x008a  */
        /* JADX WARN: Code duplicated, block: B:31:0x00a5  */
        /* JADX WARN: Code duplicated, block: B:35:0x00be  */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Exception {
            AddMusicSuggestionsViewModel addMusicSuggestionsViewModel;
            AddMusicSuggestionsViewModel addMusicSuggestionsViewModel2;
            AddMusicSuggestionsViewModel addMusicSuggestionsViewModel3;
            AddMusicSuggestionsViewModel addMusicSuggestionsViewModel4;
            AddMusicSuggestionsViewModel addMusicSuggestionsViewModel5;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39373b;
            AddMusicSuggestionsViewModel addMusicSuggestionsViewModel6 = AddMusicSuggestionsViewModel.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                p522zh.m<Boolean> mVarIsEntityEmpty = LibraryQueryHelper.isEntityEmpty(LibrarySections.ARTISTS, false, true, true, true);
                this.f39372a = addMusicSuggestionsViewModel6;
                this.f39373b = 1;
                obj = P0.a(mVarIsEntityEmpty, this);
                if (obj != aVar) {
                    addMusicSuggestionsViewModel = addMusicSuggestionsViewModel6;
                }
                return aVar;
            }
            if (i10 == 1) {
                addMusicSuggestionsViewModel = this.f39372a;
                p020ai.r.b(obj);
            } else {
                if (i10 == 2) {
                    addMusicSuggestionsViewModel2 = this.f39372a;
                    p020ai.r.b(obj);
                    addMusicSuggestionsViewModel2.setAlbumsSectionEmpty(((Boolean) obj).booleanValue());
                    p522zh.m<Boolean> mVarIsEntityEmpty2 = LibraryQueryHelper.isEntityEmpty(LibrarySections.SONGS, false, true, true, true);
                    this.f39372a = addMusicSuggestionsViewModel6;
                    this.f39373b = 3;
                    obj = P0.a(mVarIsEntityEmpty2, this);
                    if (obj != aVar) {
                        addMusicSuggestionsViewModel3 = addMusicSuggestionsViewModel6;
                        addMusicSuggestionsViewModel3.setSongsSectionEmpty(((Boolean) obj).booleanValue());
                        p522zh.m<Boolean> mVarIsEntityEmpty3 = LibraryQueryHelper.isEntityEmpty(LibrarySections.PLAYLISTS, false, false, true, true);
                        this.f39372a = addMusicSuggestionsViewModel6;
                        this.f39373b = 4;
                        obj = P0.a(mVarIsEntityEmpty3, this);
                        if (obj != aVar) {
                            addMusicSuggestionsViewModel4 = addMusicSuggestionsViewModel6;
                            addMusicSuggestionsViewModel4.setPlaylistSectionEmpty(((Boolean) obj).booleanValue());
                            p522zh.m<Boolean> mVarIsRecentlyAddedEmpty = LibraryQueryHelper.isRecentlyAddedEmpty();
                            this.f39372a = addMusicSuggestionsViewModel6;
                            this.f39373b = 5;
                            obj = P0.a(mVarIsRecentlyAddedEmpty, this);
                            if (obj != aVar) {
                                addMusicSuggestionsViewModel5 = addMusicSuggestionsViewModel6;
                            }
                        }
                    }
                    return aVar;
                }
                if (i10 == 3) {
                    addMusicSuggestionsViewModel3 = this.f39372a;
                    p020ai.r.b(obj);
                    addMusicSuggestionsViewModel3.setSongsSectionEmpty(((Boolean) obj).booleanValue());
                    p522zh.m<Boolean> mVarIsEntityEmpty4 = LibraryQueryHelper.isEntityEmpty(LibrarySections.PLAYLISTS, false, false, true, true);
                    this.f39372a = addMusicSuggestionsViewModel6;
                    this.f39373b = 4;
                    obj = P0.a(mVarIsEntityEmpty4, this);
                    if (obj != aVar) {
                        addMusicSuggestionsViewModel4 = addMusicSuggestionsViewModel6;
                        addMusicSuggestionsViewModel4.setPlaylistSectionEmpty(((Boolean) obj).booleanValue());
                        p522zh.m<Boolean> mVarIsRecentlyAddedEmpty2 = LibraryQueryHelper.isRecentlyAddedEmpty();
                        this.f39372a = addMusicSuggestionsViewModel6;
                        this.f39373b = 5;
                        obj = P0.a(mVarIsRecentlyAddedEmpty2, this);
                        if (obj != aVar) {
                            addMusicSuggestionsViewModel5 = addMusicSuggestionsViewModel6;
                        }
                    }
                    return aVar;
                }
                if (i10 == 4) {
                    addMusicSuggestionsViewModel4 = this.f39372a;
                    p020ai.r.b(obj);
                    addMusicSuggestionsViewModel4.setPlaylistSectionEmpty(((Boolean) obj).booleanValue());
                    p522zh.m<Boolean> mVarIsRecentlyAddedEmpty3 = LibraryQueryHelper.isRecentlyAddedEmpty();
                    this.f39372a = addMusicSuggestionsViewModel6;
                    this.f39373b = 5;
                    obj = P0.a(mVarIsRecentlyAddedEmpty3, this);
                    if (obj != aVar) {
                        addMusicSuggestionsViewModel5 = addMusicSuggestionsViewModel6;
                    }
                    return aVar;
                }
                if (i10 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                addMusicSuggestionsViewModel5 = this.f39372a;
                p020ai.r.b(obj);
            }
            addMusicSuggestionsViewModel5.setRecentlyAddedSectionEmpty(((Boolean) obj).booleanValue());
            String unused = AddMusicSuggestionsViewModel.TAG;
            addMusicSuggestionsViewModel6.getIsArtistSectionEmpty();
            addMusicSuggestionsViewModel6.getIsAlbumsSectionEmpty();
            addMusicSuggestionsViewModel6.getIsSongsSectionEmpty();
            addMusicSuggestionsViewModel6.getIsPlaylistSectionEmpty();
            addMusicSuggestionsViewModel6.getIsRecentlyAddedSectionEmpty();
            return Unit.f62964a;
            addMusicSuggestionsViewModel.setArtistSectionEmpty(((Boolean) obj).booleanValue());
            p522zh.m<Boolean> mVarIsEntityEmpty5 = LibraryQueryHelper.isEntityEmpty(LibrarySections.ALBUMS, false, true, true, true);
            this.f39372a = addMusicSuggestionsViewModel6;
            this.f39373b = 2;
            obj = P0.a(mVarIsEntityEmpty5, this);
            if (obj != aVar) {
                addMusicSuggestionsViewModel2 = addMusicSuggestionsViewModel6;
                addMusicSuggestionsViewModel2.setAlbumsSectionEmpty(((Boolean) obj).booleanValue());
                p522zh.m<Boolean> mVarIsEntityEmpty6 = LibraryQueryHelper.isEntityEmpty(LibrarySections.SONGS, false, true, true, true);
                this.f39372a = addMusicSuggestionsViewModel6;
                this.f39373b = 3;
                obj = P0.a(mVarIsEntityEmpty6, this);
                if (obj != aVar) {
                    addMusicSuggestionsViewModel3 = addMusicSuggestionsViewModel6;
                    addMusicSuggestionsViewModel3.setSongsSectionEmpty(((Boolean) obj).booleanValue());
                    p522zh.m<Boolean> mVarIsEntityEmpty7 = LibraryQueryHelper.isEntityEmpty(LibrarySections.PLAYLISTS, false, false, true, true);
                    this.f39372a = addMusicSuggestionsViewModel6;
                    this.f39373b = 4;
                    obj = P0.a(mVarIsEntityEmpty7, this);
                    if (obj != aVar) {
                        addMusicSuggestionsViewModel4 = addMusicSuggestionsViewModel6;
                        addMusicSuggestionsViewModel4.setPlaylistSectionEmpty(((Boolean) obj).booleanValue());
                        p522zh.m<Boolean> mVarIsRecentlyAddedEmpty4 = LibraryQueryHelper.isRecentlyAddedEmpty();
                        this.f39372a = addMusicSuggestionsViewModel6;
                        this.f39373b = 5;
                        obj = P0.a(mVarIsRecentlyAddedEmpty4, this);
                        if (obj != aVar) {
                            addMusicSuggestionsViewModel5 = addMusicSuggestionsViewModel6;
                            addMusicSuggestionsViewModel5.setRecentlyAddedSectionEmpty(((Boolean) obj).booleanValue());
                            String unused2 = AddMusicSuggestionsViewModel.TAG;
                            addMusicSuggestionsViewModel6.getIsArtistSectionEmpty();
                            addMusicSuggestionsViewModel6.getIsAlbumsSectionEmpty();
                            addMusicSuggestionsViewModel6.getIsSongsSectionEmpty();
                            addMusicSuggestionsViewModel6.getIsPlaylistSectionEmpty();
                            addMusicSuggestionsViewModel6.getIsRecentlyAddedSectionEmpty();
                            return Unit.f62964a;
                        }
                    }
                }
            }
            return aVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddMusicSuggestionsViewModel(com.apple.android.music.viewmodel.a activityLevelAttributesReaderInterface, com.apple.android.music.viewmodel.a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, com.apple.android.music.viewmodel.c notifyActivityOfChanges) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        kotlin.jvm.internal.l.g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        kotlin.jvm.internal.l.g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        kotlin.jvm.internal.l.g(notifyActivityOfChanges, "notifyActivityOfChanges");
        this.playlistItemId = "";
        this.selectedItemIds = new LinkedHashSet();
        this.errorLiveData = new MutableLiveData<>();
        this.mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
        this.mEditSessionForPlaylistLiveData = p020ai.l.b(new Q7.f(3));
        this.mTrackSuggestionsResult = p020ai.l.b(new F(1));
        this.mLikedTracksResult = p020ai.l.b(new com.apple.android.music.collection.mediaapi.viewmodel.c(0));
        this.mRecentlyPlayedTracksResult = p020ai.l.b(new com.apple.android.music.collection.mediaapi.viewmodel.d(0));
        this.mReplayTracksResult = p020ai.l.b(new k0(2));
        this.suggestedTracksResult = Transformations.b(getMEditSessionForPlaylistLiveData(), new C3140d(this, 1));
        this.likedTracksResult = Transformations.b(getMEditSessionForPlaylistLiveData(), new M0.s(this, 5));
        this.recentlyPlayedResult = Transformations.b(getMReplayTracksResult(), new Y9.i(this, 3));
        this.replayTracksResult = Transformations.b(getMEditSessionForPlaylistLiveData(), new N2(this, 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createEditSessionForPlaylist$lambda$9(AddMusicSuggestionsViewModel addMusicSuggestionsViewModel, H h3, MediaApiResponse mediaApiResponse) {
        MediaApiResponse mediaApiResponse2;
        MediaEntity mediaEntity;
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaApiResponse == null || mediaLibraryD0 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
            mediaApiResponse2 = mediaApiResponse;
            addMusicSuggestionsViewModel.errorLiveData.postValue(com.apple.android.music.collection.mediaapi.viewmodel.h.GENERIC_ERROR_WITHOUT_RETRY);
            addMusicSuggestionsViewModel.getMEditSessionForPlaylistLiveData().postValue(Boolean.FALSE);
        } else {
            J9.a.b bVar = J9.a.b.EXISTING;
            L0 l0C = Gj.p.c();
            Xj.c cVar = Y.f13596a;
            mediaApiResponse2 = mediaApiResponse;
            addMusicSuggestionsViewModel.playlistSession = new I9.d(bVar, Nj.H.a(ei.e.a.C0675a.c(l0C, Uj.q.f22955a.z0())), mediaApiResponse2, addMusicSuggestionsViewModel.persistentId, null, null, mediaLibraryD0, 48);
            addMusicSuggestionsViewModel.getMEditSessionForPlaylistLiveData().postValue(Boolean.TRUE);
            MediaEntity[] data = mediaApiResponse2.getData();
            addMusicSuggestionsViewModel.playlistItemId = (data == null || (mediaEntity = (MediaEntity) p042bi.n.S(data)) == null) ? null : mediaEntity.getId();
        }
        if (mediaApiResponse2 != null && mediaApiResponse2.isCommandCompleted()) {
            addMusicSuggestionsViewModel.getMEditSessionForPlaylistLiveData().removeSource(h3);
        }
        return Unit.f62964a;
    }

    private final J9.a getExistingPlaylistSession() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return AppleMusicApplication.a.c().f37876H;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:49:0x00be  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getLatestReplayMixPlaylist(MediaEntity[] mediaEntityArr, Integer num, Continuation<? super List<? extends MediaEntity>> continuation) {
        b bVar;
        MediaEntity mediaEntity;
        MediaApiResponse mediaApiResponse;
        Relationship relationship;
        MediaEntity[] entities;
        MediaEntity mediaEntity2;
        MediaEntity[] entities2;
        Map<String, Relationship> relationships;
        MediaEntity[] data;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f39350c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f39350c = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objB0 = bVar.f39348a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = bVar.f39350c;
        Iterable iterableM0 = p042bi.x.f36258a;
        Relationship relationship2 = null;
        if (i11 == 0) {
            p020ai.r.b(objB0);
            if (mediaEntityArr != null && mediaEntityArr.length != 0) {
                int length = mediaEntityArr.length - 1;
                while (true) {
                    if (-1 < length) {
                        MediaEntity mediaEntity3 = mediaEntityArr[length];
                        Attributes attributes = mediaEntity3.getAttributes();
                        if (kotlin.jvm.internal.l.c(attributes != null ? attributes.getYear() : null, num)) {
                            Map<String, Relationship> relationships2 = mediaEntity3.getRelationships();
                            if (relationships2 != null && (relationship = relationships2.get(Relationship.PLAYLIST_RELATIONSHIP_KEY)) != null && (entities = relationship.getEntities()) != null) {
                                mediaEntity = (MediaEntity) p042bi.n.W(0, entities);
                                break;
                            }
                            break;
                        }
                        length--;
                    }
                    mediaEntity = null;
                    break;
                }
                if (mediaEntity != null) {
                    Map mapS = p042bi.H.s(new Pair("extend[songs]", "preview"), new Pair("include", "tracks"));
                    String id2 = mediaEntity.getId();
                    if (id2 != null) {
                        InterfaceC6589a interfaceC6589a = this.mediaApi;
                        String type = Type.PLAYLISTS.getType();
                        bVar.f39350c = 1;
                        objB0 = interfaceC6589a.b0(bVar, type, id2, mapS);
                        if (objB0 == aVar) {
                            return aVar;
                        }
                    } else {
                        mediaApiResponse = null;
                    }
                    if (mediaApiResponse != null || (data = mediaApiResponse.getData()) == null) {
                        mediaEntity2 = null;
                    } else {
                        mediaEntity2 = (MediaEntity) p042bi.n.W(0, data);
                    }
                    if (mediaEntity2 != null && (relationships = mediaEntity2.getRelationships()) != null) {
                        relationship2 = relationships.get("tracks");
                    }
                    if (relationship2 != null && (entities2 = relationship2.getEntities()) != null) {
                        iterableM0 = p042bi.n.m0(entities2);
                    }
                }
            }
            List listP0 = p042bi.v.P0(iterableM0);
            Collections.shuffle(listP0);
            return listP0;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p020ai.r.b(objB0);
        mediaApiResponse = (MediaApiResponse) objB0;
        if (mediaApiResponse != null) {
            mediaEntity2 = null;
        } else {
            mediaEntity2 = null;
        }
        if (mediaEntity2 != null) {
            relationship2 = relationships.get("tracks");
        }
        if (relationship2 != null) {
            iterableM0 = p042bi.n.m0(entities2);
        }
        List listP1 = p042bi.v.P0(iterableM0);
        Collections.shuffle(listP1);
        return listP1;
    }

    private final MediatorLiveData<Boolean> getMEditSessionForPlaylistLiveData() {
        return (MediatorLiveData) this.mEditSessionForPlaylistLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<List<MediaEntity>> getMLikedTracksResult() {
        return (MutableLiveData) this.mLikedTracksResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<List<MediaEntity>> getMRecentlyPlayedTracksResult() {
        return (MutableLiveData) this.mRecentlyPlayedTracksResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<List<MediaEntity>> getMReplayTracksResult() {
        return (MutableLiveData) this.mReplayTracksResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<List<MediaEntity>> getMTrackSuggestionsResult() {
        return (MutableLiveData) this.mTrackSuggestionsResult.getValue();
    }

    private final MutableLiveData<List<MediaEntity>> getRecentReplayedTracks() {
        Map mapS = p042bi.H.s(new Pair("fields[music-summaries]", "year,period"), new Pair("period", "year"));
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b, null, new c(mapS, null), 2);
        return getMReplayTracksResult();
    }

    private final MutableLiveData<List<MediaEntity>> getRecentlyPlayedTracks() {
        Map mapS = p042bi.H.s(new Pair("limit", "20"), new Pair("types", "songs,library-songs"), new Pair("extend[songs]", "previews"), new Pair("include[library-songs]", Relationship.CATALOG_RELATIONSHIP_KEY));
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b, null, new d(mapS, null), 2);
        return getMRecentlyPlayedTracksResult();
    }

    private final MutableLiveData<List<MediaEntity>> getSuggestedSongsForPlaylist() {
        String requestBodyWithImpressions;
        Attributes attributes;
        LinkedHashMap linkedHashMapT = p042bi.H.t(new Pair("limit", "25"), new Pair("types", "songs"), new Pair("contexts", "playlist-suggested-songs"), new Pair("platform", "android"));
        if (getMTrackSuggestionsResult().getValue() != null) {
            return getMTrackSuggestionsResult();
        }
        MediaEntity mediaEntity = this.existingPlaylist;
        String universalCloudLibraryId = mediaEntity != null ? mediaEntity.getUniversalCloudLibraryId() : null;
        if (this.suggestionsDataImpressions == null) {
            MediaEntity mediaEntity2 = this.existingPlaylist;
            this.suggestionsDataImpressions = new PlaylistSuggestionData((mediaEntity2 == null || (attributes = mediaEntity2.getAttributes()) == null) ? null : attributes.getName(), new TargetContent(universalCloudLibraryId, "playlists"));
        }
        PlaylistSuggestionData playlistSuggestionData = this.suggestionsDataImpressions;
        if (playlistSuggestionData == null || (requestBodyWithImpressions = playlistSuggestionData.getRequestBodyWithImpressions()) == null) {
            return getMTrackSuggestionsResult();
        }
        Pattern pattern = jk.w.f61470e;
        jk.B b10 = C.a.b(requestBodyWithImpressions, jk.w.a.b(AppleHeaderName.ContentTypeApplicationJson));
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b, null, new e(this, linkedHashMapT, b10, null), 2);
        return getMTrackSuggestionsResult();
    }

    private final MutableLiveData<List<MediaEntity>> getUserFavoriteTracks() {
        N6.f.a aVar = new N6.f.a();
        aVar.f13179d = N6.g.b.Liked;
        aVar.c(N6.g.c.MediaTypeSong);
        aVar.f13181f = false;
        aVar.f13176a = new N6.l(N6.l.a.BY_ENTITY_LIKE_DATE, N6.l.b.DESCENDING_ORDER);
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(new f(D.a.f13561a)), null, new g(aVar, this, null), 2);
        return getMLikedTracksResult();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H likedTracksResult$lambda$6(AddMusicSuggestionsViewModel addMusicSuggestionsViewModel, Boolean bool) {
        return addMusicSuggestionsViewModel.getUserFavoriteTracks();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediatorLiveData mEditSessionForPlaylistLiveData_delegate$lambda$0() {
        return new MediatorLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData mLikedTracksResult_delegate$lambda$2() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData mRecentlyPlayedTracksResult_delegate$lambda$3() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData mReplayTracksResult_delegate$lambda$4() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData mTrackSuggestionsResult_delegate$lambda$1() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<MediaEntity> processRecentlyPlayedResponse(MediaApiResponse recentlyPlayedResponse) {
        Relationship relationship;
        MediaEntity[] entities;
        ArrayList arrayList = new ArrayList();
        MediaEntity[] data = recentlyPlayedResponse.getData();
        if (data != null) {
            for (MediaEntity mediaEntity : data) {
                if (mediaEntity instanceof LibrarySong) {
                    Map<String, Relationship> relationships = mediaEntity.getRelationships();
                    MediaEntity mediaEntity2 = (relationships == null || (relationship = relationships.get(Relationship.CATALOG_RELATIONSHIP_KEY)) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) p042bi.n.W(0, entities);
                    if (mediaEntity2 != null) {
                        arrayList.add(mediaEntity2);
                    }
                } else {
                    arrayList.add(mediaEntity);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object queryEntitiesFromServer(MediaEntity[] mediaEntityArr, Continuation<? super MediaEntity[]> continuation) {
        h hVar;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i10 = hVar.f39367c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f39367c = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        Object objH = hVar.f39365a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = hVar.f39367c;
        if (i11 == 0) {
            p020ai.r.b(objH);
            ArrayList arrayList = new ArrayList(mediaEntityArr.length);
            for (MediaEntity mediaEntity : mediaEntityArr) {
                arrayList.add(mediaEntity.getId());
            }
            ArrayList arrayListZ = p042bi.v.Z(p042bi.v.M0(arrayList));
            InterfaceC6589a interfaceC6589a = this.mediaApi;
            String type = Type.SONGS.getType();
            hVar.f39367c = 1;
            objH = interfaceC6589a.H(type, arrayListZ, p042bi.y.f36259a, hVar);
            if (objH == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objH);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objH;
        if (mediaApiResponse != null) {
            return mediaApiResponse.getData();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H recentlyPlayedResult$lambda$7(AddMusicSuggestionsViewModel addMusicSuggestionsViewModel, List list) {
        return addMusicSuggestionsViewModel.getRecentlyPlayedTracks();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H replayTracksResult$lambda$8(AddMusicSuggestionsViewModel addMusicSuggestionsViewModel, Boolean bool) {
        return addMusicSuggestionsViewModel.getRecentReplayedTracks();
    }

    public static /* synthetic */ void setArgs$default(AddMusicSuggestionsViewModel addMusicSuggestionsViewModel, Long l, boolean z10, Bundle bundle, MediaEntity mediaEntity, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        boolean z11 = z10;
        if ((i10 & 16) != 0) {
            j10 = 0;
        }
        addMusicSuggestionsViewModel.setArgs(l, z11, bundle, mediaEntity, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H suggestedTracksResult$lambda$5(AddMusicSuggestionsViewModel addMusicSuggestionsViewModel, Boolean bool) {
        return addMusicSuggestionsViewModel.getSuggestedSongsForPlaylist();
    }

    public final H<Boolean> createEditSessionForPlaylist() {
        J9.a existingPlaylistSession = getExistingPlaylistSession();
        this.playlistSession = existingPlaylistSession;
        if (existingPlaylistSession == null) {
            LibraryPlaylist libraryPlaylist = new LibraryPlaylist(this.persistentId);
            N6.f.a aVar = new N6.f.a();
            aVar.f13181f = false;
            aVar.f13160r = true;
            H hQueryEntity = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntity(new MediaApiQueryCmd.Builder().forEntity(libraryPlaylist).withMediaLibraryQueryParams(new N6.f(aVar)).withSources(G.b.m(2)).withMergeStrategy(G.b.m(1)).withQueryResults(true).build());
            getMEditSessionForPlaylistLiveData().addSource(hQueryEntity, new AddMusicSuggestionsViewModel$sam$androidx_lifecycle_Observer$0(new M0.m(this, 1, hQueryEntity)));
        } else {
            getMEditSessionForPlaylistLiveData().postValue(Boolean.TRUE);
        }
        return getMEditSessionForPlaylistLiveData();
    }

    /* JADX INFO: renamed from: getEditPlaylistSession, reason: from getter */
    public final J9.a getPlaylistSession() {
        return this.playlistSession;
    }

    public final MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.h> getErrorLiveData() {
        return this.errorLiveData;
    }

    public final F9.a getFilterByEntity() {
        return this.filterByEntity;
    }

    public final MediaEntity getItemPreviewed() {
        return this.itemPreviewed;
    }

    public final CollectionItemView getItemToAddToPlaylist() {
        return this.itemToAddToPlaylist;
    }

    public final H<List<MediaEntity>> getLikedTracksResult() {
        return this.likedTracksResult;
    }

    public final long getPersistentId() {
        return this.persistentId;
    }

    public final String getPlaylistItemId() {
        return this.playlistItemId;
    }

    public final H<List<MediaEntity>> getRecentlyPlayedTracksResult() {
        return this.recentlyPlayedResult;
    }

    public final H<List<MediaEntity>> getReplayTracksResult() {
        return this.replayTracksResult;
    }

    public final Set<String> getSelectedItemIds() {
        return this.selectedItemIds;
    }

    /* JADX INFO: renamed from: getSuggestedSongsImpressionData, reason: from getter */
    public final PlaylistSuggestionData getSuggestionsDataImpressions() {
        return this.suggestionsDataImpressions;
    }

    public final H<List<MediaEntity>> getSuggestedTracksResult() {
        return this.suggestedTracksResult;
    }

    public final PlaylistSuggestionData getSuggestionsDataImpressions() {
        return this.suggestionsDataImpressions;
    }

    /* JADX INFO: renamed from: isAddItemToPlaylist, reason: from getter */
    public final boolean getIsAddItemToPlaylist() {
        return this.isAddItemToPlaylist;
    }

    /* JADX INFO: renamed from: isAlbumsSectionEmpty, reason: from getter */
    public final boolean getIsAlbumsSectionEmpty() {
        return this.isAlbumsSectionEmpty;
    }

    /* JADX INFO: renamed from: isArtistSectionEmpty, reason: from getter */
    public final boolean getIsArtistSectionEmpty() {
        return this.isArtistSectionEmpty;
    }

    /* JADX INFO: renamed from: isPlaylistSectionEmpty, reason: from getter */
    public final boolean getIsPlaylistSectionEmpty() {
        return this.isPlaylistSectionEmpty;
    }

    /* JADX INFO: renamed from: isRecentlyAddedSectionEmpty, reason: from getter */
    public final boolean getIsRecentlyAddedSectionEmpty() {
        return this.isRecentlyAddedSectionEmpty;
    }

    /* JADX INFO: renamed from: isShowOfflineContentOnly, reason: from getter */
    public final boolean getIsShowOfflineContentOnly() {
        return this.isShowOfflineContentOnly;
    }

    /* JADX INFO: renamed from: isSongsSectionEmpty, reason: from getter */
    public final boolean getIsSongsSectionEmpty() {
        return this.isSongsSectionEmpty;
    }

    public final void refreshTrackModels() {
        getMTrackSuggestionsResult().postValue(getMTrackSuggestionsResult().getValue());
        getMLikedTracksResult().postValue(getMLikedTracksResult().getValue());
        getMRecentlyPlayedTracksResult().postValue(getMRecentlyPlayedTracksResult().getValue());
    }

    @Override // com.apple.android.music.common.BaseViewModel
    public void reloadFromCloudServiceEvent() {
        Nj.H.g(c0.a(this));
        if (Nj.H.g(c0.a(this))) {
            updateLibrarySectionsEmptyStatus();
        }
    }

    public final void saveSuggestedItemsImpressions() {
        String requestBodyWithImpressions;
        PlaylistSuggestionData playlistSuggestionData = this.suggestionsDataImpressions;
        if (playlistSuggestionData == null || playlistSuggestionData.isSuggestionsDataEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMapT = p042bi.H.t(new Pair("types", "songs"), new Pair("action", "save"), new Pair("contexts", "playlist-suggested-songs"), new Pair("platform", "android"));
        PlaylistSuggestionData playlistSuggestionData2 = this.suggestionsDataImpressions;
        if (playlistSuggestionData2 == null || (requestBodyWithImpressions = playlistSuggestionData2.getRequestBodyWithImpressions()) == null) {
            return;
        }
        Pattern pattern = jk.w.f61470e;
        jk.B b10 = C.a.b(requestBodyWithImpressions, jk.w.a.b(AppleHeaderName.ContentTypeApplicationJson));
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b, null, new i(linkedHashMapT, b10, null), 2);
    }

    public final void setAddItemToPlaylist(boolean z10) {
        this.isAddItemToPlaylist = z10;
    }

    public final void setAlbumsSectionEmpty(boolean z10) {
        this.isAlbumsSectionEmpty = z10;
    }

    public final void setArgs(Long pid, boolean isLibraryContext, Bundle extra, MediaEntity existingEntity, long parentPid) {
        this.persistentId = pid != null ? pid.longValue() : 0L;
        this.existingPlaylist = existingEntity;
        this.isAddItemToPlaylist = isLibraryContext;
        if (extra != null) {
            this.isLibraryContext = isLibraryContext;
            this.isAddItemToPlaylist = extra.getBoolean("intent_key_add_item_to_playlist_in_mode", false);
            Serializable serializable = extra.getSerializable("intent_key_add_item_to_playlist");
            this.itemToAddToPlaylist = serializable instanceof CollectionItemView ? (CollectionItemView) serializable : null;
            this.filterByEntity = (F9.a) extra.getParcelable("intent_key_filter_by_entity");
            this.isShowOfflineContentOnly = extra.getBoolean("intent_key_library_downloaded_music");
            Serializable serializable2 = extra.getSerializable("intent_key_suggested_tracks_impressions");
            this.suggestionsDataImpressions = serializable2 instanceof PlaylistSuggestionData ? (PlaylistSuggestionData) serializable2 : null;
        }
        this.parentPid = parentPid;
    }

    public final void setArtistSectionEmpty(boolean z10) {
        this.isArtistSectionEmpty = z10;
    }

    public final void setFilterByEntity(F9.a aVar) {
        this.filterByEntity = aVar;
    }

    public final void setItemPreviewed(MediaEntity mediaEntity) {
        this.itemPreviewed = mediaEntity;
    }

    public final void setItemToAddToPlaylist(CollectionItemView collectionItemView) {
        this.itemToAddToPlaylist = collectionItemView;
    }

    public final void setPersistentId(long j10) {
        this.persistentId = j10;
    }

    public final void setPlaylistItemId(String str) {
        this.playlistItemId = str;
    }

    public final void setPlaylistSectionEmpty(boolean z10) {
        this.isPlaylistSectionEmpty = z10;
    }

    public final void setRecentlyAddedSectionEmpty(boolean z10) {
        this.isRecentlyAddedSectionEmpty = z10;
    }

    public final void setShowOfflineContentOnly(boolean z10) {
        this.isShowOfflineContentOnly = z10;
    }

    public final void setSongsSectionEmpty(boolean z10) {
        this.isSongsSectionEmpty = z10;
    }

    public final void setSuggestionsDataImpressions(PlaylistSuggestionData playlistSuggestionData) {
        this.suggestionsDataImpressions = playlistSuggestionData;
    }

    public final void updateLibrarySectionsEmptyStatus() {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD0).r()) {
            return;
        }
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(new j(D.a.f13561a)), null, new k(null), 2);
    }

    public final void updatePreviewPlayProgress(float progress) {
        Attributes attributes;
        Attributes attributes2;
        Attributes attributes3;
        MediaEntity mediaEntity = this.itemPreviewed;
        if (mediaEntity != null) {
            if (mediaEntity != null && (attributes3 = mediaEntity.getAttributes()) != null) {
                attributes3.setPreviewProgress(Float.valueOf(progress / 100));
            }
            if (progress >= 100.0f) {
                MediaEntity mediaEntity2 = this.itemPreviewed;
                if (mediaEntity2 != null && (attributes2 = mediaEntity2.getAttributes()) != null) {
                    attributes2.setPreviewPlaying(Boolean.FALSE);
                }
                MediaEntity mediaEntity3 = this.itemPreviewed;
                if (mediaEntity3 != null && (attributes = mediaEntity3.getAttributes()) != null) {
                    attributes.setPreviewProgress(Float.valueOf(0.0f));
                }
            }
            getMTrackSuggestionsResult().postValue(getMTrackSuggestionsResult().getValue());
        }
    }
}
