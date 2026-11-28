package Pb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.storeapi.utils.ExtensionsKt", f = "Extensions.kt", l = {126}, m = "apiExceptionToOptional")
    public static final class a<T> extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f15368a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15369b;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f15368a = r2
                int r2 = r1.f15369b
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f15369b = r2
                r2 = 0
                java.lang.Object r1 = Pb.e.b(r2, r1)
                return r1
        }
    }

    public static final java.lang.Object a(p308oi.l r6, p150gi.c r7) {
            boolean r0 = r7 instanceof Pb.d
            if (r0 == 0) goto L13
            r0 = r7
            Pb.d r0 = (Pb.d) r0
            int r1 = r0.f15367b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15367b = r1
            goto L18
        L13:
            Pb.d r0 = new Pb.d
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f15366a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f15367b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L3e p400tb.g -> L53
            goto L3b
        L27:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2f:
            p020ai.r.b(r7)
            r0.f15367b = r3     // Catch: java.lang.Exception -> L3e p400tb.g -> L53
            java.lang.Object r7 = r6.invoke(r0)     // Catch: java.lang.Exception -> L3e p400tb.g -> L53
            if (r7 != r1) goto L3b
            return r1
        L3b:
            com.apple.android.music.storeapi.model.ErrorCode r7 = (com.apple.android.music.storeapi.model.ErrorCode) r7     // Catch: java.lang.Exception -> L3e p400tb.g -> L53
            return r7
        L3e:
            r0 = move-exception
            r6 = r0
            com.apple.android.music.storeapi.model.ErrorCode r0 = new com.apple.android.music.storeapi.model.ErrorCode
            com.apple.android.music.storeapi.model.Error r1 = com.apple.android.music.storeapi.model.Error.DefaultFailure
            java.lang.String r6 = r6.getMessage()
            java.lang.String r2 = java.lang.String.valueOf(r6)
            r5 = 0
            r3 = 0
            r4 = 4
            r0.<init>(r1, r2, r3, r4, r5)
            goto L79
        L53:
            r0 = move-exception
            r6 = r0
            com.apple.android.music.storeapi.model.ErrorCode r0 = new com.apple.android.music.storeapi.model.ErrorCode
            com.apple.android.music.storeapi.model.Error r1 = com.apple.android.music.storeapi.model.Error.HttpRequestFailed
            java.lang.String r7 = r6.getMessage()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            int r6 = r6.f76212a
            r2.append(r6)
            java.lang.String r6 = " "
            r2.append(r6)
            r2.append(r7)
            java.lang.String r2 = r2.toString()
            r5 = 0
            r3 = 0
            r4 = 4
            r0.<init>(r1, r2, r3, r4, r5)
        L79:
            return r0
    }

    public static final <T> java.lang.Object b(p308oi.l<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r4, kotlin.coroutines.Continuation<? super T> r5) {
            boolean r0 = r5 instanceof Pb.e.a
            if (r0 == 0) goto L13
            r0 = r5
            Pb.e$a r0 = (Pb.e.a) r0
            int r1 = r0.f15369b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15369b = r1
            goto L18
        L13:
            Pb.e$a r0 = new Pb.e$a
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f15368a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f15369b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r5)     // Catch: java.lang.Exception -> L3c
            return r5
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r5)
            r0.f15369b = r3     // Catch: java.lang.Exception -> L3c
            java.lang.Object r4 = r4.invoke(r0)     // Catch: java.lang.Exception -> L3c
            if (r4 != r1) goto L3b
            return r1
        L3b:
            return r4
        L3c:
            r4 = 0
            return r4
    }

    public static final java.util.Map<java.lang.String, java.lang.Object> c(java.io.InputStream r3) {
            java.lang.String r0 = "responseBody"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.logging.Logger r0 = com.apple.android.music.storeapi.bplist.b.f50561a
            byte[] r3 = E.a.o(r3)
            com.apple.android.music.storeapi.bplist.a r3 = com.apple.android.music.storeapi.bplist.b.b(r3)
            java.util.ArrayList r3 = r3.f50556a
            int r0 = r3.size()
            bi.y r1 = p042bi.y.f36259a
            if (r0 <= 0) goto L32
            r0 = 0
            java.lang.Object r2 = r3.get(r0)
            boolean r2 = r2 instanceof java.util.Map
            if (r2 == 0) goto L32
            java.lang.Object r3 = r3.get(r0)
            boolean r0 = r3 instanceof java.util.Map
            if (r0 == 0) goto L2d
            java.util.Map r3 = (java.util.Map) r3
            goto L2e
        L2d:
            r3 = 0
        L2e:
            if (r3 != 0) goto L31
            goto L32
        L31:
            return r3
        L32:
            return r1
    }

    public static final java.util.Map<java.lang.String, java.lang.Object> d(com.apple.android.music.storeapi.modelprivate.Response r1) {
            java.lang.String r0 = "response"
            kotlin.jvm.internal.l.g(r1, r0)
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream
            byte[] r1 = r1.getBody()
            r0.<init>(r1)
            java.util.Map r1 = e(r0)
            return r1
    }

    public static final java.util.Map<java.lang.String, java.lang.Object> e(java.io.InputStream r3) {
            java.lang.String r0 = "responseBody"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.storeapi.bplist.a r3 = com.apple.android.music.storeapi.bplist.h.a(r3)
            java.util.ArrayList r0 = r3.f50556a
            int r0 = r0.size()
            bi.y r1 = p042bi.y.f36259a
            if (r0 <= 0) goto L2e
            java.util.ArrayList r3 = r3.f50556a
            r0 = 0
            java.lang.Object r2 = r3.get(r0)
            boolean r2 = r2 instanceof java.util.Map
            if (r2 == 0) goto L2e
            java.lang.Object r3 = r3.get(r0)
            boolean r0 = r3 instanceof java.util.Map
            if (r0 == 0) goto L29
            java.util.Map r3 = (java.util.Map) r3
            goto L2a
        L29:
            r3 = 0
        L2a:
            if (r3 != 0) goto L2d
            goto L2e
        L2d:
            return r3
        L2e:
            return r1
    }

    public static final byte[] f(org.bytedeco.javacpp.BytePointer r3, long r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 != 0) goto Lf
            r3 = 0
            byte[] r3 = new byte[r3]
            return r3
        Lf:
            org.bytedeco.javacpp.BytePointer r0 = r3.position(r0)
            r0.limit(r4)
            int r4 = (int) r4
            byte[] r4 = new byte[r4]
            r3.get(r4)
            return r4
    }
}
