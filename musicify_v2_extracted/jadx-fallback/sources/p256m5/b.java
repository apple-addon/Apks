package p256m5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p218k5.e f65097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I.C1273x0 f65098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Re.M f65099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.LinkedHashMap f65100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f65101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.os.Bundle f65102f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f65103g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f65104h;

    public b(p218k5.e r2, I.C1273x0 r3) {
            r1 = this;
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f65097a = r2
            r1.f65098b = r3
            Re.M r2 = new Re.M
            r3 = 7
            r2.<init>(r3)
            r1.f65099c = r2
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            r1.f65100d = r2
            r2 = 1
            r1.f65104h = r2
            return
    }

    public final void a() {
            r3 = this;
            k5.e r0 = r3.f65097a
            androidx.lifecycle.u r1 = r0.getLifecycle()
            androidx.lifecycle.u$b r1 = r1.b()
            androidx.lifecycle.u$b r2 = androidx.lifecycle.AbstractC2922u.b.INITIALIZED
            if (r1 != r2) goto L2f
            boolean r1 = r3.f65101e
            if (r1 != 0) goto L27
            I.x0 r1 = r3.f65098b
            r1.invoke()
            androidx.lifecycle.u r0 = r0.getLifecycle()
            m5.a r1 = new m5.a
            r1.<init>(r3)
            r0.a(r1)
            r0 = 1
            r3.f65101e = r0
            return
        L27:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "SavedStateRegistry was already attached."
            r3.<init>(r0)
            throw r3
        L2f:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "Restarter must be created only during owner's initialization stage"
            r3.<init>(r0)
            throw r3
    }
}
