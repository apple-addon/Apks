package com.apple.android.music.collection.mediaapi.fragment;

import J4.C1483x;
import Nj.C1699g;
import Sb.F5;
import android.animation.Animator;
import android.content.Context;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.C2916n;
import androidx.lifecycle.InterfaceC2919q;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.BaseActivityFragmentViewModel;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.library.FastScroller;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.LibraryAlbum;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction;
import com.apple.android.music.medialibrary.events.AddToLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.ItemLoveSuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent;
import com.apple.android.music.medialibrary.events.UndoRemoveFromLibraryEvent;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import p020ai.InterfaceC2824d;
import p202ja.C5107c;
import p338q8.AbstractC6053p0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC2824d
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\r²\u0006\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u00058\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010\t\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\u0012\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "Lia/a$a;", "<init>", "()V", "Lcom/apple/android/music/mediaapi/models/Album;", Relationship.ALBUM_RELATIONSHIP_KEY, "", "alwaysShowToolTips", "isTooltipDismissed", "", "LBa/C$d;", "accumulator", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AlbumFragment extends BaseActivityFragment implements p182ia.a.InterfaceC0705a {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ int f38618a0 = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public p220k7.e f38619H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public N8.q f38620L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f38621M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Parcelable f38622Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final androidx.lifecycle.d0 f38623T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final androidx.lifecycle.d0 f38624U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final p020ai.t f38625V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final e f38626W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final C3288i f38627X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final C3291j f38628Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final C3294k f38629Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f38630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap<String, Object> f38631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f38632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f38633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AbstractC6053p0 f38634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ExclusiveViewPoolEpoxyRecyclerView f38635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FastScroller f38636g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AlbumPageController f38637h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c f38638j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public B f38639k;
    public Loader l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public p032b8.c f38640x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public View f38641y;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f38642a;

        static {
            int[] iArr = new int[com.apple.android.music.collection.mediaapi.viewmodel.h.values().length];
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_ML_NOT_READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.h.CONTAINER_REMOVED_FROM_LIB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.h.GENERIC_ERROR_WITH_RETRY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_SHOW_UPSELL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f38642a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p297o7.B {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AlbumViewModel albumViewModel, androidx.lifecycle.C c10, boolean z10, J9.a aVar, p032b8.c cVar) {
            super(albumViewModel, c10, z10, aVar, cVar);
            kotlin.jvm.internal.l.d(c10);
        }

        @Override // p297o7.B, p297o7.A
        public final void e(MediaEntity item) {
            LibraryAttributes albumLibraryAttributes;
            Attributes attributes;
            Integer trackCount;
            LibraryAttributes libraryAttributes;
            kotlin.jvm.internal.l.g(item, "item");
            int i10 = AlbumFragment.f38618a0;
            AlbumFragment albumFragment = AlbumFragment.this;
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 != null) {
                if (((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady() && albumFragment.w1().hasValidAlbumData()) {
                    Album data = albumFragment.w1().getData();
                    int iIntValue = 0;
                    boolean z10 = (data == null || (libraryAttributes = data.getLibraryAttributes()) == null || !libraryAttributes.getInMyLibrary()) ? false : true;
                    Album data2 = albumFragment.w1().getData();
                    boolean z11 = (!(data2 == null || data2.isExplicit()) || p202ja.U.c()) && !z10;
                    Album data3 = albumFragment.w1().getData();
                    if (data3 != null) {
                        data3.getTitle();
                    }
                    Album data4 = albumFragment.w1().getData();
                    if (data4 != null) {
                        data4.getId();
                    }
                    Album data5 = albumFragment.w1().getData();
                    if (data5 != null) {
                        data5.getPersistentId();
                    }
                    if (albumFragment.w1().getData() == null || !z11) {
                        return;
                    }
                    Album data6 = albumFragment.w1().getData();
                    if (data6 != null) {
                        data6.getTitle();
                    }
                    Album data7 = albumFragment.w1().getData();
                    if (data7 != null) {
                        data7.getId();
                    }
                    Album data8 = albumFragment.w1().getData();
                    if (data8 != null) {
                        data8.getPersistentId();
                    }
                    Album data9 = albumFragment.w1().getData();
                    if (data9 == null || (albumLibraryAttributes = data9.getLibraryAttributes()) == null) {
                        Album data10 = albumFragment.w1().getData();
                        CollectionItemView collectionItemView = data10 != null ? data10.toCollectionItemView(null) : null;
                        AlbumCollectionItem albumCollectionItem = collectionItemView instanceof AlbumCollectionItem ? (AlbumCollectionItem) collectionItemView : null;
                        if (albumCollectionItem == null) {
                            return;
                        } else {
                            albumLibraryAttributes = new AlbumLibraryAttributes(albumCollectionItem);
                        }
                    }
                    boolean z12 = albumLibraryAttributes instanceof AlbumLibraryAttributes;
                    AlbumLibraryAttributes albumLibraryAttributes2 = z12 ? (AlbumLibraryAttributes) albumLibraryAttributes : null;
                    if (albumLibraryAttributes2 != null) {
                        albumLibraryAttributes2.setInMyLibrary(true);
                    }
                    albumLibraryAttributes.setActionButtonState(albumLibraryAttributes.getIsDownloaded() ? 3 : 1);
                    AlbumLibraryAttributes albumLibraryAttributes3 = z12 ? (AlbumLibraryAttributes) albumLibraryAttributes : null;
                    if (albumLibraryAttributes3 != null) {
                        Album data11 = albumFragment.w1().getData();
                        if (data11 != null && (attributes = data11.getAttributes()) != null && (trackCount = attributes.getTrackCount()) != null) {
                            iIntValue = trackCount.intValue();
                        }
                        albumLibraryAttributes3.setLibraryItemCount(iIntValue);
                    }
                    Album data12 = albumFragment.w1().getData();
                    if (data12 != null) {
                        data12.setLibraryAttributes(albumLibraryAttributes);
                    }
                    AlbumPageController albumPageController = albumFragment.f38637h;
                    if (albumPageController != null) {
                        albumPageController.setData(albumFragment.w1().getData(), albumFragment.w1().getSelectedItemIds());
                    } else {
                        kotlin.jvm.internal.l.m("albumPageController");
                        throw null;
                    }
                }
            }
        }

        @Override // p297o7.B, p297o7.A
        public final void m() {
            int i10 = AlbumFragment.f38618a0;
            Bundle bundle = new Bundle();
            DialogHostFragmentKt.b(bundle);
            M9.p.p(E1.M.g(AlbumFragment.this), R.id.downloading_fragment, bundle, null, null, 12);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        public d() {
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p036bc.e.b(false, H0.i.c(963952549, true, new C3300m(AlbumFragment.this), interfaceC6988n2), interfaceC6988n2, 48, 1);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements b8.c.a {
        public e() {
        }

        @Override // b8.c.a
        public final void a(float f10) {
            int i10 = AlbumFragment.f38618a0;
            AlbumFragment.this.w1().updatePreviewPlayProgress(f10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public f() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return AlbumFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f f38648a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(f fVar) {
            super(0);
            this.f38648a = fVar;
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
            return (androidx.lifecycle.g0) this.f38648a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f38649a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(p020ai.k kVar) {
            super(0);
            this.f38649a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return ((androidx.lifecycle.g0) this.f38649a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f38650a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(p020ai.k kVar) {
            super(0);
            this.f38650a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f38650a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f38652b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(p020ai.k kVar) {
            super(0);
            this.f38652b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory;
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f38652b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            androidx.lifecycle.e0.c defaultViewModelProviderFactory2 = AlbumFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public k() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return AlbumFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ k f38654a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(k kVar) {
            super(0);
            this.f38654a = kVar;
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
            return (androidx.lifecycle.g0) this.f38654a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f38655a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(p020ai.k kVar) {
            super(0);
            this.f38655a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return ((androidx.lifecycle.g0) this.f38655a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f38656a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(p020ai.k kVar) {
            super(0);
            this.f38656a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f38656a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    public AlbumFragment() {
        f fVar = new f();
        p020ai.m mVar = p020ai.m.NONE;
        p020ai.k kVarA = p020ai.l.a(mVar, new g(fVar));
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        this.f38623T = androidx.fragment.app.a0.a(this, h3.b(BaseActivityFragmentViewModel.class), new h(kVarA), new i(kVarA), new j(kVarA));
        I.A0 a10 = new I.A0(this, 5);
        p020ai.k kVarA2 = p020ai.l.a(mVar, new l(new k()));
        this.f38624U = androidx.fragment.app.a0.a(this, h3.b(AlbumViewModel.class), new m(kVarA2), new n(kVarA2), a10);
        this.f38625V = p020ai.l.b(new N0.i(1));
        this.f38626W = new e();
        int i10 = 0;
        this.f38627X = new C3288i(this, i10);
        this.f38628Y = new C3291j(this, i10);
        this.f38629Z = new C3294k(this, i10);
    }

    public static p184ic.a r1(AlbumFragment albumFragment) {
        return new p184ic.a(albumFragment.getActivity(), albumFragment.metricsPageRenderEvent);
    }

    /* JADX WARN: Code duplicated, block: B:156:0x0233  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x0087  */
    /* JADX WARN: Code duplicated, block: B:48:0x009f  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ab  */
    public static Unit s1(AlbumFragment albumFragment, Pair pair) {
        Relationship relationship;
        MediaEntity[] entities;
        ActivityC2871t activity;
        androidx.fragment.app.H hM;
        Integer trackCount;
        AlbumPageController albumPageController;
        Artwork editorialVideoPreviewFrameArtwork;
        String artworkBGColor;
        int i10 = 1;
        albumFragment.w1().getLaunchMode();
        Loader loader = albumFragment.l;
        if (loader == null) {
            kotlin.jvm.internal.l.m("loaderView");
            throw null;
        }
        if (loader.isShown()) {
            Loader loader2 = albumFragment.l;
            if (loader2 == null) {
                kotlin.jvm.internal.l.m("loaderView");
                throw null;
            }
            loader2.b();
        }
        PageRenderEvent pageRenderEvent = albumFragment.metricsPageRenderEvent;
        if (pageRenderEvent != null) {
            pageRenderEvent.setPrimaryDataParseStartTime(System.currentTimeMillis());
        }
        AlbumPageController albumPageController2 = albumFragment.f38637h;
        if (albumPageController2 == null) {
            kotlin.jvm.internal.l.m("albumPageController");
            throw null;
        }
        albumPageController2.setLaunchMode(albumFragment.w1().getLaunchMode());
        Album album = (Album) pair.getFirst();
        Boolean boolValueOf = albumFragment.f38621M ? Boolean.valueOf(albumFragment.f38632c) : null;
        AlbumPageController albumPageController3 = albumFragment.f38637h;
        if (albumPageController3 == null) {
            kotlin.jvm.internal.l.m("albumPageController");
            throw null;
        }
        boolean z10 = (albumPageController3.getAlbum() != null) && (album instanceof LibraryAlbum);
        if (album != null && !z10) {
            if (albumFragment.f38632c) {
                albumPageController = albumFragment.f38637h;
                if (albumPageController != null) {
                    kotlin.jvm.internal.l.m("albumPageController");
                    throw null;
                }
                albumFragment.f38632c = albumPageController.getAlbumPresenter().o(album);
                editorialVideoPreviewFrameArtwork = album.getEditorialVideoPreviewFrameArtwork(EditorialVideo.Flavor.DETAIL_TALL);
                if (editorialVideoPreviewFrameArtwork != null || (artworkBGColor = editorialVideoPreviewFrameArtwork.getBgColor()) == null) {
                    artworkBGColor = album.getArtworkBGColor();
                }
                com.apple.android.music.utils.F.i(com.apple.android.music.utils.F.o(artworkBGColor));
            } else {
                AlbumPageController albumPageController4 = albumFragment.f38637h;
                if (albumPageController4 == null) {
                    kotlin.jvm.internal.l.m("albumPageController");
                    throw null;
                }
                if (albumPageController4.getAlbumPresenter().o(album)) {
                    albumPageController = albumFragment.f38637h;
                    if (albumPageController != null) {
                        kotlin.jvm.internal.l.m("albumPageController");
                        throw null;
                    }
                    albumFragment.f38632c = albumPageController.getAlbumPresenter().o(album);
                    editorialVideoPreviewFrameArtwork = album.getEditorialVideoPreviewFrameArtwork(EditorialVideo.Flavor.DETAIL_TALL);
                    if (editorialVideoPreviewFrameArtwork != null) {
                        artworkBGColor = album.getArtworkBGColor();
                    } else {
                        artworkBGColor = album.getArtworkBGColor();
                    }
                    com.apple.android.music.utils.F.i(com.apple.android.music.utils.F.o(artworkBGColor));
                }
            }
        }
        if (album != null && !z10) {
            boolean z11 = albumFragment.f38621M;
            AlbumPageController albumPageController5 = albumFragment.f38637h;
            if (albumPageController5 == null) {
                kotlin.jvm.internal.l.m("albumPageController");
                throw null;
            }
            albumFragment.w1().updateColorScheme(albumPageController5.getAlbumPresenter().a(album, albumFragment.f38632c));
            p258m7.f colorScheme = albumFragment.w1().getColorScheme();
            if (colorScheme == null) {
                int i11 = p258m7.f.f65148k;
                colorScheme = m7.f.a.d();
            }
            albumFragment.u1(colorScheme, z11);
        }
        AlbumPageController albumPageController6 = albumFragment.f38637h;
        if (albumPageController6 == null) {
            kotlin.jvm.internal.l.m("albumPageController");
            throw null;
        }
        if (albumPageController6.getAlbum() == null) {
            AlbumPageController albumPageController7 = albumFragment.f38637h;
            if (albumPageController7 == null) {
                kotlin.jvm.internal.l.m("albumPageController");
                throw null;
            }
            albumPageController7.setPageData(albumFragment.w1().getPageResponse());
            AlbumPageController albumPageController8 = albumFragment.f38637h;
            if (albumPageController8 == null) {
                kotlin.jvm.internal.l.m("albumPageController");
                throw null;
            }
            albumPageController8.setData(pair.getFirst(), pair.getSecond());
        } else if (!(((Album) pair.getFirst()) instanceof LibraryAlbum)) {
            AlbumPageController albumPageController9 = albumFragment.f38637h;
            if (albumPageController9 == null) {
                kotlin.jvm.internal.l.m("albumPageController");
                throw null;
            }
            albumPageController9.setPageData(albumFragment.w1().getPageResponse());
            AlbumPageController albumPageController10 = albumFragment.f38637h;
            if (albumPageController10 == null) {
                kotlin.jvm.internal.l.m("albumPageController");
                throw null;
            }
            albumPageController10.setData(pair.getFirst(), pair.getSecond());
        }
        if (album != null) {
            album.getTitle();
        }
        if (album != null) {
            album.getId();
        }
        if (album != null) {
            album.getPersistentId();
        }
        albumFragment.w1().getLaunchMode();
        Objects.toString(album);
        if (album != null) {
            String id2 = album.getId();
            albumFragment.f38630a = id2;
            if (!albumFragment.f38621M) {
                PageRenderEvent pageRenderEvent2 = albumFragment.metricsPageRenderEvent;
                if (pageRenderEvent2 != null) {
                    pageRenderEvent2.updatePageId(id2);
                }
                Attributes attributes = album.getAttributes();
                String name = attributes != null ? attributes.getName() : null;
                HashMap<String, Object> mapB = name != null ? J3.B.b(GetTracksResponseConstants.RESPONSE_KEY_CONTENT, name) : null;
                albumFragment.f38631b = mapB;
                PageRenderEvent pageRenderEvent3 = albumFragment.metricsPageRenderEvent;
                if (pageRenderEvent3 != null) {
                    pageRenderEvent3.updatePageDetails(mapB);
                }
                com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                com.apple.android.music.metrics.c.i(albumFragment, null);
                albumFragment.f38621M = true;
            }
            if (!(kotlin.jvm.internal.l.c(boolValueOf, Boolean.valueOf(albumFragment.f38632c)) && albumFragment.f38633d) && (!kotlin.jvm.internal.l.c(boolValueOf, Boolean.TRUE) || albumFragment.f38632c)) {
                if (albumFragment.f38632c) {
                    ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = albumFragment.f38635f;
                    if (exclusiveViewPoolEpoxyRecyclerView == null) {
                        kotlin.jvm.internal.l.m("recyclerView");
                        throw null;
                    }
                    androidx.lifecycle.C viewLifecycleOwner = albumFragment.getViewLifecycleOwner();
                    kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                    com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.c(exclusiveViewPoolEpoxyRecyclerView, viewLifecycleOwner, albumFragment.getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), false, 24);
                } else if (!albumFragment.isAddMusicMode() && albumFragment.getActivity() != null) {
                    ActivityC2871t activity2 = albumFragment.getActivity();
                    TopNavigationActivity topNavigationActivity = activity2 instanceof TopNavigationActivity ? (TopNavigationActivity) activity2 : null;
                    if (topNavigationActivity != null) {
                        View viewFindViewById = topNavigationActivity.findViewById(R.id.activity_offline_feedback);
                        if (viewFindViewById == null || viewFindViewById.getVisibility() != 0) {
                            View viewFindViewById2 = topNavigationActivity.findViewById(R.id.activity_addmusic_feedback);
                            if (viewFindViewById2 == null || viewFindViewById2.getVisibility() != 0) {
                                Integer.valueOf(0);
                            } else {
                                View viewFindViewById3 = topNavigationActivity.findViewById(R.id.activity_addmusic_feedback);
                                if (viewFindViewById3 != null) {
                                    int height = viewFindViewById3.getHeight();
                                    ViewGroup.LayoutParams layoutParams = viewFindViewById3.getLayoutParams();
                                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                                    int i12 = height + (marginLayoutParams != null ? marginLayoutParams.topMargin : 0);
                                    ViewGroup.LayoutParams layoutParams2 = viewFindViewById3.getLayoutParams();
                                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                                    Integer.valueOf(i12 + (marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0));
                                }
                            }
                        } else {
                            View viewFindViewById4 = topNavigationActivity.findViewById(R.id.activity_offline_feedback);
                            if (viewFindViewById4 != null) {
                                int height2 = viewFindViewById4.getHeight();
                                ViewGroup.LayoutParams layoutParams3 = viewFindViewById4.getLayoutParams();
                                ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                                int i13 = height2 + (marginLayoutParams3 != null ? marginLayoutParams3.topMargin : 0);
                                ViewGroup.LayoutParams layoutParams4 = viewFindViewById4.getLayoutParams();
                                ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
                                Integer.valueOf(i13 + (marginLayoutParams4 != null ? marginLayoutParams4.bottomMargin : 0));
                            }
                        }
                    }
                    ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView2 = albumFragment.f38635f;
                    if (exclusiveViewPoolEpoxyRecyclerView2 == null) {
                        kotlin.jvm.internal.l.m("recyclerView");
                        throw null;
                    }
                    androidx.lifecycle.C viewLifecycleOwner2 = albumFragment.getViewLifecycleOwner();
                    kotlin.jvm.internal.l.f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
                    com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.d(exclusiveViewPoolEpoxyRecyclerView2, viewLifecycleOwner2, albumFragment.getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), true);
                }
                albumFragment.f38633d = true;
            }
            if (album.getId() != null) {
                albumFragment.w1().getLaunchMode();
                LibraryAttributes libraryAttributes = album.getLibraryAttributes();
                if (libraryAttributes != null) {
                    libraryAttributes.getInMyLibrary();
                }
                LibraryAttributes libraryAttributes2 = album.getLibraryAttributes();
                if (libraryAttributes2 != null) {
                    libraryAttributes2.getIsDownloaded();
                }
                int launchMode = albumFragment.w1().getLaunchMode();
                Attributes attributes2 = album.getAttributes();
                int iIntValue = (attributes2 == null || (trackCount = attributes2.getTrackCount()) == null) ? 0 : trackCount.intValue();
                albumFragment.getId();
                album.getLibraryAttributes();
                LibraryAttributes libraryAttributes3 = album.getLibraryAttributes();
                AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes3 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes3 : null;
                int libraryItemCount = albumLibraryAttributes != null ? albumLibraryAttributes.getLibraryItemCount() : 0;
                LibraryAttributes libraryAttributes4 = album.getLibraryAttributes();
                AlbumLibraryAttributes albumLibraryAttributes2 = libraryAttributes4 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes4 : null;
                if (albumLibraryAttributes2 != null) {
                    albumLibraryAttributes2.getDownloadedItemCount();
                }
                boolean z12 = launchMode == 1 || (iIntValue > 0 && libraryItemCount > 0 && iIntValue == libraryItemCount);
                albumFragment.getId();
                LibraryAttributes libraryAttributes5 = album.getLibraryAttributes();
                if (libraryAttributes5 != null) {
                    libraryAttributes5.setInMyLibrary(z12);
                }
                boolean zX1 = x1(album, albumFragment.w1().getLaunchMode());
                LibraryAttributes libraryAttributes6 = album.getLibraryAttributes();
                if (libraryAttributes6 != null) {
                    libraryAttributes6.setDownloaded(zX1);
                }
                LibraryAttributes libraryAttributes7 = album.getLibraryAttributes();
                boolean z13 = libraryAttributes7 != null && libraryAttributes7.getActionButtonState() == 2;
                albumFragment.t1();
                albumFragment.w1().getHighlightedTrackId();
                String highlightedTrackId = albumFragment.w1().getHighlightedTrackId();
                if (highlightedTrackId != null) {
                    Map<String, Relationship> relationships = album.getRelationships();
                    if (relationships == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) {
                        album.getTitle();
                    } else if (albumFragment.getView() != null && ((activity = albumFragment.getActivity()) == null || (hM = activity.M()) == null || !hM.Q())) {
                        int length = entities.length;
                        for (int i14 = 0; i14 < length; i14++) {
                            MediaEntity mediaEntity = entities[i14];
                            mediaEntity.getTitle();
                            mediaEntity.getId();
                            mediaEntity.getPersistentId();
                            if (highlightedTrackId.equals(mediaEntity.getId())) {
                                AlbumPageController albumPageController11 = albumFragment.f38637h;
                                if (albumPageController11 == null) {
                                    kotlin.jvm.internal.l.m("albumPageController");
                                    throw null;
                                }
                                String strConstructTrackItemId = albumPageController11.constructTrackItemId(mediaEntity);
                                p337q7.c cVar = new p337q7.c(mediaEntity);
                                cVar.p(strConstructTrackItemId);
                                long j10 = cVar.f37592a;
                                albumFragment.w1().getIsPlayableOnLoad();
                                if (albumFragment.w1().getIsPlayableOnLoad()) {
                                    mediaEntity.getTitle();
                                    LibraryAttributes libraryAttributes8 = album.getLibraryAttributes();
                                    AlbumLibraryAttributes albumLibraryAttributes3 = libraryAttributes8 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes8 : null;
                                    if (albumLibraryAttributes3 != null) {
                                        albumLibraryAttributes3.getLibraryItemCount();
                                    }
                                    CollectionItemView collectionItemView = album.toCollectionItemView(null);
                                    CollectionItemView collectionItemView2 = mediaEntity.toCollectionItemView(null);
                                    F9.a.b bVar2 = new F9.a.b();
                                    bVar2.f4110a = albumFragment.w1().getIsShowOfflineContentOnly();
                                    bVar2.f4114e = albumFragment.w1().getLaunchMode() == 1;
                                    F9.a aVar = new F9.a(bVar2);
                                    Context contextRequireContext = albumFragment.requireContext();
                                    kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
                                    com.apple.android.music.player.L0.f45981a.getClass();
                                    com.apple.android.music.player.L0.r(i14, aVar, contextRequireContext, collectionItemView, collectionItemView2, null, false, false, true, false);
                                    albumFragment.w1().setPlayableOnLoad(false);
                                    Bundle arguments = albumFragment.getArguments();
                                    if (arguments != null) {
                                        arguments.putBoolean("playableOnLoad", false);
                                    }
                                }
                                androidx.lifecycle.C viewLifecycleOwner3 = albumFragment.getViewLifecycleOwner();
                                kotlin.jvm.internal.l.f(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
                                C1699g.c(E.a.g(viewLifecycleOwner3), null, null, new C3309p(j10, albumFragment, null), 3).G(new Sa.C(i10));
                                break;
                            }
                        }
                    }
                }
                albumFragment.v1();
                if (!z13) {
                    albumFragment.invalidateOptionsMenu();
                }
            } else {
                albumFragment.initLoadContent();
                albumFragment.invalidateOptionsMenu();
            }
            PageRenderEvent pageRenderEvent4 = albumFragment.metricsPageRenderEvent;
            if (pageRenderEvent4 != null) {
                pageRenderEvent4.setPrimaryDataParseEndTime(System.currentTimeMillis());
            }
        }
        return Unit.f62964a;
    }

    public static boolean x1(Album album, int i10) {
        Integer trackCount;
        Attributes attributes = album.getAttributes();
        int iIntValue = (attributes == null || (trackCount = attributes.getTrackCount()) == null) ? 0 : trackCount.intValue();
        LibraryAttributes libraryAttributes = album.getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
        int libraryItemCount = albumLibraryAttributes != null ? albumLibraryAttributes.getLibraryItemCount() : 0;
        LibraryAttributes libraryAttributes2 = album.getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes2 = libraryAttributes2 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes2 : null;
        int downloadedItemCount = albumLibraryAttributes2 != null ? albumLibraryAttributes2.getDownloadedItemCount() : 0;
        LibraryAttributes libraryAttributes3 = album.getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes3 = libraryAttributes3 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes3 : null;
        int availableItemCount = albumLibraryAttributes3 != null ? albumLibraryAttributes3.getAvailableItemCount() : 0;
        return i10 != 1 ? !(iIntValue <= 0 || downloadedItemCount <= 0 || availableItemCount <= 0 || availableItemCount != downloadedItemCount) : !(libraryItemCount <= 0 || downloadedItemCount <= 0 || availableItemCount <= 0 || availableItemCount != downloadedItemCount);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
        return false;
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final boolean canLoadContent() {
        Context context = getContext();
        if (context == null) {
            return false;
        }
        Album data = w1().getData();
        if (((p262mb.b) Oc.c.h().f()).h(context)) {
            return true;
        }
        return data != null && x1(data, w1().getLaunchMode());
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPage() {
        String metricPageId = getMetricPageId();
        return metricPageId != null ? "Album_".concat(metricPageId) : super.getMetricPage();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final HashMap<String, Object> getMetricPageDetails() {
        HashMap<String, Object> map = this.f38631b;
        return map == null ? super.getMetricPageDetails() : map;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("adamId") : null;
        Bundle arguments2 = getArguments();
        if ((arguments2 != null ? arguments2.getInt("launchMode") : 0) == 1) {
            return "LibraryItem";
        }
        return string == null ? this.f38630a : string;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "Album";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageUrl() {
        return "";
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
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f38635f;
        if (exclusiveViewPoolEpoxyRecyclerView != null) {
            return exclusiveViewPoolEpoxyRecyclerView;
        }
        kotlin.jvm.internal.l.m("recyclerView");
        throw null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final List<p160h8.a> getTitleScrollListenerViewBundles() {
        return (List) this.f38625V.getValue();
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

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
        super.observeChangesForNavigationFragment();
        com.apple.android.music.viewmodel.d dVar = this.observeChangesFromActivity;
        if (dVar != null) {
            dVar.observeEvent(63, new BasePropertiesChangeViewModelObserver<DownloadServiceProgressAvailableEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.observeChangesForNavigationFragment.1
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(DownloadServiceProgressAvailableEvent event) throws Throwable {
                    if (event != null) {
                        AlbumFragment.this.onDownloadServiceProgressAvailableEvent(event);
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    @InterfaceC2824d
    public final void onActivityCreated(Bundle bundle) {
        int i10 = 4;
        super.onActivityCreated(bundle);
        AlbumViewModel albumViewModelW1 = w1();
        int i11 = p258m7.f.f65148k;
        albumViewModelW1.updateColorScheme(m7.f.a.d());
        ActivityC2871t activityC2871tRequireActivity = requireActivity();
        kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
        this.f38640x = new p032b8.c(activityC2871tRequireActivity, this.f38626W);
        w1().setAddMusicMode(isAddMusicMode());
        AlbumViewModel albumViewModelW2 = w1();
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        boolean zIsAddMusicMode = isAddMusicMode();
        J9.a playlistSession = w1().getPlaylistSession();
        p032b8.c cVar = this.f38640x;
        if (cVar == null) {
            kotlin.jvm.internal.l.m("previewPlayer");
            throw null;
        }
        this.f38638j = new c(albumViewModelW2, viewLifecycleOwner, zIsAddMusicMode, playlistSession, cVar);
        ActivityC2871t activityC2871tRequireActivity2 = requireActivity();
        kotlin.jvm.internal.l.f(activityC2871tRequireActivity2, "requireActivity(...)");
        c cVar2 = this.f38638j;
        if (cVar2 == null) {
            kotlin.jvm.internal.l.m("albumCallbacks");
            throw null;
        }
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        boolean zIsAddMusicMode2 = isAddMusicMode();
        boolean zIsDownloadedMusicMode = isDownloadedMusicMode();
        J9.a playlistSession2 = getPlaylistSession();
        com.apple.android.music.collection.mediaapi.controller.b bVar = new com.apple.android.music.collection.mediaapi.controller.b(contextRequireContext, zIsAddMusicMode2, zIsDownloadedMusicMode, playlistSession2 != null ? Boolean.valueOf(playlistSession2.C()) : null);
        FloatingElementsViewModel floatingElementsViewModel = getFloatingElementsViewModel();
        Bundle arguments = getArguments();
        androidx.lifecycle.C viewLifecycleOwner2 = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        AlbumPageController albumPageController = new AlbumPageController(activityC2871tRequireActivity2, cVar2, bVar, floatingElementsViewModel, arguments, viewLifecycleOwner2);
        this.f38637h = albumPageController;
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f38635f;
        if (exclusiveViewPoolEpoxyRecyclerView == null) {
            kotlin.jvm.internal.l.m("recyclerView");
            throw null;
        }
        exclusiveViewPoolEpoxyRecyclerView.setAdapter(albumPageController.getAdapter());
        if (!isAddMusicMode()) {
            Drawable drawable = Ia.d.f7557a;
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView2 = this.f38635f;
            if (exclusiveViewPoolEpoxyRecyclerView2 == null) {
                kotlin.jvm.internal.l.m("recyclerView");
                throw null;
            }
            AlbumPageController albumPageController2 = this.f38637h;
            if (albumPageController2 == null) {
                kotlin.jvm.internal.l.m("albumPageController");
                throw null;
            }
            Ia.d.a.b(exclusiveViewPoolEpoxyRecyclerView2, albumPageController2);
        }
        Bundle arguments2 = getArguments();
        this.numOfFragmentsToPop = arguments2 != null ? arguments2.getInt("intent_key_fragments_to_pop", 0) : 0;
        w1().withArguments(getArguments());
        if (getContext() instanceof BaseActivity) {
            Context context = getContext();
            kotlin.jvm.internal.l.e(context, "null cannot be cast to non-null type com.apple.android.music.common.activity.BaseActivity");
            new WeakReference(((BaseActivity) context).f41165q0);
        }
        Loader loader = this.l;
        if (loader == null) {
            kotlin.jvm.internal.l.m("loaderView");
            throw null;
        }
        if (!loader.isShown()) {
            Loader loader2 = this.l;
            if (loader2 == null) {
                kotlin.jvm.internal.l.m("loaderView");
                throw null;
            }
            loader2.e(true);
        }
        Bundle arguments3 = getArguments();
        Integer numValueOf = arguments3 != null ? Integer.valueOf(arguments3.getInt("intent_destination_id", R.id.destination_none)) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.action_song) {
            w1().loadAlbumBySong().observe(getViewLifecycleOwner(), new AlbumFragment$sam$androidx_lifecycle_Observer$0(new Sb.K1(this, 2)));
        }
        w1().getSaveRecyclerViewStatusLiveData().observe(getViewLifecycleOwner(), new AlbumFragment$sam$androidx_lifecycle_Observer$0(new F5(this, i10)));
        C2916n.b((Qj.x0) C5107c.f60728X.getValue(), null, 3).observe(getViewLifecycleOwner(), this.f38628Y);
        w1().getResult().observe(getViewLifecycleOwner(), new AlbumFragment$sam$androidx_lifecycle_Observer$0(new Z.k(this, i10)));
        w1().getErrorLiveData().observe(getViewLifecycleOwner(), this.f38627X);
        w1().getInvalidateOptionsMenuLiveData().observe(getViewLifecycleOwner(), this.f38629Z);
        androidx.lifecycle.C viewLifecycleOwner3 = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1699g.c(E.a.g(viewLifecycleOwner3), null, null, new C3297l(this, null), 3);
        w1().loadAlbumData();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibraryFailedMLEvent(AddToLibraryFailedMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        B b10 = this.f38639k;
        if (b10 != null) {
            b10.c(e10);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        B b10 = this.f38639k;
        if (b10 != null) {
            b10.d(e10);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetCollapsed() {
        super.onBottomSheetCollapsed();
        AlbumPageController albumPageController = this.f38637h;
        if (albumPageController != null) {
            albumPageController.restartMotion();
        } else {
            kotlin.jvm.internal.l.m("albumPageController");
            throw null;
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetExpanded() {
        super.onBottomSheetExpanded();
        AlbumPageController albumPageController = this.f38637h;
        if (albumPageController != null) {
            albumPageController.pauseMotion();
        } else {
            kotlin.jvm.internal.l.m("albumPageController");
            throw null;
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p182ia.a.InterfaceC0705a
    public final void onBrowserConnected(C1483x mediaBrowser) {
        kotlin.jvm.internal.l.g(mediaBrowser, "mediaBrowser");
        v1();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        p182ia.a.a(this);
        PageRenderEvent pageRenderEvent = new PageRenderEvent(this);
        this.metricsPageRenderEvent = pageRenderEvent;
        if (bundle == null) {
            pageRenderEvent.setPageRequestTime(System.currentTimeMillis());
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        pushPlayActivityFeatureName("album_detail");
        this.f38634e = (AbstractC6053p0) androidx.databinding.g.d(inflater, R.layout.album_fragment_main_view, viewGroup, false, androidx.databinding.g.f30585b);
        if (!isAddMusicMode()) {
            AbstractC6053p0 abstractC6053p0 = this.f38634e;
            if (abstractC6053p0 == null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            p1.i1.c cVar = p1.i1.c.f67935a;
            ComposeView composeView = abstractC6053p0.f73165Z;
            composeView.setViewCompositionStrategy(cVar);
            composeView.setContent(new H0.h(518942327, new d(), true));
        }
        AbstractC6053p0 abstractC6053p1 = this.f38634e;
        if (abstractC6053p1 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        View view = abstractC6053p1.f30564d;
        this.rootView = view instanceof ViewGroup ? (ViewGroup) view : null;
        this.f38635f = abstractC6053p1.f73168c0;
        setDisplayOfflineBanner(false);
        AbstractC6053p0 abstractC6053p2 = this.f38634e;
        if (abstractC6053p2 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        FastScroller fastScroller = abstractC6053p2.f73164Y;
        this.f38636g = fastScroller;
        if (fastScroller == null) {
            kotlin.jvm.internal.l.m("fastScroller");
            throw null;
        }
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f38635f;
        if (exclusiveViewPoolEpoxyRecyclerView == null) {
            kotlin.jvm.internal.l.m("recyclerView");
            throw null;
        }
        fastScroller.setRecyclerView(exclusiveViewPoolEpoxyRecyclerView);
        FastScroller fastScroller2 = this.f38636g;
        if (fastScroller2 == null) {
            kotlin.jvm.internal.l.m("fastScroller");
            throw null;
        }
        fastScroller2.setActivated(false);
        FastScroller fastScroller3 = this.f38636g;
        if (fastScroller3 == null) {
            kotlin.jvm.internal.l.m("fastScroller");
            throw null;
        }
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView2 = this.f38635f;
        if (exclusiveViewPoolEpoxyRecyclerView2 == null) {
            kotlin.jvm.internal.l.m("recyclerView");
            throw null;
        }
        FastScroller.d dVar = new FastScroller.d(exclusiveViewPoolEpoxyRecyclerView2, fastScroller3);
        if (fastScroller3.getHeight() != 0) {
            dVar.f43658c = fastScroller3.getHeight();
        }
        fastScroller3.setScrollListener(dVar);
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView3 = this.f38635f;
        if (exclusiveViewPoolEpoxyRecyclerView3 == null) {
            kotlin.jvm.internal.l.m("recyclerView");
            throw null;
        }
        exclusiveViewPoolEpoxyRecyclerView3.getContext();
        exclusiveViewPoolEpoxyRecyclerView3.setLayoutManager(new LinearLayoutManager(1));
        AbstractC6053p0 abstractC6053p3 = this.f38634e;
        if (abstractC6053p3 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        this.l = abstractC6053p3.f73166a0.f71396X;
        this.f38641y = abstractC6053p3.f73167b0.f30564d;
        if (C5107c.c()) {
            AbstractC6053p0 abstractC6053p4 = this.f38634e;
            if (abstractC6053p4 == null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            abstractC6053p4.f73163X.setVisibility(8);
        }
        FastScroller fastScroller4 = this.f38636g;
        if (fastScroller4 == null) {
            kotlin.jvm.internal.l.m("fastScroller");
            throw null;
        }
        fastScroller4.bringToFront();
        this.f38619H = new p220k7.e();
        this.f38620L = com.apple.android.music.metrics.b.p(getContext());
        this.f38639k = new B(w1(), androidx.lifecycle.c0.a(w1()));
        return this.rootView;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
        super.onDestroy();
        p182ia.a.f(this);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        super.onDestroyView();
        p032b8.c cVar = this.f38640x;
        if (cVar != null) {
            cVar.f35390b.stop();
            cVar.c();
            p032b8.c cVar2 = this.f38640x;
            if (cVar2 == null) {
                kotlin.jvm.internal.l.m("previewPlayer");
                throw null;
            }
            cVar2.b();
        }
        int i10 = p258m7.f.f65148k;
        w1().updateColorScheme(m7.f.a.d());
        this.f38633d = false;
        AlbumPageController albumPageController = this.f38637h;
        if (albumPageController != null) {
            albumPageController.clear();
        } else {
            kotlin.jvm.internal.l.m("albumPageController");
            throw null;
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void onDownloadServiceProgressAvailableEvent(DownloadServiceProgressAvailableEvent event) throws Throwable {
        kotlin.jvm.internal.l.g(event, "event");
        super.onDownloadServiceProgressAvailableEvent(event);
        try {
            B b10 = this.f38639k;
            if (b10 != null) {
                C3338z c3338z = b10.f38662c;
                Dh.b<p398t8.c, Boolean> bVarA = event.a();
                if (bVarA != null) {
                    bVarA.a(Boolean.TRUE, c3338z);
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.l.g(item, "item");
        Album data = w1().getData();
        if (data != null) {
            data.getTitle();
        }
        Album data2 = w1().getData();
        if (data2 != null) {
            data2.getId();
        }
        Album data3 = w1().getData();
        if (data3 != null) {
            data3.getPersistentId();
        }
        switch (item.getItemId()) {
            case android.R.id.home:
                return super.onOptionsItemSelected(item);
            case R.id.action_more /* 2131361917 */:
                if (!item.isEnabled() || w1().getData() == null || !this.f38621M) {
                    return super.onOptionsItemSelected(item);
                }
                Album data4 = w1().getData();
                LibraryAttributes libraryAttributes = data4 != null ? data4.getLibraryAttributes() : null;
                AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
                if (albumLibraryAttributes != null) {
                    albumLibraryAttributes.setStrictLibraryInstance(w1().getLaunchMode() == 1);
                }
                Album data5 = w1().getData();
                String id2 = data5 != null ? data5.getId() : null;
                if (id2 == null || id2.length() == 0) {
                    ActivityC2871t activity = getActivity();
                    BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                    if (baseActivity != null) {
                        C3368b.c cVar = new C3368b.c();
                        cVar.f40223a = baseActivity.getString(R.string.no_internet_dialog_title);
                        cVar.f40224b = baseActivity.getString(R.string.no_internet_dialog_generic);
                        baseActivity.l0(cVar);
                    }
                } else {
                    Album data6 = w1().getData();
                    CollectionItemView collectionItemView = data6 != null ? data6.toCollectionItemView(null, false) : null;
                    F9.a.b bVar = new F9.a.b();
                    bVar.f4114e = w1().getLaunchMode() == 1;
                    bVar.f4110a = w1().getIsShowOfflineContentOnly();
                    AlbumPageController albumPageController = this.f38637h;
                    if (albumPageController == null) {
                        kotlin.jvm.internal.l.m("albumPageController");
                        throw null;
                    }
                    ActivityC2871t activity2 = getActivity();
                    if (activity2 != null) {
                        albumPageController.showActionSheet(activity2, collectionItemView, new F9.a(bVar), w1().getLaunchMode() == 1);
                        return true;
                    }
                }
                return true;
            case R.id.menu_item_positive_option /* 2131363698 */:
                popUntilAddMusicFragment();
                return true;
            case R.id.share_menu_item /* 2131364299 */:
                if (!item.isEnabled() || w1().getData() == null) {
                    return super.onOptionsItemSelected(item);
                }
                Album data7 = w1().getData();
                CollectionItemView collectionItemView2 = data7 != null ? data7.toCollectionItemView(null, false) : null;
                if (collectionItemView2 != null) {
                    String string = getString(R.string.share_album);
                    kotlin.jvm.internal.l.f(string, "getString(...)");
                    AlbumPageController albumPageController2 = this.f38637h;
                    if (albumPageController2 == null) {
                        kotlin.jvm.internal.l.m("albumPageController");
                        throw null;
                    }
                    Context contextRequireContext = requireContext();
                    kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
                    albumPageController2.shareItem(contextRequireContext, collectionItemView2, string);
                    return true;
                }
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
        Attributes attributes;
        super.onPause();
        if (this.f38640x == null || w1().getItemPreviewed() == null) {
            return;
        }
        MediaEntity itemPreviewed = w1().getItemPreviewed();
        if (itemPreviewed != null && (attributes = itemPreviewed.getAttributes()) != null) {
            attributes.setPreviewPlaying(Boolean.FALSE);
        }
        p032b8.c cVar = this.f38640x;
        if (cVar == null) {
            kotlin.jvm.internal.l.m("previewPlayer");
            throw null;
        }
        cVar.f35390b.stop();
        cVar.c();
        if (isAddMusicMode()) {
            w1().updateItemInViewModel(w1().getItemPreviewed());
        } else {
            w1().updateCollectionPageExtraSection();
        }
        w1().setItemPreviewed(null);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibraryFailedMLEvent(RemoveFromLibraryFailedMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        B b10 = this.f38639k;
        if (b10 != null) {
            b10.e(e10);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        B b10 = this.f38639k;
        if (b10 != null) {
            b10.f(e10);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableFailedMLEvent(RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        B b10 = this.f38639k;
        if (b10 != null) {
            b10.g(e10);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        B b10 = this.f38639k;
        if (b10 != null) {
            b10.h(e10);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        LibraryAttributes libraryAttributes;
        super.onResume();
        Album data = w1().getData();
        if (data == null || (libraryAttributes = data.getLibraryAttributes()) == null || libraryAttributes.getActionButtonState() != 2) {
            return;
        }
        w1().reloadData(false);
        w1().invalidateOptionsMenu();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSetOfflineAvailableSuccessMLEvent(SetOfflineAvailableSuccessMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        B b10 = this.f38639k;
        if (b10 != null) {
            ?? r10 = b10.f38660a;
            if (r10.isCurrentCollection(e10.f3287a)) {
                r10.reloadData(false);
                r10.invalidateOptionsMenu();
            }
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        B b10 = this.f38639k;
        if (b10 != null) {
            com.apple.android.music.download.controller.a.q(b10.f38662c);
        }
        if (MediaPlaybackPreferences.getInstance().areMusicVideosAllowed() != this.areMusicVideosAllowed) {
            this.areMusicVideosAllowed = MediaPlaybackPreferences.getInstance().areMusicVideosAllowed();
            w1().reloadData(false);
        }
        t1();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
        FastScroller fastScroller;
        FastScroller.d scrollListener;
        super.onStop();
        B b10 = this.f38639k;
        if (b10 != null) {
            com.apple.android.music.download.controller.a.u(b10.f38662c);
        }
        if (y1() && (fastScroller = this.f38636g) != null && (scrollListener = fastScroller.getScrollListener()) != null) {
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f38635f;
            if (exclusiveViewPoolEpoxyRecyclerView == null) {
                kotlin.jvm.internal.l.m("recyclerView");
                throw null;
            }
            exclusiveViewPoolEpoxyRecyclerView.l0(scrollListener);
        }
        PageRenderEvent pageRenderEvent = this.metricsPageRenderEvent;
        if (pageRenderEvent != null) {
            com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
            pageRenderEvent.collectData();
            com.apple.android.music.metrics.f.f().d(pageRenderEvent);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(I7.b e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        super.onSubscriptionStatusUpdateEvent(e10);
        if (e10.b() && e10.c()) {
            w1().setUpsellBannerTitle(null);
            AlbumPageController albumPageController = this.f38637h;
            if (albumPageController == null) {
                kotlin.jvm.internal.l.m("albumPageController");
                throw null;
            }
            albumPageController.setUpsellBannerTitle(null);
            refreshViews();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.I0.b
    public final void onTitleViewScrolled(int i10, float f10) {
        com.apple.android.music.common.I0.b bVar = this.titleScrollCallback;
        if (bVar != null && bVar != null) {
            bVar.onTitleViewScrolled(i10, f10);
        }
        if (y1()) {
            FastScroller fastScroller = this.f38636g;
            if (fastScroller == null) {
                kotlin.jvm.internal.l.m("fastScroller");
                throw null;
            }
            fastScroller.setActivated(f10 >= 1.0f);
            FastScroller fastScroller2 = this.f38636g;
            if (fastScroller2 != null) {
                fastScroller2.setVisibility(f10 >= 1.0f ? 0 : 8);
            } else {
                kotlin.jvm.internal.l.m("fastScroller");
                throw null;
            }
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onUndoRemoveFromLibraryEvent(UndoRemoveFromLibraryEvent event) {
        kotlin.jvm.internal.l.g(event, "event");
        B b10 = this.f38639k;
        if (b10 != null) {
            b10.i(event);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        if (C5107c.c()) {
            return;
        }
        getMainViewModel().getLiveStatusBarHeight().observe(getViewLifecycleOwner(), new AlbumFragment$sam$androidx_lifecycle_Observer$0(new Vb.B(this, 3)));
        AbstractC6053p0 abstractC6053p0 = this.f38634e;
        if (abstractC6053p0 != null) {
            abstractC6053p0.f73167b0.f71145Y.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i10 = AlbumFragment.f38618a0;
                    Context context = view2.getContext();
                    AlbumFragment albumFragment = this.f39147a;
                    ArrayList arrayList = new ArrayList();
                    HashMap map = new HashMap();
                    String str = p220k7.f.f61884a;
                    map.put("id", str);
                    map.put("locationType", ClickEvent.ClickTargetType.bubbleTip);
                    map.put("name", str);
                    arrayList.add(map);
                    com.apple.android.music.metrics.b.x(context, arrayList);
                    View view3 = albumFragment.f38641y;
                    if (view3 == null) {
                        kotlin.jvm.internal.l.m("classicalPrestoTooltipViewLayout");
                        throw null;
                    }
                    view3.setVisibility(8);
                    C5107c.i();
                    albumFragment.impressionLogger.l(str);
                }
            });
        } else {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void refreshAdapter(int i10) {
        if (i10 < 0) {
            w1().getSelectedItemIds().clear();
            AlbumPageController albumPageController = this.f38637h;
            if (albumPageController != null) {
                albumPageController.setData(w1().getData(), w1().getSelectedItemIds());
            } else {
                kotlin.jvm.internal.l.m("albumPageController");
                throw null;
            }
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void refreshViews() {
        if (w1().getData() != null) {
            if (!w1().hasValidAlbumData()) {
                p144gc.d dVarD = p144gc.d.d();
                Context context = getContext();
                dVarD.getClass();
                if (p144gc.d.f(context)) {
                    w1().reloadData(false);
                    return;
                }
            }
            if (!w1().isExplicitAlbum()) {
                w1().refreshData();
            } else {
                w1().isExplicitAlbum();
                w1().reloadData(false);
            }
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
        initLoadContent();
        w1().reloadData(false);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(com.apple.android.music.common.v0 newFavoriteStateItem) {
        kotlin.jvm.internal.l.g(newFavoriteStateItem, "newFavoriteStateItem");
        w1().reloadData(false);
    }

    public final void t1() {
        FastScroller fastScroller;
        FastScroller.d scrollListener;
        if (!y1() || (fastScroller = this.f38636g) == null || (scrollListener = fastScroller.getScrollListener()) == null) {
            return;
        }
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f38635f;
        if (exclusiveViewPoolEpoxyRecyclerView == null) {
            kotlin.jvm.internal.l.m("recyclerView");
            throw null;
        }
        exclusiveViewPoolEpoxyRecyclerView.l0(scrollListener);
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView2 = this.f38635f;
        if (exclusiveViewPoolEpoxyRecyclerView2 != null) {
            exclusiveViewPoolEpoxyRecyclerView2.j(scrollListener);
        } else {
            kotlin.jvm.internal.l.m("recyclerView");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0047 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0049  */
    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    /* JADX WARN: Code duplicated, block: B:24:0x006a  */
    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0072  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b1  */
    public final void u1(p258m7.f fVar, boolean z10) {
        AbstractC6053p0 abstractC6053p0;
        m7.c.a aVar;
        AbstractC6053p0 abstractC6053p1;
        Context context = getContext();
        if (context == null) {
            return;
        }
        p258m7.d dVarA = fVar.a();
        if (isAddMusicMode()) {
            return;
        }
        AbstractC6053p0 abstractC6053p2 = this.f38634e;
        if (abstractC6053p2 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        Drawable background = abstractC6053p2.f30564d.getBackground();
        ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
        int color = colorDrawable != null ? colorDrawable.getColor() : context.getColor(R.color.background_color);
        if (color == fVar.b()) {
            int i10 = p258m7.f.f65148k;
            if (color == m7.f.a.d().b()) {
                if (z10) {
                    aVar = p258m7.c.f65114g;
                    abstractC6053p1 = this.f38634e;
                    if (abstractC6053p1 != null) {
                        kotlin.jvm.internal.l.m("mBinding");
                        throw null;
                    }
                    View view = abstractC6053p1.f30564d;
                    kotlin.jvm.internal.l.f(view, "getRoot(...)");
                    int iB = fVar.b();
                    aVar.getClass();
                    m7.c.a.a(view, color, iB).addListener(new b(fVar));
                } else {
                    abstractC6053p0 = this.f38634e;
                    if (abstractC6053p0 != null) {
                        kotlin.jvm.internal.l.m("mBinding");
                        throw null;
                    }
                    abstractC6053p0.f30564d.setBackgroundColor(fVar.b());
                    getFloatingElementsViewModel().propagate(fVar);
                }
            }
        } else if (z10) {
            aVar = p258m7.c.f65114g;
            abstractC6053p1 = this.f38634e;
            if (abstractC6053p1 != null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            View view2 = abstractC6053p1.f30564d;
            kotlin.jvm.internal.l.f(view2, "getRoot(...)");
            int iB2 = fVar.b();
            aVar.getClass();
            m7.c.a.a(view2, color, iB2).addListener(new b(fVar));
        } else {
            abstractC6053p0 = this.f38634e;
            if (abstractC6053p0 != null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            abstractC6053p0.f30564d.setBackgroundColor(fVar.b());
            getFloatingElementsViewModel().propagate(fVar);
        }
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f38635f;
        if (exclusiveViewPoolEpoxyRecyclerView == null) {
            kotlin.jvm.internal.l.m("recyclerView");
            throw null;
        }
        exclusiveViewPoolEpoxyRecyclerView.setBackgroundColor(0);
        FastScroller fastScroller = this.f38636g;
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

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void updateLikedState(ItemLoveSuccessMLEvent event) {
        kotlin.jvm.internal.l.g(event, "event");
        AlbumViewModel albumViewModelW1 = w1();
        MediaLibrary.f fVar = event.f45412d;
        kotlin.jvm.internal.l.f(fVar, "getLikeState(...)");
        albumViewModelW1.updateLikeState(fVar);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void updatePlaybackState(int i10) {
        super.updatePlaybackState(i10);
        if (w1().updatePlaybackItemState(w1().getPlaybackStoreId(), i10)) {
            w1().refreshData();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void updatePlaybackTrack(String str, long j10) {
        if (!kotlin.jvm.internal.l.c(getCurrentPlaybackId(), w1().getPlaybackStoreId())) {
            boolean zUpdatePlaybackItemState = w1().updatePlaybackItemState(w1().getPlaybackStoreId(), 2);
            w1().setPlaybackStoreId(getCurrentPlaybackId());
            if (w1().updatePlaybackItemState(str, getCurrentPlaybackState()) || zUpdatePlaybackItemState) {
                w1().refreshData();
            }
        }
        super.updatePlaybackTrack(str, j10);
    }

    public final void v1() {
        Album data = w1().getData();
        w1().getIsAutomaticPlay();
        p182ia.a aVar = p182ia.a.f59741a;
        aVar.getClass();
        p182ia.a aVar2 = p182ia.a.f59741a;
        Objects.toString(data);
        Album data2 = w1().getData();
        if (data2 == null || (data2 instanceof LibraryAlbum) || !w1().getIsAutomaticPlay()) {
            return;
        }
        aVar.getClass();
        if (p182ia.a.f59746f != null) {
            AlbumPageController albumPageController = this.f38637h;
            if (albumPageController == null) {
                kotlin.jvm.internal.l.m("albumPageController");
                throw null;
            }
            albumPageController.automaticPlay(data2);
            w1().setAutomaticPlay(false);
            ActivityC2871t activity = getActivity();
            PlayerActivity playerActivity = activity instanceof PlayerActivity ? (PlayerActivity) activity : null;
            if (playerActivity != null) {
                Intent intent = playerActivity.getIntent();
                if (intent != null && intent.hasExtra("intent_key_automatic_play")) {
                    intent.removeExtra("intent_key_automatic_play");
                }
                playerActivity.f41256m1.setAttributeValue(30, Boolean.FALSE);
            }
        }
    }

    public final AlbumViewModel w1() {
        return (AlbumViewModel) this.f38624U.getValue();
    }

    public final boolean y1() {
        Map<String, Set<Integer>> idsToIndex = w1().getIdsToIndex();
        return ((idsToIndex != null ? idsToIndex.size() : 0) <= 25 || this.f38635f == null || this.f38636g == null) ? false : true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final com.apple.android.music.common.I0.b getCallback() {
        return this;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p258m7.f f38644b;

        public b(p258m7.f fVar) {
            this.f38644b = fVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            int i10 = AlbumFragment.f38618a0;
            AlbumFragment.this.getFloatingElementsViewModel().propagate(this.f38644b);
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
