package com.apple.android.music.room2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface b {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements com.apple.android.music.room2.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<com.apple.android.music.mediaapi.models.Error> f48692a;

        public a(java.util.List<com.apple.android.music.mediaapi.models.Error> r1) {
                r0 = this;
                r0.<init>()
                r0.f48692a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.room2.b.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.room2.b$a r4 = (com.apple.android.music.room2.b.a) r4
                java.util.List<com.apple.android.music.mediaapi.models.Error> r3 = r3.f48692a
                java.util.List<com.apple.android.music.mediaapi.models.Error> r4 = r4.f48692a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.util.List<com.apple.android.music.mediaapi.models.Error> r0 = r0.f48692a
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
                java.lang.String r1 = "Error(errors="
                r0.<init>(r1)
                java.util.List<com.apple.android.music.mediaapi.models.Error> r2 = r2.f48692a
                java.lang.String r1 = ")"
                java.lang.String r2 = G4.I.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0566b implements com.apple.android.music.room2.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.room2.b.C0566b f48693a = null;

        static {
                com.apple.android.music.room2.b$b r0 = new com.apple.android.music.room2.b$b
                r0.<init>()
                com.apple.android.music.room2.b.C0566b.f48693a = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof com.apple.android.music.room2.b.C0566b
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = 956853264(0x39086c10, float:1.3010227E-4)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Loading"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements com.apple.android.music.room2.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f48694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f48695b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f48696c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f48697d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.lang.String f48698e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f48699f;

        public c(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r5, java.lang.String r6, boolean r7) {
                r1 = this;
                java.lang.String r0 = "entities"
                kotlin.jvm.internal.l.g(r5, r0)
                r1.<init>()
                r1.f48694a = r2
                r1.f48695b = r3
                r1.f48696c = r4
                r1.f48697d = r5
                r1.f48698e = r6
                r1.f48699f = r7
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.room2.b.c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.room2.b$c r5 = (com.apple.android.music.room2.b.c) r5
                java.lang.String r1 = r5.f48694a
                java.lang.String r3 = r4.f48694a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.f48695b
                java.lang.String r3 = r5.f48695b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                java.lang.String r1 = r4.f48696c
                java.lang.String r3 = r5.f48696c
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L2d
                return r2
            L2d:
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r4.f48697d
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r3 = r5.f48697d
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L38
                return r2
            L38:
                java.lang.String r1 = r4.f48698e
                java.lang.String r3 = r5.f48698e
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L43
                return r2
            L43:
                boolean r4 = r4.f48699f
                boolean r5 = r5.f48699f
                if (r4 == r5) goto L4a
                return r2
            L4a:
                return r0
        }

        public final int hashCode() {
                r4 = this;
                r0 = 0
                java.lang.String r1 = r4.f48694a
                if (r1 != 0) goto L7
                r1 = r0
                goto Lb
            L7:
                int r1 = r1.hashCode()
            Lb:
                r2 = 31
                int r1 = r1 * r2
                java.lang.String r3 = r4.f48695b
                if (r3 != 0) goto L14
                r3 = r0
                goto L18
            L14:
                int r3 = r3.hashCode()
            L18:
                int r1 = r1 + r3
                int r1 = r1 * r2
                java.lang.String r3 = r4.f48696c
                if (r3 != 0) goto L20
                r3 = r0
                goto L24
            L20:
                int r3 = r3.hashCode()
            L24:
                int r1 = r1 + r3
                int r1 = r1 * r2
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r3 = r4.f48697d
                int r1 = F9.i.d(r1, r2, r3)
                java.lang.String r3 = r4.f48698e
                if (r3 != 0) goto L31
                goto L35
            L31:
                int r0 = r3.hashCode()
            L35:
                int r1 = r1 + r0
                int r1 = r1 * r2
                boolean r4 = r4.f48699f
                int r4 = java.lang.Boolean.hashCode(r4)
                int r4 = r4 + r1
                return r4
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Success(actionbarTitle="
                r0.<init>(r1)
                java.lang.String r1 = r2.f48694a
                r0.append(r1)
                java.lang.String r1 = ", headerTitle="
                r0.append(r1)
                java.lang.String r1 = r2.f48695b
                r0.append(r1)
                java.lang.String r1 = ", headerSubtitle="
                r0.append(r1)
                java.lang.String r1 = r2.f48696c
                r0.append(r1)
                java.lang.String r1 = ", entities="
                r0.append(r1)
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r2.f48697d
                r0.append(r1)
                java.lang.String r1 = ", roomId="
                r0.append(r1)
                java.lang.String r1 = r2.f48698e
                r0.append(r1)
                java.lang.String r1 = ", isMixedContent="
                r0.append(r1)
                boolean r2 = r2.f48699f
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
                return r2
        }
    }
}
