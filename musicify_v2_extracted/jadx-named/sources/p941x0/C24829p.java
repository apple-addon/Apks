package p941x0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p064Ck.C0658F;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: x0.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$2", m24904f = "AnchoredDraggable.kt", m24905l = {518}, m24906m = "invokeSuspend")
public final class C24829p extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f84503a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24841v<Object> f84504b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24837t f84505c;

    /* JADX INFO: renamed from: x0.p$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$2$2", m24904f = "AnchoredDraggable.kt", m24905l = {519}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC24794V<Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f84506a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f84507b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C24837t f84508c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C24841v<Object> f84509d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Continuation continuation, C24837t c24837t, C24841v c24841v) {
            super(2, continuation);
            this.f84508c = c24837t;
            this.f84509d = c24841v;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(continuation, this.f84508c, this.f84509d);
            aVar.f84507b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC24794V<Object> interfaceC24794V, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC24794V, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f84506a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC24794V<Object> interfaceC24794V = (InterfaceC24794V) this.f84507b;
                C24835s c24835s = this.f84509d.f84569n;
                this.f84506a = 1;
                if (this.f84508c.invoke(c24835s, interfaceC24794V, this) == enumC18475a) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24829p(Continuation continuation, C24837t c24837t, C24841v c24841v) {
        super(1, continuation);
        this.f84504b = c24841v;
        this.f84505c = c24837t;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24829p(continuation, this.f84505c, this.f84504b);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((C24829p) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f84503a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C24841v<Object> c24841v = this.f84504b;
            C0658F c0658f = new C0658F(c24841v, 9);
            a aVar = new a(null, this.f84505c, c24841v);
            this.f84503a = 1;
            if (C24825n.m30885a(c0658f, aVar, this) == enumC18475a) {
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
