package p520Z2;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p334Pj.InterfaceC4694t;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Z2.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.appwidget.AppWidgetUtilsKt$runGlance$1$receiver$1", m24904f = "AppWidgetUtils.kt", m24905l = {C13449BR.lineText}, m24906m = "provideContent", m24907v = 1)
public final class C8157t extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public InterfaceC21237p f28295a;

    /* JADX INFO: renamed from: b */
    public InterfaceC4694t f28296b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f28297c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C8151r.b f28298d;

    /* JADX INFO: renamed from: e */
    public int f28299e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8157t(C8151r.b bVar, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f28298d = bVar;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f28297c = obj;
        this.f28299e |= Integer.MIN_VALUE;
        return this.f28298d.mo10615k(null, this);
    }
}
