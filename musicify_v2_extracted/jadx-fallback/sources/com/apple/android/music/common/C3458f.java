package com.apple.android.music.common;

/* JADX INFO: renamed from: com.apple.android.music.common.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3458f implements androidx.lifecycle.B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.AbstractC2922u.b f41428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ah.a f41429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f41430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Object f41431d;

    public C3458f(androidx.lifecycle.C r2, androidx.lifecycle.AbstractC2922u.b r3, Ah.a r4) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f41430c = r0
            r1.f41428a = r3
            r1.f41429b = r4
            r1.f41431d = r2
            return
    }

    @androidx.lifecycle.L(androidx.lifecycle.AbstractC2922u.a.ON_START)
    private void onStartEvent() {
            r1 = this;
            r0 = 1
            r1.f41430c = r0
            return
    }

    @androidx.lifecycle.L(androidx.lifecycle.AbstractC2922u.a.ON_ANY)
    public void onLifecycleEvent() {
            r3 = this;
            boolean r0 = r3.f41430c
            if (r0 == 0) goto L24
            java.lang.Object r0 = r3.f41431d
            androidx.lifecycle.u r1 = r0.getLifecycle()
            androidx.lifecycle.u$b r1 = r1.b()
            androidx.lifecycle.u$b r2 = r3.f41428a
            int r1 = r1.compareTo(r2)
            if (r1 > 0) goto L24
            Ah.a r3 = r3.f41429b
            java.util.Objects.toString(r3)
            java.util.Objects.toString(r0)
            r3.g()
            r3.d()
        L24:
            return
    }

    @androidx.lifecycle.L(androidx.lifecycle.AbstractC2922u.a.ON_DESTROY)
    public void removeSelf() {
            r1 = this;
            java.lang.Object r0 = r1.f41431d
            androidx.lifecycle.u r0 = r0.getLifecycle()
            r0.d(r1)
            return
    }
}
