package K;

/* JADX INFO: renamed from: K.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect", f = "AndroidOverscroll.android.kt", l = {688, 720}, m = "applyToFling-BMRW4eQ", v = 1)
public final class C1538i extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f9696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f9697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1542k f9698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9699d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1538i(C1542k c1542k, p150gi.c cVar) {
        super(cVar);
        this.f9698c = c1542k;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f9697b = obj;
        this.f9699d |= Integer.MIN_VALUE;
        return this.f9698c.j(0L, null, this);
    }
}
