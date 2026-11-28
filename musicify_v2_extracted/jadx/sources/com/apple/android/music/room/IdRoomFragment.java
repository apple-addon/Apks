package com.apple.android.music.room;

import K.C1524b;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.C;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.b0;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.airbnb.epoxy.r;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController;
import com.apple.android.music.room.epoxy.IdRoomEpoxyController;
import com.apple.android.music.room.viewmodel.IdRoomViewModel;
import com.apple.android.music.room.viewmodel.PidRoomViewModel;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.G;
import p042bi.H;
import ya.t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002$\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u00040\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/apple/android/music/room/IdRoomFragment;", "Lcom/apple/android/music/room/BaseMediaApiRoomFragment;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IdRoomFragment extends BaseMediaApiRoomFragment<MediaEntity[], BaseMediaApiRoomEpoxyController<MediaEntity[]>> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f48575h = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d0 f48576g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements e0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Bundle f48577a;

        public a(Bundle bundle) {
            this.f48577a = bundle;
        }

        @Override // androidx.lifecycle.e0.c
        public final <T extends b0> T a(Class<T> cls) {
            Bundle bundle = this.f48577a;
            if (bundle == null || !bundle.containsKey("collabroom_playlist_pid")) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                return new IdRoomViewModel(AppleMusicApplication.a.c());
            }
            AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
            return new PidRoomViewModel(AppleMusicApplication.a.c(), bundle.getLong("collabroom_playlist_pid"), bundle);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return IdRoomFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f48579a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar) {
            super(0);
            this.f48579a = bVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f48579a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48580a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f48580a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f48580a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48581a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f48581a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f48581a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    public IdRoomFragment() {
        C1524b c1524b = new C1524b(this, 1);
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new c(new b()));
        this.f48576g = a0.a(this, G.f62970a.b(IdRoomViewModel.class), new d(kVarA), new e(kVarA), c1524b);
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment
    public final boolean A1() {
        return true;
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment
    /* JADX INFO: renamed from: B1, reason: merged with bridge method [inline-methods] */
    public final IdRoomViewModel u1() {
        return (IdRoomViewModel) this.f48576g.getValue();
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        IdRoomViewModel idRoomViewModelU1 = u1();
        Bundle arguments = getArguments();
        idRoomViewModelU1.setId(arguments != null ? arguments.getString("item_id") : null);
        u1().setAddMusicMode(isAddMusicMode());
        if (u1().getId() != null) {
            u1().setPathQueryParams(H.s(new Pair("platform", "android"), new Pair("art[url]", "c,f"), new Pair("omit[resource:artists]", "relationships"), new Pair("extend[albums]", "artistUrl"), new Pair("fields[albums]", "artistName,artistUrl,artwork,contentRating,editorialArtwork,editorialVideo,editorialNotes,name,playParams,releaseDate,url,trackCount"), new Pair("include[albums]", "artists,composers"), new Pair("include[songs]", "artists,composers"), new Pair("relate[songs]", Relationship.ALBUMS_RELATIONSHIP_KEY)));
        }
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        getRecyclerView().getRecycledViewPool().a();
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment
    public final r r1(String str) {
        Integer num = this.f48556d;
        boolean z10 = num == null || num.intValue() != 0;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        Xa.b bVar = new Xa.b(viewLifecycleOwner, t1());
        C viewLifecycleOwner2 = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        t tVar = new t(contextRequireContext, z10, false, bVar, viewLifecycleOwner2, getPlaylistSession());
        Bundle arguments = getArguments();
        tVar.f85153g = arguments != null ? arguments.getString("profileViewRelationShipKey") : null;
        tVar.f85154h = Bh.b.e(getArguments());
        Context contextRequireContext2 = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext2, "requireContext(...)");
        return new IdRoomEpoxyController(contextRequireContext2, u1(), tVar, str);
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
