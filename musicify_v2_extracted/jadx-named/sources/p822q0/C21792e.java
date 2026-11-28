package p822q0;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: q0.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material.AnchoredDraggableState", m24904f = "AnchoredDraggable.kt", m24905l = {523}, m24906m = "anchoredDrag", m24907v = 1)
public final class C21792e extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f70835a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C21807j<Object> f70836b;

    /* JADX INFO: renamed from: c */
    public int f70837c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21792e(C21807j c21807j, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f70836b = c21807j;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f70835a = obj;
        this.f70837c |= Integer.MIN_VALUE;
        return this.f70836b.m28490a(null, null, this);
    }
}
