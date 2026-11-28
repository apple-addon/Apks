package com.apple.android.music.room;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8527d;
import ai.InterfaceC8534k;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10056H;
import bi.C10086y;
import com.airbnb.epoxy.AbstractC10449r;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController;
import com.apple.android.music.room.epoxy.PathRoomEpoxyController;
import com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel;
import com.apple.android.music.room.viewmodel.PathRoomViewModel;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p039Bh.C0404b;
import p487Xa.C7753b;
import p803oi.InterfaceC21222a;
import p865s3.AbstractC23015a;
import p973ya.C25368t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC8527d
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002$\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m26487d2 = {"Lcom/apple/android/music/room/PathRoomFragment;", "Lcom/apple/android/music/room/BaseMediaApiRoomFragment;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PathRoomFragment extends BaseMediaApiRoomFragment<MediaEntity[], BaseMediaApiRoomEpoxyController<MediaEntity[]>> {

    /* JADX INFO: renamed from: g */
    public final C9163d0 f49970g;

    /* JADX INFO: renamed from: com.apple.android.music.room.PathRoomFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14558a extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14558a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return PathRoomFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room.PathRoomFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14559b extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14558a f49972a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14559b(C14558a c14558a) {
            super(0);
            this.f49972a = c14558a;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f49972a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room.PathRoomFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14560c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f49973a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14560c(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f49973a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f49973a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room.PathRoomFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14561d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f49974a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14561d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f49974a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f49974a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room.PathRoomFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14562e extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f49976b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14562e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f49976b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f49976b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = PathRoomFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public PathRoomFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C14559b(new C14558a()));
        this.f49970g = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(PathRoomViewModel.class), new C14560c(interfaceC8534kM11030a), new C14561d(interfaceC8534kM11030a), new C14562e(interfaceC8534kM11030a));
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment
    /* JADX INFO: renamed from: B1, reason: merged with bridge method [inline-methods] */
    public final PathRoomViewModel mo16836u1() {
        return (PathRoomViewModel) this.f49970g.getValue();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.f49914d = arguments != null ? Integer.valueOf(arguments.getInt("intent_key_content_type")) : null;
        mo16836u1().setAddMusicMode(isAddMusicMode());
        PathRoomViewModel pathRoomViewModelMo16836u1 = mo16836u1();
        Bundle arguments2 = getArguments();
        pathRoomViewModelMo16836u1.setRecommendationId(arguments2 != null ? arguments2.getString(MediaEntity.KEY_RECOMMENDATION_ID) : null);
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle arguments;
        C19981l.m26525g(inflater, "inflater");
        Bundle arguments2 = getArguments();
        if (arguments2 != null && arguments2.containsKey("KEY_INCLUDE_RELATIONSHIPS") && (arguments = getArguments()) != null && arguments.getBoolean("KEY_INCLUDE_RELATIONSHIPS")) {
            mo16836u1().setPathQueryParams(C10086y.f36820a);
        }
        Integer num = this.f49914d;
        if (num != null && num.intValue() == 1) {
            PathRoomViewModel pathRoomViewModelMo16836u1 = mo16836u1();
            LinkedHashMap linkedHashMapM14321B = C10056H.m14321B(mo16836u1().getPathQueryParams());
            BaseMediaApiRoomViewModel.INSTANCE.getClass();
            linkedHashMapM14321B.putAll(BaseMediaApiRoomViewModel.SONG_ATTRIBUTES_QUERY_PARAMS);
            pathRoomViewModelMo16836u1.setPathQueryParams(linkedHashMapM14321B);
        }
        PathRoomViewModel pathRoomViewModelMo16836u2 = mo16836u1();
        LinkedHashMap linkedHashMapM14321B2 = C10056H.m14321B(mo16836u1().getPathQueryParams());
        linkedHashMapM14321B2.put("relate[playlists]", "curator");
        pathRoomViewModelMo16836u2.setPathQueryParams(linkedHashMapM14321B2);
        PathRoomViewModel pathRoomViewModelMo16836u3 = mo16836u1();
        Bundle arguments3 = getArguments();
        pathRoomViewModelMo16836u3.setPath(arguments3 != null ? arguments3.getString("url") : null);
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        Integer num = this.f49914d;
        if (num != null && num.intValue() == 1) {
            getRecyclerView().getRecycledViewPool().mo13608a();
        }
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment
    /* JADX INFO: renamed from: r1 */
    public final AbstractC10449r mo16835r1(String str) {
        Integer num = this.f49914d;
        boolean z10 = num == null || num.intValue() != 0;
        Bundle arguments = getArguments();
        boolean z11 = arguments != null ? arguments.getBoolean("intent_key_is_from_top_songs", false) : false;
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C7753b c7753b = new C7753b(viewLifecycleOwner, m18826t1());
        InterfaceC9131C viewLifecycleOwner2 = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C25368t c25368t = new C25368t(contextRequireContext, z10, z11, c7753b, viewLifecycleOwner2, getPlaylistSession());
        Bundle arguments2 = getArguments();
        c25368t.f87045g = arguments2 != null ? arguments2.getString("profileViewRelationShipKey") : null;
        c25368t.f87046h = C0404b.m724e(getArguments());
        Context contextRequireContext2 = requireContext();
        C19981l.m26524f(contextRequireContext2, "requireContext(...)");
        return new PathRoomEpoxyController(contextRequireContext2, mo16836u1(), c25368t, str);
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
