package p316p5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements p316p5.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f68095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object[] f68096b;

    /* JADX INFO: renamed from: p5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0798a {
        public static void a(p316p5.d r4, java.lang.Object[] r5) {
                if (r5 != 0) goto L4
                goto Lb5
            L4:
                int r0 = r5.length
                r1 = 0
            L6:
                if (r1 >= r0) goto Lb5
                r2 = r5[r1]
                int r1 = r1 + 1
                if (r2 != 0) goto L12
                r4.B(r1)
                goto L6
            L12:
                boolean r3 = r2 instanceof byte[]
                if (r3 == 0) goto L1c
                byte[] r2 = (byte[]) r2
                r4.A(r1, r2)
                goto L6
            L1c:
                boolean r3 = r2 instanceof java.lang.Float
                if (r3 == 0) goto L2b
                java.lang.Number r2 = (java.lang.Number) r2
                float r2 = r2.floatValue()
                double r2 = (double) r2
                r4.f(r1, r2)
                goto L6
            L2b:
                boolean r3 = r2 instanceof java.lang.Double
                if (r3 == 0) goto L39
                java.lang.Number r2 = (java.lang.Number) r2
                double r2 = r2.doubleValue()
                r4.f(r1, r2)
                goto L6
            L39:
                boolean r3 = r2 instanceof java.lang.Long
                if (r3 == 0) goto L47
                java.lang.Number r2 = (java.lang.Number) r2
                long r2 = r2.longValue()
                r4.y(r1, r2)
                goto L6
            L47:
                boolean r3 = r2 instanceof java.lang.Integer
                if (r3 == 0) goto L56
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                long r2 = (long) r2
                r4.y(r1, r2)
                goto L6
            L56:
                boolean r3 = r2 instanceof java.lang.Short
                if (r3 == 0) goto L65
                java.lang.Number r2 = (java.lang.Number) r2
                short r2 = r2.shortValue()
                long r2 = (long) r2
                r4.y(r1, r2)
                goto L6
            L65:
                boolean r3 = r2 instanceof java.lang.Byte
                if (r3 == 0) goto L74
                java.lang.Number r2 = (java.lang.Number) r2
                byte r2 = r2.byteValue()
                long r2 = (long) r2
                r4.y(r1, r2)
                goto L6
            L74:
                boolean r3 = r2 instanceof java.lang.String
                if (r3 == 0) goto L7e
                java.lang.String r2 = (java.lang.String) r2
                r4.b0(r1, r2)
                goto L6
            L7e:
                boolean r3 = r2 instanceof java.lang.Boolean
                if (r3 == 0) goto L94
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 == 0) goto L8d
                r2 = 1
                goto L8f
            L8d:
                r2 = 0
            L8f:
                r4.y(r1, r2)
                goto L6
            L94:
                java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r0 = "Cannot bind "
                r5.<init>(r0)
                r5.append(r2)
                java.lang.String r0 = " at index "
                r5.append(r0)
                r5.append(r1)
                java.lang.String r0 = " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String"
                r5.append(r0)
                java.lang.String r5 = r5.toString()
                r4.<init>(r5)
                throw r4
            Lb5:
                return
        }
    }

    public a(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "query"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public a(java.lang.String r2, java.lang.Object[] r3) {
            r1 = this;
            java.lang.String r0 = "query"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f68095a = r2
            r1.f68096b = r3
            return
    }

    @Override // p316p5.e
    public final void a(p316p5.d r1) {
            r0 = this;
            java.lang.Object[] r0 = r0.f68096b
            p316p5.a.C0798a.a(r1, r0)
            return
    }

    @Override // p316p5.e
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = r0.f68095a
            return r0
    }
}
