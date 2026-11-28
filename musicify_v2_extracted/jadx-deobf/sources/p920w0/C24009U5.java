package p920w0;

import ai.C8541r;
import bi.C10086y;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19962D;
import kotlin.jvm.internal.C19981l;
import p170I.C2098c;
import p170I.C2134o;
import p170I.InterfaceC2049E;
import p170I.InterfaceC2125l;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p295O1.C4288b;
import p295O1.C4295i;
import p335Q.InterfaceC4708j;
import p335Q.InterfaceC4709k;
import p335Q.InterfaceC4711m;
import p355Qj.C4881o0;
import p355Qj.InterfaceC4866h;
import p558b0.C9658a;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p786o1.C21008k;
import p786o1.InterfaceC20950B;
import p803oi.InterfaceC21237p;
import p963y0.C25238Q;

/* JADX INFO: renamed from: w0.U5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24009U5 extends InterfaceC4280i.c implements InterfaceC20950B {

    /* JADX INFO: renamed from: L */
    public InterfaceC4709k f80428L;

    /* JADX INFO: renamed from: M */
    public boolean f80429M;

    /* JADX INFO: renamed from: Q */
    public InterfaceC2049E<Float> f80430Q;

    /* JADX INFO: renamed from: T */
    public boolean f80431T;

    /* JADX INFO: renamed from: U */
    public C2098c<Float, C2134o> f80432U;

    /* JADX INFO: renamed from: V */
    public C2098c<Float, C2134o> f80433V;

    /* JADX INFO: renamed from: W */
    public float f80434W;

    /* JADX INFO: renamed from: X */
    public float f80435X;

    /* JADX INFO: renamed from: w0.U5$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.material3.ThumbNode$measure$1", m24904f = "Switch.kt", m24905l = {C13449BR.lineSpacing}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f80436a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ float f80438c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f80438c = f10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C24009U5.this.new a(this.f80438c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f80436a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C24009U5 c24009u5 = C24009U5.this;
                C2098c<Float, C2134o> c2098c = c24009u5.f80433V;
                if (c2098c != null) {
                    Float f10 = new Float(this.f80438c);
                    InterfaceC2125l interfaceC2125l = c24009u5.f80431T ? C24199t5.f81591f : c24009u5.f80430Q;
                    this.f80436a = 1;
                    obj = C2098c.m3480c(c2098c, f10, interfaceC2125l, null, this, 12);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                }
                return Unit.f64582a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: w0.U5$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.material3.ThumbNode$measure$2", m24904f = "Switch.kt", m24905l = {C13449BR.lyrics}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f80439a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ float f80441c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f10, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f80441c = f10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C24009U5.this.new b(this.f80441c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f80439a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C24009U5 c24009u5 = C24009U5.this;
                C2098c<Float, C2134o> c2098c = c24009u5.f80432U;
                if (c2098c != null) {
                    Float f10 = new Float(this.f80441c);
                    InterfaceC2125l interfaceC2125l = c24009u5.f80431T ? C24199t5.f81591f : c24009u5.f80430Q;
                    this.f80439a = 1;
                    obj = C2098c.m3480c(c2098c, f10, interfaceC2125l, null, this, 12);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                }
                return Unit.f64582a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: w0.U5$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.material3.ThumbNode$onAttach$1", m24904f = "Switch.kt", m24905l = {C13449BR.isFollowButtonInactive}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f80442a;

        /* JADX INFO: renamed from: w0.U5$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C19962D f80444a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C24009U5 f80445b;

            public a(C19962D c19962d, C24009U5 c24009u5) {
                this.f80444a = c19962d;
                this.f80445b = c24009u5;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                InterfaceC4708j interfaceC4708j = (InterfaceC4708j) obj;
                boolean z10 = interfaceC4708j instanceof InterfaceC4711m.b;
                C19962D c19962d = this.f80444a;
                if (z10) {
                    c19962d.f64585a++;
                } else if ((interfaceC4708j instanceof InterfaceC4711m.c) || (interfaceC4708j instanceof InterfaceC4711m.a)) {
                    c19962d.f64585a--;
                }
                boolean z11 = c19962d.f64585a > 0;
                C24009U5 c24009u5 = this.f80445b;
                if (c24009u5.f80431T != z11) {
                    c24009u5.f80431T = z11;
                    C21008k.m27770g(c24009u5).m27571P();
                }
                return Unit.f64582a;
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C24009U5.this.new c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f80442a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C19962D c19962d = new C19962D();
                C24009U5 c24009u5 = C24009U5.this;
                C4881o0 c4881o0Mo6987c = c24009u5.f80428L.mo6987c();
                a aVar = new a(c19962d, c24009u5);
                this.f80442a = 1;
                c4881o0Mo6987c.getClass();
                if (C4881o0.m7109l(c4881o0Mo6987c, aVar, this) == enumC18475a) {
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

    public C24009U5() {
        throw null;
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: g2 */
    public final boolean mo4788g2() {
        return false;
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: j2 */
    public final void mo2987j2() {
        C4101g.m6221c(m6437f2(), null, null, new c(null), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        float f10;
        boolean z10 = (interfaceC20506Z.mo27066f(C4287a.m6453h(j10)) == 0 || interfaceC20506Z.mo27069x(C4287a.m6452g(j10)) == 0) ? false : true;
        if (this.f80431T) {
            f10 = C25238Q.f86204n;
        } else {
            f10 = (z10 || this.f80429M) ? C24199t5.f81586a : C24199t5.f81587b;
        }
        float fMo6312A1 = interfaceC20514d0.mo6312A1(f10);
        C2098c<Float, C2134o> c2098c = this.f80433V;
        int iFloatValue = (int) (c2098c != null ? c2098c.m3481d().floatValue() : fMo6312A1);
        if (!((iFloatValue >= 0) & (iFloatValue >= 0))) {
            C4295i.m6479a("width and height must be >= 0");
        }
        AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(C4288b.m6466h(iFloatValue, iFloatValue, iFloatValue, iFloatValue));
        float fMo6312A2 = interfaceC20514d0.mo6312A1((C24199t5.f81589d - interfaceC20514d0.mo6323r1(fMo6312A1)) / 2.0f);
        float fMo6312A3 = interfaceC20514d0.mo6312A1((C24199t5.f81588c - C24199t5.f81586a) - C24199t5.f81590e);
        boolean z11 = this.f80431T;
        if (z11 && this.f80429M) {
            fMo6312A2 = fMo6312A3 - interfaceC20514d0.mo6312A1(C25238Q.f86211u);
        } else if (z11 && !this.f80429M) {
            fMo6312A2 = interfaceC20514d0.mo6312A1(C25238Q.f86211u);
        } else if (this.f80429M) {
            fMo6312A2 = fMo6312A3;
        }
        C2098c<Float, C2134o> c2098c2 = this.f80433V;
        if (!C19981l.m26520b(c2098c2 != null ? (Float) c2098c2.f6784e.getValue() : null, fMo6312A1)) {
            C4101g.m6221c(m6437f2(), null, null, new a(fMo6312A1, null), 3);
        }
        C2098c<Float, C2134o> c2098c3 = this.f80432U;
        if (!C19981l.m26520b(c2098c3 != null ? (Float) c2098c3.f6784e.getValue() : null, fMo6312A2)) {
            C4101g.m6221c(m6437f2(), null, null, new b(fMo6312A2, null), 3);
        }
        if (Float.isNaN(this.f80435X) && Float.isNaN(this.f80434W)) {
            this.f80435X = fMo6312A1;
            this.f80434W = fMo6312A2;
        }
        return interfaceC20514d0.mo9770G0(iFloatValue, iFloatValue, C10086y.f36820a, new C9658a(abstractC20556y0Mo27057z, this, fMo6312A2));
    }
}
