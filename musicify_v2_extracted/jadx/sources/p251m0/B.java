package p251m0;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", f = "TextFieldSelectionState.kt", l = {537}, m = "startToolbarAndHandlesVisibilityObserver", v = 1)
public final class B extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f64635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f64636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f64637c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(q qVar, c cVar) {
        super(cVar);
        this.f64636b = qVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f64635a = obj;
        this.f64637c |= Integer.MIN_VALUE;
        return this.f64636b.x(this);
    }
}
