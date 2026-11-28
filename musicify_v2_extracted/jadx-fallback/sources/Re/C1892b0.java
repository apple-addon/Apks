package Re;

/* JADX INFO: renamed from: Re.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1892b0 extends Re.AbstractC1932j0 {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.lang.String f17711H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public java.lang.String f17712L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public long f17713M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public java.lang.String f17714Q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f17715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f17716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17717e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.String f17718f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.String f17719g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f17720h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f17721j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.util.List<java.lang.String> f17722k;
    public java.lang.String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f17723x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.String f17724y;

    @Override // Re.AbstractC1932j0
    public final boolean m() {
            r0 = this;
            r0 = 1
            return r0
    }

    public final java.lang.String p() {
            r1 = this;
            r1.n()
            java.lang.String r0 = r1.f17715c
            p283ne.C5538m.h(r0)
            java.lang.String r1 = r1.f17715c
            return r1
    }

    public final java.lang.String q() {
            r1 = this;
            r1.g()
            r1.n()
            java.lang.String r0 = r1.f17724y
            p283ne.C5538m.h(r0)
            java.lang.String r1 = r1.f17724y
            return r1
    }

    public final void r() {
            r4 = this;
            r4.g()
            Re.x0 r0 = r4.d()
            Re.y1 r0 = r0.s()
            Re.y1$a r1 = Re.C2007y1.a.zzb
            boolean r0 = r0.i(r1)
            if (r0 != 0) goto L20
            Re.m0 r0 = r4.j()
            java.lang.String r1 = "Analytics Storage consent is not granted"
            Re.o0 r0 = r0.f17997y
            r0.b(r1)
            r0 = 0
            goto L41
        L20:
            r0 = 16
            byte[] r0 = new byte[r0]
            Re.o4 r1 = r4.e()
            java.security.SecureRandom r1 = r1.v0()
            r1.nextBytes(r0)
            java.util.Locale r1 = java.util.Locale.US
            java.math.BigInteger r2 = new java.math.BigInteger
            r3 = 1
            r2.<init>(r3, r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r2}
            java.lang.String r2 = "%032x"
            java.lang.String r0 = java.lang.String.format(r1, r2, r0)
        L41:
            Re.m0 r1 = r4.j()
            if (r0 != 0) goto L4a
            java.lang.String r2 = "null"
            goto L4c
        L4a:
            java.lang.String r2 = "not null"
        L4c:
            java.lang.String r3 = "Resetting session stitching token to "
            java.lang.String r2 = r3.concat(r2)
            Re.o0 r1 = r1.f17997y
            r1.b(r2)
            r4.f17712L = r0
            Re.R0 r0 = r4.f18141a
            se.a r0 = r0.f17572H
            r0.getClass()
            long r0 = java.lang.System.currentTimeMillis()
            r4.f17713M = r0
            return
    }
}
