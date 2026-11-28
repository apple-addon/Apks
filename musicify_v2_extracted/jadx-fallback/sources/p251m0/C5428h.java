package p251m0;

/* JADX INFO: renamed from: m0.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$restartAnimationJob$1$2$1", f = "AndroidTextFieldMagnifier.android.kt", l = {160}, m = "invokeSuspend", v = 1)
public final class C5428h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p251m0.C5429i f64702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f64703c;

    public C5428h(p251m0.C5429i r1, long r2, kotlin.coroutines.Continuation<? super p251m0.C5428h> r4) {
            r0 = this;
            r0.f64702b = r1
            r0.f64703c = r2
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            m0.h r4 = new m0.h
            m0.i r0 = r3.f64702b
            long r1 = r3.f64703c
            r4.<init>(r0, r1, r5)
            return r4
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            m0.h r0 = (p251m0.C5428h) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f64701a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r10)
            goto L32
        Ld:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L15:
            p020ai.r.b(r10)
            m0.i r10 = r9.f64702b
            I.c<U0.c, I.p> r3 = r10.f64709X
            U0.c r4 = new U0.c
            long r5 = r9.f64703c
            r4.<init>(r5)
            I.l0<U0.c> r5 = p311p0.X.f67571d
            r9.f64701a = r2
            r6 = 0
            r8 = 12
            r7 = r9
            java.lang.Object r9 = I.C1231c.c(r3, r4, r5, r6, r7, r8)
            if (r9 != r0) goto L32
            return r0
        L32:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
