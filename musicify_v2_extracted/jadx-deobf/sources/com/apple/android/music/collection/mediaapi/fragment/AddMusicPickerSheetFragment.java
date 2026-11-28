package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8535l;
import ai.C8541r;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.C8878g;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.C9190x;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10083v;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.C10516c;
import com.apple.android.music.R;
import com.apple.android.music.collection.DialogFlowViewModel;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController;
import com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Preview;
import com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.utils.EnumC15594w0;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.Log;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p053C9.C0589e;
import p087E.C0911a;
import p089E1.C0953M;
import p198J6.InterfaceC2836f;
import p201J9.InterfaceC2854a;
import p262M9.C3671p;
import p279N5.C3864T;
import p292Nj.C4068O;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p436Uj.C6890q;
import p485X8.C7745u;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p566b8.C9848c;
import p694ic.C19137a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p829q8.AbstractC21926D5;
import p865s3.AbstractC23015a;
import p881t8.C23301b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000½\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001d\b\u0007\u0018\u0000 g2\u00020\u00012\u00020\u0002:\u0001hB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J'\u0010&\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u001bH\u0016¢\u0006\u0004\b&\u0010'J'\u0010(\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u001bH\u0016¢\u0006\u0004\b(\u0010'J\u0019\u0010)\u001a\u0004\u0018\u00010\u00182\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b)\u0010*J!\u0010-\u001a\u00020\u00052\b\u0010+\u001a\u0004\u0018\u00010\u001d2\u0006\u0010,\u001a\u00020\u001bH\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0018H\u0016¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0005H\u0002¢\u0006\u0004\b6\u0010\u0004J\u000f\u00107\u001a\u00020\u0005H\u0002¢\u0006\u0004\b7\u0010\u0004J\u000f\u00108\u001a\u00020\u0005H\u0002¢\u0006\u0004\b8\u0010\u0004JY\u0010@\u001a\u00020\u00052\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020!\u0018\u0001092\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020!\u0018\u0001092\u000e\u0010<\u001a\n\u0012\u0004\u0012\u00020!\u0018\u0001092\u000e\u0010=\u001a\n\u0012\u0004\u0012\u00020!\u0018\u0001092\b\u0010?\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\u00052\u0006\u0010B\u001a\u00020\u0018H\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0005H\u0002¢\u0006\u0004\bE\u0010\u0004J\u000f\u0010F\u001a\u00020\u0005H\u0002¢\u0006\u0004\bF\u0010\u0004J\u000f\u0010G\u001a\u00020\u0005H\u0002¢\u0006\u0004\bG\u0010\u0004R\u001b\u0010M\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u001b\u0010R\u001a\u00020N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010J\u001a\u0004\bP\u0010QR\u0018\u0010T\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010W\u001a\u00020V8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u001e\u0010]\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R&\u0010`\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020!\u0018\u00010_\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010^R&\u0010a\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020!\u0018\u00010_\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010^R&\u0010b\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020!\u0018\u00010_\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010^R&\u0010c\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020!\u0018\u00010_\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010^R\u0014\u0010e\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010f¨\u0006k²\u0006\f\u0010j\u001a\u00020i8\nX\u008a\u0084\u0002²\u0006\f\u0010j\u001a\u00020i8\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;", "<init>", "()V", "", "onPause", "onDestroyView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/view/MenuItem;", LookupType.ITEM, "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "", "librarySectionPosition", "", "title", "navigateToUserLibrarySections", "(ILjava/lang/String;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;", "sectionId", "uiIndex", "addTrackToEditSession", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;I)V", "removeTrackFromEditSession", "isItemInSession", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/Boolean;", "mediaEntityId", "uiPosition", "uncheckCheckboxItemAtPosition", "(Ljava/lang/String;I)V", "onBackPressed", "()Z", "playPausePreview", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;)V", "Landroidx/lifecycle/e0$c;", "getViewModelFactory", "()Landroidx/lifecycle/e0$c;", "initializeVm", "resetPreviewState", "updateArgs", "", "suggested", "liked", "recentlyPlayed", "replayedTracks", "LJ9/a;", "editSession", "showRecommendations", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LJ9/a;)V", "save", "saveAllActiveSubsessions", "(Z)V", "savePlaylist", "showUpdatedPlaylist", "navigateToSearch", "Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;", "mViewModel$delegate", "Lai/k;", "getMViewModel", "()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;", "mViewModel", "Lcom/apple/android/music/collection/DialogFlowViewModel;", "playlistFlowViewModel$delegate", "getPlaylistFlowViewModel", "()Lcom/apple/android/music/collection/DialogFlowViewModel;", "playlistFlowViewModel", "Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;", "mEpoxyCtrl", "Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;", "Lq8/D5;", "mBinding", "Lq8/D5;", "Lb8/c;", "previewPlayer", "Lb8/c;", "Landroidx/lifecycle/K;", "mPlaylistEditSessionObserver", "Landroidx/lifecycle/K;", "", "mSuggestedTracksObserver", "mLikedTracksObserver", "mRecentlyPlayedTracksObserver", "mMostReplayedTracksObserver", "com/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$e", "previewPlayerProgressListener", "Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$e;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "Lcom/apple/android/music/common/ActivityViewModel;", "activityVm", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AddMusicPickerSheetFragment extends BaseActivityFragment implements AddMusicSuggestionsEpoxyController.InterfaceC10675a {
    public static final int $stable = 8;
    private static final String TAG = String.valueOf(C19965G.f64588a.mo26494b(AddMusicPickerSheetFragment.class).mo26515i());
    private AbstractC21926D5 mBinding;
    private AddMusicSuggestionsEpoxyController mEpoxyCtrl;
    private InterfaceC9141K<List<MediaEntity>> mLikedTracksObserver;
    private InterfaceC9141K<List<MediaEntity>> mMostReplayedTracksObserver;
    private InterfaceC9141K<Boolean> mPlaylistEditSessionObserver;
    private InterfaceC9141K<List<MediaEntity>> mRecentlyPlayedTracksObserver;
    private InterfaceC9141K<List<MediaEntity>> mSuggestedTracksObserver;

    /* JADX INFO: renamed from: mViewModel$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mViewModel;

    /* JADX INFO: renamed from: playlistFlowViewModel$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k playlistFlowViewModel;
    private C9848c previewPlayer;
    private final C10757e previewPlayerProgressListener;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10754b extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C10754b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return AddMusicPickerSheetFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10755c extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C10755c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return AddMusicPickerSheetFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10756d extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C10756d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = AddMusicPickerSheetFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10757e implements C9848c.a {
        public C10757e() {
        }

        @Override // p566b8.C9848c.a
        /* JADX INFO: renamed from: a */
        public final void mo14168a(float f10) {
            Log.m20250d(AddMusicPickerSheetFragment.TAG, "Preview player progress updates " + f10);
            AddMusicPickerSheetFragment.this.getMViewModel().updatePreviewPlayProgress(f10);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$savePlaylist$1", m24904f = "AddMusicPickerSheetFragment.kt", m24905l = {C13449BR.networkBadgeVisible, C13449BR.onHeaderClickListener}, m24906m = "invokeSuspend")
    public static final class C10758f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f39772a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C4068O f39773b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AddMusicPickerSheetFragment f39774c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10758f(C4068O c4068o, AddMusicPickerSheetFragment addMusicPickerSheetFragment, Continuation continuation) {
            super(2, continuation);
            this.f39773b = c4068o;
            this.f39774c = addMusicPickerSheetFragment;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C10758f(this.f39773b, this.f39774c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C10758f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0041  */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0055, code lost:
        
            if (r7.m6278O(r6) == r0) goto L28;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f39772a;
            AddMusicPickerSheetFragment addMusicPickerSheetFragment = this.f39774c;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C4068O c4068o = this.f39773b;
                    if (c4068o.isActive()) {
                        addMusicPickerSheetFragment.showLoader(true);
                        this.f39772a = 1;
                        if (c4068o.m6278O(this) == enumC18475a) {
                        }
                        addMusicPickerSheetFragment.showUpdatedPlaylist();
                        if (addMusicPickerSheetFragment.isAdded()) {
                            addMusicPickerSheetFragment.showLoader(false);
                        }
                    } else {
                        this.f39772a = 2;
                    }
                    return enumC18475a;
                }
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                    addMusicPickerSheetFragment.showUpdatedPlaylist();
                    if (addMusicPickerSheetFragment.isAdded()) {
                        addMusicPickerSheetFragment.showLoader(false);
                    }
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                    addMusicPickerSheetFragment.showUpdatedPlaylist();
                }
                return Unit.f64582a;
            } catch (Throwable th2) {
                if (addMusicPickerSheetFragment.isAdded()) {
                    addMusicPickerSheetFragment.showLoader(false);
                }
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$savePlaylist$result$1", m24904f = "AddMusicPickerSheetFragment.kt", m24905l = {C13449BR.monthTextColor}, m24906m = "invokeSuspend")
    public static final class C10759g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C10516c>, Object> {

        /* JADX INFO: renamed from: a */
        public int f39775a;

        public C10759g(Continuation<? super C10759g> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AddMusicPickerSheetFragment.this.new C10759g(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C10516c> continuation) {
            return ((C10759g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f39775a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC2854a playlistSession = AddMusicPickerSheetFragment.this.getMViewModel().getPlaylistSession();
                if (playlistSession == null) {
                    return null;
                }
                this.f39775a = 1;
                obj = playlistSession.mo3699x(this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return (C10516c) obj;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10760h extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C10760h() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return AddMusicPickerSheetFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10761i extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C10761i() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return AddMusicPickerSheetFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10762j extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C10762j() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = AddMusicPickerSheetFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10763k extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C10763k() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return AddMusicPickerSheetFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10764l extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C10763k f39781a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10764l(C10763k c10763k) {
            super(0);
            this.f39781a = c10763k;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f39781a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10765m extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f39782a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10765m(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f39782a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f39782a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10766n extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f39783a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10766n(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f39783a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f39783a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10767o extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C10767o() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return AddMusicPickerSheetFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$p */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10768p extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C10768p() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return AddMusicPickerSheetFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$q */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10769q extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C10769q() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = AddMusicPickerSheetFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public AddMusicPickerSheetFragment() {
        C3864T c3864t = new C3864T(this, 4);
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C10764l(new C10763k()));
        C19966H c19966h = C19965G.f64588a;
        this.mViewModel = C9009a0.m12306a(this, c19966h.mo26494b(AddMusicSuggestionsViewModel.class), new C10765m(interfaceC8534kM11030a), new C10766n(interfaceC8534kM11030a), c3864t);
        this.playlistFlowViewModel = C9009a0.m12306a(this, c19966h.mo26494b(DialogFlowViewModel.class), new C10760h(), new C10761i(), new C10762j());
        this.previewPlayerProgressListener = new C10757e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AddMusicSuggestionsViewModel getMViewModel() {
        return (AddMusicSuggestionsViewModel) this.mViewModel.getValue();
    }

    private final DialogFlowViewModel getPlaylistFlowViewModel() {
        return (DialogFlowViewModel) this.playlistFlowViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C9165e0.c getViewModelFactory() {
        return new C19137a(getActivity(), this.metricsPageRenderEvent);
    }

    private final void initializeVm() {
        Bundle arguments = getArguments();
        Long lValueOf = arguments != null ? Long.valueOf(arguments.getLong("intent_key_edit_playlist_item_id", 0L)) : null;
        Bundle arguments2 = getArguments();
        long j10 = arguments2 != null ? arguments2.getLong("intent_key_new_playlist_parent_pid", 0L) : 0L;
        Bundle arguments3 = getArguments();
        Serializable serializable = arguments3 != null ? arguments3.getSerializable("intent_key_edit_playlist_item") : null;
        Playlist playlist = serializable instanceof Playlist ? (Playlist) serializable : null;
        getMViewModel().setArgs(lValueOf, C3671p.m5694k(getContext()), getArguments(), playlist != null ? C0589e.m1173i(playlist) : null, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToSearch() {
        Bundle bundle = new Bundle();
        DialogHostFragmentKt.m15263f(this, bundle);
        bundle.putInt("intent_key_fragments_to_pop", this.numOfFragmentsToPop + 1);
        C3671p.m5699p(C0953M.m1666g(this), R.id.recently_search_fragment, bundle, null, null, 12);
    }

    private static final ActivityViewModel navigateToUserLibrarySections$lambda$17(InterfaceC8534k<? extends ActivityViewModel> interfaceC8534k) {
        return interfaceC8534k.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$4(AddMusicPickerSheetFragment addMusicPickerSheetFragment, boolean z10) {
        if (z10) {
            Log.m20250d(TAG, "Playlist edit session is created.");
            addMusicPickerSheetFragment.updateArgs();
            InterfaceC2854a playlistSession = addMusicPickerSheetFragment.getMViewModel().getPlaylistSession();
            String playlistProperty = playlistSession != null ? playlistSession.getPlaylistProperty(InterfaceC2836f.a.PLAYLIST_NAME) : null;
            if (playlistProperty == null || playlistProperty.length() == 0) {
                addMusicPickerSheetFragment.getPlaylistFlowViewModel().notifyPromptMessage(addMusicPickerSheetFragment.getString(R.string.playlist_edit_add_music_header_newplaylist));
            } else {
                addMusicPickerSheetFragment.getPlaylistFlowViewModel().notifyPromptMessage(addMusicPickerSheetFragment.getString(R.string.playlist_edit_add_music_header, playlistProperty));
            }
            addMusicPickerSheetFragment.setEditSessionBannerText();
            addMusicPickerSheetFragment.showRecommendations(addMusicPickerSheetFragment.getMViewModel().getSuggestedTracksResult().getValue(), addMusicPickerSheetFragment.getMViewModel().getLikedTracksResult().getValue(), addMusicPickerSheetFragment.getMViewModel().getRecentlyPlayedTracksResult().getValue(), addMusicPickerSheetFragment.getMViewModel().getReplayTracksResult().getValue(), addMusicPickerSheetFragment.getMViewModel().getPlaylistSession());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$5(AddMusicPickerSheetFragment addMusicPickerSheetFragment, List list) {
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        addMusicPickerSheetFragment.showRecommendations(addMusicPickerSheetFragment.getMViewModel().getSuggestedTracksResult().getValue(), list, addMusicPickerSheetFragment.getMViewModel().getRecentlyPlayedTracksResult().getValue(), addMusicPickerSheetFragment.getMViewModel().getReplayTracksResult().getValue(), addMusicPickerSheetFragment.getMViewModel().getPlaylistSession());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$6(AddMusicPickerSheetFragment addMusicPickerSheetFragment, List list) {
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        addMusicPickerSheetFragment.showRecommendations(list, addMusicPickerSheetFragment.getMViewModel().getLikedTracksResult().getValue(), addMusicPickerSheetFragment.getMViewModel().getRecentlyPlayedTracksResult().getValue(), addMusicPickerSheetFragment.getMViewModel().getReplayTracksResult().getValue(), addMusicPickerSheetFragment.getMViewModel().getPlaylistSession());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$7(AddMusicPickerSheetFragment addMusicPickerSheetFragment, List list) {
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        addMusicPickerSheetFragment.showRecommendations(addMusicPickerSheetFragment.getMViewModel().getSuggestedTracksResult().getValue(), addMusicPickerSheetFragment.getMViewModel().getLikedTracksResult().getValue(), list, addMusicPickerSheetFragment.getMViewModel().getReplayTracksResult().getValue(), addMusicPickerSheetFragment.getMViewModel().getPlaylistSession());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$8(AddMusicPickerSheetFragment addMusicPickerSheetFragment, List list) {
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        addMusicPickerSheetFragment.showRecommendations(addMusicPickerSheetFragment.getMViewModel().getSuggestedTracksResult().getValue(), addMusicPickerSheetFragment.getMViewModel().getLikedTracksResult().getValue(), addMusicPickerSheetFragment.getMViewModel().getRecentlyPlayedTracksResult().getValue(), list, addMusicPickerSheetFragment.getMViewModel().getPlaylistSession());
    }

    private final void resetPreviewState() {
        Attributes attributes;
        C9848c c9848c = this.previewPlayer;
        if (c9848c == null || getMViewModel().getItemPreviewed() == null) {
            return;
        }
        MediaEntity itemPreviewed = getMViewModel().getItemPreviewed();
        if (itemPreviewed != null && (attributes = itemPreviewed.getAttributes()) != null) {
            attributes.setPreviewPlaying(Boolean.FALSE);
        }
        getMViewModel().setItemPreviewed(null);
        c9848c.f35937b.stop();
        c9848c.m14167c();
        getMViewModel().refreshTrackModels();
    }

    private final void saveAllActiveSubsessions(boolean save) {
        if (C10503a.m15114d0() == null || getPlaylistSession() == null) {
            return;
        }
        if (save) {
            notifyActivityOfEvent(61);
        } else {
            notifyActivityOfEvent(62);
        }
    }

    private final void savePlaylist() {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).isReady()) {
            C11931r.m16059u0(requireActivity());
            return;
        }
        C9190x c9190xM1575g = C0911a.m1575g(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(C0911a.m1575g(this), C6890q.f23247a, null, new C10758f(C4101g.m6219a(c9190xM1575g, ExecutorC7857b.f26834b, null, new C10759g(null), 2), this, null), 2);
    }

    private final void showRecommendations(List<? extends MediaEntity> suggested, List<? extends MediaEntity> liked, List<? extends MediaEntity> recentlyPlayed, List<? extends MediaEntity> replayedTracks, InterfaceC2854a editSession) {
        AddMusicSuggestionsEpoxyController addMusicSuggestionsEpoxyController = this.mEpoxyCtrl;
        if (addMusicSuggestionsEpoxyController != null) {
            addMusicSuggestionsEpoxyController.setData(suggested, liked, recentlyPlayed, replayedTracks, editSession);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showUpdatedPlaylist() {
        InterfaceC15616c notifyActivityOfChanges = getNotifyActivityOfChanges();
        if (notifyActivityOfChanges != null) {
            notifyActivityOfChanges.postEvent(57, getPlaylistSession());
        }
        C0953M.m1666g(this).m6722g(R.id.action_add_music, true);
        notifyActivityOfEvent(82, null);
        setAddMusicMode(false);
    }

    private final void updateArgs() {
        C9163d0 c9163d0M12306a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(ActivityViewModel.class), new C10767o(), new C10768p(), new C10769q());
        notifyActivityOfEvent(56, getMViewModel().getPlaylistSession());
        updateArgs$lambda$16(c9163d0M12306a).initializeSubsessionTrackCount();
        setAddMusicMode(true);
    }

    private static final ActivityViewModel updateArgs$lambda$16(InterfaceC8534k<? extends ActivityViewModel> interfaceC8534k) {
        return interfaceC8534k.getValue();
    }

    @Override // com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController.InterfaceC10675a
    public void addTrackToEditSession(MediaEntity mediaEntity, PlaylistSuggestionData.SuggestedSongsSourceName sectionId, int uiIndex) {
        C19981l.m26525g(mediaEntity, "mediaEntity");
        C19981l.m26525g(sectionId, "sectionId");
        InterfaceC2854a playlistSession = getMViewModel().getPlaylistSession();
        if (playlistSession != null && !playlistSession.mo3681f(mediaEntity)) {
            InterfaceC2854a playlistSession2 = getMViewModel().getPlaylistSession();
            if (playlistSession2 != null) {
                InterfaceC2854a.m4701e(playlistSession2, mediaEntity, null, 0, 14);
            }
            String id2 = mediaEntity.getId();
            if (id2 != null) {
                getMViewModel().getSelectedItemIds().add(id2);
            }
            PlaylistSuggestionData suggestionsDataImpressions = getMViewModel().getSuggestionsDataImpressions();
            if (suggestionsDataImpressions != null) {
                suggestionsDataImpressions.addSelectedSuggestion(mediaEntity, sectionId.getTitle());
            }
        }
        showRecommendations(getMViewModel().getSuggestedTracksResult().getValue(), getMViewModel().getLikedTracksResult().getValue(), getMViewModel().getRecentlyPlayedTracksResult().getValue(), getMViewModel().getReplayTracksResult().getValue(), getMViewModel().getPlaylistSession());
    }

    @Override // com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController.InterfaceC10675a
    public Boolean isItemInSession(MediaEntity mediaEntity) {
        C19981l.m26525g(mediaEntity, "mediaEntity");
        if (C10083v.m14436T(getMViewModel().getSelectedItemIds(), mediaEntity.getId())) {
            return Boolean.TRUE;
        }
        InterfaceC2854a playlistSession = getMViewModel().getPlaylistSession();
        if (playlistSession != null) {
            return Boolean.valueOf(playlistSession.mo3681f(mediaEntity));
        }
        return null;
    }

    @Override // com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController.InterfaceC10675a
    public void navigateToUserLibrarySections(int librarySectionPosition, String title) {
        int i10;
        C19981l.m26525g(title, "title");
        getMViewModel().saveSuggestedItemsImpressions();
        resetPreviewState();
        navigateToUserLibrarySections$lambda$17(C9009a0.m12306a(this, C19965G.f64588a.mo26494b(ActivityViewModel.class), new C10754b(), new C10755c(), new C10756d())).initializeSubsessionTrackCount();
        Bundle bundle = new Bundle();
        if (librarySectionPosition == LibrarySections.RECENTLY_ADDED.getPosition()) {
            DialogHostFragmentKt.m15263f(this, bundle);
            bundle.putString("titleOfPage", title);
            i10 = R.id.library_recently_added_fragment;
        } else {
            DialogHostFragmentKt.m15263f(this, bundle);
            bundle.putInt("intent_key_library_detail_pagetype_position", librarySectionPosition);
            bundle.putString("intent_key_library_detail_title", title);
            bundle.putInt("intent_key_fragments_to_pop", this.numOfFragmentsToPop + 1);
            i10 = R.id.library_details_fragment;
        }
        int i11 = i10;
        InterfaceC2854a playlistSession = getMViewModel().getPlaylistSession();
        if (playlistSession != null) {
            bundle.putInt("intent_key_playlist_track_count", playlistSession.numOfItems());
        }
        Bundle arguments = getArguments();
        bundle.putBoolean("intent_key_is_editing_collaboration_playlist", arguments != null ? arguments.getBoolean("intent_key_is_editing_collaboration_playlist") : false);
        setEditSessionBannerText();
        C3671p.m5699p(C0953M.m1666g(this), i11, bundle, null, null, 12);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a
    public boolean onBackPressed() {
        String str = TAG;
        Log.m20250d(str, "onBackPressed()");
        if (!getF39480e().isShown()) {
            saveAllActiveSubsessions(false);
            getMViewModel().saveSuggestedItemsImpressions();
            if (!super.onBackPressed()) {
                Bundle arguments = getArguments();
                if (arguments == null || !arguments.getBoolean("intent_key_is_dialog_flow_origin")) {
                    Log.m20254i(str, "onBackPressed(): fragment is NOT the origin of the playlist edit flow. Keep playlist session open, and do NOT end it.");
                } else {
                    Log.m20254i(str, "onBackPressed(): fragment is the origin of the playlist edit flow. OK to end playlist session now");
                    notifyActivityOfEvent(57, getMViewModel().getPlaylistSession());
                }
                setAddMusicMode(false);
                Bundle arguments2 = getArguments();
                if (arguments2 == null || !DialogHostFragmentKt.m15260c(arguments2)) {
                    finish();
                }
            }
        }
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        int i10 = 0;
        this.mPlaylistEditSessionObserver = new C10959b(this, i10);
        this.mLikedTracksObserver = new C10963c(this, i10);
        this.mSuggestedTracksObserver = new C10967d(this, i10);
        this.mRecentlyPlayedTracksObserver = new C10971e(this, i10);
        this.mMostReplayedTracksObserver = new C7745u(this, 2);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        initializeVm();
        this.mBinding = (AbstractC21926D5) C8878g.m11715d(inflater, R.layout.fragment_suggested_picker, container, false, C8878g.f31039b);
        ActivityC9033t activityC9033tRequireActivity = requireActivity();
        C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
        AddMusicSuggestionsViewModel mViewModel = getMViewModel();
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        AddMusicSuggestionsEpoxyController addMusicSuggestionsEpoxyController = new AddMusicSuggestionsEpoxyController(activityC9033tRequireActivity, mViewModel, viewLifecycleOwner, this);
        AbstractC21926D5 abstractC21926D5 = this.mBinding;
        if (abstractC21926D5 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC21926D5.f71468X.setController(addMusicSuggestionsEpoxyController);
        this.mEpoxyCtrl = addMusicSuggestionsEpoxyController;
        AbstractC21926D5 abstractC21926D6 = this.mBinding;
        if (abstractC21926D6 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        View view = abstractC21926D6.f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        return view;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onDestroyView() {
        super.onDestroyView();
        C9848c c9848c = this.previewPlayer;
        if (c9848c != null) {
            c9848c.f35937b.stop();
            c9848c.m14167c();
            c9848c.m14166b();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public boolean onOptionsItemSelected(MenuItem item) {
        C19981l.m26525g(item, "item");
        int itemId = item.getItemId();
        if (itemId == 16908332) {
            saveAllActiveSubsessions(false);
            onBackPressed();
            return true;
        }
        if (itemId != R.id.menu_item_positive_option) {
            return super.onOptionsItemSelected(item);
        }
        if (getMViewModel().getPlaylistSession() != null) {
            InterfaceC2854a playlistSession = getMViewModel().getPlaylistSession();
            if ((playlistSession != null ? playlistSession.mo3700y() : null) != InterfaceC2854a.c.SAVING) {
                saveAllActiveSubsessions(true);
                Bundle arguments = getArguments();
                if (arguments == null || !arguments.getBoolean("intent_key_is_dialog_flow_origin")) {
                    Bundle arguments2 = getArguments();
                    if ((arguments2 != null ? arguments2.getSerializable("pl_edit_launchMode") : null) == EnumC15594w0.NEW_PLAYLIST) {
                        C0953M.m1666g(this).m6722g(R.id.action_new_playlist, false);
                    } else {
                        C0953M.m1666g(this).m6722g(R.id.action_playlist_edit, false);
                    }
                } else {
                    savePlaylist();
                }
            }
        }
        getMViewModel().saveSuggestedItemsImpressions();
        return true;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onPause() {
        super.onPause();
        Log.m20250d("Playlist Flow", "onpause called from Picker sheet fragment");
        resetPreviewState();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        this.numOfFragmentsToPop = arguments != null ? arguments.getInt("intent_key_fragments_to_pop", 0) : 0;
        ActivityC9033t activityC9033tRequireActivity = requireActivity();
        C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
        this.previewPlayer = new C9848c(activityC9033tRequireActivity, this.previewPlayerProgressListener);
        AbstractC21926D5 abstractC21926D5 = this.mBinding;
        if (abstractC21926D5 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC21926D5.f71469Y.f72686Y.setOnClickListener(new ViewOnClickListenerC10955a(this, 0));
        getMViewModel().updateLibrarySectionsEmptyStatus();
        InterfaceC9141K<Boolean> interfaceC9141K = this.mPlaylistEditSessionObserver;
        if (interfaceC9141K != null) {
            getMViewModel().createEditSessionForPlaylist().observe(getViewLifecycleOwner(), interfaceC9141K);
        }
        InterfaceC9141K<List<MediaEntity>> interfaceC9141K2 = this.mLikedTracksObserver;
        if (interfaceC9141K2 != null) {
            getMViewModel().getLikedTracksResult().observe(getViewLifecycleOwner(), interfaceC9141K2);
        }
        InterfaceC9141K<List<MediaEntity>> interfaceC9141K3 = this.mRecentlyPlayedTracksObserver;
        if (interfaceC9141K3 != null) {
            getMViewModel().getRecentlyPlayedTracksResult().observe(getViewLifecycleOwner(), interfaceC9141K3);
        }
        InterfaceC9141K<List<MediaEntity>> interfaceC9141K4 = this.mSuggestedTracksObserver;
        if (interfaceC9141K4 != null) {
            getMViewModel().getSuggestedTracksResult().observe(getViewLifecycleOwner(), interfaceC9141K4);
        }
        InterfaceC9141K<List<MediaEntity>> interfaceC9141K5 = this.mMostReplayedTracksObserver;
        if (interfaceC9141K5 != null) {
            getMViewModel().getReplayTracksResult().observe(getViewLifecycleOwner(), interfaceC9141K5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00da  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e0 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:66:0x0127  */
    /* JADX WARN: Code duplicated, block: B:69:0x0134  */
    /* JADX WARN: Code duplicated, block: B:72:0x013f  */
    @Override // com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController.InterfaceC10675a
    public void playPausePreview(MediaEntity item, PlaylistSuggestionData.SuggestedSongsSourceName sectionId) {
        C9848c c9848c;
        MediaEntity itemPreviewed;
        MediaEntity itemPreviewed2;
        PlaylistSuggestionData suggestionsDataImpressions;
        Attributes attributes;
        Attributes attributes2;
        Attributes attributes3;
        List<Preview> previews;
        Preview preview;
        String url;
        C9848c c9848c2;
        Attributes attributes4;
        Attributes attributes5;
        Attributes attributes6;
        Attributes attributes7;
        List<Preview> previews2;
        Preview preview2;
        String url2;
        C9848c c9848c3;
        C19981l.m26525g(item, "item");
        C19981l.m26525g(sectionId, "sectionId");
        if (getMViewModel().getItemPreviewed() == null) {
            if (!shouldAllowPreviewPlayForItem(item)) {
                return;
            }
            Attributes attributes8 = item.getAttributes();
            if (attributes8 != null) {
                attributes8.setPreviewPlaying(Boolean.TRUE);
            }
            Attributes attributes9 = item.getAttributes();
            if (attributes9 != null) {
                attributes9.setPreviewProgress(Float.valueOf(0.1f));
            }
            getMViewModel().setItemPreviewed(item);
            PlaylistSuggestionData suggestionsDataImpressions2 = getMViewModel().getSuggestionsDataImpressions();
            if (suggestionsDataImpressions2 != null) {
                suggestionsDataImpressions2.addSuggestionPreviewed(item, true, sectionId.getTitle());
            }
            Attributes attributes10 = item.getAttributes();
            if (attributes10 != null && (previews2 = attributes10.getPreviews()) != null && (preview2 = (Preview) C10083v.m14448d0(previews2)) != null && (url2 = preview2.getUrl()) != null && (c9848c3 = this.previewPlayer) != null) {
                c9848c3.m14165a(url2);
            }
        } else if (getMViewModel().getItemPreviewed() != null) {
            MediaEntity itemPreviewed3 = getMViewModel().getItemPreviewed();
            if (C19981l.m26521c(itemPreviewed3 != null ? itemPreviewed3.getId() : null, item.getId())) {
                MediaEntity itemPreviewed4 = getMViewModel().getItemPreviewed();
                if (itemPreviewed4 != null && (attributes7 = itemPreviewed4.getAttributes()) != null) {
                    attributes7.setPreviewPlaying(Boolean.FALSE);
                }
                MediaEntity itemPreviewed5 = getMViewModel().getItemPreviewed();
                if (itemPreviewed5 != null && (attributes6 = itemPreviewed5.getAttributes()) != null) {
                    attributes6.setPreviewProgress(Float.valueOf(0.0f));
                }
                getMViewModel().setItemPreviewed(null);
                C9848c c9848c4 = this.previewPlayer;
                if (c9848c4 != null) {
                    c9848c4.f35937b.stop();
                    c9848c4.m14167c();
                }
            } else {
                if (!shouldAllowPreviewPlayForItem(item)) {
                    return;
                }
                c9848c = this.previewPlayer;
                if (c9848c != null) {
                    c9848c.f35937b.stop();
                }
                itemPreviewed = getMViewModel().getItemPreviewed();
                if (itemPreviewed != null) {
                    attributes5.setPreviewPlaying(Boolean.FALSE);
                }
                itemPreviewed2 = getMViewModel().getItemPreviewed();
                if (itemPreviewed2 != null) {
                    attributes4.setPreviewProgress(Float.valueOf(0.0f));
                }
                getMViewModel().setItemPreviewed(null);
                suggestionsDataImpressions = getMViewModel().getSuggestionsDataImpressions();
                if (suggestionsDataImpressions != null) {
                    suggestionsDataImpressions.addSuggestionPreviewed(item, true, sectionId.getTitle());
                }
                attributes = item.getAttributes();
                if (attributes != null) {
                    attributes.setPreviewPlaying(Boolean.TRUE);
                }
                attributes2 = item.getAttributes();
                if (attributes2 != null) {
                    attributes2.setPreviewProgress(Float.valueOf(0.0f));
                }
                attributes3 = item.getAttributes();
                if (attributes3 != null) {
                    c9848c2.m14165a(url);
                }
                getMViewModel().setItemPreviewed(item);
            }
        } else {
            if (!shouldAllowPreviewPlayForItem(item)) {
                return;
            }
            c9848c = this.previewPlayer;
            if (c9848c != null) {
                c9848c.f35937b.stop();
            }
            itemPreviewed = getMViewModel().getItemPreviewed();
            if (itemPreviewed != null && (attributes5 = itemPreviewed.getAttributes()) != null) {
                attributes5.setPreviewPlaying(Boolean.FALSE);
            }
            itemPreviewed2 = getMViewModel().getItemPreviewed();
            if (itemPreviewed2 != null && (attributes4 = itemPreviewed2.getAttributes()) != null) {
                attributes4.setPreviewProgress(Float.valueOf(0.0f));
            }
            getMViewModel().setItemPreviewed(null);
            suggestionsDataImpressions = getMViewModel().getSuggestionsDataImpressions();
            if (suggestionsDataImpressions != null) {
                suggestionsDataImpressions.addSuggestionPreviewed(item, true, sectionId.getTitle());
            }
            attributes = item.getAttributes();
            if (attributes != null) {
                attributes.setPreviewPlaying(Boolean.TRUE);
            }
            attributes2 = item.getAttributes();
            if (attributes2 != null) {
                attributes2.setPreviewProgress(Float.valueOf(0.0f));
            }
            attributes3 = item.getAttributes();
            if (attributes3 != null && (previews = attributes3.getPreviews()) != null && (preview = (Preview) C10083v.m14448d0(previews)) != null && (url = preview.getUrl()) != null && (c9848c2 = this.previewPlayer) != null) {
                c9848c2.m14165a(url);
            }
            getMViewModel().setItemPreviewed(item);
        }
        getMViewModel().refreshTrackModels();
    }

    @Override // com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController.InterfaceC10675a
    public void removeTrackFromEditSession(MediaEntity mediaEntity, PlaylistSuggestionData.SuggestedSongsSourceName sectionId, int uiIndex) {
        C19981l.m26525g(mediaEntity, "mediaEntity");
        C19981l.m26525g(sectionId, "sectionId");
        InterfaceC2854a playlistSession = getMViewModel().getPlaylistSession();
        if (playlistSession != null && playlistSession.mo3681f(mediaEntity)) {
            InterfaceC2854a playlistSession2 = getMViewModel().getPlaylistSession();
            if (playlistSession2 != null) {
                playlistSession2.mo3689n(mediaEntity, null);
            }
            String id2 = mediaEntity.getId();
            if (id2 != null) {
                getMViewModel().getSelectedItemIds().remove(id2);
            }
            PlaylistSuggestionData suggestionsDataImpressions = getMViewModel().getSuggestionsDataImpressions();
            if (suggestionsDataImpressions != null) {
                suggestionsDataImpressions.addSelectedSuggestion(mediaEntity, sectionId.name());
            }
        }
        showRecommendations(getMViewModel().getSuggestedTracksResult().getValue(), getMViewModel().getLikedTracksResult().getValue(), getMViewModel().getRecentlyPlayedTracksResult().getValue(), getMViewModel().getReplayTracksResult().getValue(), getMViewModel().getPlaylistSession());
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public void uncheckCheckboxItemAtPosition(String mediaEntityId, int uiPosition) {
        Log.m20250d(TAG, "uncheckCheckboxItemAtPosition isAddMusicMode: " + isAddMusicMode() + " mediaEntityId: " + mediaEntityId + " uiPosition: " + uiPosition);
        C19968J.m26503a(getMViewModel().getSelectedItemIds()).remove(mediaEntityId);
        showRecommendations(getMViewModel().getSuggestedTracksResult().getValue(), getMViewModel().getLikedTracksResult().getValue(), getMViewModel().getRecentlyPlayedTracksResult().getValue(), getMViewModel().getReplayTracksResult().getValue(), getMViewModel().getPlaylistSession());
    }

    @Override // p881t8.InterfaceC23302c
    public /* bridge */ /* synthetic */ void onCollectionsDownloadedRefresh() {
    }

    @Override // p881t8.InterfaceC23302c
    public /* bridge */ /* synthetic */ void onDownloadEventData(C23301b c23301b, Object obj) {
    }
}
