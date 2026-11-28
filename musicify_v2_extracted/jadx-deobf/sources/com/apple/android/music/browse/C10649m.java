package com.apple.android.music.browse;

import ai.C8541r;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.R;
import com.apple.android.music.model.Link;
import com.apple.android.music.p586ui.modal.C15375H;
import com.apple.android.music.p586ui.modal.C15475x0;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p012Ac.C0114a;
import p032Ba.C0283F;
import p048C4.C0558f;
import p151H0.C1852h;
import p170I.C2044B0;
import p214K1.C3076h;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5589f1;
import p377S.C5634u1;
import p388Sa.C5804i;
import p418U.InterfaceC6502E;
import p438V0.C7017y;
import p568bc.C9916a;
import p568bc.C9922g;
import p568bc.C9927l;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p865s3.AbstractC23015a;
import p876t3.C23264a;
import p876t3.C23265b;
import p920w0.C23958N2;
import p920w0.C23995S5;
import p920w0.C24154n4;
import p984z0.C25512C0;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.browse.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10649m {

    /* JADX INFO: renamed from: a */
    public static final C10649m f39549a = new C10649m();

    /* JADX INFO: renamed from: b */
    public static final C25512C0 f39550b = C0558f.m1093h(Boolean.FALSE);

    /* JADX INFO: renamed from: com.apple.android.music.browse.m$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.browse.TopChartsAppBarInitializer$ChartGenreBottomSheetContextMenu$dismissBottomSheet$1$1$1", m24904f = "TopChartsAppBarInitializer.kt", m24905l = {95}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f39551a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C24154n4 f39552b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C24154n4 c24154n4, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f39552b = c24154n4;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f39552b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f39551a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f39551a = 1;
                if (this.f39552b.m30409c(this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m15254a(final InterfaceC21233l<? super Link, Unit> interfaceC21233l, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613q;
        C25550S0 c25550s0M31919a0;
        int i11 = 4;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1996113913);
        int i12 = (c25613qMo31819i.mo31797C(interfaceC21233l) ? 4 : 2) | i10;
        if ((i12 & 19) != 18 || !c25613qMo31819i.mo31820j()) {
            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            final TopChartViewModel topChartViewModel = (TopChartViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(TopChartViewModel.class), interfaceC9169g0M29555a, interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i);
            C24154n4 c24154n4M30308f = C23958N2.m30308f(false, c25613qMo31819i, 0, 3);
            if (((Boolean) f39550b.getValue()).booleanValue()) {
                Object objMo31795A = c25613qMo31819i.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (objMo31795A == c26305a) {
                    C25549S c25549s = C25555V.f87862a;
                    objMo31795A = C2044B0.m3392f(c25613qMo31819i.mo31826p(), c25613qMo31819i);
                }
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) objMo31795A;
                c25613qMo31819i.mo31810P(-1805951975);
                Object objMo31795A2 = c25613qMo31819i.mo31795A();
                if (objMo31795A2 == c26305a) {
                    objMo31795A2 = new C0283F(interfaceC4052G, i11, c24154n4M30308f);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                final InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A2;
                c25613qMo31819i.m31917Y(false);
                C5559T0 c5559t0M8143a = C5550O0.m8143a(((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36370b, 2);
                float f10 = C10637a.f39527a;
                long j10 = C7017y.f23611h;
                c25613qMo31819i.mo31810P(-1805912373);
                Object objMo31795A3 = c25613qMo31819i.mo31795A();
                if (objMo31795A3 == c26305a) {
                    objMo31795A3 = new C5804i(2);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A3;
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(-1805926330);
                boolean zMo31797C = ((i12 & 14) == 4) | c25613qMo31819i.mo31797C(topChartViewModel);
                Object objMo31795A4 = c25613qMo31819i.mo31795A();
                if (zMo31797C || objMo31795A4 == c26305a) {
                    objMo31795A4 = new InterfaceC21233l() { // from class: com.apple.android.music.browse.j
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            InterfaceC6502E LazyColumnBottomSheet = (InterfaceC6502E) obj;
                            C19981l.m26525g(LazyColumnBottomSheet, "$this$LazyColumnBottomSheet");
                            TopChartViewModel topChartViewModel2 = topChartViewModel;
                            List<Link> chartGenreList = topChartViewModel2.getChartGenreList();
                            C19981l.m26524f(chartGenreList, "getChartGenreList(...)");
                            Link selectedChartGenre = topChartViewModel2.getSelectedChartGenre();
                            C19981l.m26524f(selectedChartGenre, "getSelectedChartGenre(...)");
                            InterfaceC6502E.m8743d(LazyColumnBottomSheet, chartGenreList.size(), new C0114a(chartGenreList, 3), new C1852h(-1973618397, new C10650n(chartGenreList, new C5634u1(interfaceC21233l, 1, interfaceC21222a), selectedChartGenre), true), 4);
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A4);
                }
                c25613qMo31819i.m31917Y(false);
                c25613q = c25613qMo31819i;
                C15475x0.m19265a(null, c5559t0M8143a, f10, j10, 0L, 0.0f, c24154n4M30308f, interfaceC21222a2, null, (InterfaceC21233l) objMo31795A4, C10638b.f39529b, c25613q, 12586368, C13449BR.notes);
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new C10647k(this, interfaceC21233l, i10, 0);
            }
        }
        c25613qMo31819i.mo31803I();
        c25613q = c25613qMo31819i;
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C10647k(this, interfaceC21233l, i10, 0);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m15255b(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1497185603);
        if ((i10 & 1) == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            c25613q = c25613qMo31819i;
            C23995S5.m30325b(C4303q.m6520s(c25613qMo31819i, R.string.genres), C5550O0.m8150h(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), 0.0f, C15375H.f52053a, 1), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36256j.m24823d(c25613qMo31819i), c25613q, 48, 0, 130040);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C10645i(this, i10);
        }
    }
}
