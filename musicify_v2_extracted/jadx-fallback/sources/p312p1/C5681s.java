package p312p1;

/* JADX INFO: renamed from: p1.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5681s extends kotlin.jvm.internal.n implements p308oi.l<Nj.G, p312p1.P> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.platform.a f68028a;

    public C5681s(androidx.compose.ui.platform.a r1) {
            r0 = this;
            r0.f68028a = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final p312p1.P invoke(Nj.G r3) {
            r2 = this;
            Nj.G r3 = (Nj.G) r3
            p1.P r0 = new p1.P
            androidx.compose.ui.platform.a r2 = r2.f68028a
            E1.N r1 = r2.getTextInputService()
            r0.<init>(r2, r1, r3)
            return r0
    }
}
