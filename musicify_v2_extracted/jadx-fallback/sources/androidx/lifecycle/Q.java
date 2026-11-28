package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Landroidx/lifecycle/Q;", "Landroid/app/Fragment;", "<init>", "()V", "b", "a", "lifecycle-runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class Q extends android.app.Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f31493a = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static void a(android.app.Activity r1, androidx.lifecycle.AbstractC2922u.a r2) {
                java.lang.String r0 = "event"
                kotlin.jvm.internal.l.g(r2, r0)
                boolean r0 = r1 instanceof androidx.lifecycle.E
                if (r0 == 0) goto L13
                androidx.lifecycle.E r1 = (androidx.lifecycle.E) r1
                androidx.lifecycle.D r1 = r1.getLifecycle()
                r1.g(r2)
                return
            L13:
                boolean r0 = r1 instanceof androidx.lifecycle.C
                if (r0 == 0) goto L26
                androidx.lifecycle.C r1 = (androidx.lifecycle.C) r1
                androidx.lifecycle.u r1 = r1.getLifecycle()
                boolean r0 = r1 instanceof androidx.lifecycle.D
                if (r0 == 0) goto L26
                androidx.lifecycle.D r1 = (androidx.lifecycle.D) r1
                r1.g(r2)
            L26:
                return
        }

        public static void b(android.app.Activity r3) {
                androidx.lifecycle.Q$b$a r0 = androidx.lifecycle.Q.b.Companion
                r0.getClass()
                androidx.lifecycle.Q$b r0 = new androidx.lifecycle.Q$b
                r0.<init>()
                r3.registerActivityLifecycleCallbacks(r0)
                android.app.FragmentManager r3 = r3.getFragmentManager()
                java.lang.String r0 = "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag"
                android.app.Fragment r1 = r3.findFragmentByTag(r0)
                if (r1 != 0) goto L2c
                android.app.FragmentTransaction r1 = r3.beginTransaction()
                androidx.lifecycle.Q r2 = new androidx.lifecycle.Q
                r2.<init>()
                android.app.FragmentTransaction r0 = r1.add(r2, r0)
                r0.commit()
                r3.executePendingTransactions()
            L2c:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0001\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u000eJ\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u000eJ\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\nJ\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u000eJ\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u000e¨\u0006\u001b"}, d2 = {"Landroidx/lifecycle/Q$b;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "<init>", "()V", "Landroid/app/Activity;", "activity", "Landroid/os/Bundle;", "bundle", "", "onActivityCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "savedInstanceState", "onActivityPostCreated", "onActivityStarted", "(Landroid/app/Activity;)V", "onActivityPostStarted", "onActivityResumed", "onActivityPostResumed", "onActivityPrePaused", "onActivityPaused", "onActivityPreStopped", "onActivityStopped", "onActivitySaveInstanceState", "onActivityPreDestroyed", "onActivityDestroyed", "Companion", "a", "lifecycle-runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements android.app.Application.ActivityLifecycleCallbacks {
        public static final androidx.lifecycle.Q.b.a Companion = null;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a {
        }

        static {
                androidx.lifecycle.Q$b$a r0 = new androidx.lifecycle.Q$b$a
                r0.<init>()
                androidx.lifecycle.Q.b.Companion = r0
                return
        }

        public b() {
                r0 = this;
                r0.<init>()
                return
        }

        public static final void registerIn(android.app.Activity r1) {
                androidx.lifecycle.Q$b$a r0 = androidx.lifecycle.Q.b.Companion
                r0.getClass()
                java.lang.String r0 = "activity"
                kotlin.jvm.internal.l.g(r1, r0)
                androidx.lifecycle.Q$b r0 = new androidx.lifecycle.Q$b
                r0.<init>()
                r1.registerActivityLifecycleCallbacks(r0)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(android.app.Activity r1, android.os.Bundle r2) {
                r0 = this;
                java.lang.String r0 = "activity"
                kotlin.jvm.internal.l.g(r1, r0)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(android.app.Activity r1) {
                r0 = this;
                java.lang.String r0 = "activity"
                kotlin.jvm.internal.l.g(r1, r0)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(android.app.Activity r1) {
                r0 = this;
                java.lang.String r0 = "activity"
                kotlin.jvm.internal.l.g(r1, r0)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(android.app.Activity r1, android.os.Bundle r2) {
                r0 = this;
                java.lang.String r0 = "activity"
                kotlin.jvm.internal.l.g(r1, r0)
                int r0 = androidx.lifecycle.Q.f31493a
                androidx.lifecycle.u$a r0 = androidx.lifecycle.AbstractC2922u.a.ON_CREATE
                androidx.lifecycle.Q.a.a(r1, r0)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(android.app.Activity r1) {
                r0 = this;
                java.lang.String r0 = "activity"
                kotlin.jvm.internal.l.g(r1, r0)
                int r0 = androidx.lifecycle.Q.f31493a
                androidx.lifecycle.u$a r0 = androidx.lifecycle.AbstractC2922u.a.ON_RESUME
                androidx.lifecycle.Q.a.a(r1, r0)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(android.app.Activity r1) {
                r0 = this;
                java.lang.String r0 = "activity"
                kotlin.jvm.internal.l.g(r1, r0)
                int r0 = androidx.lifecycle.Q.f31493a
                androidx.lifecycle.u$a r0 = androidx.lifecycle.AbstractC2922u.a.ON_START
                androidx.lifecycle.Q.a.a(r1, r0)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(android.app.Activity r1) {
                r0 = this;
                java.lang.String r0 = "activity"
                kotlin.jvm.internal.l.g(r1, r0)
                int r0 = androidx.lifecycle.Q.f31493a
                androidx.lifecycle.u$a r0 = androidx.lifecycle.AbstractC2922u.a.ON_DESTROY
                androidx.lifecycle.Q.a.a(r1, r0)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(android.app.Activity r1) {
                r0 = this;
                java.lang.String r0 = "activity"
                kotlin.jvm.internal.l.g(r1, r0)
                int r0 = androidx.lifecycle.Q.f31493a
                androidx.lifecycle.u$a r0 = androidx.lifecycle.AbstractC2922u.a.ON_PAUSE
                androidx.lifecycle.Q.a.a(r1, r0)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(android.app.Activity r1) {
                r0 = this;
                java.lang.String r0 = "activity"
                kotlin.jvm.internal.l.g(r1, r0)
                int r0 = androidx.lifecycle.Q.f31493a
                androidx.lifecycle.u$a r0 = androidx.lifecycle.AbstractC2922u.a.ON_STOP
                androidx.lifecycle.Q.a.a(r1, r0)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(android.app.Activity r1) {
                r0 = this;
                java.lang.String r0 = "activity"
                kotlin.jvm.internal.l.g(r1, r0)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(android.app.Activity r1, android.os.Bundle r2) {
                r0 = this;
                java.lang.String r0 = "activity"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "bundle"
                kotlin.jvm.internal.l.g(r2, r0)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(android.app.Activity r1) {
                r0 = this;
                java.lang.String r0 = "activity"
                kotlin.jvm.internal.l.g(r1, r0)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(android.app.Activity r1) {
                r0 = this;
                java.lang.String r0 = "activity"
                kotlin.jvm.internal.l.g(r1, r0)
                return
        }
    }

    public Q() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(android.os.Bundle r1) {
            r0 = this;
            super.onActivityCreated(r1)
            androidx.lifecycle.u$a$a r0 = androidx.lifecycle.AbstractC2922u.a.Companion
            return
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
            r0 = this;
            super.onDestroy()
            androidx.lifecycle.u$a$a r0 = androidx.lifecycle.AbstractC2922u.a.Companion
            return
    }

    @Override // android.app.Fragment
    public final void onPause() {
            r0 = this;
            super.onPause()
            androidx.lifecycle.u$a$a r0 = androidx.lifecycle.AbstractC2922u.a.Companion
            return
    }

    @Override // android.app.Fragment
    public final void onResume() {
            r0 = this;
            super.onResume()
            androidx.lifecycle.u$a$a r0 = androidx.lifecycle.AbstractC2922u.a.Companion
            return
    }

    @Override // android.app.Fragment
    public final void onStart() {
            r0 = this;
            super.onStart()
            androidx.lifecycle.u$a$a r0 = androidx.lifecycle.AbstractC2922u.a.Companion
            return
    }

    @Override // android.app.Fragment
    public final void onStop() {
            r0 = this;
            super.onStop()
            androidx.lifecycle.u$a$a r0 = androidx.lifecycle.AbstractC2922u.a.Companion
            return
    }
}
