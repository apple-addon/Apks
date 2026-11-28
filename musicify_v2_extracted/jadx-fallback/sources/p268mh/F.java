package p268mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements p268mh.InterfaceC5504a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p268mh.C5514k f65481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public V0.b0 f65482b;

    public F(p268mh.C5514k r2) {
            r1 = this;
            java.lang.String r0 = "node"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f65481a = r2
            return
    }

    @Override // p268mh.InterfaceC5504a
    public final void a(X0.c r12) {
            r11 = this;
            com.apple.android.music.library3.O r0 = new com.apple.android.music.library3.O
            r0.<init>(r11)
            mh.k r2 = r11.f65481a
            float r3 = p268mh.C5516m.a(r2)
            boolean r9 = p268mh.C5516m.i(r2)
            z0.E1 r11 = p312p1.C5675o0.f67965g
            java.lang.Object r11 = p291o1.C5567i.a(r2, r11)
            V0.I r11 = (V0.I) r11
            long r4 = r2.f65574a0
            long r6 = r2.f65575b0
            r1 = r12
            Y0.e r12 = p268mh.C5507d.a(r1, r2, r3, r4, r6)
            if (r12 == 0) goto L43
            r12.i(r9)
            long r4 = r2.f65575b0
            r6 = -9223372034707292160(0x8000000080000000, double:-1.0609978955E-314)
            long r5 = r4 ^ r6
            long r7 = r1.c()
            long r7 = U0.f.f(r7, r3)
            Aa.i r10 = new Aa.i
            r2 = 5
            r10.<init>(r0, r2, r12)
            r4 = r1
            p268mh.C5507d.b(r4, r5, r7, r9, r10)
            r11.a(r12)
        L43:
            return
    }

    @Override // p268mh.InterfaceC5504a
    public final void b() {
            r0 = this;
            return
    }
}
