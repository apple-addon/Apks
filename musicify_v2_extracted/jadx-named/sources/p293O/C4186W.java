package p293O;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: O.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.DragGestureNode", m24904f = "Draggable.kt", m24905l = {659}, m24906m = "processDragStop", m24907v = 1)
public final class C4186W extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public AbstractC4153F.d f14083a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f14084b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC4180T f14085c;

    /* JADX INFO: renamed from: d */
    public int f14086d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4186W(AbstractC4180T abstractC4180T, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f14085c = abstractC4180T;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f14084b = obj;
        this.f14086d |= Integer.MIN_VALUE;
        return AbstractC4180T.m6341w2(this.f14085c, null, this);
    }
}
