package com.apple.android.music.library3;

/* JADX INFO: renamed from: com.apple.android.music.library3.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3676b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f44565a = null;

    /* JADX INFO: renamed from: com.apple.android.music.library3.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<V.InterfaceC2530v, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.library3.C3676b.a f44566a = null;

        static {
                com.apple.android.music.library3.b$a r0 = new com.apple.android.music.library3.b$a
                r0.<init>()
                com.apple.android.music.library3.C3676b.a.f44566a = r0
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(V.InterfaceC2530v r1, p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
                r0 = this;
                V.v r1 = (V.InterfaceC2530v) r1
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
                goto L30
            L20:
                O0.i$a r0 = O0.i.a.f14365a
                r1 = 2131165665(0x7f0701e1, float:1.7945554E38)
                float r1 = E1.M.f(r2, r1)
                O0.i r0 = S.C2062f1.f(r0, r1)
                E1.M.c(r0, r2)
            L30:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    static {
            com.apple.android.music.library3.b$a r0 = com.apple.android.music.library3.C3676b.a.f44566a
            H0.h r1 = new H0.h
            r2 = 1603699537(0x5f968351, float:2.1691203E19)
            r3 = 0
            r1.<init>(r2, r0, r3)
            com.apple.android.music.library3.C3676b.f44565a = r1
            return
    }
}
