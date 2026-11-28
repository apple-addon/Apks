package Z2;

import android.content.Context;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: Z2.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidgetReceiver", f = "GlanceAppWidgetReceiver.kt", l = {BR.hideTitle}, m = "doDelete$glance_appwidget", v = 1)
public final class C2776r0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f27887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f27888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f27891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.glance.appwidget.a f27892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f27893g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2776r0(androidx.glance.appwidget.a aVar, p150gi.c cVar) {
        super(cVar);
        this.f27892f = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f27891e = obj;
        this.f27893g |= Integer.MIN_VALUE;
        return this.f27892f.a(null, null, null, this);
    }
}
