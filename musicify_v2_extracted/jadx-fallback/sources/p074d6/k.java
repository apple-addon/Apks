package p074d6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements d6.i.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p178i6.g f56656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f56657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f56658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p178i6.g f56659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p198j6.g f56660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final X5.c f56661f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f56662g;

    public k(p178i6.g r1, java.util.ArrayList r2, int r3, p178i6.g r4, p198j6.g r5, X5.c r6, boolean r7) {
            r0 = this;
            r0.<init>()
            r0.f56656a = r1
            r0.f56657b = r2
            r0.f56658c = r3
            r0.f56659d = r4
            r0.f56660e = r5
            r0.f56661f = r6
            r0.f56662g = r7
            return
    }

    public final void a(p178i6.g r4, p074d6.i r5) {
            r3 = this;
            android.content.Context r0 = r4.f59590a
            i6.g r3 = r3.f56656a
            android.content.Context r1 = r3.f59590a
            java.lang.String r2 = "Interceptor '"
            if (r0 != r1) goto L8f
            i6.i r0 = p178i6.i.f59635a
            java.lang.Object r1 = r4.f59591b
            if (r1 == r0) goto L74
            k6.a r0 = r3.f59592c
            k6.a r1 = r4.f59592c
            if (r1 != r0) goto L59
            androidx.lifecycle.u r0 = r3.f59610v
            androidx.lifecycle.u r1 = r4.f59610v
            if (r1 != r0) goto L3e
            j6.h r3 = r3.w
            j6.h r4 = r4.w
            if (r4 != r3) goto L23
            return
        L23:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r2)
            r3.append(r5)
            java.lang.String r4 = "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead."
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        L3e:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r2)
            r3.append(r5)
            java.lang.String r4 = "' cannot modify the request's lifecycle."
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        L59:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r2)
            r3.append(r5)
            java.lang.String r4 = "' cannot modify the request's target."
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        L74:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r2)
            r3.append(r5)
            java.lang.String r4 = "' cannot set the request's data to null."
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        L8f:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r2)
            r3.append(r5)
            java.lang.String r4 = "' cannot modify the request's context."
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    public final java.lang.Object b(p178i6.g r13, p150gi.c r14) {
            r12 = this;
            boolean r0 = r14 instanceof p074d6.j
            if (r0 == 0) goto L13
            r0 = r14
            d6.j r0 = (p074d6.j) r0
            int r1 = r0.f56655e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f56655e = r1
            goto L18
        L13:
            d6.j r0 = new d6.j
            r0.<init>(r12, r14)
        L18:
            java.lang.Object r14 = r0.f56653c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f56655e
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            d6.i r12 = r0.f56652b
            d6.k r13 = r0.f56651a
            p020ai.r.b(r14)
            r2 = r12
            r12 = r13
            goto L6c
        L2d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L35:
            p020ai.r.b(r14)
            java.util.ArrayList r6 = r12.f56657b
            int r14 = r12.f56658c
            if (r14 <= 0) goto L49
            int r2 = r14 + (-1)
            java.lang.Object r2 = r6.get(r2)
            d6.i r2 = (p074d6.i) r2
            r12.a(r13, r2)
        L49:
            java.lang.Object r2 = r6.get(r14)
            d6.i r2 = (p074d6.i) r2
            int r7 = r14 + 1
            d6.k r4 = new d6.k
            i6.g r5 = r12.f56656a
            X5.c r10 = r12.f56661f
            j6.g r9 = r12.f56660e
            boolean r11 = r12.f56662g
            r8 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            r0.f56651a = r12
            r0.f56652b = r2
            r0.f56655e = r3
            java.lang.Object r14 = r2.a(r4, r0)
            if (r14 != r1) goto L6c
            return r1
        L6c:
            i6.h r14 = (p178i6.h) r14
            i6.g r13 = r14.b()
            r12.a(r13, r2)
            return r14
    }

    @Override // d6.i.a
    public final p178i6.g getRequest() {
            r0 = this;
            i6.g r0 = r0.f56659d
            return r0
    }
}
