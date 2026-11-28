package p263mc;

/* JADX INFO: renamed from: mc.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.widget.BaseConfigurableWidgetRepository$setDataSource$2", f = "BaseConfigurableWidgetRepository.kt", l = {}, m = "invokeSuspend")
public final class C5487f extends p150gi.i implements p308oi.p<O2.a, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f65361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f65362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f65363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p263mc.AbstractC5489h f65364d;

    public C5487f(java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, p263mc.AbstractC5489h r3, kotlin.coroutines.Continuation<? super p263mc.C5487f> r4) {
            r0 = this;
            r0.f65362b = r1
            r0.f65363c = r2
            r0.f65364d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            mc.f r0 = new mc.f
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r3.f65363c
            mc.h r2 = r3.f65364d
            java.lang.String r3 = r3.f65362b
            r0.<init>(r3, r1, r2, r5)
            r0.f65361a = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(O2.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            O2.a r1 = (O2.a) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            mc.f r0 = (p263mc.C5487f) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r4)
            java.lang.Object r4 = r3.f65361a
            O2.a r4 = (O2.a) r4
            mc.h r0 = r3.f65364d
            java.lang.String r1 = r3.f65362b
            if (r1 == 0) goto L16
            O2.e$a r2 = r0.d()
            r4.h(r2, r1)
        L16:
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.f65363c
            if (r3 == 0) goto L25
            O2.e$a r0 = r0.c()
            java.lang.String r3 = p474x9.a2.d(r3)
            r4.h(r0, r3)
        L25:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
