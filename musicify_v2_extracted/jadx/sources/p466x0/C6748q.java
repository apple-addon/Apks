package p466x0;

import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: x0.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.internal.AnchoredDraggableState", f = "AnchoredDraggable.kt", l = {564}, m = "anchoredDrag")
public final class C6748q extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f82667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C6752v<Object> f82668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f82669c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6748q(C6752v c6752v, c cVar) {
        super(cVar);
        this.f82668b = c6752v;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f82667a = obj;
        this.f82669c |= Integer.MIN_VALUE;
        return this.f82668b.b(null, null, null, this);
    }
}
