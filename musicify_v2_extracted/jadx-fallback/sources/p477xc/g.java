package p477xc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.svgroupactivities.impl.SVGroupActivitiesImpl$notifyStateChanged$1$1", f = "SVGroupActivitiesImpl.kt", l = {}, m = "invokeSuspend")
public final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p458wc.b.EnumC0873b f83774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p458wc.b.EnumC0873b f83775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p477xc.d f83776c;

    public g(p458wc.b.EnumC0873b r1, p458wc.b.EnumC0873b r2, p477xc.d r3, kotlin.coroutines.Continuation<? super p477xc.g> r4) {
            r0 = this;
            r0.f83774a = r1
            r0.f83775b = r2
            r0.f83776c = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            xc.g r3 = new xc.g
            wc.b$b r0 = r2.f83775b
            xc.d r1 = r2.f83776c
            wc.b$b r2 = r2.f83774a
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            xc.g r0 = (p477xc.g) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r5)
            wc.b$b r5 = r4.f83774a
            java.util.Objects.toString(r5)
            wc.b$b r0 = r4.f83775b
            java.util.Objects.toString(r0)
            xc.d r4 = r4.f83776c
            Pj.c r1 = r4.f83766n
            yc.a r2 = new yc.a
            java.lang.String r3 = "prevState"
            kotlin.jvm.internal.l.g(r5, r3)
            java.lang.String r3 = "currState"
            kotlin.jvm.internal.l.g(r0, r3)
            r2.<init>()
            r1.e(r2)
            java.util.LinkedHashSet r4 = r4.f83759f
            java.util.Iterator r4 = r4.iterator()
        L2b:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L3b
            java.lang.Object r1 = r4.next()
            wc.b$a r1 = (wc.b.a) r1
            r1.b(r5, r0)
            goto L2b
        L3b:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
