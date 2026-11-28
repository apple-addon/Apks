package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.Ticket> f61999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.concerts.l f62000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.String, kotlin.Unit> f62001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f62002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ N8.q f62003e;

    public J(java.util.List<com.apple.android.music.mediaapi.models.Ticket> r1, com.apple.android.music.concerts.l r2, p308oi.l<? super java.lang.String, kotlin.Unit> r3, p506z0.InterfaceC7000t0<java.lang.Boolean> r4, N8.q r5) {
            r0 = this;
            r0.<init>()
            r0.f61999a = r1
            r0.f62000b = r2
            r0.f62001c = r3
            r0.f62002d = r4
            r0.f62003e = r5
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.A r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
            r6 = this;
            S.A r7 = (S.A) r7
            r4 = r8
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r9 = (java.lang.Number) r9
            int r8 = r9.intValue()
            java.lang.String r9 = "$this$ModalBottomSheet"
            kotlin.jvm.internal.l.g(r7, r9)
            r7 = r8 & 17
            r8 = 16
            if (r7 != r8) goto L21
            boolean r7 = r4.j()
            if (r7 != 0) goto L1d
            goto L21
        L1d:
            r4.I()
            goto L61
        L21:
            com.apple.android.music.concerts.l r7 = r6.f62000b
            com.apple.android.music.concerts.l$c r7 = (com.apple.android.music.concerts.l.c) r7
            com.apple.android.music.mediaapi.models.DataProvider r1 = r7.f42889j
            r7 = 1129925614(0x43594bee, float:217.2966)
            r4.P(r7)
            oi.l<java.lang.String, kotlin.Unit> r7 = r6.f62001c
            boolean r8 = r4.O(r7)
            z0.t0<java.lang.Boolean> r9 = r6.f62002d
            boolean r0 = r4.O(r9)
            r8 = r8 | r0
            N8.q r0 = r6.f62003e
            boolean r2 = r4.C(r0)
            r8 = r8 | r2
            java.lang.Object r2 = r4.A()
            if (r8 != 0) goto L4b
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r8) goto L54
        L4b:
            k8.I r2 = new k8.I
            r8 = 0
            r2.<init>(r7, r9, r0, r8)
            r4.t(r2)
        L54:
            oi.l r2 = (p308oi.l) r2
            r4.J()
            java.util.List<com.apple.android.music.mediaapi.models.Ticket> r0 = r6.f61999a
            oi.l<java.lang.String, kotlin.Unit> r3 = r6.f62001c
            r5 = 0
            p221k8.j2.a(r0, r1, r2, r3, r4, r5)
        L61:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
