package p293O;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19963E;
import p295O1.C4305s;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O.i1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2", m24904f = "Scrollable.kt", m24905l = {890}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4220i1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4145B0, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public C4232m1 f14212a;

    /* JADX INFO: renamed from: b */
    public C19963E f14213b;

    /* JADX INFO: renamed from: c */
    public long f14214c;

    /* JADX INFO: renamed from: d */
    public int f14215d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f14216e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C4232m1 f14217f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C19963E f14218g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ long f14219h;

    /* JADX INFO: renamed from: O.i1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC4172O0 {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4232m1 f14220a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4145B0 f14221b;

        public a(C4232m1 c4232m1, InterfaceC4145B0 interfaceC4145B0) {
            this.f14220a = c4232m1;
            this.f14221b = interfaceC4145B0;
        }

        @Override // p293O.InterfaceC4172O0
        /* JADX INFO: renamed from: c */
        public final float mo6310c(float f10) {
            float fAbs = Math.abs(f10);
            C4232m1 c4232m1 = this.f14220a;
            if (fAbs != 0.0f && !((Boolean) c4232m1.f14275h.invoke()).booleanValue()) {
                throw new C4213g0("The fling animation was cancelled", 1);
            }
            return c4232m1.m6389d(c4232m1.m6392g(this.f14221b.mo6307b(2, c4232m1.m6390e(c4232m1.m6393h(f10)))));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4220i1(C4232m1 c4232m1, C19963E c19963e, long j10, Continuation<? super C4220i1> continuation) {
        super(2, continuation);
        this.f14217f = c4232m1;
        this.f14218g = c19963e;
        this.f14219h = j10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4220i1 c4220i1 = new C4220i1(this.f14217f, this.f14218g, this.f14219h, continuation);
        c4220i1.f14216e = obj;
        return c4220i1;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4145B0 interfaceC4145B0, Continuation<? super Unit> continuation) {
        return ((C4220i1) create(interfaceC4145B0, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        C4232m1 c4232m1;
        C19963E c19963e;
        C4232m1 c4232m2;
        long j10;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f14215d;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4145B0 interfaceC4145B0 = (InterfaceC4145B0) this.f14216e;
            c4232m1 = this.f14217f;
            a aVar = new a(c4232m1, interfaceC4145B0);
            InterfaceC4210f0 interfaceC4210f0 = c4232m1.f14270c;
            c19963e = this.f14218g;
            long j11 = c19963e.f64586a;
            EnumC4150D0 enumC4150D0 = c4232m1.f14271d;
            EnumC4150D0 enumC4150D1 = EnumC4150D0.Horizontal;
            long j12 = this.f14219h;
            float fM6389d = c4232m1.m6389d(enumC4150D0 == enumC4150D1 ? C4305s.m6526b(j12) : C4305s.m6527c(j12));
            this.f14216e = c4232m1;
            this.f14212a = c4232m1;
            this.f14213b = c19963e;
            this.f14214c = j11;
            this.f14215d = 1;
            obj = interfaceC4210f0.mo6309a(aVar, fM6389d, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
            c4232m2 = c4232m1;
            j10 = j11;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = this.f14214c;
            c19963e = this.f14213b;
            c4232m1 = this.f14212a;
            c4232m2 = (C4232m1) this.f14216e;
            C8541r.m11034b(obj);
        }
        float fM6389d2 = c4232m2.m6389d(((Number) obj).floatValue());
        c19963e.f64586a = c4232m1.f14271d == EnumC4150D0.Horizontal ? C4305s.m6525a(fM6389d2, 0.0f, 2, j10) : C4305s.m6525a(0.0f, fM6389d2, 1, j10);
        return Unit.f64582a;
    }
}
