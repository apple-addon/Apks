package Z2;

/* JADX INFO: renamed from: Z2.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2746c implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f27733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f27734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f27735d;

    public /* synthetic */ C2746c(int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f27732a = r2
            r0.f27734c = r3
            r0.f27735d = r4
            r0.f27733b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
            r7 = this;
            int r0 = r7.f27732a
            switch(r0) {
                case 0: goto L49;
                case 1: goto L2c;
                default: goto L5;
            }
        L5:
            r6 = r8
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            r4 = r9
            java.util.List r4 = (java.util.List) r4
            java.lang.String r8 = "list"
            kotlin.jvm.internal.l.g(r4, r8)
            java.lang.Object r8 = r7.f27734c
            la.d r8 = (p242la.C5328d) r8
            la.b0 r1 = r8.f63899h
            int r8 = r7.f27733b
            java.lang.Integer r5 = java.lang.Integer.valueOf(r8)
            java.lang.String r2 = "TOP_SONGS"
            java.lang.Object r7 = r7.f27735d
            r3 = r7
            java.lang.String r3 = (java.lang.String) r3
            r1.k(r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L2c:
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            java.lang.Integer r9 = (java.lang.Integer) r9
            r9.intValue()
            int r9 = r7.f27733b
            r9 = r9 | 1
            int r9 = com.apple.android.music.library3.librarypin.o.m(r9)
            java.lang.Object r0 = r7.f27734c
            z1.c r0 = (p507z1.C7015c) r0
            java.lang.Object r7 = r7.f27735d
            java.util.List r7 = (java.util.List) r7
            p024b0.C3007h.a(r0, r7, r8, r9)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L49:
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            java.lang.Integer r9 = (java.lang.Integer) r9
            r9.getClass()
            int r9 = r7.f27733b
            r9 = r9 | 1
            int r9 = com.apple.android.music.library3.librarypin.o.m(r9)
            java.lang.Object r0 = r7.f27734c
            android.widget.RemoteViews r0 = (android.widget.RemoteViews) r0
            java.lang.Object r7 = r7.f27735d
            X2.s r7 = (X2.s) r7
            Z2.C2752f.b(r0, r7, r8, r9)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
