package Z2;

import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: Z2.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.AppWidgetUtilsKt$runGlance$1$receiver$1", f = "AppWidgetUtils.kt", l = {BR.lineText}, m = "provideContent", v = 1)
public final class C2779t extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p308oi.p f27901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Pj.t f27902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f27903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r.b f27904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27905e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2779t(r.b bVar, p150gi.c cVar) {
        super(cVar);
        this.f27904d = bVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f27903c = obj;
        this.f27905e |= Integer.MIN_VALUE;
        return this.f27904d.k(null, this);
    }
}
