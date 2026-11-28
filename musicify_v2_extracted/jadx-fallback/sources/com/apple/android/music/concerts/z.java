package com.apple.android.music.concerts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface z {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements com.apple.android.music.concerts.z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.concerts.z.a f42902a = null;

        static {
                com.apple.android.music.concerts.z$a r0 = new com.apple.android.music.concerts.z$a
                r0.<init>()
                com.apple.android.music.concerts.z.a.f42902a = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof com.apple.android.music.concerts.z.a
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = 309462407(0x12720587, float:7.636855E-28)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Empty"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements com.apple.android.music.concerts.z {
        public b() {
                r0 = this;
                r0.<init>()
                return
        }

        public final boolean equals(java.lang.Object r1) {
                r0 = this;
                if (r0 != r1) goto L3
                goto Le
            L3:
                boolean r0 = r1 instanceof com.apple.android.music.concerts.z.b
                if (r0 != 0) goto L9
                r0 = 0
                return r0
            L9:
                com.apple.android.music.concerts.z$b r1 = (com.apple.android.music.concerts.z.b) r1
                r1.getClass()
            Le:
                r0 = 1
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = 0
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Error(errors=null)"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements com.apple.android.music.concerts.z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Sb.B3<p200j8.C> f42903a;

        public c(Sb.B3<p200j8.C> r1) {
                r0 = this;
                r0.<init>()
                r0.f42903a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.concerts.z.c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.concerts.z$c r4 = (com.apple.android.music.concerts.z.c) r4
                Sb.B3<j8.C> r3 = r3.f42903a
                Sb.B3<j8.C> r4 = r4.f42903a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                Sb.B3<j8.C> r0 = r0.f42903a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Success(locationOptions="
                r0.<init>(r1)
                Sb.B3<j8.C> r2 = r2.f42903a
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }
}
