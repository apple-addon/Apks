package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f50740a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.ui.modal.N.a f50741a = null;

        static {
                com.apple.android.music.ui.modal.N$a r0 = new com.apple.android.music.ui.modal.N$a
                r0.<init>()
                com.apple.android.music.ui.modal.N.a.f50741a = r0
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r1, p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
                r0 = this;
                U.d r1 = (U.InterfaceC2404d) r1
                z0.n r2 = (p506z0.InterfaceC6988n) r2
                java.lang.Number r3 = (java.lang.Number) r3
                int r0 = r3.intValue()
                java.lang.String r3 = "$this$item"
                kotlin.jvm.internal.l.g(r1, r3)
                r0 = r0 & 17
                r1 = 16
                if (r0 != r1) goto L20
                boolean r0 = r2.j()
                if (r0 != 0) goto L1c
                goto L20
            L1c:
                r2.I()
                goto L25
            L20:
                r0 = 0
                r1 = 0
                com.apple.android.music.ui.modal.J.a(r0, r2, r1)
            L25:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    static {
            com.apple.android.music.ui.modal.N$a r0 = com.apple.android.music.ui.modal.N.a.f50741a
            H0.h r1 = new H0.h
            r2 = -1796839905(0xffffffff94e6661f, float:-2.3264345E-26)
            r3 = 0
            r1.<init>(r2, r0, r3)
            com.apple.android.music.ui.modal.N.f50740a = r1
            return
    }
}
