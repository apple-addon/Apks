package mc;

import android.content.Context;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p520Z2.C8124i;

/* JADX INFO: renamed from: mc.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.BaseConfigurableWidgetRepository", m24904f = "BaseConfigurableWidgetRepository.kt", m24905l = {91, 95}, m24906m = "setDataSource")
public final class C20630e extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public AbstractC20633h f67008a;

    /* JADX INFO: renamed from: b */
    public Context f67009b;

    /* JADX INFO: renamed from: c */
    public C8124i f67010c;

    /* JADX INFO: renamed from: d */
    public int f67011d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f67012e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AbstractC20633h f67013f;

    /* JADX INFO: renamed from: g */
    public int f67014g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20630e(AbstractC20633h abstractC20633h, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f67013f = abstractC20633h;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f67012e = obj;
        this.f67014g |= Integer.MIN_VALUE;
        return this.f67013f.m27197i(0, null, null, this);
    }
}
