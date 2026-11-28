package mc;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: mc.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.BaseConfigurableWidgetRepository", m24904f = "BaseConfigurableWidgetRepository.kt", m24905l = {54}, m24906m = "getDataSourceId")
public final class C20628c extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public AbstractC20633h f66999a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f67000b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC20633h f67001c;

    /* JADX INFO: renamed from: d */
    public int f67002d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20628c(AbstractC20633h abstractC20633h, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f67001c = abstractC20633h;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f67000b = obj;
        this.f67002d |= Integer.MIN_VALUE;
        return this.f67001c.m27191b(0, this);
    }
}
