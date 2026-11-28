package com.apple.android.music.settings2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f49559a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H0.h f49560b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.settings2.fragment.o.a f49561a = null;

        static {
                com.apple.android.music.settings2.fragment.o$a r0 = new com.apple.android.music.settings2.fragment.o$a
                r0.<init>()
                com.apple.android.music.settings2.fragment.o.a.f49561a = r0
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
                r6 = this;
                U.d r7 = (U.InterfaceC2404d) r7
                r3 = r8
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r9 = (java.lang.Number) r9
                int r6 = r9.intValue()
                java.lang.String r8 = "$this$item"
                kotlin.jvm.internal.l.g(r7, r8)
                r6 = r6 & 17
                r7 = 16
                if (r6 != r7) goto L21
                boolean r6 = r3.j()
                if (r6 != 0) goto L1d
                goto L21
            L1d:
                r3.I()
                goto L31
            L21:
                Ba.C r0 = Ba.C.f988a
                r6 = 2132017497(0x7f140159, float:1.9673274E38)
                java.lang.String r1 = O1.q.s(r3, r6)
                r2 = 0
                r4 = 384(0x180, float:5.38E-43)
                r5 = 2
                r0.d(r1, r2, r3, r4, r5)
            L31:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.settings2.fragment.o.b f49562a = null;

        static {
                com.apple.android.music.settings2.fragment.o$b r0 = new com.apple.android.music.settings2.fragment.o$b
                r0.<init>()
                com.apple.android.music.settings2.fragment.o.b.f49562a = r0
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
            com.apple.android.music.settings2.fragment.o$a r0 = com.apple.android.music.settings2.fragment.o.a.f49561a
            H0.h r1 = new H0.h
            r2 = -1089481899(0xffffffffbf0fd355, float:-0.5618184)
            r3 = 0
            r1.<init>(r2, r0, r3)
            com.apple.android.music.settings2.fragment.o.f49559a = r1
            com.apple.android.music.settings2.fragment.o$b r0 = com.apple.android.music.settings2.fragment.o.b.f49562a
            H0.h r1 = new H0.h
            r2 = 2103366474(0x7d5ed34a, float:1.8511606E37)
            r1.<init>(r2, r0, r3)
            com.apple.android.music.settings2.fragment.o.f49560b = r1
            return
    }
}
