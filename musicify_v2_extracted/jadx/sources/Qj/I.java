package Qj;

import Rj.C2043a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I implements InterfaceC1832g<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g f15970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f15971b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1", f = "Limit.kt", l = {112}, m = "collect")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f15972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15973b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f15975d;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f15972a = obj;
            this.f15973b |= Integer.MIN_VALUE;
            return I.this.collect(null, this);
        }
    }

    public I(InterfaceC1832g interfaceC1832g, int i10) {
        this.f15970a = interfaceC1832g;
        this.f15971b = i10;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h<? super Object> interfaceC1833h, Continuation<? super Unit> continuation) {
        a aVar;
        Object obj;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f15973b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f15973b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj2 = aVar.f15972a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f15973b;
        if (i11 == 0) {
            p020ai.r.b(obj2);
            Object obj3 = new Object();
            kotlin.jvm.internal.D d10 = new kotlin.jvm.internal.D();
            try {
                InterfaceC1832g interfaceC1832g = this.f15970a;
                J j10 = new J(d10, this.f15971b, interfaceC1833h, obj3);
                aVar.f15975d = obj3;
                aVar.f15973b = 1;
                if (interfaceC1832g.collect(j10, aVar) == aVar2) {
                    return aVar2;
                }
            } catch (C2043a e10) {
                e = e10;
                obj = obj3;
                if (e.f18461a != obj) {
                    throw e;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = aVar.f15975d;
            try {
                p020ai.r.b(obj2);
            } catch (C2043a e11) {
                e = e11;
                if (e.f18461a != obj) {
                    throw e;
                }
            }
        }
        return Unit.f62964a;
    }
}
