package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8535l;
import ai.C8541r;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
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
import androidx.databinding.C8878g;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.C9190x;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.C9447p;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.utils.C9558b;
import bi.C10076o;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.C10388F;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.apple.android.medialibrary.playlist.events.C10512f;
import com.apple.android.medialibrary.results.C10516c;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.R;
import com.apple.android.music.collection.DialogHostViewModel;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11154h;
import com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11507I0;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.common.views.CustomEditText;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ColorInfo;
import com.apple.android.music.model.CoverArtworkRecipe;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.viewmodel.InterfaceC15614a;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import de.AbstractC18125f;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p053C9.C0589e;
import p087E.C0911a;
import p089E1.C0953M;
import p128Fj.C1465n;
import p149Gj.C1708A;
import p198J6.InterfaceC2836f;
import p201J9.InterfaceC2854a;
import p212K.C2996b0;
import p262M9.C3671p;
import p292Nj.C4068O;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p298O4.C4355L;
import p388Sa.C5765B;
import p389Sb.C6124q1;
import p389Sb.InterfaceC6096m1;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p669h8.C18884a;
import p792o7.InterfaceC21067J;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p828q7.AbstractC21862f;
import p829q8.AbstractC22649t4;
import p865s3.AbstractC23015a;
import p881t8.C23301b;
import p943x2.C24878W;
import p943x2.C24900v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0002\u0081\u0001\b\u0007\u0018\u0000 \u0084\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0085\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0005J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010\u0005J\u000f\u0010&\u001a\u00020\"H\u0016¢\u0006\u0004\b&\u0010$J\u0017\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020'H\u0014¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\"2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\bH\u0016¢\u0006\u0004\b/\u0010\u0005J\u000f\u00100\u001a\u00020\bH\u0016¢\u0006\u0004\b0\u0010\u0005J\u000f\u00101\u001a\u00020\bH\u0016¢\u0006\u0004\b1\u0010\u0005J\u0011\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\b2\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\b2\u0006\u00109\u001a\u00020\u000fH\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\bH\u0016¢\u0006\u0004\b<\u0010\u0005J\u000f\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?J\u001f\u0010B\u001a\u00020\b2\u0006\u0010@\u001a\u00020=2\u0006\u0010A\u001a\u00020\"H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010F\u001a\u00020\b2\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\bH\u0016¢\u0006\u0004\bH\u0010\u0005J\u000f\u0010I\u001a\u00020\"H\u0016¢\u0006\u0004\bI\u0010$J\u000f\u0010J\u001a\u00020\bH\u0016¢\u0006\u0004\bJ\u0010\u0005J\u0017\u0010L\u001a\u00020\b2\u0006\u0010K\u001a\u00020\"H\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\"H\u0016¢\u0006\u0004\bN\u0010$J\u000f\u0010O\u001a\u00020\"H\u0014¢\u0006\u0004\bO\u0010$J!\u0010S\u001a\u00020\b2\u0006\u0010P\u001a\u00020\u001f2\b\u0010R\u001a\u0004\u0018\u00010QH\u0002¢\u0006\u0004\bS\u0010TJ\u001d\u0010W\u001a\u00020\b2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020=0UH\u0002¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020\bH\u0002¢\u0006\u0004\bY\u0010\u0005J\u0019\u0010\\\u001a\u00020\b2\b\u0010[\u001a\u0004\u0018\u00010ZH\u0002¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\bH\u0002¢\u0006\u0004\b^\u0010\u0005J\u0019\u0010a\u001a\u00020\u00062\b\u0010`\u001a\u0004\u0018\u00010_H\u0002¢\u0006\u0004\ba\u0010bJ\u0017\u0010c\u001a\u00020\b2\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\bc\u00108J\u000f\u0010d\u001a\u00020\bH\u0002¢\u0006\u0004\bd\u0010\u0005R\u0018\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010eR\u0016\u0010P\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010gR$\u0010h\u001a\u0004\u0018\u00010_8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u001e\u0010n\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bn\u0010o\u0012\u0004\bp\u0010\u0005R\"\u0010s\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002050r0q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u001b\u0010z\u001a\u00020u8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bx\u0010yR\u0018\u0010|\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\"\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b~\u0010w\u001a\u0004\b\u007f\u0010\u001bR\u001a\u0010\u0082\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001¨\u0006\u0088\u0001²\u0006\u000e\u0010\u0087\u0001\u001a\u00030\u0086\u00018\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "Lo7/J;", "Lcom/apple/android/music/collection/fragment/DialogHostFragment$b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "onDestroyView", "Landroid/net/Uri;", "uri", "setCroppedImage", "(Landroid/net/Uri;)V", "", "Lh8/a;", "getTitleScrollListenerViewBundles", "()Ljava/util/List;", "Lcom/apple/android/music/common/I0$b;", "getCallback", "()Lcom/apple/android/music/common/I0$b;", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "", "adapterAllowsExternalRefresh", "()Z", "refreshViews", "isProcessEditPlEvents", "Lcom/apple/android/medialibrary/playlist/events/f;", "svPlaylistSessionEvent", "onSVPlaylistSessionEvent", "(Lcom/apple/android/medialibrary/playlist/events/f;)V", "Landroid/view/MenuItem;", LookupType.ITEM, "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "startActionMode", "stopActionMode", "startAddMusicMode", "Landroidx/lifecycle/C;", "lifecycleOwner", "()Landroidx/lifecycle/C;", "", "title", "titleWasChanged", "(Ljava/lang/String;)V", "view", "openKeyboardForTitle", "(Landroid/view/View;)V", "setOnCustomImageClick", "", "getDecorViewHorizontalPadding", "()I", "itemPos", "isSelected", "editPlaylistSelectItem", "(IZ)V", "Lcom/apple/android/music/collection/fragment/DialogHostFragment$a;", "mode", "onActionItemClicked", "(Lcom/apple/android/music/collection/fragment/DialogHostFragment$a;)V", "onDestroyActionMode", "onBackPressed", "updatePlaylistArtwork", "didUserChange", "setUserChangedPlaylistVisibility", "(Z)V", "didUserChangePlaylistVisibility", "isAddMusicMode", "recyclerView", "Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;", "playlistPageController", "setupDrag", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)V", "", "selected", "setControllerData", "(Ljava/util/Set;)V", "savePlaylist", "Lcom/apple/android/medialibrary/results/c;", "saveResult", "onPlaylistSaveFinished", "(Lcom/apple/android/medialibrary/results/c;)V", "showUpdatedPlaylist", "", "id", "openPlaylistBundle", "(Ljava/lang/Long;)Landroid/os/Bundle;", "setActionModeTitle", "startActionModeForDeletingTracks", "Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;", "Lcom/airbnb/epoxy/EpoxyRecyclerView;", "Lcom/airbnb/epoxy/EpoxyRecyclerView;", "pid", "Ljava/lang/Long;", "getPid", "()Ljava/lang/Long;", "setPid", "(Ljava/lang/Long;)V", "launchMode", "Ljava/lang/Integer;", "getLaunchMode$annotations", "Landroidx/lifecycle/MutableLiveData;", "", "liveImageUrls", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;", "vm$delegate", "Lai/k;", "getVm", "()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;", "vm", "LSb/m1;", "imageSelector", "LSb/m1;", "mTitleScrollListenerContainerList$delegate", "getMTitleScrollListenerContainerList", "mTitleScrollListenerContainerList", "com/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$c", "onDragCallback", "Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$c;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "Lcom/apple/android/music/common/ActivityViewModel;", "activityVm", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class NewPlaylistFragment extends BaseActivityFragment implements InterfaceC21067J, DialogHostFragment.InterfaceC10660b {
    public static final int $stable = 8;
    private static final String TAG = "NewPlaylistFragment";
    private InterfaceC6096m1 imageSelector;
    private Integer launchMode;
    private MutableLiveData<String[]> liveImageUrls = new MutableLiveData<>();

    /* JADX INFO: renamed from: mTitleScrollListenerContainerList$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mTitleScrollListenerContainerList;
    private C10851c onDragCallback;
    private Long pid;
    private NewPlaylistPageController playlistPageController;
    private EpoxyRecyclerView recyclerView;

    /* JADX INFO: renamed from: vm$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k vm;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C10850b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39979a;

        static {
            int[] iArr = new int[EnumC11154h.values().length];
            try {
                iArr[EnumC11154h.GENERIC_ERROR_WITHOUT_RETRY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f39979a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10851c extends AbstractC18125f {
        public C10851c() {
            super(10);
        }

        @Override // de.AbstractC18125f
        /* JADX INFO: renamed from: X0 */
        public final boolean mo15504X0(AbstractC10469w abstractC10469w) {
            return NewPlaylistFragment.this.getVm().getSelectedItemIds().isEmpty();
        }

        @Override // de.AbstractC18125f
        /* JADX INFO: renamed from: Z0 */
        public final void mo15505Z0(int i10, int i11, View view, AbstractC10469w abstractC10469w) {
            Unit unit;
            NewPlaylistFragment newPlaylistFragment = NewPlaylistFragment.this;
            NewPlaylistPageController newPlaylistPageController = newPlaylistFragment.playlistPageController;
            if (newPlaylistPageController != null) {
                String unused = NewPlaylistFragment.TAG;
                InterfaceC2854a playlistSession = newPlaylistFragment.getVm().getPlaylistSession();
                if (playlistSession != null) {
                    playlistSession.moveItemToIdx(i10 - newPlaylistPageController.getRV_POSITION_ADJUSTMENT(), i11 - newPlaylistPageController.getRV_POSITION_ADJUSTMENT());
                    unit = Unit.f64582a;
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

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$savePlaylist$1", m24904f = "NewPlaylistFragment.kt", m24905l = {354, C13449BR.rootPaddingTop}, m24906m = "invokeSuspend")
    public static final class C10852d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public NewPlaylistFragment f39981a;

        /* JADX INFO: renamed from: b */
        public int f39982b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C4068O f39983c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ NewPlaylistFragment f39984d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10852d(C4068O c4068o, NewPlaylistFragment newPlaylistFragment, Continuation continuation) {
            super(2, continuation);
            this.f39983c = c4068o;
            this.f39984d = newPlaylistFragment;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C10852d(this.f39983c, this.f39984d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C10852d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x004a  */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0060, code lost:
        
            if (r7 == r0) goto L30;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            NewPlaylistFragment newPlaylistFragment;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f39982b;
            NewPlaylistFragment newPlaylistFragment2 = this.f39984d;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C4068O c4068o = this.f39983c;
                    if (c4068o.isActive()) {
                        newPlaylistFragment2.showLoader(true);
                        this.f39981a = newPlaylistFragment2;
                        this.f39982b = 1;
                        obj = c4068o.m6278O(this);
                        if (obj != enumC18475a) {
                            newPlaylistFragment = newPlaylistFragment2;
                            newPlaylistFragment.onPlaylistSaveFinished((C10516c) obj);
                            if (newPlaylistFragment2.isAdded()) {
                                newPlaylistFragment2.showLoader(false);
                            }
                        }
                    } else {
                        this.f39981a = newPlaylistFragment2;
                        this.f39982b = 2;
                        obj = c4068o.m6278O(this);
                    }
                    return enumC18475a;
                }
                if (i10 == 1) {
                    newPlaylistFragment = this.f39981a;
                    C8541r.m11034b(obj);
                    newPlaylistFragment.onPlaylistSaveFinished((C10516c) obj);
                    if (newPlaylistFragment2.isAdded()) {
                        newPlaylistFragment2.showLoader(false);
                    }
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    newPlaylistFragment2 = this.f39981a;
                    C8541r.m11034b(obj);
                    newPlaylistFragment2.onPlaylistSaveFinished((C10516c) obj);
                }
                return Unit.f64582a;
            } catch (Throwable th2) {
                if (newPlaylistFragment2.isAdded()) {
                    newPlaylistFragment2.showLoader(false);
                }
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$savePlaylist$result$1", m24904f = "NewPlaylistFragment.kt", m24905l = {347, C13449BR.querySummarizationText}, m24906m = "invokeSuspend")
    public static final class C10853e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C10516c>, Object> {

        /* JADX INFO: renamed from: a */
        public int f39985a;

        public C10853e(Continuation<? super C10853e> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NewPlaylistFragment.this.new C10853e(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C10516c> continuation) {
            return ((C10853e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f39985a;
            NewPlaylistFragment newPlaylistFragment = NewPlaylistFragment.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                String userPlaylistTitle = newPlaylistFragment.getVm().getUserPlaylistTitle();
                if (C1708A.m2860Q(userPlaylistTitle)) {
                    userPlaylistTitle = newPlaylistFragment.requireContext().getString(R.string.playlist_default_title);
                    C19981l.m26524f(userPlaylistTitle, "getString(...)");
                }
                String unused = NewPlaylistFragment.TAG;
                InterfaceC2854a playlistSession = newPlaylistFragment.getVm().getPlaylistSession();
                if (playlistSession != null) {
                    playlistSession.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_NAME, userPlaylistTitle);
                }
                InterfaceC2854a playlistSession2 = newPlaylistFragment.getVm().getPlaylistSession();
                if (playlistSession2 != null) {
                    playlistSession2.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_DESCRIPTION, newPlaylistFragment.getVm().getUserPlaylistDescription());
                }
                NewPlaylistPageController newPlaylistPageController = newPlaylistFragment.playlistPageController;
                if (newPlaylistPageController != null) {
                    this.f39985a = 1;
                    if (newPlaylistPageController.savePlaylistExpression(this) != enumC18475a) {
                    }
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            NewPlaylistViewModel vm = newPlaylistFragment.getVm();
            this.f39985a = 2;
            Object objSavePlaylistSession = vm.savePlaylistSession(this);
            return objSavePlaylistSession == enumC18475a ? enumC18475a : objSavePlaylistSession;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10854f extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C10854f() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return NewPlaylistFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10855g extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C10854f f39988a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10855g(C10854f c10854f) {
            super(0);
            this.f39988a = c10854f;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f39988a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10856h extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f39989a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10856h(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f39989a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f39989a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10857i extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f39990a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10857i(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f39990a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f39990a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10858j extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f39992b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10858j(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f39992b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f39992b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = NewPlaylistFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10859k extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C10859k() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return NewPlaylistFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10860l extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C10860l() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return NewPlaylistFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10861m extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C10861m() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = NewPlaylistFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public NewPlaylistFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C10855g(new C10854f()));
        this.vm = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(NewPlaylistViewModel.class), new C10856h(interfaceC8534kM11030a), new C10857i(interfaceC8534kM11030a), new C10858j(interfaceC8534kM11030a));
        this.mTitleScrollListenerContainerList = C8535l.m11031b(new C5765B(2));
        this.onDragCallback = new C10851c();
    }

    private final List<C18884a> getMTitleScrollListenerContainerList() {
        return (List) this.mTitleScrollListenerContainerList.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NewPlaylistViewModel getVm() {
        return (NewPlaylistViewModel) this.vm.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List mTitleScrollListenerContainerList_delegate$lambda$0() {
        return C10076o.m14392v(new C18884a(R.id.collection_page_header, R.id.collection_header_title, R.id.app_bar_layout));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActionItemClicked$lambda$15(NewPlaylistFragment newPlaylistFragment, DialogHostFragment.C10659a c10659a) {
        newPlaylistFragment.getVm().removeSelectedTrackPositions();
        newPlaylistFragment.getVm().getSelectedItemIds().clear();
        c10659a.f39587a.invoke();
        newPlaylistFragment.getVm().refreshData();
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$7(final NewPlaylistFragment newPlaylistFragment, final Pair pair) {
        final CollectionItemView collectionItemView;
        DialogHostViewModel dialogHostViewModelM15256d1;
        if (newPlaylistFragment.getVm().getUserPlaylistTitle().length() == 0) {
            ComponentCallbacksC9028o parentFragment = newPlaylistFragment.getParentFragment();
            DialogHostFragment dialogHostFragment = parentFragment instanceof DialogHostFragment ? (DialogHostFragment) parentFragment : null;
            if (dialogHostFragment != null && (dialogHostViewModelM15256d1 = dialogHostFragment.m15256d1()) != null) {
                dialogHostViewModelM15256d1.notifyPositiveOptionEnabled(false);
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
                EnumC11551N.INSTANCE.m15830w(delegatingCollectionItemView);
                delegatingCollectionItemView.getLiveImageUrls().observe(newPlaylistFragment.getViewLifecycleOwner(), new NewPlaylistFragment$sam$androidx_lifecycle_Observer$0(new InterfaceC21233l() { // from class: com.apple.android.music.collection.mediaapi.fragment.a0
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        return NewPlaylistFragment.onActivityCreated$lambda$7$lambda$4$lambda$3(collectionItemView, newPlaylistFragment, pair, (String[]) obj);
                    }
                }));
                delegatingCollectionItemView.notifyWithoutArtworkToken();
            }
        } else {
            InterfaceC2854a playlistSession = newPlaylistFragment.getVm().getPlaylistSession();
            if (playlistSession != null) {
                playlistSession.mo3698w(new CoverArtworkRecipe("0.1", (Integer) null, (ColorInfo) null, (String) null, 12, (C19976g) null));
            }
            InterfaceC2854a playlistSession2 = newPlaylistFragment.getVm().getPlaylistSession();
            String playlistProperty = playlistSession2 != null ? playlistSession2.getPlaylistProperty(InterfaceC2836f.a.PLAYLIST_ARTWORK_URL) : null;
            if (playlistProperty != null && playlistProperty.length() != 0) {
                NewPlaylistViewModel vm = newPlaylistFragment.getVm();
                InterfaceC2854a playlistSession3 = newPlaylistFragment.getVm().getPlaylistSession();
                vm.setPlaylistImageUrl(playlistSession3 != null ? playlistSession3.getPlaylistProperty(InterfaceC2836f.a.PLAYLIST_ARTWORK_URL) : null);
            }
            newPlaylistFragment.setControllerData((Set) pair.getSecond());
        }
        InterfaceC2854a playlistSession4 = newPlaylistFragment.getVm().getPlaylistSession();
        if (playlistSession4 != null) {
            InterfaceC15614a activityLevelAttributesReaderInterface = newPlaylistFragment.getActivityLevelAttributesReaderInterface();
            if (!playlistSession4.equals(activityLevelAttributesReaderInterface != null ? (InterfaceC2854a) activityLevelAttributesReaderInterface.getAttributeValue(32, InterfaceC2854a.class) : null)) {
                newPlaylistFragment.notifyActivityOfEvent(56, newPlaylistFragment.getVm().getPlaylistSession());
            }
        }
        return Unit.f64582a;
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
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$8(NewPlaylistFragment newPlaylistFragment, EnumC11154h it) {
        C19981l.m26525g(it, "it");
        if (newPlaylistFragment.getF39480e().isShown()) {
            newPlaylistFragment.getF39480e().m16160b();
        }
        if (C10850b.f39979a[it.ordinal()] == 1) {
            newPlaylistFragment.showResponseErrorPage(false);
        } else {
            it.toString();
            C0953M.m1666g(newPlaylistFragment).m6721f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1(NewPlaylistFragment newPlaylistFragment, Uri uri) {
        C19981l.m26525g(uri, "uri");
        newPlaylistFragment.setCroppedImage(uri);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPlaylistSaveFinished(C10516c saveResult) {
        if (saveResult == null) {
            return;
        }
        SVMediaError sVMediaError = saveResult.f38411a;
        SVMediaError.EnumC10513a enumC10513aCode = sVMediaError != null ? sVMediaError.code() : null;
        if (enumC10513aCode == null || enumC10513aCode == SVMediaError.EnumC10513a.NoError) {
            showUpdatedPlaylist();
        } else {
            enumC10513aCode.toString();
        }
    }

    private final Bundle openPlaylistBundle(Long id2) {
        Bundle bundle = new Bundle();
        bundle.putInt("intent_destination_id", R.id.action_playlist);
        bundle.putInt("launchMode", 1);
        C19981l.m26522d(id2);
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
        C9190x c9190xM1575g = C0911a.m1575g(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(C0911a.m1575g(this), C6890q.f23247a, null, new C10852d(C4101g.m6219a(c9190xM1575g, ExecutorC7857b.f26834b, null, new C10853e(null), 2), this, null), 2);
    }

    private final void setActionModeTitle(String title) {
        DialogHostViewModel dialogHostViewModelM15256d1;
        ComponentCallbacksC9028o parentFragment = getParentFragment();
        DialogHostFragment dialogHostFragment = parentFragment instanceof DialogHostFragment ? (DialogHostFragment) parentFragment : null;
        if (dialogHostFragment == null || (dialogHostViewModelM15256d1 = dialogHostFragment.m15256d1()) == null) {
            return;
        }
        dialogHostViewModelM15256d1.notifyActionModeTitle(title);
    }

    private final void setControllerData(Set<Integer> selected) {
        if (getF39480e().isShown()) {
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
        int iM13766n = C9447p.d.m13766n(3, 0);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(AbstractC21862f.class);
        new C10388F(playlistPageController, recyclerView, iM13766n, AbstractC21862f.class, arrayList).m14894a(this.onDragCallback);
    }

    private final void showUpdatedPlaylist() {
        InterfaceC15616c notifyActivityOfChanges = getNotifyActivityOfChanges();
        if (notifyActivityOfChanges != null) {
            notifyActivityOfChanges.postEvent(57, getPlaylistSession());
        }
        Integer num = this.launchMode;
        if (num == null || num.intValue() != 2) {
            C0953M.m1666g(this).m6722g(R.id.action_playlist_edit, true);
            notifyActivityOfEvent(82, null);
        } else {
            InterfaceC2854a playlistSession = getVm().getPlaylistSession();
            Bundle bundleOpenPlaylistBundle = openPlaylistBundle(playlistSession != null ? Long.valueOf(playlistSession.playlistPersistentID()) : null);
            C3671p.m5699p(C0953M.m1666g(this), bundleOpenPlaylistBundle.getInt("intent_destination_id", R.id.destination_none), bundleOpenPlaylistBundle, new C4355L(false, false, R.id.action_new_playlist, true, false, -1, -1, -1, -1), null, 8);
        }
    }

    private final void startActionModeForDeletingTracks() {
        startActionMode();
        if (getVm().getSelectedItemIds().isEmpty()) {
            stopActionMode();
            return;
        }
        String quantityString = getResources().getQuantityString(R.plurals.playlist_selected_song_feedback, getVm().getSelectedItemIds().size(), Integer.valueOf(getVm().getSelectedItemIds().size()));
        C19981l.m26524f(quantityString, "getQuantityString(...)");
        setActionModeTitle(quantityString);
    }

    private static final ActivityViewModel startAddMusicMode$lambda$9(InterfaceC8534k<? extends ActivityViewModel> interfaceC8534k) {
        return interfaceC8534k.getValue();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public boolean adapterAllowsExternalRefresh() {
        return false;
    }

    @Override // p792o7.InterfaceC21067J
    public boolean didUserChangePlaylistVisibility() {
        return getVm().getMIsUserInputOnVisibility();
    }

    @Override // p792o7.InterfaceC21067J
    public void editPlaylistSelectItem(int itemPos, boolean isSelected) {
        if (isSelected) {
            getVm().getSelectedItemIds().add(Integer.valueOf(itemPos));
        } else {
            getVm().getSelectedItemIds().remove(Integer.valueOf(itemPos));
        }
        getVm().refreshState();
        startActionModeForDeletingTracks();
    }

    @Override // p792o7.InterfaceC21067J
    public int getDecorViewHorizontalPadding() {
        Dialog dialog;
        Window window;
        View decorView;
        ComponentCallbacksC9028o parentFragment = getParentFragment();
        DialogFragment dialogFragment = parentFragment instanceof DialogFragment ? (DialogFragment) parentFragment : null;
        if (dialogFragment == null || (dialog = dialogFragment.getDialog()) == null || (window = dialog.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return 0;
        }
        return decorView.getPaddingEnd() + decorView.getPaddingStart();
    }

    @Override // com.apple.android.music.collection.fragment.DialogHostFragment.InterfaceC10660b
    public /* bridge */ /* synthetic */ Drawable getItemDrawable() {
        return null;
    }

    public final Long getPid() {
        return this.pid;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public RecyclerView getRecyclerView() {
        EpoxyRecyclerView epoxyRecyclerView = this.recyclerView;
        if (epoxyRecyclerView != null) {
            return epoxyRecyclerView;
        }
        C19981l.m26531m("recyclerView");
        throw null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public List<C18884a> getTitleScrollListenerViewBundles() {
        return getMTitleScrollListenerContainerList();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public boolean isAddMusicMode() {
        Bundle arguments;
        return super.isAddMusicMode() && (arguments = getArguments()) != null && DialogHostFragmentKt.m15260c(arguments);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public boolean isProcessEditPlEvents() {
        return true;
    }

    @Override // p792o7.InterfaceC21067J
    public InterfaceC9131C lifecycleOwner() {
        if (!isAdded()) {
            return null;
        }
        ActivityC9033t activity = getActivity();
        if ((activity == null || !activity.isFinishing()) && getView() != null) {
            return getViewLifecycleOwner();
        }
        return null;
    }

    @Override // com.apple.android.music.collection.fragment.DialogHostFragment.InterfaceC10660b
    public void onActionItemClicked(DialogHostFragment.C10659a mode) {
        C19981l.m26525g(mode, "mode");
        C10964c0.m15553a(this, getVm().getSelectedItemIds().size(), new C9558b(this, 3, mode));
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onActivityCreated(Bundle savedInstanceState) {
        Bundle arguments;
        super.onActivityCreated(savedInstanceState);
        showLoader(true);
        EpoxyRecyclerView epoxyRecyclerView = this.recyclerView;
        if (epoxyRecyclerView == null) {
            C19981l.m26531m("recyclerView");
            throw null;
        }
        setupDrag(epoxyRecyclerView, this.playlistPageController);
        EpoxyRecyclerView epoxyRecyclerView2 = this.recyclerView;
        if (epoxyRecyclerView2 == null) {
            C19981l.m26531m("recyclerView");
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
            getVm().setArgs(lValueOf, C3671p.m5694k(getContext()), getArguments(), playlist != null ? C0589e.m1173i(playlist) : null, j10);
            Bundle arguments5 = getArguments();
            if (C19981l.m26521c(arguments5 != null ? Boolean.valueOf(arguments5.getBoolean("intent_key_is_adding_multiple_items_to_playlist", false)) : null, Boolean.TRUE) && (arguments = getArguments()) != null) {
                arguments.remove("intent_key_add_item_to_playlist");
            }
        }
        getVm().getResult().observe(getViewLifecycleOwner(), new NewPlaylistFragment$sam$androidx_lifecycle_Observer$0(new C2996b0(this, 5)));
        getVm().getErrorLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K() { // from class: com.apple.android.music.collection.mediaapi.fragment.Z
            @Override // androidx.lifecycle.InterfaceC9141K
            public final void onChanged(Object obj) {
                NewPlaylistFragment.onActivityCreated$lambda$8(this.f40248a, (EnumC11154h) obj);
            }
        });
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a
    public boolean onBackPressed() {
        if (!getF39480e().isShown() && !super.onBackPressed()) {
            notifyActivityOfEvent(57, getVm().getPlaylistSession());
            Bundle arguments = getArguments();
            if (arguments == null || !DialogHostFragmentKt.m15260c(arguments)) {
                finish();
            }
        }
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.imageSelector = C6124q1.m8437a(this, "temp_playlist_image_upload.png", getString(R.string.edit_user_playlist_actionbartitle), new C1465n(this, 3), null, null, 24);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        Context contextRequireContext2 = requireContext();
        C19981l.m26524f(contextRequireContext2, "requireContext(...)");
        this.playlistPageController = new NewPlaylistPageController(contextRequireContext, this, new C10746b(contextRequireContext2, isAddMusicMode(), isDownloadedMusicMode(), Boolean.FALSE), getVm());
        AbstractC22649t4 abstractC22649t4 = (AbstractC22649t4) C8878g.m11715d(inflater, R.layout.fragment_edit_playlist, container, false, C8878g.f31039b);
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = abstractC22649t4.f75248Z;
        this.recyclerView = exclusiveViewPoolEpoxyRecyclerView;
        if (exclusiveViewPoolEpoxyRecyclerView == null) {
            C19981l.m26531m("recyclerView");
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
        View view = abstractC22649t4.f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        return view;
    }

    @Override // com.apple.android.music.collection.fragment.DialogHostFragment.InterfaceC10660b
    public void onDestroyActionMode() {
        if (!getVm().getSelectedItemIds().isEmpty()) {
            getVm().getSelectedItemIds().clear();
            getVm().refreshData();
        }
        stopActionMode();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onDestroyView() {
        getF39480e().m16160b();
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

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public boolean onOptionsItemSelected(MenuItem item) {
        C19981l.m26525g(item, "item");
        Object systemService = requireActivity().getSystemService("input_method");
        C19981l.m26523e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(requireView().getWindowToken(), 0);
        if (item.getItemId() != R.id.menu_item_positive_option) {
            if (item.getItemId() != 16908332 && item.getItemId() != R.id.home) {
                return super.onOptionsItemSelected(item);
            }
            Integer num = this.launchMode;
            if (num != null && num.intValue() == 2) {
                C0953M.m1666g(this).m6722g(R.id.action_new_playlist, false);
            }
            onBackPressed();
            return true;
        }
        dismissKeyboard();
        InterfaceC2854a playlistSession = getVm().getPlaylistSession();
        InterfaceC2854a playlistSession2 = getVm().getPlaylistSession();
        InterfaceC2854a.c cVarMo3700y = playlistSession2 != null ? playlistSession2.mo3700y() : null;
        Objects.toString(playlistSession);
        Objects.toString(cVarMo3700y);
        if (getVm().getPlaylistSession() != null) {
            InterfaceC2854a playlistSession3 = getVm().getPlaylistSession();
            if ((playlistSession3 != null ? playlistSession3.mo3700y() : null) != InterfaceC2854a.c.SAVING) {
                savePlaylist();
            }
        }
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onSVPlaylistSessionEvent(C10512f svPlaylistSessionEvent) {
        C19981l.m26525g(svPlaylistSessionEvent, "svPlaylistSessionEvent");
        C10512f.a aVar = C10512f.a.PROCESSING_COMPLETE;
        C10512f.a aVar2 = svPlaylistSessionEvent.f38408a;
        if (aVar2 != aVar && aVar2 != C10512f.a.ITEMS_PROCESSED) {
            super.onSVPlaylistSessionEvent(svPlaylistSessionEvent);
            return;
        }
        getVm().refreshData();
        if (aVar2 == aVar) {
            invalidateOptionsMenu();
        }
    }

    @Override // p792o7.InterfaceC21067J
    public void openKeyboardForTitle(View view) {
        C19981l.m26525g(view, "view");
        ComponentCallbacksC9028o parentFragment = getParentFragment();
        if (parentFragment instanceof DialogFragment) {
            Dialog dialog = ((DialogFragment) parentFragment).getDialog();
            if (!(view instanceof CustomEditText) || dialog == null || dialog.getWindow() == null) {
                return;
            }
            Window window = dialog.getWindow();
            C19981l.m26522d(window);
            C24900v c24900v = new C24900v(view);
            C24878W.a cVar = Build.VERSION.SDK_INT >= 35 ? new C24878W.c(window, c24900v) : new C24878W.a(window, c24900v);
            cVar.f84685b.f84733a.mo31051b();
            cVar.f84684a.show(0);
            view.requestFocus();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void refreshViews() {
        toString();
        getVm().refreshData();
    }

    public final void setCroppedImage(Uri uri) {
        C19981l.m26525g(uri, "uri");
        getVm().updatePlaylistWithCroppedImage(uri);
    }

    @Override // p792o7.InterfaceC21067J
    public void setOnCustomImageClick() {
        InterfaceC6096m1 interfaceC6096m1 = this.imageSelector;
        if (interfaceC6096m1 != null) {
            InterfaceC6096m1.m8431a(interfaceC6096m1, null, 3);
        }
    }

    public final void setPid(Long l) {
        this.pid = l;
    }

    @Override // p792o7.InterfaceC21067J
    public void setUserChangedPlaylistVisibility(boolean didUserChange) {
        getVm().setUserInputOnPlaylistVisibility(didUserChange);
    }

    public void startActionMode() {
        DialogHostViewModel dialogHostViewModelM15256d1;
        ComponentCallbacksC9028o parentFragment = getParentFragment();
        DialogHostFragment dialogHostFragment = parentFragment instanceof DialogHostFragment ? (DialogHostFragment) parentFragment : null;
        if (dialogHostFragment != null && (dialogHostViewModelM15256d1 = dialogHostFragment.m15256d1()) != null) {
            dialogHostViewModelM15256d1.notifyActionModeActive(true);
        }
        if (getVm().getSelectedItemIds().isEmpty()) {
            stopActionMode();
            return;
        }
        String quantityString = getResources().getQuantityString(R.plurals.playlist_selected_song_feedback, getVm().getSelectedItemIds().size(), Integer.valueOf(getVm().getSelectedItemIds().size()));
        C19981l.m26524f(quantityString, "getQuantityString(...)");
        setActionModeTitle(quantityString);
    }

    @Override // p792o7.InterfaceC21067J
    public void startAddMusicMode() {
        notifyActivityOfEvent(61);
        startAddMusicMode$lambda$9(C9009a0.m12306a(this, C19965G.f64588a.mo26494b(ActivityViewModel.class), new C10859k(), new C10860l(), new C10861m())).initializeSubsessionTrackCount();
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
        InterfaceC2854a playlistSession = getVm().getPlaylistSession();
        if (playlistSession != null) {
            bundle.putInt("intent_key_playlist_track_count", playlistSession.numOfItems());
        }
        C3671p.m5699p(C0953M.m1666g(this), R.id.action_add_music, bundle, null, null, 12);
    }

    public void stopActionMode() {
        DialogHostViewModel dialogHostViewModelM15256d1;
        ComponentCallbacksC9028o parentFragment = getParentFragment();
        DialogHostFragment dialogHostFragment = parentFragment instanceof DialogHostFragment ? (DialogHostFragment) parentFragment : null;
        if (dialogHostFragment == null || (dialogHostViewModelM15256d1 = dialogHostFragment.m15256d1()) == null) {
            return;
        }
        dialogHostViewModelM15256d1.notifyActionModeActive(false);
    }

    @Override // p792o7.InterfaceC21067J
    public void titleWasChanged(String title) {
        DialogHostViewModel dialogHostViewModelM15256d1;
        C19981l.m26525g(title, "title");
        boolean z10 = title.length() > 0;
        if (z10) {
            getVm().saveTitleToPlaylistSession(title);
        }
        ComponentCallbacksC9028o parentFragment = getParentFragment();
        DialogHostFragment dialogHostFragment = parentFragment instanceof DialogHostFragment ? (DialogHostFragment) parentFragment : null;
        if (dialogHostFragment == null || (dialogHostViewModelM15256d1 = dialogHostFragment.m15256d1()) == null) {
            return;
        }
        dialogHostViewModelM15256d1.notifyPositiveOptionEnabled(z10);
    }

    public void updatePlaylistArtwork() {
        InterfaceC6096m1 interfaceC6096m1 = this.imageSelector;
        if (interfaceC6096m1 != null) {
            InterfaceC6096m1.m8431a(interfaceC6096m1, requireContext().getResources().getString(R.string.select_playlist_image_dialog_title), 2);
        }
    }

    private static /* synthetic */ void getLaunchMode$annotations() {
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public C11507I0.b getCallback() {
        return this;
    }

    @Override // p881t8.InterfaceC23302c
    public /* bridge */ /* synthetic */ void onCollectionsDownloadedRefresh() {
    }

    @Override // p881t8.InterfaceC23302c
    public /* bridge */ /* synthetic */ void onDownloadEventData(C23301b c23301b, Object obj) {
    }
}
