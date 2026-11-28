package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class P0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.utils.P0.b f51162a;

        public a(com.apple.android.music.utils.P0.b r1) {
                r0 = this;
                r0.<init>()
                r0.f51162a = r1
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(java.lang.Throwable r1) {
                r0 = this;
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                com.apple.android.music.utils.P0$b r0 = r0.f51162a
                r0.dispose()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Sh.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Nj.C1709l f51163c;

        public b(Nj.C1709l r1) {
                r0 = this;
                r0.f51163c = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p522zh.o
        public final void onError(java.lang.Throwable r2) {
                r1 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r2, r0)
                r2.getMessage()
                Nj.l r1 = r1.f51163c
                boolean r0 = r1.isActive()
                if (r0 == 0) goto L18
                ai.q$a r2 = p020ai.r.a(r2)
                r1.resumeWith(r2)
                return
            L18:
                r2.getMessage()
                return
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(T r2) {
                r1 = this;
                java.lang.String r0 = "result"
                kotlin.jvm.internal.l.g(r2, r0)
                Nj.l r1 = r1.f51163c
                boolean r0 = r1.isActive()
                if (r0 == 0) goto L10
                r1.resumeWith(r2)
            L10:
                return
        }
    }

    public static final <T> java.lang.Object a(p522zh.m<T> r2, kotlin.coroutines.Continuation<? super T> r3) throws java.lang.Exception {
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r3 = com.apple.android.music.library3.W.c(r3)
            r1 = 1
            r0.<init>(r1, r3)
            r0.s()
            if (r2 != 0) goto L1e
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "toSuspendable() received a null Single; nothing to await"
            r2.<init>(r3)
            ai.q$a r2 = p020ai.r.a(r2)
            r0.resumeWith(r2)
            goto L34
        L1e:
            com.apple.android.music.utils.P0$b r3 = new com.apple.android.music.utils.P0$b
            r3.<init>(r0)
            com.apple.android.music.utils.P0$a r1 = new com.apple.android.music.utils.P0$a
            r1.<init>(r3)
            r0.u(r1)
            Oh.f r1 = Wh.a.f25062c
            Mh.m r2 = r2.i(r1)
            r2.b(r3)
        L34:
            java.lang.Object r2 = r0.r()
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            return r2
    }
}
