package Y0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.ui.graphics.layer.GraphicsLayer", f = "AndroidGraphicsLayer.android.kt", l = {869}, m = "toImageBitmap", v = 1)
public final class d extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f26538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f26539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26540c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, p150gi.c cVar) {
        super(cVar);
        this.f26539b = eVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f26538a = obj;
        this.f26540c |= Integer.MIN_VALUE;
        return this.f26539b.l(this);
    }
}
