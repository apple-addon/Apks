package p457wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements p476xb.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f82272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f82273b;

    public n() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public n(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f82272a = r1
            java.lang.Class<wb.n> r1 = p457wb.n.class
            java.lang.String r1 = r1.getSimpleName()
            r0.f82273b = r1
            return
    }

    @Override // p476xb.d
    public final java.lang.Object a(p476xb.a r5, p150gi.c r6) {
            r4 = this;
            boolean r0 = r6 instanceof p457wb.m
            if (r0 == 0) goto L13
            r0 = r6
            wb.m r0 = (p457wb.m) r0
            int r1 = r0.f82271d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f82271d = r1
            goto L18
        L13:
            wb.m r0 = new wb.m
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f82269b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f82271d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            wb.n r4 = r0.f82268a
            p020ai.r.b(r6)
            goto L58
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p020ai.r.b(r6)
            java.lang.String r6 = r4.f82272a
            if (r6 == 0) goto L5a
            com.apple.android.music.storeapi.modelprivate.Request r5 = r5.f83729a
            android.net.Uri r5 = r5.getUri()
            java.util.Objects.toString(r5)
            tb.c$a r5 = new tb.c$a
            r5.<init>()
            r5.f(r6)
            tb.b r5 = r5.a()
            r0.f82268a = r4
            r0.f82271d = r3
            java.lang.Object r6 = p400tb.c.a(r5, r0)
            if (r6 != r1) goto L58
            return r1
        L58:
            tb.f r6 = (p400tb.f) r6
        L5a:
            java.lang.String r4 = r4.f82273b
            xb.d$a r4 = xb.d.a.Success
            return r4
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
            java.lang.Class<wb.n> r1 = p457wb.n.class
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L16
            r2 = 0
            return r2
        L16:
            java.lang.String r0 = "null cannot be cast to non-null type com.apple.android.music.storeapi.protocolactions.GoToButtonAction"
            kotlin.jvm.internal.l.e(r3, r0)
            wb.n r3 = (p457wb.n) r3
            java.lang.String r2 = r2.f82272a
            java.lang.String r3 = r3.f82272a
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            return r2
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f82272a
            if (r0 == 0) goto L9
            int r0 = r0.hashCode()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // p476xb.d
    public final xb.d.c type() {
            r0 = this;
            xb.d$c r0 = xb.d.c.GoToButton
            return r0
    }
}
