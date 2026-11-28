package p683i1;

import gi.AbstractC18773a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: i1.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine", m24904f = "SuspendingPointerInputFilter.kt", m24905l = {860}, m24906m = "withTimeoutOrNull", m24907v = 1)
public final class C19056S<T> extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f61015a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19057T.a<Object> f61016b;

    /* JADX INFO: renamed from: c */
    public int f61017c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19056S(C19057T.a aVar, AbstractC18773a abstractC18773a) {
        super(abstractC18773a);
        this.f61016b = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f61015a = obj;
        this.f61017c |= Integer.MIN_VALUE;
        return this.f61016b.mo25270J(0L, null, this);
    }
}
