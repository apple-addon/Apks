package p057cb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class H implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f36712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f36713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f36714d;

    public /* synthetic */ H(p242la.C5328d r2, int r3, com.apple.android.music.mediaapi.models.internals.Relationship r4) {
            r1 = this;
            r0 = 1
            r1.f36711a = r0
            r1.<init>()
            r1.f36713c = r2
            r1.f36712b = r3
            r1.f36714d = r4
            return
    }

    public /* synthetic */ H(p308oi.a r2, O0.i r3, int r4) {
            r1 = this;
            r0 = 0
            r1.f36711a = r0
            r1.<init>()
            r1.f36713c = r2
            r1.f36714d = r3
            r1.f36712b = r4
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            int r0 = r3.f36711a
            switch(r0) {
                case 0: goto L2c;
                default: goto L5;
            }
        L5:
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r0 = r4.intValue()
            java.util.List r5 = (java.util.List) r5
            java.lang.String r1 = "list"
            kotlin.jvm.internal.l.g(r5, r1)
            java.lang.Object r1 = r3.f36713c
            la.d r1 = (p242la.C5328d) r1
            la.c0 r1 = r1.f63900i
            int r2 = r3.f36712b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r5 = r5.get(r0)
            java.lang.Object r3 = r3.f36714d
            com.apple.android.music.mediaapi.models.internals.Relationship r3 = (com.apple.android.music.mediaapi.models.internals.Relationship) r3
            r1.invoke(r2, r3, r5, r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L2c:
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.getClass()
            int r5 = r3.f36712b
            r5 = r5 | 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r5)
            java.lang.Object r0 = r3.f36713c
            oi.a r0 = (p308oi.a) r0
            java.lang.Object r3 = r3.f36714d
            O0.i r3 = (O0.i) r3
            p057cb.L.d(r5, r3, r0, r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
