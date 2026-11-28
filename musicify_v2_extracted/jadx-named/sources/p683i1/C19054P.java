package p683i1;

import gi.AbstractC18773a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p292Nj.C4059J0;

/* JADX INFO: renamed from: i1.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine", m24904f = "SuspendingPointerInputFilter.kt", m24905l = {890}, m24906m = "withTimeout", m24907v = 1)
public final class C19054P<T> extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C4059J0 f61008a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f61009b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19057T.a<Object> f61010c;

    /* JADX INFO: renamed from: d */
    public int f61011d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19054P(C19057T.a aVar, AbstractC18773a abstractC18773a) {
        super(abstractC18773a);
        this.f61010c = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f61009b = obj;
        this.f61011d |= Integer.MIN_VALUE;
        return this.f61010c.mo25273c1(0L, null, this);
    }
}
