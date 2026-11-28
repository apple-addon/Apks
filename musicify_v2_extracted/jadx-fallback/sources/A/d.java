package A;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final android.util.ArrayMap f42a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final android.util.ArrayMap f43b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends A.d.C0001d {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f44a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f45b;

        public b(java.lang.Object r1, java.lang.String r2) {
                r0 = this;
                r0.<init>()
                r0.f44a = r1
                r0.f45b = r2
                return
        }

        public final java.lang.String a() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "["
                r0.<init>(r1)
                java.lang.String r1 = r2.f45b
                r0.append(r1)
                java.lang.String r1 = ", "
                r0.append(r1)
                java.lang.Object r2 = r2.f44a
                java.lang.Class r2 = r2.getClass()
                java.lang.String r2 = A.d.i(r2)
                r0.append(r2)
                java.lang.String r2 = "]"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = r0.a()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements java.lang.AutoCloseable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String[] f46a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.ArrayDeque<A.d.b> f47b;

        public c(java.lang.Object r3, java.lang.String r4, java.util.ArrayDeque<A.d.b> r5) {
                r2 = this;
                r2.<init>()
                r2.f47b = r5
                if (r3 == 0) goto L51
                A.d$b r0 = new A.d$b
                r0.<init>(r3, r4)
                r5.addFirst(r0)
                java.lang.String r4 = "CarApp.Bun"
                r0 = 2
                boolean r4 = android.util.Log.isLoggable(r4, r0)
                if (r4 == 0) goto L51
                int r4 = r5.size()
                r5 = 11
                int r4 = java.lang.Math.min(r4, r5)
                java.lang.String[] r0 = r2.f46a
                if (r0 != 0) goto L2c
                r0 = 12
                java.lang.String[] r0 = new java.lang.String[r0]
                r2.f46a = r0
            L2c:
                java.lang.String[] r0 = r2.f46a
                r0 = r0[r4]
                if (r0 != 0) goto L4a
                char[] r0 = new char[r4]
                r1 = 32
                java.util.Arrays.fill(r0, r1)
                java.lang.String r1 = new java.lang.String
                r1.<init>(r0)
                if (r4 != r5) goto L46
                java.lang.String r5 = "..."
                java.lang.String r1 = r1.concat(r5)
            L46:
                java.lang.String[] r2 = r2.f46a
                r2[r4] = r1
            L4a:
                java.lang.Class r2 = r3.getClass()
                A.d.i(r2)
            L51:
                return
        }

        public final java.lang.String a() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.util.ArrayDeque<A.d$b> r3 = r3.f47b
                int r1 = r3.size()
                r2 = 8
                int r1 = java.lang.Math.min(r1, r2)
                java.util.Iterator r3 = r3.descendingIterator()
            L15:
                boolean r2 = r3.hasNext()
                if (r2 == 0) goto L2e
                int r2 = r1 + (-1)
                if (r1 <= 0) goto L2e
                java.lang.Object r1 = r3.next()
                A.d$b r1 = (A.d.b) r1
                java.lang.String r1 = r1.a()
                r0.append(r1)
                r1 = r2
                goto L15
            L2e:
                boolean r3 = r3.hasNext()
                if (r3 == 0) goto L39
                java.lang.String r3 = "[...]"
                r0.append(r3)
            L39:
                java.lang.String r3 = r0.toString()
                return r3
        }

        @Override // java.lang.AutoCloseable
        public final void close() {
                r0 = this;
                java.util.ArrayDeque<A.d$b> r0 = r0.f47b
                r0.removeFirst()
                return
        }
    }

    /* JADX INFO: renamed from: A.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0001d extends A.f {
        public C0001d(java.lang.String r2, A.d.c r3) {
                r1 = this;
                java.lang.String r0 = ", frames: "
                java.lang.StringBuilder r2 = A.e.e(r2, r0)
                java.lang.String r3 = r3.a()
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                r1.<init>(r2)
                return
        }

        public C0001d(java.lang.String r2, A.d.c r3, java.lang.Exception r4) {
                r1 = this;
                java.lang.String r0 = ", frames: "
                java.lang.StringBuilder r2 = A.e.e(r2, r0)
                java.lang.String r3 = r3.a()
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                r1.<init>(r2, r4)
                return
        }
    }

    static {
            android.util.ArrayMap r0 = new android.util.ArrayMap
            r0.<init>()
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            java.lang.String r2 = "bool"
            r0.put(r1, r2)
            java.lang.Class<java.lang.Byte> r1 = java.lang.Byte.class
            java.lang.String r2 = "byte"
            r0.put(r1, r2)
            java.lang.Class<java.lang.Short> r1 = java.lang.Short.class
            java.lang.String r2 = "short"
            r0.put(r1, r2)
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            java.lang.String r2 = "int"
            r0.put(r1, r2)
            java.lang.Class<java.lang.Long> r1 = java.lang.Long.class
            java.lang.String r2 = "long"
            r0.put(r1, r2)
            java.lang.Class<java.lang.Double> r1 = java.lang.Double.class
            java.lang.String r2 = "double"
            r0.put(r1, r2)
            java.lang.Class<java.lang.Float> r1 = java.lang.Float.class
            java.lang.String r2 = "float"
            r0.put(r1, r2)
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            java.lang.String r2 = "string"
            r0.put(r1, r2)
            java.lang.Class<android.os.Parcelable> r1 = android.os.Parcelable.class
            java.lang.String r2 = "parcelable"
            r0.put(r1, r2)
            java.lang.Class<java.util.Map> r1 = java.util.Map.class
            java.lang.String r2 = "map"
            r0.put(r1, r2)
            java.lang.Class<java.util.List> r1 = java.util.List.class
            java.lang.String r3 = "list"
            r0.put(r1, r3)
            java.lang.Class<androidx.core.graphics.drawable.IconCompat> r1 = androidx.core.graphics.drawable.IconCompat.class
            java.lang.String r4 = "image"
            r0.put(r1, r4)
            A.d.f42a = r0
            android.util.ArrayMap r0 = new android.util.ArrayMap
            r0.<init>()
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r5 = "primitive"
            r0.put(r1, r5)
            r1 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r5 = "iInterface"
            r0.put(r1, r5)
            r1 = 9
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r5 = "iBinder"
            r0.put(r1, r5)
            r1 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.put(r1, r2)
            r1 = 3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "set"
            r0.put(r1, r2)
            r1 = 4
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.put(r1, r3)
            r1 = 5
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "object"
            r0.put(r1, r2)
            r1 = 6
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.put(r1, r4)
            A.d.f43b = r0
            return
    }

    public d() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void a(android.os.Bundle r1, java.util.AbstractCollection r2, A.d.c r3) throws A.f {
            java.lang.String r0 = "tag_value"
            java.util.ArrayList r1 = r1.getParcelableArrayList(r0)
            if (r1 == 0) goto L23
            java.util.Iterator r1 = r1.iterator()
        Lc:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L22
            java.lang.Object r0 = r1.next()
            android.os.Parcelable r0 = (android.os.Parcelable) r0
            android.os.Bundle r0 = (android.os.Bundle) r0
            java.lang.Object r0 = f(r0, r3)
            r2.add(r0)
            goto Lc
        L22:
            return
        L23:
            A.d$d r1 = new A.d$d
            java.lang.String r2 = "Bundle is missing the collection"
            r1.<init>(r2, r3)
            throw r1
    }

    public static java.lang.Object b(android.os.Bundle r6, A.d.c r7) throws A.f {
            java.lang.String r0 = "tag_value"
            java.lang.String r0 = r6.getString(r0)
            java.lang.String r1 = "]"
            if (r0 == 0) goto L62
            java.lang.String r2 = "tag_class_name"
            java.lang.String r6 = r6.getString(r2)
            if (r6 == 0) goto L56
            java.lang.Class r2 = java.lang.Class.forName(r6)     // Catch: java.lang.ReflectiveOperationException -> L26 java.lang.ClassNotFoundException -> L28 java.lang.IllegalArgumentException -> L2a
            java.lang.String r3 = "valueOf"
            java.lang.reflect.Method r2 = g(r2, r3, r7)     // Catch: java.lang.ReflectiveOperationException -> L26 java.lang.ClassNotFoundException -> L28 java.lang.IllegalArgumentException -> L2a
            java.lang.Object[] r3 = new java.lang.Object[]{r0}     // Catch: java.lang.ReflectiveOperationException -> L26 java.lang.ClassNotFoundException -> L28 java.lang.IllegalArgumentException -> L2a
            r4 = 0
            java.lang.Object r6 = r2.invoke(r4, r3)     // Catch: java.lang.ReflectiveOperationException -> L26 java.lang.ClassNotFoundException -> L28 java.lang.IllegalArgumentException -> L2a
            return r6
        L26:
            r0 = move-exception
            goto L2c
        L28:
            r0 = move-exception
            goto L3a
        L2a:
            r2 = move-exception
            goto L48
        L2c:
            A.d$d r1 = new A.d$d
            java.lang.String r2 = "Enum of class ["
            java.lang.String r3 = "] missing valueOf method"
            java.lang.String r6 = F9.j.c(r2, r6, r3)
            r1.<init>(r6, r7, r0)
            throw r1
        L3a:
            A.d$d r1 = new A.d$d
            java.lang.String r2 = "Enum class ["
            java.lang.String r3 = "] not found"
            java.lang.String r6 = F9.j.c(r2, r6, r3)
            r1.<init>(r6, r7, r0)
            throw r1
        L48:
            A.d$d r3 = new A.d$d
            java.lang.String r4 = "Enum value ["
            java.lang.String r5 = "] does not exist in enum class ["
            java.lang.String r6 = J3.C1344j.e(r4, r0, r5, r6, r1)
            r3.<init>(r6, r7, r2)
            throw r3
        L56:
            A.d$d r0 = new A.d$d
            java.lang.String r2 = "Missing enum className ["
            java.lang.String r6 = F9.j.c(r2, r6, r1)
            r0.<init>(r6, r7)
            throw r0
        L62:
            A.d$d r6 = new A.d$d
            java.lang.String r2 = "Missing enum name ["
            java.lang.String r0 = F9.j.c(r2, r0, r1)
            r6.<init>(r0, r7)
            throw r6
    }

    public static java.lang.Object c(android.os.Bundle r3, A.d.c r4) throws A.f {
            java.lang.String r0 = "tag_value"
            android.os.IBinder r0 = r3.getBinder(r0)
            if (r0 == 0) goto L52
            java.lang.String r1 = "tag_class_name"
            java.lang.String r3 = r3.getString(r1)
            if (r3 == 0) goto L4a
            java.lang.Class r1 = java.lang.Class.forName(r3)     // Catch: java.lang.ReflectiveOperationException -> L2e java.lang.ClassNotFoundException -> L30
            java.lang.String r2 = "asInterface"
            java.lang.reflect.Method r1 = g(r1, r2, r4)     // Catch: java.lang.ReflectiveOperationException -> L2e java.lang.ClassNotFoundException -> L30
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch: java.lang.ReflectiveOperationException -> L2e java.lang.ClassNotFoundException -> L30
            r2 = 0
            java.lang.Object r0 = r1.invoke(r2, r0)     // Catch: java.lang.ReflectiveOperationException -> L2e java.lang.ClassNotFoundException -> L30
            if (r0 == 0) goto L26
            return r0
        L26:
            A.d$d r0 = new A.d$d     // Catch: java.lang.ReflectiveOperationException -> L2e java.lang.ClassNotFoundException -> L30
            java.lang.String r1 = "Failed to get interface from binder"
            r0.<init>(r1, r4)     // Catch: java.lang.ReflectiveOperationException -> L2e java.lang.ClassNotFoundException -> L30
            throw r0     // Catch: java.lang.ReflectiveOperationException -> L2e java.lang.ClassNotFoundException -> L30
        L2e:
            r0 = move-exception
            goto L32
        L30:
            r0 = move-exception
            goto L3e
        L32:
            A.d$d r1 = new A.d$d
            java.lang.String r2 = "Method to create IInterface from a Binder is not accessible for interface: "
            java.lang.String r3 = r2.concat(r3)
            r1.<init>(r3, r4, r0)
            throw r1
        L3e:
            A.d$d r1 = new A.d$d
            java.lang.String r2 = "Binder for unknown IInterface: "
            java.lang.String r3 = r2.concat(r3)
            r1.<init>(r3, r4, r0)
            throw r1
        L4a:
            A.d$d r3 = new A.d$d
            java.lang.String r0 = "Bundle is missing IInterface class name"
            r3.<init>(r0, r4)
            throw r3
        L52:
            A.d$d r3 = new A.d$d
            java.lang.String r0 = "Bundle is missing the binder"
            r3.<init>(r0, r4)
            throw r3
    }

    public static java.util.HashMap d(android.os.Bundle r4, A.d.c r5) throws A.f {
            java.lang.String r0 = "tag_value"
            java.util.ArrayList r4 = r4.getParcelableArrayList(r0)
            if (r4 == 0) goto L46
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.Iterator r4 = r4.iterator()
        L11:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L45
            java.lang.Object r1 = r4.next()
            android.os.Parcelable r1 = (android.os.Parcelable) r1
            android.os.Bundle r1 = (android.os.Bundle) r1
            java.lang.String r2 = "tag_1"
            android.os.Bundle r2 = r1.getBundle(r2)
            java.lang.String r3 = "tag_2"
            android.os.Bundle r1 = r1.getBundle(r3)
            if (r2 == 0) goto L3d
            java.lang.Object r2 = f(r2, r5)
            if (r1 != 0) goto L35
            r1 = 0
            goto L39
        L35:
            java.lang.Object r1 = f(r1, r5)
        L39:
            r0.put(r2, r1)
            goto L11
        L3d:
            A.d$d r4 = new A.d$d
            java.lang.String r0 = "Bundle is missing key"
            r4.<init>(r0, r5)
            throw r4
        L45:
            return r0
        L46:
            A.d$d r4 = new A.d$d
            java.lang.String r0 = "Bundle is missing the map"
            r4.<init>(r0, r5)
            throw r4
    }

    public static java.lang.Object e(android.os.Bundle r8, A.d.c r9) throws A.f {
            java.lang.String r0 = "tag_class_name"
            java.lang.String r0 = r8.getString(r0)
            if (r0 == 0) goto Lb8
            java.lang.Class r1 = java.lang.Class.forName(r0)     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
            r2 = 0
            java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
            java.lang.reflect.Constructor r3 = r1.getDeclaredConstructor(r3)     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
            r4 = 1
            r3.setAccessible(r4)     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
            java.lang.Object r2 = r3.newInstance(r2)     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
            java.util.ArrayList r1 = h(r1)     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
        L25:
            boolean r3 = r1.hasNext()     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
            if (r3 == 0) goto L87
            java.lang.Object r3 = r1.next()     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
            java.lang.reflect.Field r3 = (java.lang.reflect.Field) r3     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
            r3.setAccessible(r4)     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
            java.lang.Class r5 = r3.getDeclaringClass()     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
            java.lang.String r5 = r5.getName()     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
            java.lang.String r6 = r3.getName()     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
            r7.<init>()     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
            r7.append(r5)     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
            r7.append(r6)     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
            java.lang.String r5 = r7.toString()     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
            java.lang.Object r6 = r8.get(r5)     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
            if (r6 != 0) goto L6a
            java.lang.String r6 = "androidx.core.graphics.drawable.IconCompat"
            java.lang.String r7 = "android.support.v4.graphics.drawable.IconCompat"
            java.lang.String r5 = r5.replaceAll(r6, r7)     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
            java.lang.Object r6 = r8.get(r5)     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
            goto L6a
        L62:
            r8 = move-exception
            goto L88
        L64:
            r8 = move-exception
            goto L94
        L66:
            r8 = move-exception
            goto La0
        L68:
            r8 = move-exception
            goto Lac
        L6a:
            boolean r5 = r6 instanceof android.os.Bundle     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
            if (r5 == 0) goto L78
            android.os.Bundle r6 = (android.os.Bundle) r6     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
            java.lang.Object r5 = f(r6, r9)     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
            r3.set(r2, r5)     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
            goto L25
        L78:
            if (r6 != 0) goto L25
            java.lang.String r5 = "CarApp.Bun"
            r6 = 3
            boolean r5 = android.util.Log.isLoggable(r5, r6)     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
            if (r5 == 0) goto L25
            r3.toString()     // Catch: java.lang.IllegalArgumentException -> L62 java.lang.ReflectiveOperationException -> L64 java.lang.NoSuchMethodException -> L66 java.lang.ClassNotFoundException -> L68
            goto L25
        L87:
            return r2
        L88:
            A.d$d r1 = new A.d$d
            java.lang.String r2 = "Failed to deserialize class: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0, r9, r8)
            throw r1
        L94:
            A.d$d r1 = new A.d$d
            java.lang.String r2 = "Constructor or field is not accessible: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0, r9, r8)
            throw r1
        La0:
            A.d$d r1 = new A.d$d
            java.lang.String r2 = "Object missing no args constructor: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0, r9, r8)
            throw r1
        Lac:
            A.d$d r1 = new A.d$d
            java.lang.String r2 = "Object for unknown class: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0, r9, r8)
            throw r1
        Lb8:
            A.d$d r8 = new A.d$d
            java.lang.String r0 = "Bundle is missing the class name"
            r8.<init>(r0, r9)
            throw r8
    }

    public static java.lang.Object f(android.os.Bundle r4, A.d.c r5) throws A.f {
            java.lang.String r0 = "Unsupported class type in bundle: "
            java.lang.Class<A.d> r1 = A.d.class
            java.lang.ClassLoader r1 = r1.getClassLoader()
            java.util.Objects.requireNonNull(r1)
            r4.setClassLoader(r1)
            java.lang.String r1 = "tag_class_type"
            int r2 = r4.getInt(r1)
            int r1 = r4.getInt(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            android.util.ArrayMap r3 = A.d.f43b
            java.lang.Object r1 = r3.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L28
            java.lang.String r1 = "unknown"
        L28:
            A.d$c r3 = new A.d$c
            java.util.ArrayDeque<A.d$b> r5 = r5.f47b
            r3.<init>(r4, r1, r5)
            java.lang.String r5 = "tag_value"
            switch(r2) {
                case 0: goto Lde;
                case 1: goto Ld6;
                case 2: goto Lce;
                case 3: goto Lc2;
                case 4: goto Lb6;
                case 5: goto Lae;
                case 6: goto L8e;
                case 7: goto L86;
                case 8: goto L63;
                case 9: goto L51;
                case 10: goto L49;
                default: goto L34;
            }
        L34:
            A.d$d r4 = new A.d$d     // Catch: java.lang.Throwable -> L46
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L46
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L46
            r5.append(r2)     // Catch: java.lang.Throwable -> L46
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L46
            r4.<init>(r5, r3)     // Catch: java.lang.Throwable -> L46
            throw r4     // Catch: java.lang.Throwable -> L46
        L46:
            r4 = move-exception
            goto Lf0
        L49:
            k2.t r4 = p215k2.t.a(r4)     // Catch: java.lang.Throwable -> L46
            r3.close()
            return r4
        L51:
            android.os.IBinder r4 = r4.getBinder(r5)     // Catch: java.lang.Throwable -> L46
            if (r4 == 0) goto L5b
            r3.close()
            return r4
        L5b:
            A.d$d r4 = new A.d$d     // Catch: java.lang.Throwable -> L46
            java.lang.String r5 = "Bundle is missing the binder"
            r4.<init>(r5, r3)     // Catch: java.lang.Throwable -> L46
            throw r4     // Catch: java.lang.Throwable -> L46
        L63:
            java.lang.String r4 = r4.getString(r5)     // Catch: java.lang.Throwable -> L46
            if (r4 == 0) goto L7e
            java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch: java.lang.Throwable -> L46 java.lang.ClassNotFoundException -> L71
            r3.close()
            return r4
        L71:
            r5 = move-exception
            A.d$d r0 = new A.d$d     // Catch: java.lang.Throwable -> L46
            java.lang.String r1 = "Class name is unknown: "
            java.lang.String r4 = r1.concat(r4)     // Catch: java.lang.Throwable -> L46
            r0.<init>(r4, r3, r5)     // Catch: java.lang.Throwable -> L46
            throw r0     // Catch: java.lang.Throwable -> L46
        L7e:
            A.d$d r4 = new A.d$d     // Catch: java.lang.Throwable -> L46
            java.lang.String r5 = "Class is missing the class name"
            r4.<init>(r5, r3)     // Catch: java.lang.Throwable -> L46
            throw r4     // Catch: java.lang.Throwable -> L46
        L86:
            java.lang.Object r4 = b(r4, r3)     // Catch: java.lang.Throwable -> L46
            r3.close()
            return r4
        L8e:
            android.os.Bundle r4 = r4.getBundle(r5)     // Catch: java.lang.Throwable -> L46
            if (r4 == 0) goto La6
            androidx.core.graphics.drawable.IconCompat r4 = androidx.core.graphics.drawable.IconCompat.a(r4)     // Catch: java.lang.Throwable -> L46
            if (r4 == 0) goto L9e
            r3.close()
            return r4
        L9e:
            A.d$d r4 = new A.d$d     // Catch: java.lang.Throwable -> L46
            java.lang.String r5 = "Failed to create IconCompat from bundle"
            r4.<init>(r5, r3)     // Catch: java.lang.Throwable -> L46
            throw r4     // Catch: java.lang.Throwable -> L46
        La6:
            A.d$d r4 = new A.d$d     // Catch: java.lang.Throwable -> L46
            java.lang.String r5 = "IconCompat bundle is null"
            r4.<init>(r5, r3)     // Catch: java.lang.Throwable -> L46
            throw r4     // Catch: java.lang.Throwable -> L46
        Lae:
            java.lang.Object r4 = e(r4, r3)     // Catch: java.lang.Throwable -> L46
            r3.close()
            return r4
        Lb6:
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L46
            r5.<init>()     // Catch: java.lang.Throwable -> L46
            a(r4, r5, r3)     // Catch: java.lang.Throwable -> L46
            r3.close()
            return r5
        Lc2:
            java.util.HashSet r5 = new java.util.HashSet     // Catch: java.lang.Throwable -> L46
            r5.<init>()     // Catch: java.lang.Throwable -> L46
            a(r4, r5, r3)     // Catch: java.lang.Throwable -> L46
            r3.close()
            return r5
        Lce:
            java.util.HashMap r4 = d(r4, r3)     // Catch: java.lang.Throwable -> L46
            r3.close()
            return r4
        Ld6:
            java.lang.Object r4 = c(r4, r3)     // Catch: java.lang.Throwable -> L46
            r3.close()
            return r4
        Lde:
            java.lang.Object r4 = r4.get(r5)     // Catch: java.lang.Throwable -> L46
            if (r4 == 0) goto Le8
            r3.close()
            return r4
        Le8:
            A.d$d r4 = new A.d$d     // Catch: java.lang.Throwable -> L46
            java.lang.String r5 = "Bundle is missing the primitive value"
            r4.<init>(r5, r3)     // Catch: java.lang.Throwable -> L46
            throw r4     // Catch: java.lang.Throwable -> L46
        Lf0:
            r3.close()     // Catch: java.lang.Throwable -> Lf4
            goto Lf8
        Lf4:
            r5 = move-exception
            r4.addSuppressed(r5)
        Lf8:
            throw r4
    }

    public static java.lang.reflect.Method g(java.lang.Class<?> r5, java.lang.String r6, A.d.c r7) throws A.d.C0001d {
            if (r5 == 0) goto L2b
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            if (r5 == r0) goto L2b
            java.lang.reflect.Method[] r0 = r5.getDeclaredMethods()
            int r1 = r0.length
            r2 = 0
        Lc:
            if (r2 >= r1) goto L22
            r3 = r0[r2]
            java.lang.String r4 = r3.getName()
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L1f
            r5 = 1
            r3.setAccessible(r5)
            return r3
        L1f:
            int r2 = r2 + 1
            goto Lc
        L22:
            java.lang.Class r5 = r5.getSuperclass()
            java.lang.reflect.Method r5 = g(r5, r6, r7)
            return r5
        L2b:
            A.d$d r0 = new A.d$d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "No method "
            r1.<init>(r2)
            r1.append(r6)
            java.lang.String r6 = " in class "
            r1.append(r6)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            r0.<init>(r5, r7)
            throw r0
    }

    public static java.util.ArrayList h(java.lang.Class r6) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r6 == 0) goto L31
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            if (r6 != r1) goto Lc
            goto L31
        Lc:
            java.lang.reflect.Field[] r1 = r6.getDeclaredFields()
            int r2 = r1.length
            r3 = 0
        L12:
            if (r3 >= r2) goto L26
            r4 = r1[r3]
            int r5 = r4.getModifiers()
            boolean r5 = java.lang.reflect.Modifier.isStatic(r5)
            if (r5 != 0) goto L23
            r0.add(r4)
        L23:
            int r3 = r3 + 1
            goto L12
        L26:
            java.lang.Class r6 = r6.getSuperclass()
            java.util.ArrayList r6 = h(r6)
            r0.addAll(r6)
        L31:
            return r0
    }

    public static java.lang.String i(java.lang.Class<?> r2) {
            android.util.ArrayMap r0 = A.d.f42a
            java.lang.Object r0 = r0.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L2b
            java.lang.Class<java.util.List> r1 = java.util.List.class
            boolean r1 = r1.isAssignableFrom(r2)
            if (r1 == 0) goto L15
            java.lang.String r2 = "<List>"
            return r2
        L15:
            java.lang.Class<java.util.Map> r1 = java.util.Map.class
            boolean r1 = r1.isAssignableFrom(r2)
            if (r1 == 0) goto L20
            java.lang.String r2 = "<Map>"
            return r2
        L20:
            java.lang.Class<java.util.Set> r1 = java.util.Set.class
            boolean r1 = r1.isAssignableFrom(r2)
            if (r1 == 0) goto L2b
            java.lang.String r2 = "<Set>"
            return r2
        L2b:
            if (r0 != 0) goto L32
            java.lang.String r2 = r2.getSimpleName()
            return r2
        L32:
            return r0
    }

    public static android.os.Bundle j(java.util.Collection<java.lang.Object> r6, A.d.c r7) throws A.f {
            android.os.Bundle r0 = new android.os.Bundle
            r1 = 2
            r0.<init>(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r6 = r6.iterator()
            r2 = 0
        L10:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L37
            java.lang.Object r3 = r6.next()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "<item "
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r5 = ">"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            android.os.Bundle r3 = o(r3, r4, r7)
            r1.add(r3)
            int r2 = r2 + 1
            goto L10
        L37:
            java.lang.String r6 = "tag_value"
            r0.putParcelableArrayList(r6, r1)
            return r0
    }

    public static android.os.Bundle k(java.lang.Object r3, A.d.c r4) throws A.f {
            android.os.Bundle r0 = new android.os.Bundle
            r1 = 3
            r0.<init>(r1)
            java.lang.String r1 = "tag_class_type"
            r2 = 7
            r0.putInt(r1, r2)
            java.lang.Class r1 = r3.getClass()
            java.lang.String r2 = "name"
            java.lang.reflect.Method r1 = g(r1, r2, r4)
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.ReflectiveOperationException -> L32
            java.lang.Object r1 = r1.invoke(r3, r2)     // Catch: java.lang.ReflectiveOperationException -> L32
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.ReflectiveOperationException -> L32
            java.lang.String r4 = "tag_value"
            r0.putString(r4, r1)
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getName()
            java.lang.String r4 = "tag_class_name"
            r0.putString(r4, r3)
            return r0
        L32:
            r3 = move-exception
            A.d$d r0 = new A.d$d
            java.lang.String r1 = "Enum missing name method"
            r0.<init>(r1, r4, r3)
            throw r0
    }

    public static android.os.Bundle l(java.util.Map<java.lang.Object, java.lang.Object> r9, A.d.c r10) throws A.f {
            android.os.Bundle r0 = new android.os.Bundle
            r1 = 2
            r0.<init>(r1)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Set r9 = r9.entrySet()
            java.util.Iterator r9 = r9.iterator()
            r3 = 0
        L14:
            boolean r4 = r9.hasNext()
            if (r4 == 0) goto L6f
            java.lang.Object r4 = r9.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>(r1)
            java.lang.Object r6 = r4.getKey()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "<key "
            r7.<init>(r8)
            r7.append(r3)
            java.lang.String r8 = ">"
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            android.os.Bundle r6 = o(r6, r7, r10)
            java.lang.String r7 = "tag_1"
            r5.putBundle(r7, r6)
            java.lang.Object r6 = r4.getValue()
            if (r6 == 0) goto L69
            java.lang.Object r4 = r4.getValue()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "<value "
            r6.<init>(r7)
            r6.append(r3)
            r6.append(r8)
            java.lang.String r6 = r6.toString()
            android.os.Bundle r4 = o(r4, r6, r10)
            java.lang.String r6 = "tag_2"
            r5.putBundle(r6, r4)
        L69:
            int r3 = r3 + 1
            r2.add(r5)
            goto L14
        L6f:
            java.lang.String r9 = "tag_class_type"
            r0.putInt(r9, r1)
            java.lang.String r9 = "tag_value"
            r0.putParcelableArrayList(r9, r2)
            return r0
    }

    public static android.os.Bundle m(java.lang.Object r5, A.d.c r6) throws A.f {
            java.lang.Class r0 = r5.getClass()
            java.lang.String r0 = r0.getName()
            java.lang.Class r1 = r5.getClass()     // Catch: java.lang.NoSuchMethodException -> L74
            r2 = 0
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch: java.lang.NoSuchMethodException -> L74
            r1.getDeclaredConstructor(r2)     // Catch: java.lang.NoSuchMethodException -> L74
            java.lang.Class r1 = r5.getClass()
            java.util.ArrayList r1 = h(r1)
            android.os.Bundle r2 = new android.os.Bundle
            int r3 = r1.size()
            int r3 = r3 + 2
            r2.<init>(r3)
            java.lang.String r3 = "tag_class_type"
            r4 = 5
            r2.putInt(r3, r4)
            java.lang.String r3 = "tag_class_name"
            r2.putString(r3, r0)
            java.util.Iterator r0 = r1.iterator()
        L34:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L73
            java.lang.Object r1 = r0.next()
            java.lang.reflect.Field r1 = (java.lang.reflect.Field) r1
            r3 = 1
            r1.setAccessible(r3)
            java.lang.Class r3 = r1.getDeclaringClass()
            java.lang.String r3 = r3.getName()
            java.lang.String r4 = r1.getName()
            java.lang.String r3 = A.c.d(r3, r4)
            java.lang.Object r4 = r1.get(r5)     // Catch: java.lang.IllegalAccessException -> L66
            if (r4 == 0) goto L34
            java.lang.String r1 = r1.getName()
            android.os.Bundle r1 = o(r4, r1, r6)
            r2.putParcelable(r3, r1)
            goto L34
        L66:
            r5 = move-exception
            A.d$d r0 = new A.d$d
            java.lang.String r1 = "Field is not accessible: "
            java.lang.String r1 = A.b.e(r1, r3)
            r0.<init>(r1, r6, r5)
            throw r0
        L73:
            return r2
        L74:
            r5 = move-exception
            A.d$d r1 = new A.d$d
            java.lang.String r2 = "Class to deserialize is missing a no args constructor: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0, r6, r5)
            throw r1
    }

    public static android.os.Bundle n(java.lang.Object r3, A.d.c r4) throws A.f {
            android.os.Bundle r0 = new android.os.Bundle
            r1 = 2
            r0.<init>(r1)
            java.lang.String r1 = "tag_class_type"
            r2 = 0
            r0.putInt(r1, r2)
            boolean r1 = r3 instanceof java.lang.Boolean
            java.lang.String r2 = "tag_value"
            if (r1 == 0) goto L1c
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r0.putBoolean(r2, r3)
            return r0
        L1c:
            boolean r1 = r3 instanceof java.lang.Byte
            if (r1 == 0) goto L2a
            java.lang.Byte r3 = (java.lang.Byte) r3
            byte r3 = r3.byteValue()
            r0.putByte(r2, r3)
            return r0
        L2a:
            boolean r1 = r3 instanceof java.lang.Character
            if (r1 == 0) goto L38
            java.lang.Character r3 = (java.lang.Character) r3
            char r3 = r3.charValue()
            r0.putChar(r2, r3)
            return r0
        L38:
            boolean r1 = r3 instanceof java.lang.Short
            if (r1 == 0) goto L46
            java.lang.Short r3 = (java.lang.Short) r3
            short r3 = r3.shortValue()
            r0.putShort(r2, r3)
            return r0
        L46:
            boolean r1 = r3 instanceof java.lang.Integer
            if (r1 == 0) goto L54
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r0.putInt(r2, r3)
            return r0
        L54:
            boolean r1 = r3 instanceof java.lang.Long
            if (r1 == 0) goto L62
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            r0.putLong(r2, r3)
            return r0
        L62:
            boolean r1 = r3 instanceof java.lang.Double
            if (r1 == 0) goto L70
            java.lang.Double r3 = (java.lang.Double) r3
            double r3 = r3.doubleValue()
            r0.putDouble(r2, r3)
            return r0
        L70:
            boolean r1 = r3 instanceof java.lang.Float
            if (r1 == 0) goto L7e
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            r0.putFloat(r2, r3)
            return r0
        L7e:
            boolean r1 = r3 instanceof java.lang.String
            if (r1 == 0) goto L88
            java.lang.String r3 = (java.lang.String) r3
            r0.putString(r2, r3)
            return r0
        L88:
            boolean r1 = r3 instanceof android.os.Parcelable
            if (r1 == 0) goto L92
            android.os.Parcelable r3 = (android.os.Parcelable) r3
            r0.putParcelable(r2, r3)
            return r0
        L92:
            A.d$d r0 = new A.d$d
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getName()
            java.lang.String r1 = "Unsupported primitive type: "
            java.lang.String r3 = r1.concat(r3)
            r0.<init>(r3, r4)
            throw r0
    }

    public static android.os.Bundle o(java.lang.Object r4, java.lang.String r5, A.d.c r6) throws A.f {
            java.util.ArrayDeque<A.d$b> r0 = r6.f47b
            if (r4 == 0) goto L2d
            java.util.Iterator r1 = r0.iterator()
        L8:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2d
            java.lang.Object r2 = r1.next()
            A.d$b r2 = (A.d.b) r2
            java.lang.Object r2 = r2.f44a
            if (r2 == r4) goto L19
            goto L8
        L19:
            A.d$a r5 = new A.d$a
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getSimpleName()
            java.lang.String r0 = "Found cycle while bundling type "
            java.lang.String r4 = r0.concat(r4)
            r5.<init>(r4, r6)
            throw r5
        L2d:
            A.d$c r6 = new A.d$c
            r6.<init>(r4, r5, r0)
            if (r4 == 0) goto L154
            boolean r5 = r4 instanceof androidx.core.graphics.drawable.IconCompat     // Catch: java.lang.Throwable -> L53
            r0 = 2
            java.lang.String r1 = "tag_value"
            java.lang.String r2 = "tag_class_type"
            if (r5 == 0) goto L56
            androidx.core.graphics.drawable.IconCompat r4 = (androidx.core.graphics.drawable.IconCompat) r4     // Catch: java.lang.Throwable -> L53
            android.os.Bundle r5 = new android.os.Bundle     // Catch: java.lang.Throwable -> L53
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L53
            r0 = 6
            r5.putInt(r2, r0)     // Catch: java.lang.Throwable -> L53
            android.os.Bundle r4 = r4.h()     // Catch: java.lang.Throwable -> L53
            r5.putBundle(r1, r4)     // Catch: java.lang.Throwable -> L53
            r6.close()
            return r5
        L53:
            r4 = move-exception
            goto L15c
        L56:
            boolean r5 = r4 instanceof java.lang.Boolean     // Catch: java.lang.Throwable -> L53
            if (r5 != 0) goto L14c
            boolean r5 = r4 instanceof java.lang.Byte     // Catch: java.lang.Throwable -> L53
            if (r5 != 0) goto L14c
            boolean r5 = r4 instanceof java.lang.Character     // Catch: java.lang.Throwable -> L53
            if (r5 != 0) goto L14c
            boolean r5 = r4 instanceof java.lang.Short     // Catch: java.lang.Throwable -> L53
            if (r5 != 0) goto L14c
            boolean r5 = r4 instanceof java.lang.Integer     // Catch: java.lang.Throwable -> L53
            if (r5 != 0) goto L14c
            boolean r5 = r4 instanceof java.lang.Long     // Catch: java.lang.Throwable -> L53
            if (r5 != 0) goto L14c
            boolean r5 = r4 instanceof java.lang.Double     // Catch: java.lang.Throwable -> L53
            if (r5 != 0) goto L14c
            boolean r5 = r4 instanceof java.lang.Float     // Catch: java.lang.Throwable -> L53
            if (r5 != 0) goto L14c
            boolean r5 = r4 instanceof java.lang.String     // Catch: java.lang.Throwable -> L53
            if (r5 == 0) goto L7c
            goto L14c
        L7c:
            boolean r5 = r4 instanceof android.os.Parcelable     // Catch: java.lang.Throwable -> L53
            if (r5 == 0) goto L82
            goto L14c
        L82:
            boolean r5 = r4 instanceof android.os.IInterface     // Catch: java.lang.Throwable -> L53
            r3 = 3
            if (r5 == 0) goto Laa
            android.os.IInterface r4 = (android.os.IInterface) r4     // Catch: java.lang.Throwable -> L53
            android.os.Bundle r5 = new android.os.Bundle     // Catch: java.lang.Throwable -> L53
            r5.<init>(r3)     // Catch: java.lang.Throwable -> L53
            java.lang.Class r0 = r4.getClass()     // Catch: java.lang.Throwable -> L53
            java.lang.String r0 = r0.getName()     // Catch: java.lang.Throwable -> L53
            r3 = 1
            r5.putInt(r2, r3)     // Catch: java.lang.Throwable -> L53
            android.os.IBinder r4 = r4.asBinder()     // Catch: java.lang.Throwable -> L53
            r5.putBinder(r1, r4)     // Catch: java.lang.Throwable -> L53
            java.lang.String r4 = "tag_class_name"
            r5.putString(r4, r0)     // Catch: java.lang.Throwable -> L53
            r6.close()
            return r5
        Laa:
            boolean r5 = r4 instanceof android.os.IBinder     // Catch: java.lang.Throwable -> L53
            if (r5 == 0) goto Lc1
            android.os.IBinder r4 = (android.os.IBinder) r4     // Catch: java.lang.Throwable -> L53
            android.os.Bundle r5 = new android.os.Bundle     // Catch: java.lang.Throwable -> L53
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L53
            r0 = 9
            r5.putInt(r2, r0)     // Catch: java.lang.Throwable -> L53
            r5.putBinder(r1, r4)     // Catch: java.lang.Throwable -> L53
            r6.close()
            return r5
        Lc1:
            boolean r5 = r4 instanceof java.util.Map     // Catch: java.lang.Throwable -> L53
            if (r5 == 0) goto Lcf
            java.util.Map r4 = (java.util.Map) r4     // Catch: java.lang.Throwable -> L53
            android.os.Bundle r4 = l(r4, r6)     // Catch: java.lang.Throwable -> L53
            r6.close()
            return r4
        Lcf:
            boolean r5 = r4 instanceof java.util.List     // Catch: java.lang.Throwable -> L53
            if (r5 == 0) goto Le1
            java.util.List r4 = (java.util.List) r4     // Catch: java.lang.Throwable -> L53
            android.os.Bundle r4 = j(r4, r6)     // Catch: java.lang.Throwable -> L53
            r5 = 4
            r4.putInt(r2, r5)     // Catch: java.lang.Throwable -> L53
            r6.close()
            return r4
        Le1:
            boolean r5 = r4 instanceof java.util.Set     // Catch: java.lang.Throwable -> L53
            if (r5 == 0) goto Lf2
            java.util.Set r4 = (java.util.Set) r4     // Catch: java.lang.Throwable -> L53
            android.os.Bundle r4 = j(r4, r6)     // Catch: java.lang.Throwable -> L53
            r4.putInt(r2, r3)     // Catch: java.lang.Throwable -> L53
            r6.close()
            return r4
        Lf2:
            java.lang.Class r5 = r4.getClass()     // Catch: java.lang.Throwable -> L53
            boolean r5 = r5.isEnum()     // Catch: java.lang.Throwable -> L53
            if (r5 == 0) goto L104
            android.os.Bundle r4 = k(r4, r6)     // Catch: java.lang.Throwable -> L53
            r6.close()
            return r4
        L104:
            boolean r5 = r4 instanceof java.lang.Class     // Catch: java.lang.Throwable -> L53
            if (r5 == 0) goto L11f
            java.lang.Class r4 = (java.lang.Class) r4     // Catch: java.lang.Throwable -> L53
            android.os.Bundle r5 = new android.os.Bundle     // Catch: java.lang.Throwable -> L53
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L53
            r0 = 8
            r5.putInt(r2, r0)     // Catch: java.lang.Throwable -> L53
            java.lang.String r4 = r4.getName()     // Catch: java.lang.Throwable -> L53
            r5.putString(r1, r4)     // Catch: java.lang.Throwable -> L53
            r6.close()
            return r5
        L11f:
            java.lang.Class r5 = r4.getClass()     // Catch: java.lang.Throwable -> L53
            boolean r5 = r5.isArray()     // Catch: java.lang.Throwable -> L53
            if (r5 != 0) goto L144
            boolean r5 = r4 instanceof p215k2.t     // Catch: java.lang.Throwable -> L53
            if (r5 == 0) goto L13c
            k2.t r4 = (p215k2.t) r4     // Catch: java.lang.Throwable -> L53
            android.os.Bundle r4 = r4.b()     // Catch: java.lang.Throwable -> L53
            r5 = 10
            r4.putInt(r2, r5)     // Catch: java.lang.Throwable -> L53
            r6.close()
            return r4
        L13c:
            android.os.Bundle r4 = m(r4, r6)     // Catch: java.lang.Throwable -> L53
            r6.close()
            return r4
        L144:
            A.d$d r4 = new A.d$d     // Catch: java.lang.Throwable -> L53
            java.lang.String r5 = "Object serializing contains an array, use a list or a set instead"
            r4.<init>(r5, r6)     // Catch: java.lang.Throwable -> L53
            throw r4     // Catch: java.lang.Throwable -> L53
        L14c:
            android.os.Bundle r4 = n(r4, r6)     // Catch: java.lang.Throwable -> L53
            r6.close()
            return r4
        L154:
            A.d$d r4 = new A.d$d     // Catch: java.lang.Throwable -> L53
            java.lang.String r5 = "Bundling of null object is not supported"
            r4.<init>(r5, r6)     // Catch: java.lang.Throwable -> L53
            throw r4     // Catch: java.lang.Throwable -> L53
        L15c:
            r6.close()     // Catch: java.lang.Throwable -> L160
            goto L164
        L160:
            r5 = move-exception
            r4.addSuppressed(r5)
        L164:
            throw r4
    }
}
