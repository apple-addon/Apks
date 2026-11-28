package com.apple.android.music.room;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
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
import com.airbnb.epoxy.r;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController;
import com.apple.android.music.room.epoxy.PathRoomEpoxyController;
import com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel;
import com.apple.android.music.room.viewmodel.PathRoomViewModel;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import p020ai.InterfaceC2824d;
import p042bi.H;
import p042bi.y;
import ya.t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC2824d
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002$\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/apple/android/music/room/PathRoomFragment;", "Lcom/apple/android/music/room/BaseMediaApiRoomFragment;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PathRoomFragment extends BaseMediaApiRoomFragment<MediaEntity[], BaseMediaApiRoomEpoxyController<MediaEntity[]>> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d0 f48610g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return PathRoomFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a f48612a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar) {
            super(0);
            this.f48612a = aVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f48612a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48613a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p020ai.k kVar) {
            super(0);
            this.f48613a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f48613a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48614a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f48614a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f48614a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f48616b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f48616b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f48616b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = PathRoomFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public PathRoomFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new b(new a()));
        this.f48610g = a0.a(this, G.f62970a.b(PathRoomViewModel.class), new c(kVarA), new d(kVarA), new e(kVarA));
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment
    /* JADX INFO: renamed from: B1, reason: merged with bridge method [inline-methods] */
    public final PathRoomViewModel u1() {
        return (PathRoomViewModel) this.f48610g.getValue();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.f48556d = arguments != null ? Integer.valueOf(arguments.getInt("intent_key_content_type")) : null;
        u1().setAddMusicMode(isAddMusicMode());
        PathRoomViewModel pathRoomViewModelU1 = u1();
        Bundle arguments2 = getArguments();
        pathRoomViewModelU1.setRecommendationId(arguments2 != null ? arguments2.getString(MediaEntity.KEY_RECOMMENDATION_ID) : null);
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle arguments;
        kotlin.jvm.internal.l.g(inflater, "inflater");
        Bundle arguments2 = getArguments();
        if (arguments2 != null && arguments2.containsKey("KEY_INCLUDE_RELATIONSHIPS") && (arguments = getArguments()) != null && arguments.getBoolean("KEY_INCLUDE_RELATIONSHIPS")) {
            u1().setPathQueryParams(y.f36259a);
        }
        Integer num = this.f48556d;
        if (num != null && num.intValue() == 1) {
            PathRoomViewModel pathRoomViewModelU1 = u1();
            LinkedHashMap linkedHashMapB = H.B(u1().getPathQueryParams());
            BaseMediaApiRoomViewModel.INSTANCE.getClass();
            linkedHashMapB.putAll(BaseMediaApiRoomViewModel.SONG_ATTRIBUTES_QUERY_PARAMS);
            pathRoomViewModelU1.setPathQueryParams(linkedHashMapB);
        }
        PathRoomViewModel pathRoomViewModelU2 = u1();
        LinkedHashMap linkedHashMapB2 = H.B(u1().getPathQueryParams());
        linkedHashMapB2.put("relate[playlists]", "curator");
        pathRoomViewModelU2.setPathQueryParams(linkedHashMapB2);
        PathRoomViewModel pathRoomViewModelU3 = u1();
        Bundle arguments3 = getArguments();
        pathRoomViewModelU3.setPath(arguments3 != null ? arguments3.getString("url") : null);
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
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
        return new PathRoomEpoxyController(contextRequireContext2, u1(), tVar, str);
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
}
