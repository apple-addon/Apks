package p242la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class A1 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f63465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f63466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f63467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f63468e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f63469f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f63470g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p308oi.l f63471h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p020ai.InterfaceC2826f f63472j;

    public /* synthetic */ A1(com.apple.android.music.mediaapi.models.MediaEntity r2, O0.i r3, p268mh.C5525w r4, java.lang.String r5, Rb.A r6, R4.i r7, G5.f r8, int r9) {
            r1 = this;
            r0 = 0
            r1.f63464a = r0
            r1.<init>()
            r1.f63467d = r2
            r1.f63468e = r3
            r1.f63469f = r4
            r1.f63465b = r5
            r1.f63470g = r6
            r1.f63471h = r7
            r1.f63472j = r8
            r1.f63466c = r9
            return
    }

    public /* synthetic */ A1(java.lang.String r1, java.util.List r2, java.util.List r3, int r4, java.util.List r5, java.util.List r6, p308oi.l r7, p308oi.l r8, int r9) {
            r0 = this;
            r9 = 1
            r0.f63464a = r9
            r0.<init>()
            r0.f63465b = r1
            r0.f63467d = r2
            r0.f63468e = r3
            r0.f63466c = r4
            r0.f63469f = r5
            r0.f63470g = r6
            r0.f63471h = r7
            r0.f63472j = r8
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r12, java.lang.Object r13) {
            r11 = this;
            int r0 = r11.f63464a
            switch(r0) {
                case 0: goto L37;
                default: goto L5;
            }
        L5:
            r9 = r12
            z0.n r9 = (p506z0.InterfaceC6988n) r9
            java.lang.Integer r13 = (java.lang.Integer) r13
            r13.getClass()
            r12 = 1
            int r10 = com.apple.android.music.library3.librarypin.o.m(r12)
            java.lang.Object r12 = r11.f63469f
            r5 = r12
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r12 = r11.f63470g
            r6 = r12
            java.util.List r6 = (java.util.List) r6
            oi.l r7 = r11.f63471h
            ai.f r12 = r11.f63472j
            r8 = r12
            oi.l r8 = (p308oi.l) r8
            java.lang.String r1 = r11.f63465b
            java.lang.Object r12 = r11.f63467d
            r2 = r12
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r12 = r11.f63468e
            r3 = r12
            java.util.List r3 = (java.util.List) r3
            int r4 = r11.f63466c
            p456wa.C6703v.d(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L37:
            r7 = r12
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Integer r13 = (java.lang.Integer) r13
            r13.getClass()
            int r12 = r11.f63466c
            r12 = r12 | 1
            int r8 = com.apple.android.music.library3.librarypin.o.m(r12)
            java.lang.Object r12 = r11.f63467d
            r0 = r12
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            java.lang.Object r12 = r11.f63469f
            r2 = r12
            mh.w r2 = (p268mh.C5525w) r2
            java.lang.Object r12 = r11.f63470g
            r4 = r12
            Rb.A r4 = (Rb.A) r4
            oi.l r12 = r11.f63471h
            r5 = r12
            R4.i r5 = (R4.i) r5
            ai.f r12 = r11.f63472j
            r6 = r12
            G5.f r6 = (G5.f) r6
            java.lang.Object r12 = r11.f63468e
            r1 = r12
            O0.i r1 = (O0.i) r1
            java.lang.String r3 = r11.f63465b
            p242la.B1.c(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
