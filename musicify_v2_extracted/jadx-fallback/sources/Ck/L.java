package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "sh.calvin.reorderable.ReorderableLazyCollectionState", f = "ReorderableLazyCollection.kt", l = {508, 576}, m = "moveDraggingItemToEnd")
public final class L extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ck.K f2242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ck.u0.a f2243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f2244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ck.K<java.lang.Object> f2245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2246e;

    public L(Ck.K r1, p150gi.c r2) {
            r0 = this;
            r0.f2245d = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f2244c = r2
            int r2 = r1.f2246e
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f2246e = r2
            Ck.K<java.lang.Object> r2 = r1.f2245d
            r0 = 0
            java.lang.Object r1 = Ck.K.a(r2, r0, r1)
            return r1
    }
}
