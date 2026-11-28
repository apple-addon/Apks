package p941x0;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: x0.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.internal.AnchoredDraggableState", m24904f = "AnchoredDraggable.kt", m24905l = {564}, m24906m = "anchoredDrag")
public final class C24831q extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f84513a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24841v<Object> f84514b;

    /* JADX INFO: renamed from: c */
    public int f84515c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24831q(C24841v c24841v, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f84514b = c24841v;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f84513a = obj;
        this.f84515c |= Integer.MIN_VALUE;
        return this.f84514b.m30888b(null, null, null, this);
    }
}
