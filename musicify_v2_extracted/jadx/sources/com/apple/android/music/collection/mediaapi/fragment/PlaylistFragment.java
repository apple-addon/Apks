package com.apple.android.music.collection.mediaapi.fragment;

import C3.C0993k;
import Ck.C1036v;
import K.C1523a0;
import Nj.C1699g;
import Nj.C1709l;
import Sa.C2130d;
import Sb.C2263p5;
import X8.C2736u;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.Window;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.InterfaceC2919q;
import androidx.paging.C2944q;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel;
import com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.activity.C3437c;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.common.views.C3557p;
import com.apple.android.music.common.views.C3558q;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.library.FastScroller;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction;
import com.apple.android.music.medialibrary.events.AddToLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromPlaylistSuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent;
import com.apple.android.music.medialibrary.events.UndoRemoveFromLibraryEvent;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.playback.player.fastplayback.FastPlaybackCache;
import com.apple.android.music.social.lightidentity.JoinSocialSessionModel;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.InterfaceC2824d;
import p033b9.C3095i;
import p338q8.AbstractC6131tb;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\f²\u0006\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u00058\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u00058\nX\u008a\u0084\u0002²\u0006\u0012\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010\u000b\u001a\u00020\n8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$b;", "<init>", "()V", "Lcom/apple/android/music/mediaapi/models/Playlist;", Relationship.PLAYLIST_RELATIONSHIP_KEY, "", "LBa/C$d;", "accumulator", "Lcom/apple/android/music/common/ActivityViewModel;", "activityVm", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaylistFragment extends BaseActivityFragment implements PlaylistPageController.InterfaceC3259b {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final a f38916g0 = new a(Integer.TYPE, "paddingTop");

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f38917H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public ObjectAnimator f38918L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f38919M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Nj.J0 f38920Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Nj.J0 f38921T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public Hh.i f38922U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final Handler f38923V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final p020ai.t f38924W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final m f38925X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final C3267b f38926Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final C3270c f38927Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f38928a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final C3273d f38929a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap<String, Object> f38930b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final C3276e f38931b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f38932c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final C2736u f38933c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AbstractC6131tb f38934d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final p020ai.t f38935d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ExclusiveViewPoolEpoxyRecyclerView f38936e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final E1 f38937e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public FastScroller f38938f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final L1 f38939f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PlaylistPageController f38940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f38941h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p020ai.t f38942j = p020ai.l.b(new O4.C(this, 1));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f38943k;
    public final androidx.lifecycle.d0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public p032b8.c f38944x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f38945y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Property<View, Integer> {
        @Override // android.util.Property
        public final Integer get(View view) {
            View view2 = view;
            kotlin.jvm.internal.l.g(view2, "view");
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, Integer num) {
            View view2 = view;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(view2, "view");
            view2.setPadding(view2.getPaddingLeft(), iIntValue, view2.getPaddingRight(), view2.getPaddingBottom());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f38946a;

        static {
            int[] iArr = new int[com.apple.android.music.collection.mediaapi.viewmodel.h.values().length];
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.h.EMPTY_PERSONALMIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_ML_NOT_READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_SHOW_UPSELL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.h.CONTAINER_REMOVED_FROM_LIB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.h.GENERIC_ERROR_WITH_RETRY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.h.COLLAB_JOIN_ERROR_MAX_USERS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.h.COLLAB_JOIN_ERROR_MAX_PENDING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.h.COLLAB_JOIN_ERROR_EXPIRED_INVITATION.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.h.COLLAB_JOIN_ERROR_UNAVAILABLE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.h.COLLAB_JOIN_ERROR_GENERIC.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.h.COLLAB_JOIN_ERROR_U13.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            f38946a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T, R> implements Dh.g {
        public d() {
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final Object mo3apply(Object obj) {
            com.apple.android.music.search.f.a searchQueryEvent = (com.apple.android.music.search.f.a) obj;
            kotlin.jvm.internal.l.g(searchQueryEvent, "searchQueryEvent");
            a aVar = PlaylistFragment.f38916g0;
            String str = searchQueryEvent.f48836a;
            String string = str != null ? Gj.A.k0(str).toString() : null;
            PlaylistFragment playlistFragment = PlaylistFragment.this;
            playlistFragment.f38923V.post(new Q1(string, 0, playlistFragment));
            return Kh.i.f11080a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends p297o7.B {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(PlaylistViewModel playlistViewModel, androidx.lifecycle.C c10, boolean z10, J9.a aVar, p032b8.c cVar) {
            super(playlistViewModel, c10, z10, aVar, cVar);
            kotlin.jvm.internal.l.d(c10);
        }

        @Override // p297o7.B, p297o7.A
        public final void e(MediaEntity item) {
            LibraryAttributes itemLibraryAttributes;
            Long persistentId;
            LibraryAttributes libraryAttributes;
            kotlin.jvm.internal.l.g(item, "item");
            a aVar = PlaylistFragment.f38916g0;
            PlaylistFragment playlistFragment = PlaylistFragment.this;
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 != null) {
                if (((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
                    PlaylistPageController playlistPageController = playlistFragment.f38940g;
                    if (playlistPageController == null) {
                        kotlin.jvm.internal.l.m("playlistPageController");
                        throw null;
                    }
                    Playlist playlist = playlistPageController.getPlaylist();
                    boolean z10 = false;
                    if (playlist != null && (libraryAttributes = playlist.getLibraryAttributes()) != null && libraryAttributes.getInMyLibrary()) {
                        z10 = true;
                    }
                    playlistFragment.B1().getData();
                    if (playlistFragment.B1().getData() == null || z10) {
                        return;
                    }
                    Playlist data = playlistFragment.B1().getData();
                    if (data != null) {
                        data.getTitle();
                    }
                    Playlist data2 = playlistFragment.B1().getData();
                    if (data2 != null) {
                        data2.getId();
                    }
                    Playlist data3 = playlistFragment.B1().getData();
                    if (data3 != null) {
                        data3.getPersistentId();
                    }
                    PlaylistPageController playlistPageController2 = playlistFragment.f38940g;
                    if (playlistPageController2 == null) {
                        kotlin.jvm.internal.l.m("playlistPageController");
                        throw null;
                    }
                    Playlist playlist2 = playlistPageController2.getPlaylist();
                    if (playlist2 == null || (itemLibraryAttributes = playlist2.getLibraryAttributes()) == null) {
                        PlaylistPageController playlistPageController3 = playlistFragment.f38940g;
                        if (playlistPageController3 == null) {
                            kotlin.jvm.internal.l.m("playlistPageController");
                            throw null;
                        }
                        Playlist playlist3 = playlistPageController3.getPlaylist();
                        itemLibraryAttributes = new ItemLibraryAttributes((playlist3 == null || (persistentId = playlist3.getPersistentId()) == null) ? 0L : persistentId.longValue());
                    }
                    itemLibraryAttributes.setInMyLibrary(true);
                    itemLibraryAttributes.setActionButtonState(itemLibraryAttributes.getIsDownloaded() ? 3 : 1);
                    PlaylistPageController playlistPageController4 = playlistFragment.f38940g;
                    if (playlistPageController4 == null) {
                        kotlin.jvm.internal.l.m("playlistPageController");
                        throw null;
                    }
                    Playlist playlist4 = playlistPageController4.getPlaylist();
                    if (playlist4 != null) {
                        playlist4.setLibraryAttributes(itemLibraryAttributes);
                    }
                    PlaylistPageController playlistPageController5 = playlistFragment.f38940g;
                    if (playlistPageController5 != null) {
                        playlistPageController5.requestModelBuild();
                    } else {
                        kotlin.jvm.internal.l.m("playlistPageController");
                        throw null;
                    }
                }
            }
        }

        @Override // p297o7.B, p297o7.A
        public final void m() {
            a aVar = PlaylistFragment.f38916g0;
            Bundle bundle = new Bundle();
            DialogHostFragmentKt.b(bundle);
            M9.p.p(E1.M.g(PlaylistFragment.this), R.id.downloading_fragment, bundle, null, null, 12);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$onCollabUpsell$1", f = "PlaylistFragment.kt", l = {2487, 2487}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38955a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f38956b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.f f38958d;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f38959a;

            static {
                int[] iArr = new int[com.apple.android.music.collection.mediaapi.viewmodel.f.values().length];
                try {
                    iArr[com.apple.android.music.collection.mediaapi.viewmodel.f.APPROVE_COLLAB_REQUEST.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[com.apple.android.music.collection.mediaapi.viewmodel.f.JOIN_UPSELL_OPENINVITATION.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[com.apple.android.music.collection.mediaapi.viewmodel.f.JOIN_UPSELL_CLOSEINVITATION.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[com.apple.android.music.collection.mediaapi.viewmodel.f.INVITATION_UPSELL.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f38959a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(com.apple.android.music.collection.mediaapi.viewmodel.f fVar, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f38958d = fVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            k kVar = PlaylistFragment.this.new k(this.f38958d, continuation);
            kVar.f38956b = obj;
            return kVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((k) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0056  */
        /* JADX WARN: Code duplicated, block: B:23:0x0058  */
        /* JADX WARN: Code duplicated, block: B:27:0x0072  */
        /* JADX WARN: Code duplicated, block: B:28:0x0077  */
        /* JADX WARN: Code duplicated, block: B:31:0x009f  */
        /* JADX WARN: Code duplicated, block: B:32:0x00a4  */
        /* JADX WARN: Code duplicated, block: B:40:0x00cd  */
        /* JADX WARN: Code duplicated, block: B:41:0x00d2  */
        /* JADX WARN: Code duplicated, block: B:44:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:45:0x00da  */
        /* JADX WARN: Code duplicated, block: B:48:0x00df  */
        /* JADX WARN: Code duplicated, block: B:49:0x00e4  */
        /* JADX WARN: Code duplicated, block: B:52:0x00f9  */
        /* JADX WARN: Code duplicated, block: B:73:0x0177  */
        /* JADX WARN: Code duplicated, block: B:74:0x0180  */
        /* JADX WARN: Code duplicated, block: B:77:0x0192  */
        /* JADX WARN: Code duplicated, block: B:79:0x0195  */
        /* JADX WARN: Code duplicated, block: B:81:0x01b7  */
        /* JADX WARN: Code duplicated, block: B:84:0x01e3  */
        /* JADX WARN: Code duplicated, block: B:89:0x0218  */
        /* JADX WARN: Code duplicated, block: B:93:0x01f1 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:95:0x01dd A[SYNTHETIC] */
        /* JADX WARN: Instruction removed from duplicated block: B:79:0x0195, please report this as an issue */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Nj.G g10;
            Nj.G g11;
            boolean z10;
            Bundle bundle;
            PlaylistFragment playlistFragment;
            Playlist data;
            DialogFragment approveCollabUpsellFragment;
            String title;
            com.apple.android.music.collection.mediaapi.viewmodel.f fVar;
            Playlist data2;
            String id2;
            Playlist data3;
            Playlist data4;
            LibraryAttributes libraryAttributes;
            PlaylistLibraryAttributes playlistLibraryAttributes;
            long nonCollaborativeTracksCount;
            int i10;
            Uri uri;
            Uri.Builder builderClearQuery;
            String string;
            Bundle arguments;
            Long persistentId;
            int i11 = 2;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i12 = this.f38955a;
            if (i12 == 0) {
                p020ai.r.b(obj);
                Nj.G g12 = (Nj.G) this.f38956b;
                this.f38956b = g12;
                this.f38955a = 1;
                Object objF = p202ja.T0.f(this);
                if (objF != aVar) {
                    g10 = g12;
                    obj = objF;
                }
                return aVar;
            }
            if (i12 == 1) {
                g10 = (Nj.G) this.f38956b;
                p020ai.r.b(obj);
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g11 = (Nj.G) this.f38956b;
                p020ai.r.b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                g10 = g11;
                g11 = g10;
                z10 = true;
            } else {
                z10 = false;
            }
            playlistFragment = PlaylistFragment.this;
            bundle = new Bundle(playlistFragment.getArguments());
            data = playlistFragment.B1().getData();
            approveCollabUpsellFragment = null;
            if (data != null) {
                title = data.getTitle();
            } else {
                title = null;
            }
            bundle.putString("titleOfPage", title);
            fVar = this.f38958d;
            bundle.putString("collab_upsell_type", fVar.name());
            bundle.putString("collab_url", playlistFragment.B1().getUrl());
            data2 = playlistFragment.B1().getData();
            if (data2 != null) {
                id2 = data2.getId();
            } else {
                id2 = null;
            }
            bundle.putString("adamId", id2);
            data3 = playlistFragment.B1().getData();
            if (data3 != null && (persistentId = data3.getPersistentId()) != null) {
                bundle.putLong("medialibrary_pid", persistentId.longValue());
            }
            data4 = playlistFragment.B1().getData();
            if (data4 != null) {
                libraryAttributes = data4.getLibraryAttributes();
            } else {
                libraryAttributes = null;
            }
            if (libraryAttributes instanceof PlaylistLibraryAttributes) {
                playlistLibraryAttributes = (PlaylistLibraryAttributes) libraryAttributes;
            } else {
                playlistLibraryAttributes = null;
            }
            if (playlistLibraryAttributes != null) {
                nonCollaborativeTracksCount = playlistLibraryAttributes.getNonCollaborativeTracksCount();
            } else {
                nonCollaborativeTracksCount = 0;
            }
            bundle.putLong("non_collabortive_track_count", nonCollaborativeTracksCount);
            bundle.putBoolean("social_profile_onboard", z10);
            i10 = a.f38959a[fVar.ordinal()];
            if (i10 != 1) {
                approveCollabUpsellFragment = new ApproveCollabUpsellFragment();
                approveCollabUpsellFragment.setArguments(bundle);
            } else if (i10 != 2 || i10 == 3) {
                approveCollabUpsellFragment = new JoinCollabUpsellFragment();
                approveCollabUpsellFragment.setArguments(bundle);
            } else {
                if (i10 != 4) {
                    throw new p020ai.n();
                }
                Playlist data5 = playlistFragment.B1().getData();
                LibraryAttributes libraryAttributes2 = data5 != null ? data5.getLibraryAttributes() : null;
                PlaylistLibraryAttributes playlistLibraryAttributes2 = libraryAttributes2 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes2 : null;
                long nonCollaborativeTracksCount2 = playlistLibraryAttributes2 != null ? playlistLibraryAttributes2.getNonCollaborativeTracksCount() : 0L;
                a aVar2 = PlaylistFragment.f38916g0;
                if (nonCollaborativeTracksCount2 > 0) {
                    C3368b.c cVar = new C3368b.c();
                    cVar.f40223a = playlistFragment.getString(R.string.collab_start_playlist_has_uploaded_title);
                    cVar.f40224b = playlistFragment.getString(R.string.collab_start_playlist_has_uploaded_message);
                    cVar.f40225c = p042bi.o.p(new C3368b.d(playlistFragment.getString(R.string.cancel), null), new C3368b.d(playlistFragment.getString(R.string.btn_continue), new D9.h(playlistFragment, i11)));
                    playlistFragment.showCommonDialog(cVar);
                } else {
                    approveCollabUpsellFragment = new StartCollabUpsellFragment();
                    approveCollabUpsellFragment.setArguments(bundle);
                }
            }
            a aVar3 = PlaylistFragment.f38916g0;
            Objects.toString(approveCollabUpsellFragment);
            Objects.toString(fVar);
            if (approveCollabUpsellFragment == null) {
                return Unit.f62964a;
            }
            Nj.H.f(g11);
            approveCollabUpsellFragment.show(playlistFragment.getParentFragmentManager(), "JoinSocialSessionFragment_collab_" + fVar);
            if (playlistFragment.B1().getUrl() != null) {
                C4153i c4153i = C4153i.f51285a;
                String url = playlistFragment.B1().getUrl();
                c4153i.getClass();
                uri = Uri.parse(url);
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                builderClearQuery = uri.buildUpon().clearQuery();
                kotlin.jvm.internal.l.d(queryParameterNames);
                for (String str : queryParameterNames) {
                    if (!kotlin.jvm.internal.l.c(str, CarrierLinkQueryParameters.ADAM_ID)) {
                        uri.getQueryParameter(str);
                        builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
                    }
                }
                string = builderClearQuery.build().toString();
                kotlin.jvm.internal.l.f(string, "toString(...)");
                a aVar4 = PlaylistFragment.f38916g0;
                playlistFragment.B1().setUrl(string);
                arguments = playlistFragment.getArguments();
                if (arguments != null) {
                    arguments.putString("url", string);
                }
            }
            androidx.fragment.app.G parentFragmentManager = playlistFragment.getParentFragmentManager();
            JoinSocialSessionModel.INSTANCE.getClass();
            parentFragmentManager.h0(JoinSocialSessionModel.KEY_UPSELL_API_RESULT, playlistFragment, new C2.e(playlistFragment, 4));
            return Unit.f62964a;
            if (!((Boolean) obj).booleanValue()) {
                this.f38956b = g10;
                this.f38955a = 2;
                obj = p202ja.T0.g(this);
                if (obj != aVar) {
                    g11 = g10;
                    if (((Boolean) obj).booleanValue()) {
                        g10 = g11;
                        g11 = g10;
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                return aVar;
            }
            g11 = g10;
            z10 = true;
            playlistFragment = PlaylistFragment.this;
            bundle = new Bundle(playlistFragment.getArguments());
            data = playlistFragment.B1().getData();
            approveCollabUpsellFragment = null;
            if (data != null) {
                title = data.getTitle();
            } else {
                title = null;
            }
            bundle.putString("titleOfPage", title);
            fVar = this.f38958d;
            bundle.putString("collab_upsell_type", fVar.name());
            bundle.putString("collab_url", playlistFragment.B1().getUrl());
            data2 = playlistFragment.B1().getData();
            if (data2 != null) {
                id2 = data2.getId();
            } else {
                id2 = null;
            }
            bundle.putString("adamId", id2);
            data3 = playlistFragment.B1().getData();
            if (data3 != null) {
                bundle.putLong("medialibrary_pid", persistentId.longValue());
            }
            data4 = playlistFragment.B1().getData();
            if (data4 != null) {
                libraryAttributes = data4.getLibraryAttributes();
            } else {
                libraryAttributes = null;
            }
            if (libraryAttributes instanceof PlaylistLibraryAttributes) {
                playlistLibraryAttributes = (PlaylistLibraryAttributes) libraryAttributes;
            } else {
                playlistLibraryAttributes = null;
            }
            if (playlistLibraryAttributes != null) {
                nonCollaborativeTracksCount = playlistLibraryAttributes.getNonCollaborativeTracksCount();
            } else {
                nonCollaborativeTracksCount = 0;
            }
            bundle.putLong("non_collabortive_track_count", nonCollaborativeTracksCount);
            bundle.putBoolean("social_profile_onboard", z10);
            i10 = a.f38959a[fVar.ordinal()];
            if (i10 != 1) {
                approveCollabUpsellFragment = new ApproveCollabUpsellFragment();
                approveCollabUpsellFragment.setArguments(bundle);
            } else if (i10 != 2) {
                approveCollabUpsellFragment = new JoinCollabUpsellFragment();
                approveCollabUpsellFragment.setArguments(bundle);
            } else {
                approveCollabUpsellFragment = new JoinCollabUpsellFragment();
                approveCollabUpsellFragment.setArguments(bundle);
            }
            a aVar5 = PlaylistFragment.f38916g0;
            Objects.toString(approveCollabUpsellFragment);
            Objects.toString(fVar);
            if (approveCollabUpsellFragment == null) {
                return Unit.f62964a;
            }
            Nj.H.f(g11);
            approveCollabUpsellFragment.show(playlistFragment.getParentFragmentManager(), "JoinSocialSessionFragment_collab_" + fVar);
            if (playlistFragment.B1().getUrl() != null) {
                C4153i c4153i2 = C4153i.f51285a;
                String url2 = playlistFragment.B1().getUrl();
                c4153i2.getClass();
                uri = Uri.parse(url2);
                Set<String> queryParameterNames2 = uri.getQueryParameterNames();
                builderClearQuery = uri.buildUpon().clearQuery();
                kotlin.jvm.internal.l.d(queryParameterNames2);
                while (r14.hasNext()) {
                    if (!kotlin.jvm.internal.l.c(str, CarrierLinkQueryParameters.ADAM_ID)) {
                        uri.getQueryParameter(str);
                        builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
                    }
                }
                string = builderClearQuery.build().toString();
                kotlin.jvm.internal.l.f(string, "toString(...)");
                a aVar6 = PlaylistFragment.f38916g0;
                playlistFragment.B1().setUrl(string);
                arguments = playlistFragment.getArguments();
                if (arguments != null) {
                    arguments.putString("url", string);
                }
            }
            androidx.fragment.app.G parentFragmentManager2 = playlistFragment.getParentFragmentManager();
            JoinSocialSessionModel.INSTANCE.getClass();
            parentFragmentManager2.h0(JoinSocialSessionModel.KEY_UPSELL_API_RESULT, playlistFragment, new C2.e(playlistFragment, 4));
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        public l() {
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p036bc.e.b(false, H0.i.c(-889680547, true, new T1(PlaylistFragment.this), interfaceC6988n2), interfaceC6988n2, 48, 1);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m implements b8.c.a {
        public m() {
        }

        @Override // b8.c.a
        public final void a(float f10) {
            a aVar = PlaylistFragment.f38916g0;
            PlaylistFragment.this.B1().updatePreviewPlayProgress(f10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public n() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return PlaylistFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ n f38963a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(n nVar) {
            super(0);
            this.f38963a = nVar;
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
            return (androidx.lifecycle.g0) this.f38963a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f38964a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(p020ai.k kVar) {
            super(0);
            this.f38964a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return ((androidx.lifecycle.g0) this.f38964a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class q extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f38965a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(p020ai.k kVar) {
            super(0);
            this.f38965a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f38965a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public r() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return PlaylistFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class s extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public s() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return PlaylistFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class t extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public t() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory = PlaylistFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [com.apple.android.music.collection.mediaapi.fragment.L1] */
    public PlaylistFragment() {
        K.k1 k1Var = new K.k1(this, 2);
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new o(new n()));
        this.l = androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(PlaylistViewModel.class), new p(kVarA), new q(kVarA), k1Var);
        this.f38923V = new Handler(Looper.getMainLooper());
        this.f38924W = p020ai.l.b(new C2130d(2));
        this.f38925X = new m();
        int i10 = 1;
        this.f38926Y = new C3267b(this, i10);
        this.f38927Z = new C3270c(this, i10);
        this.f38929a0 = new C3273d(this, i10);
        this.f38931b0 = new C3276e(this, i10);
        this.f38933c0 = new C2736u(this, 3);
        this.f38935d0 = p020ai.l.b(new Ck.v0(7));
        this.f38937e0 = new E1(this, 0);
        this.f38939f0 = new androidx.lifecycle.K() { // from class: com.apple.android.music.collection.mediaapi.fragment.L1
            @Override // androidx.lifecycle.K
            public final void onChanged(Object obj) {
                com.apple.android.music.collection.mediaapi.viewmodel.f it = (com.apple.android.music.collection.mediaapi.viewmodel.f) obj;
                PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                kotlin.jvm.internal.l.g(it, "it");
                it.toString();
                this.f38778a.H1(it);
            }
        };
    }

    public static void N1(AppBarLayout appBarLayout, boolean z10) {
        if (appBarLayout.getVisibility() == 0) {
            ViewGroup.LayoutParams layoutParams = appBarLayout.getLayoutParams();
            CoordinatorLayout.f fVar = layoutParams instanceof CoordinatorLayout.f ? (CoordinatorLayout.f) layoutParams : null;
            CoordinatorLayout.c cVar = fVar != null ? fVar.f30459a : null;
            ScrollConfigurableAppBarLayoutBehavior scrollConfigurableAppBarLayoutBehavior = cVar instanceof ScrollConfigurableAppBarLayoutBehavior ? (ScrollConfigurableAppBarLayoutBehavior) cVar : null;
            if (scrollConfigurableAppBarLayoutBehavior != null) {
                scrollConfigurableAppBarLayoutBehavior.f38998L = z10;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:169:0x029c  */
    /* JADX WARN: Code duplicated, block: B:194:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:95:0x017f  */
    public static void r1(final PlaylistFragment playlistFragment, MediaApiResponse response) {
        boolean z10;
        boolean z11;
        Map<String, Relationship> views;
        Relationship relationship;
        Meta meta;
        Boolean hasPendingCollaborators;
        Map<String, Relationship> relationships;
        Relationship relationship2;
        Attributes attributes;
        final int iIntValue;
        Integer numValueOf;
        Long persistentId;
        Map<String, Relationship> relationships2;
        Relationship relationship3;
        kotlin.jvm.internal.l.g(response, "response");
        MediaEntity[] data = response.getData();
        response.getFromCache();
        if (data != null) {
            int length = data.length;
        }
        if (data == null || data.length == 0) {
            if (playlistFragment.getF38316e().isShown()) {
                playlistFragment.getF38316e().b();
            }
            if (UtilsKt.b(playlistFragment.B1().getUrl()) && playlistFragment.B1().isPersonalMixError(response.getSources())) {
                playlistFragment.B1().getErrorLiveData().postValue(new com.apple.android.music.collection.mediaapi.viewmodel.i(com.apple.android.music.collection.mediaapi.viewmodel.h.EMPTY_PERSONALMIX));
                new Playlist();
                return;
            } else {
                if (playlistFragment.f38943k) {
                    C0993k.e();
                    return;
                }
                playlistFragment.B1().setForceCacheReload(true);
                playlistFragment.B1().getErrorLiveData().postValue(new com.apple.android.music.collection.mediaapi.viewmodel.i(com.apple.android.music.collection.mediaapi.viewmodel.h.GENERIC_ERROR_WITH_RETRY));
                Unit unit = Unit.f62964a;
                return;
            }
        }
        PlaylistViewModel playlistViewModelB1 = playlistFragment.B1();
        boolean zBooleanValue = false;
        MediaEntity mediaEntity = data[0];
        kotlin.jvm.internal.l.e(mediaEntity, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
        playlistViewModelB1.setData((Playlist) mediaEntity);
        PlaylistPageController playlistPageController = playlistFragment.f38940g;
        if (playlistPageController == null) {
            kotlin.jvm.internal.l.m("playlistPageController");
            throw null;
        }
        if (playlistPageController.getPlaylist() == null) {
            z10 = false;
        } else {
            PlaylistPageController playlistPageController2 = playlistFragment.f38940g;
            if (playlistPageController2 == null) {
                kotlin.jvm.internal.l.m("playlistPageController");
                throw null;
            }
            if (kotlin.jvm.internal.l.c(playlistPageController2.getPlaylist(), playlistFragment.B1().getData())) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        PlaylistViewModel playlistViewModelB2 = playlistFragment.B1();
        Playlist data2 = playlistFragment.B1().getData();
        playlistViewModelB2.setIdsToIndex((data2 == null || (relationships2 = data2.getRelationships()) == null || (relationship3 = relationships2.get("tracks")) == null) ? null : relationship3.getIdsToIndex());
        PlaylistPageController playlistPageController3 = playlistFragment.f38940g;
        if (playlistPageController3 == null) {
            kotlin.jvm.internal.l.m("playlistPageController");
            throw null;
        }
        playlistPageController3.setPlaylist(playlistFragment.B1().getData());
        PlaylistPageController playlistPageController4 = playlistFragment.f38940g;
        if (playlistPageController4 == null) {
            kotlin.jvm.internal.l.m("playlistPageController");
            throw null;
        }
        playlistPageController4.setPageData(response);
        Bundle arguments = playlistFragment.getArguments();
        if (arguments != null) {
            Playlist data3 = playlistFragment.B1().getData();
            arguments.putLong("medialibrary_pid", (data3 == null || (persistentId = data3.getPersistentId()) == null) ? 0L : persistentId.longValue());
        }
        PlaylistPageController playlistPageController5 = playlistFragment.f38940g;
        if (playlistPageController5 == null) {
            kotlin.jvm.internal.l.m("playlistPageController");
            throw null;
        }
        Playlist playlist = playlistPageController5.getPlaylist();
        LibraryAttributes libraryAttributes = playlist != null ? playlist.getLibraryAttributes() : null;
        PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
        String cloudVersionHash = playlistLibraryAttributes != null ? playlistLibraryAttributes.getCloudVersionHash() : null;
        Bundle arguments2 = playlistFragment.getArguments();
        if (arguments2 != null) {
            if (cloudVersionHash == null) {
                cloudVersionHash = "";
            }
            arguments2.putString("cloudVersionHash", cloudVersionHash);
        }
        PageRenderEvent pageRenderEvent = playlistFragment.metricsPageRenderEvent;
        if (pageRenderEvent != null) {
            Boolean fromCache = response.getFromCache();
            pageRenderEvent.setPrimaryDataResponseCached(fromCache != null ? fromCache.booleanValue() : false);
        }
        PageRenderEvent pageRenderEvent2 = playlistFragment.metricsPageRenderEvent;
        if (pageRenderEvent2 != null) {
            pageRenderEvent2.setPrimaryDataParseEndTime(System.currentTimeMillis());
        }
        Playlist data4 = playlistFragment.B1().getData();
        playlistFragment.B1().isDownloadingCollection(data4);
        Boolean boolValueOf = playlistFragment.f38943k ? Boolean.valueOf(playlistFragment.f38945y) : null;
        p258m7.f fVarZ1 = playlistFragment.f38943k ? playlistFragment.z1() : null;
        if (data4 != null) {
            PlaylistPageController playlistPageController6 = playlistFragment.f38940g;
            if (playlistPageController6 == null) {
                kotlin.jvm.internal.l.m("playlistPageController");
                throw null;
            }
            playlistFragment.f38945y = playlistPageController6.getPlaylistPresenter().o(data4);
            PlaylistPageController playlistPageController7 = playlistFragment.f38940g;
            if (playlistPageController7 == null) {
                kotlin.jvm.internal.l.m("playlistPageController");
                throw null;
            }
            playlistFragment.B1().updateColorScheme(playlistPageController7.getPlaylistPresenter().a(data4, playlistFragment.f38945y));
            playlistFragment.v1(playlistFragment.z1(), playlistFragment.f38943k);
        }
        boolean zC = kotlin.jvm.internal.l.c(boolValueOf, Boolean.valueOf(playlistFragment.f38945y));
        if (fVarZ1 == null) {
            z11 = true;
        } else if (fVarZ1.f65116a != playlistFragment.z1().f65116a) {
            z11 = true;
        } else if (fVarZ1.f65118c == playlistFragment.z1().f65118c) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!zC) {
            boolean z12 = playlistFragment.f38945y;
            AbstractC6131tb abstractC6131tb = playlistFragment.f38934d;
            if (abstractC6131tb == null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            abstractC6131tb.o0(z12);
            if (z12) {
                ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = playlistFragment.f38936e;
                if (exclusiveViewPoolEpoxyRecyclerView == null) {
                    kotlin.jvm.internal.l.m("recyclerView");
                    throw null;
                }
                androidx.lifecycle.C viewLifecycleOwner = playlistFragment.getViewLifecycleOwner();
                kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.c(exclusiveViewPoolEpoxyRecyclerView, viewLifecycleOwner, playlistFragment.getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), false, 24);
                AbstractC6131tb abstractC6131tb2 = playlistFragment.f38934d;
                if (abstractC6131tb2 == null) {
                    kotlin.jvm.internal.l.m("mBinding");
                    throw null;
                }
                abstractC6131tb2.f73566b0.setVisibility(8);
                AbstractC6131tb abstractC6131tb3 = playlistFragment.f38934d;
                if (abstractC6131tb3 == null) {
                    kotlin.jvm.internal.l.m("mBinding");
                    throw null;
                }
                abstractC6131tb3.f73566b0.setAlpha(1.0f);
                ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView2 = playlistFragment.f38936e;
                if (exclusiveViewPoolEpoxyRecyclerView2 == null) {
                    kotlin.jvm.internal.l.m("recyclerView");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams = exclusiveViewPoolEpoxyRecyclerView2.getLayoutParams();
                CoordinatorLayout.f fVar = layoutParams instanceof CoordinatorLayout.f ? (CoordinatorLayout.f) layoutParams : null;
                if (fVar != null) {
                    fVar.b(null);
                }
                AbstractC6131tb abstractC6131tb4 = playlistFragment.f38934d;
                if (abstractC6131tb4 == null) {
                    kotlin.jvm.internal.l.m("mBinding");
                    throw null;
                }
                abstractC6131tb4.p0(0);
                AbstractC6131tb abstractC6131tb5 = playlistFragment.f38934d;
                if (abstractC6131tb5 == null) {
                    kotlin.jvm.internal.l.m("mBinding");
                    throw null;
                }
                ConstraintLayout collectionSearchViewContent = abstractC6131tb5.f73573i0.f70977X;
                kotlin.jvm.internal.l.f(collectionSearchViewContent, "collectionSearchViewContent");
                if (!collectionSearchViewContent.isLaidOut() || collectionSearchViewContent.isLayoutRequested()) {
                    collectionSearchViewContent.addOnLayoutChangeListener(new W1());
                } else {
                    collectionSearchViewContent.getHeight();
                    collectionSearchViewContent.setTag(R.id.original_height, Integer.valueOf(collectionSearchViewContent.getHeight()));
                }
                playlistFragment.w1(playlistFragment.z1());
            } else if (!playlistFragment.isAddMusicMode()) {
                if (playlistFragment.getActivity() != null) {
                    ActivityC2871t activity = playlistFragment.getActivity();
                    TopNavigationActivity topNavigationActivity = activity instanceof TopNavigationActivity ? (TopNavigationActivity) activity : null;
                    if (topNavigationActivity == null) {
                        iIntValue = 0;
                    } else {
                        View viewFindViewById = topNavigationActivity.findViewById(R.id.activity_offline_feedback);
                        if (viewFindViewById == null || viewFindViewById.getVisibility() != 0) {
                            View viewFindViewById2 = topNavigationActivity.findViewById(R.id.activity_addmusic_feedback);
                            if (viewFindViewById2 == null || viewFindViewById2.getVisibility() != 0) {
                                numValueOf = 0;
                            } else {
                                View viewFindViewById3 = topNavigationActivity.findViewById(R.id.activity_addmusic_feedback);
                                if (viewFindViewById3 != null) {
                                    int height = viewFindViewById3.getHeight();
                                    ViewGroup.LayoutParams layoutParams2 = viewFindViewById3.getLayoutParams();
                                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                                    int i10 = height + (marginLayoutParams != null ? marginLayoutParams.topMargin : 0);
                                    ViewGroup.LayoutParams layoutParams3 = viewFindViewById3.getLayoutParams();
                                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                                    numValueOf = Integer.valueOf(i10 + (marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0));
                                } else {
                                    numValueOf = null;
                                }
                            }
                        } else {
                            View viewFindViewById4 = topNavigationActivity.findViewById(R.id.activity_offline_feedback);
                            if (viewFindViewById4 != null) {
                                int height2 = viewFindViewById4.getHeight();
                                ViewGroup.LayoutParams layoutParams4 = viewFindViewById4.getLayoutParams();
                                ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
                                int i11 = height2 + (marginLayoutParams3 != null ? marginLayoutParams3.topMargin : 0);
                                ViewGroup.LayoutParams layoutParams5 = viewFindViewById4.getLayoutParams();
                                ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
                                numValueOf = Integer.valueOf(i11 + (marginLayoutParams4 != null ? marginLayoutParams4.bottomMargin : 0));
                            } else {
                                numValueOf = null;
                            }
                        }
                        if (numValueOf != null) {
                            iIntValue = numValueOf.intValue();
                        } else {
                            iIntValue = 0;
                        }
                    }
                    Integer value = playlistFragment.getMainViewModel().getLiveStatusBarHeight().getValue();
                    if (value != null) {
                        int iIntValue2 = value.intValue();
                        AbstractC6131tb abstractC6131tb6 = playlistFragment.f38934d;
                        if (abstractC6131tb6 == null) {
                            kotlin.jvm.internal.l.m("mBinding");
                            throw null;
                        }
                        abstractC6131tb6.p0(com.apple.android.music.utils.f1.d(playlistFragment.getContext()) + iIntValue2 + iIntValue);
                        com.apple.android.music.utils.f1.d(playlistFragment.getContext());
                        if (playlistFragment.f38934d == null) {
                            kotlin.jvm.internal.l.m("mBinding");
                            throw null;
                        }
                    } else {
                        playlistFragment.getMainViewModel().getLiveStatusBarHeight().observe(playlistFragment.getViewLifecycleOwner(), new androidx.lifecycle.K<Integer>() { // from class: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$setUberHeaderStyle$3$1
                            @Override // androidx.lifecycle.K
                            public /* bridge */ /* synthetic */ void onChanged(Integer num) {
                                onChanged(num.intValue());
                            }

                            public void onChanged(int value2) {
                                if (value2 <= 0) {
                                    PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                                    return;
                                }
                                PlaylistFragment playlistFragment2 = this.$this_run;
                                PlaylistFragment.a aVar2 = PlaylistFragment.f38916g0;
                                playlistFragment2.getMainViewModel().getLiveStatusBarHeight().removeObserver(this);
                                PlaylistFragment playlistFragment3 = this.$this_run;
                                AbstractC6131tb abstractC6131tb7 = playlistFragment3.f38934d;
                                if (abstractC6131tb7 == null) {
                                    kotlin.jvm.internal.l.m("mBinding");
                                    throw null;
                                }
                                abstractC6131tb7.p0(com.apple.android.music.utils.f1.d(playlistFragment3.getContext()) + value2 + iIntValue);
                                com.apple.android.music.utils.f1.d(this.$this_run.getContext());
                                if (this.$this_run.f38934d != null) {
                                    return;
                                }
                                kotlin.jvm.internal.l.m("mBinding");
                                throw null;
                            }
                        });
                    }
                    ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView3 = playlistFragment.f38936e;
                    if (exclusiveViewPoolEpoxyRecyclerView3 == null) {
                        kotlin.jvm.internal.l.m("recyclerView");
                        throw null;
                    }
                    androidx.lifecycle.C viewLifecycleOwner2 = playlistFragment.getViewLifecycleOwner();
                    kotlin.jvm.internal.l.f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
                    com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.c(exclusiveViewPoolEpoxyRecyclerView3, viewLifecycleOwner2, playlistFragment.getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), false, 24);
                    playlistFragment.w1(playlistFragment.z1());
                }
                AbstractC6131tb abstractC6131tb7 = playlistFragment.f38934d;
                if (abstractC6131tb7 == null) {
                    kotlin.jvm.internal.l.m("mBinding");
                    throw null;
                }
                abstractC6131tb7.f73566b0.setVisibility(0);
                AbstractC6131tb abstractC6131tb8 = playlistFragment.f38934d;
                if (abstractC6131tb8 == null) {
                    kotlin.jvm.internal.l.m("mBinding");
                    throw null;
                }
                abstractC6131tb8.f73566b0.setAlpha(1.0f);
                ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView4 = playlistFragment.f38936e;
                if (exclusiveViewPoolEpoxyRecyclerView4 == null) {
                    kotlin.jvm.internal.l.m("recyclerView");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams6 = exclusiveViewPoolEpoxyRecyclerView4.getLayoutParams();
                CoordinatorLayout.f fVar2 = layoutParams6 instanceof CoordinatorLayout.f ? (CoordinatorLayout.f) layoutParams6 : null;
                if (fVar2 != null) {
                    fVar2.b(new AppBarLayout.ScrollingViewBehavior());
                }
            }
        }
        if (!playlistFragment.f38943k) {
            if (data4 != null) {
                FastPlaybackCache fastPlaybackCache = W9.b.f24827a;
                androidx.lifecycle.C viewLifecycleOwner3 = playlistFragment.getViewLifecycleOwner();
                kotlin.jvm.internal.l.f(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
                W9.b.b(E.a.g(viewLifecycleOwner3), data4);
            }
            playlistFragment.f38928a = data4 != null ? data4.getId() : null;
            PageRenderEvent pageRenderEvent3 = playlistFragment.metricsPageRenderEvent;
            if (pageRenderEvent3 != null) {
                pageRenderEvent3.updatePageId(data4 != null ? data4.getId() : null);
            }
            String name = (data4 == null || (attributes = data4.getAttributes()) == null) ? null : attributes.getName();
            HashMap<String, Object> mapB = name != null ? J3.B.b(GetTracksResponseConstants.RESPONSE_KEY_CONTENT, name) : null;
            playlistFragment.f38930b = mapB;
            PageRenderEvent pageRenderEvent4 = playlistFragment.metricsPageRenderEvent;
            if (pageRenderEvent4 != null) {
                pageRenderEvent4.updatePageDetails(mapB);
            }
            PageRenderEvent pageRenderEvent5 = playlistFragment.metricsPageRenderEvent;
            if (pageRenderEvent5 != null) {
                pageRenderEvent5.updatePage("Playlist_" + (data4 != null ? data4.getId() : null));
            }
            com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
            com.apple.android.music.metrics.c.i(playlistFragment, null);
            PlaylistPageController playlistPageController8 = playlistFragment.f38940g;
            if (playlistPageController8 == null) {
                kotlin.jvm.internal.l.m("playlistPageController");
                throw null;
            }
            playlistPageController8.requestModelBuild();
            if (playlistFragment.E1()) {
                FastScroller fastScroller = playlistFragment.f38938f;
                if (fastScroller == null) {
                    kotlin.jvm.internal.l.m("fastScroller");
                    throw null;
                }
                if (fastScroller.getScrollListener() != null) {
                    ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView5 = playlistFragment.f38936e;
                    if (exclusiveViewPoolEpoxyRecyclerView5 == null) {
                        kotlin.jvm.internal.l.m("recyclerView");
                        throw null;
                    }
                    FastScroller fastScroller2 = playlistFragment.f38938f;
                    if (fastScroller2 == null) {
                        kotlin.jvm.internal.l.m("fastScroller");
                        throw null;
                    }
                    FastScroller.d scrollListener = fastScroller2.getScrollListener();
                    kotlin.jvm.internal.l.d(scrollListener);
                    exclusiveViewPoolEpoxyRecyclerView5.j(scrollListener);
                }
            }
            if ((data4 != null ? data4.getId() : null) == null || playlistFragment.B1().getData() == null) {
                playlistFragment.initLoadContent();
            } else {
                if (data4.getLibraryAttributes() != null && (data4.getLibraryAttributes() instanceof PlaylistLibraryAttributes)) {
                    playlistFragment.B1().observeUserPlaylistUpdate();
                }
                LibraryAttributes libraryAttributes2 = data4.getLibraryAttributes();
                if (libraryAttributes2 != null && libraryAttributes2.getIsSubscribed()) {
                    playlistFragment.B1().updatePlaylistIfNeeded();
                }
                if (playlistFragment.B1().needSuggestedSongsPicker()) {
                    playlistFragment.B1().getUserPlaylistSuggestions(false, false);
                    playlistFragment.B1().getSuggestedTracksResult().observe(playlistFragment.getViewLifecycleOwner(), playlistFragment.f38929a0);
                }
            }
            PageRenderEvent pageRenderEvent6 = playlistFragment.metricsPageRenderEvent;
            if (pageRenderEvent6 != null) {
                pageRenderEvent6.setPrimaryDataParseEndTime(System.currentTimeMillis());
            }
            playlistFragment.f38943k = true;
            if (playlistFragment.getF38316e().isShown()) {
                playlistFragment.getF38316e().b();
            }
            playlistFragment.invalidateOptionsMenu();
        } else if (playlistFragment.B1().getForceCacheReload()) {
            PlaylistPageController playlistPageController9 = playlistFragment.f38940g;
            if (playlistPageController9 == null) {
                kotlin.jvm.internal.l.m("playlistPageController");
                throw null;
            }
            playlistPageController9.requestModelBuild();
            playlistFragment.B1().setForceCacheReload(false);
            playlistFragment.B1().invalidateOptionsMenu();
        } else if (z10 || !zC) {
            PlaylistPageController playlistPageController10 = playlistFragment.f38940g;
            if (playlistPageController10 == null) {
                kotlin.jvm.internal.l.m("playlistPageController");
                throw null;
            }
            playlistPageController10.requestModelBuild();
        } else if (z11) {
            playlistFragment.z1();
            PlaylistPageController playlistPageController11 = playlistFragment.f38940g;
            if (playlistPageController11 == null) {
                kotlin.jvm.internal.l.m("playlistPageController");
                throw null;
            }
            playlistPageController11.requestForcedModelBuild();
        }
        PlaylistViewModel playlistViewModelB3 = playlistFragment.B1();
        Playlist data5 = playlistFragment.B1().getData();
        playlistViewModelB3.setIdsToIndex((data5 == null || (relationships = data5.getRelationships()) == null || (relationship2 = relationships.get("tracks")) == null) ? null : relationship2.getIdsToIndex());
        Playlist data6 = playlistFragment.B1().getData();
        if (data6 != null && (views = data6.getViews()) != null && (relationship = views.get("collaborators")) != null && (meta = relationship.getMeta()) != null && (hasPendingCollaborators = meta.getHasPendingCollaborators()) != null) {
            zBooleanValue = hasPendingCollaborators.booleanValue();
        }
        if (playlistFragment.B1().getHasPendingInvitees() != zBooleanValue) {
            playlistFragment.B1().setHasPendingInvitees(zBooleanValue);
            playlistFragment.invalidateOptionsMenu();
        }
        playlistFragment.B1().onPageDataSourceInitiated();
        Unit unit2 = Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0073  */
    public static Unit s1(PlaylistFragment playlistFragment, androidx.paging.T t9) {
        int i10;
        Window window;
        Window window2;
        PageRenderEvent pageRenderEvent = playlistFragment.metricsPageRenderEvent;
        if (pageRenderEvent != null) {
            pageRenderEvent.setPrimaryDataParseStartTime(System.currentTimeMillis());
        }
        if (playlistFragment.getF38316e().isShown()) {
            playlistFragment.getF38316e().b();
        }
        if (t9 != null && !(t9 instanceof C2944q)) {
            ActivityC2871t activity = playlistFragment.getActivity();
            View decorView = (activity == null || (window2 = activity.getWindow()) == null) ? null : window2.getDecorView();
            if (decorView != null) {
                WeakHashMap<View, p468x2.Q> weakHashMap = p468x2.E.f82782a;
                p468x2.V vA = x2.E.e.a(decorView);
                if (vA != null) {
                    vA.f82818a.q(8);
                }
            }
            PlaylistPageController playlistPageController = playlistFragment.f38940g;
            if (playlistPageController == null) {
                kotlin.jvm.internal.l.m("playlistPageController");
                throw null;
            }
            ActivityC2871t activity2 = playlistFragment.getActivity();
            View decorView2 = (activity2 == null || (window = activity2.getWindow()) == null) ? null : window.getDecorView();
            if (decorView2 != null) {
                WeakHashMap<View, p468x2.Q> weakHashMap2 = p468x2.E.f82782a;
                p468x2.V vA2 = x2.E.e.a(decorView2);
                if (vA2 == null) {
                    i10 = 0;
                } else {
                    i10 = vA2.f82818a.g(8).f65673d;
                }
            } else {
                i10 = 0;
            }
            playlistPageController.setSoftKeyboardVisibleHeight(i10);
            PlaylistPageController playlistPageController2 = playlistFragment.f38940g;
            if (playlistPageController2 == null) {
                kotlin.jvm.internal.l.m("playlistPageController");
                throw null;
            }
            playlistPageController2.submitList(t9);
        }
        return Unit.f62964a;
    }

    public static p184ic.a t1(PlaylistFragment playlistFragment) {
        return new p184ic.a(playlistFragment.getActivity(), playlistFragment.metricsPageRenderEvent);
    }

    public final p338q8.R1 A1() {
        if (B1().getData() == null) {
            return null;
        }
        PlaylistPageController playlistPageController = this.f38940g;
        if (playlistPageController == null) {
            kotlin.jvm.internal.l.m("playlistPageController");
            throw null;
        }
        com.apple.android.music.collection.mediaapi.controller.b playlistPresenter = playlistPageController.getPlaylistPresenter();
        Playlist data = B1().getData();
        kotlin.jvm.internal.l.d(data);
        if (playlistPresenter.o(data)) {
            AbstractC6131tb abstractC6131tb = this.f38934d;
            if (abstractC6131tb != null) {
                return abstractC6131tb.f73573i0;
            }
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        AbstractC6131tb abstractC6131tb2 = this.f38934d;
        if (abstractC6131tb2 != null) {
            return abstractC6131tb2.f73569e0;
        }
        kotlin.jvm.internal.l.m("mBinding");
        throw null;
    }

    public final PlaylistViewModel B1() {
        return (PlaylistViewModel) this.l.getValue();
    }

    public final void C1() {
        Boolean bool;
        View view = this.f38932c;
        if (view == null) {
            kotlin.jvm.internal.l.m("collaborationToolbarTooltipViewLayout");
            throw null;
        }
        view.setVisibility(8);
        synchronized (p202ja.T0.f60558a) {
            bool = Boolean.TRUE;
            p202ja.T0.f60574r = bool;
            Unit unit = Unit.f62964a;
        }
        p202ja.T0.e().h(p202ja.T0.f60562e, bool);
    }

    public final void D1(p338q8.R1 r10) throws Throwable {
        Hh.i iVar;
        r10.f70978Y.setVisibility(8);
        CustomSearchView customSearchView = r10.f70981b0;
        int i10 = 0;
        customSearchView.setVisibility(0);
        customSearchView.setIconifiedByDefault(false);
        customSearchView.setIconified(false);
        PlaylistPageController playlistPageController = this.f38940g;
        if (playlistPageController == null) {
            kotlin.jvm.internal.l.m("playlistPageController");
            throw null;
        }
        playlistPageController.setInSearchMode(true);
        PlaylistPageController playlistPageController2 = this.f38940g;
        if (playlistPageController2 == null) {
            kotlin.jvm.internal.l.m("playlistPageController");
            throw null;
        }
        playlistPageController2.requestModelBuild();
        ArrayList arrayListV = p042bi.o.v(customSearchView);
        for (int i11 = 0; i11 < arrayListV.size(); i11++) {
            View view = (View) arrayListV.get(i11);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMargins(0, 0, 0, 0);
                view.setLayoutParams(marginLayoutParams);
            }
            view.setPadding(0, 0, 0, 0);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int i12 = 0;
                while (true) {
                    if (!(i12 < viewGroup.getChildCount())) {
                        break;
                    }
                    int i13 = i12 + 1;
                    View childAt = viewGroup.getChildAt(i12);
                    if (childAt == null) {
                        throw new IndexOutOfBoundsException();
                    }
                    arrayListV.add(childAt);
                    i12 = i13;
                }
            }
        }
        w1(z1());
        customSearchView.setOnQueryTextFocusChangeListener(new K1(r10, i10, this));
        Hh.i iVar2 = this.f38922U;
        if (iVar2 != null && !iVar2.e() && (iVar = this.f38922U) != null) {
            Eh.b.a(iVar);
        }
        p522zh.i<R> iVarM = com.apple.android.music.search.f.a(customSearchView).n().i(p502yh.a.a()).e(250L, TimeUnit.MILLISECONDS).m(new d());
        Cg.a aVar = new Cg.a(5);
        iVarM.getClass();
        this.f38922U = new Kh.q(iVarM, aVar).j(Fh.a.f4431d, Fh.a.f4432e);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ea  */
    public final boolean E1() {
        int iIntValue;
        Map<String, Set<Integer>> idsToIndex;
        Integer numValueOf;
        Map<String, Set<Integer>> idsToIndex2;
        Integer numValueOf2;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        Map<String, Relationship> relationships2;
        Relationship relationship2;
        MediaEntity[] entities2;
        Map<String, Relationship> relationships3;
        Relationship relationship3;
        Map<String, Relationship> relationships4;
        if (B1().getData() != null) {
            Playlist data = B1().getData();
            if ((data != null ? data.getRelationships() : null) != null) {
                Playlist data2 = B1().getData();
                if (((data2 == null || (relationships4 = data2.getRelationships()) == null) ? null : relationships4.get("tracks")) != null) {
                    Playlist data3 = B1().getData();
                    if (((data3 == null || (relationships3 = data3.getRelationships()) == null || (relationship3 = relationships3.get("tracks")) == null) ? null : relationship3.getEntities()) != null) {
                        Playlist data4 = B1().getData();
                        if (((data4 == null || (relationships2 = data4.getRelationships()) == null || (relationship2 = relationships2.get("tracks")) == null || (entities2 = relationship2.getEntities()) == null) ? null : Integer.valueOf(entities2.length)) != null) {
                            Playlist data5 = B1().getData();
                            Integer numValueOf3 = (data5 == null || (relationships = data5.getRelationships()) == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) ? null : Integer.valueOf(entities.length);
                            kotlin.jvm.internal.l.d(numValueOf3);
                            iIntValue = numValueOf3.intValue();
                        } else if (B1().getIdsToIndex() == null) {
                            iIntValue = 0;
                        } else {
                            idsToIndex = B1().getIdsToIndex();
                            if (idsToIndex != null) {
                                numValueOf = Integer.valueOf(idsToIndex.size());
                            } else {
                                numValueOf = null;
                            }
                            if (numValueOf != null) {
                                idsToIndex2 = B1().getIdsToIndex();
                                if (idsToIndex2 != null) {
                                    numValueOf2 = Integer.valueOf(idsToIndex2.size());
                                } else {
                                    numValueOf2 = null;
                                }
                                kotlin.jvm.internal.l.d(numValueOf2);
                                iIntValue = numValueOf2.intValue();
                            } else {
                                iIntValue = 0;
                            }
                        }
                    } else if (B1().getIdsToIndex() == null) {
                        iIntValue = 0;
                    } else {
                        idsToIndex = B1().getIdsToIndex();
                        if (idsToIndex != null) {
                            numValueOf = Integer.valueOf(idsToIndex.size());
                        } else {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            idsToIndex2 = B1().getIdsToIndex();
                            if (idsToIndex2 != null) {
                                numValueOf2 = Integer.valueOf(idsToIndex2.size());
                            } else {
                                numValueOf2 = null;
                            }
                            kotlin.jvm.internal.l.d(numValueOf2);
                            iIntValue = numValueOf2.intValue();
                        } else {
                            iIntValue = 0;
                        }
                    }
                } else if (B1().getIdsToIndex() == null) {
                    iIntValue = 0;
                } else {
                    idsToIndex = B1().getIdsToIndex();
                    if (idsToIndex != null) {
                        numValueOf = Integer.valueOf(idsToIndex.size());
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        idsToIndex2 = B1().getIdsToIndex();
                        if (idsToIndex2 != null) {
                            numValueOf2 = Integer.valueOf(idsToIndex2.size());
                        } else {
                            numValueOf2 = null;
                        }
                        kotlin.jvm.internal.l.d(numValueOf2);
                        iIntValue = numValueOf2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                }
            } else if (B1().getIdsToIndex() == null) {
                iIntValue = 0;
            } else {
                idsToIndex = B1().getIdsToIndex();
                if (idsToIndex != null) {
                    numValueOf = Integer.valueOf(idsToIndex.size());
                } else {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    idsToIndex2 = B1().getIdsToIndex();
                    if (idsToIndex2 != null) {
                        numValueOf2 = Integer.valueOf(idsToIndex2.size());
                    } else {
                        numValueOf2 = null;
                    }
                    kotlin.jvm.internal.l.d(numValueOf2);
                    iIntValue = numValueOf2.intValue();
                } else {
                    iIntValue = 0;
                }
            }
        } else if (B1().getIdsToIndex() == null) {
            iIntValue = 0;
        } else {
            idsToIndex = B1().getIdsToIndex();
            if (idsToIndex != null) {
                numValueOf = Integer.valueOf(idsToIndex.size());
            } else {
                numValueOf = null;
            }
            if (numValueOf != null) {
                idsToIndex2 = B1().getIdsToIndex();
                if (idsToIndex2 != null) {
                    numValueOf2 = Integer.valueOf(idsToIndex2.size());
                } else {
                    numValueOf2 = null;
                }
                kotlin.jvm.internal.l.d(numValueOf2);
                iIntValue = numValueOf2.intValue();
            } else {
                iIntValue = 0;
            }
        }
        if (iIntValue <= 25) {
            return false;
        }
        if (this.f38936e == null) {
            kotlin.jvm.internal.l.m("recyclerView");
            throw null;
        }
        if (this.f38938f != null) {
            return true;
        }
        kotlin.jvm.internal.l.m("fastScroller");
        throw null;
    }

    public final boolean F1() {
        PlaylistPageController playlistPageController = this.f38940g;
        if (playlistPageController == null) {
            return false;
        }
        if (playlistPageController != null) {
            return !playlistPageController.getIsHeaderExpanded();
        }
        kotlin.jvm.internal.l.m("playlistPageController");
        throw null;
    }

    public final void G1(boolean z10) {
        B1().withArguments(getArguments());
        B1().getPlaylistLoadLiveData().observe(getViewLifecycleOwner(), this.f38926Y);
        if (!getF38316e().isShown()) {
            getF38316e().e(true);
        }
        B1().getResult().observe(getViewLifecycleOwner(), new PlaylistFragment$sam$androidx_lifecycle_Observer$0(new Sb.K1(this, 4)));
        B1().getErrorLiveData().observe(getViewLifecycleOwner(), this.f38927Z);
        B1().getInvalidateOptionMenuLiveData().observe(getViewLifecycleOwner(), this.f38933c0);
        B1().getSearchBottomLoadingAnimationLiveData().observe(getViewLifecycleOwner(), this.f38931b0);
        ((androidx.lifecycle.H) this.f38935d0.getValue()).observe(getViewLifecycleOwner(), this.f38937e0);
        B1().getSearchResultsMediatorLiveData().observe(getViewLifecycleOwner(), new PlaylistFragment$sam$androidx_lifecycle_Observer$0(new S.Z(3)));
        B1().getCollabUpsellLiveData().observe(getViewLifecycleOwner(), this.f38939f0);
        PlaylistViewModel.getPlaylistData$default(B1(), false, z10, false, false, 13, null);
    }

    public final void H1(com.apple.android.music.collection.mediaapi.viewmodel.f fVar) {
        if (B1().getData() == null) {
            B1().getUrl();
            return;
        }
        B1().getUrl();
        Playlist data = B1().getData();
        if (data != null) {
            data.getId();
        }
        Playlist data2 = B1().getData();
        if (data2 != null) {
            data2.getPersistentId();
        }
        Nj.J0 j10 = this.f38921T;
        if (j10 != null) {
            j10.a(null);
        }
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        this.f38921T = C1699g.c(E.a.g(viewLifecycleOwner), null, null, new k(fVar, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a9  */
    public final void I1() {
        Playlist data;
        MediaLibrary mediaLibraryD0;
        MediaLibrary mediaLibraryD1 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD1 != null) {
            ((com.apple.android.medialibrary.library.a) mediaLibraryD1).isReady();
        }
        MediaLibrary mediaLibraryD2 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD2 != null) {
            ((com.apple.android.medialibrary.library.a) mediaLibraryD2).r();
        }
        if (A.b.g()) {
            Qb.a.f15781a.getClass();
            if (!Qb.a.h()) {
                B1().postError(new com.apple.android.music.collection.mediaapi.viewmodel.i(com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_SHOW_UPSELL));
            } else if (!Qb.a.h() || ((mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0()) != null && ((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady())) {
                Playlist data2 = B1().getData();
                if ((data2 != null ? data2.getPersistentId() : null) == null || (data = B1().getData()) == null || !data.isCollaborated()) {
                    H1(com.apple.android.music.collection.mediaapi.viewmodel.f.INVITATION_UPSELL);
                } else {
                    Bundle bundle = new Bundle();
                    if (B1().getData() != null) {
                        Playlist data3 = B1().getData();
                        bundle.putSerializable("collection_item_view", data3 != null ? data3.toCollectionItemView(null, false) : null);
                    }
                    M9.p.p(E1.M.g(this), R.id.manage_collab, bundle, null, null, 12);
                }
            } else {
                B1().postError(new com.apple.android.music.collection.mediaapi.viewmodel.i(com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_ML_NOT_READY));
            }
        } else {
            B1().postError(new com.apple.android.music.collection.mediaapi.viewmodel.i(com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_SHOW_UPSELL));
        }
        if (p202ja.T0.c()) {
            return;
        }
        C1();
    }

    public final void J1() {
        if (isFragmentFinishing()) {
            return;
        }
        B1().refreshData();
    }

    public final void K1(long j10, boolean z10) {
        Long persistentId;
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putLong("medialibrary_pid", j10);
            arguments.remove("adamId");
            arguments.remove("url");
            arguments.remove("cloudUId");
        } else {
            arguments = null;
        }
        setArguments(arguments);
        if (!z10) {
            if (B1().getData() == null) {
                return;
            }
            Playlist data = B1().getData();
            if (data != null && (persistentId = data.getPersistentId()) != null && j10 == persistentId.longValue()) {
                return;
            }
        }
        G1(true);
    }

    public final void L1() {
        if (isFragmentFinishing()) {
            return;
        }
        B1().reloadData(false);
    }

    public final void M1() {
        Attributes attributes;
        if (this.f38944x == null || B1().getItemPreviewed() == null) {
            return;
        }
        MediaEntity itemPreviewed = B1().getItemPreviewed();
        if (itemPreviewed != null && (attributes = itemPreviewed.getAttributes()) != null) {
            attributes.setPreviewPlaying(Boolean.FALSE);
        }
        p032b8.c cVar = this.f38944x;
        if (cVar == null) {
            kotlin.jvm.internal.l.m("previewPlayer");
            throw null;
        }
        cVar.f35390b.stop();
        cVar.c();
        B1().setItemPreviewed(null);
        if (isAddMusicMode()) {
            B1().updateItemInViewModel(B1().getItemPreviewed());
        } else {
            B1().updateCollectionPageExtraSection();
        }
        B1().refreshData();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final boolean O1() {
        boolean z10;
        boolean zC = p202ja.T0.c();
        boolean z11 = false;
        if (A.b.g()) {
            Qb.a.f15781a.getClass();
            if (Qb.a.j()) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        boolean existCollaborationPlaylists = B1().getExistCollaborationPlaylists();
        if (!zC && z10 && !isAddMusicMode() && !existCollaborationPlaylists) {
            z11 = true;
        }
        isAddMusicMode();
        return z11;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
        return false;
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final boolean canLoadContent() {
        LibraryAttributes itemLibraryAttributes;
        Long persistentId;
        Context context = getContext();
        if (context == null) {
            return false;
        }
        if (this.f38940g == null) {
            return ((p262mb.b) Oc.c.h().f()).h(getContext());
        }
        if (((p262mb.b) Oc.c.h().f()).h(context)) {
            return true;
        }
        PlaylistPageController playlistPageController = this.f38940g;
        if (playlistPageController == null) {
            kotlin.jvm.internal.l.m("playlistPageController");
            throw null;
        }
        Playlist playlist = playlistPageController.getPlaylist();
        if (playlist == null || (itemLibraryAttributes = playlist.getLibraryAttributes()) == null) {
            PlaylistPageController playlistPageController2 = this.f38940g;
            if (playlistPageController2 == null) {
                kotlin.jvm.internal.l.m("playlistPageController");
                throw null;
            }
            Playlist playlist2 = playlistPageController2.getPlaylist();
            itemLibraryAttributes = new ItemLibraryAttributes((playlist2 == null || (persistentId = playlist2.getPersistentId()) == null) ? 0L : persistentId.longValue());
        }
        return itemLibraryAttributes.getIsDownloaded();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPage() {
        String metricPageId = getMetricPageId();
        return metricPageId != null ? "Playlist_".concat(metricPageId) : super.getMetricPage();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final HashMap<String, Object> getMetricPageDetails() {
        HashMap<String, Object> map = this.f38930b;
        return map == null ? super.getMetricPageDetails() : map;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        String string;
        Playlist data;
        LibraryAttributes libraryAttributes;
        Bundle arguments = getArguments();
        boolean z10 = arguments != null ? arguments.getBoolean("intent_key_favorite_songs_playlist", false) : false;
        boolean z11 = (getView() == null || B1().getData() == null || (data = B1().getData()) == null || (libraryAttributes = data.getLibraryAttributes()) == null || !libraryAttributes.getIsPublic()) ? false : true;
        Bundle arguments2 = getArguments();
        boolean z12 = z11 | (arguments2 != null ? arguments2.getBoolean("intent_key_is_playlist_public", false) : false);
        if (z10) {
            if (!z12) {
                return "FavoriteSongs";
            }
            Bundle arguments3 = getArguments();
            string = arguments3 != null ? arguments3.getString("adamId") : null;
            return string == null ? this.f38928a : string;
        }
        Bundle arguments4 = getArguments();
        if ((arguments4 != null ? arguments4.getInt("launchMode") : 0) == 1) {
            return "LibraryPlaylist";
        }
        Bundle arguments5 = getArguments();
        string = arguments5 != null ? arguments5.getString("adamId") : null;
        return string == null ? this.f38928a : string;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "Playlist";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        Bundle arguments = getArguments();
        if (arguments == null || !DialogHostFragmentKt.c(arguments)) {
            return R.menu.activity_collection_page;
        }
        return 0;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final RecyclerView getRecyclerView() {
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f38936e;
        if (exclusiveViewPoolEpoxyRecyclerView != null) {
            return exclusiveViewPoolEpoxyRecyclerView;
        }
        kotlin.jvm.internal.l.m("recyclerView");
        throw null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final List<p160h8.a> getTitleScrollListenerViewBundles() {
        return (List) this.f38924W.getValue();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean isAddMusicMode() {
        Bundle arguments;
        return super.isAddMusicMode() && (arguments = getArguments()) != null && DialogHostFragmentKt.c(arguments);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.InterfaceC3259b
    public final void k0() {
        Attributes attributes;
        if (B1().getItemPreviewed() != null) {
            p032b8.c cVar = this.f38944x;
            if (cVar == null) {
                kotlin.jvm.internal.l.m("previewPlayer");
                throw null;
            }
            cVar.f35390b.stop();
            cVar.c();
            MediaEntity itemPreviewed = B1().getItemPreviewed();
            if (itemPreviewed != null && (attributes = itemPreviewed.getAttributes()) != null) {
                attributes.setPreviewPlaying(Boolean.FALSE);
            }
            B1().setItemPreviewed(null);
        }
        B1().getUserPlaylistSuggestions(false, true);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
        super.observeChangesForNavigationFragment();
        com.apple.android.music.viewmodel.a activityLevelAttributesReaderInterface = getActivityLevelAttributesReaderInterface();
        com.apple.android.music.viewmodel.d dVar = activityLevelAttributesReaderInterface instanceof com.apple.android.music.viewmodel.d ? (com.apple.android.music.viewmodel.d) activityLevelAttributesReaderInterface : null;
        if (dVar != null) {
            dVar.observeEvent(56, new BasePropertiesChangeViewModelObserver<J9.a>(getViewLifecycleOwner()) { // from class: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.observeChangesForNavigationFragment.1
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(J9.a payload) {
                    a aVar = PlaylistFragment.f38916g0;
                    PlaylistFragment.this.B1().syncPlaylistToCloud();
                }
            });
        }
        com.apple.android.music.viewmodel.d dVar2 = this.observeChangesFromActivity;
        if (dVar2 != null) {
            dVar2.observeEvent(63, new BasePropertiesChangeViewModelObserver<DownloadServiceProgressAvailableEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.observeChangesForNavigationFragment.2
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(DownloadServiceProgressAvailableEvent event) throws Throwable {
                    PlaylistFragment playlistFragment = PlaylistFragment.this;
                    kotlin.jvm.internal.l.d(event);
                    playlistFragment.onDownloadServiceProgressAvailableEvent(event);
                }
            });
        }
        com.apple.android.music.viewmodel.d dVar3 = this.observeChangesFromActivity;
        if (dVar3 != null) {
            dVar3.observeEvent(80, new BasePropertiesChangeViewModelObserver<Bundle>(getViewLifecycleOwner()) { // from class: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.observeChangesForNavigationFragment.3
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(Bundle payload) {
                    if (PlaylistFragment.this.isHidden()) {
                        return;
                    }
                    PlaylistFragment.this.I1();
                }
            });
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    @InterfaceC2824d
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        PlaylistViewModel playlistViewModelB1 = B1();
        int i10 = p258m7.f.f65148k;
        playlistViewModelB1.updateColorScheme(m7.f.a.d());
        ActivityC2871t activityC2871tRequireActivity = requireActivity();
        kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
        this.f38944x = new p032b8.c(activityC2871tRequireActivity, this.f38925X);
        PlaylistViewModel playlistViewModelB2 = B1();
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        boolean zIsAddMusicMode = isAddMusicMode();
        J9.a playlistSession = B1().getPlaylistSession();
        p032b8.c cVar = this.f38944x;
        if (cVar == null) {
            kotlin.jvm.internal.l.m("previewPlayer");
            throw null;
        }
        e eVar = new e(playlistViewModelB2, viewLifecycleOwner, zIsAddMusicMode, playlistSession, cVar);
        this.f38941h = eVar;
        AbstractC6131tb abstractC6131tb = this.f38934d;
        if (abstractC6131tb == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        eVar.f66874f = abstractC6131tb.f73569e0.f30564d;
        if (abstractC6131tb == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        eVar.f66875g = abstractC6131tb.f73573i0.f30564d;
        if (abstractC6131tb == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        eVar.f66876h = abstractC6131tb.f73570f0;
        eVar.f66877i = B1().getSuggestionsDataImpressions();
        getPlaylistSession();
        ActivityC2871t activityC2871tRequireActivity2 = requireActivity();
        kotlin.jvm.internal.l.f(activityC2871tRequireActivity2, "requireActivity(...)");
        e eVar2 = this.f38941h;
        if (eVar2 == null) {
            kotlin.jvm.internal.l.m("playlistCallback");
            throw null;
        }
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        boolean zIsAddMusicMode2 = isAddMusicMode();
        boolean zIsDownloadedMusicMode = isDownloadedMusicMode();
        J9.a playlistSession2 = getPlaylistSession();
        this.f38940g = new PlaylistPageController(activityC2871tRequireActivity2, eVar2, this, new com.apple.android.music.collection.mediaapi.controller.b(contextRequireContext, zIsAddMusicMode2, zIsDownloadedMusicMode, playlistSession2 != null ? Boolean.valueOf(playlistSession2.C()) : null), getFloatingElementsViewModel(), getArguments());
        Bundle arguments = getArguments();
        this.numOfFragmentsToPop = arguments != null ? arguments.getInt("intent_key_fragments_to_pop", 0) : 0;
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f38936e;
        if (exclusiveViewPoolEpoxyRecyclerView == null) {
            kotlin.jvm.internal.l.m("recyclerView");
            throw null;
        }
        PlaylistPageController playlistPageController = this.f38940g;
        if (playlistPageController == null) {
            kotlin.jvm.internal.l.m("playlistPageController");
            throw null;
        }
        exclusiveViewPoolEpoxyRecyclerView.setAdapter(playlistPageController.getAdapter());
        B1().setAddMusicMode(isAddMusicMode());
        if (!isAddMusicMode()) {
            Drawable drawable = Ia.d.f7557a;
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView2 = this.f38936e;
            if (exclusiveViewPoolEpoxyRecyclerView2 == null) {
                kotlin.jvm.internal.l.m("recyclerView");
                throw null;
            }
            PlaylistPageController playlistPageController2 = this.f38940g;
            if (playlistPageController2 == null) {
                kotlin.jvm.internal.l.m("playlistPageController");
                throw null;
            }
            Ia.d.a.b(exclusiveViewPoolEpoxyRecyclerView2, playlistPageController2);
            AbstractC6131tb abstractC6131tb2 = this.f38934d;
            if (abstractC6131tb2 == null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            FrameLayout maskingParent = abstractC6131tb2.f73569e0.f70980a0;
            kotlin.jvm.internal.l.f(maskingParent, "maskingParent");
            if (!maskingParent.isLaidOut() || maskingParent.isLayoutRequested()) {
                maskingParent.addOnLayoutChangeListener(new O1(this));
            } else {
                AbstractC6131tb abstractC6131tb3 = this.f38934d;
                if (abstractC6131tb3 == null) {
                    kotlin.jvm.internal.l.m("mBinding");
                    throw null;
                }
                int height = maskingParent.getHeight();
                ViewGroup.LayoutParams layoutParams = maskingParent.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                int i11 = height + (marginLayoutParams != null ? marginLayoutParams.topMargin : 0);
                ViewGroup.LayoutParams layoutParams2 = maskingParent.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                abstractC6131tb3.f73565a0.setMinimumHeight(i11 + (marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0));
                AbstractC6131tb abstractC6131tb4 = this.f38934d;
                if (abstractC6131tb4 == null) {
                    kotlin.jvm.internal.l.m("mBinding");
                    throw null;
                }
                abstractC6131tb4.f73565a0.getMinimumHeight();
            }
            AbstractC6131tb abstractC6131tb5 = this.f38934d;
            if (abstractC6131tb5 == null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            AppBarLayout collapsingSearchAppBar = abstractC6131tb5.f73566b0;
            kotlin.jvm.internal.l.f(collapsingSearchAppBar, "collapsingSearchAppBar");
            N1(collapsingSearchAppBar, false);
            androidx.lifecycle.C viewLifecycleOwner2 = getViewLifecycleOwner();
            kotlin.jvm.internal.l.f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            C1699g.c(E.a.g(viewLifecycleOwner2), null, null, new P1(this, null), 3).G(new p035bb.a(this, 2));
            boolean z10 = bundle != null ? bundle.getBoolean("IS_IN_SEARCH_FILTER_MODE") : false;
            boolean z11 = this.f38919M;
            if (z10 || z11) {
                androidx.lifecycle.C viewLifecycleOwner3 = getViewLifecycleOwner();
                kotlin.jvm.internal.l.f(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
                C1699g.c(E.a.g(viewLifecycleOwner3), null, null, new R1(this, null), 3).G(new C1523a0(7));
            }
        }
        if (getContext() instanceof BaseActivity) {
            Context context = getContext();
            kotlin.jvm.internal.l.e(context, "null cannot be cast to non-null type com.apple.android.music.common.activity.BaseActivity");
            new WeakReference(((BaseActivity) context).f41165q0);
        }
        G1(false);
        boolean zC = p202ja.T0.c();
        if (isAddMusicMode() || zC) {
            return;
        }
        B1().checkForCollaborationPlaylistsInMediaLibrary();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibraryFailedMLEvent(AddToLibraryFailedMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        y1().c(e10);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        y1().d(e10);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v2, types: [q8.R1] */
    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final boolean onBackPressed() {
        ObjectAnimator objectAnimatorU1;
        ObjectAnimator objectAnimator;
        T t9;
        CustomSearchView customSearchView;
        int i10 = 1;
        int i11 = 2;
        p338q8.R1 r1A1 = A1();
        if (r1A1 != null && (customSearchView = r1A1.f70981b0) != null) {
            customSearchView.s("", false);
        }
        B1().resetPlaylistSearchMode();
        J1();
        if (B1().needSuggestedSongsPicker()) {
            B1().saveSuggestedItemsImpressions();
        }
        AbstractC6131tb abstractC6131tb = this.f38934d;
        T t10 = 0;
        if (abstractC6131tb == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        View view = abstractC6131tb.f73573i0.f30564d;
        kotlin.jvm.internal.l.f(view, "getRoot(...)");
        AbstractC6131tb abstractC6131tb2 = this.f38934d;
        if (abstractC6131tb2 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        ConstraintLayout collectionSearchViewContent = abstractC6131tb2.f73573i0.f70977X;
        kotlin.jvm.internal.l.f(collectionSearchViewContent, "collectionSearchViewContent");
        kotlin.jvm.internal.F f10 = new kotlin.jvm.internal.F();
        PlaylistPageController playlistPageController = this.f38940g;
        if (playlistPageController == null) {
            kotlin.jvm.internal.l.m("playlistPageController");
            throw null;
        }
        boolean zIsHeaderBound = playlistPageController.isHeaderBound();
        boolean zF1 = F1();
        if (view.getVisibility() == 0 && collectionSearchViewContent.getTranslationY() == 0.0f && ((objectAnimator = this.f38918L) == null || !objectAnimator.isStarted())) {
            Object tag = collectionSearchViewContent.getTag(R.id.original_height);
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            if (num != null) {
                int iIntValue = num.intValue();
                if (zF1 && zIsHeaderBound) {
                    objectAnimatorU1 = null;
                } else {
                    objectAnimatorU1 = u1(iIntValue, false);
                }
            } else {
                objectAnimatorU1 = null;
            }
            if (zF1) {
                if (zIsHeaderBound) {
                    androidx.recyclerview.widget.t tVar = new androidx.recyclerview.widget.t(getContext());
                    tVar.f33290a = 0;
                    ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f38936e;
                    if (exclusiveViewPoolEpoxyRecyclerView == null) {
                        kotlin.jvm.internal.l.m("recyclerView");
                        throw null;
                    }
                    RecyclerView.n layoutManager = exclusiveViewPoolEpoxyRecyclerView.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.S0(tVar);
                    }
                    view.setBackgroundColor(0);
                }
                PlaylistPageController playlistPageController2 = this.f38940g;
                if (playlistPageController2 == null) {
                    kotlin.jvm.internal.l.m("playlistPageController");
                    throw null;
                }
                Animator animatorAnimateHeader$default = PlaylistPageController.animateHeader$default(playlistPageController2, true, 0L, null, 6, null);
                Q9.f fVar = new Q9.f(view, i11);
                if (animatorAnimateHeader$default != null) {
                    animatorAnimateHeader$default.addListener(new f(fVar));
                } else if (objectAnimatorU1 != null) {
                    objectAnimatorU1.addListener(new h(fVar));
                } else {
                    fVar.invoke();
                    Unit unit = Unit.f62964a;
                }
            }
            if (zF1) {
                AbstractC6131tb abstractC6131tb3 = this.f38934d;
                if (abstractC6131tb3 == null) {
                    kotlin.jvm.internal.l.m("mBinding");
                    throw null;
                }
                t9 = abstractC6131tb3.f73573i0;
            } else {
                t9 = 0;
            }
            f10.f62969a = t9;
        } else {
            objectAnimatorU1 = null;
        }
        AbstractC6131tb abstractC6131tb4 = this.f38934d;
        if (abstractC6131tb4 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        AppBarLayout collapsingSearchAppBar = abstractC6131tb4.f73566b0;
        kotlin.jvm.internal.l.f(collapsingSearchAppBar, "collapsingSearchAppBar");
        if (collapsingSearchAppBar.getVisibility() == 0) {
            AbstractC6131tb abstractC6131tb5 = this.f38934d;
            if (abstractC6131tb5 == null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            AppBarLayout collapsingSearchAppBar2 = abstractC6131tb5.f73566b0;
            kotlin.jvm.internal.l.f(collapsingSearchAppBar2, "collapsingSearchAppBar");
            ViewGroup.LayoutParams layoutParams = collapsingSearchAppBar2.getLayoutParams();
            CoordinatorLayout.f fVar2 = layoutParams instanceof CoordinatorLayout.f ? (CoordinatorLayout.f) layoutParams : null;
            CoordinatorLayout.c cVar = fVar2 != null ? fVar2.f30459a : null;
            AppBarLayout.Behavior behavior = cVar instanceof AppBarLayout.Behavior ? (AppBarLayout.Behavior) cVar : null;
            if (behavior != null && behavior.x() == 0) {
                AbstractC6131tb abstractC6131tb6 = this.f38934d;
                if (abstractC6131tb6 == null) {
                    kotlin.jvm.internal.l.m("mBinding");
                    throw null;
                }
                CollapsingToolbarLayout collapseLayout = abstractC6131tb6.f73565a0;
                kotlin.jvm.internal.l.f(collapseLayout, "collapseLayout");
                ViewGroup.LayoutParams layoutParams2 = collapseLayout.getLayoutParams();
                if (layoutParams2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
                }
                AppBarLayout.e eVar = (AppBarLayout.e) layoutParams2;
                eVar.f54257a &= -3;
                collapseLayout.setLayoutParams(eVar);
                if (!zF1 || !zIsHeaderBound) {
                    AbstractC6131tb abstractC6131tb7 = this.f38934d;
                    if (abstractC6131tb7 == null) {
                        kotlin.jvm.internal.l.m("mBinding");
                        throw null;
                    }
                    abstractC6131tb7.f73566b0.f(false, zIsHeaderBound, true);
                    Hh.i iVar = this.f38922U;
                    if (iVar != null && !iVar.e()) {
                        Hh.i iVar2 = this.f38922U;
                        if (iVar2 != null) {
                            Eh.b.a(iVar2);
                        }
                        this.f38922U = null;
                    }
                }
                if (zF1) {
                    if (zIsHeaderBound) {
                        androidx.recyclerview.widget.t tVar2 = new androidx.recyclerview.widget.t(getContext());
                        tVar2.f33290a = 0;
                        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView2 = this.f38936e;
                        if (exclusiveViewPoolEpoxyRecyclerView2 == null) {
                            kotlin.jvm.internal.l.m("recyclerView");
                            throw null;
                        }
                        RecyclerView.n layoutManager2 = exclusiveViewPoolEpoxyRecyclerView2.getLayoutManager();
                        if (layoutManager2 != null) {
                            layoutManager2.S0(tVar2);
                        }
                    } else {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat.setDuration(250L);
                        valueAnimatorOfFloat.setInterpolator(new p293o3.b());
                        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.F1
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator animator) {
                                PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                                kotlin.jvm.internal.l.g(animator, "animator");
                                float animatedFraction = animator.getAnimatedFraction();
                                AbstractC6131tb abstractC6131tb8 = this.f38728a.f38934d;
                                if (abstractC6131tb8 != null) {
                                    abstractC6131tb8.f73568d0.setAlpha(animatedFraction);
                                } else {
                                    kotlin.jvm.internal.l.m("mBinding");
                                    throw null;
                                }
                            }
                        });
                        valueAnimatorOfFloat.addListener(new i());
                        valueAnimatorOfFloat.start();
                    }
                    PlaylistPageController playlistPageController3 = this.f38940g;
                    if (playlistPageController3 == null) {
                        kotlin.jvm.internal.l.m("playlistPageController");
                        throw null;
                    }
                    Animator animatorAnimateHeader$default2 = PlaylistPageController.animateHeader$default(playlistPageController3, true, 0L, null, 6, null);
                    int iD = com.apple.android.music.utils.f1.d(getContext());
                    AbstractC6131tb abstractC6131tb8 = this.f38934d;
                    if (abstractC6131tb8 == null) {
                        kotlin.jvm.internal.l.m("mBinding");
                        throw null;
                    }
                    int height = (iD - abstractC6131tb8.f73569e0.f70977X.getHeight()) / 2;
                    AbstractC6131tb abstractC6131tb9 = this.f38934d;
                    if (abstractC6131tb9 == null) {
                        kotlin.jvm.internal.l.m("mBinding");
                        throw null;
                    }
                    int paddingTop = abstractC6131tb9.f73570f0.getPaddingTop();
                    int i12 = (iD + paddingTop) - height;
                    AbstractC6131tb abstractC6131tb10 = this.f38934d;
                    if (abstractC6131tb10 == null) {
                        kotlin.jvm.internal.l.m("mBinding");
                        throw null;
                    }
                    ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(abstractC6131tb10.f73570f0, f38916g0, paddingTop, i12);
                    objectAnimatorOfInt.setDuration(animatorAnimateHeader$default2 != null ? animatorAnimateHeader$default2.getDuration() : 0L);
                    PlaylistPageController.INSTANCE.getClass();
                    objectAnimatorOfInt.setInterpolator(PlaylistPageController.HEADER_ANIMATION_INTERPOLATOR);
                    objectAnimatorOfInt.addListener(new j());
                    objectAnimatorOfInt.start();
                }
                if (zF1) {
                    AbstractC6131tb abstractC6131tb11 = this.f38934d;
                    if (abstractC6131tb11 == null) {
                        kotlin.jvm.internal.l.m("mBinding");
                        throw null;
                    }
                    t10 = abstractC6131tb11.f73569e0;
                }
                f10.f62969a = t10;
            }
        }
        C3095i c3095i = new C3095i(f10, i10, this);
        if (objectAnimatorU1 != null) {
            objectAnimatorU1.addListener(new g(c3095i));
        } else {
            c3095i.invoke();
        }
        if (f10.f62969a == 0) {
            return super.onBackPressed();
        }
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetCollapsed() {
        super.onBottomSheetCollapsed();
        PlaylistPageController playlistPageController = this.f38940g;
        if (playlistPageController != null) {
            playlistPageController.restartMotion();
        } else {
            kotlin.jvm.internal.l.m("playlistPageController");
            throw null;
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetExpanded() {
        super.onBottomSheetExpanded();
        PlaylistPageController playlistPageController = this.f38940g;
        if (playlistPageController == null) {
            kotlin.jvm.internal.l.m("playlistPageController");
            throw null;
        }
        playlistPageController.pauseMotion();
        AbstractC6131tb abstractC6131tb = this.f38934d;
        if (abstractC6131tb == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        abstractC6131tb.f73569e0.f70981b0.clearFocus();
        AbstractC6131tb abstractC6131tb2 = this.f38934d;
        if (abstractC6131tb2 != null) {
            abstractC6131tb2.f73573i0.f70981b0.clearFocus();
        } else {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        PageRenderEvent pageRenderEvent = new PageRenderEvent(this);
        this.metricsPageRenderEvent = pageRenderEvent;
        if (bundle == null) {
            pageRenderEvent.setPageRequestTime(System.currentTimeMillis());
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = 1;
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        pushPlayActivityFeatureName("playlist_detail");
        AbstractC6131tb abstractC6131tb = (AbstractC6131tb) androidx.databinding.g.d(inflater, R.layout.playlist_fragment_main_view, viewGroup, false, androidx.databinding.g.f30585b);
        this.f38934d = abstractC6131tb;
        if (abstractC6131tb == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        abstractC6131tb.g0(getViewLifecycleOwner());
        AbstractC6131tb abstractC6131tb2 = this.f38934d;
        if (abstractC6131tb2 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        abstractC6131tb2.q0(getMainViewModel().getLiveStatusBarHeight());
        AbstractC6131tb abstractC6131tb3 = this.f38934d;
        if (abstractC6131tb3 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        View view = abstractC6131tb3.f30564d;
        this.rootView = view instanceof ViewGroup ? (ViewGroup) view : null;
        this.f38936e = abstractC6131tb3.f73572h0;
        if (!isAddMusicMode()) {
            AbstractC6131tb abstractC6131tb4 = this.f38934d;
            if (abstractC6131tb4 == null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            p1.i1.c cVar = p1.i1.c.f67935a;
            ComposeView composeView = abstractC6131tb4.f73568d0;
            composeView.setViewCompositionStrategy(cVar);
            composeView.setContent(new H0.h(-757836113, new l(), true));
        }
        setDisplayOfflineBanner(false);
        AbstractC6131tb abstractC6131tb5 = this.f38934d;
        if (abstractC6131tb5 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        this.f38932c = abstractC6131tb5.f73564Z.f30564d;
        FastScroller fastScroller = abstractC6131tb5.f73567c0;
        this.f38938f = fastScroller;
        if (fastScroller == null) {
            kotlin.jvm.internal.l.m("fastScroller");
            throw null;
        }
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f38936e;
        if (exclusiveViewPoolEpoxyRecyclerView == null) {
            kotlin.jvm.internal.l.m("recyclerView");
            throw null;
        }
        fastScroller.setRecyclerView(exclusiveViewPoolEpoxyRecyclerView);
        FastScroller fastScroller2 = this.f38938f;
        if (fastScroller2 == null) {
            kotlin.jvm.internal.l.m("fastScroller");
            throw null;
        }
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView2 = this.f38936e;
        if (exclusiveViewPoolEpoxyRecyclerView2 == null) {
            kotlin.jvm.internal.l.m("recyclerView");
            throw null;
        }
        FastScroller.d dVar = new FastScroller.d(exclusiveViewPoolEpoxyRecyclerView2, fastScroller2);
        if (fastScroller2.getHeight() != 0) {
            dVar.f43658c = fastScroller2.getHeight();
        }
        fastScroller2.setScrollListener(dVar);
        if (isAddMusicMode()) {
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView3 = this.f38936e;
            if (exclusiveViewPoolEpoxyRecyclerView3 == null) {
                kotlin.jvm.internal.l.m("recyclerView");
                throw null;
            }
            exclusiveViewPoolEpoxyRecyclerView3.getContext();
            exclusiveViewPoolEpoxyRecyclerView3.setLayoutManager(new LinearLayoutManager(1));
            AbstractC6131tb abstractC6131tb6 = this.f38934d;
            if (abstractC6131tb6 == null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            AppBarLayout collapsingSearchAppBar = abstractC6131tb6.f73566b0;
            kotlin.jvm.internal.l.f(collapsingSearchAppBar, "collapsingSearchAppBar");
            N1(collapsingSearchAppBar, false);
        } else {
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView4 = this.f38936e;
            if (exclusiveViewPoolEpoxyRecyclerView4 == null) {
                kotlin.jvm.internal.l.m("recyclerView");
                throw null;
            }
            exclusiveViewPoolEpoxyRecyclerView4.getContext();
            exclusiveViewPoolEpoxyRecyclerView4.setLayoutManager(new LinearLayoutManager() { // from class: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$setupSearchFilterListeners$1

                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$setupSearchFilterListeners$1$scrollVerticallyBy$2", f = "PlaylistFragment.kt", l = {520}, m = "invokeSuspend")
                public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public int f38969a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ PlaylistFragment f38970b;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public a(PlaylistFragment playlistFragment, Continuation<? super a> continuation) {
                        super(2, continuation);
                        this.f38970b = playlistFragment;
                    }

                    @Override // p150gi.a
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new a(this.f38970b, continuation);
                    }

                    @Override // p308oi.p
                    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                        return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
                    }

                    @Override // p150gi.a
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                        int i10 = this.f38969a;
                        if (i10 == 0) {
                            p020ai.r.b(obj);
                            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f38970b.f38936e;
                            if (exclusiveViewPoolEpoxyRecyclerView == null) {
                                kotlin.jvm.internal.l.m("recyclerView");
                                throw null;
                            }
                            this.f38969a = 1;
                            C1709l c1709l = new C1709l(1, com.apple.android.music.library3.W.c(this));
                            c1709l.s();
                            C3558q c3558q = new C3558q(exclusiveViewPoolEpoxyRecyclerView, c1709l);
                            c1709l.u(new C3557p(exclusiveViewPoolEpoxyRecyclerView, c3558q));
                            exclusiveViewPoolEpoxyRecyclerView.i(c3558q);
                            Object objR = c1709l.r();
                            if (objR != aVar) {
                                objR = Unit.f62964a;
                            }
                            if (objR == aVar) {
                                return aVar;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            p020ai.r.b(obj);
                        }
                        return Unit.f62964a;
                    }
                }

                {
                    super(1);
                }

                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
                public final int I0(int i11, RecyclerView.u uVar, RecyclerView.z zVar) {
                    int i12;
                    ObjectAnimator objectAnimator;
                    int iI0 = super.I0(i11, uVar, zVar);
                    if (zVar != null && zVar.b() > 0 && (i12 = i11 - iI0) <= 0 && i12 < 0) {
                        PlaylistFragment playlistFragment = this.f38968h0;
                        AbstractC6131tb abstractC6131tb7 = playlistFragment.f38934d;
                        if (abstractC6131tb7 == null) {
                            kotlin.jvm.internal.l.m("mBinding");
                            throw null;
                        }
                        View view2 = abstractC6131tb7.f73573i0.f30564d;
                        kotlin.jvm.internal.l.f(view2, "getRoot(...)");
                        AbstractC6131tb abstractC6131tb8 = playlistFragment.f38934d;
                        if (abstractC6131tb8 == null) {
                            kotlin.jvm.internal.l.m("mBinding");
                            throw null;
                        }
                        ConstraintLayout collectionSearchViewContent = abstractC6131tb8.f73573i0.f70977X;
                        kotlin.jvm.internal.l.f(collectionSearchViewContent, "collectionSearchViewContent");
                        if ((playlistFragment.f38917H || playlistFragment.F1()) && view2.getVisibility() != 0 && ((objectAnimator = playlistFragment.f38918L) == null || !objectAnimator.isStarted())) {
                            Object tag = collectionSearchViewContent.getTag(R.id.original_height);
                            Integer num = tag instanceof Integer ? (Integer) tag : null;
                            if (num != null) {
                                playlistFragment.u1(num.intValue(), true);
                            }
                        }
                        if (playlistFragment.f38917H) {
                            PlaylistPageController playlistPageController = playlistFragment.f38940g;
                            if (playlistPageController == null) {
                                kotlin.jvm.internal.l.m("playlistPageController");
                                throw null;
                            }
                            playlistPageController.onDragOverScroll(i12);
                            if (playlistFragment.f38920Q == null) {
                                androidx.lifecycle.C viewLifecycleOwner = playlistFragment.getViewLifecycleOwner();
                                kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                                Nj.J0 j0C = C1699g.c(E.a.g(viewLifecycleOwner), null, null, new a(playlistFragment, null), 3);
                                j0C.G(new C1036v(playlistFragment, 2));
                                playlistFragment.f38920Q = j0C;
                                return iI0;
                            }
                        }
                    }
                    return iI0;
                }
            });
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView5 = this.f38936e;
            if (exclusiveViewPoolEpoxyRecyclerView5 == null) {
                kotlin.jvm.internal.l.m("recyclerView");
                throw null;
            }
            exclusiveViewPoolEpoxyRecyclerView5.j(new X1(this));
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView6 = this.f38936e;
            if (exclusiveViewPoolEpoxyRecyclerView6 == null) {
                kotlin.jvm.internal.l.m("recyclerView");
                throw null;
            }
            exclusiveViewPoolEpoxyRecyclerView6.setOnFlingListener(new Y1(this));
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView7 = this.f38936e;
            if (exclusiveViewPoolEpoxyRecyclerView7 == null) {
                kotlin.jvm.internal.l.m("recyclerView");
                throw null;
            }
            exclusiveViewPoolEpoxyRecyclerView7.i(new Z1(this));
            AbstractC6131tb abstractC6131tb7 = this.f38934d;
            if (abstractC6131tb7 == null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            abstractC6131tb7.f73566b0.a(new AppBarLayout.g() { // from class: com.apple.android.music.collection.mediaapi.fragment.G1
                @Override // com.google.android.material.appbar.AppBarLayout.b
                public final void p(AppBarLayout appBarLayout, int i11) {
                    int totalScrollRange;
                    PlaylistFragment playlistFragment = this.f38732a;
                    if (i11 < 0) {
                        AbstractC6131tb abstractC6131tb8 = playlistFragment.f38934d;
                        if (abstractC6131tb8 == null) {
                            kotlin.jvm.internal.l.m("mBinding");
                            throw null;
                        }
                        abstractC6131tb8.f73569e0.f70981b0.clearFocus();
                        if (appBarLayout == null || (totalScrollRange = appBarLayout.getTotalScrollRange()) <= 0) {
                            return;
                        }
                        float fAbs = Math.abs(i11) / totalScrollRange;
                        AbstractC6131tb abstractC6131tb9 = playlistFragment.f38934d;
                        if (abstractC6131tb9 != null) {
                            abstractC6131tb9.f73566b0.setAlpha(1.0f - fAbs);
                            return;
                        } else {
                            kotlin.jvm.internal.l.m("mBinding");
                            throw null;
                        }
                    }
                    if (i11 != 0) {
                        PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                        return;
                    }
                    AbstractC6131tb abstractC6131tb10 = playlistFragment.f38934d;
                    if (abstractC6131tb10 == null) {
                        kotlin.jvm.internal.l.m("mBinding");
                        throw null;
                    }
                    if (abstractC6131tb10.f73566b0.getAlpha() == 1.0f) {
                        return;
                    }
                    AbstractC6131tb abstractC6131tb11 = playlistFragment.f38934d;
                    if (abstractC6131tb11 != null) {
                        abstractC6131tb11.f73566b0.setAlpha(1.0f);
                    } else {
                        kotlin.jvm.internal.l.m("mBinding");
                        throw null;
                    }
                }
            });
            AbstractC6131tb abstractC6131tb8 = this.f38934d;
            if (abstractC6131tb8 == null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            final p338q8.R1 r10 = abstractC6131tb8.f73569e0;
            r10.f70979Z.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.H1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                    PlaylistFragment playlistFragment = this.f38739a;
                    if (playlistFragment.F1()) {
                        playlistFragment.onBackPressed();
                    } else {
                        r10.f70978Y.performClick();
                    }
                }
            });
            r10.f70978Y.setOnClickListener(new X8.F(this, i10, r10));
            AbstractC6131tb abstractC6131tb9 = this.f38934d;
            if (abstractC6131tb9 == null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            final p338q8.R1 r11 = abstractC6131tb9.f73573i0;
            r11.f70979Z.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.I1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                    PlaylistFragment playlistFragment = this.f38747a;
                    if (playlistFragment.F1()) {
                        playlistFragment.onBackPressed();
                    } else {
                        r11.f70978Y.performClick();
                    }
                }
            });
            r11.f70978Y.setOnClickListener(new p035bb.d(this, i10));
        }
        AbstractC6131tb abstractC6131tb10 = this.f38934d;
        if (abstractC6131tb10 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        G4.A a10 = new G4.A(6);
        WeakHashMap<View, p468x2.Q> weakHashMap = p468x2.E.f82782a;
        x2.E.d.m(abstractC6131tb10.f73565a0, a10);
        com.airbnb.epoxy.M m10 = new com.airbnb.epoxy.M();
        FastScroller fastScroller3 = this.f38938f;
        if (fastScroller3 == null) {
            kotlin.jvm.internal.l.m("fastScroller");
            throw null;
        }
        fastScroller3.bringToFront();
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView8 = this.f38936e;
        if (exclusiveViewPoolEpoxyRecyclerView8 == null) {
            kotlin.jvm.internal.l.m("recyclerView");
            throw null;
        }
        m10.a(exclusiveViewPoolEpoxyRecyclerView8);
        getParentFragmentManager().h0("managecollabkey", getViewLifecycleOwner(), new G8.v(this));
        B1().getPlClonedMutableLiveData().observe(getViewLifecycleOwner(), new PlaylistFragment$sam$androidx_lifecycle_Observer$0(new D0.g(this, 3)));
        return this.rootView;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        super.onDestroyView();
        this.f38943k = false;
        this.f38919M = F1();
        PlaylistViewModel playlistViewModelB1 = B1();
        int i10 = p258m7.f.f65148k;
        playlistViewModelB1.updateColorScheme(m7.f.a.d());
        Hh.i iVar = this.f38922U;
        if (iVar != null && !iVar.e()) {
            Hh.i iVar2 = this.f38922U;
            if (iVar2 != null) {
                Eh.b.a(iVar2);
            }
            this.f38922U = null;
        }
        p032b8.c cVar = this.f38944x;
        if (cVar != null) {
            cVar.f35390b.stop();
            cVar.c();
            p032b8.c cVar2 = this.f38944x;
            if (cVar2 != null) {
                cVar2.b();
            } else {
                kotlin.jvm.internal.l.m("previewPlayer");
                throw null;
            }
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void onDownloadServiceProgressAvailableEvent(DownloadServiceProgressAvailableEvent event) throws Throwable {
        kotlin.jvm.internal.l.g(event, "event");
        super.onDownloadServiceProgressAvailableEvent(event);
        try {
            Dh.b<p398t8.c, Boolean> bVarA = event.a();
            if (bVarA != null) {
                bVarA.a(Boolean.TRUE, y1().f38662c);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    @InterfaceC2824d
    public final boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.l.g(item, "item");
        switch (item.getItemId()) {
            case android.R.id.home:
                return super.onOptionsItemSelected(item);
            case R.id.menu_item_playlist_collab /* 2131363695 */:
                I1();
                return super.onOptionsItemSelected(item);
            case R.id.menu_item_positive_option /* 2131363698 */:
                popUntilAddMusicFragment();
                return true;
            case R.id.share_menu_item /* 2131364299 */:
                if (!item.isEnabled() || B1().getData() == null) {
                    return super.onOptionsItemSelected(item);
                }
                Playlist data = B1().getData();
                CollectionItemView collectionItemView = data != null ? data.toCollectionItemView(null, false) : null;
                if (collectionItemView != null) {
                    String string = getString(R.string.share_playlist);
                    kotlin.jvm.internal.l.f(string, "getString(...)");
                    PlaylistPageController playlistPageController = this.f38940g;
                    if (playlistPageController == null) {
                        kotlin.jvm.internal.l.m("playlistPageController");
                        throw null;
                    }
                    Context contextRequireContext = requireContext();
                    kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
                    playlistPageController.shareItem(contextRequireContext, collectionItemView, string);
                }
                return true;
            default:
                if (!item.isEnabled() || B1().getData() == null) {
                    return super.onOptionsItemSelected(item);
                }
                item.getItemId();
                PlaylistPageController playlistPageController2 = this.f38940g;
                if (playlistPageController2 != null) {
                    PlaylistPageController.onOptionSelectedToolbar$default(playlistPageController2, B1().getData(), item.getItemId(), null, 4, null);
                    return true;
                }
                kotlin.jvm.internal.l.m("playlistPageController");
                throw null;
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
        super.onPause();
        M1();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibraryFailedMLEvent(RemoveFromLibraryFailedMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        y1().e(e10);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        y1().f(e10);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveItemFromPlaylistSuccessMLEvent(RemoveFromPlaylistSuccessMLEvent event) {
        kotlin.jvm.internal.l.g(event, "event");
        B bY1 = y1();
        bY1.getClass();
        String str = event.f3287a;
        ?? r10 = bY1.f38660a;
        MediaEntity itemById = r10.getItemById(str);
        if (itemById != null) {
            r10.setShouldSyncPlaylistToCloud(true);
            bY1.f38660a.removeItemFromEntities(itemById, event.f45414d, false);
            r10.reloadData(false);
            r10.invalidateOptionsMenu();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableFailedMLEvent(RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        y1().g(e10);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        y1().h(e10);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        LibraryAttributes libraryAttributes;
        super.onResume();
        Bundle arguments = getArguments();
        if (arguments != null ? arguments.getBoolean("repo_cache_reload") : false) {
            L1();
            B1().invalidateOptionsMenu();
        } else {
            Playlist data = B1().getData();
            if (data == null || (libraryAttributes = data.getLibraryAttributes()) == null || libraryAttributes.getActionButtonState() != 2) {
                J1();
            } else {
                L1();
                B1().invalidateOptionsMenu();
            }
        }
        ActivityC2871t activity = getActivity();
        if (activity != null) {
            androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
            kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            new C3437c(viewLifecycleOwner, activity, new C2263p5(this, 1));
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.l.g(outState, "outState");
        super.onSaveInstanceState(outState);
        ActivityC2871t activity = getActivity();
        if (activity != null) {
            activity.isChangingConfigurations();
        }
        if (getView() != null) {
            F1();
            outState.putBoolean("IS_IN_SEARCH_FILTER_MODE", F1());
        } else {
            boolean z10 = this.f38919M;
            if (z10) {
                outState.putBoolean("IS_IN_SEARCH_FILTER_MODE", z10);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSetOfflineAvailableSuccessMLEvent(SetOfflineAvailableSuccessMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        ?? r10 = y1().f38660a;
        if (r10.isCurrentCollection(e10.f3287a)) {
            r10.reloadData(false);
            r10.invalidateOptionsMenu();
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        com.apple.android.music.download.controller.a.q(y1().f38662c);
        if (E1()) {
            FastScroller fastScroller = this.f38938f;
            if (fastScroller == null) {
                kotlin.jvm.internal.l.m("fastScroller");
                throw null;
            }
            if (fastScroller.getScrollListener() != null) {
                ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f38936e;
                if (exclusiveViewPoolEpoxyRecyclerView == null) {
                    kotlin.jvm.internal.l.m("recyclerView");
                    throw null;
                }
                FastScroller fastScroller2 = this.f38938f;
                if (fastScroller2 == null) {
                    kotlin.jvm.internal.l.m("fastScroller");
                    throw null;
                }
                FastScroller.d scrollListener = fastScroller2.getScrollListener();
                kotlin.jvm.internal.l.d(scrollListener);
                exclusiveViewPoolEpoxyRecyclerView.j(scrollListener);
            }
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
        super.onStop();
        com.apple.android.music.download.controller.a.u(y1().f38662c);
        PageRenderEvent pageRenderEvent = this.metricsPageRenderEvent;
        if (pageRenderEvent != null) {
            com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
            pageRenderEvent.collectData();
            com.apple.android.music.metrics.f.f().d(pageRenderEvent);
        }
        if (E1()) {
            FastScroller fastScroller = this.f38938f;
            if (fastScroller == null) {
                kotlin.jvm.internal.l.m("fastScroller");
                throw null;
            }
            if (fastScroller.getScrollListener() != null) {
                ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f38936e;
                if (exclusiveViewPoolEpoxyRecyclerView == null) {
                    kotlin.jvm.internal.l.m("recyclerView");
                    throw null;
                }
                FastScroller fastScroller2 = this.f38938f;
                if (fastScroller2 == null) {
                    kotlin.jvm.internal.l.m("fastScroller");
                    throw null;
                }
                FastScroller.d scrollListener = fastScroller2.getScrollListener();
                kotlin.jvm.internal.l.d(scrollListener);
                exclusiveViewPoolEpoxyRecyclerView.l0(scrollListener);
            }
        }
        B1().syncPlaylistToCloud();
        AbstractC6131tb abstractC6131tb = this.f38934d;
        if (abstractC6131tb == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        abstractC6131tb.f73569e0.f70981b0.clearFocus();
        AbstractC6131tb abstractC6131tb2 = this.f38934d;
        if (abstractC6131tb2 != null) {
            abstractC6131tb2.f73573i0.f70981b0.clearFocus();
        } else {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.I0.b
    public final void onTitleViewScrolled(int i10, float f10) {
        ObjectAnimator objectAnimator;
        com.apple.android.music.common.I0.b bVar = this.titleScrollCallback;
        if (bVar != null) {
            bVar.onTitleViewScrolled(i10, f10);
        }
        AbstractC6131tb abstractC6131tb = this.f38934d;
        if (abstractC6131tb == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        View view = abstractC6131tb.f73573i0.f30564d;
        kotlin.jvm.internal.l.f(view, "getRoot(...)");
        AbstractC6131tb abstractC6131tb2 = this.f38934d;
        if (abstractC6131tb2 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        ConstraintLayout collectionSearchViewContent = abstractC6131tb2.f73573i0.f70977X;
        kotlin.jvm.internal.l.f(collectionSearchViewContent, "collectionSearchViewContent");
        if (view.getVisibility() == 0 && f10 > 0.0f && collectionSearchViewContent.getTranslationY() == 0.0f && (((objectAnimator = this.f38918L) == null || !objectAnimator.isStarted()) && !F1())) {
            Object tag = collectionSearchViewContent.getTag(R.id.original_height);
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            if (num != null) {
                u1(num.intValue(), false);
            }
        }
        if (E1()) {
            FastScroller fastScroller = this.f38938f;
            if (fastScroller == null) {
                kotlin.jvm.internal.l.m("fastScroller");
                throw null;
            }
            fastScroller.setActivated(f10 >= 1.0f);
            FastScroller fastScroller2 = this.f38938f;
            if (fastScroller2 != null) {
                fastScroller2.setVisibility(f10 < 1.0f ? 8 : 0);
            } else {
                kotlin.jvm.internal.l.m("fastScroller");
                throw null;
            }
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onUndoRemoveFromLibraryEvent(UndoRemoveFromLibraryEvent event) {
        kotlin.jvm.internal.l.g(event, "event");
        y1().i(event);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        if (p202ja.T0.c()) {
            return;
        }
        getMainViewModel().getLiveStatusBarHeight().observe(getViewLifecycleOwner(), new PlaylistFragment$sam$androidx_lifecycle_Observer$0(new O.g1(this, 3)));
        AbstractC6131tb abstractC6131tb = this.f38934d;
        if (abstractC6131tb != null) {
            abstractC6131tb.f73564Z.f71145Y.setOnClickListener(new Wa.c(this, 1));
        } else {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void refreshAdapter(int i10) {
        if (i10 < 0) {
            B1().getSelectedItemIds().clear();
            L1();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void refreshViews() {
        J1();
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
        initLoadContent();
        L1();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(com.apple.android.music.common.v0 newFavoriteStateItem) {
        kotlin.jvm.internal.l.g(newFavoriteStateItem, "newFavoriteStateItem");
        L1();
        Playlist data = B1().getData();
        if (data != null && data.isFavoritePlaylist() && newFavoriteStateItem.f41791b == 1) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            AppleMusicApplication.a.c().l(MediaLibrary.g.UserInitiatedPoll, null, null);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadViews() {
        L1();
    }

    @Override // com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.InterfaceC3259b
    public final void startAddMusicMode() {
        Playlist data;
        LibraryAttributes libraryAttributes;
        LibraryAttributes libraryAttributes2;
        B1().syncPlaylistToCloud();
        M1();
        ((ActivityViewModel) androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(ActivityViewModel.class), new r(), new s(), new t()).getValue()).initializeSubsessionTrackCount();
        setAddMusicMode(true);
        Bundle bundle = new Bundle();
        DialogHostFragmentKt.b(bundle);
        bundle.putInt("intent_start_navigation_tab", R.id.top_level_library_page);
        if (B1().getData() == null || (data = B1().getData()) == null || (libraryAttributes = data.getLibraryAttributes()) == null || !libraryAttributes.getInMyLibrary()) {
            Long persistentId = B1().getPersistentId();
            if (persistentId != null) {
                bundle.putLong("intent_key_edit_playlist_item_id", persistentId.longValue());
            }
        } else {
            Playlist data2 = B1().getData();
            if (data2 != null && (libraryAttributes2 = data2.getLibraryAttributes()) != null) {
                bundle.putLong("intent_key_edit_playlist_item_id", libraryAttributes2.getPersistentId());
            }
        }
        bundle.putSerializable("intent_key_suggested_tracks_impressions", B1().getSuggestionsDataImpressions());
        if (B1().getData() != null) {
            Playlist data3 = B1().getData();
            bundle.putSerializable("intent_key_edit_playlist_item", data3 != null ? data3.toCollectionItemView(null, false) : null);
            Playlist data4 = B1().getData();
            bundle.putBoolean("intent_key_is_editing_collaboration_playlist", data4 != null && data4.isCollaborated());
        }
        J9.a playlistSession = B1().getPlaylistSession();
        if (playlistSession != null) {
            bundle.putInt("intent_key_playlist_track_count", playlistSession.numOfItems());
        }
        M9.p.p(E1.M.g(this), R.id.action_add_music, bundle, null, null, 12);
    }

    public final ObjectAnimator u1(int i10, boolean z10) {
        AbstractC6131tb abstractC6131tb = this.f38934d;
        ObjectAnimator objectAnimatorOfFloat = null;
        if (abstractC6131tb == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        View view = abstractC6131tb.f73573i0.f30564d;
        kotlin.jvm.internal.l.f(view, "getRoot(...)");
        AbstractC6131tb abstractC6131tb2 = this.f38934d;
        if (abstractC6131tb2 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        ConstraintLayout collectionSearchViewContent = abstractC6131tb2.f73573i0.f70977X;
        kotlin.jvm.internal.l.f(collectionSearchViewContent, "collectionSearchViewContent");
        if (z10 && this.f38945y) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(collectionSearchViewContent, (Property<ConstraintLayout, Float>) View.TRANSLATION_Y, -i10, 0.0f);
            objectAnimatorOfFloat.setDuration(250L);
            objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            objectAnimatorOfFloat.addListener(new M1(view, this));
            objectAnimatorOfFloat.start();
        } else if (view.getVisibility() == 0) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(collectionSearchViewContent, (Property<ConstraintLayout, Float>) View.TRANSLATION_Y, 0.0f, -i10);
            objectAnimatorOfFloat.setDuration(150L);
            objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
            objectAnimatorOfFloat.addListener(new N1(view, this));
            objectAnimatorOfFloat.start();
        }
        this.f38918L = objectAnimatorOfFloat;
        return objectAnimatorOfFloat;
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void uncheckCheckboxItemAtPosition(String str, int i10) {
        MediaEntity itemAtPos;
        isAddMusicMode();
        if (!isAddMusicMode() || i10 == -1 || (itemAtPos = B1().getItemAtPos(i10)) == null || !kotlin.jvm.internal.l.c(itemAtPos.getId(), str)) {
            return;
        }
        PlaylistPageController playlistPageController = this.f38940g;
        if (playlistPageController == null) {
            kotlin.jvm.internal.l.m("playlistPageController");
            throw null;
        }
        if (playlistPageController.getPlaylist() != null) {
            PlaylistPageController playlistPageController2 = this.f38940g;
            if (playlistPageController2 == null) {
                kotlin.jvm.internal.l.m("playlistPageController");
                throw null;
            }
            Playlist playlist = playlistPageController2.getPlaylist();
            if (playlist != null) {
                e eVar = this.f38941h;
                if (eVar != null) {
                    eVar.a(itemAtPos, playlist, i10);
                } else {
                    kotlin.jvm.internal.l.m("playlistCallback");
                    throw null;
                }
            }
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void updatePlaybackState(int i10) {
        MediaEntity itemPreviewed;
        super.updatePlaybackState(i10);
        if (i10 == 1 && B1().isPreviewPlaybackInProgress() && (itemPreviewed = B1().getItemPreviewed()) != null) {
            e eVar = this.f38941h;
            if (eVar == null) {
                kotlin.jvm.internal.l.m("playlistCallback");
                throw null;
            }
            eVar.k(itemPreviewed);
        }
        if (B1().updatePlaybackItemState(B1().getPlaybackStoreId(), i10)) {
            J1();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void updatePlaybackTrack(String str, long j10) {
        if (str == null || Gj.A.Q(str) || ((int) j10) == -1) {
            return;
        }
        if (!kotlin.jvm.internal.l.c(getCurrentPlaybackId(), B1().getPlaybackStoreId())) {
            getCurrentPlaybackState();
            boolean zUpdatePlaybackItemState = B1().updatePlaybackItemState(B1().getPlaybackStoreId(), 2);
            B1().setPlaybackStoreId(getCurrentPlaybackId());
            if (B1().updatePlaybackItemState(str, getCurrentPlaybackState()) || zUpdatePlaybackItemState) {
                J1();
            }
        }
        super.updatePlaybackTrack(str, j10);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0043 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0045  */
    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    /* JADX WARN: Code duplicated, block: B:21:0x0066  */
    /* JADX WARN: Code duplicated, block: B:23:0x006a  */
    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bd  */
    public final void v1(p258m7.f fVar, boolean z10) {
        AbstractC6131tb abstractC6131tb;
        m7.c.a aVar;
        AbstractC6131tb abstractC6131tb2;
        p258m7.d dVarA = fVar.a();
        if (isAddMusicMode()) {
            return;
        }
        AbstractC6131tb abstractC6131tb3 = this.f38934d;
        if (abstractC6131tb3 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        Drawable background = abstractC6131tb3.f73570f0.getBackground();
        ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
        int color = colorDrawable != null ? colorDrawable.getColor() : requireContext().getColor(R.color.background_color);
        if (color == fVar.b()) {
            int i10 = p258m7.f.f65148k;
            if (color == m7.f.a.d().b()) {
                if (z10) {
                    aVar = p258m7.c.f65114g;
                    abstractC6131tb2 = this.f38934d;
                    if (abstractC6131tb2 != null) {
                        kotlin.jvm.internal.l.m("mBinding");
                        throw null;
                    }
                    CoordinatorLayout playlistFragmentContainer = abstractC6131tb2.f73570f0;
                    kotlin.jvm.internal.l.f(playlistFragmentContainer, "playlistFragmentContainer");
                    int iB = fVar.b();
                    aVar.getClass();
                    m7.c.a.a(playlistFragmentContainer, color, iB).addListener(new c(fVar));
                } else {
                    abstractC6131tb = this.f38934d;
                    if (abstractC6131tb != null) {
                        kotlin.jvm.internal.l.m("mBinding");
                        throw null;
                    }
                    abstractC6131tb.f73570f0.setBackgroundColor(fVar.b());
                    getFloatingElementsViewModel().propagate(fVar);
                }
            }
        } else if (z10) {
            aVar = p258m7.c.f65114g;
            abstractC6131tb2 = this.f38934d;
            if (abstractC6131tb2 != null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            CoordinatorLayout playlistFragmentContainer2 = abstractC6131tb2.f73570f0;
            kotlin.jvm.internal.l.f(playlistFragmentContainer2, "playlistFragmentContainer");
            int iB2 = fVar.b();
            aVar.getClass();
            m7.c.a.a(playlistFragmentContainer2, color, iB2).addListener(new c(fVar));
        } else {
            abstractC6131tb = this.f38934d;
            if (abstractC6131tb != null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            abstractC6131tb.f73570f0.setBackgroundColor(fVar.b());
            getFloatingElementsViewModel().propagate(fVar);
        }
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f38936e;
        if (exclusiveViewPoolEpoxyRecyclerView == null) {
            kotlin.jvm.internal.l.m("recyclerView");
            throw null;
        }
        exclusiveViewPoolEpoxyRecyclerView.setBackgroundColor(0);
        AbstractC6131tb abstractC6131tb4 = this.f38934d;
        if (abstractC6131tb4 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        abstractC6131tb4.f73566b0.setBackgroundColor(0);
        w1(fVar);
        FastScroller fastScroller = this.f38938f;
        if (fastScroller == null) {
            kotlin.jvm.internal.l.m("fastScroller");
            throw null;
        }
        int i11 = dVarA.f65124a;
        View bubble = fastScroller.getBubble();
        if (bubble != null) {
            ImageView imageView = bubble instanceof ImageView ? (ImageView) bubble : null;
            if (imageView != null) {
                imageView.setColorFilter(i11, PorterDuff.Mode.SRC_IN);
            }
        }
    }

    public final void w1(p258m7.f fVar) {
        float dimension = getResources().getDimension(R.dimen.corner_radius_l);
        m7.f.b bVarA = m7.f.b.a.a(fVar.d());
        int i10 = (int) (1 * getResources().getDisplayMetrics().density);
        PlaylistPageController playlistPageController = this.f38940g;
        if (playlistPageController == null) {
            kotlin.jvm.internal.l.m("playlistPageController");
            throw null;
        }
        boolean isInSearchMode = playlistPageController.getIsInSearchMode();
        AbstractC6131tb abstractC6131tb = this.f38934d;
        if (abstractC6131tb == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        p338q8.R1 nonUberSearchFilter = abstractC6131tb.f73569e0;
        kotlin.jvm.internal.l.f(nonUberSearchFilter, "nonUberSearchFilter");
        x1(nonUberSearchFilter, fVar, isInSearchMode, false);
        AbstractC6131tb abstractC6131tb2 = this.f38934d;
        if (abstractC6131tb2 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        abstractC6131tb2.f73566b0.setBackgroundColor(isInSearchMode ? fVar.b() : 0);
        AbstractC6131tb abstractC6131tb3 = this.f38934d;
        if (abstractC6131tb3 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        ConstraintLayout constraintLayout = abstractC6131tb3.f73569e0.f70977X;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dimension);
        int i11 = bVarA.f65151a;
        gradientDrawable.setColor(i11);
        int i12 = bVarA.f65152b;
        gradientDrawable.setStroke(i10, i12);
        PorterDuff.Mode mode = bVarA.f65153c;
        gradientDrawable.setColorFilter(new PorterDuffColorFilter(i11, mode));
        constraintLayout.setBackground(gradientDrawable);
        constraintLayout.setClipToOutline(true);
        ViewOutlineProvider viewOutlineProvider = ViewOutlineProvider.BACKGROUND;
        constraintLayout.setOutlineProvider(viewOutlineProvider);
        AbstractC6131tb abstractC6131tb4 = this.f38934d;
        if (abstractC6131tb4 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        p338q8.R1 uberSearchFilter = abstractC6131tb4.f73573i0;
        kotlin.jvm.internal.l.f(uberSearchFilter, "uberSearchFilter");
        x1(uberSearchFilter, fVar, isInSearchMode, true);
        if (isInSearchMode) {
            AbstractC6131tb abstractC6131tb5 = this.f38934d;
            if (abstractC6131tb5 == null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            abstractC6131tb5.f73573i0.f30564d.setBackgroundColor(fVar.b());
        }
        AbstractC6131tb abstractC6131tb6 = this.f38934d;
        if (abstractC6131tb6 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        Drawable background = abstractC6131tb6.f73573i0.f70977X.getBackground();
        GradientDrawable gradientDrawable2 = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable2 == null) {
            gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadius(dimension);
            AbstractC6131tb abstractC6131tb7 = this.f38934d;
            if (abstractC6131tb7 == null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            abstractC6131tb7.f73573i0.f70977X.setBackground(gradientDrawable2);
        }
        if (isInSearchMode) {
            gradientDrawable2.setColor(i11);
            gradientDrawable2.setStroke(i10, i12);
            gradientDrawable2.setColorFilter(new PorterDuffColorFilter(i11, mode));
        } else {
            gradientDrawable2.setColor(requireContext().getColor(R.color.collection_search_filter_uber_background));
            gradientDrawable2.setStroke(0, 0);
            gradientDrawable2.setColorFilter(null);
        }
        AbstractC6131tb abstractC6131tb8 = this.f38934d;
        if (abstractC6131tb8 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        ConstraintLayout constraintLayout2 = abstractC6131tb8.f73573i0.f70977X;
        constraintLayout2.setClipToOutline(true);
        constraintLayout2.setOutlineProvider(viewOutlineProvider);
    }

    public final void x1(p338q8.R1 r10, p258m7.f fVar, boolean z10, boolean z11) {
        int iB = fVar.b();
        p258m7.d dVarA = fVar.a();
        if (z11 && !z10) {
            int color = requireContext().getColor(R.color.white);
            r10.f70979Z.setImageTintList(ColorStateList.valueOf(color));
            r10.f70979Z.setImageTintMode(PorterDuff.Mode.SRC_IN);
            CustomTextView customTextView = r10.f70978Y;
            customTextView.setHintTextColor(color);
            customTextView.setTextColor(color);
            return;
        }
        int iA = com.apple.android.music.utils.F.a(iB, dVarA.f65129f, fVar.d());
        r10.f70978Y.setHintTextColor(iA);
        int i10 = p258m7.f.f65148k;
        boolean zD = fVar.d();
        new TextView[]{r10.f70978Y}[0].setTextColor(com.apple.android.music.utils.F.a(dVarA.f65129f, iB, zD));
        int i11 = dVarA.f65126c;
        ImageView imageView = r10.f70979Z;
        if (!z10) {
            m7.f.a.a(fVar.d(), i11, iB, imageView);
            return;
        }
        CustomSearchView customSearchView = r10.f70981b0;
        EditText editText = (EditText) customSearchView.findViewById(R.id.search_src_text);
        if (editText != null) {
            editText.setTextDirection(2);
            editText.setTextAlignment(2);
            editText.setHintTextColor(iA);
            new TextView[]{editText}[0].setTextColor(com.apple.android.music.utils.F.a(i11, iB, fVar.d()));
        }
        ImageView imageView2 = (ImageView) customSearchView.findViewById(R.id.search_close_btn);
        if (imageView2 != null) {
            m7.f.a.a(fVar.d(), i11, iB, imageView2);
        }
        m7.f.a.a(fVar.d(), i11, iB, imageView);
    }

    public final B y1() {
        return (B) this.f38942j.getValue();
    }

    public final p258m7.f z1() {
        p258m7.f colorScheme = B1().getColorScheme();
        if (colorScheme != null) {
            return colorScheme;
        }
        int i10 = p258m7.f.f65148k;
        return m7.f.a.d();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final com.apple.android.music.common.I0.b getCallback() {
        return this;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p258m7.f f38948b;

        public c(p258m7.f fVar) {
            this.f38948b = fVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            a aVar = PlaylistFragment.f38916g0;
            PlaylistFragment.this.getFloatingElementsViewModel().propagate(this.f38948b);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Q9.f f38950a;

        public f(Q9.f fVar) {
            this.f38950a = fVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.f38950a.invoke();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C3095i f38951a;

        public g(C3095i c3095i) {
            this.f38951a = c3095i;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.f38951a.invoke();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Q9.f f38952a;

        public h(Q9.f fVar) {
            this.f38952a = fVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.f38952a.invoke();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements Animator.AnimatorListener {
        public i() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            AbstractC6131tb abstractC6131tb = PlaylistFragment.this.f38934d;
            if (abstractC6131tb == null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            ComposeView floatingAppBarContainer = abstractC6131tb.f73568d0;
            kotlin.jvm.internal.l.f(floatingAppBarContainer, "floatingAppBarContainer");
            floatingAppBarContainer.setVisibility(0);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j implements Animator.AnimatorListener {
        public j() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            AbstractC6131tb abstractC6131tb = PlaylistFragment.this.f38934d;
            if (abstractC6131tb == null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            ComposeView floatingAppBarContainer = abstractC6131tb.f73568d0;
            kotlin.jvm.internal.l.f(floatingAppBarContainer, "floatingAppBarContainer");
            floatingAppBarContainer.setVisibility(0);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }
}
