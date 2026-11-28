package com.apple.android.music.settings2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f49577a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.settings2.fragment.u.a f49578a = null;

        static {
                com.apple.android.music.settings2.fragment.u$a r0 = new com.apple.android.music.settings2.fragment.u$a
                r0.<init>()
                com.apple.android.music.settings2.fragment.u.a.f49578a = r0
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
                r8 = this;
                r5 = r9
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r10 = (java.lang.Number) r10
                int r8 = r10.intValue()
                r8 = r8 & 3
                r9 = 2
                if (r8 != r9) goto L19
                boolean r8 = r5.j()
                if (r8 != 0) goto L15
                goto L19
            L15:
                r5.I()
                goto L26
            L19:
                Ba.C r0 = Ba.C.f988a
                r3 = 0
                r4 = 0
                r1 = 0
                r2 = 0
                r6 = 24576(0x6000, float:3.4438E-41)
                r7 = 15
                r0.a(r1, r2, r3, r4, r5, r6, r7)
            L26:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    static {
            com.apple.android.music.settings2.fragment.u$a r0 = com.apple.android.music.settings2.fragment.u.a.f49578a
            H0.h r1 = new H0.h
            r2 = -80369520(0xfffffffffb35a890, float:-9.432246E35)
            r3 = 0
            r1.<init>(r2, r0, r3)
            com.apple.android.music.settings2.fragment.u.f49577a = r1
            return
    }
}
