package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8535l;
import ai.C8537n;
import ai.C8541r;
import ai.C8543t;
import ai.EnumC8536m;
import ai.InterfaceC8527d;
import ai.InterfaceC8534k;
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
import androidx.compose.p555ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.C8878g;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.paging.AbstractC9299T;
import androidx.paging.C9338q;
import androidx.recyclerview.widget.C9451t;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bb.C9907a;
import bb.ViewOnClickListenerC9910d;
import bi.C10076o;
import com.airbnb.epoxy.C10395M;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.collection.mediaapi.viewmodel.C11155i;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11152f;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11154h;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel;
import com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11507I0;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.activity.C11795c;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.C11934a;
import com.apple.android.music.common.views.C12151p;
import com.apple.android.music.common.views.C12153q;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.library.FastScroller;
import com.apple.android.music.library3.C12957W;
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
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.C13335f;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.playback.player.fastplayback.FastPlaybackCache;
import com.apple.android.music.search.C14662f;
import com.apple.android.music.social.lightidentity.JoinSocialSessionModel;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import com.apple.android.music.viewmodel.InterfaceC15614a;
import com.apple.android.music.viewmodel.InterfaceC15617d;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p046C2.C0479e;
import p047C3.C0532k;
import p060Cg.C0638a;
import p064Ck.C0720v;
import p064Ck.C0721v0;
import p066D0.C0737g;
import p075D9.ViewOnClickListenerC0831h;
import p083Dh.InterfaceC0870b;
import p083Dh.InterfaceC0875g;
import p087E.C0911a;
import p089E1.C0953M;
import p1000zh.AbstractC25923i;
import p105Eh.EnumC1101b;
import p126Fh.C1434a;
import p134G4.C1505A;
import p138G8.C1601v;
import p149Gj.C1708A;
import p151H0.C1852h;
import p151H0.C1853i;
import p167Hh.C1976i;
import p181Ia.C2347d;
import p195J3.C2446B;
import p201J9.InterfaceC2854a;
import p212K.C2993a0;
import p212K.C3024k1;
import p230Kh.C3328i;
import p230Kh.C3336q;
import p262M9.C3671p;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.C4111l;
import p292Nj.InterfaceC4052G;
import p293O.C4214g1;
import p298O4.C4346C;
import p306Oc.C4446c;
import p345Q9.C4762f;
import p347Qb.C4777a;
import p377S.C5570Z;
import p388Sa.C5795d;
import p389Sb.C5894K1;
import p389Sb.C6121p5;
import p467W9.C7430b;
import p468Wa.ViewOnClickListenerC7433c;
import p485X8.C7745u;
import p485X8.ViewOnClickListenerC7690F;
import p566b8.C9848c;
import p567b9.C9888i;
import p568bc.C9920e;
import p669h8.C18884a;
import p694ic.C19137a;
import p712ja.C19403T0;
import p763m7.C20584c;
import p763m7.C20585d;
import p763m7.C20587f;
import p766mb.C20602b;
import p788o3.C21044b;
import p792o7.C21059B;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p808p1.InterfaceC21454i1;
import p829q8.AbstractC22159R1;
import p829q8.AbstractC22656tb;
import p865s3.AbstractC23015a;
import p881t8.InterfaceC23302c;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24877V;
import p979yh.C25431a;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\f²\u0006\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u00058\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u00058\nX\u008a\u0084\u0002²\u0006\u0012\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010\u000b\u001a\u00020\n8\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$b;", "<init>", "()V", "Lcom/apple/android/music/mediaapi/models/Playlist;", Relationship.PLAYLIST_RELATIONSHIP_KEY, "", "LBa/C$d;", "accumulator", "Lcom/apple/android/music/common/ActivityViewModel;", "activityVm", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlaylistFragment extends BaseActivityFragment implements PlaylistPageController.InterfaceC10717b {

    /* JADX INFO: renamed from: g0 */
    public static final C10894a f40088g0 = new C10894a(Integer.TYPE, "paddingTop");

    /* JADX INFO: renamed from: H */
    public boolean f40089H;

    /* JADX INFO: renamed from: L */
    public ObjectAnimator f40090L;

    /* JADX INFO: renamed from: M */
    public boolean f40091M;

    /* JADX INFO: renamed from: Q */
    public C4059J0 f40092Q;

    /* JADX INFO: renamed from: T */
    public C4059J0 f40093T;

    /* JADX INFO: renamed from: U */
    public C1976i f40094U;

    /* JADX INFO: renamed from: V */
    public final Handler f40095V;

    /* JADX INFO: renamed from: W */
    public final C8543t f40096W;

    /* JADX INFO: renamed from: X */
    public final C10906m f40097X;

    /* JADX INFO: renamed from: Y */
    public final C10959b f40098Y;

    /* JADX INFO: renamed from: Z */
    public final C10963c f40099Z;

    /* JADX INFO: renamed from: a */
    public String f40100a;

    /* JADX INFO: renamed from: a0 */
    public final C10967d f40101a0;

    /* JADX INFO: renamed from: b */
    public HashMap<String, Object> f40102b;

    /* JADX INFO: renamed from: b0 */
    public final C10971e f40103b0;

    /* JADX INFO: renamed from: c */
    public View f40104c;

    /* JADX INFO: renamed from: c0 */
    public final C7745u f40105c0;

    /* JADX INFO: renamed from: d */
    public AbstractC22656tb f40106d;

    /* JADX INFO: renamed from: d0 */
    public final C8543t f40107d0;

    /* JADX INFO: renamed from: e */
    public ExclusiveViewPoolEpoxyRecyclerView f40108e;

    /* JADX INFO: renamed from: e0 */
    public final C10813E1 f40109e0;

    /* JADX INFO: renamed from: f */
    public FastScroller f40110f;

    /* JADX INFO: renamed from: f0 */
    public final C10835L1 f40111f0;

    /* JADX INFO: renamed from: g */
    public PlaylistPageController f40112g;

    /* JADX INFO: renamed from: h */
    public C10898e f40113h;

    /* JADX INFO: renamed from: j */
    public final C8543t f40114j = C8535l.m11031b(new C4346C(this, 1));

    /* JADX INFO: renamed from: k */
    public boolean f40115k;

    /* JADX INFO: renamed from: l */
    public final C9163d0 f40116l;

    /* JADX INFO: renamed from: x */
    public C9848c f40117x;

    /* JADX INFO: renamed from: y */
    public boolean f40118y;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10894a extends Property<View, Integer> {
        @Override // android.util.Property
        public final Integer get(View view) {
            View view2 = view;
            C19981l.m26525g(view2, "view");
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, Integer num) {
            View view2 = view;
            int iIntValue = num.intValue();
            C19981l.m26525g(view2, "view");
            view2.setPadding(view2.getPaddingLeft(), iIntValue, view2.getPaddingRight(), view2.getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C10895b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f40119a;

        static {
            int[] iArr = new int[EnumC11154h.values().length];
            try {
                iArr[EnumC11154h.EMPTY_PERSONALMIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC11154h.TRACKACTION_ML_NOT_READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC11154h.TRACKACTION_SHOW_UPSELL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC11154h.CONTAINER_REMOVED_FROM_LIB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC11154h.GENERIC_ERROR_WITH_RETRY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC11154h.COLLAB_JOIN_ERROR_MAX_USERS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC11154h.COLLAB_JOIN_ERROR_MAX_PENDING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC11154h.COLLAB_JOIN_ERROR_EXPIRED_INVITATION.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC11154h.COLLAB_JOIN_ERROR_UNAVAILABLE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC11154h.COLLAB_JOIN_ERROR_GENERIC.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC11154h.COLLAB_JOIN_ERROR_U13.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            f40119a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10897d<T, R> implements InterfaceC0875g {
        public C10897d() {
        }

        @Override // p083Dh.InterfaceC0875g
        /* JADX INFO: renamed from: apply */
        public final Object mo32311apply(Object obj) {
            C14662f.a searchQueryEvent = (C14662f.a) obj;
            C19981l.m26525g(searchQueryEvent, "searchQueryEvent");
            C10894a c10894a = PlaylistFragment.f40088g0;
            String str = searchQueryEvent.f50200a;
            String string = str != null ? C1708A.m2880k0(str).toString() : null;
            PlaylistFragment playlistFragment = PlaylistFragment.this;
            playlistFragment.f40095V.post(new RunnableC10920Q1(string, 0, playlistFragment));
            return C3328i.f11205a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10898e extends C21059B {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10898e(PlaylistViewModel playlistViewModel, InterfaceC9131C interfaceC9131C, boolean z10, InterfaceC2854a interfaceC2854a, C9848c c9848c) {
            super(playlistViewModel, interfaceC9131C, z10, interfaceC2854a, c9848c);
            C19981l.m26522d(interfaceC9131C);
        }

        @Override // p792o7.C21059B, p792o7.InterfaceC21058A
        /* JADX INFO: renamed from: e */
        public final void mo15453e(MediaEntity item) {
            LibraryAttributes itemLibraryAttributes;
            Long persistentId;
            LibraryAttributes libraryAttributes;
            C19981l.m26525g(item, "item");
            C10894a c10894a = PlaylistFragment.f40088g0;
            PlaylistFragment playlistFragment = PlaylistFragment.this;
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 != null) {
                if (((C10503a) mediaLibraryM15114d0).isReady()) {
                    PlaylistPageController playlistPageController = playlistFragment.f40112g;
                    if (playlistPageController == null) {
                        C19981l.m26531m("playlistPageController");
                        throw null;
                    }
                    Playlist playlist = playlistPageController.getPlaylist();
                    boolean z10 = false;
                    if (playlist != null && (libraryAttributes = playlist.getLibraryAttributes()) != null && libraryAttributes.getInMyLibrary()) {
                        z10 = true;
                    }
                    playlistFragment.m15531B1().getData();
                    if (playlistFragment.m15531B1().getData() == null || z10) {
                        return;
                    }
                    Playlist data = playlistFragment.m15531B1().getData();
                    if (data != null) {
                        data.getTitle();
                    }
                    Playlist data2 = playlistFragment.m15531B1().getData();
                    if (data2 != null) {
                        data2.getId();
                    }
                    Playlist data3 = playlistFragment.m15531B1().getData();
                    if (data3 != null) {
                        data3.getPersistentId();
                    }
                    PlaylistPageController playlistPageController2 = playlistFragment.f40112g;
                    if (playlistPageController2 == null) {
                        C19981l.m26531m("playlistPageController");
                        throw null;
                    }
                    Playlist playlist2 = playlistPageController2.getPlaylist();
                    if (playlist2 == null || (itemLibraryAttributes = playlist2.getLibraryAttributes()) == null) {
                        PlaylistPageController playlistPageController3 = playlistFragment.f40112g;
                        if (playlistPageController3 == null) {
                            C19981l.m26531m("playlistPageController");
                            throw null;
                        }
                        Playlist playlist3 = playlistPageController3.getPlaylist();
                        itemLibraryAttributes = new ItemLibraryAttributes((playlist3 == null || (persistentId = playlist3.getPersistentId()) == null) ? 0L : persistentId.longValue());
                    }
                    itemLibraryAttributes.setInMyLibrary(true);
                    itemLibraryAttributes.setActionButtonState(itemLibraryAttributes.getIsDownloaded() ? 3 : 1);
                    PlaylistPageController playlistPageController4 = playlistFragment.f40112g;
                    if (playlistPageController4 == null) {
                        C19981l.m26531m("playlistPageController");
                        throw null;
                    }
                    Playlist playlist4 = playlistPageController4.getPlaylist();
                    if (playlist4 != null) {
                        playlist4.setLibraryAttributes(itemLibraryAttributes);
                    }
                    PlaylistPageController playlistPageController5 = playlistFragment.f40112g;
                    if (playlistPageController5 != null) {
                        playlistPageController5.requestModelBuild();
                    } else {
                        C19981l.m26531m("playlistPageController");
                        throw null;
                    }
                }
            }
        }

        @Override // p792o7.C21059B, p792o7.InterfaceC21058A
        /* JADX INFO: renamed from: m */
        public final void mo15454m() {
            C10894a c10894a = PlaylistFragment.f40088g0;
            Bundle bundle = new Bundle();
            DialogHostFragmentKt.m15259b(bundle);
            C3671p.m5699p(C0953M.m1666g(PlaylistFragment.this), R.id.downloading_fragment, bundle, null, null, 12);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$onCollabUpsell$1", m24904f = "PlaylistFragment.kt", m24905l = {2487, 2487}, m24906m = "invokeSuspend")
    public static final class C10904k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40129a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f40130b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ EnumC11152f f40132d;

        /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$k$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f40133a;

            static {
                int[] iArr = new int[EnumC11152f.values().length];
                try {
                    iArr[EnumC11152f.APPROVE_COLLAB_REQUEST.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC11152f.JOIN_UPSELL_OPENINVITATION.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC11152f.JOIN_UPSELL_CLOSEINVITATION.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC11152f.INVITATION_UPSELL.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f40133a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10904k(EnumC11152f enumC11152f, Continuation<? super C10904k> continuation) {
            super(2, continuation);
            this.f40132d = enumC11152f;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C10904k c10904k = PlaylistFragment.this.new C10904k(this.f40132d, continuation);
            c10904k.f40130b = obj;
            return c10904k;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C10904k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4052G interfaceC4052G;
            InterfaceC4052G interfaceC4052G2;
            boolean z10;
            Bundle bundle;
            PlaylistFragment playlistFragment;
            Playlist data;
            DialogFragment approveCollabUpsellFragment;
            String title;
            EnumC11152f enumC11152f;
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
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i12 = this.f40129a;
            if (i12 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G3 = (InterfaceC4052G) this.f40130b;
                this.f40130b = interfaceC4052G3;
                this.f40129a = 1;
                Object objM25718f = C19403T0.m25718f(this);
                if (objM25718f != enumC18475a) {
                    interfaceC4052G = interfaceC4052G3;
                    obj = objM25718f;
                }
                return enumC18475a;
            }
            if (i12 == 1) {
                interfaceC4052G = (InterfaceC4052G) this.f40130b;
                C8541r.m11034b(obj);
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4052G2 = (InterfaceC4052G) this.f40130b;
                C8541r.m11034b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                interfaceC4052G = interfaceC4052G2;
                interfaceC4052G2 = interfaceC4052G;
                z10 = true;
            } else {
                z10 = false;
            }
            playlistFragment = PlaylistFragment.this;
            bundle = new Bundle(playlistFragment.getArguments());
            data = playlistFragment.m15531B1().getData();
            approveCollabUpsellFragment = null;
            if (data != null) {
                title = data.getTitle();
            } else {
                title = null;
            }
            bundle.putString("titleOfPage", title);
            enumC11152f = this.f40132d;
            bundle.putString("collab_upsell_type", enumC11152f.name());
            bundle.putString("collab_url", playlistFragment.m15531B1().getUrl());
            data2 = playlistFragment.m15531B1().getData();
            if (data2 != null) {
                id2 = data2.getId();
            } else {
                id2 = null;
            }
            bundle.putString("adamId", id2);
            data3 = playlistFragment.m15531B1().getData();
            if (data3 != null && (persistentId = data3.getPersistentId()) != null) {
                bundle.putLong("medialibrary_pid", persistentId.longValue());
            }
            data4 = playlistFragment.m15531B1().getData();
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
            i10 = a.f40133a[enumC11152f.ordinal()];
            if (i10 != 1) {
                approveCollabUpsellFragment = new ApproveCollabUpsellFragment();
                approveCollabUpsellFragment.setArguments(bundle);
            } else if (i10 != 2 || i10 == 3) {
                approveCollabUpsellFragment = new JoinCollabUpsellFragment();
                approveCollabUpsellFragment.setArguments(bundle);
            } else {
                if (i10 != 4) {
                    throw new C8537n();
                }
                Playlist data5 = playlistFragment.m15531B1().getData();
                LibraryAttributes libraryAttributes2 = data5 != null ? data5.getLibraryAttributes() : null;
                PlaylistLibraryAttributes playlistLibraryAttributes2 = libraryAttributes2 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes2 : null;
                long nonCollaborativeTracksCount2 = playlistLibraryAttributes2 != null ? playlistLibraryAttributes2.getNonCollaborativeTracksCount() : 0L;
                C10894a c10894a = PlaylistFragment.f40088g0;
                if (nonCollaborativeTracksCount2 > 0) {
                    C11378b.c cVar = new C11378b.c();
                    cVar.f41406a = playlistFragment.getString(R.string.collab_start_playlist_has_uploaded_title);
                    cVar.f41407b = playlistFragment.getString(R.string.collab_start_playlist_has_uploaded_message);
                    cVar.f41408c = C10076o.m14386p(new C11378b.d(playlistFragment.getString(R.string.cancel), null), new C11378b.d(playlistFragment.getString(R.string.btn_continue), new ViewOnClickListenerC0831h(playlistFragment, i11)));
                    playlistFragment.showCommonDialog(cVar);
                } else {
                    approveCollabUpsellFragment = new StartCollabUpsellFragment();
                    approveCollabUpsellFragment.setArguments(bundle);
                }
            }
            C10894a c10894a2 = PlaylistFragment.f40088g0;
            Objects.toString(approveCollabUpsellFragment);
            Objects.toString(enumC11152f);
            if (approveCollabUpsellFragment == null) {
                return Unit.f64582a;
            }
            C4054H.m6147f(interfaceC4052G2);
            approveCollabUpsellFragment.show(playlistFragment.getParentFragmentManager(), "JoinSocialSessionFragment_collab_" + enumC11152f);
            if (playlistFragment.m15531B1().getUrl() != null) {
                C15564i c15564i = C15564i.f52666a;
                String url = playlistFragment.m15531B1().getUrl();
                c15564i.getClass();
                uri = Uri.parse(url);
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                builderClearQuery = uri.buildUpon().clearQuery();
                C19981l.m26522d(queryParameterNames);
                for (String str : queryParameterNames) {
                    if (!C19981l.m26521c(str, CarrierLinkQueryParameters.ADAM_ID)) {
                        uri.getQueryParameter(str);
                        builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
                    }
                }
                string = builderClearQuery.build().toString();
                C19981l.m26524f(string, "toString(...)");
                C10894a c10894a3 = PlaylistFragment.f40088g0;
                playlistFragment.m15531B1().setUrl(string);
                arguments = playlistFragment.getArguments();
                if (arguments != null) {
                    arguments.putString("url", string);
                }
            }
            AbstractC8989G parentFragmentManager = playlistFragment.getParentFragmentManager();
            JoinSocialSessionModel.INSTANCE.getClass();
            parentFragmentManager.m12191h0(JoinSocialSessionModel.KEY_UPSELL_API_RESULT, playlistFragment, new C0479e(playlistFragment, 4));
            return Unit.f64582a;
            if (!((Boolean) obj).booleanValue()) {
                this.f40130b = interfaceC4052G;
                this.f40129a = 2;
                obj = C19403T0.m25719g(this);
                if (obj != enumC18475a) {
                    interfaceC4052G2 = interfaceC4052G;
                    if (((Boolean) obj).booleanValue()) {
                        interfaceC4052G = interfaceC4052G2;
                        interfaceC4052G2 = interfaceC4052G;
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                return enumC18475a;
            }
            interfaceC4052G2 = interfaceC4052G;
            z10 = true;
            playlistFragment = PlaylistFragment.this;
            bundle = new Bundle(playlistFragment.getArguments());
            data = playlistFragment.m15531B1().getData();
            approveCollabUpsellFragment = null;
            if (data != null) {
                title = data.getTitle();
            } else {
                title = null;
            }
            bundle.putString("titleOfPage", title);
            enumC11152f = this.f40132d;
            bundle.putString("collab_upsell_type", enumC11152f.name());
            bundle.putString("collab_url", playlistFragment.m15531B1().getUrl());
            data2 = playlistFragment.m15531B1().getData();
            if (data2 != null) {
                id2 = data2.getId();
            } else {
                id2 = null;
            }
            bundle.putString("adamId", id2);
            data3 = playlistFragment.m15531B1().getData();
            if (data3 != null) {
                bundle.putLong("medialibrary_pid", persistentId.longValue());
            }
            data4 = playlistFragment.m15531B1().getData();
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
            i10 = a.f40133a[enumC11152f.ordinal()];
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
            C10894a c10894a4 = PlaylistFragment.f40088g0;
            Objects.toString(approveCollabUpsellFragment);
            Objects.toString(enumC11152f);
            if (approveCollabUpsellFragment == null) {
                return Unit.f64582a;
            }
            C4054H.m6147f(interfaceC4052G2);
            approveCollabUpsellFragment.show(playlistFragment.getParentFragmentManager(), "JoinSocialSessionFragment_collab_" + enumC11152f);
            if (playlistFragment.m15531B1().getUrl() != null) {
                C15564i c15564i2 = C15564i.f52666a;
                String url2 = playlistFragment.m15531B1().getUrl();
                c15564i2.getClass();
                uri = Uri.parse(url2);
                Set<String> queryParameterNames2 = uri.getQueryParameterNames();
                builderClearQuery = uri.buildUpon().clearQuery();
                C19981l.m26522d(queryParameterNames2);
                while (r14.hasNext()) {
                    if (!C19981l.m26521c(str, CarrierLinkQueryParameters.ADAM_ID)) {
                        uri.getQueryParameter(str);
                        builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
                    }
                }
                string = builderClearQuery.build().toString();
                C19981l.m26524f(string, "toString(...)");
                C10894a c10894a5 = PlaylistFragment.f40088g0;
                playlistFragment.m15531B1().setUrl(string);
                arguments = playlistFragment.getArguments();
                if (arguments != null) {
                    arguments.putString("url", string);
                }
            }
            AbstractC8989G parentFragmentManager2 = playlistFragment.getParentFragmentManager();
            JoinSocialSessionModel.INSTANCE.getClass();
            parentFragmentManager2.m12191h0(JoinSocialSessionModel.KEY_UPSELL_API_RESULT, playlistFragment, new C0479e(playlistFragment, 4));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10905l implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public C10905l() {
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C9920e.m14195b(false, C1853i.m3073c(-889680547, true, new C10936T1(PlaylistFragment.this), interfaceC25604n2), interfaceC25604n2, 48, 1);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10906m implements C9848c.a {
        public C10906m() {
        }

        @Override // p566b8.C9848c.a
        /* JADX INFO: renamed from: a */
        public final void mo14168a(float f10) {
            C10894a c10894a = PlaylistFragment.f40088g0;
            PlaylistFragment.this.m15531B1().updatePreviewPlayProgress(f10);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10907n extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C10907n() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return PlaylistFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10908o extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C10907n f40137a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10908o(C10907n c10907n) {
            super(0);
            this.f40137a = c10907n;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f40137a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$p */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10912p extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f40138a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10912p(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f40138a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f40138a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$q */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10913q extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f40139a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10913q(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f40139a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f40139a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$r */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10914r extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C10914r() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return PlaylistFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$s */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10915s extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C10915s() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return PlaylistFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$t */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10917t extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C10917t() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = PlaylistFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [com.apple.android.music.collection.mediaapi.fragment.L1] */
    public PlaylistFragment() {
        C3024k1 c3024k1 = new C3024k1(this, 2);
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C10908o(new C10907n()));
        this.f40116l = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(PlaylistViewModel.class), new C10912p(interfaceC8534kM11030a), new C10913q(interfaceC8534kM11030a), c3024k1);
        this.f40095V = new Handler(Looper.getMainLooper());
        this.f40096W = C8535l.m11031b(new C5795d(2));
        this.f40097X = new C10906m();
        int i10 = 1;
        this.f40098Y = new C10959b(this, i10);
        this.f40099Z = new C10963c(this, i10);
        this.f40101a0 = new C10967d(this, i10);
        this.f40103b0 = new C10971e(this, i10);
        this.f40105c0 = new C7745u(this, 3);
        this.f40107d0 = C8535l.m11031b(new C0721v0(7));
        this.f40109e0 = new C10813E1(this, 0);
        this.f40111f0 = new InterfaceC9141K() { // from class: com.apple.android.music.collection.mediaapi.fragment.L1
            @Override // androidx.lifecycle.InterfaceC9141K
            public final void onChanged(Object obj) {
                EnumC11152f it = (EnumC11152f) obj;
                PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                C19981l.m26525g(it, "it");
                it.toString();
                this.f39949a.m15537H1(it);
            }
        };
    }

    /* JADX INFO: renamed from: N1 */
    public static void m15526N1(AppBarLayout appBarLayout, boolean z10) {
        if (appBarLayout.getVisibility() == 0) {
            ViewGroup.LayoutParams layoutParams = appBarLayout.getLayoutParams();
            CoordinatorLayout.C8847f c8847f = layoutParams instanceof CoordinatorLayout.C8847f ? (CoordinatorLayout.C8847f) layoutParams : null;
            CoordinatorLayout.AbstractC8844c abstractC8844c = c8847f != null ? c8847f.f30910a : null;
            ScrollConfigurableAppBarLayoutBehavior scrollConfigurableAppBarLayoutBehavior = abstractC8844c instanceof ScrollConfigurableAppBarLayoutBehavior ? (ScrollConfigurableAppBarLayoutBehavior) abstractC8844c : null;
            if (scrollConfigurableAppBarLayoutBehavior != null) {
                scrollConfigurableAppBarLayoutBehavior.f40173L = z10;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:169:0x029c  */
    /* JADX WARN: Code duplicated, block: B:194:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:95:0x017f  */
    /* JADX INFO: renamed from: r1 */
    public static void m15527r1(final PlaylistFragment playlistFragment, MediaApiResponse response) {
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
        C19981l.m26525g(response, "response");
        MediaEntity[] data = response.getData();
        response.getFromCache();
        if (data != null) {
            int length = data.length;
        }
        if (data == null || data.length == 0) {
            if (playlistFragment.getF39480e().isShown()) {
                playlistFragment.getF39480e().m16160b();
            }
            if (UtilsKt.m15593b(playlistFragment.m15531B1().getUrl()) && playlistFragment.m15531B1().isPersonalMixError(response.getSources())) {
                playlistFragment.m15531B1().getErrorLiveData().postValue(new C11155i(EnumC11154h.EMPTY_PERSONALMIX));
                new Playlist();
                return;
            } else {
                if (playlistFragment.f40115k) {
                    C0532k.m1028e();
                    return;
                }
                playlistFragment.m15531B1().setForceCacheReload(true);
                playlistFragment.m15531B1().getErrorLiveData().postValue(new C11155i(EnumC11154h.GENERIC_ERROR_WITH_RETRY));
                Unit unit = Unit.f64582a;
                return;
            }
        }
        PlaylistViewModel playlistViewModelM15531B1 = playlistFragment.m15531B1();
        boolean zBooleanValue = false;
        MediaEntity mediaEntity = data[0];
        C19981l.m26523e(mediaEntity, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
        playlistViewModelM15531B1.setData((Playlist) mediaEntity);
        PlaylistPageController playlistPageController = playlistFragment.f40112g;
        if (playlistPageController == null) {
            C19981l.m26531m("playlistPageController");
            throw null;
        }
        if (playlistPageController.getPlaylist() == null) {
            z10 = false;
        } else {
            PlaylistPageController playlistPageController2 = playlistFragment.f40112g;
            if (playlistPageController2 == null) {
                C19981l.m26531m("playlistPageController");
                throw null;
            }
            if (C19981l.m26521c(playlistPageController2.getPlaylist(), playlistFragment.m15531B1().getData())) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        PlaylistViewModel playlistViewModelM15531B2 = playlistFragment.m15531B1();
        Playlist data2 = playlistFragment.m15531B1().getData();
        playlistViewModelM15531B2.setIdsToIndex((data2 == null || (relationships2 = data2.getRelationships()) == null || (relationship3 = relationships2.get("tracks")) == null) ? null : relationship3.getIdsToIndex());
        PlaylistPageController playlistPageController3 = playlistFragment.f40112g;
        if (playlistPageController3 == null) {
            C19981l.m26531m("playlistPageController");
            throw null;
        }
        playlistPageController3.setPlaylist(playlistFragment.m15531B1().getData());
        PlaylistPageController playlistPageController4 = playlistFragment.f40112g;
        if (playlistPageController4 == null) {
            C19981l.m26531m("playlistPageController");
            throw null;
        }
        playlistPageController4.setPageData(response);
        Bundle arguments = playlistFragment.getArguments();
        if (arguments != null) {
            Playlist data3 = playlistFragment.m15531B1().getData();
            arguments.putLong("medialibrary_pid", (data3 == null || (persistentId = data3.getPersistentId()) == null) ? 0L : persistentId.longValue());
        }
        PlaylistPageController playlistPageController5 = playlistFragment.f40112g;
        if (playlistPageController5 == null) {
            C19981l.m26531m("playlistPageController");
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
        Playlist data4 = playlistFragment.m15531B1().getData();
        playlistFragment.m15531B1().isDownloadingCollection(data4);
        Boolean boolValueOf = playlistFragment.f40115k ? Boolean.valueOf(playlistFragment.f40118y) : null;
        C20587f c20587fM15549z1 = playlistFragment.f40115k ? playlistFragment.m15549z1() : null;
        if (data4 != null) {
            PlaylistPageController playlistPageController6 = playlistFragment.f40112g;
            if (playlistPageController6 == null) {
                C19981l.m26531m("playlistPageController");
                throw null;
            }
            playlistFragment.f40118y = playlistPageController6.getPlaylistPresenter().m15427o(data4);
            PlaylistPageController playlistPageController7 = playlistFragment.f40112g;
            if (playlistPageController7 == null) {
                C19981l.m26531m("playlistPageController");
                throw null;
            }
            playlistFragment.m15531B1().updateColorScheme(playlistPageController7.getPlaylistPresenter().m15417a(data4, playlistFragment.f40118y));
            playlistFragment.m15545v1(playlistFragment.m15549z1(), playlistFragment.f40115k);
        }
        boolean zM26521c = C19981l.m26521c(boolValueOf, Boolean.valueOf(playlistFragment.f40118y));
        if (c20587fM15549z1 == null) {
            z11 = true;
        } else if (c20587fM15549z1.f66767a != playlistFragment.m15549z1().f66767a) {
            z11 = true;
        } else if (c20587fM15549z1.f66769c == playlistFragment.m15549z1().f66769c) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!zM26521c) {
            boolean z12 = playlistFragment.f40118y;
            AbstractC22656tb abstractC22656tb = playlistFragment.f40106d;
            if (abstractC22656tb == null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            abstractC22656tb.mo29060o0(z12);
            if (z12) {
                ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = playlistFragment.f40108e;
                if (exclusiveViewPoolEpoxyRecyclerView == null) {
                    C19981l.m26531m("recyclerView");
                    throw null;
                }
                InterfaceC9131C viewLifecycleOwner = playlistFragment.getViewLifecycleOwner();
                C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                C11934a.m16096c(exclusiveViewPoolEpoxyRecyclerView, viewLifecycleOwner, playlistFragment.getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), false, 24);
                AbstractC22656tb abstractC22656tb2 = playlistFragment.f40106d;
                if (abstractC22656tb2 == null) {
                    C19981l.m26531m("mBinding");
                    throw null;
                }
                abstractC22656tb2.f75274b0.setVisibility(8);
                AbstractC22656tb abstractC22656tb3 = playlistFragment.f40106d;
                if (abstractC22656tb3 == null) {
                    C19981l.m26531m("mBinding");
                    throw null;
                }
                abstractC22656tb3.f75274b0.setAlpha(1.0f);
                ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView2 = playlistFragment.f40108e;
                if (exclusiveViewPoolEpoxyRecyclerView2 == null) {
                    C19981l.m26531m("recyclerView");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams = exclusiveViewPoolEpoxyRecyclerView2.getLayoutParams();
                CoordinatorLayout.C8847f c8847f = layoutParams instanceof CoordinatorLayout.C8847f ? (CoordinatorLayout.C8847f) layoutParams : null;
                if (c8847f != null) {
                    c8847f.m11628b(null);
                }
                AbstractC22656tb abstractC22656tb4 = playlistFragment.f40106d;
                if (abstractC22656tb4 == null) {
                    C19981l.m26531m("mBinding");
                    throw null;
                }
                abstractC22656tb4.mo29061p0(0);
                AbstractC22656tb abstractC22656tb5 = playlistFragment.f40106d;
                if (abstractC22656tb5 == null) {
                    C19981l.m26531m("mBinding");
                    throw null;
                }
                ConstraintLayout collectionSearchViewContent = abstractC22656tb5.f75281i0.f72685X;
                C19981l.m26524f(collectionSearchViewContent, "collectionSearchViewContent");
                if (!collectionSearchViewContent.isLaidOut() || collectionSearchViewContent.isLayoutRequested()) {
                    collectionSearchViewContent.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC10945W1());
                } else {
                    collectionSearchViewContent.getHeight();
                    collectionSearchViewContent.setTag(R.id.original_height, Integer.valueOf(collectionSearchViewContent.getHeight()));
                }
                playlistFragment.m15546w1(playlistFragment.m15549z1());
            } else if (!playlistFragment.isAddMusicMode()) {
                if (playlistFragment.getActivity() != null) {
                    ActivityC9033t activity = playlistFragment.getActivity();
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
                        AbstractC22656tb abstractC22656tb6 = playlistFragment.f40106d;
                        if (abstractC22656tb6 == null) {
                            C19981l.m26531m("mBinding");
                            throw null;
                        }
                        abstractC22656tb6.mo29061p0(C15557f1.m19400d(playlistFragment.getContext()) + iIntValue2 + iIntValue);
                        C15557f1.m19400d(playlistFragment.getContext());
                        if (playlistFragment.f40106d == null) {
                            C19981l.m26531m("mBinding");
                            throw null;
                        }
                    } else {
                        playlistFragment.getMainViewModel().getLiveStatusBarHeight().observe(playlistFragment.getViewLifecycleOwner(), new InterfaceC9141K<Integer>() { // from class: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$setUberHeaderStyle$3$1
                            @Override // androidx.lifecycle.InterfaceC9141K
                            public /* bridge */ /* synthetic */ void onChanged(Integer num) {
                                onChanged(num.intValue());
                            }

                            public void onChanged(int value2) {
                                if (value2 <= 0) {
                                    PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                                    return;
                                }
                                PlaylistFragment playlistFragment2 = this.$this_run;
                                PlaylistFragment.C10894a c10894a2 = PlaylistFragment.f40088g0;
                                playlistFragment2.getMainViewModel().getLiveStatusBarHeight().removeObserver(this);
                                PlaylistFragment playlistFragment3 = this.$this_run;
                                AbstractC22656tb abstractC22656tb7 = playlistFragment3.f40106d;
                                if (abstractC22656tb7 == null) {
                                    C19981l.m26531m("mBinding");
                                    throw null;
                                }
                                abstractC22656tb7.mo29061p0(C15557f1.m19400d(playlistFragment3.getContext()) + value2 + iIntValue);
                                C15557f1.m19400d(this.$this_run.getContext());
                                if (this.$this_run.f40106d != null) {
                                    return;
                                }
                                C19981l.m26531m("mBinding");
                                throw null;
                            }
                        });
                    }
                    ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView3 = playlistFragment.f40108e;
                    if (exclusiveViewPoolEpoxyRecyclerView3 == null) {
                        C19981l.m26531m("recyclerView");
                        throw null;
                    }
                    InterfaceC9131C viewLifecycleOwner2 = playlistFragment.getViewLifecycleOwner();
                    C19981l.m26524f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
                    C11934a.m16096c(exclusiveViewPoolEpoxyRecyclerView3, viewLifecycleOwner2, playlistFragment.getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), false, 24);
                    playlistFragment.m15546w1(playlistFragment.m15549z1());
                }
                AbstractC22656tb abstractC22656tb7 = playlistFragment.f40106d;
                if (abstractC22656tb7 == null) {
                    C19981l.m26531m("mBinding");
                    throw null;
                }
                abstractC22656tb7.f75274b0.setVisibility(0);
                AbstractC22656tb abstractC22656tb8 = playlistFragment.f40106d;
                if (abstractC22656tb8 == null) {
                    C19981l.m26531m("mBinding");
                    throw null;
                }
                abstractC22656tb8.f75274b0.setAlpha(1.0f);
                ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView4 = playlistFragment.f40108e;
                if (exclusiveViewPoolEpoxyRecyclerView4 == null) {
                    C19981l.m26531m("recyclerView");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams6 = exclusiveViewPoolEpoxyRecyclerView4.getLayoutParams();
                CoordinatorLayout.C8847f c8847f2 = layoutParams6 instanceof CoordinatorLayout.C8847f ? (CoordinatorLayout.C8847f) layoutParams6 : null;
                if (c8847f2 != null) {
                    c8847f2.m11628b(new AppBarLayout.ScrollingViewBehavior());
                }
            }
        }
        if (!playlistFragment.f40115k) {
            if (data4 != null) {
                FastPlaybackCache fastPlaybackCache = C7430b.f25161a;
                InterfaceC9131C viewLifecycleOwner3 = playlistFragment.getViewLifecycleOwner();
                C19981l.m26524f(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
                C7430b.m9877b(C0911a.m1575g(viewLifecycleOwner3), data4);
            }
            playlistFragment.f40100a = data4 != null ? data4.getId() : null;
            PageRenderEvent pageRenderEvent3 = playlistFragment.metricsPageRenderEvent;
            if (pageRenderEvent3 != null) {
                pageRenderEvent3.updatePageId(data4 != null ? data4.getId() : null);
            }
            String name = (data4 == null || (attributes = data4.getAttributes()) == null) ? null : attributes.getName();
            HashMap<String, Object> mapM3848b = name != null ? C2446B.m3848b(GetTracksResponseConstants.RESPONSE_KEY_CONTENT, name) : null;
            playlistFragment.f40102b = mapM3848b;
            PageRenderEvent pageRenderEvent4 = playlistFragment.metricsPageRenderEvent;
            if (pageRenderEvent4 != null) {
                pageRenderEvent4.updatePageDetails(mapM3848b);
            }
            PageRenderEvent pageRenderEvent5 = playlistFragment.metricsPageRenderEvent;
            if (pageRenderEvent5 != null) {
                pageRenderEvent5.updatePage("Playlist_" + (data4 != null ? data4.getId() : null));
            }
            EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
            C13332c.m16938i(playlistFragment, null);
            PlaylistPageController playlistPageController8 = playlistFragment.f40112g;
            if (playlistPageController8 == null) {
                C19981l.m26531m("playlistPageController");
                throw null;
            }
            playlistPageController8.requestModelBuild();
            if (playlistFragment.m15534E1()) {
                FastScroller fastScroller = playlistFragment.f40110f;
                if (fastScroller == null) {
                    C19981l.m26531m("fastScroller");
                    throw null;
                }
                if (fastScroller.getScrollListener() != null) {
                    ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView5 = playlistFragment.f40108e;
                    if (exclusiveViewPoolEpoxyRecyclerView5 == null) {
                        C19981l.m26531m("recyclerView");
                        throw null;
                    }
                    FastScroller fastScroller2 = playlistFragment.f40110f;
                    if (fastScroller2 == null) {
                        C19981l.m26531m("fastScroller");
                        throw null;
                    }
                    FastScroller.C12572d scrollListener = fastScroller2.getScrollListener();
                    C19981l.m26522d(scrollListener);
                    exclusiveViewPoolEpoxyRecyclerView5.m13478j(scrollListener);
                }
            }
            if ((data4 != null ? data4.getId() : null) == null || playlistFragment.m15531B1().getData() == null) {
                playlistFragment.initLoadContent();
            } else {
                if (data4.getLibraryAttributes() != null && (data4.getLibraryAttributes() instanceof PlaylistLibraryAttributes)) {
                    playlistFragment.m15531B1().observeUserPlaylistUpdate();
                }
                LibraryAttributes libraryAttributes2 = data4.getLibraryAttributes();
                if (libraryAttributes2 != null && libraryAttributes2.getIsSubscribed()) {
                    playlistFragment.m15531B1().updatePlaylistIfNeeded();
                }
                if (playlistFragment.m15531B1().needSuggestedSongsPicker()) {
                    playlistFragment.m15531B1().getUserPlaylistSuggestions(false, false);
                    playlistFragment.m15531B1().getSuggestedTracksResult().observe(playlistFragment.getViewLifecycleOwner(), playlistFragment.f40101a0);
                }
            }
            PageRenderEvent pageRenderEvent6 = playlistFragment.metricsPageRenderEvent;
            if (pageRenderEvent6 != null) {
                pageRenderEvent6.setPrimaryDataParseEndTime(System.currentTimeMillis());
            }
            playlistFragment.f40115k = true;
            if (playlistFragment.getF39480e().isShown()) {
                playlistFragment.getF39480e().m16160b();
            }
            playlistFragment.invalidateOptionsMenu();
        } else if (playlistFragment.m15531B1().getForceCacheReload()) {
            PlaylistPageController playlistPageController9 = playlistFragment.f40112g;
            if (playlistPageController9 == null) {
                C19981l.m26531m("playlistPageController");
                throw null;
            }
            playlistPageController9.requestModelBuild();
            playlistFragment.m15531B1().setForceCacheReload(false);
            playlistFragment.m15531B1().invalidateOptionsMenu();
        } else if (z10 || !zM26521c) {
            PlaylistPageController playlistPageController10 = playlistFragment.f40112g;
            if (playlistPageController10 == null) {
                C19981l.m26531m("playlistPageController");
                throw null;
            }
            playlistPageController10.requestModelBuild();
        } else if (z11) {
            playlistFragment.m15549z1();
            PlaylistPageController playlistPageController11 = playlistFragment.f40112g;
            if (playlistPageController11 == null) {
                C19981l.m26531m("playlistPageController");
                throw null;
            }
            playlistPageController11.requestForcedModelBuild();
        }
        PlaylistViewModel playlistViewModelM15531B3 = playlistFragment.m15531B1();
        Playlist data5 = playlistFragment.m15531B1().getData();
        playlistViewModelM15531B3.setIdsToIndex((data5 == null || (relationships = data5.getRelationships()) == null || (relationship2 = relationships.get("tracks")) == null) ? null : relationship2.getIdsToIndex());
        Playlist data6 = playlistFragment.m15531B1().getData();
        if (data6 != null && (views = data6.getViews()) != null && (relationship = views.get("collaborators")) != null && (meta = relationship.getMeta()) != null && (hasPendingCollaborators = meta.getHasPendingCollaborators()) != null) {
            zBooleanValue = hasPendingCollaborators.booleanValue();
        }
        if (playlistFragment.m15531B1().getHasPendingInvitees() != zBooleanValue) {
            playlistFragment.m15531B1().setHasPendingInvitees(zBooleanValue);
            playlistFragment.invalidateOptionsMenu();
        }
        playlistFragment.m15531B1().onPageDataSourceInitiated();
        Unit unit2 = Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0073  */
    /* JADX INFO: renamed from: s1 */
    public static Unit m15528s1(PlaylistFragment playlistFragment, AbstractC9299T abstractC9299T) {
        int i10;
        Window window;
        Window window2;
        PageRenderEvent pageRenderEvent = playlistFragment.metricsPageRenderEvent;
        if (pageRenderEvent != null) {
            pageRenderEvent.setPrimaryDataParseStartTime(System.currentTimeMillis());
        }
        if (playlistFragment.getF39480e().isShown()) {
            playlistFragment.getF39480e().m16160b();
        }
        if (abstractC9299T != null && !(abstractC9299T instanceof C9338q)) {
            ActivityC9033t activity = playlistFragment.getActivity();
            View decorView = (activity == null || (window2 = activity.getWindow()) == null) ? null : window2.getDecorView();
            if (decorView != null) {
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                C24877V c24877vM30948a = C24861E.e.m30948a(decorView);
                if (c24877vM30948a != null) {
                    c24877vM30948a.f84666a.mo31004q(8);
                }
            }
            PlaylistPageController playlistPageController = playlistFragment.f40112g;
            if (playlistPageController == null) {
                C19981l.m26531m("playlistPageController");
                throw null;
            }
            ActivityC9033t activity2 = playlistFragment.getActivity();
            View decorView2 = (activity2 == null || (window = activity2.getWindow()) == null) ? null : window.getDecorView();
            if (decorView2 != null) {
                WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
                C24877V c24877vM30948a2 = C24861E.e.m30948a(decorView2);
                if (c24877vM30948a2 == null) {
                    i10 = 0;
                } else {
                    i10 = c24877vM30948a2.f84666a.mo30999g(8).f67329d;
                }
            } else {
                i10 = 0;
            }
            playlistPageController.setSoftKeyboardVisibleHeight(i10);
            PlaylistPageController playlistPageController2 = playlistFragment.f40112g;
            if (playlistPageController2 == null) {
                C19981l.m26531m("playlistPageController");
                throw null;
            }
            playlistPageController2.submitList(abstractC9299T);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: t1 */
    public static C19137a m15529t1(PlaylistFragment playlistFragment) {
        return new C19137a(playlistFragment.getActivity(), playlistFragment.metricsPageRenderEvent);
    }

    /* JADX INFO: renamed from: A1 */
    public final AbstractC22159R1 m15530A1() {
        if (m15531B1().getData() == null) {
            return null;
        }
        PlaylistPageController playlistPageController = this.f40112g;
        if (playlistPageController == null) {
            C19981l.m26531m("playlistPageController");
            throw null;
        }
        C10746b playlistPresenter = playlistPageController.getPlaylistPresenter();
        Playlist data = m15531B1().getData();
        C19981l.m26522d(data);
        if (playlistPresenter.m15427o(data)) {
            AbstractC22656tb abstractC22656tb = this.f40106d;
            if (abstractC22656tb != null) {
                return abstractC22656tb.f75281i0;
            }
            C19981l.m26531m("mBinding");
            throw null;
        }
        AbstractC22656tb abstractC22656tb2 = this.f40106d;
        if (abstractC22656tb2 != null) {
            return abstractC22656tb2.f75277e0;
        }
        C19981l.m26531m("mBinding");
        throw null;
    }

    /* JADX INFO: renamed from: B1 */
    public final PlaylistViewModel m15531B1() {
        return (PlaylistViewModel) this.f40116l.getValue();
    }

    /* JADX INFO: renamed from: C1 */
    public final void m15532C1() {
        Boolean bool;
        View view = this.f40104c;
        if (view == null) {
            C19981l.m26531m("collaborationToolbarTooltipViewLayout");
            throw null;
        }
        view.setVisibility(8);
        synchronized (C19403T0.f62133a) {
            bool = Boolean.TRUE;
            C19403T0.f62150r = bool;
            Unit unit = Unit.f64582a;
        }
        C19403T0.m25717e().m25683h(C19403T0.f62137e, bool);
    }

    /* JADX INFO: renamed from: D1 */
    public final void m15533D1(AbstractC22159R1 abstractC22159R1) throws Throwable {
        C1976i c1976i;
        abstractC22159R1.f72686Y.setVisibility(8);
        CustomSearchView customSearchView = abstractC22159R1.f72689b0;
        int i10 = 0;
        customSearchView.setVisibility(0);
        customSearchView.setIconifiedByDefault(false);
        customSearchView.setIconified(false);
        PlaylistPageController playlistPageController = this.f40112g;
        if (playlistPageController == null) {
            C19981l.m26531m("playlistPageController");
            throw null;
        }
        playlistPageController.setInSearchMode(true);
        PlaylistPageController playlistPageController2 = this.f40112g;
        if (playlistPageController2 == null) {
            C19981l.m26531m("playlistPageController");
            throw null;
        }
        playlistPageController2.requestModelBuild();
        ArrayList arrayListM14392v = C10076o.m14392v(customSearchView);
        for (int i11 = 0; i11 < arrayListM14392v.size(); i11++) {
            View view = (View) arrayListM14392v.get(i11);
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
                    arrayListM14392v.add(childAt);
                    i12 = i13;
                }
            }
        }
        m15546w1(m15549z1());
        customSearchView.setOnQueryTextFocusChangeListener(new ViewOnFocusChangeListenerC10832K1(abstractC22159R1, i10, this));
        C1976i c1976i2 = this.f40094U;
        if (c1976i2 != null && !c1976i2.mo318e() && (c1976i = this.f40094U) != null) {
            EnumC1101b.m1809a(c1976i);
        }
        AbstractC25923i<R> abstractC25923iM32281m = C14662f.m18874a(customSearchView).m32282n().m32278i(C25431a.m31570a()).m32275e(250L, TimeUnit.MILLISECONDS).m32281m(new C10897d());
        C0638a c0638a = new C0638a(5);
        abstractC25923iM32281m.getClass();
        this.f40094U = new C3336q(abstractC25923iM32281m, c0638a).m32279j(C1434a.f4451d, C1434a.f4452e);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ea  */
    /* JADX INFO: renamed from: E1 */
    public final boolean m15534E1() {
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
        if (m15531B1().getData() != null) {
            Playlist data = m15531B1().getData();
            if ((data != null ? data.getRelationships() : null) != null) {
                Playlist data2 = m15531B1().getData();
                if (((data2 == null || (relationships4 = data2.getRelationships()) == null) ? null : relationships4.get("tracks")) != null) {
                    Playlist data3 = m15531B1().getData();
                    if (((data3 == null || (relationships3 = data3.getRelationships()) == null || (relationship3 = relationships3.get("tracks")) == null) ? null : relationship3.getEntities()) != null) {
                        Playlist data4 = m15531B1().getData();
                        if (((data4 == null || (relationships2 = data4.getRelationships()) == null || (relationship2 = relationships2.get("tracks")) == null || (entities2 = relationship2.getEntities()) == null) ? null : Integer.valueOf(entities2.length)) != null) {
                            Playlist data5 = m15531B1().getData();
                            Integer numValueOf3 = (data5 == null || (relationships = data5.getRelationships()) == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) ? null : Integer.valueOf(entities.length);
                            C19981l.m26522d(numValueOf3);
                            iIntValue = numValueOf3.intValue();
                        } else if (m15531B1().getIdsToIndex() == null) {
                            iIntValue = 0;
                        } else {
                            idsToIndex = m15531B1().getIdsToIndex();
                            if (idsToIndex != null) {
                                numValueOf = Integer.valueOf(idsToIndex.size());
                            } else {
                                numValueOf = null;
                            }
                            if (numValueOf != null) {
                                idsToIndex2 = m15531B1().getIdsToIndex();
                                if (idsToIndex2 != null) {
                                    numValueOf2 = Integer.valueOf(idsToIndex2.size());
                                } else {
                                    numValueOf2 = null;
                                }
                                C19981l.m26522d(numValueOf2);
                                iIntValue = numValueOf2.intValue();
                            } else {
                                iIntValue = 0;
                            }
                        }
                    } else if (m15531B1().getIdsToIndex() == null) {
                        iIntValue = 0;
                    } else {
                        idsToIndex = m15531B1().getIdsToIndex();
                        if (idsToIndex != null) {
                            numValueOf = Integer.valueOf(idsToIndex.size());
                        } else {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            idsToIndex2 = m15531B1().getIdsToIndex();
                            if (idsToIndex2 != null) {
                                numValueOf2 = Integer.valueOf(idsToIndex2.size());
                            } else {
                                numValueOf2 = null;
                            }
                            C19981l.m26522d(numValueOf2);
                            iIntValue = numValueOf2.intValue();
                        } else {
                            iIntValue = 0;
                        }
                    }
                } else if (m15531B1().getIdsToIndex() == null) {
                    iIntValue = 0;
                } else {
                    idsToIndex = m15531B1().getIdsToIndex();
                    if (idsToIndex != null) {
                        numValueOf = Integer.valueOf(idsToIndex.size());
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        idsToIndex2 = m15531B1().getIdsToIndex();
                        if (idsToIndex2 != null) {
                            numValueOf2 = Integer.valueOf(idsToIndex2.size());
                        } else {
                            numValueOf2 = null;
                        }
                        C19981l.m26522d(numValueOf2);
                        iIntValue = numValueOf2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                }
            } else if (m15531B1().getIdsToIndex() == null) {
                iIntValue = 0;
            } else {
                idsToIndex = m15531B1().getIdsToIndex();
                if (idsToIndex != null) {
                    numValueOf = Integer.valueOf(idsToIndex.size());
                } else {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    idsToIndex2 = m15531B1().getIdsToIndex();
                    if (idsToIndex2 != null) {
                        numValueOf2 = Integer.valueOf(idsToIndex2.size());
                    } else {
                        numValueOf2 = null;
                    }
                    C19981l.m26522d(numValueOf2);
                    iIntValue = numValueOf2.intValue();
                } else {
                    iIntValue = 0;
                }
            }
        } else if (m15531B1().getIdsToIndex() == null) {
            iIntValue = 0;
        } else {
            idsToIndex = m15531B1().getIdsToIndex();
            if (idsToIndex != null) {
                numValueOf = Integer.valueOf(idsToIndex.size());
            } else {
                numValueOf = null;
            }
            if (numValueOf != null) {
                idsToIndex2 = m15531B1().getIdsToIndex();
                if (idsToIndex2 != null) {
                    numValueOf2 = Integer.valueOf(idsToIndex2.size());
                } else {
                    numValueOf2 = null;
                }
                C19981l.m26522d(numValueOf2);
                iIntValue = numValueOf2.intValue();
            } else {
                iIntValue = 0;
            }
        }
        if (iIntValue <= 25) {
            return false;
        }
        if (this.f40108e == null) {
            C19981l.m26531m("recyclerView");
            throw null;
        }
        if (this.f40110f != null) {
            return true;
        }
        C19981l.m26531m("fastScroller");
        throw null;
    }

    /* JADX INFO: renamed from: F1 */
    public final boolean m15535F1() {
        PlaylistPageController playlistPageController = this.f40112g;
        if (playlistPageController == null) {
            return false;
        }
        if (playlistPageController != null) {
            return !playlistPageController.getIsHeaderExpanded();
        }
        C19981l.m26531m("playlistPageController");
        throw null;
    }

    /* JADX INFO: renamed from: G1 */
    public final void m15536G1(boolean z10) {
        m15531B1().withArguments(getArguments());
        m15531B1().getPlaylistLoadLiveData().observe(getViewLifecycleOwner(), this.f40098Y);
        if (!getF39480e().isShown()) {
            getF39480e().m16163e(true);
        }
        m15531B1().getResult().observe(getViewLifecycleOwner(), new PlaylistFragment$sam$androidx_lifecycle_Observer$0(new C5894K1(this, 4)));
        m15531B1().getErrorLiveData().observe(getViewLifecycleOwner(), this.f40099Z);
        m15531B1().getInvalidateOptionMenuLiveData().observe(getViewLifecycleOwner(), this.f40105c0);
        m15531B1().getSearchBottomLoadingAnimationLiveData().observe(getViewLifecycleOwner(), this.f40103b0);
        ((AbstractC9138H) this.f40107d0.getValue()).observe(getViewLifecycleOwner(), this.f40109e0);
        m15531B1().getSearchResultsMediatorLiveData().observe(getViewLifecycleOwner(), new PlaylistFragment$sam$androidx_lifecycle_Observer$0(new C5570Z(3)));
        m15531B1().getCollabUpsellLiveData().observe(getViewLifecycleOwner(), this.f40111f0);
        PlaylistViewModel.getPlaylistData$default(m15531B1(), false, z10, false, false, 13, null);
    }

    /* JADX INFO: renamed from: H1 */
    public final void m15537H1(EnumC11152f enumC11152f) {
        if (m15531B1().getData() == null) {
            m15531B1().getUrl();
            return;
        }
        m15531B1().getUrl();
        Playlist data = m15531B1().getData();
        if (data != null) {
            data.getId();
        }
        Playlist data2 = m15531B1().getData();
        if (data2 != null) {
            data2.getPersistentId();
        }
        C4059J0 c4059j0 = this.f40093T;
        if (c4059j0 != null) {
            c4059j0.mo6132a(null);
        }
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        this.f40093T = C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C10904k(enumC11152f, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a9  */
    /* JADX INFO: renamed from: I1 */
    public final void m15538I1() {
        Playlist data;
        MediaLibrary mediaLibraryM15114d0;
        MediaLibrary mediaLibraryM15114d1 = C10503a.m15114d0();
        if (mediaLibraryM15114d1 != null) {
            ((C10503a) mediaLibraryM15114d1).isReady();
        }
        MediaLibrary mediaLibraryM15114d2 = C10503a.m15114d0();
        if (mediaLibraryM15114d2 != null) {
            ((C10503a) mediaLibraryM15114d2).mo15094r();
        }
        if (C0001b.m7g()) {
            C4777a.f15977a.getClass();
            if (!C4777a.m7054h()) {
                m15531B1().postError(new C11155i(EnumC11154h.TRACKACTION_SHOW_UPSELL));
            } else if (!C4777a.m7054h() || ((mediaLibraryM15114d0 = C10503a.m15114d0()) != null && ((C10503a) mediaLibraryM15114d0).isReady())) {
                Playlist data2 = m15531B1().getData();
                if ((data2 != null ? data2.getPersistentId() : null) == null || (data = m15531B1().getData()) == null || !data.isCollaborated()) {
                    m15537H1(EnumC11152f.INVITATION_UPSELL);
                } else {
                    Bundle bundle = new Bundle();
                    if (m15531B1().getData() != null) {
                        Playlist data3 = m15531B1().getData();
                        bundle.putSerializable("collection_item_view", data3 != null ? data3.toCollectionItemView(null, false) : null);
                    }
                    C3671p.m5699p(C0953M.m1666g(this), R.id.manage_collab, bundle, null, null, 12);
                }
            } else {
                m15531B1().postError(new C11155i(EnumC11154h.TRACKACTION_ML_NOT_READY));
            }
        } else {
            m15531B1().postError(new C11155i(EnumC11154h.TRACKACTION_SHOW_UPSELL));
        }
        if (C19403T0.m25715c()) {
            return;
        }
        m15532C1();
    }

    /* JADX INFO: renamed from: J1 */
    public final void m15539J1() {
        if (isFragmentFinishing()) {
            return;
        }
        m15531B1().refreshData();
    }

    /* JADX INFO: renamed from: K1 */
    public final void m15540K1(long j10, boolean z10) {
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
            if (m15531B1().getData() == null) {
                return;
            }
            Playlist data = m15531B1().getData();
            if (data != null && (persistentId = data.getPersistentId()) != null && j10 == persistentId.longValue()) {
                return;
            }
        }
        m15536G1(true);
    }

    /* JADX INFO: renamed from: L1 */
    public final void m15541L1() {
        if (isFragmentFinishing()) {
            return;
        }
        m15531B1().reloadData(false);
    }

    /* JADX INFO: renamed from: M1 */
    public final void m15542M1() {
        Attributes attributes;
        if (this.f40117x == null || m15531B1().getItemPreviewed() == null) {
            return;
        }
        MediaEntity itemPreviewed = m15531B1().getItemPreviewed();
        if (itemPreviewed != null && (attributes = itemPreviewed.getAttributes()) != null) {
            attributes.setPreviewPlaying(Boolean.FALSE);
        }
        C9848c c9848c = this.f40117x;
        if (c9848c == null) {
            C19981l.m26531m("previewPlayer");
            throw null;
        }
        c9848c.f35937b.stop();
        c9848c.m14167c();
        m15531B1().setItemPreviewed(null);
        if (isAddMusicMode()) {
            m15531B1().updateItemInViewModel(m15531B1().getItemPreviewed());
        } else {
            m15531B1().updateCollectionPageExtraSection();
        }
        m15531B1().refreshData();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: O1 */
    public final boolean m15543O1() {
        boolean z10;
        boolean zM25715c = C19403T0.m25715c();
        boolean z11 = false;
        if (C0001b.m7g()) {
            C4777a.f15977a.getClass();
            if (C4777a.m7056j()) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        boolean existCollaborationPlaylists = m15531B1().getExistCollaborationPlaylists();
        if (!zM25715c && z10 && !isAddMusicMode() && !existCollaborationPlaylists) {
            z11 = true;
        }
        isAddMusicMode();
        return z11;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
        return false;
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final boolean canLoadContent() {
        LibraryAttributes itemLibraryAttributes;
        Long persistentId;
        Context context = getContext();
        if (context == null) {
            return false;
        }
        if (this.f40112g == null) {
            return ((C20602b) C4446c.m6770h().m26781f()).mo27165h(getContext());
        }
        if (((C20602b) C4446c.m6770h().m26781f()).mo27165h(context)) {
            return true;
        }
        PlaylistPageController playlistPageController = this.f40112g;
        if (playlistPageController == null) {
            C19981l.m26531m("playlistPageController");
            throw null;
        }
        Playlist playlist = playlistPageController.getPlaylist();
        if (playlist == null || (itemLibraryAttributes = playlist.getLibraryAttributes()) == null) {
            PlaylistPageController playlistPageController2 = this.f40112g;
            if (playlistPageController2 == null) {
                C19981l.m26531m("playlistPageController");
                throw null;
            }
            Playlist playlist2 = playlistPageController2.getPlaylist();
            itemLibraryAttributes = new ItemLibraryAttributes((playlist2 == null || (persistentId = playlist2.getPersistentId()) == null) ? 0L : persistentId.longValue());
        }
        return itemLibraryAttributes.getIsDownloaded();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPage() {
        String metricPageId = getMetricPageId();
        return metricPageId != null ? "Playlist_".concat(metricPageId) : super.getMetricPage();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final HashMap<String, Object> getMetricPageDetails() {
        HashMap<String, Object> map = this.f40102b;
        return map == null ? super.getMetricPageDetails() : map;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        String string;
        Playlist data;
        LibraryAttributes libraryAttributes;
        Bundle arguments = getArguments();
        boolean z10 = arguments != null ? arguments.getBoolean("intent_key_favorite_songs_playlist", false) : false;
        boolean z11 = (getView() == null || m15531B1().getData() == null || (data = m15531B1().getData()) == null || (libraryAttributes = data.getLibraryAttributes()) == null || !libraryAttributes.getIsPublic()) ? false : true;
        Bundle arguments2 = getArguments();
        boolean z12 = z11 | (arguments2 != null ? arguments2.getBoolean("intent_key_is_playlist_public", false) : false);
        if (z10) {
            if (!z12) {
                return "FavoriteSongs";
            }
            Bundle arguments3 = getArguments();
            string = arguments3 != null ? arguments3.getString("adamId") : null;
            return string == null ? this.f40100a : string;
        }
        Bundle arguments4 = getArguments();
        if ((arguments4 != null ? arguments4.getInt("launchMode") : 0) == 1) {
            return "LibraryPlaylist";
        }
        Bundle arguments5 = getArguments();
        string = arguments5 != null ? arguments5.getString("adamId") : null;
        return string == null ? this.f40100a : string;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Playlist";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        Bundle arguments = getArguments();
        if (arguments == null || !DialogHostFragmentKt.m15260c(arguments)) {
            return R.menu.activity_collection_page;
        }
        return 0;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final RecyclerView getRecyclerView() {
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f40108e;
        if (exclusiveViewPoolEpoxyRecyclerView != null) {
            return exclusiveViewPoolEpoxyRecyclerView;
        }
        C19981l.m26531m("recyclerView");
        throw null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final List<C18884a> getTitleScrollListenerViewBundles() {
        return (List) this.f40096W.getValue();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean isAddMusicMode() {
        Bundle arguments;
        return super.isAddMusicMode() && (arguments = getArguments()) != null && DialogHostFragmentKt.m15260c(arguments);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.InterfaceC10717b
    /* JADX INFO: renamed from: k0 */
    public final void mo15399k0() {
        Attributes attributes;
        if (m15531B1().getItemPreviewed() != null) {
            C9848c c9848c = this.f40117x;
            if (c9848c == null) {
                C19981l.m26531m("previewPlayer");
                throw null;
            }
            c9848c.f35937b.stop();
            c9848c.m14167c();
            MediaEntity itemPreviewed = m15531B1().getItemPreviewed();
            if (itemPreviewed != null && (attributes = itemPreviewed.getAttributes()) != null) {
                attributes.setPreviewPlaying(Boolean.FALSE);
            }
            m15531B1().setItemPreviewed(null);
        }
        m15531B1().getUserPlaylistSuggestions(false, true);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
        super.observeChangesForNavigationFragment();
        InterfaceC15614a activityLevelAttributesReaderInterface = getActivityLevelAttributesReaderInterface();
        InterfaceC15617d interfaceC15617d = activityLevelAttributesReaderInterface instanceof InterfaceC15617d ? (InterfaceC15617d) activityLevelAttributesReaderInterface : null;
        if (interfaceC15617d != null) {
            interfaceC15617d.observeEvent(56, new BasePropertiesChangeViewModelObserver<InterfaceC2854a>(getViewLifecycleOwner()) { // from class: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.observeChangesForNavigationFragment.1
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(InterfaceC2854a payload) {
                    C10894a c10894a = PlaylistFragment.f40088g0;
                    PlaylistFragment.this.m15531B1().syncPlaylistToCloud();
                }
            });
        }
        InterfaceC15617d interfaceC15617d2 = this.observeChangesFromActivity;
        if (interfaceC15617d2 != null) {
            interfaceC15617d2.observeEvent(63, new BasePropertiesChangeViewModelObserver<DownloadServiceProgressAvailableEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.observeChangesForNavigationFragment.2
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(DownloadServiceProgressAvailableEvent event) throws Throwable {
                    PlaylistFragment playlistFragment = PlaylistFragment.this;
                    C19981l.m26522d(event);
                    playlistFragment.onDownloadServiceProgressAvailableEvent(event);
                }
            });
        }
        InterfaceC15617d interfaceC15617d3 = this.observeChangesFromActivity;
        if (interfaceC15617d3 != null) {
            interfaceC15617d3.observeEvent(80, new BasePropertiesChangeViewModelObserver<Bundle>(getViewLifecycleOwner()) { // from class: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.observeChangesForNavigationFragment.3
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(Bundle payload) {
                    if (PlaylistFragment.this.isHidden()) {
                        return;
                    }
                    PlaylistFragment.this.m15538I1();
                }
            });
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    @InterfaceC8527d
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        PlaylistViewModel playlistViewModelM15531B1 = m15531B1();
        int i10 = C20587f.f66800k;
        playlistViewModelM15531B1.updateColorScheme(C20587f.a.m27135d());
        ActivityC9033t activityC9033tRequireActivity = requireActivity();
        C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
        this.f40117x = new C9848c(activityC9033tRequireActivity, this.f40097X);
        PlaylistViewModel playlistViewModelM15531B2 = m15531B1();
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        boolean zIsAddMusicMode = isAddMusicMode();
        InterfaceC2854a playlistSession = m15531B1().getPlaylistSession();
        C9848c c9848c = this.f40117x;
        if (c9848c == null) {
            C19981l.m26531m("previewPlayer");
            throw null;
        }
        C10898e c10898e = new C10898e(playlistViewModelM15531B2, viewLifecycleOwner, zIsAddMusicMode, playlistSession, c9848c);
        this.f40113h = c10898e;
        AbstractC22656tb abstractC22656tb = this.f40106d;
        if (abstractC22656tb == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        c10898e.f68548f = abstractC22656tb.f75277e0.f31017d;
        if (abstractC22656tb == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        c10898e.f68549g = abstractC22656tb.f75281i0.f31017d;
        if (abstractC22656tb == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        c10898e.f68550h = abstractC22656tb.f75278f0;
        c10898e.f68551i = m15531B1().getSuggestionsDataImpressions();
        getPlaylistSession();
        ActivityC9033t activityC9033tRequireActivity2 = requireActivity();
        C19981l.m26524f(activityC9033tRequireActivity2, "requireActivity(...)");
        C10898e c10898e2 = this.f40113h;
        if (c10898e2 == null) {
            C19981l.m26531m("playlistCallback");
            throw null;
        }
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        boolean zIsAddMusicMode2 = isAddMusicMode();
        boolean zIsDownloadedMusicMode = isDownloadedMusicMode();
        InterfaceC2854a playlistSession2 = getPlaylistSession();
        this.f40112g = new PlaylistPageController(activityC9033tRequireActivity2, c10898e2, this, new C10746b(contextRequireContext, zIsAddMusicMode2, zIsDownloadedMusicMode, playlistSession2 != null ? Boolean.valueOf(playlistSession2.mo3665C()) : null), getFloatingElementsViewModel(), getArguments());
        Bundle arguments = getArguments();
        this.numOfFragmentsToPop = arguments != null ? arguments.getInt("intent_key_fragments_to_pop", 0) : 0;
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f40108e;
        if (exclusiveViewPoolEpoxyRecyclerView == null) {
            C19981l.m26531m("recyclerView");
            throw null;
        }
        PlaylistPageController playlistPageController = this.f40112g;
        if (playlistPageController == null) {
            C19981l.m26531m("playlistPageController");
            throw null;
        }
        exclusiveViewPoolEpoxyRecyclerView.setAdapter(playlistPageController.getAdapter());
        m15531B1().setAddMusicMode(isAddMusicMode());
        if (!isAddMusicMode()) {
            Drawable drawable = C2347d.f7637a;
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView2 = this.f40108e;
            if (exclusiveViewPoolEpoxyRecyclerView2 == null) {
                C19981l.m26531m("recyclerView");
                throw null;
            }
            PlaylistPageController playlistPageController2 = this.f40112g;
            if (playlistPageController2 == null) {
                C19981l.m26531m("playlistPageController");
                throw null;
            }
            C2347d.a.m3722b(exclusiveViewPoolEpoxyRecyclerView2, playlistPageController2);
            AbstractC22656tb abstractC22656tb2 = this.f40106d;
            if (abstractC22656tb2 == null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            FrameLayout maskingParent = abstractC22656tb2.f75277e0.f72688a0;
            C19981l.m26524f(maskingParent, "maskingParent");
            if (!maskingParent.isLaidOut() || maskingParent.isLayoutRequested()) {
                maskingParent.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC10864O1(this));
            } else {
                AbstractC22656tb abstractC22656tb3 = this.f40106d;
                if (abstractC22656tb3 == null) {
                    C19981l.m26531m("mBinding");
                    throw null;
                }
                int height = maskingParent.getHeight();
                ViewGroup.LayoutParams layoutParams = maskingParent.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                int i11 = height + (marginLayoutParams != null ? marginLayoutParams.topMargin : 0);
                ViewGroup.LayoutParams layoutParams2 = maskingParent.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                abstractC22656tb3.f75273a0.setMinimumHeight(i11 + (marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0));
                AbstractC22656tb abstractC22656tb4 = this.f40106d;
                if (abstractC22656tb4 == null) {
                    C19981l.m26531m("mBinding");
                    throw null;
                }
                abstractC22656tb4.f75273a0.getMinimumHeight();
            }
            AbstractC22656tb abstractC22656tb5 = this.f40106d;
            if (abstractC22656tb5 == null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            AppBarLayout collapsingSearchAppBar = abstractC22656tb5.f75274b0;
            C19981l.m26524f(collapsingSearchAppBar, "collapsingSearchAppBar");
            m15526N1(collapsingSearchAppBar, false);
            InterfaceC9131C viewLifecycleOwner2 = getViewLifecycleOwner();
            C19981l.m26524f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner2), null, null, new C10867P1(this, null), 3).mo6129G(new C9907a(this, 2));
            boolean z10 = bundle != null ? bundle.getBoolean("IS_IN_SEARCH_FILTER_MODE") : false;
            boolean z11 = this.f40091M;
            if (z10 || z11) {
                InterfaceC9131C viewLifecycleOwner3 = getViewLifecycleOwner();
                C19981l.m26524f(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
                C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner3), null, null, new C10922R1(this, null), 3).mo6129G(new C2993a0(7));
            }
        }
        if (getContext() instanceof BaseActivity) {
            Context context = getContext();
            C19981l.m26523e(context, "null cannot be cast to non-null type com.apple.android.music.common.activity.BaseActivity");
            new WeakReference(((BaseActivity) context).f42357q0);
        }
        m15536G1(false);
        boolean zM25715c = C19403T0.m25715c();
        if (isAddMusicMode() || zM25715c) {
            return;
        }
        m15531B1().checkForCollaborationPlaylistsInMediaLibrary();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibraryFailedMLEvent(AddToLibraryFailedMLEvent e10) {
        C19981l.m26525g(e10, "e");
        m15548y1().m15457c(e10);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
        m15548y1().m15458d(e10);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v2, types: [q8.R1] */
    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a
    public final boolean onBackPressed() {
        ObjectAnimator objectAnimatorM15544u1;
        ObjectAnimator objectAnimator;
        T t9;
        CustomSearchView customSearchView;
        int i10 = 1;
        int i11 = 2;
        AbstractC22159R1 abstractC22159R1M15530A1 = m15530A1();
        if (abstractC22159R1M15530A1 != null && (customSearchView = abstractC22159R1M15530A1.f72689b0) != null) {
            customSearchView.m11309s("", false);
        }
        m15531B1().resetPlaylistSearchMode();
        m15539J1();
        if (m15531B1().needSuggestedSongsPicker()) {
            m15531B1().saveSuggestedItemsImpressions();
        }
        AbstractC22656tb abstractC22656tb = this.f40106d;
        T t10 = 0;
        if (abstractC22656tb == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        View view = abstractC22656tb.f75281i0.f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        AbstractC22656tb abstractC22656tb2 = this.f40106d;
        if (abstractC22656tb2 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        ConstraintLayout collectionSearchViewContent = abstractC22656tb2.f75281i0.f72685X;
        C19981l.m26524f(collectionSearchViewContent, "collectionSearchViewContent");
        C19964F c19964f = new C19964F();
        PlaylistPageController playlistPageController = this.f40112g;
        if (playlistPageController == null) {
            C19981l.m26531m("playlistPageController");
            throw null;
        }
        boolean zIsHeaderBound = playlistPageController.isHeaderBound();
        boolean zM15535F1 = m15535F1();
        if (view.getVisibility() == 0 && collectionSearchViewContent.getTranslationY() == 0.0f && ((objectAnimator = this.f40090L) == null || !objectAnimator.isStarted())) {
            Object tag = collectionSearchViewContent.getTag(R.id.original_height);
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            if (num != null) {
                int iIntValue = num.intValue();
                if (zM15535F1 && zIsHeaderBound) {
                    objectAnimatorM15544u1 = null;
                } else {
                    objectAnimatorM15544u1 = m15544u1(iIntValue, false);
                }
            } else {
                objectAnimatorM15544u1 = null;
            }
            if (zM15535F1) {
                if (zIsHeaderBound) {
                    C9451t c9451t = new C9451t(getContext());
                    c9451t.f33795a = 0;
                    ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f40108e;
                    if (exclusiveViewPoolEpoxyRecyclerView == null) {
                        C19981l.m26531m("recyclerView");
                        throw null;
                    }
                    RecyclerView.AbstractC9413n layoutManager = exclusiveViewPoolEpoxyRecyclerView.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.m13587S0(c9451t);
                    }
                    view.setBackgroundColor(0);
                }
                PlaylistPageController playlistPageController2 = this.f40112g;
                if (playlistPageController2 == null) {
                    C19981l.m26531m("playlistPageController");
                    throw null;
                }
                Animator animatorAnimateHeader$default = PlaylistPageController.animateHeader$default(playlistPageController2, true, 0L, null, 6, null);
                C4762f c4762f = new C4762f(view, i11);
                if (animatorAnimateHeader$default != null) {
                    animatorAnimateHeader$default.addListener(new C10899f(c4762f));
                } else if (objectAnimatorM15544u1 != null) {
                    objectAnimatorM15544u1.addListener(new C10901h(c4762f));
                } else {
                    c4762f.invoke();
                    Unit unit = Unit.f64582a;
                }
            }
            if (zM15535F1) {
                AbstractC22656tb abstractC22656tb3 = this.f40106d;
                if (abstractC22656tb3 == null) {
                    C19981l.m26531m("mBinding");
                    throw null;
                }
                t9 = abstractC22656tb3.f75281i0;
            } else {
                t9 = 0;
            }
            c19964f.f64587a = t9;
        } else {
            objectAnimatorM15544u1 = null;
        }
        AbstractC22656tb abstractC22656tb4 = this.f40106d;
        if (abstractC22656tb4 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        AppBarLayout collapsingSearchAppBar = abstractC22656tb4.f75274b0;
        C19981l.m26524f(collapsingSearchAppBar, "collapsingSearchAppBar");
        if (collapsingSearchAppBar.getVisibility() == 0) {
            AbstractC22656tb abstractC22656tb5 = this.f40106d;
            if (abstractC22656tb5 == null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            AppBarLayout collapsingSearchAppBar2 = abstractC22656tb5.f75274b0;
            C19981l.m26524f(collapsingSearchAppBar2, "collapsingSearchAppBar");
            ViewGroup.LayoutParams layoutParams = collapsingSearchAppBar2.getLayoutParams();
            CoordinatorLayout.C8847f c8847f = layoutParams instanceof CoordinatorLayout.C8847f ? (CoordinatorLayout.C8847f) layoutParams : null;
            CoordinatorLayout.AbstractC8844c abstractC8844c = c8847f != null ? c8847f.f30910a : null;
            AppBarLayout.Behavior behavior = abstractC8844c instanceof AppBarLayout.Behavior ? (AppBarLayout.Behavior) abstractC8844c : null;
            if (behavior != null && behavior.m10442x() == 0) {
                AbstractC22656tb abstractC22656tb6 = this.f40106d;
                if (abstractC22656tb6 == null) {
                    C19981l.m26531m("mBinding");
                    throw null;
                }
                CollapsingToolbarLayout collapseLayout = abstractC22656tb6.f75273a0;
                C19981l.m26524f(collapseLayout, "collapseLayout");
                ViewGroup.LayoutParams layoutParams2 = collapseLayout.getLayoutParams();
                if (layoutParams2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
                }
                AppBarLayout.C17535e c17535e = (AppBarLayout.C17535e) layoutParams2;
                c17535e.f55704a &= -3;
                collapseLayout.setLayoutParams(c17535e);
                if (!zM15535F1 || !zIsHeaderBound) {
                    AbstractC22656tb abstractC22656tb7 = this.f40106d;
                    if (abstractC22656tb7 == null) {
                        C19981l.m26531m("mBinding");
                        throw null;
                    }
                    abstractC22656tb7.f75274b0.m22191f(false, zIsHeaderBound, true);
                    C1976i c1976i = this.f40094U;
                    if (c1976i != null && !c1976i.mo318e()) {
                        C1976i c1976i2 = this.f40094U;
                        if (c1976i2 != null) {
                            EnumC1101b.m1809a(c1976i2);
                        }
                        this.f40094U = null;
                    }
                }
                if (zM15535F1) {
                    if (zIsHeaderBound) {
                        C9451t c9451t2 = new C9451t(getContext());
                        c9451t2.f33795a = 0;
                        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView2 = this.f40108e;
                        if (exclusiveViewPoolEpoxyRecyclerView2 == null) {
                            C19981l.m26531m("recyclerView");
                            throw null;
                        }
                        RecyclerView.AbstractC9413n layoutManager2 = exclusiveViewPoolEpoxyRecyclerView2.getLayoutManager();
                        if (layoutManager2 != null) {
                            layoutManager2.m13587S0(c9451t2);
                        }
                    } else {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat.setDuration(250L);
                        valueAnimatorOfFloat.setInterpolator(new C21044b());
                        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.F1
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator animator) {
                                PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                                C19981l.m26525g(animator, "animator");
                                float animatedFraction = animator.getAnimatedFraction();
                                AbstractC22656tb abstractC22656tb8 = this.f39899a.f40106d;
                                if (abstractC22656tb8 != null) {
                                    abstractC22656tb8.f75276d0.setAlpha(animatedFraction);
                                } else {
                                    C19981l.m26531m("mBinding");
                                    throw null;
                                }
                            }
                        });
                        valueAnimatorOfFloat.addListener(new C10902i());
                        valueAnimatorOfFloat.start();
                    }
                    PlaylistPageController playlistPageController3 = this.f40112g;
                    if (playlistPageController3 == null) {
                        C19981l.m26531m("playlistPageController");
                        throw null;
                    }
                    Animator animatorAnimateHeader$default2 = PlaylistPageController.animateHeader$default(playlistPageController3, true, 0L, null, 6, null);
                    int iM19400d = C15557f1.m19400d(getContext());
                    AbstractC22656tb abstractC22656tb8 = this.f40106d;
                    if (abstractC22656tb8 == null) {
                        C19981l.m26531m("mBinding");
                        throw null;
                    }
                    int height = (iM19400d - abstractC22656tb8.f75277e0.f72685X.getHeight()) / 2;
                    AbstractC22656tb abstractC22656tb9 = this.f40106d;
                    if (abstractC22656tb9 == null) {
                        C19981l.m26531m("mBinding");
                        throw null;
                    }
                    int paddingTop = abstractC22656tb9.f75278f0.getPaddingTop();
                    int i12 = (iM19400d + paddingTop) - height;
                    AbstractC22656tb abstractC22656tb10 = this.f40106d;
                    if (abstractC22656tb10 == null) {
                        C19981l.m26531m("mBinding");
                        throw null;
                    }
                    ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(abstractC22656tb10.f75278f0, f40088g0, paddingTop, i12);
                    objectAnimatorOfInt.setDuration(animatorAnimateHeader$default2 != null ? animatorAnimateHeader$default2.getDuration() : 0L);
                    PlaylistPageController.INSTANCE.getClass();
                    objectAnimatorOfInt.setInterpolator(PlaylistPageController.HEADER_ANIMATION_INTERPOLATOR);
                    objectAnimatorOfInt.addListener(new C10903j());
                    objectAnimatorOfInt.start();
                }
                if (zM15535F1) {
                    AbstractC22656tb abstractC22656tb11 = this.f40106d;
                    if (abstractC22656tb11 == null) {
                        C19981l.m26531m("mBinding");
                        throw null;
                    }
                    t10 = abstractC22656tb11.f75277e0;
                }
                c19964f.f64587a = t10;
            }
        }
        C9888i c9888i = new C9888i(c19964f, i10, this);
        if (objectAnimatorM15544u1 != null) {
            objectAnimatorM15544u1.addListener(new C10900g(c9888i));
        } else {
            c9888i.invoke();
        }
        if (c19964f.f64587a == 0) {
            return super.onBackPressed();
        }
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetCollapsed() {
        super.onBottomSheetCollapsed();
        PlaylistPageController playlistPageController = this.f40112g;
        if (playlistPageController != null) {
            playlistPageController.restartMotion();
        } else {
            C19981l.m26531m("playlistPageController");
            throw null;
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetExpanded() {
        super.onBottomSheetExpanded();
        PlaylistPageController playlistPageController = this.f40112g;
        if (playlistPageController == null) {
            C19981l.m26531m("playlistPageController");
            throw null;
        }
        playlistPageController.pauseMotion();
        AbstractC22656tb abstractC22656tb = this.f40106d;
        if (abstractC22656tb == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC22656tb.f75277e0.f72689b0.clearFocus();
        AbstractC22656tb abstractC22656tb2 = this.f40106d;
        if (abstractC22656tb2 != null) {
            abstractC22656tb2.f75281i0.f72689b0.clearFocus();
        } else {
            C19981l.m26531m("mBinding");
            throw null;
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        PageRenderEvent pageRenderEvent = new PageRenderEvent(this);
        this.metricsPageRenderEvent = pageRenderEvent;
        if (bundle == null) {
            pageRenderEvent.setPageRequestTime(System.currentTimeMillis());
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = 1;
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        pushPlayActivityFeatureName("playlist_detail");
        AbstractC22656tb abstractC22656tb = (AbstractC22656tb) C8878g.m11715d(inflater, R.layout.playlist_fragment_main_view, viewGroup, false, C8878g.f31039b);
        this.f40106d = abstractC22656tb;
        if (abstractC22656tb == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC22656tb.mo11685g0(getViewLifecycleOwner());
        AbstractC22656tb abstractC22656tb2 = this.f40106d;
        if (abstractC22656tb2 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC22656tb2.mo29062q0(getMainViewModel().getLiveStatusBarHeight());
        AbstractC22656tb abstractC22656tb3 = this.f40106d;
        if (abstractC22656tb3 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        View view = abstractC22656tb3.f31017d;
        this.rootView = view instanceof ViewGroup ? (ViewGroup) view : null;
        this.f40108e = abstractC22656tb3.f75280h0;
        if (!isAddMusicMode()) {
            AbstractC22656tb abstractC22656tb4 = this.f40106d;
            if (abstractC22656tb4 == null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            InterfaceC21454i1.c cVar = InterfaceC21454i1.c.f69620a;
            ComposeView composeView = abstractC22656tb4.f75276d0;
            composeView.setViewCompositionStrategy(cVar);
            composeView.setContent(new C1852h(-757836113, new C10905l(), true));
        }
        setDisplayOfflineBanner(false);
        AbstractC22656tb abstractC22656tb5 = this.f40106d;
        if (abstractC22656tb5 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        this.f40104c = abstractC22656tb5.f75272Z.f31017d;
        FastScroller fastScroller = abstractC22656tb5.f75275c0;
        this.f40110f = fastScroller;
        if (fastScroller == null) {
            C19981l.m26531m("fastScroller");
            throw null;
        }
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f40108e;
        if (exclusiveViewPoolEpoxyRecyclerView == null) {
            C19981l.m26531m("recyclerView");
            throw null;
        }
        fastScroller.setRecyclerView(exclusiveViewPoolEpoxyRecyclerView);
        FastScroller fastScroller2 = this.f40110f;
        if (fastScroller2 == null) {
            C19981l.m26531m("fastScroller");
            throw null;
        }
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView2 = this.f40108e;
        if (exclusiveViewPoolEpoxyRecyclerView2 == null) {
            C19981l.m26531m("recyclerView");
            throw null;
        }
        FastScroller.C12572d c12572d = new FastScroller.C12572d(exclusiveViewPoolEpoxyRecyclerView2, fastScroller2);
        if (fastScroller2.getHeight() != 0) {
            c12572d.f44884c = fastScroller2.getHeight();
        }
        fastScroller2.setScrollListener(c12572d);
        if (isAddMusicMode()) {
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView3 = this.f40108e;
            if (exclusiveViewPoolEpoxyRecyclerView3 == null) {
                C19981l.m26531m("recyclerView");
                throw null;
            }
            exclusiveViewPoolEpoxyRecyclerView3.getContext();
            exclusiveViewPoolEpoxyRecyclerView3.setLayoutManager(new LinearLayoutManager(1));
            AbstractC22656tb abstractC22656tb6 = this.f40106d;
            if (abstractC22656tb6 == null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            AppBarLayout collapsingSearchAppBar = abstractC22656tb6.f75274b0;
            C19981l.m26524f(collapsingSearchAppBar, "collapsingSearchAppBar");
            m15526N1(collapsingSearchAppBar, false);
        } else {
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView4 = this.f40108e;
            if (exclusiveViewPoolEpoxyRecyclerView4 == null) {
                C19981l.m26531m("recyclerView");
                throw null;
            }
            exclusiveViewPoolEpoxyRecyclerView4.getContext();
            exclusiveViewPoolEpoxyRecyclerView4.setLayoutManager(new LinearLayoutManager() { // from class: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$setupSearchFilterListeners$1

                /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$setupSearchFilterListeners$1$a */
                /* JADX INFO: compiled from: MusicApp */
                @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$setupSearchFilterListeners$1$scrollVerticallyBy$2", m24904f = "PlaylistFragment.kt", m24905l = {520}, m24906m = "invokeSuspend")
                public static final class C10916a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: a */
                    public int f40143a;

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ PlaylistFragment f40144b;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C10916a(PlaylistFragment playlistFragment, Continuation<? super C10916a> continuation) {
                        super(2, continuation);
                        this.f40144b = playlistFragment;
                    }

                    @Override // gi.AbstractC18773a
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C10916a(this.f40144b, continuation);
                    }

                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                        return ((C10916a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
                    }

                    @Override // gi.AbstractC18773a
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                        int i10 = this.f40143a;
                        if (i10 == 0) {
                            C8541r.m11034b(obj);
                            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f40144b.f40108e;
                            if (exclusiveViewPoolEpoxyRecyclerView == null) {
                                C19981l.m26531m("recyclerView");
                                throw null;
                            }
                            this.f40143a = 1;
                            C4111l c4111l = new C4111l(1, C12957W.m16698c(this));
                            c4111l.m6245s();
                            C12153q c12153q = new C12153q(exclusiveViewPoolEpoxyRecyclerView, c4111l);
                            c4111l.m6247u(new C12151p(exclusiveViewPoolEpoxyRecyclerView, c12153q));
                            exclusiveViewPoolEpoxyRecyclerView.m13476i(c12153q);
                            Object objM6244r = c4111l.m6244r();
                            if (objM6244r != enumC18475a) {
                                objM6244r = Unit.f64582a;
                            }
                            if (objM6244r == enumC18475a) {
                                return enumC18475a;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            C8541r.m11034b(obj);
                        }
                        return Unit.f64582a;
                    }
                }

                {
                    super(1);
                }

                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
                /* JADX INFO: renamed from: I0 */
                public final int mo13338I0(int i11, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
                    int i12;
                    ObjectAnimator objectAnimator;
                    int iMo13338I0 = super.mo13338I0(i11, c9420u, c9425z);
                    if (c9425z != null && c9425z.m13638b() > 0 && (i12 = i11 - iMo13338I0) <= 0 && i12 < 0) {
                        PlaylistFragment playlistFragment = this.f40142h0;
                        AbstractC22656tb abstractC22656tb7 = playlistFragment.f40106d;
                        if (abstractC22656tb7 == null) {
                            C19981l.m26531m("mBinding");
                            throw null;
                        }
                        View view2 = abstractC22656tb7.f75281i0.f31017d;
                        C19981l.m26524f(view2, "getRoot(...)");
                        AbstractC22656tb abstractC22656tb8 = playlistFragment.f40106d;
                        if (abstractC22656tb8 == null) {
                            C19981l.m26531m("mBinding");
                            throw null;
                        }
                        ConstraintLayout collectionSearchViewContent = abstractC22656tb8.f75281i0.f72685X;
                        C19981l.m26524f(collectionSearchViewContent, "collectionSearchViewContent");
                        if ((playlistFragment.f40089H || playlistFragment.m15535F1()) && view2.getVisibility() != 0 && ((objectAnimator = playlistFragment.f40090L) == null || !objectAnimator.isStarted())) {
                            Object tag = collectionSearchViewContent.getTag(R.id.original_height);
                            Integer num = tag instanceof Integer ? (Integer) tag : null;
                            if (num != null) {
                                playlistFragment.m15544u1(num.intValue(), true);
                            }
                        }
                        if (playlistFragment.f40089H) {
                            PlaylistPageController playlistPageController = playlistFragment.f40112g;
                            if (playlistPageController == null) {
                                C19981l.m26531m("playlistPageController");
                                throw null;
                            }
                            playlistPageController.onDragOverScroll(i12);
                            if (playlistFragment.f40092Q == null) {
                                InterfaceC9131C viewLifecycleOwner = playlistFragment.getViewLifecycleOwner();
                                C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                                C4059J0 c4059j0M6221c = C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C10916a(playlistFragment, null), 3);
                                c4059j0M6221c.mo6129G(new C0720v(playlistFragment, 2));
                                playlistFragment.f40092Q = c4059j0M6221c;
                                return iMo13338I0;
                            }
                        }
                    }
                    return iMo13338I0;
                }
            });
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView5 = this.f40108e;
            if (exclusiveViewPoolEpoxyRecyclerView5 == null) {
                C19981l.m26531m("recyclerView");
                throw null;
            }
            exclusiveViewPoolEpoxyRecyclerView5.m13478j(new C10948X1(this));
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView6 = this.f40108e;
            if (exclusiveViewPoolEpoxyRecyclerView6 == null) {
                C19981l.m26531m("recyclerView");
                throw null;
            }
            exclusiveViewPoolEpoxyRecyclerView6.setOnFlingListener(new C10951Y1(this));
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView7 = this.f40108e;
            if (exclusiveViewPoolEpoxyRecyclerView7 == null) {
                C19981l.m26531m("recyclerView");
                throw null;
            }
            exclusiveViewPoolEpoxyRecyclerView7.m13476i(new C10954Z1(this));
            AbstractC22656tb abstractC22656tb7 = this.f40106d;
            if (abstractC22656tb7 == null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            abstractC22656tb7.f75274b0.m22187a(new AppBarLayout.InterfaceC17537g() { // from class: com.apple.android.music.collection.mediaapi.fragment.G1
                @Override // com.google.android.material.appbar.AppBarLayout.InterfaceC17532b
                /* JADX INFO: renamed from: p */
                public final void mo15477p(AppBarLayout appBarLayout, int i11) {
                    int totalScrollRange;
                    PlaylistFragment playlistFragment = this.f39903a;
                    if (i11 < 0) {
                        AbstractC22656tb abstractC22656tb8 = playlistFragment.f40106d;
                        if (abstractC22656tb8 == null) {
                            C19981l.m26531m("mBinding");
                            throw null;
                        }
                        abstractC22656tb8.f75277e0.f72689b0.clearFocus();
                        if (appBarLayout == null || (totalScrollRange = appBarLayout.getTotalScrollRange()) <= 0) {
                            return;
                        }
                        float fAbs = Math.abs(i11) / totalScrollRange;
                        AbstractC22656tb abstractC22656tb9 = playlistFragment.f40106d;
                        if (abstractC22656tb9 != null) {
                            abstractC22656tb9.f75274b0.setAlpha(1.0f - fAbs);
                            return;
                        } else {
                            C19981l.m26531m("mBinding");
                            throw null;
                        }
                    }
                    if (i11 != 0) {
                        PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                        return;
                    }
                    AbstractC22656tb abstractC22656tb10 = playlistFragment.f40106d;
                    if (abstractC22656tb10 == null) {
                        C19981l.m26531m("mBinding");
                        throw null;
                    }
                    if (abstractC22656tb10.f75274b0.getAlpha() == 1.0f) {
                        return;
                    }
                    AbstractC22656tb abstractC22656tb11 = playlistFragment.f40106d;
                    if (abstractC22656tb11 != null) {
                        abstractC22656tb11.f75274b0.setAlpha(1.0f);
                    } else {
                        C19981l.m26531m("mBinding");
                        throw null;
                    }
                }
            });
            AbstractC22656tb abstractC22656tb8 = this.f40106d;
            if (abstractC22656tb8 == null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            final AbstractC22159R1 abstractC22159R1 = abstractC22656tb8.f75277e0;
            abstractC22159R1.f72687Z.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.H1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                    PlaylistFragment playlistFragment = this.f39910a;
                    if (playlistFragment.m15535F1()) {
                        playlistFragment.onBackPressed();
                    } else {
                        abstractC22159R1.f72686Y.performClick();
                    }
                }
            });
            abstractC22159R1.f72686Y.setOnClickListener(new ViewOnClickListenerC7690F(this, i10, abstractC22159R1));
            AbstractC22656tb abstractC22656tb9 = this.f40106d;
            if (abstractC22656tb9 == null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            final AbstractC22159R1 abstractC22159R2 = abstractC22656tb9.f75281i0;
            abstractC22159R2.f72687Z.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.I1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                    PlaylistFragment playlistFragment = this.f39918a;
                    if (playlistFragment.m15535F1()) {
                        playlistFragment.onBackPressed();
                    } else {
                        abstractC22159R2.f72686Y.performClick();
                    }
                }
            });
            abstractC22159R2.f72686Y.setOnClickListener(new ViewOnClickListenerC9910d(this, i10));
        }
        AbstractC22656tb abstractC22656tb10 = this.f40106d;
        if (abstractC22656tb10 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        C1505A c1505a = new C1505A(6);
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.d.m30944m(abstractC22656tb10.f75273a0, c1505a);
        C10395M c10395m = new C10395M();
        FastScroller fastScroller3 = this.f40110f;
        if (fastScroller3 == null) {
            C19981l.m26531m("fastScroller");
            throw null;
        }
        fastScroller3.bringToFront();
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView8 = this.f40108e;
        if (exclusiveViewPoolEpoxyRecyclerView8 == null) {
            C19981l.m26531m("recyclerView");
            throw null;
        }
        c10395m.mo14696a(exclusiveViewPoolEpoxyRecyclerView8);
        getParentFragmentManager().m12191h0("managecollabkey", getViewLifecycleOwner(), new C1601v(this));
        m15531B1().getPlClonedMutableLiveData().observe(getViewLifecycleOwner(), new PlaylistFragment$sam$androidx_lifecycle_Observer$0(new C0737g(this, 3)));
        return this.rootView;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        super.onDestroyView();
        this.f40115k = false;
        this.f40091M = m15535F1();
        PlaylistViewModel playlistViewModelM15531B1 = m15531B1();
        int i10 = C20587f.f66800k;
        playlistViewModelM15531B1.updateColorScheme(C20587f.a.m27135d());
        C1976i c1976i = this.f40094U;
        if (c1976i != null && !c1976i.mo318e()) {
            C1976i c1976i2 = this.f40094U;
            if (c1976i2 != null) {
                EnumC1101b.m1809a(c1976i2);
            }
            this.f40094U = null;
        }
        C9848c c9848c = this.f40117x;
        if (c9848c != null) {
            c9848c.f35937b.stop();
            c9848c.m14167c();
            C9848c c9848c2 = this.f40117x;
            if (c9848c2 != null) {
                c9848c2.m14166b();
            } else {
                C19981l.m26531m("previewPlayer");
                throw null;
            }
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void onDownloadServiceProgressAvailableEvent(DownloadServiceProgressAvailableEvent event) throws Throwable {
        C19981l.m26525g(event, "event");
        super.onDownloadServiceProgressAvailableEvent(event);
        try {
            InterfaceC0870b<InterfaceC23302c, Boolean> interfaceC0870bM16328a = event.m16328a();
            if (interfaceC0870bM16328a != null) {
                interfaceC0870bM16328a.mo1534a(Boolean.TRUE, m15548y1().f39833c);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    @InterfaceC8527d
    public final boolean onOptionsItemSelected(MenuItem item) {
        C19981l.m26525g(item, "item");
        switch (item.getItemId()) {
            case android.R.id.home:
                return super.onOptionsItemSelected(item);
            case R.id.menu_item_playlist_collab /* 2131363695 */:
                m15538I1();
                return super.onOptionsItemSelected(item);
            case R.id.menu_item_positive_option /* 2131363698 */:
                popUntilAddMusicFragment();
                return true;
            case R.id.share_menu_item /* 2131364299 */:
                if (!item.isEnabled() || m15531B1().getData() == null) {
                    return super.onOptionsItemSelected(item);
                }
                Playlist data = m15531B1().getData();
                CollectionItemView collectionItemView = data != null ? data.toCollectionItemView(null, false) : null;
                if (collectionItemView != null) {
                    String string = getString(R.string.share_playlist);
                    C19981l.m26524f(string, "getString(...)");
                    PlaylistPageController playlistPageController = this.f40112g;
                    if (playlistPageController == null) {
                        C19981l.m26531m("playlistPageController");
                        throw null;
                    }
                    Context contextRequireContext = requireContext();
                    C19981l.m26524f(contextRequireContext, "requireContext(...)");
                    playlistPageController.shareItem(contextRequireContext, collectionItemView, string);
                }
                return true;
            default:
                if (!item.isEnabled() || m15531B1().getData() == null) {
                    return super.onOptionsItemSelected(item);
                }
                item.getItemId();
                PlaylistPageController playlistPageController2 = this.f40112g;
                if (playlistPageController2 != null) {
                    PlaylistPageController.onOptionSelectedToolbar$default(playlistPageController2, m15531B1().getData(), item.getItemId(), null, 4, null);
                    return true;
                }
                C19981l.m26531m("playlistPageController");
                throw null;
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPause() {
        super.onPause();
        m15542M1();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibraryFailedMLEvent(RemoveFromLibraryFailedMLEvent e10) {
        C19981l.m26525g(e10, "e");
        m15548y1().m15459e(e10);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
        m15548y1().m15460f(e10);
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
        C19981l.m26525g(event, "event");
        C10785B c10785bM15548y1 = m15548y1();
        c10785bM15548y1.getClass();
        String str = event.f3293a;
        ?? r10 = c10785bM15548y1.f39831a;
        MediaEntity itemById = r10.getItemById(str);
        if (itemById != null) {
            r10.setShouldSyncPlaylistToCloud(true);
            c10785bM15548y1.f39831a.removeItemFromEntities(itemById, event.f46656d, false);
            r10.reloadData(false);
            r10.invalidateOptionsMenu();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableFailedMLEvent(RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent e10) {
        C19981l.m26525g(e10, "e");
        m15548y1().m15461g(e10);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
        m15548y1().m15462h(e10);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        LibraryAttributes libraryAttributes;
        super.onResume();
        Bundle arguments = getArguments();
        if (arguments != null ? arguments.getBoolean("repo_cache_reload") : false) {
            m15541L1();
            m15531B1().invalidateOptionsMenu();
        } else {
            Playlist data = m15531B1().getData();
            if (data == null || (libraryAttributes = data.getLibraryAttributes()) == null || libraryAttributes.getActionButtonState() != 2) {
                m15539J1();
            } else {
                m15541L1();
                m15531B1().invalidateOptionsMenu();
            }
        }
        ActivityC9033t activity = getActivity();
        if (activity != null) {
            InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
            C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            new C11795c(viewLifecycleOwner, activity, new C6121p5(this, 1));
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle outState) {
        C19981l.m26525g(outState, "outState");
        super.onSaveInstanceState(outState);
        ActivityC9033t activity = getActivity();
        if (activity != null) {
            activity.isChangingConfigurations();
        }
        if (getView() != null) {
            m15535F1();
            outState.putBoolean("IS_IN_SEARCH_FILTER_MODE", m15535F1());
        } else {
            boolean z10 = this.f40091M;
            if (z10) {
                outState.putBoolean("IS_IN_SEARCH_FILTER_MODE", z10);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSetOfflineAvailableSuccessMLEvent(SetOfflineAvailableSuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
        ?? r10 = m15548y1().f39831a;
        if (r10.isCurrentCollection(e10.f3293a)) {
            r10.reloadData(false);
            r10.invalidateOptionsMenu();
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        C12357a.m16321q(m15548y1().f39833c);
        if (m15534E1()) {
            FastScroller fastScroller = this.f40110f;
            if (fastScroller == null) {
                C19981l.m26531m("fastScroller");
                throw null;
            }
            if (fastScroller.getScrollListener() != null) {
                ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f40108e;
                if (exclusiveViewPoolEpoxyRecyclerView == null) {
                    C19981l.m26531m("recyclerView");
                    throw null;
                }
                FastScroller fastScroller2 = this.f40110f;
                if (fastScroller2 == null) {
                    C19981l.m26531m("fastScroller");
                    throw null;
                }
                FastScroller.C12572d scrollListener = fastScroller2.getScrollListener();
                C19981l.m26522d(scrollListener);
                exclusiveViewPoolEpoxyRecyclerView.m13478j(scrollListener);
            }
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStop() {
        super.onStop();
        C12357a.m16325u(m15548y1().f39833c);
        PageRenderEvent pageRenderEvent = this.metricsPageRenderEvent;
        if (pageRenderEvent != null) {
            EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
            pageRenderEvent.collectData();
            C13335f.m16940f().m6046d(pageRenderEvent);
        }
        if (m15534E1()) {
            FastScroller fastScroller = this.f40110f;
            if (fastScroller == null) {
                C19981l.m26531m("fastScroller");
                throw null;
            }
            if (fastScroller.getScrollListener() != null) {
                ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f40108e;
                if (exclusiveViewPoolEpoxyRecyclerView == null) {
                    C19981l.m26531m("recyclerView");
                    throw null;
                }
                FastScroller fastScroller2 = this.f40110f;
                if (fastScroller2 == null) {
                    C19981l.m26531m("fastScroller");
                    throw null;
                }
                FastScroller.C12572d scrollListener = fastScroller2.getScrollListener();
                C19981l.m26522d(scrollListener);
                exclusiveViewPoolEpoxyRecyclerView.m13482l0(scrollListener);
            }
        }
        m15531B1().syncPlaylistToCloud();
        AbstractC22656tb abstractC22656tb = this.f40106d;
        if (abstractC22656tb == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC22656tb.f75277e0.f72689b0.clearFocus();
        AbstractC22656tb abstractC22656tb2 = this.f40106d;
        if (abstractC22656tb2 != null) {
            abstractC22656tb2.f75281i0.f72689b0.clearFocus();
        } else {
            C19981l.m26531m("mBinding");
            throw null;
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.C11507I0.b
    public final void onTitleViewScrolled(int i10, float f10) {
        ObjectAnimator objectAnimator;
        C11507I0.b bVar = this.titleScrollCallback;
        if (bVar != null) {
            bVar.onTitleViewScrolled(i10, f10);
        }
        AbstractC22656tb abstractC22656tb = this.f40106d;
        if (abstractC22656tb == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        View view = abstractC22656tb.f75281i0.f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        AbstractC22656tb abstractC22656tb2 = this.f40106d;
        if (abstractC22656tb2 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        ConstraintLayout collectionSearchViewContent = abstractC22656tb2.f75281i0.f72685X;
        C19981l.m26524f(collectionSearchViewContent, "collectionSearchViewContent");
        if (view.getVisibility() == 0 && f10 > 0.0f && collectionSearchViewContent.getTranslationY() == 0.0f && (((objectAnimator = this.f40090L) == null || !objectAnimator.isStarted()) && !m15535F1())) {
            Object tag = collectionSearchViewContent.getTag(R.id.original_height);
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            if (num != null) {
                m15544u1(num.intValue(), false);
            }
        }
        if (m15534E1()) {
            FastScroller fastScroller = this.f40110f;
            if (fastScroller == null) {
                C19981l.m26531m("fastScroller");
                throw null;
            }
            fastScroller.setActivated(f10 >= 1.0f);
            FastScroller fastScroller2 = this.f40110f;
            if (fastScroller2 != null) {
                fastScroller2.setVisibility(f10 < 1.0f ? 8 : 0);
            } else {
                C19981l.m26531m("fastScroller");
                throw null;
            }
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onUndoRemoveFromLibraryEvent(UndoRemoveFromLibraryEvent event) {
        C19981l.m26525g(event, "event");
        m15548y1().m15463i(event);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        if (C19403T0.m25715c()) {
            return;
        }
        getMainViewModel().getLiveStatusBarHeight().observe(getViewLifecycleOwner(), new PlaylistFragment$sam$androidx_lifecycle_Observer$0(new C4214g1(this, 3)));
        AbstractC22656tb abstractC22656tb = this.f40106d;
        if (abstractC22656tb != null) {
            abstractC22656tb.f75272Z.f72853Y.setOnClickListener(new ViewOnClickListenerC7433c(this, 1));
        } else {
            C19981l.m26531m("mBinding");
            throw null;
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void refreshAdapter(int i10) {
        if (i10 < 0) {
            m15531B1().getSelectedItemIds().clear();
            m15541L1();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void refreshViews() {
        m15539J1();
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void reload() {
        initLoadContent();
        m15541L1();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(C11954v0 newFavoriteStateItem) {
        C19981l.m26525g(newFavoriteStateItem, "newFavoriteStateItem");
        m15541L1();
        Playlist data = m15531B1().getData();
        if (data != null && data.isFavoritePlaylist() && newFavoriteStateItem.f42985b == 1) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            AppleMusicApplication.C10541a.m15195c().m15192l(MediaLibrary.EnumC10502g.UserInitiatedPoll, null, null);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadViews() {
        m15541L1();
    }

    @Override // com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.InterfaceC10717b
    public final void startAddMusicMode() {
        Playlist data;
        LibraryAttributes libraryAttributes;
        LibraryAttributes libraryAttributes2;
        m15531B1().syncPlaylistToCloud();
        m15542M1();
        ((ActivityViewModel) C9009a0.m12306a(this, C19965G.f64588a.mo26494b(ActivityViewModel.class), new C10914r(), new C10915s(), new C10917t()).getValue()).initializeSubsessionTrackCount();
        setAddMusicMode(true);
        Bundle bundle = new Bundle();
        DialogHostFragmentKt.m15259b(bundle);
        bundle.putInt("intent_start_navigation_tab", R.id.top_level_library_page);
        if (m15531B1().getData() == null || (data = m15531B1().getData()) == null || (libraryAttributes = data.getLibraryAttributes()) == null || !libraryAttributes.getInMyLibrary()) {
            Long persistentId = m15531B1().getPersistentId();
            if (persistentId != null) {
                bundle.putLong("intent_key_edit_playlist_item_id", persistentId.longValue());
            }
        } else {
            Playlist data2 = m15531B1().getData();
            if (data2 != null && (libraryAttributes2 = data2.getLibraryAttributes()) != null) {
                bundle.putLong("intent_key_edit_playlist_item_id", libraryAttributes2.getPersistentId());
            }
        }
        bundle.putSerializable("intent_key_suggested_tracks_impressions", m15531B1().getSuggestionsDataImpressions());
        if (m15531B1().getData() != null) {
            Playlist data3 = m15531B1().getData();
            bundle.putSerializable("intent_key_edit_playlist_item", data3 != null ? data3.toCollectionItemView(null, false) : null);
            Playlist data4 = m15531B1().getData();
            bundle.putBoolean("intent_key_is_editing_collaboration_playlist", data4 != null && data4.isCollaborated());
        }
        InterfaceC2854a playlistSession = m15531B1().getPlaylistSession();
        if (playlistSession != null) {
            bundle.putInt("intent_key_playlist_track_count", playlistSession.numOfItems());
        }
        C3671p.m5699p(C0953M.m1666g(this), R.id.action_add_music, bundle, null, null, 12);
    }

    /* JADX INFO: renamed from: u1 */
    public final ObjectAnimator m15544u1(int i10, boolean z10) {
        AbstractC22656tb abstractC22656tb = this.f40106d;
        ObjectAnimator objectAnimatorOfFloat = null;
        if (abstractC22656tb == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        View view = abstractC22656tb.f75281i0.f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        AbstractC22656tb abstractC22656tb2 = this.f40106d;
        if (abstractC22656tb2 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        ConstraintLayout collectionSearchViewContent = abstractC22656tb2.f75281i0.f72685X;
        C19981l.m26524f(collectionSearchViewContent, "collectionSearchViewContent");
        if (z10 && this.f40118y) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(collectionSearchViewContent, (Property<ConstraintLayout, Float>) View.TRANSLATION_Y, -i10, 0.0f);
            objectAnimatorOfFloat.setDuration(250L);
            objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            objectAnimatorOfFloat.addListener(new C10838M1(view, this));
            objectAnimatorOfFloat.start();
        } else if (view.getVisibility() == 0) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(collectionSearchViewContent, (Property<ConstraintLayout, Float>) View.TRANSLATION_Y, 0.0f, -i10);
            objectAnimatorOfFloat.setDuration(150L);
            objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
            objectAnimatorOfFloat.addListener(new C10848N1(view, this));
            objectAnimatorOfFloat.start();
        }
        this.f40090L = objectAnimatorOfFloat;
        return objectAnimatorOfFloat;
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void uncheckCheckboxItemAtPosition(String str, int i10) {
        MediaEntity itemAtPos;
        isAddMusicMode();
        if (!isAddMusicMode() || i10 == -1 || (itemAtPos = m15531B1().getItemAtPos(i10)) == null || !C19981l.m26521c(itemAtPos.getId(), str)) {
            return;
        }
        PlaylistPageController playlistPageController = this.f40112g;
        if (playlistPageController == null) {
            C19981l.m26531m("playlistPageController");
            throw null;
        }
        if (playlistPageController.getPlaylist() != null) {
            PlaylistPageController playlistPageController2 = this.f40112g;
            if (playlistPageController2 == null) {
                C19981l.m26531m("playlistPageController");
                throw null;
            }
            Playlist playlist = playlistPageController2.getPlaylist();
            if (playlist != null) {
                C10898e c10898e = this.f40113h;
                if (c10898e != null) {
                    c10898e.mo27811a(itemAtPos, playlist, i10);
                } else {
                    C19981l.m26531m("playlistCallback");
                    throw null;
                }
            }
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void updatePlaybackState(int i10) {
        MediaEntity itemPreviewed;
        super.updatePlaybackState(i10);
        if (i10 == 1 && m15531B1().isPreviewPlaybackInProgress() && (itemPreviewed = m15531B1().getItemPreviewed()) != null) {
            C10898e c10898e = this.f40113h;
            if (c10898e == null) {
                C19981l.m26531m("playlistCallback");
                throw null;
            }
            c10898e.mo27820k(itemPreviewed);
        }
        if (m15531B1().updatePlaybackItemState(m15531B1().getPlaybackStoreId(), i10)) {
            m15539J1();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void updatePlaybackTrack(String str, long j10) {
        if (str == null || C1708A.m2860Q(str) || ((int) j10) == -1) {
            return;
        }
        if (!C19981l.m26521c(getCurrentPlaybackId(), m15531B1().getPlaybackStoreId())) {
            getCurrentPlaybackState();
            boolean zUpdatePlaybackItemState = m15531B1().updatePlaybackItemState(m15531B1().getPlaybackStoreId(), 2);
            m15531B1().setPlaybackStoreId(getCurrentPlaybackId());
            if (m15531B1().updatePlaybackItemState(str, getCurrentPlaybackState()) || zUpdatePlaybackItemState) {
                m15539J1();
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
    /* JADX INFO: renamed from: v1 */
    public final void m15545v1(C20587f c20587f, boolean z10) {
        AbstractC22656tb abstractC22656tb;
        C20584c.a aVar;
        AbstractC22656tb abstractC22656tb2;
        C20585d c20585dMo26707a = c20587f.mo26707a();
        if (isAddMusicMode()) {
            return;
        }
        AbstractC22656tb abstractC22656tb3 = this.f40106d;
        if (abstractC22656tb3 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        Drawable background = abstractC22656tb3.f75278f0.getBackground();
        ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
        int color = colorDrawable != null ? colorDrawable.getColor() : requireContext().getColor(R.color.background_color);
        if (color == c20587f.mo27126b()) {
            int i10 = C20587f.f66800k;
            if (color == C20587f.a.m27135d().mo27126b()) {
                if (z10) {
                    aVar = C20584c.f66765g;
                    abstractC22656tb2 = this.f40106d;
                    if (abstractC22656tb2 != null) {
                        C19981l.m26531m("mBinding");
                        throw null;
                    }
                    CoordinatorLayout playlistFragmentContainer = abstractC22656tb2.f75278f0;
                    C19981l.m26524f(playlistFragmentContainer, "playlistFragmentContainer");
                    int iMo27126b = c20587f.mo27126b();
                    aVar.getClass();
                    C20584c.a.m27129a(playlistFragmentContainer, color, iMo27126b).addListener(new C10896c(c20587f));
                } else {
                    abstractC22656tb = this.f40106d;
                    if (abstractC22656tb != null) {
                        C19981l.m26531m("mBinding");
                        throw null;
                    }
                    abstractC22656tb.f75278f0.setBackgroundColor(c20587f.mo27126b());
                    getFloatingElementsViewModel().propagate(c20587f);
                }
            }
        } else if (z10) {
            aVar = C20584c.f66765g;
            abstractC22656tb2 = this.f40106d;
            if (abstractC22656tb2 != null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            CoordinatorLayout playlistFragmentContainer2 = abstractC22656tb2.f75278f0;
            C19981l.m26524f(playlistFragmentContainer2, "playlistFragmentContainer");
            int iMo27126b2 = c20587f.mo27126b();
            aVar.getClass();
            C20584c.a.m27129a(playlistFragmentContainer2, color, iMo27126b2).addListener(new C10896c(c20587f));
        } else {
            abstractC22656tb = this.f40106d;
            if (abstractC22656tb != null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            abstractC22656tb.f75278f0.setBackgroundColor(c20587f.mo27126b());
            getFloatingElementsViewModel().propagate(c20587f);
        }
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f40108e;
        if (exclusiveViewPoolEpoxyRecyclerView == null) {
            C19981l.m26531m("recyclerView");
            throw null;
        }
        exclusiveViewPoolEpoxyRecyclerView.setBackgroundColor(0);
        AbstractC22656tb abstractC22656tb4 = this.f40106d;
        if (abstractC22656tb4 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC22656tb4.f75274b0.setBackgroundColor(0);
        m15546w1(c20587f);
        FastScroller fastScroller = this.f40110f;
        if (fastScroller == null) {
            C19981l.m26531m("fastScroller");
            throw null;
        }
        int i11 = c20585dMo26707a.f66776a;
        View bubble = fastScroller.getBubble();
        if (bubble != null) {
            ImageView imageView = bubble instanceof ImageView ? (ImageView) bubble : null;
            if (imageView != null) {
                imageView.setColorFilter(i11, PorterDuff.Mode.SRC_IN);
            }
        }
    }

    /* JADX INFO: renamed from: w1 */
    public final void m15546w1(C20587f c20587f) {
        float dimension = getResources().getDimension(R.dimen.corner_radius_l);
        C20587f.b bVarM27136a = C20587f.b.a.m27136a(c20587f.m27128d());
        int i10 = (int) (1 * getResources().getDisplayMetrics().density);
        PlaylistPageController playlistPageController = this.f40112g;
        if (playlistPageController == null) {
            C19981l.m26531m("playlistPageController");
            throw null;
        }
        boolean isInSearchMode = playlistPageController.getIsInSearchMode();
        AbstractC22656tb abstractC22656tb = this.f40106d;
        if (abstractC22656tb == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        AbstractC22159R1 nonUberSearchFilter = abstractC22656tb.f75277e0;
        C19981l.m26524f(nonUberSearchFilter, "nonUberSearchFilter");
        m15547x1(nonUberSearchFilter, c20587f, isInSearchMode, false);
        AbstractC22656tb abstractC22656tb2 = this.f40106d;
        if (abstractC22656tb2 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC22656tb2.f75274b0.setBackgroundColor(isInSearchMode ? c20587f.mo27126b() : 0);
        AbstractC22656tb abstractC22656tb3 = this.f40106d;
        if (abstractC22656tb3 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        ConstraintLayout constraintLayout = abstractC22656tb3.f75277e0.f72685X;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dimension);
        int i11 = bVarM27136a.f66803a;
        gradientDrawable.setColor(i11);
        int i12 = bVarM27136a.f66804b;
        gradientDrawable.setStroke(i10, i12);
        PorterDuff.Mode mode = bVarM27136a.f66805c;
        gradientDrawable.setColorFilter(new PorterDuffColorFilter(i11, mode));
        constraintLayout.setBackground(gradientDrawable);
        constraintLayout.setClipToOutline(true);
        ViewOutlineProvider viewOutlineProvider = ViewOutlineProvider.BACKGROUND;
        constraintLayout.setOutlineProvider(viewOutlineProvider);
        AbstractC22656tb abstractC22656tb4 = this.f40106d;
        if (abstractC22656tb4 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        AbstractC22159R1 uberSearchFilter = abstractC22656tb4.f75281i0;
        C19981l.m26524f(uberSearchFilter, "uberSearchFilter");
        m15547x1(uberSearchFilter, c20587f, isInSearchMode, true);
        if (isInSearchMode) {
            AbstractC22656tb abstractC22656tb5 = this.f40106d;
            if (abstractC22656tb5 == null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            abstractC22656tb5.f75281i0.f31017d.setBackgroundColor(c20587f.mo27126b());
        }
        AbstractC22656tb abstractC22656tb6 = this.f40106d;
        if (abstractC22656tb6 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        Drawable background = abstractC22656tb6.f75281i0.f72685X.getBackground();
        GradientDrawable gradientDrawable2 = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable2 == null) {
            gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadius(dimension);
            AbstractC22656tb abstractC22656tb7 = this.f40106d;
            if (abstractC22656tb7 == null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            abstractC22656tb7.f75281i0.f72685X.setBackground(gradientDrawable2);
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
        AbstractC22656tb abstractC22656tb8 = this.f40106d;
        if (abstractC22656tb8 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        ConstraintLayout constraintLayout2 = abstractC22656tb8.f75281i0.f72685X;
        constraintLayout2.setClipToOutline(true);
        constraintLayout2.setOutlineProvider(viewOutlineProvider);
    }

    /* JADX INFO: renamed from: x1 */
    public final void m15547x1(AbstractC22159R1 abstractC22159R1, C20587f c20587f, boolean z10, boolean z11) {
        int iMo27126b = c20587f.mo27126b();
        C20585d c20585dMo26707a = c20587f.mo26707a();
        if (z11 && !z10) {
            int color = requireContext().getColor(R.color.white);
            abstractC22159R1.f72687Z.setImageTintList(ColorStateList.valueOf(color));
            abstractC22159R1.f72687Z.setImageTintMode(PorterDuff.Mode.SRC_IN);
            CustomTextView customTextView = abstractC22159R1.f72686Y;
            customTextView.setHintTextColor(color);
            customTextView.setTextColor(color);
            return;
        }
        int iM19321a = C15493F.m19321a(iMo27126b, c20585dMo26707a.f66781f, c20587f.m27128d());
        abstractC22159R1.f72686Y.setHintTextColor(iM19321a);
        int i10 = C20587f.f66800k;
        boolean zM27128d = c20587f.m27128d();
        new TextView[]{abstractC22159R1.f72686Y}[0].setTextColor(C15493F.m19321a(c20585dMo26707a.f66781f, iMo27126b, zM27128d));
        int i11 = c20585dMo26707a.f66778c;
        ImageView imageView = abstractC22159R1.f72687Z;
        if (!z10) {
            C20587f.a.m27132a(c20587f.m27128d(), i11, iMo27126b, imageView);
            return;
        }
        CustomSearchView customSearchView = abstractC22159R1.f72689b0;
        EditText editText = (EditText) customSearchView.findViewById(R.id.search_src_text);
        if (editText != null) {
            editText.setTextDirection(2);
            editText.setTextAlignment(2);
            editText.setHintTextColor(iM19321a);
            new TextView[]{editText}[0].setTextColor(C15493F.m19321a(i11, iMo27126b, c20587f.m27128d()));
        }
        ImageView imageView2 = (ImageView) customSearchView.findViewById(R.id.search_close_btn);
        if (imageView2 != null) {
            C20587f.a.m27132a(c20587f.m27128d(), i11, iMo27126b, imageView2);
        }
        C20587f.a.m27132a(c20587f.m27128d(), i11, iMo27126b, imageView);
    }

    /* JADX INFO: renamed from: y1 */
    public final C10785B m15548y1() {
        return (C10785B) this.f40114j.getValue();
    }

    /* JADX INFO: renamed from: z1 */
    public final C20587f m15549z1() {
        C20587f colorScheme = m15531B1().getColorScheme();
        if (colorScheme != null) {
            return colorScheme;
        }
        int i10 = C20587f.f66800k;
        return C20587f.a.m27135d();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final C11507I0.b getCallback() {
        return this;
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10896c implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C20587f f40121b;

        public C10896c(C20587f c20587f) {
            this.f40121b = c20587f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            C10894a c10894a = PlaylistFragment.f40088g0;
            PlaylistFragment.this.getFloatingElementsViewModel().propagate(this.f40121b);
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

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10899f implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4762f f40124a;

        public C10899f(C4762f c4762f) {
            this.f40124a = c4762f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.f40124a.invoke();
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

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10900g implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C9888i f40125a;

        public C10900g(C9888i c9888i) {
            this.f40125a = c9888i;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.f40125a.invoke();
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

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10901h implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4762f f40126a;

        public C10901h(C4762f c4762f) {
            this.f40126a = c4762f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.f40126a.invoke();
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

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10902i implements Animator.AnimatorListener {
        public C10902i() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            AbstractC22656tb abstractC22656tb = PlaylistFragment.this.f40106d;
            if (abstractC22656tb == null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            ComposeView floatingAppBarContainer = abstractC22656tb.f75276d0;
            C19981l.m26524f(floatingAppBarContainer, "floatingAppBarContainer");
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

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10903j implements Animator.AnimatorListener {
        public C10903j() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            AbstractC22656tb abstractC22656tb = PlaylistFragment.this.f40106d;
            if (abstractC22656tb == null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            ComposeView floatingAppBarContainer = abstractC22656tb.f75276d0;
            C19981l.m26524f(floatingAppBarContainer, "floatingAppBarContainer");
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
