package com.apple.android.music.room;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10056H;
import com.airbnb.epoxy.AbstractC10449r;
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
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p039Bh.C0404b;
import p212K.C2995b;
import p487Xa.C7753b;
import p803oi.InterfaceC21222a;
import p865s3.AbstractC23015a;
import p973ya.C25368t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002$\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u00040\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/room/IdRoomFragment;", "Lcom/apple/android/music/room/BaseMediaApiRoomFragment;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class IdRoomFragment extends BaseMediaApiRoomFragment<MediaEntity[], BaseMediaApiRoomEpoxyController<MediaEntity[]>> {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f49935h = 0;

    /* JADX INFO: renamed from: g */
    public final C9163d0 f49936g;

    /* JADX INFO: renamed from: com.apple.android.music.room.IdRoomFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14539a implements C9165e0.c {

        /* JADX INFO: renamed from: a */
        public final Bundle f49937a;

        public C14539a(Bundle bundle) {
            this.f49937a = bundle;
        }

        @Override // androidx.lifecycle.C9165e0.c
        /* JADX INFO: renamed from: a */
        public final <T extends AbstractC9159b0> T mo12234a(Class<T> cls) {
            Bundle bundle = this.f49937a;
            if (bundle == null || !bundle.containsKey("collabroom_playlist_pid")) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                return new IdRoomViewModel(AppleMusicApplication.C10541a.m15195c());
            }
            AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
            return new PidRoomViewModel(AppleMusicApplication.C10541a.m15195c(), bundle.getLong("collabroom_playlist_pid"), bundle);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room.IdRoomFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14540b extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14540b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return IdRoomFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room.IdRoomFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14541c extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14540b f49939a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14541c(C14540b c14540b) {
            super(0);
            this.f49939a = c14540b;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f49939a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room.IdRoomFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14542d extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f49940a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14542d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f49940a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f49940a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room.IdRoomFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14543e extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f49941a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14543e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f49941a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f49941a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    public IdRoomFragment() {
        C2995b c2995b = new C2995b(this, 1);
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C14541c(new C14540b()));
        this.f49936g = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(IdRoomViewModel.class), new C14542d(interfaceC8534kM11030a), new C14543e(interfaceC8534kM11030a), c2995b);
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment
    /* JADX INFO: renamed from: A1 */
    public final boolean mo18824A1() {
        return true;
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment
    /* JADX INFO: renamed from: B1, reason: merged with bridge method [inline-methods] */
    public final IdRoomViewModel mo16836u1() {
        return (IdRoomViewModel) this.f49936g.getValue();
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        IdRoomViewModel idRoomViewModelMo16836u1 = mo16836u1();
        Bundle arguments = getArguments();
        idRoomViewModelMo16836u1.setId(arguments != null ? arguments.getString("item_id") : null);
        mo16836u1().setAddMusicMode(isAddMusicMode());
        if (mo16836u1().getId() != null) {
            mo16836u1().setPathQueryParams(C10056H.m14324s(new Pair("platform", "android"), new Pair("art[url]", "c,f"), new Pair("omit[resource:artists]", "relationships"), new Pair("extend[albums]", "artistUrl"), new Pair("fields[albums]", "artistName,artistUrl,artwork,contentRating,editorialArtwork,editorialVideo,editorialNotes,name,playParams,releaseDate,url,trackCount"), new Pair("include[albums]", "artists,composers"), new Pair("include[songs]", "artists,composers"), new Pair("relate[songs]", Relationship.ALBUMS_RELATIONSHIP_KEY)));
        }
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        getRecyclerView().getRecycledViewPool().mo13608a();
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment
    /* JADX INFO: renamed from: r1 */
    public final AbstractC10449r mo16835r1(String str) {
        Integer num = this.f49914d;
        boolean z10 = num == null || num.intValue() != 0;
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C7753b c7753b = new C7753b(viewLifecycleOwner, m18826t1());
        InterfaceC9131C viewLifecycleOwner2 = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C25368t c25368t = new C25368t(contextRequireContext, z10, false, c7753b, viewLifecycleOwner2, getPlaylistSession());
        Bundle arguments = getArguments();
        c25368t.f87045g = arguments != null ? arguments.getString("profileViewRelationShipKey") : null;
        c25368t.f87046h = C0404b.m724e(getArguments());
        Context contextRequireContext2 = requireContext();
        C19981l.m26524f(contextRequireContext2, "requireContext(...)");
        return new IdRoomEpoxyController(contextRequireContext2, mo16836u1(), c25368t, str);
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment
    /* JADX INFO: renamed from: w1 */
    public final int mo18828w1() {
        Integer num = this.f49914d;
        if (num != null && num.intValue() == 9) {
            return requireContext().getResources().getInteger(R.integer.multiply_upcoming_shows_column_count);
        }
        if (num != null && num.intValue() == 1) {
            return 1;
        }
        return super.mo18828w1();
    }
}
