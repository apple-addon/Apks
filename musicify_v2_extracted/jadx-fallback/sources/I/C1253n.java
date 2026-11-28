package I;

import I.AbstractC1262s;

/* JADX INFO: renamed from: I.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1253n<T, V extends I.AbstractC1262s> implements p506z0.D1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I.S0<T, V> f6802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.C0 f6803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public V f6804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f6805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f6806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6807f;

    public /* synthetic */ C1253n(I.S0 r10, java.lang.Object r11, I.AbstractC1262s r12, int r13) {
            r9 = this;
            r13 = r13 & 4
            if (r13 == 0) goto L5
            r12 = 0
        L5:
            r3 = r12
            r8 = 0
            r4 = -9223372036854775808
            r6 = -9223372036854775808
            r0 = r9
            r1 = r10
            r2 = r11
            r0.<init>(r1, r2, r3, r4, r6, r8)
            return
    }

    public C1253n(I.S0<T, V> r2, T r3, V r4, long r5, long r7, boolean r9) {
            r1 = this;
            r1.<init>()
            r1.f6802a = r2
            z0.C0 r0 = C4.f.h(r3)
            r1.f6803b = r0
            if (r4 == 0) goto L12
            I.s r2 = Gj.r.e(r4)
            goto L1f
        L12:
            oi.l r2 = r2.a()
            java.lang.Object r2 = r2.invoke(r3)
            I.s r2 = (I.AbstractC1262s) r2
            r2.d()
        L1f:
            r1.f6804c = r2
            r1.f6805d = r5
            r1.f6806e = r7
            r1.f6807f = r9
            return
    }

    public final T d() {
            r1 = this;
            I.S0<T, V extends I.s> r0 = r1.f6802a
            oi.l r0 = r0.b()
            V extends I.s r1 = r1.f6804c
            java.lang.Object r1 = r0.invoke(r1)
            return r1
    }

    @Override // p506z0.D1
    public final T getValue() {
            r0 = this;
            z0.C0 r0 = r0.f6803b
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AnimationState(value="
            r0.<init>(r1)
            z0.C0 r1 = r3.f6803b
            java.lang.Object r1 = r1.getValue()
            r0.append(r1)
            java.lang.String r1 = ", velocity="
            r0.append(r1)
            java.lang.Object r1 = r3.d()
            r0.append(r1)
            java.lang.String r1 = ", isRunning="
            r0.append(r1)
            boolean r1 = r3.f6807f
            r0.append(r1)
            java.lang.String r1 = ", lastFrameTimeNanos="
            r0.append(r1)
            long r1 = r3.f6805d
            r0.append(r1)
            java.lang.String r1 = ", finishedTimeNanos="
            r0.append(r1)
            long r1 = r3.f6806e
            r0.append(r1)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
