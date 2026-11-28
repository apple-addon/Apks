package hk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hk.AbstractC5019a f59298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f59299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59300c;

    public Q(gk.i r1, hk.AbstractC5019a r2) {
            r0 = this;
            r0.<init>()
            r0.f59298a = r2
            boolean r1 = r1.f58923c
            r0.f59299b = r1
            return
    }

    public static final java.lang.Object a(hk.Q r12, p020ai.AbstractC2822b r13, p150gi.a r14) {
            boolean r0 = r14 instanceof hk.P
            if (r0 == 0) goto L13
            r0 = r14
            hk.P r0 = (hk.P) r0
            int r1 = r0.f59297g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f59297g = r1
            goto L18
        L13:
            hk.P r0 = new hk.P
            r0.<init>(r12, r14)
        L18:
            java.lang.Object r14 = r0.f59295e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f59297g
            r3 = 0
            r4 = 6
            r5 = 0
            r6 = 7
            r7 = 4
            r8 = 1
            if (r2 == 0) goto L40
            if (r2 != r8) goto L38
            java.lang.String r12 = r0.f59294d
            java.util.LinkedHashMap r13 = r0.f59293c
            hk.Q r2 = r0.f59292b
            ai.b r9 = r0.f59291a
            p020ai.r.b(r14)
            r11 = r0
            r0 = r13
            r13 = r9
        L36:
            r9 = r11
            goto L87
        L38:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L40:
            p020ai.r.b(r14)
            hk.a r14 = r12.f59298a
            byte r2 = r14.g(r4)
            byte r9 = r14.w()
            if (r9 == r7) goto Lbf
            java.util.LinkedHashMap r14 = new java.util.LinkedHashMap
            r14.<init>()
        L54:
            hk.a r9 = r12.f59298a
            boolean r10 = r9.c()
            if (r10 == 0) goto La9
            boolean r2 = r12.f59299b
            if (r2 == 0) goto L65
            java.lang.String r2 = r9.l()
            goto L69
        L65:
            java.lang.String r2 = r9.j()
        L69:
            r10 = 5
            r9.g(r10)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            r0.f59291a = r13
            r0.f59292b = r12
            r0.f59293c = r14
            r0.f59294d = r2
            r0.f59297g = r8
            fi.a r9 = r13.a(r9, r0)
            if (r9 != r1) goto L80
            return r1
        L80:
            r11 = r2
            r2 = r12
            r12 = r11
            r11 = r0
            r0 = r14
            r14 = r9
            goto L36
        L87:
            gk.l r14 = (gk.l) r14
            r0.put(r12, r14)
            hk.a r12 = r2.f59298a
            byte r12 = r12.f()
            if (r12 == r7) goto La3
            if (r12 != r6) goto L9b
            r14 = r2
            r2 = r12
            r12 = r14
            r14 = r0
            goto La9
        L9b:
            hk.a r12 = r2.f59298a
            java.lang.String r13 = "Expected end of the object or comma"
            hk.AbstractC5019a.r(r12, r13, r3, r5, r4)
            throw r5
        La3:
            r14 = r2
            r2 = r12
            r12 = r14
            r14 = r0
            r0 = r9
            goto L54
        La9:
            hk.a r12 = r12.f59298a
            if (r2 != r4) goto Lb1
            r12.g(r6)
            goto Lb3
        Lb1:
            if (r2 == r7) goto Lb9
        Lb3:
            gk.y r12 = new gk.y
            r12.<init>(r14)
            return r12
        Lb9:
            java.lang.String r13 = "object"
            O1.q.l(r12, r13)
            throw r5
        Lbf:
            java.lang.String r12 = "Unexpected leading comma"
            hk.AbstractC5019a.r(r14, r12, r3, r5, r4)
            throw r5
    }

    public final gk.l b() {
            r9 = this;
            hk.a r0 = r9.f59298a
            byte r1 = r0.w()
            r2 = 1
            if (r1 != r2) goto Le
            gk.B r9 = r9.d(r2)
            return r9
        Le:
            r3 = 0
            if (r1 != 0) goto L16
            gk.B r9 = r9.d(r3)
            return r9
        L16:
            r4 = 6
            r5 = 0
            if (r1 != r4) goto Lf2
            int r1 = r9.f59300c
            int r1 = r1 + r2
            r9.f59300c = r1
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 != r2) goto L94
            hk.O r0 = new hk.O
            r0.<init>(r9, r5)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            fi.a r2 = p020ai.C2821a.f29099a
            java.lang.String r2 = "<this>"
            ai.c r6 = new ai.c
            r6.<init>()
            r6.f29100a = r0
            r6.f29101b = r1
            r6.f29102c = r6
            fi.a r1 = p020ai.C2821a.f29099a
            r6.f29103d = r1
        L3d:
            java.lang.Object r0 = r6.f29103d
            kotlin.coroutines.Continuation<java.lang.Object> r3 = r6.f29102c
            if (r3 != 0) goto L4a
            p020ai.r.b(r0)
            gk.l r0 = (gk.l) r0
            goto Ldf
        L4a:
            boolean r4 = kotlin.jvm.internal.l.c(r1, r0)
            if (r4 == 0) goto L8e
            hk.O r0 = r6.f29100a     // Catch: java.lang.Throwable -> L85
            kotlin.Unit r4 = r6.f29101b     // Catch: java.lang.Throwable -> L85
            r5 = 3
            if (r0 != 0) goto L76
            kotlin.jvm.internal.l.g(r0, r2)     // Catch: java.lang.Throwable -> L85
            ei.e r7 = r3.getContext()     // Catch: java.lang.Throwable -> L85
            ei.f r8 = p108ei.f.f57341a     // Catch: java.lang.Throwable -> L85
            if (r7 != r8) goto L68
            fi.d r7 = new fi.d     // Catch: java.lang.Throwable -> L85
            r7.<init>(r3)     // Catch: java.lang.Throwable -> L85
            goto L6e
        L68:
            fi.e r8 = new fi.e     // Catch: java.lang.Throwable -> L85
            r8.<init>(r3, r7)     // Catch: java.lang.Throwable -> L85
            r7 = r8
        L6e:
            kotlin.jvm.internal.J.d(r5, r0)     // Catch: java.lang.Throwable -> L85
            java.lang.Object r0 = r0.invoke(r6, r4, r7)     // Catch: java.lang.Throwable -> L85
            goto L7d
        L76:
            kotlin.jvm.internal.J.d(r5, r0)     // Catch: java.lang.Throwable -> L85
            java.lang.Object r0 = r0.invoke(r6, r4, r3)     // Catch: java.lang.Throwable -> L85
        L7d:
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r0 == r4) goto L3d
            r3.resumeWith(r0)
            goto L3d
        L85:
            r0 = move-exception
            ai.q$a r0 = p020ai.r.a(r0)
            r3.resumeWith(r0)
            goto L3d
        L8e:
            r6.f29103d = r1
            r3.resumeWith(r0)
            goto L3d
        L94:
            byte r1 = r0.g(r4)
            byte r2 = r0.w()
            r6 = 4
            if (r2 == r6) goto Lec
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
        La4:
            boolean r7 = r0.c()
            r8 = 7
            if (r7 == 0) goto Ld2
            boolean r1 = r9.f59299b
            if (r1 == 0) goto Lb4
            java.lang.String r1 = r0.l()
            goto Lb8
        Lb4:
            java.lang.String r1 = r0.j()
        Lb8:
            r7 = 5
            r0.g(r7)
            gk.l r7 = r9.b()
            r2.put(r1, r7)
            byte r1 = r0.f()
            if (r1 == r6) goto La4
            if (r1 != r8) goto Lcc
            goto Ld2
        Lcc:
            java.lang.String r9 = "Expected end of the object or comma"
            hk.AbstractC5019a.r(r0, r9, r3, r5, r4)
            throw r5
        Ld2:
            if (r1 != r4) goto Ld8
            r0.g(r8)
            goto Lda
        Ld8:
            if (r1 == r6) goto Le6
        Lda:
            gk.y r0 = new gk.y
            r0.<init>(r2)
        Ldf:
            int r1 = r9.f59300c
            int r1 = r1 + (-1)
            r9.f59300c = r1
            return r0
        Le6:
            java.lang.String r9 = "object"
            O1.q.l(r0, r9)
            throw r5
        Lec:
            java.lang.String r9 = "Unexpected leading comma"
            hk.AbstractC5019a.r(r0, r9, r3, r5, r4)
            throw r5
        Lf2:
            r2 = 8
            if (r1 != r2) goto Lfb
            gk.d r9 = r9.c()
            return r9
        Lfb:
            java.lang.String r9 = Re.C1906e.e(r1)
            java.lang.String r1 = "Cannot read Json element because of unexpected "
            java.lang.String r9 = r1.concat(r9)
            hk.AbstractC5019a.r(r0, r9, r3, r5, r4)
            throw r5
    }

    public final gk.C5006d c() {
            r8 = this;
            hk.a r0 = r8.f59298a
            byte r1 = r0.f()
            byte r2 = r0.w()
            r3 = 0
            r4 = 0
            r5 = 4
            if (r2 == r5) goto L4f
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L14:
            boolean r6 = r0.c()
            r7 = 9
            if (r6 == 0) goto L39
            gk.l r1 = r8.b()
            r2.add(r1)
            byte r1 = r0.f()
            if (r1 == r5) goto L14
            if (r1 != r7) goto L2d
            r6 = 1
            goto L2e
        L2d:
            r6 = r3
        L2e:
            int r7 = r0.f59330a
            if (r6 == 0) goto L33
            goto L14
        L33:
            java.lang.String r8 = "Expected end of the array or comma"
            hk.AbstractC5019a.r(r0, r8, r7, r4, r5)
            throw r4
        L39:
            r8 = 8
            if (r1 != r8) goto L41
            r0.g(r7)
            goto L43
        L41:
            if (r1 == r5) goto L49
        L43:
            gk.d r8 = new gk.d
            r8.<init>(r2)
            return r8
        L49:
            java.lang.String r8 = "array"
            O1.q.l(r0, r8)
            throw r4
        L4f:
            java.lang.String r8 = "Unexpected leading comma"
            r1 = 6
            hk.AbstractC5019a.r(r0, r8, r3, r4, r1)
            throw r4
    }

    public final gk.B d(boolean r3) {
            r2 = this;
            hk.a r0 = r2.f59298a
            boolean r2 = r2.f59299b
            if (r2 != 0) goto Le
            if (r3 != 0) goto L9
            goto Le
        L9:
            java.lang.String r2 = r0.j()
            goto L12
        Le:
            java.lang.String r2 = r0.l()
        L12:
            if (r3 != 0) goto L1f
            java.lang.String r0 = "null"
            boolean r0 = kotlin.jvm.internal.l.c(r2, r0)
            if (r0 == 0) goto L1f
            gk.w r2 = gk.w.INSTANCE
            return r2
        L1f:
            gk.t r0 = new gk.t
            r1 = 0
            r0.<init>(r2, r3, r1)
            return r0
    }
}
