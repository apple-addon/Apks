package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.ExtensionsKt$observeNotification$1", f = "Extensions.kt", l = {171}, m = "invokeSuspend")
public final class C4154i0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Sb.C2263p5 f51299b;

    /* JADX INFO: renamed from: com.apple.android.music.utils.i0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Sb.C2263p5 f51300a;

        public a(Sb.C2263p5 r1) {
                r0 = this;
                r0.<init>()
                r0.f51300a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                P9.a r1 = (P9.a) r1
                Sb.p5 r0 = r0.f51300a
                r0.invoke(r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public C4154i0(Sb.C2263p5 r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            r0.f51299b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.utils.i0 r1 = new com.apple.android.music.utils.i0
            Sb.p5 r0 = r0.f51299b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.utils.i0 r0 = (com.apple.android.music.utils.C4154i0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f51298a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 == r2) goto L11
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L11:
            p020ai.r.b(r5)
            goto L31
        L15:
            p020ai.r.b(r5)
            P9.f r5 = P9.f.f15333a
            r5.getClass()
            Qj.k0 r5 = P9.f.f15342j
            com.apple.android.music.utils.i0$a r1 = new com.apple.android.music.utils.i0$a
            Sb.p5 r3 = r4.f51299b
            r1.<init>(r3)
            r4.f51298a = r2
            Qj.i0 r5 = r5.f16132a
            java.lang.Object r4 = r5.collect(r1, r4)
            if (r4 != r0) goto L31
            return r0
        L31:
            ai.h r4 = new ai.h
            r4.<init>()
            throw r4
    }
}
