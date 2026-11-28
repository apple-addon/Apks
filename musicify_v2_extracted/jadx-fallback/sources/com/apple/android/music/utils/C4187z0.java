package com.apple.android.music.utils;

import java.lang.Comparable;

/* JADX INFO: renamed from: com.apple.android.music.utils.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4187z0<B extends java.lang.Comparable<? super B>, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.TreeMap<B, com.apple.android.music.utils.C4187z0.b<B, V>> f51493a;

    /* JADX INFO: renamed from: com.apple.android.music.utils.z0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<com.apple.android.music.utils.C4187z0.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.utils.C4187z0.a[] $VALUES = null;
        public static final com.apple.android.music.utils.C4187z0.a HOLE = null;
        public static final com.apple.android.music.utils.C4187z0.a IN_RANGE = null;
        public static final com.apple.android.music.utils.C4187z0.a OUT_OF_RANGE_MAX = null;
        public static final com.apple.android.music.utils.C4187z0.a OUT_OF_RANGE_MIN = null;

        static {
                com.apple.android.music.utils.z0$a r0 = new com.apple.android.music.utils.z0$a
                java.lang.String r1 = "IN_RANGE"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.utils.C4187z0.a.IN_RANGE = r0
                com.apple.android.music.utils.z0$a r1 = new com.apple.android.music.utils.z0$a
                java.lang.String r2 = "OUT_OF_RANGE_MAX"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.utils.C4187z0.a.OUT_OF_RANGE_MAX = r1
                com.apple.android.music.utils.z0$a r2 = new com.apple.android.music.utils.z0$a
                java.lang.String r3 = "OUT_OF_RANGE_MIN"
                r4 = 2
                r2.<init>(r3, r4)
                com.apple.android.music.utils.C4187z0.a.OUT_OF_RANGE_MIN = r2
                com.apple.android.music.utils.z0$a r3 = new com.apple.android.music.utils.z0$a
                java.lang.String r4 = "HOLE"
                r5 = 3
                r3.<init>(r4, r5)
                com.apple.android.music.utils.C4187z0.a.HOLE = r3
                com.apple.android.music.utils.z0$a[] r0 = new com.apple.android.music.utils.C4187z0.a[]{r0, r1, r2, r3}
                com.apple.android.music.utils.C4187z0.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.utils.C4187z0.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.utils.C4187z0.a valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.utils.z0$a> r0 = com.apple.android.music.utils.C4187z0.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.utils.z0$a r1 = (com.apple.android.music.utils.C4187z0.a) r1
                return r1
        }

        public static com.apple.android.music.utils.C4187z0.a[] values() {
                com.apple.android.music.utils.z0$a[] r0 = com.apple.android.music.utils.C4187z0.a.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.utils.z0$a[] r0 = (com.apple.android.music.utils.C4187z0.a[]) r0
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.z0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<B, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Comparable f51494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.io.Serializable f51495b;

        public b(java.lang.Comparable r1, java.io.Serializable r2) {
                r0 = this;
                r0.<init>()
                r0.f51494a = r1
                r0.f51495b = r2
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L21
            L3:
                boolean r0 = r3 instanceof com.apple.android.music.utils.C4187z0.b
                if (r0 != 0) goto L8
                goto L1f
            L8:
                com.apple.android.music.utils.z0$b r3 = (com.apple.android.music.utils.C4187z0.b) r3
                java.lang.Comparable r0 = r3.f51494a
                java.lang.Comparable r1 = r2.f51494a
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L15
                goto L1f
            L15:
                java.io.Serializable r2 = r2.f51495b
                java.io.Serializable r3 = r3.f51495b
                boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
                if (r2 != 0) goto L21
            L1f:
                r2 = 0
                return r2
            L21:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r1 = this;
                java.lang.Comparable r0 = r1.f51494a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                java.io.Serializable r1 = r1.f51495b
                if (r1 != 0) goto Le
                r1 = 0
                goto L12
            Le:
                int r1 = r1.hashCode()
            L12:
                int r0 = r0 + r1
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Range(upperBound="
                r0.<init>(r1)
                java.lang.Comparable r1 = r2.f51494a
                r0.append(r1)
                java.lang.String r1 = ", value="
                r0.append(r1)
                java.io.Serializable r2 = r2.f51495b
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    public C4187z0() {
            r1 = this;
            r1.<init>()
            java.util.TreeMap r0 = new java.util.TreeMap
            r0.<init>()
            r1.f51493a = r0
            return
    }

    public final V a(B r2) {
            r1 = this;
            java.util.TreeMap<B extends java.lang.Comparable<? super B>, com.apple.android.music.utils.z0$b<B extends java.lang.Comparable<? super B>, V>> r1 = r1.f51493a
            java.util.Map$Entry r1 = r1.floorEntry(r2)
            if (r1 == 0) goto L1f
            java.lang.Object r0 = r1.getValue()
            com.apple.android.music.utils.z0$b r0 = (com.apple.android.music.utils.C4187z0.b) r0
            java.lang.Comparable r0 = r0.f51494a
            int r2 = r2.compareTo(r0)
            if (r2 > 0) goto L1f
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.utils.z0$b r1 = (com.apple.android.music.utils.C4187z0.b) r1
            java.io.Serializable r1 = r1.f51495b
            return r1
        L1f:
            r1 = 0
            return r1
    }
}
