package p251m0;

import kotlin.jvm.internal.E;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", f = "TextFieldSelectionState.kt", l = {676}, m = "detectCursorHandleDragGestures", v = 1)
public final class s extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public E f64795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public E f64796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f64797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f64798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f64799e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(q qVar, c cVar) {
        super(cVar);
        this.f64798d = qVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f64797c = obj;
        this.f64799e |= Integer.MIN_VALUE;
        return q.a(this.f64798d, null, this);
    }
}
