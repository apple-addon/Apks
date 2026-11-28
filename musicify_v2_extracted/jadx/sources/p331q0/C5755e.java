package p331q0;

import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: q0.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material.AnchoredDraggableState", f = "AnchoredDraggable.kt", l = {523}, m = "anchoredDrag", v = 1)
public final class C5755e extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f69137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C5765j<Object> f69138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f69139c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5755e(C5765j c5765j, c cVar) {
        super(cVar);
        this.f69138b = c5765j;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f69137a = obj;
        this.f69139c |= Integer.MIN_VALUE;
        return this.f69138b.a(null, null, this);
    }
}
