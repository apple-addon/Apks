package V;

/* JADX INFO: renamed from: V.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2522m extends W.r<V.C2518i> implements V.M {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final V.C2521l f23144d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V.S f23145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W.y0<V.C2518i> f23146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f23147c;

    static {
            V.l r0 = new V.l
            r0.<init>()
            V.C2522m.f23144d = r0
            return
    }

    public C2522m(p308oi.l<? super V.M, kotlin.Unit> r2) {
            r1 = this;
            r1.<init>()
            V.S r0 = new V.S
            r0.<init>(r1)
            r1.f23145a = r0
            W.y0 r0 = new W.y0
            r0.<init>()
            r1.f23146b = r0
            r2.invoke(r1)
            return
    }

    @Override // V.M
    public final void a(java.lang.Object r5, p308oi.l r6, H0.h r7) {
            r4 = this;
            if (r5 == 0) goto L9
            D0.b r0 = new D0.b
            r1 = 2
            r0.<init>(r5, r1)
            goto La
        L9:
            r0 = 0
        La:
            V.j r5 = new V.j
            r1 = 0
            r5.<init>(r6, r1)
            O4.x r6 = new O4.x
            r1 = 3
            r6.<init>(r1)
            V.k r1 = new V.k
            r1.<init>(r7)
            H0.h r7 = new H0.h
            r2 = -291643851(0xffffffffee9dde35, float:-2.442889E28)
            r3 = 1
            r7.<init>(r2, r1, r3)
            V.i r1 = new V.i
            r1.<init>(r0, r5, r6, r7)
            W.y0<V.i> r5 = r4.f23146b
            r5.a(r3, r1)
            r4.f23147c = r3
            return
    }

    @Override // V.M
    public final void h(int r3, p308oi.l r4, p308oi.p r5, p308oi.l r6, H0.h r7) {
            r2 = this;
            V.i r0 = new V.i
            if (r5 != 0) goto L7
            V.l r1 = V.C2522m.f23144d
            goto L8
        L7:
            r1 = r5
        L8:
            r0.<init>(r4, r1, r6, r7)
            W.y0<V.i> r4 = r2.f23146b
            r4.a(r3, r0)
            if (r5 == 0) goto L15
            r3 = 1
            r2.f23147c = r3
        L15:
            return
    }

    @Override // W.r
    public final W.y0 i() {
            r0 = this;
            W.y0<V.i> r0 = r0.f23146b
            return r0
    }
}
