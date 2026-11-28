package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface s0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<androidx.datastore.preferences.protobuf.s0.a> {
        private static final /* synthetic */ androidx.datastore.preferences.protobuf.s0.a[] $VALUES = null;
        public static final androidx.datastore.preferences.protobuf.s0.a ASCENDING = null;
        public static final androidx.datastore.preferences.protobuf.s0.a DESCENDING = null;

        static {
                androidx.datastore.preferences.protobuf.s0$a r0 = new androidx.datastore.preferences.protobuf.s0$a
                java.lang.String r1 = "ASCENDING"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.datastore.preferences.protobuf.s0.a.ASCENDING = r0
                androidx.datastore.preferences.protobuf.s0$a r1 = new androidx.datastore.preferences.protobuf.s0$a
                java.lang.String r2 = "DESCENDING"
                r3 = 1
                r1.<init>(r2, r3)
                androidx.datastore.preferences.protobuf.s0.a.DESCENDING = r1
                androidx.datastore.preferences.protobuf.s0$a[] r0 = new androidx.datastore.preferences.protobuf.s0.a[]{r0, r1}
                androidx.datastore.preferences.protobuf.s0.a.$VALUES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static androidx.datastore.preferences.protobuf.s0.a valueOf(java.lang.String r1) {
                java.lang.Class<androidx.datastore.preferences.protobuf.s0$a> r0 = androidx.datastore.preferences.protobuf.s0.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.datastore.preferences.protobuf.s0$a r1 = (androidx.datastore.preferences.protobuf.s0.a) r1
                return r1
        }

        public static androidx.datastore.preferences.protobuf.s0.a[] values() {
                androidx.datastore.preferences.protobuf.s0$a[] r0 = androidx.datastore.preferences.protobuf.s0.a.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.datastore.preferences.protobuf.s0$a[] r0 = (androidx.datastore.preferences.protobuf.s0.a[]) r0
                return r0
        }
    }
}
