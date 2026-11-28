package Va;

import I.C1231c;
import I.C1255o;
import I.InterfaceC1249l;
import Nj.C1699g;
import Nj.G;
import Ta.AbstractC2377b;
import Ta.C2381f;
import Ta.C2390o;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderInputBubbleKt$animateInputBubble$2", f = "MetalShaderInputBubble.kt", l = {}, m = "invokeSuspend")
public final class v extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f23677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMap f23678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2560a f23679c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderInputBubbleKt$animateInputBubble$2$1$1$1$1", f = "MetalShaderInputBubble.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f23680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C1231c<Float, C1255o> f23681b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1249l<Float> f23682c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C1231c<Float, C1255o> c1231c, InterfaceC1249l<Float> interfaceC1249l, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f23681b = c1231c;
            this.f23682c = interfaceC1249l;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f23681b, this.f23682c, continuation);
            aVar.f23680a = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            G g10 = (G) this.f23680a;
            L0.a.o(this.f23681b, 1.0f, this.f23682c, g10);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderInputBubbleKt$animateInputBubble$2$1$2$1", f = "MetalShaderInputBubble.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f23683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AbstractC2377b.c f23684b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC2377b.c cVar, Continuation continuation) {
            super(2, continuation);
            this.f23684b = cVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f23684b, continuation);
            bVar.f23683a = obj;
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            G g10 = (G) this.f23683a;
            AbstractC2377b.c cVar = this.f23684b;
            cVar.getClass();
            cVar.getClass();
            L0.a.h(cVar, null, cVar.f21266d, null, cVar.f21267e, g10);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderInputBubbleKt$animateInputBubble$2$1$2$2", f = "MetalShaderInputBubble.kt", l = {}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f23685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AbstractC2377b.d f23686b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC2377b.d dVar, Continuation continuation) {
            super(2, continuation);
            this.f23686b = dVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f23686b, continuation);
            cVar.f23685a = obj;
            return cVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            G g10 = (G) this.f23685a;
            AbstractC2377b.d dVar = this.f23686b;
            Float f10 = new Float(dVar.f21270d);
            I.A a10 = this.f23686b.f21271e;
            L0.a.h(dVar, f10, f10, a10, a10, g10);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderInputBubbleKt$animateInputBubble$2$2$1", f = "MetalShaderInputBubble.kt", l = {}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f23687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AbstractC2377b.d f23688b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractC2377b.d dVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f23688b = dVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f23688b, continuation);
            dVar.f23687a = obj;
            return dVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            G g10 = (G) this.f23687a;
            AbstractC2377b.d dVar = this.f23688b;
            Float first = dVar.c().getFirst();
            InterfaceC1249l<Float> first2 = dVar.a().getFirst();
            L0.a.h(dVar, first, first, first2, first2, g10);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderInputBubbleKt$animateInputBubble$2$3$1", f = "MetalShaderInputBubble.kt", l = {}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f23689a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AbstractC2377b.d f23690b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AbstractC2377b.d dVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f23690b = dVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f23690b, continuation);
            eVar.f23689a = obj;
            return eVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            G g10 = (G) this.f23689a;
            AbstractC2377b.d dVar = this.f23690b;
            Float first = dVar.c().getFirst();
            InterfaceC1249l<Float> first2 = dVar.a().getFirst();
            L0.a.h(dVar, first, first, first2, first2, g10);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(LinkedHashMap linkedHashMap, C2560a c2560a, Continuation continuation) {
        super(2, continuation);
        this.f23678b = linkedHashMap;
        this.f23679c = c2560a;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        v vVar = new v(this.f23678b, this.f23679c, continuation);
        vVar.f23677a = obj;
        return vVar;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((v) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        InterfaceC1249l<Float> interfaceC1249l;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        G g10 = (G) this.f23677a;
        Iterator it = this.f23678b.entrySet().iterator();
        while (it.hasNext()) {
            C2381f c2381f = (C2381f) ((Map.Entry) it.next()).getValue();
            C1231c<Float, C1255o> c1231c = c2381f.f21292e;
            if (c1231c != null && (interfaceC1249l = c2381f.f21293f) != null) {
                C1699g.c(g10, null, null, new a(c1231c, interfaceC1249l, null), 3);
            }
            for (AbstractC2377b abstractC2377b : p042bi.o.t(c2381f.f21289b, c2381f.f21290c, c2381f.f21291d)) {
                if (!(abstractC2377b instanceof AbstractC2377b.C0220b) && !(abstractC2377b instanceof AbstractC2377b.a)) {
                    if (abstractC2377b instanceof AbstractC2377b.c) {
                        C1699g.c(g10, null, null, new b((AbstractC2377b.c) abstractC2377b, null), 3);
                    } else {
                        if (!(abstractC2377b instanceof AbstractC2377b.d)) {
                            throw new p020ai.n();
                        }
                        C1699g.c(g10, null, null, new c((AbstractC2377b.d) abstractC2377b, null), 3);
                    }
                }
            }
        }
        C2560a c2560a = this.f23679c;
        C2390o c2390o = c2560a.f23549a;
        Iterator it2 = p042bi.o.t(c2390o.f21364a, c2390o.f21365b).iterator();
        while (it2.hasNext()) {
            C1699g.c(g10, null, null, new d((AbstractC2377b.d) it2.next(), null), 3);
        }
        Iterator it3 = Bd.c.l(c2560a.f23550b.f21327a).iterator();
        while (it3.hasNext()) {
            C1699g.c(g10, null, null, new e((AbstractC2377b.d) it3.next(), null), 3);
        }
        return Unit.f62964a;
    }
}
