package com.apple.android.music.settings2.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface c {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements com.apple.android.music.settings2.model.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.settings2.model.c.a f50002a = null;

        static {
                com.apple.android.music.settings2.model.c$a r0 = new com.apple.android.music.settings2.model.c$a
                r0.<init>()
                com.apple.android.music.settings2.model.c.a.f50002a = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof com.apple.android.music.settings2.model.c.a
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = -1678885984(0xffffffff9bee3ba0, float:-3.941233E-22)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Changed"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements com.apple.android.music.settings2.model.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.settings2.model.c.b f50003a = null;

        static {
                com.apple.android.music.settings2.model.c$b r0 = new com.apple.android.music.settings2.model.c$b
                r0.<init>()
                com.apple.android.music.settings2.model.c.b.f50003a = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof com.apple.android.music.settings2.model.c.b
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = -1675694426(0xffffffff9c1eeea6, float:-5.258626E-22)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Ended"
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0603c implements com.apple.android.music.settings2.model.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f50004a;

        public C0603c(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "partner"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f50004a = r2
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.settings2.model.c.C0603c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.settings2.model.c$c r4 = (com.apple.android.music.settings2.model.c.C0603c) r4
                java.lang.String r3 = r3.f50004a
                java.lang.String r4 = r4.f50004a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.lang.String r0 = r0.f50004a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "PartnerChanged(partner="
                r0.<init>(r1)
                java.lang.String r2 = r2.f50004a
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }
}
