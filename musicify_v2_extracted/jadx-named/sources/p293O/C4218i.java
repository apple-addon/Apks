package p293O;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import p048C4.C0558f;
import p064Ck.C0687e0;
import p292Nj.C4054H;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p355Qj.C4877m0;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2", m24904f = "AnchoredDraggable.kt", m24905l = {1549}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4218i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f14192a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f14193b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0687e0 f14194c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C4233n.a f14195d;

    /* JADX INFO: renamed from: O.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19964F<InterfaceC4124r0> f14196a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4052G f14197b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C4233n.a f14198c;

        /* JADX INFO: renamed from: O.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2$1$2", m24904f = "AnchoredDraggable.kt", m24905l = {1556}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class C25993a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f14199a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C4233n.a f14200b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ Object f14201c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ InterfaceC4052G f14202d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C25993a(C4233n.a aVar, Object obj, InterfaceC4052G interfaceC4052G, Continuation continuation) {
                super(2, continuation);
                this.f14200b = aVar;
                this.f14201c = obj;
                this.f14202d = interfaceC4052G;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C25993a(this.f14200b, this.f14201c, this.f14202d, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((C25993a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f14199a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    this.f14199a = 1;
                    if (this.f14200b.invoke(this.f14201c, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                C4054H.m6145d(this.f14202d, new C4194a());
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: O.i$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2$1", m24904f = "AnchoredDraggable.kt", m24905l = {1552}, m24906m = "emit", m24907v = 1)
        public static final class b extends AbstractC18775c {

            /* JADX INFO: renamed from: a */
            public Object f14203a;

            /* JADX INFO: renamed from: b */
            public InterfaceC4124r0 f14204b;

            /* JADX INFO: renamed from: c */
            public /* synthetic */ Object f14205c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ a<T> f14206d;

            /* JADX INFO: renamed from: e */
            public int f14207e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(a<? super T> aVar, Continuation<? super b> continuation) {
                super(continuation);
                this.f14206d = aVar;
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                this.f14205c = obj;
                this.f14207e |= Integer.MIN_VALUE;
                return this.f14206d.emit(null, this);
            }
        }

        public a(C19964F c19964f, InterfaceC4052G interfaceC4052G, C4233n.a aVar) {
            this.f14196a = c19964f;
            this.f14197b = interfaceC4052G;
            this.f14198c = aVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation<? super Unit> continuation) {
            b bVar;
            if (continuation instanceof b) {
                bVar = (b) continuation;
                int i10 = bVar.f14207e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f14207e = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(this, continuation);
                }
            } else {
                bVar = new b(this, continuation);
            }
            Object obj2 = bVar.f14205c;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = bVar.f14207e;
            C19964F<InterfaceC4124r0> c19964f = this.f14196a;
            if (i11 == 0) {
                C8541r.m11034b(obj2);
                InterfaceC4124r0 interfaceC4124r0 = c19964f.f64587a;
                if (interfaceC4124r0 != null) {
                    interfaceC4124r0.mo6132a(new C4194a());
                    bVar.f14203a = obj;
                    bVar.f14204b = interfaceC4124r0;
                    bVar.f14207e = 1;
                    if (interfaceC4124r0.mo6130L(bVar) == enumC18475a) {
                        return enumC18475a;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = bVar.f14203a;
                C8541r.m11034b(obj2);
            }
            EnumC4056I enumC4056I = EnumC4056I.UNDISPATCHED;
            C4233n.a aVar = this.f14198c;
            InterfaceC4052G interfaceC4052G = this.f14197b;
            c19964f.f64587a = (T) C4101g.m6221c(interfaceC4052G, null, enumC4056I, new C25993a(aVar, obj, interfaceC4052G, null), 1);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4218i(C0687e0 c0687e0, C4233n.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f14194c = c0687e0;
        this.f14195d = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4218i c4218i = new C4218i(this.f14194c, this.f14195d, continuation);
        c4218i.f14193b = obj;
        return c4218i;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C4218i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f14192a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f14193b;
            C19964F c19964f = new C19964F();
            C4877m0 c4877m0M1097l = C0558f.m1097l(this.f14194c);
            a aVar = new a(c19964f, interfaceC4052G, this.f14195d);
            this.f14192a = 1;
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
