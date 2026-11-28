package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.datastore.preferences.protobuf.I.a f30611b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.datastore.preferences.protobuf.I.c f30612a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements androidx.datastore.preferences.protobuf.P {
        @Override // androidx.datastore.preferences.protobuf.P
        public final androidx.datastore.preferences.protobuf.O a(java.lang.Class<?> r1) {
                r0 = this;
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "This should never be called."
                r0.<init>(r1)
                throw r0
        }

        @Override // androidx.datastore.preferences.protobuf.P
        public final boolean b(java.lang.Class<?> r1) {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30613a = null;

        static {
                androidx.datastore.preferences.protobuf.b0[] r0 = androidx.datastore.preferences.protobuf.b0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.datastore.preferences.protobuf.I.b.f30613a = r0
                androidx.datastore.preferences.protobuf.b0 r1 = androidx.datastore.preferences.protobuf.b0.PROTO3     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements androidx.datastore.preferences.protobuf.P {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.datastore.preferences.protobuf.P[] f30614a;

        @Override // androidx.datastore.preferences.protobuf.P
        public final androidx.datastore.preferences.protobuf.O a(java.lang.Class<?> r5) {
                r4 = this;
                androidx.datastore.preferences.protobuf.P[] r4 = r4.f30614a
                int r0 = r4.length
                r1 = 0
            L4:
                if (r1 >= r0) goto L16
                r2 = r4[r1]
                boolean r3 = r2.b(r5)
                if (r3 == 0) goto L13
                androidx.datastore.preferences.protobuf.O r4 = r2.a(r5)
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

        @Override // androidx.datastore.preferences.protobuf.P
        public final boolean b(java.lang.Class<?> r5) {
                r4 = this;
                androidx.datastore.preferences.protobuf.P[] r4 = r4.f30614a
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
            androidx.datastore.preferences.protobuf.I$a r0 = new androidx.datastore.preferences.protobuf.I$a
            r0.<init>()
            androidx.datastore.preferences.protobuf.I.f30611b = r0
            return
    }

    public I() {
            r6 = this;
            r0 = 0
            androidx.datastore.preferences.protobuf.I$c r1 = new androidx.datastore.preferences.protobuf.I$c
            androidx.datastore.preferences.protobuf.c0 r2 = androidx.datastore.preferences.protobuf.c0.f30647c
            androidx.datastore.preferences.protobuf.I$a r2 = androidx.datastore.preferences.protobuf.I.f30611b
            java.lang.String r3 = "androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory"
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch: java.lang.Exception -> L1f
            java.lang.String r4 = "getInstance"
            java.lang.Class[] r5 = new java.lang.Class[r0]     // Catch: java.lang.Exception -> L1f
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r4, r5)     // Catch: java.lang.Exception -> L1f
            java.lang.Object[] r4 = new java.lang.Object[r0]     // Catch: java.lang.Exception -> L1f
            r5 = 0
            java.lang.Object r3 = r3.invoke(r5, r4)     // Catch: java.lang.Exception -> L1f
            androidx.datastore.preferences.protobuf.P r3 = (androidx.datastore.preferences.protobuf.P) r3     // Catch: java.lang.Exception -> L1f
            r2 = r3
        L1f:
            r3 = 2
            androidx.datastore.preferences.protobuf.P[] r3 = new androidx.datastore.preferences.protobuf.P[r3]
            androidx.datastore.preferences.protobuf.v r4 = androidx.datastore.preferences.protobuf.C2848v.f30763a
            r3[r0] = r4
            r0 = 1
            r3[r0] = r2
            r1.<init>()
            r1.f30614a = r3
            r6.<init>()
            java.nio.charset.Charset r0 = androidx.datastore.preferences.protobuf.C2851y.f30768a
            r6.f30612a = r1
            return
    }
}
