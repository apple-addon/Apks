package X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z implements O.InterfaceC1749f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O.v1 f25273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X.C2677d f25274b;

    public Z(O.v1 r1, X.C2677d r2) {
            r0 = this;
            r0.<init>()
            r0.f25273a = r1
            r0.f25274b = r2
            return
    }

    @Override // O.InterfaceC1749f0
    public final java.lang.Object a(O.i1.a r5, float r6, kotlin.coroutines.Continuation r7) {
            r4 = this;
            boolean r0 = r7 instanceof X.Y
            if (r0 == 0) goto L13
            r0 = r7
            X.Y r0 = (X.Y) r0
            int r1 = r0.f25272c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f25272c = r1
            goto L1a
        L13:
            X.Y r0 = new X.Y
            gi.c r7 = (p150gi.c) r7
            r0.<init>(r4, r7)
        L1a:
            java.lang.Object r7 = r0.f25270a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f25272c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            p020ai.r.b(r7)
            goto L44
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p020ai.r.b(r7)
            Ba.W r7 = new Ba.W
            r7.<init>(r4, r5)
            r0.f25272c = r3
            O.v1 r2 = r4.f25273a
            java.lang.Object r7 = r2.b(r5, r6, r7, r0)
            if (r7 != r1) goto L44
            return r1
        L44:
            java.lang.Number r7 = (java.lang.Number) r7
            float r5 = r7.floatValue()
            X.d r4 = r4.f25274b
            float r6 = r4.m()
            r7 = 0
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 != 0) goto L56
            goto L8d
        L56:
            float r6 = r4.m()
            float r6 = java.lang.Math.abs(r6)
            double r0 = (double) r6
            r2 = 4562254508917369340(0x3f50624dd2f1a9fc, double:0.001)
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 >= 0) goto L8d
            int r6 = r4.l()
            O.D r0 = r4.f25242k
            boolean r0 = r0.b()
            if (r0 == 0) goto L88
            z0.C0 r0 = r4.f25246p
            java.lang.Object r0 = r0.getValue()
            X.J r0 = (X.J) r0
            Nj.G r0 = r0.f25196s
            X.T r1 = new X.T
            r2 = 0
            r1.<init>(r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
        L88:
            r0 = 0
            r4.v(r7, r6, r0)
            goto L96
        L8d:
            float r4 = r4.m()
            java.lang.Float r6 = new java.lang.Float
            r6.<init>(r4)
        L96:
            java.lang.Float r4 = new java.lang.Float
            r4.<init>(r5)
            return r4
    }
}
