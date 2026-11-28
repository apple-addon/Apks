package mc;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: mc.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.BaseConfigurableWidgetRepository", m24904f = "BaseConfigurableWidgetRepository.kt", m24905l = {72}, m24906m = "getDataSource")
public final class C20627b extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public AbstractC20633h f66995a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f66996b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC20633h f66997c;

    /* JADX INFO: renamed from: d */
    public int f66998d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20627b(AbstractC20633h abstractC20633h, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f66997c = abstractC20633h;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f66996b = obj;
        this.f66998d |= Integer.MIN_VALUE;
        return this.f66997c.m27190a(0, this);
    }
}
