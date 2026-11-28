package fi;

import ai.C8541r;
import gi.AbstractC18779g;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: fi.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18476b extends AbstractC18779g {

    /* JADX INFO: renamed from: a */
    public int f59717a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21237p f59718b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Continuation f59719c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18476b(Continuation continuation, Continuation continuation2, InterfaceC21237p interfaceC21237p) {
        super(continuation);
        this.f59718b = interfaceC21237p;
        this.f59719c = continuation2;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f59717a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f59717a = 2;
            C8541r.m11034b(obj);
            return obj;
        }
        this.f59717a = 1;
        C8541r.m11034b(obj);
        InterfaceC21237p interfaceC21237p = this.f59718b;
        C19981l.m26523e(interfaceC21237p, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
        C19968J.m26506d(2, interfaceC21237p);
        return interfaceC21237p.invoke(this.f59719c, this);
    }
}
