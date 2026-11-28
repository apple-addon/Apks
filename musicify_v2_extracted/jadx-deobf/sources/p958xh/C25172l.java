package p958xh;

import ai.C8541r;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: xh.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableState$anchoredDrag$2", m24904f = "AnchoredDraggable.kt", m24905l = {528}, m24906m = "invokeSuspend")
public final class C25172l extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f85903a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25175o<Object> f85904b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C25176p f85905c;

    /* JADX INFO: renamed from: xh.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<InterfaceC25158Y<Object>> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C25175o<Object> f85906a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C25175o<Object> c25175o) {
            super(0);
            this.f85906a = c25175o;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC25158Y<Object> invoke() {
            return this.f85906a.m31301e();
        }
    }

    /* JADX INFO: renamed from: xh.l$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableState$anchoredDrag$2$2", m24904f = "AnchoredDraggable.kt", m24905l = {529}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC25158Y<Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f85907a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f85908b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C25176p f85909c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C25175o<Object> f85910d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Continuation continuation, C25176p c25176p, C25175o c25175o) {
            super(2, continuation);
            this.f85909c = c25176p;
            this.f85910d = c25175o;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(continuation, this.f85909c, this.f85910d);
            bVar.f85908b = obj;
            return bVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC25158Y<Object> interfaceC25158Y, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC25158Y, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f85907a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC25158Y<Object> interfaceC25158Y = (InterfaceC25158Y) this.f85908b;
                C25175o.a aVar = this.f85910d.f85937n;
                this.f85907a = 1;
                if (this.f85909c.invoke(aVar, interfaceC25158Y, this) == enumC18475a) {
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
    public C25172l(Continuation continuation, C25176p c25176p, C25175o c25175o) {
        super(1, continuation);
        this.f85904b = c25175o;
        this.f85905c = c25176p;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C25172l(continuation, this.f85905c, this.f85904b);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((C25172l) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f85903a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C25175o<Object> c25175o = this.f85904b;
            a aVar = new a(c25175o);
            b bVar = new b(null, this.f85905c, c25175o);
            this.f85903a = 1;
            if (C17167h0.m21474b(aVar, bVar, this) == enumC18475a) {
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
