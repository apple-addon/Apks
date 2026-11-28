package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.glance.appwidget.protobuf.d0 f31265c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.glance.appwidget.protobuf.J f31266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.ConcurrentHashMap f31267b;

    static {
            androidx.glance.appwidget.protobuf.d0 r0 = new androidx.glance.appwidget.protobuf.d0
            r0.<init>()
            androidx.glance.appwidget.protobuf.d0.f31265c = r0
            return
    }

    public d0() {
            r1 = this;
            r1.<init>()
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r1.f31267b = r0
            androidx.glance.appwidget.protobuf.J r0 = new androidx.glance.appwidget.protobuf.J
            r0.<init>()
            r1.f31266a = r0
            return
    }

    public final <T> androidx.glance.appwidget.protobuf.g0<T> a(java.lang.Class<T> r12) {
            r11 = this;
            java.lang.String r0 = "messageType"
            androidx.glance.appwidget.protobuf.C2902z.a(r12, r0)
            java.util.concurrent.ConcurrentHashMap r0 = r11.f31267b
            java.lang.Object r1 = r0.get(r12)
            androidx.glance.appwidget.protobuf.g0 r1 = (androidx.glance.appwidget.protobuf.g0) r1
            if (r1 != 0) goto Ldc
            androidx.glance.appwidget.protobuf.J r11 = r11.f31266a
            r11.getClass()
            java.lang.Class<?> r1 = androidx.glance.appwidget.protobuf.h0.f31285a
            java.lang.Class<androidx.glance.appwidget.protobuf.x> r1 = androidx.glance.appwidget.protobuf.AbstractC2900x.class
            boolean r2 = r1.isAssignableFrom(r12)
            if (r2 != 0) goto L31
            java.lang.Class<?> r2 = androidx.glance.appwidget.protobuf.h0.f31285a
            if (r2 == 0) goto L31
            boolean r2 = r2.isAssignableFrom(r12)
            if (r2 == 0) goto L29
            goto L31
        L29:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "Message classes must extend GeneratedMessage or GeneratedMessageLite"
            r11.<init>(r12)
            throw r11
        L31:
            androidx.glance.appwidget.protobuf.J$c r11 = r11.f31232a
            androidx.glance.appwidget.protobuf.P r11 = r11.a(r12)
            boolean r2 = r11.a()
            java.lang.String r3 = "Protobuf runtime is not correctly loaded."
            if (r2 == 0) goto L6b
            boolean r1 = r1.isAssignableFrom(r12)
            if (r1 == 0) goto L54
            androidx.glance.appwidget.protobuf.o0 r1 = androidx.glance.appwidget.protobuf.h0.f31287c
            androidx.glance.appwidget.protobuf.r r2 = androidx.glance.appwidget.protobuf.C2895s.f31370a
            androidx.glance.appwidget.protobuf.S r11 = r11.b()
            androidx.glance.appwidget.protobuf.W r3 = new androidx.glance.appwidget.protobuf.W
            r3.<init>(r1, r2, r11)
            goto Lcf
        L54:
            androidx.glance.appwidget.protobuf.m0<?, ?> r1 = androidx.glance.appwidget.protobuf.h0.f31286b
            androidx.glance.appwidget.protobuf.q<?> r2 = androidx.glance.appwidget.protobuf.C2895s.f31371b
            if (r2 == 0) goto L65
            androidx.glance.appwidget.protobuf.S r11 = r11.b()
            androidx.glance.appwidget.protobuf.W r3 = new androidx.glance.appwidget.protobuf.W
            r3.<init>(r1, r2, r11)
            goto Lcf
        L65:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            r11.<init>(r3)
            throw r11
        L6b:
            boolean r1 = r1.isAssignableFrom(r12)
            r2 = 1
            r4 = 0
            if (r1 == 0) goto L9f
            androidx.glance.appwidget.protobuf.Y r6 = androidx.glance.appwidget.protobuf.Z.f31261b
            androidx.glance.appwidget.protobuf.G r7 = androidx.glance.appwidget.protobuf.H.f31228b
            androidx.glance.appwidget.protobuf.o0 r8 = androidx.glance.appwidget.protobuf.h0.f31287c
            int[] r1 = androidx.glance.appwidget.protobuf.J.b.f31233a
            androidx.glance.appwidget.protobuf.c0 r3 = r11.c()
            int r3 = r3.ordinal()
            r1 = r1[r3]
            if (r1 == r2) goto L8b
            androidx.glance.appwidget.protobuf.r r1 = androidx.glance.appwidget.protobuf.C2895s.f31370a
            r9 = r1
            goto L8c
        L8b:
            r9 = r4
        L8c:
            androidx.glance.appwidget.protobuf.N r10 = androidx.glance.appwidget.protobuf.O.f31238b
            int[] r1 = androidx.glance.appwidget.protobuf.V.f31240p
            boolean r1 = r11 instanceof androidx.glance.appwidget.protobuf.f0
            if (r1 == 0) goto L9c
            r5 = r11
            androidx.glance.appwidget.protobuf.f0 r5 = (androidx.glance.appwidget.protobuf.f0) r5
            androidx.glance.appwidget.protobuf.V r3 = androidx.glance.appwidget.protobuf.V.B(r5, r6, r7, r8, r9, r10)
            goto Lcf
        L9c:
            androidx.glance.appwidget.protobuf.k0 r11 = (androidx.glance.appwidget.protobuf.k0) r11
            throw r4
        L9f:
            androidx.glance.appwidget.protobuf.X r6 = androidx.glance.appwidget.protobuf.Z.f31260a
            androidx.glance.appwidget.protobuf.F r7 = androidx.glance.appwidget.protobuf.H.f31227a
            androidx.glance.appwidget.protobuf.m0<?, ?> r8 = androidx.glance.appwidget.protobuf.h0.f31286b
            int[] r1 = androidx.glance.appwidget.protobuf.J.b.f31233a
            androidx.glance.appwidget.protobuf.c0 r5 = r11.c()
            int r5 = r5.ordinal()
            r1 = r1[r5]
            if (r1 == r2) goto Lbf
            androidx.glance.appwidget.protobuf.q<?> r1 = androidx.glance.appwidget.protobuf.C2895s.f31371b
            if (r1 == 0) goto Lb9
            r9 = r1
            goto Lc0
        Lb9:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            r11.<init>(r3)
            throw r11
        Lbf:
            r9 = r4
        Lc0:
            androidx.glance.appwidget.protobuf.M r10 = androidx.glance.appwidget.protobuf.O.f31237a
            int[] r1 = androidx.glance.appwidget.protobuf.V.f31240p
            boolean r1 = r11 instanceof androidx.glance.appwidget.protobuf.f0
            if (r1 == 0) goto Ld9
            r5 = r11
            androidx.glance.appwidget.protobuf.f0 r5 = (androidx.glance.appwidget.protobuf.f0) r5
            androidx.glance.appwidget.protobuf.V r3 = androidx.glance.appwidget.protobuf.V.B(r5, r6, r7, r8, r9, r10)
        Lcf:
            java.lang.Object r11 = r0.putIfAbsent(r12, r3)
            androidx.glance.appwidget.protobuf.g0 r11 = (androidx.glance.appwidget.protobuf.g0) r11
            if (r11 == 0) goto Ld8
            return r11
        Ld8:
            return r3
        Ld9:
            androidx.glance.appwidget.protobuf.k0 r11 = (androidx.glance.appwidget.protobuf.k0) r11
            throw r4
        Ldc:
            return r1
    }
}
