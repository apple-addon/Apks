package p251m0;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", f = "TextFieldSelectionState.kt", l = {1577, 1577}, m = "pasteAsPlainText", v = 1)
public final class z extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f64816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f64817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f64818c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(q qVar, c cVar) {
        super(cVar);
        this.f64817b = qVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f64816a = obj;
        this.f64818c |= Integer.MIN_VALUE;
        return this.f64817b.t(this);
    }
}
