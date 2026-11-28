package p482xh;

import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: xh.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@e(c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableState", f = "AnchoredDraggable.kt", l = {573}, m = "anchoredDrag")
public final class C6868m extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C6870o f84053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f84054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C6870o<Object> f84055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f84056d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6868m(C6870o c6870o, c cVar) {
        super(cVar);
        this.f84055c = c6870o;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f84054b = obj;
        this.f84056d |= Integer.MIN_VALUE;
        return this.f84055c.b(null, null, null, this);
    }
}
