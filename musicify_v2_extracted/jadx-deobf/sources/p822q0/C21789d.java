package p822q0;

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

/* JADX INFO: renamed from: q0.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material.AnchoredDraggableKt$restartable$2", m24904f = "AnchoredDraggable.kt", m24905l = {718}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21789d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f70807a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f70808b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21222a<Object> f70809c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC18781i f70810d;

    /* JADX INFO: renamed from: q0.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19964F<InterfaceC4124r0> f70811a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4052G f70812b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC18781i f70813c;

        /* JADX INFO: renamed from: q0.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.material.AnchoredDraggableKt$restartable$2$1$2", m24904f = "AnchoredDraggable.kt", m24905l = {725}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class C26264a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f70814a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AbstractC18781i f70815b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ Object f70816c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ InterfaceC4052G f70817d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C26264a(InterfaceC21237p<Object, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Object obj, InterfaceC4052G interfaceC4052G, Continuation<? super C26264a> continuation) {
                super(2, continuation);
                this.f70815b = (AbstractC18781i) interfaceC21237p;
                this.f70816c = obj;
                this.f70817d = interfaceC4052G;
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [gi.i, oi.p] */
            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C26264a(this.f70815b, this.f70816c, this.f70817d, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((C26264a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Type inference failed for: r4v1, types: [gi.i, oi.p] */
            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f70814a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    this.f70814a = 1;
                    if (this.f70815b.invoke(this.f70816c, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                C4054H.m6145d(this.f70817d, new C21780a());
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: q0.d$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.material.AnchoredDraggableKt$restartable$2$1", m24904f = "AnchoredDraggable.kt", m24905l = {721}, m24906m = "emit", m24907v = 1)
        public static final class b extends AbstractC18775c {

            /* JADX INFO: renamed from: a */
            public Object f70818a;

            /* JADX INFO: renamed from: b */
            public InterfaceC4124r0 f70819b;

            /* JADX INFO: renamed from: c */
            public /* synthetic */ Object f70820c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ a<T> f70821d;

            /* JADX INFO: renamed from: e */
            public int f70822e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(a<? super T> aVar, Continuation<? super b> continuation) {
                super(continuation);
                this.f70821d = aVar;
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                this.f70820c = obj;
                this.f70822e |= Integer.MIN_VALUE;
                return this.f70821d.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(C19964F<InterfaceC4124r0> c19964f, InterfaceC4052G interfaceC4052G, InterfaceC21237p<Object, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p) {
            this.f70811a = c19964f;
            this.f70812b = interfaceC4052G;
            this.f70813c = (AbstractC18781i) interfaceC21237p;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation<? super Unit> continuation) {
            b bVar;
            if (continuation instanceof b) {
                bVar = (b) continuation;
                int i10 = bVar.f70822e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f70822e = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(this, continuation);
                }
            } else {
                bVar = new b(this, continuation);
            }
            Object obj2 = bVar.f70820c;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = bVar.f70822e;
            C19964F<InterfaceC4124r0> c19964f = this.f70811a;
            if (i11 == 0) {
                C8541r.m11034b(obj2);
                InterfaceC4124r0 interfaceC4124r0 = c19964f.f64587a;
                if (interfaceC4124r0 != null) {
                    interfaceC4124r0.mo6132a(new C21780a());
                    bVar.f70818a = obj;
                    bVar.f70819b = interfaceC4124r0;
                    bVar.f70822e = 1;
                    if (interfaceC4124r0.mo6130L(bVar) == enumC18475a) {
                        return enumC18475a;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = bVar.f70818a;
                C8541r.m11034b(obj2);
            }
            EnumC4056I enumC4056I = EnumC4056I.UNDISPATCHED;
            ?? r10 = this.f70813c;
            InterfaceC4052G interfaceC4052G = this.f70812b;
            c19964f.f64587a = (T) C4101g.m6221c(interfaceC4052G, null, enumC4056I, new C26264a(r10, obj, interfaceC4052G, null), 1);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C21789d(InterfaceC21222a<Object> interfaceC21222a, InterfaceC21237p<Object, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Continuation<? super C21789d> continuation) {
        super(2, continuation);
        this.f70809c = interfaceC21222a;
        this.f70810d = (AbstractC18781i) interfaceC21237p;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.p] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C21789d c21789d = new C21789d(this.f70809c, this.f70810d, continuation);
        c21789d.f70808b = obj;
        return c21789d;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C21789d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [gi.i, oi.p] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f70807a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f70808b;
            C19964F c19964f = new C19964F();
            C4877m0 c4877m0M1097l = C0558f.m1097l(this.f70809c);
            a aVar = new a(c19964f, interfaceC4052G, this.f70810d);
            this.f70807a = 1;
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
