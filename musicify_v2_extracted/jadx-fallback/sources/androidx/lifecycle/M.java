package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Landroidx/lifecycle/M;", "Landroidx/lifecycle/l;", "Landroid/app/Activity;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "", "onActivityPreCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "onActivityCreated", "onActivityPaused", "(Landroid/app/Activity;)V", "onActivityStopped", "lifecycle-process"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class M extends androidx.lifecycle.C2914l {
    final /* synthetic */ androidx.lifecycle.N this$0;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"androidx/lifecycle/M$a", "Landroidx/lifecycle/l;", "Landroid/app/Activity;", "activity", "", "onActivityPostStarted", "(Landroid/app/Activity;)V", "onActivityPostResumed", "lifecycle-process"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends androidx.lifecycle.C2914l {
        final /* synthetic */ androidx.lifecycle.N this$0;

        public a(androidx.lifecycle.N r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(android.app.Activity r2) {
                r1 = this;
                java.lang.String r0 = "activity"
                kotlin.jvm.internal.l.g(r2, r0)
                androidx.lifecycle.N r1 = r1.this$0
                int r2 = r1.f31457b
                r0 = 1
                int r2 = r2 + r0
                r1.f31457b = r2
                if (r2 != r0) goto L28
                boolean r2 = r1.f31458c
                if (r2 == 0) goto L1e
                androidx.lifecycle.D r2 = r1.f31461f
                androidx.lifecycle.u$a r0 = androidx.lifecycle.AbstractC2922u.a.ON_RESUME
                r2.g(r0)
                r2 = 0
                r1.f31458c = r2
                goto L28
            L1e:
                android.os.Handler r2 = r1.f31460e
                kotlin.jvm.internal.l.d(r2)
                Qg.e r1 = r1.f31462g
                r2.removeCallbacks(r1)
            L28:
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(android.app.Activity r2) {
                r1 = this;
                java.lang.String r0 = "activity"
                kotlin.jvm.internal.l.g(r2, r0)
                androidx.lifecycle.N r1 = r1.this$0
                int r2 = r1.f31456a
                r0 = 1
                int r2 = r2 + r0
                r1.f31456a = r2
                if (r2 != r0) goto L1d
                boolean r2 = r1.f31459d
                if (r2 == 0) goto L1d
                androidx.lifecycle.D r2 = r1.f31461f
                androidx.lifecycle.u$a r0 = androidx.lifecycle.AbstractC2922u.a.ON_START
                r2.g(r0)
                r2 = 0
                r1.f31459d = r2
            L1d:
                return
        }
    }

    public M(androidx.lifecycle.N r1) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.C2914l, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(android.app.Activity r1, android.os.Bundle r2) {
            r0 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // androidx.lifecycle.C2914l, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(android.app.Activity r3) {
            r2 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.lifecycle.N r2 = r2.this$0
            int r3 = r2.f31457b
            int r3 = r3 + (-1)
            r2.f31457b = r3
            if (r3 != 0) goto L1b
            android.os.Handler r3 = r2.f31460e
            kotlin.jvm.internal.l.d(r3)
            Qg.e r2 = r2.f31462g
            r0 = 700(0x2bc, double:3.46E-321)
            r3.postDelayed(r2, r0)
        L1b:
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(android.app.Activity r1, android.os.Bundle r2) {
            r0 = this;
            java.lang.String r2 = "activity"
            kotlin.jvm.internal.l.g(r1, r2)
            androidx.lifecycle.M$a r2 = new androidx.lifecycle.M$a
            androidx.lifecycle.N r0 = r0.this$0
            r2.<init>(r0)
            r1.registerActivityLifecycleCallbacks(r2)
            return
    }

    @Override // androidx.lifecycle.C2914l, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(android.app.Activity r2) {
            r1 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.lifecycle.N r1 = r1.this$0
            int r2 = r1.f31456a
            int r2 = r2 + (-1)
            r1.f31456a = r2
            if (r2 != 0) goto L1d
            boolean r2 = r1.f31458c
            if (r2 == 0) goto L1d
            androidx.lifecycle.D r2 = r1.f31461f
            androidx.lifecycle.u$a r0 = androidx.lifecycle.AbstractC2922u.a.ON_STOP
            r2.g(r0)
            r2 = 1
            r1.f31459d = r2
        L1d:
            return
    }
}
