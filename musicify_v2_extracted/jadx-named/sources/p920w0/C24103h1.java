package p920w0;

import ai.C8541r;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.common.views.C12097N0;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.profiles.C14043E;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p048C4.C0558f;
import p064Ck.C0658F;
import p064Ck.C0729z0;
import p118F9.C1356b;
import p150H.C1816l0;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.InterfaceC2049E;
import p212K.EnumC2970O0;
import p292Nj.InterfaceC4052G;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5584e;
import p377S.C5641x;
import p377S.C5647z;
import p388Sa.C5768E;
import p398T0.C6219A;
import p418U.C6509L;
import p418U.C6510M;
import p418U.C6512O;
import p418U.C6517c;
import p418U.InterfaceC6502E;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p902ui.C23535f;
import p921w1.C24266g;
import p921w1.C24281v;
import p941x0.AbstractC24786M;
import p941x0.C24785L;
import p941x0.C24789P;
import p963y0.C25258n;
import p963y0.EnumC25222A;
import p984z0.C25528H1;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25579e1;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.h1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24103h1 {

    /* JADX INFO: renamed from: a */
    public static final C5559T0 f80975a = C5550O0.m8144b(24, 20, 0.0f, 8, 4);

    /* JADX INFO: renamed from: b */
    public static final float f80976b;

    /* JADX INFO: renamed from: w0.h1$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.material3.DateRangePickerKt$DateRangePickerContent$1$1", m24904f = "DateRangePicker.kt", m24905l = {775}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f80977a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C6509L f80978b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f80979c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C6509L c6509l, int i10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f80978b = c6509l;
            this.f80979c = i10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f80978b, this.f80979c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f80977a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C6509L c6509l = this.f80978b;
                int iM8757h = c6509l.m8757h();
                int i11 = this.f80979c;
                if (iM8757h != i11) {
                    this.f80977a = 1;
                    c6509l.getClass();
                    Object objMo4863a = c6509l.mo4863a(EnumC2970O0.Default, new C6510M(c6509l, i11, 0, null), this);
                    if (objMo4863a != enumC18475a) {
                        objMo4863a = Unit.f64582a;
                    }
                    if (objMo4863a == enumC18475a) {
                        return enumC18475a;
                    }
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

    /* JADX INFO: renamed from: w0.h1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Long f80980a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Long f80981b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21237p<Long, Long, Unit> f80982c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C6509L f80983d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C23535f f80984e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC24786M f80985f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ C24789P f80986g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ InterfaceC23914H0 f80987h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C23900F0 f80988j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C24785L f80989k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ InterfaceC24042Z3 f80990l;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Long l, Long l10, InterfaceC21237p<? super Long, ? super Long, Unit> interfaceC21237p, C6509L c6509l, C23535f c23535f, AbstractC24786M abstractC24786M, C24789P c24789p, InterfaceC23914H0 interfaceC23914H0, C23900F0 c23900f0, C24785L c24785l, InterfaceC24042Z3 interfaceC24042Z3) {
            this.f80980a = l;
            this.f80981b = l10;
            this.f80982c = interfaceC21237p;
            this.f80983d = c6509l;
            this.f80984e = c23535f;
            this.f80985f = abstractC24786M;
            this.f80986g = c24789p;
            this.f80987h = interfaceC23914H0;
            this.f80988j = c23900f0;
            this.f80989k = c24785l;
            this.f80990l = interfaceC24042Z3;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                Object objMo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (objMo31795A == c26305a) {
                    C25549S c25549s = C25555V.f87862a;
                    C25579e1 c25579e1 = new C25579e1(interfaceC25604n2.mo31826p());
                    interfaceC25604n2.mo31830t(c25579e1);
                    objMo31795A = c25579e1;
                }
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) objMo31795A;
                String strM491l = C0236h.m491l(interfaceC25604n2, R.string.m3c_date_range_picker_scroll_to_previous_month);
                String strM491l2 = C0236h.m491l(interfaceC25604n2, R.string.m3c_date_range_picker_scroll_to_next_month);
                final Long l = this.f80980a;
                boolean zMo31809O = interfaceC25604n2.mo31809O(l);
                final Long l10 = this.f80981b;
                boolean zMo31809O2 = zMo31809O | interfaceC25604n2.mo31809O(l10);
                final InterfaceC21237p<Long, Long, Unit> interfaceC21237p = this.f80982c;
                boolean zMo31809O3 = zMo31809O2 | interfaceC25604n2.mo31809O(interfaceC21237p);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31809O3 || objMo31795A2 == c26305a) {
                    objMo31795A2 = new InterfaceC21233l() { // from class: w0.j1
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            Long l11 = (Long) obj;
                            long jLongValue = l11.longValue();
                            C5559T0 c5559t0 = C24103h1.f80975a;
                            Long l12 = l;
                            Long l13 = l10;
                            InterfaceC21237p interfaceC21237p2 = interfaceC21237p;
                            if (!(l12 == null && l13 == null) && ((l12 == null || l13 == null) && l12 != null && jLongValue >= l12.longValue())) {
                                interfaceC21237p2.invoke(l12, l11);
                            } else {
                                interfaceC21237p2.invoke(l11, null);
                            }
                            return Unit.f64582a;
                        }
                    };
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                final InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A2;
                C6509L c6509l = this.f80983d;
                final List listM14390t = C10076o.m14390t(new C24266g(strM491l, new C0729z0(c6509l, 5, interfaceC4052G)), new C24266g(strM491l2, new C14043E(c6509l, 3, interfaceC4052G)));
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                Object objMo31795A3 = interfaceC25604n2.mo31795A();
                if (objMo31795A3 == c26305a) {
                    objMo31795A3 = new C5768E(7);
                    interfaceC25604n2.mo31830t(objMo31795A3);
                }
                InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(aVar, false, (InterfaceC21233l) objMo31795A3);
                boolean zMo31797C = interfaceC25604n2.mo31797C(this.f80984e) | interfaceC25604n2.mo31797C(this.f80985f) | interfaceC25604n2.mo31809O(this.f80986g) | interfaceC25604n2.mo31797C(this.f80987h) | interfaceC25604n2.mo31797C(listM14390t);
                final C23900F0 c23900f0 = this.f80988j;
                boolean zMo31809O4 = zMo31797C | interfaceC25604n2.mo31809O(c23900f0) | interfaceC25604n2.mo31809O(l) | interfaceC25604n2.mo31809O(l10) | interfaceC25604n2.mo31809O(interfaceC21233l) | interfaceC25604n2.mo31809O(this.f80989k) | interfaceC25604n2.mo31809O(this.f80990l);
                Object objMo31795A4 = interfaceC25604n2.mo31795A();
                if (zMo31809O4 || objMo31795A4 == c26305a) {
                    final C24785L c24785l = this.f80989k;
                    final InterfaceC23914H0 interfaceC23914H0 = this.f80987h;
                    final C23535f c23535f = this.f80984e;
                    final AbstractC24786M abstractC24786M = this.f80985f;
                    final C24789P c24789p = this.f80986g;
                    final Long l11 = this.f80980a;
                    final Long l12 = this.f80981b;
                    final InterfaceC24042Z3 interfaceC24042Z3 = this.f80990l;
                    InterfaceC21233l interfaceC21233l2 = new InterfaceC21233l() { // from class: w0.k1
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            float f10 = C24004U0.f80414a;
                            C23535f c23535f2 = c23535f;
                            InterfaceC6502E.m8743d((InterfaceC6502E) obj, ((c23535f2.f78733b - c23535f2.f78732a) + 1) * 12, null, new C1852h(682334170, new C24143m1(abstractC24786M, c24789p, l11, l12, interfaceC21233l, c24785l, interfaceC23914H0, interfaceC24042Z3, c23900f0, listM14390t), true), 6);
                            return Unit.f64582a;
                        }
                    };
                    interfaceC25604n2.mo31830t(interfaceC21233l2);
                    objMo31795A4 = interfaceC21233l2;
                }
                C6517c.m8768a(interfaceC4280iM30493b, this.f80983d, null, null, null, null, false, null, (InterfaceC21233l) objMo31795A4, interfaceC25604n2, 0, 508);
            } else {
                interfaceC25604n2.mo31803I();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: w0.h1$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$2$1", m24904f = "DateRangePicker.kt", m24905l = {901}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f80991a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C6509L f80992b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21233l<Long, Unit> f80993c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ AbstractC24786M f80994d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C23535f f80995e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(C6509L c6509l, InterfaceC21233l<? super Long, Unit> interfaceC21233l, AbstractC24786M abstractC24786M, C23535f c23535f, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f80992b = c6509l;
            this.f80993c = interfaceC21233l;
            this.f80994d = abstractC24786M;
            this.f80995e = c23535f;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f80992b, this.f80993c, this.f80994d, this.f80995e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f80991a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f80991a = 1;
                float f10 = C24004U0.f80414a;
                C6509L c6509l = this.f80992b;
                Object objCollect = C0558f.m1097l(new C0658F(c6509l, 8)).collect(new C24025X0(c6509l, this.f80993c, this.f80994d, this.f80995e), this);
                if (objCollect != enumC18475a) {
                    objCollect = Unit.f64582a;
                }
                if (objCollect == enumC18475a) {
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

    static {
        float f10 = 64;
        float f11 = 12;
        C5550O0.m8144b(f10, 0.0f, f11, 0.0f, 10);
        C5550O0.m8144b(f10, 0.0f, f11, f11, 2);
        f80976b = 60;
    }

    /* JADX INFO: renamed from: a */
    public static final void m30371a(final C24167p1 c24167p1, final InterfaceC4280i interfaceC4280i, InterfaceC23914H0 interfaceC23914H0, final C23900F0 c23900f0, final C1852h c1852h, final C1852h c1852h2, final boolean z10, C6219A c6219a, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        final InterfaceC23914H0 interfaceC23914H1;
        final C6219A c6219a2;
        InterfaceC23914H0 interfaceC23914H2;
        int i12;
        C6219A c6219a3;
        C1852h c1852hM3073c;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1969726368);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(c24167p1) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c23900f0) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h2) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z10) ? 1048576 : 524288;
        }
        int i13 = i11 | 12582912;
        if (c25613qMo31819i.mo31829s(i13 & 1, (4793491 & i13) != 4793490)) {
            c25613qMo31819i.m31941z0();
            int i14 = i10 & 1;
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (i14 == 0 || c25613qMo31819i.m31925g0()) {
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == c26305a) {
                    C23535f c23535f = C23907G0.f79967a;
                    objMo31795A = new C23921I0();
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                interfaceC23914H2 = (InterfaceC23914H0) objMo31795A;
                i12 = i13 & (-897);
                Object objMo31795A2 = c25613qMo31819i.mo31795A();
                if (objMo31795A2 == c26305a) {
                    objMo31795A2 = new C6219A();
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c6219a3 = (C6219A) objMo31795A2;
            } else {
                c25613qMo31819i.mo31803I();
                i12 = i13 & (-897);
                interfaceC23914H2 = interfaceC23914H0;
                c6219a3 = c6219a;
            }
            int i15 = i12;
            c25613qMo31819i.m31918Z();
            boolean zMo31809O = c25613qMo31819i.mo31809O(c24167p1.f81393b);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A3 == c26305a) {
                objMo31795A3 = c24167p1.f81394c;
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            AbstractC24786M abstractC24786M = (AbstractC24786M) objMo31795A3;
            if (z10) {
                c25613qMo31819i.mo31810P(-2018438858);
                c1852hM3073c = C1853i.m3073c(1343236786, true, new C24087f1(c24167p1, c23900f0), c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(-2018051234);
                c25613qMo31819i.m31917Y(false);
                c1852hM3073c = null;
            }
            InterfaceC23914H0 interfaceC23914H3 = interfaceC23914H2;
            C6219A c6219a4 = c6219a3;
            int i16 = i15 >> 9;
            C24004U0.m30338a(interfaceC4280i, c1852h, c1852h2, c1852hM3073c, c23900f0, C24164o6.m30413a(C25258n.f86540t, c25613qMo31819i), C25258n.f86539s - f80976b, C1853i.m3073c(684885105, true, new C24095g1(c24167p1, abstractC24786M, interfaceC23914H3, c23900f0, c6219a4), c25613qMo31819i), c25613qMo31819i, ((i15 >> 3) & 14) | 14155776 | (i16 & 112) | (i16 & 896) | (57344 & (i15 << 3)));
            interfaceC23914H1 = interfaceC23914H3;
            c6219a2 = c6219a4;
        } else {
            c25613qMo31819i.mo31803I();
            interfaceC23914H1 = interfaceC23914H0;
            c6219a2 = c6219a;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.a1
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C24167p1 c24167p2 = c24167p1;
                    C23900F0 c23900f1 = c23900f0;
                    boolean z11 = z10;
                    C6219A c6219a5 = c6219a2;
                    C24103h1.m30371a(c24167p2, interfaceC4280i, interfaceC23914H1, c23900f1, c1852h, c1852h2, z11, c6219a5, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m30372b(final Long l, final Long l10, final long j10, final InterfaceC21237p<? super Long, ? super Long, Unit> interfaceC21237p, final InterfaceC21233l<? super Long, Unit> interfaceC21233l, final AbstractC24786M abstractC24786M, final C23535f c23535f, final InterfaceC23914H0 interfaceC23914H0, final InterfaceC24042Z3 interfaceC24042Z3, final C23900F0 c23900f0, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-787063721);
        int i11 = i10 | (c25613qMo31819i.mo31809O(l) ? 4 : 2) | (c25613qMo31819i.mo31809O(l10) ? 32 : 16) | (c25613qMo31819i.mo31816f(j10) ? 256 : 128) | (c25613qMo31819i.mo31797C(interfaceC21237p) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(interfaceC21233l) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31797C(abstractC24786M) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31797C(c23535f) ? 1048576 : 524288) | (c25613qMo31819i.mo31809O(interfaceC23914H0) ? 8388608 : 4194304) | (c25613qMo31819i.mo31809O(interfaceC24042Z3) ? 67108864 : 33554432) | (c25613qMo31819i.mo31809O(c23900f0) ? 536870912 : 268435456);
        if (c25613qMo31819i.mo31829s(i11 & 1, (306783379 & i11) != 306783378)) {
            C24789P c24789pMo30868f = abstractC24786M.mo30868f(j10);
            c24789pMo30868f.getClass();
            int i12 = (((c24789pMo30868f.f84397a - c23535f.f78732a) * 12) + c24789pMo30868f.f84398b) - 1;
            if (i12 < 0) {
                i12 = 0;
            }
            C6509L c6509lM8762a = C6512O.m8762a(i12, c25613qMo31819i, 2);
            Integer numValueOf = Integer.valueOf(i12);
            boolean zMo31809O = c25613qMo31819i.mo31809O(c6509lM8762a) | c25613qMo31819i.mo31815e(i12);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new a(c6509lM8762a, i12, null);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C25555V.m31754g(numValueOf, (InterfaceC21237p) objMo31795A, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(InterfaceC4280i.a.f14547a, C24004U0.f80415b, 0.0f, 2);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iM31805K = c25613qMo31819i.m31805K();
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            if (c25613qMo31819i.f88052S || !C19981l.m26521c(c25613qMo31819i.mo31795A(), Integer.valueOf(iM31805K))) {
                C1356b.m2281b(iM31805K, c25613qMo31819i, iM31805K, bVar);
            }
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C24004U0.m30344g(c23900f0, abstractC24786M, c25613qMo31819i, ((i11 >> 27) & 14) | ((i11 >> 12) & 112));
            m30374d(c6509lM8762a, l, l10, interfaceC21237p, interfaceC21233l, abstractC24786M, c23535f, interfaceC23914H0, interfaceC24042Z3, c23900f0, c25613qMo31819i, ((i11 << 3) & 1008) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | (29360128 & i11) | (234881024 & i11) | (i11 & 1879048192));
            c25613qMo31819i.m31917Y(true);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(l, l10, j10, interfaceC21237p, interfaceC21233l, abstractC24786M, c23535f, interfaceC23914H0, interfaceC24042Z3, c23900f0, i10) { // from class: w0.c1

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ Long f80777a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ Long f80778b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ long f80779c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21237p f80780d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC21233l f80781e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ AbstractC24786M f80782f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C23535f f80783g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ InterfaceC23914H0 f80784h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ InterfaceC24042Z3 f80785j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ C23900F0 f80786k;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C23900F0 c23900f1 = this.f80786k;
                    C24103h1.m30372b(this.f80777a, this.f80778b, this.f80779c, this.f80780d, this.f80781e, this.f80782f, this.f80783g, this.f80784h, this.f80785j, c23900f1, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m30373c(final Long l, final Long l10, final long j10, final int i10, final InterfaceC21237p interfaceC21237p, final InterfaceC21233l interfaceC21233l, final AbstractC24786M abstractC24786M, final C23535f c23535f, final InterfaceC23914H0 interfaceC23914H0, final InterfaceC24042Z3 interfaceC24042Z3, final C23900F0 c23900f0, final C6219A c6219a, InterfaceC25604n interfaceC25604n, final int i11) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(621028059);
        int i12 = i11 | (c25613qMo31819i.mo31809O(l) ? 4 : 2) | (c25613qMo31819i.mo31809O(l10) ? 32 : 16) | (c25613qMo31819i.mo31816f(j10) ? 256 : 128) | (c25613qMo31819i.mo31815e(i10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(interfaceC21237p) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31797C(interfaceC21233l) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31797C(abstractC24786M) ? 1048576 : 524288) | (c25613qMo31819i.mo31797C(c23535f) ? 8388608 : 4194304) | (c25613qMo31819i.mo31809O(interfaceC23914H0) ? 67108864 : 33554432) | (c25613qMo31819i.mo31809O(interfaceC24042Z3) ? 536870912 : 268435456);
        if (c25613qMo31819i.mo31829s(i12 & 1, ((i12 & 306783379) == 306783378 && (((c25613qMo31819i.mo31809O(c23900f0) ? (char) 4 : (char) 2) | (c25613qMo31819i.mo31809O(c6219a) ? ' ' : (char) 16)) & 19) == 18) ? false : true)) {
            InterfaceC2049E interfaceC2049EM30346b = C24006U2.m30346b(EnumC25222A.FastEffects, c25613qMo31819i);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C12097N0(5);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C1816l0.m3037b(new C24230y1(i10), C24281v.m30493b(aVar, false, (InterfaceC21233l) objMo31795A), interfaceC2049EM30346b, null, C1853i.m3073c(-773828161, true, new C24111i1(l, l10, j10, interfaceC21237p, interfaceC21233l, abstractC24786M, c23535f, interfaceC23914H0, interfaceC24042Z3, c23900f0, c6219a), c25613qMo31819i), c25613qMo31819i, ((i12 >> 9) & 14) | 24576, 8);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(l, l10, j10, i10, interfaceC21237p, interfaceC21233l, abstractC24786M, c23535f, interfaceC23914H0, interfaceC24042Z3, c23900f0, c6219a, i11) { // from class: w0.b1

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ Long f80723a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ Long f80724b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ long f80725c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ int f80726d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC21237p f80727e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ InterfaceC21233l f80728f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ AbstractC24786M f80729g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ C23535f f80730h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ InterfaceC23914H0 f80731j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ InterfaceC24042Z3 f80732k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ C23900F0 f80733l;

                /* JADX INFO: renamed from: x */
                public final /* synthetic */ C6219A f80734x;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C23900F0 c23900f1 = this.f80733l;
                    C6219A c6219a2 = this.f80734x;
                    C24103h1.m30373c(this.f80723a, this.f80724b, this.f80725c, this.f80726d, this.f80727e, this.f80728f, this.f80729g, this.f80730h, this.f80731j, this.f80732k, c23900f1, c6219a2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m30374d(C6509L c6509l, final Long l, final Long l10, final InterfaceC21237p<? super Long, ? super Long, Unit> interfaceC21237p, final InterfaceC21233l<? super Long, Unit> interfaceC21233l, final AbstractC24786M abstractC24786M, final C23535f c23535f, final InterfaceC23914H0 interfaceC23914H0, final InterfaceC24042Z3 interfaceC24042Z3, final C23900F0 c23900f0, InterfaceC25604n interfaceC25604n, final int i10) {
        Long l11;
        Object cVar;
        final C6509L c6509l2 = c6509l;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1257365001);
        int i11 = (c25613qMo31819i.mo31809O(c6509l2) ? 4 : 2) | i10;
        if ((i10 & 48) == 0) {
            l11 = l;
            i11 |= c25613qMo31819i.mo31809O(l11) ? 32 : 16;
        } else {
            l11 = l;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(l10) ? 256 : 128;
        }
        int i12 = i11 | (c25613qMo31819i.mo31797C(interfaceC21237p) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(interfaceC21233l) ? 16384 : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31797C(abstractC24786M) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31797C(c23535f) ? 1048576 : 524288) | (c25613qMo31819i.mo31809O(interfaceC23914H0) ? 8388608 : 4194304) | (c25613qMo31819i.mo31809O(interfaceC24042Z3) ? 67108864 : 33554432) | (c25613qMo31819i.mo31809O(c23900f0) ? 536870912 : 268435456);
        if (c25613qMo31819i.mo31829s(i12 & 1, (i12 & 306783379) != 306783378)) {
            C24785L c24785lMo30869g = abstractC24786M.mo30869g();
            boolean zMo31809O = c25613qMo31819i.mo31809O(c23535f);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = abstractC24786M.mo30867e(c23535f.f78732a, 1);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            boolean z10 = true;
            C23995S5.m30324a(C24164o6.m30413a(C25258n.f86526f, c25613qMo31819i), C1853i.m3073c(1090773432, true, new b(l11, l10, interfaceC21237p, c6509l2, c23535f, abstractC24786M, (C24789P) objMo31795A, interfaceC23914H0, c23900f0, c24785lMo30869g, interfaceC24042Z3), c25613qMo31819i), c25613qMo31819i, 48);
            boolean z11 = (i12 & 14) == 4;
            if ((i12 & 57344) != 16384) {
                z10 = false;
            }
            boolean zMo31797C = z11 | z10 | c25613qMo31819i.mo31797C(abstractC24786M) | c25613qMo31819i.mo31797C(c23535f);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                c6509l2 = c6509l;
                cVar = new c(c6509l2, interfaceC21233l, abstractC24786M, c23535f, null);
                c25613qMo31819i.mo31830t(cVar);
            } else {
                cVar = objMo31795A2;
                c6509l2 = c6509l;
            }
            C25555V.m31754g(c6509l2, (InterfaceC21237p) cVar, c25613qMo31819i);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.d1
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C23900F0 c23900f1 = c23900f0;
                    C24103h1.m30374d(c6509l2, l, l10, interfaceC21237p, interfaceC21233l, abstractC24786M, c23535f, interfaceC23914H0, interfaceC24042Z3, c23900f1, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
