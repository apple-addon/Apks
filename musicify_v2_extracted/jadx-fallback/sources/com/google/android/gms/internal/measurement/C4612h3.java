package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4612h3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile com.google.android.gms.internal.measurement.C4612h3 f53772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.C4612h3 f53773c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Map<com.google.android.gms.internal.measurement.C4612h3.a, com.google.android.gms.internal.measurement.AbstractC4695t3.f<?, ?>> f53774a;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h3$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.android.gms.internal.measurement.T3 f53775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f53776b;

        public a(com.google.android.gms.internal.measurement.T3 r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f53775a = r1
                r0.f53776b = r2
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof com.google.android.gms.internal.measurement.C4612h3.a
                if (r0 != 0) goto L5
                goto L15
            L5:
                com.google.android.gms.internal.measurement.h3$a r3 = (com.google.android.gms.internal.measurement.C4612h3.a) r3
                com.google.android.gms.internal.measurement.T3 r0 = r3.f53775a
                com.google.android.gms.internal.measurement.T3 r1 = r2.f53775a
                if (r1 != r0) goto L15
                int r2 = r2.f53776b
                int r3 = r3.f53776b
                if (r2 != r3) goto L15
                r2 = 1
                return r2
            L15:
                r2 = 0
                return r2
        }

        public final int hashCode() {
                r2 = this;
                com.google.android.gms.internal.measurement.T3 r0 = r2.f53775a
                int r0 = java.lang.System.identityHashCode(r0)
                r1 = 65535(0xffff, float:9.1834E-41)
                int r0 = r0 * r1
                int r2 = r2.f53776b
                int r0 = r0 + r2
                return r0
        }
    }

    static {
            com.google.android.gms.internal.measurement.h3 r0 = new com.google.android.gms.internal.measurement.h3
            r1 = 0
            r0.<init>(r1)
            com.google.android.gms.internal.measurement.C4612h3.f53773c = r0
            return
    }

    public C4612h3() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f53774a = r0
            return
    }

    public C4612h3(int r1) {
            r0 = this;
            r0.<init>()
            java.util.Map r1 = java.util.Collections.EMPTY_MAP
            r0.f53774a = r1
            return
    }

    public final <ContainingType extends com.google.android.gms.internal.measurement.T3> com.google.android.gms.internal.measurement.AbstractC4695t3.f<ContainingType, ?> a(ContainingType r2, int r3) {
            r1 = this;
            com.google.android.gms.internal.measurement.h3$a r0 = new com.google.android.gms.internal.measurement.h3$a
            r0.<init>(r2, r3)
            java.util.Map<com.google.android.gms.internal.measurement.h3$a, com.google.android.gms.internal.measurement.t3$f<?, ?>> r1 = r1.f53774a
            java.lang.Object r1 = r1.get(r0)
            com.google.android.gms.internal.measurement.t3$f r1 = (com.google.android.gms.internal.measurement.AbstractC4695t3.f) r1
            return r1
    }
}
