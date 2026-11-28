package S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u extends kotlin.jvm.internal.n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18955b;

    public /* synthetic */ u(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f18954a = r2
            r0.f18955b = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f18954a
            switch(r0) {
                case 0: goto L47;
                case 1: goto L13;
                default: goto L5;
            }
        L5:
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            if (r5 == 0) goto L10
            java.lang.Object r4 = r4.f18955b
            android.os.CancellationSignal r4 = (android.os.CancellationSignal) r4
            r4.cancel()
        L10:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L13:
            E1.w r5 = (E1.InterfaceInputConnectionC1063w) r5
            r5.a()
            java.lang.Object r4 = r4.f18955b
            p1.F0 r4 = (p312p1.F0) r4
            B0.c<o1.O0<E1.w>> r0 = r4.f67795d
            T[] r1 = r0.f755a
            int r0 = r0.f757c
            r2 = 0
        L23:
            if (r2 >= r0) goto L33
            r3 = r1[r2]
            o1.O0 r3 = (p291o1.O0) r3
            boolean r3 = kotlin.jvm.internal.l.c(r3, r5)
            if (r3 == 0) goto L30
            goto L34
        L30:
            int r2 = r2 + 1
            goto L23
        L33:
            r2 = -1
        L34:
            B0.c<o1.O0<E1.w>> r5 = r4.f67795d
            if (r2 < 0) goto L3b
            r5.t(r2)
        L3b:
            int r5 = r5.f757c
            if (r5 != 0) goto L44
            com.apple.android.music.collection.mediaapi.fragment.A0 r4 = r4.f67793b
            r4.invoke()
        L44:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L47:
            V0.M r5 = (V0.M) r5
            java.lang.Object r4 = r4.f18955b
            S0.v r4 = (S0.v) r4
            float r0 = r4.f18956a
            float r0 = r5.A1(r0)
            r5.Q0(r0)
            V0.f0 r0 = r4.f18957b
            r5.B1(r0)
            boolean r0 = r4.f18958c
            r5.v0(r0)
            long r0 = r4.f18959d
            r5.o0(r0)
            long r0 = r4.f18960e
            r5.z0(r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
