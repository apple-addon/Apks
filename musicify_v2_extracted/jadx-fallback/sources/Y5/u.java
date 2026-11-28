package Y5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u extends kotlin.jvm.internal.n implements p308oi.l<Y5.b.AbstractC0289b, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Y5.b.AbstractC0289b.C0290b, kotlin.Unit> f26783a;

    public u(p308oi.l r1) {
            r0 = this;
            r0.f26783a = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(Y5.b.AbstractC0289b r2) {
            r1 = this;
            Y5.b$b r2 = (Y5.b.AbstractC0289b) r2
            boolean r0 = r2 instanceof Y5.b.AbstractC0289b.c
            if (r0 == 0) goto L7
            goto L1a
        L7:
            boolean r0 = r2 instanceof Y5.b.AbstractC0289b.d
            if (r0 == 0) goto Lc
            goto L1a
        Lc:
            boolean r0 = r2 instanceof Y5.b.AbstractC0289b.C0290b
            if (r0 == 0) goto L18
            oi.l<Y5.b$b$b, kotlin.Unit> r1 = r1.f26783a
            if (r1 == 0) goto L1a
            r1.invoke(r2)
            goto L1a
        L18:
            boolean r1 = r2 instanceof Y5.b.AbstractC0289b.a
        L1a:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
