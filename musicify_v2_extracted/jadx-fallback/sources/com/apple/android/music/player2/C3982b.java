package com.apple.android.music.player2;

/* JADX INFO: renamed from: com.apple.android.music.player2.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3982b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f47372a = null;

    /* JADX INFO: renamed from: com.apple.android.music.player2.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<p446w0.M4, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.player2.C3982b.a f47373a = null;

        static {
                com.apple.android.music.player2.b$a r0 = new com.apple.android.music.player2.b$a
                r0.<init>()
                com.apple.android.music.player2.C3982b.a.f47373a = r0
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(p446w0.M4 r1, p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
                r0 = this;
                w0.M4 r1 = (p446w0.M4) r1
                z0.n r2 = (p506z0.InterfaceC6988n) r2
                java.lang.Number r3 = (java.lang.Number) r3
                int r0 = r3.intValue()
                java.lang.String r3 = "it"
                kotlin.jvm.internal.l.g(r1, r3)
                r0 = r0 & 17
                r1 = 16
                if (r0 != r1) goto L1f
                boolean r0 = r2.j()
                if (r0 != 0) goto L1c
                goto L1f
            L1c:
                r2.I()
            L1f:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    static {
            com.apple.android.music.player2.b$a r0 = com.apple.android.music.player2.C3982b.a.f47373a
            H0.h r1 = new H0.h
            r2 = 219658699(0xd17b9cb, float:4.6754108E-31)
            r3 = 0
            r1.<init>(r2, r0, r3)
            com.apple.android.music.player2.C3982b.f47372a = r1
            return
    }
}
