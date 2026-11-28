package Z2;

import android.content.Context;

/* JADX INFO: renamed from: Z2.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.LayoutConfiguration$Companion", f = "WidgetLayout.kt", l = {95}, m = "load$glance_appwidget", v = 1)
public final class C2790y0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f27930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f27932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2792z0.a f27933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27934e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2790y0(C2792z0.a aVar, p150gi.c cVar) {
        super(cVar);
        this.f27933d = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f27932c = obj;
        this.f27934e |= Integer.MIN_VALUE;
        return this.f27933d.a(null, 0, this);
    }
}
