package com.apple.android.music.library2;

import ai.C8535l;
import ai.C8541r;
import ai.C8543t;
import ai.InterfaceC8527d;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.C8878g;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.C9179m;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.C9447p;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10056H;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.C10388F;
import com.airbnb.epoxy.C10438o;
import com.airbnb.epoxy.C10451s;
import com.airbnb.epoxy.InterfaceC10413c0;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.C12564k0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C10971e;
import com.apple.android.music.collection.mediaapi.viewmodel.C11162p;
import com.apple.android.music.collection.mediaapi.viewmodel.C11163q;
import com.apple.android.music.commerce.fragments.C11374Y;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.C11422B;
import com.apple.android.music.common.C11501F0;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.common.banner.ActionBannerViewModel;
import com.apple.android.music.common.fragment.TopNavigationEpoxyFragment;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library.model.LibraryStateInterpretor;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent;
import com.apple.android.music.mli.MLIViewModel;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import com.apple.android.music.viewmodel.InterfaceC15617d;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p067D1.C0767v;
import p087E.C0911a;
import p116F7.C1324g;
import p118F9.C1369o;
import p138G8.C1598s;
import p170I.C2141q0;
import p178I7.C2315b;
import p195J3.C2460I;
import p212K.C2996b0;
import p292Nj.C4059J0;
import p292Nj.C4075S;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p347Qb.C4777a;
import p388Sa.C5770G;
import p389Sb.C6164w;
import p424U5.C6644e;
import p449Vb.C7087B;
import p596d5.InterfaceC18051b;
import p603dc.C18088c;
import p669h8.C18884a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p829q8.AbstractC21959F4;
import p865s3.AbstractC23015a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC8527d
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;", "Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;", "Lcom/apple/android/music/library2/J;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class LibraryRecyclerContentFragment extends TopNavigationEpoxyFragment implements InterfaceC12784J {

    /* JADX INFO: renamed from: d0 */
    public static final /* synthetic */ int f45328d0 = 0;

    /* JADX INFO: renamed from: H */
    public AbstractC10449r f45329H;

    /* JADX INFO: renamed from: L */
    public final C9163d0 f45330L;

    /* JADX INFO: renamed from: M */
    public final C9163d0 f45331M;

    /* JADX INFO: renamed from: Q */
    public final C9163d0 f45332Q;

    /* JADX INFO: renamed from: T */
    public C10971e f45333T;

    /* JADX INFO: renamed from: U */
    public C9179m f45334U;

    /* JADX INFO: renamed from: V */
    public C11162p f45335V;

    /* JADX INFO: renamed from: W */
    public C11374Y f45336W;

    /* JADX INFO: renamed from: X */
    public C12866p f45337X;

    /* JADX INFO: renamed from: Y */
    public C11163q f45338Y;

    /* JADX INFO: renamed from: Z */
    public C4059J0 f45339Z;

    /* JADX INFO: renamed from: a0 */
    public C4059J0 f45340a0;

    /* JADX INFO: renamed from: b0 */
    public final C11422B f45341b0;

    /* JADX INFO: renamed from: c0 */
    public C4059J0 f45342c0;

    /* JADX INFO: renamed from: f */
    public final C8543t f45343f = C8535l.m11031b(new C5770G(4));

    /* JADX INFO: renamed from: g */
    public InterfaceC4124r0 f45344g;

    /* JADX INFO: renamed from: h */
    public InterfaceC4124r0 f45345h;

    /* JADX INFO: renamed from: j */
    public InterfaceC4124r0 f45346j;

    /* JADX INFO: renamed from: k */
    public UpdateLibraryEvent f45347k;

    /* JADX INFO: renamed from: l */
    public boolean f45348l;

    /* JADX INFO: renamed from: x */
    public AbstractC21959F4 f45349x;

    /* JADX INFO: renamed from: y */
    public LibraryMainContentEpoxyController f45350y;

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryRecyclerContentFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C12794a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f45351a;

        static {
            int[] iArr = new int[LibraryState.values().length];
            try {
                iArr[LibraryState.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LibraryState.LIBRARY_EDIT_PINS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LibraryState.LIBRARY_EDIT_CATEGORIES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LibraryState.ADD_MUSIC_TO_PLAYLIST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LibraryState.DOWNLOADED_MUSIC.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f45351a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryRecyclerContentFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12796c implements C11501F0.d {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f45355b;

        public C12796c(int i10) {
            this.f45355b = i10;
        }

        @Override // com.apple.android.music.common.C11501F0.d
        /* JADX INFO: renamed from: a */
        public final boolean mo15774a(int i10) {
            GridLayoutManager.AbstractC9388c spanSizeLookup;
            LibraryMainContentEpoxyController libraryMainContentEpoxyController = LibraryRecyclerContentFragment.this.f45350y;
            return libraryMainContentEpoxyController != null && (spanSizeLookup = libraryMainContentEpoxyController.getSpanSizeLookup()) != null && spanSizeLookup.mo13363f(i10) == 1 && spanSizeLookup.mo13363f(i10 - this.f45355b) == 1;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryRecyclerContentFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12797d extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C12797d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return LibraryRecyclerContentFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryRecyclerContentFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12798e extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C12798e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return LibraryRecyclerContentFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryRecyclerContentFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12799f extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C12799f() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = LibraryRecyclerContentFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryRecyclerContentFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12800g extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C12800g() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return LibraryRecyclerContentFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryRecyclerContentFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12801h extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C12801h() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return LibraryRecyclerContentFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryRecyclerContentFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12802i extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C12802i() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = LibraryRecyclerContentFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryRecyclerContentFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12803j extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C12803j() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return LibraryRecyclerContentFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryRecyclerContentFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12804k extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C12804k() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return LibraryRecyclerContentFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryRecyclerContentFragment$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12805l extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C12805l() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = LibraryRecyclerContentFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryRecyclerContentFragment$m */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryRecyclerContentFragment$startPageRefresh$1", m24904f = "LibraryRecyclerContentFragment.kt", m24905l = {902}, m24906m = "invokeSuspend")
    public static final class C12806m extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f45365a;

        public C12806m() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12806m(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12806m) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f45365a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f45365a = 1;
                if (C4075S.m6178b(5000L, this) == enumC18475a) {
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

    public LibraryRecyclerContentFragment() {
        C19966H c19966h = C19965G.f64588a;
        this.f45330L = C9009a0.m12306a(this, c19966h.mo26494b(ActivityViewModel.class), new C12797d(), new C12798e(), new C12799f());
        this.f45331M = C9009a0.m12306a(this, c19966h.mo26494b(ActionBannerViewModel.class), new C12800g(), new C12801h(), new C12802i());
        this.f45332Q = C9009a0.m12306a(this, c19966h.mo26494b(MLIViewModel.class), new C12803j(), new C12804k(), new C12805l());
        this.f45341b0 = new C11422B();
    }

    /* JADX INFO: renamed from: v1 */
    public static boolean m16626v1(LibraryRecyclerContentFragment libraryRecyclerContentFragment, MenuItem menuItem) {
        C19981l.m26525g(menuItem, "menuItem");
        return super.onOptionsItemSelected(menuItem);
    }

    /* JADX INFO: renamed from: w1 */
    public static boolean m16627w1(LibraryRecyclerContentFragment libraryRecyclerContentFragment) {
        return super.onBackPressed();
    }

    /* JADX INFO: renamed from: A1 */
    public final void m16628A1() {
        if (isFragmentFinishing()) {
            return;
        }
        m16580i0();
        C4059J0 c4059j0 = this.f45340a0;
        if (c4059j0 != null) {
            c4059j0.mo6280Q(new CancellationException("Refreshing Library content; cancel the previous wait task"));
        }
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C4059J0 c4059j0M6221c = C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C12806m(2, null), 3);
        c4059j0M6221c.mo6129G(new C7087B(this, 6));
        this.f45340a0 = c4059j0M6221c;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: F */
    public final void mo16542F() {
        InterfaceC4124r0 interfaceC4124r0 = this.f45345h;
        if (interfaceC4124r0 != null) {
            C2460I.m3873a(interfaceC4124r0, "Showing MediaLibrary content now. No longer need to observe initial library state for progress bars.");
        }
        invalidateOptionsMenu();
        setToolbarCollapseViewVisible(false);
        removeErrorPage();
        AbstractC10449r abstractC10449r = this.f45329H;
        LibraryMainContentEpoxyController libraryMainContentEpoxyController = this.f45350y;
        if (abstractC10449r != libraryMainContentEpoxyController) {
            if (libraryMainContentEpoxyController != null) {
                AbstractC21959F4 abstractC21959F4 = this.f45349x;
                if (abstractC21959F4 == null) {
                    C19981l.m26531m("binding");
                    throw null;
                }
                abstractC21959F4.f71622Z.setController(libraryMainContentEpoxyController);
            }
            this.f45329H = this.f45350y;
        }
        AbstractC21959F4 abstractC21959F5 = this.f45349x;
        if (abstractC21959F5 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        abstractC21959F5.f71622Z.setOverScrollMode(1);
        if (this.f45339Z == null) {
            showLoader(true);
            C4059J0 c4059j0 = this.f45339Z;
            if (c4059j0 != null) {
                c4059j0.mo6132a(new CancellationException("Reloading Library content; cancel the previous wait task"));
            }
            InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
            C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            C4059J0 c4059j0M6221c = C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C12868r(2, null), 3);
            c4059j0M6221c.mo6129G(new C6644e(this, 5));
            this.f45339Z = c4059j0M6221c;
            if (C0001b.m7g()) {
                C4777a.f15977a.getClass();
                if (C4777a.m7054h()) {
                    m16583l(false);
                    C10971e c10971e = this.f45333T;
                    if (c10971e != null) {
                        try {
                            getLibraryViewModel().getLibraryStateLiveResult().observe(getViewLifecycleOwner(), c10971e);
                        } catch (IllegalArgumentException unused) {
                            getLibraryViewModel().getLibraryStateLiveResult().removeObserver(c10971e);
                            getLibraryViewModel().getLibraryStateLiveResult().observe(getViewLifecycleOwner(), c10971e);
                        }
                    }
                    C9179m c9179m = this.f45334U;
                    if (c9179m != null) {
                        try {
                            getLibraryViewModel().getHeadersLiveResult().observe(getViewLifecycleOwner(), c9179m);
                        } catch (IllegalArgumentException unused2) {
                            getLibraryViewModel().getHeadersLiveResult().removeObserver(c9179m);
                            getLibraryViewModel().getHeadersLiveResult().observe(getViewLifecycleOwner(), c9179m);
                        }
                    }
                    C11162p c11162p = this.f45335V;
                    if (c11162p != null) {
                        try {
                            getLibraryViewModel().getTitlesLiveResult().observe(getViewLifecycleOwner(), c11162p);
                        } catch (IllegalArgumentException unused3) {
                            getLibraryViewModel().getTitlesLiveResult().removeObserver(c11162p);
                            getLibraryViewModel().getTitlesLiveResult().observe(getViewLifecycleOwner(), c11162p);
                        }
                    }
                    C11374Y c11374y = this.f45336W;
                    if (c11374y != null) {
                        getLibraryViewModel().getRecentItemsLiveResult().observeForever(c11374y);
                    } else {
                        showLoader(false);
                    }
                    C12866p c12866p = this.f45337X;
                    if (c12866p != null) {
                        try {
                            getLibraryViewModel().getBannerProgressLiveResult().observe(getViewLifecycleOwner(), c12866p);
                        } catch (IllegalArgumentException unused4) {
                            getLibraryViewModel().getBannerProgressLiveResult().removeObserver(c12866p);
                            getLibraryViewModel().getBannerProgressLiveResult().observe(getViewLifecycleOwner(), c12866p);
                        }
                    }
                    C11163q c11163q = this.f45338Y;
                    if (c11163q != null) {
                        try {
                            m16630y1().getActionBannerLiveResult().observe(getViewLifecycleOwner(), c11163q);
                        } catch (IllegalArgumentException unused5) {
                            m16630y1().getActionBannerLiveResult().removeObserver(c11163q);
                            m16630y1().getActionBannerLiveResult().observe(getViewLifecycleOwner(), c11163q);
                        }
                    }
                }
            }
        }
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: H0, reason: from getter */
    public final InterfaceC4124r0 getF45376c() {
        return this.f45346j;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: I, reason: from getter */
    public final UpdateLibraryEvent getF45377d() {
        return this.f45347k;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: P0 */
    public final void mo16554P0(InterfaceC4124r0 interfaceC4124r0) {
        this.f45345h = interfaceC4124r0;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: Q */
    public final void mo16555Q(InterfaceC4124r0 interfaceC4124r0) {
        this.f45344g = interfaceC4124r0;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: Q0 */
    public final void mo16556Q0() {
        this.f45348l = true;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: R0 */
    public final void mo16557R0(C4059J0 c4059j0) {
        this.f45342c0 = c4059j0;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: S */
    public final void mo16558S(UpdateLibraryEvent updateLibraryEvent) {
        this.f45347k = updateLibraryEvent;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: V */
    public final boolean mo16563V() {
        return this.f45329H == this.f45350y && getLibraryViewModel().getHeadersLiveResult().hasActiveObservers();
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: W */
    public final void mo16565W(InterfaceC4124r0 interfaceC4124r0) {
        this.f45346j = interfaceC4124r0;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: b0 */
    public String mo16572b0() {
        return "LibraryRecyclerContentFragment";
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: e0 */
    public final Loader mo16576e0() {
        AbstractC21959F4 abstractC21959F4 = this.f45349x;
        if (abstractC21959F4 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        Loader initImportProgressLoader = abstractC21959F4.f71620X;
        C19981l.m26524f(initImportProgressLoader, "initImportProgressLoader");
        return initImportProgressLoader;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return "Library";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final HashMap<String, Object> getMetricPageDetails() {
        C4777a.f15977a.getClass();
        if (!C4777a.m7056j()) {
            return C10056H.m14323r(new Pair("name", "upsell"));
        }
        if (m16630y1().getActionBannerLiveResult().getValue() != null) {
            return C10056H.m14323r(new Pair("referralStatus", ((MLIViewModel) this.f45332Q.getValue()).getProgressStatus().m16965a()));
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return "LibraryMenuSelection";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Library";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageUrl() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final RecyclerView getRecyclerView() {
        AbstractC21959F4 abstractC21959F4 = this.f45349x;
        if (abstractC21959F4 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        ScrollInterceptingEpoxyRecyclerView libraryRecycler = abstractC21959F4.f71622Z;
        C19981l.m26524f(libraryRecycler, "libraryRecycler");
        return libraryRecycler;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getRefUrl() {
        return ((MLIViewModel) this.f45332Q.getValue()).getMetricsRefUrl();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public List<C18884a> getTitleScrollListenerViewBundles() {
        return (List) this.f45343f.getValue();
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: m, reason: from getter */
    public final InterfaceC4124r0 getF45375b() {
        return this.f45345h;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: n */
    public final void mo16585n(UpdateLibraryEvent event) {
        C19981l.m26525g(event, "event");
        m16539B(event);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
        super.observeChangesForNavigationFragment();
        InterfaceC15617d interfaceC15617d = this.observeChangesFromActivity;
        if (interfaceC15617d == null || interfaceC15617d == null) {
            return;
        }
        interfaceC15617d.observeEvent(63, new BasePropertiesChangeViewModelObserver<DownloadServiceProgressAvailableEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.library2.LibraryRecyclerContentFragment.observeChangesForNavigationFragment.1
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(DownloadServiceProgressAvailableEvent event) {
                LibraryRecyclerContentFragment.this.onDownloadServiceProgressAvailableEvent(event);
            }
        });
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent event) {
        C19981l.m26525g(event, "event");
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a
    public final boolean onBackPressed() {
        return m16587o0(new C12867q(this, 0));
    }

    @Override // p881t8.InterfaceC23302c
    public final void onCollectionsDownloadedRefresh() {
        onSetOfflineAvailableSuccessMLEvent(new SetOfflineAvailableSuccessMLEvent(0, -1L, null));
    }

    /* JADX WARN: Type inference failed for: r3v6, types: [com.apple.android.music.library2.p] */
    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LibraryViewModel libraryViewModel = getLibraryViewModel();
        C9163d0 c9163d0 = this.f45330L;
        libraryViewModel.init((ActivityViewModel) c9163d0.getValue(), (ActivityViewModel) c9163d0.getValue());
        this.f45333T = new C10971e(this, 3);
        int i10 = 1;
        this.f45334U = new C9179m(this, i10);
        this.f45335V = new C11162p(this, i10);
        this.f45336W = new C11374Y(this, 2);
        this.f45337X = new InterfaceC9141K() { // from class: com.apple.android.music.library2.p
            @Override // androidx.lifecycle.InterfaceC9141K
            public final void onChanged(Object obj) {
                C12851a c12851a = (C12851a) obj;
                int i11 = LibraryRecyclerContentFragment.f45328d0;
                LibraryRecyclerContentFragment libraryRecyclerContentFragment = this.f45518a;
                libraryRecyclerContentFragment.m16043t1(new C12865o(libraryRecyclerContentFragment, libraryRecyclerContentFragment.getLibraryViewModel().getTitlesLiveResult().getValue(), libraryRecyclerContentFragment.getLibraryViewModel().getHeadersLiveResult().getValue(), libraryRecyclerContentFragment.getLibraryViewModel().getRecentItemsLiveResult().getValue(), c12851a, libraryRecyclerContentFragment.m16630y1().getActionBannerLiveResult().getValue()));
            }
        };
        this.f45338Y = new C11163q(this, 1);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        setPlayActivityFeatureName("library");
        this.f45349x = (AbstractC21959F4) C8878g.m11715d(inflater, R.layout.fragment_library_recycler, viewGroup, false, C8878g.f31039b);
        C19981l.m26524f(getParentFragmentManager(), "getParentFragmentManager(...)");
        LibraryMainContentEpoxyController libraryMainContentEpoxyControllerMo16629x1 = mo16629x1();
        AbstractC21959F4 abstractC21959F4 = this.f45349x;
        if (abstractC21959F4 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        abstractC21959F4.f71622Z.setController(libraryMainContentEpoxyControllerMo16629x1);
        this.f45329H = libraryMainContentEpoxyControllerMo16629x1;
        libraryMainContentEpoxyControllerMo16629x1.setRetryLibraryLoad(new C1324g(this, 4));
        this.f45350y = libraryMainContentEpoxyControllerMo16629x1;
        int iM19401e = C15557f1.m19401e(getContext());
        LibraryMainContentEpoxyController libraryMainContentEpoxyController = this.f45350y;
        if (libraryMainContentEpoxyController != null) {
            libraryMainContentEpoxyController.setSpanCount(iM19401e);
        }
        getContext();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(iM19401e);
        LibraryMainContentEpoxyController libraryMainContentEpoxyController2 = this.f45350y;
        gridLayoutManager.f33564n0 = libraryMainContentEpoxyController2 != null ? libraryMainContentEpoxyController2.getSpanSizeLookup() : null;
        getRecyclerView().setLayoutManager(gridLayoutManager);
        RecyclerView recyclerView = getRecyclerView();
        C11501F0 c11501f0 = new C11501F0(getContext(), iM19401e);
        c11501f0.f41636j = false;
        c11501f0.f41635i = new C12796c(iM19401e);
        c11501f0.f41633g = new HashSet();
        recyclerView.m13472g(c11501f0);
        if (getLibraryViewModel().getTitlesLiveResult().getValue() == null) {
            LibraryViewModel libraryViewModel = getLibraryViewModel();
            LibraryStateInterpretor.State stateGenerateState = LibraryStateInterpretor.generateState(getLibraryViewModel().getCurrentLibraryState());
            C19981l.m26524f(stateGenerateState, "generateState(...)");
            libraryViewModel.notifyModeChanged(stateGenerateState);
        }
        if (C10503a.m15114d0() == null) {
            m16573b1(new C2141q0(this, 3));
        } else {
            if (C1369o.m2323t()) {
                mo16542F();
            } else {
                m16570Z0();
            }
            m16593u();
        }
        AbstractC21959F4 abstractC21959F5 = this.f45349x;
        if (abstractC21959F5 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        abstractC21959F5.f71623a0.setOnRefreshListener(new C1598s(this, 4));
        MutableLiveData mutableLiveData = StoreListener.f52559i;
        if (mutableLiveData != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new InterfaceC9141K<C2315b>() { // from class: com.apple.android.music.library2.LibraryRecyclerContentFragment$setupListeners$3
                @Override // androidx.lifecycle.InterfaceC9141K
                public void onChanged(C2315b e10) {
                    if (e10 != null) {
                        LibraryRecyclerContentFragment libraryRecyclerContentFragment = this.this$0;
                        int i10 = LibraryRecyclerContentFragment.f45328d0;
                        libraryRecyclerContentFragment.onSubscriptionStatusUpdateEvent(e10);
                    }
                }
            });
        }
        LibraryMainContentEpoxyController libraryMainContentEpoxyController3 = this.f45350y;
        if (libraryMainContentEpoxyController3 != null) {
            AbstractC21959F4 abstractC21959F6 = this.f45349x;
            if (abstractC21959F6 == null) {
                C19981l.m26531m("binding");
                throw null;
            }
            int iM13766n = C9447p.d.m13766n(3, 0);
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(C12564k0.class);
            libraryMainContentEpoxyController3.setItemTouchHelper(new C10388F(libraryMainContentEpoxyController3, abstractC21959F6.f71622Z, iM13766n, C12564k0.class, arrayList).m14894a(new C12869s(this, libraryMainContentEpoxyController3)));
        }
        this.f45341b0.m15741b(new C2996b0(this, 6));
        AbstractC21959F4 abstractC21959F7 = this.f45349x;
        if (abstractC21959F7 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        View view = abstractC21959F7.f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        return view;
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        super.onDestroyView();
        if (getLibraryViewModel().getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES) {
            LibraryViewModel.commitChangesToLibrarySections$default(getLibraryViewModel(), null, 1, null);
        }
        InterfaceC4124r0 interfaceC4124r0 = this.f45344g;
        if (interfaceC4124r0 != null) {
            C2460I.m3873a(interfaceC4124r0, "fragment view destroyed");
        }
        this.f45344g = null;
        InterfaceC4124r0 interfaceC4124r1 = this.f45345h;
        if (interfaceC4124r1 != null) {
            C2460I.m3873a(interfaceC4124r1, "fragment view destroyed");
        }
        this.f45345h = null;
        InterfaceC4124r0 interfaceC4124r2 = this.f45346j;
        if (interfaceC4124r2 != null) {
            C2460I.m3873a(interfaceC4124r2, "fragment view destroyed");
        }
        this.f45346j = null;
        C4059J0 c4059j0 = this.f45342c0;
        if (c4059j0 != null) {
            c4059j0.mo6280Q(new CancellationException("fragment view destroyed"));
        }
        this.f45342c0 = null;
        C11374Y c11374y = this.f45336W;
        if (c11374y != null) {
            getLibraryViewModel().getRecentItemsLiveResult().removeObserver(c11374y);
        }
        this.f45341b0.m15740a();
        AbstractC21959F4 abstractC21959F4 = this.f45349x;
        if (abstractC21959F4 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        abstractC21959F4.f71622Z.m14892z0();
        this.f45329H = null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentChange(boolean z10) {
        super.onFragmentChange(z10);
        if (z10) {
            reload();
        }
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentHidden(boolean z10) {
        super.onFragmentHidden(z10);
        if (z10) {
            return;
        }
        C19981l.m26524f(getParentFragmentManager(), "getParentFragmentManager(...)");
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final boolean onOptionsItemSelected(MenuItem item) {
        C19981l.m26525g(item, "item");
        return m16586n0(item, new C6164w(this, 2));
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPrepareOptionsMenu(Menu menu) {
        MediaLibrary mediaLibraryM15114d0;
        C19981l.m26525g(menu, "menu");
        super.onPrepareOptionsMenu(menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.new_playlist);
        C4777a.f15977a.getClass();
        if (C4777a.m7054h() && (mediaLibraryM15114d0 = C10503a.m15114d0()) != null && ((C10503a) mediaLibraryM15114d0).isReady()) {
            if (menuItemFindItem != null) {
                menuItemFindItem.setVisible(true);
            }
        } else if (menuItemFindItem != null) {
            menuItemFindItem.setVisible(false);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent event) {
        C19981l.m26525g(event, "event");
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent e10) {
        boolean z10;
        List<LibrarySections> currentSectionHeaders;
        C19981l.m26525g(e10, "e");
        if (getCurrentLibraryState() == LibraryState.NORMAL && (currentSectionHeaders = getLibraryViewModel().getCurrentSectionHeaders()) != null) {
            z10 = currentSectionHeaders.contains(LibrarySections.DOWNLOADED);
        }
        if (z10) {
            m16583l(false);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onSetOfflineAvailableSuccessMLEvent(SetOfflineAvailableSuccessMLEvent e10) {
        List<LibrarySections> currentSectionHeaders;
        C19981l.m26525g(e10, "e");
        if ((getCurrentLibraryState() != LibraryState.NORMAL || (currentSectionHeaders = getLibraryViewModel().getCurrentSectionHeaders()) == null || currentSectionHeaders.contains(LibrarySections.DOWNLOADED)) ? false : true) {
            m16583l(false);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStop() {
        super.onStop();
        mo16558S(null);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(C2315b e10) {
        C19981l.m26525g(e10, "e");
        if (e10.m3646c() && e10.m3644a()) {
            reload();
        } else if (e10.m3647d() || !e10.m3644a()) {
            reload();
        }
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        reload();
        if (C0767v.m1394e().m26791a().isLoggedIn()) {
            C4777a.f15977a.getClass();
            if (C4777a.m7054h()) {
                onPageContentReady(this.pageUrl);
            }
        }
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: p0, reason: from getter */
    public final InterfaceC4124r0 getF45374a() {
        return this.f45344g;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void refreshViews() {
        if (this.f45348l) {
            this.f45348l = false;
            C18088c.m24077d("LF_NetworkEvent", "recoverLibraryFromStateError: ", true);
            m16540B0();
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void reload() {
        if (C0001b.m7g()) {
            C4777a.f15977a.getClass();
            if (C4777a.m7054h()) {
                AbstractC10449r abstractC10449r = this.f45329H;
                if (abstractC10449r != null && !(abstractC10449r instanceof LibraryMainContentEpoxyController)) {
                    AbstractC21959F4 abstractC21959F4 = this.f45349x;
                    if (abstractC21959F4 == null) {
                        C19981l.m26531m("binding");
                        throw null;
                    }
                    abstractC21959F4.f71622Z.m14892z0();
                    this.f45329H = null;
                }
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 != null) {
                    MediaLibrary.MediaLibraryState mediaLibraryState = ((C10503a) mediaLibraryM15114d0).f38372h;
                    C19981l.m26524f(mediaLibraryState, "state(...)");
                    if (m16547I0(mediaLibraryState)) {
                        return;
                    }
                    showLoader(true);
                    return;
                }
                return;
            }
        }
        AbstractC21959F4 abstractC21959F5 = this.f45349x;
        if (abstractC21959F5 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        abstractC21959F5.f71623a0.setRefreshing(false);
        AbstractC21959F4 abstractC21959F6 = this.f45349x;
        if (abstractC21959F6 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        abstractC21959F6.f71623a0.setEnabled(false);
        removeErrorPage();
        if (this.f45329H instanceof LibraryUpsellEpoxyController) {
            return;
        }
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        LibraryUpsellEpoxyController libraryUpsellEpoxyController = new LibraryUpsellEpoxyController(contextRequireContext, (ActivityViewModel) this.f45330L.getValue(), new C12870t(0, this, LibraryRecyclerContentFragment.class, "canLoadContent", "canLoadContent()Z", 0), new C12871u(0, this, LibraryRecyclerContentFragment.class, "showNetworkErrorPage", "showNetworkErrorPage()V", 0));
        AbstractC21959F4 abstractC21959F7 = this.f45349x;
        if (abstractC21959F7 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        abstractC21959F7.f71622Z.setController(libraryUpsellEpoxyController);
        libraryUpsellEpoxyController.requestModelBuild();
        this.f45329H = libraryUpsellEpoxyController;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(C11954v0 newFavoriteStateItem) {
        C19981l.m26525g(newFavoriteStateItem, "newFavoriteStateItem");
        m16628A1();
        getLibraryViewModel().forceNextLibraryRecentsRequery();
        m16583l(false);
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final boolean shouldListenToDownloadState() {
        return true;
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.fragment.C11883a
    public final void showLoader(boolean z10) {
        C10451s adapter;
        if (z10) {
            AbstractC10449r abstractC10449r = this.f45329H;
            LibraryMainContentEpoxyController libraryMainContentEpoxyController = this.f45350y;
            if (abstractC10449r == libraryMainContentEpoxyController && libraryMainContentEpoxyController != null && (adapter = libraryMainContentEpoxyController.getAdapter()) != null && adapter.f38124l > 0) {
                return;
            }
        } else {
            C4059J0 c4059j0 = this.f45339Z;
            if (c4059j0 != null) {
                c4059j0.mo6280Q(new CancellationException("Loader is explicitly dismissed; cancel the Library page content wait task."));
            }
        }
        super.showLoader(z10);
    }

    /* JADX INFO: renamed from: x1 */
    public LibraryMainContentEpoxyController mo16629x1() {
        ActivityC9033t activityC9033tRequireActivity = requireActivity();
        C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        return new LibraryMainContentEpoxyController(activityC9033tRequireActivity, viewLifecycleOwner, getLibraryViewModel(), m16630y1(), this);
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: y */
    public final InterfaceC4124r0 mo16596y() {
        return this.f45342c0;
    }

    /* JADX INFO: renamed from: y1 */
    public final ActionBannerViewModel m16630y1() {
        return (ActionBannerViewModel) this.f45331M.getValue();
    }

    /* JADX INFO: renamed from: z1 */
    public final void m16631z1() {
        C4059J0 c4059j0 = this.f45340a0;
        if (c4059j0 != null) {
            c4059j0.mo6280Q(new CancellationException("Refresh loading spinner is explicitly dismissed; cancel the Library page refresh wait task."));
        }
        AbstractC21959F4 abstractC21959F4 = this.f45349x;
        if (abstractC21959F4 != null) {
            abstractC21959F4.f71623a0.setRefreshing(false);
        } else {
            C19981l.m26531m("binding");
            throw null;
        }
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment
    /* JADX INFO: renamed from: u1 */
    public final void mo16044u1() {
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryRecyclerContentFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12795b implements InterfaceC10413c0 {
        public C12795b() {
        }

        @Override // com.airbnb.epoxy.InterfaceC10413c0
        /* JADX INFO: renamed from: a */
        public final void mo14940a(C10438o result) {
            C19981l.m26525g(result, "result");
            LibraryRecyclerContentFragment libraryRecyclerContentFragment = LibraryRecyclerContentFragment.this;
            LibraryMainContentEpoxyController libraryMainContentEpoxyController = libraryRecyclerContentFragment.f45350y;
            if (libraryMainContentEpoxyController != null) {
                libraryMainContentEpoxyController.removeModelBuildListener(this);
            }
            result.m14962a(new a(libraryRecyclerContentFragment));
        }

        /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryRecyclerContentFragment$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements InterfaceC18051b {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ LibraryRecyclerContentFragment f45353a;

            public a(LibraryRecyclerContentFragment libraryRecyclerContentFragment) {
                this.f45353a = libraryRecyclerContentFragment;
            }

            @Override // p596d5.InterfaceC18051b
            /* JADX INFO: renamed from: a */
            public final void mo8623a(int i10, int i11) {
                if (i10 == 0 && i11 == 1) {
                    this.f45353a.scrollToTop();
                }
            }

            @Override // p596d5.InterfaceC18051b
            /* JADX INFO: renamed from: b */
            public final void mo8624b(int i10, int i11) {
            }

            @Override // p596d5.InterfaceC18051b
            /* JADX INFO: renamed from: e */
            public final void mo8626e(int i10, int i11) {
            }

            @Override // p596d5.InterfaceC18051b
            /* JADX INFO: renamed from: d */
            public final void mo8625d(int i10, int i11, Object obj) {
            }
        }
    }
}
