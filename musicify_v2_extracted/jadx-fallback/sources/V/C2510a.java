package V;

/* JADX INFO: renamed from: V.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2510a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B0.c<W.C2640f0.b> f23107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f23108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f23110e;

    public C2510a() {
            r4 = this;
            r4.<init>()
            r0 = -1
            r4.f23106a = r0
            B0.c r1 = new B0.c
            r2 = 16
            W.f0$b[] r2 = new W.C2640f0.b[r2]
            r3 = 0
            r1.<init>(r3, r2)
            r4.f23107b = r1
            r4.f23109d = r0
            return
    }

    public static int a(V.E r0, boolean r1) {
            if (r1 == 0) goto L13
            java.util.List r0 = r0.h()
            java.lang.Object r0 = p042bi.v.l0(r0)
            V.n r0 = (V.InterfaceC2523n) r0
            int r0 = r0.getIndex()
            int r0 = r0 + 1
            return r0
        L13:
            java.util.List r0 = r0.h()
            java.lang.Object r0 = p042bi.v.b0(r0)
            V.n r0 = (V.InterfaceC2523n) r0
            int r0 = r0.getIndex()
            int r0 = r0 + (-1)
            return r0
    }

    public static int b(V.E r1, boolean r2) {
            if (r2 == 0) goto L20
            java.util.List r2 = r1.h()
            java.lang.Object r2 = p042bi.v.l0(r2)
            V.n r2 = (V.InterfaceC2523n) r2
            O.D0 r1 = r1.a()
            O.D0 r0 = O.D0.Vertical
            if (r1 != r0) goto L19
            int r1 = r2.f()
            goto L1d
        L19:
            int r1 = r2.h()
        L1d:
            int r1 = r1 + 1
            return r1
        L20:
            java.util.List r2 = r1.h()
            java.lang.Object r2 = p042bi.v.b0(r2)
            V.n r2 = (V.InterfaceC2523n) r2
            O.D0 r1 = r1.a()
            O.D0 r0 = O.D0.Vertical
            if (r1 != r0) goto L37
            int r1 = r2.f()
            goto L3b
        L37:
            int r1 = r2.h()
        L3b:
            int r1 = r1 + (-1)
            return r1
    }
}
