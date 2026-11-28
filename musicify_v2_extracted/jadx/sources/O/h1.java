package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.ScrollingLogic", f = "Scrollable.kt", l = {857}, m = "doFlingAnimation-QWom1Mo", v = 1)
public final class h1 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.E f14012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f14013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m1 f14014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14015d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(m1 m1Var, p150gi.c cVar) {
        super(cVar);
        this.f14014c = m1Var;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f14013b = obj;
        this.f14015d |= Integer.MIN_VALUE;
        return this.f14014c.a(0L, this);
    }
}
