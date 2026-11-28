package Wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsState", f = "SwipeActionsState.kt", l = {383}, m = "settle")
public final class z extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public A f24983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f24984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f24985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ A f24986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f24987e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(A a10, p150gi.c cVar) {
        super(cVar);
        this.f24986d = a10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f24985c = obj;
        this.f24987e |= Integer.MIN_VALUE;
        return this.f24986d.g(0.0f, this);
    }
}
