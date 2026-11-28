package com.apple.android.music.collection.mediaapi.viewmodel;

import ai.C8535l;
import ai.C8541r;
import ai.InterfaceC8534k;
import android.app.Application;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.text.Html;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import bi.C10083v;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.C10516c;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.library3.C12957W;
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
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15517Q0;
import com.apple.android.music.utils.C15518R0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19981l;
import p047C3.C0532k;
import p053C9.C0589e;
import p083Dh.InterfaceC0876h;
import p118F9.C1355a;
import p128Fj.C1464m;
import p129G.C1477b;
import p149Gj.C1725p;
import p180I9.C2322d;
import p198J6.InterfaceC2836f;
import p201J9.InterfaceC2854a;
import p230Kh.C3329j;
import p230Kh.C3344y;
import p280N6.C3918f;
import p292Nj.C4054H;
import p292Nj.C4063L0;
import p292Nj.C4087Y;
import p292Nj.C4111l;
import p324P9.C4592d;
import p324P9.C4594f;
import p424U5.C6644e;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p567b9.C9874a;
import p608di.C18161c;
import p625ei.InterfaceC18310e;
import p689i7.EnumC19125j;
import p712ja.C19412Y;
import p776n7.C20765a;
import p926w6.C24319b;
import p926w6.C24320c;
import p979yh.C25431a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\b\r\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u009e\u00012\u00020\u0001:\u0002\u009f\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J?\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u000f¢\u0006\u0004\b\u001d\u0010\u0013J\u0015\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\b¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\b¢\u0006\u0004\b(\u0010$J\r\u0010)\u001a\u00020\b¢\u0006\u0004\b)\u0010&J\u0017\u0010,\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b,\u0010-J\u0015\u00100\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u0015\u00103\u001a\b\u0012\u0004\u0012\u00020\b02H\u0002¢\u0006\u0004\b3\u00104J\u0018\u00106\u001a\u00020\u000f2\u0006\u00105\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b6\u00107J\u0011\u00108\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b8\u00109J\u0011\u0010:\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b:\u00109J\u0011\u0010;\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b;\u0010\u0016J\u0011\u0010<\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b<\u0010\u001cJ\u0017\u0010=\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b=\u00101R\"\u0010>\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010&\"\u0004\bA\u0010$R\"\u0010B\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR(\u0010I\u001a\u00020H8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\bI\u0010J\u0012\u0004\bO\u0010\u0013\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00020H0P8\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u0016\u0010U\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010?R\u0018\u0010W\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Y\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010?R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010?R\u0016\u0010\u000e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010CR$\u0010[\u001a\u0004\u0018\u00010Z8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010a\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010?\u001a\u0004\ba\u0010&\"\u0004\bb\u0010$R$\u0010c\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u00109\"\u0004\bf\u0010!R*\u0010h\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010g8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u0016\u0010n\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010?R\u0016\u0010o\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010?R$\u0010p\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010-R*\u0010w\u001a\n\u0012\u0004\u0012\u00020v\u0018\u00010u8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R+\u0010~\u001a\u00020\u001e2\u0006\u0010}\u001a\u00020\u001e8\u0006@FX\u0086\u000e¢\u0006\u0013\n\u0004\b~\u0010d\u001a\u0004\b\u007f\u00109\"\u0005\b\u0080\u0001\u0010!R.\u0010\u0081\u0001\u001a\u00020\u001e2\u0006\u0010}\u001a\u00020\u001e8\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010d\u001a\u0005\b\u0082\u0001\u00109\"\u0005\b\u0083\u0001\u0010!R*\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001b\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001b\u0010\u008d\u0001\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R'\u0010\u0091\u0001\u001a\u0012\u0012\r\u0012\u000b \u0090\u0001*\u0004\u0018\u00010\u000f0\u000f0\u008f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R%\u0010\u0094\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020H0\u0093\u00010\u008f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0092\u0001R9\u0010\u0099\u0001\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\b\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020H0\u0093\u00010\u0095\u0001028FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0005\b\u0098\u0001\u00104R$\u0010\u009b\u0001\u001a\n\u0012\u0005\u0012\u00030\u009a\u00010\u008f\u00018\u0006¢\u0006\u0010\n\u0006\b\u009b\u0001\u0010\u0092\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001¨\u0006 \u0001"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "pid", "", "isLibraryContext", "Landroid/os/Bundle;", "extra", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "existingEntity", "parentPid", "", "setArgs", "(Ljava/lang/Long;ZLandroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;J)V", "refreshData", "()V", "refreshState", "getExistingPlaylist", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lcom/apple/android/medialibrary/results/c;", "savePlaylistSession", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LJ9/a;", "getPlaylistSession", "()LJ9/a;", "removeSelectedTrackPositions", "", "title", "saveTitleToPlaylistSession", "(Ljava/lang/String;)V", "isUserInput", "setUserInputOnPlaylistVisibility", "(Z)V", "isUserInputOnPlaylistVisibility", "()Z", "isVisible", "storeInitialPlaylistVisibility", "getInitialPlaylistVisibility", "Lcom/apple/android/music/model/CoverArtworkRecipe;", "recipe", "saveCoverRecipe", "(Lcom/apple/android/music/model/CoverArtworkRecipe;)V", "Landroid/net/Uri;", "customArtworkUri", "updatePlaylistWithCroppedImage", "(Landroid/net/Uri;)V", "Landroidx/lifecycle/H;", "loadDataForNewPlaylist", "()Landroidx/lifecycle/H;", "commandId", "waitForSaveToComplete", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTitleFromPlaylistSession", "()Ljava/lang/String;", "getDescriptionFromPlaylistSession", "createMediaEntityToAdd", "getExistingPlaylistSession", "updateCustomArtworkInPlaylistSession", "tempArtwork", "Z", "getTempArtwork", "setTempArtwork", "persistentId", "J", "getPersistentId", "()J", "setPersistentId", "(J)V", "", "launchMode", "I", "getLaunchMode", "()I", "setLaunchMode", "(I)V", "getLaunchMode$annotations", "", "selectedItemIds", "Ljava/util/Set;", "getSelectedItemIds", "()Ljava/util/Set;", "isAddItemToPlaylist", "Lcom/apple/android/music/model/CollectionItemView;", "itemToAddToPlaylist", "Lcom/apple/android/music/model/CollectionItemView;", "isAddingMultipleItems", "LF9/a;", "filterByEntity", "LF9/a;", "getFilterByEntity", "()LF9/a;", "setFilterByEntity", "(LF9/a;)V", "isShowOfflineContentOnly", "setShowOfflineContentOnly", "playlistImageUrl", "Ljava/lang/String;", "getPlaylistImageUrl", "setPlaylistImageUrl", "", "playlistImageUrls", "[Ljava/lang/String;", "getPlaylistImageUrls", "()[Ljava/lang/String;", "setPlaylistImageUrls", "([Ljava/lang/String;)V", "mIsUserInputOnVisibility", "mInitialVisibility", "coverArtworkRecipe", "Lcom/apple/android/music/model/CoverArtworkRecipe;", "getCoverArtworkRecipe", "()Lcom/apple/android/music/model/CoverArtworkRecipe;", "setCoverArtworkRecipe", "", "Ln7/a$a;", "coversList", "Ljava/util/List;", "getCoversList", "()Ljava/util/List;", "setCoversList", "(Ljava/util/List;)V", "value", "userPlaylistTitle", "getUserPlaylistTitle", "setUserPlaylistTitle", "userPlaylistDescription", "getUserPlaylistDescription", "setUserPlaylistDescription", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "pageResponse", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "getPageResponse", "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "setPageResponse", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V", "playlistSession", "LJ9/a;", "existingPlaylist", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", "reloadTrigger", "Landroidx/lifecycle/MutableLiveData;", "", "selectedItemSateLiveData", "Lkotlin/Pair;", "result$delegate", "Lai/k;", "getResult", "result", "Lcom/apple/android/music/collection/mediaapi/viewmodel/h;", "errorLiveData", "getErrorLiveData", "()Landroidx/lifecycle/MutableLiveData;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class NewPlaylistViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "NewPlaylistViewModel";
    private CoverArtworkRecipe coverArtworkRecipe;
    private List<C20765a.a> coversList;
    private final MutableLiveData<EnumC11154h> errorLiveData;
    private MediaEntity existingPlaylist;
    private C1355a filterByEntity;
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
    private InterfaceC2854a playlistSession;
    private final MutableLiveData<Unit> reloadTrigger;

    /* JADX INFO: renamed from: result$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k result;
    private final Set<Integer> selectedItemIds;
    private final MutableLiveData<Set<Integer>> selectedItemSateLiveData;
    private boolean tempArtwork;
    private volatile String userPlaylistDescription;
    private volatile String userPlaylistTitle;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel", m24904f = "NewPlaylistViewModel.kt", m24905l = {C13449BR.isPointerOnTop, C13449BR.isSeeAllInvisible, C13449BR.isSeeAllVisible}, m24906m = "savePlaylistSession")
    public static final class C11086b extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public NewPlaylistViewModel f40615a;

        /* JADX INFO: renamed from: b */
        public C10516c f40616b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f40617c;

        /* JADX INFO: renamed from: e */
        public int f40619e;

        public C11086b(Continuation<? super C11086b> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f40617c = obj;
            this.f40619e |= Integer.MIN_VALUE;
            return NewPlaylistViewModel.this.savePlaylistSession(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel", m24904f = "NewPlaylistViewModel.kt", m24905l = {C13449BR.lineSpacing}, m24906m = "waitForSaveToComplete")
    public static final class C11087c extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f40620a;

        /* JADX INFO: renamed from: c */
        public int f40622c;

        public C11087c(Continuation<? super C11087c> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f40620a = obj;
            this.f40622c |= Integer.MIN_VALUE;
            return NewPlaylistViewModel.this.waitForSaveToComplete(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11088d<T> implements InterfaceC0876h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ long f40623a;

        public C11088d(long j10) {
            this.f40623a = j10;
        }

        @Override // p083Dh.InterfaceC0876h
        public final boolean test(Object obj) {
            C24320c cloudServiceEvent = (C24320c) obj;
            C19981l.m26525g(cloudServiceEvent, "cloudServiceEvent");
            String unused = NewPlaylistViewModel.TAG;
            Objects.toString(cloudServiceEvent.f82168a);
            if (cloudServiceEvent.f82168a == C24320c.a.ENTITY_CHANGE_EVENT && (cloudServiceEvent instanceof C24319b)) {
                return ((C24319b) cloudServiceEvent).f82167b == this.f40623a;
            }
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewPlaylistViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.launchMode = 2;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.selectedItemIds = linkedHashSet;
        this.mInitialVisibility = true;
        this.userPlaylistTitle = "";
        this.userPlaylistDescription = "";
        this.reloadTrigger = new MutableLiveData<>(Unit.f64582a);
        this.selectedItemSateLiveData = new MutableLiveData<>(linkedHashSet);
        this.result = C8535l.m11031b(new C1464m(this, 7));
        this.errorLiveData = new MutableLiveData<>();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0035  */
    private final MediaEntity createMediaEntityToAdd() {
        boolean z10;
        CollectionItemView collectionItemView = this.itemToAddToPlaylist;
        if (collectionItemView != null) {
            try {
                MediaEntity mediaEntityM1173i = C0589e.m1173i(collectionItemView);
                LibraryAttributes libraryAttributes = mediaEntityM1173i.getLibraryAttributes();
                if (libraryAttributes != null) {
                    libraryAttributes.getInMyLibrary();
                }
                LibraryAttributes libraryAttributes2 = mediaEntityM1173i.getLibraryAttributes();
                AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes2 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes2 : null;
                if (albumLibraryAttributes != null) {
                    LibraryAttributes libraryAttributes3 = mediaEntityM1173i.getLibraryAttributes();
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
                return mediaEntityM1173i;
            } catch (RuntimeException e10) {
                e10.getStackTrace();
            }
        }
        return null;
    }

    private final String getDescriptionFromPlaylistSession() {
        InterfaceC2854a interfaceC2854a = this.playlistSession;
        if (interfaceC2854a != null) {
            return interfaceC2854a.getPlaylistProperty(InterfaceC2836f.a.PLAYLIST_DESCRIPTION);
        }
        return null;
    }

    private final InterfaceC2854a getExistingPlaylistSession() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return AppleMusicApplication.C10541a.m15195c().f38473H;
    }

    private final String getTitleFromPlaylistSession() {
        InterfaceC2854a interfaceC2854a = this.playlistSession;
        if (interfaceC2854a != null) {
            return interfaceC2854a.getPlaylistProperty(InterfaceC2836f.a.PLAYLIST_NAME);
        }
        return null;
    }

    private final AbstractC9138H<Boolean> loadDataForNewPlaylist() {
        Map<String, CollectionItemView> children;
        int i10 = 2;
        Objects.toString(getExistingPlaylistSession());
        InterfaceC2854a existingPlaylistSession = getExistingPlaylistSession();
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
                C3918f.a aVar = new C3918f.a();
                aVar.f13347f = false;
                aVar.f13325r = true;
                return Transformations.m12794a(MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntity(new MediaApiQueryCmd.Builder().forEntity(libraryPlaylist).withMediaLibraryQueryParams(new C3918f(aVar)).withSources(C1477b.m2539m(2)).withMergeStrategy(C1477b.m2539m(1)).withQueryResults(true).build()), new C9874a(this, i10));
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
                                arrayList2.add(Boolean.valueOf(arrayList.add(C0589e.m1173i(it.next().getValue()))));
                            }
                        }
                        arrayList.size();
                    }
                }
            }
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 != null && ((C10503a) mediaLibraryM15114d0).isReady()) {
                InterfaceC2854a.b bVar = InterfaceC2854a.b.NEW;
                C4063L0 c4063l0M2943c = C1725p.m2943c();
                C7858c c7858c = C4087Y.f13770a;
                this.playlistSession = new C2322d(bVar, C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(c4063l0M2943c, C6890q.f23247a.mo6852z0())), null, this.parentPid, mediaEntityCreateMediaEntityToAdd, arrayList, mediaLibraryM15114d0, 4);
            }
            if ((this.itemToAddToPlaylist != null && mediaEntityCreateMediaEntityToAdd == null) || mediaLibraryM15114d0 == null) {
                this.errorLiveData.postValue(EnumC11154h.GENERIC_ERROR_WITHOUT_RETRY);
            }
        }
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(Boolean.TRUE);
        return mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean loadDataForNewPlaylist$lambda$3(NewPlaylistViewModel newPlaylistViewModel, MediaApiResponse mediaApiResponse) {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaApiResponse == null || mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).isReady()) {
            newPlaylistViewModel.errorLiveData.postValue(EnumC11154h.GENERIC_ERROR_WITHOUT_RETRY);
            return false;
        }
        newPlaylistViewModel.setPageResponse(mediaApiResponse);
        InterfaceC2854a.b bVar = InterfaceC2854a.b.EXISTING;
        C4063L0 c4063l0M2943c = C1725p.m2943c();
        C7858c c7858c = C4087Y.f13770a;
        newPlaylistViewModel.playlistSession = new C2322d(bVar, C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(c4063l0M2943c, C6890q.f23247a.mo6852z0())), newPlaylistViewModel.getPageResponse(), newPlaylistViewModel.persistentId, null, null, mediaLibraryM15114d0, 48);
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
    public static final AbstractC9138H result_delegate$lambda$1(NewPlaylistViewModel newPlaylistViewModel) {
        return Transformations.m12795b(newPlaylistViewModel.reloadTrigger, new C6644e(newPlaylistViewModel, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC9138H result_delegate$lambda$1$lambda$0(NewPlaylistViewModel newPlaylistViewModel, Unit unit) {
        return UtilsKt.m15596e(newPlaylistViewModel.loadDataForNewPlaylist(), newPlaylistViewModel.selectedItemSateLiveData);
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
        InterfaceC2854a interfaceC2854a;
        if (!"mounted".equals(Environment.getExternalStorageState()) || (path = customArtworkUri.getPath()) == null || !new File(path).exists() || (interfaceC2854a = this.playlistSession) == null) {
            return;
        }
        interfaceC2854a.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_ARTWORK_URL, customArtworkUri.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object waitForSaveToComplete(long j10, Continuation<? super Unit> continuation) throws Throwable {
        C11087c c11087c;
        if (continuation instanceof C11087c) {
            c11087c = (C11087c) continuation;
            int i10 = c11087c.f40622c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c11087c.f40622c = i10 - Integer.MIN_VALUE;
            } else {
                c11087c = new C11087c(continuation);
            }
        } else {
            c11087c = new C11087c(continuation);
        }
        Object objM6244r = c11087c.f40620a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c11087c.f40622c;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM6244r);
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 == null) {
                    return Unit.f64582a;
                }
                C3329j c3329jM32276f = ((C10503a) mediaLibraryM15114d0).f38382r.m32278i(C25431a.m31570a()).m32276f(new C11088d(j10));
                TimeUnit timeUnit = TimeUnit.SECONDS;
                C3344y c3344yM32283o = c3329jM32276f.m32283o(5L);
                c11087c.f40622c = 1;
                C4111l c4111l = new C4111l(1, C12957W.m16698c(c11087c));
                c4111l.m6245s();
                C15518R0 c15518r0 = new C15518R0(c4111l);
                c4111l.m6247u(new C15517Q0(c15518r0, 0));
                c3344yM32283o.mo32274d(c15518r0);
                objM6244r = c4111l.m6244r();
                if (objM6244r == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM6244r);
            }
            C19981l.m26522d(objM6244r);
        } catch (Exception e10) {
            e10.getMessage();
        }
        return Unit.f64582a;
    }

    public final CoverArtworkRecipe getCoverArtworkRecipe() {
        return this.coverArtworkRecipe;
    }

    public final List<C20765a.a> getCoversList() {
        return this.coversList;
    }

    public final MutableLiveData<EnumC11154h> getErrorLiveData() {
        return this.errorLiveData;
    }

    public final MediaEntity getExistingPlaylist() {
        return this.existingPlaylist;
    }

    public final C1355a getFilterByEntity() {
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
        C19981l.m26531m("pageResponse");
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

    public final InterfaceC2854a getPlaylistSession() {
        return this.playlistSession;
    }

    public final AbstractC9138H<Pair<Boolean, Set<Integer>>> getResult() {
        return (AbstractC9138H) this.result.getValue();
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
        this.reloadTrigger.setValue(Unit.f64582a);
    }

    public final void refreshState() {
        this.selectedItemSateLiveData.postValue(this.selectedItemIds);
    }

    public final void removeSelectedTrackPositions() {
        Set<Integer> set = this.selectedItemIds;
        C19981l.m26525g(set, "<this>");
        Iterator it = C10083v.m14418E0(set, C18161c.f58399a).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            InterfaceC2854a interfaceC2854a = this.playlistSession;
            if (interfaceC2854a != null) {
                interfaceC2854a.removeItemAtIdx(iIntValue);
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
    public final Object savePlaylistSession(Continuation<? super C10516c> continuation) {
        C11086b c11086b;
        NewPlaylistViewModel newPlaylistViewModel;
        C10516c c10516c;
        NewPlaylistViewModel newPlaylistViewModel2;
        CollectionItemView collectionItemView;
        CollectionItemView collectionItemView2;
        String id2;
        BaseContentItem baseContentItem;
        if (continuation instanceof C11086b) {
            c11086b = (C11086b) continuation;
            int i10 = c11086b.f40619e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c11086b.f40619e = i10 - Integer.MIN_VALUE;
            } else {
                c11086b = new C11086b(continuation);
            }
        } else {
            c11086b = new C11086b(continuation);
        }
        Object objMo3699x = c11086b.f40617c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c11086b.f40619e;
        if (i11 == 0) {
            C8541r.m11034b(objMo3699x);
            this.tempArtwork = false;
            InterfaceC2854a interfaceC2854a = this.playlistSession;
            if (interfaceC2854a != null) {
                c11086b.f40615a = this;
                c11086b.f40619e = 1;
                objMo3699x = interfaceC2854a.mo3699x(c11086b);
                if (objMo3699x != enumC18475a) {
                }
                return enumC18475a;
            }
            return null;
        }
        if (i11 == 1) {
            this = c11086b.f40615a;
            C8541r.m11034b(objMo3699x);
        } else {
            if (i11 == 2) {
                c10516c = c11086b.f40616b;
                newPlaylistViewModel = c11086b.f40615a;
                C8541r.m11034b(objMo3699x);
                if (newPlaylistViewModel.itemToAddToPlaylist != null) {
                    C19412Y c19412y = C19412Y.f62180a;
                    c11086b.f40615a = newPlaylistViewModel;
                    c11086b.f40616b = c10516c;
                    c11086b.f40619e = 3;
                    objMo3699x = c19412y.m25757d(c11086b);
                    if (objMo3699x != enumC18475a) {
                        newPlaylistViewModel2 = newPlaylistViewModel;
                    }
                    return enumC18475a;
                }
                return c10516c;
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c10516c = c11086b.f40616b;
            newPlaylistViewModel2 = c11086b.f40615a;
            C8541r.m11034b(objMo3699x);
        }
        if (objMo3699x == MediaLibrary.EnumC10497b.AddToPlaylistBehaviorAddToLibrary) {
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
            C4594f.m6896a(new C4592d(27, addToLibrarySuccessMLEvent));
        }
        return c10516c;
        C10516c c10516c2 = (C10516c) objMo3699x;
        if (c10516c2 != null) {
            if (c10516c2.f38411a.code() != SVMediaError.EnumC10513a.NoError) {
                return c10516c2;
            }
            c11086b.f40615a = this;
            c11086b.f40616b = c10516c2;
            c11086b.f40619e = 2;
            if (this.waitForSaveToComplete(c10516c2.f38412b, c11086b) != enumC18475a) {
                newPlaylistViewModel = this;
                c10516c = c10516c2;
                if (newPlaylistViewModel.itemToAddToPlaylist != null) {
                    C19412Y c19412y2 = C19412Y.f62180a;
                    c11086b.f40615a = newPlaylistViewModel;
                    c11086b.f40616b = c10516c;
                    c11086b.f40619e = 3;
                    objMo3699x = c19412y2.m25757d(c11086b);
                    if (objMo3699x != enumC18475a) {
                        newPlaylistViewModel2 = newPlaylistViewModel;
                        if (objMo3699x == MediaLibrary.EnumC10497b.AddToPlaylistBehaviorAddToLibrary) {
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
                            C4594f.m6896a(new C4592d(27, addToLibrarySuccessMLEvent2));
                        }
                    }
                }
                return c10516c;
            }
            return enumC18475a;
        }
        return null;
    }

    public final void saveTitleToPlaylistSession(String title) {
        C19981l.m26525g(title, "title");
        InterfaceC2854a interfaceC2854a = this.playlistSession;
        if (interfaceC2854a != null) {
            interfaceC2854a.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_NAME, title);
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
            this.filterByEntity = (C1355a) extra.getParcelable("intent_key_filter_by_entity");
            this.isShowOfflineContentOnly = extra.getBoolean("intent_key_library_downloaded_music");
        }
        this.parentPid = parentPid;
    }

    public final void setCoverArtworkRecipe(CoverArtworkRecipe coverArtworkRecipe) {
        this.coverArtworkRecipe = coverArtworkRecipe;
    }

    public final void setCoversList(List<C20765a.a> list) {
        this.coversList = list;
    }

    public final void setFilterByEntity(C1355a c1355a) {
        this.filterByEntity = c1355a;
    }

    public final void setLaunchMode(int i10) {
        this.launchMode = i10;
    }

    public final void setPageResponse(MediaApiResponse mediaApiResponse) {
        C19981l.m26525g(mediaApiResponse, "<set-?>");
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
        C19981l.m26525g(value, "value");
        this.userPlaylistDescription = Html.fromHtml(value, 63).toString();
    }

    public final void setUserPlaylistTitle(String value) {
        C19981l.m26525g(value, "value");
        this.userPlaylistTitle = Html.fromHtml(value, 63).toString();
    }

    public final void storeInitialPlaylistVisibility(boolean isVisible) {
        this.mInitialVisibility = isVisible;
    }

    public final void updatePlaylistWithCroppedImage(Uri customArtworkUri) {
        Attributes attributes;
        CollectionItemView collectionItemView;
        C19981l.m26525g(customArtworkUri, "customArtworkUri");
        updateCustomArtworkInPlaylistSession(customArtworkUri);
        long j10 = this.persistentId;
        if (j10 != 0) {
            EnumC19125j enumC19125j = EnumC19125j.INSTANCE;
            enumC19125j.m25365s(j10);
            enumC19125j.m25367u(this.persistentId);
            MediaEntity existingPlaylist = getExistingPlaylist();
            String artworkToken = null;
            if (existingPlaylist != null && (collectionItemView = existingPlaylist.toCollectionItemView(null, false)) != null) {
                artworkToken = collectionItemView.getArtworkToken();
            }
            String strM15823q = EnumC11551N.m15823q(this.persistentId, artworkToken, ArtworkVariantType.DEFAULT);
            if (strM15823q != null) {
                enumC19125j.m25368v(strM15823q);
            } else {
                C0532k.m1028e();
            }
        }
        MediaEntity mediaEntity = this.existingPlaylist;
        if (mediaEntity != null && (attributes = mediaEntity.getAttributes()) != null) {
            String string = customArtworkUri.toString();
            C19981l.m26524f(string, "toString(...)");
            attributes.setArtwork(new Artwork(string));
        }
        this.tempArtwork = true;
        refreshData();
    }

    public static /* synthetic */ void getLaunchMode$annotations() {
    }
}
