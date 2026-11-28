package p293O;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: O.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.AnchoredDraggableState", m24904f = "AnchoredDraggable.kt", m24905l = {1173}, m24906m = "anchoredDrag", m24907v = 1)
public final class C4230m extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f14263a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4239p<Object> f14264b;

    /* JADX INFO: renamed from: c */
    public int f14265c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4230m(C4239p c4239p, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f14264b = c4239p;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f14263a = obj;
        this.f14265c |= Integer.MIN_VALUE;
        return this.f14264b.m6412a(null, null, null, this);
    }
}
