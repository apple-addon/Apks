package com.apple.android.music.social.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.apple.android.music.social.viewmodel.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f50514a;

        public a(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r1) {
                r0 = this;
                r0.<init>()
                r0.f50514a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.social.viewmodel.c.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.social.viewmodel.c$a r4 = (com.apple.android.music.social.viewmodel.c.a) r4
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r3 = r3.f50514a
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r4 = r4.f50514a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.f50514a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Content(entities="
                r0.<init>(r1)
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r2 = r2.f50514a
                java.lang.String r1 = ")"
                java.lang.String r2 = G4.I.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends com.apple.android.music.social.viewmodel.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.social.viewmodel.c.b f50515a = null;

        static {
                com.apple.android.music.social.viewmodel.c$b r0 = new com.apple.android.music.social.viewmodel.c$b
                r0.<init>()
                com.apple.android.music.social.viewmodel.c.b.f50515a = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0610c extends com.apple.android.music.social.viewmodel.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Exception f50516a;

        public C0610c(java.lang.Exception r1) {
                r0 = this;
                r0.<init>()
                r0.f50516a = r1
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                if (r1 != r2) goto L3
                goto L16
            L3:
                boolean r0 = r2 instanceof com.apple.android.music.social.viewmodel.c.C0610c
                if (r0 != 0) goto L8
                goto L14
            L8:
                com.apple.android.music.social.viewmodel.c$c r2 = (com.apple.android.music.social.viewmodel.c.C0610c) r2
                java.lang.Exception r1 = r1.f50516a
                java.lang.Exception r2 = r2.f50516a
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
                java.lang.Exception r0 = r0.f50516a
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
                java.lang.Exception r2 = r2.f50516a
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends com.apple.android.music.social.viewmodel.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.social.viewmodel.c.d f50517a = null;

        static {
                com.apple.android.music.social.viewmodel.c$d r0 = new com.apple.android.music.social.viewmodel.c$d
                r0.<init>()
                com.apple.android.music.social.viewmodel.c.d.f50517a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends com.apple.android.music.social.viewmodel.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<p079db.g> f50518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f50519b;

        public e(java.util.List<p079db.g> r1, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r2) {
                r0 = this;
                r0.<init>()
                r0.f50518a = r1
                r0.f50519b = r2
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.social.viewmodel.c.e
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.social.viewmodel.c$e r5 = (com.apple.android.music.social.viewmodel.c.e) r5
                java.util.List<db.g> r1 = r5.f50518a
                java.util.List<db.g> r3 = r4.f50518a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r4 = r4.f50519b
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r5 = r5.f50519b
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                java.util.List<db.g> r0 = r1.f50518a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r1.f50519b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "People(people="
                r0.<init>(r1)
                java.util.List<db.g> r1 = r2.f50518a
                r0.append(r1)
                java.lang.String r1 = ", entities="
                r0.append(r1)
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r2 = r2.f50519b
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    public c() {
            r0 = this;
            r0.<init>()
            return
    }
}
