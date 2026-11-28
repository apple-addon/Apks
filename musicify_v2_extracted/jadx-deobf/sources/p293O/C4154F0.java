package p293O;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: O.F0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.PressGestureScopeImpl", m24904f = "TapGestureDetector.kt", m24905l = {527}, m24906m = "reset", m24907v = 1)
public final class C4154F0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f13920a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4158H0 f13921b;

    /* JADX INFO: renamed from: c */
    public int f13922c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4154F0(C4158H0 c4158h0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f13921b = c4158h0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f13920a = obj;
        this.f13922c |= Integer.MIN_VALUE;
        return this.f13921b.m6321f(this);
    }
}
