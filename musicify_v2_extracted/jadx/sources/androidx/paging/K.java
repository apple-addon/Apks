package androidx.paging;

import Qj.InterfaceC1833h;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$2", f = "PageFetcherSnapshot.kt", l = {646, BR.hometown}, m = "invokeSuspend")
public final class K extends p150gi.i implements p308oi.p<InterfaceC1833h<? super C<Object>>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Zj.c f32560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC1833h f32561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f32563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H<Object, Object> f32564e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(H<Object, Object> h3, Continuation<? super K> continuation) {
        super(2, continuation);
        this.f32564e = h3;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        K k10 = new K(this.f32564e, continuation);
        k10.f32563d = obj;
        return k10;
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC1833h<? super C<Object>> interfaceC1833h, Continuation<? super Unit> continuation) {
        return ((K) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005f, code lost:
    
        if (r1.emit(r3, r5) == r0) goto L18;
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
            int r1 = r5.f32562c
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L24
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r6)
            goto L62
        L10:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L18:
            Qj.h r1 = r5.f32561b
            Zj.c r3 = r5.f32560a
            java.lang.Object r4 = r5.f32563d
            androidx.paging.N$a r4 = (androidx.paging.N.a) r4
            p020ai.r.b(r6)
            goto L42
        L24:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f32563d
            r1 = r6
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            androidx.paging.H<java.lang.Object, java.lang.Object> r6 = r5.f32564e
            androidx.paging.N$a<Key, Value> r4 = r6.f32522h
            Zj.c r6 = r4.f32592a
            r5.f32563d = r4
            r5.f32560a = r6
            r5.f32561b = r1
            r5.f32562c = r3
            java.lang.Object r3 = r6.a(r5)
            if (r3 != r0) goto L41
            goto L61
        L41:
            r3 = r6
        L42:
            r6 = 0
            androidx.paging.N<Key, Value> r4 = r4.f32593b     // Catch: java.lang.Throwable -> L65
            androidx.paging.B r4 = r4.l     // Catch: java.lang.Throwable -> L65
            androidx.paging.y r4 = r4.d()     // Catch: java.lang.Throwable -> L65
            r3.b(r6)
            androidx.paging.C$c r3 = new androidx.paging.C$c
            r3.<init>(r4, r6)
            r5.f32563d = r6
            r5.f32560a = r6
            r5.f32561b = r6
            r5.f32562c = r2
            java.lang.Object r5 = r1.emit(r3, r5)
            if (r5 != r0) goto L62
        L61:
            return r0
        L62:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L65:
            r5 = move-exception
            r3.b(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.K.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
