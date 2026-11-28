package p013ab;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: ab.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0333a extends p013ab.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f28930a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f28931b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f28932c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f28933d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.lang.String f28934e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.lang.String f28935f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final com.apple.android.music.model.SocialProfileStatus f28936g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f28937h;

        public C0333a(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, com.apple.android.music.model.SocialProfileStatus r8, boolean r9) {
                r1 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "followStatus"
                kotlin.jvm.internal.l.g(r8, r0)
                r1.<init>()
                r1.f28930a = r2
                r1.f28931b = r3
                r1.f28932c = r4
                r1.f28933d = r5
                r1.f28934e = r6
                r1.f28935f = r7
                r1.f28936g = r8
                r1.f28937h = r9
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof p013ab.a.C0333a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                ab.a$a r5 = (p013ab.a.C0333a) r5
                java.lang.String r1 = r5.f28930a
                java.lang.String r3 = r4.f28930a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.f28931b
                java.lang.String r3 = r5.f28931b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                java.lang.String r1 = r4.f28932c
                java.lang.String r3 = r5.f28932c
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L2d
                return r2
            L2d:
                java.lang.String r1 = r4.f28933d
                java.lang.String r3 = r5.f28933d
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L38
                return r2
            L38:
                java.lang.String r1 = r4.f28934e
                java.lang.String r3 = r5.f28934e
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L43
                return r2
            L43:
                java.lang.String r1 = r4.f28935f
                java.lang.String r3 = r5.f28935f
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L4e
                return r2
            L4e:
                com.apple.android.music.model.SocialProfileStatus r1 = r4.f28936g
                com.apple.android.music.model.SocialProfileStatus r3 = r5.f28936g
                if (r1 == r3) goto L55
                return r2
            L55:
                boolean r4 = r4.f28937h
                boolean r5 = r5.f28937h
                if (r4 == r5) goto L5c
                return r2
            L5c:
                return r0
        }

        public final int hashCode() {
                r4 = this;
                java.lang.String r0 = r4.f28930a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                java.lang.String r2 = r4.f28931b
                int r0 = J3.C.a(r0, r1, r2)
                java.lang.String r2 = r4.f28932c
                int r0 = J3.C.a(r0, r1, r2)
                r2 = 0
                java.lang.String r3 = r4.f28933d
                if (r3 != 0) goto L1c
                r3 = r2
                goto L20
            L1c:
                int r3 = r3.hashCode()
            L20:
                int r0 = r0 + r3
                int r0 = r0 * r1
                java.lang.String r3 = r4.f28934e
                if (r3 != 0) goto L28
                r3 = r2
                goto L2c
            L28:
                int r3 = r3.hashCode()
            L2c:
                int r0 = r0 + r3
                int r0 = r0 * r1
                java.lang.String r3 = r4.f28935f
                if (r3 != 0) goto L33
                goto L37
            L33:
                int r2 = r3.hashCode()
            L37:
                int r0 = r0 + r2
                int r0 = r0 * r1
                com.apple.android.music.model.SocialProfileStatus r2 = r4.f28936g
                int r2 = r2.hashCode()
                int r2 = r2 + r0
                int r2 = r2 * r1
                boolean r4 = r4.f28937h
                int r4 = java.lang.Boolean.hashCode(r4)
                int r4 = r4 + r2
                return r4
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Contact(key="
                r0.<init>(r1)
                java.lang.String r1 = r2.f28930a
                r0.append(r1)
                java.lang.String r1 = ", id="
                r0.append(r1)
                java.lang.String r1 = r2.f28931b
                r0.append(r1)
                java.lang.String r1 = ", name="
                r0.append(r1)
                java.lang.String r1 = r2.f28932c
                r0.append(r1)
                java.lang.String r1 = ", email="
                r0.append(r1)
                java.lang.String r1 = r2.f28933d
                r0.append(r1)
                java.lang.String r1 = ", subtitle="
                r0.append(r1)
                java.lang.String r1 = r2.f28934e
                r0.append(r1)
                java.lang.String r1 = ", imageUrl="
                r0.append(r1)
                java.lang.String r1 = r2.f28935f
                r0.append(r1)
                java.lang.String r1 = ", followStatus="
                r0.append(r1)
                com.apple.android.music.model.SocialProfileStatus r1 = r2.f28936g
                r0.append(r1)
                java.lang.String r1 = ", isPrivate="
                r0.append(r1)
                boolean r2 = r2.f28937h
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p013ab.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f28938a;

        public b(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "text"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f28938a = r2
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof ab.a.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                ab.a$b r4 = (ab.a.b) r4
                java.lang.String r3 = r3.f28938a
                java.lang.String r4 = r4.f28938a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.lang.String r0 = r0.f28938a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "SectionHeader(text="
                r0.<init>(r1)
                java.lang.String r2 = r2.f28938a
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }

    public a() {
            r0 = this;
            r0.<init>()
            return
    }
}
