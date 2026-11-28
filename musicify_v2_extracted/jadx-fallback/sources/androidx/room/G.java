package androidx.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface G extends androidx.room.InterfaceC2984s {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<androidx.room.G.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ androidx.room.G.a[] $VALUES = null;
        public static final androidx.room.G.a DEFERRED = null;
        public static final androidx.room.G.a EXCLUSIVE = null;
        public static final androidx.room.G.a IMMEDIATE = null;

        static {
                androidx.room.G$a r0 = new androidx.room.G$a
                java.lang.String r1 = "DEFERRED"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.room.G.a.DEFERRED = r0
                androidx.room.G$a r1 = new androidx.room.G$a
                java.lang.String r2 = "IMMEDIATE"
                r3 = 1
                r1.<init>(r2, r3)
                androidx.room.G.a.IMMEDIATE = r1
                androidx.room.G$a r2 = new androidx.room.G$a
                java.lang.String r3 = "EXCLUSIVE"
                r4 = 2
                r2.<init>(r3, r4)
                androidx.room.G.a.EXCLUSIVE = r2
                androidx.room.G$a[] r0 = new androidx.room.G.a[]{r0, r1, r2}
                androidx.room.G.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                androidx.room.G.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static androidx.room.G.a valueOf(java.lang.String r1) {
                java.lang.Class<androidx.room.G$a> r0 = androidx.room.G.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.room.G$a r1 = (androidx.room.G.a) r1
                return r1
        }

        public static androidx.room.G.a[] values() {
                androidx.room.G$a[] r0 = androidx.room.G.a.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.room.G$a[] r0 = (androidx.room.G.a[]) r0
                return r0
        }
    }

    java.lang.Object a(androidx.room.G.a r1, p308oi.p r2, p150gi.i r3);

    java.lang.Object b(p150gi.i r1);
}
