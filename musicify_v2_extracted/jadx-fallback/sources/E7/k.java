package E7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k<T> implements Qj.InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1833h f3228a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.helper.CollectionTrackListHelper$buildTrackListFlow$$inlined$map$1$2", f = "CollectionTrackListHelper.kt", l = {50}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f3229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3230b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ E7.k f3231c;

        public a(E7.k r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f3231c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f3229a = r2
                int r2 = r1.f3230b
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f3230b = r2
                E7.k r2 = r1.f3231c
                r0 = 0
                java.lang.Object r1 = r2.emit(r0, r1)
                return r1
        }
    }

    public k(Qj.InterfaceC1833h r1) {
            r0 = this;
            r0.<init>()
            r0.f3228a = r1
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(java.lang.Object r12, kotlin.coroutines.Continuation r13) {
            r11 = this;
            boolean r0 = r13 instanceof E7.k.a
            if (r0 == 0) goto L13
            r0 = r13
            E7.k$a r0 = (E7.k.a) r0
            int r1 = r0.f3230b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f3230b = r1
            goto L18
        L13:
            E7.k$a r0 = new E7.k$a
            r0.<init>(r11, r13)
        L18:
            java.lang.Object r13 = r0.f3229a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f3230b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r13)
            goto L88
        L27:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L2f:
            p020ai.r.b(r13)
            androidx.paging.W r12 = (androidx.paging.W) r12
            E7.n r13 = new E7.n
            r2 = 2
            r4 = 0
            r13.<init>(r2, r4)
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.l.g(r12, r2)
            T4.e0 r2 = new T4.e0
            Qj.g<androidx.paging.C<T>> r5 = r12.f32638a
            r2.<init>(r5, r13)
            androidx.paging.F$c r13 = r12.f32639b
            java.lang.String r5 = "uiReceiver"
            kotlin.jvm.internal.l.g(r13, r5)
            androidx.paging.F$b r12 = r12.f32640c
            java.lang.String r5 = "hintReceiver"
            kotlin.jvm.internal.l.g(r12, r5)
            java.lang.String r5 = "cachedPageEvent"
            T4.c0 r6 = T4.c0.f20948a
            kotlin.jvm.internal.l.g(r6, r5)
            E7.o r5 = new E7.o
            r7 = 3
            r5.<init>(r7, r4)
            T4.y0 r7 = T4.y0.FULLY_COMPLETE
            java.lang.String r8 = "terminalSeparatorType"
            kotlin.jvm.internal.l.g(r7, r8)
            androidx.paging.W r8 = new androidx.paging.W
            androidx.paging.i0 r9 = new androidx.paging.i0
            T4.m0 r10 = new T4.m0
            r10.<init>(r5, r4)
            r9.<init>(r7, r10)
            T4.l0 r4 = new T4.l0
            r4.<init>(r2, r9)
            r8.<init>(r4, r13, r12, r6)
            r0.f3230b = r3
            Qj.h r11 = r11.f3228a
            java.lang.Object r11 = r11.emit(r8, r0)
            if (r11 != r1) goto L88
            return r1
        L88:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
