package p195j3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j3.K.a f60041a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public final java.lang.Object a(android.content.Context r1, java.lang.String r2, M5.j r3, M5.u r4, p195j3.p r5) {
                r0 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r1, r0)
                N5.Z r0 = N5.Z.f(r1)
                java.lang.String r1 = "getInstance(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                M5.v r0 = r0.a(r2, r3, r4)
                Zf.q r0 = r0.getResult()
                java.lang.Object r0 = p221k8.V.b(r0, r5)
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                if (r0 != r1) goto L1f
                return r0
            L1f:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        public final java.lang.Object b(android.content.Context r5, java.lang.String r6, p150gi.c r7) {
                r4 = this;
                boolean r0 = r7 instanceof p195j3.J
                if (r0 == 0) goto L13
                r0 = r7
                j3.J r0 = (p195j3.J) r0
                int r1 = r0.f60040c
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f60040c = r1
                goto L18
            L13:
                j3.J r0 = new j3.J
                r0.<init>(r4, r7)
            L18:
                java.lang.Object r4 = r0.f60038a
                fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r0.f60040c
                r2 = 1
                if (r1 == 0) goto L2f
                if (r1 != r2) goto L27
                p020ai.r.b(r4)
                goto L77
            L27:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L2f:
                p020ai.r.b(r4)
                java.lang.String r4 = "context"
                kotlin.jvm.internal.l.g(r5, r4)
                N5.Z r4 = N5.Z.f(r5)
                java.lang.String r5 = "getInstance(...)"
                kotlin.jvm.internal.l.f(r4, r5)
                androidx.work.impl.WorkDatabase r5 = r4.f13011c
                java.lang.String r1 = "<this>"
                kotlin.jvm.internal.l.g(r5, r1)
                V5.b r4 = r4.f13012d
                java.lang.String r1 = "executor"
                kotlin.jvm.internal.l.g(r4, r1)
                java.lang.String r1 = "name"
                kotlin.jvm.internal.l.g(r6, r1)
                K.w0 r1 = new K.w0
                r3 = 2
                r1.<init>(r6, r3)
                androidx.work.impl.utils.m r4 = r4.b()
                java.lang.String r6 = "getSerialTaskExecutor(...)"
                kotlin.jvm.internal.l.f(r4, r6)
                androidx.work.impl.utils.n r6 = new androidx.work.impl.utils.n
                r3 = 0
                r6.<init>(r1, r3, r5)
                java.lang.String r5 = "loadStatusFuture"
                T1.c$d r4 = M5.q.a(r4, r5, r6)
                r0.f60040c = r2
                java.lang.Object r4 = p221k8.V.b(r4, r0)
                if (r4 != r7) goto L77
                return r7
            L77:
                java.util.List r4 = (java.util.List) r4
                int r5 = r4.size()
                r6 = 0
                r7 = r6
            L7f:
                if (r7 >= r5) goto L9f
                java.lang.Object r0 = r4.get(r7)
                M5.C r0 = (M5.C) r0
                M5.C$b r1 = M5.C.b.RUNNING
                M5.C$b r3 = M5.C.b.ENQUEUED
                M5.C$b[] r1 = new M5.C.b[]{r1, r3}
                java.util.List r1 = p042bi.o.t(r1)
                M5.C$b r0 = r0.f12228b
                boolean r0 = r1.contains(r0)
                if (r0 == 0) goto L9c
                goto La0
            L9c:
                int r7 = r7 + 1
                goto L7f
            L9f:
                r2 = r6
            La0:
                java.lang.Boolean r4 = java.lang.Boolean.valueOf(r2)
                return r4
        }
    }

    static {
            j3.K$a r0 = new j3.K$a
            r0.<init>()
            p195j3.K.f60041a = r0
            return
    }
}
