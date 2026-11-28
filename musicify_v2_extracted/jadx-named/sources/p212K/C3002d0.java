package p212K;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19962D;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p335Q.C4702d;
import p335Q.C4703e;
import p335Q.C4705g;
import p335Q.C4706h;
import p335Q.InterfaceC4708j;
import p335Q.InterfaceC4709k;
import p335Q.InterfaceC4711m;
import p355Qj.C4881o0;
import p355Qj.InterfaceC4866h;
import p438V0.C7017y;
import p478X0.C7564a;
import p478X0.InterfaceC7568e;
import p786o1.C20962H;
import p786o1.C21024s;
import p786o1.InterfaceC21006j;
import p786o1.InterfaceC21022r;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3002d0 implements InterfaceC2958I0 {

    /* JADX INFO: renamed from: a */
    public static final C3002d0 f9754a = new C3002d0();

    /* JADX INFO: renamed from: K.d0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends InterfaceC4280i.c implements InterfaceC21022r {

        /* JADX INFO: renamed from: L */
        public final InterfaceC4709k f9755L;

        /* JADX INFO: renamed from: M */
        public boolean f9756M;

        /* JADX INFO: renamed from: Q */
        public boolean f9757Q;

        /* JADX INFO: renamed from: T */
        public boolean f9758T;

        /* JADX INFO: renamed from: K.d0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1", m24904f = "Indication.kt", m24905l = {C13449BR.isGreyedOut}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class C25972a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f9759a;

            /* JADX INFO: renamed from: K.d0$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C25973a<T> implements InterfaceC4866h {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ C19962D f9761a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C19962D f9762b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C19962D f9763c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ a f9764d;

                public C25973a(C19962D c19962d, C19962D c19962d2, C19962D c19962d3, a aVar) {
                    this.f9761a = c19962d;
                    this.f9762b = c19962d2;
                    this.f9763c = c19962d3;
                    this.f9764d = aVar;
                }

                @Override // p355Qj.InterfaceC4866h
                public final Object emit(Object obj, Continuation continuation) {
                    InterfaceC4708j interfaceC4708j = (InterfaceC4708j) obj;
                    boolean z10 = interfaceC4708j instanceof InterfaceC4711m.b;
                    C19962D c19962d = this.f9763c;
                    C19962D c19962d2 = this.f9762b;
                    C19962D c19962d3 = this.f9761a;
                    boolean z11 = true;
                    if (z10) {
                        c19962d3.f64585a++;
                    } else if ((interfaceC4708j instanceof InterfaceC4711m.c) || (interfaceC4708j instanceof InterfaceC4711m.a)) {
                        c19962d3.f64585a--;
                    } else if (interfaceC4708j instanceof C4705g) {
                        c19962d2.f64585a++;
                    } else if (interfaceC4708j instanceof C4706h) {
                        c19962d2.f64585a--;
                    } else if (interfaceC4708j instanceof C4702d) {
                        c19962d.f64585a++;
                    } else if (interfaceC4708j instanceof C4703e) {
                        c19962d.f64585a--;
                    }
                    boolean z12 = false;
                    boolean z13 = c19962d3.f64585a > 0;
                    boolean z14 = c19962d2.f64585a > 0;
                    boolean z15 = c19962d.f64585a > 0;
                    a aVar = this.f9764d;
                    if (aVar.f9756M != z13) {
                        aVar.f9756M = z13;
                        z12 = true;
                    }
                    if (aVar.f9757Q != z14) {
                        aVar.f9757Q = z14;
                        z12 = true;
                    }
                    if (aVar.f9758T != z15) {
                        aVar.f9758T = z15;
                    } else {
                        z11 = z12;
                    }
                    if (z11) {
                        C21024s.m27795a(aVar);
                    }
                    return Unit.f64582a;
                }
            }

            public C25972a(Continuation<? super C25972a> continuation) {
                super(2, continuation);
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return a.this.new C25972a(continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((C25972a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f9759a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C19962D c19962d = new C19962D();
                    C19962D c19962d2 = new C19962D();
                    C19962D c19962d3 = new C19962D();
                    a aVar = a.this;
                    C4881o0 c4881o0Mo6987c = aVar.f9755L.mo6987c();
                    C25973a c25973a = new C25973a(c19962d, c19962d2, c19962d3, aVar);
                    this.f9759a = 1;
                    c4881o0Mo6987c.getClass();
                    if (C4881o0.m7109l(c4881o0Mo6987c, c25973a, this) == enumC18475a) {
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

        public a(InterfaceC4709k interfaceC4709k) {
            this.f9755L = interfaceC4709k;
        }

        @Override // p786o1.InterfaceC21022r
        /* JADX INFO: renamed from: i */
        public final void mo4790i(C20962H c20962h) {
            c20962h.mo10035Z1();
            boolean z10 = this.f9756M;
            C7564a c7564a = c20962h.f68192a;
            if (z10) {
                InterfaceC7568e.m10047u1(c20962h, C7017y.m9469b(C7017y.f23605b, 0.3f), 0L, c7564a.mo10050c(), 0.0f, 0, 122);
            } else if (this.f9757Q || this.f9758T) {
                InterfaceC7568e.m10047u1(c20962h, C7017y.m9469b(C7017y.f23605b, 0.1f), 0L, c7564a.mo10050c(), 0.0f, 0, 122);
            }
        }

        @Override // p294O0.InterfaceC4280i.c
        /* JADX INFO: renamed from: j2 */
        public final void mo2987j2() {
            C4101g.m6221c(m6437f2(), null, null, new C25972a(null), 3);
        }
    }

    @Override // p212K.InterfaceC2958I0
    /* JADX INFO: renamed from: a */
    public final InterfaceC21006j mo4786a(InterfaceC4709k interfaceC4709k) {
        return new a(interfaceC4709k);
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    @Override // p212K.InterfaceC2958I0
    public final int hashCode() {
        return -1;
    }
}
