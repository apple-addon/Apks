package com.apple.android.music.radio2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f48148a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H0.h f48149b = null;

    /* JADX INFO: renamed from: com.apple.android.music.radio2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0560a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.radio2.a.C0560a f48150a = null;

        static {
                com.apple.android.music.radio2.a$a r0 = new com.apple.android.music.radio2.a$a
                r0.<init>()
                com.apple.android.music.radio2.a.C0560a.f48150a = r0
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.radio2.a.b f48151a = null;

        static {
                com.apple.android.music.radio2.a$b r0 = new com.apple.android.music.radio2.a$b
                r0.<init>()
                com.apple.android.music.radio2.a.b.f48151a = r0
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
                H0.h r2 = com.apple.android.music.radio2.a.f48148a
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
            com.apple.android.music.radio2.a$a r0 = com.apple.android.music.radio2.a.C0560a.f48150a
            H0.h r1 = new H0.h
            r2 = 1293799399(0x4d1dcfe7, float:1.65478E8)
            r3 = 0
            r1.<init>(r2, r0, r3)
            com.apple.android.music.radio2.a.f48148a = r1
            com.apple.android.music.radio2.a$b r0 = com.apple.android.music.radio2.a.b.f48151a
            H0.h r1 = new H0.h
            r2 = -1241982635(0xffffffffb5f8d955, float:-1.8540692E-6)
            r1.<init>(r2, r0, r3)
            com.apple.android.music.radio2.a.f48149b = r1
            return
    }
}
