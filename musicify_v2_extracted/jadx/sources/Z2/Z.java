package Z2;

import android.content.Context;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidget", f = "GlanceAppWidget.kt", l = {140, 142, BR.frequencyTxt, BR.frequencyTxt, BR.frequencyTxt, BR.frequencyTxt}, m = "deleted$glance_appwidget", v = 1)
public final class Z extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f27709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C2758i f27710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f27712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractC2753f0 f27713e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f27714f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(AbstractC2753f0 abstractC2753f0, p150gi.c cVar) {
        super(cVar);
        this.f27713e = abstractC2753f0;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f27712d = obj;
        this.f27714f |= Integer.MIN_VALUE;
        return this.f27713e.a(null, 0, this);
    }
}
