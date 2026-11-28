package p520Z2;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Z2.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.appwidget.AppWidgetSession", m24904f = "AppWidgetSession.kt", m24905l = {C13449BR.isDividerVisible}, m24906m = "processEvent$suspendImpl", m24907v = 1)
public final class C8139n extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C8133l f28217a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f28218b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C8133l f28219c;

    /* JADX INFO: renamed from: d */
    public int f28220d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8139n(C8133l c8133l, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f28219c = c8133l;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f28218b = obj;
        this.f28220d |= Integer.MIN_VALUE;
        return C8133l.m10658k(this.f28219c, null, null, this);
    }
}
