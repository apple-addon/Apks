package p252m1;

import F.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B f64935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final U0[] f64936b;

    static {
        B b10 = new B(8);
        U0.f64917a.getClass();
        V0 v9 = U0.a.f64924g;
        b10.i(1, v9);
        V0 v10 = U0.a.f64923f;
        b10.i(2, v10);
        V0 v11 = U0.a.f64919b;
        b10.i(4, v11);
        V0 v12 = U0.a.f64921d;
        b10.i(8, v12);
        V0 v13 = U0.a.f64925h;
        b10.i(16, v13);
        V0 v14 = U0.a.f64922e;
        b10.i(32, v14);
        V0 v15 = U0.a.f64926i;
        b10.i(64, v15);
        V0 v16 = U0.a.f64920c;
        b10.i(128, v16);
        f64935a = b10;
        f64936b = new U0[]{v9, v10, v11, v15, v13, v14, v12, U0.a.f64927j, v16};
    }

    public static final void a(H0 h3, A0 a10, long j10, int i10, int i11) {
        if (P0.a(j10, -1L)) {
            return;
        }
        h3.C0(a10.a(), (int) ((j10 >>> 48) & 65535));
        h3.C0(a10.b(), (int) ((j10 >>> 32) & 65535));
        h3.C0(a10.d(), i10 - ((int) ((j10 >>> 16) & 65535)));
        h3.C0(a10.c(), i11 - ((int) (j10 & 65535)));
    }
}
