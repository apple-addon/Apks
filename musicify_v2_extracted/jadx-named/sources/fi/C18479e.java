package fi;

import ai.C8541r;
import gi.AbstractC18775c;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: fi.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18479e extends AbstractC18775c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18479e(Continuation<Object> continuation, InterfaceC18310e interfaceC18310e) {
        super(continuation, interfaceC18310e);
        C19981l.m26523e(continuation, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        C8541r.m11034b(obj);
        return obj;
    }
}
