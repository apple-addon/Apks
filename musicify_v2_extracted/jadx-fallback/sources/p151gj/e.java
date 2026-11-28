package p151gj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements vj.d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f58870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ei.InterfaceC1068a f58871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ei.InterfaceC1068a f58872c;

    public e(Ei.InterfaceC1068a r1, Ei.InterfaceC1068a r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f58870a = r3
            r0.f58871b = r1
            r0.f58872c = r2
            return
    }

    @Override // vj.d.a
    public final boolean a(p426uj.Y r6, p426uj.Y r7) {
            r5 = this;
            java.lang.String r0 = "c1"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "c2"
            kotlin.jvm.internal.l.g(r7, r0)
            boolean r0 = r6.equals(r7)
            if (r0 == 0) goto L12
            r5 = 1
            return r5
        L12:
            Ei.h r6 = r6.d()
            Ei.h r7 = r7.d()
            boolean r0 = r6 instanceof Ei.g0
            if (r0 == 0) goto L3a
            boolean r0 = r7 instanceof Ei.g0
            if (r0 != 0) goto L23
            goto L3a
        L23:
            gj.f r0 = p151gj.f.f58873a
            Ei.g0 r6 = (Ei.g0) r6
            Ei.g0 r7 = (Ei.g0) r7
            com.apple.android.music.library3.S0 r1 = new com.apple.android.music.library3.S0
            Ei.a r2 = r5.f58871b
            Ei.a r3 = r5.f58872c
            r4 = 1
            r1.<init>(r2, r4, r3)
            boolean r5 = r5.f58870a
            boolean r5 = r0.b(r6, r7, r5, r1)
            return r5
        L3a:
            r5 = 0
            return r5
    }
}
