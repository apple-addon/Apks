package mc;

import android.content.Context;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p520Z2.C8124i;

/* JADX INFO: renamed from: mc.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.BaseListWidgetRepository", m24904f = "BaseListWidgetRepository.kt", m24905l = {50, 53}, m24906m = "setDataSource")
public final class C20635j extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public AbstractC20638m f67034a;

    /* JADX INFO: renamed from: b */
    public Context f67035b;

    /* JADX INFO: renamed from: c */
    public C8124i f67036c;

    /* JADX INFO: renamed from: d */
    public int f67037d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f67038e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AbstractC20638m f67039f;

    /* JADX INFO: renamed from: g */
    public int f67040g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20635j(AbstractC20638m abstractC20638m, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f67039f = abstractC20638m;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f67038e = obj;
        this.f67040g |= Integer.MIN_VALUE;
        return this.f67039f.m27205h(0, this, null);
    }
}
