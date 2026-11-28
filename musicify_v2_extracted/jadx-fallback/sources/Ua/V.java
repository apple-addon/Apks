package Ua;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class V implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f22381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f22382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f22383d;

    public /* synthetic */ V(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4, int r5) {
            r0 = this;
            r0.f22380a = r5
            r0.f22381b = r1
            r0.f22382c = r2
            r0.f22383d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r0 = r2.f22380a
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            switch(r0) {
                case 0: goto L3a;
                case 1: goto L23;
                default: goto Lc;
            }
        Lc:
            r4 = 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            java.lang.Object r0 = r2.f22382c
            com.apple.android.music.mediaapi.models.MusicSummaries r0 = (com.apple.android.music.mediaapi.models.MusicSummaries) r0
            java.lang.Object r1 = r2.f22383d
            oi.l r1 = (p308oi.l) r1
            java.lang.Object r2 = r2.f22381b
            O0.i r2 = (O0.i) r2
            p456wa.C6703v.b(r2, r0, r1, r3, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L23:
            r4 = 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            java.lang.Object r0 = r2.f22381b
            com.apple.android.music.mediaapi.models.Concert r0 = (com.apple.android.music.mediaapi.models.Concert) r0
            java.lang.Object r1 = r2.f22382c
            O0.i r1 = (O0.i) r1
            java.lang.Object r2 = r2.f22383d
            java.lang.String r2 = (java.lang.String) r2
            p242la.B1.b(r0, r1, r2, r3, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L3a:
            r4 = 385(0x181, float:5.4E-43)
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            java.lang.Object r0 = r2.f22383d
            H0.h r0 = (H0.h) r0
            java.lang.Object r1 = r2.f22381b
            oi.a r1 = (p308oi.a) r1
            java.lang.Object r2 = r2.f22382c
            oi.a r2 = (p308oi.a) r2
            Ua.X.b(r1, r2, r0, r3, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
