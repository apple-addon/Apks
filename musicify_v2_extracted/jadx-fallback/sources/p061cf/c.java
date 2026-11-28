package p061cf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements rf.A.b {
    @Override // rf.A.b
    public final p468x2.V b(android.view.View r5, p468x2.V r6, rf.A.c r7) {
            r4 = this;
            int r4 = r7.f74954d
            int r0 = r6.a()
            int r0 = r0 + r4
            r7.f74954d = r0
            java.util.WeakHashMap<android.view.View, x2.Q> r4 = p468x2.E.f82782a
            int r4 = r5.getLayoutDirection()
            r0 = 1
            if (r4 != r0) goto L13
            goto L14
        L13:
            r0 = 0
        L14:
            int r4 = r6.b()
            int r1 = r6.c()
            int r2 = r7.f74951a
            if (r0 == 0) goto L22
            r3 = r1
            goto L23
        L22:
            r3 = r4
        L23:
            int r2 = r2 + r3
            r7.f74951a = r2
            int r3 = r7.f74953c
            if (r0 == 0) goto L2b
            goto L2c
        L2b:
            r4 = r1
        L2c:
            int r3 = r3 + r4
            r7.f74953c = r3
            int r4 = r7.f74954d
            int r7 = r7.f74952b
            r5.setPaddingRelative(r2, r7, r3, r4)
            return r6
    }
}
