package com.apple.android.music.room;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.C;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.paging.T;
import com.airbnb.epoxy.paging.PagedListEpoxyController;
import com.airbnb.epoxy.r;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.A;
import com.apple.android.music.common.G0;
import com.apple.android.music.common.v0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.room.epoxy.PaginatedPathRoomEpoxyController;
import com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel;
import com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import p042bi.H;
import p042bi.y;
import ya.t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/apple/android/music/room/PaginatedPathRoomFragment;", "Lcom/apple/android/music/room/BaseMediaApiRoomFragment;", "", "Lcom/airbnb/epoxy/paging/PagedListEpoxyController;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaginatedPathRoomFragment extends BaseMediaApiRoomFragment<Unit, PagedListEpoxyController<MediaEntity>> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f48601j = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public T<MediaEntity> f48602g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d0 f48603h;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return PaginatedPathRoomFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a f48605a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar) {
            super(0);
            this.f48605a = aVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f48605a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48606a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p020ai.k kVar) {
            super(0);
            this.f48606a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f48606a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48607a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f48607a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f48607a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f48609b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f48609b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f48609b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = PaginatedPathRoomFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public PaginatedPathRoomFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new b(new a()));
        this.f48603h = a0.a(this, G.f62970a.b(PaginatedPathRoomViewModel.class), new c(kVarA), new d(kVarA), new e(kVarA));
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment
    /* JADX INFO: renamed from: B1, reason: merged with bridge method [inline-methods] */
    public final PaginatedPathRoomViewModel u1() {
        return (PaginatedPathRoomViewModel) this.f48603h.getValue();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.f48556d = arguments != null ? Integer.valueOf(arguments.getInt("intent_key_content_type")) : null;
        Bundle arguments2 = getArguments();
        this.numOfFragmentsToPop = arguments2 != null ? arguments2.getInt("intent_key_fragments_to_pop", 0) : 0;
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle arguments;
        kotlin.jvm.internal.l.g(inflater, "inflater");
        u1().setAddMusicMode(isAddMusicMode());
        Bundle arguments2 = getArguments();
        if (arguments2 != null && arguments2.containsKey("KEY_INCLUDE_RELATIONSHIPS") && (arguments = getArguments()) != null && arguments.getBoolean("KEY_INCLUDE_RELATIONSHIPS")) {
            u1().setPathQueryParams(y.f36259a);
        }
        Integer num = this.f48556d;
        if (num != null && num.intValue() == 37) {
            PaginatedPathRoomViewModel paginatedPathRoomViewModelU1 = u1();
            LinkedHashMap linkedHashMapB = H.B(u1().getPathQueryParams());
            BaseMediaApiRoomViewModel.INSTANCE.getClass();
            linkedHashMapB.putAll(BaseMediaApiRoomViewModel.SOCIALPROFILE_ATTRIBUTES_QUERY_PARAMS);
            paginatedPathRoomViewModelU1.setPathQueryParams(linkedHashMapB);
        }
        Integer num2 = this.f48556d;
        if (num2 != null && num2.intValue() == 1) {
            PaginatedPathRoomViewModel paginatedPathRoomViewModelU2 = u1();
            LinkedHashMap linkedHashMapB2 = H.B(u1().getPathQueryParams());
            BaseMediaApiRoomViewModel.INSTANCE.getClass();
            linkedHashMapB2.putAll(BaseMediaApiRoomViewModel.SONG_ATTRIBUTES_QUERY_PARAMS);
            paginatedPathRoomViewModelU2.setPathQueryParams(linkedHashMapB2);
        }
        PaginatedPathRoomViewModel paginatedPathRoomViewModelU3 = u1();
        Bundle arguments3 = getArguments();
        paginatedPathRoomViewModelU3.setPath(arguments3 != null ? arguments3.getString("url") : null);
        Bundle arguments4 = getArguments();
        paginatedPathRoomViewModelU3.setPaginationSize(arguments4 != null ? arguments4.getInt("KEY_PAGINATION_OFFSET", 10) : 10);
        Bundle arguments5 = getArguments();
        paginatedPathRoomViewModelU3.setFromCanvasPage(arguments5 != null && arguments5.getBoolean("KEY_PAGINATION_CANVAS_PAGE"));
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.l.g(item, "item");
        if (!isAddMusicMode()) {
            return super.onOptionsItemSelected(item);
        }
        if (item.getItemId() != R.id.menu_item_positive_option) {
            return false;
        }
        popUntilAddMusicFragment();
        return true;
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        T<MediaEntity> t9 = this.f48602g;
        if (t9 == null) {
            u1().loadInitial().observe(getViewLifecycleOwner(), new A(this, 1));
        } else {
            PagedListEpoxyController pagedListEpoxyController = (PagedListEpoxyController) this.f48555c;
            if (pagedListEpoxyController != null) {
                pagedListEpoxyController.submitList(t9);
            }
        }
        U u9 = this.f48555c;
        PaginatedPathRoomEpoxyController paginatedPathRoomEpoxyController = u9 instanceof PaginatedPathRoomEpoxyController ? (PaginatedPathRoomEpoxyController) u9 : null;
        if (paginatedPathRoomEpoxyController != null) {
            u1().getLoadedItemsResult().observe(getViewLifecycleOwner(), new G0(paginatedPathRoomEpoxyController, 1));
        }
        Integer num = this.f48556d;
        if (num != null && num.intValue() == 1) {
            getRecyclerView().getRecycledViewPool().a();
        }
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment
    public final r r1(String str) {
        Integer num = this.f48556d;
        boolean z10 = num == null || num.intValue() != 0;
        Bundle arguments = getArguments();
        boolean z11 = arguments != null ? arguments.getBoolean("intent_key_is_from_top_songs", false) : false;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        Xa.b bVar = new Xa.b(viewLifecycleOwner, t1());
        C viewLifecycleOwner2 = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        t tVar = new t(contextRequireContext, z10, z11, bVar, viewLifecycleOwner2, getPlaylistSession());
        Bundle arguments2 = getArguments();
        tVar.f85153g = arguments2 != null ? arguments2.getString("profileViewRelationShipKey") : null;
        tVar.f85154h = Bh.b.e(getArguments());
        Context contextRequireContext2 = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext2, "requireContext(...)");
        return new PaginatedPathRoomEpoxyController(contextRequireContext2, u1(), tVar, str);
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment, com.apple.android.music.common.fragment.C3464a
    public final void reload() {
        T<MediaEntity> t9 = this.f48602g;
        if (t9 != null) {
            t9.f().c();
        }
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment, com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(v0 newFavoriteStateItem) {
        kotlin.jvm.internal.l.g(newFavoriteStateItem, "newFavoriteStateItem");
        reload();
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment
    public final int w1() {
        Integer num = this.f48556d;
        if (num != null && num.intValue() == 9) {
            return requireContext().getResources().getInteger(R.integer.multiply_upcoming_shows_column_count);
        }
        if (num != null && num.intValue() == 1) {
            return 1;
        }
        return super.w1();
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment
    public final void z1(Unit unit, Map map) {
        super.z1(unit, map);
        if (map == null || map.isEmpty()) {
            return;
        }
        U u9 = this.f48555c;
        PaginatedPathRoomEpoxyController paginatedPathRoomEpoxyController = u9 instanceof PaginatedPathRoomEpoxyController ? (PaginatedPathRoomEpoxyController) u9 : null;
        if (paginatedPathRoomEpoxyController != null) {
            paginatedPathRoomEpoxyController.setBadgingMap(map);
            paginatedPathRoomEpoxyController.requestForcedModelBuild();
            paginatedPathRoomEpoxyController.addModelBuildListener(new j(paginatedPathRoomEpoxyController));
        }
    }
}
