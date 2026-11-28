package p129fi;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Continuation<Object> continuation, p108ei.e eVar) {
        super(continuation, eVar);
        l.e(continuation, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        r.b(obj);
        return obj;
    }
}
