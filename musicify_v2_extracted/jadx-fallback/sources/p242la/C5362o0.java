package p242la;

/* JADX INFO: renamed from: la.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.profiles2.ArtistHeaderBackgroundKt$ArtistHeaderArtwork$2$1$1", f = "ArtistHeaderBackground.kt", l = {}, m = "invokeSuspend")
public final class C5362o0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f64103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f64104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f64105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f64106d;

    public C5362o0(boolean r1, boolean r2, boolean r3, float r4, kotlin.coroutines.Continuation<? super p242la.C5362o0> r5) {
            r0 = this;
            r0.f64103a = r1
            r0.f64104b = r2
            r0.f64105c = r3
            r0.f64106d = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            la.o0 r0 = new la.o0
            boolean r3 = r6.f64105c
            float r4 = r6.f64106d
            boolean r1 = r6.f64103a
            boolean r2 = r6.f64104b
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            la.o0 r0 = (p242la.C5362o0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            float r1 = r1.f64106d
            O1.f.g(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
