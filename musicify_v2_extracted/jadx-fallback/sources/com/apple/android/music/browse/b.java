package com.apple.android.music.browse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f38361a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H0.h f38362b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.browse.b.a f38363a = null;

        static {
                com.apple.android.music.browse.b$a r0 = new com.apple.android.music.browse.b$a
                r0.<init>()
                com.apple.android.music.browse.b.a.f38363a = r0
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
                goto L42
            L19:
                Ba.C r0 = Ba.C.f988a
                r8 = -1121760821(0xffffffffbd2349cb, float:-0.039865296)
                r5.P(r8)
                java.lang.Object r8 = r5.A()
                z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
                if (r8 != r9) goto L32
                R4.b r8 = new R4.b
                r9 = 3
                r8.<init>(r9)
                r5.t(r8)
            L32:
                r2 = r8
                oi.a r2 = (p308oi.a) r2
                r5.J()
                r6 = 24624(0x6030, float:3.4506E-41)
                r7 = 13
                r1 = 0
                r3 = 0
                r4 = 0
                r0.a(r1, r2, r3, r4, r5, r6, r7)
            L42:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.browse.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0462b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.browse.b.C0462b f38364a = null;

        static {
                com.apple.android.music.browse.b$b r0 = new com.apple.android.music.browse.b$b
                r0.<init>()
                com.apple.android.music.browse.b.C0462b.f38364a = r0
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
                goto L1e
            L18:
                com.apple.android.music.browse.m r0 = com.apple.android.music.browse.m.f38382a
                r2 = 6
                r0.b(r1, r2)
            L1e:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    static {
            com.apple.android.music.browse.b$a r0 = com.apple.android.music.browse.b.a.f38363a
            H0.h r1 = new H0.h
            r2 = -1563848506(0xffffffffa2c990c6, float:-5.4634444E-18)
            r3 = 0
            r1.<init>(r2, r0, r3)
            com.apple.android.music.browse.b.f38361a = r1
            com.apple.android.music.browse.b$b r0 = com.apple.android.music.browse.b.C0462b.f38364a
            H0.h r1 = new H0.h
            r2 = -334666044(0xffffffffec0d66c4, float:-6.8377535E26)
            r1.<init>(r2, r0, r3)
            com.apple.android.music.browse.b.f38362b = r1
            return
    }
}
