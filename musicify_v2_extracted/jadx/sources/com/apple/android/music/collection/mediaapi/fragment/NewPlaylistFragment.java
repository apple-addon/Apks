package com.apple.android.music.collection.mediaapi.fragment;

import C9.C1012e;
import K.C1525b0;
import Nj.C1699g;
import Sb.C2266q1;
import Sb.InterfaceC2238m1;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.C2925x;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.R;
import com.apple.android.music.collection.DialogHostViewModel;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController;
import com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.common.views.CustomEditText;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ColorInfo;
import com.apple.android.music.model.CoverArtworkRecipe;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p082de.AbstractC4927f;
import p338q8.AbstractC6124t4;
import p468x2.C6777v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0002\u0081\u0001\b\u0007\u0018\u0000 \u0084\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0085\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0005J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010\u0005J\u000f\u0010&\u001a\u00020\"H\u0016¢\u0006\u0004\b&\u0010$J\u0017\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020'H\u0014¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\"2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\bH\u0016¢\u0006\u0004\b/\u0010\u0005J\u000f\u00100\u001a\u00020\bH\u0016¢\u0006\u0004\b0\u0010\u0005J\u000f\u00101\u001a\u00020\bH\u0016¢\u0006\u0004\b1\u0010\u0005J\u0011\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\b2\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\b2\u0006\u00109\u001a\u00020\u000fH\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\bH\u0016¢\u0006\u0004\b<\u0010\u0005J\u000f\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?J\u001f\u0010B\u001a\u00020\b2\u0006\u0010@\u001a\u00020=2\u0006\u0010A\u001a\u00020\"H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010F\u001a\u00020\b2\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\bH\u0016¢\u0006\u0004\bH\u0010\u0005J\u000f\u0010I\u001a\u00020\"H\u0016¢\u0006\u0004\bI\u0010$J\u000f\u0010J\u001a\u00020\bH\u0016¢\u0006\u0004\bJ\u0010\u0005J\u0017\u0010L\u001a\u00020\b2\u0006\u0010K\u001a\u00020\"H\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\"H\u0016¢\u0006\u0004\bN\u0010$J\u000f\u0010O\u001a\u00020\"H\u0014¢\u0006\u0004\bO\u0010$J!\u0010S\u001a\u00020\b2\u0006\u0010P\u001a\u00020\u001f2\b\u0010R\u001a\u0004\u0018\u00010QH\u0002¢\u0006\u0004\bS\u0010TJ\u001d\u0010W\u001a\u00020\b2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020=0UH\u0002¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020\bH\u0002¢\u0006\u0004\bY\u0010\u0005J\u0019\u0010\\\u001a\u00020\b2\b\u0010[\u001a\u0004\u0018\u00010ZH\u0002¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\bH\u0002¢\u0006\u0004\b^\u0010\u0005J\u0019\u0010a\u001a\u00020\u00062\b\u0010`\u001a\u0004\u0018\u00010_H\u0002¢\u0006\u0004\ba\u0010bJ\u0017\u0010c\u001a\u00020\b2\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\bc\u00108J\u000f\u0010d\u001a\u00020\bH\u0002¢\u0006\u0004\bd\u0010\u0005R\u0018\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010eR\u0016\u0010P\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010gR$\u0010h\u001a\u0004\u0018\u00010_8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u001e\u0010n\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bn\u0010o\u0012\u0004\bp\u0010\u0005R\"\u0010s\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002050r0q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u001b\u0010z\u001a\u00020u8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bx\u0010yR\u0018\u0010|\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\"\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b~\u0010w\u001a\u0004\b\u007f\u0010\u001bR\u001a\u0010\u0082\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001¨\u0006\u0088\u0001²\u0006\u000e\u0010\u0087\u0001\u001a\u00030\u0086\u00018\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "Lo7/J;", "Lcom/apple/android/music/collection/fragment/DialogHostFragment$b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "onDestroyView", "Landroid/net/Uri;", "uri", "setCroppedImage", "(Landroid/net/Uri;)V", "", "Lh8/a;", "getTitleScrollListenerViewBundles", "()Ljava/util/List;", "Lcom/apple/android/music/common/I0$b;", "getCallback", "()Lcom/apple/android/music/common/I0$b;", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "", "adapterAllowsExternalRefresh", "()Z", "refreshViews", "isProcessEditPlEvents", "Lcom/apple/android/medialibrary/playlist/events/f;", "svPlaylistSessionEvent", "onSVPlaylistSessionEvent", "(Lcom/apple/android/medialibrary/playlist/events/f;)V", "Landroid/view/MenuItem;", LookupType.ITEM, "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "startActionMode", "stopActionMode", "startAddMusicMode", "Landroidx/lifecycle/C;", "lifecycleOwner", "()Landroidx/lifecycle/C;", "", "title", "titleWasChanged", "(Ljava/lang/String;)V", "view", "openKeyboardForTitle", "(Landroid/view/View;)V", "setOnCustomImageClick", "", "getDecorViewHorizontalPadding", "()I", "itemPos", "isSelected", "editPlaylistSelectItem", "(IZ)V", "Lcom/apple/android/music/collection/fragment/DialogHostFragment$a;", "mode", "onActionItemClicked", "(Lcom/apple/android/music/collection/fragment/DialogHostFragment$a;)V", "onDestroyActionMode", "onBackPressed", "updatePlaylistArtwork", "didUserChange", "setUserChangedPlaylistVisibility", "(Z)V", "didUserChangePlaylistVisibility", "isAddMusicMode", "recyclerView", "Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;", "playlistPageController", "setupDrag", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)V", "", "selected", "setControllerData", "(Ljava/util/Set;)V", "savePlaylist", "Lcom/apple/android/medialibrary/results/c;", "saveResult", "onPlaylistSaveFinished", "(Lcom/apple/android/medialibrary/results/c;)V", "showUpdatedPlaylist", "", "id", "openPlaylistBundle", "(Ljava/lang/Long;)Landroid/os/Bundle;", "setActionModeTitle", "startActionModeForDeletingTracks", "Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;", "Lcom/airbnb/epoxy/EpoxyRecyclerView;", "Lcom/airbnb/epoxy/EpoxyRecyclerView;", "pid", "Ljava/lang/Long;", "getPid", "()Ljava/lang/Long;", "setPid", "(Ljava/lang/Long;)V", "launchMode", "Ljava/lang/Integer;", "getLaunchMode$annotations", "Landroidx/lifecycle/MutableLiveData;", "", "liveImageUrls", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;", "vm$delegate", "Lai/k;", "getVm", "()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;", "vm", "LSb/m1;", "imageSelector", "LSb/m1;", "mTitleScrollListenerContainerList$delegate", "getMTitleScrollListenerContainerList", "mTitleScrollListenerContainerList", "com/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$c", "onDragCallback", "Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$c;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "Lcom/apple/android/music/common/ActivityViewModel;", "activityVm", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NewPlaylistFragment extends BaseActivityFragment implements p297o7.J, DialogHostFragment.b {
    public static final int $stable = 8;
    private static final String TAG = "NewPlaylistFragment";
    private InterfaceC2238m1 imageSelector;
    private Integer launchMode;
    private MutableLiveData<String[]> liveImageUrls = new MutableLiveData<>();

    /* JADX INFO: renamed from: mTitleScrollListenerContainerList$delegate, reason: from kotlin metadata */
    private final p020ai.k mTitleScrollListenerContainerList;
    private c onDragCallback;
    private Long pid;
    private NewPlaylistPageController playlistPageController;
    private EpoxyRecyclerView recyclerView;

    /* JADX INFO: renamed from: vm$delegate, reason: from kotlin metadata */
    private final p020ai.k vm;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f38808a;

        static {
            int[] iArr = new int[com.apple.android.music.collection.mediaapi.viewmodel.h.values().length];
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.h.GENERIC_ERROR_WITHOUT_RETRY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f38808a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC4927f {
        public c() {
            super(10);
        }

        @Override // p082de.AbstractC4927f
        public final boolean X0(AbstractC3245w abstractC3245w) {
            return NewPlaylistFragment.this.getVm().getSelectedItemIds().isEmpty();
        }

        @Override // p082de.AbstractC4927f
        public final void Z0(int i10, int i11, View view, AbstractC3245w abstractC3245w) {
            Unit unit;
            NewPlaylistFragment newPlaylistFragment = NewPlaylistFragment.this;
            NewPlaylistPageController newPlaylistPageController = newPlaylistFragment.playlistPageController;
            if (newPlaylistPageController != null) {
                String unused = NewPlaylistFragment.TAG;
                J9.a playlistSession = newPlaylistFragment.getVm().getPlaylistSession();
                if (playlistSession != null) {
                    playlistSession.moveItemToIdx(i10 - newPlaylistPageController.getRV_POSITION_ADJUSTMENT(), i11 - newPlaylistPageController.getRV_POSITION_ADJUSTMENT());
                    unit = Unit.f62964a;
                } else {
                    unit = null;
                }
                if (unit != null) {
                    return;
                }
            }
            String unused2 = NewPlaylistFragment.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$savePlaylist$1", f = "NewPlaylistFragment.kt", l = {354, BR.rootPaddingTop}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public NewPlaylistFragment f38810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f38811b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Nj.O f38812c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ NewPlaylistFragment f38813d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Nj.O o10, NewPlaylistFragment newPlaylistFragment, Continuation continuation) {
            super(2, continuation);
            this.f38812c = o10;
            this.f38813d = newPlaylistFragment;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f38812c, this.f38813d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x004a  */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0060, code lost:
        
            if (r7 == r0) goto L30;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
            /*
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f38811b
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r2 = r6.f38813d
                r3 = 0
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L25
                if (r1 == r5) goto L1d
                if (r1 != r4) goto L15
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r2 = r6.f38810a
                p020ai.r.b(r7)
                goto L63
            L15:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1d:
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r6 = r6.f38810a
                p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L23
                goto L3f
            L23:
                r6 = move-exception
                goto L4e
            L25:
                p020ai.r.b(r7)
                Nj.O r7 = r6.f38812c
                boolean r1 = r7.isActive()
                if (r1 == 0) goto L58
                r2.showLoader(r5)     // Catch: java.lang.Throwable -> L23
                r6.f38810a = r2     // Catch: java.lang.Throwable -> L23
                r6.f38811b = r5     // Catch: java.lang.Throwable -> L23
                java.lang.Object r7 = r7.O(r6)     // Catch: java.lang.Throwable -> L23
                if (r7 != r0) goto L3e
                goto L62
            L3e:
                r6 = r2
            L3f:
                com.apple.android.medialibrary.results.c r7 = (com.apple.android.medialibrary.results.c) r7     // Catch: java.lang.Throwable -> L23
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.access$onPlaylistSaveFinished(r6, r7)     // Catch: java.lang.Throwable -> L23
                boolean r6 = r2.isAdded()
                if (r6 == 0) goto L68
                r2.showLoader(r3)
                goto L68
            L4e:
                boolean r7 = r2.isAdded()
                if (r7 == 0) goto L57
                r2.showLoader(r3)
            L57:
                throw r6
            L58:
                r6.f38810a = r2
                r6.f38811b = r4
                java.lang.Object r7 = r7.O(r6)
                if (r7 != r0) goto L63
            L62:
                return r0
            L63:
                com.apple.android.medialibrary.results.c r7 = (com.apple.android.medialibrary.results.c) r7
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.access$onPlaylistSaveFinished(r2, r7)
            L68:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$savePlaylist$result$1", f = "NewPlaylistFragment.kt", l = {347, BR.querySummarizationText}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super com.apple.android.medialibrary.results.c>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38814a;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NewPlaylistFragment.this.new e(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super com.apple.android.medialibrary.results.c> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f38814a;
            NewPlaylistFragment newPlaylistFragment = NewPlaylistFragment.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                String userPlaylistTitle = newPlaylistFragment.getVm().getUserPlaylistTitle();
                if (Gj.A.Q(userPlaylistTitle)) {
                    userPlaylistTitle = newPlaylistFragment.requireContext().getString(R.string.playlist_default_title);
                    kotlin.jvm.internal.l.f(userPlaylistTitle, "getString(...)");
                }
                String unused = NewPlaylistFragment.TAG;
                J9.a playlistSession = newPlaylistFragment.getVm().getPlaylistSession();
                if (playlistSession != null) {
                    playlistSession.setPlaylistProperty(J6.f.a.PLAYLIST_NAME, userPlaylistTitle);
                }
                J9.a playlistSession2 = newPlaylistFragment.getVm().getPlaylistSession();
                if (playlistSession2 != null) {
                    playlistSession2.setPlaylistProperty(J6.f.a.PLAYLIST_DESCRIPTION, newPlaylistFragment.getVm().getUserPlaylistDescription());
                }
                NewPlaylistPageController newPlaylistPageController = newPlaylistFragment.playlistPageController;
                if (newPlaylistPageController != null) {
                    this.f38814a = 1;
                    if (newPlaylistPageController.savePlaylistExpression(this) != aVar) {
                    }
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
                return obj;
            }
            p020ai.r.b(obj);
            NewPlaylistViewModel vm = newPlaylistFragment.getVm();
            this.f38814a = 2;
            Object objSavePlaylistSession = vm.savePlaylistSession(this);
            return objSavePlaylistSession == aVar ? aVar : objSavePlaylistSession;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public f() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return NewPlaylistFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f f38817a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(f fVar) {
            super(0);
            this.f38817a = fVar;
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
            return (androidx.lifecycle.g0) this.f38817a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f38818a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(p020ai.k kVar) {
            super(0);
            this.f38818a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return ((androidx.lifecycle.g0) this.f38818a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f38819a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(p020ai.k kVar) {
            super(0);
            this.f38819a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f38819a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f38821b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(p020ai.k kVar) {
            super(0);
            this.f38821b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory;
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f38821b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            androidx.lifecycle.e0.c defaultViewModelProviderFactory2 = NewPlaylistFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public k() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return NewPlaylistFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public l() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return NewPlaylistFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public m() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory = NewPlaylistFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public NewPlaylistFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new g(new f()));
        this.vm = androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(NewPlaylistViewModel.class), new h(kVarA), new i(kVarA), new j(kVarA));
        this.mTitleScrollListenerContainerList = p020ai.l.b(new Sa.B(2));
        this.onDragCallback = new c();
    }

    private final List<p160h8.a> getMTitleScrollListenerContainerList() {
        return (List) this.mTitleScrollListenerContainerList.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NewPlaylistViewModel getVm() {
        return (NewPlaylistViewModel) this.vm.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List mTitleScrollListenerContainerList_delegate$lambda$0() {
        return p042bi.o.v(new p160h8.a(R.id.collection_page_header, R.id.collection_header_title, R.id.app_bar_layout));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActionItemClicked$lambda$15(NewPlaylistFragment newPlaylistFragment, DialogHostFragment.a aVar) {
        newPlaylistFragment.getVm().removeSelectedTrackPositions();
        newPlaylistFragment.getVm().getSelectedItemIds().clear();
        aVar.f38418a.invoke();
        newPlaylistFragment.getVm().refreshData();
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$7(final NewPlaylistFragment newPlaylistFragment, final Pair pair) {
        final CollectionItemView collectionItemView;
        DialogHostViewModel dialogHostViewModelD1;
        if (newPlaylistFragment.getVm().getUserPlaylistTitle().length() == 0) {
            ComponentCallbacksC2867o parentFragment = newPlaylistFragment.getParentFragment();
            DialogHostFragment dialogHostFragment = parentFragment instanceof DialogHostFragment ? (DialogHostFragment) parentFragment : null;
            if (dialogHostFragment != null && (dialogHostViewModelD1 = dialogHostFragment.d1()) != null) {
                dialogHostViewModelD1.notifyPositiveOptionEnabled(false);
            }
        }
        Objects.toString(newPlaylistFragment.getVm().getExistingPlaylist());
        MediaEntity existingPlaylist = newPlaylistFragment.getVm().getExistingPlaylist();
        if (existingPlaylist != null) {
            existingPlaylist.getPersistentId();
        }
        MediaEntity existingPlaylist2 = newPlaylistFragment.getVm().getExistingPlaylist();
        if ((existingPlaylist2 != null ? existingPlaylist2.getPersistentId() : null) != null) {
            MediaEntity existingPlaylist3 = newPlaylistFragment.getVm().getExistingPlaylist();
            if (existingPlaylist3 == null || (collectionItemView = existingPlaylist3.toCollectionItemView(null, false)) == null) {
                newPlaylistFragment.setControllerData((Set) pair.getSecond());
            } else {
                DelegatingCollectionItemView delegatingCollectionItemView = new DelegatingCollectionItemView(collectionItemView, newPlaylistFragment.liveImageUrls, true);
                com.apple.android.music.common.N.INSTANCE.w(delegatingCollectionItemView);
                delegatingCollectionItemView.getLiveImageUrls().observe(newPlaylistFragment.getViewLifecycleOwner(), new NewPlaylistFragment$sam$androidx_lifecycle_Observer$0(new p308oi.l() { // from class: com.apple.android.music.collection.mediaapi.fragment.a0
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        return NewPlaylistFragment.onActivityCreated$lambda$7$lambda$4$lambda$3(collectionItemView, newPlaylistFragment, pair, (String[]) obj);
                    }
                }));
                delegatingCollectionItemView.notifyWithoutArtworkToken();
            }
        } else {
            J9.a playlistSession = newPlaylistFragment.getVm().getPlaylistSession();
            if (playlistSession != null) {
                playlistSession.w(new CoverArtworkRecipe("0.1", (Integer) null, (ColorInfo) null, (String) null, 12, (C5263g) null));
            }
            J9.a playlistSession2 = newPlaylistFragment.getVm().getPlaylistSession();
            String playlistProperty = playlistSession2 != null ? playlistSession2.getPlaylistProperty(J6.f.a.PLAYLIST_ARTWORK_URL) : null;
            if (playlistProperty != null && playlistProperty.length() != 0) {
                NewPlaylistViewModel vm = newPlaylistFragment.getVm();
                J9.a playlistSession3 = newPlaylistFragment.getVm().getPlaylistSession();
                vm.setPlaylistImageUrl(playlistSession3 != null ? playlistSession3.getPlaylistProperty(J6.f.a.PLAYLIST_ARTWORK_URL) : null);
            }
            newPlaylistFragment.setControllerData((Set) pair.getSecond());
        }
        J9.a playlistSession4 = newPlaylistFragment.getVm().getPlaylistSession();
        if (playlistSession4 != null) {
            com.apple.android.music.viewmodel.a activityLevelAttributesReaderInterface = newPlaylistFragment.getActivityLevelAttributesReaderInterface();
            if (!playlistSession4.equals(activityLevelAttributesReaderInterface != null ? (J9.a) activityLevelAttributesReaderInterface.getAttributeValue(32, J9.a.class) : null)) {
                newPlaylistFragment.notifyActivityOfEvent(56, newPlaylistFragment.getVm().getPlaylistSession());
            }
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$7$lambda$4$lambda$3(CollectionItemView collectionItemView, NewPlaylistFragment newPlaylistFragment, Pair pair, String[] strArr) {
        if (collectionItemView.getImageUrl() != null) {
            newPlaylistFragment.getVm().setPlaylistImageUrl(collectionItemView.getImageUrl());
        }
        if (collectionItemView.getImageUrls() != null) {
            newPlaylistFragment.getVm().setPlaylistImageUrls(collectionItemView.getImageUrls());
        }
        newPlaylistFragment.setControllerData((Set) pair.getSecond());
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$8(NewPlaylistFragment newPlaylistFragment, com.apple.android.music.collection.mediaapi.viewmodel.h it) {
        kotlin.jvm.internal.l.g(it, "it");
        if (newPlaylistFragment.getF38316e().isShown()) {
            newPlaylistFragment.getF38316e().b();
        }
        if (b.f38808a[it.ordinal()] == 1) {
            newPlaylistFragment.showResponseErrorPage(false);
        } else {
            it.toString();
            E1.M.g(newPlaylistFragment).f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1(NewPlaylistFragment newPlaylistFragment, Uri uri) {
        kotlin.jvm.internal.l.g(uri, "uri");
        newPlaylistFragment.setCroppedImage(uri);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPlaylistSaveFinished(com.apple.android.medialibrary.results.c saveResult) {
        if (saveResult == null) {
            return;
        }
        SVMediaError sVMediaError = saveResult.f37816a;
        SVMediaError.a aVarCode = sVMediaError != null ? sVMediaError.code() : null;
        if (aVarCode == null || aVarCode == SVMediaError.a.NoError) {
            showUpdatedPlaylist();
        } else {
            aVarCode.toString();
        }
    }

    private final Bundle openPlaylistBundle(Long id2) {
        Bundle bundle = new Bundle();
        bundle.putInt("intent_destination_id", R.id.action_playlist);
        bundle.putInt("launchMode", 1);
        kotlin.jvm.internal.l.d(id2);
        bundle.putLong("medialibrary_pid", id2.longValue());
        bundle.putBoolean("intent_key_library_downloaded_music", isDownloadedMusicMode());
        bundle.putBoolean("repo_cache_reload", true);
        return bundle;
    }

    private final void savePlaylist() {
        NewPlaylistPageController newPlaylistPageController = this.playlistPageController;
        if (newPlaylistPageController != null) {
            newPlaylistPageController.setNewPlaylistLook(false);
        }
        C2925x c2925xG = E.a.g(this);
        Xj.c cVar = Nj.Y.f13596a;
        C1699g.c(E.a.g(this), Uj.q.f22955a, null, new d(C1699g.a(c2925xG, Xj.b.f26480b, null, new e(null), 2), this, null), 2);
    }

    private final void setActionModeTitle(String title) {
        DialogHostViewModel dialogHostViewModelD1;
        ComponentCallbacksC2867o parentFragment = getParentFragment();
        DialogHostFragment dialogHostFragment = parentFragment instanceof DialogHostFragment ? (DialogHostFragment) parentFragment : null;
        if (dialogHostFragment == null || (dialogHostViewModelD1 = dialogHostFragment.d1()) == null) {
            return;
        }
        dialogHostViewModelD1.notifyActionModeTitle(title);
    }

    private final void setControllerData(Set<Integer> selected) {
        if (getF38316e().isShown()) {
            showLoader(false);
        }
        NewPlaylistPageController newPlaylistPageController = this.playlistPageController;
        if (newPlaylistPageController != null) {
            newPlaylistPageController.setData(selected, getVm().getUserPlaylistTitle());
        }
    }

    private final void setupDrag(RecyclerView recyclerView, NewPlaylistPageController playlistPageController) {
        if (playlistPageController == null) {
            new NullPointerException().fillInStackTrace();
            return;
        }
        int iN = androidx.recyclerview.widget.p.d.n(3, 0);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(p337q7.f.class);
        new com.airbnb.epoxy.F(playlistPageController, recyclerView, iN, p337q7.f.class, arrayList).a(this.onDragCallback);
    }

    private final void showUpdatedPlaylist() {
        com.apple.android.music.viewmodel.c notifyActivityOfChanges = getNotifyActivityOfChanges();
        if (notifyActivityOfChanges != null) {
            notifyActivityOfChanges.postEvent(57, getPlaylistSession());
        }
        Integer num = this.launchMode;
        if (num == null || num.intValue() != 2) {
            E1.M.g(this).g(R.id.action_playlist_edit, true);
            notifyActivityOfEvent(82, null);
        } else {
            J9.a playlistSession = getVm().getPlaylistSession();
            Bundle bundleOpenPlaylistBundle = openPlaylistBundle(playlistSession != null ? Long.valueOf(playlistSession.playlistPersistentID()) : null);
            M9.p.p(E1.M.g(this), bundleOpenPlaylistBundle.getInt("intent_destination_id", R.id.destination_none), bundleOpenPlaylistBundle, new O4.L(false, false, R.id.action_new_playlist, true, false, -1, -1, -1, -1), null, 8);
        }
    }

    private final void startActionModeForDeletingTracks() {
        startActionMode();
        if (getVm().getSelectedItemIds().isEmpty()) {
            stopActionMode();
            return;
        }
        String quantityString = getResources().getQuantityString(R.plurals.playlist_selected_song_feedback, getVm().getSelectedItemIds().size(), Integer.valueOf(getVm().getSelectedItemIds().size()));
        kotlin.jvm.internal.l.f(quantityString, "getQuantityString(...)");
        setActionModeTitle(quantityString);
    }

    private static final ActivityViewModel startAddMusicMode$lambda$9(p020ai.k<? extends ActivityViewModel> kVar) {
        return kVar.getValue();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public boolean adapterAllowsExternalRefresh() {
        return false;
    }

    @Override // p297o7.J
    public boolean didUserChangePlaylistVisibility() {
        return getVm().getMIsUserInputOnVisibility();
    }

    @Override // p297o7.J
    public void editPlaylistSelectItem(int itemPos, boolean isSelected) {
        if (isSelected) {
            getVm().getSelectedItemIds().add(Integer.valueOf(itemPos));
        } else {
            getVm().getSelectedItemIds().remove(Integer.valueOf(itemPos));
        }
        getVm().refreshState();
        startActionModeForDeletingTracks();
    }

    @Override // p297o7.J
    public int getDecorViewHorizontalPadding() {
        Dialog dialog;
        Window window;
        View decorView;
        ComponentCallbacksC2867o parentFragment = getParentFragment();
        DialogFragment dialogFragment = parentFragment instanceof DialogFragment ? (DialogFragment) parentFragment : null;
        if (dialogFragment == null || (dialog = dialogFragment.getDialog()) == null || (window = dialog.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return 0;
        }
        return decorView.getPaddingEnd() + decorView.getPaddingStart();
    }

    @Override // com.apple.android.music.collection.fragment.DialogHostFragment.b
    public /* bridge */ /* synthetic */ Drawable getItemDrawable() {
        return null;
    }

    public final Long getPid() {
        return this.pid;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public RecyclerView getRecyclerView() {
        EpoxyRecyclerView epoxyRecyclerView = this.recyclerView;
        if (epoxyRecyclerView != null) {
            return epoxyRecyclerView;
        }
        kotlin.jvm.internal.l.m("recyclerView");
        throw null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public List<p160h8.a> getTitleScrollListenerViewBundles() {
        return getMTitleScrollListenerContainerList();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public boolean isAddMusicMode() {
        Bundle arguments;
        return super.isAddMusicMode() && (arguments = getArguments()) != null && DialogHostFragmentKt.c(arguments);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public boolean isProcessEditPlEvents() {
        return true;
    }

    @Override // p297o7.J
    public androidx.lifecycle.C lifecycleOwner() {
        if (!isAdded()) {
            return null;
        }
        ActivityC2871t activity = getActivity();
        if ((activity == null || !activity.isFinishing()) && getView() != null) {
            return getViewLifecycleOwner();
        }
        return null;
    }

    @Override // com.apple.android.music.collection.fragment.DialogHostFragment.b
    public void onActionItemClicked(DialogHostFragment.a mode) {
        kotlin.jvm.internal.l.g(mode, "mode");
        C3271c0.a(this, getVm().getSelectedItemIds().size(), new androidx.work.impl.utils.b(this, 3, mode));
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onActivityCreated(Bundle savedInstanceState) {
        Bundle arguments;
        super.onActivityCreated(savedInstanceState);
        showLoader(true);
        EpoxyRecyclerView epoxyRecyclerView = this.recyclerView;
        if (epoxyRecyclerView == null) {
            kotlin.jvm.internal.l.m("recyclerView");
            throw null;
        }
        setupDrag(epoxyRecyclerView, this.playlistPageController);
        EpoxyRecyclerView epoxyRecyclerView2 = this.recyclerView;
        if (epoxyRecyclerView2 == null) {
            kotlin.jvm.internal.l.m("recyclerView");
            throw null;
        }
        NewPlaylistPageController newPlaylistPageController = this.playlistPageController;
        epoxyRecyclerView2.setAdapter(newPlaylistPageController != null ? newPlaylistPageController.getAdapter() : null);
        if (getArguments() != null) {
            Bundle arguments2 = getArguments();
            Long lValueOf = arguments2 != null ? Long.valueOf(arguments2.getLong("intent_key_edit_playlist_item_id", 0L)) : null;
            Bundle arguments3 = getArguments();
            long j10 = arguments3 != null ? arguments3.getLong("intent_key_new_playlist_parent_pid", 0L) : 0L;
            Bundle arguments4 = getArguments();
            Serializable serializable = arguments4 != null ? arguments4.getSerializable("intent_key_edit_playlist_item") : null;
            Playlist playlist = serializable instanceof Playlist ? (Playlist) serializable : null;
            Objects.toString(playlist);
            getVm().setArgs(lValueOf, M9.p.k(getContext()), getArguments(), playlist != null ? C1012e.i(playlist) : null, j10);
            Bundle arguments5 = getArguments();
            if (kotlin.jvm.internal.l.c(arguments5 != null ? Boolean.valueOf(arguments5.getBoolean("intent_key_is_adding_multiple_items_to_playlist", false)) : null, Boolean.TRUE) && (arguments = getArguments()) != null) {
                arguments.remove("intent_key_add_item_to_playlist");
            }
        }
        getVm().getResult().observe(getViewLifecycleOwner(), new NewPlaylistFragment$sam$androidx_lifecycle_Observer$0(new C1525b0(this, 5)));
        getVm().getErrorLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K() { // from class: com.apple.android.music.collection.mediaapi.fragment.Z
            @Override // androidx.lifecycle.K
            public final void onChanged(Object obj) {
                NewPlaylistFragment.onActivityCreated$lambda$8(this.f39072a, (com.apple.android.music.collection.mediaapi.viewmodel.h) obj);
            }
        });
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public boolean onBackPressed() {
        if (!getF38316e().isShown() && !super.onBackPressed()) {
            notifyActivityOfEvent(57, getVm().getPlaylistSession());
            Bundle arguments = getArguments();
            if (arguments == null || !DialogHostFragmentKt.c(arguments)) {
                finish();
            }
        }
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.imageSelector = C2266q1.a(this, "temp_playlist_image_upload.png", getString(R.string.edit_user_playlist_actionbartitle), new Fj.n(this, 3), null, null, 24);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        Context contextRequireContext2 = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext2, "requireContext(...)");
        this.playlistPageController = new NewPlaylistPageController(contextRequireContext, this, new com.apple.android.music.collection.mediaapi.controller.b(contextRequireContext2, isAddMusicMode(), isDownloadedMusicMode(), Boolean.FALSE), getVm());
        AbstractC6124t4 abstractC6124t4 = (AbstractC6124t4) androidx.databinding.g.d(inflater, R.layout.fragment_edit_playlist, container, false, androidx.databinding.g.f30585b);
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = abstractC6124t4.f73540Z;
        this.recyclerView = exclusiveViewPoolEpoxyRecyclerView;
        if (exclusiveViewPoolEpoxyRecyclerView == null) {
            kotlin.jvm.internal.l.m("recyclerView");
            throw null;
        }
        exclusiveViewPoolEpoxyRecyclerView.getContext();
        exclusiveViewPoolEpoxyRecyclerView.setLayoutManager(new LinearLayoutManager(1));
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.getLong("intent_key_edit_playlist_item_id", 0L);
        }
        Bundle arguments2 = getArguments();
        this.pid = arguments2 != null ? Long.valueOf(arguments2.getLong("intent_key_edit_playlist_item_id", 0L)) : null;
        Bundle arguments3 = getArguments();
        this.launchMode = arguments3 != null ? Integer.valueOf(arguments3.getInt("launchMode", 0)) : null;
        View view = abstractC6124t4.f30564d;
        kotlin.jvm.internal.l.f(view, "getRoot(...)");
        return view;
    }

    @Override // com.apple.android.music.collection.fragment.DialogHostFragment.b
    public void onDestroyActionMode() {
        if (!getVm().getSelectedItemIds().isEmpty()) {
            getVm().getSelectedItemIds().clear();
            getVm().refreshData();
        }
        stopActionMode();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroyView() {
        getF38316e().b();
        NewPlaylistPageController newPlaylistPageController = this.playlistPageController;
        if (newPlaylistPageController != null) {
            newPlaylistPageController.cleanup();
        }
        NewPlaylistPageController newPlaylistPageController2 = this.playlistPageController;
        if (newPlaylistPageController2 != null) {
            newPlaylistPageController2.cancelPendingModelBuild();
        }
        this.playlistPageController = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.l.g(item, "item");
        Object systemService = requireActivity().getSystemService("input_method");
        kotlin.jvm.internal.l.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(requireView().getWindowToken(), 0);
        if (item.getItemId() != R.id.menu_item_positive_option) {
            if (item.getItemId() != 16908332 && item.getItemId() != R.id.home) {
                return super.onOptionsItemSelected(item);
            }
            Integer num = this.launchMode;
            if (num != null && num.intValue() == 2) {
                E1.M.g(this).g(R.id.action_new_playlist, false);
            }
            onBackPressed();
            return true;
        }
        dismissKeyboard();
        J9.a playlistSession = getVm().getPlaylistSession();
        J9.a playlistSession2 = getVm().getPlaylistSession();
        J9.a.c cVarY = playlistSession2 != null ? playlistSession2.y() : null;
        Objects.toString(playlistSession);
        Objects.toString(cVarY);
        if (getVm().getPlaylistSession() != null) {
            J9.a playlistSession3 = getVm().getPlaylistSession();
            if ((playlistSession3 != null ? playlistSession3.y() : null) != J9.a.c.SAVING) {
                savePlaylist();
            }
        }
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onSVPlaylistSessionEvent(com.apple.android.medialibrary.playlist.events.f svPlaylistSessionEvent) {
        kotlin.jvm.internal.l.g(svPlaylistSessionEvent, "svPlaylistSessionEvent");
        com.apple.android.medialibrary.playlist.events.f.a aVar = com.apple.android.medialibrary.playlist.events.f.a.PROCESSING_COMPLETE;
        com.apple.android.medialibrary.playlist.events.f.a aVar2 = svPlaylistSessionEvent.f37813a;
        if (aVar2 != aVar && aVar2 != com.apple.android.medialibrary.playlist.events.f.a.ITEMS_PROCESSED) {
            super.onSVPlaylistSessionEvent(svPlaylistSessionEvent);
            return;
        }
        getVm().refreshData();
        if (aVar2 == aVar) {
            invalidateOptionsMenu();
        }
    }

    @Override // p297o7.J
    public void openKeyboardForTitle(View view) {
        kotlin.jvm.internal.l.g(view, "view");
        ComponentCallbacksC2867o parentFragment = getParentFragment();
        if (parentFragment instanceof DialogFragment) {
            Dialog dialog = ((DialogFragment) parentFragment).getDialog();
            if (!(view instanceof CustomEditText) || dialog == null || dialog.getWindow() == null) {
                return;
            }
            Window window = dialog.getWindow();
            kotlin.jvm.internal.l.d(window);
            C6777v c6777v = new C6777v(view);
            x2.W.a cVar = Build.VERSION.SDK_INT >= 35 ? new x2.W.c(window, c6777v) : new x2.W.a(window, c6777v);
            cVar.f82836b.f82884a.b();
            cVar.f82835a.show(0);
            view.requestFocus();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void refreshViews() {
        toString();
        getVm().refreshData();
    }

    public final void setCroppedImage(Uri uri) {
        kotlin.jvm.internal.l.g(uri, "uri");
        getVm().updatePlaylistWithCroppedImage(uri);
    }

    @Override // p297o7.J
    public void setOnCustomImageClick() {
        InterfaceC2238m1 interfaceC2238m1 = this.imageSelector;
        if (interfaceC2238m1 != null) {
            InterfaceC2238m1.a(interfaceC2238m1, null, 3);
        }
    }

    public final void setPid(Long l10) {
        this.pid = l10;
    }

    @Override // p297o7.J
    public void setUserChangedPlaylistVisibility(boolean didUserChange) {
        getVm().setUserInputOnPlaylistVisibility(didUserChange);
    }

    public void startActionMode() {
        DialogHostViewModel dialogHostViewModelD1;
        ComponentCallbacksC2867o parentFragment = getParentFragment();
        DialogHostFragment dialogHostFragment = parentFragment instanceof DialogHostFragment ? (DialogHostFragment) parentFragment : null;
        if (dialogHostFragment != null && (dialogHostViewModelD1 = dialogHostFragment.d1()) != null) {
            dialogHostViewModelD1.notifyActionModeActive(true);
        }
        if (getVm().getSelectedItemIds().isEmpty()) {
            stopActionMode();
            return;
        }
        String quantityString = getResources().getQuantityString(R.plurals.playlist_selected_song_feedback, getVm().getSelectedItemIds().size(), Integer.valueOf(getVm().getSelectedItemIds().size()));
        kotlin.jvm.internal.l.f(quantityString, "getQuantityString(...)");
        setActionModeTitle(quantityString);
    }

    @Override // p297o7.J
    public void startAddMusicMode() {
        notifyActivityOfEvent(61);
        startAddMusicMode$lambda$9(androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(ActivityViewModel.class), new k(), new l(), new m())).initializeSubsessionTrackCount();
        setAddMusicMode(true);
        Bundle arguments = getArguments();
        Bundle bundle = arguments != null ? new Bundle(arguments) : new Bundle();
        bundle.putBoolean("intent_key_is_dialog_flow_origin", false);
        bundle.putLong("intent_key_edit_playlist_item_id", getVm().getPersistentId());
        MediaEntity existingPlaylist = getVm().getExistingPlaylist();
        if (existingPlaylist != null) {
            bundle.putSerializable("intent_key_edit_playlist_item", existingPlaylist.toCollectionItemView(null, false));
            com.apple.android.music.mediaapi.models.Playlist playlist = existingPlaylist instanceof com.apple.android.music.mediaapi.models.Playlist ? (com.apple.android.music.mediaapi.models.Playlist) existingPlaylist : null;
            bundle.putBoolean("intent_key_is_editing_collaboration_playlist", playlist != null ? playlist.isCollaborated() : false);
        }
        J9.a playlistSession = getVm().getPlaylistSession();
        if (playlistSession != null) {
            bundle.putInt("intent_key_playlist_track_count", playlistSession.numOfItems());
        }
        M9.p.p(E1.M.g(this), R.id.action_add_music, bundle, null, null, 12);
    }

    public void stopActionMode() {
        DialogHostViewModel dialogHostViewModelD1;
        ComponentCallbacksC2867o parentFragment = getParentFragment();
        DialogHostFragment dialogHostFragment = parentFragment instanceof DialogHostFragment ? (DialogHostFragment) parentFragment : null;
        if (dialogHostFragment == null || (dialogHostViewModelD1 = dialogHostFragment.d1()) == null) {
            return;
        }
        dialogHostViewModelD1.notifyActionModeActive(false);
    }

    @Override // p297o7.J
    public void titleWasChanged(String title) {
        DialogHostViewModel dialogHostViewModelD1;
        kotlin.jvm.internal.l.g(title, "title");
        boolean z10 = title.length() > 0;
        if (z10) {
            getVm().saveTitleToPlaylistSession(title);
        }
        ComponentCallbacksC2867o parentFragment = getParentFragment();
        DialogHostFragment dialogHostFragment = parentFragment instanceof DialogHostFragment ? (DialogHostFragment) parentFragment : null;
        if (dialogHostFragment == null || (dialogHostViewModelD1 = dialogHostFragment.d1()) == null) {
            return;
        }
        dialogHostViewModelD1.notifyPositiveOptionEnabled(z10);
    }

    public void updatePlaylistArtwork() {
        InterfaceC2238m1 interfaceC2238m1 = this.imageSelector;
        if (interfaceC2238m1 != null) {
            InterfaceC2238m1.a(interfaceC2238m1, requireContext().getResources().getString(R.string.select_playlist_image_dialog_title), 2);
        }
    }

    private static /* synthetic */ void getLaunchMode$annotations() {
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public com.apple.android.music.common.I0.b getCallback() {
        return this;
    }

    @Override // p398t8.c
    public /* bridge */ /* synthetic */ void onCollectionsDownloadedRefresh() {
    }

    @Override // p398t8.c
    public /* bridge */ /* synthetic */ void onDownloadEventData(p398t8.b bVar, Object obj) {
    }
}
