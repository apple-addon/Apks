package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8535l;
import ai.C8543t;
import ai.EnumC8536m;
import ai.InterfaceC8527d;
import ai.InterfaceC8534k;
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
import androidx.compose.p555ui.platform.ComposeView;
import androidx.databinding.C8878g;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C8990H;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.C9180n;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11154h;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.BaseActivityFragmentViewModel;
import com.apple.android.music.common.C11507I0;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.C11934a;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.download.controller.C12357a;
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
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.C13335f;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import com.apple.android.music.viewmodel.InterfaceC15617d;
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
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0870b;
import p087E.C0911a;
import p089E1.C0953M;
import p118F9.C1355a;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2042A0;
import p178I7.C2315b;
import p181Ia.C2347d;
import p195J3.C2446B;
import p196J4.C2806x;
import p201J9.InterfaceC2854a;
import p262M9.C3671p;
import p274N0.C3793i;
import p282N8.InterfaceC3945q;
import p292Nj.C4101g;
import p306Oc.C4446c;
import p355Qj.InterfaceC4899x0;
import p388Sa.C5766C;
import p389Sb.C5863F5;
import p389Sb.C5894K1;
import p449Vb.C7087B;
import p517Z.C8037k;
import p566b8.C9848c;
import p568bc.C9920e;
import p658gc.C18715d;
import p669h8.C18884a;
import p692ia.C19132a;
import p694ic.C19137a;
import p712ja.C19404U;
import p712ja.C19422c;
import p730k7.C19687e;
import p730k7.C19688f;
import p763m7.C20584c;
import p763m7.C20585d;
import p763m7.C20587f;
import p766mb.C20602b;
import p792o7.C21059B;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p808p1.InterfaceC21454i1;
import p828q7.C21859c;
import p829q8.AbstractC22577p0;
import p865s3.AbstractC23015a;
import p881t8.InterfaceC23302c;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC8527d
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\r²\u0006\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u00058\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010\t\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\u0012\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "Lia/a$a;", "<init>", "()V", "Lcom/apple/android/music/mediaapi/models/Album;", Relationship.ALBUM_RELATIONSHIP_KEY, "", "alwaysShowToolTips", "isTooltipDismissed", "", "LBa/C$d;", "accumulator", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AlbumFragment extends BaseActivityFragment implements C19132a.a {

    /* JADX INFO: renamed from: a0 */
    public static final /* synthetic */ int f39787a0 = 0;

    /* JADX INFO: renamed from: H */
    public C19687e f39788H;

    /* JADX INFO: renamed from: L */
    public InterfaceC3945q f39789L;

    /* JADX INFO: renamed from: M */
    public boolean f39790M;

    /* JADX INFO: renamed from: Q */
    public Parcelable f39791Q;

    /* JADX INFO: renamed from: T */
    public final C9163d0 f39792T;

    /* JADX INFO: renamed from: U */
    public final C9163d0 f39793U;

    /* JADX INFO: renamed from: V */
    public final C8543t f39794V;

    /* JADX INFO: renamed from: W */
    public final C10774e f39795W;

    /* JADX INFO: renamed from: X */
    public final C10987i f39796X;

    /* JADX INFO: renamed from: Y */
    public final C10991j f39797Y;

    /* JADX INFO: renamed from: Z */
    public final C10995k f39798Z;

    /* JADX INFO: renamed from: a */
    public String f39799a;

    /* JADX INFO: renamed from: b */
    public HashMap<String, Object> f39800b;

    /* JADX INFO: renamed from: c */
    public boolean f39801c;

    /* JADX INFO: renamed from: d */
    public boolean f39802d;

    /* JADX INFO: renamed from: e */
    public AbstractC22577p0 f39803e;

    /* JADX INFO: renamed from: f */
    public ExclusiveViewPoolEpoxyRecyclerView f39804f;

    /* JADX INFO: renamed from: g */
    public FastScroller f39805g;

    /* JADX INFO: renamed from: h */
    public AlbumPageController f39806h;

    /* JADX INFO: renamed from: j */
    public C10772c f39807j;

    /* JADX INFO: renamed from: k */
    public C10785B f39808k;

    /* JADX INFO: renamed from: l */
    public Loader f39809l;

    /* JADX INFO: renamed from: x */
    public C9848c f39810x;

    /* JADX INFO: renamed from: y */
    public View f39811y;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C10770a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39812a;

        static {
            int[] iArr = new int[EnumC11154h.values().length];
            try {
                iArr[EnumC11154h.TRACKACTION_ML_NOT_READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC11154h.CONTAINER_REMOVED_FROM_LIB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC11154h.GENERIC_ERROR_WITH_RETRY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC11154h.TRACKACTION_SHOW_UPSELL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f39812a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10772c extends C21059B {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10772c(AlbumViewModel albumViewModel, InterfaceC9131C interfaceC9131C, boolean z10, InterfaceC2854a interfaceC2854a, C9848c c9848c) {
            super(albumViewModel, interfaceC9131C, z10, interfaceC2854a, c9848c);
            C19981l.m26522d(interfaceC9131C);
        }

        @Override // p792o7.C21059B, p792o7.InterfaceC21058A
        /* JADX INFO: renamed from: e */
        public final void mo15453e(MediaEntity item) {
            LibraryAttributes albumLibraryAttributes;
            Attributes attributes;
            Integer trackCount;
            LibraryAttributes libraryAttributes;
            C19981l.m26525g(item, "item");
            int i10 = AlbumFragment.f39787a0;
            AlbumFragment albumFragment = AlbumFragment.this;
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 != null) {
                if (((C10503a) mediaLibraryM15114d0).isReady() && albumFragment.m15451w1().hasValidAlbumData()) {
                    Album data = albumFragment.m15451w1().getData();
                    int iIntValue = 0;
                    boolean z10 = (data == null || (libraryAttributes = data.getLibraryAttributes()) == null || !libraryAttributes.getInMyLibrary()) ? false : true;
                    Album data2 = albumFragment.m15451w1().getData();
                    boolean z11 = (!(data2 == null || data2.isExplicit()) || C19404U.m25731c()) && !z10;
                    Album data3 = albumFragment.m15451w1().getData();
                    if (data3 != null) {
                        data3.getTitle();
                    }
                    Album data4 = albumFragment.m15451w1().getData();
                    if (data4 != null) {
                        data4.getId();
                    }
                    Album data5 = albumFragment.m15451w1().getData();
                    if (data5 != null) {
                        data5.getPersistentId();
                    }
                    if (albumFragment.m15451w1().getData() == null || !z11) {
                        return;
                    }
                    Album data6 = albumFragment.m15451w1().getData();
                    if (data6 != null) {
                        data6.getTitle();
                    }
                    Album data7 = albumFragment.m15451w1().getData();
                    if (data7 != null) {
                        data7.getId();
                    }
                    Album data8 = albumFragment.m15451w1().getData();
                    if (data8 != null) {
                        data8.getPersistentId();
                    }
                    Album data9 = albumFragment.m15451w1().getData();
                    if (data9 == null || (albumLibraryAttributes = data9.getLibraryAttributes()) == null) {
                        Album data10 = albumFragment.m15451w1().getData();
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
                        Album data11 = albumFragment.m15451w1().getData();
                        if (data11 != null && (attributes = data11.getAttributes()) != null && (trackCount = attributes.getTrackCount()) != null) {
                            iIntValue = trackCount.intValue();
                        }
                        albumLibraryAttributes3.setLibraryItemCount(iIntValue);
                    }
                    Album data12 = albumFragment.m15451w1().getData();
                    if (data12 != null) {
                        data12.setLibraryAttributes(albumLibraryAttributes);
                    }
                    AlbumPageController albumPageController = albumFragment.f39806h;
                    if (albumPageController != null) {
                        albumPageController.setData(albumFragment.m15451w1().getData(), albumFragment.m15451w1().getSelectedItemIds());
                    } else {
                        C19981l.m26531m("albumPageController");
                        throw null;
                    }
                }
            }
        }

        @Override // p792o7.C21059B, p792o7.InterfaceC21058A
        /* JADX INFO: renamed from: m */
        public final void mo15454m() {
            int i10 = AlbumFragment.f39787a0;
            Bundle bundle = new Bundle();
            DialogHostFragmentKt.m15259b(bundle);
            C3671p.m5699p(C0953M.m1666g(AlbumFragment.this), R.id.downloading_fragment, bundle, null, null, 12);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10773d implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public C10773d() {
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C9920e.m14195b(false, C1853i.m3073c(963952549, true, new C11002m(AlbumFragment.this), interfaceC25604n2), interfaceC25604n2, 48, 1);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10774e implements C9848c.a {
        public C10774e() {
        }

        @Override // p566b8.C9848c.a
        /* JADX INFO: renamed from: a */
        public final void mo14168a(float f10) {
            int i10 = AlbumFragment.f39787a0;
            AlbumFragment.this.m15451w1().updatePreviewPlayProgress(f10);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10775f extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C10775f() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return AlbumFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10776g extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C10775f f39819a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10776g(C10775f c10775f) {
            super(0);
            this.f39819a = c10775f;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f39819a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10777h extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f39820a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10777h(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f39820a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f39820a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10778i extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f39821a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10778i(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f39821a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f39821a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10779j extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f39823b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10779j(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f39823b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f39823b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = AlbumFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10780k extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C10780k() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return AlbumFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10781l extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C10780k f39825a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10781l(C10780k c10780k) {
            super(0);
            this.f39825a = c10780k;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f39825a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10782m extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f39826a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10782m(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f39826a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f39826a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10783n extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f39827a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10783n(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f39827a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f39827a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    public AlbumFragment() {
        C10775f c10775f = new C10775f();
        EnumC8536m enumC8536m = EnumC8536m.NONE;
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(enumC8536m, new C10776g(c10775f));
        C19966H c19966h = C19965G.f64588a;
        this.f39792T = C9009a0.m12306a(this, c19966h.mo26494b(BaseActivityFragmentViewModel.class), new C10777h(interfaceC8534kM11030a), new C10778i(interfaceC8534kM11030a), new C10779j(interfaceC8534kM11030a));
        C2042A0 c2042a0 = new C2042A0(this, 5);
        InterfaceC8534k interfaceC8534kM11030a2 = C8535l.m11030a(enumC8536m, new C10781l(new C10780k()));
        this.f39793U = C9009a0.m12306a(this, c19966h.mo26494b(AlbumViewModel.class), new C10782m(interfaceC8534kM11030a2), new C10783n(interfaceC8534kM11030a2), c2042a0);
        this.f39794V = C8535l.m11031b(new C3793i(1));
        this.f39795W = new C10774e();
        int i10 = 0;
        this.f39796X = new C10987i(this, i10);
        this.f39797Y = new C10991j(this, i10);
        this.f39798Z = new C10995k(this, i10);
    }

    /* JADX INFO: renamed from: r1 */
    public static C19137a m15445r1(AlbumFragment albumFragment) {
        return new C19137a(albumFragment.getActivity(), albumFragment.metricsPageRenderEvent);
    }

    /* JADX WARN: Code duplicated, block: B:156:0x0233  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x0087  */
    /* JADX WARN: Code duplicated, block: B:48:0x009f  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ab  */
    /* JADX INFO: renamed from: s1 */
    public static Unit m15446s1(AlbumFragment albumFragment, Pair pair) {
        Relationship relationship;
        MediaEntity[] entities;
        ActivityC9033t activity;
        C8990H c8990hM12337M;
        Integer trackCount;
        AlbumPageController albumPageController;
        Artwork editorialVideoPreviewFrameArtwork;
        String artworkBGColor;
        int i10 = 1;
        albumFragment.m15451w1().getLaunchMode();
        Loader loader = albumFragment.f39809l;
        if (loader == null) {
            C19981l.m26531m("loaderView");
            throw null;
        }
        if (loader.isShown()) {
            Loader loader2 = albumFragment.f39809l;
            if (loader2 == null) {
                C19981l.m26531m("loaderView");
                throw null;
            }
            loader2.m16160b();
        }
        PageRenderEvent pageRenderEvent = albumFragment.metricsPageRenderEvent;
        if (pageRenderEvent != null) {
            pageRenderEvent.setPrimaryDataParseStartTime(System.currentTimeMillis());
        }
        AlbumPageController albumPageController2 = albumFragment.f39806h;
        if (albumPageController2 == null) {
            C19981l.m26531m("albumPageController");
            throw null;
        }
        albumPageController2.setLaunchMode(albumFragment.m15451w1().getLaunchMode());
        Album album = (Album) pair.getFirst();
        Boolean boolValueOf = albumFragment.f39790M ? Boolean.valueOf(albumFragment.f39801c) : null;
        AlbumPageController albumPageController3 = albumFragment.f39806h;
        if (albumPageController3 == null) {
            C19981l.m26531m("albumPageController");
            throw null;
        }
        boolean z10 = (albumPageController3.getAlbum() != null) && (album instanceof LibraryAlbum);
        if (album != null && !z10) {
            if (albumFragment.f39801c) {
                albumPageController = albumFragment.f39806h;
                if (albumPageController != null) {
                    C19981l.m26531m("albumPageController");
                    throw null;
                }
                albumFragment.f39801c = albumPageController.getAlbumPresenter().m15427o(album);
                editorialVideoPreviewFrameArtwork = album.getEditorialVideoPreviewFrameArtwork(EditorialVideo.Flavor.DETAIL_TALL);
                if (editorialVideoPreviewFrameArtwork != null || (artworkBGColor = editorialVideoPreviewFrameArtwork.getBgColor()) == null) {
                    artworkBGColor = album.getArtworkBGColor();
                }
                C15493F.m19329i(C15493F.m19335o(artworkBGColor));
            } else {
                AlbumPageController albumPageController4 = albumFragment.f39806h;
                if (albumPageController4 == null) {
                    C19981l.m26531m("albumPageController");
                    throw null;
                }
                if (albumPageController4.getAlbumPresenter().m15427o(album)) {
                    albumPageController = albumFragment.f39806h;
                    if (albumPageController != null) {
                        C19981l.m26531m("albumPageController");
                        throw null;
                    }
                    albumFragment.f39801c = albumPageController.getAlbumPresenter().m15427o(album);
                    editorialVideoPreviewFrameArtwork = album.getEditorialVideoPreviewFrameArtwork(EditorialVideo.Flavor.DETAIL_TALL);
                    if (editorialVideoPreviewFrameArtwork != null) {
                        artworkBGColor = album.getArtworkBGColor();
                    } else {
                        artworkBGColor = album.getArtworkBGColor();
                    }
                    C15493F.m19329i(C15493F.m19335o(artworkBGColor));
                }
            }
        }
        if (album != null && !z10) {
            boolean z11 = albumFragment.f39790M;
            AlbumPageController albumPageController5 = albumFragment.f39806h;
            if (albumPageController5 == null) {
                C19981l.m26531m("albumPageController");
                throw null;
            }
            albumFragment.m15451w1().updateColorScheme(albumPageController5.getAlbumPresenter().m15417a(album, albumFragment.f39801c));
            C20587f colorScheme = albumFragment.m15451w1().getColorScheme();
            if (colorScheme == null) {
                int i11 = C20587f.f66800k;
                colorScheme = C20587f.a.m27135d();
            }
            albumFragment.m15449u1(colorScheme, z11);
        }
        AlbumPageController albumPageController6 = albumFragment.f39806h;
        if (albumPageController6 == null) {
            C19981l.m26531m("albumPageController");
            throw null;
        }
        if (albumPageController6.getAlbum() == null) {
            AlbumPageController albumPageController7 = albumFragment.f39806h;
            if (albumPageController7 == null) {
                C19981l.m26531m("albumPageController");
                throw null;
            }
            albumPageController7.setPageData(albumFragment.m15451w1().getPageResponse());
            AlbumPageController albumPageController8 = albumFragment.f39806h;
            if (albumPageController8 == null) {
                C19981l.m26531m("albumPageController");
                throw null;
            }
            albumPageController8.setData(pair.getFirst(), pair.getSecond());
        } else if (!(((Album) pair.getFirst()) instanceof LibraryAlbum)) {
            AlbumPageController albumPageController9 = albumFragment.f39806h;
            if (albumPageController9 == null) {
                C19981l.m26531m("albumPageController");
                throw null;
            }
            albumPageController9.setPageData(albumFragment.m15451w1().getPageResponse());
            AlbumPageController albumPageController10 = albumFragment.f39806h;
            if (albumPageController10 == null) {
                C19981l.m26531m("albumPageController");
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
        albumFragment.m15451w1().getLaunchMode();
        Objects.toString(album);
        if (album != null) {
            String id2 = album.getId();
            albumFragment.f39799a = id2;
            if (!albumFragment.f39790M) {
                PageRenderEvent pageRenderEvent2 = albumFragment.metricsPageRenderEvent;
                if (pageRenderEvent2 != null) {
                    pageRenderEvent2.updatePageId(id2);
                }
                Attributes attributes = album.getAttributes();
                String name = attributes != null ? attributes.getName() : null;
                HashMap<String, Object> mapM3848b = name != null ? C2446B.m3848b(GetTracksResponseConstants.RESPONSE_KEY_CONTENT, name) : null;
                albumFragment.f39800b = mapM3848b;
                PageRenderEvent pageRenderEvent3 = albumFragment.metricsPageRenderEvent;
                if (pageRenderEvent3 != null) {
                    pageRenderEvent3.updatePageDetails(mapM3848b);
                }
                EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                C13332c.m16938i(albumFragment, null);
                albumFragment.f39790M = true;
            }
            if (!(C19981l.m26521c(boolValueOf, Boolean.valueOf(albumFragment.f39801c)) && albumFragment.f39802d) && (!C19981l.m26521c(boolValueOf, Boolean.TRUE) || albumFragment.f39801c)) {
                if (albumFragment.f39801c) {
                    ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = albumFragment.f39804f;
                    if (exclusiveViewPoolEpoxyRecyclerView == null) {
                        C19981l.m26531m("recyclerView");
                        throw null;
                    }
                    InterfaceC9131C viewLifecycleOwner = albumFragment.getViewLifecycleOwner();
                    C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                    C11934a.m16096c(exclusiveViewPoolEpoxyRecyclerView, viewLifecycleOwner, albumFragment.getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), false, 24);
                } else if (!albumFragment.isAddMusicMode() && albumFragment.getActivity() != null) {
                    ActivityC9033t activity2 = albumFragment.getActivity();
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
                    ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView2 = albumFragment.f39804f;
                    if (exclusiveViewPoolEpoxyRecyclerView2 == null) {
                        C19981l.m26531m("recyclerView");
                        throw null;
                    }
                    InterfaceC9131C viewLifecycleOwner2 = albumFragment.getViewLifecycleOwner();
                    C19981l.m26524f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
                    C11934a.m16097d(exclusiveViewPoolEpoxyRecyclerView2, viewLifecycleOwner2, albumFragment.getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), true);
                }
                albumFragment.f39802d = true;
            }
            if (album.getId() != null) {
                albumFragment.m15451w1().getLaunchMode();
                LibraryAttributes libraryAttributes = album.getLibraryAttributes();
                if (libraryAttributes != null) {
                    libraryAttributes.getInMyLibrary();
                }
                LibraryAttributes libraryAttributes2 = album.getLibraryAttributes();
                if (libraryAttributes2 != null) {
                    libraryAttributes2.getIsDownloaded();
                }
                int launchMode = albumFragment.m15451w1().getLaunchMode();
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
                boolean zM15447x1 = m15447x1(album, albumFragment.m15451w1().getLaunchMode());
                LibraryAttributes libraryAttributes6 = album.getLibraryAttributes();
                if (libraryAttributes6 != null) {
                    libraryAttributes6.setDownloaded(zM15447x1);
                }
                LibraryAttributes libraryAttributes7 = album.getLibraryAttributes();
                boolean z13 = libraryAttributes7 != null && libraryAttributes7.getActionButtonState() == 2;
                albumFragment.m15448t1();
                albumFragment.m15451w1().getHighlightedTrackId();
                String highlightedTrackId = albumFragment.m15451w1().getHighlightedTrackId();
                if (highlightedTrackId != null) {
                    Map<String, Relationship> relationships = album.getRelationships();
                    if (relationships == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) {
                        album.getTitle();
                    } else if (albumFragment.getView() != null && ((activity = albumFragment.getActivity()) == null || (c8990hM12337M = activity.m12337M()) == null || !c8990hM12337M.m12166Q())) {
                        int length = entities.length;
                        for (int i14 = 0; i14 < length; i14++) {
                            MediaEntity mediaEntity = entities[i14];
                            mediaEntity.getTitle();
                            mediaEntity.getId();
                            mediaEntity.getPersistentId();
                            if (highlightedTrackId.equals(mediaEntity.getId())) {
                                AlbumPageController albumPageController11 = albumFragment.f39806h;
                                if (albumPageController11 == null) {
                                    C19981l.m26531m("albumPageController");
                                    throw null;
                                }
                                String strConstructTrackItemId = albumPageController11.constructTrackItemId(mediaEntity);
                                C21859c c21859c = new C21859c(mediaEntity);
                                c21859c.m14988p(strConstructTrackItemId);
                                long j10 = c21859c.f38181a;
                                albumFragment.m15451w1().getIsPlayableOnLoad();
                                if (albumFragment.m15451w1().getIsPlayableOnLoad()) {
                                    mediaEntity.getTitle();
                                    LibraryAttributes libraryAttributes8 = album.getLibraryAttributes();
                                    AlbumLibraryAttributes albumLibraryAttributes3 = libraryAttributes8 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes8 : null;
                                    if (albumLibraryAttributes3 != null) {
                                        albumLibraryAttributes3.getLibraryItemCount();
                                    }
                                    CollectionItemView collectionItemView = album.toCollectionItemView(null);
                                    CollectionItemView collectionItemView2 = mediaEntity.toCollectionItemView(null);
                                    C1355a.b bVar = new C1355a.b();
                                    bVar.f4125a = albumFragment.m15451w1().getIsShowOfflineContentOnly();
                                    bVar.f4129e = albumFragment.m15451w1().getLaunchMode() == 1;
                                    C1355a c1355a = new C1355a(bVar);
                                    Context contextRequireContext = albumFragment.requireContext();
                                    C19981l.m26524f(contextRequireContext, "requireContext(...)");
                                    C13606L0.f47246a.getClass();
                                    C13606L0.m17243r(i14, c1355a, contextRequireContext, collectionItemView, collectionItemView2, null, false, false, true, false);
                                    albumFragment.m15451w1().setPlayableOnLoad(false);
                                    Bundle arguments = albumFragment.getArguments();
                                    if (arguments != null) {
                                        arguments.putBoolean("playableOnLoad", false);
                                    }
                                }
                                InterfaceC9131C viewLifecycleOwner3 = albumFragment.getViewLifecycleOwner();
                                C19981l.m26524f(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
                                C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner3), null, null, new C11011p(j10, albumFragment, null), 3).mo6129G(new C5766C(i10));
                                break;
                            }
                        }
                    }
                }
                albumFragment.m15450v1();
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
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: x1 */
    public static boolean m15447x1(Album album, int i10) {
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

    @Override // com.apple.android.music.common.fragment.C11883a
    public final boolean canLoadContent() {
        Context context = getContext();
        if (context == null) {
            return false;
        }
        Album data = m15451w1().getData();
        if (((C20602b) C4446c.m6770h().m26781f()).mo27165h(context)) {
            return true;
        }
        return data != null && m15447x1(data, m15451w1().getLaunchMode());
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPage() {
        String metricPageId = getMetricPageId();
        return metricPageId != null ? "Album_".concat(metricPageId) : super.getMetricPage();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final HashMap<String, Object> getMetricPageDetails() {
        HashMap<String, Object> map = this.f39800b;
        return map == null ? super.getMetricPageDetails() : map;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("adamId") : null;
        Bundle arguments2 = getArguments();
        if ((arguments2 != null ? arguments2.getInt("launchMode") : 0) == 1) {
            return "LibraryItem";
        }
        return string == null ? this.f39799a : string;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Album";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageUrl() {
        return "";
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
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f39804f;
        if (exclusiveViewPoolEpoxyRecyclerView != null) {
            return exclusiveViewPoolEpoxyRecyclerView;
        }
        C19981l.m26531m("recyclerView");
        throw null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final List<C18884a> getTitleScrollListenerViewBundles() {
        return (List) this.f39794V.getValue();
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

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
        super.observeChangesForNavigationFragment();
        InterfaceC15617d interfaceC15617d = this.observeChangesFromActivity;
        if (interfaceC15617d != null) {
            interfaceC15617d.observeEvent(63, new BasePropertiesChangeViewModelObserver<DownloadServiceProgressAvailableEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.observeChangesForNavigationFragment.1
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(DownloadServiceProgressAvailableEvent event) throws Throwable {
                    if (event != null) {
                        AlbumFragment.this.onDownloadServiceProgressAvailableEvent(event);
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    @InterfaceC8527d
    public final void onActivityCreated(Bundle bundle) {
        int i10 = 4;
        super.onActivityCreated(bundle);
        AlbumViewModel albumViewModelM15451w1 = m15451w1();
        int i11 = C20587f.f66800k;
        albumViewModelM15451w1.updateColorScheme(C20587f.a.m27135d());
        ActivityC9033t activityC9033tRequireActivity = requireActivity();
        C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
        this.f39810x = new C9848c(activityC9033tRequireActivity, this.f39795W);
        m15451w1().setAddMusicMode(isAddMusicMode());
        AlbumViewModel albumViewModelM15451w2 = m15451w1();
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        boolean zIsAddMusicMode = isAddMusicMode();
        InterfaceC2854a playlistSession = m15451w1().getPlaylistSession();
        C9848c c9848c = this.f39810x;
        if (c9848c == null) {
            C19981l.m26531m("previewPlayer");
            throw null;
        }
        this.f39807j = new C10772c(albumViewModelM15451w2, viewLifecycleOwner, zIsAddMusicMode, playlistSession, c9848c);
        ActivityC9033t activityC9033tRequireActivity2 = requireActivity();
        C19981l.m26524f(activityC9033tRequireActivity2, "requireActivity(...)");
        C10772c c10772c = this.f39807j;
        if (c10772c == null) {
            C19981l.m26531m("albumCallbacks");
            throw null;
        }
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        boolean zIsAddMusicMode2 = isAddMusicMode();
        boolean zIsDownloadedMusicMode = isDownloadedMusicMode();
        InterfaceC2854a playlistSession2 = getPlaylistSession();
        C10746b c10746b = new C10746b(contextRequireContext, zIsAddMusicMode2, zIsDownloadedMusicMode, playlistSession2 != null ? Boolean.valueOf(playlistSession2.mo3665C()) : null);
        FloatingElementsViewModel floatingElementsViewModel = getFloatingElementsViewModel();
        Bundle arguments = getArguments();
        InterfaceC9131C viewLifecycleOwner2 = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        AlbumPageController albumPageController = new AlbumPageController(activityC9033tRequireActivity2, c10772c, c10746b, floatingElementsViewModel, arguments, viewLifecycleOwner2);
        this.f39806h = albumPageController;
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f39804f;
        if (exclusiveViewPoolEpoxyRecyclerView == null) {
            C19981l.m26531m("recyclerView");
            throw null;
        }
        exclusiveViewPoolEpoxyRecyclerView.setAdapter(albumPageController.getAdapter());
        if (!isAddMusicMode()) {
            Drawable drawable = C2347d.f7637a;
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView2 = this.f39804f;
            if (exclusiveViewPoolEpoxyRecyclerView2 == null) {
                C19981l.m26531m("recyclerView");
                throw null;
            }
            AlbumPageController albumPageController2 = this.f39806h;
            if (albumPageController2 == null) {
                C19981l.m26531m("albumPageController");
                throw null;
            }
            C2347d.a.m3722b(exclusiveViewPoolEpoxyRecyclerView2, albumPageController2);
        }
        Bundle arguments2 = getArguments();
        this.numOfFragmentsToPop = arguments2 != null ? arguments2.getInt("intent_key_fragments_to_pop", 0) : 0;
        m15451w1().withArguments(getArguments());
        if (getContext() instanceof BaseActivity) {
            Context context = getContext();
            C19981l.m26523e(context, "null cannot be cast to non-null type com.apple.android.music.common.activity.BaseActivity");
            new WeakReference(((BaseActivity) context).f42357q0);
        }
        Loader loader = this.f39809l;
        if (loader == null) {
            C19981l.m26531m("loaderView");
            throw null;
        }
        if (!loader.isShown()) {
            Loader loader2 = this.f39809l;
            if (loader2 == null) {
                C19981l.m26531m("loaderView");
                throw null;
            }
            loader2.m16163e(true);
        }
        Bundle arguments3 = getArguments();
        Integer numValueOf = arguments3 != null ? Integer.valueOf(arguments3.getInt("intent_destination_id", R.id.destination_none)) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.action_song) {
            m15451w1().loadAlbumBySong().observe(getViewLifecycleOwner(), new AlbumFragment$sam$androidx_lifecycle_Observer$0(new C5894K1(this, 2)));
        }
        m15451w1().getSaveRecyclerViewStatusLiveData().observe(getViewLifecycleOwner(), new AlbumFragment$sam$androidx_lifecycle_Observer$0(new C5863F5(this, i10)));
        C9180n.m12819b((InterfaceC4899x0) C19422c.f62308X.getValue(), null, 3).observe(getViewLifecycleOwner(), this.f39797Y);
        m15451w1().getResult().observe(getViewLifecycleOwner(), new AlbumFragment$sam$androidx_lifecycle_Observer$0(new C8037k(this, i10)));
        m15451w1().getErrorLiveData().observe(getViewLifecycleOwner(), this.f39796X);
        m15451w1().getInvalidateOptionsMenuLiveData().observe(getViewLifecycleOwner(), this.f39798Z);
        InterfaceC9131C viewLifecycleOwner3 = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner3), null, null, new C10999l(this, null), 3);
        m15451w1().loadAlbumData();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibraryFailedMLEvent(AddToLibraryFailedMLEvent e10) {
        C19981l.m26525g(e10, "e");
        C10785B c10785b = this.f39808k;
        if (c10785b != null) {
            c10785b.m15457c(e10);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
        C10785B c10785b = this.f39808k;
        if (c10785b != null) {
            c10785b.m15458d(e10);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetCollapsed() {
        super.onBottomSheetCollapsed();
        AlbumPageController albumPageController = this.f39806h;
        if (albumPageController != null) {
            albumPageController.restartMotion();
        } else {
            C19981l.m26531m("albumPageController");
            throw null;
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetExpanded() {
        super.onBottomSheetExpanded();
        AlbumPageController albumPageController = this.f39806h;
        if (albumPageController != null) {
            albumPageController.pauseMotion();
        } else {
            C19981l.m26531m("albumPageController");
            throw null;
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p692ia.C19132a.a
    public final void onBrowserConnected(C2806x mediaBrowser) {
        C19981l.m26525g(mediaBrowser, "mediaBrowser");
        m15450v1();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C19132a.m25372a(this);
        PageRenderEvent pageRenderEvent = new PageRenderEvent(this);
        this.metricsPageRenderEvent = pageRenderEvent;
        if (bundle == null) {
            pageRenderEvent.setPageRequestTime(System.currentTimeMillis());
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        pushPlayActivityFeatureName("album_detail");
        this.f39803e = (AbstractC22577p0) C8878g.m11715d(inflater, R.layout.album_fragment_main_view, viewGroup, false, C8878g.f31039b);
        if (!isAddMusicMode()) {
            AbstractC22577p0 abstractC22577p0 = this.f39803e;
            if (abstractC22577p0 == null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            InterfaceC21454i1.c cVar = InterfaceC21454i1.c.f69620a;
            ComposeView composeView = abstractC22577p0.f74873Z;
            composeView.setViewCompositionStrategy(cVar);
            composeView.setContent(new C1852h(518942327, new C10773d(), true));
        }
        AbstractC22577p0 abstractC22577p1 = this.f39803e;
        if (abstractC22577p1 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        View view = abstractC22577p1.f31017d;
        this.rootView = view instanceof ViewGroup ? (ViewGroup) view : null;
        this.f39804f = abstractC22577p1.f74876c0;
        setDisplayOfflineBanner(false);
        AbstractC22577p0 abstractC22577p2 = this.f39803e;
        if (abstractC22577p2 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        FastScroller fastScroller = abstractC22577p2.f74872Y;
        this.f39805g = fastScroller;
        if (fastScroller == null) {
            C19981l.m26531m("fastScroller");
            throw null;
        }
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f39804f;
        if (exclusiveViewPoolEpoxyRecyclerView == null) {
            C19981l.m26531m("recyclerView");
            throw null;
        }
        fastScroller.setRecyclerView(exclusiveViewPoolEpoxyRecyclerView);
        FastScroller fastScroller2 = this.f39805g;
        if (fastScroller2 == null) {
            C19981l.m26531m("fastScroller");
            throw null;
        }
        fastScroller2.setActivated(false);
        FastScroller fastScroller3 = this.f39805g;
        if (fastScroller3 == null) {
            C19981l.m26531m("fastScroller");
            throw null;
        }
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView2 = this.f39804f;
        if (exclusiveViewPoolEpoxyRecyclerView2 == null) {
            C19981l.m26531m("recyclerView");
            throw null;
        }
        FastScroller.C12572d c12572d = new FastScroller.C12572d(exclusiveViewPoolEpoxyRecyclerView2, fastScroller3);
        if (fastScroller3.getHeight() != 0) {
            c12572d.f44884c = fastScroller3.getHeight();
        }
        fastScroller3.setScrollListener(c12572d);
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView3 = this.f39804f;
        if (exclusiveViewPoolEpoxyRecyclerView3 == null) {
            C19981l.m26531m("recyclerView");
            throw null;
        }
        exclusiveViewPoolEpoxyRecyclerView3.getContext();
        exclusiveViewPoolEpoxyRecyclerView3.setLayoutManager(new LinearLayoutManager(1));
        AbstractC22577p0 abstractC22577p3 = this.f39803e;
        if (abstractC22577p3 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        this.f39809l = abstractC22577p3.f74874a0.f73104X;
        this.f39811y = abstractC22577p3.f74875b0.f31017d;
        if (C19422c.m25777c()) {
            AbstractC22577p0 abstractC22577p4 = this.f39803e;
            if (abstractC22577p4 == null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            abstractC22577p4.f74871X.setVisibility(8);
        }
        FastScroller fastScroller4 = this.f39805g;
        if (fastScroller4 == null) {
            C19981l.m26531m("fastScroller");
            throw null;
        }
        fastScroller4.bringToFront();
        this.f39788H = new C19687e();
        this.f39789L = EnumC13331b.m16917p(getContext());
        this.f39808k = new C10785B(m15451w1(), C9161c0.m12808a(m15451w1()));
        return this.rootView;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroy() {
        super.onDestroy();
        C19132a.m25377f(this);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        super.onDestroyView();
        C9848c c9848c = this.f39810x;
        if (c9848c != null) {
            c9848c.f35937b.stop();
            c9848c.m14167c();
            C9848c c9848c2 = this.f39810x;
            if (c9848c2 == null) {
                C19981l.m26531m("previewPlayer");
                throw null;
            }
            c9848c2.m14166b();
        }
        int i10 = C20587f.f66800k;
        m15451w1().updateColorScheme(C20587f.a.m27135d());
        this.f39802d = false;
        AlbumPageController albumPageController = this.f39806h;
        if (albumPageController != null) {
            albumPageController.clear();
        } else {
            C19981l.m26531m("albumPageController");
            throw null;
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void onDownloadServiceProgressAvailableEvent(DownloadServiceProgressAvailableEvent event) throws Throwable {
        C19981l.m26525g(event, "event");
        super.onDownloadServiceProgressAvailableEvent(event);
        try {
            C10785B c10785b = this.f39808k;
            if (c10785b != null) {
                C11041z c11041z = c10785b.f39833c;
                InterfaceC0870b<InterfaceC23302c, Boolean> interfaceC0870bM16328a = event.m16328a();
                if (interfaceC0870bM16328a != null) {
                    interfaceC0870bM16328a.mo1534a(Boolean.TRUE, c11041z);
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final boolean onOptionsItemSelected(MenuItem item) {
        C19981l.m26525g(item, "item");
        Album data = m15451w1().getData();
        if (data != null) {
            data.getTitle();
        }
        Album data2 = m15451w1().getData();
        if (data2 != null) {
            data2.getId();
        }
        Album data3 = m15451w1().getData();
        if (data3 != null) {
            data3.getPersistentId();
        }
        switch (item.getItemId()) {
            case android.R.id.home:
                return super.onOptionsItemSelected(item);
            case R.id.action_more /* 2131361917 */:
                if (!item.isEnabled() || m15451w1().getData() == null || !this.f39790M) {
                    return super.onOptionsItemSelected(item);
                }
                Album data4 = m15451w1().getData();
                LibraryAttributes libraryAttributes = data4 != null ? data4.getLibraryAttributes() : null;
                AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
                if (albumLibraryAttributes != null) {
                    albumLibraryAttributes.setStrictLibraryInstance(m15451w1().getLaunchMode() == 1);
                }
                Album data5 = m15451w1().getData();
                String id2 = data5 != null ? data5.getId() : null;
                if (id2 == null || id2.length() == 0) {
                    ActivityC9033t activity = getActivity();
                    BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                    if (baseActivity != null) {
                        C11378b.c cVar = new C11378b.c();
                        cVar.f41406a = baseActivity.getString(R.string.no_internet_dialog_title);
                        cVar.f41407b = baseActivity.getString(R.string.no_internet_dialog_generic);
                        baseActivity.mo15647l0(cVar);
                    }
                } else {
                    Album data6 = m15451w1().getData();
                    CollectionItemView collectionItemView = data6 != null ? data6.toCollectionItemView(null, false) : null;
                    C1355a.b bVar = new C1355a.b();
                    bVar.f4129e = m15451w1().getLaunchMode() == 1;
                    bVar.f4125a = m15451w1().getIsShowOfflineContentOnly();
                    AlbumPageController albumPageController = this.f39806h;
                    if (albumPageController == null) {
                        C19981l.m26531m("albumPageController");
                        throw null;
                    }
                    ActivityC9033t activity2 = getActivity();
                    if (activity2 != null) {
                        albumPageController.showActionSheet(activity2, collectionItemView, new C1355a(bVar), m15451w1().getLaunchMode() == 1);
                        return true;
                    }
                }
                return true;
            case R.id.menu_item_positive_option /* 2131363698 */:
                popUntilAddMusicFragment();
                return true;
            case R.id.share_menu_item /* 2131364299 */:
                if (!item.isEnabled() || m15451w1().getData() == null) {
                    return super.onOptionsItemSelected(item);
                }
                Album data7 = m15451w1().getData();
                CollectionItemView collectionItemView2 = data7 != null ? data7.toCollectionItemView(null, false) : null;
                if (collectionItemView2 != null) {
                    String string = getString(R.string.share_album);
                    C19981l.m26524f(string, "getString(...)");
                    AlbumPageController albumPageController2 = this.f39806h;
                    if (albumPageController2 == null) {
                        C19981l.m26531m("albumPageController");
                        throw null;
                    }
                    Context contextRequireContext = requireContext();
                    C19981l.m26524f(contextRequireContext, "requireContext(...)");
                    albumPageController2.shareItem(contextRequireContext, collectionItemView2, string);
                    return true;
                }
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPause() {
        Attributes attributes;
        super.onPause();
        if (this.f39810x == null || m15451w1().getItemPreviewed() == null) {
            return;
        }
        MediaEntity itemPreviewed = m15451w1().getItemPreviewed();
        if (itemPreviewed != null && (attributes = itemPreviewed.getAttributes()) != null) {
            attributes.setPreviewPlaying(Boolean.FALSE);
        }
        C9848c c9848c = this.f39810x;
        if (c9848c == null) {
            C19981l.m26531m("previewPlayer");
            throw null;
        }
        c9848c.f35937b.stop();
        c9848c.m14167c();
        if (isAddMusicMode()) {
            m15451w1().updateItemInViewModel(m15451w1().getItemPreviewed());
        } else {
            m15451w1().updateCollectionPageExtraSection();
        }
        m15451w1().setItemPreviewed(null);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibraryFailedMLEvent(RemoveFromLibraryFailedMLEvent e10) {
        C19981l.m26525g(e10, "e");
        C10785B c10785b = this.f39808k;
        if (c10785b != null) {
            c10785b.m15459e(e10);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
        C10785B c10785b = this.f39808k;
        if (c10785b != null) {
            c10785b.m15460f(e10);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableFailedMLEvent(RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent e10) {
        C19981l.m26525g(e10, "e");
        C10785B c10785b = this.f39808k;
        if (c10785b != null) {
            c10785b.m15461g(e10);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
        C10785B c10785b = this.f39808k;
        if (c10785b != null) {
            c10785b.m15462h(e10);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        LibraryAttributes libraryAttributes;
        super.onResume();
        Album data = m15451w1().getData();
        if (data == null || (libraryAttributes = data.getLibraryAttributes()) == null || libraryAttributes.getActionButtonState() != 2) {
            return;
        }
        m15451w1().reloadData(false);
        m15451w1().invalidateOptionsMenu();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSetOfflineAvailableSuccessMLEvent(SetOfflineAvailableSuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
        C10785B c10785b = this.f39808k;
        if (c10785b != null) {
            ?? r10 = c10785b.f39831a;
            if (r10.isCurrentCollection(e10.f3293a)) {
                r10.reloadData(false);
                r10.invalidateOptionsMenu();
            }
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        C10785B c10785b = this.f39808k;
        if (c10785b != null) {
            C12357a.m16321q(c10785b.f39833c);
        }
        if (MediaPlaybackPreferences.getInstance().areMusicVideosAllowed() != this.areMusicVideosAllowed) {
            this.areMusicVideosAllowed = MediaPlaybackPreferences.getInstance().areMusicVideosAllowed();
            m15451w1().reloadData(false);
        }
        m15448t1();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStop() {
        FastScroller fastScroller;
        FastScroller.C12572d scrollListener;
        super.onStop();
        C10785B c10785b = this.f39808k;
        if (c10785b != null) {
            C12357a.m16325u(c10785b.f39833c);
        }
        if (m15452y1() && (fastScroller = this.f39805g) != null && (scrollListener = fastScroller.getScrollListener()) != null) {
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f39804f;
            if (exclusiveViewPoolEpoxyRecyclerView == null) {
                C19981l.m26531m("recyclerView");
                throw null;
            }
            exclusiveViewPoolEpoxyRecyclerView.m13482l0(scrollListener);
        }
        PageRenderEvent pageRenderEvent = this.metricsPageRenderEvent;
        if (pageRenderEvent != null) {
            EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
            pageRenderEvent.collectData();
            C13335f.m16940f().m6046d(pageRenderEvent);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(C2315b e10) {
        C19981l.m26525g(e10, "e");
        super.onSubscriptionStatusUpdateEvent(e10);
        if (e10.m3645b() && e10.m3646c()) {
            m15451w1().setUpsellBannerTitle(null);
            AlbumPageController albumPageController = this.f39806h;
            if (albumPageController == null) {
                C19981l.m26531m("albumPageController");
                throw null;
            }
            albumPageController.setUpsellBannerTitle(null);
            refreshViews();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.C11507I0.b
    public final void onTitleViewScrolled(int i10, float f10) {
        C11507I0.b bVar = this.titleScrollCallback;
        if (bVar != null && bVar != null) {
            bVar.onTitleViewScrolled(i10, f10);
        }
        if (m15452y1()) {
            FastScroller fastScroller = this.f39805g;
            if (fastScroller == null) {
                C19981l.m26531m("fastScroller");
                throw null;
            }
            fastScroller.setActivated(f10 >= 1.0f);
            FastScroller fastScroller2 = this.f39805g;
            if (fastScroller2 != null) {
                fastScroller2.setVisibility(f10 >= 1.0f ? 0 : 8);
            } else {
                C19981l.m26531m("fastScroller");
                throw null;
            }
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onUndoRemoveFromLibraryEvent(UndoRemoveFromLibraryEvent event) {
        C19981l.m26525g(event, "event");
        C10785B c10785b = this.f39808k;
        if (c10785b != null) {
            c10785b.m15463i(event);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        if (C19422c.m25777c()) {
            return;
        }
        getMainViewModel().getLiveStatusBarHeight().observe(getViewLifecycleOwner(), new AlbumFragment$sam$androidx_lifecycle_Observer$0(new C7087B(this, 3)));
        AbstractC22577p0 abstractC22577p0 = this.f39803e;
        if (abstractC22577p0 != null) {
            abstractC22577p0.f74875b0.f72853Y.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i10 = AlbumFragment.f39787a0;
                    Context context = view2.getContext();
                    AlbumFragment albumFragment = this.f40324a;
                    ArrayList arrayList = new ArrayList();
                    HashMap map = new HashMap();
                    String str = C19688f.f63488a;
                    map.put("id", str);
                    map.put("locationType", ClickEvent.ClickTargetType.bubbleTip);
                    map.put("name", str);
                    arrayList.add(map);
                    EnumC13331b.m16925x(context, arrayList);
                    View view3 = albumFragment.f39811y;
                    if (view3 == null) {
                        C19981l.m26531m("classicalPrestoTooltipViewLayout");
                        throw null;
                    }
                    view3.setVisibility(8);
                    C19422c.m25783i();
                    albumFragment.impressionLogger.m6039l(str);
                }
            });
        } else {
            C19981l.m26531m("mBinding");
            throw null;
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void refreshAdapter(int i10) {
        if (i10 < 0) {
            m15451w1().getSelectedItemIds().clear();
            AlbumPageController albumPageController = this.f39806h;
            if (albumPageController != null) {
                albumPageController.setData(m15451w1().getData(), m15451w1().getSelectedItemIds());
            } else {
                C19981l.m26531m("albumPageController");
                throw null;
            }
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void refreshViews() {
        if (m15451w1().getData() != null) {
            if (!m15451w1().hasValidAlbumData()) {
                C18715d c18715dM24829d = C18715d.m24829d();
                Context context = getContext();
                c18715dM24829d.getClass();
                if (C18715d.m24831f(context)) {
                    m15451w1().reloadData(false);
                    return;
                }
            }
            if (!m15451w1().isExplicitAlbum()) {
                m15451w1().refreshData();
            } else {
                m15451w1().isExplicitAlbum();
                m15451w1().reloadData(false);
            }
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void reload() {
        initLoadContent();
        m15451w1().reloadData(false);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(C11954v0 newFavoriteStateItem) {
        C19981l.m26525g(newFavoriteStateItem, "newFavoriteStateItem");
        m15451w1().reloadData(false);
    }

    /* JADX INFO: renamed from: t1 */
    public final void m15448t1() {
        FastScroller fastScroller;
        FastScroller.C12572d scrollListener;
        if (!m15452y1() || (fastScroller = this.f39805g) == null || (scrollListener = fastScroller.getScrollListener()) == null) {
            return;
        }
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f39804f;
        if (exclusiveViewPoolEpoxyRecyclerView == null) {
            C19981l.m26531m("recyclerView");
            throw null;
        }
        exclusiveViewPoolEpoxyRecyclerView.m13482l0(scrollListener);
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView2 = this.f39804f;
        if (exclusiveViewPoolEpoxyRecyclerView2 != null) {
            exclusiveViewPoolEpoxyRecyclerView2.m13478j(scrollListener);
        } else {
            C19981l.m26531m("recyclerView");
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
    /* JADX INFO: renamed from: u1 */
    public final void m15449u1(C20587f c20587f, boolean z10) {
        AbstractC22577p0 abstractC22577p0;
        C20584c.a aVar;
        AbstractC22577p0 abstractC22577p1;
        Context context = getContext();
        if (context == null) {
            return;
        }
        C20585d c20585dMo26707a = c20587f.mo26707a();
        if (isAddMusicMode()) {
            return;
        }
        AbstractC22577p0 abstractC22577p2 = this.f39803e;
        if (abstractC22577p2 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        Drawable background = abstractC22577p2.f31017d.getBackground();
        ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
        int color = colorDrawable != null ? colorDrawable.getColor() : context.getColor(R.color.background_color);
        if (color == c20587f.mo27126b()) {
            int i10 = C20587f.f66800k;
            if (color == C20587f.a.m27135d().mo27126b()) {
                if (z10) {
                    aVar = C20584c.f66765g;
                    abstractC22577p1 = this.f39803e;
                    if (abstractC22577p1 != null) {
                        C19981l.m26531m("mBinding");
                        throw null;
                    }
                    View view = abstractC22577p1.f31017d;
                    C19981l.m26524f(view, "getRoot(...)");
                    int iMo27126b = c20587f.mo27126b();
                    aVar.getClass();
                    C20584c.a.m27129a(view, color, iMo27126b).addListener(new C10771b(c20587f));
                } else {
                    abstractC22577p0 = this.f39803e;
                    if (abstractC22577p0 != null) {
                        C19981l.m26531m("mBinding");
                        throw null;
                    }
                    abstractC22577p0.f31017d.setBackgroundColor(c20587f.mo27126b());
                    getFloatingElementsViewModel().propagate(c20587f);
                }
            }
        } else if (z10) {
            aVar = C20584c.f66765g;
            abstractC22577p1 = this.f39803e;
            if (abstractC22577p1 != null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            View view2 = abstractC22577p1.f31017d;
            C19981l.m26524f(view2, "getRoot(...)");
            int iMo27126b2 = c20587f.mo27126b();
            aVar.getClass();
            C20584c.a.m27129a(view2, color, iMo27126b2).addListener(new C10771b(c20587f));
        } else {
            abstractC22577p0 = this.f39803e;
            if (abstractC22577p0 != null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            abstractC22577p0.f31017d.setBackgroundColor(c20587f.mo27126b());
            getFloatingElementsViewModel().propagate(c20587f);
        }
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f39804f;
        if (exclusiveViewPoolEpoxyRecyclerView == null) {
            C19981l.m26531m("recyclerView");
            throw null;
        }
        exclusiveViewPoolEpoxyRecyclerView.setBackgroundColor(0);
        FastScroller fastScroller = this.f39805g;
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

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void updateLikedState(ItemLoveSuccessMLEvent event) {
        C19981l.m26525g(event, "event");
        AlbumViewModel albumViewModelM15451w1 = m15451w1();
        MediaLibrary.EnumC10501f enumC10501f = event.f46654d;
        C19981l.m26524f(enumC10501f, "getLikeState(...)");
        albumViewModelM15451w1.updateLikeState(enumC10501f);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void updatePlaybackState(int i10) {
        super.updatePlaybackState(i10);
        if (m15451w1().updatePlaybackItemState(m15451w1().getPlaybackStoreId(), i10)) {
            m15451w1().refreshData();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void updatePlaybackTrack(String str, long j10) {
        if (!C19981l.m26521c(getCurrentPlaybackId(), m15451w1().getPlaybackStoreId())) {
            boolean zUpdatePlaybackItemState = m15451w1().updatePlaybackItemState(m15451w1().getPlaybackStoreId(), 2);
            m15451w1().setPlaybackStoreId(getCurrentPlaybackId());
            if (m15451w1().updatePlaybackItemState(str, getCurrentPlaybackState()) || zUpdatePlaybackItemState) {
                m15451w1().refreshData();
            }
        }
        super.updatePlaybackTrack(str, j10);
    }

    /* JADX INFO: renamed from: v1 */
    public final void m15450v1() {
        Album data = m15451w1().getData();
        m15451w1().getIsAutomaticPlay();
        C19132a c19132a = C19132a.f61309a;
        c19132a.getClass();
        C19132a c19132a2 = C19132a.f61309a;
        Objects.toString(data);
        Album data2 = m15451w1().getData();
        if (data2 == null || (data2 instanceof LibraryAlbum) || !m15451w1().getIsAutomaticPlay()) {
            return;
        }
        c19132a.getClass();
        if (C19132a.f61314f != null) {
            AlbumPageController albumPageController = this.f39806h;
            if (albumPageController == null) {
                C19981l.m26531m("albumPageController");
                throw null;
            }
            albumPageController.automaticPlay(data2);
            m15451w1().setAutomaticPlay(false);
            ActivityC9033t activity = getActivity();
            PlayerActivity playerActivity = activity instanceof PlayerActivity ? (PlayerActivity) activity : null;
            if (playerActivity != null) {
                Intent intent = playerActivity.getIntent();
                if (intent != null && intent.hasExtra("intent_key_automatic_play")) {
                    intent.removeExtra("intent_key_automatic_play");
                }
                playerActivity.f42448m1.setAttributeValue(30, Boolean.FALSE);
            }
        }
    }

    /* JADX INFO: renamed from: w1 */
    public final AlbumViewModel m15451w1() {
        return (AlbumViewModel) this.f39793U.getValue();
    }

    /* JADX INFO: renamed from: y1 */
    public final boolean m15452y1() {
        Map<String, Set<Integer>> idsToIndex = m15451w1().getIdsToIndex();
        return ((idsToIndex != null ? idsToIndex.size() : 0) <= 25 || this.f39804f == null || this.f39805g == null) ? false : true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final C11507I0.b getCallback() {
        return this;
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10771b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C20587f f39814b;

        public C10771b(C20587f c20587f) {
            this.f39814b = c20587f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            int i10 = AlbumFragment.f39787a0;
            AlbumFragment.this.getFloatingElementsViewModel().propagate(this.f39814b);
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
