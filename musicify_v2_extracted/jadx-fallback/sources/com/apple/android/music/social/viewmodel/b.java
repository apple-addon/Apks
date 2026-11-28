package com.apple.android.music.social.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.apple.android.music.social.viewmodel.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.social.viewmodel.b.a f50510a = null;

        static {
                com.apple.android.music.social.viewmodel.b$a r0 = new com.apple.android.music.social.viewmodel.b$a
                r0.<init>()
                com.apple.android.music.social.viewmodel.b.a.f50510a = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0609b extends com.apple.android.music.social.viewmodel.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Exception f50511a;

        public C0609b(java.lang.Exception r1) {
                r0 = this;
                r0.<init>()
                r0.f50511a = r1
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                if (r1 != r2) goto L3
                goto L16
            L3:
                boolean r0 = r2 instanceof com.apple.android.music.social.viewmodel.b.C0609b
                if (r0 != 0) goto L8
                goto L14
            L8:
                com.apple.android.music.social.viewmodel.b$b r2 = (com.apple.android.music.social.viewmodel.b.C0609b) r2
                java.lang.Exception r1 = r1.f50511a
                java.lang.Exception r2 = r2.f50511a
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                if (r1 != 0) goto L16
            L14:
                r1 = 0
                return r1
            L16:
                r1 = 1
                return r1
        }

        public final int hashCode() {
                r0 = this;
                java.lang.Exception r0 = r0.f50511a
                if (r0 != 0) goto L6
                r0 = 0
                return r0
            L6:
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Error(error="
                r0.<init>(r1)
                java.lang.Exception r2 = r2.f50511a
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends com.apple.android.music.social.viewmodel.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.social.viewmodel.b.c f50512a = null;

        static {
                com.apple.android.music.social.viewmodel.b$c r0 = new com.apple.android.music.social.viewmodel.b$c
                r0.<init>()
                com.apple.android.music.social.viewmodel.b.c.f50512a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends com.apple.android.music.social.viewmodel.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<p079db.d> f50513a;

        public d(java.util.List<p079db.d> r1) {
                r0 = this;
                r0.<init>()
                r0.f50513a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.social.viewmodel.b.d
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.social.viewmodel.b$d r4 = (com.apple.android.music.social.viewmodel.b.d) r4
                java.util.List<db.d> r3 = r3.f50513a
                java.util.List<db.d> r4 = r4.f50513a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.util.List<db.d> r0 = r0.f50513a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Success(requests="
                r0.<init>(r1)
                java.util.List<db.d> r2 = r2.f50513a
                java.lang.String r1 = ")"
                java.lang.String r2 = G4.I.b(r0, r2, r1)
                return r2
        }
    }

    public b() {
            r0 = this;
            r0.<init>()
            return
    }
}
