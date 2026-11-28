package T4;

import Nj.InterfaceC1721r0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.SingleRunner$Holder", f = "SingleRunner.kt", l = {131}, m = "onFinish")
public final class s0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r0.b f21072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC1721r0 f21073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Zj.c f21074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f21075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0.b f21076e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21077f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(r0.b bVar, p150gi.c cVar) {
        super(cVar);
        this.f21076e = bVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f21075d = obj;
        this.f21077f |= Integer.MIN_VALUE;
        return this.f21076e.a(null, this);
    }
}
