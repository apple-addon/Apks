package p482xh;

import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: xh.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@e(c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableState", f = "AnchoredDraggable.kt", l = {527}, m = "anchoredDrag")
public final class C6866k extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C6870o f84041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f84042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C6870o<Object> f84043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f84044d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6866k(C6870o c6870o, c cVar) {
        super(cVar);
        this.f84043c = c6870o;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f84042b = obj;
        this.f84044d |= Integer.MIN_VALUE;
        return this.f84043c.a(null, null, this);
    }
}
