package Rj;

import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.J;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f18541a;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C5267k implements p308oi.q<InterfaceC1833h<? super Object>, Object, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f18542a = new a(3, InterfaceC1833h.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super Object> interfaceC1833h, Object obj, Continuation<? super Unit> continuation) {
            return interfaceC1833h.emit(obj, continuation);
        }
    }

    static {
        a aVar = a.f18542a;
        kotlin.jvm.internal.l.e(aVar, "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>");
        J.d(3, aVar);
        f18541a = aVar;
    }
}
