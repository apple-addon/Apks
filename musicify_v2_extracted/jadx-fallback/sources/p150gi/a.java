package p150gi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b!\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u00032\u00020\u0004B\u0019\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n2\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\u0004\u0018\u00010\u00022\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\bH$¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00012\b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016¢\u0006\u0004\b\u0011\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR!\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lgi/a;", "Lkotlin/coroutines/Continuation;", "", "Lgi/d;", "Ljava/io/Serializable;", "completion", "<init>", "(Lkotlin/coroutines/Continuation;)V", "Lai/q;", "result", "", "resumeWith", "(Ljava/lang/Object;)V", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "releaseIntercepted", "()V", "create", "(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;", "", "toString", "()Ljava/lang/String;", "Ljava/lang/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "Lkotlin/coroutines/Continuation;", "getCompletion", "()Lkotlin/coroutines/Continuation;", "getCallerFrame", "()Lgi/d;", "callerFrame", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class a implements kotlin.coroutines.Continuation<java.lang.Object>, p150gi.d, java.io.Serializable {
    private final kotlin.coroutines.Continuation<java.lang.Object> completion;

    public a(kotlin.coroutines.Continuation<java.lang.Object> r1) {
            r0 = this;
            r0.<init>()
            r0.completion = r1
            return
    }

    public kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            java.lang.String r0 = "completion"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "create(Any?;Continuation) has not been overridden"
            r0.<init>(r1)
            throw r0
    }

    public kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r1) {
            r0 = this;
            java.lang.String r0 = "completion"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "create(Continuation) has not been overridden"
            r0.<init>(r1)
            throw r0
    }

    public p150gi.d getCallerFrame() {
            r1 = this;
            kotlin.coroutines.Continuation<java.lang.Object> r1 = r1.completion
            boolean r0 = r1 instanceof p150gi.d
            if (r0 == 0) goto L9
            gi.d r1 = (p150gi.d) r1
            return r1
        L9:
            r1 = 0
            return r1
    }

    public final kotlin.coroutines.Continuation<java.lang.Object> getCompletion() {
            r0 = this;
            kotlin.coroutines.Continuation<java.lang.Object> r0 = r0.completion
            return r0
    }

    public java.lang.StackTraceElement getStackTraceElement() {
            r10 = this;
            java.lang.Class r0 = r10.getClass()
            java.lang.Class<gi.e> r1 = p150gi.e.class
            java.lang.annotation.Annotation r0 = r0.getAnnotation(r1)
            gi.e r0 = (p150gi.e) r0
            r1 = 0
            if (r0 != 0) goto L10
            return r1
        L10:
            int r2 = r0.v()
            r3 = 1
            if (r2 > r3) goto Lef
            r2 = -1
            r4 = 0
            java.lang.Class r5 = r10.getClass()     // Catch: java.lang.Exception -> L3c
            java.lang.String r6 = "label"
            java.lang.reflect.Field r5 = r5.getDeclaredField(r6)     // Catch: java.lang.Exception -> L3c
            r5.setAccessible(r3)     // Catch: java.lang.Exception -> L3c
            java.lang.Object r5 = r5.get(r10)     // Catch: java.lang.Exception -> L3c
            boolean r6 = r5 instanceof java.lang.Integer     // Catch: java.lang.Exception -> L3c
            if (r6 == 0) goto L31
            java.lang.Integer r5 = (java.lang.Integer) r5     // Catch: java.lang.Exception -> L3c
            goto L32
        L31:
            r5 = r1
        L32:
            if (r5 == 0) goto L39
            int r5 = r5.intValue()     // Catch: java.lang.Exception -> L3c
            goto L3a
        L39:
            r5 = r4
        L3a:
            int r5 = r5 - r3
            goto L3d
        L3c:
            r5 = r2
        L3d:
            if (r5 >= 0) goto L40
            goto L46
        L40:
            int[] r2 = r0.l()
            r2 = r2[r5]
        L46:
            gi.f$a r3 = p150gi.f.f58864b
            gi.f$a r5 = p150gi.f.f58863a
            if (r3 != 0) goto L8e
            java.lang.Class<java.lang.Class> r3 = java.lang.Class.class
            java.lang.String r6 = "getModule"
            java.lang.Class[] r7 = new java.lang.Class[r4]     // Catch: java.lang.Exception -> L8b
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r6, r7)     // Catch: java.lang.Exception -> L8b
            java.lang.Class r6 = r10.getClass()     // Catch: java.lang.Exception -> L8b
            java.lang.ClassLoader r6 = r6.getClassLoader()     // Catch: java.lang.Exception -> L8b
            java.lang.String r7 = "java.lang.Module"
            java.lang.Class r6 = r6.loadClass(r7)     // Catch: java.lang.Exception -> L8b
            java.lang.String r7 = "getDescriptor"
            java.lang.Class[] r8 = new java.lang.Class[r4]     // Catch: java.lang.Exception -> L8b
            java.lang.reflect.Method r6 = r6.getDeclaredMethod(r7, r8)     // Catch: java.lang.Exception -> L8b
            java.lang.Class r7 = r10.getClass()     // Catch: java.lang.Exception -> L8b
            java.lang.ClassLoader r7 = r7.getClassLoader()     // Catch: java.lang.Exception -> L8b
            java.lang.String r8 = "java.lang.module.ModuleDescriptor"
            java.lang.Class r7 = r7.loadClass(r8)     // Catch: java.lang.Exception -> L8b
            java.lang.String r8 = "name"
            java.lang.Class[] r9 = new java.lang.Class[r4]     // Catch: java.lang.Exception -> L8b
            java.lang.reflect.Method r7 = r7.getDeclaredMethod(r8, r9)     // Catch: java.lang.Exception -> L8b
            gi.f$a r8 = new gi.f$a     // Catch: java.lang.Exception -> L8b
            r8.<init>(r3, r6, r7)     // Catch: java.lang.Exception -> L8b
            p150gi.f.f58864b = r8     // Catch: java.lang.Exception -> L8b
            r3 = r8
            goto L8e
        L8b:
            p150gi.f.f58864b = r5
            r3 = r5
        L8e:
            if (r3 != r5) goto L91
            goto Lc2
        L91:
            java.lang.reflect.Method r5 = r3.f58865a
            if (r5 == 0) goto Lc2
            java.lang.Class r10 = r10.getClass()
            java.lang.Object[] r6 = new java.lang.Object[r4]
            java.lang.Object r10 = r5.invoke(r10, r6)
            if (r10 != 0) goto La2
            goto Lc2
        La2:
            java.lang.reflect.Method r5 = r3.f58866b
            if (r5 == 0) goto Lc2
            java.lang.Object[] r6 = new java.lang.Object[r4]
            java.lang.Object r10 = r5.invoke(r10, r6)
            if (r10 != 0) goto Laf
            goto Lc2
        Laf:
            java.lang.reflect.Method r3 = r3.f58867c
            if (r3 == 0) goto Lba
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.Object r10 = r3.invoke(r10, r4)
            goto Lbb
        Lba:
            r10 = r1
        Lbb:
            boolean r3 = r10 instanceof java.lang.String
            if (r3 == 0) goto Lc2
            r1 = r10
            java.lang.String r1 = (java.lang.String) r1
        Lc2:
            if (r1 != 0) goto Lc9
            java.lang.String r10 = r0.c()
            goto Le1
        Lc9:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r1)
            r1 = 47
            r10.append(r1)
            java.lang.String r1 = r0.c()
            r10.append(r1)
            java.lang.String r10 = r10.toString()
        Le1:
            java.lang.StackTraceElement r1 = new java.lang.StackTraceElement
            java.lang.String r3 = r0.m()
            java.lang.String r0 = r0.f()
            r1.<init>(r10, r3, r0, r2)
            return r1
        Lef:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Debug metadata version mismatch. Expected: 1, got "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r1 = ". Please update the Kotlin standard library."
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
    }

    public abstract java.lang.Object invokeSuspend(java.lang.Object r1);

    public void releaseIntercepted() {
            r0 = this;
            return
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(java.lang.Object r3) {
            r2 = this;
        L0:
            gi.a r2 = (p150gi.a) r2
            kotlin.coroutines.Continuation<java.lang.Object> r0 = r2.completion
            kotlin.jvm.internal.l.d(r0)
            java.lang.Object r3 = r2.invokeSuspend(r3)     // Catch: java.lang.Throwable -> L10
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED     // Catch: java.lang.Throwable -> L10
            if (r3 != r1) goto L15
            return
        L10:
            r3 = move-exception
            ai.q$a r3 = p020ai.r.a(r3)
        L15:
            r2.releaseIntercepted()
            boolean r2 = r0 instanceof p150gi.a
            if (r2 == 0) goto L1e
            r2 = r0
            goto L0
        L1e:
            r0.resumeWith(r3)
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Continuation at "
            r0.<init>(r1)
            java.lang.StackTraceElement r1 = r2.getStackTraceElement()
            if (r1 == 0) goto Le
            goto L16
        Le:
            java.lang.Class r2 = r2.getClass()
            java.lang.String r1 = r2.getName()
        L16:
            r0.append(r1)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
