package com.apple.android.music.common.actionsheet;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C3291j;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.Metadata;
import p338q8.AbstractC5967k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/common/actionsheet/M;", "Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class M extends ActionSheetDialogFragment {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final /* synthetic */ int f40820M = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public AbstractC5967k f40821H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40822L;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a ALBUM;
        public static final a ARTIST;
        public static final a PLAYLIST_ORDER;
        public static final a RELEASE_DATE;
        public static final a TITLE;

        /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.M$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0494a extends a {
            public C0494a() {
                super("ALBUM", 3);
            }

            @Override // com.apple.android.music.common.actionsheet.M.a
            public final int e() {
                return 2;
            }

            @Override // com.apple.android.music.common.actionsheet.M.a
            public final int g() {
                return R.string.playlist_sort_option_album;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends a {
            public b() {
                super("ARTIST", 2);
            }

            @Override // com.apple.android.music.common.actionsheet.M.a
            public final int e() {
                return 3;
            }

            @Override // com.apple.android.music.common.actionsheet.M.a
            public final int g() {
                return R.string.playlist_sort_option_artist;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends a {
            public c() {
                super("PLAYLIST_ORDER", 0);
            }

            @Override // com.apple.android.music.common.actionsheet.M.a
            public final int e() {
                return 0;
            }

            @Override // com.apple.android.music.common.actionsheet.M.a
            public final int g() {
                return R.string.playlist_sort_option_order;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends a {
            public d() {
                super("RELEASE_DATE", 4);
            }

            @Override // com.apple.android.music.common.actionsheet.M.a
            public final int e() {
                return 5;
            }

            @Override // com.apple.android.music.common.actionsheet.M.a
            public final int g() {
                return R.string.playlist_sort_option_release_date;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class e extends a {
            public e() {
                super("TITLE", 1);
            }

            @Override // com.apple.android.music.common.actionsheet.M.a
            public final int e() {
                return 1;
            }

            @Override // com.apple.android.music.common.actionsheet.M.a
            public final int g() {
                return R.string.playlist_sort_option_title;
            }
        }

        static {
            c cVar = new c();
            PLAYLIST_ORDER = cVar;
            e eVar = new e();
            TITLE = eVar;
            b bVar = new b();
            ARTIST = bVar;
            C0494a c0494a = new C0494a();
            ALBUM = c0494a;
            d dVar = new d();
            RELEASE_DATE = dVar;
            a[] aVarArr = {cVar, eVar, bVar, c0494a, dVar};
            $VALUES = aVarArr;
            $ENTRIES = C4609h0.e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static p169hi.a<a> a() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        public abstract int e();

        public abstract int g();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return M.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f40824a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar) {
            super(0);
            this.f40824a = bVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f40824a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f40825a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f40825a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f40825a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f40826a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f40826a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f40826a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f40828b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p020ai.k kVar) {
            super(0);
            this.f40828b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f40828b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = M.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public M() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new c(new b()));
        this.f40822L = androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(PlaylistSortViewModel.class), new d(kVarA), new e(kVarA), new f(kVarA));
    }

    public final PlaylistSortViewModel e1() {
        return (PlaylistSortViewModel) this.f40822L.getValue();
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        e1().parseArguments(getArguments());
        AbstractC5967k abstractC5967k = (AbstractC5967k) androidx.databinding.g.d(inflater, R.layout.actionsheet_dialog_recyclerview_fragment, viewGroup, true, androidx.databinding.g.f30585b);
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        PlaylistSortViewController playlistSortViewController = new PlaylistSortViewController(contextRequireContext, e1());
        playlistSortViewController.setData((a[]) a.a().toArray(new a[0]));
        abstractC5967k.f72759X.setController(playlistSortViewController);
        this.f40821H = abstractC5967k;
        e1().getEventsLiveData().observe(getViewLifecycleOwner(), new C3291j(this, 2));
        AbstractC5967k abstractC5967k2 = this.f40821H;
        if (abstractC5967k2 != null) {
            return abstractC5967k2.f30564d;
        }
        return null;
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        super.onDestroyView();
        this.f40821H = null;
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        AbstractC5967k abstractC5967k = this.f40821H;
        ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView = abstractC5967k != null ? abstractC5967k.f72759X : null;
        if (scrollInterceptingEpoxyRecyclerView != null) {
            androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
            kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.b(scrollInterceptingEpoxyRecyclerView, viewLifecycleOwner, null, false, false);
        }
    }
}
