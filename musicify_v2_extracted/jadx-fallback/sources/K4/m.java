package K4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ K4.B.b f10611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f10612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.os.Bundle f10613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K4.g.d f10614d;

    public m(K4.g.d r1, K4.B.b r2, java.lang.String r3, android.os.Bundle r4) {
            r0 = this;
            r0.<init>()
            r0.f10614d = r1
            r0.f10611a = r2
            r0.f10612b = r3
            r0.f10613c = r4
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r14 = this;
            r0 = 0
            r1 = r0
        L2:
            K4.g$d r2 = r14.f10614d
            K4.g r3 = r2.f10591d
            F.a<android.os.IBinder, K4.g$c> r3 = r3.f10569e
            int r4 = r3.f3590c
            if (r1 >= r4) goto L92
            java.lang.Object r3 = r3.l(r1)
            K4.g$c r3 = (K4.g.c) r3
            K4.B$b r4 = r3.f10583d
            K4.B$b r5 = r14.f10611a
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L8e
            r2.getClass()
            java.util.HashMap<java.lang.String, java.util.List<w2.b<android.os.IBinder, android.os.Bundle>>> r4 = r3.f10585f
            java.lang.String r5 = r14.f10612b
            java.lang.Object r4 = r4.get(r5)
            java.util.List r4 = (java.util.List) r4
            if (r4 == 0) goto L8e
            java.util.Iterator r4 = r4.iterator()
        L2f:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L8e
            java.lang.Object r6 = r4.next()
            w2.b r6 = (p448w2.b) r6
            S r7 = r6.f80195b
            android.os.Bundle r7 = (android.os.Bundle) r7
            android.os.Bundle r8 = r14.f10613c
            java.lang.String r9 = "android.media.browse.extra.PAGE"
            r10 = -1
            if (r8 != 0) goto L48
            r11 = r10
            goto L4c
        L48:
            int r11 = r8.getInt(r9, r10)
        L4c:
            if (r7 != 0) goto L50
            r9 = r10
            goto L54
        L50:
            int r9 = r7.getInt(r9, r10)
        L54:
            java.lang.String r12 = "android.media.browse.extra.PAGE_SIZE"
            if (r8 != 0) goto L5a
            r13 = r10
            goto L5e
        L5a:
            int r13 = r8.getInt(r12, r10)
        L5e:
            if (r7 != 0) goto L62
            r7 = r10
            goto L66
        L62:
            int r7 = r7.getInt(r12, r10)
        L66:
            r12 = 2147483647(0x7fffffff, float:NaN)
            if (r11 == r10) goto L73
            if (r13 != r10) goto L6e
            goto L73
        L6e:
            int r11 = r11 * r13
            int r13 = r13 + r11
            int r13 = r13 + (-1)
            goto L75
        L73:
            r11 = r0
            r13 = r12
        L75:
            if (r9 == r10) goto L7f
            if (r7 != r10) goto L7a
            goto L7f
        L7a:
            int r9 = r9 * r7
            int r7 = r7 + r9
            int r12 = r7 + (-1)
            goto L80
        L7f:
            r9 = r0
        L80:
            if (r13 < r9) goto L2f
            if (r12 < r11) goto L2f
            S r6 = r6.f80195b
            android.os.Bundle r6 = (android.os.Bundle) r6
            K4.g r7 = r2.f10591d
            r7.j(r5, r3, r6, r8)
            goto L2f
        L8e:
            int r1 = r1 + 1
            goto L2
        L92:
            return
    }
}
