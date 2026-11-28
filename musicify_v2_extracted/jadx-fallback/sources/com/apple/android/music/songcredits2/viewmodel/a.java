package com.apple.android.music.songcredits2.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface a {

    /* JADX INFO: renamed from: com.apple.android.music.songcredits2.viewmodel.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0611a implements com.apple.android.music.songcredits2.viewmodel.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<com.apple.android.music.mediaapi.models.Error> f50548a;

        public C0611a(java.util.List<com.apple.android.music.mediaapi.models.Error> r1) {
                r0 = this;
                r0.<init>()
                r0.f50548a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.songcredits2.viewmodel.a.C0611a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.songcredits2.viewmodel.a$a r4 = (com.apple.android.music.songcredits2.viewmodel.a.C0611a) r4
                java.util.List<com.apple.android.music.mediaapi.models.Error> r3 = r3.f50548a
                java.util.List<com.apple.android.music.mediaapi.models.Error> r4 = r4.f50548a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.util.List<com.apple.android.music.mediaapi.models.Error> r0 = r0.f50548a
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
                java.util.List<com.apple.android.music.mediaapi.models.Error> r2 = r2.f50548a
                java.lang.String r1 = ")"
                java.lang.String r2 = G4.I.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements com.apple.android.music.songcredits2.viewmodel.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.songcredits2.viewmodel.a.b f50549a = null;

        static {
                com.apple.android.music.songcredits2.viewmodel.a$b r0 = new com.apple.android.music.songcredits2.viewmodel.a$b
                r0.<init>()
                com.apple.android.music.songcredits2.viewmodel.a.b.f50549a = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof com.apple.android.music.songcredits2.viewmodel.a.b
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = 1133094344(0x4389a5c8, float:275.29517)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Loading"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements com.apple.android.music.songcredits2.viewmodel.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p183ib.d f50550a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f50551b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.ArrayList f50552c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f50553d;

        public c(p183ib.d r1, boolean r2, java.util.ArrayList r3, java.lang.String r4) {
                r0 = this;
                r0.<init>()
                r0.f50550a = r1
                r0.f50551b = r2
                r0.f50552c = r3
                r0.f50553d = r4
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L33
            L3:
                boolean r0 = r3 instanceof com.apple.android.music.songcredits2.viewmodel.a.c
                if (r0 != 0) goto L8
                goto L31
            L8:
                com.apple.android.music.songcredits2.viewmodel.a$c r3 = (com.apple.android.music.songcredits2.viewmodel.a.c) r3
                ib.d r0 = r3.f50550a
                ib.d r1 = r2.f50550a
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L15
                goto L31
            L15:
                boolean r0 = r2.f50551b
                boolean r1 = r3.f50551b
                if (r0 == r1) goto L1c
                goto L31
            L1c:
                java.util.ArrayList r0 = r2.f50552c
                java.util.ArrayList r1 = r3.f50552c
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L27
                goto L31
            L27:
                java.lang.String r2 = r2.f50553d
                java.lang.String r3 = r3.f50553d
                boolean r2 = r2.equals(r3)
                if (r2 != 0) goto L33
            L31:
                r2 = 0
                return r2
            L33:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r3 = this;
                ib.d r0 = r3.f50550a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                boolean r2 = r3.f50551b
                int r0 = F9.j.b(r0, r1, r2)
                java.util.ArrayList r2 = r3.f50552c
                int r2 = r2.hashCode()
                int r2 = r2 + r0
                int r2 = r2 * r1
                java.lang.String r3 = r3.f50553d
                int r3 = r3.hashCode()
                int r3 = r3 + r2
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Success(headerData="
                r0.<init>(r1)
                ib.d r1 = r2.f50550a
                r0.append(r1)
                java.lang.String r1 = ", hasLyrics="
                r0.append(r1)
                boolean r1 = r2.f50551b
                r0.append(r1)
                java.lang.String r1 = ", creditSections="
                r0.append(r1)
                java.util.ArrayList r1 = r2.f50552c
                r0.append(r1)
                java.lang.String r1 = ", songId="
                r0.append(r1)
                java.lang.String r2 = r2.f50553d
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }
}
