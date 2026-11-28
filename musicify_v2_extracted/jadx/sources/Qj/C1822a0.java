package Qj;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Qj.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1822a0 implements InterfaceC1832g<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g f16059a;

    /* JADX INFO: renamed from: Qj.a0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1833h f16060a;

        /* JADX INFO: renamed from: Qj.a0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2", f = "Transform.kt", l = {50}, m = "emit")
        public static final class C0174a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f16061a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f16062b;

            public C0174a(Continuation continuation) {
                super(continuation);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                this.f16061a = obj;
                this.f16062b |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(InterfaceC1833h interfaceC1833h) {
            this.f16060a = interfaceC1833h;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // Qj.InterfaceC1833h
        public final Object emit(T t9, Continuation<? super Unit> continuation) {
            C0174a c0174a;
            if (continuation instanceof C0174a) {
                c0174a = (C0174a) continuation;
                int i10 = c0174a.f16062b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0174a.f16062b = i10 - Integer.MIN_VALUE;
                } else {
                    c0174a = new C0174a(continuation);
                }
            } else {
                c0174a = new C0174a(continuation);
            }
            Object obj = c0174a.f16061a;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = c0174a.f16062b;
            if (i11 == 0) {
                p020ai.r.b(obj);
                if (t9 != null) {
                    c0174a.f16062b = 1;
                    if (this.f16060a.emit(t9, c0174a) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    public C1822a0(InterfaceC1832g interfaceC1832g) {
        this.f16059a = interfaceC1832g;
    }

    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h<? super Object> interfaceC1833h, Continuation continuation) {
        Object objCollect = this.f16059a.collect(new a(interfaceC1833h), continuation);
        return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
    }
}
