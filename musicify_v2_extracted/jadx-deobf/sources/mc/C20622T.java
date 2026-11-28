package mc;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.jvm.internal.C19964F;

/* JADX INFO: renamed from: mc.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.WidgetHelper", m24904f = "WidgetHelper.kt", m24905l = {797}, m24906m = "requestBitmap-jTug3wk")
public final class C20622T extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19964F f66985a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f66986b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C20618O f66987c;

    /* JADX INFO: renamed from: d */
    public int f66988d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20622T(C20618O c20618o, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f66987c = c20618o;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f66986b = obj;
        this.f66988d |= Integer.MIN_VALUE;
        return this.f66987c.m27187m(null, 0.0f, null, 0.0f, false, this);
    }
}
