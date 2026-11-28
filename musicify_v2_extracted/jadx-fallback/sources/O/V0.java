package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V0 implements p154h1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O.m1 f13901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f13902b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.ScrollableNestedScrollConnection", f = "Scrollable.kt", l = {977}, m = "onPostFling-RZ2iAVY", v = 1)
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f13903a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f13904b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ O.V0 f13905c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f13906d;

        public a(O.V0 r1, p150gi.c r2) {
                r0 = this;
                r0.f13905c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                r6.f13904b = r7
                int r7 = r6.f13906d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r7 = r7 | r0
                r6.f13906d = r7
                r1 = 0
                r3 = 0
                O.V0 r0 = r6.f13905c
                r5 = r6
                java.lang.Object r6 = r0.z(r1, r3, r5)
                return r6
        }
    }

    public V0(O.m1 r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f13901a = r1
            r0.f13902b = r2
            return
    }

    @Override // p154h1.a
    public final long w0(int r1, long r2, long r4) {
            r0 = this;
            boolean r1 = r0.f13902b
            r2 = 0
            if (r1 == 0) goto L28
            O.m1 r0 = r0.f13901a
            O.e1 r1 = r0.f14090a
            boolean r1 = r1.b()
            if (r1 == 0) goto L11
            return r2
        L11:
            O.e1 r1 = r0.f14090a
            float r2 = r0.g(r4)
            float r2 = r0.d(r2)
            float r1 = r1.e(r2)
            float r1 = r0.d(r1)
            long r0 = r0.h(r1)
            return r0
        L28:
            return r2
    }

    @Override // p154h1.a
    public final java.lang.Object z(long r5, long r7, kotlin.coroutines.Continuation<? super O1.s> r9) {
            r4 = this;
            boolean r5 = r9 instanceof O.V0.a
            if (r5 == 0) goto L13
            r5 = r9
            O.V0$a r5 = (O.V0.a) r5
            int r6 = r5.f13906d
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r6 & r0
            if (r1 == 0) goto L13
            int r6 = r6 - r0
            r5.f13906d = r6
            goto L1a
        L13:
            O.V0$a r5 = new O.V0$a
            gi.c r9 = (p150gi.c) r9
            r5.<init>(r4, r9)
        L1a:
            java.lang.Object r6 = r5.f13904b
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r5.f13906d
            r1 = 1
            if (r0 == 0) goto L33
            if (r0 != r1) goto L2b
            long r7 = r5.f13903a
            p020ai.r.b(r6)
            goto L4e
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            p020ai.r.b(r6)
            boolean r6 = r4.f13902b
            r2 = 0
            if (r6 == 0) goto L56
            O.m1 r4 = r4.f13901a
            boolean r6 = r4.f14098i
            if (r6 == 0) goto L43
            goto L52
        L43:
            r5.f13903a = r7
            r5.f13906d = r1
            java.lang.Object r6 = r4.a(r7, r5)
            if (r6 != r9) goto L4e
            return r9
        L4e:
            O1.s r6 = (O1.s) r6
            long r2 = r6.f14413a
        L52:
            long r2 = O1.s.d(r7, r2)
        L56:
            O1.s r4 = new O1.s
            r4.<init>(r2)
            return r4
    }
}
