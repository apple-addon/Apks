package O;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2", f = "Scrollable.kt", l = {890}, m = "invokeSuspend", v = 1)
public final class i1 extends p150gi.i implements p308oi.p<B0, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m1 f14036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlin.jvm.internal.E f14037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f14038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f14040e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m1 f14041f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.E f14042g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f14043h;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements O0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ m1 f14044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ B0 f14045b;

        public a(m1 m1Var, B0 b10) {
            this.f14044a = m1Var;
            this.f14045b = b10;
        }

        @Override // O.O0
        public final float c(float f10) {
            float fAbs = Math.abs(f10);
            m1 m1Var = this.f14044a;
            if (fAbs != 0.0f && !((Boolean) m1Var.f14097h.invoke()).booleanValue()) {
                throw new C1751g0("The fling animation was cancelled", 1);
            }
            return m1Var.d(m1Var.g(this.f14045b.b(2, m1Var.e(m1Var.h(f10)))));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(m1 m1Var, kotlin.jvm.internal.E e10, long j10, Continuation<? super i1> continuation) {
        super(2, continuation);
        this.f14041f = m1Var;
        this.f14042g = e10;
        this.f14043h = j10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        i1 i1Var = new i1(this.f14041f, this.f14042g, this.f14043h, continuation);
        i1Var.f14040e = obj;
        return i1Var;
    }

    @Override // p308oi.p
    public final Object invoke(B0 b10, Continuation<? super Unit> continuation) {
        return ((i1) create(b10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        m1 m1Var;
        kotlin.jvm.internal.E e10;
        m1 m1Var2;
        long j10;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f14039d;
        if (i10 == 0) {
            p020ai.r.b(obj);
            B0 b10 = (B0) this.f14040e;
            m1Var = this.f14041f;
            a aVar2 = new a(m1Var, b10);
            InterfaceC1749f0 interfaceC1749f0 = m1Var.f14092c;
            e10 = this.f14042g;
            long j11 = e10.f62968a;
            D0 d10 = m1Var.f14093d;
            D0 d11 = D0.Horizontal;
            long j12 = this.f14043h;
            float fD = m1Var.d(d10 == d11 ? O1.s.b(j12) : O1.s.c(j12));
            this.f14040e = m1Var;
            this.f14036a = m1Var;
            this.f14037b = e10;
            this.f14038c = j11;
            this.f14039d = 1;
            obj = interfaceC1749f0.a(aVar2, fD, this);
            if (obj == aVar) {
                return aVar;
            }
            m1Var2 = m1Var;
            j10 = j11;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = this.f14038c;
            e10 = this.f14037b;
            m1Var = this.f14036a;
            m1Var2 = (m1) this.f14040e;
            p020ai.r.b(obj);
        }
        float fD2 = m1Var2.d(((Number) obj).floatValue());
        e10.f62968a = m1Var.f14093d == D0.Horizontal ? O1.s.a(fD2, 0.0f, 2, j10) : O1.s.a(0.0f, fD2, 1, j10);
        return Unit.f62964a;
    }
}
