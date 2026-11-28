package p941x0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p064Ck.C0659G;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21239r;

/* JADX INFO: renamed from: x0.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$4", m24904f = "AnchoredDraggable.kt", m24905l = {566}, m24906m = "invokeSuspend")
public final class C24833r extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f84535a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24841v<Object> f84536b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f84537c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC18781i f84538d;

    /* JADX INFO: renamed from: x0.r$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$4$2", m24904f = "AnchoredDraggable.kt", m24905l = {568}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<Pair<? extends InterfaceC24794V<Object>, Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f84539a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f84540b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC18781i f84541c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C24841v<Object> f84542d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC21239r<? super InterfaceC24815i, ? super InterfaceC24794V<Object>, Object, ? super Continuation<? super Unit>, ? extends Object> interfaceC21239r, C24841v<Object> c24841v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f84541c = (AbstractC18781i) interfaceC21239r;
            this.f84542d = c24841v;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.r] */
        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f84541c, this.f84542d, continuation);
            aVar.f84540b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(Pair<? extends InterfaceC24794V<Object>, Object> pair, Continuation<? super Unit> continuation) {
            return ((a) create(pair, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [gi.i, oi.r] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f84539a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                Pair pair = (Pair) this.f84540b;
                InterfaceC24794V interfaceC24794V = (InterfaceC24794V) pair.component1();
                Object objComponent2 = pair.component2();
                C24835s c24835s = this.f84542d.f84569n;
                this.f84539a = 1;
                if (this.f84541c.invoke(c24835s, interfaceC24794V, objComponent2, this) == enumC18475a) {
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
    /* JADX WARN: Multi-variable type inference failed */
    public C24833r(C24841v<Object> c24841v, Object obj, InterfaceC21239r<? super InterfaceC24815i, ? super InterfaceC24794V<Object>, Object, ? super Continuation<? super Unit>, ? extends Object> interfaceC21239r, Continuation<? super C24833r> continuation) {
        super(1, continuation);
        this.f84536b = c24841v;
        this.f84537c = obj;
        this.f84538d = (AbstractC18781i) interfaceC21239r;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.r] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24833r(this.f84536b, this.f84537c, this.f84538d, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((C24833r) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [gi.i, oi.r] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f84535a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            Object obj2 = this.f84537c;
            C24841v<Object> c24841v = this.f84536b;
            c24841v.m30895i(obj2);
            C0659G c0659g = new C0659G(c24841v, 11);
            a aVar = new a(this.f84538d, c24841v, null);
            this.f84535a = 1;
            if (C24825n.m30885a(c0659g, aVar, this) == enumC18475a) {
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
