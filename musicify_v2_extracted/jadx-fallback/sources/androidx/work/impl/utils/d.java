package androidx.work.impl.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    static {
            java.lang.String r0 = "EnqueueRunnable"
            M5.r.b(r0)
            return
    }

    public static void a(N5.C r4) {
            r4.getClass()
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.util.ArrayList r1 = r4.f12981f
            r0.addAll(r1)
            java.util.HashSet r1 = N5.C.i1(r4)
            java.util.Iterator r2 = r0.iterator()
        L15:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L29
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            boolean r3 = r1.contains(r3)
            if (r3 == 0) goto L15
            r0 = 1
            goto L2f
        L29:
            java.util.ArrayList r1 = r4.f12981f
            r0.removeAll(r1)
            r0 = 0
        L2f:
            if (r0 != 0) goto L58
            N5.Z r0 = r4.f12977b
            androidx.work.impl.WorkDatabase r1 = r0.f13011c
            r1.beginTransaction()
            androidx.work.a r2 = r0.f13010b     // Catch: java.lang.Throwable -> L53
            androidx.work.impl.utils.e.a(r1, r2, r4)     // Catch: java.lang.Throwable -> L53
            boolean r4 = b(r4)     // Catch: java.lang.Throwable -> L53
            r1.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L53
            r1.endTransaction()
            if (r4 == 0) goto L52
            androidx.work.a r4 = r0.f13010b
            androidx.work.impl.WorkDatabase r1 = r0.f13011c
            java.util.List<N5.r> r0 = r0.f13013e
            N5.C1669u.b(r4, r1, r0)
        L52:
            return
        L53:
            r4 = move-exception
            r1.endTransaction()
            throw r4
        L58:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "WorkContinuation has cycles ("
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r4 = ")"
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r0.<init>(r4)
            throw r0
    }

    public static boolean b(N5.C r23) {
            r0 = r23
            r0.getClass()
            java.util.HashSet r1 = N5.C.i1(r0)
            r2 = 0
            java.lang.String[] r3 = new java.lang.String[r2]
            java.lang.Object[] r1 = r1.toArray(r3)
            java.lang.String[] r1 = (java.lang.String[]) r1
            N5.Z r3 = r0.f12977b
            androidx.work.a r4 = r3.f13010b
            C4.f r4 = r4.f34053d
            r4.getClass()
            long r4 = java.lang.System.currentTimeMillis()
            if (r1 == 0) goto L26
            int r7 = r1.length
            if (r7 <= 0) goto L26
            r7 = 1
            goto L27
        L26:
            r7 = r2
        L27:
            androidx.work.impl.WorkDatabase r8 = r3.f13011c
            if (r7 == 0) goto L60
            int r9 = r1.length
            r10 = r2
            r12 = r10
            r13 = r12
            r11 = 1
        L30:
            if (r10 >= r9) goto L63
            r14 = r1[r10]
            U5.A r15 = r8.g()
            U5.z r14 = r15.i(r14)
            if (r14 != 0) goto L48
            M5.r r1 = M5.r.a()
            r1.getClass()
        L45:
            r1 = 1
            goto L206
        L48:
            M5.C$b r14 = r14.f22170b
            M5.C$b r15 = M5.C.b.SUCCEEDED
            if (r14 != r15) goto L50
            r15 = 1
            goto L51
        L50:
            r15 = r2
        L51:
            r11 = r11 & r15
            M5.C$b r15 = M5.C.b.FAILED
            if (r14 != r15) goto L58
            r13 = 1
            goto L5d
        L58:
            M5.C$b r15 = M5.C.b.CANCELLED
            if (r14 != r15) goto L5d
            r12 = 1
        L5d:
            int r10 = r10 + 1
            goto L30
        L60:
            r12 = r2
            r13 = r12
            r11 = 1
        L63:
            java.lang.String r9 = r0.f12978c
            boolean r10 = android.text.TextUtils.isEmpty(r9)
            if (r10 != 0) goto L152
            if (r7 != 0) goto L152
            U5.A r14 = r8.g()
            java.util.List r14 = r14.q(r9)
            boolean r15 = r14.isEmpty()
            if (r15 != 0) goto L152
            M5.j r15 = M5.j.APPEND
            M5.j r2 = r0.f12979d
            if (r2 == r15) goto Ld0
            M5.j r15 = M5.j.APPEND_OR_REPLACE
            if (r2 != r15) goto L86
            goto Ld0
        L86:
            M5.j r15 = M5.j.KEEP
            if (r2 != r15) goto La8
            java.util.Iterator r2 = r14.iterator()
        L8e:
            boolean r15 = r2.hasNext()
            if (r15 == 0) goto La8
            java.lang.Object r15 = r2.next()
            U5.z$b r15 = (U5.z.b) r15
            M5.C$b r15 = r15.f22193b
            M5.C$b r6 = M5.C.b.ENQUEUED
            if (r15 == r6) goto La4
            M5.C$b r6 = M5.C.b.RUNNING
            if (r15 != r6) goto L8e
        La4:
            r1 = 1
            r2 = 0
            goto L206
        La8:
            androidx.work.impl.utils.a r2 = new androidx.work.impl.utils.a
            r6 = 0
            r2.<init>(r8, r9, r3, r6)
            r8.runInTransaction(r2)
            U5.A r2 = r8.g()
            java.util.Iterator r6 = r14.iterator()
        Lb9:
            boolean r14 = r6.hasNext()
            if (r14 == 0) goto Lcb
            java.lang.Object r14 = r6.next()
            U5.z$b r14 = (U5.z.b) r14
            java.lang.String r14 = r14.f22192a
            r2.a(r14)
            goto Lb9
        Lcb:
            r16 = r8
            r2 = 1
            goto L155
        Ld0:
            U5.b r6 = r8.b()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r14 = r14.iterator()
        Ldd:
            boolean r15 = r14.hasNext()
            if (r15 == 0) goto L118
            java.lang.Object r15 = r14.next()
            U5.z$b r15 = (U5.z.b) r15
            r16 = r8
            java.lang.String r8 = r15.f22192a
            boolean r8 = r6.d(r8)
            if (r8 != 0) goto L111
            M5.C$b r8 = M5.C.b.SUCCEEDED
            r17 = r6
            M5.C$b r6 = r15.f22193b
            if (r6 != r8) goto Lfd
            r8 = 1
            goto Lfe
        Lfd:
            r8 = 0
        Lfe:
            r8 = r8 & r11
            M5.C$b r11 = M5.C.b.FAILED
            if (r6 != r11) goto L105
            r13 = 1
            goto L10a
        L105:
            M5.C$b r11 = M5.C.b.CANCELLED
            if (r6 != r11) goto L10a
            r12 = 1
        L10a:
            java.lang.String r6 = r15.f22192a
            r7.add(r6)
            r11 = r8
            goto L113
        L111:
            r17 = r6
        L113:
            r8 = r16
            r6 = r17
            goto Ldd
        L118:
            r16 = r8
            M5.j r6 = M5.j.APPEND_OR_REPLACE
            if (r2 != r6) goto L144
            if (r12 != 0) goto L122
            if (r13 == 0) goto L144
        L122:
            U5.A r2 = r16.g()
            java.util.List r6 = r2.q(r9)
            java.util.Iterator r6 = r6.iterator()
        L12e:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L140
            java.lang.Object r7 = r6.next()
            U5.z$b r7 = (U5.z.b) r7
            java.lang.String r7 = r7.f22192a
            r2.a(r7)
            goto L12e
        L140:
            java.util.List r7 = java.util.Collections.EMPTY_LIST
            r12 = 0
            r13 = 0
        L144:
            java.lang.Object[] r1 = r7.toArray(r1)
            java.lang.String[] r1 = (java.lang.String[]) r1
            int r2 = r1.length
            if (r2 <= 0) goto L14f
            r7 = 1
            goto L150
        L14f:
            r7 = 0
        L150:
            r2 = 0
            goto L155
        L152:
            r16 = r8
            goto L150
        L155:
            java.util.List<? extends M5.E> r6 = r0.f12980e
            java.util.Iterator r6 = r6.iterator()
        L15b:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L202
            java.lang.Object r8 = r6.next()
            M5.E r8 = (M5.E) r8
            U5.z r14 = r8.f12241b
            if (r7 == 0) goto L180
            if (r11 != 0) goto L180
            if (r13 == 0) goto L174
            M5.C$b r15 = M5.C.b.FAILED
            r14.f22170b = r15
            goto L182
        L174:
            if (r12 == 0) goto L17b
            M5.C$b r15 = M5.C.b.CANCELLED
            r14.f22170b = r15
            goto L182
        L17b:
            M5.C$b r15 = M5.C.b.BLOCKED
            r14.f22170b = r15
            goto L182
        L180:
            r14.f22181n = r4
        L182:
            M5.C$b r15 = r14.f22170b
            r17 = r2
            M5.C$b r2 = M5.C.b.ENQUEUED
            if (r15 != r2) goto L18c
            r2 = 1
            goto L18e
        L18c:
            r2 = r17
        L18e:
            U5.A r15 = r16.g()
            r17 = r2
            java.util.List<N5.r> r2 = r3.f13013e
            U5.z r2 = androidx.work.impl.utils.e.b(r2, r14)
            r15.x(r2)
            java.lang.String r2 = "toString(...)"
            java.util.UUID r14 = r8.f12240a
            if (r7 == 0) goto L1d0
            int r15 = r1.length
            r18 = r1
            r1 = 0
        L1a7:
            if (r1 >= r15) goto L1cb
            r19 = r1
            r1 = r18[r19]
            r20 = r3
            U5.a r3 = new U5.a
            r21 = r4
            java.lang.String r4 = r14.toString()
            kotlin.jvm.internal.l.f(r4, r2)
            r3.<init>(r4, r1)
            U5.b r1 = r16.b()
            r1.c(r3)
            int r1 = r19 + 1
            r3 = r20
            r4 = r21
            goto L1a7
        L1cb:
            r20 = r3
            r21 = r4
            goto L1d3
        L1d0:
            r18 = r1
            goto L1cb
        L1d3:
            U5.U r1 = r16.h()
            java.lang.String r3 = r14.toString()
            kotlin.jvm.internal.l.f(r3, r2)
            java.util.Set<java.lang.String> r4 = r8.f12242c
            r1.d(r3, r4)
            if (r10 != 0) goto L1f8
            U5.t r1 = r16.e()
            U5.s r3 = new U5.s
            java.lang.String r4 = r14.toString()
            kotlin.jvm.internal.l.f(r4, r2)
            r3.<init>(r9, r4)
            r1.a(r3)
        L1f8:
            r2 = r17
            r1 = r18
            r3 = r20
            r4 = r21
            goto L15b
        L202:
            r17 = r2
            goto L45
        L206:
            r0.f12983h = r1
            return r2
    }
}
