package p459wd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class f extends p459wd.j {
    @Override // p440vd.b
    public java.lang.String a(java.lang.Object r3) {
            r2 = this;
            java.lang.Class r0 = r3.getClass()
            Ad.n r1 = r2.f82317a
            java.lang.String r2 = r2.c(r3, r0, r1)
            return r2
    }

    @Override // p440vd.b
    public final java.lang.String b(java.lang.Class r2, java.lang.Object r3) {
            r1 = this;
            Ad.n r0 = r1.f82317a
            java.lang.String r1 = r1.c(r3, r2, r0)
            return r1
    }

    public final java.lang.String c(java.lang.Object r10, java.lang.Class<?> r11, Ad.n r12) {
            r9 = this;
            r0 = 1
            java.lang.Class<java.lang.Enum> r1 = java.lang.Enum.class
            boolean r2 = r1.isAssignableFrom(r11)
            if (r2 == 0) goto L13
            boolean r2 = r11.isEnum()
            if (r2 != 0) goto L13
            java.lang.Class r11 = r11.getSuperclass()
        L13:
            java.lang.String r2 = r11.getName()
            java.lang.String r3 = "java.util."
            boolean r3 = r2.startsWith(r3)
            if (r3 == 0) goto L1d4
            boolean r9 = r10 instanceof java.util.EnumSet
            java.lang.String r11 = "Cannot create TypeBindings for class "
            r3 = 0
            r4 = 0
            if (r9 == 0) goto Le5
            java.util.EnumSet r10 = (java.util.EnumSet) r10
            java.lang.annotation.Annotation[] r9 = Bd.g.f1245a
            boolean r9 = r10.isEmpty()
            if (r9 != 0) goto L4a
            java.util.Iterator r9 = r10.iterator()
            java.lang.Object r9 = r9.next()
            java.lang.Enum r9 = (java.lang.Enum) r9
            java.lang.Class r9 = r9.getClass()
            java.lang.Class r10 = r9.getSuperclass()
            if (r10 == r1) goto L56
            java.lang.Class r9 = r9.getSuperclass()
            goto L56
        L4a:
            Bd.g$b r9 = Bd.g.b.f1251c
            java.lang.reflect.Field r9 = r9.f1252a
            if (r9 == 0) goto Ldd
            java.lang.Object r9 = r9.get(r10)     // Catch: java.lang.Exception -> Ld6
            java.lang.Class r9 = (java.lang.Class) r9
        L56:
            Ad.m r10 = Ad.n.f464d
            od.g r9 = r12.c(r4, r9, r10)
            java.lang.String[] r10 = Ad.m.f437e
            java.lang.Class<java.util.EnumSet> r10 = java.util.EnumSet.class
            java.lang.reflect.TypeVariable[] r1 = r10.getTypeParameters()
            if (r1 != 0) goto L68
            r2 = r3
            goto L69
        L68:
            int r2 = r1.length
        L69:
            if (r2 != 0) goto L6e
            Ad.m r11 = Ad.m.f439g
            goto L83
        L6e:
            if (r2 != r0) goto Lb8
            Ad.m r11 = new Ad.m
            r0 = r1[r3]
            java.lang.String r0 = r0.getName()
            java.lang.String[] r0 = new java.lang.String[]{r0}
            od.g[] r1 = new p303od.g[]{r9}
            r11.<init>(r0, r1, r4)
        L83:
            od.g r12 = r12.c(r4, r10, r11)
            Ad.e r12 = (Ad.e) r12
            od.g[] r11 = r11.f441b
            int r11 = r11.length
            if (r11 != 0) goto Lb3
            java.lang.Class<java.util.Collection> r11 = java.util.Collection.class
            od.g r11 = r12.j1(r11)
            od.g r11 = r11.l1()
            boolean r0 = r11.equals(r9)
            if (r0 == 0) goto L9f
            goto Lb3
        L9f:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r10 = Bd.g.o(r10)
            java.lang.Object[] r9 = new java.lang.Object[]{r10, r9, r11}
            java.lang.String r10 = "Non-generic Collection class %s did not resolve to something with element type %s but %s "
            java.lang.String r9 = java.lang.String.format(r10, r9)
            r12.<init>(r9)
            throw r12
        Lb3:
            java.lang.String r9 = r12.I1()
            return r9
        Lb8:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>(r11)
            java.lang.String r10 = r10.getName()
            r12.append(r10)
            java.lang.String r10 = " with 1 type parameter: class expects "
            r12.append(r10)
            r12.append(r2)
            java.lang.String r10 = r12.toString()
            r9.<init>(r10)
            throw r9
        Ld6:
            r9 = move-exception
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            r10.<init>(r9)
            throw r10
        Ldd:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Cannot figure out type for EnumSet (odd JDK platform?)"
            r9.<init>(r10)
            throw r9
        Le5:
            boolean r9 = r10 instanceof java.util.EnumMap
            if (r9 == 0) goto L1f3
            java.util.EnumMap r10 = (java.util.EnumMap) r10
            java.lang.annotation.Annotation[] r9 = Bd.g.f1245a
            boolean r9 = r10.isEmpty()
            if (r9 != 0) goto L110
            java.util.Set r9 = r10.keySet()
            java.util.Iterator r9 = r9.iterator()
            java.lang.Object r9 = r9.next()
            java.lang.Enum r9 = (java.lang.Enum) r9
            java.lang.Class r9 = r9.getClass()
            java.lang.Class r10 = r9.getSuperclass()
            if (r10 == r1) goto L11c
            java.lang.Class r9 = r9.getSuperclass()
            goto L11c
        L110:
            Bd.g$b r9 = Bd.g.b.f1251c
            java.lang.reflect.Field r9 = r9.f1253b
            if (r9 == 0) goto L1cc
            java.lang.Object r9 = r9.get(r10)     // Catch: java.lang.Exception -> L1c5
            java.lang.Class r9 = (java.lang.Class) r9
        L11c:
            Ad.m r10 = Ad.n.f464d
            od.g r9 = r12.c(r4, r9, r10)
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            od.g r10 = r12.c(r4, r1, r10)
            od.g[] r1 = new p303od.g[]{r9, r10}
            java.lang.String[] r2 = Ad.m.f437e
            java.lang.Class<java.util.EnumMap> r2 = java.util.EnumMap.class
            java.lang.reflect.TypeVariable[] r5 = r2.getTypeParameters()
            if (r5 == 0) goto L170
            int r6 = r5.length
            if (r6 != 0) goto L13a
            goto L170
        L13a:
            int r6 = r5.length
            java.lang.String[] r7 = new java.lang.String[r6]
        L13d:
            if (r3 >= r6) goto L149
            r8 = r5[r3]
            java.lang.String r8 = r8.getName()
            r7[r3] = r8
            int r3 = r3 + r0
            goto L13d
        L149:
            r0 = 2
            if (r6 != r0) goto L152
            Ad.m r11 = new Ad.m
            r11.<init>(r7, r1, r4)
            goto L172
        L152:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r11)
            java.lang.String r11 = r2.getName()
            r10.append(r11)
            java.lang.String r11 = " with 2 type parameters: class expects "
            r10.append(r11)
            r10.append(r6)
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L170:
            Ad.m r11 = Ad.m.f439g
        L172:
            od.g r12 = r12.c(r4, r2, r11)
            Ad.g r12 = (Ad.g) r12
            od.g[] r11 = r11.f441b
            int r11 = r11.length
            if (r11 != 0) goto L1c0
            java.lang.Class<java.util.Map> r11 = java.util.Map.class
            od.g r11 = r12.j1(r11)
            od.g r0 = r11.o1()
            boolean r1 = r0.equals(r9)
            if (r1 == 0) goto L1ac
            od.g r9 = r11.l1()
            boolean r11 = r9.equals(r10)
            if (r11 == 0) goto L198
            goto L1c0
        L198:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = Bd.g.o(r2)
            java.lang.Object[] r9 = new java.lang.Object[]{r12, r10, r9}
            java.lang.String r10 = "Non-generic Map class %s did not resolve to something with value type %s but %s "
            java.lang.String r9 = java.lang.String.format(r10, r9)
            r11.<init>(r9)
            throw r11
        L1ac:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = Bd.g.o(r2)
            java.lang.Object[] r9 = new java.lang.Object[]{r11, r9, r0}
            java.lang.String r11 = "Non-generic Map class %s did not resolve to something with key type %s but %s "
            java.lang.String r9 = java.lang.String.format(r11, r9)
            r10.<init>(r9)
            throw r10
        L1c0:
            java.lang.String r9 = r12.I1()
            return r9
        L1c5:
            r9 = move-exception
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            r10.<init>(r9)
            throw r10
        L1cc:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Cannot figure out type for EnumMap (odd JDK platform?)"
            r9.<init>(r10)
            throw r9
        L1d4:
            r10 = 36
            int r10 = r2.indexOf(r10)
            if (r10 < 0) goto L1f3
            java.lang.Class r10 = Bd.g.j(r11)
            if (r10 == 0) goto L1f3
            od.g r9 = r9.f82318b
            java.lang.Class<?> r10 = r9.f67370b
            java.lang.Class r10 = Bd.g.j(r10)
            if (r10 != 0) goto L1f3
            java.lang.Class<?> r9 = r9.f67370b
            java.lang.String r9 = r9.getName()
            return r9
        L1f3:
            return r2
    }
}
