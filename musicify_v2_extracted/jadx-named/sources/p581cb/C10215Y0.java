package p581cb;

import ai.C8537n;
import ai.C8541r;
import android.content.res.Resources;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.social.viewmodel.AbstractC15304c;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p032Ba.C0280C;
import p048C4.C0558f;
import p089E1.C0953M;
import p149Gj.C1708A;
import p149Gj.C1709B;
import p149Gj.C1715f;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2084W;
import p195J3.C2444A;
import p195J3.C2533x;
import p212K.C2949E;
import p212K.C2980U;
import p212K.C3058w;
import p228Kf.C3300f;
import p273N.C3775e;
import p274N0.C3791g;
import p279N5.C3864T;
import p292Nj.InterfaceC4052G;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p355Qj.C4877m0;
import p355Qj.InterfaceC4866h;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p389Sb.C6157v;
import p389Sb.C6166w1;
import p389Sb.EnumC6154u3;
import p397T.C6218a;
import p418U.C6509L;
import p418U.C6512O;
import p418U.C6517c;
import p418U.InterfaceC6502E;
import p418U.InterfaceC6518d;
import p437V.C6911L;
import p437V.C6924Z;
import p437V.C6930c0;
import p437V.C6936h;
import p437V.InterfaceC6912M;
import p437V.InterfaceC6927b;
import p437V.InterfaceC6950v;
import p438V0.AbstractC7014v;
import p438V0.C6981a0;
import p438V0.C7017y;
import p466W8.EnumC7427d;
import p477X.C7540c;
import p503Y5.C7935r;
import p529Zb.InterfaceC8260g;
import p539a0.C8364g;
import p539a0.C8365h;
import p568bc.C9916a;
import p568bc.C9922g;
import p592d1.InterfaceC18030a;
import p602db.C18081g;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20527k;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;
import p808p1.C21471o0;
import p888u1.C23396a;
import p920w0.C23880C1;
import p920w0.C23995S5;
import p920w0.C24218w3;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25545P0;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: cb.Y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C10215Y0 {

    /* JADX INFO: renamed from: cb.Y0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.screens.SocialRoomScreenKt$LoadMoreEffect$1$1", m24904f = "SocialRoomScreen.kt", m24905l = {C13449BR.isAvailable}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f37416a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21222a<Integer> f37417b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f37418c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC21222a<Unit> f37419d;

        /* JADX INFO: renamed from: cb.Y0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26136a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ int f37420a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC21222a<Unit> f37421b;

            public C26136a(int i10, InterfaceC21222a<Unit> interfaceC21222a) {
                this.f37420a = i10;
                this.f37421b = interfaceC21222a;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                if (((Number) obj).intValue() >= this.f37420a - 6) {
                    this.f37421b.invoke();
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC21222a<Integer> interfaceC21222a, int i10, InterfaceC21222a<Unit> interfaceC21222a2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f37417b = interfaceC21222a;
            this.f37418c = i10;
            this.f37419d = interfaceC21222a2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f37417b, this.f37418c, this.f37419d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f37416a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4877m0 c4877m0M1097l = C0558f.m1097l(this.f37417b);
                C26136a c26136a = new C26136a(this.f37418c, this.f37419d);
                this.f37416a = 1;
                if (c4877m0M1097l.collect(c26136a, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: cb.Y0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f37422a;

        public b(String str) {
            this.f37422a = str;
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
                C0280C.f970a.m530d(this.f37422a, 0, interfaceC25604n2, C13449BR.showDescription, 2);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: cb.Y0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21233l<String, Unit> f37423a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C18081g f37424b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC21233l<? super String, Unit> interfaceC21233l, C18081g c18081g) {
            this.f37423a = interfaceC21233l;
            this.f37424b = c18081g;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            this.f37423a.invoke(this.f37424b.f58221a);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: cb.Y0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21237p<Integer, List<? extends MediaEntity>, Unit> f37425a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f37426b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC15304c f37427c;

        /* JADX WARN: Multi-variable type inference failed */
        public d(InterfaceC21237p<? super Integer, ? super List<? extends MediaEntity>, Unit> interfaceC21237p, int i10, AbstractC15304c abstractC15304c) {
            this.f37425a = interfaceC21237p;
            this.f37426b = i10;
            this.f37427c = abstractC15304c;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            this.f37425a.invoke(Integer.valueOf(this.f37426b), ((AbstractC15304c.e) this.f37427c).f51890b);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: cb.Y0$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21233l<C18081g, Unit> f37428a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C18081g f37429b;

        /* JADX WARN: Multi-variable type inference failed */
        public e(InterfaceC21233l<? super C18081g, Unit> interfaceC21233l, C18081g c18081g) {
            this.f37428a = interfaceC21233l;
            this.f37429b = c18081g;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            this.f37428a.invoke(this.f37429b);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: cb.Y0$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements InterfaceC21238q<InterfaceC6950v, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f37430a;

        public f(String str) {
            this.f37430a = str;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6950v interfaceC6950v, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6950v item = interfaceC6950v;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C0280C.f970a.m530d(this.f37430a, 0, interfaceC25604n2, C13449BR.showDescription, 2);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: cb.Y0$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements InterfaceC21239r<InterfaceC6950v, Integer, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC15304c f37431a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21238q<Integer, List<? extends MediaEntity>, ClickEvent.ClickTargetType, Unit> f37432b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21237p<Integer, List<? extends MediaEntity>, Unit> f37433c;

        /* JADX WARN: Multi-variable type inference failed */
        public g(AbstractC15304c abstractC15304c, InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> interfaceC21238q, InterfaceC21237p<? super Integer, ? super List<? extends MediaEntity>, Unit> interfaceC21237p) {
            this.f37431a = abstractC15304c;
            this.f37432b = interfaceC21238q;
            this.f37433c = interfaceC21237p;
        }

        @Override // p803oi.InterfaceC21239r
        public final Unit invoke(InterfaceC6950v interfaceC6950v, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
            InterfaceC6950v items = interfaceC6950v;
            int iIntValue = num.intValue();
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue2 = num2.intValue();
            C19981l.m26525g(items, "$this$items");
            if ((iIntValue2 & 48) == 0) {
                iIntValue2 |= interfaceC25604n2.mo31815e(iIntValue) ? 32 : 16;
            }
            if ((iIntValue2 & C13449BR.footerAction) == 144 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                ((InterfaceC8260g) interfaceC25604n2.mo31835y(C5068n.f17229h)).mo6746a(InterfaceC4280i.a.f14547a, iIntValue, ((AbstractC15304c.a) this.f37431a).f51885a, EnumC7427d.Stacked, false, null, this.f37432b, this.f37433c, false, interfaceC25604n2, (iIntValue2 & 112) | 100887558);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: cb.Y0$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21222a<Unit> f37434a;

        public h(InterfaceC21222a<Unit> interfaceC21222a) {
            this.f37434a = interfaceC21222a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C0280C.f970a.m527a(null, null, null, this.f37434a, interfaceC25604n2, 24576, 7);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: cb.Y0$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements InterfaceC21233l<Integer, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C10211W0 f37435a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ List f37436b;

        public i(C10211W0 c10211w0, List list) {
            this.f37435a = c10211w0;
            this.f37436b = list;
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Integer num) {
            int iIntValue = num.intValue();
            return this.f37435a.invoke(Integer.valueOf(iIntValue), this.f37436b.get(iIntValue));
        }
    }

    /* JADX INFO: renamed from: cb.Y0$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j implements InterfaceC21233l<Integer, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List f37437a;

        public j(List list) {
            this.f37437a = list;
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Integer num) {
            this.f37437a.get(num.intValue());
            return null;
        }
    }

    /* JADX INFO: renamed from: cb.Y0$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements InterfaceC21239r<InterfaceC6518d, Integer, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List f37438a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC15304c f37439b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21233l f37440c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC21237p f37441d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC21233l f37442e;

        public k(List list, AbstractC15304c abstractC15304c, InterfaceC21233l interfaceC21233l, InterfaceC21237p interfaceC21237p, InterfaceC21233l interfaceC21233l2) {
            this.f37438a = list;
            this.f37439b = abstractC15304c;
            this.f37440c = interfaceC21233l;
            this.f37441d = interfaceC21237p;
            this.f37442e = interfaceC21233l2;
        }

        @Override // p803oi.InterfaceC21239r
        public final Unit invoke(InterfaceC6518d interfaceC6518d, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
            int i10;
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
            boolean z10 = true;
            if (interfaceC25604n2.mo31829s(i10 & 1, (i10 & C13449BR.forceLyricsButtonEnabled) != 146)) {
                C18081g c18081g = (C18081g) this.f37438a.get(iIntValue);
                interfaceC25604n2.mo31810P(-27546739);
                AbstractC15304c abstractC15304c = this.f37439b;
                boolean z11 = iIntValue < C10076o.m14389s(((AbstractC15304c.e) abstractC15304c).f51889a);
                interfaceC25604n2.mo31810P(-1524904053);
                InterfaceC21233l interfaceC21233l = this.f37440c;
                boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21233l) | interfaceC25604n2.mo31809O(c18081g);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (zMo31809O || objMo31795A == c26305a) {
                    objMo31795A = new c(interfaceC21233l, c18081g);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(-1524901731);
                InterfaceC21237p interfaceC21237p = this.f37441d;
                boolean zMo31809O2 = interfaceC25604n2.mo31809O(interfaceC21237p);
                if ((((i10 & 112) ^ 48) <= 32 || !interfaceC25604n2.mo31815e(iIntValue)) && (i10 & 48) != 32) {
                    z10 = false;
                }
                boolean zMo31809O3 = zMo31809O2 | z10 | interfaceC25604n2.mo31809O(abstractC15304c);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31809O3 || objMo31795A2 == c26305a) {
                    objMo31795A2 = new d(interfaceC21237p, iIntValue, abstractC15304c);
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A2;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(-1524898775);
                InterfaceC21233l interfaceC21233l2 = this.f37442e;
                boolean zMo31809O4 = interfaceC25604n2.mo31809O(interfaceC21233l2) | interfaceC25604n2.mo31809O(c18081g);
                Object objMo31795A3 = interfaceC25604n2.mo31795A();
                if (zMo31809O4 || objMo31795A3 == c26305a) {
                    objMo31795A3 = new e(interfaceC21233l2, c18081g);
                    interfaceC25604n2.mo31830t(objMo31795A3);
                }
                interfaceC25604n2.mo31804J();
                C10215Y0.m14722d(c18081g, z11, interfaceC21222a, interfaceC21222a2, (InterfaceC21222a) objMo31795A3, interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31803I();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: cb.Y0$l */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class l {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f37443a;

        static {
            int[] iArr = new int[SocialProfileStatus.values().length];
            try {
                iArr[SocialProfileStatus.PROFILE_FOLLOWING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SocialProfileStatus.PROFILE_FOLLOW_REQUESTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f37443a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m14719a(final SocialProfileStatus socialProfileStatus, final InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        String strM3471c;
        EnumC6154u3 enumC6154u3;
        Pair pair;
        InterfaceC4280i interfaceC4280iM4886b;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1725387272);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(socialProfileStatus) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            C25519E1 c25519e1 = C5068n.f17225d;
            long j10 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36199i;
            int[] iArr = l.f37443a;
            int i12 = iArr[socialProfileStatus.ordinal()];
            if (i12 != 1) {
                strM3471c = i12 != 2 ? C2084W.m3471c(c25613qMo31819i, -1977278351, R.string.social_profile_state_not_following, c25613qMo31819i, false) : C2084W.m3471c(c25613qMo31819i, -1977280876, R.string.social_profile_state_follow_requested, c25613qMo31819i, false);
            } else {
                strM3471c = C2084W.m3471c(c25613qMo31819i, -1977284467, R.string.social_profile_state_following, c25613qMo31819i, false);
            }
            int i13 = iArr[socialProfileStatus.ordinal()];
            if (i13 != 1) {
                enumC6154u3 = i13 != 2 ? EnumC6154u3.Filled : EnumC6154u3.OutlinedSecondary;
            } else {
                enumC6154u3 = EnumC6154u3.OutlinedKey;
            }
            c25613qMo31819i.mo31810P(-1977266056);
            if (enumC6154u3 == EnumC6154u3.Filled) {
                pair = new Pair(new C7017y(C7017y.f23608e), null);
            } else if (enumC6154u3 == EnumC6154u3.OutlinedKey) {
                pair = new Pair(new C7017y(j10), new C7017y(j10));
            } else {
                if (enumC6154u3 != EnumC6154u3.OutlinedSecondary) {
                    throw new C8537n();
                }
                pair = new Pair(new C7017y(((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36161A), new C7017y(((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36161A));
            }
            c25613qMo31819i.m31917Y(false);
            long j11 = ((C7017y) pair.component1()).f23614a;
            C7017y c7017y = (C7017y) pair.component2();
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            float f10 = C10169B.f37240i;
            InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(aVar, C8365h.m10884a(f10));
            if (c7017y != null) {
                interfaceC4280iM4886b = C2949E.m4782a(C10169B.f37241j, c7017y.f23614a, aVar, C8365h.m10884a(f10));
            } else {
                interfaceC4280iM4886b = C3058w.m4886b(aVar, j10, C6981a0.f23513a);
            }
            InterfaceC4280i interfaceC4280iM8149g = C5550O0.m8149g(C2980U.m4801c(interfaceC4280iM5179f.mo6436d1(interfaceC4280iM4886b), false, null, null, interfaceC21222a, 15), C10169B.f37242k, C10169B.f37243l);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8149g, c25613qMo31819i);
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
            C23995S5.m30325b(strM3471c, null, j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36270x.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 24576, 114682);
            c25613q = c25613qMo31819i;
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: cb.R0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C10215Y0.m14719a(socialProfileStatus, interfaceC21222a, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m14720b(final int i10, final InterfaceC21222a<Integer> interfaceC21222a, final InterfaceC21222a<Unit> interfaceC21222a2, InterfaceC25604n interfaceC25604n, final int i11) {
        int i12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(129195190);
        if ((i11 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31815e(i10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC21222a2) ? 256 : 128;
        }
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Integer numValueOf = Integer.valueOf(i10);
            c25613qMo31819i.mo31810P(1189572847);
            boolean z10 = ((i12 & 14) == 4) | ((i12 & 112) == 32) | ((i12 & 896) == 256);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new a(interfaceC21222a, i10, interfaceC21222a2, null);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(numValueOf, (InterfaceC21237p) objMo31795A, c25613qMo31819i);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: cb.V0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    C10215Y0.m14720b(i10, interfaceC21222a, interfaceC21222a2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m14721c(String str, String str2, InterfaceC25604n interfaceC25604n, int i10) {
        String strValueOf;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1432993196);
        int i11 = (c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(str2) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(aVar, C10169B.f37235d);
            C8364g c8364g = C8365h.f29043a;
            InterfaceC4280i interfaceC4280iM4885a = C3058w.m4885a(C3300f.m5179f(interfaceC4280iM8203n, c8364g), AbstractC7014v.a.m9464g(C10076o.m14390t(new C7017y(C23396a.m29690a(c25613qMo31819i, R.color.monogram_gradient_end)), new C7017y(C23396a.m29690a(c25613qMo31819i, R.color.monogram_gradient_start))), 0.0f, 0.0f, 14), null, 6);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4885a, c25613qMo31819i);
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
            if (str2 != null) {
                c25613qMo31819i.mo31810P(-399138979);
                C7935r.m10399b(str2, null, C3300f.m5179f(C5589f1.m8193d(aVar, 1.0f), c8364g), InterfaceC20527k.a.f66630a, null, c25613qMo31819i, ((i11 >> 3) & 14) | 1572912, 4024);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(-398851857);
                List listM2870a0 = C1708A.m2870a0(C1708A.m2880k0(str).toString(), new String[]{" "}, 6);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listM2870a0) {
                    if (((String) obj).length() > 0) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.size() >= 2) {
                    char upperCase = Character.toUpperCase(C1709B.m2883n0((CharSequence) arrayList.get(0)));
                    char upperCase2 = Character.toUpperCase(C1709B.m2883n0((CharSequence) arrayList.get(1)));
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(upperCase);
                    sb2.append(upperCase2);
                    strValueOf = sb2.toString();
                } else {
                    strValueOf = arrayList.size() == 1 ? String.valueOf(Character.toUpperCase(C1709B.m2883n0((CharSequence) arrayList.get(0)))) : "";
                }
                C23995S5.m30325b(strValueOf, null, C7017y.f23608e, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36255i.m24823d(c25613qMo31819i), c25613qMo31819i, C13449BR.showDescription, 0, 131066);
                c25613qMo31819i.m31917Y(false);
            }
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C3775e(i10, 1, str, str2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m14722d(final C18081g c18081g, final boolean z10, final InterfaceC21222a<Unit> interfaceC21222a, final InterfaceC21222a<Unit> interfaceC21222a2, final InterfaceC21222a<Unit> interfaceC21222a3, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1722501069);
        int i11 = i10 | (c25613qMo31819i.mo31809O(c18081g) ? 4 : 2) | (c25613qMo31819i.mo31813c(z10) ? 32 : 16) | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 256 : 128) | (c25613qMo31819i.mo31797C(interfaceC21222a2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(interfaceC21222a3) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ);
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC18030a interfaceC18030a = (InterfaceC18030a) c25613qMo31819i.mo31835y(C21471o0.f69655l);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C5584e.l lVar = C5584e.f18974c;
            C4276e.a aVar2 = InterfaceC4274c.a.f14532m;
            C5647z c5647zM8244a = C5641x.m8244a(lVar, aVar2, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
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
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar, 1.0f);
            c25613qMo31819i.mo31810P(-1907216485);
            boolean zMo31797C = c25613qMo31819i.mo31797C(interfaceC18030a) | ((i11 & 7168) == 2048);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C3791g(interfaceC18030a, 1, interfaceC21222a2);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM4803e = C2980U.m4803e(interfaceC4280iM8194e, (InterfaceC21222a) objMo31795A, interfaceC21222a);
            float f10 = C10169B.f37232a;
            InterfaceC4280i interfaceC4280iM8149g = C5550O0.m8149g(interfaceC4280iM4803e, f10, C10169B.f37234c);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8149g, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            m14721c(c18081g.f58222b, c18081g.f58224d, c25613qMo31819i, 0);
            float f11 = C10169B.f37236e;
            C0953M.m1662c(C5589f1.m8208s(aVar, f11), c25613qMo31819i);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C5642x0 c5642x0 = new C5642x0(1.0f, true);
            C5647z c5647zM8244a2 = C5641x.m8244a(lVar, aVar2, c25613qMo31819i, 0);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(c5642x0, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a2, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode3, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613qMo31819i);
            C25519E1 c25519e1 = C5068n.f17226e;
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36260n.m24823d(c25613qMo31819i);
            C25519E1 c25519e2 = C5068n.f17225d;
            C23995S5.m30325b(c18081g.f58222b, null, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, c25665xM24823d, c25613qMo31819i, 0, 24960, 110586);
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.mo31810P(836920709);
            String str = c18081g.f58223c;
            if (str != null && str.length() != 0) {
                C23995S5.m30325b("@".concat(str), null, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36266t.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 24960, 110586);
                c25613qMo31819i = c25613qMo31819i;
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.mo31810P(-1911913049);
            SocialProfileStatus socialProfileStatus = c18081g.f58226f;
            if (socialProfileStatus != null && socialProfileStatus != SocialProfileStatus.PROFILE_SELF) {
                C0953M.m1662c(C5589f1.m8208s(aVar, C10169B.f37237f), c25613qMo31819i);
                m14719a(socialProfileStatus, interfaceC21222a3, c25613qMo31819i, (i11 >> 9) & 112);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.mo31810P(-1907161826);
            if (z10) {
                C23880C1.m30274a(C5550O0.m8152j(aVar, f10 + C10169B.f37235d + f11, 0.0f, 0.0f, 0.0f, 14), 0.0f, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36167G, c25613qMo31819i, 6, 2);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(z10, interfaceC21222a, interfaceC21222a2, interfaceC21222a3, i10) { // from class: cb.X0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ boolean f37410b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21222a f37411c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21222a f37412d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC21222a f37413e;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21222a interfaceC21222a4 = this.f37412d;
                    InterfaceC21222a interfaceC21222a5 = this.f37413e;
                    C10215Y0.m14722d(this.f37409a, this.f37410b, this.f37411c, interfaceC21222a4, interfaceC21222a5, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m14723e(String title, final AbstractC15304c uiState, InterfaceC21222a<Unit> interfaceC21222a, final InterfaceC21233l<? super String, Unit> onPersonClick, final InterfaceC21237p<? super Integer, ? super List<? extends MediaEntity>, Unit> onPersonLongClick, final InterfaceC21233l<? super C18081g, Unit> onFollowToggle, InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onContentClick, InterfaceC21237p<? super Integer, ? super List<? extends MediaEntity>, Unit> interfaceC21237p, final InterfaceC21222a<Unit> onLoadMore, InterfaceC25604n interfaceC25604n, final int i10) {
        final String str;
        final InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> interfaceC21238q;
        InterfaceC21222a<Unit> onBack = interfaceC21222a;
        final InterfaceC21237p<? super Integer, ? super List<? extends MediaEntity>, Unit> onContentLongClick = interfaceC21237p;
        C19981l.m26525g(title, "title");
        C19981l.m26525g(uiState, "uiState");
        C19981l.m26525g(onBack, "onBack");
        C19981l.m26525g(onPersonClick, "onPersonClick");
        C19981l.m26525g(onPersonLongClick, "onPersonLongClick");
        C19981l.m26525g(onFollowToggle, "onFollowToggle");
        C19981l.m26525g(onContentClick, "onContentClick");
        C19981l.m26525g(onContentLongClick, "onContentLongClick");
        C19981l.m26525g(onLoadMore, "onLoadMore");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1803532590);
        int i11 = i10 | (c25613qMo31819i.mo31809O(title) ? 4 : 2) | (c25613qMo31819i.mo31809O(uiState) ? 32 : 16) | (c25613qMo31819i.mo31797C(onBack) ? 256 : 128) | (c25613qMo31819i.mo31797C(onPersonClick) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(onPersonLongClick) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31797C(onFollowToggle) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31797C(onContentClick) ? 1048576 : 524288) | (c25613qMo31819i.mo31797C(onContentLongClick) ? 8388608 : 4194304) | (c25613qMo31819i.mo31797C(onLoadMore) ? 67108864 : 33554432);
        if ((38347923 & i11) == 38347922 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            str = title;
            interfaceC21238q = onContentClick;
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C5589f1.m8193d(aVar, 1.0f), C23396a.m29690a(c25613qMo31819i, R.color.background_color), C6981a0.f23513a);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4886b, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            C6157v.f20766a.getClass();
            C5559T0 c5559t0M8447g = C6157v.m8447g(false, c25613qMo31819i, 54, 0);
            C5559T0 c5559t0M8444d = C6157v.m8444d(0.0f, c25613qMo31819i, 48, 1);
            C20704w c20704wM2927m = C1715f.m2927m(c25613qMo31819i);
            if (uiState instanceof AbstractC15304c.d) {
                c25613qMo31819i.mo31810P(-1172226443);
                InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
                InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8193d, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
                C24218w3.m30442a(null, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J, 0.0f, 0L, 0, 0.0f, c25613qMo31819i, 0, 61);
                c25613qMo31819i.m31917Y(true);
                c25613qMo31819i.m31917Y(false);
                interfaceC21238q = onContentClick;
                onContentLongClick = interfaceC21237p;
                str = title;
            } else {
                boolean z10 = uiState instanceof AbstractC15304c.e;
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                float f10 = c5559t0M8447g.f18912c;
                float f11 = c5559t0M8444d.f18914e;
                if (z10) {
                    c25613qMo31819i.mo31810P(-1171929556);
                    C6509L c6509lM8762a = C6512O.m8762a(0, c25613qMo31819i, 3);
                    int size = ((AbstractC15304c.e) uiState).f51889a.size();
                    c25613qMo31819i.mo31810P(1347673728);
                    boolean zMo31809O = c25613qMo31819i.mo31809O(c6509lM8762a);
                    Object objMo31795A = c25613qMo31819i.mo31795A();
                    if (zMo31809O || objMo31795A == c26305a) {
                        objMo31795A = new C3864T(c6509lM8762a, 3);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    m14720b(size, (InterfaceC21222a) objMo31795A, onLoadMore, c25613qMo31819i, (i11 >> 18) & 896);
                    InterfaceC4280i interfaceC4280iM2925k = C1715f.m2925k(C5589f1.m8193d(aVar, 1.0f), c20704wM2927m, 0.0f, 6);
                    C5559T0 c5559t0M8144b = C5550O0.m8144b(0.0f, f10, 0.0f, f11 + C10169B.f37233b, 5);
                    c25613qMo31819i.mo31810P(1347690611);
                    boolean z11 = ((i11 & 14) == 4) | ((i11 & 112) == 32) | ((i11 & 7168) == 2048) | ((57344 & i11) == 16384) | ((458752 & i11) == 131072);
                    Object objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (z11 || objMo31795A2 == c26305a) {
                        str = title;
                        InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: cb.S0
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj) {
                                InterfaceC6502E LazyColumn = (InterfaceC6502E) obj;
                                C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                                InterfaceC6502E.m8744f(LazyColumn, "room_title", new C1852h(-778751402, new C10215Y0.b(str), true), 2);
                                AbstractC15304c abstractC15304c = uiState;
                                List<C18081g> list = ((AbstractC15304c.e) abstractC15304c).f51889a;
                                C10211W0 c10211w0 = new C10211W0();
                                LazyColumn.mo8745b(list.size(), new C10215Y0.i(c10211w0, list), new C10215Y0.j(list), new C1852h(2039820996, new C10215Y0.k(list, abstractC15304c, onPersonClick, onPersonLongClick, onFollowToggle), true));
                                return Unit.f64582a;
                            }
                        };
                        c25613qMo31819i.mo31830t(interfaceC21233l);
                        objMo31795A2 = interfaceC21233l;
                    } else {
                        str = title;
                    }
                    c25613qMo31819i.m31917Y(false);
                    C6517c.m8768a(interfaceC4280iM2925k, c6509lM8762a, c5559t0M8144b, null, null, null, false, null, (InterfaceC21233l) objMo31795A2, c25613qMo31819i, 0, 504);
                    c25613qMo31819i.m31917Y(false);
                    interfaceC21238q = onContentClick;
                    onContentLongClick = interfaceC21237p;
                } else {
                    str = title;
                    if (uiState instanceof AbstractC15304c.a) {
                        c25613qMo31819i.mo31810P(-1170526403);
                        C6924Z c6924zM9323a = C6930c0.m9323a(c25613qMo31819i);
                        int size2 = ((AbstractC15304c.a) uiState).f51885a.size();
                        c25613qMo31819i.mo31810P(1347718400);
                        boolean zMo31809O2 = c25613qMo31819i.mo31809O(c6924zM9323a);
                        Object objMo31795A3 = c25613qMo31819i.mo31795A();
                        if (zMo31809O2 || objMo31795A3 == c26305a) {
                            objMo31795A3 = new C6166w1(c6924zM9323a, 2);
                            c25613qMo31819i.mo31830t(objMo31795A3);
                        }
                        c25613qMo31819i.m31917Y(false);
                        m14720b(size2, (InterfaceC21222a) objMo31795A3, onLoadMore, c25613qMo31819i, (i11 >> 18) & 896);
                        InterfaceC6927b.a aVar3 = new InterfaceC6927b.a(((Resources) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30410c)).getInteger(R.integer.grid_b_column_count));
                        InterfaceC4280i interfaceC4280iM2925k2 = C1715f.m2925k(C5589f1.m8193d(aVar, 1.0f), c20704wM2927m, 0.0f, 6);
                        float f12 = C10169B.f37238g;
                        C5559T0 c5559t0 = new C5559T0(f12, f10, f12, f11 + f12);
                        C5584e.k kVar = C5584e.f18972a;
                        float f13 = C10169B.f37239h;
                        C5584e.j jVarM8186g = C5584e.m8186g(f13);
                        C5584e.j jVarM8186g2 = C5584e.m8186g(f13);
                        c25613qMo31819i.mo31810P(1347749793);
                        boolean z12 = ((i11 & 14) == 4) | ((i11 & 112) == 32) | ((i11 & 3670016) == 1048576) | ((i11 & 29360128) == 8388608);
                        Object objMo31795A4 = c25613qMo31819i.mo31795A();
                        if (z12 || objMo31795A4 == c26305a) {
                            interfaceC21238q = onContentClick;
                            onContentLongClick = interfaceC21237p;
                            objMo31795A4 = new InterfaceC21233l() { // from class: cb.T0
                                @Override // p803oi.InterfaceC21233l
                                public final Object invoke(Object obj) {
                                    InterfaceC6912M LazyVerticalGrid = (InterfaceC6912M) obj;
                                    C19981l.m26525g(LazyVerticalGrid, "$this$LazyVerticalGrid");
                                    InterfaceC6912M.m9301c(LazyVerticalGrid, "room_title", new C7540c(1), new C1852h(1608030976, new C10215Y0.f(str), true), 4);
                                    AbstractC15304c abstractC15304c = uiState;
                                    LazyVerticalGrid.mo9303h(((AbstractC15304c.a) abstractC15304c).f51885a.size(), null, null, C6911L.f23337a, new C1852h(-23693785, new C10215Y0.g(abstractC15304c, interfaceC21238q, onContentLongClick), true));
                                    return Unit.f64582a;
                                }
                            };
                            c25613qMo31819i.mo31830t(objMo31795A4);
                        } else {
                            interfaceC21238q = onContentClick;
                            onContentLongClick = interfaceC21237p;
                        }
                        c25613qMo31819i.m31917Y(false);
                        C6936h.m9324a(aVar3, interfaceC4280iM2925k2, c6924zM9323a, c5559t0, jVarM8186g2, jVarM8186g, null, false, null, (InterfaceC21233l) objMo31795A4, c25613qMo31819i, 1769472, 912);
                        c25613qMo31819i.m31917Y(false);
                    } else {
                        interfaceC21238q = onContentClick;
                        onContentLongClick = interfaceC21237p;
                        if (!(uiState instanceof AbstractC15304c.b) && !(uiState instanceof AbstractC15304c.c)) {
                            throw C2444A.m3845a(1347661280, c25613qMo31819i, false);
                        }
                        c25613qMo31819i.mo31810P(-1168516022);
                        C5605l.m8222a(C5589f1.m8193d(aVar, 1.0f), c25613qMo31819i, 6);
                        c25613qMo31819i.m31917Y(false);
                    }
                }
            }
            C25545P0 c25545p0Mo31680b = C5068n.f17223b.mo31680b(c20704wM2927m);
            onBack = interfaceC21222a;
            C25520F.m31681a(c25545p0Mo31680b, C1853i.m3073c(1514491724, true, new h(onBack), c25613qMo31819i), c25613qMo31819i, 56);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> interfaceC21238q2 = interfaceC21238q;
            final String str2 = str;
            final InterfaceC21222a<Unit> interfaceC21222a2 = onBack;
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str2, uiState, interfaceC21222a2, onPersonClick, onPersonLongClick, onFollowToggle, interfaceC21238q2, onContentLongClick, onLoadMore, i10) { // from class: cb.U0

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f37385a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ AbstractC15304c f37386b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21222a f37387c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21233l f37388d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC21237p f37389e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ InterfaceC21233l f37390f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ InterfaceC21238q f37391g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ InterfaceC21237p f37392h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ InterfaceC21222a f37393j;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21237p interfaceC21237p2 = this.f37392h;
                    InterfaceC21222a interfaceC21222a3 = this.f37393j;
                    C10215Y0.m14723e(this.f37385a, this.f37386b, this.f37387c, this.f37388d, this.f37389e, this.f37390f, this.f37391g, interfaceC21237p2, interfaceC21222a3, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
