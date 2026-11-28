package p941x0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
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

/* JADX INFO: renamed from: x0.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2", m24904f = "AnchoredDraggable.kt", m24905l = {708}, m24906m = "invokeSuspend")
public final class C24823m extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f84478a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f84479b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21222a<Object> f84480c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC18781i f84481d;

    /* JADX INFO: renamed from: x0.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19964F<InterfaceC4124r0> f84482a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4052G f84483b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC18781i f84484c;

        /* JADX INFO: renamed from: x0.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2$1$2", m24904f = "AnchoredDraggable.kt", m24905l = {715}, m24906m = "invokeSuspend")
        public static final class C26288a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f84485a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AbstractC18781i f84486b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ Object f84487c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ InterfaceC4052G f84488d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C26288a(InterfaceC21237p<Object, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Object obj, InterfaceC4052G interfaceC4052G, Continuation<? super C26288a> continuation) {
                super(2, continuation);
                this.f84486b = (AbstractC18781i) interfaceC21237p;
                this.f84487c = obj;
                this.f84488d = interfaceC4052G;
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [gi.i, oi.p] */
            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C26288a(this.f84486b, this.f84487c, this.f84488d, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((C26288a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Type inference failed for: r4v1, types: [gi.i, oi.p] */
            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f84485a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    this.f84485a = 1;
                    if (this.f84486b.invoke(this.f84487c, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                C4054H.m6145d(this.f84488d, new C24813h());
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: x0.m$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2$1", m24904f = "AnchoredDraggable.kt", m24905l = {711}, m24906m = "emit")
        public static final class b extends AbstractC18775c {

            /* JADX INFO: renamed from: a */
            public Object f84489a;

            /* JADX INFO: renamed from: b */
            public InterfaceC4124r0 f84490b;

            /* JADX INFO: renamed from: c */
            public /* synthetic */ Object f84491c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ a<T> f84492d;

            /* JADX INFO: renamed from: e */
            public int f84493e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(a<? super T> aVar, Continuation<? super b> continuation) {
                super(continuation);
                this.f84492d = aVar;
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                this.f84491c = obj;
                this.f84493e |= Integer.MIN_VALUE;
                return this.f84492d.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(C19964F<InterfaceC4124r0> c19964f, InterfaceC4052G interfaceC4052G, InterfaceC21237p<Object, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p) {
            this.f84482a = c19964f;
            this.f84483b = interfaceC4052G;
            this.f84484c = (AbstractC18781i) interfaceC21237p;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation<? super Unit> continuation) {
            b bVar;
            if (continuation instanceof b) {
                bVar = (b) continuation;
                int i10 = bVar.f84493e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f84493e = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(this, continuation);
                }
            } else {
                bVar = new b(this, continuation);
            }
            Object obj2 = bVar.f84491c;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = bVar.f84493e;
            C19964F<InterfaceC4124r0> c19964f = this.f84482a;
            if (i11 == 0) {
                C8541r.m11034b(obj2);
                InterfaceC4124r0 interfaceC4124r0 = c19964f.f64587a;
                if (interfaceC4124r0 != null) {
                    interfaceC4124r0.mo6132a(new C24813h());
                    bVar.f84489a = obj;
                    bVar.f84490b = interfaceC4124r0;
                    bVar.f84493e = 1;
                    if (interfaceC4124r0.mo6130L(bVar) == enumC18475a) {
                        return enumC18475a;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = bVar.f84489a;
                C8541r.m11034b(obj2);
            }
            EnumC4056I enumC4056I = EnumC4056I.UNDISPATCHED;
            ?? r10 = this.f84484c;
            InterfaceC4052G interfaceC4052G = this.f84483b;
            c19964f.f64587a = (T) C4101g.m6221c(interfaceC4052G, null, enumC4056I, new C26288a(r10, obj, interfaceC4052G, null), 1);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C24823m(InterfaceC21222a<Object> interfaceC21222a, InterfaceC21237p<Object, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Continuation<? super C24823m> continuation) {
        super(2, continuation);
        this.f84480c = interfaceC21222a;
        this.f84481d = (AbstractC18781i) interfaceC21237p;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.p] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C24823m c24823m = new C24823m(this.f84480c, this.f84481d, continuation);
        c24823m.f84479b = obj;
        return c24823m;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C24823m) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [gi.i, oi.p] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f84478a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f84479b;
            C19964F c19964f = new C19964F();
            C4877m0 c4877m0M1097l = C0558f.m1097l(this.f84480c);
            a aVar = new a(c19964f, interfaceC4052G, this.f84481d);
            this.f84478a = 1;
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
