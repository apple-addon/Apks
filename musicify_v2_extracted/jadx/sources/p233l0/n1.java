package p233l0;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.input.internal.TransformedTextFieldState", f = "TransformedTextFieldState.kt", l = {755}, m = "collectImeNotifications", v = 1)
public final class n1 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k0.e.a f63342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f63343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m1 f63344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f63345d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(m1 m1Var, c cVar) {
        super(cVar);
        this.f63344c = m1Var;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f63343b = obj;
        this.f63345d |= Integer.MIN_VALUE;
        return this.f63344c.b(null, this);
    }
}
