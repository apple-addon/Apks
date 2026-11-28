package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/ProcessLifecycleInitializer;", "Ls5/b;", "Landroidx/lifecycle/C;", "<init>", "()V", "lifecycle-process"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProcessLifecycleInitializer implements p376s5.b<androidx.lifecycle.C> {
    public ProcessLifecycleInitializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p376s5.b
    public final java.util.List<java.lang.Class<? extends p376s5.b<?>>> a() {
            r0 = this;
            bi.x r0 = p042bi.x.f36258a
            return r0
    }

    @Override // p376s5.b
    public final androidx.lifecycle.C b(android.content.Context r4) {
            r3 = this;
            java.lang.String r3 = "context"
            kotlin.jvm.internal.l.g(r4, r3)
            s5.a r3 = p376s5.a.c(r4)
            java.lang.String r0 = "getInstance(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            java.util.HashSet r3 = r3.f75230b
            java.lang.Class<androidx.lifecycle.ProcessLifecycleInitializer> r0 = androidx.lifecycle.ProcessLifecycleInitializer.class
            boolean r3 = r3.contains(r0)
            if (r3 == 0) goto L5a
            java.util.concurrent.atomic.AtomicBoolean r3 = androidx.lifecycle.C2927z.f31599a
            r0 = 1
            boolean r3 = r3.getAndSet(r0)
            java.lang.String r0 = "null cannot be cast to non-null type android.app.Application"
            if (r3 == 0) goto L24
            goto L35
        L24:
            android.content.Context r3 = r4.getApplicationContext()
            kotlin.jvm.internal.l.e(r3, r0)
            android.app.Application r3 = (android.app.Application) r3
            androidx.lifecycle.z$a r1 = new androidx.lifecycle.z$a
            r1.<init>()
            r3.registerActivityLifecycleCallbacks(r1)
        L35:
            androidx.lifecycle.N r3 = androidx.lifecycle.N.f31455h
            r3.getClass()
            android.os.Handler r1 = new android.os.Handler
            r1.<init>()
            r3.f31460e = r1
            androidx.lifecycle.D r1 = r3.f31461f
            androidx.lifecycle.u$a r2 = androidx.lifecycle.AbstractC2922u.a.ON_CREATE
            r1.g(r2)
            android.content.Context r4 = r4.getApplicationContext()
            kotlin.jvm.internal.l.e(r4, r0)
            android.app.Application r4 = (android.app.Application) r4
            androidx.lifecycle.M r0 = new androidx.lifecycle.M
            r0.<init>(r3)
            r4.registerActivityLifecycleCallbacks(r0)
            return r3
        L5a:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml"
            r3.<init>(r4)
            throw r3
    }
}
