package p057cb;

/* JADX INFO: renamed from: cb.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C3179o0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f37099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f37100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f37101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f37102e;

    public /* synthetic */ C3179o0(int r1, O0.i.a r2, java.lang.String r3, java.lang.String r4, java.util.List r5) {
            r0 = this;
            r1 = 1
            r0.f37098a = r1
            r0.<init>()
            r0.f37099b = r3
            r0.f37101d = r5
            r0.f37102e = r2
            r0.f37100c = r4
            return
    }

    public /* synthetic */ C3179o0(java.lang.String r1, java.lang.String r2, p308oi.a r3, p308oi.a r4, int r5) {
            r0 = this;
            r5 = 0
            r0.f37098a = r5
            r0.<init>()
            r0.f37099b = r1
            r0.f37100c = r2
            r0.f37101d = r3
            r0.f37102e = r4
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
            r7 = this;
            int r0 = r7.f37098a
            switch(r0) {
                case 0: goto L26;
                default: goto L5;
            }
        L5:
            r6 = r8
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Integer r9 = (java.lang.Integer) r9
            r9.getClass()
            r8 = 1
            int r1 = com.apple.android.music.library3.librarypin.o.m(r8)
            java.lang.String r3 = r7.f37099b
            java.lang.Object r8 = r7.f37102e
            r2 = r8
            O0.i$a r2 = (O0.i.a) r2
            java.lang.String r4 = r7.f37100c
            java.lang.Object r7 = r7.f37101d
            r5 = r7
            java.util.List r5 = (java.util.List) r5
            p383sc.p.a(r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L26:
            r4 = r8
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r9 = (java.lang.Integer) r9
            r9.getClass()
            r8 = 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r8)
            java.lang.Object r8 = r7.f37101d
            r2 = r8
            oi.a r2 = (p308oi.a) r2
            java.lang.Object r8 = r7.f37102e
            r3 = r8
            oi.a r3 = (p308oi.a) r3
            java.lang.String r0 = r7.f37099b
            java.lang.String r1 = r7.f37100c
            p057cb.C3181p0.b(r0, r1, r2, r3, r4, r5)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
