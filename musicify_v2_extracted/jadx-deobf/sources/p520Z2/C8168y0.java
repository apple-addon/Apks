package p520Z2;

import android.content.Context;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Z2.y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.appwidget.LayoutConfiguration$Companion", m24904f = "WidgetLayout.kt", m24905l = {95}, m24906m = "load$glance_appwidget", m24907v = 1)
public final class C8168y0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Context f28325a;

    /* JADX INFO: renamed from: b */
    public int f28326b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f28327c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C8170z0.a f28328d;

    /* JADX INFO: renamed from: e */
    public int f28329e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8168y0(C8170z0.a aVar, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f28328d = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f28327c = obj;
        this.f28329e |= Integer.MIN_VALUE;
        return this.f28328d.m10691a(null, 0, this);
    }
}
