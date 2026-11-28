package com.apple.android.music.radio3;

import Ba.C;
import E1.M;
import J3.A;
import N5.P;
import Q9.o;
import S.C2091t;
import S.O0;
import S.T0;
import Sb.C2189f1;
import Sb.C2298v;
import Sb.E1;
import Sb.K3;
import Sb.T3;
import U.C2403c;
import U.InterfaceC2404d;
import Vb.B;
import Yb.i;
import Yb.j;
import android.os.Bundle;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.BR;
import com.apple.android.music.radio3.RadioScheduleFragment;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p020ai.k;
import p020ai.m;
import p033b9.C3087a;
import p268mh.C5525w;
import p300oa.n;
import p308oi.p;
import p308oi.q;
import p506z0.C6994q;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.P0;
import p506z0.Q;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/radio3/RadioScheduleFragment;", "LYb/i;", "<init>", "()V", "Lcom/apple/android/music/radio3/e;", "uiState", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RadioScheduleFragment extends i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f48281d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f48282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f48283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f48284c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f48286b;

        public a(InterfaceC7000t0 interfaceC7000t0) {
            this.f48286b = interfaceC7000t0;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                int i10 = RadioScheduleFragment.f48281d;
                RadioScheduleFragment.this.t1((com.apple.android.music.radio3.e) this.f48286b.getValue(), interfaceC6988n2, 0);
                C.f988a.a(null, null, null, null, interfaceC6988n2, 24576, 15);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {
        public c() {
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O0.i iVarH = O0.h(O0.i.a.f14365a, ((p036bc.l) interfaceC6988n2.y(Rb.n.f17008c)).f35817b, 0.0f, 2);
                Bundle arguments = RadioScheduleFragment.this.getArguments();
                String string = arguments != null ? arguments.getString("titleOfPage") : null;
                interfaceC6988n2.P(-1238038255);
                if (string == null) {
                    string = O1.q.s(interfaceC6988n2, R.string.radio_showcase_view_schedule);
                }
                interfaceC6988n2.J();
                T3.a(iVarH, string, true, false, null, interfaceC6988n2, BR.showDescription, 24);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {
        public d() {
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O0.i iVarH = O0.h(O0.i.a.f14365a, ((p036bc.l) interfaceC6988n2.y(Rb.n.f17008c)).f35817b, 0.0f, 2);
                Bundle arguments = RadioScheduleFragment.this.getArguments();
                String string = arguments != null ? arguments.getString("titleOfPage") : null;
                interfaceC6988n2.P(-1084284375);
                if (string == null) {
                    string = O1.q.s(interfaceC6988n2, R.string.radio_showcase_view_schedule);
                }
                interfaceC6988n2.J();
                T3.a(iVarH, string, true, false, null, interfaceC6988n2, BR.showDescription, 24);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return RadioScheduleFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e f48290a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(e eVar) {
            super(0);
            this.f48290a = eVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f48290a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48291a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(k kVar) {
            super(0);
            this.f48291a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f48291a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48292a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(k kVar) {
            super(0);
            this.f48292a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f48292a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    public RadioScheduleFragment() {
        P p8 = new P(this, 11);
        k kVarA = p020ai.l.a(m.NONE, new f(new e()));
        this.f48283b = a0.a(this, G.f62970a.b(LiveRadioShowViewModel.class), new g(kVarA), new h(kVarA), p8);
        this.f48284c = new n();
    }

    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(2048106281);
        InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(((LiveRadioShowViewModel) this.f48283b.getValue()).getScheduleUiStateFlow(), interfaceC6988n);
        F.b(new P0[]{Rb.n.f17013h.b(this.f48284c), Rb.n.f17007b.b(Gj.f.m(interfaceC6988n))}, H0.i.c(-411532695, true, new a(interfaceC7000t0C), interfaceC6988n), interfaceC6988n, 56);
        interfaceC6988n.J();
    }

    @Override // Yb.i
    public final Zb.g getLockupFactory() {
        return this.f48284c;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        com.apple.android.music.radio3.e value = ((LiveRadioShowViewModel) this.f48283b.getValue()).getScheduleUiStateFlow().getValue();
        if (value instanceof com.apple.android.music.radio3.e.c) {
            return ((com.apple.android.music.radio3.e.c) value).f48316a.getId();
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "Schedule";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.f48282a = arguments != null ? arguments.getString("key_id") : null;
    }

    @Override // Yb.i
    public final void onLockupClicked(int i10, List<? extends MediaEntity> entities, Bundle bundle) {
        Relationship relationship;
        MediaEntity[] entities2;
        l.g(entities, "entities");
        Map<String, Relationship> relationships = entities.get(i10).getRelationships();
        MediaEntity mediaEntity = (relationships == null || (relationship = relationships.get("curator")) == null || (entities2 = relationship.getEntities()) == null) ? null : (MediaEntity) p042bi.n.S(entities2);
        if (mediaEntity == null) {
            super.onLockupClicked(i10, w1(entities), bundle);
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("adamId", mediaEntity.getId());
        bundle2.putString("url", mediaEntity.getUrl());
        bundle2.putInt("intent_key_content_type", 12);
        if (getContext() == null) {
            return;
        }
        M9.p.p(M.g(this), R.id.curator_label_fragment, bundle2, null, null, 12);
    }

    public final void t1(com.apple.android.music.radio3.e uiState, InterfaceC6988n interfaceC6988n, int i10) {
        l.g(uiState, "uiState");
        C6994q c6994qI = interfaceC6988n.i(-1379702757);
        int i11 = (c6994qI.O(uiState) ? 4 : 2) | i10 | (c6994qI.C(this) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else if (uiState instanceof com.apple.android.music.radio3.e.b) {
            c6994qI.P(-1756898582);
            E1.a(null, c6994qI, 0, 1);
            c6994qI.Y(false);
        } else if (uiState instanceof com.apple.android.music.radio3.e.a) {
            c6994qI.P(-1756797026);
            C2189f1.d(((com.apple.android.music.radio3.e.a) uiState).f48314a, null, c6994qI, 0, 2);
            c6994qI.Y(false);
        } else {
            if (!(uiState instanceof com.apple.android.music.radio3.e.c)) {
                throw A.a(-195222551, c6994qI, false);
            }
            c6994qI.P(-1756661091);
            com.apple.android.music.radio3.e.c cVar = (com.apple.android.music.radio3.e.c) uiState;
            c6994qI.P(-195212570);
            boolean zC = c6994qI.C(this);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new C3087a(this, 7);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            List<MediaEntity> list = cVar.f48317b;
            V.c(list, (p308oi.l) objA, c6994qI);
            if (list.isEmpty()) {
                c6994qI.P(-1756386524);
                C2189f1.c(null, null, null, c6994qI, 0, 7);
                c6994qI.Y(false);
            } else {
                c6994qI.P(-1756309799);
                int integer = getResources().getInteger(R.integer.multiply_upcoming_shows_column_count);
                if (integer > 1) {
                    c6994qI.P(-1756167137);
                    u1(integer, list, c6994qI, (i11 << 3) & 896);
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(-1756063380);
                    v1(list, c6994qI, i11 & 112);
                    c6994qI.Y(false);
                }
                c6994qI.Y(false);
            }
            c6994qI.Y(false);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new o(i10, 2, this, uiState);
        }
    }

    public final void u1(final int i10, final List<? extends MediaEntity> list, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        C6994q c6994qI = interfaceC6988n.i(-58721600);
        if ((i11 & 6) == 0) {
            i12 = (c6994qI.e(i10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c6994qI.C(list) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(this) ? 256 : 128;
        }
        if ((i12 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i iVarK = O0.i.a.f14365a;
            O0.i iVarJ = O0.j(iVarK, 0.0f, 0.0f, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b, 0.0f, 11);
            C5525w c5525w = (C5525w) c6994qI.y(Rb.n.f17007b);
            if (c5525w != null) {
                iVarK = Gj.f.k(iVarK, c5525w, 0.0f, 6);
            }
            C2298v.f20504a.getClass();
            T0 t0E = C2298v.e(false, 0.0f, c6994qI, BR.showDescription, 3);
            c6994qI.P(1436747863);
            boolean zC = ((i12 & 14) == 4) | c6994qI.C(this) | c6994qI.O(iVarJ) | c6994qI.C(list);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new j(iVarJ, i10, list, this);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            C2403c.a(iVarK, null, t0E, null, null, null, false, null, (p308oi.l) objA, c6994qI, 0, 506);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: oa.i
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i13 = RadioScheduleFragment.f48281d;
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    this.f67168a.u1(i10, list, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public final void v1(List<? extends MediaEntity> list, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(656523285);
        int i11 = (c6994qI.C(list) ? 4 : 2) | i10 | (c6994qI.C(this) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            C5525w c5525w = (C5525w) c6994qI.y(Rb.n.f17007b);
            O0.i iVarK = O0.i.a.f14365a;
            if (c5525w != null) {
                iVarK = Gj.f.k(iVarK, c5525w, 0.0f, 6);
            }
            C2298v.f20504a.getClass();
            T0 t0E = C2298v.e(false, 0.0f, c6994qI, BR.showDescription, 3);
            O0.i iVar = iVarK;
            String str = this.f48282a;
            c6994qI.P(624670564);
            boolean zC = c6994qI.C(this);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                objA = new B(this, 9);
                c6994qI.t(objA);
            }
            p308oi.l lVar = (p308oi.l) objA;
            c6994qI.Y(false);
            c6994qI.P(624655813);
            boolean zC2 = c6994qI.C(this);
            Object objA2 = c6994qI.A();
            if (zC2 || objA2 == c0912a) {
                objA2 = new q() { // from class: oa.h
                    @Override // p308oi.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        int iIntValue = ((Integer) obj).intValue();
                        List<? extends MediaEntity> entities = (List) obj2;
                        ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj3;
                        int i12 = RadioScheduleFragment.f48281d;
                        l.g(entities, "entities");
                        l.g(targetType, "targetType");
                        Bundle bundle = new Bundle();
                        bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                        this.f67167a.onLockupClicked(iIntValue, entities, bundle);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA2);
            }
            q qVar = (q) objA2;
            c6994qI.Y(false);
            c6994qI.P(624665089);
            boolean zC3 = c6994qI.C(this);
            Object objA3 = c6994qI.A();
            if (zC3 || objA3 == c0912a) {
                objA3 = new com.apple.android.music.connect.activity.b(this, 2);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            K3.a(iVar, list, lVar, str, true, true, qVar, (p) objA3, false, t0E, c6994qI, ((i11 << 3) & 112) | 221184, 256);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2091t(this, list, i10);
        }
    }

    public final ArrayList w1(List list) {
        com.apple.android.music.radio3.e value = ((LiveRadioShowViewModel) this.f48283b.getValue()).getScheduleUiStateFlow().getValue();
        MediaEntity mediaEntity = value instanceof com.apple.android.music.radio3.e.c ? ((com.apple.android.music.radio3.e.c) value).f48316a : null;
        List<MediaEntity> list2 = list;
        ArrayList arrayList = new ArrayList(p042bi.p.A(list2, 10));
        for (MediaEntity mediaEntity2 : list2) {
            if (mediaEntity != null) {
                mediaEntity2 = mediaEntity;
            }
            arrayList.add(mediaEntity2);
        }
        return arrayList;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Q {
        @Override // p506z0.Q
        public final void dispose() {
        }
    }
}
