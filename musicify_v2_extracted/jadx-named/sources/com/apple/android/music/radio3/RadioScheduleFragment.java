package com.apple.android.music.radio3;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.os.Bundle;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10075n;
import bi.C10077p;
import com.apple.android.music.R;
import com.apple.android.music.connect.activity.C12290b;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.radio3.RadioScheduleFragment;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p032Ba.C0280C;
import p089E1.C0953M;
import p149Gj.C1715f;
import p151H0.C1853i;
import p195J3.C2444A;
import p262M9.C3671p;
import p279N5.C3861P;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p345Q9.C4771o;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5629t;
import p389Sb.C5852E1;
import p389Sb.C5896K3;
import p389Sb.C5958T3;
import p389Sb.C6045f1;
import p389Sb.C6157v;
import p418U.C6517c;
import p418U.InterfaceC6518d;
import p449Vb.C7087B;
import p508Yb.AbstractC7975i;
import p508Yb.C7976j;
import p529Zb.InterfaceC8260g;
import p567b9.C9874a;
import p568bc.C9927l;
import p795oa.C21158n;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p984z0.C25520F;
import p984z0.C25545P0;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25546Q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/radio3/RadioScheduleFragment;", "LYb/i;", "<init>", "()V", "Lcom/apple/android/music/radio3/e;", "uiState", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class RadioScheduleFragment extends AbstractC7975i {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f49582d = 0;

    /* JADX INFO: renamed from: a */
    public String f49583a;

    /* JADX INFO: renamed from: b */
    public final C9163d0 f49584b;

    /* JADX INFO: renamed from: c */
    public final C21158n f49585c;

    /* JADX INFO: renamed from: com.apple.android.music.radio3.RadioScheduleFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14275a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0 f49587b;

        public C14275a(InterfaceC25623t0 interfaceC25623t0) {
            this.f49587b = interfaceC25623t0;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                int i10 = RadioScheduleFragment.f49582d;
                RadioScheduleFragment.this.m17706t1((InterfaceC14297e) this.f49587b.getValue(), interfaceC25604n2, 0);
                C0280C.f970a.m527a(null, null, null, null, interfaceC25604n2, 24576, 15);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio3.RadioScheduleFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14277c implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {
        public C14277c() {
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(InterfaceC4280i.a.f14547a, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 2);
                Bundle arguments = RadioScheduleFragment.this.getArguments();
                String string = arguments != null ? arguments.getString("titleOfPage") : null;
                interfaceC25604n2.mo31810P(-1238038255);
                if (string == null) {
                    string = C4303q.m6520s(interfaceC25604n2, R.string.radio_showcase_view_schedule);
                }
                interfaceC25604n2.mo31804J();
                C5958T3.m8364a(interfaceC4280iM8150h, string, true, false, null, interfaceC25604n2, C13449BR.showDescription, 24);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio3.RadioScheduleFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14278d implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {
        public C14278d() {
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(InterfaceC4280i.a.f14547a, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 2);
                Bundle arguments = RadioScheduleFragment.this.getArguments();
                String string = arguments != null ? arguments.getString("titleOfPage") : null;
                interfaceC25604n2.mo31810P(-1084284375);
                if (string == null) {
                    string = C4303q.m6520s(interfaceC25604n2, R.string.radio_showcase_view_schedule);
                }
                interfaceC25604n2.mo31804J();
                C5958T3.m8364a(interfaceC4280iM8150h, string, true, false, null, interfaceC25604n2, C13449BR.showDescription, 24);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio3.RadioScheduleFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14279e extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14279e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return RadioScheduleFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio3.RadioScheduleFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14280f extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14279e f49591a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14280f(C14279e c14279e) {
            super(0);
            this.f49591a = c14279e;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f49591a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio3.RadioScheduleFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14281g extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f49592a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14281g(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f49592a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f49592a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio3.RadioScheduleFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14282h extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f49593a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14282h(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f49593a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f49593a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    public RadioScheduleFragment() {
        C3861P c3861p = new C3861P(this, 11);
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C14280f(new C14279e()));
        this.f49584b = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(LiveRadioShowViewModel.class), new C14281g(interfaceC8534kM11030a), new C14282h(interfaceC8534kM11030a), c3861p);
        this.f49585c = new C21158n();
    }

    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(2048106281);
        InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(((LiveRadioShowViewModel) this.f49584b.getValue()).getScheduleUiStateFlow(), interfaceC25604n);
        C25520F.m31682b(new C25545P0[]{C5068n.f17229h.mo31680b(this.f49585c), C5068n.f17223b.mo31680b(C1715f.m2927m(interfaceC25604n))}, C1853i.m3073c(-411532695, true, new C14275a(interfaceC25623t0M28510c), interfaceC25604n), interfaceC25604n, 56);
        interfaceC25604n.mo31804J();
    }

    @Override // p508Yb.AbstractC7975i
    public final InterfaceC8260g getLockupFactory() {
        return this.f49585c;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        InterfaceC14297e value = ((LiveRadioShowViewModel) this.f49584b.getValue()).getScheduleUiStateFlow().getValue();
        if (value instanceof InterfaceC14297e.c) {
            return ((InterfaceC14297e.c) value).f49617a.getId();
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Schedule";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.f49583a = arguments != null ? arguments.getString("key_id") : null;
    }

    @Override // p508Yb.AbstractC7975i
    public final void onLockupClicked(int i10, List<? extends MediaEntity> entities, Bundle bundle) {
        Relationship relationship;
        MediaEntity[] entities2;
        C19981l.m26525g(entities, "entities");
        Map<String, Relationship> relationships = entities.get(i10).getRelationships();
        MediaEntity mediaEntity = (relationships == null || (relationship = relationships.get("curator")) == null || (entities2 = relationship.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities2);
        if (mediaEntity == null) {
            super.onLockupClicked(i10, m17709w1(entities), bundle);
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("adamId", mediaEntity.getId());
        bundle2.putString("url", mediaEntity.getUrl());
        bundle2.putInt("intent_key_content_type", 12);
        if (getContext() == null) {
            return;
        }
        C3671p.m5699p(C0953M.m1666g(this), R.id.curator_label_fragment, bundle2, null, null, 12);
    }

    /* JADX INFO: renamed from: t1 */
    public final void m17706t1(InterfaceC14297e uiState, InterfaceC25604n interfaceC25604n, int i10) {
        C19981l.m26525g(uiState, "uiState");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1379702757);
        int i11 = (c25613qMo31819i.mo31809O(uiState) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(this) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else if (uiState instanceof InterfaceC14297e.b) {
            c25613qMo31819i.mo31810P(-1756898582);
            C5852E1.m8325a(null, c25613qMo31819i, 0, 1);
            c25613qMo31819i.m31917Y(false);
        } else if (uiState instanceof InterfaceC14297e.a) {
            c25613qMo31819i.mo31810P(-1756797026);
            C6045f1.m8398d(((InterfaceC14297e.a) uiState).f49615a, null, c25613qMo31819i, 0, 2);
            c25613qMo31819i.m31917Y(false);
        } else {
            if (!(uiState instanceof InterfaceC14297e.c)) {
                throw C2444A.m3845a(-195222551, c25613qMo31819i, false);
            }
            c25613qMo31819i.mo31810P(-1756661091);
            InterfaceC14297e.c cVar = (InterfaceC14297e.c) uiState;
            c25613qMo31819i.mo31810P(-195212570);
            boolean zMo31797C = c25613qMo31819i.mo31797C(this);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C9874a(this, 7);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            List<MediaEntity> list = cVar.f49618b;
            C25555V.m31750c(list, (InterfaceC21233l) objMo31795A, c25613qMo31819i);
            if (list.isEmpty()) {
                c25613qMo31819i.mo31810P(-1756386524);
                C6045f1.m8397c(null, null, null, c25613qMo31819i, 0, 7);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(-1756309799);
                int integer = getResources().getInteger(R.integer.multiply_upcoming_shows_column_count);
                if (integer > 1) {
                    c25613qMo31819i.mo31810P(-1756167137);
                    m17707u1(integer, list, c25613qMo31819i, (i11 << 3) & 896);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    c25613qMo31819i.mo31810P(-1756063380);
                    m17708v1(list, c25613qMo31819i, i11 & 112);
                    c25613qMo31819i.m31917Y(false);
                }
                c25613qMo31819i.m31917Y(false);
            }
            c25613qMo31819i.m31917Y(false);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C4771o(i10, 2, this, uiState);
        }
    }

    /* JADX INFO: renamed from: u1 */
    public final void m17707u1(final int i10, final List<? extends MediaEntity> list, InterfaceC25604n interfaceC25604n, final int i11) {
        int i12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-58721600);
        if ((i11 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31815e(i10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(list) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31797C(this) ? 256 : 128;
        }
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i interfaceC4280iM2925k = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(interfaceC4280iM2925k, 0.0f, 0.0f, ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 11);
            C20704w c20704w = (C20704w) c25613qMo31819i.mo31835y(C5068n.f17223b);
            if (c20704w != null) {
                interfaceC4280iM2925k = C1715f.m2925k(interfaceC4280iM2925k, c20704w, 0.0f, 6);
            }
            C6157v.f20766a.getClass();
            C5559T0 c5559t0M8445e = C6157v.m8445e(false, 0.0f, c25613qMo31819i, C13449BR.showDescription, 3);
            c25613qMo31819i.mo31810P(1436747863);
            boolean zMo31797C = ((i12 & 14) == 4) | c25613qMo31819i.mo31797C(this) | c25613qMo31819i.mo31809O(interfaceC4280iM8152j) | c25613qMo31819i.mo31797C(list);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C7976j(interfaceC4280iM8152j, i10, list, this);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C6517c.m8768a(interfaceC4280iM2925k, null, c5559t0M8445e, null, null, null, false, null, (InterfaceC21233l) objMo31795A, c25613qMo31819i, 0, 506);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: oa.i
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i13 = RadioScheduleFragment.f49582d;
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    this.f68842a.m17707u1(i10, list, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: v1 */
    public final void m17708v1(List<? extends MediaEntity> list, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(656523285);
        int i11 = (c25613qMo31819i.mo31797C(list) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(this) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C20704w c20704w = (C20704w) c25613qMo31819i.mo31835y(C5068n.f17223b);
            InterfaceC4280i interfaceC4280iM2925k = InterfaceC4280i.a.f14547a;
            if (c20704w != null) {
                interfaceC4280iM2925k = C1715f.m2925k(interfaceC4280iM2925k, c20704w, 0.0f, 6);
            }
            C6157v.f20766a.getClass();
            C5559T0 c5559t0M8445e = C6157v.m8445e(false, 0.0f, c25613qMo31819i, C13449BR.showDescription, 3);
            InterfaceC4280i interfaceC4280i = interfaceC4280iM2925k;
            String str = this.f49583a;
            c25613qMo31819i.mo31810P(624670564);
            boolean zMo31797C = c25613qMo31819i.mo31797C(this);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new C7087B(this, 9);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(624655813);
            boolean zMo31797C2 = c25613qMo31819i.mo31797C(this);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21238q() { // from class: oa.h
                    @Override // p803oi.InterfaceC21238q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        int iIntValue = ((Integer) obj).intValue();
                        List<? extends MediaEntity> entities = (List) obj2;
                        ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj3;
                        int i12 = RadioScheduleFragment.f49582d;
                        C19981l.m26525g(entities, "entities");
                        C19981l.m26525g(targetType, "targetType");
                        Bundle bundle = new Bundle();
                        bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                        this.f68841a.onLockupClicked(iIntValue, entities, bundle);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC21238q interfaceC21238q = (InterfaceC21238q) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(624665089);
            boolean zMo31797C3 = c25613qMo31819i.mo31797C(this);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31797C3 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C12290b(this, 2);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            C5896K3.m8339a(interfaceC4280i, list, interfaceC21233l, str, true, true, interfaceC21238q, (InterfaceC21237p) objMo31795A3, false, c5559t0M8445e, c25613qMo31819i, ((i11 << 3) & 112) | 221184, 256);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C5629t(this, list, i10);
        }
    }

    /* JADX INFO: renamed from: w1 */
    public final ArrayList m17709w1(List list) {
        InterfaceC14297e value = ((LiveRadioShowViewModel) this.f49584b.getValue()).getScheduleUiStateFlow().getValue();
        MediaEntity mediaEntity = value instanceof InterfaceC14297e.c ? ((InterfaceC14297e.c) value).f49617a : null;
        List<MediaEntity> list2 = list;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list2, 10));
        for (MediaEntity mediaEntity2 : list2) {
            if (mediaEntity != null) {
                mediaEntity2 = mediaEntity;
            }
            arrayList.add(mediaEntity2);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio3.RadioScheduleFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14276b implements InterfaceC25546Q {
        @Override // p984z0.InterfaceC25546Q
        public final void dispose() {
        }
    }
}
