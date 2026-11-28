package K;

import Nj.C1699g;
import Qj.InterfaceC1833h;
import V0.C2558y;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p291o1.C5583s;
import p291o1.InterfaceC5569j;

/* JADX INFO: renamed from: K.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1529d0 implements I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1529d0 f9642a = new C1529d0();

    /* JADX INFO: renamed from: K.d0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends O0.i.c implements p291o1.r {

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public final Q.k f9643L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public boolean f9644M;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public boolean f9645Q;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public boolean f9646T;

        /* JADX INFO: renamed from: K.d0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1", f = "Indication.kt", l = {BR.isGreyedOut}, m = "invokeSuspend", v = 1)
        public static final class C0082a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f9647a;

            /* JADX INFO: renamed from: K.d0$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0083a<T> implements InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ kotlin.jvm.internal.D f9649a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ kotlin.jvm.internal.D f9650b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ kotlin.jvm.internal.D f9651c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ a f9652d;

                public C0083a(kotlin.jvm.internal.D d10, kotlin.jvm.internal.D d11, kotlin.jvm.internal.D d12, a aVar) {
                    this.f9649a = d10;
                    this.f9650b = d11;
                    this.f9651c = d12;
                    this.f9652d = aVar;
                }

                @Override // Qj.InterfaceC1833h
                public final Object emit(Object obj, Continuation continuation) {
                    Q.j jVar = (Q.j) obj;
                    boolean z10 = jVar instanceof Q.m.b;
                    kotlin.jvm.internal.D d10 = this.f9651c;
                    kotlin.jvm.internal.D d11 = this.f9650b;
                    kotlin.jvm.internal.D d12 = this.f9649a;
                    boolean z11 = true;
                    if (z10) {
                        d12.f62967a++;
                    } else if ((jVar instanceof Q.m.c) || (jVar instanceof Q.m.a)) {
                        d12.f62967a--;
                    } else if (jVar instanceof Q.g) {
                        d11.f62967a++;
                    } else if (jVar instanceof Q.h) {
                        d11.f62967a--;
                    } else if (jVar instanceof Q.d) {
                        d10.f62967a++;
                    } else if (jVar instanceof Q.e) {
                        d10.f62967a--;
                    }
                    boolean z12 = false;
                    boolean z13 = d12.f62967a > 0;
                    boolean z14 = d11.f62967a > 0;
                    boolean z15 = d10.f62967a > 0;
                    a aVar = this.f9652d;
                    if (aVar.f9644M != z13) {
                        aVar.f9644M = z13;
                        z12 = true;
                    }
                    if (aVar.f9645Q != z14) {
                        aVar.f9645Q = z14;
                        z12 = true;
                    }
                    if (aVar.f9646T != z15) {
                        aVar.f9646T = z15;
                    } else {
                        z11 = z12;
                    }
                    if (z11) {
                        C5583s.a(aVar);
                    }
                    return Unit.f62964a;
                }
            }

            public C0082a(Continuation<? super C0082a> continuation) {
                super(2, continuation);
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return a.this.new C0082a(continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((C0082a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f9647a;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    kotlin.jvm.internal.D d10 = new kotlin.jvm.internal.D();
                    kotlin.jvm.internal.D d11 = new kotlin.jvm.internal.D();
                    kotlin.jvm.internal.D d12 = new kotlin.jvm.internal.D();
                    a aVar2 = a.this;
                    Qj.o0 o0VarC = aVar2.f9643L.c();
                    C0083a c0083a = new C0083a(d10, d11, d12, aVar2);
                    this.f9647a = 1;
                    o0VarC.getClass();
                    if (Qj.o0.l(o0VarC, c0083a, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
                return Unit.f62964a;
            }
        }

        public a(Q.k kVar) {
            this.f9643L = kVar;
        }

        @Override // p291o1.r
        public final void i(p291o1.H h3) {
            h3.Z1();
            boolean z10 = this.f9644M;
            X0.a aVar = h3.f66522a;
            if (z10) {
                X0.e.u1(h3, C2558y.b(C2558y.f23304b, 0.3f), 0L, aVar.c(), 0.0f, 0, 122);
            } else if (this.f9645Q || this.f9646T) {
                X0.e.u1(h3, C2558y.b(C2558y.f23304b, 0.1f), 0L, aVar.c(), 0.0f, 0, 122);
            }
        }

        @Override // O0.i.c
        public final void j2() {
            C1699g.c(f2(), null, null, new C0082a(null), 3);
        }
    }

    @Override // K.I0
    public final InterfaceC5569j a(Q.k kVar) {
        return new a(kVar);
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    @Override // K.I0
    public final int hashCode() {
        return -1;
    }
}
