package Qj;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v0 implements u0 {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.StartedLazily$command$1", f = "SharingStarted.kt", l = {BR.fullName}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<InterfaceC1833h<? super s0>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f16228b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ x0<Integer> f16229c;

        /* JADX INFO: renamed from: Qj.v0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0179a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ kotlin.jvm.internal.B f16230a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1833h<s0> f16231b;

            /* JADX INFO: renamed from: Qj.v0$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "kotlinx.coroutines.flow.StartedLazily$command$1$1", f = "SharingStarted.kt", l = {BR.hasArtistLink}, m = "emit")
            public static final class C0180a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f16232a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C0179a<T> f16233b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public int f16234c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0180a(C0179a<? super T> c0179a, Continuation<? super C0180a> continuation) {
                    super(continuation);
                    this.f16233b = c0179a;
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    this.f16232a = obj;
                    this.f16234c |= Integer.MIN_VALUE;
                    return this.f16233b.c(0, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C0179a(kotlin.jvm.internal.B b10, InterfaceC1833h<? super s0> interfaceC1833h) {
                this.f16230a = b10;
                this.f16231b = interfaceC1833h;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object c(int i10, Continuation<? super Unit> continuation) {
                C0180a c0180a;
                if (continuation instanceof C0180a) {
                    c0180a = (C0180a) continuation;
                    int i11 = c0180a.f16234c;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c0180a.f16234c = i11 - Integer.MIN_VALUE;
                    } else {
                        c0180a = new C0180a(this, continuation);
                    }
                } else {
                    c0180a = new C0180a(this, continuation);
                }
                Object obj = c0180a.f16232a;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i12 = c0180a.f16234c;
                if (i12 == 0) {
                    p020ai.r.b(obj);
                    if (i10 > 0) {
                        kotlin.jvm.internal.B b10 = this.f16230a;
                        if (!b10.f62965a) {
                            b10.f62965a = true;
                            s0 s0Var = s0.START;
                            c0180a.f16234c = 1;
                            if (this.f16231b.emit(s0Var, c0180a) == aVar) {
                                return aVar;
                            }
                        }
                    }
                    return Unit.f62964a;
                }
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
                return Unit.f62964a;
            }

            @Override // Qj.InterfaceC1833h
            public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return c(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(x0<Integer> x0Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f16229c = x0Var;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f16229c, continuation);
            aVar.f16228b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super s0> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f16227a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                C0179a c0179a = new C0179a(new kotlin.jvm.internal.B(), (InterfaceC1833h) this.f16228b);
                this.f16227a = 1;
                if (this.f16229c.collect(c0179a, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            throw new p020ai.h();
        }
    }

    @Override // Qj.u0
    public final InterfaceC1832g<s0> b(x0<Integer> x0Var) {
        return new m0(new a(x0Var, null));
    }

    public final String toString() {
        return "SharingStarted.Lazily";
    }
}
