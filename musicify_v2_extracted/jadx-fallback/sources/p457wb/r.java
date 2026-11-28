package p457wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class r implements p476xb.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f82281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f82282b;

    public r(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f82281a = r1
            java.lang.Class<wb.r> r1 = p457wb.r.class
            java.lang.String r1 = r1.getSimpleName()
            r0.f82282b = r1
            return
    }

    @Override // p476xb.d
    public final java.lang.Object a(p476xb.a r4, p150gi.c r5) {
            r3 = this;
            boolean r4 = r5 instanceof p457wb.p
            if (r4 == 0) goto L13
            r4 = r5
            wb.p r4 = (p457wb.p) r4
            int r0 = r4.f82278d
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r4.f82278d = r0
            goto L18
        L13:
            wb.p r4 = new wb.p
            r4.<init>(r3, r5)
        L18:
            java.lang.Object r5 = r4.f82276b
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f82278d
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            wb.r r3 = r4.f82275a
            p020ai.r.b(r5)
            goto L6a
        L29:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L31:
            p020ai.r.b(r5)
            lb.a r5 = Oc.c.h()
            r5.e()
            r4.f82275a = r3
            r4.f82278d = r2
            Nj.l r5 = new Nj.l
            kotlin.coroutines.Continuation r4 = com.apple.android.music.library3.W.c(r4)
            r5.<init>(r2, r4)
            r5.s()
            Vi.n r4 = new Vi.n
            r1 = 1
            r4.<init>(r3, r1)
            r5.u(r4)
            wb.q r4 = new wb.q
            r4.<init>(r3, r5)
            java.lang.String r1 = r3.f82281a
            com.apple.android.music.utils.S r2 = new com.apple.android.music.utils.S
            r2.<init>(r1, r4)
            com.apple.android.music.utils.W.a(r2)
            java.lang.Object r5 = r5.r()
            if (r5 != r0) goto L6a
            return r0
        L6a:
            xb.d$a r5 = (xb.d.a) r5
            java.lang.String r3 = r3.f82282b
            return r5
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r2 = 1
            return r2
        L4:
            if (r3 == 0) goto Lb
            java.lang.Class r0 = r3.getClass()
            goto Lc
        Lb:
            r0 = 0
        Lc:
            java.lang.Class<wb.r> r1 = p457wb.r.class
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L16
            r2 = 0
            return r2
        L16:
            java.lang.String r0 = "null cannot be cast to non-null type com.apple.android.music.storeapi.protocolactions.OpenCommerceUrlAction"
            kotlin.jvm.internal.l.e(r3, r0)
            wb.r r3 = (p457wb.r) r3
            java.lang.String r2 = r2.f82281a
            java.lang.String r3 = r3.f82281a
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            return r2
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f82281a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // p476xb.d
    public final xb.d.c type() {
            r0 = this;
            xb.d$c r0 = xb.d.c.OpenCommerceURL
            return r0
    }
}
