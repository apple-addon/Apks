package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.glance.appwidget.protobuf.J.a f31231b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.glance.appwidget.protobuf.J.c f31232a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements androidx.glance.appwidget.protobuf.Q {
        @Override // androidx.glance.appwidget.protobuf.Q
        public final androidx.glance.appwidget.protobuf.P a(java.lang.Class<?> r1) {
                r0 = this;
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "This should never be called."
                r0.<init>(r1)
                throw r0
        }

        @Override // androidx.glance.appwidget.protobuf.Q
        public final boolean b(java.lang.Class<?> r1) {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31233a = null;

        static {
                androidx.glance.appwidget.protobuf.c0[] r0 = androidx.glance.appwidget.protobuf.c0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.glance.appwidget.protobuf.J.b.f31233a = r0
                androidx.glance.appwidget.protobuf.c0 r1 = androidx.glance.appwidget.protobuf.c0.PROTO3     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements androidx.glance.appwidget.protobuf.Q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.glance.appwidget.protobuf.Q[] f31234a;

        @Override // androidx.glance.appwidget.protobuf.Q
        public final androidx.glance.appwidget.protobuf.P a(java.lang.Class<?> r5) {
                r4 = this;
                androidx.glance.appwidget.protobuf.Q[] r4 = r4.f31234a
                int r0 = r4.length
                r1 = 0
            L4:
                if (r1 >= r0) goto L16
                r2 = r4[r1]
                boolean r3 = r2.b(r5)
                if (r3 == 0) goto L13
                androidx.glance.appwidget.protobuf.P r4 = r2.a(r5)
                return r4
            L13:
                int r1 = r1 + 1
                goto L4
            L16:
                java.lang.UnsupportedOperationException r4 = new java.lang.UnsupportedOperationException
                java.lang.String r5 = r5.getName()
                java.lang.String r0 = "No factory is available for message type: "
                java.lang.String r5 = r0.concat(r5)
                r4.<init>(r5)
                throw r4
        }

        @Override // androidx.glance.appwidget.protobuf.Q
        public final boolean b(java.lang.Class<?> r5) {
                r4 = this;
                androidx.glance.appwidget.protobuf.Q[] r4 = r4.f31234a
                int r0 = r4.length
                r1 = 0
                r2 = r1
            L5:
                if (r2 >= r0) goto L14
                r3 = r4[r2]
                boolean r3 = r3.b(r5)
                if (r3 == 0) goto L11
                r4 = 1
                return r4
            L11:
                int r2 = r2 + 1
                goto L5
            L14:
                return r1
        }
    }

    static {
            androidx.glance.appwidget.protobuf.J$a r0 = new androidx.glance.appwidget.protobuf.J$a
            r0.<init>()
            androidx.glance.appwidget.protobuf.J.f31231b = r0
            return
    }

    public J() {
            r6 = this;
            r0 = 0
            androidx.glance.appwidget.protobuf.J$c r1 = new androidx.glance.appwidget.protobuf.J$c
            androidx.glance.appwidget.protobuf.d0 r2 = androidx.glance.appwidget.protobuf.d0.f31265c
            androidx.glance.appwidget.protobuf.J$a r2 = androidx.glance.appwidget.protobuf.J.f31231b
            java.lang.String r3 = "androidx.glance.appwidget.protobuf.DescriptorMessageInfoFactory"
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch: java.lang.Exception -> L1f
            java.lang.String r4 = "getInstance"
            java.lang.Class[] r5 = new java.lang.Class[r0]     // Catch: java.lang.Exception -> L1f
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r4, r5)     // Catch: java.lang.Exception -> L1f
            java.lang.Object[] r4 = new java.lang.Object[r0]     // Catch: java.lang.Exception -> L1f
            r5 = 0
            java.lang.Object r3 = r3.invoke(r5, r4)     // Catch: java.lang.Exception -> L1f
            androidx.glance.appwidget.protobuf.Q r3 = (androidx.glance.appwidget.protobuf.Q) r3     // Catch: java.lang.Exception -> L1f
            r2 = r3
        L1f:
            r3 = 2
            androidx.glance.appwidget.protobuf.Q[] r3 = new androidx.glance.appwidget.protobuf.Q[r3]
            androidx.glance.appwidget.protobuf.w r4 = androidx.glance.appwidget.protobuf.C2899w.f31383a
            r3[r0] = r4
            r0 = 1
            r3[r0] = r2
            r1.<init>()
            r1.f31234a = r3
            r6.<init>()
            java.nio.charset.Charset r0 = androidx.glance.appwidget.protobuf.C2902z.f31389a
            r6.f31232a = r1
            return
    }
}
