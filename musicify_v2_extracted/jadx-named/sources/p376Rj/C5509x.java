package p376Rj;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Rj.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5509x {

    /* JADX INFO: renamed from: a */
    public static final a f18782a;

    /* JADX INFO: renamed from: Rj.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C19980k implements InterfaceC21238q<InterfaceC4866h<? super Object>, Object, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public static final a f18783a = new a(3, InterfaceC4866h.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super Object> interfaceC4866h, Object obj, Continuation<? super Unit> continuation) {
            return interfaceC4866h.emit(obj, continuation);
        }
    }

    static {
        a aVar = a.f18783a;
        C19981l.m26523e(aVar, "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>");
        C19968J.m26506d(3, aVar);
        f18782a = aVar;
    }
}
