package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N8.d f62164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f62165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f62166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f62167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.Relationship f62168e;

    public S(N8.d r1, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r2, java.lang.String r3, int r4, com.apple.android.music.mediaapi.models.internals.Relationship r5) {
            r0 = this;
            r0.<init>()
            r0.f62164a = r1
            r0.f62165b = r2
            r0.f62166c = r3
            r0.f62167d = r4
            r0.f62168e = r5
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r8, p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r7 = this;
            U.d r8 = (U.InterfaceC2404d) r8
            z0.n r9 = (p506z0.InterfaceC6988n) r9
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            java.lang.String r0 = "$this$item"
            kotlin.jvm.internal.l.g(r8, r0)
            r8 = r10 & 17
            r10 = 16
            if (r8 != r10) goto L20
            boolean r8 = r9.j()
            if (r8 != 0) goto L1c
            goto L20
        L1c:
            r9.I()
            goto L8e
        L20:
            r8 = 1130182291(0x435d3693, float:221.21318)
            r9.P(r8)
            N8.d r8 = r7.f62164a
            if (r8 == 0) goto L78
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r10 = r7.f62165b
            java.util.Collection r10 = (java.util.Collection) r10
            if (r10 == 0) goto L78
            boolean r10 = r10.isEmpty()
            if (r10 == 0) goto L37
            goto L78
        L37:
            r10 = 1130185977(0x435d44f9, float:221.26942)
            r9.P(r10)
            java.lang.String r10 = r7.f62166c
            boolean r0 = r9.O(r10)
            int r1 = r7.f62167d
            boolean r1 = r9.e(r1)
            r0 = r0 | r1
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = r7.f62168e
            boolean r1 = r9.C(r4)
            r0 = r0 | r1
            boolean r8 = r9.C(r8)
            r8 = r8 | r0
            java.lang.Object r0 = r9.A()
            if (r8 != 0) goto L60
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r8) goto L70
        L60:
            k8.Q r1 = new k8.Q
            int r3 = r7.f62167d
            r6 = 0
            java.lang.String r2 = r7.f62166c
            N8.d r5 = r7.f62164a
            r1.<init>(r2, r3, r4, r5, r6)
            r9.t(r1)
            r0 = r1
        L70:
            oi.p r0 = (p308oi.p) r0
            r9.J()
            p506z0.V.g(r10, r0, r9)
        L78:
            r9.J()
            O0.i$a r7 = O0.i.a.f14365a
            z0.E1 r8 = Rb.n.f17008c
            java.lang.Object r8 = r9.y(r8)
            bc.l r8 = (p036bc.l) r8
            float r8 = r8.f35823h
            O0.i r7 = S.C2062f1.f(r7, r8)
            E1.M.c(r7, r9)
        L8e:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
