package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z0 extends p509z3.M {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.util.List<p509z3.C7059w> f46317e;

    public Z0() {
            r1 = this;
            r1.<init>()
            bi.x r0 = p042bi.x.f36258a
            r1.f46317e = r0
            return
    }

    @Override // p509z3.M
    public final int b(java.lang.Object r6) {
            r5 = this;
            java.lang.String r0 = "uid"
            kotlin.jvm.internal.l.g(r6, r0)
            boolean r0 = r6 instanceof java.lang.Long
            if (r0 == 0) goto Lc
            java.lang.Long r6 = (java.lang.Long) r6
            goto Ld
        Lc:
            r6 = 0
        Ld:
            r0 = -1
            if (r6 == 0) goto L3b
            long r1 = r6.longValue()
            java.util.List<z3.w> r5 = r5.f46317e
            java.util.Iterator r5 = r5.iterator()
            r6 = 0
        L1b:
            boolean r3 = r5.hasNext()
            if (r3 == 0) goto L3b
            java.lang.Object r3 = r5.next()
            z3.w r3 = (p509z3.C7059w) r3
            z3.y r3 = r3.f86992d
            android.os.Bundle r3 = r3.f87167J
            if (r3 == 0) goto L38
            java.lang.String r4 = "com.apple.android.music.playback.metadata.ITEM_QUEUE_ID"
            long r3 = r3.getLong(r4)
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 != 0) goto L38
            return r6
        L38:
            int r6 = r6 + 1
            goto L1b
        L3b:
            return r0
    }

    @Override // p509z3.M
    public final z3.M.b f(int r11, z3.M.b r12, boolean r13) {
            r10 = this;
            java.lang.String r1 = "period"
            kotlin.jvm.internal.l.g(r12, r1)
            java.util.List<z3.w> r1 = r10.f46317e
            java.lang.Object r1 = p042bi.v.e0(r11, r1)
            z3.w r1 = (p509z3.C7059w) r1
            if (r1 == 0) goto L57
            z3.y r1 = r1.f86992d
            android.os.Bundle r2 = r1.f87167J
            if (r2 == 0) goto L20
            java.lang.String r4 = "com.apple.android.music.playback.metadata.ITEM_QUEUE_ID"
            long r4 = r2.getLong(r4)
        L1b:
            java.lang.Long r2 = java.lang.Long.valueOf(r4)
            goto L23
        L20:
            r4 = 0
            goto L1b
        L23:
            java.lang.Long r1 = r1.f87176h
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r1 == 0) goto L35
            long r6 = r1.longValue()
            r1 = 1000(0x3e8, float:1.401E-42)
            long r8 = (long) r1
            long r6 = r6 * r8
            goto L36
        L35:
            r6 = r4
        L36:
            java.lang.Object r1 = r12.f86505b
            long r8 = r12.f86507d
            int r4 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r4 == 0) goto L40
            r4 = r8
            goto L41
        L40:
            r4 = r6
        L41:
            long r6 = r12.f86508e
            r8 = 0
            if (r13 == 0) goto L47
            goto L48
        L47:
            r2 = r8
        L48:
            if (r13 == 0) goto L4b
            goto L4c
        L4b:
            r1 = r8
        L4c:
            z3.a r8 = p509z3.C7038a.f86695f
            r9 = 0
            r0 = r2
            r2 = r1
            r1 = r0
            r3 = r11
            r0 = r12
            r0.i(r1, r2, r3, r4, r6, r8, r9)
        L57:
            return r12
    }

    @Override // p509z3.M
    public final int h() {
            r0 = this;
            java.util.List<z3.w> r0 = r0.f46317e
            int r0 = r0.size()
            return r0
    }

    @Override // p509z3.M
    public final java.lang.Object l(int r1) {
            r0 = this;
            java.util.List<z3.w> r0 = r0.f46317e
            java.lang.Object r0 = p042bi.v.e0(r1, r0)
            z3.w r0 = (p509z3.C7059w) r0
            if (r0 == 0) goto L1d
            z3.y r0 = r0.f86992d
            if (r0 == 0) goto L1d
            android.os.Bundle r0 = r0.f87167J
            if (r0 == 0) goto L1d
            java.lang.String r1 = "com.apple.android.music.playback.metadata.ITEM_QUEUE_ID"
            long r0 = r0.getLong(r1)
        L18:
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            return r0
        L1d:
            long r0 = (long) r1
            goto L18
    }

    @Override // p509z3.M
    public final z3.M.d m(int r23, z3.M.d r24, long r25) {
            r22 = this;
            r0 = r24
            java.lang.String r1 = "window"
            kotlin.jvm.internal.l.g(r0, r1)
            r1 = r22
            java.util.List<z3.w> r1 = r1.f46317e
            r2 = r23
            java.lang.Object r1 = p042bi.v.e0(r2, r1)
            z3.w r1 = (p509z3.C7059w) r1
            if (r1 == 0) goto L8f
            z3.y r3 = r1.f86992d
            android.os.Bundle r4 = r3.f87167J
            r5 = 0
            if (r4 == 0) goto L28
            java.lang.String r7 = "com.apple.android.music.playback.metadata.ITEM_QUEUE_ID"
            long r7 = r4.getLong(r7)
            java.lang.Long r4 = java.lang.Long.valueOf(r7)
            goto L2c
        L28:
            java.lang.Long r4 = java.lang.Long.valueOf(r5)
        L2c:
            java.lang.Long r7 = r3.f87176h
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r7 == 0) goto L3e
            long r10 = r7.longValue()
            r7 = 1000(0x3e8, float:1.401E-42)
            long r12 = (long) r7
            long r10 = r10 * r12
            goto L3f
        L3e:
            r10 = r8
        L3f:
            Bd.c r7 = r0.f86535d
            long r12 = r0.f86544n
            int r14 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r14 == 0) goto L49
            r15 = r12
            goto L4a
        L49:
            r15 = r10
        L4a:
            boolean r10 = r0.f86541j
            if (r10 != 0) goto L56
            int r10 = (r15 > r8 ? 1 : (r15 == r8 ? 0 : -1))
            if (r10 != 0) goto L53
            goto L56
        L53:
            r10 = 0
        L54:
            r11 = r10
            goto L58
        L56:
            r10 = 1
            goto L54
        L58:
            boolean r10 = r0.f86540i
            long r12 = r0.f86543m
            int r8 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r8 == 0) goto L62
            r13 = r12
            goto L63
        L62:
            r13 = r5
        L63:
            long r5 = r0.f86547q
            java.lang.CharSequence r3 = r3.f87169a
            java.util.Objects.toString(r3)
            r3 = r4
            r19 = r5
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r8 = r3
            r3 = r7
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r12 = r8
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r17 = r12
            z3.w$f r12 = r1.f86991c
            r18 = r23
            r21 = r2
            r2 = r1
            r1 = r17
            r17 = r21
            r0.b(r1, r2, r3, r4, r6, r8, r10, r11, r12, r13, r15, r17, r18, r19)
        L8f:
            return r24
    }

    @Override // p509z3.M
    public final int o() {
            r0 = this;
            java.util.List<z3.w> r0 = r0.f46317e
            int r0 = r0.size()
            return r0
    }
}
