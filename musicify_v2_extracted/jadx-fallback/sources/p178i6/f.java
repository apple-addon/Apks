package p178i6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends androidx.lifecycle.AbstractC2922u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p178i6.f f59583b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i6.f.a f59584c = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements androidx.lifecycle.C {
        @Override // androidx.lifecycle.C
        public final androidx.lifecycle.AbstractC2922u getLifecycle() {
                r0 = this;
                i6.f r0 = p178i6.f.f59583b
                return r0
        }
    }

    static {
            i6.f r0 = new i6.f
            r0.<init>()
            p178i6.f.f59583b = r0
            i6.f$a r0 = new i6.f$a
            r0.<init>()
            p178i6.f.f59584c = r0
            return
    }

    @Override // androidx.lifecycle.AbstractC2922u
    public final void a(androidx.lifecycle.B r1) {
            r0 = this;
            boolean r0 = r1 instanceof androidx.lifecycle.InterfaceC2910h
            if (r0 == 0) goto L12
            androidx.lifecycle.h r1 = (androidx.lifecycle.InterfaceC2910h) r1
            i6.f$a r0 = p178i6.f.f59584c
            r1.onCreate(r0)
            r1.onStart(r0)
            r1.onResume(r0)
            return
        L12:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = " must implement androidx.lifecycle.DefaultLifecycleObserver."
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    @Override // androidx.lifecycle.AbstractC2922u
    public final androidx.lifecycle.AbstractC2922u.b b() {
            r0 = this;
            androidx.lifecycle.u$b r0 = androidx.lifecycle.AbstractC2922u.b.RESUMED
            return r0
    }

    @Override // androidx.lifecycle.AbstractC2922u
    public final void d(androidx.lifecycle.B r1) {
            r0 = this;
            return
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "coil.request.GlobalLifecycle"
            return r0
    }
}
