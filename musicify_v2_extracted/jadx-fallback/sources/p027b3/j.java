package p027b3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35013b;

    public /* synthetic */ j(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f35012a = r2
            r0.f35013b = r1
            r0.<init>()
            return
    }

    public /* synthetic */ j(p383sc.k r1, int r2) {
            r0 = this;
            r2 = 2
            r0.f35012a = r2
            float r2 = p302oc.b.f67331a
            r0.<init>()
            r0.f35013b = r1
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            java.lang.Object r0 = r1.f35013b
            int r1 = r1.f35012a
            switch(r1) {
                case 0: goto L36;
                case 1: goto L1e;
                default: goto L7;
            }
        L7:
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            r1 = 433(0x1b1, float:6.07E-43)
            int r1 = com.apple.android.music.library3.librarypin.o.m(r1)
            float r3 = p302oc.b.f67331a
            sc.k r0 = (p383sc.k) r0
            p383sc.y.c(r0, r2, r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L1e:
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r1 = r2.intValue()
            java.util.List r3 = (java.util.List) r3
            int r2 = com.apple.android.music.concerts.ConcertHubRoomFragment.f42801e
            java.lang.String r2 = "entities"
            kotlin.jvm.internal.l.g(r3, r2)
            r2 = 0
            com.apple.android.music.concerts.ConcertHubRoomFragment r0 = (com.apple.android.music.concerts.ConcertHubRoomFragment) r0
            r0.onLockupLongClicked(r1, r3, r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L36:
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r1 = r3.intValue()
            r1 = r1 & 3
            r3 = 2
            if (r1 != r3) goto L4e
            boolean r1 = r2.j()
            if (r1 != 0) goto L4a
            goto L4e
        L4a:
            r2.I()
            goto L5d
        L4e:
            b3.q r1 = new b3.q
            r1.<init>()
            r3 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            oi.q r0 = (p308oi.q) r0
            r0.invoke(r1, r2, r3)
        L5d:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
