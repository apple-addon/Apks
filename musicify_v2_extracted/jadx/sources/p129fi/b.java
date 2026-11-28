package p129fi;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.g;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f58170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Continuation f58171c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Continuation continuation, Continuation continuation2, p pVar) {
        super(continuation);
        this.f58170b = pVar;
        this.f58171c = continuation2;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f58169a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f58169a = 2;
            r.b(obj);
            return obj;
        }
        this.f58169a = 1;
        r.b(obj);
        p pVar = this.f58170b;
        l.e(pVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
        J.d(2, pVar);
        return pVar.invoke(this.f58171c, this);
    }
}
