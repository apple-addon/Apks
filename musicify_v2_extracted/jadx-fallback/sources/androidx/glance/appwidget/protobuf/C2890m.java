package androidx.glance.appwidget.protobuf;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2890m implements androidx.glance.appwidget.protobuf.t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.glance.appwidget.protobuf.AbstractC2889l f31345a;

    public C2890m(androidx.glance.appwidget.protobuf.AbstractC2889l r2) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "output"
            androidx.glance.appwidget.protobuf.C2902z.a(r2, r0)
            r1.f31345a = r2
            r2.f31337a = r1
            return
    }

    public final void a(int r1, androidx.glance.appwidget.protobuf.AbstractC2886i r2) throws java.io.IOException {
            r0 = this;
            androidx.glance.appwidget.protobuf.l r0 = r0.f31345a
            r0.n(r1, r2)
            return
    }

    public final void b(int r2, java.lang.Object r3, androidx.glance.appwidget.protobuf.g0 r4) throws java.io.IOException {
            r1 = this;
            androidx.glance.appwidget.protobuf.S r3 = (androidx.glance.appwidget.protobuf.S) r3
            androidx.glance.appwidget.protobuf.l r1 = r1.f31345a
            r0 = 3
            r1.y(r2, r0)
            androidx.glance.appwidget.protobuf.m r0 = r1.f31337a
            r4.f(r3, r0)
            r3 = 4
            r1.y(r2, r3)
            return
    }

    public final void c(int r2, java.lang.Object r3) throws java.io.IOException {
            r1 = this;
            boolean r0 = r3 instanceof androidx.glance.appwidget.protobuf.AbstractC2886i
            androidx.glance.appwidget.protobuf.l r1 = r1.f31345a
            if (r0 == 0) goto Lc
            androidx.glance.appwidget.protobuf.i r3 = (androidx.glance.appwidget.protobuf.AbstractC2886i) r3
            r1.w(r2, r3)
            return
        Lc:
            androidx.glance.appwidget.protobuf.S r3 = (androidx.glance.appwidget.protobuf.S) r3
            r1.v(r2, r3)
            return
    }
}
