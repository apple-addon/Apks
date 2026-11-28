package K2;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl$writeData$2", f = "DataStoreImpl.kt", l = {BR.reaction, 353}, m = "invokeSuspend")
public final class J extends p150gi.i implements p308oi.p<r0<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.D f9921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f9923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.D f9924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1585m<Object> f9925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f9926f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f9927g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(kotlin.jvm.internal.D d10, C1585m<Object> c1585m, Object obj, boolean z10, Continuation<? super J> continuation) {
        super(2, continuation);
        this.f9924d = d10;
        this.f9925e = c1585m;
        this.f9926f = obj;
        this.f9927g = z10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        J j10 = new J(this.f9924d, this.f9925e, this.f9926f, this.f9927g, continuation);
        j10.f9923c = obj;
        return j10;
    }

    @Override // p308oi.p
    public final Object invoke(r0<Object> r0Var, Continuation<? super Unit> continuation) {
        return ((J) create(r0Var, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0056, code lost:
    
        if (r6.c(r3, r7) == r0) goto L16;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f9922b
            kotlin.jvm.internal.D r2 = r7.f9924d
            java.lang.Object r3 = r7.f9926f
            K2.m<java.lang.Object> r4 = r7.f9925e
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L28
            if (r1 == r6) goto L1e
            if (r1 != r5) goto L16
            p020ai.r.b(r8)
            goto L59
        L16:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1e:
            kotlin.jvm.internal.D r1 = r7.f9921a
            java.lang.Object r6 = r7.f9923c
            K2.r0 r6 = (K2.r0) r6
            p020ai.r.b(r8)
            goto L43
        L28:
            p020ai.r.b(r8)
            java.lang.Object r8 = r7.f9923c
            K2.r0 r8 = (K2.r0) r8
            K2.Y r1 = r4.g()
            r7.f9923c = r8
            r7.f9921a = r2
            r7.f9922b = r6
            java.lang.Integer r1 = r1.a()
            if (r1 != r0) goto L40
            goto L58
        L40:
            r6 = r8
            r8 = r1
            r1 = r2
        L43:
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r1.f62967a = r8
            r8 = 0
            r7.f9923c = r8
            r7.f9921a = r8
            r7.f9922b = r5
            java.lang.Object r8 = r6.c(r3, r7)
            if (r8 != r0) goto L59
        L58:
            return r0
        L59:
            boolean r7 = r7.f9927g
            if (r7 == 0) goto L71
            K2.K r7 = r4.f10054h
            K2.d r8 = new K2.d
            if (r3 == 0) goto L68
            int r0 = r3.hashCode()
            goto L69
        L68:
            r0 = 0
        L69:
            int r1 = r2.f62967a
            r8.<init>(r0, r1, r3)
            r7.b(r8)
        L71:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: K2.J.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
