package K2;

import com.apple.android.music.playback.BR;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$3", f = "DataStoreImpl.kt", l = {387, 388, BR.showMoreOptionsButton}, m = "invokeSuspend")
public final class A extends p150gi.i implements p308oi.l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Serializable f9892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<Object> f9894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1585m<Object> f9895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.D f9896e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(kotlin.jvm.internal.F<Object> f10, C1585m<Object> c1585m, kotlin.jvm.internal.D d10, Continuation<? super A> continuation) {
        super(1, continuation);
        this.f9894c = f10;
        this.f9895d = c1585m;
        this.f9896e = d10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new A(this.f9894c, this.f9895d, this.f9896e, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((A) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006a, code lost:
    
        if (r9 == r0) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f9893b
            kotlin.jvm.internal.D r2 = r8.f9896e
            kotlin.jvm.internal.F<java.lang.Object> r3 = r8.f9894c
            r4 = 3
            r5 = 2
            K2.m<java.lang.Object> r6 = r8.f9895d
            r7 = 1
            if (r1 == 0) goto L36
            if (r1 == r7) goto L2e
            if (r1 == r5) goto L26
            if (r1 != r4) goto L1e
            java.io.Serializable r8 = r8.f9892a
            r2 = r8
            kotlin.jvm.internal.D r2 = (kotlin.jvm.internal.D) r2
            p020ai.r.b(r9)
            goto L6d
        L1e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L26:
            java.io.Serializable r1 = r8.f9892a
            kotlin.jvm.internal.D r1 = (kotlin.jvm.internal.D) r1
            p020ai.r.b(r9)     // Catch: K2.C1574b -> L60
            goto L57
        L2e:
            java.io.Serializable r1 = r8.f9892a
            kotlin.jvm.internal.F r1 = (kotlin.jvm.internal.F) r1
            p020ai.r.b(r9)     // Catch: K2.C1574b -> L60
            goto L45
        L36:
            p020ai.r.b(r9)
            r8.f9892a = r3     // Catch: K2.C1574b -> L60
            r8.f9893b = r7     // Catch: K2.C1574b -> L60
            java.lang.Object r9 = r6.i(r8)     // Catch: K2.C1574b -> L60
            if (r9 != r0) goto L44
            goto L6c
        L44:
            r1 = r3
        L45:
            r1.f62969a = r9     // Catch: K2.C1574b -> L60
            K2.Y r9 = r6.g()     // Catch: K2.C1574b -> L60
            r8.f9892a = r2     // Catch: K2.C1574b -> L60
            r8.f9893b = r5     // Catch: K2.C1574b -> L60
            java.lang.Integer r9 = r9.getVersion()     // Catch: K2.C1574b -> L60
            if (r9 != r0) goto L56
            goto L6c
        L56:
            r1 = r2
        L57:
            java.lang.Number r9 = (java.lang.Number) r9     // Catch: K2.C1574b -> L60
            int r9 = r9.intValue()     // Catch: K2.C1574b -> L60
            r1.f62967a = r9     // Catch: K2.C1574b -> L60
            goto L75
        L60:
            T r9 = r3.f62969a
            r8.f9892a = r2
            r8.f9893b = r4
            java.lang.Object r9 = r6.j(r9, r7, r8)
            if (r9 != r0) goto L6d
        L6c:
            return r0
        L6d:
            java.lang.Number r9 = (java.lang.Number) r9
            int r8 = r9.intValue()
            r2.f62967a = r8
        L75:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: K2.A.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
