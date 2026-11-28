package p822q0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p212K.C3027l1;
import p371Re.C5266e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: q0.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material.AnchoredDraggableState$anchoredDrag$2", m24904f = "AnchoredDraggable.kt", m24905l = {524}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21795f extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f70857a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C21807j<Object> f70858b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C21801h f70859c;

    /* JADX INFO: renamed from: q0.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.material.AnchoredDraggableState$anchoredDrag$2$2", m24904f = "AnchoredDraggable.kt", m24905l = {525}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC21747J<Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f70860a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f70861b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C21801h f70862c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C21807j<Object> f70863d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Continuation continuation, C21801h c21801h, C21807j c21807j) {
            super(2, continuation);
            this.f70862c = c21801h;
            this.f70863d = c21807j;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(continuation, this.f70862c, this.f70863d);
            aVar.f70861b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC21747J<Object> interfaceC21747J, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC21747J, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f70860a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC21747J<Object> interfaceC21747J = (InterfaceC21747J) this.f70861b;
                C21798g c21798g = this.f70863d.f70911k;
                this.f70860a = 1;
                if (this.f70862c.invoke(c21798g, interfaceC21747J, this) == enumC18475a) {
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
    public C21795f(Continuation continuation, C21801h c21801h, C21807j c21807j) {
        super(1, continuation);
        this.f70858b = c21807j;
        this.f70859c = c21801h;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C21795f(continuation, this.f70859c, this.f70858b);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((C21795f) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f70857a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C21807j<Object> c21807j = this.f70858b;
            C3027l1 c3027l1 = new C3027l1(c21807j, 5);
            a aVar = new a(null, this.f70859c, c21807j);
            this.f70857a = 1;
            if (C5266e.m7718b(c3027l1, aVar, this) == enumC18475a) {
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
