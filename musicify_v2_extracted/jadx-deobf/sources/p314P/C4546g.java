package p314P;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: P.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", m24904f = "SnapFlingBehavior.kt", m24905l = {100}, m24906m = "performFling", m24907v = 1)
public final class C4546g extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f15403a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4548i f15404b;

    /* JADX INFO: renamed from: c */
    public int f15405c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4546g(C4548i c4548i, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f15404b = c4548i;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f15403a = obj;
        this.f15405c |= Integer.MIN_VALUE;
        return this.f15404b.mo6420b(null, 0.0f, null, this);
    }
}
