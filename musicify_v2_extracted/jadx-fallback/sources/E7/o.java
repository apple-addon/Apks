package E7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.helper.CollectionTrackListHelper$buildTrackListFlow$2$2", f = "CollectionTrackListHelper.kt", l = {}, m = "invokeSuspend")
public final class o extends p150gi.i implements p308oi.q<D7.p, D7.p, kotlin.coroutines.Continuation<? super D7.p>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ D7.p f3237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ D7.p f3238b;

    @Override // p308oi.q
    public final java.lang.Object invoke(D7.p r2, D7.p r3, kotlin.coroutines.Continuation<? super D7.p> r4) {
            r1 = this;
            D7.p r2 = (D7.p) r2
            D7.p r3 = (D7.p) r3
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            E7.o r1 = new E7.o
            r0 = 3
            r1.<init>(r0, r4)
            r1.f3237a = r2
            r1.f3238b = r3
            kotlin.Unit r2 = kotlin.Unit.f62964a
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r3)
            D7.p r3 = r2.f3237a
            D7.p r2 = r2.f3238b
            boolean r0 = r2 instanceof D7.p.b
            if (r0 != 0) goto Le
            goto L3b
        Le:
            D7.p$b r2 = (D7.p.b) r2
            D7.h r2 = r2.f2734a
            if (r3 == 0) goto L16
            r3 = 1
            goto L17
        L16:
            r3 = 0
        L17:
            D7.j r2 = r2.f2695e
            boolean r0 = r2 instanceof D7.j.b
            if (r0 == 0) goto L29
            D7.p$c r0 = new D7.p$c
            D7.j$b r2 = (D7.j.b) r2
            D7.a r1 = r2.f2705a
            java.util.List<D7.s> r2 = r2.f2706b
            r0.<init>(r1, r2, r3)
            return r0
        L29:
            boolean r0 = r2 instanceof D7.j.a
            if (r0 == 0) goto L39
            D7.p$a r0 = new D7.p$a
            D7.j$a r2 = (D7.j.a) r2
            int r1 = r2.f2703a
            java.util.List<D7.s> r2 = r2.f2704b
            r0.<init>(r1, r2, r3)
            return r0
        L39:
            if (r2 != 0) goto L3d
        L3b:
            r2 = 0
            return r2
        L3d:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
    }
}
