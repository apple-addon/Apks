package p032Ba;

import ai.C8541r;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.view.View;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.common.NavTabsViewModel;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import com.google.android.exoplayer2.C16311C;
import eightbitlab.com.blurview.BlurTarget;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import mh.C20689h;
import mh.C20704w;
import mh.C20705x;
import mh.C20707z;
import p025B3.C0236h;
import p047C3.C0514b;
import p048C4.C0558f;
import p067D1.C0767v;
import p089E1.C0953M;
import p118F9.C1364j;
import p150H.C1771S;
import p150H.C1824p0;
import p150H.InterfaceC1775U;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2075R0;
import p170I.C2084W;
import p170I.C2128m;
import p195J3.C2505j;
import p195J3.C2533x;
import p212K.C2949E;
import p212K.C2980U;
import p212K.C3018i1;
import p212K.C3037p;
import p212K.C3039p1;
import p212K.C3058w;
import p228Kf.C3300f;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p295O1.C4303q;
import p295O1.InterfaceC4289c;
import p335Q.InterfaceC4709k;
import p355Qj.C4877m0;
import p355Qj.InterfaceC4866h;
import p358R1.C4926e;
import p368Rb.C5054I;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p377S.C5632u;
import p377S.C5640w1;
import p377S.C5641x;
import p377S.C5646y1;
import p377S.C5647z;
import p377S.C5648z0;
import p377S.InterfaceC5555R0;
import p377S.InterfaceC5635v;
import p378S0.C5662l;
import p418U.C6509L;
import p437V.C6924Z;
import p438V0.AbstractC7014v;
import p438V0.C6966L;
import p438V0.C7017y;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p539a0.C8364g;
import p539a0.C8365h;
import p559b1.C9743d;
import p568bc.C9916a;
import p568bc.C9920e;
import p568bc.C9921f;
import p568bc.C9922g;
import p568bc.C9927l;
import p609e.ActivityC18198i;
import p628f.C18348g;
import p757m1.InterfaceC20458A;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21471o0;
import p841r0.C22898a;
import p865s3.AbstractC23015a;
import p876t3.C23264a;
import p876t3.C23265b;
import p888u1.C23401f;
import p920w0.C23882C3;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p920w0.C24132k6;
import p920w0.C24179r;
import p920w0.C24207v;
import p920w0.C24215w0;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25551T;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p985z1.C25661T;
import p985z1.C25662U;
import p985z1.C25665X;

