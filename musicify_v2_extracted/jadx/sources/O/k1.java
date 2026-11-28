package O;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.ScrollingLogic$onScrollStopped$performFling$1", f = "Scrollable.kt", l = {833, 836, 839}, m = "invokeSuspend", v = 1)
public final class k1 extends p150gi.i implements p308oi.p<O1.s, Continuation<? super O1.s>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f14072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ long f14074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f14075d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(m1 m1Var, Continuation<? super k1> continuation) {
        super(2, continuation);
        this.f14075d = m1Var;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        k1 k1Var = new k1(this.f14075d, continuation);
        k1Var.f14074c = ((O1.s) obj).f14413a;
        return k1Var;
    }

    @Override // p308oi.p
    public final Object invoke(O1.s sVar, Continuation<? super O1.s> continuation) {
        long j10 = sVar.f14413a;
        k1 k1Var = new k1(this.f14075d, continuation);
        k1Var.f14074c = j10;
        return k1Var.invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        long j10;
        long j11;
        long j12;
        long j13;
        long j14;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f14073b;
        m1 m1Var = this.f14075d;
        if (i10 == 0) {
            p020ai.r.b(obj);
            j10 = this.f14074c;
            p154h1.b bVar = m1Var.f14095f;
            this.f14074c = j10;
            this.f14073b = 1;
            obj = bVar.b(j10, this);
            if (obj != aVar) {
            }
            return aVar;
        }
        if (i10 == 1) {
            j10 = this.f14074c;
            p020ai.r.b(obj);
        } else {
            if (i10 == 2) {
                j11 = this.f14072a;
                j10 = this.f14074c;
                p020ai.r.b(obj);
                j12 = ((O1.s) obj).f14413a;
                p154h1.b bVar2 = m1Var.f14095f;
                long jD = O1.s.d(j11, j12);
                this.f14074c = j10;
                this.f14072a = j12;
                this.f14073b = 3;
                obj = bVar2.a(jD, j12, this);
                if (obj != aVar) {
                    j13 = j10;
                    j14 = j12;
                }
                return aVar;
            }
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j14 = this.f14072a;
            j13 = this.f14074c;
            p020ai.r.b(obj);
        }
        return new O1.s(O1.s.d(j13, O1.s.d(j14, ((O1.s) obj).f14413a)));
        long jD2 = O1.s.d(j10, ((O1.s) obj).f14413a);
        this.f14074c = j10;
        this.f14072a = jD2;
        this.f14073b = 2;
        obj = m1Var.a(jD2, this);
        if (obj != aVar) {
            j11 = jD2;
            j12 = ((O1.s) obj).f14413a;
            p154h1.b bVar3 = m1Var.f14095f;
            long jD3 = O1.s.d(j11, j12);
            this.f14074c = j10;
            this.f14072a = j12;
            this.f14073b = 3;
            obj = bVar3.a(jD3, j12, this);
            if (obj != aVar) {
                j13 = j10;
                j14 = j12;
                return new O1.s(O1.s.d(j13, O1.s.d(j14, ((O1.s) obj).f14413a)));
            }
        }
        return aVar;
    }
}
