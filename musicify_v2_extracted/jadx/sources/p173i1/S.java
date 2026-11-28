package p173i1;

import p150gi.a;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine", f = "SuspendingPointerInputFilter.kt", l = {860}, m = "withTimeoutOrNull", v = 1)
public final class S<T> extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f59453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ T.a<Object> f59454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59455c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(T.a aVar, a aVar2) {
        super(aVar2);
        this.f59454b = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f59453a = obj;
        this.f59455c |= Integer.MIN_VALUE;
        return this.f59454b.J(0L, null, this);
    }
}
