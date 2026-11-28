package p457wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements p476xb.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p496yb.c f82258a;

    public h(p496yb.c r1) {
            r0 = this;
            r0.<init>()
            r0.f82258a = r1
            return
    }

    @Override // p476xb.d
    public final java.lang.Object a(p476xb.a r4, p150gi.c r5) {
            r3 = this;
            boolean r4 = r5 instanceof p457wb.g
            if (r4 == 0) goto L13
            r4 = r5
            wb.g r4 = (p457wb.g) r4
            int r0 = r4.f82257c
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r4.f82257c = r0
            goto L18
        L13:
            wb.g r4 = new wb.g
            r4.<init>(r3, r5)
        L18:
            java.lang.Object r3 = r4.f82255a
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r4.f82257c
            r1 = 1
            if (r0 == 0) goto L2f
            if (r0 != r1) goto L27
            p020ai.r.b(r3)
            goto L43
        L27:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L2f:
            p020ai.r.b(r3)
            lb.a r3 = Oc.c.h()
            nb.a r3 = r3.e()
            r4.f82257c = r1
            java.lang.Object r3 = r3.e(r4)
            if (r3 != r5) goto L43
            return r5
        L43:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L5b
            lb.a r3 = Oc.c.h()
            nb.a r3 = r3.e()
            nb.a$a r4 = p280nb.a.EnumC0778a.Completed
            r3.b(r4)
            xb.d$a r3 = xb.d.a.ReExecute
            return r3
        L5b:
            xb.d$a r3 = xb.d.a.Failure
            return r3
    }

    @Override // p476xb.d
    public final xb.d.c type() {
            r0 = this;
            xb.d$c r0 = xb.d.c.Authenticate
            return r0
    }
}
