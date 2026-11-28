package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum c0 extends java.lang.Enum<androidx.glance.appwidget.protobuf.c0> {
    private static final /* synthetic */ androidx.glance.appwidget.protobuf.c0[] $VALUES = null;
    public static final androidx.glance.appwidget.protobuf.c0 EDITIONS = null;
    public static final androidx.glance.appwidget.protobuf.c0 PROTO2 = null;
    public static final androidx.glance.appwidget.protobuf.c0 PROTO3 = null;

    static {
            androidx.glance.appwidget.protobuf.c0 r0 = new androidx.glance.appwidget.protobuf.c0
            java.lang.String r1 = "PROTO2"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.glance.appwidget.protobuf.c0.PROTO2 = r0
            androidx.glance.appwidget.protobuf.c0 r1 = new androidx.glance.appwidget.protobuf.c0
            java.lang.String r2 = "PROTO3"
            r3 = 1
            r1.<init>(r2, r3)
            androidx.glance.appwidget.protobuf.c0.PROTO3 = r1
            androidx.glance.appwidget.protobuf.c0 r2 = new androidx.glance.appwidget.protobuf.c0
            java.lang.String r3 = "EDITIONS"
            r4 = 2
            r2.<init>(r3, r4)
            androidx.glance.appwidget.protobuf.c0.EDITIONS = r2
            androidx.glance.appwidget.protobuf.c0[] r0 = new androidx.glance.appwidget.protobuf.c0[]{r0, r1, r2}
            androidx.glance.appwidget.protobuf.c0.$VALUES = r0
            return
    }

    public c0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static androidx.glance.appwidget.protobuf.c0 valueOf(java.lang.String r1) {
            java.lang.Class<androidx.glance.appwidget.protobuf.c0> r0 = androidx.glance.appwidget.protobuf.c0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.glance.appwidget.protobuf.c0 r1 = (androidx.glance.appwidget.protobuf.c0) r1
            return r1
    }

    public static androidx.glance.appwidget.protobuf.c0[] values() {
            androidx.glance.appwidget.protobuf.c0[] r0 = androidx.glance.appwidget.protobuf.c0.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.glance.appwidget.protobuf.c0[] r0 = (androidx.glance.appwidget.protobuf.c0[]) r0
            return r0
    }
}
