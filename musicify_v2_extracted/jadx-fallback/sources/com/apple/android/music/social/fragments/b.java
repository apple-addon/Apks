package com.apple.android.music.social.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f50096a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.social.fragments.b.a f50097a = null;

        static {
                com.apple.android.music.social.fragments.b$a r0 = new com.apple.android.music.social.fragments.b$a
                r0.<init>()
                com.apple.android.music.social.fragments.b.a.f50097a = r0
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
                r9 = this;
                r6 = r10
                z0.n r6 = (p506z0.InterfaceC6988n) r6
                java.lang.Number r11 = (java.lang.Number) r11
                int r9 = r11.intValue()
                r9 = r9 & 3
                r10 = 2
                if (r9 != r10) goto L19
                boolean r9 = r6.j()
                if (r9 != 0) goto L15
                goto L19
            L15:
                r6.I()
                goto L2b
            L19:
                r9 = 2132019822(0x7f140a6e, float:1.967799E38)
                java.lang.String r1 = O1.q.s(r6, r9)
                r7 = 0
                r8 = 29
                r0 = 0
                r2 = 0
                r3 = 0
                r5 = 0
                p014ac.e.a(r0, r1, r2, r3, r5, r6, r7, r8)
            L2b:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    static {
            com.apple.android.music.social.fragments.b$a r0 = com.apple.android.music.social.fragments.b.a.f50097a
            H0.h r1 = new H0.h
            r2 = 557958728(0x2141c648, float:6.5653367E-19)
            r3 = 0
            r1.<init>(r2, r0, r3)
            com.apple.android.music.social.fragments.b.f50096a = r1
            return
    }
}
