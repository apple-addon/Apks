package p263mc;

/* JADX INFO: renamed from: mc.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.widget.BaseListWidgetRepository$setDataSource$2", f = "BaseListWidgetRepository.kt", l = {}, m = "invokeSuspend")
public final class C5492k extends p150gi.i implements p308oi.p<O2.a, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f65387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p263mc.AbstractC5494m f65388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f65389c;

    public C5492k(p263mc.AbstractC5494m r1, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r2, kotlin.coroutines.Continuation<? super p263mc.C5492k> r3) {
            r0 = this;
            r0.f65388b = r1
            r0.f65389c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            mc.k r0 = new mc.k
            mc.m r1 = r2.f65388b
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r2 = r2.f65389c
            r0.<init>(r1, r2, r4)
            r0.f65387a = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(O2.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            O2.a r1 = (O2.a) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            mc.k r0 = (p263mc.C5492k) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            java.lang.Object r2 = r1.f65387a
            O2.a r2 = (O2.a) r2
            mc.m r0 = r1.f65388b
            O2.e$a r0 = r0.a()
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r1.f65389c
            java.lang.String r1 = p474x9.a2.e(r1)
            r2.h(r0, r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
