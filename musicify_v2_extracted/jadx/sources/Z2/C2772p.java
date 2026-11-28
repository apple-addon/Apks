package Z2;

import com.apple.android.music.playback.BR;
import java.util.List;

/* JADX INFO: renamed from: Z2.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.AppWidgetSession", f = "AppWidgetSession.kt", l = {BR.itemChecked}, m = "recreateWithEvents$suspendImpl", v = 1)
public final class C2772p extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2764l f27855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C2764l f27856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f27857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27859e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f27860f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C2764l f27861g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f27862h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2772p(C2764l c2764l, p150gi.c cVar) {
        super(cVar);
        this.f27861g = c2764l;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f27860f = obj;
        this.f27862h |= Integer.MIN_VALUE;
        return C2764l.l(this.f27861g, null, this);
    }
}
