package p212K;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: K.u0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.HoverableNode", m24904f = "Hoverable.kt", m24905l = {114}, m24906m = "emitExit", m24907v = 1)
public final class C3053u0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f9918a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3056v0 f9919b;

    /* JADX INFO: renamed from: c */
    public int f9920c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3053u0(C3056v0 c3056v0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f9919b = c3056v0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f9918a = obj;
        this.f9920c |= Integer.MIN_VALUE;
        return C3056v0.m4883s2(this.f9919b, this);
    }
}
