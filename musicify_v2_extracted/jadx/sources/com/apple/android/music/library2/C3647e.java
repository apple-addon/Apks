package com.apple.android.music.library2;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.a0;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.C3613k0;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C3383q;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import java.util.ArrayList;
import kotlin.Metadata;
import p338q8.D4;

/* JADX INFO: renamed from: com.apple.android.music.library2.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/library2/e;", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3647e extends BaseActivityFragment {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f44243e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public D4 f44244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f44245b = a0.a(this, kotlin.jvm.internal.G.f62970a.b(LibraryViewModel.class), new a(), new b(), new c());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LibraryEditEpoxyController f44246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C3383q f44247d;

    /* JADX INFO: renamed from: com.apple.android.music.library2.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return C3647e.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return C3647e.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = C3647e.this.requireActivity().getDefaultViewModelProviderFactory();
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
        D4 d10 = this.f44244a;
        if (d10 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        ScrollInterceptingEpoxyRecyclerView libraryEditRecycler = d10.f69759Y;
        kotlin.jvm.internal.l.f(libraryEditRecycler, "libraryEditRecycler");
        return libraryEditRecycler;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f44247d = new C3383q(this, 1);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        this.f44244a = (D4) androidx.databinding.g.d(inflater, R.layout.fragment_library_edit, viewGroup, false, androidx.databinding.g.f30585b);
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        LibraryEditEpoxyController libraryEditEpoxyController = new LibraryEditEpoxyController(contextRequireContext, r1());
        D4 d10 = this.f44244a;
        if (d10 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        d10.f69759Y.setController(libraryEditEpoxyController);
        D4 d11 = this.f44244a;
        if (d11 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        int iN = androidx.recyclerview.widget.p.d.n(3, 0);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(C3613k0.class);
        libraryEditEpoxyController.setItemTouchHelper(new com.airbnb.epoxy.F(libraryEditEpoxyController, d11.f69759Y, iN, C3613k0.class, arrayList).a(new C3646d(this, libraryEditEpoxyController)));
        libraryEditEpoxyController.setData(r1().getHeadersLiveResult().getValue());
        this.f44246c = libraryEditEpoxyController;
        D4 d12 = this.f44244a;
        if (d12 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        View view = d12.f30564d;
        kotlin.jvm.internal.l.f(view, "getRoot(...)");
        return view;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        super.onDestroyView();
        D4 d10 = this.f44244a;
        if (d10 != null) {
            d10.f69759Y.z0();
        } else {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        C3383q c3383q = this.f44247d;
        if (c3383q != null) {
            r1().getHeadersLiveResult().observe(getViewLifecycleOwner(), c3383q);
        }
    }

    public final LibraryViewModel r1() {
        return (LibraryViewModel) this.f44245b.getValue();
    }
}
