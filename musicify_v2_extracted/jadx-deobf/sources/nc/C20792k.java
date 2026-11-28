package nc;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: nc.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.charts.ChartsWidgetRepository", m24904f = "ChartsWidgetRepository.kt", m24905l = {92}, m24906m = "getChartsList")
public final class C20792k extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C20794m f67494a;

    /* JADX INFO: renamed from: b */
    public String f67495b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f67496c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C20794m f67497d;

    /* JADX INFO: renamed from: e */
    public int f67498e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20792k(C20794m c20794m, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f67497d = c20794m;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f67496c = obj;
        this.f67498e |= Integer.MIN_VALUE;
        return this.f67497d.m27374k(null, this);
    }
}
