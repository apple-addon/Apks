package Gj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class r implements Re.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5571a;

    public /* synthetic */ r(int r1) {
            r0 = this;
            r0.f5571a = r1
            r0.<init>()
            return
    }

    public static void b(java.lang.StringBuilder r1, java.lang.Object r2, p308oi.l r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            if (r3 == 0) goto L11
            java.lang.Object r2 = r3.invoke(r2)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r1.append(r2)
            return
        L11:
            if (r2 != 0) goto L15
            r3 = 1
            goto L17
        L15:
            boolean r3 = r2 instanceof java.lang.CharSequence
        L17:
            if (r3 == 0) goto L1f
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r1.append(r2)
            return
        L1f:
            boolean r3 = r2 instanceof java.lang.Character
            if (r3 == 0) goto L2d
            java.lang.Character r2 = (java.lang.Character) r2
            char r2 = r2.charValue()
            r1.append(r2)
            return
        L2d:
            java.lang.String r2 = r2.toString()
            r1.append(r2)
            return
    }

    public static final O0.i c(O0.i r1, p268mh.C5525w r2, p397t7.d r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "layer"
            kotlin.jvm.internal.l.g(r3, r0)
            int r3 = r3.ordinal()
            float r3 = (float) r3
            r0 = 4
            O0.i r1 = Gj.f.k(r1, r2, r3, r0)
            return r1
    }

    public static final int d(long[] r5, long r6) {
            int r0 = r5.length
            int r0 = r0 + (-1)
            r1 = 0
        L4:
            if (r1 > r0) goto L19
            int r2 = r1 + r0
            int r2 = r2 >>> 1
            r3 = r5[r2]
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 <= 0) goto L13
            int r1 = r2 + 1
            goto L4
        L13:
            if (r3 >= 0) goto L18
            int r0 = r2 + (-1)
            goto L4
        L18:
            return r2
        L19:
            int r1 = r1 + 1
            int r5 = -r1
            return r5
    }

    public static final I.AbstractC1262s e(I.AbstractC1262s r4) {
            I.s r0 = r4.c()
            int r1 = r0.b()
            r2 = 0
        L9:
            if (r2 >= r1) goto L15
            float r3 = r4.a(r2)
            r0.e(r3, r2)
            int r2 = r2 + 1
            goto L9
        L15:
            return r0
    }

    public static final int f(p523zi.h r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.util.List r1 = r1.b()
            int r1 = r1.size()
            return r1
    }

    public static final p291o1.N g(p291o1.N r2) {
            o1.d0 r2 = r2.f66571M
            o1.E r2 = r2.f66708M
        L4:
            o1.E r0 = r2.H()
            r1 = 0
            if (r0 == 0) goto Le
            o1.E r0 = r0.f66495j
            goto Lf
        Le:
            r0 = r1
        Lf:
            if (r0 == 0) goto L29
            o1.E r0 = r2.H()
            if (r0 == 0) goto L19
            o1.E r1 = r0.f66495j
        L19:
            kotlin.jvm.internal.l.d(r1)
            o1.E r2 = r2.H()
            kotlin.jvm.internal.l.d(r2)
            o1.E r2 = r2.f66495j
            kotlin.jvm.internal.l.d(r2)
            goto L4
        L29:
            o1.b0 r2 = r2.f66494i0
            o1.d0 r2 = r2.f66678d
            o1.N r2 = r2.l1()
            kotlin.jvm.internal.l.d(r2)
            return r2
    }

    public static final Nj.C1706j0 h(java.lang.String r2) {
            java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
            r0.<init>()
            Nj.O0 r1 = new Nj.O0
            r1.<init>(r2, r0)
            r2 = 1
            java.util.concurrent.ScheduledExecutorService r2 = java.util.concurrent.Executors.newScheduledThreadPool(r2, r1)
            java.util.concurrent.ExecutorService r2 = java.util.concurrent.Executors.unconfigurableExecutorService(r2)
            Nj.j0 r0 = new Nj.j0
            r0.<init>(r2)
            return r0
    }

    public static final java.lang.Long i(java.lang.Long r5) {
            r0 = 0
            if (r5 == 0) goto Le
            long r1 = r5.longValue()
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto Le
            return r5
        Le:
            return r0
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f5571a
            switch(r2) {
                case 5: goto L17;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.l()
            int r2 = (int) r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L17:
            com.google.android.gms.internal.measurement.L5 r2 = com.google.android.gms.internal.measurement.L5.f53551b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.P5 r2 = (com.google.android.gms.internal.measurement.P5) r2
            boolean r2 = r2.d()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }
}
