package com.apple.android.music.collection.mediaapi.viewmodel;

import ai.C8535l;
import ai.C8541r;
import ai.InterfaceC8534k;
import android.os.Bundle;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import bi.C10056H;
import bi.C10065d;
import bi.C10075n;
import bi.C10083v;
import bi.C10085x;
import bi.C10086y;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVSortDescriptor;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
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
import com.apple.android.music.mediaapi.repository.MediaApiPage;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.utils.C15515P0;
import com.apple.android.music.viewmodel.InterfaceC15614a;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0324k0;
import p053C9.C0584G;
import p1000zh.AbstractC25927m;
import p118F9.C1355a;
import p129G.C1477b;
import p149Gj.C1725p;
import p180I9.C2322d;
import p201J9.InterfaceC2854a;
import p253M0.C3580m;
import p253M0.C3586s;
import p280N6.C3918f;
import p280N6.C3924l;
import p280N6.InterfaceC3919g;
import p292Nj.C4054H;
import p292Nj.C4063L0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p343Q7.C4747f;
import p389Sb.C5916N2;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p507Y9.C7958i;
import p581cb.C10177F;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p721jk.AbstractC19574C;
import p721jk.C19573B;
import p721jk.C19602w;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;
import p929w9.InterfaceC24474a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\b\u0007\u0018\u0000  \u00012\u00020\u0001:\u0002¡\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b¢\u0006\u0004\b\u0013\u0010\u000fJ\u001b\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b¢\u0006\u0004\b\u0014\u0010\u000fJ\u001b\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b¢\u0006\u0004\b\u0015\u0010\u000fJ?\u0010\u001f\u001a\u00020\u001e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001d\u001a\u00020\u0016¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b¢\u0006\u0004\b!\u0010\u000fJ\r\u0010\"\u001a\u00020\u001e¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u001e¢\u0006\u0004\b(\u0010#J\u000f\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u001eH\u0016¢\u0006\u0004\b,\u0010#J\r\u0010-\u001a\u00020\u001e¢\u0006\u0004\b-\u0010#J\u0011\u0010.\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b.\u0010\u0012J\u001d\u00100\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0/H\u0002¢\u0006\u0004\b0\u00101J\u001d\u00102\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0/H\u0002¢\u0006\u0004\b2\u00101J\u001d\u00106\u001a\b\u0012\u0004\u0012\u00020\r052\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b6\u00107J\u001d\u00108\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0/H\u0002¢\u0006\u0004\b8\u00101J0\u0010=\u001a\b\u0012\u0004\u0012\u00020\r052\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u0001092\b\u0010<\u001a\u0004\u0018\u00010;H\u0082@¢\u0006\u0004\b=\u0010>J\u001d\u0010?\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0/H\u0002¢\u0006\u0004\b?\u00101J&\u0010A\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u0001092\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\r09H\u0082@¢\u0006\u0004\bA\u0010BR\"\u0010C\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR$\u0010J\u001a\u0004\u0018\u00010I8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00020I0P8\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR$\u0010U\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR$\u0010[\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010+\"\u0004\b^\u0010_R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010`R\u0016\u0010\u001d\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010DR$\u0010b\u001a\u0004\u0018\u00010a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010h\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010`\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010l\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010`\u001a\u0004\bl\u0010i\"\u0004\bm\u0010kR$\u0010o\u001a\u0004\u0018\u00010n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\u0018\u0010u\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0018\u0010w\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010VR\u001d\u0010y\u001a\b\u0012\u0004\u0012\u00020x0/8\u0006¢\u0006\f\n\u0004\by\u0010z\u001a\u0004\b{\u00101R\u0016\u0010}\u001a\u00020|8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R&\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180\u007f8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R-\u0010\u0087\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0/8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0085\u0001\u0010\u0081\u0001\u001a\u0005\b\u0086\u0001\u00101R-\u0010\u008a\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0/8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0088\u0001\u0010\u0081\u0001\u001a\u0005\b\u0089\u0001\u00101R-\u0010\u008d\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0/8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u008b\u0001\u0010\u0081\u0001\u001a\u0005\b\u008c\u0001\u00101R-\u0010\u0090\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0/8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u008e\u0001\u0010\u0081\u0001\u001a\u0005\b\u008f\u0001\u00101R%\u0010\u0091\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R%\u0010\u0093\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0092\u0001R%\u0010\u0094\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0092\u0001R%\u0010\u0095\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0092\u0001R&\u0010\u0096\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0096\u0001\u0010`\u001a\u0005\b\u0096\u0001\u0010i\"\u0005\b\u0097\u0001\u0010kR&\u0010\u0098\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0098\u0001\u0010`\u001a\u0005\b\u0098\u0001\u0010i\"\u0005\b\u0099\u0001\u0010kR&\u0010\u009a\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009a\u0001\u0010`\u001a\u0005\b\u009a\u0001\u0010i\"\u0005\b\u009b\u0001\u0010kR&\u0010\u009c\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009c\u0001\u0010`\u001a\u0005\b\u009c\u0001\u0010i\"\u0005\b\u009d\u0001\u0010kR&\u0010\u009e\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009e\u0001\u0010`\u001a\u0005\b\u009e\u0001\u0010i\"\u0005\b\u009f\u0001\u0010k¨\u0006¢\u0001"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;", "Lcom/apple/android/music/common/BaseViewModel;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "Landroidx/lifecycle/H;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getLikedTracksResult", "()Landroidx/lifecycle/H;", "LJ9/a;", "getEditPlaylistSession", "()LJ9/a;", "getRecentlyPlayedTracksResult", "getSuggestedTracksResult", "getReplayTracksResult", "", "pid", "", "isLibraryContext", "Landroid/os/Bundle;", "extra", "existingEntity", "parentPid", "", "setArgs", "(Ljava/lang/Long;ZLandroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;J)V", "createEditSessionForPlaylist", "saveSuggestedItemsImpressions", "()V", "", "progress", "updatePreviewPlayProgress", "(F)V", "refreshTrackModels", "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "getSuggestedSongsImpressionData", "()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "reloadFromCloudServiceEvent", "updateLibrarySectionsEmptyStatus", "getExistingPlaylistSession", "Landroidx/lifecycle/MutableLiveData;", "getSuggestedSongsForPlaylist", "()Landroidx/lifecycle/MutableLiveData;", "getRecentlyPlayedTracks", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "recentlyPlayedResponse", "", "processRecentlyPlayedResponse", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Ljava/util/List;", "getRecentReplayedTracks", "", "data", "", "latestYear", "getLatestReplayMixPlaylist", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserFavoriteTracks", "entities", "queryEntitiesFromServer", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "persistentId", "J", "getPersistentId", "()J", "setPersistentId", "(J)V", "", "playlistItemId", "Ljava/lang/String;", "getPlaylistItemId", "()Ljava/lang/String;", "setPlaylistItemId", "(Ljava/lang/String;)V", "", "selectedItemIds", "Ljava/util/Set;", "getSelectedItemIds", "()Ljava/util/Set;", "itemPreviewed", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getItemPreviewed", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setItemPreviewed", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "suggestionsDataImpressions", "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "getSuggestionsDataImpressions", "setSuggestionsDataImpressions", "(Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;)V", "Z", "LF9/a;", "filterByEntity", "LF9/a;", "getFilterByEntity", "()LF9/a;", "setFilterByEntity", "(LF9/a;)V", "isShowOfflineContentOnly", "()Z", "setShowOfflineContentOnly", "(Z)V", "isAddItemToPlaylist", "setAddItemToPlaylist", "Lcom/apple/android/music/model/CollectionItemView;", "itemToAddToPlaylist", "Lcom/apple/android/music/model/CollectionItemView;", "getItemToAddToPlaylist", "()Lcom/apple/android/music/model/CollectionItemView;", "setItemToAddToPlaylist", "(Lcom/apple/android/music/model/CollectionItemView;)V", "playlistSession", "LJ9/a;", "existingPlaylist", "Lcom/apple/android/music/collection/mediaapi/viewmodel/h;", "errorLiveData", "Landroidx/lifecycle/MutableLiveData;", "getErrorLiveData", "Lw9/a;", "mediaApi", "Lw9/a;", "Landroidx/lifecycle/MediatorLiveData;", "mEditSessionForPlaylistLiveData$delegate", "Lai/k;", "getMEditSessionForPlaylistLiveData", "()Landroidx/lifecycle/MediatorLiveData;", "mEditSessionForPlaylistLiveData", "mTrackSuggestionsResult$delegate", "getMTrackSuggestionsResult", "mTrackSuggestionsResult", "mLikedTracksResult$delegate", "getMLikedTracksResult", "mLikedTracksResult", "mRecentlyPlayedTracksResult$delegate", "getMRecentlyPlayedTracksResult", "mRecentlyPlayedTracksResult", "mReplayTracksResult$delegate", "getMReplayTracksResult", "mReplayTracksResult", "suggestedTracksResult", "Landroidx/lifecycle/H;", "likedTracksResult", "recentlyPlayedResult", "replayTracksResult", "isArtistSectionEmpty", "setArtistSectionEmpty", "isAlbumsSectionEmpty", "setAlbumsSectionEmpty", "isSongsSectionEmpty", "setSongsSectionEmpty", "isPlaylistSectionEmpty", "setPlaylistSectionEmpty", "isRecentlyAddedSectionEmpty", "setRecentlyAddedSectionEmpty", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AddMusicSuggestionsViewModel extends BaseViewModel {
    public static final int $stable = 8;
    private static final String TAG = C19965G.f64588a.mo26494b(AddMusicSuggestionsViewModel.class).mo26515i();
    private final MutableLiveData<EnumC11154h> errorLiveData;
    private MediaEntity existingPlaylist;
    private C1355a filterByEntity;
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
    private final AbstractC9138H<List<MediaEntity>> likedTracksResult;

    /* JADX INFO: renamed from: mEditSessionForPlaylistLiveData$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mEditSessionForPlaylistLiveData;

    /* JADX INFO: renamed from: mLikedTracksResult$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mLikedTracksResult;

    /* JADX INFO: renamed from: mRecentlyPlayedTracksResult$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mRecentlyPlayedTracksResult;

    /* JADX INFO: renamed from: mReplayTracksResult$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mReplayTracksResult;

    /* JADX INFO: renamed from: mTrackSuggestionsResult$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mTrackSuggestionsResult;
    private InterfaceC24474a mediaApi;
    private long parentPid;
    private long persistentId;
    private String playlistItemId;
    private InterfaceC2854a playlistSession;
    private final AbstractC9138H<List<MediaEntity>> recentlyPlayedResult;
    private final AbstractC9138H<List<MediaEntity>> replayTracksResult;
    private final Set<String> selectedItemIds;
    private final AbstractC9138H<List<MediaEntity>> suggestedTracksResult;
    private PlaylistSuggestionData suggestionsDataImpressions;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel", m24904f = "AddMusicSuggestionsViewModel.kt", m24905l = {C13449BR.outlineResource}, m24906m = "getLatestReplayMixPlaylist")
    public static final class C11046b extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f40526a;

        /* JADX INFO: renamed from: c */
        public int f40528c;

        public C11046b(Continuation<? super C11046b> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f40526a = obj;
            this.f40528c |= Integer.MIN_VALUE;
            return AddMusicSuggestionsViewModel.this.getLatestReplayMixPlaylist(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$getRecentReplayedTracks$1", m24904f = "AddMusicSuggestionsViewModel.kt", m24905l = {C13449BR.maxLevelText, C13449BR.menuItem}, m24906m = "invokeSuspend")
    public static final class C11047c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public MutableLiveData f40529a;

        /* JADX INFO: renamed from: b */
        public int f40530b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Object f40532d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11047c(Map<String, String> map, Continuation<? super C11047c> continuation) {
            super(2, continuation);
            this.f40532d = map;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AddMusicSuggestionsViewModel.this.new C11047c(this.f40532d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11047c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            MutableLiveData mutableLiveData;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40530b;
            AddMusicSuggestionsViewModel addMusicSuggestionsViewModel = AddMusicSuggestionsViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC24474a interfaceC24474a = addMusicSuggestionsViewModel.mediaApi;
                this.f40530b = 1;
                obj = interfaceC24474a.mo30616j(this.f40532d, this);
                if (obj != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutableLiveData = this.f40529a;
                C8541r.m11034b(obj);
            }
            mutableLiveData.postValue(C10083v.m14428O0((Collection) obj));
            return Unit.f64582a;
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            if (mediaApiResponse != null) {
                String unused = AddMusicSuggestionsViewModel.TAG;
                MediaEntity[] data = mediaApiResponse.getData();
                if (data != null && data.length != 0) {
                    MutableLiveData mReplayTracksResult = addMusicSuggestionsViewModel.getMReplayTracksResult();
                    MediaEntity[] data2 = mediaApiResponse.getData();
                    Meta meta = mediaApiResponse.getMeta();
                    Integer latestYear = meta != null ? meta.getLatestYear() : null;
                    this.f40529a = mReplayTracksResult;
                    this.f40530b = 2;
                    obj = addMusicSuggestionsViewModel.getLatestReplayMixPlaylist(data2, latestYear, this);
                    if (obj != enumC18475a) {
                        mutableLiveData = mReplayTracksResult;
                        mutableLiveData.postValue(C10083v.m14428O0((Collection) obj));
                    }
                    return enumC18475a;
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$getRecentlyPlayedTracks$1", m24904f = "AddMusicSuggestionsViewModel.kt", m24905l = {C13449BR.isSelectAllChecked}, m24906m = "invokeSuspend")
    public static final class C11048d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40533a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Object f40535c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11048d(Map<String, String> map, Continuation<? super C11048d> continuation) {
            super(2, continuation);
            this.f40535c = map;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AddMusicSuggestionsViewModel.this.new C11048d(this.f40535c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11048d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40533a;
            AddMusicSuggestionsViewModel addMusicSuggestionsViewModel = AddMusicSuggestionsViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC24474a interfaceC24474a = addMusicSuggestionsViewModel.mediaApi;
                this.f40533a = 1;
                obj = interfaceC24474a.mo30618k(this.f40535c, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            if (mediaApiResponse != null) {
                String unused = AddMusicSuggestionsViewModel.TAG;
                List listProcessRecentlyPlayedResponse = addMusicSuggestionsViewModel.processRecentlyPlayedResponse(mediaApiResponse);
                if (!listProcessRecentlyPlayedResponse.isEmpty()) {
                    addMusicSuggestionsViewModel.getMRecentlyPlayedTracksResult().postValue(C10083v.m14428O0(listProcessRecentlyPlayedResponse));
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$getSuggestedSongsForPlaylist$1", m24904f = "AddMusicSuggestionsViewModel.kt", m24905l = {C13449BR.isAddMusicMode}, m24906m = "invokeSuspend")
    public static final class C11049e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40536a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C19573B f40537b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AddMusicSuggestionsViewModel f40538c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ LinkedHashMap f40539d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11049e(AddMusicSuggestionsViewModel addMusicSuggestionsViewModel, LinkedHashMap linkedHashMap, C19573B c19573b, Continuation continuation) {
            super(2, continuation);
            this.f40537b = c19573b;
            this.f40538c = addMusicSuggestionsViewModel;
            this.f40539d = linkedHashMap;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11049e(this.f40538c, this.f40539d, this.f40537b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11049e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40536a;
            AddMusicSuggestionsViewModel addMusicSuggestionsViewModel = this.f40538c;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C19573B c19573b = this.f40537b;
                InterfaceC24474a interfaceC24474a = addMusicSuggestionsViewModel.mediaApi;
                this.f40536a = 1;
                obj = interfaceC24474a.mo30628p(this.f40539d, c19573b, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            MediaApiSuggestedEntitiesResponse mediaApiSuggestedEntitiesResponse = (MediaApiSuggestedEntitiesResponse) obj;
            if (mediaApiSuggestedEntitiesResponse != null) {
                String unused = AddMusicSuggestionsViewModel.TAG;
                if (mediaApiSuggestedEntitiesResponse.getSuggestedEntities() != null) {
                    MediaApiResponse suggestedEntities = mediaApiSuggestedEntitiesResponse.getSuggestedEntities();
                    addMusicSuggestionsViewModel.getMTrackSuggestionsResult().postValue((suggestedEntities == null || (data = suggestedEntities.getData()) == null) ? null : C10075n.m14382p0(data));
                    PlaylistSuggestionData suggestionsDataImpressions = addMusicSuggestionsViewModel.getSuggestionsDataImpressions();
                    if (suggestionsDataImpressions != null) {
                        suggestionsDataImpressions.clearSuggestionsData();
                    }
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11050f extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = AddMusicSuggestionsViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$getUserFavoriteTracks$2", m24904f = "AddMusicSuggestionsViewModel.kt", m24905l = {340, 355}, m24906m = "invokeSuspend")
    public static final class C11051g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40540a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C3918f.a f40541b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AddMusicSuggestionsViewModel f40542c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11051g(C3918f.a aVar, AddMusicSuggestionsViewModel addMusicSuggestionsViewModel, Continuation<? super C11051g> continuation) {
            super(2, continuation);
            this.f40541b = aVar;
            this.f40542c = addMusicSuggestionsViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11051g(this.f40541b, this.f40542c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11051g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:40:0x00b4, code lost:
        
            if (r9 == r0) goto L41;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40540a;
            AddMusicSuggestionsViewModel addMusicSuggestionsViewModel = this.f40542c;
            C3918f.a aVar = this.f40541b;
            if (i10 != 0) {
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                MediaEntity[] mediaEntityArr = (MediaEntity[]) obj;
                if (mediaEntityArr != null) {
                    addMusicSuggestionsViewModel.getMLikedTracksResult().postValue(C10075n.m14382p0(mediaEntityArr));
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 != null) {
                AbstractC25927m<AbstractC10525l> abstractC25927mMo15084g = ((C10503a) mediaLibraryM15114d0).mo15084g(new C3918f(aVar));
                this.f40540a = 1;
                obj = C15515P0.m19376a(abstractC25927mMo15084g, this);
                if (obj != enumC18475a) {
                }
                return enumC18475a;
            }
            C3924l c3924l = aVar.f13342a;
            SVSortDescriptor sVSortDescriptor = c3924l.f13373a;
            if (sVSortDescriptor != null) {
                sVSortDescriptor.deallocate();
                c3924l.f13373a = null;
            }
            aVar.f13342a = null;
            return Unit.f64582a;
            C19981l.m26524f(obj, "toSuspendable(...)");
            AbstractC10525l abstractC10525l = (AbstractC10525l) obj;
            MediaApiResponse mediaApiResponseM1158p = C0584G.m1158p(abstractC10525l, false, new MediaApiPage(0, 20), 2);
            abstractC10525l.release();
            C3924l c3924l2 = aVar.f13342a;
            SVSortDescriptor sVSortDescriptor2 = c3924l2.f13373a;
            if (sVSortDescriptor2 != null) {
                sVSortDescriptor2.deallocate();
                c3924l2.f13373a = null;
            }
            aVar.f13342a = null;
            if (mediaApiResponseM1158p != null) {
                String unused = AddMusicSuggestionsViewModel.TAG;
                MediaEntity[] data = mediaApiResponseM1158p.getData();
                if (data != null && data.length != 0) {
                    MediaEntity[] data2 = mediaApiResponseM1158p.getData();
                    Integer num = data2 != null ? new Integer(data2.length) : null;
                    C19981l.m26522d(num);
                    if (num.intValue() > 4) {
                        MutableLiveData mLikedTracksResult = addMusicSuggestionsViewModel.getMLikedTracksResult();
                        MediaEntity[] data3 = mediaApiResponseM1158p.getData();
                        mLikedTracksResult.postValue(data3 != null ? C10075n.m14382p0(data3) : null);
                        MediaEntity[] data4 = mediaApiResponseM1158p.getData();
                        this.f40540a = 2;
                        obj = addMusicSuggestionsViewModel.queryEntitiesFromServer(data4, this);
                    }
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel", m24904f = "AddMusicSuggestionsViewModel.kt", m24905l = {367}, m24906m = "queryEntitiesFromServer")
    public static final class C11052h extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f40543a;

        /* JADX INFO: renamed from: c */
        public int f40545c;

        public C11052h(Continuation<? super C11052h> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f40543a = obj;
            this.f40545c |= Integer.MIN_VALUE;
            return AddMusicSuggestionsViewModel.this.queryEntitiesFromServer(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$saveSuggestedItemsImpressions$1", m24904f = "AddMusicSuggestionsViewModel.kt", m24905l = {C13449BR.isLaunchAsLibraryItem}, m24906m = "invokeSuspend")
    public static final class C11053i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40546a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ LinkedHashMap f40548c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C19573B f40549d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11053i(LinkedHashMap linkedHashMap, C19573B c19573b, Continuation continuation) {
            super(2, continuation);
            this.f40548c = linkedHashMap;
            this.f40549d = c19573b;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AddMusicSuggestionsViewModel.this.new C11053i(this.f40548c, this.f40549d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11053i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40546a;
            AddMusicSuggestionsViewModel addMusicSuggestionsViewModel = AddMusicSuggestionsViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC24474a interfaceC24474a = addMusicSuggestionsViewModel.mediaApi;
                this.f40546a = 1;
                obj = interfaceC24474a.mo30628p(this.f40548c, this.f40549d, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            if (((MediaApiSuggestedEntitiesResponse) obj) != null) {
                String unused = AddMusicSuggestionsViewModel.TAG;
                PlaylistSuggestionData suggestionsDataImpressions = addMusicSuggestionsViewModel.getSuggestionsDataImpressions();
                if (suggestionsDataImpressions != null) {
                    suggestionsDataImpressions.clearSuggestionsData();
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11054j extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = AddMusicSuggestionsViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$k */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$updateLibrarySectionsEmptyStatus$2", m24904f = "AddMusicSuggestionsViewModel.kt", m24905l = {C13449BR.startMargin, C13449BR.startTime, C13449BR.stationProviderName, C13449BR.stationSubTitle, C13449BR.stationTitle}, m24906m = "invokeSuspend")
    public static final class C11055k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public AddMusicSuggestionsViewModel f40550a;

        /* JADX INFO: renamed from: b */
        public int f40551b;

        public C11055k(Continuation<? super C11055k> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AddMusicSuggestionsViewModel.this.new C11055k(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11055k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x008a  */
        /* JADX WARN: Code duplicated, block: B:31:0x00a5  */
        /* JADX WARN: Code duplicated, block: B:35:0x00be  */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Exception {
            AddMusicSuggestionsViewModel addMusicSuggestionsViewModel;
            AddMusicSuggestionsViewModel addMusicSuggestionsViewModel2;
            AddMusicSuggestionsViewModel addMusicSuggestionsViewModel3;
            AddMusicSuggestionsViewModel addMusicSuggestionsViewModel4;
            AddMusicSuggestionsViewModel addMusicSuggestionsViewModel5;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40551b;
            AddMusicSuggestionsViewModel addMusicSuggestionsViewModel6 = AddMusicSuggestionsViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AbstractC25927m<Boolean> abstractC25927mIsEntityEmpty = LibraryQueryHelper.isEntityEmpty(LibrarySections.ARTISTS, false, true, true, true);
                this.f40550a = addMusicSuggestionsViewModel6;
                this.f40551b = 1;
                obj = C15515P0.m19376a(abstractC25927mIsEntityEmpty, this);
                if (obj != enumC18475a) {
                    addMusicSuggestionsViewModel = addMusicSuggestionsViewModel6;
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                addMusicSuggestionsViewModel = this.f40550a;
                C8541r.m11034b(obj);
            } else {
                if (i10 == 2) {
                    addMusicSuggestionsViewModel2 = this.f40550a;
                    C8541r.m11034b(obj);
                    addMusicSuggestionsViewModel2.setAlbumsSectionEmpty(((Boolean) obj).booleanValue());
                    AbstractC25927m<Boolean> abstractC25927mIsEntityEmpty2 = LibraryQueryHelper.isEntityEmpty(LibrarySections.SONGS, false, true, true, true);
                    this.f40550a = addMusicSuggestionsViewModel6;
                    this.f40551b = 3;
                    obj = C15515P0.m19376a(abstractC25927mIsEntityEmpty2, this);
                    if (obj != enumC18475a) {
                        addMusicSuggestionsViewModel3 = addMusicSuggestionsViewModel6;
                        addMusicSuggestionsViewModel3.setSongsSectionEmpty(((Boolean) obj).booleanValue());
                        AbstractC25927m<Boolean> abstractC25927mIsEntityEmpty3 = LibraryQueryHelper.isEntityEmpty(LibrarySections.PLAYLISTS, false, false, true, true);
                        this.f40550a = addMusicSuggestionsViewModel6;
                        this.f40551b = 4;
                        obj = C15515P0.m19376a(abstractC25927mIsEntityEmpty3, this);
                        if (obj != enumC18475a) {
                            addMusicSuggestionsViewModel4 = addMusicSuggestionsViewModel6;
                            addMusicSuggestionsViewModel4.setPlaylistSectionEmpty(((Boolean) obj).booleanValue());
                            AbstractC25927m<Boolean> abstractC25927mIsRecentlyAddedEmpty = LibraryQueryHelper.isRecentlyAddedEmpty();
                            this.f40550a = addMusicSuggestionsViewModel6;
                            this.f40551b = 5;
                            obj = C15515P0.m19376a(abstractC25927mIsRecentlyAddedEmpty, this);
                            if (obj != enumC18475a) {
                                addMusicSuggestionsViewModel5 = addMusicSuggestionsViewModel6;
                            }
                        }
                    }
                    return enumC18475a;
                }
                if (i10 == 3) {
                    addMusicSuggestionsViewModel3 = this.f40550a;
                    C8541r.m11034b(obj);
                    addMusicSuggestionsViewModel3.setSongsSectionEmpty(((Boolean) obj).booleanValue());
                    AbstractC25927m<Boolean> abstractC25927mIsEntityEmpty4 = LibraryQueryHelper.isEntityEmpty(LibrarySections.PLAYLISTS, false, false, true, true);
                    this.f40550a = addMusicSuggestionsViewModel6;
                    this.f40551b = 4;
                    obj = C15515P0.m19376a(abstractC25927mIsEntityEmpty4, this);
                    if (obj != enumC18475a) {
                        addMusicSuggestionsViewModel4 = addMusicSuggestionsViewModel6;
                        addMusicSuggestionsViewModel4.setPlaylistSectionEmpty(((Boolean) obj).booleanValue());
                        AbstractC25927m<Boolean> abstractC25927mIsRecentlyAddedEmpty2 = LibraryQueryHelper.isRecentlyAddedEmpty();
                        this.f40550a = addMusicSuggestionsViewModel6;
                        this.f40551b = 5;
                        obj = C15515P0.m19376a(abstractC25927mIsRecentlyAddedEmpty2, this);
                        if (obj != enumC18475a) {
                            addMusicSuggestionsViewModel5 = addMusicSuggestionsViewModel6;
                        }
                    }
                    return enumC18475a;
                }
                if (i10 == 4) {
                    addMusicSuggestionsViewModel4 = this.f40550a;
                    C8541r.m11034b(obj);
                    addMusicSuggestionsViewModel4.setPlaylistSectionEmpty(((Boolean) obj).booleanValue());
                    AbstractC25927m<Boolean> abstractC25927mIsRecentlyAddedEmpty3 = LibraryQueryHelper.isRecentlyAddedEmpty();
                    this.f40550a = addMusicSuggestionsViewModel6;
                    this.f40551b = 5;
                    obj = C15515P0.m19376a(abstractC25927mIsRecentlyAddedEmpty3, this);
                    if (obj != enumC18475a) {
                        addMusicSuggestionsViewModel5 = addMusicSuggestionsViewModel6;
                    }
                    return enumC18475a;
                }
                if (i10 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                addMusicSuggestionsViewModel5 = this.f40550a;
                C8541r.m11034b(obj);
            }
            addMusicSuggestionsViewModel5.setRecentlyAddedSectionEmpty(((Boolean) obj).booleanValue());
            String unused = AddMusicSuggestionsViewModel.TAG;
            addMusicSuggestionsViewModel6.getIsArtistSectionEmpty();
            addMusicSuggestionsViewModel6.getIsAlbumsSectionEmpty();
            addMusicSuggestionsViewModel6.getIsSongsSectionEmpty();
            addMusicSuggestionsViewModel6.getIsPlaylistSectionEmpty();
            addMusicSuggestionsViewModel6.getIsRecentlyAddedSectionEmpty();
            return Unit.f64582a;
            addMusicSuggestionsViewModel.setArtistSectionEmpty(((Boolean) obj).booleanValue());
            AbstractC25927m<Boolean> abstractC25927mIsEntityEmpty5 = LibraryQueryHelper.isEntityEmpty(LibrarySections.ALBUMS, false, true, true, true);
            this.f40550a = addMusicSuggestionsViewModel6;
            this.f40551b = 2;
            obj = C15515P0.m19376a(abstractC25927mIsEntityEmpty5, this);
            if (obj != enumC18475a) {
                addMusicSuggestionsViewModel2 = addMusicSuggestionsViewModel6;
                addMusicSuggestionsViewModel2.setAlbumsSectionEmpty(((Boolean) obj).booleanValue());
                AbstractC25927m<Boolean> abstractC25927mIsEntityEmpty6 = LibraryQueryHelper.isEntityEmpty(LibrarySections.SONGS, false, true, true, true);
                this.f40550a = addMusicSuggestionsViewModel6;
                this.f40551b = 3;
                obj = C15515P0.m19376a(abstractC25927mIsEntityEmpty6, this);
                if (obj != enumC18475a) {
                    addMusicSuggestionsViewModel3 = addMusicSuggestionsViewModel6;
                    addMusicSuggestionsViewModel3.setSongsSectionEmpty(((Boolean) obj).booleanValue());
                    AbstractC25927m<Boolean> abstractC25927mIsEntityEmpty7 = LibraryQueryHelper.isEntityEmpty(LibrarySections.PLAYLISTS, false, false, true, true);
                    this.f40550a = addMusicSuggestionsViewModel6;
                    this.f40551b = 4;
                    obj = C15515P0.m19376a(abstractC25927mIsEntityEmpty7, this);
                    if (obj != enumC18475a) {
                        addMusicSuggestionsViewModel4 = addMusicSuggestionsViewModel6;
                        addMusicSuggestionsViewModel4.setPlaylistSectionEmpty(((Boolean) obj).booleanValue());
                        AbstractC25927m<Boolean> abstractC25927mIsRecentlyAddedEmpty4 = LibraryQueryHelper.isRecentlyAddedEmpty();
                        this.f40550a = addMusicSuggestionsViewModel6;
                        this.f40551b = 5;
                        obj = C15515P0.m19376a(abstractC25927mIsRecentlyAddedEmpty4, this);
                        if (obj != enumC18475a) {
                            addMusicSuggestionsViewModel5 = addMusicSuggestionsViewModel6;
                            addMusicSuggestionsViewModel5.setRecentlyAddedSectionEmpty(((Boolean) obj).booleanValue());
                            String unused2 = AddMusicSuggestionsViewModel.TAG;
                            addMusicSuggestionsViewModel6.getIsArtistSectionEmpty();
                            addMusicSuggestionsViewModel6.getIsAlbumsSectionEmpty();
                            addMusicSuggestionsViewModel6.getIsSongsSectionEmpty();
                            addMusicSuggestionsViewModel6.getIsPlaylistSectionEmpty();
                            addMusicSuggestionsViewModel6.getIsRecentlyAddedSectionEmpty();
                            return Unit.f64582a;
                        }
                    }
                }
            }
            return enumC18475a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddMusicSuggestionsViewModel(InterfaceC15614a activityLevelAttributesReaderInterface, InterfaceC15614a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, InterfaceC15616c notifyActivityOfChanges) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        C19981l.m26525g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        C19981l.m26525g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        C19981l.m26525g(notifyActivityOfChanges, "notifyActivityOfChanges");
        this.playlistItemId = "";
        this.selectedItemIds = new LinkedHashSet();
        this.errorLiveData = new MutableLiveData<>();
        this.mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
        this.mEditSessionForPlaylistLiveData = C8535l.m11031b(new C4747f(3));
        this.mTrackSuggestionsResult = C8535l.m11031b(new C10177F(1));
        this.mLikedTracksResult = C8535l.m11031b(new C11149c(0));
        this.mRecentlyPlayedTracksResult = C8535l.m11031b(new C11150d(0));
        this.mReplayTracksResult = C8535l.m11031b(new C0324k0(2));
        this.suggestedTracksResult = Transformations.m12795b(getMEditSessionForPlaylistLiveData(), new C10065d(this, 1));
        this.likedTracksResult = Transformations.m12795b(getMEditSessionForPlaylistLiveData(), new C3586s(this, 5));
        this.recentlyPlayedResult = Transformations.m12795b(getMReplayTracksResult(), new C7958i(this, 3));
        this.replayTracksResult = Transformations.m12795b(getMEditSessionForPlaylistLiveData(), new C5916N2(this, 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createEditSessionForPlaylist$lambda$9(AddMusicSuggestionsViewModel addMusicSuggestionsViewModel, AbstractC9138H abstractC9138H, MediaApiResponse mediaApiResponse) {
        MediaApiResponse mediaApiResponse2;
        MediaEntity mediaEntity;
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaApiResponse == null || mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).isReady()) {
            mediaApiResponse2 = mediaApiResponse;
            addMusicSuggestionsViewModel.errorLiveData.postValue(EnumC11154h.GENERIC_ERROR_WITHOUT_RETRY);
            addMusicSuggestionsViewModel.getMEditSessionForPlaylistLiveData().postValue(Boolean.FALSE);
        } else {
            InterfaceC2854a.b bVar = InterfaceC2854a.b.EXISTING;
            C4063L0 c4063l0M2943c = C1725p.m2943c();
            C7858c c7858c = C4087Y.f13770a;
            mediaApiResponse2 = mediaApiResponse;
            addMusicSuggestionsViewModel.playlistSession = new C2322d(bVar, C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(c4063l0M2943c, C6890q.f23247a.mo6852z0())), mediaApiResponse2, addMusicSuggestionsViewModel.persistentId, null, null, mediaLibraryM15114d0, 48);
            addMusicSuggestionsViewModel.getMEditSessionForPlaylistLiveData().postValue(Boolean.TRUE);
            MediaEntity[] data = mediaApiResponse2.getData();
            addMusicSuggestionsViewModel.playlistItemId = (data == null || (mediaEntity = (MediaEntity) C10075n.m14359S(data)) == null) ? null : mediaEntity.getId();
        }
        if (mediaApiResponse2 != null && mediaApiResponse2.isCommandCompleted()) {
            addMusicSuggestionsViewModel.getMEditSessionForPlaylistLiveData().removeSource(abstractC9138H);
        }
        return Unit.f64582a;
    }

    private final InterfaceC2854a getExistingPlaylistSession() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return AppleMusicApplication.C10541a.m15195c().f38473H;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:49:0x00be  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getLatestReplayMixPlaylist(MediaEntity[] mediaEntityArr, Integer num, Continuation<? super List<? extends MediaEntity>> continuation) {
        C11046b c11046b;
        MediaEntity mediaEntity;
        MediaApiResponse mediaApiResponse;
        Relationship relationship;
        MediaEntity[] entities;
        MediaEntity mediaEntity2;
        MediaEntity[] entities2;
        Map<String, Relationship> relationships;
        MediaEntity[] data;
        if (continuation instanceof C11046b) {
            c11046b = (C11046b) continuation;
            int i10 = c11046b.f40528c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c11046b.f40528c = i10 - Integer.MIN_VALUE;
            } else {
                c11046b = new C11046b(continuation);
            }
        } else {
            c11046b = new C11046b(continuation);
        }
        Object objMo30601b0 = c11046b.f40526a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c11046b.f40528c;
        Iterable iterableM14379m0 = C10085x.f36819a;
        Relationship relationship2 = null;
        if (i11 == 0) {
            C8541r.m11034b(objMo30601b0);
            if (mediaEntityArr != null && mediaEntityArr.length != 0) {
                int length = mediaEntityArr.length - 1;
                while (true) {
                    if (-1 < length) {
                        MediaEntity mediaEntity3 = mediaEntityArr[length];
                        Attributes attributes = mediaEntity3.getAttributes();
                        if (C19981l.m26521c(attributes != null ? attributes.getYear() : null, num)) {
                            Map<String, Relationship> relationships2 = mediaEntity3.getRelationships();
                            if (relationships2 != null && (relationship = relationships2.get(Relationship.PLAYLIST_RELATIONSHIP_KEY)) != null && (entities = relationship.getEntities()) != null) {
                                mediaEntity = (MediaEntity) C10075n.m14363W(0, entities);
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
                    Map mapM14324s = C10056H.m14324s(new Pair("extend[songs]", "preview"), new Pair("include", "tracks"));
                    String id2 = mediaEntity.getId();
                    if (id2 != null) {
                        InterfaceC24474a interfaceC24474a = this.mediaApi;
                        String type = Type.PLAYLISTS.getType();
                        c11046b.f40528c = 1;
                        objMo30601b0 = interfaceC24474a.mo30601b0(c11046b, type, id2, mapM14324s);
                        if (objMo30601b0 == enumC18475a) {
                            return enumC18475a;
                        }
                    } else {
                        mediaApiResponse = null;
                    }
                    if (mediaApiResponse != null || (data = mediaApiResponse.getData()) == null) {
                        mediaEntity2 = null;
                    } else {
                        mediaEntity2 = (MediaEntity) C10075n.m14363W(0, data);
                    }
                    if (mediaEntity2 != null && (relationships = mediaEntity2.getRelationships()) != null) {
                        relationship2 = relationships.get("tracks");
                    }
                    if (relationship2 != null && (entities2 = relationship2.getEntities()) != null) {
                        iterableM14379m0 = C10075n.m14379m0(entities2);
                    }
                }
            }
            List listM14429P0 = C10083v.m14429P0(iterableM14379m0);
            Collections.shuffle(listM14429P0);
            return listM14429P0;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(objMo30601b0);
        mediaApiResponse = (MediaApiResponse) objMo30601b0;
        if (mediaApiResponse != null) {
            mediaEntity2 = null;
        } else {
            mediaEntity2 = null;
        }
        if (mediaEntity2 != null) {
            relationship2 = relationships.get("tracks");
        }
        if (relationship2 != null) {
            iterableM14379m0 = C10075n.m14379m0(entities2);
        }
        List listM14429P1 = C10083v.m14429P0(iterableM14379m0);
        Collections.shuffle(listM14429P1);
        return listM14429P1;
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
        Map mapM14324s = C10056H.m14324s(new Pair("fields[music-summaries]", "year,period"), new Pair("period", "year"));
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C11047c(mapM14324s, null), 2);
        return getMReplayTracksResult();
    }

    private final MutableLiveData<List<MediaEntity>> getRecentlyPlayedTracks() {
        Map mapM14324s = C10056H.m14324s(new Pair("limit", "20"), new Pair("types", "songs,library-songs"), new Pair("extend[songs]", "previews"), new Pair("include[library-songs]", Relationship.CATALOG_RELATIONSHIP_KEY));
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C11048d(mapM14324s, null), 2);
        return getMRecentlyPlayedTracksResult();
    }

    private final MutableLiveData<List<MediaEntity>> getSuggestedSongsForPlaylist() {
        String requestBodyWithImpressions;
        Attributes attributes;
        LinkedHashMap linkedHashMapM14325t = C10056H.m14325t(new Pair("limit", "25"), new Pair("types", "songs"), new Pair("contexts", "playlist-suggested-songs"), new Pair("platform", "android"));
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
        Pattern pattern = C19602w.f63065e;
        C19573B c19573bM25972b = AbstractC19574C.a.m25972b(requestBodyWithImpressions, C19602w.a.m26063b(AppleHeaderName.ContentTypeApplicationJson));
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C11049e(this, linkedHashMapM14325t, c19573bM25972b, null), 2);
        return getMTrackSuggestionsResult();
    }

    private final MutableLiveData<List<MediaEntity>> getUserFavoriteTracks() {
        C3918f.a aVar = new C3918f.a();
        aVar.f13345d = InterfaceC3919g.b.Liked;
        aVar.m5996c(InterfaceC3919g.c.MediaTypeSong);
        aVar.f13347f = false;
        aVar.f13342a = new C3924l(C3924l.a.BY_ENTITY_LIKE_DATE, C3924l.b.DESCENDING_ORDER);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(new C11050f(InterfaceC4046D.a.f13735a)), null, new C11051g(aVar, this, null), 2);
        return getMLikedTracksResult();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC9138H likedTracksResult$lambda$6(AddMusicSuggestionsViewModel addMusicSuggestionsViewModel, Boolean bool) {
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
                    MediaEntity mediaEntity2 = (relationships == null || (relationship = relationships.get(Relationship.CATALOG_RELATIONSHIP_KEY)) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) C10075n.m14363W(0, entities);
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
        C11052h c11052h;
        if (continuation instanceof C11052h) {
            c11052h = (C11052h) continuation;
            int i10 = c11052h.f40545c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c11052h.f40545c = i10 - Integer.MIN_VALUE;
            } else {
                c11052h = new C11052h(continuation);
            }
        } else {
            c11052h = new C11052h(continuation);
        }
        Object objMo30573H = c11052h.f40543a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c11052h.f40545c;
        if (i11 == 0) {
            C8541r.m11034b(objMo30573H);
            ArrayList arrayList = new ArrayList(mediaEntityArr.length);
            for (MediaEntity mediaEntity : mediaEntityArr) {
                arrayList.add(mediaEntity.getId());
            }
            ArrayList arrayListM14444Z = C10083v.m14444Z(C10083v.m14426M0(arrayList));
            InterfaceC24474a interfaceC24474a = this.mediaApi;
            String type = Type.SONGS.getType();
            c11052h.f40545c = 1;
            objMo30573H = interfaceC24474a.mo30573H(type, arrayListM14444Z, C10086y.f36820a, c11052h);
            if (objMo30573H == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objMo30573H);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objMo30573H;
        if (mediaApiResponse != null) {
            return mediaApiResponse.getData();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC9138H recentlyPlayedResult$lambda$7(AddMusicSuggestionsViewModel addMusicSuggestionsViewModel, List list) {
        return addMusicSuggestionsViewModel.getRecentlyPlayedTracks();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC9138H replayTracksResult$lambda$8(AddMusicSuggestionsViewModel addMusicSuggestionsViewModel, Boolean bool) {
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
    public static final AbstractC9138H suggestedTracksResult$lambda$5(AddMusicSuggestionsViewModel addMusicSuggestionsViewModel, Boolean bool) {
        return addMusicSuggestionsViewModel.getSuggestedSongsForPlaylist();
    }

    public final AbstractC9138H<Boolean> createEditSessionForPlaylist() {
        InterfaceC2854a existingPlaylistSession = getExistingPlaylistSession();
        this.playlistSession = existingPlaylistSession;
        if (existingPlaylistSession == null) {
            LibraryPlaylist libraryPlaylist = new LibraryPlaylist(this.persistentId);
            C3918f.a aVar = new C3918f.a();
            aVar.f13347f = false;
            aVar.f13325r = true;
            AbstractC9138H abstractC9138HQueryEntity = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntity(new MediaApiQueryCmd.Builder().forEntity(libraryPlaylist).withMediaLibraryQueryParams(new C3918f(aVar)).withSources(C1477b.m2539m(2)).withMergeStrategy(C1477b.m2539m(1)).withQueryResults(true).build());
            getMEditSessionForPlaylistLiveData().addSource(abstractC9138HQueryEntity, new AddMusicSuggestionsViewModel$sam$androidx_lifecycle_Observer$0(new C3580m(this, 1, abstractC9138HQueryEntity)));
        } else {
            getMEditSessionForPlaylistLiveData().postValue(Boolean.TRUE);
        }
        return getMEditSessionForPlaylistLiveData();
    }

    /* JADX INFO: renamed from: getEditPlaylistSession, reason: from getter */
    public final InterfaceC2854a getPlaylistSession() {
        return this.playlistSession;
    }

    public final MutableLiveData<EnumC11154h> getErrorLiveData() {
        return this.errorLiveData;
    }

    public final C1355a getFilterByEntity() {
        return this.filterByEntity;
    }

    public final MediaEntity getItemPreviewed() {
        return this.itemPreviewed;
    }

    public final CollectionItemView getItemToAddToPlaylist() {
        return this.itemToAddToPlaylist;
    }

    public final AbstractC9138H<List<MediaEntity>> getLikedTracksResult() {
        return this.likedTracksResult;
    }

    public final long getPersistentId() {
        return this.persistentId;
    }

    public final String getPlaylistItemId() {
        return this.playlistItemId;
    }

    public final AbstractC9138H<List<MediaEntity>> getRecentlyPlayedTracksResult() {
        return this.recentlyPlayedResult;
    }

    public final AbstractC9138H<List<MediaEntity>> getReplayTracksResult() {
        return this.replayTracksResult;
    }

    public final Set<String> getSelectedItemIds() {
        return this.selectedItemIds;
    }

    /* JADX INFO: renamed from: getSuggestedSongsImpressionData, reason: from getter */
    public final PlaylistSuggestionData getSuggestionsDataImpressions() {
        return this.suggestionsDataImpressions;
    }

    public final AbstractC9138H<List<MediaEntity>> getSuggestedTracksResult() {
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
        C4054H.m6148g(C9161c0.m12808a(this));
        if (C4054H.m6148g(C9161c0.m12808a(this))) {
            updateLibrarySectionsEmptyStatus();
        }
    }

    public final void saveSuggestedItemsImpressions() {
        String requestBodyWithImpressions;
        PlaylistSuggestionData playlistSuggestionData = this.suggestionsDataImpressions;
        if (playlistSuggestionData == null || playlistSuggestionData.isSuggestionsDataEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMapM14325t = C10056H.m14325t(new Pair("types", "songs"), new Pair("action", "save"), new Pair("contexts", "playlist-suggested-songs"), new Pair("platform", "android"));
        PlaylistSuggestionData playlistSuggestionData2 = this.suggestionsDataImpressions;
        if (playlistSuggestionData2 == null || (requestBodyWithImpressions = playlistSuggestionData2.getRequestBodyWithImpressions()) == null) {
            return;
        }
        Pattern pattern = C19602w.f63065e;
        C19573B c19573bM25972b = AbstractC19574C.a.m25972b(requestBodyWithImpressions, C19602w.a.m26063b(AppleHeaderName.ContentTypeApplicationJson));
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C11053i(linkedHashMapM14325t, c19573bM25972b, null), 2);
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
            this.filterByEntity = (C1355a) extra.getParcelable("intent_key_filter_by_entity");
            this.isShowOfflineContentOnly = extra.getBoolean("intent_key_library_downloaded_music");
            Serializable serializable2 = extra.getSerializable("intent_key_suggested_tracks_impressions");
            this.suggestionsDataImpressions = serializable2 instanceof PlaylistSuggestionData ? (PlaylistSuggestionData) serializable2 : null;
        }
        this.parentPid = parentPid;
    }

    public final void setArtistSectionEmpty(boolean z10) {
        this.isArtistSectionEmpty = z10;
    }

    public final void setFilterByEntity(C1355a c1355a) {
        this.filterByEntity = c1355a;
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
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).mo15094r()) {
            return;
        }
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(new C11054j(InterfaceC4046D.a.f13735a)), null, new C11055k(null), 2);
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
