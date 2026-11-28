package T4;

import Nj.InterfaceC1721r0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.SingleRunner$Holder", f = "SingleRunner.kt", l = {131, 102}, m = "tryEnqueue")
public final class t0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r0.b f21084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC1721r0 f21085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Zj.a f21086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21087d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f21088e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r0.b f21089f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f21090g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(r0.b bVar, p150gi.c cVar) {
        super(cVar);
        this.f21089f = bVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f21088e = obj;
        this.f21090g |= Integer.MIN_VALUE;
        return this.f21089f.b(0, null, this);
    }
}
