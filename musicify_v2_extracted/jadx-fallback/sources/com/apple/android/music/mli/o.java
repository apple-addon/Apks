package com.apple.android.music.mli;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface o {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements com.apple.android.music.mli.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.mli.o.a f45519a = null;

        static {
                com.apple.android.music.mli.o$a r0 = new com.apple.android.music.mli.o$a
                r0.<init>()
                com.apple.android.music.mli.o.a.f45519a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements com.apple.android.music.mli.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.mli.o.b f45520a = null;

        static {
                com.apple.android.music.mli.o$b r0 = new com.apple.android.music.mli.o$b
                r0.<init>()
                com.apple.android.music.mli.o.b.f45520a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements com.apple.android.music.mli.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f45521a;

        public c(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "sessionId"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f45521a = r2
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.mli.o.c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.mli.o$c r4 = (com.apple.android.music.mli.o.c) r4
                java.lang.String r3 = r3.f45521a
                java.lang.String r4 = r4.f45521a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.lang.String r0 = r0.f45521a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ShowProgressBanner(sessionId="
                r0.<init>(r1)
                java.lang.String r2 = r2.f45521a
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }
}
