package p520Z2;

import android.content.Context;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Z2.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.appwidget.GlanceAppWidget", m24904f = "GlanceAppWidget.kt", m24905l = {140, 142, C13449BR.frequencyTxt, C13449BR.frequencyTxt, C13449BR.frequencyTxt, C13449BR.frequencyTxt}, m24906m = "deleted$glance_appwidget", m24907v = 1)
public final class C8098Z extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Context f28101a;

    /* JADX INFO: renamed from: b */
    public C8124i f28102b;

    /* JADX INFO: renamed from: c */
    public int f28103c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f28104d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC8116f0 f28105e;

    /* JADX INFO: renamed from: f */
    public int f28106f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8098Z(AbstractC8116f0 abstractC8116f0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f28105e = abstractC8116f0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f28104d = obj;
        this.f28106f |= Integer.MIN_VALUE;
        return this.f28105e.m10639a(null, 0, this);
    }
}
