package com.apple.android.music.library2;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import p338q8.J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/library2/U;", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class U extends BaseActivityFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public J4 f44223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f44224b = a0.a(this, kotlin.jvm.internal.G.f62970a.b(ActivityViewModel.class), new c(), new d(), new e());

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C5267k implements p308oi.a<Boolean> {
        @Override // p308oi.a
        public final Boolean invoke() {
            return Boolean.valueOf(((U) this.receiver).canLoadContent());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b extends C5267k implements p308oi.a<Unit> {
        @Override // p308oi.a
        public final Unit invoke() {
            ((LibraryTabbedContentFragment) this.receiver).showNetworkErrorPage();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return U.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public d() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return U.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = U.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
        return false;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final RecyclerView getRecyclerView() {
        J4 j10 = this.f44223a;
        if (j10 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        ScrollInterceptingEpoxyRecyclerView libraryUpsellRecycler = j10.f70251Y;
        kotlin.jvm.internal.l.f(libraryUpsellRecycler, "libraryUpsellRecycler");
        return libraryUpsellRecycler;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        this.f44223a = (J4) androidx.databinding.g.d(inflater, R.layout.fragment_library_upsell, viewGroup, false, androidx.databinding.g.f30585b);
        ComponentCallbacksC2867o parentFragment = getParentFragment();
        LibraryTabbedContentFragment libraryTabbedContentFragment = parentFragment instanceof LibraryTabbedContentFragment ? (LibraryTabbedContentFragment) parentFragment : null;
        b bVar = libraryTabbedContentFragment != null ? new b(0, libraryTabbedContentFragment, LibraryTabbedContentFragment.class, "showNetworkErrorPage", "showNetworkErrorPage()V", 0) : null;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        LibraryUpsellEpoxyController libraryUpsellEpoxyController = new LibraryUpsellEpoxyController(contextRequireContext, (ActivityViewModel) this.f44224b.getValue(), new a(0, this, U.class, "canLoadContent", "canLoadContent()Z", 0), bVar);
        J4 j10 = this.f44223a;
        if (j10 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        j10.f70251Y.setController(libraryUpsellEpoxyController);
        libraryUpsellEpoxyController.requestModelBuild();
        J4 j11 = this.f44223a;
        if (j11 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        View view = j11.f30564d;
        kotlin.jvm.internal.l.f(view, "getRoot(...)");
        return view;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        super.onDestroyView();
        J4 j10 = this.f44223a;
        if (j10 != null) {
            j10.f70251Y.z0();
        } else {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
    }
}
