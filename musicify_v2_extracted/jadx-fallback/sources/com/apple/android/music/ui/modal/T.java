package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f50777a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H0.h f50778b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.ui.modal.T.a f50779a = null;

        static {
                com.apple.android.music.ui.modal.T$a r0 = new com.apple.android.music.ui.modal.T$a
                r0.<init>()
                com.apple.android.music.ui.modal.T.a.f50779a = r0
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r7, java.lang.Integer r8) {
                r6 = this;
                r5 = r7
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r8 = (java.lang.Number) r8
                int r6 = r8.intValue()
                r6 = r6 & 3
                r7 = 2
                if (r6 != r7) goto L19
                boolean r6 = r5.j()
                if (r6 != 0) goto L15
                goto L19
            L15:
                r5.I()
                goto L30
            L19:
                O0.i$a r6 = O0.i.a.f14365a
                float r7 = com.apple.android.music.ui.modal.N0.f50742a
                O0.i r4 = S.C2062f1.f(r6, r7)
                z0.E1 r6 = Rb.n.f17009d
                java.lang.Object r6 = r5.y(r6)
                bc.a r6 = (p036bc.a) r6
                long r2 = r6.f35617D
                r0 = 6
                r1 = 0
                com.apple.android.music.ui.modal.C4117p0.b(r0, r1, r2, r4, r5)
            L30:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<S.R0, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.ui.modal.T.b f50780a = null;

        static {
                com.apple.android.music.ui.modal.T$b r0 = new com.apple.android.music.ui.modal.T$b
                r0.<init>()
                com.apple.android.music.ui.modal.T.b.f50780a = r0
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(S.R0 r1, p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
                r0 = this;
                S.R0 r1 = (S.R0) r1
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
            com.apple.android.music.ui.modal.T$a r0 = com.apple.android.music.ui.modal.T.a.f50779a
            H0.h r1 = new H0.h
            r2 = 1132821704(0x43857cc8, float:266.97485)
            r3 = 0
            r1.<init>(r2, r0, r3)
            com.apple.android.music.ui.modal.T.f50777a = r1
            com.apple.android.music.ui.modal.T$b r0 = com.apple.android.music.ui.modal.T.b.f50780a
            H0.h r1 = new H0.h
            r2 = -1054611752(0xffffffffc123e6d8, float:-10.243858)
            r1.<init>(r2, r0, r3)
            com.apple.android.music.ui.modal.T.f50778b = r1
            return
    }
}
