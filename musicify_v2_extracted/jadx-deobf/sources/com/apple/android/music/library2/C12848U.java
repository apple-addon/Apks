package com.apple.android.music.library2;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.C8878g;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC22027J4;
import p865s3.AbstractC23015a;

/* JADX INFO: renamed from: com.apple.android.music.library2.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/library2/U;", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class C12848U extends BaseActivityFragment {

    /* JADX INFO: renamed from: a */
    public AbstractC22027J4 f45452a;

    /* JADX INFO: renamed from: b */
    public final C9163d0 f45453b = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(ActivityViewModel.class), new c(), new d(), new e());

    /* JADX INFO: renamed from: com.apple.android.music.library2.U$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C19980k implements InterfaceC21222a<Boolean> {
        @Override // p803oi.InterfaceC21222a
        public final Boolean invoke() {
            return Boolean.valueOf(((C12848U) this.receiver).canLoadContent());
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.U$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b extends C19980k implements InterfaceC21222a<Unit> {
        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            ((LibraryTabbedContentFragment) this.receiver).showNetworkErrorPage();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.U$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return C12848U.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.U$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return C12848U.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.U$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = C12848U.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
        return false;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final RecyclerView getRecyclerView() {
        AbstractC22027J4 abstractC22027J4 = this.f45452a;
        if (abstractC22027J4 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        ScrollInterceptingEpoxyRecyclerView libraryUpsellRecycler = abstractC22027J4.f71959Y;
        C19981l.m26524f(libraryUpsellRecycler, "libraryUpsellRecycler");
        return libraryUpsellRecycler;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        this.f45452a = (AbstractC22027J4) C8878g.m11715d(inflater, R.layout.fragment_library_upsell, viewGroup, false, C8878g.f31039b);
        ComponentCallbacksC9028o parentFragment = getParentFragment();
        LibraryTabbedContentFragment libraryTabbedContentFragment = parentFragment instanceof LibraryTabbedContentFragment ? (LibraryTabbedContentFragment) parentFragment : null;
        b bVar = libraryTabbedContentFragment != null ? new b(0, libraryTabbedContentFragment, LibraryTabbedContentFragment.class, "showNetworkErrorPage", "showNetworkErrorPage()V", 0) : null;
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        LibraryUpsellEpoxyController libraryUpsellEpoxyController = new LibraryUpsellEpoxyController(contextRequireContext, (ActivityViewModel) this.f45453b.getValue(), new a(0, this, C12848U.class, "canLoadContent", "canLoadContent()Z", 0), bVar);
        AbstractC22027J4 abstractC22027J4 = this.f45452a;
        if (abstractC22027J4 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        abstractC22027J4.f71959Y.setController(libraryUpsellEpoxyController);
        libraryUpsellEpoxyController.requestModelBuild();
        AbstractC22027J4 abstractC22027J5 = this.f45452a;
        if (abstractC22027J5 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        View view = abstractC22027J5.f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        return view;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        super.onDestroyView();
        AbstractC22027J4 abstractC22027J4 = this.f45452a;
        if (abstractC22027J4 != null) {
            abstractC22027J4.f71959Y.m14892z0();
        } else {
            C19981l.m26531m("binding");
            throw null;
        }
    }
}
