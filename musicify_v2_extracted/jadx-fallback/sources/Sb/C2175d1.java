package Sb;

/* JADX INFO: renamed from: Sb.d1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2175d1 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f20105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f20106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f20107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20109f;

    public /* synthetic */ C2175d1(O0.i r1, java.lang.Object r2, java.lang.Object r3, p308oi.a r4, int r5, int r6) {
            r0 = this;
            r0.f20104a = r6
            r0.f20105b = r1
            r0.f20108e = r2
            r0.f20109f = r3
            r0.f20106c = r4
            r0.f20107d = r5
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
            r7 = this;
            int r0 = r7.f20104a
            switch(r0) {
                case 0: goto L29;
                default: goto L5;
            }
        L5:
            r5 = r8
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r9 = (java.lang.Integer) r9
            r9.getClass()
            int r8 = r7.f20107d
            r8 = r8 | 1
            int r6 = com.apple.android.music.library3.librarypin.o.m(r8)
            java.lang.Object r8 = r7.f20108e
            r2 = r8
            mh.w r2 = (p268mh.C5525w) r2
            java.lang.Object r8 = r7.f20109f
            r3 = r8
            s7.b r3 = (p378s7.C6283b) r3
            oi.a r4 = r7.f20106c
            O0.i r1 = r7.f20105b
            p378s7.u.d(r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L29:
            r4 = r8
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r9 = (java.lang.Integer) r9
            r9.getClass()
            int r8 = r7.f20107d
            r8 = r8 | 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r8)
            java.lang.Object r8 = r7.f20109f
            r2 = r8
            java.lang.String r2 = (java.lang.String) r2
            oi.a r3 = r7.f20106c
            O0.i r0 = r7.f20105b
            java.lang.Object r7 = r7.f20108e
            r1 = r7
            java.lang.String r1 = (java.lang.String) r1
            Sb.C2189f1.a(r0, r1, r2, r3, r4, r5)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
