package p216k3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements p216k3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p216k3.f f61860a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Zj.c f61861b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.LinkedHashMap f61862c = null;

    static {
            k3.f r0 = new k3.f
            r0.<init>()
            p216k3.f.f61860a = r0
            Zj.c r0 = Zj.d.a()
            p216k3.f.f61861b = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            p216k3.f.f61862c = r0
            return
    }

    @Override // p216k3.a
    public final java.lang.Object a(android.content.Context r6, p216k3.g r7, java.lang.String r8, p150gi.c r9) {
            r5 = this;
            boolean r0 = r9 instanceof p216k3.d
            if (r0 == 0) goto L13
            r0 = r9
            k3.d r0 = (p216k3.d) r0
            int r1 = r0.f61855c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f61855c = r1
            goto L18
        L13:
            k3.d r0 = new k3.d
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.f61853a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f61855c
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r9)
            return r9
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            p020ai.r.b(r9)
            goto L42
        L36:
            p020ai.r.b(r9)
            r0.f61855c = r4
            java.lang.Object r9 = r5.c(r6, r7, r8, r0)
            if (r9 != r1) goto L42
            goto L50
        L42:
            K2.i r9 = (K2.InterfaceC1581i) r9
            Qj.g r5 = r9.getData()
            r0.f61855c = r3
            java.lang.Object r5 = com.apple.android.music.library3.Q0.v(r5, r0)
            if (r5 != r1) goto L51
        L50:
            return r1
        L51:
            return r5
    }

    public final java.lang.Object b(android.content.Context r5, p216k3.h r6, java.lang.String r7, p150gi.c r8) {
            r4 = this;
            boolean r0 = r8 instanceof p216k3.b
            if (r0 == 0) goto L13
            r0 = r8
            k3.b r0 = (p216k3.b) r0
            int r1 = r0.f61845g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f61845g = r1
            goto L18
        L13:
            k3.b r0 = new k3.b
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r4 = r0.f61843e
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f61845g
            r2 = 1
            if (r1 == 0) goto L39
            if (r1 != r2) goto L31
            Zj.c r5 = r0.f61842d
            java.lang.String r7 = r0.f61841c
            k3.g r6 = r0.f61840b
            android.content.Context r8 = r0.f61839a
            p020ai.r.b(r4)
            r4 = r5
            r5 = r8
            goto L4f
        L31:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L39:
            p020ai.r.b(r4)
            r0.f61839a = r5
            r0.f61840b = r6
            r0.f61841c = r7
            Zj.c r4 = p216k3.f.f61861b
            r0.f61842d = r4
            r0.f61845g = r2
            java.lang.Object r0 = r4.a(r0)
            if (r0 != r8) goto L4f
            return r8
        L4f:
            r8 = 0
            java.util.LinkedHashMap r0 = p216k3.f.f61862c     // Catch: java.lang.Throwable -> L62
            r0.remove(r7)     // Catch: java.lang.Throwable -> L62
            java.io.File r5 = r6.a(r5, r7)     // Catch: java.lang.Throwable -> L62
            r5.delete()     // Catch: java.lang.Throwable -> L62
            r4.b(r8)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L62:
            r5 = move-exception
            r4.b(r8)
            throw r5
    }

    public final java.lang.Object c(android.content.Context r6, p216k3.g r7, java.lang.String r8, p150gi.c r9) {
            r5 = this;
            boolean r0 = r9 instanceof p216k3.c
            if (r0 == 0) goto L13
            r0 = r9
            k3.c r0 = (p216k3.c) r0
            int r1 = r0.f61852g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f61852g = r1
            goto L18
        L13:
            k3.c r0 = new k3.c
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r5 = r0.f61850e
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f61852g
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L52
            if (r1 == r3) goto L40
            if (r1 != r2) goto L38
            java.lang.String r6 = r0.f61848c
            java.lang.Object r7 = r0.f61847b
            java.util.Map r7 = (java.util.Map) r7
            java.lang.Object r8 = r0.f61846a
            Zj.a r8 = (Zj.a) r8
            p020ai.r.b(r5)     // Catch: java.lang.Throwable -> L35
            goto L86
        L35:
            r5 = move-exception
            goto L9d
        L38:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L40:
            Zj.c r6 = r0.f61849d
            java.lang.String r8 = r0.f61848c
            java.lang.Object r7 = r0.f61847b
            k3.g r7 = (p216k3.g) r7
            java.lang.Object r1 = r0.f61846a
            android.content.Context r1 = (android.content.Context) r1
            p020ai.r.b(r5)
            r5 = r6
            r6 = r1
            goto L68
        L52:
            p020ai.r.b(r5)
            r0.f61846a = r6
            r0.f61847b = r7
            r0.f61848c = r8
            Zj.c r5 = p216k3.f.f61861b
            r0.f61849d = r5
            r0.f61852g = r3
            java.lang.Object r1 = r5.a(r0)
            if (r1 != r9) goto L68
            goto L80
        L68:
            java.util.LinkedHashMap r1 = p216k3.f.f61862c     // Catch: java.lang.Throwable -> L8d
            java.lang.Object r3 = r1.get(r8)     // Catch: java.lang.Throwable -> L8d
            if (r3 != 0) goto L91
            r0.f61846a = r5     // Catch: java.lang.Throwable -> L8d
            r0.f61847b = r1     // Catch: java.lang.Throwable -> L8d
            r0.f61848c = r8     // Catch: java.lang.Throwable -> L8d
            r0.f61849d = r4     // Catch: java.lang.Throwable -> L8d
            r0.f61852g = r2     // Catch: java.lang.Throwable -> L8d
            java.lang.Object r6 = r7.b(r6, r8)     // Catch: java.lang.Throwable -> L8d
            if (r6 != r9) goto L81
        L80:
            return r9
        L81:
            r7 = r8
            r8 = r5
            r5 = r6
            r6 = r7
            r7 = r1
        L86:
            r3 = r5
            K2.i r3 = (K2.InterfaceC1581i) r3     // Catch: java.lang.Throwable -> L35
            r7.put(r6, r3)     // Catch: java.lang.Throwable -> L35
            goto L92
        L8d:
            r6 = move-exception
            r8 = r5
            r5 = r6
            goto L9d
        L91:
            r8 = r5
        L92:
            java.lang.String r5 = "null cannot be cast to non-null type androidx.datastore.core.DataStore<T of androidx.glance.state.GlanceState.getDataStore>"
            kotlin.jvm.internal.l.e(r3, r5)     // Catch: java.lang.Throwable -> L35
            K2.i r3 = (K2.InterfaceC1581i) r3     // Catch: java.lang.Throwable -> L35
            r8.b(r4)
            return r3
        L9d:
            r8.b(r4)
            throw r5
    }

    public final java.lang.Object d(android.content.Context r6, p216k3.g r7, java.lang.String r8, p308oi.p r9, p150gi.c r10) {
            r5 = this;
            boolean r0 = r10 instanceof p216k3.e
            if (r0 == 0) goto L13
            r0 = r10
            k3.e r0 = (p216k3.e) r0
            int r1 = r0.f61859d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f61859d = r1
            goto L18
        L13:
            k3.e r0 = new k3.e
            r0.<init>(r5, r10)
        L18:
            java.lang.Object r10 = r0.f61857b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f61859d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r10)
            return r10
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            oi.p r9 = r0.f61856a
            p020ai.r.b(r10)
            goto L46
        L38:
            p020ai.r.b(r10)
            r0.f61856a = r9
            r0.f61859d = r4
            java.lang.Object r10 = r5.c(r6, r7, r8, r0)
            if (r10 != r1) goto L46
            goto L53
        L46:
            K2.i r10 = (K2.InterfaceC1581i) r10
            r5 = 0
            r0.f61856a = r5
            r0.f61859d = r3
            java.lang.Object r5 = r10.a(r9, r0)
            if (r5 != r1) goto L54
        L53:
            return r1
        L54:
            return r5
    }
}
