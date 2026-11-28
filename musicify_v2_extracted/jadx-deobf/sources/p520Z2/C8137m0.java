package p520Z2;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p520Z2.AbstractC8116f0;

/* JADX INFO: renamed from: Z2.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.appwidget.GlanceAppWidgetManager", m24904f = "GlanceAppWidgetManager.kt", m24905l = {C13449BR.extendGradientColor}, m24906m = "getGlanceIds", m24907v = 1)
public final class C8137m0<T extends AbstractC8116f0> extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Class f28212a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f28213b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C8128j0 f28214c;

    /* JADX INFO: renamed from: d */
    public int f28215d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8137m0(C8128j0 c8128j0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f28214c = c8128j0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f28213b = obj;
        this.f28215d |= Integer.MIN_VALUE;
        return this.f28214c.m10651d(null, this);
    }
}
