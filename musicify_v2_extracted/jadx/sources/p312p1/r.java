package p312p1;

import androidx.compose.ui.platform.a;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.ui.platform.AndroidComposeView", f = "AndroidComposeView.android.kt", l = {776}, m = "textInputSession", v = 1)
public final class r extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f68023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f68024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f68025c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(a aVar, c cVar) {
        super(cVar);
        this.f68024b = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f68023a = obj;
        this.f68025c |= Integer.MIN_VALUE;
        return this.f68024b.b(null, this);
    }
}
