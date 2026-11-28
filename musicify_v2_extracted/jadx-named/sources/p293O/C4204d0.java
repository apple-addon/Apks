package p293O;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p212K.EnumC2970O0;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p295O1.C4305s;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: O.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4204d0 extends AbstractC4180T {

    /* JADX INFO: renamed from: k0 */
    public InterfaceC4207e0 f14144k0;

    /* JADX INFO: renamed from: l0 */
    public EnumC4150D0 f14145l0;

    /* JADX INFO: renamed from: m0 */
    public boolean f14146m0;

    /* JADX INFO: renamed from: n0 */
    public C4195a0.a f14147n0;

    /* JADX INFO: renamed from: o0 */
    public InterfaceC21238q<? super InterfaceC4052G, ? super Float, ? super Continuation<? super Unit>, ? extends Object> f14148o0;

    /* JADX INFO: renamed from: p0 */
    public boolean f14149p0;

    /* JADX INFO: renamed from: O.d0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.DraggableNode$onDragStarted$1", m24904f = "Draggable.kt", m24905l = {326}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f14150a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f14151b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ long f14153d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f14153d = j10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C4204d0.this.new a(this.f14153d, continuation);
            aVar.f14151b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f14150a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4195a0.a aVar = C4204d0.this.f14147n0;
                this.f14150a = 1;
                aVar.getClass();
                if (new C4195a0.a(3, this).invokeSuspend(Unit.f64582a) == enumC18475a) {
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

    /* JADX INFO: renamed from: O.d0$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.DraggableNode$onDragStopped$1", m24904f = "Draggable.kt", m24905l = {C13449BR.pointerCenterX}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f14154a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f14155b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ AbstractC4153F.d f14157d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC4153F.d dVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f14157d = dVar;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = C4204d0.this.new b(this.f14157d, continuation);
            bVar.f14155b = obj;
            return bVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f14154a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f14155b;
                C4204d0 c4204d0 = C4204d0.this;
                InterfaceC21238q<? super InterfaceC4052G, ? super Float, ? super Continuation<? super Unit>, ? extends Object> interfaceC21238q = c4204d0.f14148o0;
                long jM6530f = C4305s.m6530f(this.f14157d.f13918a, c4204d0.f14149p0 ? -1.0f : 1.0f);
                EnumC4150D0 enumC4150D0 = c4204d0.f14145l0;
                C4195a0.a aVar = C4195a0.f14105a;
                Float f10 = new Float(enumC4150D0 == EnumC4150D0.Vertical ? C4305s.m6527c(jM6530f) : C4305s.m6526b(jM6530f));
                this.f14154a = 1;
                if (interfaceC21238q.invoke(interfaceC4052G, f10, this) == enumC18475a) {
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

    public C4204d0() {
        throw null;
    }

    @Override // p293O.AbstractC4180T
    /* JADX INFO: renamed from: D2 */
    public final void mo6344D2(long j10) {
        if (!this.f14548H || C19981l.m26521c(this.f14147n0, C4195a0.f14105a)) {
            return;
        }
        C4101g.m6221c(m6437f2(), null, EnumC4056I.UNDISPATCHED, new a(j10, null), 1);
    }

    @Override // p293O.AbstractC4180T
    /* JADX INFO: renamed from: E2 */
    public final void mo6345E2(AbstractC4153F.d dVar) {
        if (!this.f14548H || C19981l.m26521c(this.f14148o0, C4195a0.f14106b)) {
            return;
        }
        C4101g.m6221c(m6437f2(), null, EnumC4056I.UNDISPATCHED, new b(dVar, null), 1);
    }

    @Override // p293O.AbstractC4180T
    /* JADX INFO: renamed from: J2 */
    public final boolean mo6350J2() {
        return this.f14146m0;
    }

    @Override // p293O.AbstractC4180T
    /* JADX INFO: renamed from: y2 */
    public final Object mo6354y2(AbstractC4180T.b.a aVar, AbstractC4180T.b bVar) {
        Object objMo6371a = this.f14144k0.mo6371a(EnumC2970O0.UserInput, new C4201c0(aVar, this, null), bVar);
        return objMo6371a == EnumC18475a.COROUTINE_SUSPENDED ? objMo6371a : Unit.f64582a;
    }
}
