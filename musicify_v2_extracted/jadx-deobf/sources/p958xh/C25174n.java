package p958xh;

import ai.C8541r;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: xh.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableState$anchoredDrag$4", m24904f = "AnchoredDraggable.kt", m24905l = {575}, m24906m = "invokeSuspend")
public final class C25174n extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f85915a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25175o<Object> f85916b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f85917c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C25166f f85918d;

    /* JADX INFO: renamed from: xh.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<Pair<? extends InterfaceC25158Y<Object>, Object>> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C25175o<Object> f85919a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C25175o<Object> c25175o) {
            super(0);
            this.f85919a = c25175o;
        }

        @Override // p803oi.InterfaceC21222a
        public final Pair<? extends InterfaceC25158Y<Object>, Object> invoke() {
            C25175o<Object> c25175o = this.f85919a;
            return new Pair<>(c25175o.m31301e(), c25175o.f85931h.getValue());
        }
    }

    /* JADX INFO: renamed from: xh.n$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableState$anchoredDrag$4$2", m24904f = "AnchoredDraggable.kt", m24905l = {578}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<Pair<? extends InterfaceC25158Y<Object>, Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f85920a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f85921b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C25166f f85922c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C25175o<Object> f85923d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C25166f c25166f, C25175o c25175o, Continuation continuation) {
            super(2, continuation);
            this.f85922c = c25166f;
            this.f85923d = c25175o;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f85922c, this.f85923d, continuation);
            bVar.f85921b = obj;
            return bVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(Pair<? extends InterfaceC25158Y<Object>, Object> pair, Continuation<? super Unit> continuation) {
            return ((b) create(pair, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f85920a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                Pair pair = (Pair) this.f85921b;
                InterfaceC25158Y<Object> interfaceC25158Y = (InterfaceC25158Y) pair.component1();
                Object objComponent2 = pair.component2();
                C25175o.a aVar = this.f85923d.f85937n;
                this.f85920a = 1;
                if (this.f85922c.invoke(aVar, interfaceC25158Y, objComponent2, this) == enumC18475a) {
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
    public C25174n(C25175o c25175o, Object obj, C25166f c25166f, Continuation continuation) {
        super(1, continuation);
        this.f85916b = c25175o;
        this.f85917c = obj;
        this.f85918d = c25166f;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C25174n(this.f85916b, this.f85917c, this.f85918d, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((C25174n) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f85915a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C25175o<Object> c25175o = this.f85916b;
            c25175o.f85935l.setValue(this.f85917c);
            a aVar = new a(c25175o);
            b bVar = new b(this.f85918d, c25175o, null);
            this.f85915a = 1;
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
