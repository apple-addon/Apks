package Ba;

/* JADX INFO: renamed from: Ba.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0973p implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1179d;

    public /* synthetic */ C0973p(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4, int r5) {
            r0 = this;
            r0.f1176a = r5
            r0.f1177b = r1
            r0.f1178c = r2
            r0.f1179d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r0 = r2.f1176a
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            switch(r0) {
                case 0: goto L23;
                default: goto Lc;
            }
        Lc:
            r4 = 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            java.lang.Object r0 = r2.f1178c
            Sb.V$a r0 = (Sb.V.a) r0
            java.lang.Object r1 = r2.f1179d
            java.time.LocalDateTime r1 = (java.time.LocalDateTime) r1
            java.lang.Object r2 = r2.f1177b
            O0.i r2 = (O0.i) r2
            Sb.U.b(r2, r0, r1, r3, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L23:
            r4 = 385(0x181, float:5.4E-43)
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            java.lang.Object r0 = r2.f1179d
            z1.X r0 = (p507z1.X) r0
            java.lang.Object r1 = r2.f1177b
            Ba.C r1 = (Ba.C) r1
            java.lang.Object r2 = r2.f1178c
            java.lang.String r2 = (java.lang.String) r2
            r1.n(r2, r0, r3, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
