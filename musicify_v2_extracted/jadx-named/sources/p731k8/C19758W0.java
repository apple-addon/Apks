package p731k8;

import ai.C8541r;
import android.view.View;
import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.R;
import com.apple.android.music.collection2.fragment.C11195e;
import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;
import com.apple.android.music.concerts.InterfaceC12279z;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15556f0;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0290M;
import p032Ba.C0291N;
import p048C4.C0558f;
import p089E1.C0953M;
import p134G4.C1521c;
import p150H.C1771S;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2044B0;
import p195J3.C2533x;
import p212K.C2949E;
import p282N8.InterfaceC3945q;
import p292Nj.InterfaceC4052G;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p355Qj.C4877m0;
import p355Qj.InterfaceC4866h;
import p368Rb.C5068n;
import p377S.C5533H;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5585e0;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5632u;
import p377S.C5634u1;
import p377S.C5640w1;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5646y1;
import p377S.C5647z;
import p377S.C5648z0;
import p377S.InterfaceC5635v;
import p389Sb.C5833B3;
import p397T.C6218a;
import p398T0.InterfaceC6251o;
import p408Ta.C6417k;
import p418U.C6509L;
import p418U.C6512O;
import p437V.C6905F;
import p438V0.C7017y;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9927l;
import p683i1.C19051M;
import p710j8.C19329C;
import p710j8.C19340c;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21471o0;
import p869s7.C23105m;
import p920w0.C23877B5;
import p920w0.C24173q0;
import p920w0.C24206u5;
import p920w0.C24237z1;
import p963y0.C25260p;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: k8.W0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19758W0 {

    /* JADX INFO: renamed from: k8.W0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.composables.ConcertHubLocationContentKt$ConcertHubLocationContent$1$1", m24904f = "ConcertHubLocationContent.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f63841a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC6251o f63842b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z10, InterfaceC6251o interfaceC6251o, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f63841a = z10;
            this.f63842b = interfaceC6251o;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f63841a, this.f63842b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            if (!this.f63841a) {
                this.f63842b.mo8556x(false);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: k8.W0$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.composables.ConcertHubLocationContentKt$ConcertHubLocationContent$2$1", m24904f = "ConcertHubLocationContent.kt", m24905l = {95}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f63843a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C6509L f63844b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC6251o f63845c;

        /* JADX INFO: renamed from: k8.W0$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC6251o f63846a;

            public a(InterfaceC6251o interfaceC6251o) {
                this.f63846a = interfaceC6251o;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                if (((Boolean) obj).booleanValue()) {
                    this.f63846a.mo8556x(false);
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C6509L c6509l, InterfaceC6251o interfaceC6251o, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f63844b = c6509l;
            this.f63845c = interfaceC6251o;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f63844b, this.f63845c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f63843a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4877m0 c4877m0M1097l = C0558f.m1097l(new C0290M(this.f63844b, 8));
                a aVar = new a(this.f63845c);
                this.f63843a = 1;
                if (c4877m0M1097l.collect(aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: k8.W0$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.composables.ConcertHubLocationContentKt$ConcertHubLocationContent$3$1", m24904f = "ConcertHubLocationContent.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f63847a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC3945q f63848b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z10, InterfaceC3945q interfaceC3945q, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f63847a = z10;
            this.f63848b = interfaceC3945q;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f63847a, this.f63848b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            if (this.f63847a) {
                C13332c.m16937h(this.f63848b, ClickEvent.ClickTargetType.searchBar, ClickEvent.ClickActionType.SEARCH, "searchLocations", null, null, null, null, null, null, 1008);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: k8.W0$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.composables.ConcertHubLocationContentKt$ConcertHubLocationContent$4$1$1", m24904f = "ConcertHubLocationContent.kt", m24905l = {C13449BR.hasVariation}, m24906m = "invokeSuspend")
    public static final class d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f63849a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C6509L f63850b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC25623t0<Boolean> f63851c;

        /* JADX INFO: renamed from: k8.W0$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C6509L f63852a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC25623t0<Boolean> f63853b;

            public a(C6509L c6509l, InterfaceC25623t0<Boolean> interfaceC25623t0) {
                this.f63852a = c6509l;
                this.f63853b = interfaceC25623t0;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                if (!((Boolean) obj).booleanValue()) {
                    C6509L c6509l = this.f63852a;
                    this.f63853b.setValue(Boolean.valueOf(c6509l.m8757h() > 0 || c6509l.m8758i() > 0));
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C6509L c6509l, InterfaceC25623t0<Boolean> interfaceC25623t0, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f63850b = c6509l;
            this.f63851c = interfaceC25623t0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f63850b, this.f63851c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f63849a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C6509L c6509l = this.f63850b;
                C4877m0 c4877m0M1097l = C0558f.m1097l(new C0291N(c6509l, 7));
                a aVar = new a(c6509l, this.f63851c);
                this.f63849a = 1;
                if (c4877m0M1097l.collect(aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: k8.W0$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C1852h f63854a;

        public e(C1852h c1852h) {
            this.f63854a = c1852h;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC5635v BoxWithConstraints = interfaceC5635v;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                this.f63854a.invoke(new C4292f(BoxWithConstraints.mo8237e()), interfaceC25604n2, 48);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: k8.W0$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C1852h f63855a;

        public f(C1852h c1852h) {
            this.f63855a = c1852h;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC5635v BoxWithConstraints = interfaceC5635v;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                this.f63855a.invoke(new C4292f(BoxWithConstraints.mo8237e()), interfaceC25604n2, 48);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: k8.W0$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements InterfaceC21238q<C4292f, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C6509L f63856a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f63857b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC12279z f63858c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C19329C f63859d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C5833B3<C19329C> f63860e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C19329C f63861f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC21233l<C19329C, Unit> f63862g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ ConcertHubLocationPickerFragment.C12211c f63863h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ConcertHubLocationPickerFragment.C12212d f63864j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC3945q f63865k;

        public g(C6509L c6509l, String str, InterfaceC12279z interfaceC12279z, C19329C c19329c, C5833B3 c5833b3, C19329C c19329c2, InterfaceC21233l interfaceC21233l, ConcertHubLocationPickerFragment.C12211c c12211c, ConcertHubLocationPickerFragment.C12212d c12212d, InterfaceC3945q interfaceC3945q) {
            this.f63856a = c6509l;
            this.f63857b = str;
            this.f63858c = interfaceC12279z;
            this.f63859d = c19329c;
            this.f63860e = c5833b3;
            this.f63861f = c19329c2;
            this.f63862g = interfaceC21233l;
            this.f63863h = c12211c;
            this.f63864j = c12212d;
            this.f63865k = interfaceC3945q;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(C4292f c4292f, InterfaceC25604n interfaceC25604n, Integer num) {
            float f10 = c4292f.f14580a;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC25604n2.mo31814d(f10) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                ConcertHubLocationPickerFragment.C12212d c12212d = this.f63864j;
                C19752U0.m26288a(this.f63856a, this.f63857b, this.f63858c, this.f63859d, this.f63860e, this.f63861f, this.f63862g, this.f63863h, c12212d, f10, this.f63865k, interfaceC25604n2, (iIntValue << 27) & 1879048192);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: k8.W0$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f63866a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ConcertHubLocationPickerFragment.C12209a f63867b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC3945q f63868c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC6251o f63869d;

        public h(String str, ConcertHubLocationPickerFragment.C12209a c12209a, InterfaceC3945q interfaceC3945q, InterfaceC6251o interfaceC6251o) {
            this.f63866a = str;
            this.f63867b = c12209a;
            this.f63868c = interfaceC3945q;
            this.f63869d = interfaceC6251o;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                String str = this.f63866a;
                if (str == null) {
                    str = "";
                }
                interfaceC25604n2.mo31810P(-1905111680);
                InterfaceC3945q interfaceC3945q = this.f63868c;
                boolean zMo31797C = interfaceC25604n2.mo31797C(interfaceC3945q);
                InterfaceC6251o interfaceC6251o = this.f63869d;
                boolean zMo31797C2 = zMo31797C | interfaceC25604n2.mo31797C(interfaceC6251o);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C2 || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C5634u1(interfaceC3945q, 3, interfaceC6251o);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C19758W0.m26296b(str, this.f63867b, (InterfaceC21233l) objMo31795A, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m26295a(final C19340c locationPickerState, final boolean z10, final float f10, final InterfaceC21222a<Unit> onDismiss, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        boolean z11;
        C19981l.m26525g(locationPickerState, "locationPickerState");
        C19981l.m26525g(onDismiss, "onDismiss");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1353736959);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(locationPickerState) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z10) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31814d(f10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onDismiss) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC3945q interfaceC3945q = (InterfaceC3945q) c25613qMo31819i.mo31835y(C5068n.f17230i);
            C25519E1 c25519e1 = C21471o0.f69652i;
            InterfaceC6251o interfaceC6251o = (InterfaceC6251o) c25613qMo31819i.mo31835y(c25519e1);
            C6509L c6509lM8762a = C6512O.m8762a(0, c25613qMo31819i, 3);
            WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
            Boolean bool = (Boolean) C5640w1.a.m8242c(c25613qMo31819i).f19110c.f18965d.getValue();
            boolean zBooleanValue = bool.booleanValue();
            c25613qMo31819i.mo31810P(133064590);
            boolean zMo31813c = c25613qMo31819i.mo31813c(zBooleanValue) | c25613qMo31819i.mo31797C(interfaceC6251o);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31813c || objMo31795A == c26305a) {
                objMo31795A = new a(zBooleanValue, interfaceC6251o, null);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(bool, (InterfaceC21237p) objMo31795A, c25613qMo31819i);
            Unit unit = Unit.f64582a;
            c25613qMo31819i.mo31810P(133068396);
            boolean zMo31809O = c25613qMo31819i.mo31809O(c6509lM8762a) | c25613qMo31819i.mo31797C(interfaceC6251o);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A2 == c26305a) {
                objMo31795A2 = new b(c6509lM8762a, interfaceC6251o, null);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
            c25613qMo31819i.mo31810P(133075662);
            boolean zMo31813c2 = c25613qMo31819i.mo31813c(zBooleanValue) | c25613qMo31819i.mo31797C(interfaceC3945q);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31813c2 || objMo31795A3 == c26305a) {
                objMo31795A3 = new c(zBooleanValue, interfaceC3945q, null);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(bool, (InterfaceC21237p) objMo31795A3, c25613qMo31819i);
            c25613qMo31819i.mo31810P(133087268);
            ConcertHubLocationPickerFragment.C12210b c12210b = locationPickerState.f61860g;
            boolean zMo31809O2 = ((i11 & 7168) == 2048) | c25613qMo31819i.mo31809O(c12210b);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31809O2 || objMo31795A4 == c26305a) {
                objMo31795A4 = new C6905F(c12210b, 4, onDismiss);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            c25613qMo31819i.m31917Y(false);
            ConcertHubLocationPickerFragment.C12209a c12209a = locationPickerState.f61859f;
            String str = locationPickerState.f61857d;
            C1852h c1852hM3073c = C1853i.m3073c(2137006405, true, new h(str, c12209a, interfaceC3945q, interfaceC6251o), c25613qMo31819i);
            C1852h c1852hM3073c2 = C1853i.m3073c(1481801847, true, new g(c6509lM8762a, str, locationPickerState.f61858e, locationPickerState.f61855b, locationPickerState.f61856c, locationPickerState.f61854a, (InterfaceC21233l) objMo31795A4, locationPickerState.f61861h, locationPickerState.f61862i, interfaceC3945q), c25613qMo31819i);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(C5550O0.m8150h(ExtensionsKt.m19296b(aVar, "concert_hub_location_screen", c25613qMo31819i), ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 2), f10);
            C19981l.m26525g(interfaceC4280iM8195f, "<this>");
            c25613qMo31819i.mo31810P(1639865825);
            InterfaceC6251o interfaceC6251o2 = (InterfaceC6251o) c25613qMo31819i.mo31835y(c25519e1);
            c25613qMo31819i.mo31810P(-1538104014);
            boolean zMo31797C = c25613qMo31819i.mo31797C(interfaceC6251o2);
            Object objMo31795A5 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A5 == c26305a) {
                objMo31795A5 = new C15556f0(interfaceC6251o2);
                c25613qMo31819i.mo31830t(objMo31795A5);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM25265b = C19051M.m25265b(interfaceC4280iM8195f, interfaceC6251o2, (PointerInputEventHandler) objMo31795A5);
            c25613qMo31819i.m31917Y(false);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM25265b, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            float f11 = C19761X0.f63884d;
            C0953M.m1662c(C5589f1.m8195f(aVar, f11), c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1905065546);
            Object objMo31795A6 = c25613qMo31819i.mo31795A();
            if (objMo31795A6 == c26305a) {
                objMo31795A6 = C0558f.m1093h(Boolean.FALSE);
                c25613qMo31819i.mo31830t(objMo31795A6);
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A6;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1905063224);
            boolean zMo31809O3 = c25613qMo31819i.mo31809O(c6509lM8762a);
            Object objMo31795A7 = c25613qMo31819i.mo31795A();
            if (zMo31809O3 || objMo31795A7 == c26305a) {
                objMo31795A7 = new d(c6509lM8762a, interfaceC25623t0, null);
                c25613qMo31819i.mo31830t(objMo31795A7);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A7, c25613qMo31819i);
            C1771S.m3001f(!(!(str == null || str.length() == 0) || zBooleanValue || ((Boolean) interfaceC25623t0.getValue()).booleanValue()), new C5585e0(InterfaceC4274c.a.f14533n), C6417k.f21590a, C6417k.f21591b, null, C19817m.f64047a, c25613qMo31819i, 1600518, 16);
            c25613qMo31819i = c25613qMo31819i;
            C4276e c4276e = InterfaceC4274c.a.f14520a;
            if (z10) {
                c25613qMo31819i.mo31810P(1073785591);
                InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(aVar, 0.0f, 0.0f, 0.0f, f11, 7);
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
                int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8152j, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
                C2044B0.m3393g(6, c1852hM3073c, c25613qMo31819i, true);
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                C5632u.m8234a(C5550O0.m8152j(new C5642x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 0.0f, 0.0f, 0.0f, C19761X0.f63883c, 7), null, C1853i.m3073c(429863544, true, new e(c1852hM3073c2), c25613qMo31819i), c25613qMo31819i, 3072, 6);
                c25613qMo31819i.m31917Y(false);
                z11 = true;
            } else {
                c25613qMo31819i.mo31810P(1074227031);
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                C5632u.m8234a(new C5642x0(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), null, C1853i.m3073c(-1403066225, true, new f(c1852hM3073c2), c25613qMo31819i), c25613qMo31819i, 3072, 6);
                InterfaceC4280i interfaceC4280iM8249c = C5646y1.m8249c(aVar, new C5648z0(new C5533H(C5640w1.a.m8242c(c25613qMo31819i).f19110c, C5640w1.a.m8242c(c25613qMo31819i).f19112e), 32));
                InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(c4276e, false);
                int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM8249c, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode3, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613qMo31819i);
                z11 = true;
                C1521c.m2625e(6, c1852hM3073c, c25613qMo31819i, true, false);
            }
            c25613qMo31819i.m31917Y(z11);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: k8.V0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    float f12 = f10;
                    InterfaceC21222a interfaceC21222a = onDismiss;
                    C19758W0.m26295a(locationPickerState, z10, f12, interfaceC21222a, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m26296b(String str, ConcertHubLocationPickerFragment.C12209a c12209a, InterfaceC21233l interfaceC21233l, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(564366568);
        int i11 = i10 | (c25613qMo31819i.mo31809O(str) ? 4 : 2) | (c25613qMo31819i.mo31797C(c12209a) ? 32 : 16) | (c25613qMo31819i.mo31797C(interfaceC21233l) ? 256 : 128);
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), 0.0f, C19761X0.f63882b, 1);
            float f10 = C24237z1.f81851a;
            InterfaceC4280i interfaceC4280iM4782a = C2949E.m4782a(1, C24173q0.m30426e(C25260p.f86556a, c25613qMo31819i), interfaceC4280iM8150h, ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36228d);
            C25519E1 c25519e1 = C5068n.f17225d;
            long j10 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36161A;
            c25613qMo31819i.mo31810P(-922856394);
            C23877B5 c23877b5 = C23877B5.f79771a;
            long jM9469b = C7017y.m9469b(C7017y.f23608e, 0.2f);
            long j11 = C7017y.f23611h;
            C24206u5 c24206u5M30264d = C23877B5.m30264d(((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, C7017y.m9469b(j11, 0.4f), jM9469b, 0L, 0L, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, j11, j11, j11, 0L, 0L, 0L, 0L, 0L, 0L, 0L, c25613qMo31819i, 2147469004, 4095);
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.m31917Y(false);
            int i12 = i11 << 3;
            C23105m.m29398a(interfaceC4280iM4782a, str, c12209a, null, C19817m.f64048b, R.drawable.search_mag_icon, c24206u5M30264d, j10, 0, interfaceC21233l, c25613qMo31819i, (i12 & 896) | (i12 & 112) | 221184 | ((i11 << 21) & 1879048192), C13449BR.isUsedInSwipingLists);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C11195e(str, c12209a, interfaceC21233l, i10, 1);
        }
    }
}
