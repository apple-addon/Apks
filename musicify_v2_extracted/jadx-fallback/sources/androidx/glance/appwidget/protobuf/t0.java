package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface t0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<androidx.glance.appwidget.protobuf.t0.a> {
        private static final /* synthetic */ androidx.glance.appwidget.protobuf.t0.a[] $VALUES = null;
        public static final androidx.glance.appwidget.protobuf.t0.a ASCENDING = null;
        public static final androidx.glance.appwidget.protobuf.t0.a DESCENDING = null;

        static {
                androidx.glance.appwidget.protobuf.t0$a r0 = new androidx.glance.appwidget.protobuf.t0$a
                java.lang.String r1 = "ASCENDING"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.glance.appwidget.protobuf.t0.a.ASCENDING = r0
                androidx.glance.appwidget.protobuf.t0$a r1 = new androidx.glance.appwidget.protobuf.t0$a
                java.lang.String r2 = "DESCENDING"
                r3 = 1
                r1.<init>(r2, r3)
                androidx.glance.appwidget.protobuf.t0.a.DESCENDING = r1
                androidx.glance.appwidget.protobuf.t0$a[] r0 = new androidx.glance.appwidget.protobuf.t0.a[]{r0, r1}
                androidx.glance.appwidget.protobuf.t0.a.$VALUES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static androidx.glance.appwidget.protobuf.t0.a valueOf(java.lang.String r1) {
                java.lang.Class<androidx.glance.appwidget.protobuf.t0$a> r0 = androidx.glance.appwidget.protobuf.t0.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.glance.appwidget.protobuf.t0$a r1 = (androidx.glance.appwidget.protobuf.t0.a) r1
                return r1
        }

        public static androidx.glance.appwidget.protobuf.t0.a[] values() {
                androidx.glance.appwidget.protobuf.t0$a[] r0 = androidx.glance.appwidget.protobuf.t0.a.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.glance.appwidget.protobuf.t0$a[] r0 = (androidx.glance.appwidget.protobuf.t0.a[]) r0
                return r0
        }
    }
}
