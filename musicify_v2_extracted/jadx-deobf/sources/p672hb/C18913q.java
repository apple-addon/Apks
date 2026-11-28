package p672hb;

import ai.C8541r;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.songcredits2.viewmodel.InterfaceC15323a;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p032Ba.C0280C;
import p089E1.C0953M;
import p149Gj.C1715f;
import p151H0.C1852h;
import p151H0.C1853i;
import p195J3.C2444A;
import p212K.C3058w;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p292Nj.InterfaceC4052G;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5559T0;
import p377S.C5589f1;
import p377S.C5605l;
import p389Sb.C5852E1;
import p389Sb.C6045f1;
import p389Sb.C6157v;
import p418U.C6509L;
import p418U.C6512O;
import p418U.C6517c;
import p418U.InterfaceC6502E;
import p418U.InterfaceC6518d;
import p438V0.C6981a0;
import p568bc.C9927l;
import p693ib.C19135c;
import p693ib.InterfaceC19134b;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p888u1.C23396a;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: hb.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C18913q {

    /* JADX INFO: renamed from: hb.q$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.songcredits2.composables.SongCreditsScreenKt$SongCreditsScreen$1$1", m24904f = "SongCreditsScreen.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC3945q f60734a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC3945q interfaceC3945q, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f60734a = interfaceC3945q;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f60734a, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C13332c.m16938i(this.f60734a, null);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: hb.q$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC15323a f60735a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21222a<Unit> f60736b;

        public b(InterfaceC15323a interfaceC15323a, InterfaceC21222a<Unit> interfaceC21222a) {
            this.f60735a = interfaceC15323a;
            this.f60736b = interfaceC21222a;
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
                C18908l.m25129a(((InterfaceC15323a.c) this.f60735a).f51921a, this.f60736b, interfaceC25604n2, 0);
                C0953M.m1662c(C5589f1.m8195f(InterfaceC4280i.a.f14547a, 32), interfaceC25604n2);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: hb.q$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21222a<Unit> f60737a;

        public c(InterfaceC21222a<Unit> interfaceC21222a) {
            this.f60737a = interfaceC21222a;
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
                C18910n.m25130a(this.f60737a, interfaceC25604n2, 0);
                C0953M.m1662c(C5589f1.m8195f(InterfaceC4280i.a.f14547a, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36376h), interfaceC25604n2);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: hb.q$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19135c f60738a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ArrayList f60739b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21237p<InterfaceC19134b.c, Integer, Unit> f60740c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC21237p<InterfaceC19134b.c, Integer, Unit> f60741d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C3932d f60742e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f60743f;

        public d(C19135c c19135c, ArrayList arrayList, InterfaceC21237p interfaceC21237p, InterfaceC21237p interfaceC21237p2, C3932d c3932d, int i10) {
            this.f60738a = c19135c;
            this.f60739b = arrayList;
            this.f60740c = interfaceC21237p;
            this.f60741d = interfaceC21237p2;
            this.f60742e = c3932d;
            this.f60743f = i10;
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
                C19135c c19135c = this.f60738a;
                C18906j.m25127b(c19135c.f61329a, c19135c.f61330b, this.f60739b, this.f60740c, this.f60741d, interfaceC25604n2, 0);
                C0953M.m1662c(C5589f1.m8195f(InterfaceC4280i.a.f14547a, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36376h), interfaceC25604n2);
                C3932d c3932d = this.f60742e;
                if (c3932d != null) {
                    interfaceC25604n2.mo31810P(1907311261);
                    boolean zMo31797C = interfaceC25604n2.mo31797C(c19135c);
                    int i10 = this.f60743f;
                    boolean zMo31815e = zMo31797C | interfaceC25604n2.mo31815e(i10) | interfaceC25604n2.mo31797C(c3932d);
                    Object objMo31795A = interfaceC25604n2.mo31795A();
                    if (zMo31815e || objMo31795A == InterfaceC25604n.a.f87992a) {
                        objMo31795A = new C18914r(c19135c, i10, c3932d, null);
                        interfaceC25604n2.mo31830t(objMo31795A);
                    }
                    interfaceC25604n2.mo31804J();
                    C25555V.m31754g(c19135c.f61329a, (InterfaceC21237p) objMo31795A, interfaceC25604n2);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: hb.q$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21222a<Unit> f60744a;

        public e(InterfaceC21222a<Unit> interfaceC21222a) {
            this.f60744a = interfaceC21222a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C0280C.f970a.m527a(null, this.f60744a, null, null, interfaceC25604n2, 24576, 13);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: hb.q$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f {
    }

    /* JADX INFO: renamed from: a */
    public static final void m25131a(final InterfaceC15323a uiState, final InterfaceC21222a<Unit> onLyricsClicked, final InterfaceC21237p<? super InterfaceC19134b.c, ? super Integer, Unit> onCreditArtistClicked, final InterfaceC21237p<? super InterfaceC19134b.c, ? super Integer, Unit> onCreditArtistLongClicked, final InterfaceC21222a<Unit> onPlayButtonClicked, final InterfaceC21222a<Unit> onClickOptionOverflow, InterfaceC25604n interfaceC25604n, final int i10) {
        C19981l.m26525g(uiState, "uiState");
        C19981l.m26525g(onLyricsClicked, "onLyricsClicked");
        C19981l.m26525g(onCreditArtistClicked, "onCreditArtistClicked");
        C19981l.m26525g(onCreditArtistLongClicked, "onCreditArtistLongClicked");
        C19981l.m26525g(onPlayButtonClicked, "onPlayButtonClicked");
        C19981l.m26525g(onClickOptionOverflow, "onClickOptionOverflow");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1417928854);
        int i11 = i10 | (c25613qMo31819i.mo31809O(uiState) ? 4 : 2) | (c25613qMo31819i.mo31797C(onLyricsClicked) ? 32 : 16) | (c25613qMo31819i.mo31797C(onCreditArtistClicked) ? 256 : 128) | (c25613qMo31819i.mo31797C(onCreditArtistLongClicked) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(onPlayButtonClicked) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31797C(onClickOptionOverflow) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if ((74899 & i11) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC3945q interfaceC3945q = (InterfaceC3945q) c25613qMo31819i.mo31835y(C5068n.f17230i);
            final C3932d f27290a = interfaceC3945q.getF27290a();
            Unit unit = Unit.f64582a;
            c25613qMo31819i.mo31810P(769987793);
            boolean zMo31797C = c25613qMo31819i.mo31797C(interfaceC3945q);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new a(interfaceC3945q, null);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A, c25613qMo31819i);
            c25613qMo31819i.mo31810P(769990354);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                Method enclosingMethod = f.class.getEnclosingMethod();
                objMo31795A2 = enclosingMethod != null ? enclosingMethod.getName() : null;
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            if (uiState instanceof InterfaceC15323a.b) {
                c25613qMo31819i.mo31810P(-1899975359);
                C5852E1.m8325a(null, c25613qMo31819i, 0, 1);
                c25613qMo31819i.m31917Y(false);
            } else if (uiState instanceof InterfaceC15323a.a) {
                c25613qMo31819i.mo31810P(-1899886482);
                C6045f1.m8398d(((InterfaceC15323a.a) uiState).f51919a, null, c25613qMo31819i, 0, 2);
                c25613qMo31819i.m31917Y(false);
            } else {
                if (!(uiState instanceof InterfaceC15323a.c)) {
                    throw C2444A.m3845a(769996228, c25613qMo31819i, false);
                }
                c25613qMo31819i.mo31810P(-1899645085);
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
                InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(C3058w.m4886b(C1715f.m2925k(aVar, c20704wM2927m, 0.0f, 6), C23396a.m29690a(c25613qMo31819i, R.color.credits_page_background_color), C6981a0.f23513a), "song_credits_lazy_column", c25613qMo31819i);
                C6157v.f20766a.getClass();
                C5559T0 c5559t0M8445e = C6157v.m8445e(false, 0.0f, c25613qMo31819i, C13449BR.showDescription, 3);
                C25519E1 c25519e1 = C5068n.f17224c;
                C5559T0 c5559t0M19299e = ExtensionsKt.m19299e(c5559t0M8445e, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b, 0.0f, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b, 0.0f, c25613qMo31819i, 10);
                c25613qMo31819i.mo31810P(-577850390);
                boolean zMo31797C2 = ((57344 & i11) == 16384) | ((i11 & 14) == 4) | ((i11 & 112) == 32) | ((i11 & 896) == 256) | ((i11 & 7168) == 2048) | c25613qMo31819i.mo31797C(f27290a);
                Object objMo31795A3 = c25613qMo31819i.mo31795A();
                if (zMo31797C2 || objMo31795A3 == c26305a) {
                    InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: hb.o
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            InterfaceC6502E LazyColumn = (InterfaceC6502E) obj;
                            C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                            InterfaceC21222a interfaceC21222a = onPlayButtonClicked;
                            InterfaceC15323a interfaceC15323a = uiState;
                            InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(985681243, new C18913q.b(interfaceC15323a, interfaceC21222a), true), 3);
                            InterfaceC15323a.c cVar = (InterfaceC15323a.c) interfaceC15323a;
                            if (cVar.f51922b) {
                                InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(-940526368, new C18913q.c(onLyricsClicked), true), 3);
                            }
                            int i12 = 0;
                            for (Object obj2 : cVar.f51923c) {
                                int i13 = i12 + 1;
                                if (i12 < 0) {
                                    C10076o.m14396z();
                                    throw null;
                                }
                                C19135c c19135c = (C19135c) obj2;
                                ArrayList arrayList = c19135c.f61331c;
                                if (arrayList != null && !arrayList.isEmpty()) {
                                    InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(-2101992611, new C18913q.d(c19135c, arrayList, onCreditArtistClicked, onCreditArtistLongClicked, f27290a, i12), true), 3);
                                }
                                i12 = i13;
                            }
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(interfaceC21233l);
                    objMo31795A3 = interfaceC21233l;
                }
                c25613qMo31819i.m31917Y(r20);
                C6517c.m8768a(interfaceC4280iM19296b, c6509lM8762a, c5559t0M19299e, null, null, null, false, null, (InterfaceC21233l) objMo31795A3, c25613qMo31819i, 0, 504);
                c25613qMo31819i = c25613qMo31819i;
                C25520F.m31681a(C5068n.f17223b.mo31680b(c20704wM2927m), C1853i.m3073c(-573007024, true, new e(onClickOptionOverflow), c25613qMo31819i), c25613qMo31819i, 56);
                c25613qMo31819i.m31917Y(true);
                c25613qMo31819i.m31917Y(false);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(onLyricsClicked, onCreditArtistClicked, onCreditArtistLongClicked, onPlayButtonClicked, onClickOptionOverflow, i10) { // from class: hb.p

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21222a f60729b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21237p f60730c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21237p f60731d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC21222a f60732e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ InterfaceC21222a f60733f;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21222a interfaceC21222a = this.f60732e;
                    InterfaceC21222a interfaceC21222a2 = this.f60733f;
                    C18913q.m25131a(this.f60728a, this.f60729b, this.f60730c, this.f60731d, interfaceC21222a, interfaceC21222a2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
