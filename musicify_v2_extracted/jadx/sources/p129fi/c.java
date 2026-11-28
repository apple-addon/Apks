package p129fi;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.l;
import p020ai.r;
import p108ei.e;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f58173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Continuation f58174c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Continuation continuation, e eVar, p pVar, Continuation continuation2) {
        super(continuation, eVar);
        this.f58173b = pVar;
        this.f58174c = continuation2;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f58172a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f58172a = 2;
            r.b(obj);
            return obj;
        }
        this.f58172a = 1;
        r.b(obj);
        p pVar = this.f58173b;
        l.e(pVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
        J.d(2, pVar);
        return pVar.invoke(this.f58174c, this);
    }
}
