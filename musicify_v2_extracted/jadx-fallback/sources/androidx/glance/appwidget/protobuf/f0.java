package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f0 implements androidx.glance.appwidget.protobuf.P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.glance.appwidget.protobuf.S f31278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f31279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object[] f31280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31281d;

    public f0(androidx.glance.appwidget.protobuf.S r4, java.lang.String r5, java.lang.Object[] r6) {
            r3 = this;
            r3.<init>()
            r3.f31278a = r4
            r3.f31279b = r5
            r3.f31280c = r6
            r4 = 0
            char r4 = r5.charAt(r4)
            r6 = 55296(0xd800, float:7.7486E-41)
            if (r4 >= r6) goto L16
            r3.f31281d = r4
            return
        L16:
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            r0 = 1
            r1 = 13
        L1b:
            int r2 = r0 + 1
            char r0 = r5.charAt(r0)
            if (r0 < r6) goto L2b
            r0 = r0 & 8191(0x1fff, float:1.1478E-41)
            int r0 = r0 << r1
            r4 = r4 | r0
            int r1 = r1 + 13
            r0 = r2
            goto L1b
        L2b:
            int r5 = r0 << r1
            r4 = r4 | r5
            r3.f31281d = r4
            return
    }

    @Override // androidx.glance.appwidget.protobuf.P
    public final boolean a() {
            r1 = this;
            int r1 = r1.f31281d
            r0 = 2
            r1 = r1 & r0
            if (r1 != r0) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    @Override // androidx.glance.appwidget.protobuf.P
    public final androidx.glance.appwidget.protobuf.S b() {
            r0 = this;
            androidx.glance.appwidget.protobuf.S r0 = r0.f31278a
            return r0
    }

    @Override // androidx.glance.appwidget.protobuf.P
    public final androidx.glance.appwidget.protobuf.c0 c() {
            r1 = this;
            int r1 = r1.f31281d
            r0 = r1 & 1
            if (r0 == 0) goto L9
            androidx.glance.appwidget.protobuf.c0 r1 = androidx.glance.appwidget.protobuf.c0.PROTO2
            return r1
        L9:
            r0 = 4
            r1 = r1 & r0
            if (r1 != r0) goto L10
            androidx.glance.appwidget.protobuf.c0 r1 = androidx.glance.appwidget.protobuf.c0.EDITIONS
            return r1
        L10:
            androidx.glance.appwidget.protobuf.c0 r1 = androidx.glance.appwidget.protobuf.c0.PROTO3
            return r1
    }
}
