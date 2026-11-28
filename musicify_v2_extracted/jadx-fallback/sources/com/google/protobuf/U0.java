package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface U0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<com.google.protobuf.U0.a> {
        private static final /* synthetic */ com.google.protobuf.U0.a[] $VALUES = null;
        public static final com.google.protobuf.U0.a ASCENDING = null;
        public static final com.google.protobuf.U0.a DESCENDING = null;

        static {
                com.google.protobuf.U0$a r0 = new com.google.protobuf.U0$a
                java.lang.String r1 = "ASCENDING"
                r2 = 0
                r0.<init>(r1, r2)
                com.google.protobuf.U0.a.ASCENDING = r0
                com.google.protobuf.U0$a r1 = new com.google.protobuf.U0$a
                java.lang.String r2 = "DESCENDING"
                r3 = 1
                r1.<init>(r2, r3)
                com.google.protobuf.U0.a.DESCENDING = r1
                com.google.protobuf.U0$a[] r0 = new com.google.protobuf.U0.a[]{r0, r1}
                com.google.protobuf.U0.a.$VALUES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.google.protobuf.U0.a valueOf(java.lang.String r1) {
                java.lang.Class<com.google.protobuf.U0$a> r0 = com.google.protobuf.U0.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.google.protobuf.U0$a r1 = (com.google.protobuf.U0.a) r1
                return r1
        }

        public static com.google.protobuf.U0.a[] values() {
                com.google.protobuf.U0$a[] r0 = com.google.protobuf.U0.a.$VALUES
                java.lang.Object r0 = r0.clone()
                com.google.protobuf.U0$a[] r0 = (com.google.protobuf.U0.a[]) r0
                return r0
        }
    }
}
