package Q5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements R5.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.net.ConnectivityManager f15670a;

    public e(android.net.ConnectivityManager r1) {
            r0 = this;
            r0.<init>()
            r0.f15670a = r1
            return
    }

    @Override // R5.f
    public final boolean a(U5.z r1) {
            r0 = this;
            java.lang.String r0 = "workSpec"
            kotlin.jvm.internal.l.g(r1, r0)
            M5.e r0 = r1.f22178j
            androidx.work.impl.utils.h r0 = r0.f12256b
            android.net.NetworkRequest r0 = r0.f34100a
            if (r0 == 0) goto Lf
            r0 = 1
            return r0
        Lf:
            r0 = 0
            return r0
    }

    @Override // R5.f
    public final Qj.C1823b b(M5.C1645e r3) {
            r2 = this;
            java.lang.String r0 = "constraints"
            kotlin.jvm.internal.l.g(r3, r0)
            Q5.d r0 = new Q5.d
            r1 = 0
            r0.<init>(r3, r2, r1)
            Qj.b r2 = com.apple.android.music.library3.Q0.h(r0)
            return r2
    }
}
