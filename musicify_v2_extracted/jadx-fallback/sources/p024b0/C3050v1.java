package p024b0;

/* JADX INFO: renamed from: b0.v1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3050v1 implements p308oi.l<p133g1.b, java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T0.InterfaceC2347o f34708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p024b0.U0 f34709b;

    public C3050v1(T0.InterfaceC2347o r1, p024b0.U0 r2) {
            r0 = this;
            r0.<init>()
            r0.f34708a = r1
            r0.f34709b = r2
            return
    }

    @Override // p308oi.l
    public final java.lang.Boolean invoke(p133g1.b r4) {
            r3 = this;
            g1.b r4 = (p133g1.b) r4
            android.view.KeyEvent r4 = r4.f58485a
            android.view.InputDevice r0 = r4.getDevice()
            r1 = 0
            if (r0 != 0) goto Ld
            goto L83
        Ld:
            r2 = 513(0x201, float:7.19E-43)
            boolean r2 = r0.supportsSource(r2)
            if (r2 != 0) goto L17
            goto L83
        L17:
            boolean r0 = r0.isVirtual()
            if (r0 == 0) goto L27
            int r0 = r4.getSource()
            r2 = 33554433(0x2000001, float:9.403956E-38)
            if (r0 == r2) goto L27
            goto L83
        L27:
            int r0 = p133g1.c.j(r4)
            r2 = 2
            if (r0 != r2) goto L83
            int r0 = r4.getSource()
            r2 = 257(0x101, float:3.6E-43)
            if (r0 != r2) goto L37
            goto L83
        L37:
            r0 = 19
            boolean r0 = com.apple.android.music.library3.librarypin.o.d(r0, r4)
            T0.o r2 = r3.f34708a
            if (r0 == 0) goto L47
            r3 = 5
            boolean r1 = r2.d(r3)
            goto L83
        L47:
            r0 = 20
            boolean r0 = com.apple.android.music.library3.librarypin.o.d(r0, r4)
            if (r0 == 0) goto L55
            r3 = 6
            boolean r1 = r2.d(r3)
            goto L83
        L55:
            r0 = 21
            boolean r0 = com.apple.android.music.library3.librarypin.o.d(r0, r4)
            if (r0 == 0) goto L63
            r3 = 3
            boolean r1 = r2.d(r3)
            goto L83
        L63:
            r0 = 22
            boolean r0 = com.apple.android.music.library3.librarypin.o.d(r0, r4)
            if (r0 == 0) goto L71
            r3 = 4
            boolean r1 = r2.d(r3)
            goto L83
        L71:
            r0 = 23
            boolean r4 = com.apple.android.music.library3.librarypin.o.d(r0, r4)
            if (r4 == 0) goto L83
            b0.U0 r3 = r3.f34709b
            p1.a1 r3 = r3.f34392c
            if (r3 == 0) goto L82
            r3.a()
        L82:
            r1 = 1
        L83:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r1)
            return r3
    }
}
