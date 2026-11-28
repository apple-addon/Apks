package com.apple.android.music.common.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0508a extends com.apple.android.music.common.viewmodel.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Y8.a f42145a;

        public C0508a(Y8.a r1) {
                r0 = this;
                r0.<init>()
                r0.f42145a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.common.viewmodel.a.C0508a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.common.viewmodel.a$a r4 = (com.apple.android.music.common.viewmodel.a.C0508a) r4
                Y8.a r3 = r3.f42145a
                Y8.a r4 = r4.f42145a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                Y8.a r0 = r0.f42145a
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
                java.lang.String r1 = "AccountDisabledError(error="
                r0.<init>(r1)
                Y8.a r2 = r2.f42145a
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends com.apple.android.music.common.viewmodel.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f42146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f42147b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Y8.a f42148c;

        public b(java.lang.String r1, java.lang.String r2, Y8.a r3) {
                r0 = this;
                r0.<init>()
                r0.f42146a = r1
                r0.f42147b = r2
                r0.f42148c = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.common.viewmodel.a.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.common.viewmodel.a$b r5 = (com.apple.android.music.common.viewmodel.a.b) r5
                java.lang.String r1 = r5.f42146a
                java.lang.String r3 = r4.f42146a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.f42147b
                java.lang.String r3 = r5.f42147b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                Y8.a r4 = r4.f42148c
                Y8.a r5 = r5.f42148c
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L2d
                return r2
            L2d:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                r0 = 0
                java.lang.String r1 = r3.f42146a
                if (r1 != 0) goto L7
                r1 = r0
                goto Lb
            L7:
                int r1 = r1.hashCode()
            Lb:
                int r1 = r1 * 31
                java.lang.String r2 = r3.f42147b
                if (r2 != 0) goto L13
                r2 = r0
                goto L17
            L13:
                int r2 = r2.hashCode()
            L17:
                int r1 = r1 + r2
                int r1 = r1 * 31
                Y8.a r3 = r3.f42148c
                if (r3 != 0) goto L1f
                goto L23
            L1f:
                int r0 = r3.hashCode()
            L23:
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "AlreadyFamilyMember(title="
                r0.<init>(r1)
                java.lang.String r1 = r2.f42146a
                r0.append(r1)
                java.lang.String r1 = ", message="
                r0.append(r1)
                java.lang.String r1 = r2.f42147b
                r0.append(r1)
                java.lang.String r1 = ", error="
                r0.append(r1)
                Y8.a r2 = r2.f42148c
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends com.apple.android.music.common.viewmodel.a {
        public c() {
                r0 = this;
                r0.<init>()
                return
        }

        public final boolean equals(java.lang.Object r1) {
                r0 = this;
                if (r0 != r1) goto L3
                goto Le
            L3:
                boolean r0 = r1 instanceof com.apple.android.music.common.viewmodel.a.c
                if (r0 != 0) goto L9
                r0 = 0
                return r0
            L9:
                com.apple.android.music.common.viewmodel.a$c r1 = (com.apple.android.music.common.viewmodel.a.c) r1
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
                java.lang.String r0 = "FailedToGetAuthTokenError(error=null)"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends com.apple.android.music.common.viewmodel.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Y8.a f42149a;

        public d(Y8.a r1) {
                r0 = this;
                r0.<init>()
                r0.f42149a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.common.viewmodel.a.d
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.common.viewmodel.a$d r4 = (com.apple.android.music.common.viewmodel.a.d) r4
                Y8.a r3 = r3.f42149a
                Y8.a r4 = r4.f42149a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                Y8.a r0 = r0.f42149a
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
                java.lang.String r1 = "Hsa1NotSupportedError(error="
                r0.<init>(r1)
                Y8.a r2 = r2.f42149a
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends com.apple.android.music.common.viewmodel.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Y8.a f42150a;

        public e(Y8.a r1) {
                r0 = this;
                r0.<init>()
                r0.f42150a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.common.viewmodel.a.e
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.common.viewmodel.a$e r4 = (com.apple.android.music.common.viewmodel.a.e) r4
                Y8.a r3 = r3.f42150a
                Y8.a r4 = r4.f42150a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                Y8.a r0 = r0.f42150a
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
                java.lang.String r1 = "ICloudReauthFailedError(error="
                r0.<init>(r1)
                Y8.a r2 = r2.f42150a
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends com.apple.android.music.common.viewmodel.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Y8.a f42151a;

        public f(Y8.a r1) {
                r0 = this;
                r0.<init>()
                r0.f42151a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.common.viewmodel.a.f
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.common.viewmodel.a$f r4 = (com.apple.android.music.common.viewmodel.a.f) r4
                Y8.a r3 = r3.f42151a
                Y8.a r4 = r4.f42151a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                Y8.a r0 = r0.f42151a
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
                java.lang.String r1 = "ITunesPaymentInfoError(error="
                r0.<init>(r1)
                Y8.a r2 = r2.f42151a
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends com.apple.android.music.common.viewmodel.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f42152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f42153b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Y8.a f42154c;

        public g(java.lang.String r1, java.lang.String r2, Y8.a r3) {
                r0 = this;
                r0.<init>()
                r0.f42152a = r1
                r0.f42153b = r2
                r0.f42154c = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.common.viewmodel.a.g
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.common.viewmodel.a$g r5 = (com.apple.android.music.common.viewmodel.a.g) r5
                java.lang.String r1 = r5.f42152a
                java.lang.String r3 = r4.f42152a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.f42153b
                java.lang.String r3 = r5.f42153b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                Y8.a r4 = r4.f42154c
                Y8.a r5 = r5.f42154c
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L2d
                return r2
            L2d:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                r0 = 0
                java.lang.String r1 = r3.f42152a
                if (r1 != 0) goto L7
                r1 = r0
                goto Lb
            L7:
                int r1 = r1.hashCode()
            Lb:
                int r1 = r1 * 31
                java.lang.String r2 = r3.f42153b
                if (r2 != 0) goto L13
                r2 = r0
                goto L17
            L13:
                int r2 = r2.hashCode()
            L17:
                int r1 = r1 + r2
                int r1 = r1 * 31
                Y8.a r3 = r3.f42154c
                if (r3 != 0) goto L1f
                goto L23
            L1f:
                int r0 = r3.hashCode()
            L23:
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ShowErrorDialog(title="
                r0.<init>(r1)
                java.lang.String r1 = r2.f42152a
                r0.append(r1)
                java.lang.String r1 = ", message="
                r0.append(r1)
                java.lang.String r1 = r2.f42153b
                r0.append(r1)
                java.lang.String r1 = ", error="
                r0.append(r1)
                Y8.a r2 = r2.f42154c
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends com.apple.android.music.common.viewmodel.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Y8.a f42155a;

        public h(Y8.a r1) {
                r0 = this;
                r0.<init>()
                r0.f42155a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.common.viewmodel.a.h
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.common.viewmodel.a$h r4 = (com.apple.android.music.common.viewmodel.a.h) r4
                Y8.a r3 = r3.f42155a
                Y8.a r4 = r4.f42155a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                Y8.a r0 = r0.f42155a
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
                java.lang.String r1 = "WrongCredentialsError(error="
                r0.<init>(r1)
                Y8.a r2 = r2.f42155a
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