/* JADX INFO: renamed from: Ba.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C0280C {

    /* JADX INFO: renamed from: a */
    public static final C0280C f970a = new C0280C();

    /* JADX INFO: renamed from: b */
    public static final float f971b = 16;

    /* JADX INFO: renamed from: c */
    public static final float f972c = 30;

    /* JADX INFO: renamed from: d */
    public static final float f973d = 48;

    /* JADX INFO: renamed from: Ba.C$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ NavTabsViewModel f974a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ List<d> f975b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21222a<Unit> f976c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC25623t0 f977d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C9743d f978e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC21222a<Unit> f979f;

        public a(NavTabsViewModel navTabsViewModel, List list, InterfaceC21222a interfaceC21222a, InterfaceC25623t0 interfaceC25623t0, C9743d c9743d, InterfaceC21222a interfaceC21222a2) {
            this.f974a = navTabsViewModel;
            this.f975b = list;
            this.f976c = interfaceC21222a;
            this.f977d = interfaceC25623t0;
            this.f978e = c9743d;
            this.f979f = interfaceC21222a2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                interfaceC25604n2.mo31810P(652632224);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (objMo31795A == c26305a) {
                    objMo31795A = C0558f.m1093h(Boolean.FALSE);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
                interfaceC25604n2.mo31804J();
                InterfaceC20458A topNavTabsCoordinates = this.f974a.getTopNavTabsCoordinates();
                boolean zBooleanValue = ((Boolean) interfaceC25623t0.getValue()).booleanValue();
                interfaceC25604n2.mo31810P(652644046);
                boolean zMo31813c = interfaceC25604n2.mo31813c(zBooleanValue) | interfaceC25604n2.mo31809O(this.f975b) | interfaceC25604n2.mo31809O(this.f976c) | interfaceC25604n2.mo31809O(topNavTabsCoordinates);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                InterfaceC25623t0 interfaceC25623t1 = this.f977d;
                if (zMo31813c || objMo31795A2 == c26305a) {
                    boolean zBooleanValue2 = ((Boolean) interfaceC25623t0.getValue()).booleanValue();
                    List<d> list = this.f975b;
                    InterfaceC21222a<Unit> interfaceC21222a = this.f976c;
                    objMo31795A2 = !zBooleanValue2 ? new C1852h(-908455304, new C0339y(list, interfaceC21222a, interfaceC25623t1, topNavTabsCoordinates, interfaceC25623t0), true) : new C1852h(1608907457, new C0279B(list, interfaceC21222a, interfaceC25623t1), true);
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                interfaceC25604n2.mo31804J();
                float f10 = C24132k6.f81136a;
                C24207v.m30440b(C0298V.f1035d, null, C1853i.m3073c(-1350852881, true, new C0337w(this.f978e, this.f979f, interfaceC25623t1), interfaceC25604n2), (InterfaceC21238q) objMo31795A2, 0.0f, null, C24132k6.m30388a(C7017y.f23611h, interfaceC25604n2), interfaceC25604n2, C13449BR.showMoreOptionsButton, C13449BR.highlighted);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Ba.C$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f980a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C25665X f981b;

        public b(String str, C25665X c25665x) {
            this.f980a = str;
            this.f981b = c25665x;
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
                C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                interfaceC25604n2.mo31810P(373149151);
                String str = this.f980a;
                boolean zMo31809O = interfaceC25604n2.mo31809O(str);
                C25665X c25665x = this.f981b;
                boolean zMo31809O2 = zMo31809O | interfaceC25604n2.mo31809O(c25665x);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O2 || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = Integer.valueOf((int) (C25661T.m31981a(c25661tM31983a, this.f980a, c25665x, 0, 0L, 1012).f88233c >> 32));
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                int iIntValue2 = ((Number) objMo31795A).intValue();
                interfaceC25604n2.mo31804J();
                if (iIntValue2 > C4287a.m6453h(BoxWithConstraints.mo8235c())) {
                    interfaceC25604n2.mo31810P(-1317087741);
                    C0280C.f970a.m539m(this.f980a, c25665x, iIntValue2, interfaceC25604n2, 3072);
                    interfaceC25604n2.mo31804J();
                } else {
                    interfaceC25604n2.mo31810P(-1316974591);
                    C0280C.f970a.m540n(str, c25665x, interfaceC25604n2, C13449BR.showDescription);
                    interfaceC25604n2.mo31804J();
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Ba.C$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C9743d f982a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f983b;

        public c(C9743d c9743d, String str) {
            this.f982a = c9743d;
            this.f983b = str;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C23984R1.m30322c(this.f982a, this.f983b, null, 0L, interfaceC25604n2, 0, 12);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Ba.C$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.scaffold.AppBarAware$PrimaryAppBar$1$1", m24904f = "AppBarAware.kt", m24905l = {C13449BR.hasProfile}, m24906m = "invokeSuspend")
    public static final class e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f989a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C6509L f990b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ FloatingElementsViewModel f991c;

        /* JADX INFO: renamed from: Ba.C$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ FloatingElementsViewModel f992a;

            public a(FloatingElementsViewModel floatingElementsViewModel) {
                this.f992a = floatingElementsViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                this.f992a.setPageTitleVisible(((Number) obj).intValue() == 0);
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C6509L c6509l, FloatingElementsViewModel floatingElementsViewModel, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f990b = c6509l;
            this.f991c = floatingElementsViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f990b, this.f991c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f989a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4877m0 c4877m0M1097l = C0558f.m1097l(new C0287J(this.f990b, 0));
                a aVar = new a(this.f991c);
                this.f989a = 1;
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

    /* JADX INFO: renamed from: Ba.C$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements InterfaceC21238q<InterfaceC1775U, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21237p<InterfaceC25604n, Integer, Unit> f993a;

        /* JADX WARN: Multi-variable type inference failed */
        public f(InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p) {
            this.f993a = interfaceC21237p;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC1775U interfaceC1775U, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC1775U AnimatedVisibility = interfaceC1775U;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            num.intValue();
            C19981l.m26525g(AnimatedVisibility, "$this$AnimatedVisibility");
            interfaceC25604n2.mo31810P(-1028076023);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
            InterfaceC4280i interfaceC4280iM8151i = C5550O0.m8151i(C5589f1.m8194e(C5646y1.m8249c(aVar, new C5648z0(C5640w1.a.m8242c(interfaceC25604n2).f19119l, 16)), 1.0f), C0953M.m1665f(interfaceC25604n2, R.dimen.endMargin), C0953M.m1665f(interfaceC25604n2, R.dimen.top_level_page_title_top_margin), C0953M.m1665f(interfaceC25604n2, R.dimen.endMargin), C0953M.m1665f(interfaceC25604n2, R.dimen.top_level_page_title_bottom_margin));
            if (C5054I.m7345a(interfaceC25604n2)) {
                interfaceC4280iM8151i = C5589f1.m8195f(interfaceC4280iM8151i, C24132k6.f81136a);
            }
            interfaceC25604n2.mo31804J();
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18973b, InterfaceC4274c.a.f14530k, interfaceC25604n2, 54);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8151i, interfaceC25604n2);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar2);
            } else {
                interfaceC25604n2.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            InterfaceC21237p<InterfaceC25604n, Integer, Unit> interfaceC21237p = this.f993a;
            if (interfaceC21237p == null) {
                interfaceC25604n2.mo31810P(1112050886);
                C0280C.f970a.m541o(null, null, null, interfaceC25604n2, 3072, 7);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(1112115056);
                interfaceC21237p.invoke(interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
            }
            interfaceC25604n2.mo31831u();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Ba.C$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.scaffold.AppBarAware$ScrollingTitle$1$1", m24904f = "AppBarAware.kt", m24905l = {947, 953, 954, 955}, m24906m = "invokeSuspend")
    public static final class g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public C2075R0 f994a;

        /* JADX INFO: renamed from: b */
        public int f995b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C3039p1 f996c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f997d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ float f998e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C3039p1 c3039p1, int i10, float f10, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f996c = c3039p1;
            this.f997d = i10;
            this.f998e = f10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f996c, this.f997d, this.f998e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x005d A[PHI: r1
          0x005d: PHI (r1v8 I.R0) = (r1v5 I.R0), (r1v6 I.R0), (r1v11 I.R0) binds: [B:17:0x004a, B:28:0x009e, B:8:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:21:0x0072 A[PHI: r1
          0x0072: PHI (r1v7 I.R0) = (r1v8 I.R0), (r1v9 I.R0) binds: [B:19:0x006f, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:24:0x0088  */
        /* JADX WARN: Code duplicated, block: B:27:0x008d A[PHI: r1
          0x008d: PHI (r1v6 I.R0) = (r1v7 I.R0), (r1v10 I.R0) binds: [B:25:0x008a, B:11:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x009e -> B:18:0x005d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
                int r1 = r11.f995b
                r2 = 0
                int r3 = r11.f997d
                r4 = 4
                r5 = 3
                r6 = 1
                K.p1 r7 = r11.f996c
                r8 = 2
                if (r1 == 0) goto L35
                if (r1 == r6) goto L31
                if (r1 == r8) goto L2b
                if (r1 == r5) goto L25
                if (r1 != r4) goto L1d
                I.R0 r1 = r11.f994a
                ai.C8541r.m11034b(r12)
                goto L5d
            L1d:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L25:
                I.R0 r1 = r11.f994a
                ai.C8541r.m11034b(r12)
                goto L8d
            L2b:
                I.R0 r1 = r11.f994a
                ai.C8541r.m11034b(r12)
                goto L72
            L31:
                ai.C8541r.m11034b(r12)
                goto L4a
            L35:
                ai.C8541r.m11034b(r12)
                r11.f995b = r6
                z0.A0 r12 = r7.f9871a
                int r12 = r12.mo31950p()
                int r12 = 0 - r12
                float r12 = (float) r12
                java.lang.Object r12 = p067D1.C0748c.m1382w(r7, r12, r11)
                if (r12 != r0) goto L4a
                goto La0
            L4a:
                float r12 = (float) r3
                float r1 = r11.f998e
                float r12 = r12 / r1
                r1 = 1000(0x3e8, float:1.401E-42)
                float r1 = (float) r1
                float r12 = r12 * r1
                int r12 = p837qi.C22829a.m29134b(r12)
                I.C r1 = p170I.C2047D.f6662d
                I.R0 r12 = p170I.C2128m.m3509f(r12, r2, r1, r8)
                r1 = r12
            L5d:
                int r12 = p169Hj.C2035a.f6615d
                r9 = 1200(0x4b0, double:5.93E-321)
                Hj.c r12 = p169Hj.EnumC2037c.MILLISECONDS
                long r9 = p149Gj.C1710a.m2908v(r9, r12)
                r11.f994a = r1
                r11.f995b = r8
                java.lang.Object r12 = p292Nj.C4075S.m6179c(r9, r11)
                if (r12 != r0) goto L72
                goto La0
            L72:
                r11.f994a = r1
                r11.f995b = r5
                z0.A0 r12 = r7.f9871a
                int r12 = r12.mo31950p()
                int r12 = r3 - r12
                float r12 = (float) r12
                java.lang.Object r12 = p067D1.C0748c.m1362c(r7, r12, r1, r11)
                fi.a r6 = fi.EnumC18475a.COROUTINE_SUSPENDED
                if (r12 != r6) goto L88
                goto L8a
            L88:
                kotlin.Unit r12 = kotlin.Unit.f64582a
            L8a:
                if (r12 != r0) goto L8d
                goto La0
            L8d:
                r11.f994a = r1
                r11.f995b = r4
                z0.A0 r12 = r7.f9871a
                int r12 = r12.mo31950p()
                int r12 = 0 - r12
                float r12 = (float) r12
                java.lang.Object r12 = p067D1.C0748c.m1382w(r7, r12, r11)
                if (r12 != r0) goto L5d
            La0:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: p032Ba.C0280C.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m526q(InterfaceC7566c interfaceC7566c, boolean z10, float f10) {
        if (f10 <= 0.0f) {
            return;
        }
        float fMo6312A1 = interfaceC7566c.mo6312A1(f971b);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(z10 ? 0.0f : Float.intBitsToFloat((int) (interfaceC7566c.mo10050c() >> 32)) - fMo6312A1)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (interfaceC7566c.mo10050c() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(fMo6312A1)) << 32);
        long j10 = C7017y.f23605b;
        List listM14390t = C10076o.m14390t(new C7017y(C7017y.m9469b(j10, 1.0f - (f10 > 1.0f ? 1.0f : f10))), new C7017y(j10));
        float fIntBitsToFloat = z10 ? 0.0f : Float.intBitsToFloat((int) (interfaceC7566c.mo10050c() >> 32));
        if (!z10) {
            fMo6312A1 = Float.intBitsToFloat((int) (interfaceC7566c.mo10050c() >> 32)) - fMo6312A1;
        }
        InterfaceC7568e.m10037J1(interfaceC7566c, AbstractC7014v.a.m9458a(listM14390t, fIntBitsToFloat, fMo6312A1, 8), jFloatToRawIntBits, jFloatToRawIntBits2, 0.0f, null, null, 6, 56);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0044  */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x004f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:43:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x0086  */
    /* JADX WARN: Code duplicated, block: B:46:0x0088  */
    /* JADX WARN: Code duplicated, block: B:48:0x008b  */
    /* JADX WARN: Code duplicated, block: B:49:0x008d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00df  */
    /* JADX WARN: Code duplicated, block: B:70:0x0104  */
    /* JADX WARN: Code duplicated, block: B:79:0x0123  */
    /* JADX WARN: Code duplicated, block: B:83:0x0149  */
    /* JADX WARN: Code duplicated, block: B:85:0x0159  */
    /* JADX WARN: Code duplicated, block: B:87:0x0161  */
    /* JADX WARN: Code duplicated, block: B:89:0x0165  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x0083, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m527a(List<d> list, InterfaceC21222a<Unit> interfaceC21222a, C9743d c9743d, InterfaceC21222a<Unit> interfaceC21222a2, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        List<d> list2;
        int i12;
        InterfaceC21222a<Unit> interfaceC21222a3;
        int i13;
        C9743d c9743d2;
        int i14;
        int i15;
        int i16;
        InterfaceC21222a<Unit> interfaceC21222a4;
        int i17;
        int i18;
        List<d> list3;
        InterfaceC21222a<Unit> interfaceC21222a5;
        C9743d c9743d3;
        InterfaceC21222a<Unit> interfaceC21222a6;
        ComponentCallbacks2 componentCallbacks2;
        InterfaceC9169g0 interfaceC9169g0;
        AbstractC23015a defaultViewModelCreationExtras;
        C19966H c19966h;
        NavTabsViewModel navTabsViewModel;
        InterfaceC9169g0 interfaceC9169g0M29555a;
        AbstractC23015a defaultViewModelCreationExtras2;
        InterfaceC25623t0 interfaceC25623t0M16722g;
        boolean zM492m;
        final List<d> list4;
        final InterfaceC21222a<Unit> interfaceC21222a7;
        final C9743d c9743d4;
        final InterfaceC21222a<Unit> interfaceC21222a8;
        C25550S0 c25550s0M31919a0;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(883054103);
        int i19 = i11 & 1;
        if (i19 != 0) {
            i12 = i10 | 6;
            list2 = list;
        } else {
            list2 = list;
            i12 = i10 | (c25613qMo31819i.mo31797C(list2) ? 4 : 2);
        }
        int i20 = i11 & 2;
        if (i20 == 0) {
            if ((i10 & 48) == 0) {
                interfaceC21222a3 = interfaceC21222a;
                i12 |= c25613qMo31819i.mo31797C(interfaceC21222a3) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                i15 = i12 | C13449BR.showDescription;
                c9743d2 = c9743d;
            } else {
                c9743d2 = c9743d;
                if (c25613qMo31819i.mo31809O(c9743d2)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i15 = i12 | i14;
            }
            i16 = i11 & 8;
            if (i16 != 0) {
                i18 = i15 | 3072;
                interfaceC21222a4 = interfaceC21222a2;
            } else {
                interfaceC21222a4 = interfaceC21222a2;
                if (c25613qMo31819i.mo31797C(interfaceC21222a4)) {
                    i17 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i17 = 1024;
                }
                i18 = i15 | i17;
            }
            if ((i18 & 1171) == 1170 || !c25613qMo31819i.mo31820j()) {
                if (i19 != 0) {
                    list3 = null;
                } else {
                    list3 = list2;
                }
                if (i20 != 0) {
                    interfaceC21222a5 = null;
                } else {
                    interfaceC21222a5 = interfaceC21222a3;
                }
                if (i13 != 0) {
                    c9743d3 = null;
                } else {
                    c9743d3 = c9743d2;
                }
                if (i16 != 0) {
                    interfaceC21222a6 = null;
                } else {
                    interfaceC21222a6 = interfaceC21222a4;
                }
                c25613qMo31819i.mo31810P(-351148074);
                componentCallbacks2 = (Activity) c25613qMo31819i.mo31835y(C18348g.f58979a);
                if (!(componentCallbacks2 instanceof ActivityC18198i)) {
                    throw new ActivityNotFoundException(C1364j.m2297c("Activity (", componentCallbacks2 != null ? C0514b.m948f(componentCallbacks2) : null, ") is not a ViewModelStoreOwner"));
                }
                interfaceC9169g0 = (InterfaceC9169g0) componentCallbacks2;
                if (interfaceC9169g0 instanceof InterfaceC9183q) {
                    defaultViewModelCreationExtras = ((InterfaceC9183q) interfaceC9169g0).getDefaultViewModelCreationExtras();
                } else {
                    defaultViewModelCreationExtras = AbstractC23015a.a.f76903b;
                }
                c19966h = C19965G.f64588a;
                AbstractC9159b0 abstractC9159b0M29556a = C23265b.m29556a(c19966h.mo26494b(NavTabsViewModel.class), interfaceC9169g0, defaultViewModelCreationExtras, c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
                navTabsViewModel = (NavTabsViewModel) abstractC9159b0M29556a;
                interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
                if (interfaceC9169g0M29555a == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                if (interfaceC9169g0M29555a instanceof InterfaceC9183q) {
                    defaultViewModelCreationExtras2 = ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras();
                } else {
                    defaultViewModelCreationExtras2 = AbstractC23015a.a.f76903b;
                }
                interfaceC25623t0M16722g = C13012j.m16722g(((FloatingElementsViewModel) C23265b.m29556a(c19966h.mo26494b(FloatingElementsViewModel.class), interfaceC9169g0M29555a, defaultViewModelCreationExtras2, c25613qMo31819i)).getFloatingElementColorScheme(), c25613qMo31819i);
                c25613qMo31819i.mo31810P(808660103);
                if (((C0326l0) interfaceC25623t0M16722g.getValue()) != null || C19981l.m26521c((C0326l0) interfaceC25623t0M16722g.getValue(), C0326l0.f1142c)) {
                    zM492m = C0236h.m492m(c25613qMo31819i);
                } else {
                    C0326l0 c0326l0 = (C0326l0) interfaceC25623t0M16722g.getValue();
                    zM492m = c0326l0 != null && c0326l0.f1143a;
                }
                c25613qMo31819i.m31917Y(false);
                C9920e.m14195b(zM492m, C1853i.m3073c(892946217, true, new a(navTabsViewModel, list3, interfaceC21222a5, interfaceC25623t0M16722g, c9743d3, interfaceC21222a6), c25613qMo31819i), c25613qMo31819i, 48, 0);
                list4 = list3;
                interfaceC21222a7 = interfaceC21222a5;
                c9743d4 = c9743d3;
                interfaceC21222a8 = interfaceC21222a6;
            } else {
                c25613qMo31819i.mo31803I();
                list4 = list2;
                interfaceC21222a7 = interfaceC21222a3;
                c9743d4 = c9743d2;
                interfaceC21222a8 = interfaceC21222a4;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Ba.a
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        InterfaceC21222a<Unit> interfaceC21222a9 = interfaceC21222a8;
                        this.f1050a.m527a(list4, interfaceC21222a7, c9743d4, interfaceC21222a9, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 48;
        interfaceC21222a3 = interfaceC21222a;
        i13 = i11 & 4;
        if (i13 != 0) {
            i15 = i12 | C13449BR.showDescription;
            c9743d2 = c9743d;
        } else {
            c9743d2 = c9743d;
            if (c25613qMo31819i.mo31809O(c9743d2)) {
                i14 = 256;
            } else {
                i14 = 128;
            }
            i15 = i12 | i14;
        }
        i16 = i11 & 8;
        if (i16 != 0) {
            i18 = i15 | 3072;
            interfaceC21222a4 = interfaceC21222a2;
        } else {
            interfaceC21222a4 = interfaceC21222a2;
            if (c25613qMo31819i.mo31797C(interfaceC21222a4)) {
                i17 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i17 = 1024;
            }
            i18 = i15 | i17;
        }
        if ((i18 & 1171) == 1170) {
            if (i19 != 0) {
                list3 = null;
            } else {
                list3 = list2;
            }
            if (i20 != 0) {
                interfaceC21222a5 = null;
            } else {
                interfaceC21222a5 = interfaceC21222a3;
            }
            if (i13 != 0) {
                c9743d3 = null;
            } else {
                c9743d3 = c9743d2;
            }
            if (i16 != 0) {
                interfaceC21222a6 = null;
            } else {
                interfaceC21222a6 = interfaceC21222a4;
            }
            c25613qMo31819i.mo31810P(-351148074);
            componentCallbacks2 = (Activity) c25613qMo31819i.mo31835y(C18348g.f58979a);
            if (!(componentCallbacks2 instanceof ActivityC18198i)) {
                throw new ActivityNotFoundException(C1364j.m2297c("Activity (", componentCallbacks2 != null ? C0514b.m948f(componentCallbacks2) : null, ") is not a ViewModelStoreOwner"));
            }
            interfaceC9169g0 = (InterfaceC9169g0) componentCallbacks2;
            if (interfaceC9169g0 instanceof InterfaceC9183q) {
                defaultViewModelCreationExtras = ((InterfaceC9183q) interfaceC9169g0).getDefaultViewModelCreationExtras();
            } else {
                defaultViewModelCreationExtras = AbstractC23015a.a.f76903b;
            }
            c19966h = C19965G.f64588a;
            AbstractC9159b0 abstractC9159b0M29556a2 = C23265b.m29556a(c19966h.mo26494b(NavTabsViewModel.class), interfaceC9169g0, defaultViewModelCreationExtras, c25613qMo31819i);
            c25613qMo31819i.m31917Y(false);
            navTabsViewModel = (NavTabsViewModel) abstractC9159b0M29556a2;
            interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            if (interfaceC9169g0M29555a instanceof InterfaceC9183q) {
                defaultViewModelCreationExtras2 = ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras();
            } else {
                defaultViewModelCreationExtras2 = AbstractC23015a.a.f76903b;
            }
            interfaceC25623t0M16722g = C13012j.m16722g(((FloatingElementsViewModel) C23265b.m29556a(c19966h.mo26494b(FloatingElementsViewModel.class), interfaceC9169g0M29555a, defaultViewModelCreationExtras2, c25613qMo31819i)).getFloatingElementColorScheme(), c25613qMo31819i);
            c25613qMo31819i.mo31810P(808660103);
            if (((C0326l0) interfaceC25623t0M16722g.getValue()) != null) {
                zM492m = C0236h.m492m(c25613qMo31819i);
            } else {
                zM492m = C0236h.m492m(c25613qMo31819i);
            }
            c25613qMo31819i.m31917Y(false);
            C9920e.m14195b(zM492m, C1853i.m3073c(892946217, true, new a(navTabsViewModel, list3, interfaceC21222a5, interfaceC25623t0M16722g, c9743d3, interfaceC21222a6), c25613qMo31819i), c25613qMo31819i, 48, 0);
            list4 = list3;
            interfaceC21222a7 = interfaceC21222a5;
            c9743d4 = c9743d3;
            interfaceC21222a8 = interfaceC21222a6;
        } else {
            if (i19 != 0) {
                list3 = null;
            } else {
                list3 = list2;
            }
            if (i20 != 0) {
                interfaceC21222a5 = null;
            } else {
                interfaceC21222a5 = interfaceC21222a3;
            }
            if (i13 != 0) {
                c9743d3 = null;
            } else {
                c9743d3 = c9743d2;
            }
            if (i16 != 0) {
                interfaceC21222a6 = null;
            } else {
                interfaceC21222a6 = interfaceC21222a4;
            }
            c25613qMo31819i.mo31810P(-351148074);
            componentCallbacks2 = (Activity) c25613qMo31819i.mo31835y(C18348g.f58979a);
            if (!(componentCallbacks2 instanceof ActivityC18198i)) {
                throw new ActivityNotFoundException(C1364j.m2297c("Activity (", componentCallbacks2 != null ? C0514b.m948f(componentCallbacks2) : null, ") is not a ViewModelStoreOwner"));
            }
            interfaceC9169g0 = (InterfaceC9169g0) componentCallbacks2;
            if (interfaceC9169g0 instanceof InterfaceC9183q) {
                defaultViewModelCreationExtras = ((InterfaceC9183q) interfaceC9169g0).getDefaultViewModelCreationExtras();
            } else {
                defaultViewModelCreationExtras = AbstractC23015a.a.f76903b;
            }
            c19966h = C19965G.f64588a;
            AbstractC9159b0 abstractC9159b0M29556a3 = C23265b.m29556a(c19966h.mo26494b(NavTabsViewModel.class), interfaceC9169g0, defaultViewModelCreationExtras, c25613qMo31819i);
            c25613qMo31819i.m31917Y(false);
            navTabsViewModel = (NavTabsViewModel) abstractC9159b0M29556a3;
            interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            if (interfaceC9169g0M29555a instanceof InterfaceC9183q) {
                defaultViewModelCreationExtras2 = ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras();
            } else {
                defaultViewModelCreationExtras2 = AbstractC23015a.a.f76903b;
            }
            interfaceC25623t0M16722g = C13012j.m16722g(((FloatingElementsViewModel) C23265b.m29556a(c19966h.mo26494b(FloatingElementsViewModel.class), interfaceC9169g0M29555a, defaultViewModelCreationExtras2, c25613qMo31819i)).getFloatingElementColorScheme(), c25613qMo31819i);
            c25613qMo31819i.mo31810P(808660103);
            if (((C0326l0) interfaceC25623t0M16722g.getValue()) != null) {
                zM492m = C0236h.m492m(c25613qMo31819i);
            } else {
                zM492m = C0236h.m492m(c25613qMo31819i);
            }
            c25613qMo31819i.m31917Y(false);
            C9920e.m14195b(zM492m, C1853i.m3073c(892946217, true, new a(navTabsViewModel, list3, interfaceC21222a5, interfaceC25623t0M16722g, c9743d3, interfaceC21222a6), c25613qMo31819i), c25613qMo31819i, 48, 0);
            list4 = list3;
            interfaceC21222a7 = interfaceC21222a5;
            c9743d4 = c9743d3;
            interfaceC21222a8 = interfaceC21222a6;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Ba.a
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC21222a<Unit> interfaceC21222a9 = interfaceC21222a8;
                    this.f1050a.m527a(list4, interfaceC21222a7, c9743d4, interfaceC21222a9, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final void m528b(final InterfaceC25623t0 interfaceC25623t0, final C0326l0 c0326l0, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1553307979);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC25623t0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c0326l0) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 256 : 128;
        }
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            C8364g c8364g = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36234j;
            boolean zBooleanValue = ((Boolean) interfaceC25623t0.getValue()).booleanValue();
            long j10 = C7017y.f23611h;
            float f10 = 0;
            c25613qMo31819i.mo31810P(571597976);
            boolean z10 = (i11 & 14) == 4;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C0323k(interfaceC25623t0, 0);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            c25613q = c25613qMo31819i;
            C24179r.m30429a(zBooleanValue, (InterfaceC21222a) objMo31795A, null, 0L, null, null, c8364g, j10, 0.0f, f10, C1853i.m3073c(1518445530, true, new C0281D(c8364g, c0326l0, c1852h), c25613qMo31819i), c25613q, 817889280, 1340);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Ba.m
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h2 = c1852h;
                    this.f1145a.m528b(interfaceC25623t0, c0326l0, c1852h2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m529c(InterfaceC4280i interfaceC4280i, InterfaceC5555R0 interfaceC5555R0, C9743d c9743d, InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1801024868);
        int i11 = i10 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | (c25613qMo31819i.mo31809O(interfaceC5555R0) ? 32 : 16) | (c25613qMo31819i.mo31809O(c9743d) ? 256 : 128) | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 2048 : 1024);
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            View view = (View) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30413f);
            String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.navigate_up);
            C9743d c9743dM29226a = c9743d == null ? C22898a.m29226a() : c9743d;
            c25613qMo31819i.mo31810P(-1463505200);
            boolean zMo31797C = ((i11 & 7168) == 2048) | c25613qMo31819i.mo31797C(view);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C0335u(interfaceC21222a, 0, view);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            m532f(interfaceC4280i, interfaceC5555R0, strM6520s, c9743dM29226a, null, (InterfaceC21222a) objMo31795A, c25613qMo31819i, (i11 & 126) | 1572864, 16);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C0336v(this, interfaceC4280i, interfaceC5555R0, c9743d, interfaceC21222a, i10);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m530d(final String title, int i10, InterfaceC25604n interfaceC25604n, final int i11, final int i12) {
        int i13;
        final int i14;
        C19981l.m26525g(title, "title");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(435279981);
        int i15 = (c25613qMo31819i.mo31809O(title) ? 4 : 2) | i11;
        int i16 = i12 & 2;
        if (i16 != 0) {
            i13 = i15 | 48;
        } else {
            i13 = i15 | (c25613qMo31819i.mo31815e(i10) ? 32 : 16);
        }
        if ((i13 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            i14 = i10;
        } else {
            int i17 = i16 != 0 ? 0 : i10;
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36260n.m24823d(c25613qMo31819i);
            C25519E1 c25519e1 = C5068n.f17224c;
            C5632u.m8234a(C5550O0.m8150h(C5589f1.m8198i(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), C24132k6.f81136a), ((((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36389u * 2) + ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36388t) * (i17 < 1 ? 1 : i17), 0.0f, 2), InterfaceC4274c.a.f14524e, C1853i.m3073c(-1411568297, true, new b(title, c25665xM24823d), c25613qMo31819i), c25613qMo31819i, 3120, 4);
            i14 = i17;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(title, i14, i11, i12) { // from class: Ba.l

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f1139b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ int f1140c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ int f1141d;

                {
                    this.f1141d = i12;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(385);
                    int i18 = this.f1140c;
                    int i19 = this.f1141d;
                    this.f1138a.m530d(this.f1139b, i18, (InterfaceC25604n) obj, iM16738m, i19);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:104:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0088  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x0152  */
    /* JADX WARN: Code duplicated, block: B:67:0x015b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0167  */
    /* JADX WARN: Code duplicated, block: B:71:0x016b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0173  */
    /* JADX WARN: Code duplicated, block: B:75:0x0193  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:92:0x0241  */
    /* JADX WARN: Code duplicated, block: B:95:0x0288  */
    /* JADX WARN: Code duplicated, block: B:96:0x028c  */
    /* JADX WARN: Code duplicated, block: B:99:0x02ad  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public final void m531e(final InterfaceC4280i interfaceC4280i, final InterfaceC5555R0 interfaceC5555R0, final InterfaceC21222a onClick, C7017y c7017y, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        C7017y c7017y2;
        C7017y c7017y3;
        C20956E.a aVar;
        InterfaceC21000g.a.c cVar;
        InterfaceC21000g.a.e eVar;
        InterfaceC21000g.a.b bVar;
        InterfaceC21000g.a.d dVar;
        C5620q c5620q;
        Activity activity;
        C7017y c7017y4;
        C20704w c20704w;
        InterfaceC25604n.a.C26305a c26305a;
        InterfaceC21000g.a.b bVar2;
        InterfaceC25604n.a.C26305a c26305a2;
        InterfaceC21000g.a.c cVar2;
        InterfaceC21000g.a.d dVar2;
        InterfaceC9169g0 interfaceC9169g0M29555a;
        AbstractC23015a defaultViewModelCreationExtras;
        C0326l0 c0326l0;
        boolean zM492m;
        long j10;
        C25519E1 c25519e1;
        Object objMo31795A;
        long j11;
        final C7017y c7017y5;
        C25550S0 c25550s0M31919a0;
        int i13;
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-410967110);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC5555R0) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31797C(onClick) ? 256 : 128;
        }
        int i14 = i11 & 8;
        if (i14 == 0) {
            if ((i10 & 3072) == 0) {
                c7017y2 = c7017y;
                i12 |= c25613qMo31819i.mo31809O(c7017y2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            if ((i10 & 24576) == 0) {
                if (c25613qMo31819i.mo31797C(c1852h)) {
                    i13 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i13 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i13;
            }
            if ((i12 & 9363) == 9362 || !c25613qMo31819i.mo31820j()) {
                if (i14 != 0) {
                    c7017y3 = null;
                } else {
                    c7017y3 = c7017y2;
                }
                InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar2, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                cVar = InterfaceC21000g.a.f68445f;
                C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
                eVar = InterfaceC21000g.a.f68444e;
                C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
                Integer numValueOf = Integer.valueOf(iHashCode);
                bVar = InterfaceC21000g.a.f68446g;
                C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
                InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
                C25528H1.m31691b(c25613qMo31819i, c26255a);
                dVar = InterfaceC21000g.a.f68443d;
                C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
                c5620q = C5620q.f19077a;
                activity = (Activity) c25613qMo31819i.mo31835y(C18348g.f58979a);
                BlurTarget blurTarget = (BlurTarget) c25613qMo31819i.mo31835y(C5068n.f17222a);
                c7017y4 = c7017y3;
                c20704w = (C20704w) c25613qMo31819i.mo31835y(C5068n.f17223b);
                c26305a = InterfaceC25604n.a.f87992a;
                if (activity != null || blurTarget == null) {
                    eVar = eVar;
                    bVar2 = bVar;
                    c26305a2 = c26305a;
                    cVar2 = cVar;
                    dVar2 = dVar;
                    if (c20704w != null) {
                        c25613qMo31819i.mo31810P(1800367116);
                        interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
                        if (interfaceC9169g0M29555a == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        }
                        if (interfaceC9169g0M29555a instanceof InterfaceC9183q) {
                            defaultViewModelCreationExtras = ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras();
                        } else {
                            defaultViewModelCreationExtras = AbstractC23015a.a.f76903b;
                        }
                        c0326l0 = (C0326l0) C13012j.m16722g(((FloatingElementsViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(FloatingElementsViewModel.class), interfaceC9169g0M29555a, defaultViewModelCreationExtras, c25613qMo31819i)).getFloatingElementColorScheme(), c25613qMo31819i).getValue();
                        if (c0326l0 == null) {
                            c0326l0 = C0326l0.f1142c;
                        }
                        c25613qMo31819i.mo31810P(-496104757);
                        if (C19981l.m26521c(c0326l0, C0326l0.f1142c)) {
                            zM492m = C0236h.m492m(c25613qMo31819i);
                        } else {
                            zM492m = c0326l0.f1143a;
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(C5550O0.m8147e(c5620q.m8229b(), interfaceC5555R0), C8365h.f29043a);
                        if (zM492m) {
                            j10 = C7017y.f23605b;
                        } else {
                            j10 = C7017y.f23608e;
                        }
                        C20705x c20705x = new C20705x(j10, (C20707z) null, 16.0f, 0.0f, 24);
                        C19981l.m26525g(interfaceC4280iM5179f, "<this>");
                        C5605l.m8222a(C20689h.m27239a(interfaceC4280iM5179f, c20704w, c20705x, new C3037p(4)), c25613qMo31819i, 0);
                        c25613qMo31819i.m31917Y(false);
                    } else {
                        c25613qMo31819i.mo31810P(1801565483);
                        c25613qMo31819i.m31917Y(false);
                    }
                } else {
                    c25613qMo31819i.mo31810P(1799380014);
                    InterfaceC4280i interfaceC4280iM5179f2 = C3300f.m5179f(C5550O0.m8147e(c5620q.m8229b(), interfaceC5555R0), C8365h.f29043a);
                    c25613qMo31819i.mo31810P(-496137714);
                    boolean zMo31797C = c25613qMo31819i.mo31797C(activity) | c25613qMo31819i.mo31797C(blurTarget);
                    Object objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (zMo31797C || objMo31795A2 == c26305a) {
                        objMo31795A2 = new C0315g(activity, 0, blurTarget);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    c25613qMo31819i.m31917Y(false);
                    cVar2 = cVar;
                    dVar2 = dVar;
                    bVar2 = bVar;
                    C4926e.m7171b((InterfaceC21233l) objMo31795A2, interfaceC4280iM5179f2, null, c25613qMo31819i, 0, 4);
                    c25613qMo31819i.m31917Y(false);
                    c26305a2 = c26305a;
                }
                InterfaceC4280i interfaceC4280iMo6436d1 = C5550O0.m8147e(aVar2, interfaceC5555R0).mo6436d1(interfaceC4280i);
                float fM1665f = C0953M.m1665f(c25613qMo31819i, R.dimen.floating_view_elevation);
                C8364g c8364g = C8365h.f29043a;
                InterfaceC4280i interfaceC4280iM19298d = ExtensionsKt.m19298d(interfaceC4280iMo6436d1, fM1665f, c8364g);
                c25519e1 = C5068n.f17225d;
                InterfaceC4280i interfaceC4280iM4782a = C2949E.m4782a(C0953M.m1665f(c25613qMo31819i, R.dimen.apple_material_bg_stroke), ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36180T, C3058w.m4886b(interfaceC4280iM19298d, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36179S, c8364g), c8364g);
                c25613qMo31819i.mo31810P(-496047394);
                objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == c26305a2) {
                    objMo31795A = C2505j.m3997c(c25613qMo31819i);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC21000g.a.d dVar3 = dVar2;
                InterfaceC21000g.a.b bVar3 = bVar2;
                InterfaceC21000g.a.e eVar2 = eVar;
                InterfaceC21000g.a.c cVar3 = cVar2;
                InterfaceC4280i interfaceC4280iM4800b = C2980U.m4800b(interfaceC4280iM4782a, (InterfaceC4709k) objMo31795A, C23882C3.m30275a(0.0f, 6, 0L, false), false, null, onClick, 28);
                InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM4800b, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d2, cVar3, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T2, eVar2, c25613qMo31819i);
                C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar3, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c2, dVar3, c25613qMo31819i);
                C25551T c25551t = C24215w0.f81714a;
                c25613qMo31819i.mo31810P(-883288385);
                if (c7017y4 == null) {
                    j11 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z;
                } else {
                    j11 = c7017y4.f23614a;
                }
                c25613qMo31819i.m31917Y(false);
                C25520F.m31681a(c25551t.mo31680b(new C7017y(j11)), C1853i.m3073c(1588548870, true, new C0282E(c1852h), c25613qMo31819i), c25613qMo31819i, 56);
                c25613qMo31819i.m31917Y(true);
                c25613qMo31819i.m31917Y(true);
                c7017y5 = c7017y4;
            } else {
                c25613qMo31819i.mo31803I();
                c7017y5 = c7017y2;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Ba.h
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C1852h c1852h2 = c1852h;
                        this.f1106a.m531e(interfaceC4280i, interfaceC5555R0, onClick, c7017y5, c1852h2, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 3072;
        c7017y2 = c7017y;
        if ((i10 & 24576) == 0) {
            if (c25613qMo31819i.mo31797C(c1852h)) {
                i13 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i13 = C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            i12 |= i13;
        }
        if ((i12 & 9363) == 9362) {
            if (i14 != 0) {
                c7017y3 = null;
            } else {
                c7017y3 = c7017y2;
            }
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            InterfaceC20508a0 interfaceC20508a0M8225d3 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(aVar3, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d3, cVar, c25613qMo31819i);
            eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613qMo31819i);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf2, bVar);
            InterfaceC21000g.a.C26255a c26255a2 = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a2);
            dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613qMo31819i);
            c5620q = C5620q.f19077a;
            activity = (Activity) c25613qMo31819i.mo31835y(C18348g.f58979a);
            BlurTarget blurTarget2 = (BlurTarget) c25613qMo31819i.mo31835y(C5068n.f17222a);
            c7017y4 = c7017y3;
            c20704w = (C20704w) c25613qMo31819i.mo31835y(C5068n.f17223b);
            c26305a = InterfaceC25604n.a.f87992a;
            if (activity != null) {
                eVar = eVar;
                bVar2 = bVar;
                c26305a2 = c26305a;
                cVar2 = cVar;
                dVar2 = dVar;
                if (c20704w != null) {
                    c25613qMo31819i.mo31810P(1800367116);
                    interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
                    if (interfaceC9169g0M29555a == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    if (interfaceC9169g0M29555a instanceof InterfaceC9183q) {
                        defaultViewModelCreationExtras = ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras();
                    } else {
                        defaultViewModelCreationExtras = AbstractC23015a.a.f76903b;
                    }
                    c0326l0 = (C0326l0) C13012j.m16722g(((FloatingElementsViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(FloatingElementsViewModel.class), interfaceC9169g0M29555a, defaultViewModelCreationExtras, c25613qMo31819i)).getFloatingElementColorScheme(), c25613qMo31819i).getValue();
                    if (c0326l0 == null) {
                        c0326l0 = C0326l0.f1142c;
                    }
                    c25613qMo31819i.mo31810P(-496104757);
                    if (C19981l.m26521c(c0326l0, C0326l0.f1142c)) {
                        zM492m = C0236h.m492m(c25613qMo31819i);
                    } else {
                        zM492m = c0326l0.f1143a;
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM5179f3 = C3300f.m5179f(C5550O0.m8147e(c5620q.m8229b(), interfaceC5555R0), C8365h.f29043a);
                    if (zM492m) {
                        j10 = C7017y.f23605b;
                    } else {
                        j10 = C7017y.f23608e;
                    }
                    C20705x c20705x2 = new C20705x(j10, (C20707z) null, 16.0f, 0.0f, 24);
                    C19981l.m26525g(interfaceC4280iM5179f3, "<this>");
                    C5605l.m8222a(C20689h.m27239a(interfaceC4280iM5179f3, c20704w, c20705x2, new C3037p(4)), c25613qMo31819i, 0);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    c25613qMo31819i.mo31810P(1801565483);
                    c25613qMo31819i.m31917Y(false);
                }
            } else {
                eVar = eVar;
                bVar2 = bVar;
                c26305a2 = c26305a;
                cVar2 = cVar;
                dVar2 = dVar;
                if (c20704w != null) {
                    c25613qMo31819i.mo31810P(1800367116);
                    interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
                    if (interfaceC9169g0M29555a == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    if (interfaceC9169g0M29555a instanceof InterfaceC9183q) {
                        defaultViewModelCreationExtras = ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras();
                    } else {
                        defaultViewModelCreationExtras = AbstractC23015a.a.f76903b;
                    }
                    c0326l0 = (C0326l0) C13012j.m16722g(((FloatingElementsViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(FloatingElementsViewModel.class), interfaceC9169g0M29555a, defaultViewModelCreationExtras, c25613qMo31819i)).getFloatingElementColorScheme(), c25613qMo31819i).getValue();
                    if (c0326l0 == null) {
                        c0326l0 = C0326l0.f1142c;
                    }
                    c25613qMo31819i.mo31810P(-496104757);
                    if (C19981l.m26521c(c0326l0, C0326l0.f1142c)) {
                        zM492m = C0236h.m492m(c25613qMo31819i);
                    } else {
                        zM492m = c0326l0.f1143a;
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM5179f4 = C3300f.m5179f(C5550O0.m8147e(c5620q.m8229b(), interfaceC5555R0), C8365h.f29043a);
                    if (zM492m) {
                        j10 = C7017y.f23605b;
                    } else {
                        j10 = C7017y.f23608e;
                    }
                    C20705x c20705x3 = new C20705x(j10, (C20707z) null, 16.0f, 0.0f, 24);
                    C19981l.m26525g(interfaceC4280iM5179f4, "<this>");
                    C5605l.m8222a(C20689h.m27239a(interfaceC4280iM5179f4, c20704w, c20705x3, new C3037p(4)), c25613qMo31819i, 0);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    c25613qMo31819i.mo31810P(1801565483);
                    c25613qMo31819i.m31917Y(false);
                }
            }
            InterfaceC4280i interfaceC4280iMo6436d2 = C5550O0.m8147e(aVar3, interfaceC5555R0).mo6436d1(interfaceC4280i);
            float fM1665f2 = C0953M.m1665f(c25613qMo31819i, R.dimen.floating_view_elevation);
            C8364g c8364g2 = C8365h.f29043a;
            InterfaceC4280i interfaceC4280iM19298d2 = ExtensionsKt.m19298d(interfaceC4280iMo6436d2, fM1665f2, c8364g2);
            c25519e1 = C5068n.f17225d;
            InterfaceC4280i interfaceC4280iM4782a2 = C2949E.m4782a(C0953M.m1665f(c25613qMo31819i, R.dimen.apple_material_bg_stroke), ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36180T, C3058w.m4886b(interfaceC4280iM19298d2, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36179S, c8364g2), c8364g2);
            c25613qMo31819i.mo31810P(-496047394);
            objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == c26305a2) {
                objMo31795A = C2505j.m3997c(c25613qMo31819i);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC21000g.a.d dVar4 = dVar2;
            InterfaceC21000g.a.b bVar4 = bVar2;
            InterfaceC21000g.a.e eVar3 = eVar;
            InterfaceC21000g.a.c cVar4 = cVar2;
            InterfaceC4280i interfaceC4280iM4800b2 = C2980U.m4800b(interfaceC4280iM4782a2, (InterfaceC4709k) objMo31795A, C23882C3.m30275a(0.0f, 6, 0L, false), false, null, onClick, 28);
            InterfaceC20508a0 interfaceC20508a0M8225d4 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode4 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM4800b2, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d4, cVar4, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T4, eVar3, c25613qMo31819i);
            C2533x.m4044f(iHashCode4, c25613qMo31819i, bVar4, c25613qMo31819i, c26255a2);
            C25528H1.m31692c(interfaceC4280iM6435c4, dVar4, c25613qMo31819i);
            C25551T c25551t2 = C24215w0.f81714a;
            c25613qMo31819i.mo31810P(-883288385);
            if (c7017y4 == null) {
                j11 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z;
            } else {
                j11 = c7017y4.f23614a;
            }
            c25613qMo31819i.m31917Y(false);
            C25520F.m31681a(c25551t2.mo31680b(new C7017y(j11)), C1853i.m3073c(1588548870, true, new C0282E(c1852h), c25613qMo31819i), c25613qMo31819i, 56);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.m31917Y(true);
            c7017y5 = c7017y4;
        } else {
            if (i14 != 0) {
                c7017y3 = null;
            } else {
                c7017y3 = c7017y2;
            }
            InterfaceC4280i.a aVar4 = InterfaceC4280i.a.f14547a;
            InterfaceC20508a0 interfaceC20508a0M8225d5 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode5 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T5 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c5 = C4279h.m6435c(aVar4, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d5, cVar, c25613qMo31819i);
            eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T5, eVar, c25613qMo31819i);
            Integer numValueOf3 = Integer.valueOf(iHashCode5);
            bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf3, bVar);
            InterfaceC21000g.a.C26255a c26255a3 = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a3);
            dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c5, dVar, c25613qMo31819i);
            c5620q = C5620q.f19077a;
            activity = (Activity) c25613qMo31819i.mo31835y(C18348g.f58979a);
            BlurTarget blurTarget3 = (BlurTarget) c25613qMo31819i.mo31835y(C5068n.f17222a);
            c7017y4 = c7017y3;
            c20704w = (C20704w) c25613qMo31819i.mo31835y(C5068n.f17223b);
            c26305a = InterfaceC25604n.a.f87992a;
            if (activity != null) {
                eVar = eVar;
                bVar2 = bVar;
                c26305a2 = c26305a;
                cVar2 = cVar;
                dVar2 = dVar;
                if (c20704w != null) {
                    c25613qMo31819i.mo31810P(1800367116);
                    interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
                    if (interfaceC9169g0M29555a == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    if (interfaceC9169g0M29555a instanceof InterfaceC9183q) {
                        defaultViewModelCreationExtras = ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras();
                    } else {
                        defaultViewModelCreationExtras = AbstractC23015a.a.f76903b;
                    }
                    c0326l0 = (C0326l0) C13012j.m16722g(((FloatingElementsViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(FloatingElementsViewModel.class), interfaceC9169g0M29555a, defaultViewModelCreationExtras, c25613qMo31819i)).getFloatingElementColorScheme(), c25613qMo31819i).getValue();
                    if (c0326l0 == null) {
                        c0326l0 = C0326l0.f1142c;
                    }
                    c25613qMo31819i.mo31810P(-496104757);
                    if (C19981l.m26521c(c0326l0, C0326l0.f1142c)) {
                        zM492m = C0236h.m492m(c25613qMo31819i);
                    } else {
                        zM492m = c0326l0.f1143a;
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM5179f5 = C3300f.m5179f(C5550O0.m8147e(c5620q.m8229b(), interfaceC5555R0), C8365h.f29043a);
                    if (zM492m) {
                        j10 = C7017y.f23605b;
                    } else {
                        j10 = C7017y.f23608e;
                    }
                    C20705x c20705x4 = new C20705x(j10, (C20707z) null, 16.0f, 0.0f, 24);
                    C19981l.m26525g(interfaceC4280iM5179f5, "<this>");
                    C5605l.m8222a(C20689h.m27239a(interfaceC4280iM5179f5, c20704w, c20705x4, new C3037p(4)), c25613qMo31819i, 0);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    c25613qMo31819i.mo31810P(1801565483);
                    c25613qMo31819i.m31917Y(false);
                }
            } else {
                eVar = eVar;
                bVar2 = bVar;
                c26305a2 = c26305a;
                cVar2 = cVar;
                dVar2 = dVar;
                if (c20704w != null) {
                    c25613qMo31819i.mo31810P(1800367116);
                    interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
                    if (interfaceC9169g0M29555a == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    if (interfaceC9169g0M29555a instanceof InterfaceC9183q) {
                        defaultViewModelCreationExtras = ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras();
                    } else {
                        defaultViewModelCreationExtras = AbstractC23015a.a.f76903b;
                    }
                    c0326l0 = (C0326l0) C13012j.m16722g(((FloatingElementsViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(FloatingElementsViewModel.class), interfaceC9169g0M29555a, defaultViewModelCreationExtras, c25613qMo31819i)).getFloatingElementColorScheme(), c25613qMo31819i).getValue();
                    if (c0326l0 == null) {
                        c0326l0 = C0326l0.f1142c;
                    }
                    c25613qMo31819i.mo31810P(-496104757);
                    if (C19981l.m26521c(c0326l0, C0326l0.f1142c)) {
                        zM492m = C0236h.m492m(c25613qMo31819i);
                    } else {
                        zM492m = c0326l0.f1143a;
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM5179f6 = C3300f.m5179f(C5550O0.m8147e(c5620q.m8229b(), interfaceC5555R0), C8365h.f29043a);
                    if (zM492m) {
                        j10 = C7017y.f23605b;
                    } else {
                        j10 = C7017y.f23608e;
                    }
                    C20705x c20705x5 = new C20705x(j10, (C20707z) null, 16.0f, 0.0f, 24);
                    C19981l.m26525g(interfaceC4280iM5179f6, "<this>");
                    C5605l.m8222a(C20689h.m27239a(interfaceC4280iM5179f6, c20704w, c20705x5, new C3037p(4)), c25613qMo31819i, 0);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    c25613qMo31819i.mo31810P(1801565483);
                    c25613qMo31819i.m31917Y(false);
                }
            }
            InterfaceC4280i interfaceC4280iMo6436d3 = C5550O0.m8147e(aVar4, interfaceC5555R0).mo6436d1(interfaceC4280i);
            float fM1665f3 = C0953M.m1665f(c25613qMo31819i, R.dimen.floating_view_elevation);
            C8364g c8364g3 = C8365h.f29043a;
            InterfaceC4280i interfaceC4280iM19298d3 = ExtensionsKt.m19298d(interfaceC4280iMo6436d3, fM1665f3, c8364g3);
            c25519e1 = C5068n.f17225d;
            InterfaceC4280i interfaceC4280iM4782a3 = C2949E.m4782a(C0953M.m1665f(c25613qMo31819i, R.dimen.apple_material_bg_stroke), ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36180T, C3058w.m4886b(interfaceC4280iM19298d3, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36179S, c8364g3), c8364g3);
            c25613qMo31819i.mo31810P(-496047394);
            objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == c26305a2) {
                objMo31795A = C2505j.m3997c(c25613qMo31819i);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC21000g.a.d dVar5 = dVar2;
            InterfaceC21000g.a.b bVar5 = bVar2;
            InterfaceC21000g.a.e eVar4 = eVar;
            InterfaceC21000g.a.c cVar5 = cVar2;
            InterfaceC4280i interfaceC4280iM4800b3 = C2980U.m4800b(interfaceC4280iM4782a3, (InterfaceC4709k) objMo31795A, C23882C3.m30275a(0.0f, 6, 0L, false), false, null, onClick, 28);
            InterfaceC20508a0 interfaceC20508a0M8225d6 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode6 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T6 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c6 = C4279h.m6435c(interfaceC4280iM4800b3, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d6, cVar5, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T6, eVar4, c25613qMo31819i);
            C2533x.m4044f(iHashCode6, c25613qMo31819i, bVar5, c25613qMo31819i, c26255a3);
            C25528H1.m31692c(interfaceC4280iM6435c6, dVar5, c25613qMo31819i);
            C25551T c25551t3 = C24215w0.f81714a;
            c25613qMo31819i.mo31810P(-883288385);
            if (c7017y4 == null) {
                j11 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z;
            } else {
                j11 = c7017y4.f23614a;
            }
            c25613qMo31819i.m31917Y(false);
            C25520F.m31681a(c25551t3.mo31680b(new C7017y(j11)), C1853i.m3073c(1588548870, true, new C0282E(c1852h), c25613qMo31819i), c25613qMo31819i, 56);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.m31917Y(true);
            c7017y5 = c7017y4;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Ba.h
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h2 = c1852h;
                    this.f1106a.m531e(interfaceC4280i, interfaceC5555R0, onClick, c7017y5, c1852h2, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0051  */
    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
    /* JADX WARN: Code duplicated, block: B:26:0x005a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0061  */
    /* JADX WARN: Code duplicated, block: B:32:0x0067  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0071  */
    /* JADX WARN: Code duplicated, block: B:39:0x0076  */
    /* JADX WARN: Code duplicated, block: B:41:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0082  */
    /* JADX WARN: Code duplicated, block: B:44:0x0085  */
    /* JADX WARN: Code duplicated, block: B:48:0x008d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0093  */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:55:0x009e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:74:0x0103  */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public final void m532f(final InterfaceC4280i interfaceC4280i, InterfaceC5555R0 interfaceC5555R0, final String contentDescription, final C9743d imageVector, C7017y c7017y, final InterfaceC21222a<Unit> onClick, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        InterfaceC5555R0 interfaceC5555R1;
        int i13;
        C7017y c7017y2;
        int i14;
        C7017y c7017y3;
        final InterfaceC5555R0 interfaceC5555R2;
        final C7017y c7017y4;
        C25550S0 c25550s0M31919a0;
        int i15;
        int i16;
        int i17;
        int i18;
        C19981l.m26525g(contentDescription, "contentDescription");
        C19981l.m26525g(imageVector, "imageVector");
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1019857736);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i19 = i11 & 2;
        if (i19 == 0) {
            if ((i10 & 48) == 0) {
                interfaceC5555R1 = interfaceC5555R0;
                i12 |= c25613qMo31819i.mo31809O(interfaceC5555R1) ? 32 : 16;
            }
            if ((i10 & C13449BR.showDescription) == 0) {
                if (c25613qMo31819i.mo31809O(contentDescription)) {
                    i18 = 256;
                } else {
                    i18 = 128;
                }
                i12 |= i18;
            }
            if ((i10 & 3072) == 0) {
                if (c25613qMo31819i.mo31809O(imageVector)) {
                    i17 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i17 = 1024;
                }
                i12 |= i17;
            }
            i13 = i11 & 16;
            if (i13 != 0) {
                if ((i10 & 24576) == 0) {
                    c7017y2 = c7017y;
                    if (c25613qMo31819i.mo31809O(c7017y2)) {
                        i14 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i14 = C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i14;
                }
                if ((196608 & i10) == 0) {
                    if (c25613qMo31819i.mo31797C(onClick)) {
                        i16 = 131072;
                    } else {
                        i16 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i16;
                }
                if ((1572864 & i10) == 0) {
                    if (c25613qMo31819i.mo31809O(this)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i12 |= i15;
                }
                if ((599187 & i12) == 599186 || !c25613qMo31819i.mo31820j()) {
                    if (i19 != 0) {
                        InterfaceC5555R0.f18900a.getClass();
                        interfaceC5555R1 = InterfaceC5555R0.b.f18906b;
                    }
                    if (i13 != 0) {
                        c7017y3 = null;
                    } else {
                        c7017y3 = c7017y2;
                    }
                    int i20 = (i12 & 14) | 24576 | (i12 & 112) | ((i12 >> 9) & 896);
                    int i21 = i12 >> 3;
                    InterfaceC5555R0 interfaceC5555R3 = interfaceC5555R1;
                    m531e(interfaceC4280i, interfaceC5555R3, onClick, c7017y3, C1853i.m3073c(-797628496, true, new c(imageVector, contentDescription), c25613qMo31819i), c25613qMo31819i, i20 | (i21 & 7168) | (i21 & 458752), 0);
                    interfaceC5555R2 = interfaceC5555R3;
                    c7017y4 = c7017y3;
                } else {
                    c25613qMo31819i.mo31803I();
                    interfaceC5555R2 = interfaceC5555R1;
                    c7017y4 = c7017y2;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Ba.e
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            InterfaceC21222a<Unit> interfaceC21222a = onClick;
                            this.f1080a.m532f(interfaceC4280i, interfaceC5555R2, contentDescription, imageVector, c7017y4, interfaceC21222a, (InterfaceC25604n) obj, iM16738m, i11);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i12 |= 24576;
            c7017y2 = c7017y;
            if ((196608 & i10) == 0) {
                if (c25613qMo31819i.mo31797C(onClick)) {
                    i16 = 131072;
                } else {
                    i16 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i16;
            }
            if ((1572864 & i10) == 0) {
                if (c25613qMo31819i.mo31809O(this)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i12 |= i15;
            }
            if ((599187 & i12) == 599186) {
                if (i19 != 0) {
                    InterfaceC5555R0.f18900a.getClass();
                    interfaceC5555R1 = InterfaceC5555R0.b.f18906b;
                }
                if (i13 != 0) {
                    c7017y3 = null;
                } else {
                    c7017y3 = c7017y2;
                }
                int i22 = (i12 & 14) | 24576 | (i12 & 112) | ((i12 >> 9) & 896);
                int i23 = i12 >> 3;
                InterfaceC5555R0 interfaceC5555R4 = interfaceC5555R1;
                m531e(interfaceC4280i, interfaceC5555R4, onClick, c7017y3, C1853i.m3073c(-797628496, true, new c(imageVector, contentDescription), c25613qMo31819i), c25613qMo31819i, i22 | (i23 & 7168) | (i23 & 458752), 0);
                interfaceC5555R2 = interfaceC5555R4;
                c7017y4 = c7017y3;
            } else {
                if (i19 != 0) {
                    InterfaceC5555R0.f18900a.getClass();
                    interfaceC5555R1 = InterfaceC5555R0.b.f18906b;
                }
                if (i13 != 0) {
                    c7017y3 = null;
                } else {
                    c7017y3 = c7017y2;
                }
                int i24 = (i12 & 14) | 24576 | (i12 & 112) | ((i12 >> 9) & 896);
                int i25 = i12 >> 3;
                InterfaceC5555R0 interfaceC5555R5 = interfaceC5555R1;
                m531e(interfaceC4280i, interfaceC5555R5, onClick, c7017y3, C1853i.m3073c(-797628496, true, new c(imageVector, contentDescription), c25613qMo31819i), c25613qMo31819i, i24 | (i25 & 7168) | (i25 & 458752), 0);
                interfaceC5555R2 = interfaceC5555R5;
                c7017y4 = c7017y3;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Ba.e
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        InterfaceC21222a<Unit> interfaceC21222a = onClick;
                        this.f1080a.m532f(interfaceC4280i, interfaceC5555R2, contentDescription, imageVector, c7017y4, interfaceC21222a, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 48;
        interfaceC5555R1 = interfaceC5555R0;
        if ((i10 & C13449BR.showDescription) == 0) {
            if (c25613qMo31819i.mo31809O(contentDescription)) {
                i18 = 256;
            } else {
                i18 = 128;
            }
            i12 |= i18;
        }
        if ((i10 & 3072) == 0) {
            if (c25613qMo31819i.mo31809O(imageVector)) {
                i17 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i17 = 1024;
            }
            i12 |= i17;
        }
        i13 = i11 & 16;
        if (i13 != 0) {
            if ((i10 & 24576) == 0) {
                c7017y2 = c7017y;
                if (c25613qMo31819i.mo31809O(c7017y2)) {
                    i14 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i14 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i14;
            }
            if ((196608 & i10) == 0) {
                if (c25613qMo31819i.mo31797C(onClick)) {
                    i16 = 131072;
                } else {
                    i16 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i16;
            }
            if ((1572864 & i10) == 0) {
                if (c25613qMo31819i.mo31809O(this)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i12 |= i15;
            }
            if ((599187 & i12) == 599186) {
                if (i19 != 0) {
                    InterfaceC5555R0.f18900a.getClass();
                    interfaceC5555R1 = InterfaceC5555R0.b.f18906b;
                }
                if (i13 != 0) {
                    c7017y3 = null;
                } else {
                    c7017y3 = c7017y2;
                }
                int i26 = (i12 & 14) | 24576 | (i12 & 112) | ((i12 >> 9) & 896);
                int i27 = i12 >> 3;
                InterfaceC5555R0 interfaceC5555R6 = interfaceC5555R1;
                m531e(interfaceC4280i, interfaceC5555R6, onClick, c7017y3, C1853i.m3073c(-797628496, true, new c(imageVector, contentDescription), c25613qMo31819i), c25613qMo31819i, i26 | (i27 & 7168) | (i27 & 458752), 0);
                interfaceC5555R2 = interfaceC5555R6;
                c7017y4 = c7017y3;
            } else {
                if (i19 != 0) {
                    InterfaceC5555R0.f18900a.getClass();
                    interfaceC5555R1 = InterfaceC5555R0.b.f18906b;
                }
                if (i13 != 0) {
                    c7017y3 = null;
                } else {
                    c7017y3 = c7017y2;
                }
                int i28 = (i12 & 14) | 24576 | (i12 & 112) | ((i12 >> 9) & 896);
                int i29 = i12 >> 3;
                InterfaceC5555R0 interfaceC5555R7 = interfaceC5555R1;
                m531e(interfaceC4280i, interfaceC5555R7, onClick, c7017y3, C1853i.m3073c(-797628496, true, new c(imageVector, contentDescription), c25613qMo31819i), c25613qMo31819i, i28 | (i29 & 7168) | (i29 & 458752), 0);
                interfaceC5555R2 = interfaceC5555R7;
                c7017y4 = c7017y3;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Ba.e
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        InterfaceC21222a<Unit> interfaceC21222a = onClick;
                        this.f1080a.m532f(interfaceC4280i, interfaceC5555R2, contentDescription, imageVector, c7017y4, interfaceC21222a, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 24576;
        c7017y2 = c7017y;
        if ((196608 & i10) == 0) {
            if (c25613qMo31819i.mo31797C(onClick)) {
                i16 = 131072;
            } else {
                i16 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i12 |= i16;
        }
        if ((1572864 & i10) == 0) {
            if (c25613qMo31819i.mo31809O(this)) {
                i15 = 1048576;
            } else {
                i15 = 524288;
            }
            i12 |= i15;
        }
        if ((599187 & i12) == 599186) {
            if (i19 != 0) {
                InterfaceC5555R0.f18900a.getClass();
                interfaceC5555R1 = InterfaceC5555R0.b.f18906b;
            }
            if (i13 != 0) {
                c7017y3 = null;
            } else {
                c7017y3 = c7017y2;
            }
            int i210 = (i12 & 14) | 24576 | (i12 & 112) | ((i12 >> 9) & 896);
            int i211 = i12 >> 3;
            InterfaceC5555R0 interfaceC5555R8 = interfaceC5555R1;
            m531e(interfaceC4280i, interfaceC5555R8, onClick, c7017y3, C1853i.m3073c(-797628496, true, new c(imageVector, contentDescription), c25613qMo31819i), c25613qMo31819i, i210 | (i211 & 7168) | (i211 & 458752), 0);
            interfaceC5555R2 = interfaceC5555R8;
            c7017y4 = c7017y3;
        } else {
            if (i19 != 0) {
                InterfaceC5555R0.f18900a.getClass();
                interfaceC5555R1 = InterfaceC5555R0.b.f18906b;
            }
            if (i13 != 0) {
                c7017y3 = null;
            } else {
                c7017y3 = c7017y2;
            }
            int i212 = (i12 & 14) | 24576 | (i12 & 112) | ((i12 >> 9) & 896);
            int i213 = i12 >> 3;
            InterfaceC5555R0 interfaceC5555R9 = interfaceC5555R1;
            m531e(interfaceC4280i, interfaceC5555R9, onClick, c7017y3, C1853i.m3073c(-797628496, true, new c(imageVector, contentDescription), c25613qMo31819i), c25613qMo31819i, i212 | (i213 & 7168) | (i213 & 458752), 0);
            interfaceC5555R2 = interfaceC5555R9;
            c7017y4 = c7017y3;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Ba.e
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC21222a<Unit> interfaceC21222a = onClick;
                    this.f1080a.m532f(interfaceC4280i, interfaceC5555R2, contentDescription, imageVector, c7017y4, interfaceC21222a, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m533g(InterfaceC4280i interfaceC4280i, InterfaceC5555R0 interfaceC5555R0, InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C0280C c0280c;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(463587639);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC5555R0) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            c0280c = this;
            i11 |= c25613qMo31819i.mo31809O(c0280c) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            c0280c = this;
        }
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            int i12 = i11 & 126;
            int i13 = i11 << 9;
            c0280c.m532f(interfaceC4280i, interfaceC5555R0, C4303q.m6520s(c25613qMo31819i, R.string.more_options), C23401f.m29694b(R.drawable.ic_navbar_platter_more, c25613qMo31819i, 54), null, interfaceC21222a, c25613qMo31819i, i12 | (458752 & i13) | (i13 & 3670016), 16);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C0307c(this, interfaceC4280i, interfaceC5555R0, interfaceC21222a, i10, 0);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m534h(InterfaceC25623t0 interfaceC25623t0, C0326l0 c0326l0, ArrayList arrayList, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1210128089);
        int i11 = i10 | (c25613qMo31819i.mo31809O(c0326l0) ? 32 : 16) | (c25613qMo31819i.mo31797C(arrayList) ? 256 : 128);
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            m528b(interfaceC25623t0, c0326l0, C1853i.m3073c(1747246853, true, new C0286I(arrayList, interfaceC25623t0), c25613qMo31819i), c25613qMo31819i, (i11 & 112) | 3462);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C0309d(this, interfaceC25623t0, c0326l0, arrayList, i10, 0);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m535i(final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        final C0280C c0280c;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-902832976);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(c1852h) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i12 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c0280c = this;
        } else {
            if (i13 != 0) {
                c1852h = null;
            }
            C1852h c1852h2 = c1852h;
            c0280c = this;
            c0280c.m538l(false, c1852h2, c25613qMo31819i, ((i12 << 3) & 112) | C13449BR.showMoreOptionsButton, 0);
            c1852h = c1852h2;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Ba.o
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h3 = c1852h;
                    int i14 = i11;
                    this.f1154a.m535i(c1852h3, (InterfaceC25604n) obj, iM16738m, i14);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public final void m536j(C6509L lazyListState, InterfaceC25604n interfaceC25604n, int i10) {
        C0280C c0280c;
        C19981l.m26525g(lazyListState, "lazyListState");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2006049820);
        int i11 = (c25613qMo31819i.mo31809O(lazyListState) ? 4 : 2) | i10;
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c0280c = this;
        } else {
            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            FloatingElementsViewModel floatingElementsViewModel = (FloatingElementsViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(FloatingElementsViewModel.class), interfaceC9169g0M29555a, interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i);
            c25613qMo31819i.mo31810P(893378155);
            boolean zMo31797C = ((i11 & 14) == 4) | c25613qMo31819i.mo31797C(floatingElementsViewModel);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new e(lazyListState, floatingElementsViewModel, null);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(lazyListState, (InterfaceC21237p) objMo31795A, c25613qMo31819i);
            boolean zBooleanValue = ((Boolean) C13012j.m16721f(floatingElementsViewModel.isPageTitleVisible(), Boolean.TRUE, c25613qMo31819i, 48).getValue()).booleanValue();
            c0280c = this;
            c0280c.m538l(zBooleanValue, null, c25613qMo31819i, C13449BR.showDescription, 2);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C0305b(i10, 0, c0280c, lazyListState);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public final void m537k(final C6924Z c6924z, C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        final C0280C c0280c;
        final C1852h c1852h2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1350075579);
        int i11 = (c25613qMo31819i.mo31809O(c6924z) ? 4 : 2) | i10;
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c0280c = this;
            c1852h2 = c1852h;
        } else {
            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            FloatingElementsViewModel floatingElementsViewModel = (FloatingElementsViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(FloatingElementsViewModel.class), interfaceC9169g0M29555a, interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i);
            c25613qMo31819i.mo31810P(893415531);
            boolean zMo31797C = ((i11 & 14) == 4) | c25613qMo31819i.mo31797C(floatingElementsViewModel);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C0289L(c6924z, floatingElementsViewModel, null);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(c6924z, (InterfaceC21237p) objMo31795A, c25613qMo31819i);
            boolean zBooleanValue = ((Boolean) C13012j.m16721f(floatingElementsViewModel.isPageTitleVisible(), Boolean.TRUE, c25613qMo31819i, 48).getValue()).booleanValue();
            c0280c = this;
            c1852h2 = c1852h;
            c0280c.m538l(zBooleanValue, c1852h2, c25613qMo31819i, C13449BR.textColorOverride, 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(c6924z, c1852h2, i10) { // from class: Ba.f

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C6924Z f1096b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C1852h f1097c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(C13449BR.thumbnailBGColor);
                    C6924Z c6924z2 = this.f1096b;
                    C1852h c1852h3 = this.f1097c;
                    this.f1095a.m537k(c6924z2, c1852h3, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m538l(final boolean z10, InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-77222132);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31813c(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC21237p) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            if (i13 != 0) {
                interfaceC21237p = null;
            }
            C1771S.m2999d(!z10, null, C1824p0.m3042e(null, 3), C1824p0.m3043f(C2128m.m3507d(), 2), null, C1853i.m3073c(489095140, true, new f(interfaceC21237p), c25613qMo31819i), c25613qMo31819i, 200064, 18);
        }
        final InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p2 = interfaceC21237p;
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Ba.t
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p3 = interfaceC21237p2;
                    this.f1170a.m538l(z10, interfaceC21237p3, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: m */
    public final void m539m(final String str, final C25665X c25665x, final int i10, InterfaceC25604n interfaceC25604n, final int i11) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-895927606);
        int i12 = (c25613qMo31819i.mo31809O(str) ? 4 : 2) | i11 | (c25613qMo31819i.mo31809O(c25665x) ? 32 : 16) | (c25613qMo31819i.mo31815e(i10) ? 256 : 128);
        if ((i12 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C3039p1 c3039p1M4849b = C3018i1.m4849b(c25613qMo31819i);
            InterfaceC4289c interfaceC4289c = (InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h);
            float f10 = f973d;
            int iMo6324x0 = interfaceC4289c.mo6324x0(f10) + i10;
            float fMo6312A1 = interfaceC4289c.mo6312A1(f972c);
            Integer numValueOf = Integer.valueOf(iMo6324x0);
            Float fValueOf = Float.valueOf(fMo6312A1);
            c25613qMo31819i.mo31810P(390129072);
            boolean zMo31809O = c25613qMo31819i.mo31809O(c3039p1M4849b) | c25613qMo31819i.mo31815e(iMo6324x0) | c25613qMo31819i.mo31814d(fMo6312A1);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = new g(c3039p1M4849b, iMo6324x0, fMo6312A1, null);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31753f(numValueOf, fValueOf, (InterfaceC21237p) objMo31795A, c25613qMo31819i);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            c25613qMo31819i.mo31810P(390155275);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new C0331q(0);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(aVar, (InterfaceC21233l) objMo31795A2);
            c25613qMo31819i.mo31810P(390158966);
            boolean zMo31809O2 = c25613qMo31819i.mo31809O(c3039p1M4849b) | c25613qMo31819i.mo31815e(iMo6324x0);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31809O2 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C0332r(iMo6324x0, 0, c3039p1M4849b);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM4848a = C3018i1.m4848a(C5662l.m8258c(interfaceC4280iM9336a, (InterfaceC21233l) objMo31795A3), c3039p1M4849b, 12);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.m8186g(f10), InterfaceC4274c.a.f14529j, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4848a, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            int i13 = (i12 & 112) | (i12 & 14) | C13449BR.showDescription;
            C0280C c0280c = f970a;
            c0280c.m540n(str, c25665x, c25613qMo31819i, i13);
            c0280c.m540n(str, c25665x, c25613qMo31819i, i13);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, c25665x, i10, i11) { // from class: Ba.s

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f1167b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C25665X f1168c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ int f1169d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(3073);
                    C25665X c25665x2 = this.f1168c;
                    int i14 = this.f1169d;
                    this.f1166a.m539m(this.f1167b, c25665x2, i14, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m540n(String str, C25665X c25665x, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-936089535);
        int i11 = i10 | (c25613qMo31819i.mo31809O(str) ? 4 : 2) | (c25613qMo31819i.mo31809O(c25665x) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            c25613q = c25613qMo31819i;
            C23995S5.m30325b(str, null, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 1, false, 1, 0, null, c25665x, c25613q, i11 & 14, ((i11 << 18) & 29360128) | 28032, 102394);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C0330p(this, str, c25665x, i10, 0);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m541o(InterfaceC4280i interfaceC4280i, InterfaceC5555R0 interfaceC5555R0, List<d> list, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        InterfaceC5555R0 interfaceC5555R1;
        int i12;
        List<d> list2;
        int i13;
        InterfaceC5555R0 interfaceC5555R2;
        final InterfaceC5555R0 interfaceC5555R3;
        final InterfaceC4280i interfaceC4280i2;
        final List<d> list3;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1225773186);
        int i14 = i10 | 6;
        int i15 = i11 & 2;
        if (i15 != 0) {
            i12 = i10 | 54;
            interfaceC5555R1 = interfaceC5555R0;
        } else {
            interfaceC5555R1 = interfaceC5555R0;
            i12 = i14 | (c25613qMo31819i.mo31809O(interfaceC5555R1) ? 32 : 16);
        }
        int i16 = i11 & 4;
        if (i16 != 0) {
            i13 = i12 | C13449BR.showDescription;
            list2 = list;
        } else {
            list2 = list;
            i13 = i12 | (c25613qMo31819i.mo31797C(list2) ? 256 : 128);
        }
        if ((i13 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC4280i2 = interfaceC4280i;
            interfaceC5555R3 = interfaceC5555R1;
            list3 = list2;
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            if (i15 != 0) {
                InterfaceC5555R0.f18900a.getClass();
                interfaceC5555R2 = InterfaceC5555R0.b.f18906b;
            } else {
                interfaceC5555R2 = interfaceC5555R1;
            }
            List<d> list4 = i16 != 0 ? null : list2;
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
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
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c25613qMo31819i.mo31810P(408363537);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C0558f.m1093h(Boolean.FALSE);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(aVar, C0953M.m1665f(c25613qMo31819i, R.dimen.profile_foryou));
            c25613qMo31819i.mo31810P(408370743);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new C0319i(interfaceC25623t0, 0);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC5555R0 interfaceC5555R4 = interfaceC5555R2;
            C0280C c0280c = f970a;
            c0280c.m533g(interfaceC4280iM8203n, interfaceC5555R4, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, (i13 & 112) | 3456);
            c0280c.m542p(interfaceC25623t0, list4, c25613qMo31819i, ((i13 >> 3) & 112) | C13449BR.showMoreOptionsButton);
            c25613qMo31819i.m31917Y(true);
            interfaceC5555R3 = interfaceC5555R4;
            interfaceC4280i2 = aVar;
            list3 = list4;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(interfaceC4280i2, interfaceC5555R3, list3, i10, i11) { // from class: Ba.j

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC4280i f1121b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC5555R0 f1122c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ List f1123d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ int f1124e;

                {
                    this.f1124e = i11;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(3073);
                    List<C0280C.d> list5 = this.f1123d;
                    int i17 = this.f1124e;
                    this.f1120a.m541o(this.f1121b, this.f1122c, list5, (InterfaceC25604n) obj, iM16738m, i17);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public final void m542p(InterfaceC25623t0 interfaceC25623t0, final List list, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        final C0280C c0280c;
        final InterfaceC25623t0 interfaceC25623t1;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(461435393);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC25623t0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(list) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(this) ? 256 : 128;
        }
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c0280c = this;
            interfaceC25623t1 = interfaceC25623t0;
        } else {
            Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            boolean zBooleanValue = ((Boolean) interfaceC25623t0.getValue()).booleanValue();
            c25613qMo31819i.mo31810P(395436314);
            boolean zMo31813c = c25613qMo31819i.mo31813c(zBooleanValue);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31813c || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = Boolean.valueOf(C0767v.m1394e().m26791a().isLoggedIn());
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            boolean zBooleanValue2 = ((Boolean) objMo31795A).booleanValue();
            c25613qMo31819i.m31917Y(false);
            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC23015a defaultViewModelCreationExtras = interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
            c0280c = this;
            interfaceC25623t1 = interfaceC25623t0;
            c0280c.m528b(interfaceC25623t1, (C0326l0) C13012j.m16722g(((FloatingElementsViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(FloatingElementsViewModel.class), interfaceC9169g0M29555a, defaultViewModelCreationExtras, c25613qMo31819i)).getFloatingElementColorScheme(), c25613qMo31819i).getValue(), C1853i.m3073c(-789415339, true, new C0296T(list, context, zBooleanValue2), c25613qMo31819i), c25613qMo31819i, (i11 & 14) | C13449BR.showDescription | ((i11 << 3) & 7168));
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Ba.n
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC25623t0 interfaceC25623t2 = interfaceC25623t1;
                    List list2 = list;
                    this.f1150a.m542p(interfaceC25623t2, list2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: Ba.C$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final String f984a;

        /* JADX INFO: renamed from: b */
        public final int f985b;

        /* JADX INFO: renamed from: c */
        public final C7017y f986c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC21233l<InterfaceC20458A, Unit> f987d;

        /* JADX INFO: renamed from: e */
        public final InterfaceC21222a<Unit> f988e;

        public d() {
            throw null;
        }

        public d(String contentDescription, int i10, C7017y c7017y, InterfaceC21233l interfaceC21233l, InterfaceC21222a onClick) {
            C19981l.m26525g(contentDescription, "contentDescription");
            C19981l.m26525g(onClick, "onClick");
            this.f984a = contentDescription;
            this.f985b = i10;
            this.f986c = c7017y;
            this.f987d = interfaceC21233l;
            this.f988e = onClick;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return C19981l.m26521c(this.f984a, dVar.f984a) && this.f985b == dVar.f985b && C19981l.m26521c(this.f986c, dVar.f986c) && C19981l.m26521c(this.f987d, dVar.f987d) && C19981l.m26521c(this.f988e, dVar.f988e);
        }

        public final int hashCode() {
            int iM3470a = C2084W.m3470a(this.f985b, this.f984a.hashCode() * 31, 31);
            C7017y c7017y = this.f986c;
            int iHashCode = (iM3470a + (c7017y == null ? 0 : Long.hashCode(c7017y.f23614a))) * 31;
            InterfaceC21233l<InterfaceC20458A, Unit> interfaceC21233l = this.f987d;
            return this.f988e.hashCode() + ((iHashCode + (interfaceC21233l != null ? interfaceC21233l.hashCode() : 0)) * 31);
        }

        public final String toString() {
            return "OptionMenuItem(contentDescription=" + this.f984a + ", iconResourceId=" + this.f985b + ", overrideTint=" + this.f986c + ", onOffsetAndSizeStateChange=" + this.f987d + ", onClick=" + this.f988e + ")";
        }

        public /* synthetic */ d(String str, int i10, C7017y c7017y, InterfaceC21233l interfaceC21233l, InterfaceC21222a interfaceC21222a, int i11) {
            this(str, i10, (i11 & 4) != 0 ? null : c7017y, (i11 & 8) != 0 ? null : interfaceC21233l, interfaceC21222a);
        }
    }
}
