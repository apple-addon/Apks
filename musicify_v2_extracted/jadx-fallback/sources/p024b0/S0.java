package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p024b0.S0 f34355f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<p024b0.R0, kotlin.Unit> f34356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<p024b0.R0, kotlin.Unit> f34357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.l<p024b0.R0, kotlin.Unit> f34358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p308oi.l<p024b0.R0, kotlin.Unit> f34359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p308oi.l<p024b0.R0, kotlin.Unit> f34360e;

    static {
            b0.S0 r0 = new b0.S0
            r4 = 0
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r6 = 63
            r0.<init>(r1, r2, r3, r4, r5, r6)
            p024b0.S0.f34355f = r0
            return
    }

    public S0() {
            r7 = this;
            r4 = 0
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r6 = 63
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public S0(p308oi.l r3, p308oi.l r4, p308oi.l r5, p308oi.l r6, p308oi.l r7, int r8) {
            r2 = this;
            r0 = r8 & 1
            r1 = 0
            if (r0 == 0) goto L6
            r3 = r1
        L6:
            r0 = r8 & 2
            if (r0 == 0) goto Lb
            r4 = r1
        Lb:
            r0 = r8 & 4
            if (r0 == 0) goto L10
            r5 = r1
        L10:
            r0 = r8 & 16
            if (r0 == 0) goto L15
            r6 = r1
        L15:
            r8 = r8 & 32
            if (r8 == 0) goto L1a
            r7 = r1
        L1a:
            r2.<init>()
            r2.f34356a = r3
            r2.f34357b = r4
            r2.f34358c = r5
            r2.f34359d = r6
            r2.f34360e = r7
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L28
        L3:
            boolean r0 = r3 instanceof p024b0.S0
            if (r0 != 0) goto L8
            goto L2a
        L8:
            b0.S0 r3 = (p024b0.S0) r3
            oi.l<b0.R0, kotlin.Unit> r0 = r3.f34356a
            oi.l<b0.R0, kotlin.Unit> r1 = r2.f34356a
            if (r1 != r0) goto L2a
            oi.l<b0.R0, kotlin.Unit> r0 = r2.f34357b
            oi.l<b0.R0, kotlin.Unit> r1 = r3.f34357b
            if (r0 != r1) goto L2a
            oi.l<b0.R0, kotlin.Unit> r0 = r2.f34358c
            oi.l<b0.R0, kotlin.Unit> r1 = r3.f34358c
            if (r0 != r1) goto L2a
            oi.l<b0.R0, kotlin.Unit> r0 = r2.f34359d
            oi.l<b0.R0, kotlin.Unit> r1 = r3.f34359d
            if (r0 != r1) goto L2a
            oi.l<b0.R0, kotlin.Unit> r2 = r2.f34360e
            oi.l<b0.R0, kotlin.Unit> r3 = r3.f34360e
            if (r2 != r3) goto L2a
        L28:
            r2 = 1
            return r2
        L2a:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            oi.l<b0.R0, kotlin.Unit> r1 = r3.f34356a
            if (r1 == 0) goto La
            int r1 = r1.hashCode()
            goto Lb
        La:
            r1 = r0
        Lb:
            int r1 = r1 * 31
            oi.l<b0.R0, kotlin.Unit> r2 = r3.f34357b
            if (r2 == 0) goto L16
            int r2 = r2.hashCode()
            goto L17
        L16:
            r2 = r0
        L17:
            int r1 = r1 + r2
            int r1 = r1 * 31
            oi.l<b0.R0, kotlin.Unit> r2 = r3.f34358c
            if (r2 == 0) goto L23
            int r2 = r2.hashCode()
            goto L24
        L23:
            r2 = r0
        L24:
            int r1 = r1 + r2
            int r1 = r1 * 961
            oi.l<b0.R0, kotlin.Unit> r2 = r3.f34359d
            if (r2 == 0) goto L30
            int r2 = r2.hashCode()
            goto L31
        L30:
            r2 = r0
        L31:
            int r1 = r1 + r2
            int r1 = r1 * 31
            oi.l<b0.R0, kotlin.Unit> r3 = r3.f34360e
            if (r3 == 0) goto L3c
            int r0 = r3.hashCode()
        L3c:
            int r1 = r1 + r0
            return r1
    }
}
