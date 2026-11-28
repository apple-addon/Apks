package hk;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.AbstractC2822b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.serialization.json.internal.JsonTreeReader$readDeepRecursive$1", f = "JsonTreeReader.kt", l = {115}, m = "invokeSuspend")
public final class O extends p150gi.h implements p308oi.q<AbstractC2822b<Unit, gk.l>, Unit, Continuation<? super gk.l>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f59288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ AbstractC2822b f59289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q f59290c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(Q q2, Continuation<? super O> continuation) {
        super(3, continuation);
        this.f59290c = q2;
    }

    @Override // p308oi.q
    public final Object invoke(AbstractC2822b<Unit, gk.l> abstractC2822b, Unit unit, Continuation<? super gk.l> continuation) {
        O o10 = new O(this.f59290c, continuation);
        o10.f59289b = abstractC2822b;
        return o10.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f59288a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            AbstractC2822b abstractC2822b = this.f59289b;
            Q q2 = this.f59290c;
            AbstractC5019a abstractC5019a = q2.f59298a;
            byte bW = abstractC5019a.w();
            if (bW == 1) {
                return q2.d(true);
            }
            if (bW == 0) {
                return q2.d(false);
            }
            if (bW != 6) {
                if (bW == 8) {
                    return q2.c();
                }
                AbstractC5019a.r(abstractC5019a, "Can't begin reading element, unexpected token", 0, null, 6);
                throw null;
            }
            this.f59288a = 1;
            obj = Q.a(q2, abstractC2822b, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return (gk.l) obj;
    }
}
