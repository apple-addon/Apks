package Kg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Ig.e, Ig.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f11019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.util.JsonWriter f11020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.HashMap f11021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.HashMap f11022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Kg.a f11023e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f11024f;

    public e(java.io.Writer r2, java.util.HashMap r3, java.util.HashMap r4, Kg.a r5, boolean r6) {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.f11019a = r0
            android.util.JsonWriter r0 = new android.util.JsonWriter
            r0.<init>(r2)
            r1.f11020b = r0
            r1.f11021c = r3
            r1.f11022d = r4
            r1.f11023e = r5
            r1.f11024f = r6
            return
    }

    @Override // Ig.e
    public final Ig.e a(Ig.c r2, double r3) throws java.io.IOException {
            r1 = this;
            java.lang.String r2 = r2.f7631a
            r1.j()
            android.util.JsonWriter r0 = r1.f11020b
            r0.name(r2)
            r1.j()
            r0.value(r3)
            return r1
    }

    @Override // Ig.e
    public final Ig.e b(Ig.c r2, long r3) throws java.io.IOException {
            r1 = this;
            java.lang.String r2 = r2.f7631a
            r1.j()
            android.util.JsonWriter r0 = r1.f11020b
            r0.name(r2)
            r1.j()
            r0.value(r3)
            return r1
    }

    @Override // Ig.e
    public final Ig.e c(Ig.c r2, int r3) throws java.io.IOException {
            r1 = this;
            java.lang.String r2 = r2.f7631a
            r1.j()
            android.util.JsonWriter r0 = r1.f11020b
            r0.name(r2)
            r1.j()
            long r2 = (long) r3
            r0.value(r2)
            return r1
    }

    @Override // Ig.e
    public final Ig.e d(Ig.c r1, java.lang.Object r2) throws java.io.IOException {
            r0 = this;
            java.lang.String r1 = r1.f7631a
            r0.i(r2, r1)
            return r0
    }

    @Override // Ig.e
    public final Ig.e e(Ig.c r2, boolean r3) throws java.io.IOException {
            r1 = this;
            java.lang.String r2 = r2.f7631a
            r1.j()
            android.util.JsonWriter r0 = r1.f11020b
            r0.name(r2)
            r1.j()
            r0.value(r3)
            return r1
    }

    @Override // Ig.g
    public final Ig.g f(java.lang.String r2) throws java.io.IOException {
            r1 = this;
            r1.j()
            android.util.JsonWriter r0 = r1.f11020b
            r0.value(r2)
            return r1
    }

    @Override // Ig.g
    public final Ig.g g(boolean r2) throws java.io.IOException {
            r1 = this;
            r1.j()
            android.util.JsonWriter r0 = r1.f11020b
            r0.value(r2)
            return r1
    }

    public final Kg.e h(java.lang.Object r6) throws java.io.IOException {
            r5 = this;
            android.util.JsonWriter r0 = r5.f11020b
            if (r6 != 0) goto L8
            r0.nullValue()
            return r5
        L8:
            boolean r1 = r6 instanceof java.lang.Number
            if (r1 == 0) goto L12
            java.lang.Number r6 = (java.lang.Number) r6
            r0.value(r6)
            return r5
        L12:
            java.lang.Class r1 = r6.getClass()
            boolean r1 = r1.isArray()
            if (r1 == 0) goto L9c
            boolean r1 = r6 instanceof byte[]
            if (r1 == 0) goto L2e
            byte[] r6 = (byte[]) r6
            r5.j()
            r1 = 2
            java.lang.String r6 = android.util.Base64.encodeToString(r6, r1)
            r0.value(r6)
            return r5
        L2e:
            r0.beginArray()
            boolean r1 = r6 instanceof int[]
            r2 = 0
            if (r1 == 0) goto L44
            int[] r6 = (int[]) r6
            int r1 = r6.length
        L39:
            if (r2 >= r1) goto L98
            r3 = r6[r2]
            long r3 = (long) r3
            r0.value(r3)
            int r2 = r2 + 1
            goto L39
        L44:
            boolean r1 = r6 instanceof long[]
            if (r1 == 0) goto L58
            long[] r6 = (long[]) r6
            int r1 = r6.length
        L4b:
            if (r2 >= r1) goto L98
            r3 = r6[r2]
            r5.j()
            r0.value(r3)
            int r2 = r2 + 1
            goto L4b
        L58:
            boolean r1 = r6 instanceof double[]
            if (r1 == 0) goto L69
            double[] r6 = (double[]) r6
            int r1 = r6.length
        L5f:
            if (r2 >= r1) goto L98
            r3 = r6[r2]
            r0.value(r3)
            int r2 = r2 + 1
            goto L5f
        L69:
            boolean r1 = r6 instanceof boolean[]
            if (r1 == 0) goto L7a
            boolean[] r6 = (boolean[]) r6
            int r1 = r6.length
        L70:
            if (r2 >= r1) goto L98
            boolean r3 = r6[r2]
            r0.value(r3)
            int r2 = r2 + 1
            goto L70
        L7a:
            boolean r1 = r6 instanceof java.lang.Number[]
            if (r1 == 0) goto L8b
            java.lang.Number[] r6 = (java.lang.Number[]) r6
            int r1 = r6.length
        L81:
            if (r2 >= r1) goto L98
            r3 = r6[r2]
            r5.h(r3)
            int r2 = r2 + 1
            goto L81
        L8b:
            java.lang.Object[] r6 = (java.lang.Object[]) r6
            int r1 = r6.length
        L8e:
            if (r2 >= r1) goto L98
            r3 = r6[r2]
            r5.h(r3)
            int r2 = r2 + 1
            goto L8e
        L98:
            r0.endArray()
            return r5
        L9c:
            boolean r1 = r6 instanceof java.util.Collection
            if (r1 == 0) goto Lbb
            java.util.Collection r6 = (java.util.Collection) r6
            r0.beginArray()
            java.util.Iterator r6 = r6.iterator()
        La9:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto Lb7
            java.lang.Object r1 = r6.next()
            r5.h(r1)
            goto La9
        Lb7:
            r0.endArray()
            return r5
        Lbb:
            boolean r1 = r6 instanceof java.util.Map
            if (r1 == 0) goto L100
            java.util.Map r6 = (java.util.Map) r6
            r0.beginObject()
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        Lcc:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto Lfc
            java.lang.Object r1 = r6.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            r3 = r2
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.ClassCastException -> Le7
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.ClassCastException -> Le7
            r5.i(r1, r3)     // Catch: java.lang.ClassCastException -> Le7
            goto Lcc
        Le7:
            r5 = move-exception
            Ig.b r6 = new Ig.b
            java.lang.Class r0 = r2.getClass()
            java.lang.Object[] r0 = new java.lang.Object[]{r2, r0}
            java.lang.String r1 = "Only String keys are currently supported in maps, got %s of type %s instead."
            java.lang.String r0 = java.lang.String.format(r1, r0)
            r6.<init>(r0, r5)
            throw r6
        Lfc:
            r0.endObject()
            return r5
        L100:
            java.lang.Class r1 = r6.getClass()
            java.util.HashMap r2 = r5.f11021c
            java.lang.Object r1 = r2.get(r1)
            Ig.d r1 = (Ig.d) r1
            if (r1 == 0) goto L118
            r0.beginObject()
            r1.encode(r6, r5)
            r0.endObject()
            return r5
        L118:
            java.lang.Class r1 = r6.getClass()
            java.util.HashMap r2 = r5.f11022d
            java.lang.Object r1 = r2.get(r1)
            Ig.f r1 = (Ig.f) r1
            if (r1 == 0) goto L12a
            r1.encode(r6, r5)
            return r5
        L12a:
            boolean r1 = r6 instanceof java.lang.Enum
            if (r1 == 0) goto L14d
            boolean r1 = r6 instanceof Kg.f
            if (r1 == 0) goto L140
            Kg.f r6 = (Kg.f) r6
            int r6 = r6.getNumber()
            r5.j()
            long r1 = (long) r6
            r0.value(r1)
            return r5
        L140:
            java.lang.Enum r6 = (java.lang.Enum) r6
            java.lang.String r6 = r6.name()
            r5.j()
            r0.value(r6)
            return r5
        L14d:
            r0.beginObject()
            Kg.a r0 = r5.f11023e
            r0.encode(r6, r5)
            r5 = 0
            throw r5
    }

    public final Kg.e i(java.lang.Object r3, java.lang.String r4) throws java.io.IOException {
            r2 = this;
            boolean r0 = r2.f11024f
            android.util.JsonWriter r1 = r2.f11020b
            if (r0 == 0) goto L13
            if (r3 != 0) goto L9
            return r2
        L9:
            r2.j()
            r1.name(r4)
            r2.h(r3)
            return r2
        L13:
            r2.j()
            r1.name(r4)
            if (r3 != 0) goto L1f
            r1.nullValue()
            return r2
        L1f:
            r2.h(r3)
            return r2
    }

    public final void j() throws java.io.IOException {
            r1 = this;
            boolean r1 = r1.f11019a
            if (r1 == 0) goto L5
            return
        L5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Parent context used since this context was created. Cannot use this context anymore."
            r1.<init>(r0)
            throw r1
    }
}
