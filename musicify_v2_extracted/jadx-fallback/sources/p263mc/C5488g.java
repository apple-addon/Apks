package p263mc;

/* JADX INFO: renamed from: mc.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.widget.BaseConfigurableWidgetRepository$setDataSource$3", f = "BaseConfigurableWidgetRepository.kt", l = {96}, m = "invokeSuspend")
public final class C5488g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p263mc.AbstractC5489h f65366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f65367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ X2.r f65368d;

    public C5488g(p263mc.AbstractC5489h r1, android.content.Context r2, X2.r r3, kotlin.coroutines.Continuation<? super p263mc.C5488g> r4) {
            r0 = this;
            r0.f65366b = r1
            r0.f65367c = r2
            r0.f65368d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            mc.g r3 = new mc.g
            android.content.Context r0 = r2.f65367c
            X2.r r1 = r2.f65368d
            mc.h r2 = r2.f65366b
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            mc.g r0 = (p263mc.C5488g) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f65365a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L2b
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            mc.h r4 = r3.f65366b
            Z2.f0 r4 = r4.e()
            r3.f65365a = r2
            android.content.Context r1 = r3.f65367c
            X2.r r2 = r3.f65368d
            java.lang.Object r3 = r4.f(r1, r2, r3)
            if (r3 != r0) goto L2b
            return r0
        L2b:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
