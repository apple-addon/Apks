package com.apple.android.music.listennow;

/* JADX INFO: renamed from: com.apple.android.music.listennow.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3751a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f45214a = null;

    /* JADX INFO: renamed from: com.apple.android.music.listennow.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0539a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.listennow.C3751a.C0539a f45215a = null;

        static {
                com.apple.android.music.listennow.a$a r0 = new com.apple.android.music.listennow.a$a
                r0.<init>()
                com.apple.android.music.listennow.C3751a.C0539a.f45215a = r0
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
                Ba.C r2 = Ba.C.f988a
                r4 = 0
                r0 = 48
                r1 = 1
                r2.i(r4, r3, r0, r1)
            L21:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    static {
            com.apple.android.music.listennow.a$a r0 = com.apple.android.music.listennow.C3751a.C0539a.f45215a
            H0.h r1 = new H0.h
            r2 = -1925047983(0xffffffff8d421951, float:-5.981134E-31)
            r3 = 0
            r1.<init>(r2, r0, r3)
            com.apple.android.music.listennow.C3751a.f45214a = r1
            return
    }
}
