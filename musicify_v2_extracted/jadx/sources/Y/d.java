package Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B0.c<f> f26508a = new B0.c<>(0, new f[16]);

    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    /* JADX WARN: Code duplicated, block: B:18:0x0062 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0060 -> B:19:0x0063). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // Y.a
    public final java.lang.Object a(U0.d r9, p150gi.c r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof Y.c
            if (r0 == 0) goto L13
            r0 = r10
            Y.c r0 = (Y.c) r0
            int r1 = r0.f26507g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f26507g = r1
            goto L18
        L13:
            Y.c r0 = new Y.c
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f26505e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f26507g
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            int r8 = r0.f26504d
            int r9 = r0.f26503c
            java.lang.Object[] r2 = r0.f26502b
            U0.d r4 = r0.f26501a
            p020ai.r.b(r10)
            r10 = r4
            goto L63
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            p020ai.r.b(r10)
            B0.c<Y.f> r8 = r8.f26508a
            T[] r10 = r8.f755a
            int r8 = r8.f757c
            r2 = 0
            r7 = r10
            r10 = r9
            r9 = r2
            r2 = r7
        L46:
            if (r9 >= r8) goto L65
            r4 = r2[r9]
            Y.f r4 = (Y.f) r4
            F7.l r5 = new F7.l
            r6 = 2
            r5.<init>(r10, r6)
            r0.f26501a = r10
            r0.f26502b = r2
            r0.f26503c = r9
            r0.f26504d = r8
            r0.f26507g = r3
            java.lang.Object r4 = p391t1.c.a(r4, r5, r0)
            if (r4 != r1) goto L63
            return r1
        L63:
            int r9 = r9 + r3
            goto L46
        L65:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.d.a(U0.d, gi.c):java.lang.Object");
    }
}
