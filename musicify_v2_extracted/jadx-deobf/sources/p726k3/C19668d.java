package p726k3;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: k3.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.state.GlanceState", m24904f = "GlanceStateDefinition.kt", m24905l = {112, 112}, m24906m = "getValue", m24907v = 1)
public final class C19668d<T> extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f63457a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19670f f63458b;

    /* JADX INFO: renamed from: c */
    public int f63459c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19668d(C19670f c19670f, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f63458b = c19670f;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f63457a = obj;
        this.f63459c |= Integer.MIN_VALUE;
        return this.f63458b.mo26248a(null, null, null, this);
    }
}
