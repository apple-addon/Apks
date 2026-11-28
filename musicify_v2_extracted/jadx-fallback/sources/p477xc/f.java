package p477xc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.svgroupactivities.impl.SVGroupActivitiesImpl$notifyMessageReceived$1$1", f = "SVGroupActivitiesImpl.kt", l = {}, m = "invokeSuspend")
public final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ byte[] f83772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p477xc.d f83773b;

    public f(byte[] r1, p477xc.d r2, kotlin.coroutines.Continuation<? super p477xc.f> r3) {
            r0 = this;
            r0.f83772a = r1
            r0.f83773b = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            xc.f r2 = new xc.f
            byte[] r0 = r1.f83772a
            xc.d r1 = r1.f83773b
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            xc.f r0 = (p477xc.f) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r4)
            byte[] r4 = r3.f83772a
            xc.d r3 = r3.f83773b
            Pj.c r0 = r3.f83766n
            Bd.c r1 = new Bd.c
            r2 = 12
            r1.<init>(r2)
            r0.e(r1)
            java.util.LinkedHashSet r3 = r3.f83759f
            java.util.Iterator r3 = r3.iterator()
        L1b:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L2b
            java.lang.Object r0 = r3.next()
            wc.b$a r0 = (wc.b.a) r0
            r0.c(r4)
            goto L1b
        L2b:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
