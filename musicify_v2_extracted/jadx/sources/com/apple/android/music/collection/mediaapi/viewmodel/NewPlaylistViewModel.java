package com.apple.android.music.collection.mediaapi.viewmodel;

import C3.C0993k;
import C9.C1012e;
import Nj.C1709l;
import Nj.L0;
import Nj.Y;
import U5.C2431e;
import android.app.Application;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.text.Html;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.H;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.N;
import com.apple.android.music.library3.W;
import com.apple.android.music.mediaapi.models.LibraryPlaylist;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CoverArtworkRecipe;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.Q0;
import com.apple.android.music.utils.R0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p033b9.C3087a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\b\r\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u009e\u00012\u00020\u0001:\u0002\u009f\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J?\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u000f¢\u0006\u0004\b\u001d\u0010\u0013J\u0015\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\b¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\b¢\u0006\u0004\b(\u0010$J\r\u0010)\u001a\u00020\b¢\u0006\u0004\b)\u0010&J\u0017\u0010,\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b,\u0010-J\u0015\u00100\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u0015\u00103\u001a\b\u0012\u0004\u0012\u00020\b02H\u0002¢\u0006\u0004\b3\u00104J\u0018\u00106\u001a\u00020\u000f2\u0006\u00105\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b6\u00107J\u0011\u00108\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b8\u00109J\u0011\u0010:\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b:\u00109J\u0011\u0010;\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b;\u0010\u0016J\u0011\u0010<\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b<\u0010\u001cJ\u0017\u0010=\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b=\u00101R\"\u0010>\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010&\"\u0004\bA\u0010$R\"\u0010B\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR(\u0010I\u001a\u00020H8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\bI\u0010J\u0012\u0004\bO\u0010\u0013\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00020H0P8\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u0016\u0010U\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010?R\u0018\u0010W\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Y\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010?R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010?R\u0016\u0010\u000e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010CR$\u0010[\u001a\u0004\u0018\u00010Z8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010a\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010?\u001a\u0004\ba\u0010&\"\u0004\bb\u0010$R$\u0010c\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u00109\"\u0004\bf\u0010!R*\u0010h\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010g8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u0016\u0010n\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010?R\u0016\u0010o\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010?R$\u0010p\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010-R*\u0010w\u001a\n\u0012\u0004\u0012\u00020v\u0018\u00010u8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R+\u0010~\u001a\u00020\u001e2\u0006\u0010}\u001a\u00020\u001e8\u0006@FX\u0086\u000e¢\u0006\u0013\n\u0004\b~\u0010d\u001a\u0004\b\u007f\u00109\"\u0005\b\u0080\u0001\u0010!R.\u0010\u0081\u0001\u001a\u00020\u001e2\u0006\u0010}\u001a\u00020\u001e8\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010d\u001a\u0005\b\u0082\u0001\u00109\"\u0005\b\u0083\u0001\u0010!R*\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001b\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001b\u0010\u008d\u0001\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R'\u0010\u0091\u0001\u001a\u0012\u0012\r\u0012\u000b \u0090\u0001*\u0004\u0018\u00010\u000f0\u000f0\u008f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R%\u0010\u0094\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020H0\u0093\u00010\u008f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0092\u0001R9\u0010\u0099\u0001\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\b\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020H0\u0093\u00010\u0095\u0001028FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0005\b\u0098\u0001\u00104R$\u0010\u009b\u0001\u001a\n\u0012\u0005\u0012\u00030\u009a\u00010\u008f\u00018\u0006¢\u0006\u0010\n\u0006\b\u009b\u0001\u0010\u0092\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001¨\u0006 \u0001"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "pid", "", "isLibraryContext", "Landroid/os/Bundle;", "extra", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "existingEntity", "parentPid", "", "setArgs", "(Ljava/lang/Long;ZLandroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;J)V", "refreshData", "()V", "refreshState", "getExistingPlaylist", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lcom/apple/android/medialibrary/results/c;", "savePlaylistSession", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LJ9/a;", "getPlaylistSession", "()LJ9/a;", "removeSelectedTrackPositions", "", "title", "saveTitleToPlaylistSession", "(Ljava/lang/String;)V", "isUserInput", "setUserInputOnPlaylistVisibility", "(Z)V", "isUserInputOnPlaylistVisibility", "()Z", "isVisible", "storeInitialPlaylistVisibility", "getInitialPlaylistVisibility", "Lcom/apple/android/music/model/CoverArtworkRecipe;", "recipe", "saveCoverRecipe", "(Lcom/apple/android/music/model/CoverArtworkRecipe;)V", "Landroid/net/Uri;", "customArtworkUri", "updatePlaylistWithCroppedImage", "(Landroid/net/Uri;)V", "Landroidx/lifecycle/H;", "loadDataForNewPlaylist", "()Landroidx/lifecycle/H;", "commandId", "waitForSaveToComplete", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTitleFromPlaylistSession", "()Ljava/lang/String;", "getDescriptionFromPlaylistSession", "createMediaEntityToAdd", "getExistingPlaylistSession", "updateCustomArtworkInPlaylistSession", "tempArtwork", "Z", "getTempArtwork", "setTempArtwork", "persistentId", "J", "getPersistentId", "()J", "setPersistentId", "(J)V", "", "launchMode", "I", "getLaunchMode", "()I", "setLaunchMode", "(I)V", "getLaunchMode$annotations", "", "selectedItemIds", "Ljava/util/Set;", "getSelectedItemIds", "()Ljava/util/Set;", "isAddItemToPlaylist", "Lcom/apple/android/music/model/CollectionItemView;", "itemToAddToPlaylist", "Lcom/apple/android/music/model/CollectionItemView;", "isAddingMultipleItems", "LF9/a;", "filterByEntity", "LF9/a;", "getFilterByEntity", "()LF9/a;", "setFilterByEntity", "(LF9/a;)V", "isShowOfflineContentOnly", "setShowOfflineContentOnly", "playlistImageUrl", "Ljava/lang/String;", "getPlaylistImageUrl", "setPlaylistImageUrl", "", "playlistImageUrls", "[Ljava/lang/String;", "getPlaylistImageUrls", "()[Ljava/lang/String;", "setPlaylistImageUrls", "([Ljava/lang/String;)V", "mIsUserInputOnVisibility", "mInitialVisibility", "coverArtworkRecipe", "Lcom/apple/android/music/model/CoverArtworkRecipe;", "getCoverArtworkRecipe", "()Lcom/apple/android/music/model/CoverArtworkRecipe;", "setCoverArtworkRecipe", "", "Ln7/a$a;", "coversList", "Ljava/util/List;", "getCoversList", "()Ljava/util/List;", "setCoversList", "(Ljava/util/List;)V", "value", "userPlaylistTitle", "getUserPlaylistTitle", "setUserPlaylistTitle", "userPlaylistDescription", "getUserPlaylistDescription", "setUserPlaylistDescription", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "pageResponse", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "getPageResponse", "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "setPageResponse", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V", "playlistSession", "LJ9/a;", "existingPlaylist", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", "reloadTrigger", "Landroidx/lifecycle/MutableLiveData;", "", "selectedItemSateLiveData", "Lkotlin/Pair;", "result$delegate", "Lai/k;", "getResult", "result", "Lcom/apple/android/music/collection/mediaapi/viewmodel/h;", "errorLiveData", "getErrorLiveData", "()Landroidx/lifecycle/MutableLiveData;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NewPlaylistViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "NewPlaylistViewModel";
    private CoverArtworkRecipe coverArtworkRecipe;
    private List<p277n7.a.C0776a> coversList;
    private final MutableLiveData<h> errorLiveData;
    private MediaEntity existingPlaylist;
    private F9.a filterByEntity;
    private boolean isAddItemToPlaylist;
    private boolean isAddingMultipleItems;
    private boolean isLibraryContext;
    private boolean isShowOfflineContentOnly;
    private CollectionItemView itemToAddToPlaylist;
    private int launchMode;
    private boolean mInitialVisibility;
    private boolean mIsUserInputOnVisibility;
    public MediaApiResponse pageResponse;
    private long parentPid;
    private long persistentId;
    private String playlistImageUrl;
    private String[] playlistImageUrls;
    private J9.a playlistSession;
    private final MutableLiveData<Unit> reloadTrigger;

    /* JADX INFO: renamed from: result$delegate, reason: from kotlin metadata */
    private final p020ai.k result;
    private final Set<Integer> selectedItemIds;
    private final MutableLiveData<Set<Integer>> selectedItemSateLiveData;
    private boolean tempArtwork;
    private volatile String userPlaylistDescription;
    private volatile String userPlaylistTitle;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel", f = "NewPlaylistViewModel.kt", l = {BR.isPointerOnTop, BR.isSeeAllInvisible, BR.isSeeAllVisible}, m = "savePlaylistSession")
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public NewPlaylistViewModel f39437a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.medialibrary.results.c f39438b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f39439c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f39441e;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f39439c = obj;
            this.f39441e |= Integer.MIN_VALUE;
            return NewPlaylistViewModel.this.savePlaylistSession(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel", f = "NewPlaylistViewModel.kt", l = {BR.lineSpacing}, m = "waitForSaveToComplete")
    public static final class c extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f39442a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f39444c;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f39442a = obj;
            this.f39444c |= Integer.MIN_VALUE;
            return NewPlaylistViewModel.this.waitForSaveToComplete(0L, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> implements Dh.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f39445a;

        public d(long j10) {
            this.f39445a = j10;
        }

        @Override // Dh.h
        public final boolean test(Object obj) {
            p452w6.c cloudServiceEvent = (p452w6.c) obj;
            kotlin.jvm.internal.l.g(cloudServiceEvent, "cloudServiceEvent");
            String unused = NewPlaylistViewModel.TAG;
            Objects.toString(cloudServiceEvent.f80338a);
            if (cloudServiceEvent.f80338a == w6.c.a.ENTITY_CHANGE_EVENT && (cloudServiceEvent instanceof p452w6.b)) {
                return ((p452w6.b) cloudServiceEvent).f80337b == this.f39445a;
            }
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewPlaylistViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        this.launchMode = 2;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.selectedItemIds = linkedHashSet;
        this.mInitialVisibility = true;
        this.userPlaylistTitle = "";
        this.userPlaylistDescription = "";
        this.reloadTrigger = new MutableLiveData<>(Unit.f62964a);
        this.selectedItemSateLiveData = new MutableLiveData<>(linkedHashSet);
        this.result = p020ai.l.b(new Fj.m(this, 7));
        this.errorLiveData = new MutableLiveData<>();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0035  */
    private final MediaEntity createMediaEntityToAdd() {
        boolean z10;
        CollectionItemView collectionItemView = this.itemToAddToPlaylist;
        if (collectionItemView != null) {
            try {
                MediaEntity mediaEntityI = C1012e.i(collectionItemView);
                LibraryAttributes libraryAttributes = mediaEntityI.getLibraryAttributes();
                if (libraryAttributes != null) {
                    libraryAttributes.getInMyLibrary();
                }
                LibraryAttributes libraryAttributes2 = mediaEntityI.getLibraryAttributes();
                AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes2 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes2 : null;
                if (albumLibraryAttributes != null) {
                    LibraryAttributes libraryAttributes3 = mediaEntityI.getLibraryAttributes();
                    if (libraryAttributes3 != null) {
                        z10 = true;
                        if (!libraryAttributes3.getInMyLibrary() || !this.isAddItemToPlaylist) {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    albumLibraryAttributes.setStrictLibraryInstance(z10);
                }
                return mediaEntityI;
            } catch (RuntimeException e10) {
                e10.getStackTrace();
            }
        }
        return null;
    }

    private final String getDescriptionFromPlaylistSession() {
        J9.a aVar = this.playlistSession;
        if (aVar != null) {
            return aVar.getPlaylistProperty(J6.f.a.PLAYLIST_DESCRIPTION);
        }
        return null;
    }

    private final J9.a getExistingPlaylistSession() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return AppleMusicApplication.a.c().f37876H;
    }

    private final String getTitleFromPlaylistSession() {
        J9.a aVar = this.playlistSession;
        if (aVar != null) {
            return aVar.getPlaylistProperty(J6.f.a.PLAYLIST_NAME);
        }
        return null;
    }

    private final H<Boolean> loadDataForNewPlaylist() {
        Map<String, CollectionItemView> children;
        int i10 = 2;
        Objects.toString(getExistingPlaylistSession());
        J9.a existingPlaylistSession = getExistingPlaylistSession();
        this.playlistSession = existingPlaylistSession;
        if (existingPlaylistSession != null) {
            String titleFromPlaylistSession = getTitleFromPlaylistSession();
            if (titleFromPlaylistSession == null) {
                titleFromPlaylistSession = "";
            }
            setUserPlaylistTitle(titleFromPlaylistSession);
            String descriptionFromPlaylistSession = getDescriptionFromPlaylistSession();
            setUserPlaylistDescription(descriptionFromPlaylistSession != null ? descriptionFromPlaylistSession : "");
        } else {
            if (this.launchMode != 2) {
                LibraryPlaylist libraryPlaylist = new LibraryPlaylist(this.persistentId);
                N6.f.a aVar = new N6.f.a();
                aVar.f13181f = false;
                aVar.f13160r = true;
                return Transformations.a(MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntity(new MediaApiQueryCmd.Builder().forEntity(libraryPlaylist).withMediaLibraryQueryParams(new N6.f(aVar)).withSources(G.b.m(2)).withMergeStrategy(G.b.m(1)).withQueryResults(true).build()), new C3087a(this, i10));
            }
            MediaEntity mediaEntityCreateMediaEntityToAdd = createMediaEntityToAdd();
            ArrayList arrayList = new ArrayList();
            if (this.isAddingMultipleItems) {
                CollectionItemView collectionItemView = this.itemToAddToPlaylist;
                if (collectionItemView instanceof Playlist) {
                    if ((collectionItemView != null ? collectionItemView.getId() : null) == null) {
                        CollectionItemView collectionItemView2 = this.itemToAddToPlaylist;
                        Playlist playlist = collectionItemView2 instanceof Playlist ? (Playlist) collectionItemView2 : null;
                        if (playlist != null && (children = playlist.getChildren()) != null) {
                            ArrayList arrayList2 = new ArrayList(children.size());
                            Iterator<Map.Entry<String, CollectionItemView>> it = children.entrySet().iterator();
                            while (it.hasNext()) {
                                arrayList2.add(Boolean.valueOf(arrayList.add(C1012e.i(it.next().getValue()))));
                            }
                        }
                        arrayList.size();
                    }
                }
            }
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 != null && ((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
                J9.a.b bVar = J9.a.b.NEW;
                L0 l0C = Gj.p.c();
                Xj.c cVar = Y.f13596a;
                this.playlistSession = new I9.d(bVar, Nj.H.a(ei.e.a.C0675a.c(l0C, Uj.q.f22955a.z0())), null, this.parentPid, mediaEntityCreateMediaEntityToAdd, arrayList, mediaLibraryD0, 4);
            }
            if ((this.itemToAddToPlaylist != null && mediaEntityCreateMediaEntityToAdd == null) || mediaLibraryD0 == null) {
                this.errorLiveData.postValue(h.GENERIC_ERROR_WITHOUT_RETRY);
            }
        }
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(Boolean.TRUE);
        return mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean loadDataForNewPlaylist$lambda$3(NewPlaylistViewModel newPlaylistViewModel, MediaApiResponse mediaApiResponse) {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaApiResponse == null || mediaLibraryD0 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
            newPlaylistViewModel.errorLiveData.postValue(h.GENERIC_ERROR_WITHOUT_RETRY);
            return false;
        }
        newPlaylistViewModel.setPageResponse(mediaApiResponse);
        J9.a.b bVar = J9.a.b.EXISTING;
        L0 l0C = Gj.p.c();
        Xj.c cVar = Y.f13596a;
        newPlaylistViewModel.playlistSession = new I9.d(bVar, Nj.H.a(ei.e.a.C0675a.c(l0C, Uj.q.f22955a.z0())), newPlaylistViewModel.getPageResponse(), newPlaylistViewModel.persistentId, null, null, mediaLibraryD0, 48);
        String titleFromPlaylistSession = newPlaylistViewModel.getTitleFromPlaylistSession();
        if (titleFromPlaylistSession == null) {
            titleFromPlaylistSession = "";
        }
        newPlaylistViewModel.setUserPlaylistTitle(titleFromPlaylistSession);
        String descriptionFromPlaylistSession = newPlaylistViewModel.getDescriptionFromPlaylistSession();
        newPlaylistViewModel.setUserPlaylistDescription(descriptionFromPlaylistSession != null ? descriptionFromPlaylistSession : "");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H result_delegate$lambda$1(NewPlaylistViewModel newPlaylistViewModel) {
        return Transformations.b(newPlaylistViewModel.reloadTrigger, new C2431e(newPlaylistViewModel, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H result_delegate$lambda$1$lambda$0(NewPlaylistViewModel newPlaylistViewModel, Unit unit) {
        return UtilsKt.e(newPlaylistViewModel.loadDataForNewPlaylist(), newPlaylistViewModel.selectedItemSateLiveData);
    }

    public static /* synthetic */ void setArgs$default(NewPlaylistViewModel newPlaylistViewModel, Long l, boolean z10, Bundle bundle, MediaEntity mediaEntity, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        boolean z11 = z10;
        if ((i10 & 16) != 0) {
            j10 = 0;
        }
        newPlaylistViewModel.setArgs(l, z11, bundle, mediaEntity, j10);
    }

    private final void updateCustomArtworkInPlaylistSession(Uri customArtworkUri) {
        String path;
        J9.a aVar;
        if (!"mounted".equals(Environment.getExternalStorageState()) || (path = customArtworkUri.getPath()) == null || !new File(path).exists() || (aVar = this.playlistSession) == null) {
            return;
        }
        aVar.setPlaylistProperty(J6.f.a.PLAYLIST_ARTWORK_URL, customArtworkUri.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object waitForSaveToComplete(long j10, Continuation<? super Unit> continuation) throws Throwable {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f39444c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f39444c = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objR = cVar.f39442a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = cVar.f39444c;
        try {
            if (i11 == 0) {
                p020ai.r.b(objR);
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 == null) {
                    return Unit.f62964a;
                }
                Kh.j jVarF = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37788r.i(p502yh.a.a()).f(new d(j10));
                TimeUnit timeUnit = TimeUnit.SECONDS;
                Kh.y yVarO = jVarF.o(5L);
                cVar.f39444c = 1;
                C1709l c1709l = new C1709l(1, W.c(cVar));
                c1709l.s();
                R0 r10 = new R0(c1709l);
                c1709l.u(new Q0(r10, 0));
                yVarO.d(r10);
                objR = c1709l.r();
                if (objR == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(objR);
            }
            kotlin.jvm.internal.l.d(objR);
        } catch (Exception e10) {
            e10.getMessage();
        }
        return Unit.f62964a;
    }

    public final CoverArtworkRecipe getCoverArtworkRecipe() {
        return this.coverArtworkRecipe;
    }

    public final List<p277n7.a.C0776a> getCoversList() {
        return this.coversList;
    }

    public final MutableLiveData<h> getErrorLiveData() {
        return this.errorLiveData;
    }

    public final MediaEntity getExistingPlaylist() {
        return this.existingPlaylist;
    }

    public final F9.a getFilterByEntity() {
        return this.filterByEntity;
    }

    /* JADX INFO: renamed from: getInitialPlaylistVisibility, reason: from getter */
    public final boolean getMInitialVisibility() {
        return this.mInitialVisibility;
    }

    public final int getLaunchMode() {
        return this.launchMode;
    }

    public final MediaApiResponse getPageResponse() {
        MediaApiResponse mediaApiResponse = this.pageResponse;
        if (mediaApiResponse != null) {
            return mediaApiResponse;
        }
        kotlin.jvm.internal.l.m("pageResponse");
        throw null;
    }

    public final long getPersistentId() {
        return this.persistentId;
    }

    public final String getPlaylistImageUrl() {
        return this.playlistImageUrl;
    }

    public final String[] getPlaylistImageUrls() {
        return this.playlistImageUrls;
    }

    public final J9.a getPlaylistSession() {
        return this.playlistSession;
    }

    public final H<Pair<Boolean, Set<Integer>>> getResult() {
        return (H) this.result.getValue();
    }

    public final Set<Integer> getSelectedItemIds() {
        return this.selectedItemIds;
    }

    public final boolean getTempArtwork() {
        return this.tempArtwork;
    }

    public final String getUserPlaylistDescription() {
        return this.userPlaylistDescription;
    }

    public final String getUserPlaylistTitle() {
        return this.userPlaylistTitle;
    }

    /* JADX INFO: renamed from: isShowOfflineContentOnly, reason: from getter */
    public final boolean getIsShowOfflineContentOnly() {
        return this.isShowOfflineContentOnly;
    }

    /* JADX INFO: renamed from: isUserInputOnPlaylistVisibility, reason: from getter */
    public final boolean getMIsUserInputOnVisibility() {
        return this.mIsUserInputOnVisibility;
    }

    public final void refreshData() {
        this.reloadTrigger.setValue(Unit.f62964a);
    }

    public final void refreshState() {
        this.selectedItemSateLiveData.postValue(this.selectedItemIds);
    }

    public final void removeSelectedTrackPositions() {
        Set<Integer> set = this.selectedItemIds;
        kotlin.jvm.internal.l.g(set, "<this>");
        Iterator it = p042bi.v.E0(set, p086di.c.f56890a).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            J9.a aVar = this.playlistSession;
            if (aVar != null) {
                aVar.removeItemAtIdx(iIntValue);
            }
        }
    }

    public final void saveCoverRecipe(CoverArtworkRecipe recipe) {
        this.coverArtworkRecipe = recipe;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0080  */
    /* JADX WARN: Code duplicated, block: B:36:0x008f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0094  */
    /* JADX WARN: Code duplicated, block: B:41:0x0098  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object savePlaylistSession(Continuation<? super com.apple.android.medialibrary.results.c> continuation) {
        b bVar;
        NewPlaylistViewModel newPlaylistViewModel;
        com.apple.android.medialibrary.results.c cVar;
        NewPlaylistViewModel newPlaylistViewModel2;
        CollectionItemView collectionItemView;
        CollectionItemView collectionItemView2;
        String id2;
        BaseContentItem baseContentItem;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f39441e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f39441e = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objX = bVar.f39439c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = bVar.f39441e;
        if (i11 == 0) {
            p020ai.r.b(objX);
            this.tempArtwork = false;
            J9.a aVar2 = this.playlistSession;
            if (aVar2 != null) {
                bVar.f39437a = this;
                bVar.f39441e = 1;
                objX = aVar2.x(bVar);
                if (objX != aVar) {
                }
                return aVar;
            }
            return null;
        }
        if (i11 == 1) {
            this = bVar.f39437a;
            p020ai.r.b(objX);
        } else {
            if (i11 == 2) {
                cVar = bVar.f39438b;
                newPlaylistViewModel = bVar.f39437a;
                p020ai.r.b(objX);
                if (newPlaylistViewModel.itemToAddToPlaylist != null) {
                    p202ja.Y y10 = p202ja.Y.f60604a;
                    bVar.f39437a = newPlaylistViewModel;
                    bVar.f39438b = cVar;
                    bVar.f39441e = 3;
                    objX = y10.d(bVar);
                    if (objX != aVar) {
                        newPlaylistViewModel2 = newPlaylistViewModel;
                    }
                    return aVar;
                }
                return cVar;
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cVar = bVar.f39438b;
            newPlaylistViewModel2 = bVar.f39437a;
            p020ai.r.b(objX);
        }
        if (objX == MediaLibrary.b.AddToPlaylistBehaviorAddToLibrary) {
            collectionItemView = newPlaylistViewModel2.itemToAddToPlaylist;
            if (collectionItemView != null) {
                collectionItemView.setInLibrary(true);
            }
            collectionItemView2 = newPlaylistViewModel2.itemToAddToPlaylist;
            if (collectionItemView2 != null) {
                id2 = collectionItemView2.getId();
            } else {
                id2 = null;
            }
            AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent = new AddToLibrarySuccessMLEvent(id2, 3);
            CollectionItemView collectionItemView3 = newPlaylistViewModel2.itemToAddToPlaylist;
            baseContentItem = collectionItemView3 instanceof BaseContentItem ? (BaseContentItem) collectionItemView3 : null;
            if (baseContentItem != null) {
                baseContentItem.getArtistId();
            }
            P9.f.a(new P9.d(27, addToLibrarySuccessMLEvent));
        }
        return cVar;
        com.apple.android.medialibrary.results.c cVar2 = (com.apple.android.medialibrary.results.c) objX;
        if (cVar2 != null) {
            if (cVar2.f37816a.code() != SVMediaError.a.NoError) {
                return cVar2;
            }
            bVar.f39437a = this;
            bVar.f39438b = cVar2;
            bVar.f39441e = 2;
            if (this.waitForSaveToComplete(cVar2.f37817b, bVar) != aVar) {
                newPlaylistViewModel = this;
                cVar = cVar2;
                if (newPlaylistViewModel.itemToAddToPlaylist != null) {
                    p202ja.Y y11 = p202ja.Y.f60604a;
                    bVar.f39437a = newPlaylistViewModel;
                    bVar.f39438b = cVar;
                    bVar.f39441e = 3;
                    objX = y11.d(bVar);
                    if (objX != aVar) {
                        newPlaylistViewModel2 = newPlaylistViewModel;
                        if (objX == MediaLibrary.b.AddToPlaylistBehaviorAddToLibrary) {
                            collectionItemView = newPlaylistViewModel2.itemToAddToPlaylist;
                            if (collectionItemView != null) {
                                collectionItemView.setInLibrary(true);
                            }
                            collectionItemView2 = newPlaylistViewModel2.itemToAddToPlaylist;
                            if (collectionItemView2 != null) {
                                id2 = collectionItemView2.getId();
                            } else {
                                id2 = null;
                            }
                            AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent2 = new AddToLibrarySuccessMLEvent(id2, 3);
                            CollectionItemView collectionItemView4 = newPlaylistViewModel2.itemToAddToPlaylist;
                            if (collectionItemView4 instanceof BaseContentItem) {
                            }
                            if (baseContentItem != null) {
                                baseContentItem.getArtistId();
                            }
                            P9.f.a(new P9.d(27, addToLibrarySuccessMLEvent2));
                        }
                    }
                }
                return cVar;
            }
            return aVar;
        }
        return null;
    }

    public final void saveTitleToPlaylistSession(String title) {
        kotlin.jvm.internal.l.g(title, "title");
        J9.a aVar = this.playlistSession;
        if (aVar != null) {
            aVar.setPlaylistProperty(J6.f.a.PLAYLIST_NAME, title);
        }
    }

    public final void setArgs(Long pid, boolean isLibraryContext, Bundle extra, MediaEntity existingEntity, long parentPid) {
        this.persistentId = pid != null ? pid.longValue() : 0L;
        if (existingEntity != null) {
            this.existingPlaylist = existingEntity;
        }
        this.isAddItemToPlaylist = isLibraryContext;
        if (extra != null) {
            this.launchMode = extra.getInt("launchMode", 2);
            this.isLibraryContext = isLibraryContext;
            this.isAddItemToPlaylist = extra.getBoolean("intent_key_add_item_to_playlist_in_mode", false);
            Serializable serializable = extra.getSerializable("intent_key_add_item_to_playlist");
            CollectionItemView collectionItemView = serializable instanceof CollectionItemView ? (CollectionItemView) serializable : null;
            if (collectionItemView == null) {
                collectionItemView = this.itemToAddToPlaylist;
            }
            this.itemToAddToPlaylist = collectionItemView;
            this.isAddingMultipleItems = extra.getBoolean("intent_key_is_adding_multiple_items_to_playlist", false);
            this.filterByEntity = (F9.a) extra.getParcelable("intent_key_filter_by_entity");
            this.isShowOfflineContentOnly = extra.getBoolean("intent_key_library_downloaded_music");
        }
        this.parentPid = parentPid;
    }

    public final void setCoverArtworkRecipe(CoverArtworkRecipe coverArtworkRecipe) {
        this.coverArtworkRecipe = coverArtworkRecipe;
    }

    public final void setCoversList(List<p277n7.a.C0776a> list) {
        this.coversList = list;
    }

    public final void setFilterByEntity(F9.a aVar) {
        this.filterByEntity = aVar;
    }

    public final void setLaunchMode(int i10) {
        this.launchMode = i10;
    }

    public final void setPageResponse(MediaApiResponse mediaApiResponse) {
        kotlin.jvm.internal.l.g(mediaApiResponse, "<set-?>");
        this.pageResponse = mediaApiResponse;
    }

    public final void setPersistentId(long j10) {
        this.persistentId = j10;
    }

    public final void setPlaylistImageUrl(String str) {
        this.playlistImageUrl = str;
    }

    public final void setPlaylistImageUrls(String[] strArr) {
        this.playlistImageUrls = strArr;
    }

    public final void setShowOfflineContentOnly(boolean z10) {
        this.isShowOfflineContentOnly = z10;
    }

    public final void setTempArtwork(boolean z10) {
        this.tempArtwork = z10;
    }

    public final void setUserInputOnPlaylistVisibility(boolean isUserInput) {
        this.mIsUserInputOnVisibility = isUserInput;
    }

    public final void setUserPlaylistDescription(String value) {
        kotlin.jvm.internal.l.g(value, "value");
        this.userPlaylistDescription = Html.fromHtml(value, 63).toString();
    }

    public final void setUserPlaylistTitle(String value) {
        kotlin.jvm.internal.l.g(value, "value");
        this.userPlaylistTitle = Html.fromHtml(value, 63).toString();
    }

    public final void storeInitialPlaylistVisibility(boolean isVisible) {
        this.mInitialVisibility = isVisible;
    }

    public final void updatePlaylistWithCroppedImage(Uri customArtworkUri) {
        Attributes attributes;
        CollectionItemView collectionItemView;
        kotlin.jvm.internal.l.g(customArtworkUri, "customArtworkUri");
        updateCustomArtworkInPlaylistSession(customArtworkUri);
        long j10 = this.persistentId;
        if (j10 != 0) {
            p179i7.j jVar = p179i7.j.INSTANCE;
            jVar.s(j10);
            jVar.u(this.persistentId);
            MediaEntity existingPlaylist = getExistingPlaylist();
            String artworkToken = null;
            if (existingPlaylist != null && (collectionItemView = existingPlaylist.toCollectionItemView(null, false)) != null) {
                artworkToken = collectionItemView.getArtworkToken();
            }
            String strQ = N.q(this.persistentId, artworkToken, ArtworkVariantType.DEFAULT);
            if (strQ != null) {
                jVar.v(strQ);
            } else {
                C0993k.e();
            }
        }
        MediaEntity mediaEntity = this.existingPlaylist;
        if (mediaEntity != null && (attributes = mediaEntity.getAttributes()) != null) {
            String string = customArtworkUri.toString();
            kotlin.jvm.internal.l.f(string, "toString(...)");
            attributes.setArtwork(new Artwork(string));
        }
        this.tempArtwork = true;
        refreshData();
    }

    public static /* synthetic */ void getLaunchMode$annotations() {
    }
}
