package androidx.glance.appwidget;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.GlanceRemoteViewsService$GlanceRemoteViewsFactory", f = "GlanceRemoteViewsService.kt", l = {BR.duration, 129, 132}, m = "startSessionIfNeededAndWaitUntilReady", v = 1)
public final class d extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f31216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GlanceRemoteViewsService.a f31217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31218c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(GlanceRemoteViewsService.a aVar, p150gi.c cVar) {
        super(cVar);
        this.f31217b = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f31216a = obj;
        this.f31218c |= Integer.MIN_VALUE;
        return GlanceRemoteViewsService.a.a(this.f31217b, null, this);
    }
}
