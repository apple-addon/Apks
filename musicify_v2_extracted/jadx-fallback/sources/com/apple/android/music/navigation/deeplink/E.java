package com.apple.android.music.navigation.deeplink;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.apple.android.music.navigation.deeplink.E f45573a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f45574a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f45575b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.apple.android.music.model.CollectionItemView f45576c;

        public a(java.lang.String r1, java.lang.String r2, com.apple.android.music.model.CollectionItemView r3) {
                r0 = this;
                r0.<init>()
                r0.f45574a = r1
                r0.f45575b = r2
                r0.f45576c = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.navigation.deeplink.E.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.navigation.deeplink.E$a r5 = (com.apple.android.music.navigation.deeplink.E.a) r5
                java.lang.String r1 = r5.f45574a
                java.lang.String r3 = r4.f45574a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.f45575b
                java.lang.String r3 = r5.f45575b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                com.apple.android.music.model.CollectionItemView r4 = r4.f45576c
                com.apple.android.music.model.CollectionItemView r5 = r5.f45576c
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L2d
                return r2
            L2d:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                java.lang.String r0 = r3.f45574a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                java.lang.String r2 = r3.f45575b
                int r0 = J3.C.a(r0, r1, r2)
                com.apple.android.music.model.CollectionItemView r3 = r3.f45576c
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ParentAlbum(id="
                r0.<init>(r1)
                java.lang.String r1 = r2.f45574a
                r0.append(r1)
                java.lang.String r1 = ", href="
                r0.append(r1)
                java.lang.String r1 = r2.f45575b
                r0.append(r1)
                java.lang.String r1 = ", song="
                r0.append(r1)
                com.apple.android.music.model.CollectionItemView r2 = r2.f45576c
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    static {
            com.apple.android.music.navigation.deeplink.E r0 = new com.apple.android.music.navigation.deeplink.E
            r0.<init>()
            com.apple.android.music.navigation.deeplink.E.f45573a = r0
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.navigation.deeplink.E> r1 = com.apple.android.music.navigation.deeplink.E.class
            vi.d r0 = r0.b(r1)
            r0.i()
            return
    }

    public E() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.Object a(java.lang.String r5, androidx.fragment.app.ActivityC2871t r6, p150gi.c r7) {
            r4 = this;
            boolean r0 = r7 instanceof com.apple.android.music.navigation.deeplink.G
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.navigation.deeplink.G r0 = (com.apple.android.music.navigation.deeplink.G) r0
            int r1 = r0.f45582c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f45582c = r1
            goto L18
        L13:
            com.apple.android.music.navigation.deeplink.G r0 = new com.apple.android.music.navigation.deeplink.G
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r4 = r0.f45580a
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f45582c
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L30
            if (r1 != r2) goto L28
            p020ai.r.b(r4)     // Catch: java.util.concurrent.CancellationException -> L46 java.lang.Throwable -> L48
            goto L43
        L28:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L30:
            p020ai.r.b(r4)
            com.apple.android.music.navigation.deeplink.H r4 = new com.apple.android.music.navigation.deeplink.H     // Catch: java.util.concurrent.CancellationException -> L46 java.lang.Throwable -> L48 java.lang.Throwable -> L48
            r4.<init>(r5, r6, r3)     // Catch: java.util.concurrent.CancellationException -> L46 java.lang.Throwable -> L48 java.lang.Throwable -> L48
            r0.f45582c = r2     // Catch: java.util.concurrent.CancellationException -> L46 java.lang.Throwable -> L48 java.lang.Throwable -> L48
            r5 = 30000(0x7530, double:1.4822E-319)
            java.lang.Object r4 = Nj.S0.b(r5, r4, r0)     // Catch: java.util.concurrent.CancellationException -> L46 java.lang.Throwable -> L48 java.lang.Throwable -> L48
            if (r4 != r7) goto L43
            return r7
        L43:
            com.apple.android.music.navigation.deeplink.E$a r4 = (com.apple.android.music.navigation.deeplink.E.a) r4     // Catch: java.util.concurrent.CancellationException -> L46 java.lang.Throwable -> L48 java.lang.Throwable -> L48
            return r4
        L46:
            r4 = move-exception
            throw r4
        L48:
            return r3
    }
}
