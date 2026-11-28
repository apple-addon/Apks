package p311p0;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager", f = "TextFieldSelectionManager.kt", l = {822}, m = "updateClipboardEntry$foundation", v = 1)
public final class r0 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p0 f67691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f67692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p0 f67693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f67694d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(p0 p0Var, c cVar) {
        super(cVar);
        this.f67693c = p0Var;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f67692b = obj;
        this.f67694d |= Integer.MIN_VALUE;
        return this.f67693c.s(this);
    }
}
