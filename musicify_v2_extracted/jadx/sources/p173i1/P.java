package p173i1;

import Nj.J0;
import p150gi.a;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine", f = "SuspendingPointerInputFilter.kt", l = {890}, m = "withTimeout", v = 1)
public final class P<T> extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public J0 f59446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f59447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T.a<Object> f59448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f59449d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(T.a aVar, a aVar2) {
        super(aVar2);
        this.f59448c = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f59447b = obj;
        this.f59449d |= Integer.MIN_VALUE;
        return this.f59448c.c1(0L, null, this);
    }
}
