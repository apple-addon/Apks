package p448Va;

import ai.C8537n;
import ai.C8541r;
import bi.C10076o;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p035Bd.C0354c;
import p170I.C2098c;
import p170I.C2134o;
import p170I.InterfaceC2041A;
import p170I.InterfaceC2125l;
import p234L0.C3408a;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p408Ta.AbstractC6399b;
import p408Ta.C6407f;
import p408Ta.C6425o;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Va.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.bubble.MetalShaderInputBubbleKt$animateInputBubble$2", m24904f = "MetalShaderInputBubble.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C7080v extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f23983a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LinkedHashMap f23984b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C7059a f23985c;

    /* JADX INFO: renamed from: Va.v$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.bubble.MetalShaderInputBubbleKt$animateInputBubble$2$1$1$1$1", m24904f = "MetalShaderInputBubble.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f23986a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C2098c<Float, C2134o> f23987b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC2125l<Float> f23988c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2098c<Float, C2134o> c2098c, InterfaceC2125l<Float> interfaceC2125l, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f23987b = c2098c;
            this.f23988c = interfaceC2125l;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f23987b, this.f23988c, continuation);
            aVar.f23986a = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f23986a;
            C3408a.m5310o(this.f23987b, 1.0f, this.f23988c, interfaceC4052G);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Va.v$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.bubble.MetalShaderInputBubbleKt$animateInputBubble$2$1$2$1", m24904f = "MetalShaderInputBubble.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f23989a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC6399b.c f23990b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC6399b.c cVar, Continuation continuation) {
            super(2, continuation);
            this.f23990b = cVar;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f23990b, continuation);
            bVar.f23989a = obj;
            return bVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f23989a;
            AbstractC6399b.c cVar = this.f23990b;
            cVar.getClass();
            cVar.getClass();
            C3408a.m5303h(cVar, null, cVar.f21531d, null, cVar.f21532e, interfaceC4052G);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Va.v$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.bubble.MetalShaderInputBubbleKt$animateInputBubble$2$1$2$2", m24904f = "MetalShaderInputBubble.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f23991a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC6399b.d f23992b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC6399b.d dVar, Continuation continuation) {
            super(2, continuation);
            this.f23992b = dVar;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f23992b, continuation);
            cVar.f23991a = obj;
            return cVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f23991a;
            AbstractC6399b.d dVar = this.f23992b;
            Float f10 = new Float(dVar.f21535d);
            InterfaceC2041A interfaceC2041A = this.f23992b.f21536e;
            C3408a.m5303h(dVar, f10, f10, interfaceC2041A, interfaceC2041A, interfaceC4052G);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Va.v$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.bubble.MetalShaderInputBubbleKt$animateInputBubble$2$2$1", m24904f = "MetalShaderInputBubble.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f23993a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC6399b.d f23994b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractC6399b.d dVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f23994b = dVar;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f23994b, continuation);
            dVar.f23993a = obj;
            return dVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f23993a;
            AbstractC6399b.d dVar = this.f23994b;
            Float first = dVar.m8662c().getFirst();
            InterfaceC2125l<Float> first2 = dVar.m8660a().getFirst();
            C3408a.m5303h(dVar, first, first, first2, first2, interfaceC4052G);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Va.v$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.bubble.MetalShaderInputBubbleKt$animateInputBubble$2$3$1", m24904f = "MetalShaderInputBubble.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f23995a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC6399b.d f23996b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AbstractC6399b.d dVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f23996b = dVar;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f23996b, continuation);
            eVar.f23995a = obj;
            return eVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f23995a;
            AbstractC6399b.d dVar = this.f23996b;
            Float first = dVar.m8662c().getFirst();
            InterfaceC2125l<Float> first2 = dVar.m8660a().getFirst();
            C3408a.m5303h(dVar, first, first, first2, first2, interfaceC4052G);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7080v(LinkedHashMap linkedHashMap, C7059a c7059a, Continuation continuation) {
        super(2, continuation);
        this.f23984b = linkedHashMap;
        this.f23985c = c7059a;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C7080v c7080v = new C7080v(this.f23984b, this.f23985c, continuation);
        c7080v.f23983a = obj;
        return c7080v;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C7080v) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        InterfaceC2125l<Float> interfaceC2125l;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f23983a;
        Iterator it = this.f23984b.entrySet().iterator();
        while (it.hasNext()) {
            C6407f c6407f = (C6407f) ((Map.Entry) it.next()).getValue();
            C2098c<Float, C2134o> c2098c = c6407f.f21557e;
            if (c2098c != null && (interfaceC2125l = c6407f.f21558f) != null) {
                C4101g.m6221c(interfaceC4052G, null, null, new a(c2098c, interfaceC2125l, null), 3);
            }
            for (AbstractC6399b abstractC6399b : C10076o.m14390t(c6407f.f21554b, c6407f.f21555c, c6407f.f21556d)) {
                if (!(abstractC6399b instanceof AbstractC6399b.b) && !(abstractC6399b instanceof AbstractC6399b.a)) {
                    if (abstractC6399b instanceof AbstractC6399b.c) {
                        C4101g.m6221c(interfaceC4052G, null, null, new b((AbstractC6399b.c) abstractC6399b, null), 3);
                    } else {
                        if (!(abstractC6399b instanceof AbstractC6399b.d)) {
                            throw new C8537n();
                        }
                        C4101g.m6221c(interfaceC4052G, null, null, new c((AbstractC6399b.d) abstractC6399b, null), 3);
                    }
                }
            }
        }
        C7059a c7059a = this.f23985c;
        C6425o c6425o = c7059a.f23853a;
        Iterator it2 = C10076o.m14390t(c6425o.f21630a, c6425o.f21631b).iterator();
        while (it2.hasNext()) {
            C4101g.m6221c(interfaceC4052G, null, null, new d((AbstractC6399b.d) it2.next(), null), 3);
        }
        Iterator it3 = C0354c.m568l(c7059a.f23854b.f21592a).iterator();
        while (it3.hasNext()) {
            C4101g.m6221c(interfaceC4052G, null, null, new e((AbstractC6399b.d) it3.next(), null), 3);
        }
        return Unit.f64582a;
    }
}
