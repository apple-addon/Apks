package Xe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.b0<java.lang.String, Xe.i> f26367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F.b0<java.lang.String, android.animation.PropertyValuesHolder[]> f26368b;

    public h() {
            r1 = this;
            r1.<init>()
            F.b0 r0 = new F.b0
            r0.<init>()
            r1.f26367a = r0
            F.b0 r0 = new F.b0
            r0.<init>()
            r1.f26368b = r0
            return
    }

    public static Xe.h a(android.content.Context r1, android.content.res.TypedArray r2, int r3) {
            boolean r0 = r2.hasValue(r3)
            if (r0 == 0) goto L12
            r0 = 0
            int r2 = r2.getResourceId(r3, r0)
            if (r2 == 0) goto L12
            Xe.h r1 = b(r1, r2)
            return r1
        L12:
            r1 = 0
            return r1
    }

    public static Xe.h b(android.content.Context r2, int r3) {
            r0 = 0
            android.animation.Animator r2 = android.animation.AnimatorInflater.loadAnimator(r2, r3)     // Catch: java.lang.Exception -> L24
            boolean r1 = r2 instanceof android.animation.AnimatorSet     // Catch: java.lang.Exception -> L24
            if (r1 == 0) goto L14
            android.animation.AnimatorSet r2 = (android.animation.AnimatorSet) r2     // Catch: java.lang.Exception -> L24
            java.util.ArrayList r2 = r2.getChildAnimations()     // Catch: java.lang.Exception -> L24
            Xe.h r2 = c(r2)     // Catch: java.lang.Exception -> L24
            return r2
        L14:
            if (r2 == 0) goto L23
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Exception -> L24
            r1.<init>()     // Catch: java.lang.Exception -> L24
            r1.add(r2)     // Catch: java.lang.Exception -> L24
            Xe.h r2 = c(r1)     // Catch: java.lang.Exception -> L24
            return r2
        L23:
            return r0
        L24:
            java.lang.Integer.toHexString(r3)
            return r0
    }

    public static Xe.h c(java.util.ArrayList r13) {
            Xe.h r0 = new Xe.h
            r0.<init>()
            int r1 = r13.size()
            r2 = 0
            r3 = r2
        Lb:
            if (r3 >= r1) goto L83
            java.lang.Object r4 = r13.get(r3)
            android.animation.Animator r4 = (android.animation.Animator) r4
            boolean r5 = r4 instanceof android.animation.ObjectAnimator
            if (r5 == 0) goto L6f
            android.animation.ObjectAnimator r4 = (android.animation.ObjectAnimator) r4
            java.lang.String r5 = r4.getPropertyName()
            android.animation.PropertyValuesHolder[] r6 = r4.getValues()
            r0.h(r5, r6)
            java.lang.String r5 = r4.getPropertyName()
            Xe.i r6 = new Xe.i
            long r7 = r4.getStartDelay()
            long r9 = r4.getDuration()
            android.animation.TimeInterpolator r11 = r4.getInterpolator()
            boolean r12 = r11 instanceof android.view.animation.AccelerateDecelerateInterpolator
            if (r12 != 0) goto L4b
            if (r11 != 0) goto L3d
            goto L4b
        L3d:
            boolean r12 = r11 instanceof android.view.animation.AccelerateInterpolator
            if (r12 == 0) goto L44
            o3.a r11 = Xe.b.f26357c
            goto L4d
        L44:
            boolean r12 = r11 instanceof android.view.animation.DecelerateInterpolator
            if (r12 == 0) goto L4d
            o3.c r11 = Xe.b.f26358d
            goto L4d
        L4b:
            o3.b r11 = Xe.b.f26356b
        L4d:
            r6.<init>()
            r6.f26372d = r2
            r12 = 1
            r6.f26373e = r12
            r6.f26369a = r7
            r6.f26370b = r9
            r6.f26371c = r11
            int r7 = r4.getRepeatCount()
            r6.f26372d = r7
            int r4 = r4.getRepeatMode()
            r6.f26373e = r4
            F.b0<java.lang.String, Xe.i> r4 = r0.f26367a
            r4.put(r5, r6)
            int r3 = r3 + 1
            goto Lb
        L6f:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Animator must be an ObjectAnimator: "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            r13.<init>(r0)
            throw r13
        L83:
            return r0
    }

    public final <T> android.animation.ObjectAnimator d(java.lang.String r2, T r3, android.util.Property<T, ?> r4) {
            r1 = this;
            android.animation.PropertyValuesHolder[] r0 = r1.e(r2)
            android.animation.ObjectAnimator r3 = android.animation.ObjectAnimator.ofPropertyValuesHolder(r3, r0)
            r3.setProperty(r4)
            Xe.i r1 = r1.f(r2)
            r1.a(r3)
            return r3
    }

    public final android.animation.PropertyValuesHolder[] e(java.lang.String r3) {
            r2 = this;
            boolean r0 = r2.g(r3)
            if (r0 == 0) goto L21
            F.b0<java.lang.String, android.animation.PropertyValuesHolder[]> r2 = r2.f26368b
            java.lang.Object r2 = r2.get(r3)
            android.animation.PropertyValuesHolder[] r2 = (android.animation.PropertyValuesHolder[]) r2
            int r3 = r2.length
            android.animation.PropertyValuesHolder[] r3 = new android.animation.PropertyValuesHolder[r3]
            r0 = 0
        L12:
            int r1 = r2.length
            if (r0 >= r1) goto L20
            r1 = r2[r0]
            android.animation.PropertyValuesHolder r1 = r1.clone()
            r3[r0] = r1
            int r0 = r0 + 1
            goto L12
        L20:
            return r3
        L21:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>()
            throw r2
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof Xe.h
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            Xe.h r2 = (Xe.h) r2
            F.b0<java.lang.String, Xe.i> r1 = r1.f26367a
            F.b0<java.lang.String, Xe.i> r2 = r2.f26367a
            boolean r1 = r1.equals(r2)
            return r1
    }

    public final Xe.i f(java.lang.String r2) {
            r1 = this;
            F.b0<java.lang.String, Xe.i> r1 = r1.f26367a
            java.lang.Object r0 = r1.get(r2)
            if (r0 == 0) goto Lf
            java.lang.Object r1 = r1.get(r2)
            Xe.i r1 = (Xe.i) r1
            return r1
        Lf:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>()
            throw r1
    }

    public final boolean g(java.lang.String r1) {
            r0 = this;
            F.b0<java.lang.String, android.animation.PropertyValuesHolder[]> r0 = r0.f26368b
            java.lang.Object r0 = r0.get(r1)
            if (r0 == 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    public final void h(java.lang.String r1, android.animation.PropertyValuesHolder[] r2) {
            r0 = this;
            F.b0<java.lang.String, android.animation.PropertyValuesHolder[]> r0 = r0.f26368b
            r0.put(r1, r2)
            return
    }

    public final int hashCode() {
            r0 = this;
            F.b0<java.lang.String, Xe.i> r0 = r0.f26367a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "\n"
            r0.<init>(r1)
            java.lang.Class<Xe.h> r1 = Xe.h.class
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            r1 = 123(0x7b, float:1.72E-43)
            r0.append(r1)
            int r1 = java.lang.System.identityHashCode(r2)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = " timings: "
            r0.append(r1)
            F.b0<java.lang.String, Xe.i> r2 = r2.f26367a
            r0.append(r2)
            java.lang.String r2 = "}\n"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
