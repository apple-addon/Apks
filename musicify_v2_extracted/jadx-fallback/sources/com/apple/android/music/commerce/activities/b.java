package com.apple.android.music.commerce.activities;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f39982a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H0.h f39983b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.commerce.activities.b.a f39984a = null;

        static {
                com.apple.android.music.commerce.activities.b$a r0 = new com.apple.android.music.commerce.activities.b$a
                r0.<init>()
                com.apple.android.music.commerce.activities.b.a.f39984a = r0
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r1, java.lang.Integer r2) {
                r0 = this;
                z0.n r1 = (p506z0.InterfaceC6988n) r1
                java.lang.Number r2 = (java.lang.Number) r2
                int r0 = r2.intValue()
                r0 = r0 & 3
                r2 = 2
                if (r0 != r2) goto L18
                boolean r0 = r1.j()
                if (r0 != 0) goto L14
                goto L18
            L14:
                r1.I()
                goto L1c
            L18:
                r0 = 0
                Sb.C2171c4.a(r1, r0)
            L1c:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0480b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.commerce.activities.b.C0480b f39985a = null;

        static {
                com.apple.android.music.commerce.activities.b$b r0 = new com.apple.android.music.commerce.activities.b$b
                r0.<init>()
                com.apple.android.music.commerce.activities.b.C0480b.f39985a = r0
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r2 = this;
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r2 = r4.intValue()
                r2 = r2 & 3
                r4 = 2
                if (r2 != r4) goto L18
                boolean r2 = r3.j()
                if (r2 != 0) goto L14
                goto L18
            L14:
                r3.I()
                goto L21
            L18:
                H0.h r2 = com.apple.android.music.commerce.activities.b.f39982a
                r4 = 0
                r0 = 48
                r1 = 1
                p036bc.e.b(r4, r2, r3, r0, r1)
            L21:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    static {
            com.apple.android.music.commerce.activities.b$a r0 = com.apple.android.music.commerce.activities.b.a.f39984a
            H0.h r1 = new H0.h
            r2 = -140478073(0xfffffffff7a07987, float:-6.509628E33)
            r3 = 0
            r1.<init>(r2, r0, r3)
            com.apple.android.music.commerce.activities.b.f39982a = r1
            com.apple.android.music.commerce.activities.b$b r0 = com.apple.android.music.commerce.activities.b.C0480b.f39985a
            H0.h r1 = new H0.h
            r2 = -1472654887(0xffffffffa83911d9, float:-1.0273433E-14)
            r1.<init>(r2, r0, r3)
            com.apple.android.music.commerce.activities.b.f39983b = r1
            return
    }
}
