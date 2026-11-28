package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f38733a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H0.h f38734b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.collection.mediaapi.fragment.H.a f38735a = null;

        static {
                com.apple.android.music.collection.mediaapi.fragment.H$a r0 = new com.apple.android.music.collection.mediaapi.fragment.H$a
                r0.<init>()
                com.apple.android.music.collection.mediaapi.fragment.H.a.f38735a = r0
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
                if (r0 != r2) goto L17
                boolean r0 = r1.j()
                if (r0 != 0) goto L14
                goto L17
            L14:
                r1.I()
            L17:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.collection.mediaapi.fragment.H.b f38736a = null;

        static {
                com.apple.android.music.collection.mediaapi.fragment.H$b r0 = new com.apple.android.music.collection.mediaapi.fragment.H$b
                r0.<init>()
                com.apple.android.music.collection.mediaapi.fragment.H.b.f38736a = r0
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
                r25 = this;
                r0 = r26
                z0.n r0 = (p506z0.InterfaceC6988n) r0
                r1 = r27
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                r1 = r1 & 3
                r2 = 2
                if (r1 != r2) goto L1c
                boolean r1 = r0.j()
                if (r1 != 0) goto L18
                goto L1c
            L18:
                r0.I()
                goto L62
            L1c:
                z0.E1 r1 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
                java.lang.Object r1 = r0.y(r1)
                android.content.Context r1 = (android.content.Context) r1
                r2 = 2132019187(0x7f1407f3, float:1.9676702E38)
                java.lang.String r1 = r1.getString(r2)
                java.lang.String r2 = "getString(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                long r2 = p036bc.h.f35798w0
                z0.E1 r4 = Rb.n.f17010e
                java.lang.Object r4 = r0.y(r4)
                bc.g r4 = (p036bc.g) r4
                g8.a r4 = r4.f35716t
                z1.X r20 = r4.d(r0)
                r23 = 0
                r24 = 131066(0x1fffa, float:1.83663E-40)
                r21 = r0
                r0 = r1
                r1 = 0
                r4 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r15 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r22 = 384(0x180, float:5.38E-43)
                p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            L62:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    static {
            com.apple.android.music.collection.mediaapi.fragment.H$a r0 = com.apple.android.music.collection.mediaapi.fragment.H.a.f38735a
            H0.h r1 = new H0.h
            r2 = 1894727151(0x70ef3def, float:5.9233432E29)
            r3 = 0
            r1.<init>(r2, r0, r3)
            com.apple.android.music.collection.mediaapi.fragment.H.f38733a = r1
            com.apple.android.music.collection.mediaapi.fragment.H$b r0 = com.apple.android.music.collection.mediaapi.fragment.H.b.f38736a
            H0.h r1 = new H0.h
            r2 = 237866298(0xe2d8d3a, float:2.1391894E-30)
            r1.<init>(r2, r0, r3)
            com.apple.android.music.collection.mediaapi.fragment.H.f38734b = r1
            return
    }
}
