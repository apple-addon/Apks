package com.apple.android.music.icloud2.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0525a extends com.apple.android.music.icloud2.model.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.icloud2.model.a.C0525a f43577a = null;

        static {
                com.apple.android.music.icloud2.model.a$a r0 = new com.apple.android.music.icloud2.model.a$a
                r0.<init>()
                com.apple.android.music.icloud2.model.a.C0525a.f43577a = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof com.apple.android.music.icloud2.model.a.C0525a
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = -14235720(0xffffffffff26c7b8, float:-2.2168885E38)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "AddMember"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends com.apple.android.music.icloud2.model.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f43578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f43579b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f43580c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f43581d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.lang.String f43582e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember f43583f;

        public b(long r2, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r8) {
                r1 = this;
                java.lang.String r0 = "displayName"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "subtitle"
                kotlin.jvm.internal.l.g(r5, r0)
                java.lang.String r0 = "initials"
                kotlin.jvm.internal.l.g(r6, r0)
                r1.<init>()
                r1.f43578a = r2
                r1.f43579b = r4
                r1.f43580c = r5
                r1.f43581d = r6
                r1.f43582e = r7
                r1.f43583f = r8
                return
        }

        public final boolean equals(java.lang.Object r8) {
                r7 = this;
                r0 = 1
                if (r7 != r8) goto L4
                return r0
            L4:
                boolean r1 = r8 instanceof com.apple.android.music.icloud2.model.a.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.icloud2.model.a$b r8 = (com.apple.android.music.icloud2.model.a.b) r8
                long r3 = r8.f43578a
                long r5 = r7.f43578a
                int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                if (r1 == 0) goto L15
                return r2
            L15:
                java.lang.String r1 = r7.f43579b
                java.lang.String r3 = r8.f43579b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L20
                return r2
            L20:
                java.lang.String r1 = r7.f43580c
                java.lang.String r3 = r8.f43580c
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L2b
                return r2
            L2b:
                java.lang.String r1 = r7.f43581d
                java.lang.String r3 = r8.f43581d
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L36
                return r2
            L36:
                java.lang.String r1 = r7.f43582e
                java.lang.String r3 = r8.f43582e
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L41
                return r2
            L41:
                com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r7 = r7.f43583f
                com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r8 = r8.f43583f
                boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
                if (r7 != 0) goto L4c
                return r2
            L4c:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                long r0 = r3.f43578a
                int r0 = java.lang.Long.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                java.lang.String r2 = r3.f43579b
                int r0 = J3.C.a(r0, r1, r2)
                java.lang.String r2 = r3.f43580c
                int r0 = J3.C.a(r0, r1, r2)
                java.lang.String r2 = r3.f43581d
                int r0 = J3.C.a(r0, r1, r2)
                java.lang.String r2 = r3.f43582e
                if (r2 != 0) goto L21
                r2 = 0
                goto L25
            L21:
                int r2 = r2.hashCode()
            L25:
                int r0 = r0 + r2
                int r0 = r0 * r1
                com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r3 = r3.f43583f
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Member(dsid="
                r0.<init>(r1)
                long r1 = r3.f43578a
                r0.append(r1)
                java.lang.String r1 = ", displayName="
                r0.append(r1)
                java.lang.String r1 = r3.f43579b
                r0.append(r1)
                java.lang.String r1 = ", subtitle="
                r0.append(r1)
                java.lang.String r1 = r3.f43580c
                r0.append(r1)
                java.lang.String r1 = ", initials="
                r0.append(r1)
                java.lang.String r1 = r3.f43581d
                r0.append(r1)
                java.lang.String r1 = ", profileImageUrl="
                r0.append(r1)
                java.lang.String r1 = r3.f43582e
                r0.append(r1)
                java.lang.String r1 = ", member="
                r0.append(r1)
                com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r3 = r3.f43583f
                r0.append(r3)
                java.lang.String r3 = ")"
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends com.apple.android.music.icloud2.model.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f43584a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f43585b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f43586c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final com.apple.android.music.storeapi.model.responses.icloud.InvitationsFromFamily f43587d;

        public c(java.lang.String r2, java.lang.String r3, java.lang.String r4, com.apple.android.music.storeapi.model.responses.icloud.InvitationsFromFamily r5) {
                r1 = this;
                java.lang.String r0 = "initials"
                kotlin.jvm.internal.l.g(r4, r0)
                r1.<init>()
                r1.f43584a = r2
                r1.f43585b = r3
                r1.f43586c = r4
                r1.f43587d = r5
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.icloud2.model.a.c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.icloud2.model.a$c r5 = (com.apple.android.music.icloud2.model.a.c) r5
                java.lang.String r1 = r5.f43584a
                java.lang.String r3 = r4.f43584a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.f43585b
                java.lang.String r3 = r5.f43585b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                java.lang.String r1 = r4.f43586c
                java.lang.String r3 = r5.f43586c
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L2d
                return r2
            L2d:
                com.apple.android.music.storeapi.model.responses.icloud.InvitationsFromFamily r4 = r4.f43587d
                com.apple.android.music.storeapi.model.responses.icloud.InvitationsFromFamily r5 = r5.f43587d
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L38
                return r2
            L38:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                java.lang.String r0 = r3.f43584a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                java.lang.String r2 = r3.f43585b
                int r0 = J3.C.a(r0, r1, r2)
                java.lang.String r2 = r3.f43586c
                int r0 = J3.C.a(r0, r1, r2)
                com.apple.android.music.storeapi.model.responses.icloud.InvitationsFromFamily r3 = r3.f43587d
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "PendingInvite(email="
                r0.<init>(r1)
                java.lang.String r1 = r2.f43584a
                r0.append(r1)
                java.lang.String r1 = ", statusText="
                r0.append(r1)
                java.lang.String r1 = r2.f43585b
                r0.append(r1)
                java.lang.String r1 = ", initials="
                r0.append(r1)
                java.lang.String r1 = r2.f43586c
                r0.append(r1)
                java.lang.String r1 = ", invitation="
                r0.append(r1)
                com.apple.android.music.storeapi.model.responses.icloud.InvitationsFromFamily r2 = r2.f43587d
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
