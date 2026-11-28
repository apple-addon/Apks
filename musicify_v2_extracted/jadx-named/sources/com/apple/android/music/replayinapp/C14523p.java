package com.apple.android.music.replayinapp;

import ai.C8541r;
import bi.C10076o;
import com.apple.android.music.collection.mediaapi.fragment.C10863O0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15535X0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p155H4.C1894b;
import p212K.C2980U;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5589f1;
import p418U.C6509L;
import p418U.C6512O;
import p418U.C6517c;
import p418U.InterfaceC6518d;
import p568bc.C9916a;
import p568bc.C9922g;
import p568bc.C9927l;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21239r;
import p920w0.C23995S5;
import p921w1.C24249H;
import p921w1.C24281v;
import p921w1.InterfaceC24253L;
import p930wa.C24636u0;
import p930wa.InterfaceC24556B0;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: com.apple.android.music.replayinapp.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14523p {

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.p$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayTabBarKt$ReplayTabBar$1$1", m24904f = "ReplayTabBar.kt", m24905l = {33}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49892a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C6509L f49893b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f49894c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C6509L c6509l, int i10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f49893b = c6509l;
            this.f49894c = i10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f49893b, this.f49894c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49892a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                float f10 = C24636u0.f84027a;
                int i11 = this.f49894c - 2;
                if (i11 < 0) {
                    i11 = 0;
                }
                this.f49892a = 1;
                if (C6509L.m8755f(this.f49893b, i11, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.p$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21233l<InterfaceC24253L, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC24556B0 f49895a;

        public b(InterfaceC24556B0 interfaceC24556B0) {
            this.f49895a = interfaceC24556B0;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(InterfaceC24253L interfaceC24253L) {
            InterfaceC24253L semantics = interfaceC24253L;
            C19981l.m26525g(semantics, "$this$semantics");
            C24249H.m30468h(this.f49895a.mo30651a(), semantics);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.p$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21233l<InterfaceC24556B0, Unit> f49896a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC24556B0 f49897b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC21233l<? super InterfaceC24556B0, Unit> interfaceC21233l, InterfaceC24556B0 interfaceC24556B0) {
            this.f49896a = interfaceC21233l;
            this.f49897b = interfaceC24556B0;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            this.f49896a.invoke(this.f49897b);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.p$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC21233l<Integer, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List f49898a;

        public d(List list) {
            this.f49898a = list;
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Integer num) {
            this.f49898a.get(num.intValue());
            return null;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.p$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements InterfaceC21239r<InterfaceC6518d, Integer, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List f49899a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC24556B0 f49900b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21233l f49901c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC14525r.c f49902d;

        public e(List list, InterfaceC24556B0 interfaceC24556B0, InterfaceC21233l interfaceC21233l, InterfaceC14525r.c cVar) {
            this.f49899a = list;
            this.f49900b = interfaceC24556B0;
            this.f49901c = interfaceC21233l;
            this.f49902d = cVar;
        }

        @Override // p803oi.InterfaceC21239r
        public final Unit invoke(InterfaceC6518d interfaceC6518d, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
            int i10;
            long j10;
            InterfaceC6518d interfaceC6518d2 = interfaceC6518d;
            int iIntValue = num.intValue();
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue2 = num2.intValue();
            if ((iIntValue2 & 6) == 0) {
                i10 = (interfaceC25604n2.mo31809O(interfaceC6518d2) ? 4 : 2) | iIntValue2;
            } else {
                i10 = iIntValue2;
            }
            if ((iIntValue2 & 48) == 0) {
                i10 |= interfaceC25604n2.mo31815e(iIntValue) ? 32 : 16;
            }
            if (interfaceC25604n2.mo31829s(i10 & 1, (i10 & C13449BR.forceLyricsButtonEnabled) != 146)) {
                InterfaceC24556B0 interfaceC24556B0 = (InterfaceC24556B0) this.f49899a.get(iIntValue);
                interfaceC25604n2.mo31810P(1671449997);
                boolean zM26521c = C19981l.m26521c(this.f49900b, interfaceC24556B0);
                String displayName = interfaceC24556B0.getDisplayName();
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                interfaceC25604n2.mo31810P(331016644);
                boolean zMo31797C = interfaceC25604n2.mo31797C(interfaceC24556B0);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (zMo31797C || objMo31795A == c26305a) {
                    objMo31795A = new b(interfaceC24556B0);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(aVar, false, (InterfaceC21233l) objMo31795A);
                interfaceC25604n2.mo31810P(331022123);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (objMo31795A2 == c26305a) {
                    objMo31795A2 = C1894b.m3197b(interfaceC25604n2);
                }
                InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objMo31795A2;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(331025542);
                InterfaceC21233l interfaceC21233l = this.f49901c;
                boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21233l) | interfaceC25604n2.mo31797C(interfaceC24556B0);
                Object objMo31795A3 = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A3 == c26305a) {
                    objMo31795A3 = new c(interfaceC21233l, interfaceC24556B0);
                    interfaceC25604n2.mo31830t(objMo31795A3);
                }
                interfaceC25604n2.mo31804J();
                InterfaceC4280i interfaceC4280iM4800b = C2980U.m4800b(interfaceC4280iM30493b, interfaceC4709k, null, false, null, (InterfaceC21222a) objMo31795A3, 28);
                C25665X c25665xM24823d = ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36260n.m24823d(interfaceC25604n2);
                if (zM26521c) {
                    interfaceC25604n2.mo31810P(1672059797);
                    j10 = ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z;
                    interfaceC25604n2.mo31804J();
                } else {
                    interfaceC25604n2.mo31810P(1672138444);
                    j10 = ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36161A;
                    interfaceC25604n2.mo31804J();
                }
                C23995S5.m30325b(displayName, interfaceC4280iM4800b, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, c25665xM24823d, interfaceC25604n2, 0, 24576, 114680);
                interfaceC25604n2.mo31810P(331039190);
                if (iIntValue < C10076o.m14389s(this.f49902d.f49905a)) {
                    C0953M.m1662c(C5589f1.m8208s(aVar, C24636u0.f84027a), interfaceC25604n2);
                }
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31803I();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m18818a(InterfaceC14525r.c tabBarUiState, InterfaceC24556B0 selectedTab, InterfaceC21233l<? super InterfaceC24556B0, Unit> onTabSelected, InterfaceC25604n interfaceC25604n, int i10) {
        C19981l.m26525g(tabBarUiState, "tabBarUiState");
        C19981l.m26525g(selectedTab, "selectedTab");
        C19981l.m26525g(onTabSelected, "onTabSelected");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1953485674);
        int i11 = (c25613qMo31819i.mo31797C(tabBarUiState) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(selectedTab) ? 32 : 16) | (c25613qMo31819i.mo31797C(onTabSelected) ? 256 : 128);
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            int iIndexOf = tabBarUiState.f49905a.indexOf(selectedTab);
            C6509L c6509lM8762a = C6512O.m8762a(iIndexOf, c25613qMo31819i, 2);
            String id2 = selectedTab.getId();
            c25613qMo31819i.mo31810P(99012580);
            boolean zMo31809O = c25613qMo31819i.mo31809O(c6509lM8762a) | c25613qMo31819i.mo31815e(iIndexOf);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = new a(c6509lM8762a, iIndexOf, null);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(id2, (InterfaceC21237p) objMo31795A, c25613qMo31819i);
            C5559T0 c5559t0M8143a = C5550O0.m8143a(((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36370b, 2);
            c25613qMo31819i.mo31810P(99022257);
            boolean zMo31797C = ((i11 & 112) == 32) | c25613qMo31819i.mo31797C(tabBarUiState) | ((i11 & 896) == 256);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                objMo31795A2 = new C10863O0(tabBarUiState, selectedTab, onTabSelected, 1);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C6517c.m8769b(null, c6509lM8762a, c5559t0M8143a, null, null, null, false, null, (InterfaceC21233l) objMo31795A2, c25613qMo31819i, 0, 505);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C15535X0(tabBarUiState, selectedTab, onTabSelected, i10);
        }
    }
}
