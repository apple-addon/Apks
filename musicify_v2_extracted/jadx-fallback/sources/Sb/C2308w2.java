package Sb;

/* JADX INFO: renamed from: Sb.w2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2308w2 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l f20530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.io.Serializable f20532d;

    public /* synthetic */ C2308w2(java.util.List r1, java.io.Serializable r2, p308oi.l r3, int r4) {
            r0 = this;
            r4 = 0
            r0.f20529a = r4
            r0.<init>()
            r0.f20531c = r1
            r0.f20532d = r2
            r0.f20530b = r3
            return
    }

    public /* synthetic */ C2308w2(p308oi.l r1, p200j8.C r2, com.apple.android.music.concerts.ConcertHubLocationPickerFragment.c r3, int r4) {
            r0 = this;
            r4 = 1
            r0.f20529a = r4
            r0.<init>()
            r0.f20530b = r1
            r0.f20531c = r2
            r0.f20532d = r3
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r0 = r2.f20529a
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            switch(r0) {
                case 0: goto L21;
                default: goto Lc;
            }
        Lc:
            r4 = 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            java.io.Serializable r0 = r2.f20532d
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$c r0 = (com.apple.android.music.concerts.ConcertHubLocationPickerFragment.c) r0
            oi.l r1 = r2.f20530b
            java.lang.Object r2 = r2.f20531c
            j8.C r2 = (p200j8.C) r2
            p221k8.C5196i1.c(r1, r2, r0, r3, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L21:
            r4 = 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            java.io.Serializable r0 = r2.f20532d
            oi.l r1 = r2.f20530b
            java.lang.Object r2 = r2.f20531c
            java.util.List r2 = (java.util.List) r2
            Sb.C2315x2.a(r2, r0, r1, r3, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
