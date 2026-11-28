package com.apple.android.music.collection.mediaapi.fragment;

import C9.C1012e;
import Nj.C1699g;
import X8.C2736u;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.C2925x;
import androidx.lifecycle.InterfaceC2919q;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.collection.DialogFlowViewModel;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController;
import com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Preview;
import com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.utils.EnumC4181w0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.Log;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p338q8.D5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000½\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001d\b\u0007\u0018\u0000 g2\u00020\u00012\u00020\u0002:\u0001hB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J'\u0010&\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u001bH\u0016¢\u0006\u0004\b&\u0010'J'\u0010(\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u001bH\u0016¢\u0006\u0004\b(\u0010'J\u0019\u0010)\u001a\u0004\u0018\u00010\u00182\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b)\u0010*J!\u0010-\u001a\u00020\u00052\b\u0010+\u001a\u0004\u0018\u00010\u001d2\u0006\u0010,\u001a\u00020\u001bH\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0018H\u0016¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0005H\u0002¢\u0006\u0004\b6\u0010\u0004J\u000f\u00107\u001a\u00020\u0005H\u0002¢\u0006\u0004\b7\u0010\u0004J\u000f\u00108\u001a\u00020\u0005H\u0002¢\u0006\u0004\b8\u0010\u0004JY\u0010@\u001a\u00020\u00052\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020!\u0018\u0001092\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020!\u0018\u0001092\u000e\u0010<\u001a\n\u0012\u0004\u0012\u00020!\u0018\u0001092\u000e\u0010=\u001a\n\u0012\u0004\u0012\u00020!\u0018\u0001092\b\u0010?\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\u00052\u0006\u0010B\u001a\u00020\u0018H\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0005H\u0002¢\u0006\u0004\bE\u0010\u0004J\u000f\u0010F\u001a\u00020\u0005H\u0002¢\u0006\u0004\bF\u0010\u0004J\u000f\u0010G\u001a\u00020\u0005H\u0002¢\u0006\u0004\bG\u0010\u0004R\u001b\u0010M\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u001b\u0010R\u001a\u00020N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010J\u001a\u0004\bP\u0010QR\u0018\u0010T\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010W\u001a\u00020V8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u001e\u0010]\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R&\u0010`\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020!\u0018\u00010_\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010^R&\u0010a\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020!\u0018\u00010_\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010^R&\u0010b\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020!\u0018\u00010_\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010^R&\u0010c\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020!\u0018\u00010_\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010^R\u0014\u0010e\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010f¨\u0006k²\u0006\f\u0010j\u001a\u00020i8\nX\u008a\u0084\u0002²\u0006\f\u0010j\u001a\u00020i8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;", "<init>", "()V", "", "onPause", "onDestroyView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/view/MenuItem;", LookupType.ITEM, "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "", "librarySectionPosition", "", "title", "navigateToUserLibrarySections", "(ILjava/lang/String;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;", "sectionId", "uiIndex", "addTrackToEditSession", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;I)V", "removeTrackFromEditSession", "isItemInSession", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/Boolean;", "mediaEntityId", "uiPosition", "uncheckCheckboxItemAtPosition", "(Ljava/lang/String;I)V", "onBackPressed", "()Z", "playPausePreview", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;)V", "Landroidx/lifecycle/e0$c;", "getViewModelFactory", "()Landroidx/lifecycle/e0$c;", "initializeVm", "resetPreviewState", "updateArgs", "", "suggested", "liked", "recentlyPlayed", "replayedTracks", "LJ9/a;", "editSession", "showRecommendations", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LJ9/a;)V", "save", "saveAllActiveSubsessions", "(Z)V", "savePlaylist", "showUpdatedPlaylist", "navigateToSearch", "Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;", "mViewModel$delegate", "Lai/k;", "getMViewModel", "()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;", "mViewModel", "Lcom/apple/android/music/collection/DialogFlowViewModel;", "playlistFlowViewModel$delegate", "getPlaylistFlowViewModel", "()Lcom/apple/android/music/collection/DialogFlowViewModel;", "playlistFlowViewModel", "Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;", "mEpoxyCtrl", "Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;", "Lq8/D5;", "mBinding", "Lq8/D5;", "Lb8/c;", "previewPlayer", "Lb8/c;", "Landroidx/lifecycle/K;", "mPlaylistEditSessionObserver", "Landroidx/lifecycle/K;", "", "mSuggestedTracksObserver", "mLikedTracksObserver", "mRecentlyPlayedTracksObserver", "mMostReplayedTracksObserver", "com/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$e", "previewPlayerProgressListener", "Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$e;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "Lcom/apple/android/music/common/ActivityViewModel;", "activityVm", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AddMusicPickerSheetFragment extends BaseActivityFragment implements AddMusicSuggestionsEpoxyController.a {
    public static final int $stable = 8;
    private static final String TAG = String.valueOf(kotlin.jvm.internal.G.f62970a.b(AddMusicPickerSheetFragment.class).i());
    private D5 mBinding;
    private AddMusicSuggestionsEpoxyController mEpoxyCtrl;
    private androidx.lifecycle.K<List<MediaEntity>> mLikedTracksObserver;
    private androidx.lifecycle.K<List<MediaEntity>> mMostReplayedTracksObserver;
    private androidx.lifecycle.K<Boolean> mPlaylistEditSessionObserver;
    private androidx.lifecycle.K<List<MediaEntity>> mRecentlyPlayedTracksObserver;
    private androidx.lifecycle.K<List<MediaEntity>> mSuggestedTracksObserver;

    /* JADX INFO: renamed from: mViewModel$delegate, reason: from kotlin metadata */
    private final p020ai.k mViewModel;

    /* JADX INFO: renamed from: playlistFlowViewModel$delegate, reason: from kotlin metadata */
    private final p020ai.k playlistFlowViewModel;
    private p032b8.c previewPlayer;
    private final e previewPlayerProgressListener;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return AddMusicPickerSheetFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return AddMusicPickerSheetFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public d() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory = AddMusicPickerSheetFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements b8.c.a {
        public e() {
        }

        @Override // b8.c.a
        public final void a(float f10) {
            Log.d(AddMusicPickerSheetFragment.TAG, "Preview player progress updates " + f10);
            AddMusicPickerSheetFragment.this.getMViewModel().updatePreviewPlayProgress(f10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$savePlaylist$1", f = "AddMusicPickerSheetFragment.kt", l = {BR.networkBadgeVisible, BR.onHeaderClickListener}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Nj.O f38604b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AddMusicPickerSheetFragment f38605c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Nj.O o10, AddMusicPickerSheetFragment addMusicPickerSheetFragment, Continuation continuation) {
            super(2, continuation);
            this.f38604b = o10;
            this.f38605c = addMusicPickerSheetFragment;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f38604b, this.f38605c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0041  */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0055, code lost:
        
            if (r7.O(r6) == r0) goto L28;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f38603a
                com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r2 = r6.f38605c
                r3 = 0
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L21
                if (r1 == r5) goto L1b
                if (r1 != r4) goto L13
                p020ai.r.b(r7)
                goto L58
            L13:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1b:
                p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L1f
                goto L38
            L1f:
                r6 = move-exception
                goto L45
            L21:
                p020ai.r.b(r7)
                Nj.O r7 = r6.f38604b
                boolean r1 = r7.isActive()
                if (r1 == 0) goto L4f
                r2.showLoader(r5)     // Catch: java.lang.Throwable -> L1f
                r6.f38603a = r5     // Catch: java.lang.Throwable -> L1f
                java.lang.Object r6 = r7.O(r6)     // Catch: java.lang.Throwable -> L1f
                if (r6 != r0) goto L38
                goto L57
            L38:
                com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.access$showUpdatedPlaylist(r2)     // Catch: java.lang.Throwable -> L1f
                boolean r6 = r2.isAdded()
                if (r6 == 0) goto L5b
                r2.showLoader(r3)
                goto L5b
            L45:
                boolean r7 = r2.isAdded()
                if (r7 == 0) goto L4e
                r2.showLoader(r3)
            L4e:
                throw r6
            L4f:
                r6.f38603a = r4
                java.lang.Object r6 = r7.O(r6)
                if (r6 != r0) goto L58
            L57:
                return r0
            L58:
                com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.access$showUpdatedPlaylist(r2)
            L5b:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$savePlaylist$result$1", f = "AddMusicPickerSheetFragment.kt", l = {BR.monthTextColor}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super com.apple.android.medialibrary.results.c>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38606a;

        public g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AddMusicPickerSheetFragment.this.new g(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super com.apple.android.medialibrary.results.c> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f38606a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                J9.a playlistSession = AddMusicPickerSheetFragment.this.getMViewModel().getPlaylistSession();
                if (playlistSession == null) {
                    return null;
                }
                this.f38606a = 1;
                obj = playlistSession.x(this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return (com.apple.android.medialibrary.results.c) obj;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public h() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return AddMusicPickerSheetFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public i() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return AddMusicPickerSheetFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public j() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory = AddMusicPickerSheetFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public k() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return AddMusicPickerSheetFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ k f38612a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(k kVar) {
            super(0);
            this.f38612a = kVar;
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
            return (androidx.lifecycle.g0) this.f38612a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f38613a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(p020ai.k kVar) {
            super(0);
            this.f38613a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return ((androidx.lifecycle.g0) this.f38613a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f38614a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(p020ai.k kVar) {
            super(0);
            this.f38614a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f38614a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public o() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return AddMusicPickerSheetFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public p() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return AddMusicPickerSheetFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class q extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public q() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory = AddMusicPickerSheetFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public AddMusicPickerSheetFragment() {
        N5.T t9 = new N5.T(this, 4);
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new l(new k()));
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        this.mViewModel = androidx.fragment.app.a0.a(this, h3.b(AddMusicSuggestionsViewModel.class), new m(kVarA), new n(kVarA), t9);
        this.playlistFlowViewModel = androidx.fragment.app.a0.a(this, h3.b(DialogFlowViewModel.class), new h(), new i(), new j());
        this.previewPlayerProgressListener = new e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AddMusicSuggestionsViewModel getMViewModel() {
        return (AddMusicSuggestionsViewModel) this.mViewModel.getValue();
    }

    private final DialogFlowViewModel getPlaylistFlowViewModel() {
        return (DialogFlowViewModel) this.playlistFlowViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final androidx.lifecycle.e0.c getViewModelFactory() {
        return new p184ic.a(getActivity(), this.metricsPageRenderEvent);
    }

    private final void initializeVm() {
        Bundle arguments = getArguments();
        Long lValueOf = arguments != null ? Long.valueOf(arguments.getLong("intent_key_edit_playlist_item_id", 0L)) : null;
        Bundle arguments2 = getArguments();
        long j10 = arguments2 != null ? arguments2.getLong("intent_key_new_playlist_parent_pid", 0L) : 0L;
        Bundle arguments3 = getArguments();
        Serializable serializable = arguments3 != null ? arguments3.getSerializable("intent_key_edit_playlist_item") : null;
        Playlist playlist = serializable instanceof Playlist ? (Playlist) serializable : null;
        getMViewModel().setArgs(lValueOf, M9.p.k(getContext()), getArguments(), playlist != null ? C1012e.i(playlist) : null, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToSearch() {
        Bundle bundle = new Bundle();
        DialogHostFragmentKt.f(this, bundle);
        bundle.putInt("intent_key_fragments_to_pop", this.numOfFragmentsToPop + 1);
        M9.p.p(E1.M.g(this), R.id.recently_search_fragment, bundle, null, null, 12);
    }

    private static final ActivityViewModel navigateToUserLibrarySections$lambda$17(p020ai.k<? extends ActivityViewModel> kVar) {
        return kVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$4(AddMusicPickerSheetFragment addMusicPickerSheetFragment, boolean z10) {
        if (z10) {
            Log.d(TAG, "Playlist edit session is created.");
            addMusicPickerSheetFragment.updateArgs();
            J9.a playlistSession = addMusicPickerSheetFragment.getMViewModel().getPlaylistSession();
            String playlistProperty = playlistSession != null ? playlistSession.getPlaylistProperty(J6.f.a.PLAYLIST_NAME) : null;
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
        p032b8.c cVar = this.previewPlayer;
        if (cVar == null || getMViewModel().getItemPreviewed() == null) {
            return;
        }
        MediaEntity itemPreviewed = getMViewModel().getItemPreviewed();
        if (itemPreviewed != null && (attributes = itemPreviewed.getAttributes()) != null) {
            attributes.setPreviewPlaying(Boolean.FALSE);
        }
        getMViewModel().setItemPreviewed(null);
        cVar.f35390b.stop();
        cVar.c();
        getMViewModel().refreshTrackModels();
    }

    private final void saveAllActiveSubsessions(boolean save) {
        if (com.apple.android.medialibrary.library.a.d0() == null || getPlaylistSession() == null) {
            return;
        }
        if (save) {
            notifyActivityOfEvent(61);
        } else {
            notifyActivityOfEvent(62);
        }
    }

    private final void savePlaylist() {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
            com.apple.android.music.common.r.u0(requireActivity());
            return;
        }
        C2925x c2925xG = E.a.g(this);
        Xj.c cVar = Nj.Y.f13596a;
        C1699g.c(E.a.g(this), Uj.q.f22955a, null, new f(C1699g.a(c2925xG, Xj.b.f26480b, null, new g(null), 2), this, null), 2);
    }

    private final void showRecommendations(List<? extends MediaEntity> suggested, List<? extends MediaEntity> liked, List<? extends MediaEntity> recentlyPlayed, List<? extends MediaEntity> replayedTracks, J9.a editSession) {
        AddMusicSuggestionsEpoxyController addMusicSuggestionsEpoxyController = this.mEpoxyCtrl;
        if (addMusicSuggestionsEpoxyController != null) {
            addMusicSuggestionsEpoxyController.setData(suggested, liked, recentlyPlayed, replayedTracks, editSession);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showUpdatedPlaylist() {
        com.apple.android.music.viewmodel.c notifyActivityOfChanges = getNotifyActivityOfChanges();
        if (notifyActivityOfChanges != null) {
            notifyActivityOfChanges.postEvent(57, getPlaylistSession());
        }
        E1.M.g(this).g(R.id.action_add_music, true);
        notifyActivityOfEvent(82, null);
        setAddMusicMode(false);
    }

    private final void updateArgs() {
        androidx.lifecycle.d0 d0VarA = androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(ActivityViewModel.class), new o(), new p(), new q());
        notifyActivityOfEvent(56, getMViewModel().getPlaylistSession());
        updateArgs$lambda$16(d0VarA).initializeSubsessionTrackCount();
        setAddMusicMode(true);
    }

    private static final ActivityViewModel updateArgs$lambda$16(p020ai.k<? extends ActivityViewModel> kVar) {
        return kVar.getValue();
    }

    @Override // com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController.a
    public void addTrackToEditSession(MediaEntity mediaEntity, PlaylistSuggestionData.SuggestedSongsSourceName sectionId, int uiIndex) {
        kotlin.jvm.internal.l.g(mediaEntity, "mediaEntity");
        kotlin.jvm.internal.l.g(sectionId, "sectionId");
        J9.a playlistSession = getMViewModel().getPlaylistSession();
        if (playlistSession != null && !playlistSession.f(mediaEntity)) {
            J9.a playlistSession2 = getMViewModel().getPlaylistSession();
            if (playlistSession2 != null) {
                J9.a.e(playlistSession2, mediaEntity, null, 0, 14);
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

    @Override // com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController.a
    public Boolean isItemInSession(MediaEntity mediaEntity) {
        kotlin.jvm.internal.l.g(mediaEntity, "mediaEntity");
        if (p042bi.v.T(getMViewModel().getSelectedItemIds(), mediaEntity.getId())) {
            return Boolean.TRUE;
        }
        J9.a playlistSession = getMViewModel().getPlaylistSession();
        if (playlistSession != null) {
            return Boolean.valueOf(playlistSession.f(mediaEntity));
        }
        return null;
    }

    @Override // com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController.a
    public void navigateToUserLibrarySections(int librarySectionPosition, String title) {
        int i10;
        kotlin.jvm.internal.l.g(title, "title");
        getMViewModel().saveSuggestedItemsImpressions();
        resetPreviewState();
        navigateToUserLibrarySections$lambda$17(androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(ActivityViewModel.class), new b(), new c(), new d())).initializeSubsessionTrackCount();
        Bundle bundle = new Bundle();
        if (librarySectionPosition == LibrarySections.RECENTLY_ADDED.getPosition()) {
            DialogHostFragmentKt.f(this, bundle);
            bundle.putString("titleOfPage", title);
            i10 = R.id.library_recently_added_fragment;
        } else {
            DialogHostFragmentKt.f(this, bundle);
            bundle.putInt("intent_key_library_detail_pagetype_position", librarySectionPosition);
            bundle.putString("intent_key_library_detail_title", title);
            bundle.putInt("intent_key_fragments_to_pop", this.numOfFragmentsToPop + 1);
            i10 = R.id.library_details_fragment;
        }
        int i11 = i10;
        J9.a playlistSession = getMViewModel().getPlaylistSession();
        if (playlistSession != null) {
            bundle.putInt("intent_key_playlist_track_count", playlistSession.numOfItems());
        }
        Bundle arguments = getArguments();
        bundle.putBoolean("intent_key_is_editing_collaboration_playlist", arguments != null ? arguments.getBoolean("intent_key_is_editing_collaboration_playlist") : false);
        setEditSessionBannerText();
        M9.p.p(E1.M.g(this), i11, bundle, null, null, 12);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public boolean onBackPressed() {
        String str = TAG;
        Log.d(str, "onBackPressed()");
        if (!getF38316e().isShown()) {
            saveAllActiveSubsessions(false);
            getMViewModel().saveSuggestedItemsImpressions();
            if (!super.onBackPressed()) {
                Bundle arguments = getArguments();
                if (arguments == null || !arguments.getBoolean("intent_key_is_dialog_flow_origin")) {
                    Log.i(str, "onBackPressed(): fragment is NOT the origin of the playlist edit flow. Keep playlist session open, and do NOT end it.");
                } else {
                    Log.i(str, "onBackPressed(): fragment is the origin of the playlist edit flow. OK to end playlist session now");
                    notifyActivityOfEvent(57, getMViewModel().getPlaylistSession());
                }
                setAddMusicMode(false);
                Bundle arguments2 = getArguments();
                if (arguments2 == null || !DialogHostFragmentKt.c(arguments2)) {
                    finish();
                }
            }
        }
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        int i10 = 0;
        this.mPlaylistEditSessionObserver = new C3267b(this, i10);
        this.mLikedTracksObserver = new C3270c(this, i10);
        this.mSuggestedTracksObserver = new C3273d(this, i10);
        this.mRecentlyPlayedTracksObserver = new C3276e(this, i10);
        this.mMostReplayedTracksObserver = new C2736u(this, 2);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        initializeVm();
        this.mBinding = (D5) androidx.databinding.g.d(inflater, R.layout.fragment_suggested_picker, container, false, androidx.databinding.g.f30585b);
        ActivityC2871t activityC2871tRequireActivity = requireActivity();
        kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
        AddMusicSuggestionsViewModel mViewModel = getMViewModel();
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        AddMusicSuggestionsEpoxyController addMusicSuggestionsEpoxyController = new AddMusicSuggestionsEpoxyController(activityC2871tRequireActivity, mViewModel, viewLifecycleOwner, this);
        D5 d10 = this.mBinding;
        if (d10 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        d10.f69760X.setController(addMusicSuggestionsEpoxyController);
        this.mEpoxyCtrl = addMusicSuggestionsEpoxyController;
        D5 d11 = this.mBinding;
        if (d11 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        View view = d11.f30564d;
        kotlin.jvm.internal.l.f(view, "getRoot(...)");
        return view;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroyView() {
        super.onDestroyView();
        p032b8.c cVar = this.previewPlayer;
        if (cVar != null) {
            cVar.f35390b.stop();
            cVar.c();
            cVar.b();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.l.g(item, "item");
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
            J9.a playlistSession = getMViewModel().getPlaylistSession();
            if ((playlistSession != null ? playlistSession.y() : null) != J9.a.c.SAVING) {
                saveAllActiveSubsessions(true);
                Bundle arguments = getArguments();
                if (arguments == null || !arguments.getBoolean("intent_key_is_dialog_flow_origin")) {
                    Bundle arguments2 = getArguments();
                    if ((arguments2 != null ? arguments2.getSerializable("pl_edit_launchMode") : null) == EnumC4181w0.NEW_PLAYLIST) {
                        E1.M.g(this).g(R.id.action_new_playlist, false);
                    } else {
                        E1.M.g(this).g(R.id.action_playlist_edit, false);
                    }
                } else {
                    savePlaylist();
                }
            }
        }
        getMViewModel().saveSuggestedItemsImpressions();
        return true;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onPause() {
        super.onPause();
        Log.d("Playlist Flow", "onpause called from Picker sheet fragment");
        resetPreviewState();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        this.numOfFragmentsToPop = arguments != null ? arguments.getInt("intent_key_fragments_to_pop", 0) : 0;
        ActivityC2871t activityC2871tRequireActivity = requireActivity();
        kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
        this.previewPlayer = new p032b8.c(activityC2871tRequireActivity, this.previewPlayerProgressListener);
        D5 d10 = this.mBinding;
        if (d10 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        d10.f69761Y.f70978Y.setOnClickListener(new ViewOnClickListenerC3264a(this, 0));
        getMViewModel().updateLibrarySectionsEmptyStatus();
        androidx.lifecycle.K<Boolean> k10 = this.mPlaylistEditSessionObserver;
        if (k10 != null) {
            getMViewModel().createEditSessionForPlaylist().observe(getViewLifecycleOwner(), k10);
        }
        androidx.lifecycle.K<List<MediaEntity>> k11 = this.mLikedTracksObserver;
        if (k11 != null) {
            getMViewModel().getLikedTracksResult().observe(getViewLifecycleOwner(), k11);
        }
        androidx.lifecycle.K<List<MediaEntity>> k12 = this.mRecentlyPlayedTracksObserver;
        if (k12 != null) {
            getMViewModel().getRecentlyPlayedTracksResult().observe(getViewLifecycleOwner(), k12);
        }
        androidx.lifecycle.K<List<MediaEntity>> k13 = this.mSuggestedTracksObserver;
        if (k13 != null) {
            getMViewModel().getSuggestedTracksResult().observe(getViewLifecycleOwner(), k13);
        }
        androidx.lifecycle.K<List<MediaEntity>> k14 = this.mMostReplayedTracksObserver;
        if (k14 != null) {
            getMViewModel().getReplayTracksResult().observe(getViewLifecycleOwner(), k14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00da  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e0 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:66:0x0127  */
    /* JADX WARN: Code duplicated, block: B:69:0x0134  */
    /* JADX WARN: Code duplicated, block: B:72:0x013f  */
    @Override // com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController.a
    public void playPausePreview(MediaEntity item, PlaylistSuggestionData.SuggestedSongsSourceName sectionId) {
        p032b8.c cVar;
        MediaEntity itemPreviewed;
        MediaEntity itemPreviewed2;
        PlaylistSuggestionData suggestionsDataImpressions;
        Attributes attributes;
        Attributes attributes2;
        Attributes attributes3;
        List<Preview> previews;
        Preview preview;
        String url;
        p032b8.c cVar2;
        Attributes attributes4;
        Attributes attributes5;
        Attributes attributes6;
        Attributes attributes7;
        List<Preview> previews2;
        Preview preview2;
        String url2;
        p032b8.c cVar3;
        kotlin.jvm.internal.l.g(item, "item");
        kotlin.jvm.internal.l.g(sectionId, "sectionId");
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
            if (attributes10 != null && (previews2 = attributes10.getPreviews()) != null && (preview2 = (Preview) p042bi.v.d0(previews2)) != null && (url2 = preview2.getUrl()) != null && (cVar3 = this.previewPlayer) != null) {
                cVar3.a(url2);
            }
        } else if (getMViewModel().getItemPreviewed() != null) {
            MediaEntity itemPreviewed3 = getMViewModel().getItemPreviewed();
            if (kotlin.jvm.internal.l.c(itemPreviewed3 != null ? itemPreviewed3.getId() : null, item.getId())) {
                MediaEntity itemPreviewed4 = getMViewModel().getItemPreviewed();
                if (itemPreviewed4 != null && (attributes7 = itemPreviewed4.getAttributes()) != null) {
                    attributes7.setPreviewPlaying(Boolean.FALSE);
                }
                MediaEntity itemPreviewed5 = getMViewModel().getItemPreviewed();
                if (itemPreviewed5 != null && (attributes6 = itemPreviewed5.getAttributes()) != null) {
                    attributes6.setPreviewProgress(Float.valueOf(0.0f));
                }
                getMViewModel().setItemPreviewed(null);
                p032b8.c cVar4 = this.previewPlayer;
                if (cVar4 != null) {
                    cVar4.f35390b.stop();
                    cVar4.c();
                }
            } else {
                if (!shouldAllowPreviewPlayForItem(item)) {
                    return;
                }
                cVar = this.previewPlayer;
                if (cVar != null) {
                    cVar.f35390b.stop();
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
                    cVar2.a(url);
                }
                getMViewModel().setItemPreviewed(item);
            }
        } else {
            if (!shouldAllowPreviewPlayForItem(item)) {
                return;
            }
            cVar = this.previewPlayer;
            if (cVar != null) {
                cVar.f35390b.stop();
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
            if (attributes3 != null && (previews = attributes3.getPreviews()) != null && (preview = (Preview) p042bi.v.d0(previews)) != null && (url = preview.getUrl()) != null && (cVar2 = this.previewPlayer) != null) {
                cVar2.a(url);
            }
            getMViewModel().setItemPreviewed(item);
        }
        getMViewModel().refreshTrackModels();
    }

    @Override // com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController.a
    public void removeTrackFromEditSession(MediaEntity mediaEntity, PlaylistSuggestionData.SuggestedSongsSourceName sectionId, int uiIndex) {
        kotlin.jvm.internal.l.g(mediaEntity, "mediaEntity");
        kotlin.jvm.internal.l.g(sectionId, "sectionId");
        J9.a playlistSession = getMViewModel().getPlaylistSession();
        if (playlistSession != null && playlistSession.f(mediaEntity)) {
            J9.a playlistSession2 = getMViewModel().getPlaylistSession();
            if (playlistSession2 != null) {
                playlistSession2.n(mediaEntity, null);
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

    @Override // com.apple.android.music.common.fragment.C3464a
    public void uncheckCheckboxItemAtPosition(String mediaEntityId, int uiPosition) {
        Log.d(TAG, "uncheckCheckboxItemAtPosition isAddMusicMode: " + isAddMusicMode() + " mediaEntityId: " + mediaEntityId + " uiPosition: " + uiPosition);
        kotlin.jvm.internal.J.a(getMViewModel().getSelectedItemIds()).remove(mediaEntityId);
        showRecommendations(getMViewModel().getSuggestedTracksResult().getValue(), getMViewModel().getLikedTracksResult().getValue(), getMViewModel().getRecentlyPlayedTracksResult().getValue(), getMViewModel().getReplayTracksResult().getValue(), getMViewModel().getPlaylistSession());
    }

    @Override // p398t8.c
    public /* bridge */ /* synthetic */ void onCollectionsDownloadedRefresh() {
    }

    @Override // p398t8.c
    public /* bridge */ /* synthetic */ void onDownloadEventData(p398t8.b bVar, Object obj) {
    }
}
