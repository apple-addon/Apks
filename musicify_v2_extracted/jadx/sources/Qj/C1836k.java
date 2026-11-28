package Qj;

/* JADX INFO: renamed from: Qj.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1836k {

    /* JADX INFO: renamed from: Qj.k$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", f = "Channels.kt", l = {32, 33}, m = "emitAllImpl$FlowKt__ChannelsKt")
    public static final class a<T> extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC1833h f16126a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Pj.v f16127b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Pj.j f16128c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f16129d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public /* synthetic */ Object f16130e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f16131f;

        public a() {
            throw null;
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f16130e = obj;
            this.f16131f |= Integer.MIN_VALUE;
            return C1836k.a(null, null, false, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0065  */
    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    /* JADX WARN: Code duplicated, block: B:31:0x0072 A[Catch: all -> 0x0034, TRY_LEAVE, TryCatch #1 {all -> 0x0034, blocks: (B:13:0x002e, B:25:0x0055, B:29:0x006a, B:31:0x0072, B:20:0x0046, B:24:0x0051), top: B:47:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0089  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0084, code lost:
    
        if (r2.emit(r9, r0) == r1) goto L33;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0084 -> B:14:0x0031). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object a(Qj.InterfaceC1833h<? super T> r6, Pj.v<? extends T> r7, boolean r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            boolean r0 = r9 instanceof Qj.C1836k.a
            if (r0 == 0) goto L13
            r0 = r9
            Qj.k$a r0 = (Qj.C1836k.a) r0
            int r1 = r0.f16131f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16131f = r1
            goto L18
        L13:
            Qj.k$a r0 = new Qj.k$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f16130e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f16131f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4a
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L36
            boolean r8 = r0.f16129d
            Pj.j r6 = r0.f16128c
            Pj.v r7 = r0.f16127b
            Qj.h r2 = r0.f16126a
            p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L34
        L31:
            r9 = r6
            r6 = r2
            goto L55
        L34:
            r6 = move-exception
            goto L90
        L36:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3e:
            boolean r8 = r0.f16129d
            Pj.j r6 = r0.f16128c
            Pj.v r7 = r0.f16127b
            Qj.h r2 = r0.f16126a
            p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L34
            goto L6a
        L4a:
            p020ai.r.b(r9)
            boolean r9 = r6 instanceof Qj.E0
            if (r9 != 0) goto L98
            Pj.j r9 = r7.iterator()     // Catch: java.lang.Throwable -> L34
        L55:
            r0.f16126a = r6     // Catch: java.lang.Throwable -> L34
            r0.f16127b = r7     // Catch: java.lang.Throwable -> L34
            r0.f16128c = r9     // Catch: java.lang.Throwable -> L34
            r0.f16129d = r8     // Catch: java.lang.Throwable -> L34
            r0.f16131f = r4     // Catch: java.lang.Throwable -> L34
            java.lang.Object r2 = r9.a(r0)     // Catch: java.lang.Throwable -> L34
            if (r2 != r1) goto L66
            goto L86
        L66:
            r5 = r2
            r2 = r6
            r6 = r9
            r9 = r5
        L6a:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L34
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L34
            if (r9 == 0) goto L87
            java.lang.Object r9 = r6.next()     // Catch: java.lang.Throwable -> L34
            r0.f16126a = r2     // Catch: java.lang.Throwable -> L34
            r0.f16127b = r7     // Catch: java.lang.Throwable -> L34
            r0.f16128c = r6     // Catch: java.lang.Throwable -> L34
            r0.f16129d = r8     // Catch: java.lang.Throwable -> L34
            r0.f16131f = r3     // Catch: java.lang.Throwable -> L34
            java.lang.Object r9 = r2.emit(r9, r0)     // Catch: java.lang.Throwable -> L34
            if (r9 != r1) goto L31
        L86:
            return r1
        L87:
            if (r8 == 0) goto L8d
            r6 = 0
            r7.a(r6)
        L8d:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L90:
            throw r6     // Catch: java.lang.Throwable -> L91
        L91:
            r9 = move-exception
            if (r8 == 0) goto L97
            Ij.b.c(r7, r6)
        L97:
            throw r9
        L98:
            Qj.E0 r6 = (Qj.E0) r6
            java.lang.Throwable r6 = r6.f15956a
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Qj.C1836k.a(Qj.h, Pj.v, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
