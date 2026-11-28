package Nj;

/* JADX INFO: renamed from: Nj.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1724t<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R f13655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Nj.InterfaceC1703i f13656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.q<java.lang.Throwable, R, p108ei.e, kotlin.Unit> f13657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Object f13658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.Throwable f13659e;

    public C1724t(R r1, Nj.InterfaceC1703i r2, p308oi.q<? super java.lang.Throwable, ? super R, ? super p108ei.e, kotlin.Unit> r3, java.lang.Object r4, java.lang.Throwable r5) {
            r0 = this;
            r0.<init>()
            r0.f13655a = r1
            r0.f13656b = r2
            r0.f13657c = r3
            r0.f13658d = r4
            r0.f13659e = r5
            return
    }

    public /* synthetic */ C1724t(java.lang.Object r3, Nj.InterfaceC1703i r4, p308oi.q r5, java.util.concurrent.CancellationException r6, int r7) {
            r2 = this;
            r0 = r7 & 2
            r1 = 0
            if (r0 == 0) goto L6
            r4 = r1
        L6:
            r0 = r7 & 4
            if (r0 == 0) goto Lb
            r5 = r1
        Lb:
            r7 = r7 & 16
            if (r7 == 0) goto L11
            r7 = r1
            goto L12
        L11:
            r7 = r6
        L12:
            r6 = 0
            r2.<init>(r3, r4, r5, r6, r7)
            return
    }

    public static Nj.C1724t a(Nj.C1724t r6, Nj.InterfaceC1703i r7, java.util.concurrent.CancellationException r8, int r9) {
            R r1 = r6.f13655a
            r0 = r9 & 2
            if (r0 == 0) goto L8
            Nj.i r7 = r6.f13656b
        L8:
            r2 = r7
            oi.q<java.lang.Throwable, R, ei.e, kotlin.Unit> r3 = r6.f13657c
            java.lang.Object r4 = r6.f13658d
            r7 = r9 & 16
            if (r7 == 0) goto L13
            java.lang.Throwable r8 = r6.f13659e
        L13:
            r5 = r8
            r6.getClass()
            Nj.t r0 = new Nj.t
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Nj.C1724t
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Nj.t r5 = (Nj.C1724t) r5
            R r1 = r5.f13655a
            R r3 = r4.f13655a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            Nj.i r1 = r4.f13656b
            Nj.i r3 = r5.f13656b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            oi.q<java.lang.Throwable, R, ei.e, kotlin.Unit> r1 = r4.f13657c
            oi.q<java.lang.Throwable, R, ei.e, kotlin.Unit> r3 = r5.f13657c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.Object r1 = r4.f13658d
            java.lang.Object r3 = r5.f13658d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.Throwable r4 = r4.f13659e
            java.lang.Throwable r5 = r5.f13659e
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L43
            return r2
        L43:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            R r1 = r3.f13655a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            Nj.i r2 = r3.f13656b
            if (r2 != 0) goto L13
            r2 = r0
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r1 = r1 + r2
            int r1 = r1 * 31
            oi.q<java.lang.Throwable, R, ei.e, kotlin.Unit> r2 = r3.f13657c
            if (r2 != 0) goto L20
            r2 = r0
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.Object r2 = r3.f13658d
            if (r2 != 0) goto L2d
            r2 = r0
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.Throwable r3 = r3.f13659e
            if (r3 != 0) goto L39
            goto L3d
        L39:
            int r0 = r3.hashCode()
        L3d:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CompletedContinuation(result="
            r0.<init>(r1)
            R r1 = r2.f13655a
            r0.append(r1)
            java.lang.String r1 = ", cancelHandler="
            r0.append(r1)
            Nj.i r1 = r2.f13656b
            r0.append(r1)
            java.lang.String r1 = ", onCancellation="
            r0.append(r1)
            oi.q<java.lang.Throwable, R, ei.e, kotlin.Unit> r1 = r2.f13657c
            r0.append(r1)
            java.lang.String r1 = ", idempotentResume="
            r0.append(r1)
            java.lang.Object r1 = r2.f13658d
            r0.append(r1)
            java.lang.String r1 = ", cancelCause="
            r0.append(r1)
            java.lang.Throwable r2 = r2.f13659e
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
