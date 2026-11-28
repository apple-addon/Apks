package T4;

import Qj.InterfaceC1833h;
import androidx.paging.C2932e;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: T4.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.CachedPageEventFlow$sharedForDownstream$1", f = "CachedPageEventFlow.kt", l = {62, 67}, m = "invokeSuspend")
public final class C2355e extends p150gi.i implements p308oi.p<InterfaceC1833h<? super p042bi.A<? extends androidx.paging.C<Object>>>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Iterator f20969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f20971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2932e<Object> f20972d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2355e(C2932e<Object> c2932e, Continuation<? super C2355e> continuation) {
        super(2, continuation);
        this.f20972d = c2932e;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2355e c2355e = new C2355e(this.f20972d, continuation);
        c2355e.f20971c = obj;
        return c2355e;
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC1833h<? super p042bi.A<? extends androidx.paging.C<Object>>> interfaceC1833h, Continuation<? super Unit> continuation) {
        return ((C2355e) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0052  */
    /* JADX WARN: Code duplicated, block: B:21:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:? A[LOOP:0: B:14:0x004c->B:24:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003a, code lost:
    
        if (r6 == r0) goto L18;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f20970b
            androidx.paging.e<java.lang.Object> r2 = r5.f20972d
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L28
            if (r1 == r4) goto L20
            if (r1 != r3) goto L18
            java.util.Iterator r1 = r5.f20969a
            java.lang.Object r2 = r5.f20971c
            Qj.h r2 = (Qj.InterfaceC1833h) r2
            p020ai.r.b(r6)
            goto L4c
        L18:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L20:
            java.lang.Object r1 = r5.f20971c
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            p020ai.r.b(r6)
            goto L3d
        L28:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f20971c
            r1 = r6
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            androidx.paging.k<T> r6 = r2.f32710a
            r5.f20971c = r1
            r5.f20970b = r4
            java.io.Serializable r6 = r6.a(r5)
            if (r6 != r0) goto L3d
            goto L64
        L3d:
            java.util.List r6 = (java.util.List) r6
            Nj.J0 r2 = r2.f32713d
            r2.start()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
            r2 = r1
            r1 = r6
        L4c:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L65
            java.lang.Object r6 = r1.next()
            bi.A r6 = (p042bi.A) r6
            r5.f20971c = r2
            r5.f20969a = r1
            r5.f20970b = r3
            java.lang.Object r6 = r2.emit(r6, r5)
            if (r6 != r0) goto L4c
        L64:
            return r0
        L65:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: T4.C2355e.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
