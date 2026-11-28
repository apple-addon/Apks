package T0;

/* JADX INFO: renamed from: T0.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2345m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T0.C2350s f20720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.ui.platform.a f20721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F.L<T0.J> f20722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F.L<T0.InterfaceC2342j> f20723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f20724e;

    public C2345m(T0.C2350s r1, androidx.compose.ui.platform.a r2) {
            r0 = this;
            r0.<init>()
            r0.f20720a = r1
            r0.f20721b = r2
            F.L r1 = F.Y.a()
            r0.f20722c = r1
            F.L r1 = F.Y.a()
            r0.f20723d = r1
            return
    }

    public final void a() {
            r8 = this;
            boolean r0 = r8.f20724e
            if (r0 != 0) goto L1a
            T0.l r1 = new T0.l
            java.lang.String r6 = "invalidateNodes()V"
            r7 = 0
            r2 = 0
            java.lang.Class<T0.m> r4 = T0.C2345m.class
            java.lang.String r5 = "invalidateNodes"
            r3 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.platform.a r8 = r3.f20721b
            r8.I(r1)
            r8 = 1
            r3.f20724e = r8
        L1a:
            return
    }
}
