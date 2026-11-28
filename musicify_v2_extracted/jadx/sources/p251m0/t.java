package p251m0;

import kotlin.jvm.internal.E;
import p024b0.F0;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", f = "TextFieldSelectionState.kt", l = {1137}, m = "detectSelectionHandleDragGestures", v = 1)
public final class t extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public E f64800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public E f64801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public F0 f64802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f64803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f64804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f64805f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(q qVar, c cVar) {
        super(cVar);
        this.f64804e = qVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f64803d = obj;
        this.f64805f |= Integer.MIN_VALUE;
        return q.b(this.f64804e, null, false, this);
    }
}
