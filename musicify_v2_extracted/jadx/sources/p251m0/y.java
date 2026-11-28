package p251m0;

import M.a;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", f = "TextFieldSelectionState.kt", l = {1544, 1546, 1546}, m = "paste", v = 1)
public final class y extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f64812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f64813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f64814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f64815d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(q qVar, c cVar) {
        super(cVar);
        this.f64814c = qVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f64813b = obj;
        this.f64815d |= Integer.MIN_VALUE;
        return this.f64814c.s(this);
    }
}
