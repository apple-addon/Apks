package p212K;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p335Q.C4705g;
import p335Q.C4706h;
import p335Q.InterfaceC4709k;
import p683i1.C19072o;
import p683i1.EnumC19073p;
import p786o1.InterfaceC20955D0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K.v0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3056v0 extends InterfaceC4280i.c implements InterfaceC20955D0 {

    /* JADX INFO: renamed from: L */
    public InterfaceC4709k f9928L;

    /* JADX INFO: renamed from: M */
    public C4705g f9929M;

    /* JADX INFO: renamed from: K.v0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.HoverableNode$onPointerEvent$1", m24904f = "Hoverable.kt", m24905l = {89}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f9930a;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C3056v0.this.new a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f9930a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f9930a = 1;
                if (C3056v0.m4882r2(C3056v0.this, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: K.v0$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.HoverableNode$onPointerEvent$2", m24904f = "Hoverable.kt", m24905l = {90}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f9932a;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C3056v0.this.new b(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f9932a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f9932a = 1;
                if (C3056v0.m4883s2(C3056v0.this, this) == enumC18475a) {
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

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: r2 */
    public static final Object m4882r2(C3056v0 c3056v0, AbstractC18775c abstractC18775c) {
        C3050t0 c3050t0;
        C4705g c4705g;
        c3056v0.getClass();
        if (abstractC18775c instanceof C3050t0) {
            c3050t0 = (C3050t0) abstractC18775c;
            int i10 = c3050t0.f9915d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3050t0.f9915d = i10 - Integer.MIN_VALUE;
            } else {
                c3050t0 = new C3050t0(c3056v0, abstractC18775c);
            }
        } else {
            c3050t0 = new C3050t0(c3056v0, abstractC18775c);
        }
        Object obj = c3050t0.f9913b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3050t0.f9915d;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            if (c3056v0.f9929M == null) {
                C4705g c4705g2 = new C4705g();
                InterfaceC4709k interfaceC4709k = c3056v0.f9928L;
                c3050t0.f9912a = c4705g2;
                c3050t0.f9915d = 1;
                if (interfaceC4709k.mo6986b(c4705g2, c3050t0) == enumC18475a) {
                    return enumC18475a;
                }
                c4705g = c4705g2;
            }
            return Unit.f64582a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c4705g = c3050t0.f9912a;
        C8541r.m11034b(obj);
        c3056v0.f9929M = c4705g;
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: s2 */
    public static final Object m4883s2(C3056v0 c3056v0, AbstractC18775c abstractC18775c) {
        C3053u0 c3053u0;
        c3056v0.getClass();
        if (abstractC18775c instanceof C3053u0) {
            c3053u0 = (C3053u0) abstractC18775c;
            int i10 = c3053u0.f9920c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3053u0.f9920c = i10 - Integer.MIN_VALUE;
            } else {
                c3053u0 = new C3053u0(c3056v0, abstractC18775c);
            }
        } else {
            c3053u0 = new C3053u0(c3056v0, abstractC18775c);
        }
        Object obj = c3053u0.f9918a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3053u0.f9920c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            C4705g c4705g = c3056v0.f9929M;
            if (c4705g != null) {
                C4706h c4706h = new C4706h(c4705g);
                InterfaceC4709k interfaceC4709k = c3056v0.f9928L;
                c3053u0.f9920c = 1;
                if (interfaceC4709k.mo6986b(c4706h, c3053u0) == enumC18475a) {
                    return enumC18475a;
                }
            }
            return Unit.f64582a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(obj);
        c3056v0.f9929M = null;
        return Unit.f64582a;
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: k2 */
    public final void mo4791k2() {
        m4884t2();
    }

    @Override // p786o1.InterfaceC20955D0
    /* JADX INFO: renamed from: m1 */
    public final void mo4807m1() {
        m4884t2();
    }

    @Override // p786o1.InterfaceC20955D0
    /* JADX INFO: renamed from: p0 */
    public final void mo4808p0(C19072o c19072o, EnumC19073p enumC19073p, long j10) {
        if (enumC19073p == EnumC19073p.Main) {
            int i10 = c19072o.f61085f;
            if (i10 == 4) {
                C4101g.m6221c(m6437f2(), null, null, new a(null), 3);
            } else if (i10 == 5) {
                C4101g.m6221c(m6437f2(), null, null, new b(null), 3);
            }
        }
    }

    /* JADX INFO: renamed from: t2 */
    public final void m4884t2() {
        C4705g c4705g = this.f9929M;
        if (c4705g != null) {
            this.f9928L.mo6985a(new C4706h(c4705g));
            this.f9929M = null;
        }
    }
}
