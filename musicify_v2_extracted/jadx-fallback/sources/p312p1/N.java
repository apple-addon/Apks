package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N extends kotlin.jvm.internal.n implements p308oi.l<Nj.G, p312p1.F0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p312p1.P0 f67822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p312p1.P f67823b;

    public N(p312p1.P0 r1, p312p1.P r2) {
            r0 = this;
            r0.f67822a = r1
            r0.f67823b = r2
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final p312p1.F0 invoke(Nj.G r4) {
            r3 = this;
            Nj.G r4 = (Nj.G) r4
            p1.F0 r4 = new p1.F0
            com.apple.android.music.collection.mediaapi.fragment.A0 r0 = new com.apple.android.music.collection.mediaapi.fragment.A0
            p1.P r1 = r3.f67823b
            r2 = 1
            r0.<init>(r1, r2)
            p1.P0 r3 = r3.f67822a
            r4.<init>(r3, r0)
            return r4
    }
}
