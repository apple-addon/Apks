package p212K;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p335Q.C4705g;

/* JADX INFO: renamed from: K.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.HoverableNode", m24904f = "Hoverable.kt", m24905l = {106}, m24906m = "emitEnter", m24907v = 1)
public final class C3050t0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C4705g f9912a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f9913b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3056v0 f9914c;

    /* JADX INFO: renamed from: d */
    public int f9915d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3050t0(C3056v0 c3056v0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f9914c = c3056v0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f9913b = obj;
        this.f9915d |= Integer.MIN_VALUE;
        return C3056v0.m4882r2(this.f9914c, this);
    }
}
