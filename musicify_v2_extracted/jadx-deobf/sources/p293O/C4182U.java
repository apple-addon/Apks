package p293O;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: O.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.DragGestureNode", m24904f = "Draggable.kt", m24905l = {667}, m24906m = "processDragCancel", m24907v = 1)
public final class C4182U extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f14064a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC4180T f14065b;

    /* JADX INFO: renamed from: c */
    public int f14066c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4182U(AbstractC4180T abstractC4180T, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f14065b = abstractC4180T;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f14064a = obj;
        this.f14066c |= Integer.MIN_VALUE;
        return AbstractC4180T.m6339u2(this.f14065b, this);
    }
}
