package nc;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.jvm.internal.C19964F;

/* JADX INFO: renamed from: nc.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.charts.ChartsWidgetRepository", m24904f = "ChartsWidgetRepository.kt", m24905l = {40, 46}, m24906m = "queryPlaylist")
public final class C20793l extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19964F f67499a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f67500b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C20794m f67501c;

    /* JADX INFO: renamed from: d */
    public int f67502d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20793l(C20794m c20794m, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f67501c = c20794m;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f67500b = obj;
        this.f67502d |= Integer.MIN_VALUE;
        return this.f67501c.m27375m(null, this);
    }
}
