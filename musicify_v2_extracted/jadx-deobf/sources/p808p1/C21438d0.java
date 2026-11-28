package p808p1;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: p1.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor", m24904f = "PlatformTextInputModifierNode.kt", m24905l = {219}, m24906m = "textInputSession", m24907v = 1)
public final class C21438d0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f69583a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C21453i0 f69584b;

    /* JADX INFO: renamed from: c */
    public int f69585c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21438d0(C21453i0 c21453i0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f69584b = c21453i0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f69583a = obj;
        this.f69585c |= Integer.MIN_VALUE;
        return this.f69584b.m28190a(null, null, this);
    }
}
