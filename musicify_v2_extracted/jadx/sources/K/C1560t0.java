package K;

/* JADX INFO: renamed from: K.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.HoverableNode", f = "Hoverable.kt", l = {106}, m = "emitEnter", v = 1)
public final class C1560t0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Q.g f9800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f9801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1564v0 f9802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9803d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1560t0(C1564v0 c1564v0, p150gi.c cVar) {
        super(cVar);
        this.f9802c = c1564v0;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f9801b = obj;
        this.f9803d |= Integer.MIN_VALUE;
        return C1564v0.r2(this.f9802c, this);
    }
}
