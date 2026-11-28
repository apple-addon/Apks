package p958xh;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19964F;
import p048C4.C0558f;
import p292Nj.C4054H;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p355Qj.C4877m0;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: xh.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableKt$restartable$2", m24904f = "AnchoredDraggable.kt", m24905l = {718}, m24906m = "invokeSuspend")
public final class C25168h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f85877a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f85878b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC19983n f85879c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC18781i f85880d;

    /* JADX INFO: renamed from: xh.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19964F<InterfaceC4124r0> f85881a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4052G f85882b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC18781i f85883c;

        /* JADX INFO: renamed from: xh.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableKt$restartable$2$1$2", m24904f = "AnchoredDraggable.kt", m24905l = {724}, m24906m = "invokeSuspend")
        public static final class C26290a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f85884a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AbstractC18781i f85885b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ Object f85886c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ InterfaceC4052G f85887d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C26290a(InterfaceC21237p<Object, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Object obj, InterfaceC4052G interfaceC4052G, Continuation<? super C26290a> continuation) {
                super(2, continuation);
                this.f85885b = (AbstractC18781i) interfaceC21237p;
                this.f85886c = obj;
                this.f85887d = interfaceC4052G;
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [gi.i, oi.p] */
            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C26290a(this.f85885b, this.f85886c, this.f85887d, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((C26290a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Type inference failed for: r4v1, types: [gi.i, oi.p] */
            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f85884a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    this.f85884a = 1;
                    if (this.f85885b.invoke(this.f85886c, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                C4054H.m6145d(this.f85887d, new C25160a());
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: xh.h$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableKt$restartable$2$1", m24904f = "AnchoredDraggable.kt", m24905l = {721}, m24906m = "emit")
        public static final class b extends AbstractC18775c {

            /* JADX INFO: renamed from: a */
            public a f85888a;

            /* JADX INFO: renamed from: b */
            public Object f85889b;

            /* JADX INFO: renamed from: c */
            public InterfaceC4124r0 f85890c;

            /* JADX INFO: renamed from: d */
            public /* synthetic */ Object f85891d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ a<T> f85892e;

            /* JADX INFO: renamed from: f */
            public int f85893f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(a<? super T> aVar, Continuation<? super b> continuation) {
                super(continuation);
                this.f85892e = aVar;
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                this.f85891d = obj;
                this.f85893f |= Integer.MIN_VALUE;
                return this.f85892e.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(C19964F<InterfaceC4124r0> c19964f, InterfaceC4052G interfaceC4052G, InterfaceC21237p<Object, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p) {
            this.f85881a = c19964f;
            this.f85882b = interfaceC4052G;
            this.f85883c = (AbstractC18781i) interfaceC21237p;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r2v2, types: [gi.i, oi.p] */
        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation<? super Unit> continuation) {
            b bVar;
            if (continuation instanceof b) {
                bVar = (b) continuation;
                int i10 = bVar.f85893f;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f85893f = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(this, continuation);
                }
            } else {
                bVar = new b(this, continuation);
            }
            Object obj2 = bVar.f85891d;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = bVar.f85893f;
            if (i11 == 0) {
                C8541r.m11034b(obj2);
                InterfaceC4124r0 interfaceC4124r0 = this.f85881a.f64587a;
                if (interfaceC4124r0 != null) {
                    interfaceC4124r0.mo6132a(new C25160a());
                    bVar.f85888a = this;
                    bVar.f85889b = obj;
                    bVar.f85890c = interfaceC4124r0;
                    bVar.f85893f = 1;
                    if (interfaceC4124r0.mo6130L(bVar) == enumC18475a) {
                        return enumC18475a;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = bVar.f85889b;
                this = bVar.f85888a;
                C8541r.m11034b(obj2);
            }
            C19964F<InterfaceC4124r0> c19964f = this.f85881a;
            EnumC4056I enumC4056I = EnumC4056I.UNDISPATCHED;
            ?? r10 = this.f85883c;
            InterfaceC4052G interfaceC4052G = this.f85882b;
            c19964f.f64587a = (T) C4101g.m6221c(interfaceC4052G, null, enumC4056I, new C26290a(r10, obj, interfaceC4052G, null), 1);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C25168h(InterfaceC21222a<Object> interfaceC21222a, InterfaceC21237p<Object, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Continuation<? super C25168h> continuation) {
        super(2, continuation);
        this.f85879c = (AbstractC19983n) interfaceC21222a;
        this.f85880d = (AbstractC18781i) interfaceC21237p;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.jvm.internal.n, oi.a] */
    /* JADX WARN: Type inference failed for: r2v1, types: [gi.i, oi.p] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C25168h c25168h = new C25168h(this.f85879c, this.f85880d, continuation);
        c25168h.f85878b = obj;
        return c25168h;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C25168h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.jvm.internal.n, oi.a] */
    /* JADX WARN: Type inference failed for: r5v0, types: [gi.i, oi.p] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f85877a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f85878b;
            C19964F c19964f = new C19964F();
            C4877m0 c4877m0M1097l = C0558f.m1097l(this.f85879c);
            a aVar = new a(c19964f, interfaceC4052G, this.f85880d);
            this.f85877a = 1;
            if (c4877m0M1097l.collect(aVar, this) == enumC18475a) {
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
