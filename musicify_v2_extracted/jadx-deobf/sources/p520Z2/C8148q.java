package p520Z2;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Z2.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.appwidget.AppWidgetSession", m24904f = "AppWidgetSession.kt", m24905l = {C13449BR.menuItem}, m24906m = "waitForReady", m24907v = 1)
public final class C8148q extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C8133l.d f28260a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f28261b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C8133l f28262c;

    /* JADX INFO: renamed from: d */
    public int f28263d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8148q(C8133l c8133l, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f28262c = c8133l;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f28261b = obj;
        this.f28263d |= Integer.MIN_VALUE;
        return this.f28262c.m10667m(this);
    }
}
