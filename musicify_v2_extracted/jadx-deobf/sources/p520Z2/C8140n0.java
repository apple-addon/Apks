package p520Z2;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Z2.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.appwidget.GlanceAppWidgetManager", m24904f = "GlanceAppWidgetManager.kt", m24905l = {132, C13449BR.errorMode}, m24906m = "getState", m24907v = 1)
public final class C8140n0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C8128j0 f28221a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f28222b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C8128j0 f28223c;

    /* JADX INFO: renamed from: d */
    public int f28224d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8140n0(C8128j0 c8128j0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f28223c = c8128j0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f28222b = obj;
        this.f28224d |= Integer.MIN_VALUE;
        C8128j0.a aVar = C8128j0.f28170d;
        return this.f28223c.m10652e(this);
    }
}
