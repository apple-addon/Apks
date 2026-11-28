package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G implements androidx.glance.appwidget.protobuf.F {
    @Override // androidx.glance.appwidget.protobuf.F
    public final androidx.glance.appwidget.protobuf.C2902z.e a(long r2, java.lang.Object r4) {
            r1 = this;
            androidx.glance.appwidget.protobuf.p0$e r1 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r1 = r1.i(r2, r4)
            androidx.glance.appwidget.protobuf.z$e r1 = (androidx.glance.appwidget.protobuf.C2902z.e) r1
            boolean r0 = r1.j()
            if (r0 != 0) goto L20
            int r0 = r1.size()
            if (r0 != 0) goto L17
            r0 = 10
            goto L19
        L17:
            int r0 = r0 * 2
        L19:
            androidx.glance.appwidget.protobuf.z$e r1 = r1.k(r0)
            androidx.glance.appwidget.protobuf.p0.p(r2, r4, r1)
        L20:
            return r1
    }

    @Override // androidx.glance.appwidget.protobuf.F
    public final void b(long r4, java.lang.Object r6, java.lang.Object r7) {
            r3 = this;
            androidx.glance.appwidget.protobuf.p0$e r3 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r0 = r3.i(r4, r6)
            androidx.glance.appwidget.protobuf.z$e r0 = (androidx.glance.appwidget.protobuf.C2902z.e) r0
            java.lang.Object r3 = r3.i(r4, r7)
            androidx.glance.appwidget.protobuf.z$e r3 = (androidx.glance.appwidget.protobuf.C2902z.e) r3
            int r7 = r0.size()
            int r1 = r3.size()
            if (r7 <= 0) goto L28
            if (r1 <= 0) goto L28
            boolean r2 = r0.j()
            if (r2 != 0) goto L25
            int r1 = r1 + r7
            androidx.glance.appwidget.protobuf.z$e r0 = r0.k(r1)
        L25:
            r0.addAll(r3)
        L28:
            if (r7 <= 0) goto L2b
            r3 = r0
        L2b:
            androidx.glance.appwidget.protobuf.p0.p(r4, r6, r3)
            return
    }

    @Override // androidx.glance.appwidget.protobuf.F
    public final void c(long r1, java.lang.Object r3) {
            r0 = this;
            androidx.glance.appwidget.protobuf.p0$e r0 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r0 = r0.i(r1, r3)
            androidx.glance.appwidget.protobuf.z$e r0 = (androidx.glance.appwidget.protobuf.C2902z.e) r0
            r0.i()
            return
    }
}
