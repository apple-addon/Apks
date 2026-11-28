package p520Z2;

import android.content.Context;
import androidx.glance.appwidget.AbstractC9045a;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Z2.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.appwidget.GlanceAppWidgetReceiver", m24904f = "GlanceAppWidgetReceiver.kt", m24905l = {C13449BR.hideTitle}, m24906m = "doDelete$glance_appwidget", m24907v = 1)
public final class C8152r0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Context f28281a;

    /* JADX INFO: renamed from: b */
    public int[] f28282b;

    /* JADX INFO: renamed from: c */
    public int f28283c;

    /* JADX INFO: renamed from: d */
    public int f28284d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f28285e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AbstractC9045a f28286f;

    /* JADX INFO: renamed from: g */
    public int f28287g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8152r0(AbstractC9045a abstractC9045a, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f28286f = abstractC9045a;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f28285e = obj;
        this.f28287g |= Integer.MIN_VALUE;
        return this.f28286f.m12361a(null, null, null, this);
    }
}
