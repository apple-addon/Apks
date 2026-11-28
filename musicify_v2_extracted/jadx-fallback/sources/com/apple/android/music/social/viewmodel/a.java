package com.apple.android.music.social.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0608a extends com.apple.android.music.social.viewmodel.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Throwable f50507a;

        public C0608a(java.lang.Throwable r1) {
                r0 = this;
                r0.<init>()
                r0.f50507a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.social.viewmodel.a.C0608a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.social.viewmodel.a$a r4 = (com.apple.android.music.social.viewmodel.a.C0608a) r4
                java.lang.Throwable r3 = r3.f50507a
                java.lang.Throwable r4 = r4.f50507a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.lang.Throwable r0 = r0.f50507a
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
                java.lang.Throwable r2 = r2.f50507a
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends com.apple.android.music.social.viewmodel.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.social.viewmodel.a.b f50508a = null;

        static {
                com.apple.android.music.social.viewmodel.a$b r0 = new com.apple.android.music.social.viewmodel.a$b
                r0.<init>()
                com.apple.android.music.social.viewmodel.a.b.f50508a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends com.apple.android.music.social.viewmodel.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p079db.b f50509a;

        public c(p079db.b r1) {
                r0 = this;
                r0.<init>()
                r0.f50509a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.social.viewmodel.a.c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.social.viewmodel.a$c r4 = (com.apple.android.music.social.viewmodel.a.c) r4
                db.b r3 = r3.f50509a
                db.b r4 = r4.f50509a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                db.b r0 = r0.f50509a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Success(data="
                r0.<init>(r1)
                db.b r2 = r2.f50509a
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    public a() {
            r0 = this;
            r0.<init>()
            return
    }
}
