package p558b0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p064Ck.C0673V;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p293O.C4178S;
import p293O.C4219i0;
import p388Sa.C5813r;
import p389Sb.C5890J4;
import p683i1.InterfaceC19043E;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: b0.Z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2", m24904f = "LongPressTextDragObserver.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
public final class C9656Z0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super InterfaceC4124r0>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f34971a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC19043E f34972b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC9700m1 f34973c;

    /* JADX INFO: renamed from: b0.Z0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2$1", m24904f = "LongPressTextDragObserver.kt", m24905l = {67}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f34974a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC19043E f34975b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC9700m1 f34976c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC19043E interfaceC19043E, InterfaceC9700m1 interfaceC9700m1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f34975b = interfaceC19043E;
            this.f34976c = interfaceC9700m1;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f34975b, this.f34976c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f34974a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f34974a = 1;
                Object objM6373b = C4219i0.m6373b(this.f34975b, new C9660a1(this.f34976c, null), this);
                if (objM6373b != obj2) {
                    objM6373b = Unit.f64582a;
                }
                if (objM6373b == obj2) {
                    return obj2;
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

    /* JADX INFO: renamed from: b0.Z0$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2$2", m24904f = "LongPressTextDragObserver.kt", m24905l = {68}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f34977a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC19043E f34978b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC9700m1 f34979c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC19043E interfaceC19043E, InterfaceC9700m1 interfaceC9700m1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f34978b = interfaceC19043E;
            this.f34979c = interfaceC9700m1;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f34978b, this.f34979c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f34977a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f34977a = 1;
                InterfaceC9700m1 interfaceC9700m1 = this.f34979c;
                Object objM6333e = C4178S.m6333e(this.f34978b, new C5890J4(interfaceC9700m1, 2), new C0673V(interfaceC9700m1, 2), new C5813r(interfaceC9700m1, 2), new C9653Y0(interfaceC9700m1), this);
                if (objM6333e != obj2) {
                    objM6333e = Unit.f64582a;
                }
                if (objM6333e == obj2) {
                    return obj2;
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
    public C9656Z0(InterfaceC19043E interfaceC19043E, InterfaceC9700m1 interfaceC9700m1, Continuation<? super C9656Z0> continuation) {
        super(2, continuation);
        this.f34972b = interfaceC19043E;
        this.f34973c = interfaceC9700m1;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C9656Z0 c9656z0 = new C9656Z0(this.f34972b, this.f34973c, continuation);
        c9656z0.f34971a = obj;
        return c9656z0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super InterfaceC4124r0> continuation) {
        return ((C9656Z0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f34971a;
        EnumC4056I enumC4056I = EnumC4056I.UNDISPATCHED;
        InterfaceC19043E interfaceC19043E = this.f34972b;
        InterfaceC9700m1 interfaceC9700m1 = this.f34973c;
        C4101g.m6221c(interfaceC4052G, null, enumC4056I, new a(interfaceC19043E, interfaceC9700m1, null), 1);
        return C4101g.m6221c(interfaceC4052G, null, enumC4056I, new b(interfaceC19043E, interfaceC9700m1, null), 1);
    }
}
