package Sb;

/* JADX INFO: renamed from: Sb.r4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2275r4 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20443d;

    public /* synthetic */ C2275r4(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f20440a = r4
            r0.f20441b = r1
            r0.f20442c = r2
            r0.f20443d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r18 = this;
            r0 = r18
            java.lang.Object r1 = r0.f20443d
            java.lang.Object r2 = r0.f20441b
            java.lang.Object r3 = r0.f20442c
            int r0 = r0.f20440a
            switch(r0) {
                case 0: goto L35;
                default: goto Ld;
            }
        Ld:
            int r0 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            com.apple.android.music.mediaapi.models.Album r3 = (com.apple.android.music.mediaapi.models.Album) r3
            int r7 = r3.getContentType()
            java.lang.String r8 = r3.getKind()
            java.lang.String r9 = r3.getTitle()
            r4 = r2
            java.lang.String r4 = (java.lang.String) r4
            r15 = 0
            r16 = 0
            r5 = 0
            java.lang.String r6 = "EditorialHero"
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = r1
            N8.d r14 = (N8.d) r14
            r17 = 7104(0x1bc0, float:9.955E-42)
            Rb.I.c(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L35:
            Sb.s4 r0 = new Sb.s4
            O.p r1 = (O.C1768p) r1
            r4 = 0
            r0.<init>(r1, r4)
            r1 = 3
            Nj.G r2 = (Nj.G) r2
            Nj.C1699g.c(r2, r4, r4, r0, r1)
            Sb.m4 r3 = (Sb.C2241m4) r3
            oi.a<kotlin.Unit> r0 = r3.f20317b
            if (r0 == 0) goto L4c
            r0.invoke()
        L4c:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
