package Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.relocation.BringIntoViewRequesterImpl", f = "BringIntoViewRequester.kt", l = {102}, m = "bringIntoView", v = 1)
public final class c extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public U0.d f26501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f26502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f26504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f26505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f26506f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f26507g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, p150gi.c cVar) {
        super(cVar);
        this.f26506f = dVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f26505e = obj;
        this.f26507g |= Integer.MIN_VALUE;
        return this.f26506f.a(null, this);
    }
}
