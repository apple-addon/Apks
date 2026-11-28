package V0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class d0 extends V0.AbstractC2555v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public V0.m0 f23242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f23243b;

    public d0() {
            r2 = this;
            r2.<init>()
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r2.f23243b = r0
            return
    }

    @Override // V0.AbstractC2555v
    public final void a(float r5, long r6, V0.W r8) {
            r4 = this;
            V0.m0 r0 = r4.f23242a
            r1 = 0
            if (r0 == 0) goto Ld
            long r2 = r4.f23243b
            boolean r2 = U0.f.a(r2, r6)
            if (r2 != 0) goto L33
        Ld:
            boolean r0 = U0.f.e(r6)
            if (r0 == 0) goto L1e
            r4.f23242a = r1
            r6 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r4.f23243b = r6
            r0 = r1
            goto L33
        L1e:
            V0.m0 r0 = r4.f23242a
            if (r0 != 0) goto L29
            V0.m0 r0 = new V0.m0
            r0.<init>()
            r4.f23242a = r0
        L29:
            android.graphics.Shader r2 = r4.b(r6)
            r0.f23292a = r2
            r4.f23242a = r0
            r4.f23243b = r6
        L33:
            long r6 = r8.a()
            long r2 = V0.C2558y.f23304b
            boolean r4 = V0.C2558y.c(r6, r2)
            if (r4 != 0) goto L42
            r8.c(r2)
        L42:
            android.graphics.Shader r4 = r8.g()
            if (r0 == 0) goto L4d
            java.lang.Object r6 = r0.f23292a
            android.graphics.Shader r6 = (android.graphics.Shader) r6
            goto L4e
        L4d:
            r6 = r1
        L4e:
            boolean r4 = kotlin.jvm.internal.l.c(r4, r6)
            if (r4 != 0) goto L5e
            if (r0 == 0) goto L5b
            java.lang.Object r4 = r0.f23292a
            r1 = r4
            android.graphics.Shader r1 = (android.graphics.Shader) r1
        L5b:
            r8.f(r1)
        L5e:
            float r4 = r8.getAlpha()
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L67
            return
        L67:
            r8.r(r5)
            return
    }

    public abstract android.graphics.Shader b(long r1);
}
