package p941x0;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: x0.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.internal.AnchoredDraggableState", m24904f = "AnchoredDraggable.kt", m24905l = {517}, m24906m = "anchoredDrag")
public final class C24827o extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f84499a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24841v<Object> f84500b;

    /* JADX INFO: renamed from: c */
    public int f84501c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24827o(C24841v c24841v, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f84500b = c24841v;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f84499a = obj;
        this.f84501c |= Integer.MIN_VALUE;
        return this.f84500b.m30887a(null, null, this);
    }
}
