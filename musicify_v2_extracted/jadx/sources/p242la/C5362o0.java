package p242la;

import Nj.G;
import O1.f;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: la.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.profiles2.ArtistHeaderBackgroundKt$ArtistHeaderArtwork$2$1$1", f = "ArtistHeaderBackground.kt", l = {}, m = "invokeSuspend")
public final class C5362o0 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f64103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f64104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f64105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f64106d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5362o0(boolean z10, boolean z11, boolean z12, float f10, Continuation<? super C5362o0> continuation) {
        super(2, continuation);
        this.f64103a = z10;
        this.f64104b = z11;
        this.f64105c = z12;
        this.f64106d = f10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C5362o0(this.f64103a, this.f64104b, this.f64105c, this.f64106d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C5362o0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        f.g(this.f64106d);
        return Unit.f62964a;
    }
}
