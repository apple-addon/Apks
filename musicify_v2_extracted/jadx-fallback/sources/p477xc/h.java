package p477xc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.svgroupactivities.impl.SVGroupActivitiesImpl$setAndNotifyParticipantsSyncList$1$1", f = "SVGroupActivitiesImpl.kt", l = {}, m = "invokeSuspend")
public final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p477xc.d f83777a;

    public h(p477xc.d r1, kotlin.coroutines.Continuation<? super p477xc.h> r2) {
            r0 = this;
            r0.f83777a = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            xc.h r1 = new xc.h
            xc.d r0 = r0.f83777a
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            xc.h r0 = (p477xc.h) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r3)
            xc.d r2 = r2.f83777a
            wc.a[] r3 = r2.f83763j
            int r3 = r3.length
            Pj.c r3 = r2.f83766n
            Re.M r0 = new Re.M
            r1 = 10
            r0.<init>(r1)
            r3.e(r0)
            java.util.LinkedHashSet r3 = r2.f83759f
            java.util.Iterator r3 = r3.iterator()
        L1c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r3.next()
            wc.b$a r0 = (wc.b.a) r0
            wc.a[] r1 = r2.f83763j
            r0.d(r1)
            goto L1c
        L2e:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
