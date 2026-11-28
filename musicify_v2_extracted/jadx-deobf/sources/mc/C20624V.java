package mc;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.jvm.internal.C19964F;

/* JADX INFO: renamed from: mc.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.WidgetHelper", m24904f = "WidgetHelper.kt", m24905l = {819}, m24906m = "requestPlaceholderBitmap-jTug3wk")
public final class C20624V extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19964F f66990a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f66991b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C20618O f66992c;

    /* JADX INFO: renamed from: d */
    public int f66993d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20624V(C20618O c20618o, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f66992c = c20618o;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f66991b = obj;
        this.f66993d |= Integer.MIN_VALUE;
        return this.f66992c.m27188o(null, 0.0f, 0, 0.0f, false, this);
    }
}
