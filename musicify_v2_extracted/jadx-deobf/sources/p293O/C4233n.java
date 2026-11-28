package p293O;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p064Ck.C0687e0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21239r;

/* JADX INFO: renamed from: O.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4", m24904f = "AnchoredDraggable.kt", m24905l = {1175}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4233n extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f14281a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4239p<Object> f14282b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f14283c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC18781i f14284d;

    /* JADX INFO: renamed from: O.n$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4$2", m24904f = "AnchoredDraggable.kt", m24905l = {1177}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<Pair<? extends InterfaceC4190Y<Object>, Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f14285a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f14286b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC18781i f14287c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C4239p<Object> f14288d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC21239r<? super InterfaceC4197b, ? super InterfaceC4190Y<Object>, Object, ? super Continuation<? super Unit>, ? extends Object> interfaceC21239r, C4239p<Object> c4239p, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f14287c = (AbstractC18781i) interfaceC21239r;
            this.f14288d = c4239p;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.r] */
        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f14287c, this.f14288d, continuation);
            aVar.f14286b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(Pair<? extends InterfaceC4190Y<Object>, Object> pair, Continuation<? super Unit> continuation) {
            return ((a) create(pair, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [gi.i, oi.r] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f14285a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                Pair pair = (Pair) this.f14286b;
                InterfaceC4190Y interfaceC4190Y = (InterfaceC4190Y) pair.component1();
                Object objComponent2 = pair.component2();
                C4236o c4236o = this.f14288d.f14352n;
                this.f14285a = 1;
                if (this.f14287c.invoke(c4236o, interfaceC4190Y, objComponent2, this) == enumC18475a) {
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
    public C4233n(C4239p<Object> c4239p, Object obj, InterfaceC21239r<? super InterfaceC4197b, ? super InterfaceC4190Y<Object>, Object, ? super Continuation<? super Unit>, ? extends Object> interfaceC21239r, Continuation<? super C4233n> continuation) {
        super(1, continuation);
        this.f14282b = c4239p;
        this.f14283c = obj;
        this.f14284d = (AbstractC18781i) interfaceC21239r;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.r] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C4233n(this.f14282b, this.f14283c, this.f14284d, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((C4233n) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [gi.i, oi.r] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f14281a;
        Object obj2 = this.f14283c;
        C4239p<Object> c4239p = this.f14282b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            c4239p.f14350l.setValue(obj2);
            C0687e0 c0687e0 = new C0687e0(c4239p, 1);
            a aVar = new a(this.f14284d, c4239p, null);
            this.f14281a = 1;
            if (C4224k.m6381b(c0687e0, aVar, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        if (c4239p.f14339a.invoke(obj2).booleanValue()) {
            c4239p.f14352n.mo6370a(c4239p.m6414c().mo6361c(obj2), c4239p.f14349k.mo31756a());
            c4239p.f14346h.setValue(obj2);
            c4239p.f14345g.setValue(obj2);
        }
        return Unit.f64582a;
    }
}
