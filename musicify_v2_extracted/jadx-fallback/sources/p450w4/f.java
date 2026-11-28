package p450w4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static void a(p450w4.h r6, int r7, C3.InterfaceC0997o<p450w4.c> r8) {
            long r2 = r6.getEventTime(r7)
            java.util.List r1 = r6.getCues(r2)
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto Lf
            goto L30
        Lf:
            int r0 = r6.getEventTimeCount()
            int r0 = r0 + (-1)
            if (r7 == r0) goto L31
            int r0 = r7 + 1
            long r4 = r6.getEventTime(r0)
            long r6 = r6.getEventTime(r7)
            long r4 = r4 - r6
            r6 = 0
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 <= 0) goto L30
            w4.c r0 = new w4.c
            r0.<init>(r1, r2, r4)
            r8.accept(r0)
        L30:
            return
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>()
            throw r6
    }

    public static void b(p450w4.h r12, w4.n.b r13, C3.InterfaceC0997o<p450w4.c> r14) {
            long r0 = r13.f80235a
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r5 = 0
            if (r4 != 0) goto Le
            r4 = r5
            goto L27
        Le:
            int r4 = r12.getNextEventTimeIndex(r0)
            r6 = -1
            if (r4 != r6) goto L19
            int r4 = r12.getEventTimeCount()
        L19:
            if (r4 <= 0) goto L27
            int r6 = r4 + (-1)
            long r6 = r12.getEventTime(r6)
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 != 0) goto L27
            int r4 = r4 + (-1)
        L27:
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L51
            int r2 = r12.getEventTimeCount()
            if (r4 >= r2) goto L51
            java.util.List r7 = r12.getCues(r0)
            long r2 = r12.getEventTime(r4)
            boolean r6 = r7.isEmpty()
            if (r6 != 0) goto L51
            long r8 = r13.f80235a
            int r6 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r6 >= 0) goto L51
            w4.c r6 = new w4.c
            long r10 = r2 - r8
            r6.<init>(r7, r8, r10)
            r14.accept(r6)
            r2 = 1
            goto L52
        L51:
            r2 = r5
        L52:
            r3 = r4
        L53:
            int r6 = r12.getEventTimeCount()
            if (r3 >= r6) goto L5f
            a(r12, r3, r14)
            int r3 = r3 + 1
            goto L53
        L5f:
            boolean r13 = r13.f80236b
            if (r13 == 0) goto L87
            if (r2 == 0) goto L67
            int r4 = r4 + (-1)
        L67:
            if (r5 >= r4) goto L6f
            a(r12, r5, r14)
            int r5 = r5 + 1
            goto L67
        L6f:
            if (r2 == 0) goto L87
            w4.c r6 = new w4.c
            java.util.List r7 = r12.getCues(r0)
            long r8 = r12.getEventTime(r4)
            long r12 = r12.getEventTime(r4)
            long r10 = r0 - r12
            r6.<init>(r7, r8, r10)
            r14.accept(r6)
        L87:
            return
    }
}
