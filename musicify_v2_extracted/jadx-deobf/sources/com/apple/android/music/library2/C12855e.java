package com.apple.android.music.library2;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.C8878g;
import androidx.fragment.app.C9009a0;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.recyclerview.widget.C9447p;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.C10388F;
import com.apple.android.music.C12564k0;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11395q;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC21925D4;
import p865s3.AbstractC23015a;

/* JADX INFO: renamed from: com.apple.android.music.library2.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/library2/e;", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class C12855e extends BaseActivityFragment {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f45472e = 0;

    /* JADX INFO: renamed from: a */
    public AbstractC21925D4 f45473a;

    /* JADX INFO: renamed from: b */
    public final C9163d0 f45474b = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(LibraryViewModel.class), new a(), new b(), new c());

    /* JADX INFO: renamed from: c */
    public LibraryEditEpoxyController f45475c;

    /* JADX INFO: renamed from: d */
    public C11395q f45476d;

    /* JADX INFO: renamed from: com.apple.android.music.library2.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return C12855e.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return C12855e.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = C12855e.this.requireActivity().getDefaultViewModelProviderFactory();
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
        AbstractC21925D4 abstractC21925D4 = this.f45473a;
        if (abstractC21925D4 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        ScrollInterceptingEpoxyRecyclerView libraryEditRecycler = abstractC21925D4.f71467Y;
        C19981l.m26524f(libraryEditRecycler, "libraryEditRecycler");
        return libraryEditRecycler;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f45476d = new C11395q(this, 1);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        this.f45473a = (AbstractC21925D4) C8878g.m11715d(inflater, R.layout.fragment_library_edit, viewGroup, false, C8878g.f31039b);
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        LibraryEditEpoxyController libraryEditEpoxyController = new LibraryEditEpoxyController(contextRequireContext, m16641r1());
        AbstractC21925D4 abstractC21925D4 = this.f45473a;
        if (abstractC21925D4 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        abstractC21925D4.f71467Y.setController(libraryEditEpoxyController);
        AbstractC21925D4 abstractC21925D5 = this.f45473a;
        if (abstractC21925D5 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        int iM13766n = C9447p.d.m13766n(3, 0);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(C12564k0.class);
        libraryEditEpoxyController.setItemTouchHelper(new C10388F(libraryEditEpoxyController, abstractC21925D5.f71467Y, iM13766n, C12564k0.class, arrayList).m14894a(new C12854d(this, libraryEditEpoxyController)));
        libraryEditEpoxyController.setData(m16641r1().getHeadersLiveResult().getValue());
        this.f45475c = libraryEditEpoxyController;
        AbstractC21925D4 abstractC21925D6 = this.f45473a;
        if (abstractC21925D6 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        View view = abstractC21925D6.f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        return view;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        super.onDestroyView();
        AbstractC21925D4 abstractC21925D4 = this.f45473a;
        if (abstractC21925D4 != null) {
            abstractC21925D4.f71467Y.m14892z0();
        } else {
            C19981l.m26531m("binding");
            throw null;
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        C11395q c11395q = this.f45476d;
        if (c11395q != null) {
            m16641r1().getHeadersLiveResult().observe(getViewLifecycleOwner(), c11395q);
        }
    }

    /* JADX INFO: renamed from: r1 */
    public final LibraryViewModel m16641r1() {
        return (LibraryViewModel) this.f45474b.getValue();
    }
}
