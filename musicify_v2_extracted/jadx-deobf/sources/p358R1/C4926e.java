package p358R1;

import ai.C8537n;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p195J3.C2497f;
import p234L0.C3424q;
import p234L0.InterfaceC3421n;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4280i;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p398T0.C6228J;
import p728k5.InterfaceC19679e;
import p745l5.C20127a;
import p786o1.C20956E;
import p786o1.C20973M0;
import p786o1.InterfaceC21000g;
import p786o1.InterfaceC21021q0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p806p.AbstractC21289b;
import p808p1.C21471o0;
import p824q3.C21845c;
import p984z0.AbstractC25634x;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25523G;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: R1.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4926e {

    /* JADX INFO: renamed from: a */
    public static final h f16571a = h.f16589a;

    /* JADX INFO: renamed from: R1.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21233l<Context, T> f16572a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4280i f16573b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21233l<T, Unit> f16574c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f16575d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f16576e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC21233l<? super Context, ? extends T> interfaceC21233l, InterfaceC4280i interfaceC4280i, InterfaceC21233l<? super T, Unit> interfaceC21233l2, int i10, int i11) {
            super(2);
            this.f16572a = interfaceC21233l;
            this.f16573b = interfaceC4280i;
            this.f16574c = interfaceC21233l2;
            this.f16575d = i10;
            this.f16576e = i11;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            num.intValue();
            int iM16738m = C13017o.m16738m(this.f16575d | 1);
            InterfaceC21233l<Context, T> interfaceC21233l = this.f16572a;
            C4926e.m7171b(interfaceC21233l, this.f16573b, this.f16574c, interfaceC25604n, iM16738m, this.f16576e);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: R1.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends AbstractC19983n implements InterfaceC21237p<C20956E, InterfaceC21233l<? super T, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: a */
        public static final b f16577a = new b(2);

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(C20956E c20956e, Object obj) {
            C4926e.m7172c(c20956e).setResetBlock((InterfaceC21233l) obj);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: R1.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> extends AbstractC19983n implements InterfaceC21237p<C20956E, InterfaceC21233l<? super T, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: a */
        public static final c f16578a = new c(2);

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(C20956E c20956e, Object obj) {
            C4926e.m7172c(c20956e).setUpdateBlock((InterfaceC21233l) obj);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: R1.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> extends AbstractC19983n implements InterfaceC21237p<C20956E, InterfaceC21233l<? super T, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: a */
        public static final d f16579a = new d(2);

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(C20956E c20956e, Object obj) {
            C4926e.m7172c(c20956e).setReleaseBlock((InterfaceC21233l) obj);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: R1.e$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e<T> extends AbstractC19983n implements InterfaceC21237p<C20956E, InterfaceC21233l<? super T, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: a */
        public static final e f16580a = new e(2);

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(C20956E c20956e, Object obj) {
            C4926e.m7172c(c20956e).setUpdateBlock((InterfaceC21233l) obj);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: R1.e$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f<T> extends AbstractC19983n implements InterfaceC21237p<C20956E, InterfaceC21233l<? super T, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: a */
        public static final f f16581a = new f(2);

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(C20956E c20956e, Object obj) {
            C4926e.m7172c(c20956e).setReleaseBlock((InterfaceC21233l) obj);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: R1.e$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21233l<Context, T> f16582a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4280i f16583b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21233l<T, Unit> f16584c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC21233l<T, Unit> f16585d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC21233l<T, Unit> f16586e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f16587f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ int f16588g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(InterfaceC21233l<? super Context, ? extends T> interfaceC21233l, InterfaceC4280i interfaceC4280i, InterfaceC21233l<? super T, Unit> interfaceC21233l2, InterfaceC21233l<? super T, Unit> interfaceC21233l3, InterfaceC21233l<? super T, Unit> interfaceC21233l4, int i10, int i11) {
            super(2);
            this.f16582a = interfaceC21233l;
            this.f16583b = interfaceC4280i;
            this.f16584c = interfaceC21233l2;
            this.f16585d = interfaceC21233l3;
            this.f16586e = interfaceC21233l4;
            this.f16587f = i10;
            this.f16588g = i11;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            num.intValue();
            int iM16738m = C13017o.m16738m(this.f16587f | 1);
            InterfaceC21233l<T, Unit> interfaceC21233l = this.f16584c;
            C4926e.m7170a(this.f16582a, this.f16583b, interfaceC21233l, this.f16585d, this.f16586e, interfaceC25604n, iM16738m, this.f16588g);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: R1.e$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends AbstractC19983n implements InterfaceC21233l<View, Unit> {

        /* JADX INFO: renamed from: a */
        public static final h f16589a = new h(1);

        @Override // p803oi.InterfaceC21233l
        public final /* bridge */ /* synthetic */ Unit invoke(View view) {
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: R1.e$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends AbstractC19983n implements InterfaceC21222a<C20956E> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f16590a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21233l<Context, T> f16591b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC25634x f16592c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC3421n f16593d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f16594e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ View f16595f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(Context context, InterfaceC21233l<? super Context, ? extends T> interfaceC21233l, AbstractC25634x abstractC25634x, InterfaceC3421n interfaceC3421n, int i10, View view) {
            super(0);
            this.f16590a = context;
            this.f16591b = interfaceC21233l;
            this.f16592c = abstractC25634x;
            this.f16593d = interfaceC3421n;
            this.f16594e = i10;
            this.f16595f = view;
        }

        @Override // p803oi.InterfaceC21222a
        public final C20956E invoke() {
            KeyEvent.Callback callback = this.f16595f;
            C19981l.m26523e(callback, "null cannot be cast to non-null type androidx.compose.ui.node.Owner");
            InterfaceC21021q0 interfaceC21021q0 = (InterfaceC21021q0) callback;
            return new C4940s(this.f16590a, this.f16591b, this.f16592c, this.f16593d, this.f16594e, interfaceC21021q0).getLayoutNode();
        }
    }

    /* JADX INFO: renamed from: R1.e$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends AbstractC19983n implements InterfaceC21237p<C20956E, InterfaceC4280i, Unit> {

        /* JADX INFO: renamed from: a */
        public static final j f16596a = new j(2);

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(C20956E c20956e, InterfaceC4280i interfaceC4280i) {
            C4926e.m7172c(c20956e).setModifier(interfaceC4280i);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: R1.e$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends AbstractC19983n implements InterfaceC21237p<C20956E, InterfaceC4289c, Unit> {

        /* JADX INFO: renamed from: a */
        public static final k f16597a = new k(2);

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(C20956E c20956e, InterfaceC4289c interfaceC4289c) {
            C4926e.m7172c(c20956e).setDensity(interfaceC4289c);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: R1.e$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends AbstractC19983n implements InterfaceC21237p<C20956E, InterfaceC9131C, Unit> {

        /* JADX INFO: renamed from: a */
        public static final l f16598a = new l(2);

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(C20956E c20956e, InterfaceC9131C interfaceC9131C) {
            C4926e.m7172c(c20956e).setLifecycleOwner(interfaceC9131C);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: R1.e$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends AbstractC19983n implements InterfaceC21237p<C20956E, InterfaceC19679e, Unit> {

        /* JADX INFO: renamed from: a */
        public static final m f16599a = new m(2);

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(C20956E c20956e, InterfaceC19679e interfaceC19679e) {
            C4926e.m7172c(c20956e).setSavedStateRegistryOwner(interfaceC19679e);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: R1.e$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends AbstractC19983n implements InterfaceC21237p<C20956E, EnumC4300n, Unit> {

        /* JADX INFO: renamed from: a */
        public static final n f16600a = new n(2);

        /* JADX INFO: renamed from: R1.e$n$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f16601a;

            static {
                int[] iArr = new int[EnumC4300n.values().length];
                try {
                    iArr[EnumC4300n.Ltr.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC4300n.Rtl.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f16601a = iArr;
            }
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(C20956E c20956e, EnumC4300n enumC4300n) {
            C4940s c4940sM7172c = C4926e.m7172c(c20956e);
            int i10 = a.f16601a[enumC4300n.ordinal()];
            int i11 = 1;
            if (i10 == 1) {
                i11 = 0;
            } else if (i10 != 2) {
                throw new C8537n();
            }
            c4940sM7172c.setLayoutDirection(i11);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0053  */
    /* JADX WARN: Code duplicated, block: B:34:0x0057  */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:41:0x0069  */
    /* JADX WARN: Code duplicated, block: B:43:0x006e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0072  */
    /* JADX WARN: Code duplicated, block: B:47:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x0088  */
    /* JADX WARN: Code duplicated, block: B:56:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x0093  */
    /* JADX WARN: Code duplicated, block: B:60:0x0098  */
    /* JADX WARN: Code duplicated, block: B:61:0x009a  */
    /* JADX WARN: Code duplicated, block: B:64:0x009e  */
    /* JADX WARN: Code duplicated, block: B:67:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:71:0x0104  */
    /* JADX WARN: Code duplicated, block: B:73:0x010c  */
    /* JADX WARN: Code duplicated, block: B:75:0x012a  */
    /* JADX WARN: Code duplicated, block: B:77:0x012e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0145  */
    /* JADX WARN: Code duplicated, block: B:81:0x014c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0150  */
    /* JADX WARN: Code duplicated, block: B:85:0x016f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0173  */
    /* JADX WARN: Code duplicated, block: B:90:0x017f  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final <T extends View> void m7170a(InterfaceC21233l<? super Context, ? extends T> interfaceC21233l, InterfaceC4280i interfaceC4280i, InterfaceC21233l<? super T, Unit> interfaceC21233l2, InterfaceC21233l<? super T, Unit> interfaceC21233l3, InterfaceC21233l<? super T, Unit> interfaceC21233l4, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        int i12;
        InterfaceC21233l<? super T, Unit> interfaceC21233l5;
        int i13;
        InterfaceC21233l<? super T, Unit> interfaceC21233l6;
        int i14;
        int i15;
        InterfaceC21233l<? super T, Unit> interfaceC21233l7;
        int i16;
        boolean z10;
        InterfaceC21233l<? super T, Unit> interfaceC21233l8;
        InterfaceC21233l<? super T, Unit> interfaceC21233l9;
        InterfaceC21233l<? super T, Unit> interfaceC21233l10;
        C25550S0 c25550s0M31919a0;
        InterfaceC21233l<? super T, Unit> interfaceC21233l11;
        InterfaceC21233l<? super T, Unit> interfaceC21233l12;
        int iHashCode;
        InterfaceC4280i interfaceC4280iM6435c;
        InterfaceC4289c interfaceC4289c;
        EnumC4300n enumC4300n;
        InterfaceC25533J0 interfaceC25533J0M31912T;
        InterfaceC9131C interfaceC9131C;
        InterfaceC19679e interfaceC19679e;
        AbstractC21289b abstractC21289b;
        InterfaceC21222a<C20956E> interfaceC21222aM7173d;
        InterfaceC21222a<C20956E> interfaceC21222aM7173d2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-180024211);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(interfaceC21233l) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16;
        }
        int i17 = i11 & 4;
        if (i17 == 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                interfaceC21233l5 = interfaceC21233l2;
                i12 |= c25613qMo31819i.mo31797C(interfaceC21233l5) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    interfaceC21233l6 = interfaceC21233l3;
                    if (c25613qMo31819i.mo31797C(interfaceC21233l6)) {
                        i14 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i14 = 1024;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 16;
                if (i15 != 0) {
                    if ((i10 & 24576) == 0) {
                        interfaceC21233l7 = interfaceC21233l4;
                        if (c25613qMo31819i.mo31797C(interfaceC21233l7)) {
                            i16 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i16 = C16311C.ROLE_FLAG_EASY_TO_READ;
                        }
                        i12 |= i16;
                    }
                    if ((i12 & 9363) != 9362) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (c25613qMo31819i.mo31829s(i12 & 1, z10)) {
                        if (i17 != 0) {
                            interfaceC21233l5 = null;
                        }
                        interfaceC21233l11 = f16571a;
                        if (i13 != 0) {
                            interfaceC21233l12 = interfaceC21233l11;
                        } else {
                            interfaceC21233l12 = interfaceC21233l6;
                        }
                        if (i15 == 0) {
                            interfaceC21233l11 = interfaceC21233l7;
                        }
                        iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                        interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i.mo6436d1(C4932k.f16610a).mo6436d1(C6228J.a.f20952a).mo6436d1(C4937p.f16622a).mo6436d1(C4934m.f16617a), c25613qMo31819i);
                        interfaceC4289c = (InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h);
                        enumC4300n = (EnumC4300n) c25613qMo31819i.mo31835y(C21471o0.f69657n);
                        interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                        interfaceC9131C = (InterfaceC9131C) c25613qMo31819i.mo31835y(C21845c.f71070a);
                        interfaceC19679e = (InterfaceC19679e) c25613qMo31819i.mo31835y(C20127a.f65053a);
                        abstractC21289b = c25613qMo31819i.f88055a;
                        if (interfaceC21233l5 != null) {
                            c25613qMo31819i.mo31810P(1313917368);
                            interfaceC21222aM7173d2 = m7173d(interfaceC21233l, c25613qMo31819i, i12 & 14);
                            if (abstractC21289b instanceof C20973M0) {
                                C4060K.m6155g();
                                throw null;
                            }
                            c25613qMo31819i.mo31801G();
                            if (c25613qMo31819i.f88052S) {
                                c25613qMo31819i.mo31802H(interfaceC21222aM7173d2);
                            } else {
                                c25613qMo31819i.mo31828r();
                            }
                            m7174e(c25613qMo31819i, interfaceC4280iM6435c, iHashCode, interfaceC4289c, interfaceC9131C, interfaceC19679e, enumC4300n, interfaceC25533J0M31912T);
                            C25528H1.m31692c(interfaceC21233l5, b.f16577a, c25613qMo31819i);
                            C25528H1.m31692c(interfaceC21233l11, c.f16578a, c25613qMo31819i);
                            C25528H1.m31692c(interfaceC21233l12, d.f16579a, c25613qMo31819i);
                            c25613qMo31819i.m31917Y(true);
                            c25613qMo31819i.m31917Y(false);
                        } else {
                            c25613qMo31819i.mo31810P(1314774735);
                            interfaceC21222aM7173d = m7173d(interfaceC21233l, c25613qMo31819i, i12 & 14);
                            if (abstractC21289b instanceof C20973M0) {
                                C4060K.m6155g();
                                throw null;
                            }
                            c25613qMo31819i.mo31822l();
                            if (c25613qMo31819i.f88052S) {
                                c25613qMo31819i.mo31802H(interfaceC21222aM7173d);
                            } else {
                                c25613qMo31819i.mo31828r();
                            }
                            m7174e(c25613qMo31819i, interfaceC4280iM6435c, iHashCode, interfaceC4289c, interfaceC9131C, interfaceC19679e, enumC4300n, interfaceC25533J0M31912T);
                            C25528H1.m31692c(interfaceC21233l11, e.f16580a, c25613qMo31819i);
                            C25528H1.m31692c(interfaceC21233l12, f.f16581a, c25613qMo31819i);
                            c25613qMo31819i.m31917Y(true);
                            c25613qMo31819i.m31917Y(false);
                        }
                        InterfaceC21233l<? super T, Unit> interfaceC21233l13 = interfaceC21233l12;
                        interfaceC21233l10 = interfaceC21233l11;
                        interfaceC21233l8 = interfaceC21233l5;
                        interfaceC21233l9 = interfaceC21233l13;
                    } else {
                        c25613qMo31819i.mo31803I();
                        interfaceC21233l8 = interfaceC21233l5;
                        interfaceC21233l9 = interfaceC21233l6;
                        interfaceC21233l10 = interfaceC21233l7;
                    }
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new g(interfaceC21233l, interfaceC4280i, interfaceC21233l8, interfaceC21233l9, interfaceC21233l10, i10, i11);
                    }
                }
                i12 |= 24576;
                interfaceC21233l7 = interfaceC21233l4;
                if ((i12 & 9363) != 9362) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c25613qMo31819i.mo31829s(i12 & 1, z10)) {
                    if (i17 != 0) {
                        interfaceC21233l5 = null;
                    }
                    interfaceC21233l11 = f16571a;
                    if (i13 != 0) {
                        interfaceC21233l12 = interfaceC21233l11;
                    } else {
                        interfaceC21233l12 = interfaceC21233l6;
                    }
                    if (i15 == 0) {
                        interfaceC21233l11 = interfaceC21233l7;
                    }
                    iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                    interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i.mo6436d1(C4932k.f16610a).mo6436d1(C6228J.a.f20952a).mo6436d1(C4937p.f16622a).mo6436d1(C4934m.f16617a), c25613qMo31819i);
                    interfaceC4289c = (InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h);
                    enumC4300n = (EnumC4300n) c25613qMo31819i.mo31835y(C21471o0.f69657n);
                    interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                    interfaceC9131C = (InterfaceC9131C) c25613qMo31819i.mo31835y(C21845c.f71070a);
                    interfaceC19679e = (InterfaceC19679e) c25613qMo31819i.mo31835y(C20127a.f65053a);
                    abstractC21289b = c25613qMo31819i.f88055a;
                    if (interfaceC21233l5 != null) {
                        c25613qMo31819i.mo31810P(1313917368);
                        interfaceC21222aM7173d2 = m7173d(interfaceC21233l, c25613qMo31819i, i12 & 14);
                        if (abstractC21289b instanceof C20973M0) {
                            C4060K.m6155g();
                            throw null;
                        }
                        c25613qMo31819i.mo31801G();
                        if (c25613qMo31819i.f88052S) {
                            c25613qMo31819i.mo31802H(interfaceC21222aM7173d2);
                        } else {
                            c25613qMo31819i.mo31828r();
                        }
                        m7174e(c25613qMo31819i, interfaceC4280iM6435c, iHashCode, interfaceC4289c, interfaceC9131C, interfaceC19679e, enumC4300n, interfaceC25533J0M31912T);
                        C25528H1.m31692c(interfaceC21233l5, b.f16577a, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC21233l11, c.f16578a, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC21233l12, d.f16579a, c25613qMo31819i);
                        c25613qMo31819i.m31917Y(true);
                        c25613qMo31819i.m31917Y(false);
                    } else {
                        c25613qMo31819i.mo31810P(1314774735);
                        interfaceC21222aM7173d = m7173d(interfaceC21233l, c25613qMo31819i, i12 & 14);
                        if (abstractC21289b instanceof C20973M0) {
                            C4060K.m6155g();
                            throw null;
                        }
                        c25613qMo31819i.mo31822l();
                        if (c25613qMo31819i.f88052S) {
                            c25613qMo31819i.mo31802H(interfaceC21222aM7173d);
                        } else {
                            c25613qMo31819i.mo31828r();
                        }
                        m7174e(c25613qMo31819i, interfaceC4280iM6435c, iHashCode, interfaceC4289c, interfaceC9131C, interfaceC19679e, enumC4300n, interfaceC25533J0M31912T);
                        C25528H1.m31692c(interfaceC21233l11, e.f16580a, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC21233l12, f.f16581a, c25613qMo31819i);
                        c25613qMo31819i.m31917Y(true);
                        c25613qMo31819i.m31917Y(false);
                    }
                    InterfaceC21233l<? super T, Unit> interfaceC21233l14 = interfaceC21233l12;
                    interfaceC21233l10 = interfaceC21233l11;
                    interfaceC21233l8 = interfaceC21233l5;
                    interfaceC21233l9 = interfaceC21233l14;
                } else {
                    c25613qMo31819i.mo31803I();
                    interfaceC21233l8 = interfaceC21233l5;
                    interfaceC21233l9 = interfaceC21233l6;
                    interfaceC21233l10 = interfaceC21233l7;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new g(interfaceC21233l, interfaceC4280i, interfaceC21233l8, interfaceC21233l9, interfaceC21233l10, i10, i11);
                }
            }
            i12 |= 3072;
            interfaceC21233l6 = interfaceC21233l3;
            i15 = i11 & 16;
            if (i15 != 0) {
                if ((i10 & 24576) == 0) {
                    interfaceC21233l7 = interfaceC21233l4;
                    if (c25613qMo31819i.mo31797C(interfaceC21233l7)) {
                        i16 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i16 = C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i16;
                }
                if ((i12 & 9363) != 9362) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c25613qMo31819i.mo31829s(i12 & 1, z10)) {
                    if (i17 != 0) {
                        interfaceC21233l5 = null;
                    }
                    interfaceC21233l11 = f16571a;
                    if (i13 != 0) {
                        interfaceC21233l12 = interfaceC21233l11;
                    } else {
                        interfaceC21233l12 = interfaceC21233l6;
                    }
                    if (i15 == 0) {
                        interfaceC21233l11 = interfaceC21233l7;
                    }
                    iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                    interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i.mo6436d1(C4932k.f16610a).mo6436d1(C6228J.a.f20952a).mo6436d1(C4937p.f16622a).mo6436d1(C4934m.f16617a), c25613qMo31819i);
                    interfaceC4289c = (InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h);
                    enumC4300n = (EnumC4300n) c25613qMo31819i.mo31835y(C21471o0.f69657n);
                    interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                    interfaceC9131C = (InterfaceC9131C) c25613qMo31819i.mo31835y(C21845c.f71070a);
                    interfaceC19679e = (InterfaceC19679e) c25613qMo31819i.mo31835y(C20127a.f65053a);
                    abstractC21289b = c25613qMo31819i.f88055a;
                    if (interfaceC21233l5 != null) {
                        c25613qMo31819i.mo31810P(1313917368);
                        interfaceC21222aM7173d2 = m7173d(interfaceC21233l, c25613qMo31819i, i12 & 14);
                        if (abstractC21289b instanceof C20973M0) {
                            C4060K.m6155g();
                            throw null;
                        }
                        c25613qMo31819i.mo31801G();
                        if (c25613qMo31819i.f88052S) {
                            c25613qMo31819i.mo31802H(interfaceC21222aM7173d2);
                        } else {
                            c25613qMo31819i.mo31828r();
                        }
                        m7174e(c25613qMo31819i, interfaceC4280iM6435c, iHashCode, interfaceC4289c, interfaceC9131C, interfaceC19679e, enumC4300n, interfaceC25533J0M31912T);
                        C25528H1.m31692c(interfaceC21233l5, b.f16577a, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC21233l11, c.f16578a, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC21233l12, d.f16579a, c25613qMo31819i);
                        c25613qMo31819i.m31917Y(true);
                        c25613qMo31819i.m31917Y(false);
                    } else {
                        c25613qMo31819i.mo31810P(1314774735);
                        interfaceC21222aM7173d = m7173d(interfaceC21233l, c25613qMo31819i, i12 & 14);
                        if (abstractC21289b instanceof C20973M0) {
                            C4060K.m6155g();
                            throw null;
                        }
                        c25613qMo31819i.mo31822l();
                        if (c25613qMo31819i.f88052S) {
                            c25613qMo31819i.mo31802H(interfaceC21222aM7173d);
                        } else {
                            c25613qMo31819i.mo31828r();
                        }
                        m7174e(c25613qMo31819i, interfaceC4280iM6435c, iHashCode, interfaceC4289c, interfaceC9131C, interfaceC19679e, enumC4300n, interfaceC25533J0M31912T);
                        C25528H1.m31692c(interfaceC21233l11, e.f16580a, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC21233l12, f.f16581a, c25613qMo31819i);
                        c25613qMo31819i.m31917Y(true);
                        c25613qMo31819i.m31917Y(false);
                    }
                    InterfaceC21233l<? super T, Unit> interfaceC21233l15 = interfaceC21233l12;
                    interfaceC21233l10 = interfaceC21233l11;
                    interfaceC21233l8 = interfaceC21233l5;
                    interfaceC21233l9 = interfaceC21233l15;
                } else {
                    c25613qMo31819i.mo31803I();
                    interfaceC21233l8 = interfaceC21233l5;
                    interfaceC21233l9 = interfaceC21233l6;
                    interfaceC21233l10 = interfaceC21233l7;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new g(interfaceC21233l, interfaceC4280i, interfaceC21233l8, interfaceC21233l9, interfaceC21233l10, i10, i11);
                }
            }
            i12 |= 24576;
            interfaceC21233l7 = interfaceC21233l4;
            if ((i12 & 9363) != 9362) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c25613qMo31819i.mo31829s(i12 & 1, z10)) {
                if (i17 != 0) {
                    interfaceC21233l5 = null;
                }
                interfaceC21233l11 = f16571a;
                if (i13 != 0) {
                    interfaceC21233l12 = interfaceC21233l11;
                } else {
                    interfaceC21233l12 = interfaceC21233l6;
                }
                if (i15 == 0) {
                    interfaceC21233l11 = interfaceC21233l7;
                }
                iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i.mo6436d1(C4932k.f16610a).mo6436d1(C6228J.a.f20952a).mo6436d1(C4937p.f16622a).mo6436d1(C4934m.f16617a), c25613qMo31819i);
                interfaceC4289c = (InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h);
                enumC4300n = (EnumC4300n) c25613qMo31819i.mo31835y(C21471o0.f69657n);
                interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                interfaceC9131C = (InterfaceC9131C) c25613qMo31819i.mo31835y(C21845c.f71070a);
                interfaceC19679e = (InterfaceC19679e) c25613qMo31819i.mo31835y(C20127a.f65053a);
                abstractC21289b = c25613qMo31819i.f88055a;
                if (interfaceC21233l5 != null) {
                    c25613qMo31819i.mo31810P(1313917368);
                    interfaceC21222aM7173d2 = m7173d(interfaceC21233l, c25613qMo31819i, i12 & 14);
                    if (abstractC21289b instanceof C20973M0) {
                        C4060K.m6155g();
                        throw null;
                    }
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(interfaceC21222aM7173d2);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    m7174e(c25613qMo31819i, interfaceC4280iM6435c, iHashCode, interfaceC4289c, interfaceC9131C, interfaceC19679e, enumC4300n, interfaceC25533J0M31912T);
                    C25528H1.m31692c(interfaceC21233l5, b.f16577a, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC21233l11, c.f16578a, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC21233l12, d.f16579a, c25613qMo31819i);
                    c25613qMo31819i.m31917Y(true);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    c25613qMo31819i.mo31810P(1314774735);
                    interfaceC21222aM7173d = m7173d(interfaceC21233l, c25613qMo31819i, i12 & 14);
                    if (abstractC21289b instanceof C20973M0) {
                        C4060K.m6155g();
                        throw null;
                    }
                    c25613qMo31819i.mo31822l();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(interfaceC21222aM7173d);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    m7174e(c25613qMo31819i, interfaceC4280iM6435c, iHashCode, interfaceC4289c, interfaceC9131C, interfaceC19679e, enumC4300n, interfaceC25533J0M31912T);
                    C25528H1.m31692c(interfaceC21233l11, e.f16580a, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC21233l12, f.f16581a, c25613qMo31819i);
                    c25613qMo31819i.m31917Y(true);
                    c25613qMo31819i.m31917Y(false);
                }
                InterfaceC21233l<? super T, Unit> interfaceC21233l16 = interfaceC21233l12;
                interfaceC21233l10 = interfaceC21233l11;
                interfaceC21233l8 = interfaceC21233l5;
                interfaceC21233l9 = interfaceC21233l16;
            } else {
                c25613qMo31819i.mo31803I();
                interfaceC21233l8 = interfaceC21233l5;
                interfaceC21233l9 = interfaceC21233l6;
                interfaceC21233l10 = interfaceC21233l7;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new g(interfaceC21233l, interfaceC4280i, interfaceC21233l8, interfaceC21233l9, interfaceC21233l10, i10, i11);
            }
        }
        i12 |= C13449BR.showDescription;
        interfaceC21233l5 = interfaceC21233l2;
        i13 = i11 & 8;
        if (i13 != 0) {
            if ((i10 & 3072) == 0) {
                interfaceC21233l6 = interfaceC21233l3;
                if (c25613qMo31819i.mo31797C(interfaceC21233l6)) {
                    i14 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i14 = 1024;
                }
                i12 |= i14;
            }
            i15 = i11 & 16;
            if (i15 != 0) {
                if ((i10 & 24576) == 0) {
                    interfaceC21233l7 = interfaceC21233l4;
                    if (c25613qMo31819i.mo31797C(interfaceC21233l7)) {
                        i16 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i16 = C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i16;
                }
                if ((i12 & 9363) != 9362) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c25613qMo31819i.mo31829s(i12 & 1, z10)) {
                    if (i17 != 0) {
                        interfaceC21233l5 = null;
                    }
                    interfaceC21233l11 = f16571a;
                    if (i13 != 0) {
                        interfaceC21233l12 = interfaceC21233l11;
                    } else {
                        interfaceC21233l12 = interfaceC21233l6;
                    }
                    if (i15 == 0) {
                        interfaceC21233l11 = interfaceC21233l7;
                    }
                    iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                    interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i.mo6436d1(C4932k.f16610a).mo6436d1(C6228J.a.f20952a).mo6436d1(C4937p.f16622a).mo6436d1(C4934m.f16617a), c25613qMo31819i);
                    interfaceC4289c = (InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h);
                    enumC4300n = (EnumC4300n) c25613qMo31819i.mo31835y(C21471o0.f69657n);
                    interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                    interfaceC9131C = (InterfaceC9131C) c25613qMo31819i.mo31835y(C21845c.f71070a);
                    interfaceC19679e = (InterfaceC19679e) c25613qMo31819i.mo31835y(C20127a.f65053a);
                    abstractC21289b = c25613qMo31819i.f88055a;
                    if (interfaceC21233l5 != null) {
                        c25613qMo31819i.mo31810P(1313917368);
                        interfaceC21222aM7173d2 = m7173d(interfaceC21233l, c25613qMo31819i, i12 & 14);
                        if (abstractC21289b instanceof C20973M0) {
                            C4060K.m6155g();
                            throw null;
                        }
                        c25613qMo31819i.mo31801G();
                        if (c25613qMo31819i.f88052S) {
                            c25613qMo31819i.mo31802H(interfaceC21222aM7173d2);
                        } else {
                            c25613qMo31819i.mo31828r();
                        }
                        m7174e(c25613qMo31819i, interfaceC4280iM6435c, iHashCode, interfaceC4289c, interfaceC9131C, interfaceC19679e, enumC4300n, interfaceC25533J0M31912T);
                        C25528H1.m31692c(interfaceC21233l5, b.f16577a, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC21233l11, c.f16578a, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC21233l12, d.f16579a, c25613qMo31819i);
                        c25613qMo31819i.m31917Y(true);
                        c25613qMo31819i.m31917Y(false);
                    } else {
                        c25613qMo31819i.mo31810P(1314774735);
                        interfaceC21222aM7173d = m7173d(interfaceC21233l, c25613qMo31819i, i12 & 14);
                        if (abstractC21289b instanceof C20973M0) {
                            C4060K.m6155g();
                            throw null;
                        }
                        c25613qMo31819i.mo31822l();
                        if (c25613qMo31819i.f88052S) {
                            c25613qMo31819i.mo31802H(interfaceC21222aM7173d);
                        } else {
                            c25613qMo31819i.mo31828r();
                        }
                        m7174e(c25613qMo31819i, interfaceC4280iM6435c, iHashCode, interfaceC4289c, interfaceC9131C, interfaceC19679e, enumC4300n, interfaceC25533J0M31912T);
                        C25528H1.m31692c(interfaceC21233l11, e.f16580a, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC21233l12, f.f16581a, c25613qMo31819i);
                        c25613qMo31819i.m31917Y(true);
                        c25613qMo31819i.m31917Y(false);
                    }
                    InterfaceC21233l<? super T, Unit> interfaceC21233l17 = interfaceC21233l12;
                    interfaceC21233l10 = interfaceC21233l11;
                    interfaceC21233l8 = interfaceC21233l5;
                    interfaceC21233l9 = interfaceC21233l17;
                } else {
                    c25613qMo31819i.mo31803I();
                    interfaceC21233l8 = interfaceC21233l5;
                    interfaceC21233l9 = interfaceC21233l6;
                    interfaceC21233l10 = interfaceC21233l7;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new g(interfaceC21233l, interfaceC4280i, interfaceC21233l8, interfaceC21233l9, interfaceC21233l10, i10, i11);
                }
            }
            i12 |= 24576;
            interfaceC21233l7 = interfaceC21233l4;
            if ((i12 & 9363) != 9362) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c25613qMo31819i.mo31829s(i12 & 1, z10)) {
                if (i17 != 0) {
                    interfaceC21233l5 = null;
                }
                interfaceC21233l11 = f16571a;
                if (i13 != 0) {
                    interfaceC21233l12 = interfaceC21233l11;
                } else {
                    interfaceC21233l12 = interfaceC21233l6;
                }
                if (i15 == 0) {
                    interfaceC21233l11 = interfaceC21233l7;
                }
                iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i.mo6436d1(C4932k.f16610a).mo6436d1(C6228J.a.f20952a).mo6436d1(C4937p.f16622a).mo6436d1(C4934m.f16617a), c25613qMo31819i);
                interfaceC4289c = (InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h);
                enumC4300n = (EnumC4300n) c25613qMo31819i.mo31835y(C21471o0.f69657n);
                interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                interfaceC9131C = (InterfaceC9131C) c25613qMo31819i.mo31835y(C21845c.f71070a);
                interfaceC19679e = (InterfaceC19679e) c25613qMo31819i.mo31835y(C20127a.f65053a);
                abstractC21289b = c25613qMo31819i.f88055a;
                if (interfaceC21233l5 != null) {
                    c25613qMo31819i.mo31810P(1313917368);
                    interfaceC21222aM7173d2 = m7173d(interfaceC21233l, c25613qMo31819i, i12 & 14);
                    if (abstractC21289b instanceof C20973M0) {
                        C4060K.m6155g();
                        throw null;
                    }
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(interfaceC21222aM7173d2);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    m7174e(c25613qMo31819i, interfaceC4280iM6435c, iHashCode, interfaceC4289c, interfaceC9131C, interfaceC19679e, enumC4300n, interfaceC25533J0M31912T);
                    C25528H1.m31692c(interfaceC21233l5, b.f16577a, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC21233l11, c.f16578a, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC21233l12, d.f16579a, c25613qMo31819i);
                    c25613qMo31819i.m31917Y(true);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    c25613qMo31819i.mo31810P(1314774735);
                    interfaceC21222aM7173d = m7173d(interfaceC21233l, c25613qMo31819i, i12 & 14);
                    if (abstractC21289b instanceof C20973M0) {
                        C4060K.m6155g();
                        throw null;
                    }
                    c25613qMo31819i.mo31822l();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(interfaceC21222aM7173d);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    m7174e(c25613qMo31819i, interfaceC4280iM6435c, iHashCode, interfaceC4289c, interfaceC9131C, interfaceC19679e, enumC4300n, interfaceC25533J0M31912T);
                    C25528H1.m31692c(interfaceC21233l11, e.f16580a, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC21233l12, f.f16581a, c25613qMo31819i);
                    c25613qMo31819i.m31917Y(true);
                    c25613qMo31819i.m31917Y(false);
                }
                InterfaceC21233l<? super T, Unit> interfaceC21233l18 = interfaceC21233l12;
                interfaceC21233l10 = interfaceC21233l11;
                interfaceC21233l8 = interfaceC21233l5;
                interfaceC21233l9 = interfaceC21233l18;
            } else {
                c25613qMo31819i.mo31803I();
                interfaceC21233l8 = interfaceC21233l5;
                interfaceC21233l9 = interfaceC21233l6;
                interfaceC21233l10 = interfaceC21233l7;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new g(interfaceC21233l, interfaceC4280i, interfaceC21233l8, interfaceC21233l9, interfaceC21233l10, i10, i11);
            }
        }
        i12 |= 3072;
        interfaceC21233l6 = interfaceC21233l3;
        i15 = i11 & 16;
        if (i15 != 0) {
            if ((i10 & 24576) == 0) {
                interfaceC21233l7 = interfaceC21233l4;
                if (c25613qMo31819i.mo31797C(interfaceC21233l7)) {
                    i16 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i16 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i16;
            }
            if ((i12 & 9363) != 9362) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c25613qMo31819i.mo31829s(i12 & 1, z10)) {
                if (i17 != 0) {
                    interfaceC21233l5 = null;
                }
                interfaceC21233l11 = f16571a;
                if (i13 != 0) {
                    interfaceC21233l12 = interfaceC21233l11;
                } else {
                    interfaceC21233l12 = interfaceC21233l6;
                }
                if (i15 == 0) {
                    interfaceC21233l11 = interfaceC21233l7;
                }
                iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i.mo6436d1(C4932k.f16610a).mo6436d1(C6228J.a.f20952a).mo6436d1(C4937p.f16622a).mo6436d1(C4934m.f16617a), c25613qMo31819i);
                interfaceC4289c = (InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h);
                enumC4300n = (EnumC4300n) c25613qMo31819i.mo31835y(C21471o0.f69657n);
                interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                interfaceC9131C = (InterfaceC9131C) c25613qMo31819i.mo31835y(C21845c.f71070a);
                interfaceC19679e = (InterfaceC19679e) c25613qMo31819i.mo31835y(C20127a.f65053a);
                abstractC21289b = c25613qMo31819i.f88055a;
                if (interfaceC21233l5 != null) {
                    c25613qMo31819i.mo31810P(1313917368);
                    interfaceC21222aM7173d2 = m7173d(interfaceC21233l, c25613qMo31819i, i12 & 14);
                    if (abstractC21289b instanceof C20973M0) {
                        C4060K.m6155g();
                        throw null;
                    }
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(interfaceC21222aM7173d2);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    m7174e(c25613qMo31819i, interfaceC4280iM6435c, iHashCode, interfaceC4289c, interfaceC9131C, interfaceC19679e, enumC4300n, interfaceC25533J0M31912T);
                    C25528H1.m31692c(interfaceC21233l5, b.f16577a, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC21233l11, c.f16578a, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC21233l12, d.f16579a, c25613qMo31819i);
                    c25613qMo31819i.m31917Y(true);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    c25613qMo31819i.mo31810P(1314774735);
                    interfaceC21222aM7173d = m7173d(interfaceC21233l, c25613qMo31819i, i12 & 14);
                    if (abstractC21289b instanceof C20973M0) {
                        C4060K.m6155g();
                        throw null;
                    }
                    c25613qMo31819i.mo31822l();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(interfaceC21222aM7173d);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    m7174e(c25613qMo31819i, interfaceC4280iM6435c, iHashCode, interfaceC4289c, interfaceC9131C, interfaceC19679e, enumC4300n, interfaceC25533J0M31912T);
                    C25528H1.m31692c(interfaceC21233l11, e.f16580a, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC21233l12, f.f16581a, c25613qMo31819i);
                    c25613qMo31819i.m31917Y(true);
                    c25613qMo31819i.m31917Y(false);
                }
                InterfaceC21233l<? super T, Unit> interfaceC21233l19 = interfaceC21233l12;
                interfaceC21233l10 = interfaceC21233l11;
                interfaceC21233l8 = interfaceC21233l5;
                interfaceC21233l9 = interfaceC21233l19;
            } else {
                c25613qMo31819i.mo31803I();
                interfaceC21233l8 = interfaceC21233l5;
                interfaceC21233l9 = interfaceC21233l6;
                interfaceC21233l10 = interfaceC21233l7;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new g(interfaceC21233l, interfaceC4280i, interfaceC21233l8, interfaceC21233l9, interfaceC21233l10, i10, i11);
            }
        }
        i12 |= 24576;
        interfaceC21233l7 = interfaceC21233l4;
        if ((i12 & 9363) != 9362) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c25613qMo31819i.mo31829s(i12 & 1, z10)) {
            if (i17 != 0) {
                interfaceC21233l5 = null;
            }
            interfaceC21233l11 = f16571a;
            if (i13 != 0) {
                interfaceC21233l12 = interfaceC21233l11;
            } else {
                interfaceC21233l12 = interfaceC21233l6;
            }
            if (i15 == 0) {
                interfaceC21233l11 = interfaceC21233l7;
            }
            iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i.mo6436d1(C4932k.f16610a).mo6436d1(C6228J.a.f20952a).mo6436d1(C4937p.f16622a).mo6436d1(C4934m.f16617a), c25613qMo31819i);
            interfaceC4289c = (InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h);
            enumC4300n = (EnumC4300n) c25613qMo31819i.mo31835y(C21471o0.f69657n);
            interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            interfaceC9131C = (InterfaceC9131C) c25613qMo31819i.mo31835y(C21845c.f71070a);
            interfaceC19679e = (InterfaceC19679e) c25613qMo31819i.mo31835y(C20127a.f65053a);
            abstractC21289b = c25613qMo31819i.f88055a;
            if (interfaceC21233l5 != null) {
                c25613qMo31819i.mo31810P(1313917368);
                interfaceC21222aM7173d2 = m7173d(interfaceC21233l, c25613qMo31819i, i12 & 14);
                if (abstractC21289b instanceof C20973M0) {
                    C4060K.m6155g();
                    throw null;
                }
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(interfaceC21222aM7173d2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                m7174e(c25613qMo31819i, interfaceC4280iM6435c, iHashCode, interfaceC4289c, interfaceC9131C, interfaceC19679e, enumC4300n, interfaceC25533J0M31912T);
                C25528H1.m31692c(interfaceC21233l5, b.f16577a, c25613qMo31819i);
                C25528H1.m31692c(interfaceC21233l11, c.f16578a, c25613qMo31819i);
                C25528H1.m31692c(interfaceC21233l12, d.f16579a, c25613qMo31819i);
                c25613qMo31819i.m31917Y(true);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(1314774735);
                interfaceC21222aM7173d = m7173d(interfaceC21233l, c25613qMo31819i, i12 & 14);
                if (abstractC21289b instanceof C20973M0) {
                    C4060K.m6155g();
                    throw null;
                }
                c25613qMo31819i.mo31822l();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(interfaceC21222aM7173d);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                m7174e(c25613qMo31819i, interfaceC4280iM6435c, iHashCode, interfaceC4289c, interfaceC9131C, interfaceC19679e, enumC4300n, interfaceC25533J0M31912T);
                C25528H1.m31692c(interfaceC21233l11, e.f16580a, c25613qMo31819i);
                C25528H1.m31692c(interfaceC21233l12, f.f16581a, c25613qMo31819i);
                c25613qMo31819i.m31917Y(true);
                c25613qMo31819i.m31917Y(false);
            }
            InterfaceC21233l<? super T, Unit> interfaceC21233l110 = interfaceC21233l12;
            interfaceC21233l10 = interfaceC21233l11;
            interfaceC21233l8 = interfaceC21233l5;
            interfaceC21233l9 = interfaceC21233l110;
        } else {
            c25613qMo31819i.mo31803I();
            interfaceC21233l8 = interfaceC21233l5;
            interfaceC21233l9 = interfaceC21233l6;
            interfaceC21233l10 = interfaceC21233l7;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new g(interfaceC21233l, interfaceC4280i, interfaceC21233l8, interfaceC21233l9, interfaceC21233l10, i10, i11);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final <T extends View> void m7171b(InterfaceC21233l<? super Context, ? extends T> interfaceC21233l, InterfaceC4280i interfaceC4280i, InterfaceC21233l<? super T, Unit> interfaceC21233l2, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        int i12;
        InterfaceC21233l<? super Context, ? extends T> interfaceC21233l3;
        InterfaceC21233l<? super T, Unit> interfaceC21233l4;
        InterfaceC4280i interfaceC4280i2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1783766393);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(interfaceC21233l) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16;
        }
        int i14 = i11 & 4;
        if (i14 != 0) {
            i12 |= C13449BR.showDescription;
        } else if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC21233l2) ? 256 : 128;
        }
        if (c25613qMo31819i.mo31829s(i12 & 1, (i12 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            if (i13 != 0) {
                interfaceC4280i = InterfaceC4280i.a.f14547a;
            }
            InterfaceC4280i interfaceC4280i3 = interfaceC4280i;
            h hVar = f16571a;
            InterfaceC21233l<? super T, Unit> interfaceC21233l5 = i14 != 0 ? hVar : interfaceC21233l2;
            interfaceC21233l3 = interfaceC21233l;
            m7170a(interfaceC21233l3, interfaceC4280i3, null, hVar, interfaceC21233l5, c25613qMo31819i, (i12 & 14) | 3072 | (i12 & 112) | (57344 & (i12 << 6)), 4);
            interfaceC4280i2 = interfaceC4280i3;
            interfaceC21233l4 = interfaceC21233l5;
        } else {
            interfaceC21233l3 = interfaceC21233l;
            c25613qMo31819i.mo31803I();
            interfaceC21233l4 = interfaceC21233l2;
            interfaceC4280i2 = interfaceC4280i;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new a(interfaceC21233l3, interfaceC4280i2, interfaceC21233l4, i10, i11);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final C4940s m7172c(C20956E c20956e) {
        C4940s c4940s = c20956e.f68138M;
        if (c4940s != null) {
            return c4940s;
        }
        throw C2497f.m3983a("Required value was null.");
    }

    /* JADX INFO: renamed from: d */
    public static final <T extends View> InterfaceC21222a<C20956E> m7173d(InterfaceC21233l<? super Context, ? extends T> interfaceC21233l, InterfaceC25604n interfaceC25604n, int i10) {
        int iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
        Context context = (Context) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
        C25613q.b bVarMo31806L = interfaceC25604n.mo31806L();
        InterfaceC3421n interfaceC3421n = (InterfaceC3421n) interfaceC25604n.mo31835y(C3424q.f11477a);
        View view = (View) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30413f);
        boolean zMo31797C = ((((i10 & 14) ^ 6) > 4 && interfaceC25604n.mo31809O(interfaceC21233l)) || (i10 & 6) == 4) | interfaceC25604n.mo31797C(context) | interfaceC25604n.mo31797C(bVarMo31806L) | interfaceC25604n.mo31797C(interfaceC3421n) | interfaceC25604n.mo31815e(iHashCode) | interfaceC25604n.mo31797C(view);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
            Object iVar = new i(context, interfaceC21233l, bVarMo31806L, interfaceC3421n, iHashCode, view);
            interfaceC25604n.mo31830t(iVar);
            objMo31795A = iVar;
        }
        return (InterfaceC21222a) objMo31795A;
    }

    /* JADX INFO: renamed from: e */
    public static final <T extends View> void m7174e(InterfaceC25604n interfaceC25604n, InterfaceC4280i interfaceC4280i, int i10, InterfaceC4289c interfaceC4289c, InterfaceC9131C interfaceC9131C, InterfaceC19679e interfaceC19679e, EnumC4300n enumC4300n, InterfaceC25523G interfaceC25523G) {
        InterfaceC21000g.f68439I.getClass();
        C25528H1.m31692c(interfaceC25523G, InterfaceC21000g.a.f68444e, interfaceC25604n);
        C25528H1.m31692c(interfaceC4280i, j.f16596a, interfaceC25604n);
        C25528H1.m31692c(interfaceC4289c, k.f16597a, interfaceC25604n);
        C25528H1.m31692c(interfaceC9131C, l.f16598a, interfaceC25604n);
        C25528H1.m31692c(interfaceC19679e, m.f16599a, interfaceC25604n);
        C25528H1.m31692c(enumC4300n, n.f16600a, interfaceC25604n);
        C25528H1.m31690a(interfaceC25604n, Integer.valueOf(i10), InterfaceC21000g.a.f68446g);
    }
}
