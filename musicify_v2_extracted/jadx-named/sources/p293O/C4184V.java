package p293O;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p335Q.C4700b;

/* JADX INFO: renamed from: O.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.DragGestureNode", m24904f = "Draggable.kt", m24905l = {649, 652}, m24906m = "processDragStart", m24907v = 1)
public final class C4184V extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public AbstractC4153F.c f14072a;

    /* JADX INFO: renamed from: b */
    public C4700b f14073b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f14074c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC4180T f14075d;

    /* JADX INFO: renamed from: e */
    public int f14076e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4184V(AbstractC4180T abstractC4180T, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f14075d = abstractC4180T;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f14074c = obj;
        this.f14076e |= Integer.MIN_VALUE;
        return AbstractC4180T.m6340v2(this.f14075d, null, this);
    }
}
