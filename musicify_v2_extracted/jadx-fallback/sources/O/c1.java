package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$1$1", f = "Scrollable.kt", l = {575}, m = "invokeSuspend", v = 1)
public final class c1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O.C1738a1 f13964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f13965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f13966d;

    public c1(O.C1738a1 r1, float r2, float r3, kotlin.coroutines.Continuation<? super O.c1> r4) {
            r0 = this;
            r0.f13964b = r1
            r0.f13965c = r2
            r0.f13966d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            O.c1 r3 = new O.c1
            float r0 = r2.f13965c
            float r1 = r2.f13966d
            O.a1 r2 = r2.f13964b
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            O.c1 r0 = (O.c1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f13963a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r10)
            goto L3d
        Ld:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L15:
            p020ai.r.b(r10)
            O.a1 r10 = r9.f13964b
            O.m1 r10 = r10.f13936p0
            float r1 = r9.f13965c
            int r1 = java.lang.Float.floatToRawIntBits(r1)
            long r3 = (long) r1
            float r1 = r9.f13966d
            int r1 = java.lang.Float.floatToRawIntBits(r1)
            long r5 = (long) r1
            r1 = 32
            long r3 = r3 << r1
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r7
            long r3 = r3 | r5
            r9.f13963a = r2
            java.lang.Object r9 = O.R0.a(r10, r3, r9)
            if (r9 != r0) goto L3d
            return r0
        L3d:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
