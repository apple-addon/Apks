package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f50743a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H0.h f50744b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.ui.modal.O.a f50745a = null;

        static {
                com.apple.android.music.ui.modal.O$a r0 = new com.apple.android.music.ui.modal.O$a
                r0.<init>()
                com.apple.android.music.ui.modal.O.a.f50745a = r0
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
                goto L29
            L19:
                O0.i$a r6 = O0.i.a.f14365a
                float r7 = com.apple.android.music.ui.modal.L.l
                O0.i r4 = S.C2062f1.f(r6, r7)
                long r2 = V0.C2558y.f23310h
                r0 = 54
                r1 = 0
                com.apple.android.music.ui.modal.C4117p0.b(r0, r1, r2, r4, r5)
            L29:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.ui.modal.O.b f50746a = null;

        static {
                com.apple.android.music.ui.modal.O$b r0 = new com.apple.android.music.ui.modal.O$b
                r0.<init>()
                com.apple.android.music.ui.modal.O.b.f50746a = r0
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
                goto L24
            L18:
                O0.i$a r0 = O0.i.a.f14365a
                r2 = 1065353216(0x3f800000, float:1.0)
                O0.i r0 = S.C2062f1.d(r0, r2)
                r2 = 6
                S.C2076l.a(r0, r1, r2)
            L24:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    static {
            com.apple.android.music.ui.modal.O$a r0 = com.apple.android.music.ui.modal.O.a.f50745a
            H0.h r1 = new H0.h
            r2 = 1606706775(0x5fc46657, float:2.830419E19)
            r3 = 0
            r1.<init>(r2, r0, r3)
            com.apple.android.music.ui.modal.O.f50743a = r1
            com.apple.android.music.ui.modal.O$b r0 = com.apple.android.music.ui.modal.O.b.f50746a
            H0.h r1 = new H0.h
            r2 = 1349834414(0x5074d6ae, float:1.643084E10)
            r1.<init>(r2, r0, r3)
            com.apple.android.music.ui.modal.O.f50744b = r1
            return
    }
}
