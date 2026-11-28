package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y1 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f78793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f78794c;

    public /* synthetic */ Y1(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f78792a = r2
            r0.f78793b = r1
            r0.f78794c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r10, java.lang.Object r11) {
            r9 = this;
            int r0 = r9.f78792a
            switch(r0) {
                case 0: goto L51;
                default: goto L5;
            }
        L5:
            r6 = r10
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Number r11 = (java.lang.Number) r11
            int r10 = r11.intValue()
            r10 = r10 & 3
            r11 = 2
            if (r10 != r11) goto L1e
            boolean r10 = r6.j()
            if (r10 != 0) goto L1a
            goto L1e
        L1a:
            r6.I()
            goto L4e
        L1e:
            r10 = 2131232246(0x7f0805f6, float:1.8080596E38)
            r11 = 6
            Z0.c r1 = p411u1.c.a(r10, r6, r11)
            z0.E1 r10 = Rb.n.f17009d
            java.lang.Object r10 = r6.y(r10)
            bc.a r10 = (p036bc.a) r10
            long r4 = r10.f35619F
            java.lang.Object r10 = r9.f78794c
            com.apple.android.music.mediaapi.models.MediaEntity r10 = (com.apple.android.music.mediaapi.models.MediaEntity) r10
            java.lang.String r10 = r10.getTitle()
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            java.lang.Object r9 = r9.f78793b
            android.content.Context r9 = (android.content.Context) r9
            r11 = 2132017722(0x7f14023a, float:1.967373E38)
            java.lang.String r2 = r9.getString(r11, r10)
            r3 = 0
            r7 = 8
            r8 = 4
            p446w0.R1.b(r1, r2, r3, r4, r6, r7, r8)
        L4e:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L51:
            z0.n r10 = (p506z0.InterfaceC6988n) r10
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            r0 = r11 & 3
            r1 = 2
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L62
            r0 = r3
            goto L63
        L62:
            r0 = r2
        L63:
            r11 = r11 & r3
            boolean r11 = r10.s(r11, r0)
            if (r11 == 0) goto L78
            java.lang.Object r11 = r9.f78793b
            w0.n6 r11 = (p446w0.n6) r11
            z1.X r11 = r11.f79458j
            java.lang.Object r9 = r9.f78794c
            H0.h r9 = (H0.h) r9
            p446w0.S5.a(r11, r9, r10, r2)
            goto L7b
        L78:
            r10.I()
        L7b:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
