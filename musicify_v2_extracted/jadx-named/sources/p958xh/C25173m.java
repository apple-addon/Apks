package p958xh;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: xh.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableState", m24904f = "AnchoredDraggable.kt", m24905l = {573}, m24906m = "anchoredDrag")
public final class C25173m extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C25175o f85911a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f85912b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C25175o<Object> f85913c;

    /* JADX INFO: renamed from: d */
    public int f85914d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25173m(C25175o c25175o, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f85913c = c25175o;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f85912b = obj;
        this.f85914d |= Integer.MIN_VALUE;
        return this.f85913c.m31298b(null, null, null, this);
    }
}
