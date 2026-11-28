package p558b0;

import ai.C8541r;
import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p039Bh.C0404b;
import p064Ck.C0720v;
import p089E1.C0952L;
import p089E1.C0954N;
import p089E1.C0963X;
import p089E1.C0982q;
import p089E1.InterfaceC0942B;
import p089E1.InterfaceC0945E;
import p151H0.C1852h;
import p214K1.EnumC3075g;
import p253M0.AbstractC3574g;
import p292Nj.C4054H;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p293O.C4235n1;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.InterfaceC4289c;
import p377S.C5605l;
import p419U0.C6544d;
import p683i1.C19051M;
import p683i1.InterfaceC19043E;
import p757m1.InterfaceC20458A;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p807p0.C21313Q;
import p807p0.C21314S;
import p807p0.C21345l0;
import p807p0.C21353p0;
import p807p0.C21359s0;
import p807p0.EnumC21312P;
import p807p0.InterfaceC21356r;
import p808p1.C21471o0;
import p902ui.C23539j;
import p921w1.C24281v;
import p921w1.InterfaceC24253L;
import p984z0.C25512C0;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25659Q;
import p985z1.C25664W;
import p985z1.C25672c;

/* JADX INFO: renamed from: b0.B0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9585B0 {

    /* JADX INFO: renamed from: b0.B0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21356r {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ long f34679a;

        public a(long j10) {
            this.f34679a = j10;
        }

        @Override // p807p0.InterfaceC21356r
        /* JADX INFO: renamed from: a */
        public final long mo13967a() {
            return this.f34679a;
        }
    }

    /* JADX INFO: renamed from: b0.B0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC9700m1 f34680a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C21353p0 f34681b;

        /* JADX INFO: renamed from: b0.B0$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1", m24904f = "CoreTextField.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ Object f34682a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC19043E f34683b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ InterfaceC9700m1 f34684c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ C21353p0 f34685d;

            /* JADX INFO: renamed from: b0.B0$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$1", m24904f = "CoreTextField.kt", m24905l = {1114}, m24906m = "invokeSuspend", m24907v = 1)
            public static final class C26116a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a */
                public int f34686a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC19043E f34687b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC9700m1 f34688c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C26116a(InterfaceC19043E interfaceC19043E, InterfaceC9700m1 interfaceC9700m1, Continuation<? super C26116a> continuation) {
                    super(2, continuation);
                    this.f34687b = interfaceC19043E;
                    this.f34688c = interfaceC9700m1;
                }

                @Override // gi.AbstractC18773a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C26116a(this.f34687b, this.f34688c, continuation);
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                    return ((C26116a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
                    int i10 = this.f34686a;
                    if (i10 == 0) {
                        C8541r.m11034b(obj);
                        this.f34686a = 1;
                        Object objM6146e = C4054H.m6146e(new C9656Z0(this.f34687b, this.f34688c, null), this);
                        if (objM6146e != obj2) {
                            objM6146e = Unit.f64582a;
                        }
                        if (objM6146e == obj2) {
                            return obj2;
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

            /* JADX INFO: renamed from: b0.B0$b$a$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$2", m24904f = "CoreTextField.kt", m24905l = {1117}, m24906m = "invokeSuspend", m24907v = 1)
            public static final class C26117b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a */
                public int f34689a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC19043E f34690b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C21353p0 f34691c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C26117b(InterfaceC19043E interfaceC19043E, C21353p0 c21353p0, Continuation<? super C26117b> continuation) {
                    super(2, continuation);
                    this.f34690b = interfaceC19043E;
                    this.f34691c = c21353p0;
                }

                @Override // gi.AbstractC18773a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C26117b(this.f34690b, this.f34691c, continuation);
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                    return ((C26117b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    int i10 = this.f34689a;
                    if (i10 == 0) {
                        C8541r.m11034b(obj);
                        C0720v c0720v = new C0720v(this.f34691c, 1);
                        this.f34689a = 1;
                        if (C4235n1.m6399e(this.f34690b, null, null, c0720v, this, 7) == enumC18475a) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC19043E interfaceC19043E, InterfaceC9700m1 interfaceC9700m1, C21353p0 c21353p0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f34683b = interfaceC19043E;
                this.f34684c = interfaceC9700m1;
                this.f34685d = c21353p0;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f34683b, this.f34684c, this.f34685d, continuation);
                aVar.f34682a = obj;
                return aVar;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f34682a;
                EnumC4056I enumC4056I = EnumC4056I.UNDISPATCHED;
                InterfaceC19043E interfaceC19043E = this.f34683b;
                C4101g.m6221c(interfaceC4052G, null, enumC4056I, new C26116a(interfaceC19043E, this.f34684c, null), 1);
                C4101g.m6221c(interfaceC4052G, null, enumC4056I, new C26117b(interfaceC19043E, this.f34685d, null), 1);
                return Unit.f64582a;
            }
        }

        public b(InterfaceC9700m1 interfaceC9700m1, C21353p0 c21353p0) {
            this.f34680a = interfaceC9700m1;
            this.f34681b = c21353p0;
        }

        @Override // androidx.compose.p555ui.input.pointer.PointerInputEventHandler
        public final Object invoke(InterfaceC19043E interfaceC19043E, Continuation<? super Unit> continuation) {
            Object objM6146e = C4054H.m6146e(new a(interfaceC19043E, this.f34680a, this.f34681b, null), continuation);
            return objM6146e == EnumC18475a.COROUTINE_SUSPENDED ? objM6146e : Unit.f64582a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r14v5 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    /* JADX INFO: renamed from: a */
    public static final void m13960a(final p089E1.C0952L r65, final p803oi.InterfaceC21233l r66, final p294O0.InterfaceC4280i r67, final p985z1.C25665X r68, final p089E1.InterfaceC0965Z r69, final p803oi.InterfaceC21233l r70, final p335Q.InterfaceC4709k r71, final p438V0.C6997i0 r72, final boolean r73, final int r74, final int r75, final p089E1.C0982q r76, final p558b0.C9635S0 r77, final boolean r78, final p151H0.C1852h r79, p984z0.InterfaceC25604n r80, final int r81, final int r82) {
        /*
            Method dump skipped, instruction units count: 2557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p558b0.C9585B0.m13960a(E1.L, oi.l, O0.i, z1.X, E1.Z, oi.l, Q.k, V0.i0, boolean, int, int, E1.q, b0.S0, boolean, H0.h, z0.n, int, int):void");
    }

    /* JADX INFO: renamed from: b */
    public static final void m13961b(final InterfaceC4280i interfaceC4280i, final C21353p0 c21353p0, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2036174316);
        int i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(c21353p0) ? 32 : 16);
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, true);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C0404b.m722c(c21353p0, c1852h, c25613qMo31819i, (i11 >> 3) & 126);
            c25613qMo31819i.m31917Y(true);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(c21353p0, c1852h, i10) { // from class: b0.j0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C21353p0 f35076b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C1852h f35077c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(385);
                    C21353p0 c21353p1 = this.f35076b;
                    C1852h c1852h2 = this.f35077c;
                    C9585B0.m13961b(this.f35075a, c21353p1, c1852h2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static final void m13962c(C21353p0 c21353p0, boolean z10, InterfaceC25604n interfaceC25604n, int i10) {
        C9625O1 c9625o1M14004d;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(626339208);
        int i11 = (c25613qMo31819i.mo31797C(c21353p0) ? 4 : 2) | i10 | (c25613qMo31819i.mo31813c(z10) ? 32 : 16);
        if (!c25613qMo31819i.mo31829s(i11 & 1, (i11 & 19) != 18)) {
            c25613qMo31819i.mo31803I();
        } else if (z10) {
            c25613qMo31819i.mo31810P(1530097388);
            C9641U0 c9641u0 = c21353p0.f69342d;
            C25659Q c25659q = null;
            if (c9641u0 != null && (c9625o1M14004d = c9641u0.m14004d()) != null) {
                C25659Q c25659q2 = c9625o1M14004d.f34860a;
                C9641U0 c9641u1 = c21353p0.f69342d;
                if (!(c9641u1 != null ? c9641u1.f34932p : true)) {
                    c25659q = c25659q2;
                }
            }
            if (c25659q == null) {
                c25613qMo31819i.mo31810P(1530097387);
            } else {
                c25613qMo31819i.mo31810P(1530097388);
                if (C25664W.m31988d(c21353p0.m28121n().f3075b)) {
                    c25613qMo31819i.mo31810P(2062097806);
                } else {
                    c25613qMo31819i.mo31810P(2109807302);
                    int iMo1645b = c21353p0.f69340b.mo1645b((int) (c21353p0.m28121n().f3075b >> 32));
                    int iMo1645b2 = c21353p0.f69340b.mo1645b((int) (c21353p0.m28121n().f3075b & 4294967295L));
                    EnumC3075g enumC3075gM31970a = c25659q.m31970a(iMo1645b);
                    EnumC3075g enumC3075gM31970a2 = c25659q.m31970a(Math.max(iMo1645b2 - 1, 0));
                    C9641U0 c9641u2 = c21353p0.f69342d;
                    if (c9641u2 == null || !((Boolean) c9641u2.f34929m.getValue()).booleanValue()) {
                        c25613qMo31819i.mo31810P(2062097806);
                    } else {
                        c25613qMo31819i.mo31810P(2110225306);
                        C21359s0.m28133a(true, enumC3075gM31970a, c21353p0, c25613qMo31819i, ((i11 << 6) & 896) | 6);
                    }
                    c25613qMo31819i.m31917Y(false);
                    C9641U0 c9641u3 = c21353p0.f69342d;
                    if (c9641u3 == null || !((Boolean) c9641u3.f34930n.getValue()).booleanValue()) {
                        c25613qMo31819i.mo31810P(2062097806);
                    } else {
                        c25613qMo31819i.mo31810P(2110574459);
                        C21359s0.m28133a(false, enumC3075gM31970a2, c21353p0, c25613qMo31819i, ((i11 << 6) & 896) | 6);
                    }
                    c25613qMo31819i.m31917Y(false);
                }
                c25613qMo31819i.m31917Y(false);
                C9641U0 c9641u4 = c21353p0.f69342d;
                if (c9641u4 != null) {
                    boolean zM26521c = C19981l.m26521c(c21353p0.f69360v.f3074a.f88265b, c21353p0.m28121n().f3074a.f88265b);
                    C25512C0 c25512c0 = c9641u4.f34928l;
                    if (!zM26521c) {
                        c25512c0.setValue(Boolean.FALSE);
                    }
                    if (c9641u4.m14002b()) {
                        if (((Boolean) c25512c0.getValue()).booleanValue()) {
                            c21353p0.m28125r();
                        } else {
                            c21353p0.m28122o();
                        }
                    }
                    Unit unit = Unit.f64582a;
                }
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(false);
        } else {
            c25613qMo31819i.mo31810P(1989076778);
            c25613qMo31819i.m31917Y(false);
            c21353p0.m28122o();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C9705o0(c21353p0, z10, i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static final void m13963d(C21353p0 c21353p0, InterfaceC25604n interfaceC25604n, int i10) {
        C25672c c25672cM28120m;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1436003720);
        int i11 = (c25613qMo31819i.mo31797C(c21353p0) ? 4 : 2) | i10;
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 3) != 2)) {
            C9641U0 c9641u0 = c21353p0.f69342d;
            if (c9641u0 == null || !((Boolean) c9641u0.f34931o.getValue()).booleanValue() || (c25672cM28120m = c21353p0.m28120m()) == null || c25672cM28120m.f88265b.length() <= 0) {
                c25613qMo31819i.mo31810P(2132946858);
            } else {
                c25613qMo31819i.mo31810P(-2112351432);
                boolean zMo31809O = c25613qMo31819i.mo31809O(c21353p0);
                Object objMo31795A = c25613qMo31819i.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (zMo31809O || objMo31795A == c26305a) {
                    objMo31795A = new C21345l0(c21353p0);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                InterfaceC9700m1 interfaceC9700m1 = (InterfaceC9700m1) objMo31795A;
                InterfaceC4289c interfaceC4289c = (InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h);
                InterfaceC0942B interfaceC0942B = c21353p0.f69340b;
                long j10 = c21353p0.m28121n().f3075b;
                int i12 = C25664W.f88246c;
                int iMo1645b = interfaceC0942B.mo1645b((int) (j10 >> 32));
                C9641U0 c9641u1 = c21353p0.f69342d;
                C9625O1 c9625o1M14004d = c9641u1 != null ? c9641u1.m14004d() : null;
                C19981l.m26522d(c9625o1M14004d);
                C25659Q c25659q = c9625o1M14004d.f34860a;
                C6544d c6544dM31972c = c25659q.m31972c(C23539j.m29860h(iMo1645b, 0, c25659q.f88231a.f88221a.f88265b.length()));
                final long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((interfaceC4289c.mo6312A1(C9712q1.f35171a) / 2) + c6544dM31972c.f22021a)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(c6544dM31972c.f22024d)));
                boolean zMo31816f = c25613qMo31819i.mo31816f(jFloatToRawIntBits);
                Object objMo31795A2 = c25613qMo31819i.mo31795A();
                if (zMo31816f || objMo31795A2 == c26305a) {
                    objMo31795A2 = new a(jFloatToRawIntBits);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                InterfaceC21356r interfaceC21356r = (InterfaceC21356r) objMo31795A2;
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                boolean zMo31797C = c25613qMo31819i.mo31797C(interfaceC9700m1) | c25613qMo31819i.mo31797C(c21353p0);
                Object objMo31795A3 = c25613qMo31819i.mo31795A();
                if (zMo31797C || objMo31795A3 == c26305a) {
                    objMo31795A3 = new b(interfaceC9700m1, c21353p0);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                InterfaceC4280i interfaceC4280iM25265b = C19051M.m25265b(aVar, interfaceC9700m1, (PointerInputEventHandler) objMo31795A3);
                boolean zMo31816f2 = c25613qMo31819i.mo31816f(jFloatToRawIntBits);
                Object objMo31795A4 = c25613qMo31819i.mo31795A();
                if (zMo31816f2 || objMo31795A4 == c26305a) {
                    objMo31795A4 = new InterfaceC21233l() { // from class: b0.m0
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            ((InterfaceC24253L) obj).mo11527d(C21314S.f69236c, new C21313Q(EnumC9597F0.Cursor, jFloatToRawIntBits, EnumC21312P.Middle, true));
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A4);
                }
                C9680g.m14022a(interfaceC21356r, C24281v.m30493b(interfaceC4280iM25265b, false, (InterfaceC21233l) objMo31795A4), 0L, c25613qMo31819i, 0, 4);
            }
            c25613qMo31819i.m31917Y(false);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C9702n0(i10, 0, c21353p0);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m13964e(C9641U0 c9641u0) {
        C0963X c0963x = c9641u0.f34921e;
        if (c0963x != null) {
            c9641u0.f34938v.invoke(C0952L.m1660a(c9641u0.f34920d.f3140a, null, 0L, 3));
            C0954N c0954n = c0963x.f3106a;
            AtomicReference<C0963X> atomicReference = c0954n.f3079b;
            while (!atomicReference.compareAndSet(c0963x, null)) {
                if (atomicReference.get() != c0963x) {
                }
            }
            c0954n.f3078a.mo1650c();
        }
        c9641u0.f34921e = null;
    }

    /* JADX INFO: renamed from: f */
    public static final void m13965f(C9641U0 c9641u0, C0952L c0952l, InterfaceC0942B interfaceC0942B) {
        AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
        InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
        AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
        try {
            C9625O1 c9625o1M14004d = c9641u0.m14004d();
            if (c9625o1M14004d == null) {
                return;
            }
            C0963X c0963x = c9641u0.f34921e;
            if (c0963x == null) {
                return;
            }
            InterfaceC20458A interfaceC20458AM14003c = c9641u0.m14003c();
            if (interfaceC20458AM14003c == null) {
                return;
            }
            C9721t1.m14038a(c0952l, c9641u0.f34917a, c9625o1M14004d.f34860a, interfaceC20458AM14003c, c0963x, c9641u0.m14002b(), interfaceC0942B);
            Unit unit = Unit.f64582a;
        } finally {
            AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
        }
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [E1.X, T, java.lang.Object] */
    /* JADX INFO: renamed from: g */
    public static final void m13966g(C0954N c0954n, C9641U0 c9641u0, C0952L c0952l, C0982q c0982q, InterfaceC0942B interfaceC0942B) {
        C19964F c19964f = new C19964F();
        C9715r1 c9715r1 = new C9715r1(c9641u0.f34920d, c9641u0.f34938v, c19964f);
        InterfaceC0945E interfaceC0945E = c0954n.f3078a;
        interfaceC0945E.mo1654g(c0952l, c0982q, c9715r1, c9641u0.f34939w);
        ?? c0963x = new C0963X(c0954n, interfaceC0945E);
        c0954n.f3079b.set((C0963X) c0963x);
        c19964f.f64587a = c0963x;
        c9641u0.f34921e = c0963x;
        m13965f(c9641u0, c0952l, interfaceC0942B);
    }
}
