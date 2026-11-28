package com.apple.android.music.newtab;

import ai.C8541r;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.newtab.C13435e;
import com.apple.android.music.newtab.InterfaceC13436f;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p032Ba.C0280C;
import p047C3.C0532k;
import p149Gj.C1715f;
import p151H0.C1852h;
import p151H0.C1853i;
import p195J3.C2444A;
import p292Nj.InterfaceC4052G;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p368Rb.C5054I;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5589f1;
import p377S.C5605l;
import p389Sb.C5852E1;
import p389Sb.C5958T3;
import p389Sb.C6040e4;
import p389Sb.C6045f1;
import p389Sb.C6048f4;
import p389Sb.C6157v;
import p418U.C6509L;
import p418U.C6512O;
import p418U.C6517c;
import p418U.InterfaceC6502E;
import p418U.InterfaceC6518d;
import p529Zb.InterfaceC8260g;
import p568bc.C9927l;
import p712ja.C19418a1;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p824q3.C21844b;
import p920w0.C24132k6;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.newtab.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13435e {

    /* JADX INFO: renamed from: com.apple.android.music.newtab.e$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.newtab.NewTabScreenKt$NewTabScreen$1$1$1", m24904f = "NewTabScreen.kt", m24905l = {94}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f46916a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4864g<Unit> f46917b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C6509L f46918c;

        /* JADX INFO: renamed from: com.apple.android.music.newtab.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26174a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C6509L f46919a;

            public C26174a(C6509L c6509l) {
                this.f46919a = c6509l;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                Object objM8755f = C6509L.m8755f(this.f46919a, 0, continuation);
                return objM8755f == EnumC18475a.COROUTINE_SUSPENDED ? objM8755f : Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC4864g<Unit> interfaceC4864g, C6509L c6509l, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f46917b = interfaceC4864g;
            this.f46918c = c6509l;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f46917b, this.f46918c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f46916a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C26174a c26174a = new C26174a(this.f46918c);
                this.f46916a = 1;
                if (this.f46917b.collect(c26174a, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.newtab.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21222a<Unit> f46920a;

        public b(InterfaceC21222a<Unit> interfaceC21222a) {
            this.f46920a = interfaceC21222a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            String strM1026b;
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                interfaceC25604n2.mo31810P(74679539);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (objMo31795A == c26305a) {
                    C19418a1.f62237a.getClass();
                    objMo31795A = C19418a1.m25769j().m25678c(C19418a1.f62257u, Boolean.TRUE);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                InterfaceC25623t0 interfaceC25623t0M28509b = C21844b.m28509b((InterfaceC4864g) objMo31795A, Boolean.TRUE, interfaceC25604n2, 48);
                interfaceC25604n2.mo31810P(74686134);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (objMo31795A2 == c26305a) {
                    C19418a1.f62237a.getClass();
                    objMo31795A2 = C19418a1.m25769j().m25678c(C19418a1.f62254r, "");
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                interfaceC25604n2.mo31804J();
                InterfaceC25623t0 interfaceC25623t0M28509b2 = C21844b.m28509b((InterfaceC4864g) objMo31795A2, "", interfaceC25604n2, 48);
                if (((Boolean) interfaceC25623t0M28509b.getValue()).booleanValue()) {
                    strM1026b = C0532k.m1026b(interfaceC25604n2, -1979295938, R.string.default_welcome_button, interfaceC25604n2);
                } else {
                    interfaceC25604n2.mo31810P(-1979456456);
                    strM1026b = (String) interfaceC25623t0M28509b2.getValue();
                    if (strM1026b.length() == 0) {
                        strM1026b = C4303q.m6520s(interfaceC25604n2, R.string.default_welcome_button_notrial);
                    }
                    interfaceC25604n2.mo31804J();
                }
                String str = strM1026b;
                float f10 = C6048f4.f20414a;
                float f11 = C5054I.m7345a(interfaceC25604n2) ? C24132k6.f81136a : 0;
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                C25519E1 c25519e1 = C5068n.f17224c;
                C6040e4.m8394a(C5589f1.m8194e(C5550O0.m8151i(aVar, ((C9927l) interfaceC25604n2.mo31835y(c25519e1)).f36370b, f11 + f10, ((C9927l) interfaceC25604n2.mo31835y(c25519e1)).f36370b, f10), 1.0f), str, null, this.f46920a, interfaceC25604n2, 0, 4);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.newtab.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C20704w f46921a;

        public c(C20704w c20704w) {
            this.f46921a = c20704w;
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
                C5958T3.m8364a(C5550O0.m8150h(InterfaceC4280i.a.f14547a, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 2), C4303q.m6520s(interfaceC25604n2, R.string.new_tab_name), false, true, this.f46921a, interfaceC25604n2, 3456, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.newtab.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f46922a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C6509L f46923b;

        public d(C6509L c6509l, boolean z10) {
            this.f46922a = z10;
            this.f46923b = c6509l;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else if (this.f46922a) {
                interfaceC25604n2.mo31810P(-81289496);
                C0280C.f970a.m535i(null, interfaceC25604n2, 48, 1);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(-81208183);
                C0280C.f970a.m536j(this.f46923b, interfaceC25604n2, 48);
                interfaceC25604n2.mo31804J();
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0232  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m16998a(final InterfaceC13436f newTabUiState, final InterfaceC21237p<? super MediaEntity, ? super Boolean, Unit> onHeaderClicked, final InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> onLockupClicked, final InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> onLockupLongClicked, final InterfaceC21222a<Unit> onUpSellButtonClick, final InterfaceC21222a<Unit> onRetryButtonClicked, final InterfaceC8260g mixedContentLockupFactory, InterfaceC25604n interfaceC25604n, final int i10) {
        final C20704w c20704w;
        C25613q c25613q;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(newTabUiState, "newTabUiState");
        C19981l.m26525g(onHeaderClicked, "onHeaderClicked");
        C19981l.m26525g(onLockupClicked, "onLockupClicked");
        C19981l.m26525g(onLockupLongClicked, "onLockupLongClicked");
        C19981l.m26525g(onUpSellButtonClick, "onUpSellButtonClick");
        C19981l.m26525g(onRetryButtonClicked, "onRetryButtonClicked");
        C19981l.m26525g(mixedContentLockupFactory, "mixedContentLockupFactory");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(760554845);
        int i11 = i10 | (c25613qMo31819i.mo31809O(newTabUiState) ? 4 : 2) | (c25613qMo31819i.mo31797C(onHeaderClicked) ? 32 : 16) | (c25613qMo31819i.mo31797C(onLockupClicked) ? 256 : 128) | (c25613qMo31819i.mo31797C(onLockupLongClicked) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(onUpSellButtonClick) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31797C(onRetryButtonClicked) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31809O(mixedContentLockupFactory) ? 1048576 : 524288);
        if ((599187 & i11) == 599186 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            if (!(newTabUiState instanceof InterfaceC13436f.b)) {
                if (newTabUiState instanceof InterfaceC13436f.a) {
                    c25613qMo31819i.mo31810P(16629386);
                    C6045f1.m8398d(((InterfaceC13436f.a) newTabUiState).f46924a, onRetryButtonClicked, c25613qMo31819i, (i11 >> 12) & 112, 0);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    if (!(newTabUiState instanceof InterfaceC13436f.c)) {
                        throw C2444A.m3845a(277631353, c25613qMo31819i, false);
                    }
                    c25613qMo31819i.mo31810P(16971595);
                    final boolean zM7345a = C5054I.m7345a(c25613qMo31819i);
                    InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                    InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                    int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, c25613qMo31819i);
                    InterfaceC21000g.f68439I.getClass();
                    C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar2);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                    C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                    C6509L c6509lM8762a = C6512O.m8762a(0, c25613qMo31819i, 3);
                    C20704w c20704wM2927m = C1715f.m2927m(c25613qMo31819i);
                    final InterfaceC8260g interfaceC8260g = (InterfaceC8260g) c25613qMo31819i.mo31835y(C5068n.f17229h);
                    InterfaceC4864g interfaceC4864g = (InterfaceC4864g) c25613qMo31819i.mo31835y(C5068n.f17234m);
                    Unit unit = Unit.f64582a;
                    c25613qMo31819i.mo31810P(1476142973);
                    boolean zMo31797C = c25613qMo31819i.mo31797C(interfaceC4864g) | c25613qMo31819i.mo31809O(c6509lM8762a);
                    Object objMo31795A = c25613qMo31819i.mo31795A();
                    InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                    if (zMo31797C || objMo31795A == c26305a) {
                        objMo31795A = new a(interfaceC4864g, c6509lM8762a, null);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A, c25613qMo31819i);
                    InterfaceC4280i interfaceC4280iM2925k = C1715f.m2925k(aVar, c20704wM2927m, 0.0f, 6);
                    C6157v.f20766a.getClass();
                    C5559T0 c5559t0M8445e = C6157v.m8445e(false, 0.0f, c25613qMo31819i, C13449BR.showMoreOptionsButton, 2);
                    c25613qMo31819i.mo31810P(1476160033);
                    boolean zMo31813c = ((i11 & 3670016) == 1048576) | ((i11 & 14) == 4) | ((57344 & i11) == 16384) | c25613qMo31819i.mo31813c(zM7345a) | c25613qMo31819i.mo31809O(c20704wM2927m) | ((i11 & 112) == 32) | ((i11 & 896) == 256) | ((i11 & 7168) == 2048) | c25613qMo31819i.mo31797C(interfaceC8260g);
                    Object objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (zMo31813c || objMo31795A2 == c26305a) {
                        c20704w = c20704wM2927m;
                        InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: O9.g
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj) {
                                InterfaceC6502E LazyColumn = (InterfaceC6502E) obj;
                                C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                                InterfaceC13436f.c cVar = (InterfaceC13436f.c) newTabUiState;
                                if (!cVar.f46926a) {
                                    InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(1553458087, new C13435e.b(onUpSellButtonClick), true), 3);
                                }
                                if (!zM7345a) {
                                    InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(937810576, new C13435e.c(c20704w), true), 3);
                                } else if (cVar.f46926a) {
                                    InterfaceC6502E.m8744f(LazyColumn, null, C4409a.f14987a, 3);
                                }
                                List<MediaEntity> list = cVar.f46927b;
                                InterfaceC6502E.m8743d(LazyColumn, list.size(), null, new C1852h(2065738873, new C4423o(list, onHeaderClicked, mixedContentLockupFactory, interfaceC8260g, onLockupClicked, onLockupLongClicked), true), 6);
                                return Unit.f64582a;
                            }
                        };
                        c25613qMo31819i.mo31830t(interfaceC21233l);
                        objMo31795A2 = interfaceC21233l;
                    } else {
                        c20704w = c20704wM2927m;
                    }
                    c25613qMo31819i.m31917Y(false);
                    C6517c.m8768a(interfaceC4280iM2925k, c6509lM8762a, c5559t0M8445e, null, null, null, false, null, (InterfaceC21233l) objMo31795A2, c25613qMo31819i, 0, 504);
                    c25613q = c25613qMo31819i;
                    C25520F.m31681a(C5068n.f17223b.mo31680b(c20704w), C1853i.m3073c(-1807402473, true, new d(c6509lM8762a, zM7345a), c25613q), c25613q, 56);
                    c25613q.m31917Y(true);
                    c25613q.m31917Y(false);
                }
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p(onHeaderClicked, onLockupClicked, onLockupLongClicked, onUpSellButtonClick, onRetryButtonClicked, mixedContentLockupFactory, i10) { // from class: O9.h

                        /* JADX INFO: renamed from: b */
                        public final /* synthetic */ InterfaceC21237p f15031b;

                        /* JADX INFO: renamed from: c */
                        public final /* synthetic */ InterfaceC21238q f15032c;

                        /* JADX INFO: renamed from: d */
                        public final /* synthetic */ InterfaceC21238q f15033d;

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ InterfaceC21222a f15034e;

                        /* JADX INFO: renamed from: f */
                        public final /* synthetic */ InterfaceC21222a f15035f;

                        /* JADX INFO: renamed from: g */
                        public final /* synthetic */ InterfaceC8260g f15036g;

                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(1);
                            InterfaceC21222a interfaceC21222a = this.f15035f;
                            InterfaceC8260g interfaceC8260g2 = this.f15036g;
                            C13435e.m16998a(this.f15030a, this.f15031b, this.f15032c, this.f15033d, this.f15034e, interfaceC21222a, interfaceC8260g2, (InterfaceC25604n) obj, iM16738m);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            c25613qMo31819i.mo31810P(16542369);
            C5852E1.m8325a(null, c25613qMo31819i, 0, 1);
            c25613qMo31819i.m31917Y(false);
        }
        c25613q = c25613qMo31819i;
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(onHeaderClicked, onLockupClicked, onLockupLongClicked, onUpSellButtonClick, onRetryButtonClicked, mixedContentLockupFactory, i10) { // from class: O9.h

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21237p f15031b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21238q f15032c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21238q f15033d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC21222a f15034e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ InterfaceC21222a f15035f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ InterfaceC8260g f15036g;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21222a interfaceC21222a = this.f15035f;
                    InterfaceC8260g interfaceC8260g2 = this.f15036g;
                    C13435e.m16998a(this.f15030a, this.f15031b, this.f15032c, this.f15033d, this.f15034e, interfaceC21222a, interfaceC8260g2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
