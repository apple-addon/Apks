package p233l0;

/* JADX INFO: renamed from: l0.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5286j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.String[] f63301a = null;

    static {
            java.lang.String r0 = "image/*"
            java.lang.String r1 = "video/*"
            java.lang.String r2 = "*/*"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0, r1}
            p233l0.C5286j.f63301a = r0
            return
    }

    public static final p129fi.a a(p312p1.U0 r14, p233l0.m1 r15, p233l0.l1 r16, E1.C1058q r17, M.a r18, l0.b1.e.a.C0750a r19, Ba.C0966i r20, Qj.i0 r21, p312p1.p1 r22, S.C2064g0 r23, p150gi.c r24) {
            r0 = r24
            boolean r1 = r0 instanceof p233l0.C5276e
            if (r1 == 0) goto L16
            r1 = r0
            l0.e r1 = (p233l0.C5276e) r1
            int r2 = r1.f63199b
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.f63199b = r2
        L14:
            r13 = r1
            goto L1c
        L16:
            l0.e r1 = new l0.e
            r1.<init>(r0)
            goto L14
        L1c:
            java.lang.Object r0 = r13.f63198a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r13.f63199b
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 == r3) goto L2f
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L2f:
            p020ai.r.b(r0)
            goto L68
        L33:
            p020ai.r.b(r0)
            android.view.View r0 = r14.getView()
            int r2 = android.os.Build.VERSION.SDK_INT
            r4 = 34
            if (r2 < r4) goto L47
            l0.q r2 = new l0.q
            r2.<init>(r0)
        L45:
            r9 = r2
            goto L4d
        L47:
            l0.p r2 = new l0.p
            r2.<init>(r0)
            goto L45
        L4d:
            r13.f63199b = r3
            r2 = r14
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r18
            r7 = r19
            r8 = r20
            r10 = r21
            r11 = r22
            r12 = r23
            fi.a r14 = b(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            if (r14 != r1) goto L68
            return r1
        L68:
            ai.h r14 = new ai.h
            r14.<init>()
            throw r14
    }

    public static final p129fi.a b(p312p1.U0 r18, p233l0.m1 r19, p233l0.l1 r20, E1.C1058q r21, M.a r22, l0.b1.e.a.C0750a r23, Ba.C0966i r24, p233l0.C5298p r25, Qj.i0 r26, p312p1.p1 r27, S.C2064g0 r28, p150gi.c r29) {
            r0 = r29
            boolean r1 = r0 instanceof p233l0.C5278f
            if (r1 == 0) goto L15
            r1 = r0
            l0.f r1 = (p233l0.C5278f) r1
            int r2 = r1.f63217b
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f63217b = r2
            goto L1a
        L15:
            l0.f r1 = new l0.f
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.f63216a
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r1.f63217b
            r4 = 1
            if (r3 == 0) goto L31
            if (r3 == r4) goto L2d
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L2d:
            p020ai.r.b(r0)
            goto L5a
        L31:
            p020ai.r.b(r0)
            l0.i r5 = new l0.i
            r17 = 0
            r10 = r18
            r7 = r19
            r8 = r20
            r11 = r21
            r12 = r22
            r13 = r23
            r14 = r24
            r9 = r25
            r6 = r26
            r15 = r27
            r16 = r28
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r1.f63217b = r4
            java.lang.Object r0 = Nj.H.e(r5, r1)
            if (r0 != r2) goto L5a
            return r2
        L5a:
            ai.h r0 = new ai.h
            r0.<init>()
            throw r0
    }
}
