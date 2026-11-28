package H0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0.c.a f5912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.c f5913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.D f5914c;

    public /* synthetic */ b(H0.c.a r1, H0.c r2, kotlin.jvm.internal.D r3) {
            r0 = this;
            r0.<init>()
            r0.f5912a = r1
            r0.f5913b = r2
            r0.f5914c = r3
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            H0.c$a r0 = r3.f5912a
            r0.a()
            H0.c r0 = r3.f5913b
            H0.a r0 = r0.f5917c
            kotlin.jvm.internal.D r3 = r3.f5914c
            int r3 = r3.f62967a
        Ld:
            int r1 = r0.get()
            int r2 = r1 >>> 27
            r2 = r2 & 15
            if (r2 != r3) goto L1a
            int r2 = r1 + (-1)
            goto L1b
        L1a:
            r2 = r1
        L1b:
            boolean r1 = r0.compareAndSet(r1, r2)
            if (r1 == 0) goto Ld
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
