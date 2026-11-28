package nc;

import android.content.Context;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: nc.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.charts.ChartsWidget", m24904f = "ChartsWidget.kt", m24905l = {56, 81}, m24906m = "provideGlance")
public final class C20782a extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Context f67461a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f67462b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C20785d f67463c;

    /* JADX INFO: renamed from: d */
    public int f67464d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20782a(C20785d c20785d, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f67463c = c20785d;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f67462b = obj;
        this.f67464d |= Integer.MIN_VALUE;
        return this.f67463c.mo10643e(null, null, this);
    }
}
