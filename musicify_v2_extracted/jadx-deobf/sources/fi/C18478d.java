package fi;

import ai.C8541r;
import gi.AbstractC18779g;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: fi.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18478d extends AbstractC18779g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18478d(Continuation<Object> continuation) {
        super(continuation);
        C19981l.m26523e(continuation, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        C8541r.m11034b(obj);
        return obj;
    }
}
