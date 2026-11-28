package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class O0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H.P0 f5679a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H.P0 f5680b = null;

    static {
            H.P0 r0 = new H.P0
            H.f1 r1 = new H.f1
            r5 = 0
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r7 = 127(0x7f, float:1.78E-43)
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0.<init>(r1)
            H.O0.f5679a = r0
            H.P0 r0 = new H.P0
            H.f1 r1 = new H.f1
            r7 = 95
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0.<init>(r1)
            H.O0.f5680b = r0
            return
    }

    public O0() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract H.f1 a();

    public final H.P0 b(H.O0 r9) {
            r8 = this;
            H.P0 r0 = new H.P0
            H.f1 r1 = new H.f1
            H.f1 r2 = r9.a()
            H.Q0 r2 = r2.f5792a
            if (r2 != 0) goto L12
            H.f1 r2 = r8.a()
            H.Q0 r2 = r2.f5792a
        L12:
            H.f1 r3 = r9.a()
            H.c1 r3 = r3.f5793b
            if (r3 != 0) goto L20
            H.f1 r3 = r8.a()
            H.c1 r3 = r3.f5793b
        L20:
            H.f1 r4 = r9.a()
            H.X r4 = r4.f5794c
            if (r4 != 0) goto L2e
            H.f1 r4 = r8.a()
            H.X r4 = r4.f5794c
        L2e:
            H.f1 r5 = r9.a()
            H.V0 r5 = r5.f5795d
            if (r5 != 0) goto L3c
            H.f1 r5 = r8.a()
            H.V0 r5 = r5.f5795d
        L3c:
            H.f1 r6 = r9.a()
            r6.getClass()
            H.f1 r6 = r8.a()
            r6.getClass()
            H.f1 r6 = r9.a()
            boolean r6 = r6.f5796e
            if (r6 != 0) goto L5d
            H.f1 r6 = r8.a()
            boolean r6 = r6.f5796e
            if (r6 == 0) goto L5b
            goto L5d
        L5b:
            r6 = 0
            goto L5e
        L5d:
            r6 = 1
        L5e:
            H.f1 r8 = r8.a()
            java.util.Map<java.lang.Object, java.lang.Object> r8 = r8.f5797f
            H.f1 r9 = r9.a()
            java.util.Map<java.lang.Object, java.lang.Object> r9 = r9.f5797f
            java.util.LinkedHashMap r7 = p042bi.H.v(r8, r9)
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0.<init>(r1)
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof H.O0
            if (r0 == 0) goto L16
            H.O0 r2 = (H.O0) r2
            H.f1 r2 = r2.a()
            H.f1 r1 = r1.a()
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 == 0) goto L16
            r1 = 1
            return r1
        L16:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r0 = this;
            H.f1 r0 = r0.a()
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            H.P0 r0 = H.O0.f5679a
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lb
            java.lang.String r3 = "ExitTransition.None"
            return r3
        Lb:
            H.P0 r0 = H.O0.f5680b
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L16
            java.lang.String r3 = "ExitTransition.KeepUntilTransitionsFinished"
            return r3
        L16:
            H.f1 r3 = r3.a()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ExitTransition: \nFade - "
            r0.<init>(r1)
            H.Q0 r1 = r3.f5792a
            r2 = 0
            if (r1 == 0) goto L2b
            java.lang.String r1 = r1.toString()
            goto L2c
        L2b:
            r1 = r2
        L2c:
            r0.append(r1)
            java.lang.String r1 = ",\nSlide - "
            r0.append(r1)
            H.c1 r1 = r3.f5793b
            if (r1 == 0) goto L3d
            java.lang.String r1 = r1.toString()
            goto L3e
        L3d:
            r1 = r2
        L3e:
            r0.append(r1)
            java.lang.String r1 = ",\nShrink - "
            r0.append(r1)
            H.X r1 = r3.f5794c
            if (r1 == 0) goto L4f
            java.lang.String r1 = r1.toString()
            goto L50
        L4f:
            r1 = r2
        L50:
            r0.append(r1)
            java.lang.String r1 = ",\nScale - "
            r0.append(r1)
            H.V0 r1 = r3.f5795d
            if (r1 == 0) goto L60
            java.lang.String r2 = r1.toString()
        L60:
            r0.append(r2)
            java.lang.String r1 = ",\nKeepUntilTransitionsFinished - "
            r0.append(r1)
            boolean r3 = r3.f5796e
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
