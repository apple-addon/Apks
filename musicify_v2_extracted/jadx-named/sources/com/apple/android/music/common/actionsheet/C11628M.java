package com.apple.android.music.common.actionsheet;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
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
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C10991j;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.C11934a;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC22490k;
import p865s3.AbstractC23015a;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/common/actionsheet/M;", "Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class C11628M extends ActionSheetDialogFragment {

    /* JADX INFO: renamed from: M */
    public static final /* synthetic */ int f42010M = 0;

    /* JADX INFO: renamed from: H */
    public AbstractC22490k f42011H;

    /* JADX INFO: renamed from: L */
    public final C9163d0 f42012L;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.M$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a ALBUM;
        public static final a ARTIST;
        public static final a PLAYLIST_ORDER;
        public static final a RELEASE_DATE;
        public static final a TITLE;

        /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.M$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26157a extends a {
            public C26157a() {
                super("ALBUM", 3);
            }

            @Override // com.apple.android.music.common.actionsheet.C11628M.a
            /* JADX INFO: renamed from: e */
            public final int mo15898e() {
                return 2;
            }

            @Override // com.apple.android.music.common.actionsheet.C11628M.a
            /* JADX INFO: renamed from: g */
            public final int mo15899g() {
                return R.string.playlist_sort_option_album;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.M$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends a {
            public b() {
                super("ARTIST", 2);
            }

            @Override // com.apple.android.music.common.actionsheet.C11628M.a
            /* JADX INFO: renamed from: e */
            public final int mo15898e() {
                return 3;
            }

            @Override // com.apple.android.music.common.actionsheet.C11628M.a
            /* JADX INFO: renamed from: g */
            public final int mo15899g() {
                return R.string.playlist_sort_option_artist;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.M$a$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends a {
            public c() {
                super("PLAYLIST_ORDER", 0);
            }

            @Override // com.apple.android.music.common.actionsheet.C11628M.a
            /* JADX INFO: renamed from: e */
            public final int mo15898e() {
                return 0;
            }

            @Override // com.apple.android.music.common.actionsheet.C11628M.a
            /* JADX INFO: renamed from: g */
            public final int mo15899g() {
                return R.string.playlist_sort_option_order;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.M$a$d */
        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends a {
            public d() {
                super("RELEASE_DATE", 4);
            }

            @Override // com.apple.android.music.common.actionsheet.C11628M.a
            /* JADX INFO: renamed from: e */
            public final int mo15898e() {
                return 5;
            }

            @Override // com.apple.android.music.common.actionsheet.C11628M.a
            /* JADX INFO: renamed from: g */
            public final int mo15899g() {
                return R.string.playlist_sort_option_release_date;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.M$a$e */
        /* JADX INFO: compiled from: MusicApp */
        public static final class e extends a {
            public e() {
                super("TITLE", 1);
            }

            @Override // com.apple.android.music.common.actionsheet.C11628M.a
            /* JADX INFO: renamed from: e */
            public final int mo15898e() {
                return 1;
            }

            @Override // com.apple.android.music.common.actionsheet.C11628M.a
            /* JADX INFO: renamed from: g */
            public final int mo15899g() {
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
            C26157a c26157a = new C26157a();
            ALBUM = c26157a;
            d dVar = new d();
            RELEASE_DATE = dVar;
            a[] aVarArr = {cVar, eVar, bVar, c26157a, dVar};
            $VALUES = aVarArr;
            $ENTRIES = C17167h0.m21477e(aVarArr);
        }

        public a() {
            throw null;
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC18961a<a> m15897a() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: e */
        public abstract int mo15898e();

        /* JADX INFO: renamed from: g */
        public abstract int mo15899g();
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.M$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return C11628M.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.M$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ b f42014a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar) {
            super(0);
            this.f42014a = bVar;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f42014a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.M$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f42015a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f42015a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f42015a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.M$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f42016a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f42016a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f42016a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.M$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f42018b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f42018b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f42018b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = C11628M.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public C11628M() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new c(new b()));
        this.f42012L = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(PlaylistSortViewModel.class), new d(interfaceC8534kM11030a), new e(interfaceC8534kM11030a), new f(interfaceC8534kM11030a));
    }

    /* JADX INFO: renamed from: e1 */
    public final PlaylistSortViewModel m15896e1() {
        return (PlaylistSortViewModel) this.f42012L.getValue();
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        m15896e1().parseArguments(getArguments());
        AbstractC22490k abstractC22490k = (AbstractC22490k) C8878g.m11715d(inflater, R.layout.actionsheet_dialog_recyclerview_fragment, viewGroup, true, C8878g.f31039b);
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        PlaylistSortViewController playlistSortViewController = new PlaylistSortViewController(contextRequireContext, m15896e1());
        playlistSortViewController.setData((a[]) a.m15897a().toArray(new a[0]));
        abstractC22490k.f74467X.setController(playlistSortViewController);
        this.f42011H = abstractC22490k;
        m15896e1().getEventsLiveData().observe(getViewLifecycleOwner(), new C10991j(this, 2));
        AbstractC22490k abstractC22490k2 = this.f42011H;
        if (abstractC22490k2 != null) {
            return abstractC22490k2.f31017d;
        }
        return null;
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        super.onDestroyView();
        this.f42011H = null;
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        AbstractC22490k abstractC22490k = this.f42011H;
        ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView = abstractC22490k != null ? abstractC22490k.f74467X : null;
        if (scrollInterceptingEpoxyRecyclerView != null) {
            InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
            C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            C11934a.m16095b(scrollInterceptingEpoxyRecyclerView, viewLifecycleOwner, null, false, false);
        }
    }
}
