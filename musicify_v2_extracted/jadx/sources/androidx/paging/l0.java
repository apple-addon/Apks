package androidx.paging;

import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.SeparatorState", f = "Separators.kt", l = {564}, m = "onStaticList")
public final class l0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i0 f32804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C.d f32805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f32806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f32807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32809f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f32810g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i0<Object, Object> f32811h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f32812j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(i0 i0Var, p150gi.c cVar) {
        super(cVar);
        this.f32811h = i0Var;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f32810g = obj;
        this.f32812j |= Integer.MIN_VALUE;
        return this.f32811h.c(null, this);
    }
}
