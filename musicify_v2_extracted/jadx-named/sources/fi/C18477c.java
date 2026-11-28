package fi;

import ai.C8541r;
import gi.AbstractC18775c;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: fi.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18477c extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public int f59720a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21237p f59721b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Continuation f59722c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18477c(Continuation continuation, InterfaceC18310e interfaceC18310e, InterfaceC21237p interfaceC21237p, Continuation continuation2) {
        super(continuation, interfaceC18310e);
        this.f59721b = interfaceC21237p;
        this.f59722c = continuation2;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f59720a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f59720a = 2;
            C8541r.m11034b(obj);
            return obj;
        }
        this.f59720a = 1;
        C8541r.m11034b(obj);
        InterfaceC21237p interfaceC21237p = this.f59721b;
        C19981l.m26523e(interfaceC21237p, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
        C19968J.m26506d(2, interfaceC21237p);
        return interfaceC21237p.invoke(this.f59722c, this);
    }
}
